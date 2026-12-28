// default package

import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sc2 extends ClickableSpan {
    public final qzc a;
    public final /* synthetic */ tc2 b;

    public sc2(tc2 tc2Var, qzc qzcVar) {
        this.b = tc2Var;
        this.a = qzcVar;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        od2 od2Var = this.b.a;
        hd2 hd2Var = od2Var.rb;
        if (hd2Var != null) {
            hd2Var.W1(od2Var, this.a, 0.0f, 0.0f);
        }
    }
}
