// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dy6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh4 b;
    public final /* synthetic */ kx6 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ fy6 e;

    public /* synthetic */ dy6(fy6 fy6Var, zh4 zh4Var, kx6 kx6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = fy6Var;
        this.b = zh4Var;
        this.c = kx6Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        kx6 kx6Var = this.c;
        fy6 fy6Var = this.e;
        zh4 zh4Var = this.b;
        switch (b) {
            case 0:
                zh4Var.Q(fy6Var, kx6Var, arrayList);
                break;
            default:
                zh4Var.Q(fy6Var, kx6Var, arrayList);
                break;
        }
    }
}
