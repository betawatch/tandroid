// default package

import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.MotionEvent;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class hm2 extends EditTextBoldCursor {
    public static final eua h2;
    public static final eua i2;
    public static final eua j2;
    public static final eua k2;
    public float Q1;
    public float R1;
    public float S1;
    public float T1;
    public xxa U1;
    public xxa V1;
    public xxa W1;
    public xxa X1;
    public boolean Y1;
    public float Z1;
    public float a2;
    public boolean b2;
    public Bitmap c2;
    public Canvas d2;
    public ValueAnimator e2;
    public ValueAnimator f2;
    public boolean g2;

    static {
        eua euaVar = new eua(new zx1((byte) 20), new zx1((byte) 21));
        euaVar.c = 100.0f;
        h2 = euaVar;
        eua euaVar2 = new eua(new zx1((byte) 22), new zx1((byte) 23));
        euaVar2.c = 100.0f;
        i2 = euaVar2;
        eua euaVar3 = new eua(new zx1((byte) 24), new zx1((byte) 25));
        euaVar3.c = 100.0f;
        j2 = euaVar3;
        eua euaVar4 = new eua(new zx1((byte) 26), new zx1((byte) 27));
        euaVar4.c = 100.0f;
        k2 = euaVar4;
    }

    public static void D(xxa xxaVar, float f) {
        yxa yxaVar = xxaVar.m;
        if (yxaVar == null || f != ((float) yxaVar.i)) {
            xxaVar.d();
            yxa yxaVar2 = new yxa(f);
            yxaVar2.b(400.0f);
            yxaVar2.a(1.0f);
            yxaVar2.i = f;
            xxaVar.m = yxaVar2;
            xxaVar.h();
        }
    }

    public final void B(float f) {
        D(this.V1, f * 100.0f);
    }

    public final void C(float f) {
        D(this.U1, f * 100.0f);
    }

    public final void E(float f) {
        D(this.W1, f * 100.0f);
        xxa xxaVar = this.X1;
        xxaVar.d();
        if (f == 0.0f) {
            this.T1 = 1.0f;
            return;
        }
        yxa k = mq1.k(1.0f, 500.0f, 0.75f);
        k.i = 100.0d;
        xxaVar.m = k;
        xxaVar.b = 100.0f;
        xxaVar.c = true;
        xxaVar.a = 4000.0f;
        xxaVar.h();
    }

    public final void F() {
        if (getMeasuredHeight() == 0 || getMeasuredWidth() == 0 || getLayout() == null) {
            return;
        }
        Bitmap bitmap = this.c2;
        if (bitmap == null || bitmap.getHeight() != getMeasuredHeight() || this.c2.getWidth() != getMeasuredWidth()) {
            Bitmap bitmap2 = this.c2;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.c2 = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            this.d2 = new Canvas(this.c2);
        }
        this.c2.eraseColor(0);
        StaticLayout staticLayout = new StaticLayout(getTransformationMethod().getTransformation(getText(), this), getLayout().getPaint(), (int) Math.ceil(getLayout().getPaint().measureText(r4, 0, r4.length())), Layout.Alignment.ALIGN_NORMAL, getLineSpacingMultiplier(), getLineSpacingExtra(), getIncludeFontPadding());
        this.d2.save();
        this.d2.translate((getMeasuredWidth() - staticLayout.getWidth()) / 2.0f, (getMeasuredHeight() - staticLayout.getHeight()) / 2.0f);
        staticLayout.draw(this.d2);
        this.d2.restore();
        this.a2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f2 = ofFloat;
        ofFloat.addUpdateListener(new ht1(this, (byte) 15));
        this.f2.setDuration(220L);
        this.f2.start();
    }

    public float getErrorProgress() {
        return this.R1;
    }

    public float getFocusedProgress() {
        return this.Q1;
    }

    public float getSuccessProgress() {
        return this.S1;
    }

    public float getSuccessScaleProgress() {
        return this.T1;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, rx3, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U1.d();
        this.V1.d();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (isFocused()) {
            return;
        }
        m();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ClipDescription primaryClipDescription;
        int i;
        if (motionEvent.getAction() == 0) {
            this.g2 = true;
            motionEvent.getX();
            motionEvent.getY();
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ul2 ul2Var = getParent() instanceof ul2 ? (ul2) getParent() : null;
            byte b = 0;
            if (motionEvent.getAction() == 1 && this.g2) {
                if (!isFocused() || ul2Var == null) {
                    requestFocus();
                } else {
                    ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService(ClipboardManager.class);
                    if (clipboardManager == null || clipboardManager.getPrimaryClipDescription() == null || (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) == null) {
                        return false;
                    }
                    primaryClipDescription.hasMimeType("text/plain");
                    ClipData.Item itemAt = clipboardManager.getPrimaryClip().getItemAt(0);
                    try {
                        i = Integer.parseInt((itemAt == null || itemAt.getText() == null) ? "" : itemAt.getText().toString());
                    } catch (Exception unused) {
                        i = -1;
                    }
                    if (i > 0) {
                        startActionMode(new gm2(this, b));
                    }
                }
                setSelection(0);
                if (this.Y1) {
                    nm.J3(this);
                }
            }
            this.g2 = false;
        }
        return this.g2;
    }

    @Override // android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        ((ViewGroup) getParent()).invalidate();
        return super.requestFocus(i, rect);
    }

    public void setShowSoftInputOnFocusCompat(boolean z) {
        this.Y1 = z;
        setShowSoftInputOnFocus(z);
    }
}
