// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ld3 implements oa4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final w27 f = new w27(new kc3((byte) 12));
    public static final w27 h = new w27(new kc3((byte) 13));
    public dh9 a;
    public rrf b = new rrf(17);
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
                arrayList.add(new nb(1));
                break;
            case 3:
                arrayList.add(new jk(1));
                break;
            case 4:
                la4 A = f.A(0);
                if (A == null) {
                    arrayList.add(new ln4());
                    break;
                } else {
                    arrayList.add(A);
                    break;
                }
            case 5:
                arrayList.add(new oq4());
                break;
            case 6:
                arrayList.add(new rr6(this.b, 0));
                break;
            case 7:
                arrayList.add(new dn7(1));
                break;
            case 8:
                rrf rrfVar = this.b;
                int g = 512 | pu4.g(3);
                zt5 zt5Var = bu5.b;
                arrayList.add(new pu4(rrfVar, g, null, dh9.e, null));
                arrayList.add(new ln7(this.b, ru7.p2));
                break;
            case 9:
                arrayList.add(new ny7());
                break;
            case 10:
                arrayList.add(new s59());
                break;
            case 11:
                if (this.a == null) {
                    zt5 zt5Var2 = bu5.b;
                    this.a = dh9.e;
                }
                arrayList.add(new rec(1, 0, this.b, new d1c(0L), new pd(0, this.a, (byte) 6)));
                break;
            case 12:
                d5d d5dVar = new d5d();
                d5dVar.c = (byte) 0;
                d5dVar.d = -1L;
                d5dVar.f = -1;
                d5dVar.g = -1L;
                arrayList.add(d5dVar);
                break;
            case 14:
                arrayList.add(new jl5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                la4 A2 = h.A(new Object[0]);
                if (A2 != null) {
                    arrayList.add(A2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new ae0(0, this.b));
                break;
            case 17:
                arrayList.add(new in0((byte) 1));
                break;
            case 18:
                arrayList.add(new de0((byte) 1));
                break;
            case 19:
                arrayList.add(new in0((byte) 0));
                break;
            case 20:
                arrayList.add(new jl5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new de0((byte) 0));
                break;
        }
    }

    @Override // oa4
    public final synchronized la4[] g(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = hue.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = hue.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (la4[]) arrayList.toArray(new la4[0]);
    }
}
