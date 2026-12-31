// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class aqa extends FrameLayout {
    public final zpa a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ cqa e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aqa(cqa cqaVar, Context context) {
        super(context);
        this.e = cqaVar;
        setVisibility(4);
        zpa zpaVar = new zpa(cqaVar, context, (byte) 1);
        this.a = zpaVar;
        addView(zpaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.P == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.P.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        zpa zpaVar;
        setVisibility(((!this.d || (zpaVar = this.e.P) == null) ? 4 : zpaVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
