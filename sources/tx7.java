// default package

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tx7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final /* synthetic */ by7 c;

    public tx7(by7 by7Var, InputStream inputStream, Socket socket) {
        this.c = by7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        by7 by7Var = this.c;
        Socket socket = this.b;
        OutputStream outputStream2 = null;
        try {
            try {
                outputStream = socket.getOutputStream();
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            xx7 xx7Var = new xx7(by7Var, new wx7((byte) 0), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                xx7Var.c();
            }
            by7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                by7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            by7.c(outputStream2);
            by7.c(inputStream);
            by7.c(socket);
            ((List) by7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            by7.c(outputStream2);
            by7.c(inputStream);
            by7.c(socket);
            ((List) by7Var.c.c).remove(this);
            throw th;
        }
        by7.c(inputStream);
        by7.c(socket);
        ((List) by7Var.c.c).remove(this);
    }
}
