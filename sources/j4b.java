// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class j4b extends FrameLayout {
    public final i4b a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ l4b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4b(l4b l4bVar, Context context) {
        super(context);
        this.e = l4bVar;
        setVisibility(4);
        i4b i4bVar = new i4b(l4bVar, context, (byte) 1);
        this.a = i4bVar;
        addView(i4bVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.P == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.P.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        i4b i4bVar;
        setVisibility(((!this.d || (i4bVar = this.e.P) == null) ? 4 : i4bVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
