// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class s0d extends TextView {
    public final toc a;
    public final /* synthetic */ m95 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0d(Context context, m95 m95Var) {
        super(context);
        this.b = m95Var;
        this.a = new toc(this, (byte) 25);
    }

    public final void a() {
        toc tocVar = this.a;
        removeCallbacks(tocVar);
        int k = this.b.k();
        setText(k > 0 ? ii6.a0(null, null, 2131742490, m95.a(k)) : ii6.M0(2131742489, null));
        if (k <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(tocVar, 1000L);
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
