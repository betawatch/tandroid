// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class fzf extends TextView {
    public final tof a;
    public final /* synthetic */ h85 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fzf(Context context, h85 h85Var) {
        super(context);
        this.b = h85Var;
        this.a = new tof(this, (byte) 18);
    }

    public final void a() {
        tof tofVar = this.a;
        removeCallbacks(tofVar);
        int o = this.b.o();
        setText(o > 0 ? rf6.a0(null, null, 2131742342, h85.c(o)) : rf6.M0(2131742341, null));
        if (o <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(tofVar, 1000L);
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
