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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class n7 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(Context context) {
        super(context);
        this.Q1 = (byte) 12;
        this.R1 = new z63((byte) 13);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, v04, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.Q1) {
            case 12:
                z63 z63Var = (z63) this.R1;
                if (length() != 0) {
                    canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), v28.d4, 31);
                    super.onDraw(canvas);
                    RectF rectF = cn.P;
                    rectF.set(getScrollX(), 0.0f, cn.M(12.0f) + getScrollX(), getHeight());
                    z63Var.l(canvas, rectF, 0, 1.0f);
                    rectF.set((getWidth() + getScrollX()) - cn.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                    z63Var.l(canvas, rectF, 2, 1.0f);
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
                    cn.x1(((u34) obj).e);
                    break;
                }
                break;
            case 5:
                super.onFocusChanged(z, i, rect);
                ca8 ca8Var = (ca8) obj;
                float f = (z || isFocused()) ? 1.0f : 0.0f;
                ca8Var.b(f, f, true);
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
                xd2 xd2Var = (xd2) this.R1;
                rd2 rd2Var = xd2Var.h;
                if (rd2Var != null && rd2Var.getTextView() != null && !TextUtils.isEmpty(xd2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(xd2Var.h.getTextView().getText());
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
                lq4 lq4Var = (lq4) y50.g(1, t7Var.k0);
                p7 p7Var = t7Var.L;
                if (p7Var != null) {
                    p7Var.j(lq4Var);
                }
                t7Var.J(lq4Var);
                return true;
            case 3:
                mz4 mz4Var = (mz4) obj;
                if (i != 67 || mz4Var.r.length() != 0 || !mz4Var.e()) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!mz4Var.e()) {
                    return true;
                }
                lq4 lq4Var2 = (lq4) y50.g(1, mz4Var.K);
                lz4 lz4Var = mz4Var.M;
                if (lz4Var != null) {
                    ((ip3) lz4Var).a(lq4Var2);
                }
                mz4Var.g(lq4Var2);
                return true;
            case 7:
                v3b v3bVar = (v3b) obj;
                if (i == 67 && length() == 0 && v3bVar.L()) {
                    v3bVar.W();
                    return true;
                }
                if (i != 67 || length() != 0 || !v3bVar.Q()) {
                    return super.onKeyDown(i, keyEvent);
                }
                v3bVar.v();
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
                setMeasuredDimension(cn.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, v04, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.Q1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                i02 i02Var = ((dad) this.R1).b;
                if (i02Var != null) {
                    ChatActivityEnterView chatActivityEnterView = i02Var.a;
                    float f = ChatActivityEnterView.s9;
                    chatActivityEnterView.T2();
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
                    ((ct6) this.R1).H = true;
                    postDelayed(new vs3(this, (byte) 27), 1000L);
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
                if (motionEvent.getAction() == 1 && !cn.I3(this)) {
                    clearFocus();
                    requestFocus();
                    break;
                }
                break;
            case 2:
                n7 n7Var = ((u34) obj).e;
                if (!n7Var.isEnabled()) {
                    break;
                } else {
                    if (motionEvent.getAction() == 0) {
                        n7Var.requestFocus();
                        cn.I3(n7Var);
                    }
                    break;
                }
            case 6:
                nka nkaVar = (nka) obj;
                hp5 hp5Var = nkaVar.f;
                if (hp5Var != null) {
                    hp5Var.a();
                    nkaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !cn.I3(this)) {
                    nkaVar.fullScroll(v28.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 8:
                vsb vsbVar = (vsb) obj;
                hp5 hp5Var2 = vsbVar.f;
                if (hp5Var2 != null) {
                    hp5Var2.a();
                    vsbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !cn.I3(this)) {
                    vsbVar.fullScroll(v28.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                hp5 hp5Var3 = usersSelectActivity.U;
                if (hp5Var3 != null) {
                    hp5Var3.a();
                    usersSelectActivity.U = null;
                }
                if (motionEvent.getAction() == 0 && !cn.I3(this)) {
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
                j9d j9dVar = ((u9d) this.R1).R;
                if (i2 != 0 && layout != null && j9dVar != null) {
                    float maxTextHeight = j9dVar.getMaxTextHeight();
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
