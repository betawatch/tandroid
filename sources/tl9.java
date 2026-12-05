// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tl9 extends View {
    public final sq9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final yi7 e;
    public final /* synthetic */ wl9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl9(wl9 wl9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = wl9Var;
        this.b = i;
        int i2 = wl9Var.n;
        int d = a10.d(32.0f, pl.q.x, pl.M(240.0f));
        hvb hvbVar = wl9Var.r;
        l79 l79Var = new l79(this, (byte) 14);
        vr9 vr9Var = new vr9(i2, d, hvbVar);
        SpannableStringBuilder l = vr9Var.l(pageButton.text, vr9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        sq9 sq9Var = new sq9(vr9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, l79Var);
        this.a = sq9Var;
        this.e = new yi7(this, i, (byte) 17);
        sq9Var.e = sq9Var.h();
        setContentDescription(bt9.l(pageButton.text));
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
        pl.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        sq9 sq9Var = this.a;
        canvas.translate(0.0f, (height - sq9Var.c()) / 2.0f);
        sq9Var.a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        sq9 sq9Var = this.a;
        setMeasuredDimension(sq9Var.e, pl.M(8.0f) + sq9Var.c());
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
        wl9 wl9Var;
        ul9 ul9Var;
        kl0 kl0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        yi7 yi7Var = this.e;
        sq9 sq9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            sq9Var.m(true);
            pl.f3(yi7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            sq9Var.m(false);
            pl.r(yi7Var);
            if (z && (ul9Var = (wl9Var = this.f).F) != null && (kl0Var = wl9Var.a) != null) {
                dp9 dp9Var = ((vo9) ul9Var).a;
                TL_iv.PageBlock pageBlock = kl0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        rn9 rn9Var = dp9Var.R3;
                        if (rn9Var != null) {
                            rn9Var.d();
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
                        dp9Var.g3.O(false);
                        rn9 rn9Var2 = dp9Var.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.h();
                        }
                        dp9Var.p3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                sq9Var.m(false);
                pl.r(yi7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                sq9Var.m(false);
                pl.r(yi7Var);
                return true;
            }
        }
        return true;
    }
}
