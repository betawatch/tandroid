// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ y57 d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ ln7(zn7 zn7Var, int i, y57 y57Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zn7Var;
        this.c = i;
        this.d = y57Var;
        this.e = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.o0(this.c, this.d, this.e);
                break;
            default:
                this.b.o0(this.c, this.d, this.e);
                break;
        }
    }
}
