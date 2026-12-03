// default package

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class sc2 extends ClickableSpan {
    public final TLRPC.User a;
    public final /* synthetic */ tc2 b;

    public sc2(tc2 tc2Var, TLRPC.User user) {
        this.b = tc2Var;
        this.a = user;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        md2 md2Var = this.b.a;
        gd2 gd2Var = md2Var.ib;
        if (gd2Var != null) {
            gd2Var.W(md2Var, this.a, 0.0f, 0.0f);
        }
    }
}
