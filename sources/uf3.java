// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class uf3 implements se4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final yk2 f = new yk2(new ie3((byte) 17));
    public static final yk2 h = new yk2(new ie3((byte) 18));
    public hp9 a;
    public jsf b = new jsf(18);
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
                arrayList.add(new lk(1));
                break;
            case 4:
                pe4 v = f.v(0);
                if (v == null) {
                    arrayList.add(new ur4());
                    break;
                } else {
                    arrayList.add(v);
                    break;
                }
            case 5:
                arrayList.add(new av4());
                break;
            case 6:
                arrayList.add(new ly6(this.b, 0));
                break;
            case 7:
                arrayList.add(new xt7(1));
                break;
            case 8:
                jsf jsfVar = this.b;
                int g = 512 | iz4.g(3);
                xu4 xu4Var = uz5.b;
                arrayList.add(new iz4(jsfVar, g, null, hp9.e, null));
                arrayList.add(new fu7(this.b, 0 | v18.p2));
                break;
            case 9:
                arrayList.add(new c68());
                break;
            case 10:
                arrayList.add(new rd9());
                break;
            case 11:
                if (this.a == null) {
                    xu4 xu4Var2 = uz5.b;
                    this.a = hp9.e;
                }
                arrayList.add(new kpc(1, 0, this.b, new pbc(0L), new rd(0, this.a, (byte) 5)));
                break;
            case 12:
                shd shdVar = new shd();
                shdVar.c = (byte) 0;
                shdVar.d = -1L;
                shdVar.f = -1;
                shdVar.g = -1L;
                arrayList.add(shdVar);
                break;
            case 14:
                arrayList.add(new br5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                pe4 v2 = h.v(new Object[0]);
                if (v2 != null) {
                    arrayList.add(v2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new me0(0, this.b));
                break;
            case 17:
                arrayList.add(new zn0((byte) 1));
                break;
            case 18:
                arrayList.add(new pe0((byte) 1));
                break;
            case 19:
                arrayList.add(new zn0((byte) 0));
                break;
            case 20:
                arrayList.add(new br5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new pe0((byte) 0));
                break;
        }
    }

    public final synchronized void b() {
    }

    @Override // se4
    public final synchronized pe4[] e(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = d8f.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = d8f.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (pe4[]) arrayList.toArray(new pe4[0]);
    }
}
