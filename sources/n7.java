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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n7 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(Context context) {
        super(context);
        this.Q1 = (byte) 12;
        this.R1 = new qg2((byte) 21);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, su3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.Q1) {
            case 12:
                qg2 qg2Var = (qg2) this.R1;
                if (length() != 0) {
                    canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), jq7.d4, 31);
                    super.onDraw(canvas);
                    RectF rectF = pm.P;
                    rectF.set(getScrollX(), 0.0f, pm.M(12.0f) + getScrollX(), getHeight());
                    qg2Var.l(canvas, rectF, 0, 1.0f);
                    rectF.set((getWidth() + getScrollX()) - pm.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                    qg2Var.l(canvas, rectF, 2, 1.0f);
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
                    pm.x1(((lx3) obj).e);
                    break;
                }
                break;
            case 5:
                super.onFocusChanged(z, i, rect);
                vx7 vx7Var = (vx7) obj;
                float f = (z || isFocused()) ? 1.0f : 0.0f;
                vx7Var.b(f, f, true);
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
                m92 m92Var = (m92) this.R1;
                i92 i92Var = m92Var.h;
                if (i92Var != null && i92Var.getTextView() != null && !TextUtils.isEmpty(m92Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(m92Var.h.getTextView().getText());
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
                ei4 ei4Var = (ei4) b50.g(1, t7Var.k0);
                p7 p7Var = t7Var.L;
                if (p7Var != null) {
                    p7Var.j(ei4Var);
                }
                t7Var.K(ei4Var);
                return true;
            case 3:
                br4 br4Var = (br4) obj;
                if (i != 67 || br4Var.r.length() != 0 || !br4Var.e()) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!br4Var.e()) {
                    return true;
                }
                ei4 ei4Var2 = (ei4) b50.g(1, br4Var.K);
                ar4 ar4Var = br4Var.M;
                if (ar4Var != null) {
                    ((lj3) ar4Var).a(ei4Var2);
                }
                br4Var.g(ei4Var2);
                return true;
            case 7:
                sja sjaVar = (sja) obj;
                if (i == 67 && length() == 0 && sjaVar.L()) {
                    sjaVar.W();
                    return true;
                }
                if (i != 67 || length() != 0 || !sjaVar.Q()) {
                    return super.onKeyDown(i, keyEvent);
                }
                sjaVar.v();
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, su3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.Q1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                ww1 ww1Var = ((cxf) this.R1).b;
                if (ww1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = ww1Var.a;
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
                    ((qh6) this.R1).H = true;
                    postDelayed(new ph6((Object) this, (byte) 0), 1000L);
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
                n7 n7Var = ((lx3) obj).e;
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
                m2a m2aVar = (m2a) obj;
                we5 we5Var = m2aVar.f;
                if (we5Var != null) {
                    we5Var.a();
                    m2aVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !pm.J3(this)) {
                    m2aVar.fullScroll(jq7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 8:
                g7b g7bVar = (g7b) obj;
                we5 we5Var2 = g7bVar.f;
                if (we5Var2 != null) {
                    we5Var2.a();
                    g7bVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !pm.J3(this)) {
                    g7bVar.fullScroll(jq7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                we5 we5Var3 = usersSelectActivity.U;
                if (we5Var3 != null) {
                    we5Var3.a();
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
                jwf jwfVar = ((twf) this.R1).R;
                if (i2 != 0 && layout != null && jwfVar != null) {
                    float maxTextHeight = jwfVar.getMaxTextHeight();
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
