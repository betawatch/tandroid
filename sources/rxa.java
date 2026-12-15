// default package

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rxa extends Thread {
    public final s9d a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final qd e;
    public final qd f;

    /* JADX WARN: Multi-variable type inference failed */
    public rxa(s9d s9dVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, qd qdVar, qd qdVar2) {
        this.a = s9dVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = qdVar;
        this.f = qdVar2;
    }

    public final void a(Exception exc) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.s(exc);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    public final void b(Socket socket) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.t(this, socket);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        Socket socket = null;
        try {
            qd qdVar = this.e;
            if (qdVar != null) {
                ((CountDownLatch) qdVar.c).await(qdVar.b, TimeUnit.MILLISECONDS);
            }
            s9d s9dVar = this.a;
            synchronized (s9dVar) {
                z = ((Socket) s9dVar.c) != null;
            }
            if (z) {
                return;
            }
            Socket createSocket = this.b.createSocket();
            int i = z0a.a;
            createSocket.connect(this.c, this.d);
            b(createSocket);
        } catch (Exception e) {
            a(e);
            if (0 != 0) {
                try {
                    socket.close();
                } catch (IOException unused) {
                }
            }
        }
    }
}
