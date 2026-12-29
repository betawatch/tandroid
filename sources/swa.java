// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class swa extends FrameLayout {
    public final rwa a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ uwa e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public swa(uwa uwaVar, Context context) {
        super(context);
        this.e = uwaVar;
        setVisibility(4);
        rwa rwaVar = new rwa(uwaVar, context, (byte) 1);
        this.a = rwaVar;
        addView(rwaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.P == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.P.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        rwa rwaVar;
        setVisibility(((!this.d || (rwaVar = this.e.P) == null) ? 4 : rwaVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
