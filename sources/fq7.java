// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ s87 d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ fq7(wq7 wq7Var, int i, s87 s87Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = wq7Var;
        this.c = i;
        this.d = s87Var;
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
