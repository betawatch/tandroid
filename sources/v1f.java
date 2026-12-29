// default package

import android.text.Spanned;
import android.text.style.CharacterStyle;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class v1f extends ov7 {
    public final /* synthetic */ h2f e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1f(h2f h2fVar, e eVar, ule uleVar, tlb tlbVar) {
        super(eVar, uleVar, tlbVar);
        this.e = h2fVar;
    }

    @Override // ov7
    public final void a() {
        this.e.dismiss();
    }

    @Override // ov7
    public final FrameLayout b() {
        return (FrameLayout) this.e.b;
    }

    @Override // ov7
    public final int m() {
        return yle.u0(yle.b5, this.e.K0);
    }

    @Override // ov7
    public final void r(l4a l4aVar) {
        h2f h2fVar = this.e;
        if (h2fVar.L || !nm.O1(h2fVar.getContext())) {
            return;
        }
        if (h2fVar.a2 && l4aVar.getWindow() != null) {
            l4aVar.getWindow().addFlags(TLObject.FLAG_13);
        }
        h2fVar.W1 = l4aVar;
        l4aVar.show();
    }

    @Override // ov7
    public final CharacterStyle u(od6 od6Var, CharacterStyle characterStyle) {
        if (characterStyle == null || !(od6Var.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) od6Var.getText();
        for (f2f f2fVar : (f2f[]) spanned.getSpans(0, spanned.length(), f2f.class)) {
            if (f2fVar.a == characterStyle) {
                return f2fVar;
            }
        }
        return null;
    }
}
