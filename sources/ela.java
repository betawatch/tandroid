// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ela extends FrameLayout {
    public final dla a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ gla e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ela(gla glaVar, Context context) {
        super(context);
        this.e = glaVar;
        setVisibility(4);
        dla dlaVar = new dla(glaVar, context, (byte) 1);
        this.a = dlaVar;
        addView(dlaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.P == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.P.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        dla dlaVar;
        setVisibility(((!this.d || (dlaVar = this.e.P) == null) ? 4 : dlaVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
