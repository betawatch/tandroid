// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
                this.b.w0(this.c, this.d, this.e);
                break;
            default:
                this.b.w0(this.c, this.d, this.e);
                break;
        }
    }
}
