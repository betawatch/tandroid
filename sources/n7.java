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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n7 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(Context context) {
        super(context);
        this.Q1 = (byte) 12;
        this.R1 = new s63((byte) 13);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, r04, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.Q1) {
            case 12:
                s63 s63Var = (s63) this.R1;
                if (length() != 0) {
                    canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), q28.d4, 31);
                    super.onDraw(canvas);
                    RectF rectF = an.P;
                    rectF.set(getScrollX(), 0.0f, an.M(12.0f) + getScrollX(), getHeight());
                    s63Var.l(canvas, rectF, 0, 1.0f);
                    rectF.set((getWidth() + getScrollX()) - an.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                    s63Var.l(canvas, rectF, 2, 1.0f);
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
                    an.x1(((q34) obj).e);
                    break;
                }
                break;
            case 5:
                super.onFocusChanged(z, i, rect);
                x98 x98Var = (x98) obj;
                float f = (z || isFocused()) ? 1.0f : 0.0f;
                x98Var.b(f, f, true);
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
                pd2 pd2Var = (pd2) this.R1;
                kd2 kd2Var = pd2Var.h;
                if (kd2Var != null && kd2Var.getTextView() != null && !TextUtils.isEmpty(pd2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(pd2Var.h.getTextView().getText());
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
                dq4 dq4Var = (dq4) w50.g(1, t7Var.k0);
                p7 p7Var = t7Var.L;
                if (p7Var != null) {
                    p7Var.j(dq4Var);
                }
                t7Var.J(dq4Var);
                return true;
            case 3:
                hz4 hz4Var = (hz4) obj;
                if (i != 67 || hz4Var.r.length() != 0 || !hz4Var.e()) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!hz4Var.e()) {
                    return true;
                }
                dq4 dq4Var2 = (dq4) w50.g(1, hz4Var.K);
                gz4 gz4Var = hz4Var.M;
                if (gz4Var != null) {
                    ((cp3) gz4Var).a(dq4Var2);
                }
                hz4Var.g(dq4Var2);
                return true;
            case 7:
                o3b o3bVar = (o3b) obj;
                if (i == 67 && length() == 0 && o3bVar.K()) {
                    o3bVar.W();
                    return true;
                }
                if (i != 67 || length() != 0 || !o3bVar.Q()) {
                    return super.onKeyDown(i, keyEvent);
                }
                o3bVar.v();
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
                setMeasuredDimension(an.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, r04, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.Q1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                c02 c02Var = ((gte) this.R1).b;
                if (c02Var != null) {
                    ChatActivityEnterView chatActivityEnterView = c02Var.a;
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
                    ((ws6) this.R1).H = true;
                    postDelayed(new wt3(this, (byte) 26), 1000L);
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
                if (motionEvent.getAction() == 1 && !an.J3(this)) {
                    clearFocus();
                    requestFocus();
                    break;
                }
                break;
            case 2:
                n7 n7Var = ((q34) obj).e;
                if (!n7Var.isEnabled()) {
                    break;
                } else {
                    if (motionEvent.getAction() == 0) {
                        n7Var.requestFocus();
                        an.J3(n7Var);
                    }
                    break;
                }
            case 6:
                gka gkaVar = (gka) obj;
                ap5 ap5Var = gkaVar.f;
                if (ap5Var != null) {
                    ap5Var.a();
                    gkaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !an.J3(this)) {
                    gkaVar.fullScroll(q28.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 8:
                nsb nsbVar = (nsb) obj;
                ap5 ap5Var2 = nsbVar.f;
                if (ap5Var2 != null) {
                    ap5Var2.a();
                    nsbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !an.J3(this)) {
                    nsbVar.fullScroll(q28.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                ap5 ap5Var3 = usersSelectActivity.U;
                if (ap5Var3 != null) {
                    ap5Var3.a();
                    usersSelectActivity.U = null;
                }
                if (motionEvent.getAction() == 0 && !an.J3(this)) {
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
                mse mseVar = ((xse) this.R1).R;
                if (i2 != 0 && layout != null && mseVar != null) {
                    float maxTextHeight = mseVar.getMaxTextHeight();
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
