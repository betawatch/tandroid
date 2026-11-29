// default package

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class uqa extends Thread {
    public final nba a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final ee e;
    public final ee f;

    /* JADX WARN: Multi-variable type inference failed */
    public uqa(nba nbaVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, ee eeVar, ee eeVar2) {
        this.a = nbaVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = eeVar;
        this.f = eeVar2;
    }

    public final void a(Exception exc) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.F(exc);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    public final void b(Socket socket) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.H(this, socket);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        Socket socket = null;
        try {
            ee eeVar = this.e;
            if (eeVar != null) {
                ((CountDownLatch) eeVar.c).await(eeVar.b, TimeUnit.MILLISECONDS);
            }
            nba nbaVar = this.a;
            synchronized (nbaVar) {
                z = ((Socket) nbaVar.c) != null;
            }
            if (z) {
                return;
            }
            Socket createSocket = this.b.createSocket();
            int i = tu9.a;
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
