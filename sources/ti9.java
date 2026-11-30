// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ti9 extends View {
    public final tn9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final yg7 e;
    public final /* synthetic */ wi9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti9(wi9 wi9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = wi9Var;
        this.b = i;
        int i2 = wi9Var.n;
        int d = b00.d(32.0f, hl.q.x, hl.M(240.0f));
        trb trbVar = wi9Var.r;
        j99 j99Var = new j99(this, (byte) 6);
        wo9 wo9Var = new wo9(i2, d, trbVar);
        SpannableStringBuilder l = wo9Var.l(pageButton.text, wo9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        tn9 tn9Var = new tn9(wo9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, j99Var);
        this.a = tn9Var;
        this.e = new yg7(this, i, (byte) 14);
        tn9Var.e = tn9Var.h();
        setContentDescription(cq9.l(pageButton.text));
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
        hl.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        tn9 tn9Var = this.a;
        canvas.translate(0.0f, (height - tn9Var.c()) / 2.0f);
        tn9Var.a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        tn9 tn9Var = this.a;
        setMeasuredDimension(tn9Var.e, hl.M(8.0f) + tn9Var.c());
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
        wi9 wi9Var;
        ui9 ui9Var;
        mk0 mk0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        yg7 yg7Var = this.e;
        tn9 tn9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            tn9Var.m(true);
            hl.e3(yg7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            tn9Var.m(false);
            hl.r(yg7Var);
            if (z && (ui9Var = (wi9Var = this.f).F) != null && (mk0Var = wi9Var.a) != null) {
                em9 em9Var = ((wl9) ui9Var).a;
                TL_iv.PageBlock pageBlock = mk0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        rk9 rk9Var = em9Var.R3;
                        if (rk9Var != null) {
                            rk9Var.d();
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
                        em9Var.g3.O(false);
                        rk9 rk9Var2 = em9Var.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.h();
                        }
                        em9Var.p3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                tn9Var.m(false);
                hl.r(yg7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                tn9Var.m(false);
                hl.r(yg7Var);
                return true;
            }
        }
        return true;
    }
}
