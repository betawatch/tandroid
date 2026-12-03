// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class mk9 extends View {
    public final np9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final mi7 e;
    public final /* synthetic */ pk9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk9(pk9 pk9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = pk9Var;
        this.b = i;
        int i2 = pk9Var.n;
        int d = z00.d(32.0f, ol.q.x, ol.M(240.0f));
        rtb rtbVar = pk9Var.r;
        ta9 ta9Var = new ta9(this, (byte) 9);
        qq9 qq9Var = new qq9(i2, d, rtbVar);
        SpannableStringBuilder l = qq9Var.l(pageButton.text, qq9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        np9 np9Var = new np9(qq9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, ta9Var);
        this.a = np9Var;
        this.e = new mi7(this, i, (byte) 15);
        np9Var.e = np9Var.h();
        setContentDescription(vr9.l(pageButton.text));
        setClickable(true);
        setLongClickable(true);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a.k(this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ol.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        np9 np9Var = this.a;
        canvas.translate(0.0f, (height - np9Var.c()) / 2.0f);
        np9Var.a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        np9 np9Var = this.a;
        setMeasuredDimension(np9Var.e, ol.M(8.0f) + np9Var.c());
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c2  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pk9 pk9Var;
        nk9 nk9Var;
        jl0 jl0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        mi7 mi7Var = this.e;
        np9 np9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            np9Var.m(true);
            ol.e3(mi7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            np9Var.m(false);
            ol.r(mi7Var);
            if (z && (nk9Var = (pk9Var = this.f).F) != null && (jl0Var = pk9Var.a) != null) {
                xn9 xn9Var = ((pn9) nk9Var).a;
                TL_iv.PageBlock pageBlock = jl0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        km9 km9Var = xn9Var.R3;
                        if (km9Var != null) {
                            km9Var.d();
                        }
                        TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i);
                        if (pageButton != null) {
                            TL_keyboard.RichButtonStyle richButtonStyle = pageButton.style;
                            if (richButtonStyle != null) {
                                if (richButtonStyle.bg_primary) {
                                    c = 2;
                                } else if (richButtonStyle.bg_danger) {
                                    c = 3;
                                } else if (richButtonStyle.bg_success) {
                                    c = 0;
                                }
                                if (richButtonStyle == null) {
                                    richButtonStyle = new TL_keyboard.RichButtonStyle();
                                }
                                richButtonStyle.flags = 0;
                                richButtonStyle.bg_primary = c != 1;
                                richButtonStyle.bg_danger = c != 2;
                                richButtonStyle.bg_success = c != 3;
                                richButtonStyle.link = false;
                                pageButton.style = richButtonStyle;
                            }
                            c = 1;
                            if (richButtonStyle == null) {
                            }
                            richButtonStyle.flags = 0;
                            richButtonStyle.bg_primary = c != 1;
                            richButtonStyle.bg_danger = c != 2;
                            richButtonStyle.bg_success = c != 3;
                            richButtonStyle.link = false;
                            pageButton.style = richButtonStyle;
                        }
                        xn9Var.g3.O(false);
                        km9 km9Var2 = xn9Var.R3;
                        if (km9Var2 != null) {
                            km9Var2.h();
                        }
                        xn9Var.p3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                np9Var.m(false);
                ol.r(mi7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                np9Var.m(false);
                ol.r(mi7Var);
                return true;
            }
        }
        return true;
    }
}
