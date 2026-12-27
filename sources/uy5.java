// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uy5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ uy5(int i, String str, boolean z) {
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
                q28.f(i).k(q28.X1, str, Boolean.valueOf(z));
                break;
            default:
                c6f c6fVar = (c6f) g6f.a.get(str);
                if (c6fVar != null && c6fVar.v != null) {
                    if (!g6f.g.contains(c6fVar)) {
                        c6fVar.M = i;
                        c6fVar.N = z;
                        ArrayList arrayList = g6f.f;
                        arrayList.remove(c6fVar);
                        arrayList.add(c6fVar);
                        g6f.o();
                        break;
                    } else {
                        c6fVar.M = i;
                        c6fVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ uy5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
