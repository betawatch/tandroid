// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nwa extends FrameLayout {
    public final mwa a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ pwa e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nwa(pwa pwaVar, Context context) {
        super(context);
        this.e = pwaVar;
        setVisibility(4);
        mwa mwaVar = new mwa(pwaVar, context, (byte) 1);
        this.a = mwaVar;
        addView(mwaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.M == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        mwa mwaVar;
        setVisibility(((!this.d || (mwaVar = this.e.M) == null) ? 4 : mwaVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
