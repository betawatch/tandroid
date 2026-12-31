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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n7 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(Context context) {
        super(context);
        this.Q1 = (byte) 12;
        this.R1 = new oh2((byte) 20);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.Q1) {
            case 12:
                oh2 oh2Var = (oh2) this.R1;
                if (length() != 0) {
                    canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), ws7.d4, 31);
                    super.onDraw(canvas);
                    RectF rectF = pm.P;
                    rectF.set(getScrollX(), 0.0f, pm.M(12.0f) + getScrollX(), getHeight());
                    oh2Var.l(canvas, rectF, 0, 1.0f);
                    rectF.set((getWidth() + getScrollX()) - pm.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                    oh2Var.l(canvas, rectF, 2, 1.0f);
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
                    pm.x1(((yy3) obj).e);
                    break;
                }
                break;
            case 5:
                super.onFocusChanged(z, i, rect);
                l08 l08Var = (l08) obj;
                float f = (z || isFocused()) ? 1.0f : 0.0f;
                l08Var.b(f, f, true);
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
                ga2 ga2Var = (ga2) this.R1;
                ca2 ca2Var = ga2Var.h;
                if (ca2Var != null && ca2Var.getTextView() != null && !TextUtils.isEmpty(ga2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(ga2Var.h.getTextView().getText());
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
                yj4 yj4Var = (yj4) c50.g(1, t7Var.k0);
                p7 p7Var = t7Var.L;
                if (p7Var != null) {
                    p7Var.j(yj4Var);
                }
                t7Var.K(yj4Var);
                return true;
            case 3:
                vs4 vs4Var = (vs4) obj;
                if (i != 67 || vs4Var.r.length() != 0 || !vs4Var.e()) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!vs4Var.e()) {
                    return true;
                }
                yj4 yj4Var2 = (yj4) c50.g(1, vs4Var.K);
                us4 us4Var = vs4Var.M;
                if (us4Var != null) {
                    ((rk3) us4Var).a(yj4Var2);
                }
                vs4Var.g(yj4Var2);
                return true;
            case 7:
                poa poaVar = (poa) obj;
                if (i == 67 && length() == 0 && poaVar.K()) {
                    poaVar.W();
                    return true;
                }
                if (i != 67 || length() != 0 || !poaVar.P()) {
                    return super.onKeyDown(i, keyEvent);
                }
                poaVar.v();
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
                setMeasuredDimension(pm.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.Q1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                ix1 ix1Var = ((exf) this.R1).b;
                if (ix1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = ix1Var.a;
                    float f = ChatActivityEnterView.s9;
                    chatActivityEnterView.U2();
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
                    ((vj6) this.R1).H = true;
                    postDelayed(new uj6((Object) this, (byte) 0), 1000L);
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
                if (motionEvent.getAction() == 1 && !pm.J3(this)) {
                    clearFocus();
                    requestFocus();
                    break;
                }
                break;
            case 2:
                n7 n7Var = ((yy3) obj).e;
                if (!n7Var.isEnabled()) {
                    break;
                } else {
                    if (motionEvent.getAction() == 0) {
                        n7Var.requestFocus();
                        pm.J3(n7Var);
                    }
                    break;
                }
            case 6:
                y6a y6aVar = (y6a) obj;
                sg5 sg5Var = y6aVar.f;
                if (sg5Var != null) {
                    sg5Var.a();
                    y6aVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !pm.J3(this)) {
                    y6aVar.fullScroll(ws7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 8:
                qcb qcbVar = (qcb) obj;
                sg5 sg5Var2 = qcbVar.f;
                if (sg5Var2 != null) {
                    sg5Var2.a();
                    qcbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !pm.J3(this)) {
                    qcbVar.fullScroll(ws7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                sg5 sg5Var3 = usersSelectActivity.U;
                if (sg5Var3 != null) {
                    sg5Var3.a();
                    usersSelectActivity.U = null;
                }
                if (motionEvent.getAction() == 0 && !pm.J3(this)) {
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
                lwf lwfVar = ((vwf) this.R1).R;
                if (i2 != 0 && layout != null && lwfVar != null) {
                    float maxTextHeight = lwfVar.getMaxTextHeight();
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
