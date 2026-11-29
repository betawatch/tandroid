// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ jg8(kg8 kg8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = kg8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        kg8 kg8Var = this.b;
        switch (b) {
            case 0:
                ooa ooaVar = kg8Var.d;
                if (ooaVar.I) {
                    kg8Var.I = runnable;
                    ooaVar.a(true);
                    break;
                }
                break;
            default:
                ooa ooaVar2 = kg8Var.d;
                if (ooaVar2.I) {
                    kg8Var.I = runnable;
                    ooaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
