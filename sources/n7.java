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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class n7 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final Object O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(Context context) {
        super(context);
        this.N1 = (byte) 12;
        this.O1 = new jp3((byte) 8);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, zw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.N1) {
            case 12:
                jp3 jp3Var = (jp3) this.O1;
                if (length() != 0) {
                    canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), ov7.d4, 31);
                    super.onDraw(canvas);
                    RectF rectF = bm.P;
                    rectF.set(getScrollX(), 0.0f, bm.M(12.0f) + getScrollX(), getHeight());
                    jp3Var.q(canvas, rectF, 0, 1.0f);
                    rectF.set((getWidth() + getScrollX()) - bm.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                    jp3Var.q(canvas, rectF, 2, 1.0f);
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
                    bm.w1(((rz3) obj).e);
                    break;
                }
                break;
            case 5:
                super.onFocusChanged(z, i, rect);
                s28 s28Var = (s28) obj;
                float f = (z || isFocused()) ? 1.0f : 0.0f;
                s28Var.b(f, f, true);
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
                ub2 ub2Var = (ub2) this.O1;
                ob2 ob2Var = ub2Var.h;
                if (ob2Var != null && ob2Var.getTextView() != null && !TextUtils.isEmpty(ub2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(ub2Var.h.getTextView().getText());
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
                t7 t7Var = (t7) obj;
                if (i != 67 || t7Var.e.length() != 0 || ((t7Var.h.getVisibility() != 0 || t7Var.h.length() <= 0) && !t7Var.s())) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!t7Var.s()) {
                    t7Var.s.callOnClick();
                    return true;
                }
                nl4 nl4Var = (nl4) o40.h(1, t7Var.h0);
                p7 p7Var = t7Var.I;
                if (p7Var != null) {
                    p7Var.j(nl4Var);
                }
                t7Var.J(nl4Var);
                return true;
            case 3:
                mu4 mu4Var = (mu4) obj;
                if (i != 67 || mu4Var.r.length() != 0 || !mu4Var.e()) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!mu4Var.e()) {
                    return true;
                }
                nl4 nl4Var2 = (nl4) o40.h(1, mu4Var.H);
                lu4 lu4Var = mu4Var.J;
                if (lu4Var != null) {
                    ((rl3) lu4Var).a(nl4Var2);
                }
                mu4Var.g(nl4Var2);
                return true;
            case 7:
                yua yuaVar = (yua) obj;
                if (i == 67 && length() == 0 && yuaVar.K()) {
                    yuaVar.V();
                    return true;
                }
                if (i != 67 || length() != 0 || !yuaVar.P()) {
                    return super.onKeyDown(i, keyEvent);
                }
                yuaVar.t();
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
                setMeasuredDimension(bm.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, zw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.N1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                oy1 oy1Var = ((fyc) this.O1).b;
                if (oy1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = oy1Var.a;
                    int i4 = ChatActivityEnterView.U7;
                    chatActivityEnterView.J2();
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
                    ((km6) this.O1).E = true;
                    postDelayed(new cp3(this, (byte) 28), 1000L);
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
                if (motionEvent.getAction() == 1 && !bm.H3(this)) {
                    clearFocus();
                    requestFocus();
                    break;
                }
                break;
            case 2:
                n7 n7Var = ((rz3) obj).e;
                if (!n7Var.isEnabled()) {
                    break;
                } else {
                    if (motionEvent.getAction() == 0) {
                        n7Var.requestFocus();
                        bm.H3(n7Var);
                    }
                    break;
                }
            case 6:
                wba wbaVar = (wba) obj;
                gj5 gj5Var = wbaVar.f;
                if (gj5Var != null) {
                    gj5Var.a();
                    wbaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !bm.H3(this)) {
                    wbaVar.fullScroll(ov7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 8:
                ojb ojbVar = (ojb) obj;
                gj5 gj5Var2 = ojbVar.f;
                if (gj5Var2 != null) {
                    gj5Var2.a();
                    ojbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !bm.H3(this)) {
                    ojbVar.fullScroll(ov7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                gj5 gj5Var3 = usersSelectActivity.R;
                if (gj5Var3 != null) {
                    gj5Var3.a();
                    usersSelectActivity.R = null;
                }
                if (motionEvent.getAction() == 0 && !bm.H3(this)) {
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
                nxc nxcVar = ((wxc) this.O1).L;
                if (i2 != 0 && layout != null && nxcVar != null) {
                    float maxTextHeight = nxcVar.getMaxTextHeight();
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
        this.N1 = b;
        this.O1 = obj;
    }
}
