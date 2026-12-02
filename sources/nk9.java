// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class nk9 extends View {
    public final op9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final ni7 e;
    public final /* synthetic */ qk9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk9(qk9 qk9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = qk9Var;
        this.b = i;
        int i2 = qk9Var.n;
        int d = z00.d(32.0f, ol.q.x, ol.M(240.0f));
        stb stbVar = qk9Var.r;
        ua9 ua9Var = new ua9(this, (byte) 9);
        rq9 rq9Var = new rq9(i2, d, stbVar);
        SpannableStringBuilder l = rq9Var.l(pageButton.text, rq9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        op9 op9Var = new op9(rq9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, ua9Var);
        this.a = op9Var;
        this.e = new ni7(this, i, (byte) 15);
        op9Var.e = op9Var.h();
        setContentDescription(wr9.l(pageButton.text));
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
        op9 op9Var = this.a;
        canvas.translate(0.0f, (height - op9Var.c()) / 2.0f);
        op9Var.a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        op9 op9Var = this.a;
        setMeasuredDimension(op9Var.e, ol.M(8.0f) + op9Var.c());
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
        qk9 qk9Var;
        ok9 ok9Var;
        jl0 jl0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        ni7 ni7Var = this.e;
        op9 op9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            op9Var.m(true);
            ol.e3(ni7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            op9Var.m(false);
            ol.r(ni7Var);
            if (z && (ok9Var = (qk9Var = this.f).F) != null && (jl0Var = qk9Var.a) != null) {
                yn9 yn9Var = ((qn9) ok9Var).a;
                TL_iv.PageBlock pageBlock = jl0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        lm9 lm9Var = yn9Var.R3;
                        if (lm9Var != null) {
                            lm9Var.d();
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
                        yn9Var.g3.O(false);
                        lm9 lm9Var2 = yn9Var.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.h();
                        }
                        yn9Var.p3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                op9Var.m(false);
                ol.r(ni7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                op9Var.m(false);
                ol.r(ni7Var);
                return true;
            }
        }
        return true;
    }
}
