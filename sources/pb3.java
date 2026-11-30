// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pb3 implements s84 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final uh2 f = new uh2(new pa3((byte) 12));
    public static final uh2 h = new uh2(new pa3((byte) 13));
    public yc9 a;
    public jnf b = new jnf(17);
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
                arrayList.add(new qj(1));
                break;
            case 4:
                p84 F = f.F(0);
                if (F == null) {
                    arrayList.add(new fl4());
                    break;
                } else {
                    arrayList.add(F);
                    break;
                }
            case 5:
                arrayList.add(new jo4());
                break;
            case 6:
                arrayList.add(new do6(this.b, 0));
                break;
            case 7:
                arrayList.add(new ck7(1));
                break;
            case 8:
                jnf jnfVar = this.b;
                int g = 512 | js4.g(3);
                qq5 qq5Var = sq5.b;
                arrayList.add(new js4(jnfVar, g, null, yc9.e, null));
                arrayList.add(new kk7(this.b, lq7.p2));
                break;
            case 9:
                arrayList.add(new ku7());
                break;
            case 10:
                arrayList.add(new h19());
                break;
            case 11:
                if (this.a == null) {
                    qq5 qq5Var2 = sq5.b;
                    this.a = yc9.e;
                }
                arrayList.add(new gac(1, 0, this.b, new rwb(0L), new ed(0, this.a, (byte) 6)));
                break;
            case 12:
                t0d t0dVar = new t0d();
                t0dVar.c = (byte) 0;
                t0dVar.d = -1L;
                t0dVar.f = -1;
                t0dVar.g = -1L;
                arrayList.add(t0dVar);
                break;
            case 14:
                arrayList.add(new zh5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                p84 F2 = h.F(new Object[0]);
                if (F2 != null) {
                    arrayList.add(F2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new sc0(0, this.b));
                break;
            case 17:
                arrayList.add(new zl0((byte) 1));
                break;
            case 18:
                arrayList.add(new vc0((byte) 1));
                break;
            case 19:
                arrayList.add(new zl0((byte) 0));
                break;
            case 20:
                arrayList.add(new zh5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new vc0((byte) 0));
                break;
        }
    }

    @Override // s84
    public final synchronized p84[] b(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = wpe.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = wpe.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (p84[]) arrayList.toArray(new p84[0]);
    }
}
