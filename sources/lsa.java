// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class lsa extends FrameLayout {
    public final jsa a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ psa e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lsa(psa psaVar, Context context) {
        super(context);
        this.e = psaVar;
        setVisibility(4);
        jsa jsaVar = new jsa(psaVar, context, (byte) 1);
        this.a = jsaVar;
        addView(jsaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.M == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        jsa jsaVar;
        setVisibility(((!this.d || (jsaVar = this.e.M) == null) ? 4 : jsaVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
