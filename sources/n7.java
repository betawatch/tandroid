// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n7 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(Context context) {
        super(context);
        this.Q1 = (byte) 12;
        this.R1 = new b73((byte) 13);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, x04, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.Q1) {
            case 12:
                b73 b73Var = (b73) this.R1;
                if (length() != 0) {
                    canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), j38.d4, 31);
                    super.onDraw(canvas);
                    RectF rectF = cn.P;
                    rectF.set(getScrollX(), 0.0f, cn.M(12.0f) + getScrollX(), getHeight());
                    b73Var.l(canvas, rectF, 0, 1.0f);
                    rectF.set((getWidth() + getScrollX()) - cn.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                    b73Var.l(canvas, rectF, 2, 1.0f);
                    canvas.restore();
                    break;
                } else {
                    super.onDraw(canvas);
                    break;
                }
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.Q1;
        Object obj = this.R1;
        switch (b) {
            case 2:
                super.onFocusChanged(z, i, rect);
                if (!z) {
                    cn.x1(((w34) obj).e);
                    break;
                }
                break;
            case 5:
                super.onFocusChanged(z, i, rect);
                za8 za8Var = (za8) obj;
                float f = (z || isFocused()) ? 1.0f : 0.0f;
                za8Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.Q1) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) getText());
                yd2 yd2Var = (yd2) this.R1;
                sd2 sd2Var = yd2Var.h;
                if (sd2Var != null && sd2Var.getTextView() != null && !TextUtils.isEmpty(yd2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(yd2Var.h.getTextView().getText());
                }
                accessibilityNodeInfo.setText(sb);
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        byte b = this.Q1;
        Object obj = this.R1;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (i != 67 || t7Var.e.length() != 0 || ((t7Var.h.getVisibility() != 0 || t7Var.h.length() <= 0) && !t7Var.s())) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!t7Var.s()) {
                    t7Var.s.callOnClick();
                    return true;
                }
                nq4 nq4Var = (nq4) y50.g(1, t7Var.k0);
                p7 p7Var = t7Var.L;
                if (p7Var != null) {
                    p7Var.j(nq4Var);
                }
                t7Var.J(nq4Var);
                return true;
            case 3:
                oz4 oz4Var = (oz4) obj;
                if (i != 67 || oz4Var.r.length() != 0 || !oz4Var.e()) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!oz4Var.e()) {
                    return true;
                }
                nq4 nq4Var2 = (nq4) y50.g(1, oz4Var.K);
                nz4 nz4Var = oz4Var.M;
                if (nz4Var != null) {
                    ((kp3) nz4Var).a(nq4Var2);
                }
                oz4Var.g(nq4Var2);
                return true;
            case 7:
                v4b v4bVar = (v4b) obj;
                if (i == 67 && length() == 0 && v4bVar.K()) {
                    v4bVar.V();
                    return true;
                }
                if (i != 67 || length() != 0 || !v4bVar.P()) {
                    return super.onKeyDown(i, keyEvent);
                }
                v4bVar.u();
                return true;
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Q1) {
            case 0:
                super.onMeasure(i, i2);
                setMeasuredDimension(cn.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
                break;
            case 3:
                super.onMeasure(i, i2);
                setPivotX(getPaddingLeft());
                setPivotY(getMeasuredHeight() / 2.0f);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, x04, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.Q1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                k02 k02Var = ((nbd) this.R1).b;
                if (k02Var != null) {
                    ChatActivityEnterView chatActivityEnterView = k02Var.a;
                    float f = ChatActivityEnterView.s9;
                    chatActivityEnterView.S2();
                    break;
                }
                break;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                break;
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        switch (this.Q1) {
            case 4:
                if (i == 16908322 || i == 16908337) {
                    ((ft6) this.R1).H = true;
                    postDelayed(new xs3(this, (byte) 27), 1000L);
                }
                break;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.Q1;
        Object obj = this.R1;
        switch (b) {
            case 0:
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (motionEvent.getAction() == 1 && !cn.I3(this)) {
                    clearFocus();
                    requestFocus();
                    break;
                }
                break;
            case 2:
                n7 n7Var = ((w34) obj).e;
                if (!n7Var.isEnabled()) {
                    break;
                } else {
                    if (motionEvent.getAction() == 0) {
                        n7Var.requestFocus();
                        cn.I3(n7Var);
                    }
                    break;
                }
            case 6:
                ola olaVar = (ola) obj;
                lp5 lp5Var = olaVar.f;
                if (lp5Var != null) {
                    lp5Var.a();
                    olaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !cn.I3(this)) {
                    olaVar.fullScroll(j38.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 8:
                ttb ttbVar = (ttb) obj;
                lp5 lp5Var2 = ttbVar.f;
                if (lp5Var2 != null) {
                    lp5Var2.a();
                    ttbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !cn.I3(this)) {
                    ttbVar.fullScroll(j38.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                lp5 lp5Var3 = usersSelectActivity.U;
                if (lp5Var3 != null) {
                    lp5Var3.a();
                    usersSelectActivity.U = null;
                }
                if (motionEvent.getAction() == 0 && !cn.I3(this)) {
                    clearFocus();
                    requestFocus();
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        switch (this.Q1) {
            case 10:
                Layout layout = getLayout();
                vad vadVar = ((ebd) this.R1).R;
                if (i2 != 0 && layout != null && vadVar != null) {
                    float maxTextHeight = vadVar.getMaxTextHeight();
                    if (maxTextHeight > 0.0f && layout.getHeight() <= maxTextHeight + 1.0f) {
                        i2 = 0;
                    }
                }
                super.scrollTo(i, i2);
                break;
            default:
                super.scrollTo(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n7(byte b, Context context, Object obj) {
        super(context);
        this.Q1 = b;
        this.R1 = obj;
    }
}
