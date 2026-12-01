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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class l7 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final Object O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(Context context) {
        super(context);
        this.N1 = (byte) 12;
        this.O1 = new vn3((byte) 8);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, kv3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.N1) {
            case 12:
                vn3 vn3Var = (vn3) this.O1;
                if (length() != 0) {
                    canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), nr7.d4, 31);
                    super.onDraw(canvas);
                    RectF rectF = gl.P;
                    rectF.set(getScrollX(), 0.0f, gl.M(12.0f) + getScrollX(), getHeight());
                    vn3Var.s(canvas, rectF, 0, 1.0f);
                    rectF.set((getWidth() + getScrollX()) - gl.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                    vn3Var.s(canvas, rectF, 2, 1.0f);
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
                    gl.u1(((cy3) obj).e);
                    break;
                }
                break;
            case 5:
                super.onFocusChanged(z, i, rect);
                qy7 qy7Var = (qy7) obj;
                float f = (z || isFocused()) ? 1.0f : 0.0f;
                qy7Var.b(f, f, true);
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
                wa2 wa2Var = (wa2) this.O1;
                qa2 qa2Var = wa2Var.h;
                if (qa2Var != null && qa2Var.getTextView() != null && !TextUtils.isEmpty(wa2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(wa2Var.h.getTextView().getText());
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
                qj4 qj4Var = (qj4) m00.g(1, r7Var.h0);
                n7 n7Var = r7Var.I;
                if (n7Var != null) {
                    n7Var.j(qj4Var);
                }
                r7Var.J(qj4Var);
                return true;
            case 3:
                qs4 qs4Var = (qs4) obj;
                if (i != 67 || qs4Var.r.length() != 0 || !qs4Var.e()) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!qs4Var.e()) {
                    return true;
                }
                qj4 qj4Var2 = (qj4) m00.g(1, qs4Var.H);
                ps4 ps4Var = qs4Var.J;
                if (ps4Var != null) {
                    ((ck3) ps4Var).a(qj4Var2);
                }
                qs4Var.g(qj4Var2);
                return true;
            case 7:
                kqa kqaVar = (kqa) obj;
                if (i == 67 && length() == 0 && kqaVar.L()) {
                    kqaVar.W();
                    return true;
                }
                if (i != 67 || length() != 0 || !kqaVar.Q()) {
                    return super.onKeyDown(i, keyEvent);
                }
                kqaVar.t();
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, kv3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.N1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                vx1 vx1Var = ((itc) this.O1).b;
                if (vx1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = vx1Var.a;
                    int i4 = ChatActivityEnterView.X7;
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
                    ((aj6) this.O1).E = true;
                    postDelayed(new pn3(this, (byte) 28), 1000L);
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
                l7 l7Var = ((cy3) obj).e;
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
                w7a w7aVar = (w7a) obj;
                ag5 ag5Var = w7aVar.f;
                if (ag5Var != null) {
                    ag5Var.a();
                    w7aVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !gl.F3(this)) {
                    w7aVar.fullScroll(nr7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 8:
                veb vebVar = (veb) obj;
                ag5 ag5Var2 = vebVar.f;
                if (ag5Var2 != null) {
                    ag5Var2.a();
                    vebVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !gl.F3(this)) {
                    vebVar.fullScroll(nr7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                ag5 ag5Var3 = usersSelectActivity.R;
                if (ag5Var3 != null) {
                    ag5Var3.a();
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
                rsc rscVar = ((zsc) this.O1).L;
                if (i2 != 0 && layout != null && rscVar != null) {
                    float maxTextHeight = rscVar.getMaxTextHeight();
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
