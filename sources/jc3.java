// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jc3 implements o94 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final u07 f = new u07(new jb3((byte) 12));
    public static final u07 h = new u07(new jb3((byte) 13));
    public ce9 a;
    public lof b = new lof(17);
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
                arrayList.add(new kb(1));
                break;
            case 3:
                arrayList.add(new pj(1));
                break;
            case 4:
                l94 I = f.I(0);
                if (I == null) {
                    arrayList.add(new dm4());
                    break;
                } else {
                    arrayList.add(I);
                    break;
                }
            case 5:
                arrayList.add(new gp4());
                break;
            case 6:
                arrayList.add(new bp6(this.b, 0));
                break;
            case 7:
                arrayList.add(new dl7(1));
                break;
            case 8:
                lof lofVar = this.b;
                int g = 512 | gt4.g(3);
                nr5 nr5Var = pr5.b;
                arrayList.add(new gt4(lofVar, g, null, ce9.e, null));
                arrayList.add(new ll7(this.b, nr7.p2));
                break;
            case 9:
                arrayList.add(new ov7());
                break;
            case 10:
                arrayList.add(new k29());
                break;
            case 11:
                if (this.a == null) {
                    nr5 nr5Var2 = pr5.b;
                    this.a = ce9.e;
                }
                arrayList.add(new lbc(1, 0, this.b, new xxb(0L), new dd(0, this.a, (byte) 6)));
                break;
            case 12:
                w1d w1dVar = new w1d();
                w1dVar.c = (byte) 0;
                w1dVar.d = -1L;
                w1dVar.f = -1;
                w1dVar.g = -1L;
                arrayList.add(w1dVar);
                break;
            case 14:
                arrayList.add(new xi5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                l94 I2 = h.I(new Object[0]);
                if (I2 != null) {
                    arrayList.add(I2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new cd0(0, this.b));
                break;
            case 17:
                arrayList.add(new km0((byte) 1));
                break;
            case 18:
                arrayList.add(new fd0((byte) 1));
                break;
            case 19:
                arrayList.add(new km0((byte) 0));
                break;
            case 20:
                arrayList.add(new xi5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new fd0((byte) 0));
                break;
        }
    }

    @Override // o94
    public final synchronized l94[] f(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = cre.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = cre.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (l94[]) arrayList.toArray(new l94[0]);
    }
}
