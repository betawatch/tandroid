// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kwa extends FrameLayout {
    public final jwa a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ mwa e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kwa(mwa mwaVar, Context context) {
        super(context);
        this.e = mwaVar;
        setVisibility(4);
        jwa jwaVar = new jwa(mwaVar, context, (byte) 1);
        this.a = jwaVar;
        addView(jwaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.M == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        jwa jwaVar;
        setVisibility(((!this.d || (jwaVar = this.e.M) == null) ? 4 : jwaVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
