// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xz4 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ tz4(xz4 xz4Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = xz4Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        xz4 xz4Var = this.b;
        switch (b) {
            case 0:
                xz4Var.c(runnable);
                break;
            default:
                xz4Var.c(runnable);
                break;
        }
    }
}
