// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ao9 extends View {
    public final ct9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final mi7 e;
    public final /* synthetic */ do9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao9(do9 do9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = do9Var;
        this.b = i;
        int i2 = do9Var.n;
        int d = o40.d(32.0f, bm.q.x, bm.M(240.0f));
        cyb cybVar = do9Var.r;
        j49 j49Var = new j49(this, (byte) 22);
        gu9 gu9Var = new gu9(i2, d, cybVar);
        SpannableStringBuilder l = gu9Var.l(pageButton.text, gu9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        ct9 ct9Var = new ct9(gu9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, j49Var);
        this.a = ct9Var;
        this.e = new mi7(this, i, (byte) 18);
        ct9Var.e = ct9Var.i();
        setContentDescription(lv9.l(pageButton.text));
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
        ct9 ct9Var = this.a;
        canvas.translate(0.0f, (height - ct9Var.d()) / 2.0f);
        ct9Var.b(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ct9 ct9Var = this.a;
        setMeasuredDimension(ct9Var.e, bm.M(8.0f) + ct9Var.d());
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
        do9 do9Var;
        bo9 bo9Var;
        wl0 wl0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        mi7 mi7Var = this.e;
        ct9 ct9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            ct9Var.n(true);
            bm.g3(mi7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            ct9Var.n(false);
            bm.r(mi7Var);
            if (z && (bo9Var = (do9Var = this.f).F) != null && (wl0Var = do9Var.a) != null) {
                mr9 mr9Var = ((er9) bo9Var).a;
                TL_iv.PageBlock pageBlock = wl0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        aq9 aq9Var = mr9Var.S3;
                        if (aq9Var != null) {
                            aq9Var.d();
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
                        mr9Var.h3.O(false);
                        aq9 aq9Var2 = mr9Var.S3;
                        if (aq9Var2 != null) {
                            aq9Var2.h();
                        }
                        mr9Var.q3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                ct9Var.n(false);
                bm.r(mi7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                ct9Var.n(false);
                bm.r(mi7Var);
                return true;
            }
        }
        return true;
    }
}
