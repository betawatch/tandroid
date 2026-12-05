// default package

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class eva extends Thread {
    public final ofa a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final md e;
    public final md f;

    /* JADX WARN: Multi-variable type inference failed */
    public eva(ofa ofaVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, md mdVar, md mdVar2) {
        this.a = ofaVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = mdVar;
        this.f = mdVar2;
    }

    public final void a(Exception exc) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.H(exc);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    public final void b(Socket socket) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.J(this, socket);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        Socket socket = null;
        try {
            md mdVar = this.e;
            if (mdVar != null) {
                ((CountDownLatch) mdVar.c).await(mdVar.b, TimeUnit.MILLISECONDS);
            }
            ofa ofaVar = this.a;
            synchronized (ofaVar) {
                z = ((Socket) ofaVar.c) != null;
            }
            if (z) {
                return;
            }
            Socket createSocket = this.b.createSocket();
            int i = ry9.a;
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
