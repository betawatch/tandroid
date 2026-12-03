// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cd3 implements ha4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final m17 f = new m17(new cc3((byte) 12));
    public static final m17 h = new m17(new cc3((byte) 13));
    public se9 a;
    public lpf b = new lpf(17);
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
                arrayList.add(new xj(1));
                break;
            case 4:
                ea4 E = f.E(0);
                if (E == null) {
                    arrayList.add(new wm4());
                    break;
                } else {
                    arrayList.add(E);
                    break;
                }
            case 5:
                arrayList.add(new yp4());
                break;
            case 6:
                arrayList.add(new tp6(this.b, 0));
                break;
            case 7:
                arrayList.add(new sl7(1));
                break;
            case 8:
                lpf lpfVar = this.b;
                int g = 512 | yt4.g(3);
                gs5 gs5Var = is5.b;
                arrayList.add(new yt4(lpfVar, g, null, se9.e, null));
                arrayList.add(new am7(this.b, ds7.p2));
                break;
            case 9:
                arrayList.add(new ew7());
                break;
            case 10:
                arrayList.add(new b39());
                break;
            case 11:
                if (this.a == null) {
                    gs5 gs5Var2 = is5.b;
                    this.a = se9.e;
                }
                arrayList.add(new gcc(1, 0, this.b, new ryb(0L), new ld(0, this.a, (byte) 6)));
                break;
            case 12:
                v2d v2dVar = new v2d();
                v2dVar.c = (byte) 0;
                v2dVar.d = -1L;
                v2dVar.f = -1;
                v2dVar.g = -1L;
                arrayList.add(v2dVar);
                break;
            case 14:
                arrayList.add(new qj5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                ea4 E2 = h.E(new Object[0]);
                if (E2 != null) {
                    arrayList.add(E2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new pd0(0, this.b));
                break;
            case 17:
                arrayList.add(new wm0((byte) 1));
                break;
            case 18:
                arrayList.add(new sd0((byte) 1));
                break;
            case 19:
                arrayList.add(new wm0((byte) 0));
                break;
            case 20:
                arrayList.add(new qj5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new sd0((byte) 0));
                break;
        }
    }

    @Override // ha4
    public final synchronized ea4[] f(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = bse.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = bse.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (ea4[]) arrayList.toArray(new ea4[0]);
    }
}
