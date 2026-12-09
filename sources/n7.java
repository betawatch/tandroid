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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class n7 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final Object O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(Context context) {
        super(context);
        this.N1 = (byte) 12;
        this.O1 = new xo3((byte) 8);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, ow3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.N1) {
            case 12:
                xo3 xo3Var = (xo3) this.O1;
                if (length() != 0) {
                    canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), dv7.d4, 31);
                    super.onDraw(canvas);
                    RectF rectF = bm.P;
                    rectF.set(getScrollX(), 0.0f, bm.M(12.0f) + getScrollX(), getHeight());
                    xo3Var.r(canvas, rectF, 0, 1.0f);
                    rectF.set((getWidth() + getScrollX()) - bm.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                    xo3Var.r(canvas, rectF, 2, 1.0f);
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
                    bm.w1(((fz3) obj).e);
                    break;
                }
                break;
            case 5:
                super.onFocusChanged(z, i, rect);
                b28 b28Var = (b28) obj;
                float f = (z || isFocused()) ? 1.0f : 0.0f;
                b28Var.b(f, f, true);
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
                tb2 tb2Var = (tb2) this.O1;
                nb2 nb2Var = tb2Var.h;
                if (nb2Var != null && nb2Var.getTextView() != null && !TextUtils.isEmpty(tb2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(tb2Var.h.getTextView().getText());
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
                bl4 bl4Var = (bl4) k10.g(1, t7Var.h0);
                p7 p7Var = t7Var.I;
                if (p7Var != null) {
                    p7Var.j(bl4Var);
                }
                t7Var.J(bl4Var);
                return true;
            case 3:
                bu4 bu4Var = (bu4) obj;
                if (i != 67 || bu4Var.r.length() != 0 || !bu4Var.e()) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!bu4Var.e()) {
                    return true;
                }
                bl4 bl4Var2 = (bl4) k10.g(1, bu4Var.H);
                au4 au4Var = bu4Var.J;
                if (au4Var != null) {
                    ((fl3) au4Var).a(bl4Var2);
                }
                bu4Var.g(bl4Var2);
                return true;
            case 7:
                xta xtaVar = (xta) obj;
                if (i == 67 && length() == 0 && xtaVar.K()) {
                    xtaVar.W();
                    return true;
                }
                if (i != 67 || length() != 0 || !xtaVar.P()) {
                    return super.onKeyDown(i, keyEvent);
                }
                xtaVar.u();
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, ow3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.N1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                sy1 sy1Var = ((vwc) this.O1).b;
                if (sy1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = sy1Var.a;
                    int i4 = ChatActivityEnterView.W7;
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
                    ((pl6) this.O1).E = true;
                    postDelayed(new qo3(this, (byte) 29), 1000L);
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
                n7 n7Var = ((fz3) obj).e;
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
                zaa zaaVar = (zaa) obj;
                mi5 mi5Var = zaaVar.f;
                if (mi5Var != null) {
                    mi5Var.a();
                    zaaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !bm.H3(this)) {
                    zaaVar.fullScroll(dv7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 8:
                hib hibVar = (hib) obj;
                mi5 mi5Var2 = hibVar.f;
                if (mi5Var2 != null) {
                    mi5Var2.a();
                    hibVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !bm.H3(this)) {
                    hibVar.fullScroll(dv7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                mi5 mi5Var3 = usersSelectActivity.R;
                if (mi5Var3 != null) {
                    mi5Var3.a();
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
                dwc dwcVar = ((mwc) this.O1).L;
                if (i2 != 0 && layout != null && dwcVar != null) {
                    float maxTextHeight = dwcVar.getMaxTextHeight();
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
