// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h5b extends FrameLayout {
    public final g5b a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ j5b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5b(j5b j5bVar, Context context) {
        super(context);
        this.e = j5bVar;
        setVisibility(4);
        g5b g5bVar = new g5b(j5bVar, context, (byte) 1);
        this.a = g5bVar;
        addView(g5bVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.P == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.P.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        g5b g5bVar;
        setVisibility(((!this.d || (g5bVar = this.e.P) == null) ? 4 : g5bVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
