// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class lvc extends TextView {
    public final lpc a;
    public final /* synthetic */ e65 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lvc(Context context, e65 e65Var) {
        super(context);
        this.b = e65Var;
        this.a = new lpc(this, (byte) 14);
    }

    public final void a() {
        lpc lpcVar = this.a;
        removeCallbacks(lpcVar);
        int k = this.b.k();
        setText(k > 0 ? ue6.a0(null, null, 2131742578, e65.a(k)) : ue6.M0(2131742577, null));
        if (k <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(lpcVar, 1000L);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.a);
        super.onDetachedFromWindow();
    }
}
