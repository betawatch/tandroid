// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ah6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih6 b;

    public /* synthetic */ ah6(ih6 ih6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ih6 ih6Var = this.b;
        byte b3 = 1;
        switch (b) {
            case 0:
                ih6 ih6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = ih6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        hh6 hh6Var = new hh6();
                        hh6Var.a = queryFinalized.longValue(0);
                        hh6Var.b = queryFinalized.intValue(1);
                        hh6Var.c = queryFinalized.intValue(2);
                        hh6Var.d = queryFinalized.intValue(3);
                        hh6Var.f = queryFinalized.intValue(5);
                        hh6Var.e = ih6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            z77 z77Var = new z77(ih6Var2.currentAccount, fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            hh6Var.h = z77Var;
                            wi7.d(z77Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(hh6Var);
                        boolean y = nth.y(hh6Var.a);
                        long j = hh6Var.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-hh6Var.a));
                            }
                        } else if (nth.D(j) && !arrayList4.contains(Long.valueOf(hh6Var.a))) {
                            arrayList4.add(Long.valueOf(hh6Var.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        ih6Var2.getMessagesStorage().T(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    ih6Var2.getMessagesStorage().o0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    pm.h3(new tb5((Object) ih6Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList, (byte) 14));
                    break;
                }
                break;
            case 1:
                ih6Var.M.clear();
                ih6Var.N.b();
                ih6.s();
                ws7.e().k(ws7.M4, new Object[0]);
                break;
            case 2:
                ih6Var.L = 0L;
                ih6Var.J.clear();
                ih6Var.a.b();
                ih6Var.b.clear();
                ih6Var.s = null;
                ih6Var.r(true);
                break;
            case 3:
                ih6Var.O = Boolean.FALSE;
                try {
                    ((gfg) ((lh3) ih6Var.Q).b).d();
                    ih6Var.p();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                ih6 f = ih6.f(ih6Var.getAccountInstance().a);
                ih6Var.getNotificationCenter().a(f, 1);
                ih6Var.getNotificationCenter().a(f, 7);
                ih6Var.getNotificationCenter().a(f, 52);
                break;
            case 5:
                ArrayList arrayList6 = ih6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    hh6 hh6Var2 = (hh6) arrayList6.get(i);
                    y8e y8eVar = new y8e();
                    y8eVar.peer = ih6Var.getMessagesController().n1(hh6Var2.a);
                    y8eVar.id = hh6Var2.b;
                    w2c w2cVar = new w2c((byte) 1);
                    y8eVar.media = w2cVar;
                    w2cVar.stopped = true;
                    w2cVar.geo_point = new b2c((byte) 1);
                    ih6Var.getConnectionsManager().sendRequest(y8eVar, new bh6(ih6Var, b2));
                }
                arrayList6.clear();
                ih6Var.a.b();
                ih6Var.l(null, 2);
                ih6Var.r(true);
                pm.h3(new ah6(ih6Var, b3));
                break;
            default:
                ih6Var.a(true);
                break;
        }
    }
}
