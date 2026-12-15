// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class un9 extends View {
    public final ws9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final gi7 e;
    public final /* synthetic */ xn9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un9(xn9 xn9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = xn9Var;
        this.b = i;
        int i2 = xn9Var.n;
        int d = o40.d(32.0f, bm.q.x, bm.M(240.0f));
        rxb rxbVar = xn9Var.r;
        f49 f49Var = new f49(this, (byte) 21);
        zt9 zt9Var = new zt9(i2, d, rxbVar);
        SpannableStringBuilder l = zt9Var.l(pageButton.text, zt9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        ws9 ws9Var = new ws9(zt9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, f49Var);
        this.a = ws9Var;
        this.e = new gi7(this, i, (byte) 18);
        ws9Var.e = ws9Var.i();
        setContentDescription(ev9.l(pageButton.text));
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
        bm.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        ws9 ws9Var = this.a;
        canvas.translate(0.0f, (height - ws9Var.d()) / 2.0f);
        ws9Var.b(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ws9 ws9Var = this.a;
        setMeasuredDimension(ws9Var.e, bm.M(8.0f) + ws9Var.d());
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
        xn9 xn9Var;
        vn9 vn9Var;
        wl0 wl0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        gi7 gi7Var = this.e;
        ws9 ws9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            ws9Var.n(true);
            bm.g3(gi7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            ws9Var.n(false);
            bm.r(gi7Var);
            if (z && (vn9Var = (xn9Var = this.f).F) != null && (wl0Var = xn9Var.a) != null) {
                gr9 gr9Var = ((yq9) vn9Var).a;
                TL_iv.PageBlock pageBlock = wl0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        tp9 tp9Var = gr9Var.S3;
                        if (tp9Var != null) {
                            tp9Var.d();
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
                        gr9Var.h3.O(false);
                        tp9 tp9Var2 = gr9Var.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.h();
                        }
                        gr9Var.q3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                ws9Var.n(false);
                bm.r(gi7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                ws9Var.n(false);
                bm.r(gi7Var);
                return true;
            }
        }
        return true;
    }
}
