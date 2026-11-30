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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class l7 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final Object O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(Context context) {
        super(context);
        this.N1 = (byte) 12;
        this.O1 = new zm3((byte) 7);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, lu3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.N1) {
            case 12:
                zm3 zm3Var = (zm3) this.O1;
                if (length() != 0) {
                    canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), ep7.d4, 31);
                    super.onDraw(canvas);
                    RectF rectF = gl.P;
                    rectF.set(getScrollX(), 0.0f, gl.M(12.0f) + getScrollX(), getHeight());
                    zm3Var.r(canvas, rectF, 0, 1.0f);
                    rectF.set((getWidth() + getScrollX()) - gl.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                    zm3Var.r(canvas, rectF, 2, 1.0f);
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
                    gl.u1(((bx3) obj).e);
                    break;
                }
                break;
            case 5:
                super.onFocusChanged(z, i, rect);
                fw7 fw7Var = (fw7) obj;
                float f = (z || isFocused()) ? 1.0f : 0.0f;
                fw7Var.b(f, f, true);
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
                ba2 ba2Var = (ba2) this.O1;
                v92 v92Var = ba2Var.h;
                if (v92Var != null && v92Var.getTextView() != null && !TextUtils.isEmpty(ba2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(ba2Var.h.getTextView().getText());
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
                mi4 mi4Var = (mi4) b00.g(1, r7Var.h0);
                n7 n7Var = r7Var.I;
                if (n7Var != null) {
                    n7Var.j(mi4Var);
                }
                r7Var.J(mi4Var);
                return true;
            case 3:
                or4 or4Var = (or4) obj;
                if (i != 67 || or4Var.r.length() != 0 || !or4Var.e()) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!or4Var.e()) {
                    return true;
                }
                mi4 mi4Var2 = (mi4) b00.g(1, or4Var.H);
                nr4 nr4Var = or4Var.J;
                if (nr4Var != null) {
                    ((gj3) nr4Var).a(mi4Var2);
                }
                or4Var.g(mi4Var2);
                return true;
            case 7:
                vna vnaVar = (vna) obj;
                if (i != 67 || length() != 0 || !vnaVar.C()) {
                    return super.onKeyDown(i, keyEvent);
                }
                vnaVar.n();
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
                setMeasuredDimension(gl.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, lu3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.N1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                jx1 jx1Var = ((vqc) this.O1).b;
                if (jx1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = jx1Var.a;
                    int i4 = ChatActivityEnterView.X7;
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
        switch (this.N1) {
            case 4:
                if (i == 16908322 || i == 16908337) {
                    ((xg6) this.O1).E = true;
                    postDelayed(new tm3(this, (byte) 28), 1000L);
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
                if (motionEvent.getAction() == 1 && !gl.F3(this)) {
                    clearFocus();
                    requestFocus();
                    break;
                }
                break;
            case 2:
                l7 l7Var = ((bx3) obj).e;
                if (!l7Var.isEnabled()) {
                    break;
                } else {
                    if (motionEvent.getAction() == 0) {
                        l7Var.requestFocus();
                        gl.F3(l7Var);
                    }
                    break;
                }
            case 6:
                m5a m5aVar = (m5a) obj;
                xd5 xd5Var = m5aVar.f;
                if (xd5Var != null) {
                    xd5Var.a();
                    m5aVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !gl.F3(this)) {
                    m5aVar.fullScroll(ep7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 8:
                lcb lcbVar = (lcb) obj;
                xd5 xd5Var2 = lcbVar.f;
                if (xd5Var2 != null) {
                    xd5Var2.a();
                    lcbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !gl.F3(this)) {
                    lcbVar.fullScroll(ep7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                xd5 xd5Var3 = usersSelectActivity.R;
                if (xd5Var3 != null) {
                    xd5Var3.a();
                    usersSelectActivity.R = null;
                }
                if (motionEvent.getAction() == 0 && !gl.F3(this)) {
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
                eqc eqcVar = ((mqc) this.O1).L;
                if (i2 != 0 && layout != null && eqcVar != null) {
                    float maxTextHeight = eqcVar.getMaxTextHeight();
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
