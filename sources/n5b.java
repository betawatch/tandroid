// default package

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class n5b extends Thread {
    public final zpa a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final rd e;
    public final rd f;

    /* JADX WARN: Multi-variable type inference failed */
    public n5b(zpa zpaVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, rd rdVar, rd rdVar2) {
        this.a = zpaVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = rdVar;
        this.f = rdVar2;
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
            rd rdVar = this.e;
            if (rdVar != null) {
                ((CountDownLatch) rdVar.c).await(rdVar.b, TimeUnit.MILLISECONDS);
            }
            zpa zpaVar = this.a;
            synchronized (zpaVar) {
                z = ((Socket) zpaVar.d) != null;
            }
            if (z) {
                return;
            }
            Socket createSocket = this.b.createSocket();
            int i = m8a.a;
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
