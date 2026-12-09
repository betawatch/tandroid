// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class es5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ es5(int i, String str, boolean z) {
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
                dv7.f(i).k(dv7.X1, str, Boolean.valueOf(z));
                break;
            default:
                p9d p9dVar = (p9d) s9d.a.get(str);
                if (p9dVar != null && p9dVar.v != null) {
                    if (!s9d.g.contains(p9dVar)) {
                        p9dVar.M = i;
                        p9dVar.N = z;
                        ArrayList arrayList = s9d.f;
                        arrayList.remove(p9dVar);
                        arrayList.add(p9dVar);
                        s9d.o();
                        break;
                    } else {
                        p9dVar.M = i;
                        p9dVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ es5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
