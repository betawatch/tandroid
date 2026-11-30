// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v77 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ l77(v77 v77Var, Context context, byte b) {
        this.a = b;
        this.b = v77Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        v77 v77Var = this.b;
        switch (b) {
            case 0:
                v77Var.d0.a(false);
                hl.d3(new l77(v77Var, context, (byte) 1));
                break;
            default:
                if (hl.D1(context)) {
                    new io8(43, v77Var.d0.G, context).show();
                    break;
                }
                break;
        }
    }
}
