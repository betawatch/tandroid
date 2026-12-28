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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l7 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(Context context) {
        super(context);
        this.Q1 = (byte) 12;
        this.R1 = new bl2((byte) 17);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, rx3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.Q1) {
            case 12:
                bl2 bl2Var = (bl2) this.R1;
                if (length() != 0) {
                    canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), yv7.d4, 31);
                    super.onDraw(canvas);
                    RectF rectF = nm.P;
                    rectF.set(getScrollX(), 0.0f, nm.M(12.0f) + getScrollX(), getHeight());
                    bl2Var.l(canvas, rectF, 0, 1.0f);
                    rectF.set((getWidth() + getScrollX()) - nm.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                    bl2Var.l(canvas, rectF, 2, 1.0f);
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
                    nm.x1(((o04) obj).e);
                    break;
                }
                break;
            case 5:
                super.onFocusChanged(z, i, rect);
                e38 e38Var = (e38) obj;
                float f = (z || isFocused()) ? 1.0f : 0.0f;
                e38Var.b(f, f, true);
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
                nb2 nb2Var = (nb2) this.R1;
                ib2 ib2Var = nb2Var.h;
                if (ib2Var != null && ib2Var.getTextView() != null && !TextUtils.isEmpty(nb2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(nb2Var.h.getTextView().getText());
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
                r7 r7Var = (r7) obj;
                if (i != 67 || r7Var.e.length() != 0 || ((r7Var.h.getVisibility() != 0 || r7Var.h.length() <= 0) && !r7Var.s())) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!r7Var.s()) {
                    r7Var.s.callOnClick();
                    return true;
                }
                km4 km4Var = (km4) h50.g(1, r7Var.k0);
                n7 n7Var = r7Var.L;
                if (n7Var != null) {
                    n7Var.j(km4Var);
                }
                r7Var.J(km4Var);
                return true;
            case 3:
                iv4 iv4Var = (iv4) obj;
                if (i != 67 || iv4Var.r.length() != 0 || !iv4Var.e()) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!iv4Var.e()) {
                    return true;
                }
                km4 km4Var2 = (km4) h50.g(1, iv4Var.K);
                hv4 hv4Var = iv4Var.M;
                if (hv4Var != null) {
                    ((gm3) hv4Var).a(km4Var2);
                }
                iv4Var.g(km4Var2);
                return true;
            case 7:
                mta mtaVar = (mta) obj;
                if (i == 67 && length() == 0 && mtaVar.L()) {
                    mtaVar.W();
                    return true;
                }
                if (i != 67 || length() != 0 || !mtaVar.Q()) {
                    return super.onKeyDown(i, keyEvent);
                }
                mtaVar.v();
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
                setMeasuredDimension(nm.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, rx3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.Q1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                iy1 iy1Var = ((hlf) this.R1).b;
                if (iy1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = iy1Var.a;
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
                    ((qm6) this.R1).H = true;
                    postDelayed(new wq3(this, (byte) 26), 1000L);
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
                if (motionEvent.getAction() == 1 && !nm.J3(this)) {
                    clearFocus();
                    requestFocus();
                    break;
                }
                break;
            case 2:
                l7 l7Var = ((o04) obj).e;
                if (!l7Var.isEnabled()) {
                    break;
                } else {
                    if (motionEvent.getAction() == 0) {
                        l7Var.requestFocus();
                        nm.J3(l7Var);
                    }
                    break;
                }
            case 6:
                eba ebaVar = (eba) obj;
                pj5 pj5Var = ebaVar.f;
                if (pj5Var != null) {
                    pj5Var.a();
                    ebaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !nm.J3(this)) {
                    ebaVar.fullScroll(yv7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 8:
                zhb zhbVar = (zhb) obj;
                pj5 pj5Var2 = zhbVar.f;
                if (pj5Var2 != null) {
                    pj5Var2.a();
                    zhbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !nm.J3(this)) {
                    zhbVar.fullScroll(yv7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                pj5 pj5Var3 = usersSelectActivity.U;
                if (pj5Var3 != null) {
                    pj5Var3.a();
                    usersSelectActivity.U = null;
                }
                if (motionEvent.getAction() == 0 && !nm.J3(this)) {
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
                nkf nkfVar = ((ykf) this.R1).R;
                if (i2 != 0 && layout != null && nkfVar != null) {
                    float maxTextHeight = nkfVar.getMaxTextHeight();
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
        this.Q1 = b;
        this.R1 = obj;
    }
}
