// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hwa extends FrameLayout {
    public final gwa a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ jwa e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwa(jwa jwaVar, Context context) {
        super(context);
        this.e = jwaVar;
        setVisibility(4);
        gwa gwaVar = new gwa(jwaVar, context, (byte) 1);
        this.a = gwaVar;
        addView(gwaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.M == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        gwa gwaVar;
        setVisibility(((!this.d || (gwaVar = this.e.M) == null) ? 4 : gwaVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
