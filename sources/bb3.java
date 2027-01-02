// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bb3 implements h84 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final yg2 f = new yg2(new o93((byte) 17));
    public static final yg2 h = new yg2(new o93((byte) 18));
    public da9 a;
    public cri b = new cri(18);
    public boolean c;
    public boolean d;

    public final void a(int i, ArrayList arrayList) {
        int i2 = 0;
        switch (i) {
            case 0:
                arrayList.add(new h4());
                break;
            case 1:
                arrayList.add(new j4());
                break;
            case 2:
                arrayList.add(new ob(1));
                break;
            case 3:
                arrayList.add(new yk(1));
                break;
            case 4:
                e84 n = f.n(0);
                if (n == null) {
                    arrayList.add(new rk4());
                    break;
                } else {
                    arrayList.add(n);
                    break;
                }
            case 5:
                arrayList.add(new tn4());
                break;
            case 6:
                arrayList.add(new wn6(this.b, 0));
                break;
            case 7:
                arrayList.add(new mi7(1));
                break;
            case 8:
                cri criVar = this.b;
                int g = 512 | yr4.g(3);
                sn4 sn4Var = xp5.b;
                arrayList.add(new yr4(criVar, g, null, da9.e, null));
                arrayList.add(new ui7(this.b, 0 | jq7.p2));
                break;
            case 9:
                arrayList.add(new pu7());
                break;
            case 10:
                arrayList.add(new hz8());
                break;
            case 11:
                if (this.a == null) {
                    sn4 sn4Var2 = xp5.b;
                    this.a = da9.e;
                }
                arrayList.add(new jdf(1, 0, this.b, new c0f(0L), new pe(i2, (Object) this.a, (byte) 7)));
                break;
            case 12:
                i5g i5gVar = new i5g();
                i5gVar.c = (byte) 0;
                i5gVar.d = -1L;
                i5gVar.f = -1;
                i5gVar.g = -1L;
                arrayList.add(i5gVar);
                break;
            case 14:
                arrayList.add(new mh5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                e84 n2 = h.n(new Object[0]);
                if (n2 != null) {
                    arrayList.add(n2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new le0(0, this.b));
                break;
            case 17:
                arrayList.add(new qn0((byte) 1));
                break;
            case 18:
                arrayList.add(new oe0((byte) 1));
                break;
            case 19:
                arrayList.add(new qn0((byte) 0));
                break;
            case 20:
                arrayList.add(new mh5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new oe0((byte) 0));
                break;
        }
    }

    public final synchronized void b() {
    }

    @Override // h84
    public final synchronized e84[] i(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = ywh.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = ywh.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (e84[]) arrayList.toArray(new e84[0]);
    }
}
