// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class td3 implements zb4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final fj2 f = new fj2(new hc3((byte) 17));
    public static final fj2 h = new fj2(new hc3((byte) 18));
    public oh9 a;
    public egi b = new egi(18);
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
                wb4 J = f.J(0);
                if (J == null) {
                    arrayList.add(new wo4());
                    break;
                } else {
                    arrayList.add(J);
                    break;
                }
            case 5:
                arrayList.add(new as4());
                break;
            case 6:
                arrayList.add(new qs6(this.b, 0));
                break;
            case 7:
                arrayList.add(new co7(1));
                break;
            case 8:
                egi egiVar = this.b;
                int g = 512 | hw4.g(3);
                xr4 xr4Var = dv5.b;
                arrayList.add(new hw4(egiVar, g, null, oh9.e, null));
                arrayList.add(new ko7(this.b, 0 | yv7.p2));
                break;
            case 9:
                arrayList.add(new wz7());
                break;
            case 10:
                arrayList.add(new g69());
                break;
            case 11:
                if (this.a == null) {
                    xr4 xr4Var2 = dv5.b;
                    this.a = oh9.e;
                }
                arrayList.add(new m1f(1, 0, this.b, new aoe(0L), new ne(0, this.a, (byte) 5)));
                break;
            case 12:
                xtf xtfVar = new xtf();
                xtfVar.c = (byte) 0;
                xtfVar.d = -1L;
                xtfVar.f = -1;
                xtfVar.g = -1L;
                arrayList.add(xtfVar);
                break;
            case 14:
                arrayList.add(new km5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                wb4 J2 = h.J(new Object[0]);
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
                arrayList.add(new km5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new ue0((byte) 0));
                break;
        }
    }

    public final synchronized void b() {
    }

    @Override // zb4
    public final synchronized wb4[] i(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = xkh.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = xkh.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (wb4[]) arrayList.toArray(new wb4[0]);
    }
}
