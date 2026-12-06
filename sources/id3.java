// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class id3 implements la4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final e27 f = new e27(new hc3((byte) 12));
    public static final e27 h = new e27(new hc3((byte) 13));
    public ig9 a;
    public grf b = new grf(17);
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
                arrayList.add(new ek(1));
                break;
            case 4:
                ia4 A = f.A(0);
                if (A == null) {
                    arrayList.add(new in4());
                    break;
                } else {
                    arrayList.add(A);
                    break;
                }
            case 5:
                arrayList.add(new kq4());
                break;
            case 6:
                arrayList.add(new lq6(this.b, 0));
                break;
            case 7:
                arrayList.add(new km7(1));
                break;
            case 8:
                grf grfVar = this.b;
                int g = 512 | mu4.g(3);
                ws5 ws5Var = ys5.b;
                arrayList.add(new mu4(grfVar, g, null, ig9.e, null));
                arrayList.add(new sm7(this.b, yt7.p2));
                break;
            case 9:
                arrayList.add(new vx7());
                break;
            case 10:
                arrayList.add(new t49());
                break;
            case 11:
                if (this.a == null) {
                    ws5 ws5Var2 = ys5.b;
                    this.a = ig9.e;
                }
                arrayList.add(new cec(1, 0, this.b, new o0c(0L), new rd(0, this.a, (byte) 6)));
                break;
            case 12:
                s4d s4dVar = new s4d();
                s4dVar.c = (byte) 0;
                s4dVar.d = -1L;
                s4dVar.f = -1;
                s4dVar.g = -1L;
                arrayList.add(s4dVar);
                break;
            case 14:
                arrayList.add(new gk5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                ia4 A2 = h.A(new Object[0]);
                if (A2 != null) {
                    arrayList.add(A2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new vd0(0, this.b));
                break;
            case 17:
                arrayList.add(new cn0((byte) 1));
                break;
            case 18:
                arrayList.add(new yd0((byte) 1));
                break;
            case 19:
                arrayList.add(new cn0((byte) 0));
                break;
            case 20:
                arrayList.add(new gk5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new yd0((byte) 0));
                break;
        }
    }

    @Override // la4
    public final synchronized ia4[] g(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = wte.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = wte.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (ia4[]) arrayList.toArray(new ia4[0]);
    }
}
