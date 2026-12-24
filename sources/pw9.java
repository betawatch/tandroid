// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class pw9 extends View {
    public final q1a a;
    public final int b;
    public boolean c;
    public boolean d;
    public final ds7 e;
    public final /* synthetic */ sw9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw9(sw9 sw9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = sw9Var;
        this.b = i;
        int i2 = sw9Var.n;
        int d = y50.d(32.0f, cn.q.x, cn.M(240.0f));
        h8c h8cVar = sw9Var.r;
        h99 h99Var = new h99(this, (byte) 28);
        t2a t2aVar = new t2a(i2, d, h8cVar);
        SpannableStringBuilder l = t2aVar.l(pageButton.text, t2a.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        q1a q1aVar = new q1a(t2aVar, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, h99Var);
        this.a = q1aVar;
        this.e = new ds7(this, i, (byte) 18);
        q1aVar.e = q1aVar.h();
        setContentDescription(y3a.l(pageButton.text));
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
        cn.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        q1a q1aVar = this.a;
        canvas.translate(0.0f, (height - q1aVar.c()) / 2.0f);
        q1aVar.a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        q1a q1aVar = this.a;
        setMeasuredDimension(q1aVar.e, cn.M(8.0f) + q1aVar.c());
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
        sw9 sw9Var;
        qw9 qw9Var;
        nn0 nn0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        ds7 ds7Var = this.e;
        q1a q1aVar = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            q1aVar.m(true);
            cn.h3(ds7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            q1aVar.m(false);
            cn.r(ds7Var);
            if (z && (qw9Var = (sw9Var = this.f).I) != null && (nn0Var = sw9Var.a) != null) {
                b0a b0aVar = ((tz9) qw9Var).a;
                TL_iv.PageBlock pageBlock = nn0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        py9 py9Var = b0aVar.U3;
                        if (py9Var != null) {
                            py9Var.d();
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
                        b0aVar.j3.O(false);
                        py9 py9Var2 = b0aVar.U3;
                        if (py9Var2 != null) {
                            py9Var2.h();
                        }
                        b0aVar.s3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                q1aVar.m(false);
                cn.r(ds7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                q1aVar.m(false);
                cn.r(ds7Var);
                return true;
            }
        }
        return true;
    }
}
