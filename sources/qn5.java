// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ qn5(int i, String str, boolean z) {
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
                ep7.f(i).k(ep7.V1, str, Boolean.valueOf(z));
                break;
            default:
                e3d e3dVar = (e3d) h3d.a.get(str);
                if (e3dVar != null && e3dVar.v != null) {
                    if (!h3d.g.contains(e3dVar)) {
                        e3dVar.M = i;
                        e3dVar.N = z;
                        ArrayList arrayList = h3d.f;
                        arrayList.remove(e3dVar);
                        arrayList.add(e3dVar);
                        h3d.o();
                        break;
                    } else {
                        e3dVar.M = i;
                        e3dVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ qn5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
