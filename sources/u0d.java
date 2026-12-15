// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class u0d extends TextView {
    public final tlc a;
    public final /* synthetic */ o95 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0d(Context context, o95 o95Var) {
        super(context);
        this.b = o95Var;
        this.a = new tlc(this, (byte) 26);
    }

    public final void a() {
        tlc tlcVar = this.a;
        removeCallbacks(tlcVar);
        int k = this.b.k();
        setText(k > 0 ? ki6.a0(null, null, 2131742490, o95.a(k)) : ki6.M0(2131742489, null));
        if (k <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(tlcVar, 1000L);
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
