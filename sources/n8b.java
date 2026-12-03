// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class n8b extends FrameLayout {
    public af0 a;
    public TLRPC.Document b;
    public Object c;
    public long d;
    public boolean e;
    public float f;
    public boolean h;
    public hq8 n;
    public boolean r;
    public boolean s;
    public rtb w;

    static {
        new AccelerateInterpolator(0.5f);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        af0 af0Var = this.a;
        if (view == af0Var) {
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
                        af0Var.setScaleX(f);
                        af0Var.setScaleY(this.f);
                        af0Var.invalidate();
                        invalidate();
                    }
                }
                f2 = (j2 / 400.0f) + this.f;
                this.f = f2;
                if (f2 > 1.0f) {
                    this.f = 1.0f;
                    af0Var.setScaleX(f);
                    af0Var.setScaleY(this.f);
                    af0Var.invalidate();
                    invalidate();
                }
                f = f2;
                af0Var.setScaleX(f);
                af0Var.setScaleY(this.f);
                af0Var.invalidate();
                invalidate();
            }
        }
        return drawChild;
    }

    public Object getParentObject() {
        return this.c;
    }

    public o87 getSendAnimationData() {
        af0 af0Var = this.a;
        ImageReceiver imageReceiver = af0Var.getImageReceiver();
        if (!imageReceiver.E()) {
            return null;
        }
        o87 o87Var = new o87();
        af0Var.getLocationInWindow(new int[2]);
        o87Var.a = imageReceiver.r() + r2[0];
        o87Var.b = imageReceiver.s() + r2[1];
        o87Var.c = imageReceiver.N0;
        return o87Var;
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
            StringBuilder l = z00.l(str, " ");
            l.append(of6.M0(2131753921, null));
            accessibilityNodeInfo.setText(l.toString());
        } else {
            accessibilityNodeInfo.setText(of6.M0(2131753921, null));
        }
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + ol.M(76.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(78.0f), TLObject.FLAG_30));
    }

    public void setClearsInputField(boolean z) {
        this.h = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        af0 af0Var = this.a;
        if ((af0Var.getImageReceiver().f1 != 0) != z) {
            af0Var.getImageReceiver().f1 = z ? 1 : 0;
            af0Var.invalidate();
        }
        super.setPressed(z);
    }

    public void setScaled(boolean z) {
        this.e = z;
        this.d = System.currentTimeMillis();
        invalidate();
    }
}
