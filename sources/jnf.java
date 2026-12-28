// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class jnf extends TextView {
    public final ehf a;
    public final /* synthetic */ za5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jnf(Context context, za5 za5Var) {
        super(context);
        this.b = za5Var;
        this.a = new ehf(this, (byte) 13);
    }

    public final void a() {
        ehf ehfVar = this.a;
        removeCallbacks(ehfVar);
        int o = this.b.o();
        setText(o > 0 ? ki6.a0(null, null, 2131742379, za5.c(o)) : ki6.M0(2131742378, null));
        if (o <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(ehfVar, 1000L);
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
