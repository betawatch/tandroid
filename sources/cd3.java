// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class cd3 implements ia4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final n17 f = new n17(new cc3((byte) 12));
    public static final n17 h = new n17(new cc3((byte) 13));
    public te9 a;
    public mpf b = new mpf(17);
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
                fa4 E = f.E(0);
                if (E == null) {
                    arrayList.add(new xm4());
                    break;
                } else {
                    arrayList.add(E);
                    break;
                }
            case 5:
                arrayList.add(new zp4());
                break;
            case 6:
                arrayList.add(new up6(this.b, 0));
                break;
            case 7:
                arrayList.add(new tl7(1));
                break;
            case 8:
                mpf mpfVar = this.b;
                int g = 512 | zt4.g(3);
                hs5 hs5Var = js5.b;
                arrayList.add(new zt4(mpfVar, g, null, te9.e, null));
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
                    hs5 hs5Var2 = js5.b;
                    this.a = te9.e;
                }
                arrayList.add(new hcc(1, 0, this.b, new syb(0L), new ld(0, this.a, (byte) 6)));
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
                arrayList.add(new rj5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                fa4 E2 = h.E(new Object[0]);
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
                arrayList.add(new rj5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new sd0((byte) 0));
                break;
        }
    }

    @Override // ia4
    public final synchronized fa4[] f(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = cse.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = cse.b(uri);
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
