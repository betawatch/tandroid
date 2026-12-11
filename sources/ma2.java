// default package

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ma2 extends e9a {
    public boolean f2;
    public final /* synthetic */ oa2 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma2(oa2 oa2Var, oa2 oa2Var2, Activity activity, ewb ewbVar, int i) {
        super(oa2Var2, activity, false, null, 6, false, ewbVar, 16, i);
        this.g2 = oa2Var;
        this.f2 = true;
        setDrawBackground(false);
    }

    @Override // e9a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        oa2 oa2Var = this.g2;
        int i = oa2Var.O;
        ArrayList arrayList = oa2Var.J;
        LinkedHashMap linkedHashMap = oa2Var.I;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            an anVar = (an) linkedHashMap.remove(l);
            anVar.setRemoved(new gz1(this, anVar, (byte) 24));
            oa2Var.d0(anVar);
            oa2Var.b.x(l, true);
            oa2Var.f0(false);
            return;
        }
        if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            m41.b0(oa2Var).t(jh6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
            return;
        }
        try {
            int editTextSelectionEnd = oa2Var.h.getEditTextSelectionEnd();
            SpannableString spannableString = new SpannableString("b");
            an e = vc9.e(document, l, oa2Var.h.getFontMetricsInt());
            e.cacheType = pm.f();
            e.setAdded();
            arrayList.add(i2f.b(editTextSelectionEnd, 0, arrayList.size()), l);
            linkedHashMap.put(l, e);
            spannableString.setSpan(e, 0, spannableString.length(), 33);
            oa2Var.h.getText().insert(editTextSelectionEnd, spannableString);
            oa2Var.h.setSelection(editTextSelectionEnd + spannableString.length());
            oa2Var.b.x(l, true);
            oa2Var.f0(true);
            oa2Var.d0(e);
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    @Override // e9a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.b.r(null);
        }
    }
}
