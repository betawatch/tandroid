// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ a87 d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ op7(gq7 gq7Var, int i, a87 a87Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gq7Var;
        this.c = i;
        this.d = a87Var;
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
