// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class q0d extends TextView {
    public final roc a;
    public final /* synthetic */ l95 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0d(Context context, l95 l95Var) {
        super(context);
        this.b = l95Var;
        this.a = new roc(this, (byte) 25);
    }

    public final void a() {
        roc rocVar = this.a;
        removeCallbacks(rocVar);
        int k = this.b.k();
        setText(k > 0 ? hi6.a0(null, null, 2131742490, l95.a(k)) : hi6.M0(2131742489, null));
        if (k <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(rocVar, 1000L);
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
