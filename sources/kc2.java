// default package

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kc2 extends pia {
    public boolean i2;
    public final /* synthetic */ mc2 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc2(mc2 mc2Var, mc2 mc2Var2, Activity activity, bqd bqdVar, int i) {
        super(mc2Var2, activity, false, null, 6, false, bqdVar, 16, i);
        this.j2 = mc2Var;
        this.i2 = true;
        setDrawBackground(false);
    }

    @Override // pia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        mc2 mc2Var = this.j2;
        int i = mc2Var.R;
        ArrayList arrayList = mc2Var.M;
        LinkedHashMap linkedHashMap = mc2Var.L;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            ao aoVar = (ao) linkedHashMap.remove(l);
            aoVar.setRemoved(new u02(this, aoVar, (byte) 24));
            mc2Var.k0(aoVar);
            mc2Var.b.w(l, true);
            mc2Var.m0(false);
            return;
        }
        if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            w51.b0(mc2Var).t(oo6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
            return;
        }
        try {
            int editTextSelectionEnd = mc2Var.h.getEditTextSelectionEnd();
            SpannableString spannableString = new SpannableString("b");
            ao e = nl9.e(document, l, mc2Var.h.getFontMetricsInt());
            e.cacheType = pn.f();
            e.setAdded();
            arrayList.add(lzg.b(editTextSelectionEnd, 0, arrayList.size()), l);
            linkedHashMap.put(l, e);
            spannableString.setSpan(e, 0, spannableString.length(), 33);
            mc2Var.h.getText().insert(editTextSelectionEnd, spannableString);
            mc2Var.h.setSelection(editTextSelectionEnd + spannableString.length());
            mc2Var.b.w(l, true);
            mc2Var.m0(true);
            mc2Var.k0(e);
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    @Override // pia, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.b.q(null);
        }
    }
}
