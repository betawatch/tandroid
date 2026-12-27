// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qg3 implements pf4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final sa7 f = new sa7(new ef3((byte) 17));
    public static final sa7 h = new sa7(new ef3((byte) 18));
    public tq9 a;
    public ceh b = new ceh(18);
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
                arrayList.add(new jl(1));
                break;
            case 4:
                mf4 l = f.l(0);
                if (l == null) {
                    arrayList.add(new ss4());
                    break;
                } else {
                    arrayList.add(l);
                    break;
                }
            case 5:
                arrayList.add(new yv4());
                break;
            case 6:
                arrayList.add(new oz6(this.b, 0));
                break;
            case 7:
                arrayList.add(new fv7(1));
                break;
            case 8:
                ceh cehVar = this.b;
                int g = 512 | h05.g(3);
                vv4 vv4Var = t06.b;
                arrayList.add(new h05(cehVar, g, null, tq9.e, null));
                arrayList.add(new nv7(this.b, 0 | e38.p2));
                break;
            case 9:
                arrayList.add(new m78());
                break;
            case 10:
                arrayList.add(new gf9());
                break;
            case 11:
                if (this.a == null) {
                    vv4 vv4Var2 = t06.b;
                    this.a = tq9.e;
                }
                arrayList.add(new tae(1, 0, this.b, new ywd(0L), new re(0, this.a, (byte) 5)));
                break;
            case 12:
                n3f n3fVar = new n3f();
                n3fVar.c = (byte) 0;
                n3fVar.d = -1L;
                n3fVar.f = -1;
                n3fVar.g = -1L;
                arrayList.add(n3fVar);
                break;
            case 14:
                arrayList.add(new zr5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                mf4 l2 = h.l(new Object[0]);
                if (l2 != null) {
                    arrayList.add(l2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new kf0(0, this.b));
                break;
            case 17:
                arrayList.add(new vo0((byte) 1));
                break;
            case 18:
                arrayList.add(new nf0((byte) 1));
                break;
            case 19:
                arrayList.add(new vo0((byte) 0));
                break;
            case 20:
                arrayList.add(new zr5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new nf0((byte) 0));
                break;
        }
    }

    public final synchronized void b() {
    }

    @Override // pf4
    public final synchronized mf4[] h(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = cug.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = cug.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (mf4[]) arrayList.toArray(new mf4[0]);
    }
}
