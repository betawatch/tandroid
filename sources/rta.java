// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rta {
    public final SocketFactory a;
    public final ra b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public rta(SocketFactory socketFactory, ra raVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = raVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final Socket a(InetAddress[] inetAddressArr) {
        gea geaVar = new gea();
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        int i = 0;
        ld ldVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                ld ldVar2 = new ld(i4, (byte) 16);
                arrayList.add(new qta(geaVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, ldVar, ldVar2));
                ldVar = ldVar2;
                i2 = i4;
            }
        }
        geaVar.b = arrayList;
        geaVar.a = new CountDownLatch(((ArrayList) geaVar.b).size());
        ArrayList arrayList2 = (ArrayList) geaVar.b;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((qta) obj).start();
        }
        ((CountDownLatch) geaVar.a).await();
        Socket socket = (Socket) geaVar.c;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) geaVar.d;
        if (exc != null) {
            throw exc;
        }
        throw new i5d(44, "No viable interface to connect");
    }
}
