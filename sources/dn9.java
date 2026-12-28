// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dn9 extends View {
    public final cs9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final sk7 e;
    public final /* synthetic */ gn9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn9(gn9 gn9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = gn9Var;
        this.b = i;
        int i2 = gn9Var.n;
        int d = h50.d(32.0f, nm.q.x, nm.M(240.0f));
        wie wieVar = gn9Var.r;
        vm9 vm9Var = new vm9(this, (byte) 1);
        ft9 ft9Var = new ft9(i2, d, wieVar);
        SpannableStringBuilder l = ft9Var.l(pageButton.text, ft9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        cs9 cs9Var = new cs9(ft9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, vm9Var);
        this.a = cs9Var;
        this.e = new sk7(this, i, (byte) 18);
        cs9Var.e = cs9Var.h();
        setContentDescription(ju9.l(pageButton.text));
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
        nm.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        cs9 cs9Var = this.a;
        canvas.translate(0.0f, (height - cs9Var.c()) / 2.0f);
        cs9Var.a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        cs9 cs9Var = this.a;
        setMeasuredDimension(cs9Var.e, nm.M(8.0f) + cs9Var.c());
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
        gn9 gn9Var;
        en9 en9Var;
        nm0 nm0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        sk7 sk7Var = this.e;
        cs9 cs9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            cs9Var.m(true);
            nm.i3(sk7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            cs9Var.m(false);
            nm.r(sk7Var);
            if (z && (en9Var = (gn9Var = this.f).I) != null && (nm0Var = gn9Var.a) != null) {
                mq9 mq9Var = ((eq9) en9Var).a;
                TL_iv.PageBlock pageBlock = nm0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        bp9 bp9Var = mq9Var.U3;
                        if (bp9Var != null) {
                            bp9Var.d();
                        }
                        TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i);
                        if (pageButton != null) {
                            xlc xlcVar = pageButton.style;
                            if (xlcVar != null) {
                                if (xlcVar.bg_primary) {
                                    c = 2;
                                } else if (xlcVar.bg_danger) {
                                    c = 3;
                                } else if (xlcVar.bg_success) {
                                    c = 0;
                                }
                                if (xlcVar == null) {
                                    xlcVar = new xlc();
                                }
                                xlcVar.flags = 0;
                                xlcVar.bg_primary = c != 1;
                                xlcVar.bg_danger = c != 2;
                                xlcVar.bg_success = c != 3;
                                xlcVar.link = false;
                                pageButton.style = xlcVar;
                            }
                            c = 1;
                            if (xlcVar == null) {
                            }
                            xlcVar.flags = 0;
                            xlcVar.bg_primary = c != 1;
                            xlcVar.bg_danger = c != 2;
                            xlcVar.bg_success = c != 3;
                            xlcVar.link = false;
                            pageButton.style = xlcVar;
                        }
                        mq9Var.j3.O(false);
                        bp9 bp9Var2 = mq9Var.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.h();
                        }
                        mq9Var.s3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                cs9Var.m(false);
                nm.r(sk7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                cs9Var.m(false);
                nm.r(sk7Var);
                return true;
            }
        }
        return true;
    }
}
