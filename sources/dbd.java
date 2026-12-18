// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class dbd extends TextView {
    public final m6d a;
    public final /* synthetic */ ce5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dbd(Context context, ce5 ce5Var) {
        super(context);
        this.b = ce5Var;
        this.a = new m6d(this, (byte) 7);
    }

    public final void a() {
        m6d m6dVar = this.a;
        removeCallbacks(m6dVar);
        int k = this.b.k();
        setText(k > 0 ? on6.a0(null, null, 2131742452, ce5.a(k)) : on6.M0(2131742451, null));
        if (k <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(m6dVar, 1000L);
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
