// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class kvc extends TextView {
    public final kpc a;
    public final /* synthetic */ f65 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kvc(Context context, f65 f65Var) {
        super(context);
        this.b = f65Var;
        this.a = new kpc(this, (byte) 12);
    }

    public final void a() {
        kpc kpcVar = this.a;
        removeCallbacks(kpcVar);
        int k = this.b.k();
        setText(k > 0 ? ve6.a0(null, null, 2131742583, f65.a(k)) : ve6.M0(2131742582, null));
        if (k <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(kpcVar, 1000L);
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
