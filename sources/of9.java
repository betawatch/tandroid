// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class of9 extends View {
    public final xj9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final ff7 e;
    public final /* synthetic */ qf9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of9(qf9 qf9Var, Context context, qkc qkcVar, int i) {
        super(context);
        this.f = qf9Var;
        this.b = i;
        int i2 = qf9Var.n;
        int d = b50.d(32.0f, pm.q.x, pm.M(240.0f));
        ave aveVar = qf9Var.r;
        xs8 xs8Var = new xs8(this, (byte) 29);
        al9 al9Var = new al9(i2, d, aveVar);
        SpannableStringBuilder l = al9Var.l(qkcVar.text, al9.Q(16, 13));
        bxb bxbVar = qkcVar.type;
        xj9 xj9Var = new xj9(al9Var, d, l, qkcVar, bxbVar, qkcVar.style, bxbVar instanceof fxb, false, false, false, false, Boolean.FALSE, xs8Var);
        this.a = xj9Var;
        this.e = new ff7(this, i, (byte) 18);
        xj9Var.e = xj9Var.h();
        setContentDescription(gqg.l(qkcVar.text));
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
        this.a.a.f(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        xj9 xj9Var = this.a;
        canvas.translate(0.0f, (height - xj9Var.c()) / 2.0f);
        xj9Var.a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        xj9 xj9Var = this.a;
        setMeasuredDimension(xj9Var.e, pm.M(8.0f) + xj9Var.c());
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c0  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qf9 qf9Var;
        hi9 hi9Var;
        em0 em0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        ff7 ff7Var = this.e;
        xj9 xj9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            xj9Var.m(true);
            pm.i3(ff7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            xj9Var.m(false);
            pm.r(ff7Var);
            if (z && (hi9Var = (qf9Var = this.f).I) != null && (em0Var = qf9Var.a) != null) {
                ni9 ni9Var = hi9Var.a;
                oic oicVar = em0Var.b;
                if (oicVar instanceof zic) {
                    zic zicVar = (zic) oicVar;
                    int i = this.b;
                    if (i >= 0 && i < zicVar.buttons.size()) {
                        gh9 gh9Var = ni9Var.U3;
                        if (gh9Var != null) {
                            gh9Var.d();
                        }
                        qkc qkcVar = zicVar.buttons.get(i);
                        if (qkcVar != null) {
                            orc orcVar = qkcVar.style;
                            if (orcVar != null) {
                                if (orcVar.bg_primary) {
                                    c = 2;
                                } else if (orcVar.bg_danger) {
                                    c = 3;
                                } else if (orcVar.bg_success) {
                                    c = 0;
                                }
                                if (orcVar == null) {
                                    orcVar = new orc();
                                }
                                orcVar.flags = 0;
                                orcVar.bg_primary = c != 1;
                                orcVar.bg_danger = c != 2;
                                orcVar.bg_success = c != 3;
                                orcVar.link = false;
                                qkcVar.style = orcVar;
                            }
                            c = 1;
                            if (orcVar == null) {
                            }
                            orcVar.flags = 0;
                            orcVar.bg_primary = c != 1;
                            orcVar.bg_danger = c != 2;
                            orcVar.bg_success = c != 3;
                            orcVar.link = false;
                            qkcVar.style = orcVar;
                        }
                        ni9Var.j3.O(false);
                        gh9 gh9Var2 = ni9Var.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.h();
                        }
                        ni9Var.s3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                xj9Var.m(false);
                pm.r(ff7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                xj9Var.m(false);
                pm.r(ff7Var);
                return true;
            }
        }
        return true;
    }
}
