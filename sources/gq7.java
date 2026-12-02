// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
