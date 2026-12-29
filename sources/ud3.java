// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ud3 implements ac4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final gj2 f = new gj2(new ic3((byte) 17));
    public static final gj2 h = new gj2(new ic3((byte) 18));
    public gj9 a;
    public yji b = new yji(18);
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
                arrayList.add(new mb(1));
                break;
            case 3:
                arrayList.add(new wk(1));
                break;
            case 4:
                xb4 J = f.J(0);
                if (J == null) {
                    arrayList.add(new xo4());
                    break;
                } else {
                    arrayList.add(J);
                    break;
                }
            case 5:
                arrayList.add(new bs4());
                break;
            case 6:
                arrayList.add(new xt6(this.b, 0));
                break;
            case 7:
                arrayList.add(new hp7(1));
                break;
            case 8:
                yji yjiVar = this.b;
                int g = 512 | iw4.g(3);
                yr4 yr4Var = fv5.b;
                arrayList.add(new iw4(yjiVar, g, null, gj9.e, null));
                arrayList.add(new pp7(this.b, 0 | ex7.p2));
                break;
            case 9:
                arrayList.add(new n18());
                break;
            case 10:
                arrayList.add(new z79());
                break;
            case 11:
                if (this.a == null) {
                    yr4 yr4Var2 = fv5.b;
                    this.a = gj9.e;
                }
                arrayList.add(new e5f(1, 0, this.b, new bre(0L), new ne(0, this.a, (byte) 5)));
                break;
            case 12:
                txf txfVar = new txf();
                txfVar.c = (byte) 0;
                txfVar.d = -1L;
                txfVar.f = -1;
                txfVar.g = -1L;
                arrayList.add(txfVar);
                break;
            case 14:
                arrayList.add(new mm5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                xb4 J2 = h.J(new Object[0]);
                if (J2 != null) {
                    arrayList.add(J2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new re0(0, this.b));
                break;
            case 17:
                arrayList.add(new zn0((byte) 1));
                break;
            case 18:
                arrayList.add(new ue0((byte) 1));
                break;
            case 19:
                arrayList.add(new zn0((byte) 0));
                break;
            case 20:
                arrayList.add(new mm5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new ue0((byte) 0));
                break;
        }
    }

    public final synchronized void b() {
    }

    @Override // ac4
    public final synchronized xb4[] i(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = ooh.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = ooh.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (xb4[]) arrayList.toArray(new xb4[0]);
    }
}
