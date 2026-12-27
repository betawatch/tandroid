// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pg3 implements of4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final ea7 f = new ea7(new df3((byte) 17));
    public static final ea7 h = new ea7(new df3((byte) 18));
    public up9 a;
    public nch b = new nch(18);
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
                lf4 l = f.l(0);
                if (l == null) {
                    arrayList.add(new rs4());
                    break;
                } else {
                    arrayList.add(l);
                    break;
                }
            case 5:
                arrayList.add(new xv4());
                break;
            case 6:
                arrayList.add(new az6(this.b, 0));
                break;
            case 7:
                arrayList.add(new ru7(1));
                break;
            case 8:
                nch nchVar = this.b;
                int g = 512 | g05.g(3);
                uv4 uv4Var = r06.b;
                arrayList.add(new g05(nchVar, g, null, up9.e, null));
                arrayList.add(new zu7(this.b, 0 | q28.p2));
                break;
            case 9:
                arrayList.add(new p68());
                break;
            case 10:
                arrayList.add(new ge9());
                break;
            case 11:
                if (this.a == null) {
                    uv4 uv4Var2 = r06.b;
                    this.a = up9.e;
                }
                arrayList.add(new h9e(1, 0, this.b, new lvd(0L), new re(0, this.a, (byte) 5)));
                break;
            case 12:
                y1f y1fVar = new y1f();
                y1fVar.c = (byte) 0;
                y1fVar.d = -1L;
                y1fVar.f = -1;
                y1fVar.g = -1L;
                arrayList.add(y1fVar);
                break;
            case 14:
                arrayList.add(new xr5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                lf4 l2 = h.l(new Object[0]);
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
                arrayList.add(new xr5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new nf0((byte) 0));
                break;
        }
    }

    public final synchronized void b() {
    }

    @Override // of4
    public final synchronized lf4[] h(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = osg.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = osg.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (lf4[]) arrayList.toArray(new lf4[0]);
    }
}
