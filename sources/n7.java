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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n7 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(Context context) {
        super(context);
        this.Q1 = (byte) 12;
        this.R1 = new t63((byte) 13);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, s04, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.Q1) {
            case 12:
                t63 t63Var = (t63) this.R1;
                if (length() != 0) {
                    canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), e38.d4, 31);
                    super.onDraw(canvas);
                    RectF rectF = an.P;
                    rectF.set(getScrollX(), 0.0f, an.M(12.0f) + getScrollX(), getHeight());
                    t63Var.l(canvas, rectF, 0, 1.0f);
                    rectF.set((getWidth() + getScrollX()) - an.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                    t63Var.l(canvas, rectF, 2, 1.0f);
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
                    an.x1(((r34) obj).e);
                    break;
                }
                break;
            case 5:
                super.onFocusChanged(z, i, rect);
                va8 va8Var = (va8) obj;
                float f = (z || isFocused()) ? 1.0f : 0.0f;
                va8Var.b(f, f, true);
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
                qd2 qd2Var = (qd2) this.R1;
                ld2 ld2Var = qd2Var.h;
                if (ld2Var != null && ld2Var.getTextView() != null && !TextUtils.isEmpty(qd2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(qd2Var.h.getTextView().getText());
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
                eq4 eq4Var = (eq4) w50.g(1, t7Var.k0);
                p7 p7Var = t7Var.L;
                if (p7Var != null) {
                    p7Var.j(eq4Var);
                }
                t7Var.J(eq4Var);
                return true;
            case 3:
                iz4 iz4Var = (iz4) obj;
                if (i != 67 || iz4Var.r.length() != 0 || !iz4Var.e()) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!iz4Var.e()) {
                    return true;
                }
                eq4 eq4Var2 = (eq4) w50.g(1, iz4Var.K);
                hz4 hz4Var = iz4Var.M;
                if (hz4Var != null) {
                    ((dp3) hz4Var).a(eq4Var2);
                }
                iz4Var.g(eq4Var2);
                return true;
            case 7:
                n4b n4bVar = (n4b) obj;
                if (i == 67 && length() == 0 && n4bVar.K()) {
                    n4bVar.W();
                    return true;
                }
                if (i != 67 || length() != 0 || !n4bVar.Q()) {
                    return super.onKeyDown(i, keyEvent);
                }
                n4bVar.v();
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, s04, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.Q1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                d02 d02Var = ((uue) this.R1).b;
                if (d02Var != null) {
                    ChatActivityEnterView chatActivityEnterView = d02Var.a;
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
                    ((ys6) this.R1).H = true;
                    postDelayed(new xt3(this, (byte) 26), 1000L);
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
                n7 n7Var = ((r34) obj).e;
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
                gla glaVar = (gla) obj;
                cp5 cp5Var = glaVar.f;
                if (cp5Var != null) {
                    cp5Var.a();
                    glaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !an.J3(this)) {
                    glaVar.fullScroll(e38.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 8:
                mtb mtbVar = (mtb) obj;
                cp5 cp5Var2 = mtbVar.f;
                if (cp5Var2 != null) {
                    cp5Var2.a();
                    mtbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !an.J3(this)) {
                    mtbVar.fullScroll(e38.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                cp5 cp5Var3 = usersSelectActivity.U;
                if (cp5Var3 != null) {
                    cp5Var3.a();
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
                bue bueVar = ((lue) this.R1).R;
                if (i2 != 0 && layout != null && bueVar != null) {
                    float maxTextHeight = bueVar.getMaxTextHeight();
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
