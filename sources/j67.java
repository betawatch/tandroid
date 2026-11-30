// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t67 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ j67(t67 t67Var, Context context, byte b) {
        this.a = b;
        this.b = t67Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        t67 t67Var = this.b;
        switch (b) {
            case 0:
                t67Var.d0.a(false);
                gl.d3(new j67(t67Var, context, (byte) 1));
                break;
            default:
                if (gl.D1(context)) {
                    new an8(43, t67Var.d0.G, context).show();
                    break;
                }
                break;
        }
    }
}
