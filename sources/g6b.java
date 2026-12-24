// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g6b extends FrameLayout {
    public final f6b a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ i6b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6b(i6b i6bVar, Context context) {
        super(context);
        this.e = i6bVar;
        setVisibility(4);
        f6b f6bVar = new f6b(i6bVar, context, (byte) 1);
        this.a = f6bVar;
        addView(f6bVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.P == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.P.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        f6b f6bVar;
        setVisibility(((!this.d || (f6bVar = this.e.P) == null) ? 4 : f6bVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
