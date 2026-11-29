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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l7 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final Object O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(Context context) {
        super(context);
        this.N1 = (byte) 12;
        this.O1 = new wn3((byte) 8);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, kv3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.N1) {
            case 12:
                wn3 wn3Var = (wn3) this.O1;
                if (length() != 0) {
                    canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), op7.d4, 31);
                    super.onDraw(canvas);
                    RectF rectF = hm.P;
                    rectF.set(getScrollX(), 0.0f, hm.L(12.0f) + getScrollX(), getHeight());
                    wn3Var.r(canvas, rectF, 0, 1.0f);
                    rectF.set((getWidth() + getScrollX()) - hm.L(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                    wn3Var.r(canvas, rectF, 2, 1.0f);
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
        byte b = this.N1;
        Object obj = this.O1;
        switch (b) {
            case 2:
                super.onFocusChanged(z, i, rect);
                if (!z) {
                    hm.t1(((yx3) obj).e);
                    break;
                }
                break;
            case 5:
                super.onFocusChanged(z, i, rect);
                ow7 ow7Var = (ow7) obj;
                float f = (z || isFocused()) ? 1.0f : 0.0f;
                ow7Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.N1) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) getText());
                ya2 ya2Var = (ya2) this.O1;
                sa2 sa2Var = ya2Var.h;
                if (sa2Var != null && sa2Var.getTextView() != null && !TextUtils.isEmpty(ya2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(ya2Var.h.getTextView().getText());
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
        byte b = this.N1;
        Object obj = this.O1;
        switch (b) {
            case 0:
                r7 r7Var = (r7) obj;
                if (i != 67 || r7Var.e.length() != 0 || ((r7Var.h.getVisibility() != 0 || r7Var.h.length() <= 0) && !r7Var.s())) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!r7Var.s()) {
                    r7Var.s.callOnClick();
                    return true;
                }
                vi4 vi4Var = (vi4) b10.g(1, r7Var.h0);
                n7 n7Var = r7Var.I;
                if (n7Var != null) {
                    n7Var.j(vi4Var);
                }
                r7Var.J(vi4Var);
                return true;
            case 3:
                tr4 tr4Var = (tr4) obj;
                if (i != 67 || tr4Var.r.length() != 0 || !tr4Var.e()) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!tr4Var.e()) {
                    return true;
                }
                vi4 vi4Var2 = (vi4) b10.g(1, tr4Var.H);
                sr4 sr4Var = tr4Var.J;
                if (sr4Var != null) {
                    ((ek3) sr4Var).a(vi4Var2);
                }
                tr4Var.g(vi4Var2);
                return true;
            case 7:
                eoa eoaVar = (eoa) obj;
                if (i != 67 || length() != 0 || !eoaVar.D()) {
                    return super.onKeyDown(i, keyEvent);
                }
                eoaVar.o();
                return true;
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.N1) {
            case 0:
                super.onMeasure(i, i2);
                setMeasuredDimension(hm.L(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, kv3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.N1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                hy1 hy1Var = ((frc) this.O1).b;
                if (hy1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = hy1Var.a;
                    int i4 = ChatActivityEnterView.f8;
                    chatActivityEnterView.Q2();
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
        switch (this.N1) {
            case 4:
                if (i == 16908322 || i == 16908337) {
                    ((th6) this.O1).E = true;
                    postDelayed(new qn3(this, (byte) 28), 1000L);
                }
                break;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.N1;
        Object obj = this.O1;
        switch (b) {
            case 0:
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (motionEvent.getAction() == 1 && !hm.E3(this)) {
                    clearFocus();
                    requestFocus();
                    break;
                }
                break;
            case 2:
                l7 l7Var = ((yx3) obj).e;
                if (!l7Var.isEnabled()) {
                    break;
                } else {
                    if (motionEvent.getAction() == 0) {
                        l7Var.requestFocus();
                        hm.E3(l7Var);
                    }
                    break;
                }
            case 6:
                t5a t5aVar = (t5a) obj;
                te5 te5Var = t5aVar.f;
                if (te5Var != null) {
                    te5Var.a();
                    t5aVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !hm.E3(this)) {
                    t5aVar.fullScroll(op7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 8:
                tcb tcbVar = (tcb) obj;
                te5 te5Var2 = tcbVar.f;
                if (te5Var2 != null) {
                    te5Var2.a();
                    tcbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !hm.E3(this)) {
                    tcbVar.fullScroll(op7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                te5 te5Var3 = usersSelectActivity.R;
                if (te5Var3 != null) {
                    te5Var3.a();
                    usersSelectActivity.R = null;
                }
                if (motionEvent.getAction() == 0 && !hm.E3(this)) {
                    clearFocus();
                    requestFocus();
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        switch (this.N1) {
            case 10:
                Layout layout = getLayout();
                oqc oqcVar = ((wqc) this.O1).L;
                if (i2 != 0 && layout != null && oqcVar != null) {
                    float maxTextHeight = oqcVar.getMaxTextHeight();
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
    public /* synthetic */ l7(byte b, Context context, Object obj) {
        super(context);
        this.N1 = b;
        this.O1 = obj;
    }
}
