// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ive extends TextView {
    public final xpe a;
    public final /* synthetic */ bf5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ive(Context context, bf5 bf5Var) {
        super(context);
        this.b = bf5Var;
        this.a = new xpe(this, (byte) 10);
    }

    public final void a() {
        xpe xpeVar = this.a;
        removeCallbacks(xpeVar);
        int o = this.b.o();
        setText(o > 0 ? oo6.a0(null, null, 2131742379, bf5.c(o)) : oo6.M0(2131742378, null));
        if (o <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(xpeVar, 1000L);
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
