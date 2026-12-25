// default package

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class k6b extends Thread {
    public final qqa a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final re e;
    public final re f;

    /* JADX WARN: Multi-variable type inference failed */
    public k6b(qqa qqaVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, re reVar, re reVar2) {
        this.a = qqaVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = reVar;
        this.f = reVar2;
    }

    public final void a(Exception exc) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.c0(exc);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    public final void b(Socket socket) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.e0(this, socket);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        Socket socket = null;
        try {
            re reVar = this.e;
            if (reVar != null) {
                ((CountDownLatch) reVar.c).await(reVar.b, TimeUnit.MILLISECONDS);
            }
            qqa qqaVar = this.a;
            synchronized (qqaVar) {
                z = ((Socket) qqaVar.d) != null;
            }
            if (z) {
                return;
            }
            Socket createSocket = this.b.createSocket();
            int i = a9a.a;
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
