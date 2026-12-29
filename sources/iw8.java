// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class iw8 extends FrameLayout {
    public float a;
    public final hw8 b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public boolean e;
    public boolean f;
    public float h;
    public float n;
    public TLRPC.Document r;
    public boolean s;
    public final /* synthetic */ xu8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw8(xu8 xu8Var, Context context) {
        super(context);
        this.w = xu8Var;
        this.f = true;
        hw8 hw8Var = new hw8(this, context);
        this.b = hw8Var;
        ImageReceiver imageReceiver = new ImageReceiver(hw8Var);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(hw8Var);
        this.d = imageReceiver2;
        imageReceiver.x0 = false;
        imageReceiver2.x0 = false;
        setClipChildren(false);
        addView(hw8Var, euh.e(-1, -2, 21));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        boolean z4 = this.e;
        hw8 hw8Var = this.b;
        if (z4 != z2) {
            this.e = z2;
            if (!z3) {
                this.h = z2 ? 1.0f : 0.0f;
            }
            hw8Var.invalidate();
        }
        if (this.f != z) {
            this.f = z;
            if (!z3) {
                this.n = z ? 1.0f : 0.0f;
            }
            hw8Var.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.H();
        this.d.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.J();
        this.d.J();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = (int) (this.w.v3 * 0.6f);
        hw8 hw8Var = this.b;
        ViewGroup.LayoutParams layoutParams = hw8Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = hw8Var.getLayoutParams();
        int M = i3 - nm.M(16.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (i3 * 0.7f), TLObject.FLAG_30));
    }
}
