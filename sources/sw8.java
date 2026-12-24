// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class sw8 extends FrameLayout {
    public float a;
    public final rw8 b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public boolean e;
    public boolean f;
    public float h;
    public float n;
    public TLRPC.Document r;
    public boolean s;
    public final /* synthetic */ fv8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw8(fv8 fv8Var, Context context) {
        super(context);
        this.w = fv8Var;
        this.f = true;
        rw8 rw8Var = new rw8(this, context);
        this.b = rw8Var;
        ImageReceiver imageReceiver = new ImageReceiver(rw8Var);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(rw8Var);
        this.d = imageReceiver2;
        imageReceiver.u0 = false;
        imageReceiver2.u0 = false;
        setClipChildren(false);
        addView(rw8Var, o6f.e(-1, -2, 21));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        boolean z4 = this.e;
        rw8 rw8Var = this.b;
        if (z4 != z2) {
            this.e = z2;
            if (!z3) {
                this.h = z2 ? 1.0f : 0.0f;
            }
            rw8Var.invalidate();
        }
        if (this.f != z) {
            this.f = z;
            if (!z3) {
                this.n = z ? 1.0f : 0.0f;
            }
            rw8Var.invalidate();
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
        int i3 = (int) (this.w.s3 * 0.6f);
        rw8 rw8Var = this.b;
        ViewGroup.LayoutParams layoutParams = rw8Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = rw8Var.getLayoutParams();
        int M = i3 - bm.M(16.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (i3 * 0.7f), TLObject.FLAG_30));
    }
}
