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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class n7 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(Context context) {
        super(context);
        this.Q1 = (byte) 12;
        this.R1 = new re3((byte) 12);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, pz3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.Q1) {
            case 12:
                re3 re3Var = (re3) this.R1;
                if (length() != 0) {
                    canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), v18.d4, 31);
                    super.onDraw(canvas);
                    RectF rectF = cm.P;
                    rectF.set(getScrollX(), 0.0f, cm.M(12.0f) + getScrollX(), getHeight());
                    re3Var.n(canvas, rectF, 0, 1.0f);
                    rectF.set((getWidth() + getScrollX()) - cm.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                    re3Var.n(canvas, rectF, 2, 1.0f);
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
                    cm.w1(((o24) obj).e);
                    break;
                }
                break;
            case 5:
                super.onFocusChanged(z, i, rect);
                k98 k98Var = (k98) obj;
                float f = (z || isFocused()) ? 1.0f : 0.0f;
                k98Var.b(f, f, true);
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
                xc2 xc2Var = (xc2) this.R1;
                rc2 rc2Var = xc2Var.h;
                if (rc2Var != null && rc2Var.getTextView() != null && !TextUtils.isEmpty(xc2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(xc2Var.h.getTextView().getText());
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
                hp4 hp4Var = (hp4) y40.g(1, t7Var.k0);
                p7 p7Var = t7Var.L;
                if (p7Var != null) {
                    p7Var.j(hp4Var);
                }
                t7Var.J(hp4Var);
                return true;
            case 3:
                ky4 ky4Var = (ky4) obj;
                if (i != 67 || ky4Var.r.length() != 0 || !ky4Var.e()) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!ky4Var.e()) {
                    return true;
                }
                hp4 hp4Var2 = (hp4) y40.g(1, ky4Var.K);
                jy4 jy4Var = ky4Var.M;
                if (jy4Var != null) {
                    ((fo3) jy4Var).a(hp4Var2);
                }
                ky4Var.g(hp4Var2);
                return true;
            case 7:
                z2b z2bVar = (z2b) obj;
                if (i == 67 && length() == 0 && z2bVar.I()) {
                    z2bVar.U();
                    return true;
                }
                if (i != 67 || length() != 0 || !z2bVar.O()) {
                    return super.onKeyDown(i, keyEvent);
                }
                z2bVar.t();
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
                setMeasuredDimension(cm.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, pz3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.Q1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                mz1 mz1Var = ((b9d) this.R1).b;
                if (mz1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = mz1Var.a;
                    float f = ChatActivityEnterView.j9;
                    chatActivityEnterView.M2();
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
                    ((ur6) this.R1).H = true;
                    postDelayed(new ur3(this, (byte) 28), 1000L);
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
                if (motionEvent.getAction() == 1 && !cm.H3(this)) {
                    clearFocus();
                    requestFocus();
                    break;
                }
                break;
            case 2:
                n7 n7Var = ((o24) obj).e;
                if (!n7Var.isEnabled()) {
                    break;
                } else {
                    if (motionEvent.getAction() == 0) {
                        n7Var.requestFocus();
                        cm.H3(n7Var);
                    }
                    break;
                }
            case 6:
                vja vjaVar = (vja) obj;
                eo5 eo5Var = vjaVar.f;
                if (eo5Var != null) {
                    eo5Var.a();
                    vjaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !cm.H3(this)) {
                    vjaVar.fullScroll(v18.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 8:
                rrb rrbVar = (rrb) obj;
                eo5 eo5Var2 = rrbVar.f;
                if (eo5Var2 != null) {
                    eo5Var2.a();
                    rrbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !cm.H3(this)) {
                    rrbVar.fullScroll(v18.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                eo5 eo5Var3 = usersSelectActivity.U;
                if (eo5Var3 != null) {
                    eo5Var3.a();
                    usersSelectActivity.U = null;
                }
                if (motionEvent.getAction() == 0 && !cm.H3(this)) {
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
                j8d j8dVar = ((s8d) this.R1).R;
                if (i2 != 0 && layout != null && j8dVar != null) {
                    float maxTextHeight = j8dVar.getMaxTextHeight();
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
