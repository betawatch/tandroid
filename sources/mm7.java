// default package

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class mm7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final /* synthetic */ tm7 c;

    public mm7(tm7 tm7Var, InputStream inputStream, Socket socket) {
        this.c = tm7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        tm7 tm7Var = this.c;
        Socket socket = this.b;
        OutputStream outputStream2 = null;
        try {
            try {
                outputStream = socket.getOutputStream();
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            pm7 pm7Var = new pm7(tm7Var, new tk3((byte) 22), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                pm7Var.c();
            }
            tm7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                tm7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            tm7.c(outputStream2);
            tm7.c(inputStream);
            tm7.c(socket);
            ((List) tm7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            tm7.c(outputStream2);
            tm7.c(inputStream);
            tm7.c(socket);
            ((List) tm7Var.c.c).remove(this);
            throw th;
        }
        tm7.c(inputStream);
        tm7.c(socket);
        ((List) tm7Var.c.c).remove(this);
    }
}
