// default package

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hf2 extends ClickableSpan {
    public final TLRPC.User a;
    public final /* synthetic */ if2 b;

    public hf2(if2 if2Var, TLRPC.User user) {
        this.b = if2Var;
        this.a = user;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        dg2 dg2Var = this.b.a;
        wf2 wf2Var = dg2Var.rb;
        if (wf2Var != null) {
            wf2Var.U(dg2Var, this.a, 0.0f, 0.0f);
        }
    }
}
