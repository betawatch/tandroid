// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class sxa {
    public final SocketFactory a;
    public final ua b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public sxa(SocketFactory socketFactory, ua uaVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = uaVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final Socket a(InetAddress[] inetAddressArr) {
        s9d s9dVar = new s9d();
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        int i = 0;
        qd qdVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                qd qdVar2 = new qd(i4, (byte) 16);
                arrayList.add(new rxa(s9dVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, qdVar, qdVar2));
                qdVar = qdVar2;
                i2 = i4;
            }
        }
        s9dVar.b = arrayList;
        s9dVar.a = new CountDownLatch(((ArrayList) s9dVar.b).size());
        ArrayList arrayList2 = (ArrayList) s9dVar.b;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((rxa) obj).start();
        }
        ((CountDownLatch) s9dVar.a).await();
        Socket socket = (Socket) s9dVar.c;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) s9dVar.d;
        if (exc != null) {
            throw exc;
        }
        throw new y9d(44, "No viable interface to connect");
    }
}
