// default package

import android.text.Spanned;
import android.text.style.CharacterStyle;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gaf extends m7g {
    public final /* synthetic */ qaf n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gaf(qaf qafVar, e eVar, ave aveVar, d4b d4bVar) {
        super(eVar, aveVar, d4bVar, (byte) 12);
        this.n = qafVar;
    }

    @Override // m7g
    public final int g0() {
        return eve.u0(eve.b5, this.n.K0);
    }

    @Override // m7g
    public final void n() {
        this.n.dismiss();
    }

    @Override // m7g
    public final FrameLayout o() {
        return (FrameLayout) this.n.b;
    }

    @Override // m7g
    public final void p0(fu9 fu9Var) {
        qaf qafVar = this.n;
        if (qafVar.L || !pm.O1(qafVar.getContext())) {
            return;
        }
        if (qafVar.a2 && fu9Var.getWindow() != null) {
            fu9Var.getWindow().addFlags(TLObject.FLAG_13);
        }
        qafVar.W1 = fu9Var;
        fu9Var.show();
    }

    @Override // m7g
    public final CharacterStyle s0(x76 x76Var, CharacterStyle characterStyle) {
        if (characterStyle == null || !(x76Var.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) x76Var.getText();
        for (oaf oafVar : (oaf[]) spanned.getSpans(0, spanned.length(), oaf.class)) {
            if (oafVar.a == characterStyle) {
                return oafVar;
            }
        }
        return null;
    }
}
