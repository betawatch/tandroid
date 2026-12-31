// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class era {
    public final SocketFactory a;
    public final ua b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public era(SocketFactory socketFactory, ua uaVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = uaVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Socket a(InetAddress[] inetAddressArr) {
        int i = 0;
        sca scaVar = new sca((byte) 18, (boolean) (0 == true ? 1 : 0));
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        pe peVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                pe peVar2 = new pe(i4, (byte) 17);
                arrayList.add(new dra(scaVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, peVar, peVar2));
                peVar = peVar2;
                i2 = i4;
            }
        }
        scaVar.c = arrayList;
        scaVar.b = new CountDownLatch(((ArrayList) scaVar.c).size());
        ArrayList arrayList2 = (ArrayList) scaVar.c;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((dra) obj).start();
        }
        ((CountDownLatch) scaVar.b).await();
        Socket socket = (Socket) scaVar.d;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) scaVar.e;
        if (exc != null) {
            throw exc;
        }
        throw new y7g(44, "No viable interface to connect");
    }
}
