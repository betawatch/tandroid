// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class h0d extends TextView {
    public final koc a;
    public final /* synthetic */ j95 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0d(Context context, j95 j95Var) {
        super(context);
        this.b = j95Var;
        this.a = new koc(this, (byte) 25);
    }

    public final void a() {
        koc kocVar = this.a;
        removeCallbacks(kocVar);
        int k = this.b.k();
        setText(k > 0 ? fi6.a0(null, null, 2131742490, j95.a(k)) : fi6.M0(2131742489, null));
        if (k <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(kocVar, 1000L);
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
