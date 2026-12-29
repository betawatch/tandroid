// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ncb extends FrameLayout {
    public cg0 a;
    public TLRPC.Document b;
    public Object c;
    public long d;
    public boolean e;
    public float f;
    public boolean h;
    public iv8 n;
    public boolean r;
    public boolean s;
    public ule w;

    static {
        new AccelerateInterpolator(0.5f);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        cg0 cg0Var = this.a;
        if (view == cg0Var) {
            boolean z = this.e;
            float f = 1.0f;
            float f2 = 0.8f;
            if ((z && this.f != 0.8f) || (!z && this.f != 1.0f)) {
                long currentTimeMillis = System.currentTimeMillis();
                long j2 = currentTimeMillis - this.d;
                this.d = currentTimeMillis;
                if (this.e) {
                    float f3 = this.f;
                    if (f3 != 0.8f) {
                        f = f3 - (j2 / 400.0f);
                        this.f = f;
                        if (f < 0.8f) {
                            this.f = 0.8f;
                            f = f2;
                        }
                        cg0Var.setScaleX(f);
                        cg0Var.setScaleY(this.f);
                        cg0Var.invalidate();
                        invalidate();
                    }
                }
                f2 = (j2 / 400.0f) + this.f;
                this.f = f2;
                if (f2 > 1.0f) {
                    this.f = 1.0f;
                    cg0Var.setScaleX(f);
                    cg0Var.setScaleY(this.f);
                    cg0Var.invalidate();
                    invalidate();
                }
                f = f2;
                cg0Var.setScaleX(f);
                cg0Var.setScaleY(this.f);
                cg0Var.invalidate();
                invalidate();
            }
        }
        return drawChild;
    }

    public Object getParentObject() {
        return this.c;
    }

    public yb7 getSendAnimationData() {
        cg0 cg0Var = this.a;
        ImageReceiver imageReceiver = cg0Var.getImageReceiver();
        if (!imageReceiver.D()) {
            return null;
        }
        yb7 yb7Var = new yb7();
        cg0Var.getLocationInWindow(new int[2]);
        yb7Var.a = imageReceiver.q() + r2[0];
        yb7Var.b = imageReceiver.r() + r2[1];
        yb7Var.c = imageReceiver.Q0;
        return yb7Var;
    }

    public TLRPC.Document getSticker() {
        return this.b;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.b == null) {
            return;
        }
        String str = null;
        for (int i = 0; i < this.b.attributes.size(); i++) {
            u0c u0cVar = this.b.attributes.get(i);
            if (u0cVar instanceof a1c) {
                String str2 = u0cVar.alt;
                str = (str2 == null || str2.length() <= 0) ? null : u0cVar.alt;
            }
        }
        if (str != null) {
            StringBuilder l = h50.l(str, " ");
            l.append(fj6.M0(2131753889, null));
            accessibilityNodeInfo.setText(l.toString());
        } else {
            accessibilityNodeInfo.setText(fj6.M0(2131753889, null));
        }
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + nm.M(76.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(78.0f), TLObject.FLAG_30));
    }

    public void setClearsInputField(boolean z) {
        this.h = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        cg0 cg0Var = this.a;
        if ((cg0Var.getImageReceiver().i1 != 0) != z) {
            cg0Var.getImageReceiver().i1 = z ? 1 : 0;
            cg0Var.invalidate();
        }
        super.setPressed(z);
    }

    public void setScaled(boolean z) {
        this.e = z;
        this.d = System.currentTimeMillis();
        invalidate();
    }
}
