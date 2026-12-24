// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class a4d extends TextView {
    public final hsc a;
    public final /* synthetic */ u95 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4d(Context context, u95 u95Var) {
        super(context);
        this.b = u95Var;
        this.a = new hsc(this, (byte) 25);
    }

    public final void a() {
        hsc hscVar = this.a;
        removeCallbacks(hscVar);
        int n = this.b.n();
        setText(n > 0 ? wi6.a0(null, null, 2131742407, u95.c(n)) : wi6.M0(2131742406, null));
        if (n <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(hscVar, 1000L);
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
