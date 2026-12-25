// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pv9 extends View {
    public final p0a a;
    public final int b;
    public boolean c;
    public boolean d;
    public final pr7 e;
    public final /* synthetic */ sv9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv9(sv9 sv9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = sv9Var;
        this.b = i;
        int i2 = sv9Var.n;
        int d = y50.d(32.0f, cn.q.x, cn.M(240.0f));
        z6c z6cVar = sv9Var.r;
        ov9 ov9Var = new ov9(this, (byte) 0);
        s1a s1aVar = new s1a(i2, d, z6cVar);
        SpannableStringBuilder l = s1aVar.l(pageButton.text, s1a.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        p0a p0aVar = new p0a(s1aVar, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, ov9Var);
        this.a = p0aVar;
        this.e = new pr7(this, i, (byte) 18);
        p0aVar.e = p0aVar.h();
        setContentDescription(x2a.l(pageButton.text));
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
        p0a p0aVar = this.a;
        canvas.translate(0.0f, (height - p0aVar.c()) / 2.0f);
        p0aVar.a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        p0a p0aVar = this.a;
        setMeasuredDimension(p0aVar.e, cn.M(8.0f) + p0aVar.c());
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
        sv9 sv9Var;
        qv9 qv9Var;
        mn0 mn0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        pr7 pr7Var = this.e;
        p0a p0aVar = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            p0aVar.m(true);
            cn.h3(pr7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            p0aVar.m(false);
            cn.r(pr7Var);
            if (z && (qv9Var = (sv9Var = this.f).I) != null && (mn0Var = sv9Var.a) != null) {
                az9 az9Var = ((sy9) qv9Var).a;
                TL_iv.PageBlock pageBlock = mn0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        ox9 ox9Var = az9Var.U3;
                        if (ox9Var != null) {
                            ox9Var.d();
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
                        az9Var.j3.O(false);
                        ox9 ox9Var2 = az9Var.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.h();
                        }
                        az9Var.s3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                p0aVar.m(false);
                cn.r(pr7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                p0aVar.m(false);
                cn.r(pr7Var);
                return true;
            }
        }
        return true;
    }
}
