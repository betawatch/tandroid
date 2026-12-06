// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class em9 extends View {
    public final dr9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final ej7 e;
    public final /* synthetic */ hm9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em9(hm9 hm9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = hm9Var;
        this.b = i;
        int i2 = hm9Var.n;
        int d = f10.d(32.0f, ul.q.x, ul.M(240.0f));
        nvb nvbVar = hm9Var.r;
        u79 u79Var = new u79(this, (byte) 14);
        gs9 gs9Var = new gs9(i2, d, nvbVar);
        SpannableStringBuilder l = gs9Var.l(pageButton.text, gs9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        dr9 dr9Var = new dr9(gs9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, u79Var);
        this.a = dr9Var;
        this.e = new ej7(this, i, (byte) 17);
        dr9Var.e = dr9Var.h();
        setContentDescription(mt9.l(pageButton.text));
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
        ul.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        dr9 dr9Var = this.a;
        canvas.translate(0.0f, (height - dr9Var.c()) / 2.0f);
        dr9Var.a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        dr9 dr9Var = this.a;
        setMeasuredDimension(dr9Var.e, ul.M(8.0f) + dr9Var.c());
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
        hm9 hm9Var;
        fm9 fm9Var;
        ql0 ql0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        ej7 ej7Var = this.e;
        dr9 dr9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            dr9Var.m(true);
            ul.f3(ej7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            dr9Var.m(false);
            ul.r(ej7Var);
            if (z && (fm9Var = (hm9Var = this.f).F) != null && (ql0Var = hm9Var.a) != null) {
                op9 op9Var = ((gp9) fm9Var).a;
                TL_iv.PageBlock pageBlock = ql0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        co9 co9Var = op9Var.S3;
                        if (co9Var != null) {
                            co9Var.d();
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
                        op9Var.h3.O(false);
                        co9 co9Var2 = op9Var.S3;
                        if (co9Var2 != null) {
                            co9Var2.h();
                        }
                        op9Var.q3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                dr9Var.m(false);
                ul.r(ej7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                dr9Var.m(false);
                ul.r(ej7Var);
                return true;
            }
        }
        return true;
    }
}
