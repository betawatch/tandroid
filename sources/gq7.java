// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ t87 d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ gq7(xq7 xq7Var, int i, t87 t87Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xq7Var;
        this.c = i;
        this.d = t87Var;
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
