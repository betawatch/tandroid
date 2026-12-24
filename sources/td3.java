// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class td3 implements cb4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final vj2 f = new vj2(new tc3((byte) 12));
    public static final vj2 h = new vj2(new tc3((byte) 13));
    public gk9 a;
    public gxf b = new gxf(17);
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
                arrayList.add(new ob(1));
                break;
            case 3:
                arrayList.add(new kk(1));
                break;
            case 4:
                za4 J = f.J(0);
                if (J == null) {
                    arrayList.add(new zn4());
                    break;
                } else {
                    arrayList.add(J);
                    break;
                }
            case 5:
                arrayList.add(new dr4());
                break;
            case 6:
                arrayList.add(new tt6(this.b, 0));
                break;
            case 7:
                arrayList.add(new ip7(1));
                break;
            case 8:
                gxf gxfVar = this.b;
                int g = 512 | nv4.g(3);
                jv5 jv5Var = lv5.b;
                arrayList.add(new nv4(gxfVar, g, null, gk9.e, null));
                arrayList.add(new qp7(this.b, xw7.p2));
                break;
            case 9:
                arrayList.add(new f18());
                break;
            case 10:
                arrayList.add(new t89());
                break;
            case 11:
                if (this.a == null) {
                    jv5 jv5Var2 = lv5.b;
                    this.a = gk9.e;
                }
                arrayList.add(new jjc(1, 0, this.b, new w5c(0L), new qd(0, this.a, (byte) 6)));
                break;
            case 12:
                rad radVar = new rad();
                radVar.c = (byte) 0;
                radVar.d = -1L;
                radVar.f = -1;
                radVar.g = -1L;
                arrayList.add(radVar);
                break;
            case 14:
                arrayList.add(new um5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                za4 J2 = h.J(new Object[0]);
                if (J2 != null) {
                    arrayList.add(J2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new be0(0, this.b));
                break;
            case 17:
                arrayList.add(new gn0((byte) 1));
                break;
            case 18:
                arrayList.add(new ee0((byte) 1));
                break;
            case 19:
                arrayList.add(new gn0((byte) 0));
                break;
            case 20:
                arrayList.add(new um5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new ee0((byte) 0));
                break;
        }
    }

    @Override // cb4
    public final synchronized za4[] g(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = sze.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = sze.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (za4[]) arrayList.toArray(new za4[0]);
    }
}
