// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class mya extends FrameLayout {
    public final lya a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ oya e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mya(oya oyaVar, Context context) {
        super(context);
        this.e = oyaVar;
        setVisibility(4);
        lya lyaVar = new lya(oyaVar, context, (byte) 1);
        this.a = lyaVar;
        addView(lyaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.M == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        lya lyaVar;
        setVisibility(((!this.d || (lyaVar = this.e.M) == null) ? 4 : lyaVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
