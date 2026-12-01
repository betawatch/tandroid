// default package

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class s92 extends h6a {
    public boolean f2;
    public final /* synthetic */ u92 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s92(u92 u92Var, u92 u92Var2, Activity activity, ysb ysbVar, int i) {
        super(u92Var2, activity, false, null, 6, false, ysbVar, 16, i);
        this.g2 = u92Var;
        this.f2 = true;
        setDrawBackground(false);
    }

    @Override // h6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        u92 u92Var = this.g2;
        int i = u92Var.O;
        ArrayList arrayList = u92Var.J;
        LinkedHashMap linkedHashMap = u92Var.I;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            gm gmVar = (gm) linkedHashMap.remove(l);
            gmVar.setRemoved(new sy1(this, gmVar, (byte) 23));
            u92Var.b0(gmVar);
            u92Var.b.x(l, true);
            u92Var.d0(false);
            return;
        }
        if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            p31.b0(u92Var).t(ve6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
            return;
        }
        try {
            int editTextSelectionEnd = u92Var.h.getEditTextSelectionEnd();
            SpannableString spannableString = new SpannableString("b");
            gm e = p99.e(document, l, u92Var.h.getFontMetricsInt());
            e.cacheType = vl.f();
            e.setAdded();
            arrayList.add(aze.b(editTextSelectionEnd, 0, arrayList.size()), l);
            linkedHashMap.put(l, e);
            spannableString.setSpan(e, 0, spannableString.length(), 33);
            u92Var.h.getText().insert(editTextSelectionEnd, spannableString);
            u92Var.h.setSelection(editTextSelectionEnd + spannableString.length());
            u92Var.b.x(l, true);
            u92Var.d0(true);
            u92Var.b0(e);
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
    }

    @Override // h6a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.b.r(null);
        }
    }
}
