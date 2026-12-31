// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fc3 implements z94 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final e17 f = new e17(new ta3((byte) 17));
    public static final e17 h = new e17(new ta3((byte) 18));
    public wd9 a;
    public jri b = new jri(18);
    public boolean c;
    public boolean d;

    public final void a(int i, ArrayList arrayList) {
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
                w94 k = f.k(0);
                if (k == null) {
                    arrayList.add(new km4());
                    break;
                } else {
                    arrayList.add(k);
                    break;
                }
            case 5:
                arrayList.add(new np4());
                break;
            case 6:
                arrayList.add(new cq6(this.b, 0));
                break;
            case 7:
                arrayList.add(new bl7(1));
                break;
            case 8:
                jri jriVar = this.b;
                int g = 512 | st4.g(3);
                mp4 mp4Var = vr5.b;
                arrayList.add(new st4(jriVar, g, null, wd9.e, null));
                arrayList.add(new jl7(this.b, 0 | ws7.p2));
                break;
            case 9:
                arrayList.add(new fx7());
                break;
            case 10:
                arrayList.add(new q29());
                break;
            case 11:
                if (this.a == null) {
                    mp4 mp4Var2 = vr5.b;
                    this.a = wd9.e;
                }
                arrayList.add(new kdf(1, 0, this.b, new yze(0L), new pe(0, this.a, (byte) 6)));
                break;
            case 12:
                m5g m5gVar = new m5g();
                m5gVar.c = (byte) 0;
                m5gVar.d = -1L;
                m5gVar.f = -1;
                m5gVar.g = -1L;
                arrayList.add(m5gVar);
                break;
            case 14:
                arrayList.add(new ij5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                w94 k2 = h.k(new Object[0]);
                if (k2 != null) {
                    arrayList.add(k2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new me0(0, this.b));
                break;
            case 17:
                arrayList.add(new tn0((byte) 1));
                break;
            case 18:
                arrayList.add(new pe0((byte) 1));
                break;
            case 19:
                arrayList.add(new tn0((byte) 0));
                break;
            case 20:
                arrayList.add(new ij5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new pe0((byte) 0));
                break;
        }
    }

    public final synchronized void b() {
    }

    @Override // z94
    public final synchronized w94[] i(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = zwh.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = zwh.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (w94[]) arrayList.toArray(new w94[0]);
    }
}
