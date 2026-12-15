// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lwa extends FrameLayout {
    public final kwa a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ nwa e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lwa(nwa nwaVar, Context context) {
        super(context);
        this.e = nwaVar;
        setVisibility(4);
        kwa kwaVar = new kwa(nwaVar, context, (byte) 1);
        this.a = kwaVar;
        addView(kwaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.M == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        kwa kwaVar;
        setVisibility(((!this.d || (kwaVar = this.e.M) == null) ? 4 : kwaVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
