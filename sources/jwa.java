// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jwa {
    public final SocketFactory a;
    public final ua b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public jwa(SocketFactory socketFactory, ua uaVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = uaVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final Socket a(InetAddress[] inetAddressArr) {
        t7d t7dVar = new t7d();
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        int i = 0;
        qd qdVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                qd qdVar2 = new qd(i4, (byte) 16);
                arrayList.add(new iwa(t7dVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, qdVar, qdVar2));
                qdVar = qdVar2;
                i2 = i4;
            }
        }
        t7dVar.b = arrayList;
        t7dVar.a = new CountDownLatch(((ArrayList) t7dVar.b).size());
        ArrayList arrayList2 = (ArrayList) t7dVar.b;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((iwa) obj).start();
        }
        ((CountDownLatch) t7dVar.a).await();
        Socket socket = (Socket) t7dVar.c;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) t7dVar.d;
        if (exc != null) {
            throw exc;
        }
        throw new z7d(44, "No viable interface to connect");
    }
}
