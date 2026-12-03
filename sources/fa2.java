// default package

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fa2 extends y6a {
    public boolean f2;
    public final /* synthetic */ ha2 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa2(ha2 ha2Var, ha2 ha2Var2, Activity activity, stb stbVar, int i) {
        super(ha2Var2, activity, false, null, 6, false, stbVar, 16, i);
        this.g2 = ha2Var;
        this.f2 = true;
        setDrawBackground(false);
    }

    @Override // y6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        ha2 ha2Var = this.g2;
        int i = ha2Var.O;
        ArrayList arrayList = ha2Var.J;
        LinkedHashMap linkedHashMap = ha2Var.I;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            om omVar = (om) linkedHashMap.remove(l);
            omVar.setRemoved(new fz1(this, omVar, (byte) 23));
            ha2Var.c0(omVar);
            ha2Var.b.x(l, true);
            ha2Var.e0(false);
            return;
        }
        if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            b41.b0(ha2Var).t(pf6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
            return;
        }
        try {
            int editTextSelectionEnd = ha2Var.h.getEditTextSelectionEnd();
            SpannableString spannableString = new SpannableString("b");
            om e = ia9.e(document, l, ha2Var.h.getFontMetricsInt());
            e.cacheType = dm.f();
            e.setAdded();
            arrayList.add(zze.b(editTextSelectionEnd, 0, arrayList.size()), l);
            linkedHashMap.put(l, e);
            spannableString.setSpan(e, 0, spannableString.length(), 33);
            ha2Var.h.getText().insert(editTextSelectionEnd, spannableString);
            ha2Var.h.setSelection(editTextSelectionEnd + spannableString.length());
            ha2Var.b.x(l, true);
            ha2Var.e0(true);
            ha2Var.c0(e);
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override // y6a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.b.r(null);
        }
    }
}
