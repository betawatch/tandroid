// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class bz5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ bz5(int i, String str, boolean z) {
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
                v28.f(i).k(v28.X1, str, Boolean.valueOf(z));
                break;
            default:
                dnd dndVar = (dnd) gnd.a.get(str);
                if (dndVar != null && dndVar.v != null) {
                    if (!gnd.g.contains(dndVar)) {
                        dndVar.M = i;
                        dndVar.N = z;
                        ArrayList arrayList = gnd.f;
                        arrayList.remove(dndVar);
                        arrayList.add(dndVar);
                        gnd.o();
                        break;
                    } else {
                        dndVar.M = i;
                        dndVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ bz5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
