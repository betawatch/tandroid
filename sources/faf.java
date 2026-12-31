// default package

import android.text.Spanned;
import android.text.style.CharacterStyle;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class faf extends sca {
    public final /* synthetic */ paf s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public faf(paf pafVar, e eVar, wue wueVar, i9b i9bVar) {
        super(eVar, wueVar, i9bVar);
        this.s = pafVar;
    }

    @Override // sca
    public final int G() {
        return ave.u0(ave.b5, this.s.K0);
    }

    @Override // sca
    public final void O(ny9 ny9Var) {
        paf pafVar = this.s;
        if (pafVar.L || !pm.O1(pafVar.getContext())) {
            return;
        }
        if (pafVar.a2 && ny9Var.getWindow() != null) {
            ny9Var.getWindow().addFlags(TLObject.FLAG_13);
        }
        pafVar.W1 = ny9Var;
        ny9Var.show();
    }

    @Override // sca
    public final CharacterStyle R(aa6 aa6Var, CharacterStyle characterStyle) {
        if (characterStyle == null || !(aa6Var.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) aa6Var.getText();
        for (naf nafVar : (naf[]) spanned.getSpans(0, spanned.length(), naf.class)) {
            if (nafVar.a == characterStyle) {
                return nafVar;
            }
        }
        return null;
    }

    @Override // sca
    public final void d() {
        this.s.dismiss();
    }

    @Override // sca
    public final FrameLayout g() {
        return (FrameLayout) this.s.b;
    }
}
