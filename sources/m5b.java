// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m5b extends FrameLayout {
    public wf0 a;
    public TLRPC.Document b;
    public Object c;
    public long d;
    public boolean e;
    public float f;
    public boolean h;
    public lq8 n;
    public boolean r;
    public boolean s;
    public wue w;

    static {
        new AccelerateInterpolator(0.5f);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        wf0 wf0Var = this.a;
        if (view == wf0Var) {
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
                        wf0Var.setScaleX(f);
                        wf0Var.setScaleY(this.f);
                        wf0Var.invalidate();
                        invalidate();
                    }
                }
                f2 = (j2 / 400.0f) + this.f;
                this.f = f2;
                if (f2 > 1.0f) {
                    this.f = 1.0f;
                    wf0Var.setScaleX(f);
                    wf0Var.setScaleY(this.f);
                    wf0Var.invalidate();
                    invalidate();
                }
                f = f2;
                wf0Var.setScaleX(f);
                wf0Var.setScaleY(this.f);
                wf0Var.invalidate();
                invalidate();
            }
        }
        return drawChild;
    }

    public Object getParentObject() {
        return this.c;
    }

    public v77 getSendAnimationData() {
        wf0 wf0Var = this.a;
        ImageReceiver imageReceiver = wf0Var.getImageReceiver();
        if (!imageReceiver.D()) {
            return null;
        }
        v77 v77Var = new v77();
        wf0Var.getLocationInWindow(new int[2]);
        v77Var.a = imageReceiver.q() + r2[0];
        v77Var.b = imageReceiver.r() + r2[1];
        v77Var.c = imageReceiver.Q0;
        return v77Var;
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
            jvb jvbVar = this.b.attributes.get(i);
            if (jvbVar instanceof pvb) {
                String str2 = jvbVar.alt;
                str = (str2 == null || str2.length() <= 0) ? null : jvbVar.alt;
            }
        }
        if (str != null) {
            StringBuilder l = c50.l(str, " ");
            l.append(rf6.M0(2131753889, null));
            accessibilityNodeInfo.setText(l.toString());
        } else {
            accessibilityNodeInfo.setText(rf6.M0(2131753889, null));
        }
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + pm.M(76.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(78.0f), TLObject.FLAG_30));
    }

    public void setClearsInputField(boolean z) {
        this.h = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        wf0 wf0Var = this.a;
        if ((wf0Var.getImageReceiver().i1 != 0) != z) {
            wf0Var.getImageReceiver().i1 = z ? 1 : 0;
            wf0Var.invalidate();
        }
        super.setPressed(z);
    }

    public void setScaled(boolean z) {
        this.e = z;
        this.d = System.currentTimeMillis();
        invalidate();
    }
}
