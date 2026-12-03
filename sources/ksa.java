// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ksa extends FrameLayout {
    public final isa a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ osa e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ksa(osa osaVar, Context context) {
        super(context);
        this.e = osaVar;
        setVisibility(4);
        isa isaVar = new isa(osaVar, context, (byte) 1);
        this.a = isaVar;
        addView(isaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.M == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        isa isaVar;
        setVisibility(((!this.d || (isaVar = this.e.M) == null) ? 4 : isaVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
