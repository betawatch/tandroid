// default package

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ed2 extends ClickableSpan {
    public final TLRPC.User a;
    public final /* synthetic */ fd2 b;

    public ed2(fd2 fd2Var, TLRPC.User user) {
        this.b = fd2Var;
        this.a = user;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        yd2 yd2Var = this.b.a;
        sd2 sd2Var = yd2Var.kb;
        if (sd2Var != null) {
            sd2Var.d0(yd2Var, this.a, 0.0f, 0.0f);
        }
    }
}
