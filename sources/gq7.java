// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ u87 d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ gq7(xq7 xq7Var, int i, u87 u87Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xq7Var;
        this.c = i;
        this.d = u87Var;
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
