// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fva {
    public final SocketFactory a;
    public final ra b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public fva(SocketFactory socketFactory, ra raVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = raVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final Socket a(InetAddress[] inetAddressArr) {
        ofa ofaVar = new ofa();
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        int i = 0;
        md mdVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                md mdVar2 = new md(i4, (byte) 16);
                arrayList.add(new eva(ofaVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, mdVar, mdVar2));
                mdVar = mdVar2;
                i2 = i4;
            }
        }
        ofaVar.b = arrayList;
        ofaVar.a = new CountDownLatch(((ArrayList) ofaVar.b).size());
        ArrayList arrayList2 = (ArrayList) ofaVar.b;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((eva) obj).start();
        }
        ((CountDownLatch) ofaVar.a).await();
        Socket socket = (Socket) ofaVar.c;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) ofaVar.d;
        if (exc != null) {
            throw exc;
        }
        throw new y6d(44, "No viable interface to connect");
    }
}
