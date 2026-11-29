// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lc3 implements k94 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final nz6 f = new nz6(new lb3((byte) 12));
    public static final nz6 h = new nz6(new lb3((byte) 13));
    public bc9 a;
    public dmf b = new dmf(17);
    public boolean c;
    public boolean d;

    public final void a(int i, ArrayList arrayList) {
        switch (i) {
            case 0:
                arrayList.add(new f4());
                break;
            case 1:
                arrayList.add(new h4());
                break;
            case 2:
                arrayList.add(new lb(1));
                break;
            case 3:
                arrayList.add(new qk(1));
                break;
            case 4:
                h94 r = f.r(0);
                if (r == null) {
                    arrayList.add(new il4());
                    break;
                } else {
                    arrayList.add(r);
                    break;
                }
            case 5:
                arrayList.add(new jo4());
                break;
            case 6:
                arrayList.add(new un6(this.b, 0));
                break;
            case 7:
                arrayList.add(new vj7(1));
                break;
            case 8:
                dmf dmfVar = this.b;
                int g = 512 | js4.g(3);
                iq5 iq5Var = kq5.b;
                arrayList.add(new js4(dmfVar, g, null, bc9.e, null));
                arrayList.add(new dk7(this.b, op7.p2));
                break;
            case 9:
                arrayList.add(new mt7());
                break;
            case 10:
                arrayList.add(new g09());
                break;
            case 11:
                if (this.a == null) {
                    iq5 iq5Var2 = kq5.b;
                    this.a = bc9.e;
                }
                arrayList.add(new k9c(1, 0, this.b, new wvb(0L), new ee(0, this.a, (byte) 6)));
                break;
            case 12:
                mzc mzcVar = new mzc();
                mzcVar.c = (byte) 0;
                mzcVar.d = -1L;
                mzcVar.f = -1;
                mzcVar.g = -1L;
                arrayList.add(mzcVar);
                break;
            case 14:
                arrayList.add(new qh5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                h94 r2 = h.r(new Object[0]);
                if (r2 != null) {
                    arrayList.add(r2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new sd0(0, this.b));
                break;
            case 17:
                arrayList.add(new zm0((byte) 1));
                break;
            case 18:
                arrayList.add(new vd0((byte) 1));
                break;
            case 19:
                arrayList.add(new zm0((byte) 0));
                break;
            case 20:
                arrayList.add(new qh5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new vd0((byte) 0));
                break;
        }
    }

    @Override // k94
    public final synchronized h94[] f(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = noe.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = noe.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (h94[]) arrayList.toArray(new h94[0]);
    }
}
