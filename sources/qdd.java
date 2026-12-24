// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class qdd extends TextView {
    public final g8d a;
    public final /* synthetic */ lf5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qdd(Context context, lf5 lf5Var) {
        super(context);
        this.b = lf5Var;
        this.a = new g8d(this, (byte) 9);
    }

    public final void a() {
        g8d g8dVar = this.a;
        removeCallbacks(g8dVar);
        int n = this.b.n();
        setText(n > 0 ? xo6.a0(null, null, 2131742376, lf5.c(n)) : xo6.M0(2131742375, null));
        if (n <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(g8dVar, 1000L);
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
