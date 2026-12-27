// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a5b extends FrameLayout {
    public final z4b a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ c5b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5b(c5b c5bVar, Context context) {
        super(context);
        this.e = c5bVar;
        setVisibility(4);
        z4b z4bVar = new z4b(c5bVar, context, (byte) 1);
        this.a = z4bVar;
        addView(z4bVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.P == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.P.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        z4b z4bVar;
        setVisibility(((!this.d || (z4bVar = this.e.P) == null) ? 4 : z4bVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
