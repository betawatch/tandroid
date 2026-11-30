// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class huc extends TextView {
    public final zoc a;
    public final /* synthetic */ h55 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public huc(Context context, h55 h55Var) {
        super(context);
        this.b = h55Var;
        this.a = new zoc(this, (byte) 10);
    }

    public final void a() {
        zoc zocVar = this.a;
        removeCallbacks(zocVar);
        int k = this.b.k();
        setText(k > 0 ? xd6.a0(null, null, 2131742583, h55.a(k)) : xd6.M0(2131742582, null));
        if (k <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(zocVar, 1000L);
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
