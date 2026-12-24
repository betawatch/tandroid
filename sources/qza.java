// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qza {
    public final SocketFactory a;
    public final ua b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public qza(SocketFactory socketFactory, ua uaVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = uaVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final Socket a(InetAddress[] inetAddressArr) {
        xcd xcdVar = new xcd();
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        int i = 0;
        qd qdVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                qd qdVar2 = new qd(i4, (byte) 15);
                arrayList.add(new pza(xcdVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, qdVar, qdVar2));
                qdVar = qdVar2;
                i2 = i4;
            }
        }
        xcdVar.b = arrayList;
        xcdVar.a = new CountDownLatch(((ArrayList) xcdVar.b).size());
        ArrayList arrayList2 = (ArrayList) xcdVar.b;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((pza) obj).start();
        }
        ((CountDownLatch) xcdVar.a).await();
        Socket socket = (Socket) xcdVar.c;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) xcdVar.d;
        if (exc != null) {
            throw exc;
        }
        throw new ddd(44, "No viable interface to connect");
    }
}
