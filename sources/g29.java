// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g29 extends FrameLayout {
    public float a;
    public final f29 b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public boolean e;
    public boolean f;
    public float h;
    public float n;
    public TLRPC.Document r;
    public boolean s;
    public final /* synthetic */ u09 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g29(u09 u09Var, Context context) {
        super(context);
        this.w = u09Var;
        this.f = true;
        f29 f29Var = new f29(this, context);
        this.b = f29Var;
        ImageReceiver imageReceiver = new ImageReceiver(f29Var);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(f29Var);
        this.d = imageReceiver2;
        imageReceiver.x0 = false;
        imageReceiver2.x0 = false;
        setClipChildren(false);
        addView(f29Var, eff.e(-1, -2, 21));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        boolean z4 = this.e;
        f29 f29Var = this.b;
        if (z4 != z2) {
            this.e = z2;
            if (!z3) {
                this.h = z2 ? 1.0f : 0.0f;
            }
            f29Var.invalidate();
        }
        if (this.f != z) {
            this.f = z;
            if (!z3) {
                this.n = z ? 1.0f : 0.0f;
            }
            f29Var.invalidate();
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
        f29 f29Var = this.b;
        ViewGroup.LayoutParams layoutParams = f29Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = f29Var.getLayoutParams();
        int M = i3 - cn.M(16.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (i3 * 0.7f), TLObject.FLAG_30));
    }
}
