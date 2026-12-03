// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class fwc extends TextView {
    public final hqc a;
    public final /* synthetic */ y65 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fwc(Context context, y65 y65Var) {
        super(context);
        this.b = y65Var;
        this.a = new hqc(this, (byte) 12);
    }

    public final void a() {
        hqc hqcVar = this.a;
        removeCallbacks(hqcVar);
        int k = this.b.k();
        setText(k > 0 ? of6.a0(null, null, 2131742577, y65.a(k)) : of6.M0(2131742576, null));
        if (k <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(hqcVar, 1000L);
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
