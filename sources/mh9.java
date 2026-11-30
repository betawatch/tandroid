// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mh9 extends View {
    public final mm9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final vf7 e;
    public final /* synthetic */ ph9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh9(ph9 ph9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = ph9Var;
        this.b = i;
        int i2 = ph9Var.n;
        int d = b00.d(32.0f, gl.q.x, gl.M(240.0f));
        kqb kqbVar = ph9Var.r;
        d89 d89Var = new d89(this, (byte) 6);
        pn9 pn9Var = new pn9(i2, d, kqbVar);
        SpannableStringBuilder l = pn9Var.l(pageButton.text, pn9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        mm9 mm9Var = new mm9(pn9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, d89Var);
        this.a = mm9Var;
        this.e = new vf7(this, i, (byte) 15);
        mm9Var.e = mm9Var.h();
        setContentDescription(uo9.l(pageButton.text));
        setClickable(true);
        setLongClickable(true);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a.i(this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        gl.r(this.e);
        this.a.a.f(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        mm9 mm9Var = this.a;
        canvas.translate(0.0f, (height - mm9Var.c()) / 2.0f);
        mm9Var.a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        mm9 mm9Var = this.a;
        setMeasuredDimension(mm9Var.e, gl.M(8.0f) + mm9Var.c());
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
        ph9 ph9Var;
        nh9 nh9Var;
        mk0 mk0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        vf7 vf7Var = this.e;
        mm9 mm9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            mm9Var.m(true);
            gl.e3(vf7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            mm9Var.m(false);
            gl.r(vf7Var);
            if (z && (nh9Var = (ph9Var = this.f).F) != null && (mk0Var = ph9Var.a) != null) {
                xk9 xk9Var = ((pk9) nh9Var).a;
                TL_iv.PageBlock pageBlock = mk0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        kj9 kj9Var = xk9Var.R3;
                        if (kj9Var != null) {
                            kj9Var.d();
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
                        xk9Var.g3.O(false);
                        kj9 kj9Var2 = xk9Var.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.h();
                        }
                        xk9Var.p3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                mm9Var.m(false);
                gl.r(vf7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                mm9Var.m(false);
                gl.r(vf7Var);
                return true;
            }
        }
        return true;
    }
}
