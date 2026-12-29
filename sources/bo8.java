// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ bo8(co8 co8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = co8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        co8 co8Var = this.b;
        switch (b) {
            case 0:
                pva pvaVar = co8Var.d;
                if (pvaVar.L) {
                    co8Var.L = runnable;
                    pvaVar.a(true);
                    break;
                }
                break;
            default:
                pva pvaVar2 = co8Var.d;
                if (pvaVar2.L) {
                    co8Var.L = runnable;
                    pvaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
