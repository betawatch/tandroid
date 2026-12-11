// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class pm9 extends View {
    public final rr9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final jh7 e;
    public final /* synthetic */ sm9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm9(sm9 sm9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = sm9Var;
        this.b = i;
        int i2 = sm9Var.n;
        int d = j10.d(32.0f, am.q.x, am.M(240.0f));
        ewb ewbVar = sm9Var.r;
        b59 b59Var = new b59(this, (byte) 18);
        us9 us9Var = new us9(i2, d, ewbVar);
        SpannableStringBuilder l = us9Var.l(pageButton.text, us9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        rr9 rr9Var = new rr9(us9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, b59Var);
        this.a = rr9Var;
        this.e = new jh7(this, i, (byte) 18);
        rr9Var.e = rr9Var.h();
        setContentDescription(zt9.l(pageButton.text));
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
        am.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        rr9 rr9Var = this.a;
        canvas.translate(0.0f, (height - rr9Var.c()) / 2.0f);
        rr9Var.a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        rr9 rr9Var = this.a;
        setMeasuredDimension(rr9Var.e, am.M(8.0f) + rr9Var.c());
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
        sm9 sm9Var;
        qm9 qm9Var;
        wl0 wl0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        jh7 jh7Var = this.e;
        rr9 rr9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            rr9Var.m(true);
            am.g3(jh7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            rr9Var.m(false);
            am.r(jh7Var);
            if (z && (qm9Var = (sm9Var = this.f).F) != null && (wl0Var = sm9Var.a) != null) {
                cq9 cq9Var = ((up9) qm9Var).a;
                TL_iv.PageBlock pageBlock = wl0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        oo9 oo9Var = cq9Var.S3;
                        if (oo9Var != null) {
                            oo9Var.d();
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
                        cq9Var.h3.O(false);
                        oo9 oo9Var2 = cq9Var.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.h();
                        }
                        cq9Var.q3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                rr9Var.m(false);
                am.r(jh7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                rr9Var.m(false);
                am.r(jh7Var);
                return true;
            }
        }
        return true;
    }
}
