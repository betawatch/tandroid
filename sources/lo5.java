// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lo5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ lo5(int i, String str, boolean z) {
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
                op7.f(i).k(op7.V1, str, Boolean.valueOf(z));
                break;
            default:
                o3d o3dVar = (o3d) r3d.a.get(str);
                if (o3dVar != null && o3dVar.v != null) {
                    if (!r3d.g.contains(o3dVar)) {
                        o3dVar.M = i;
                        o3dVar.N = z;
                        ArrayList arrayList = r3d.f;
                        arrayList.remove(o3dVar);
                        arrayList.add(o3dVar);
                        r3d.o();
                        break;
                    } else {
                        o3dVar.M = i;
                        o3dVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ lo5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
