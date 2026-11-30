// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ uo5(int i, String str, boolean z) {
        this.c = i;
        this.b = str;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        int i = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                lq7.f(i).k(lq7.V1, str, Boolean.valueOf(z));
                break;
            default:
                w4d w4dVar = (w4d) z4d.a.get(str);
                if (w4dVar != null && w4dVar.v != null) {
                    if (!z4d.g.contains(w4dVar)) {
                        w4dVar.M = i;
                        w4dVar.N = z;
                        ArrayList arrayList = z4d.f;
                        arrayList.remove(w4dVar);
                        arrayList.add(w4dVar);
                        z4d.o();
                        break;
                    } else {
                        w4dVar.M = i;
                        w4dVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ uo5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
