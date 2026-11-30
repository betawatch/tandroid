// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ a77 d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ oo7(ep7 ep7Var, int i, a77 a77Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = i;
        this.d = a77Var;
        this.e = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.r0(this.c, this.d, this.e);
                break;
            default:
                this.b.r0(this.c, this.d, this.e);
                break;
        }
    }
}
