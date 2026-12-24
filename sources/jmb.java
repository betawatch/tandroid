// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jmb extends FrameLayout {
    public yg0 a;
    public TLRPC.Document b;
    public Object c;
    public long d;
    public boolean e;
    public float f;
    public boolean h;
    public e29 n;
    public boolean r;
    public boolean s;
    public h8c w;

    static {
        new AccelerateInterpolator(0.5f);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        yg0 yg0Var = this.a;
        if (view == yg0Var) {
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
                        yg0Var.setScaleX(f);
                        yg0Var.setScaleY(this.f);
                        yg0Var.invalidate();
                        invalidate();
                    }
                }
                f2 = (j2 / 400.0f) + this.f;
                this.f = f2;
                if (f2 > 1.0f) {
                    this.f = 1.0f;
                    yg0Var.setScaleX(f);
                    yg0Var.setScaleY(this.f);
                    yg0Var.invalidate();
                    invalidate();
                }
                f = f2;
                yg0Var.setScaleX(f);
                yg0Var.setScaleY(this.f);
                yg0Var.invalidate();
                invalidate();
            }
        }
        return drawChild;
    }

    public Object getParentObject() {
        return this.c;
    }

    public bi7 getSendAnimationData() {
        yg0 yg0Var = this.a;
        ImageReceiver imageReceiver = yg0Var.getImageReceiver();
        if (!imageReceiver.D()) {
            return null;
        }
        bi7 bi7Var = new bi7();
        yg0Var.getLocationInWindow(new int[2]);
        bi7Var.a = imageReceiver.q() + r2[0];
        bi7Var.b = imageReceiver.r() + r2[1];
        bi7Var.c = imageReceiver.Q0;
        return bi7Var;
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
            TLRPC.DocumentAttribute documentAttribute = this.b.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                String str2 = documentAttribute.alt;
                str = (str2 == null || str2.length() <= 0) ? null : documentAttribute.alt;
            }
        }
        if (str != null) {
            StringBuilder l = y50.l(str, " ");
            l.append(xo6.M0(2131753889, null));
            accessibilityNodeInfo.setText(l.toString());
        } else {
            accessibilityNodeInfo.setText(xo6.M0(2131753889, null));
        }
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + cn.M(76.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(78.0f), TLObject.FLAG_30));
    }

    public void setClearsInputField(boolean z) {
        this.h = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        yg0 yg0Var = this.a;
        if ((yg0Var.getImageReceiver().i1 != 0) != z) {
            yg0Var.getImageReceiver().i1 = z ? 1 : 0;
            yg0Var.invalidate();
        }
        super.setPressed(z);
    }

    public void setScaled(boolean z) {
        this.e = z;
        this.d = System.currentTimeMillis();
        invalidate();
    }
}
