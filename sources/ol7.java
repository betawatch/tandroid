// default package

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ol7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final /* synthetic */ ul7 c;

    public ol7(ul7 ul7Var, InputStream inputStream, Socket socket) {
        this.c = ul7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        ul7 ul7Var = this.c;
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
            dz1 dz1Var = new dz1(ul7Var, new ql7((byte) 0), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                dz1Var.d();
            }
            ul7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                ul7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            ul7.c(outputStream2);
            ul7.c(inputStream);
            ul7.c(socket);
            ((List) ul7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            ul7.c(outputStream2);
            ul7.c(inputStream);
            ul7.c(socket);
            ((List) ul7Var.c.c).remove(this);
            throw th;
        }
        ul7.c(inputStream);
        ul7.c(socket);
        ((List) ul7Var.c.c).remove(this);
    }
}
