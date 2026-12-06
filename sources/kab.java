// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kab extends FrameLayout {
    public gf0 a;
    public TLRPC.Document b;
    public Object c;
    public long d;
    public boolean e;
    public float f;
    public boolean h;
    public yr8 n;
    public boolean r;
    public boolean s;
    public nvb w;

    static {
        new AccelerateInterpolator(0.5f);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        gf0 gf0Var = this.a;
        if (view == gf0Var) {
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
                        gf0Var.setScaleX(f);
                        gf0Var.setScaleY(this.f);
                        gf0Var.invalidate();
                        invalidate();
                    }
                }
                f2 = (j2 / 400.0f) + this.f;
                this.f = f2;
                if (f2 > 1.0f) {
                    this.f = 1.0f;
                    gf0Var.setScaleX(f);
                    gf0Var.setScaleY(this.f);
                    gf0Var.invalidate();
                    invalidate();
                }
                f = f2;
                gf0Var.setScaleX(f);
                gf0Var.setScaleY(this.f);
                gf0Var.invalidate();
                invalidate();
            }
        }
        return drawChild;
    }

    public Object getParentObject() {
        return this.c;
    }

    public g97 getSendAnimationData() {
        gf0 gf0Var = this.a;
        ImageReceiver imageReceiver = gf0Var.getImageReceiver();
        if (!imageReceiver.E()) {
            return null;
        }
        g97 g97Var = new g97();
        gf0Var.getLocationInWindow(new int[2]);
        g97Var.a = imageReceiver.r() + r2[0];
        g97Var.b = imageReceiver.s() + r2[1];
        g97Var.c = imageReceiver.N0;
        return g97Var;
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
            StringBuilder l = f10.l(str, " ");
            l.append(fg6.M0(2131753921, null));
            accessibilityNodeInfo.setText(l.toString());
        } else {
            accessibilityNodeInfo.setText(fg6.M0(2131753921, null));
        }
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + ul.M(76.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(78.0f), TLObject.FLAG_30));
    }

    public void setClearsInputField(boolean z) {
        this.h = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        gf0 gf0Var = this.a;
        if ((gf0Var.getImageReceiver().f1 != 0) != z) {
            gf0Var.getImageReceiver().f1 = z ? 1 : 0;
            gf0Var.invalidate();
        }
        super.setPressed(z);
    }

    public void setScaled(boolean z) {
        this.e = z;
        this.d = System.currentTimeMillis();
        invalidate();
    }
}
