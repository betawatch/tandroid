// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dwa {
    public final SocketFactory a;
    public final ta b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public dwa(SocketFactory socketFactory, ta taVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = taVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final Socket a(InetAddress[] inetAddressArr) {
        k7d k7dVar = new k7d();
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        int i = 0;
        pd pdVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                pd pdVar2 = new pd(i4, (byte) 16);
                arrayList.add(new cwa(k7dVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, pdVar, pdVar2));
                pdVar = pdVar2;
                i2 = i4;
            }
        }
        k7dVar.b = arrayList;
        k7dVar.a = new CountDownLatch(((ArrayList) k7dVar.b).size());
        ArrayList arrayList2 = (ArrayList) k7dVar.b;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((cwa) obj).start();
        }
        ((CountDownLatch) k7dVar.a).await();
        Socket socket = (Socket) k7dVar.c;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) k7dVar.d;
        if (exc != null) {
            throw exc;
        }
        throw new q7d(44, "No viable interface to connect");
    }
}
