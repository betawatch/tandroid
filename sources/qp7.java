// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ z77 d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ qp7(hq7 hq7Var, int i, z77 z77Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = hq7Var;
        this.c = i;
        this.d = z77Var;
        this.e = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.v0(this.c, this.d, this.e);
                break;
            default:
                this.b.v0(this.c, this.d, this.e);
                break;
        }
    }
}
