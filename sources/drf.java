// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class drf extends TextView {
    public final zff a;
    public final /* synthetic */ bb5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public drf(Context context, bb5 bb5Var) {
        super(context);
        this.b = bb5Var;
        this.a = new zff(this, (byte) 21);
    }

    public final void a() {
        zff zffVar = this.a;
        removeCallbacks(zffVar);
        int o = this.b.o();
        setText(o > 0 ? fj6.a0(null, null, 2131742344, bb5.c(o)) : fj6.M0(2131742343, null));
        if (o <= 0 || !isAttachedToWindow()) {
            return;
        }
        postDelayed(zffVar, 1000L);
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
