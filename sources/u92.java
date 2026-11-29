// default package

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u92 extends g4a {
    public boolean f2;
    public final /* synthetic */ w92 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u92(w92 w92Var, w92 w92Var2, Activity activity, wqb wqbVar, int i) {
        super(w92Var2, activity, false, null, 6, false, wqbVar, 16, i);
        this.g2 = w92Var;
        this.f2 = true;
        setDrawBackground(false);
    }

    @Override // g4a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        w92 w92Var = this.g2;
        int i = w92Var.O;
        ArrayList arrayList = w92Var.J;
        LinkedHashMap linkedHashMap = w92Var.I;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            hn hnVar = (hn) linkedHashMap.remove(l);
            hnVar.setRemoved(new zy1(this, hnVar, (byte) 25));
            w92Var.c0(hnVar);
            w92Var.b.x(l, true);
            w92Var.e0(false);
            return;
        }
        if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            d41.b0(w92Var).t(nd6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
            return;
        }
        try {
            int editTextSelectionEnd = w92Var.h.getEditTextSelectionEnd();
            SpannableString spannableString = new SpannableString("b");
            hn e = o79.e(document, l, w92Var.h.getFontMetricsInt());
            e.cacheType = wm.f();
            e.setAdded();
            arrayList.add(owe.b(editTextSelectionEnd, 0, arrayList.size()), l);
            linkedHashMap.put(l, e);
            spannableString.setSpan(e, 0, spannableString.length(), 33);
            w92Var.h.getText().insert(editTextSelectionEnd, spannableString);
            w92Var.h.setSelection(editTextSelectionEnd + spannableString.length());
            w92Var.b.x(l, true);
            w92Var.e0(true);
            w92Var.c0(e);
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override // g4a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.b.r(null);
        }
    }
}
