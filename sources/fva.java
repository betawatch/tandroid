// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fva extends FrameLayout {
    public final eva a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ hva e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fva(hva hvaVar, Context context) {
        super(context);
        this.e = hvaVar;
        setVisibility(4);
        eva evaVar = new eva(hvaVar, context, (byte) 1);
        this.a = evaVar;
        addView(evaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.M == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        eva evaVar;
        setVisibility(((!this.d || (evaVar = this.e.M) == null) ? 4 : evaVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
