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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l7 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final Object O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(Context context) {
        super(context);
        this.N1 = (byte) 12;
        this.O1 = new no3((byte) 8);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, dw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.N1) {
            case 12:
                no3 no3Var = (no3) this.O1;
                if (length() != 0) {
                    canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), ds7.d4, 31);
                    super.onDraw(canvas);
                    RectF rectF = ol.P;
                    rectF.set(getScrollX(), 0.0f, ol.M(12.0f) + getScrollX(), getHeight());
                    no3Var.r(canvas, rectF, 0, 1.0f);
                    rectF.set((getWidth() + getScrollX()) - ol.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                    no3Var.r(canvas, rectF, 2, 1.0f);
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
                    ol.u1(((vy3) obj).e);
                    break;
                }
                break;
            case 5:
                super.onFocusChanged(z, i, rect);
                gz7 gz7Var = (gz7) obj;
                float f = (z || isFocused()) ? 1.0f : 0.0f;
                gz7Var.b(f, f, true);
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
                jb2 jb2Var = (jb2) this.O1;
                db2 db2Var = jb2Var.h;
                if (db2Var != null && db2Var.getTextView() != null && !TextUtils.isEmpty(jb2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(jb2Var.h.getTextView().getText());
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
                jk4 jk4Var = (jk4) z00.g(1, r7Var.h0);
                n7 n7Var = r7Var.I;
                if (n7Var != null) {
                    n7Var.j(jk4Var);
                }
                r7Var.J(jk4Var);
                return true;
            case 3:
                it4 it4Var = (it4) obj;
                if (i != 67 || it4Var.r.length() != 0 || !it4Var.e()) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!it4Var.e()) {
                    return true;
                }
                jk4 jk4Var2 = (jk4) z00.g(1, it4Var.H);
                ht4 ht4Var = it4Var.J;
                if (ht4Var != null) {
                    ((vk3) ht4Var).a(jk4Var2);
                }
                it4Var.g(jk4Var2);
                return true;
            case 7:
                ara araVar = (ara) obj;
                if (i == 67 && length() == 0 && araVar.L()) {
                    araVar.W();
                    return true;
                }
                if (i != 67 || length() != 0 || !araVar.Q()) {
                    return super.onKeyDown(i, keyEvent);
                }
                araVar.t();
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
                setMeasuredDimension(ol.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, dw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.N1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                iy1 iy1Var = ((euc) this.O1).b;
                if (iy1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = iy1Var.a;
                    int i4 = ChatActivityEnterView.Y7;
                    chatActivityEnterView.L2();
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
                    ((tj6) this.O1).E = true;
                    postDelayed(new go3(this, (byte) 28), 1000L);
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
                if (motionEvent.getAction() == 1 && !ol.F3(this)) {
                    clearFocus();
                    requestFocus();
                    break;
                }
                break;
            case 2:
                l7 l7Var = ((vy3) obj).e;
                if (!l7Var.isEnabled()) {
                    break;
                } else {
                    if (motionEvent.getAction() == 0) {
                        l7Var.requestFocus();
                        ol.F3(l7Var);
                    }
                    break;
                }
            case 6:
                l8a l8aVar = (l8a) obj;
                tg5 tg5Var = l8aVar.f;
                if (tg5Var != null) {
                    tg5Var.a();
                    l8aVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !ol.F3(this)) {
                    l8aVar.fullScroll(ds7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 8:
                ofb ofbVar = (ofb) obj;
                tg5 tg5Var2 = ofbVar.f;
                if (tg5Var2 != null) {
                    tg5Var2.a();
                    ofbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !ol.F3(this)) {
                    ofbVar.fullScroll(ds7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                tg5 tg5Var3 = usersSelectActivity.R;
                if (tg5Var3 != null) {
                    tg5Var3.a();
                    usersSelectActivity.R = null;
                }
                if (motionEvent.getAction() == 0 && !ol.F3(this)) {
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
                ntc ntcVar = ((vtc) this.O1).L;
                if (i2 != 0 && layout != null && ntcVar != null) {
                    float maxTextHeight = ntcVar.getMaxTextHeight();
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
