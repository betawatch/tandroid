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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class rl2 extends EditTextBoldCursor {
    public static final ara e2;
    public static final ara f2;
    public static final ara g2;
    public static final ara h2;
    public float N1;
    public float O1;
    public float P1;
    public float Q1;
    public tua R1;
    public tua S1;
    public tua T1;
    public tua U1;
    public boolean V1;
    public float W1;
    public float X1;
    public boolean Y1;
    public Bitmap Z1;
    public Canvas a2;
    public ValueAnimator b2;
    public ValueAnimator c2;
    public boolean d2;

    static {
        ara araVar = new ara(new x22((byte) 17), new x22((byte) 18));
        araVar.c = 100.0f;
        e2 = araVar;
        ara araVar2 = new ara(new x22((byte) 19), new x22((byte) 20));
        araVar2.c = 100.0f;
        f2 = araVar2;
        ara araVar3 = new ara(new x22((byte) 21), new x22((byte) 22));
        araVar3.c = 100.0f;
        g2 = araVar3;
        ara araVar4 = new ara(new x22((byte) 23), new x22((byte) 24));
        araVar4.c = 100.0f;
        h2 = araVar4;
    }

    public static void C(tua tuaVar, float f) {
        uua uuaVar = tuaVar.m;
        if (uuaVar == null || f != ((float) uuaVar.i)) {
            tuaVar.d();
            uua uuaVar2 = new uua(f);
            uuaVar2.b(400.0f);
            uuaVar2.a(1.0f);
            uuaVar2.i = f;
            tuaVar.m = uuaVar2;
            tuaVar.h();
        }
    }

    public final void A(float f) {
        C(this.S1, f * 100.0f);
    }

    public final void B(float f) {
        C(this.R1, f * 100.0f);
    }

    public final void D(float f) {
        C(this.T1, f * 100.0f);
        tua tuaVar = this.U1;
        tuaVar.d();
        if (f == 0.0f) {
            this.Q1 = 1.0f;
            return;
        }
        uua j = pp1.j(1.0f, 500.0f, 0.75f);
        j.i = 100.0d;
        tuaVar.m = j;
        tuaVar.b = 100.0f;
        tuaVar.c = true;
        tuaVar.a = 4000.0f;
        tuaVar.h();
    }

    public final void E() {
        if (getMeasuredHeight() == 0 || getMeasuredWidth() == 0 || getLayout() == null) {
            return;
        }
        Bitmap bitmap = this.Z1;
        if (bitmap == null || bitmap.getHeight() != getMeasuredHeight() || this.Z1.getWidth() != getMeasuredWidth()) {
            Bitmap bitmap2 = this.Z1;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.Z1 = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            this.a2 = new Canvas(this.Z1);
        }
        this.Z1.eraseColor(0);
        StaticLayout staticLayout = new StaticLayout(getTransformationMethod().getTransformation(getText(), this), getLayout().getPaint(), (int) Math.ceil(getLayout().getPaint().measureText(r4, 0, r4.length())), Layout.Alignment.ALIGN_NORMAL, getLineSpacingMultiplier(), getLineSpacingExtra(), getIncludeFontPadding());
        this.a2.save();
        this.a2.translate((getMeasuredWidth() - staticLayout.getWidth()) / 2.0f, (getMeasuredHeight() - staticLayout.getHeight()) / 2.0f);
        staticLayout.draw(this.a2);
        this.a2.restore();
        this.X1 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.c2 = ofFloat;
        ofFloat.addUpdateListener(new ts1(this, (byte) 14));
        this.c2.setDuration(220L);
        this.c2.start();
    }

    public float getErrorProgress() {
        return this.O1;
    }

    public float getFocusedProgress() {
        return this.N1;
    }

    public float getSuccessProgress() {
        return this.P1;
    }

    public float getSuccessScaleProgress() {
        return this.Q1;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, kv3, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.R1.d();
        this.S1.d();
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
            this.d2 = true;
            motionEvent.getX();
            motionEvent.getY();
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            dl2 dl2Var = getParent() instanceof dl2 ? (dl2) getParent() : null;
            byte b = 0;
            if (motionEvent.getAction() == 1 && this.d2) {
                if (!isFocused() || dl2Var == null) {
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
                        startActionMode(new ql2(this, b));
                    }
                }
                setSelection(0);
                if (this.V1) {
                    gl.F3(this);
                }
            }
            this.d2 = false;
        }
        return this.d2;
    }

    @Override // android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        ((ViewGroup) getParent()).invalidate();
        return super.requestFocus(i, rect);
    }

    public void setShowSoftInputOnFocusCompat(boolean z) {
        this.V1 = z;
        setShowSoftInputOnFocus(z);
    }
}
