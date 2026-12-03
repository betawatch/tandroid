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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class l7 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final Object O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(Context context) {
        super(context);
        this.N1 = (byte) 12;
        this.O1 = new oo3((byte) 8);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, ew3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.N1) {
            case 12:
                oo3 oo3Var = (oo3) this.O1;
                if (length() != 0) {
                    canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), es7.d4, 31);
                    super.onDraw(canvas);
                    RectF rectF = pl.P;
                    rectF.set(getScrollX(), 0.0f, pl.M(12.0f) + getScrollX(), getHeight());
                    oo3Var.r(canvas, rectF, 0, 1.0f);
                    rectF.set((getWidth() + getScrollX()) - pl.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                    oo3Var.r(canvas, rectF, 2, 1.0f);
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
                    pl.v1(((wy3) obj).e);
                    break;
                }
                break;
            case 5:
                super.onFocusChanged(z, i, rect);
                hz7 hz7Var = (hz7) obj;
                float f = (z || isFocused()) ? 1.0f : 0.0f;
                hz7Var.b(f, f, true);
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
                kb2 kb2Var = (kb2) this.O1;
                eb2 eb2Var = kb2Var.h;
                if (eb2Var != null && eb2Var.getTextView() != null && !TextUtils.isEmpty(kb2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(kb2Var.h.getTextView().getText());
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
                kk4 kk4Var = (kk4) a10.g(1, r7Var.h0);
                n7 n7Var = r7Var.I;
                if (n7Var != null) {
                    n7Var.j(kk4Var);
                }
                r7Var.J(kk4Var);
                return true;
            case 3:
                kt4 kt4Var = (kt4) obj;
                if (i != 67 || kt4Var.r.length() != 0 || !kt4Var.e()) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!kt4Var.e()) {
                    return true;
                }
                kk4 kk4Var2 = (kk4) a10.g(1, kt4Var.H);
                jt4 jt4Var = kt4Var.J;
                if (jt4Var != null) {
                    ((wk3) jt4Var).a(kk4Var2);
                }
                kt4Var.g(kk4Var2);
                return true;
            case 7:
                bra braVar = (bra) obj;
                if (i == 67 && length() == 0 && braVar.K()) {
                    braVar.V();
                    return true;
                }
                if (i != 67 || length() != 0 || !braVar.P()) {
                    return super.onKeyDown(i, keyEvent);
                }
                braVar.t();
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
                setMeasuredDimension(pl.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, ew3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.N1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                jy1 jy1Var = ((fuc) this.O1).b;
                if (jy1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = jy1Var.a;
                    int i4 = ChatActivityEnterView.Y7;
                    chatActivityEnterView.K2();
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
                    ((vj6) this.O1).E = true;
                    postDelayed(new ho3(this, (byte) 28), 1000L);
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
                if (motionEvent.getAction() == 1 && !pl.G3(this)) {
                    clearFocus();
                    requestFocus();
                    break;
                }
                break;
            case 2:
                l7 l7Var = ((wy3) obj).e;
                if (!l7Var.isEnabled()) {
                    break;
                } else {
                    if (motionEvent.getAction() == 0) {
                        l7Var.requestFocus();
                        pl.G3(l7Var);
                    }
                    break;
                }
            case 6:
                m8a m8aVar = (m8a) obj;
                vg5 vg5Var = m8aVar.f;
                if (vg5Var != null) {
                    vg5Var.a();
                    m8aVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !pl.G3(this)) {
                    m8aVar.fullScroll(es7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 8:
                pfb pfbVar = (pfb) obj;
                vg5 vg5Var2 = pfbVar.f;
                if (vg5Var2 != null) {
                    vg5Var2.a();
                    pfbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !pl.G3(this)) {
                    pfbVar.fullScroll(es7.N1);
                    clearFocus();
                    requestFocus();
                }
                break;
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                vg5 vg5Var3 = usersSelectActivity.R;
                if (vg5Var3 != null) {
                    vg5Var3.a();
                    usersSelectActivity.R = null;
                }
                if (motionEvent.getAction() == 0 && !pl.G3(this)) {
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
                otc otcVar = ((wtc) this.O1).L;
                if (i2 != 0 && layout != null && otcVar != null) {
                    float maxTextHeight = otcVar.getMaxTextHeight();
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
