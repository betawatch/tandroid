// default package

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class dd2 extends ClickableSpan {
    public final TLRPC.User a;
    public final /* synthetic */ ed2 b;

    public dd2(ed2 ed2Var, TLRPC.User user) {
        this.b = ed2Var;
        this.a = user;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        yd2 yd2Var = this.b.a;
        rd2 rd2Var = yd2Var.kb;
        if (rd2Var != null) {
            rd2Var.c0(yd2Var, this.a, 0.0f, 0.0f);
        }
    }
}
