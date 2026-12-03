// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class dd3 implements ia4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final o17 f = new o17(new dc3((byte) 12));
    public static final o17 h = new o17(new dc3((byte) 13));
    public te9 a;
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
                arrayList.add(new yj(1));
                break;
            case 4:
                fa4 E = f.E(0);
                if (E == null) {
                    arrayList.add(new xm4());
                    break;
                } else {
                    arrayList.add(E);
                    break;
                }
            case 5:
                arrayList.add(new aq4());
                break;
            case 6:
                arrayList.add(new vp6(this.b, 0));
                break;
            case 7:
                arrayList.add(new tl7(1));
                break;
            case 8:
                lpf lpfVar = this.b;
                int g = 512 | au4.g(3);
                is5 is5Var = ks5.b;
                arrayList.add(new au4(lpfVar, g, null, te9.e, null));
                arrayList.add(new bm7(this.b, es7.p2));
                break;
            case 9:
                arrayList.add(new fw7());
                break;
            case 10:
                arrayList.add(new c39());
                break;
            case 11:
                if (this.a == null) {
                    is5 is5Var2 = ks5.b;
                    this.a = te9.e;
                }
                arrayList.add(new hcc(1, 0, this.b, new ryb(0L), new md(0, this.a, (byte) 6)));
                break;
            case 12:
                w2d w2dVar = new w2d();
                w2dVar.c = (byte) 0;
                w2dVar.d = -1L;
                w2dVar.f = -1;
                w2dVar.g = -1L;
                arrayList.add(w2dVar);
                break;
            case 14:
                arrayList.add(new sj5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                fa4 E2 = h.E(new Object[0]);
                if (E2 != null) {
                    arrayList.add(E2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new qd0(0, this.b));
                break;
            case 17:
                arrayList.add(new xm0((byte) 1));
                break;
            case 18:
                arrayList.add(new td0((byte) 1));
                break;
            case 19:
                arrayList.add(new xm0((byte) 0));
                break;
            case 20:
                arrayList.add(new sj5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new td0((byte) 0));
                break;
        }
    }

    @Override // ia4
    public final synchronized fa4[] f(Uri uri, Map map) {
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
        return (fa4[]) arrayList.toArray(new fa4[0]);
    }
}
