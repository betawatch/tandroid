// default package

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class s92 extends i6a {
    public boolean f2;
    public final /* synthetic */ u92 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s92(u92 u92Var, u92 u92Var2, Activity activity, atb atbVar, int i) {
        super(u92Var2, activity, false, null, 6, false, atbVar, 16, i);
        this.g2 = u92Var;
        this.f2 = true;
        setDrawBackground(false);
    }

    @Override // i6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        u92 u92Var = this.g2;
        int i = u92Var.O;
        ArrayList arrayList = u92Var.J;
        LinkedHashMap linkedHashMap = u92Var.I;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            gm gmVar = (gm) linkedHashMap.remove(l);
            gmVar.setRemoved(new sy1(this, gmVar, (byte) 23));
            u92Var.c0(gmVar);
            u92Var.b.x(l, true);
            u92Var.e0(false);
            return;
        }
        if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            p31.b0(u92Var).t(ue6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
            return;
        }
        try {
            int editTextSelectionEnd = u92Var.h.getEditTextSelectionEnd();
            SpannableString spannableString = new SpannableString("b");
            gm e = r99.e(document, l, u92Var.h.getFontMetricsInt());
            e.cacheType = vl.f();
            e.setAdded();
            arrayList.add(bze.b(editTextSelectionEnd, 0, arrayList.size()), l);
            linkedHashMap.put(l, e);
            spannableString.setSpan(e, 0, spannableString.length(), 33);
            u92Var.h.getText().insert(editTextSelectionEnd, spannableString);
            u92Var.h.setSelection(editTextSelectionEnd + spannableString.length());
            u92Var.b.x(l, true);
            u92Var.e0(true);
            u92Var.c0(e);
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    @Override // i6a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.b.r(null);
        }
    }
}
