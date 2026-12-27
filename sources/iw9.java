// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class iw9 extends View {
    public final j1a a;
    public final int b;
    public boolean c;
    public boolean d;
    public final xr7 e;
    public final /* synthetic */ lw9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw9(lw9 lw9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = lw9Var;
        this.b = i;
        int i2 = lw9Var.n;
        int d = w50.d(32.0f, an.q.x, an.M(240.0f));
        krd krdVar = lw9Var.r;
        d99 d99Var = new d99(this, (byte) 28);
        m2a m2aVar = new m2a(i2, d, krdVar);
        SpannableStringBuilder l = m2aVar.l(pageButton.text, m2a.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        j1a j1aVar = new j1a(m2aVar, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, d99Var);
        this.a = j1aVar;
        this.e = new xr7(this, i, (byte) 18);
        j1aVar.e = j1aVar.h();
        setContentDescription(r3a.l(pageButton.text));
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
        an.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        j1a j1aVar = this.a;
        canvas.translate(0.0f, (height - j1aVar.c()) / 2.0f);
        j1aVar.a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        j1a j1aVar = this.a;
        setMeasuredDimension(j1aVar.e, an.M(8.0f) + j1aVar.c());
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
        lw9 lw9Var;
        jw9 jw9Var;
        jn0 jn0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        xr7 xr7Var = this.e;
        j1a j1aVar = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            j1aVar.m(true);
            an.i3(xr7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            j1aVar.m(false);
            an.r(xr7Var);
            if (z && (jw9Var = (lw9Var = this.f).I) != null && (jn0Var = lw9Var.a) != null) {
                uz9 uz9Var = ((mz9) jw9Var).a;
                TL_iv.PageBlock pageBlock = jn0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        iy9 iy9Var = uz9Var.U3;
                        if (iy9Var != null) {
                            iy9Var.d();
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
                        uz9Var.j3.O(false);
                        iy9 iy9Var2 = uz9Var.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.h();
                        }
                        uz9Var.s3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                j1aVar.m(false);
                an.r(xr7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                j1aVar.m(false);
                an.r(xr7Var);
                return true;
            }
        }
        return true;
    }
}
