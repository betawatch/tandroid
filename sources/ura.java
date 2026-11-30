// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ura {
    public final SocketFactory a;
    public final ra b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public ura(SocketFactory socketFactory, ra raVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = raVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final Socket a(InetAddress[] inetAddressArr) {
        nca ncaVar = new nca();
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        int i = 0;
        ed edVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                ed edVar2 = new ed(i4, (byte) 17);
                arrayList.add(new tra(ncaVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, edVar, edVar2));
                edVar = edVar2;
                i2 = i4;
            }
        }
        ncaVar.b = arrayList;
        ncaVar.a = new CountDownLatch(((ArrayList) ncaVar.b).size());
        ArrayList arrayList2 = (ArrayList) ncaVar.b;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((tra) obj).start();
        }
        ((CountDownLatch) ncaVar.a).await();
        Socket socket = (Socket) ncaVar.c;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) ncaVar.d;
        if (exc != null) {
            throw exc;
        }
        throw new g3d(44, "No viable interface to connect");
    }
}
