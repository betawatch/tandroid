// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ds5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ds5(int i, String str, boolean z) {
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
                ru7.f(i).k(ru7.X1, str, Boolean.valueOf(z));
                break;
            default:
                g9d g9dVar = (g9d) j9d.a.get(str);
                if (g9dVar != null && g9dVar.v != null) {
                    if (!j9d.g.contains(g9dVar)) {
                        g9dVar.M = i;
                        g9dVar.N = z;
                        ArrayList arrayList = j9d.f;
                        arrayList.remove(g9dVar);
                        arrayList.add(g9dVar);
                        j9d.o();
                        break;
                    } else {
                        g9dVar.M = i;
                        g9dVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ds5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
