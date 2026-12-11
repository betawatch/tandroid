// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class pyc extends TextView {
    public final jnc a;
    public final /* synthetic */ s85 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pyc(Context context, s85 s85Var) {
        super(context);
        this.b = s85Var;
        this.a = new jnc(this, (byte) 22);
    }

    public final void a() {
        jnc jncVar = this.a;
        removeCallbacks(jncVar);
        int k = this.b.k();
        setText(k > 0 ? jh6.a0(null, null, 2131742510, s85.a(k)) : jh6.M0(2131742509, null));
        if (k <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(jncVar, 1000L);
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
