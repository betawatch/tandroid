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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n7 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final Object O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(Context context) {
        super(context);
        this.N1 = (byte) 12;
        this.O1 = new uo3((byte) 8);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.N1) {
            case 12:
                uo3 uo3Var = (uo3) this.O1;
                if (length() != 0) {
                    canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), yt7.d4, 31);
                    super.onDraw(canvas);
                    RectF rectF = ul.P;
                    rectF.set(getScrollX(), 0.0f, ul.M(12.0f) + getScrollX(), getHeight());
                    uo3Var.r(canvas, rectF, 0, 1.0f);
                    rectF.set((getWidth() + getScrollX()) - ul.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                    uo3Var.r(canvas, rectF, 2, 1.0f);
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
                    ul.v1(((bz3) obj).e);
                    break;
                }
                break;
            case 5:
                super.onFocusChanged(z, i, rect);
                w08 w08Var = (w08) obj;
                float f = (z || isFocused()) ? 1.0f : 0.0f;
                w08Var.b(f, f, true);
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
                ob2 ob2Var = (ob2) this.O1;
                ib2 ib2Var = ob2Var.h;
                if (ib2Var != null && ib2Var.getTextView() != null && !TextUtils.isEmpty(ob2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(ob2Var.h.getTextView().getText());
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
                xk4 xk4Var = (xk4) f10.g(1, t7Var.h0);
                p7 p7Var = t7Var.I;
                if (p7Var != null) {
                    p7Var.j(xk4Var);
                }
                t7Var.J(xk4Var);
                return true;
            case 3:
                wt4 wt4Var = (wt4) obj;
                if (i != 67 || wt4Var.r.length() != 0 || !wt4Var.e()) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!wt4Var.e()) {
                    return true;
                }
                xk4 xk4Var2 = (xk4) f10.g(1, wt4Var.H);
                vt4 vt4Var = wt4Var.J;
                if (vt4Var != null) {
                    ((bl3) vt4Var).a(xk4Var2);
                }
                wt4Var.g(xk4Var2);
                return true;
            case 7:
                ata ataVar = (ata) obj;
                if (i == 67 && length() == 0 && ataVar.K()) {
                    ataVar.W();
                    return true;
                }
                if (i != 67 || length() != 0 || !ataVar.P()) {
                    return super.onKeyDown(i, keyEvent);
                }
                ataVar.u();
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
                setMeasuredDimension(ul.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.N1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                ny1 ny1Var = ((bwc) this.O1).b;
                if (ny1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = ny1Var.a;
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
                    ((kk6) this.O1).E = true;
                    postDelayed(new no3(this, (byte) 28), 1000L);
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
                if (motionEvent.getAction() == 1 && !ul.G3(this)) {
                    clearFocus();
                    requestFocus();
                    break;
                }
                break;
            case 2:
                n7 n7Var = ((bz3) obj).e;
                if (!n7Var.isEnabled()) {
                    break;
                } else {
                    if (motionEvent.getAction() == 0) {
                        n7Var.requestFocus();
                        ul.G3(n7Var);
                    }
                    break;
                }
            case 6:
                eaa eaaVar = (eaa) obj;
                ih5 ih5Var = eaaVar.f;
                if (ih5Var != null) {
                    ih5Var.a();
                    eaaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !ul.G3(this)) {
                    eaaVar.fullScroll(yt7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 8:
                lhb lhbVar = (lhb) obj;
                ih5 ih5Var2 = lhbVar.f;
                if (ih5Var2 != null) {
                    ih5Var2.a();
                    lhbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !ul.G3(this)) {
                    lhbVar.fullScroll(yt7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                ih5 ih5Var3 = usersSelectActivity.R;
                if (ih5Var3 != null) {
                    ih5Var3.a();
                    usersSelectActivity.R = null;
                }
                if (motionEvent.getAction() == 0 && !ul.G3(this)) {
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
                kvc kvcVar = ((svc) this.O1).L;
                if (i2 != 0 && layout != null && kvcVar != null) {
                    float maxTextHeight = kvcVar.getMaxTextHeight();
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
