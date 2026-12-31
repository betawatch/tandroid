// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kj9 extends View {
    public final co9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final uh7 e;
    public final /* synthetic */ nj9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj9(nj9 nj9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = nj9Var;
        this.b = i;
        int i2 = nj9Var.n;
        int d = c50.d(32.0f, pm.q.x, pm.M(240.0f));
        wue wueVar = nj9Var.r;
        jj9 jj9Var = new jj9(this, (byte) 0);
        fp9 fp9Var = new fp9(i2, d, wueVar);
        SpannableStringBuilder l = fp9Var.l(pageButton.text, fp9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        co9 co9Var = new co9(fp9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, jj9Var);
        this.a = co9Var;
        this.e = new uh7(this, i, (byte) 18);
        co9Var.e = co9Var.h();
        setContentDescription(eq9.l(pageButton.text));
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
        pm.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        co9 co9Var = this.a;
        canvas.translate(0.0f, (height - co9Var.c()) / 2.0f);
        co9Var.a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        co9 co9Var = this.a;
        setMeasuredDimension(co9Var.e, pm.M(8.0f) + co9Var.c());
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
        nj9 nj9Var;
        lj9 lj9Var;
        hm0 hm0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        uh7 uh7Var = this.e;
        co9 co9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            co9Var.m(true);
            pm.i3(uh7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            co9Var.m(false);
            pm.r(uh7Var);
            if (z && (lj9Var = (nj9Var = this.f).I) != null && (hm0Var = nj9Var.a) != null) {
                om9 om9Var = ((gm9) lj9Var).a;
                wjc wjcVar = hm0Var.b;
                if (wjcVar instanceof hkc) {
                    hkc hkcVar = (hkc) wjcVar;
                    int i = this.b;
                    if (i >= 0 && i < hkcVar.buttons.size()) {
                        dl9 dl9Var = om9Var.U3;
                        if (dl9Var != null) {
                            dl9Var.d();
                        }
                        TL_keyboard.PageButton pageButton = hkcVar.buttons.get(i);
                        if (pageButton != null) {
                            src srcVar = pageButton.style;
                            if (srcVar != null) {
                                if (srcVar.bg_primary) {
                                    c = 2;
                                } else if (srcVar.bg_danger) {
                                    c = 3;
                                } else if (srcVar.bg_success) {
                                    c = 0;
                                }
                                if (srcVar == null) {
                                    srcVar = new src();
                                }
                                srcVar.flags = 0;
                                srcVar.bg_primary = c != 1;
                                srcVar.bg_danger = c != 2;
                                srcVar.bg_success = c != 3;
                                srcVar.link = false;
                                pageButton.style = srcVar;
                            }
                            c = 1;
                            if (srcVar == null) {
                            }
                            srcVar.flags = 0;
                            srcVar.bg_primary = c != 1;
                            srcVar.bg_danger = c != 2;
                            srcVar.bg_success = c != 3;
                            srcVar.link = false;
                            pageButton.style = srcVar;
                        }
                        om9Var.j3.O(false);
                        dl9 dl9Var2 = om9Var.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.h();
                        }
                        om9Var.s3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                co9Var.m(false);
                pm.r(uh7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                co9Var.m(false);
                pm.r(uh7Var);
                return true;
            }
        }
        return true;
    }
}
