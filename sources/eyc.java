// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class eyc extends TextView {
    public final unc a;
    public final /* synthetic */ o75 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eyc(Context context, o75 o75Var) {
        super(context);
        this.b = o75Var;
        this.a = new unc(this, (byte) 18);
    }

    public final void a() {
        unc uncVar = this.a;
        removeCallbacks(uncVar);
        int k = this.b.k();
        setText(k > 0 ? fg6.a0(null, null, 2131742533, o75.a(k)) : fg6.M0(2131742532, null));
        if (k <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(uncVar, 1000L);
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
