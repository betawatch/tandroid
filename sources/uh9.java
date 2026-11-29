// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class uh9 extends View {
    public final wm9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final rg7 e;
    public final /* synthetic */ xh9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh9(xh9 xh9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = xh9Var;
        this.b = i;
        int i2 = xh9Var.n;
        int d = b10.d(32.0f, hm.q.x, hm.L(240.0f));
        wqb wqbVar = xh9Var.r;
        j89 j89Var = new j89(this, (byte) 7);
        zn9 zn9Var = new zn9(i2, d, wqbVar);
        SpannableStringBuilder l = zn9Var.l(pageButton.text, zn9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        wm9 wm9Var = new wm9(zn9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, j89Var);
        this.a = wm9Var;
        this.e = new rg7(this, i, (byte) 14);
        wm9Var.e = wm9Var.i();
        setContentDescription(ep9.l(pageButton.text));
        setClickable(true);
        setLongClickable(true);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a(this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        hm.r(this.e);
        this.a.a.f(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        wm9 wm9Var = this.a;
        canvas.translate(0.0f, (height - wm9Var.d()) / 2.0f);
        wm9Var.b(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        wm9 wm9Var = this.a;
        setMeasuredDimension(wm9Var.e, hm.L(8.0f) + wm9Var.d());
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
        xh9 xh9Var;
        vh9 vh9Var;
        ml0 ml0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        rg7 rg7Var = this.e;
        wm9 wm9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            wm9Var.n(true);
            hm.d3(rg7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            wm9Var.n(false);
            hm.r(rg7Var);
            if (z && (vh9Var = (xh9Var = this.f).F) != null && (ml0Var = xh9Var.a) != null) {
                hl9 hl9Var = ((zk9) vh9Var).a;
                TL_iv.PageBlock pageBlock = ml0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        uj9 uj9Var = hl9Var.R3;
                        if (uj9Var != null) {
                            uj9Var.d();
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
                        hl9Var.g3.O(false);
                        uj9 uj9Var2 = hl9Var.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.h();
                        }
                        hl9Var.p3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                wm9Var.n(false);
                hm.r(rg7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                wm9Var.n(false);
                hm.r(rg7Var);
                return true;
            }
        }
        return true;
    }
}
