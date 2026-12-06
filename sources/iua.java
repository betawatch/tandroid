// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class iua extends FrameLayout {
    public final hua a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ kua e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iua(kua kuaVar, Context context) {
        super(context);
        this.e = kuaVar;
        setVisibility(4);
        hua huaVar = new hua(kuaVar, context, (byte) 1);
        this.a = huaVar;
        addView(huaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.M == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        hua huaVar;
        setVisibility(((!this.d || (huaVar = this.e.M) == null) ? 4 : huaVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
