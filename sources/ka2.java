// default package

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ka2 extends r8a {
    public boolean f2;
    public final /* synthetic */ ma2 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka2(ma2 ma2Var, ma2 ma2Var2, Activity activity, nvb nvbVar, int i) {
        super(ma2Var2, activity, false, null, 6, false, nvbVar, 16, i);
        this.g2 = ma2Var;
        this.f2 = true;
        setDrawBackground(false);
    }

    @Override // r8a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        ma2 ma2Var = this.g2;
        int i = ma2Var.O;
        ArrayList arrayList = ma2Var.J;
        LinkedHashMap linkedHashMap = ma2Var.I;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            um umVar = (um) linkedHashMap.remove(l);
            umVar.setRemoved(new kz1(this, umVar, (byte) 23));
            ma2Var.c0(umVar);
            ma2Var.b.x(l, true);
            ma2Var.e0(false);
            return;
        }
        if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            h41.b0(ma2Var).t(fg6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
            return;
        }
        try {
            int editTextSelectionEnd = ma2Var.h.getEditTextSelectionEnd();
            SpannableString spannableString = new SpannableString("b");
            um e = zb9.e(document, l, ma2Var.h.getFontMetricsInt());
            e.cacheType = jm.f();
            e.setAdded();
            arrayList.add(t1f.b(editTextSelectionEnd, 0, arrayList.size()), l);
            linkedHashMap.put(l, e);
            spannableString.setSpan(e, 0, spannableString.length(), 33);
            ma2Var.h.getText().insert(editTextSelectionEnd, spannableString);
            ma2Var.h.setSelection(editTextSelectionEnd + spannableString.length());
            ma2Var.b.x(l, true);
            ma2Var.e0(true);
            ma2Var.c0(e);
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override // r8a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.b.r(null);
        }
    }
}
