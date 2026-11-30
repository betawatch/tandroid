// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jh8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ ih8(jh8 jh8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = jh8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        jh8 jh8Var = this.b;
        switch (b) {
            case 0:
                mpa mpaVar = jh8Var.d;
                if (mpaVar.I) {
                    jh8Var.I = runnable;
                    mpaVar.a(true);
                    break;
                }
                break;
            default:
                mpa mpaVar2 = jh8Var.d;
                if (mpaVar2.I) {
                    jh8Var.I = runnable;
                    mpaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
