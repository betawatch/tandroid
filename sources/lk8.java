// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ lk8(mk8 mk8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = mk8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        mk8 mk8Var = this.b;
        switch (b) {
            case 0:
                wsa wsaVar = mk8Var.d;
                if (wsaVar.I) {
                    mk8Var.I = runnable;
                    wsaVar.a(true);
                    break;
                }
                break;
            default:
                wsa wsaVar2 = mk8Var.d;
                if (wsaVar2.I) {
                    mk8Var.I = runnable;
                    wsaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
