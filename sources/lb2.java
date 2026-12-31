// default package

import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lb2 extends ClickableSpan {
    public final s8d a;
    public final /* synthetic */ mb2 b;

    public lb2(mb2 mb2Var, s8d s8dVar) {
        this.b = mb2Var;
        this.a = s8dVar;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        hc2 hc2Var = this.b.a;
        ac2 ac2Var = hc2Var.Eb;
        if (ac2Var != null) {
            ac2Var.Q1(hc2Var, this.a, 0.0f, 0.0f);
        }
    }
}
