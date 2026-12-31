// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tg5 extends FrameLayout implements tue {
    public int H;
    public boolean I;
    public final byte J;
    public ValueAnimator K;
    public boolean L;
    public float M;
    public final Paint N;
    public final boolean O;
    public final boolean P;
    public final wue Q;
    public final un R;
    public boolean S;
    public long T;
    public qrc U;
    public boolean V;
    public jq8 W;
    public final wf0 a;
    public Drawable a0;
    public final yg0 b;
    public Paint b0;
    public final kpa c;
    public int c0;
    public final xg2 d;
    public final nd0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    /* JADX WARN: Multi-variable type inference failed */
    public tg5(int i, int i2, wue wueVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = zhf.w0;
        this.R = new un(this, 0L, 350L, t43.h);
        this.Q = wueVar;
        this.w = i;
        this.O = z2;
        this.I = false;
        this.J = i2;
        this.P = z;
        this.e = new nd0((wue) null);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(24.0f));
        boolean z3 = rf6.a0;
        addView(wf0Var, g2i.d(46, 46.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i2 + 13, 6.0f, z3 ? i2 + 13 : 0.0f, 0.0f));
        yg0 yg0Var = new yg0(context, (byte) 2);
        this.b = yg0Var;
        ws7.i(yg0Var);
        bwe.W(yg0Var, z2 ? ave.Wg : ave.A6, wueVar);
        yg0Var.setTypeface(pm.o());
        yg0Var.setTextSize(16);
        yg0Var.setGravity((rf6.a0 ? 5 : 3) | 48);
        boolean z4 = rf6.a0;
        addView(yg0Var, g2i.d(-1, 20.0f, (z4 ? 5 : 3) | 48, (z4 ? 28 : 72) + i2, 10.0f, (z4 ? 72 : 28) + i2, 0.0f));
        kpa kpaVar = new kpa(context);
        this.c = kpaVar;
        kpaVar.setTextSize(14);
        kpaVar.setGravity((rf6.a0 ? 5 : 3) | 48);
        boolean z5 = rf6.a0;
        addView(kpaVar, g2i.d(-1, 20.0f, (z5 ? 5 : 3) | 48, (z5 ? 28 : 72) + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            xg2 xg2Var = new xg2(21, wueVar, context);
            this.d = xg2Var;
            xg2Var.b(-1, ave.X5, ave.e7);
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(3);
            boolean z6 = rf6.a0;
            addView(xg2Var, g2i.d(24, 24.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : i2 + 40, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.N = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pm.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static nd0 a(boolean z) {
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.f(8);
        nd0Var.p = z ? 0.8f : 1.1f;
        nd0Var.h(ave.v0(null, ave.N7, false), ave.v0(null, ave.U7, false));
        return nd0Var;
    }

    public static in2 b(Context context, boolean z) {
        in2 in2Var = new in2(new vj5(new jq8(ave.vk, ave.uk, -1, -1, null), (byte) 5), context.getResources().getDrawable(R.drawable.msg_settings_premium), 0, 0);
        if (z) {
            int M = pm.M(18.0f);
            int M2 = pm.M(18.0f);
            in2Var.e = M;
            in2Var.f = M2;
        }
        return in2Var;
    }

    public final void c(boolean z, boolean z2) {
        xg2 xg2Var = this.d;
        if (xg2Var != null) {
            xg2Var.a(z, z2);
            return;
        }
        if (this.w != 2 || this.L == z) {
            return;
        }
        this.L = z;
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new nb4((Object) this, (byte) 22));
            this.K.addListener(new qg4((Object) this, (byte) 13));
            this.K.setDuration(180L);
            this.K.setInterpolator(t43.g);
            this.K.start();
        } else {
            float f = this.L ? 0.82f : 1.0f;
            wf0 wf0Var = this.a;
            wf0Var.setScaleX(f);
            wf0Var.setScaleY(this.L ? 0.82f : 1.0f);
            this.M = this.L ? 1.0f : 0.0f;
        }
        invalidate();
    }

    public final void d(Object obj, CharSequence charSequence, CharSequence charSequence2) {
        this.f = obj;
        this.n = charSequence2;
        this.h = charSequence;
        this.I = false;
        this.r = false;
        this.s = false;
        f(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        jq8 jq8Var;
        super.dispatchDraw(canvas);
        float e = this.R.e(this.S);
        if (e > 0.0f) {
            wf0 wf0Var = this.a;
            float height = (wf0Var.getHeight() / 2.0f) + wf0Var.getY() + pm.M(18.0f);
            float width = (wf0Var.getWidth() / 2.0f) + wf0Var.getX() + pm.M(18.0f);
            canvas.save();
            Paint paint2 = ave.q0;
            int i = ave.X5;
            wue wueVar = this.Q;
            paint2.setColor(ave.u0(i, wueVar));
            canvas.drawCircle(width, height, pm.M(11.33f) * e, ave.q0);
            if (this.U == null) {
                jq8 jq8Var2 = this.W;
                if (jq8Var2 == null) {
                    jq8 jq8Var3 = new jq8(ave.uk, ave.vk, -1, -1, this.Q);
                    this.W = jq8Var3;
                    jq8Var = jq8Var3;
                } else {
                    jq8Var = jq8Var2;
                }
                jq8Var.d((int) (width - pm.M(10.0f)), 0.0f, (int) (height - pm.M(10.0f)), (int) (pm.M(10.0f) + width), 0.0f, (int) (pm.M(10.0f) + height));
                paint = this.W.f;
            } else {
                Paint paint3 = this.b0;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.b0 = paint3;
                }
                paint3.setColor(ave.u0(ave.W7, wueVar));
                paint = this.b0;
            }
            canvas.drawCircle(width, height, pm.M(10.0f) * e, paint);
            if (this.a0 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.a0 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.a0.setBounds((int) (width - (((r2.getIntrinsicWidth() / 2.0f) * 0.875f) * e)), (int) (height - (((this.a0.getIntrinsicHeight() / 2.0f) * 0.875f) * e)), (int) (((this.a0.getIntrinsicWidth() / 2.0f) * 0.875f * e) + width), (int) (((this.a0.getIntrinsicHeight() / 2.0f) * 0.875f * e) + height));
            this.a0.setAlpha((int) (e * 255.0f));
            this.a0.draw(canvas);
            canvas.restore();
        }
    }

    public final void e(TLObject tLObject, String str, String str2, boolean z) {
        d(tLObject, str, str2);
        this.I = z;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i) {
        String str;
        iqb iqbVar;
        String str2;
        String str3;
        t9d t9dVar;
        CharSequence charSequence;
        char c;
        Object obj = this.f;
        if (obj == null || this.r || this.s) {
            return;
        }
        boolean z = obj instanceof String;
        wue wueVar = this.Q;
        xg2 xg2Var = this.d;
        boolean z2 = this.O;
        wf0 wf0Var = this.a;
        yg0 yg0Var = this.b;
        nd0 nd0Var = this.e;
        kpa kpaVar = this.c;
        if (z) {
            ((FrameLayout.LayoutParams) yg0Var.getLayoutParams()).topMargin = pm.M(15.0f);
            ViewGroup.LayoutParams layoutParams = wf0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = wf0Var.getLayoutParams();
            int M = pm.M(38.0f);
            layoutParams2.height = M;
            layoutParams.width = M;
            if (xg2Var != null) {
                ((FrameLayout.LayoutParams) xg2Var.getLayoutParams()).topMargin = pm.M(25.0f);
                if (rf6.a0) {
                    ((FrameLayout.LayoutParams) xg2Var.getLayoutParams()).rightMargin = pm.M(31.0f);
                } else {
                    ((FrameLayout.LayoutParams) xg2Var.getLayoutParams()).leftMargin = pm.M(32.0f);
                }
            }
            String str4 = (String) this.f;
            str4.getClass();
            char c2 = 65535;
            switch (str4.hashCode()) {
                case -1716307998:
                    if (str4.equals("archived")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1237460524:
                    if (str4.equals("groups")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1197490811:
                    if (str4.equals("non_contacts")) {
                        c = 2;
                        c2 = c;
                        break;
                    }
                    break;
                case -567451565:
                    if (str4.equals("contacts")) {
                        c = 3;
                        c2 = c;
                        break;
                    }
                    break;
                case -268161860:
                    if (str4.equals("new_chats")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 3029900:
                    if (str4.equals("bots")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 3496342:
                    if (str4.equals("read")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 104264043:
                    if (str4.equals("muted")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 151051367:
                    if (str4.equals("existing_chats")) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 1432626128:
                    if (str4.equals("channels")) {
                        c2 = '\t';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    nd0Var.f(11);
                    break;
                case 1:
                    nd0Var.f(6);
                    break;
                case 2:
                    nd0Var.f(5);
                    break;
                case 3:
                    nd0Var.f(4);
                    break;
                case 4:
                    nd0Var.f(24);
                    break;
                case 5:
                    nd0Var.f(8);
                    break;
                case 6:
                    nd0Var.f(10);
                    break;
                case 7:
                    nd0Var.f(9);
                    break;
                case '\b':
                    nd0Var.f(23);
                    break;
                case '\t':
                    nd0Var.f(7);
                    break;
            }
            this.y = null;
            yg0Var.l(this.h, true);
            kpaVar.l(null, false);
            wf0Var.p(null, "50_50", nd0Var);
        } else {
            CharSequence charSequence2 = this.n;
            if (charSequence2 == null || !TextUtils.isEmpty(charSequence2)) {
                ((FrameLayout.LayoutParams) yg0Var.getLayoutParams()).topMargin = pm.M(10.0f);
            } else {
                ((FrameLayout.LayoutParams) yg0Var.getLayoutParams()).topMargin = pm.M(19.0f);
            }
            ViewGroup.LayoutParams layoutParams3 = wf0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams4 = wf0Var.getLayoutParams();
            int M2 = pm.M(46.0f);
            layoutParams4.height = M2;
            layoutParams3.width = M2;
            if (xg2Var != null) {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) xg2Var.getLayoutParams();
                int M3 = pm.M(29.0f);
                byte b = this.J;
                layoutParams5.topMargin = M3 + b;
                if (rf6.a0) {
                    ((FrameLayout.LayoutParams) xg2Var.getLayoutParams()).rightMargin = pm.M(40.0f) + b;
                } else {
                    ((FrameLayout.LayoutParams) xg2Var.getLayoutParams()).leftMargin = pm.M(40.0f) + b;
                }
            }
            Object obj2 = this.f;
            if (!(obj2 instanceof s8d)) {
                iqb iqbVar2 = (iqb) obj2;
                wsb wsbVar = iqbVar2.photo;
                TLRPC.FileLocation fileLocation = wsbVar != null ? wsbVar.photo_small : null;
                if (i != 0) {
                    int i2 = gg7.A5;
                    boolean z3 = ((i & 2) == 0 || fileLocation == null) ? false : true;
                    if (z3 || this.h != null || (str2 = this.y) == null || (i & 1) == 0) {
                        str = null;
                    } else {
                        str = iqbVar2.title;
                        if (!str.equals(str2)) {
                            z3 = true;
                        }
                    }
                    if (!z3) {
                        return;
                    }
                } else {
                    str = null;
                }
                nd0Var.o(iqbVar2);
                CharSequence charSequence3 = this.h;
                if (charSequence3 != null) {
                    this.y = null;
                    yg0Var.l(charSequence3, true);
                } else {
                    if (str == null) {
                        str = iqbVar2.title;
                    }
                    this.y = str;
                    yg0Var.l(str, false);
                }
                if (this.n == null) {
                    int i3 = ave.s6;
                    kpaVar.setTag(Integer.valueOf(i3));
                    if (z2) {
                        i3 = ave.Xg;
                    }
                    bwe.W(kpaVar, i3, null);
                    kpaVar.setEmojiColor(kpaVar.getTextColor());
                    if (iqbVar2.participants_count != 0) {
                        if (!gd2.T(iqbVar2) || iqbVar2.megagroup) {
                            kpaVar.l(rf6.G(iqbVar2.participants_count, "Members", new Object[0]), false);
                        } else {
                            kpaVar.l(rf6.G(iqbVar2.participants_count, "Subscribers", new Object[0]), false);
                        }
                    } else if (iqbVar2.has_geo) {
                        kpaVar.l(rf6.M0(2131748248, null), false);
                    } else if (gd2.t0(iqbVar2)) {
                        if (!gd2.T(iqbVar2) || iqbVar2.megagroup) {
                            kpaVar.l(rf6.M0(2131748244, null), false);
                        } else {
                            kpaVar.l(rf6.M0(2131752247, null), false);
                        }
                    } else if (!gd2.T(iqbVar2) || iqbVar2.megagroup) {
                        kpaVar.l(rf6.M0(2131748247, null), false);
                    } else {
                        kpaVar.l(rf6.M0(2131752258, null), false);
                    }
                }
                wf0Var.g(iqbVar2, nd0Var);
                iqbVar = iqbVar2;
                wf0Var.setRoundRadius(pm.M((iqbVar == null && iqbVar.forum) ? 14.0f : 24.0f));
                charSequence = this.n;
                if (charSequence != null) {
                    kpaVar.l(charSequence, true);
                    int i4 = ave.s6;
                    kpaVar.setTag(Integer.valueOf(i4));
                    if (z2) {
                        i4 = ave.Xg;
                    }
                    bwe.W(kpaVar, i4, wueVar);
                    kpaVar.setEmojiColor(kpaVar.getTextColor());
                }
                g();
            }
            s8d s8dVar = (s8d) obj2;
            if (this.P && iif.D(s8dVar)) {
                yg0Var.l(rf6.M0(2131745430, null), true);
                kpaVar.l(null, false);
                nd0Var.f(1);
                wf0Var.n(null, "50_50", nd0Var, s8dVar);
                ((FrameLayout.LayoutParams) yg0Var.getLayoutParams()).topMargin = pm.M(19.0f);
                return;
            }
            q9d q9dVar = s8dVar.photo;
            TLRPC.FileLocation fileLocation2 = q9dVar != null ? q9dVar.photo_small : null;
            if (i != 0) {
                int i5 = gg7.A5;
                boolean z4 = ((i & 2) == 0 || fileLocation2 == null) ? false : true;
                if (this.n == null && !z4 && (i & 4) != 0) {
                    t9d t9dVar2 = s8dVar.status;
                    if ((t9dVar2 != null ? t9dVar2.expires : 0) != this.H) {
                        z4 = true;
                    }
                }
                if (z4 || this.h != null || this.y == null || (i & 1) == 0) {
                    str3 = null;
                } else {
                    str3 = iif.r(s8dVar);
                    if (!str3.equals(this.y)) {
                        z4 = true;
                    }
                }
                if (!z4) {
                    return;
                }
            } else {
                str3 = null;
            }
            nd0Var.p(s8dVar);
            t9d t9dVar3 = s8dVar.status;
            this.H = t9dVar3 != null ? t9dVar3.expires : 0;
            CharSequence charSequence4 = this.h;
            if (charSequence4 != null) {
                this.y = null;
                yg0Var.l(charSequence4, true);
            } else {
                if (str3 == null) {
                    str3 = iif.r(s8dVar);
                }
                this.y = str3;
                yg0Var.l(str3, false);
            }
            if (this.n == null) {
                if (s8dVar.bot) {
                    int i6 = ave.s6;
                    kpaVar.setTag(Integer.valueOf(i6));
                    if (z2) {
                        i6 = ave.Xg;
                    }
                    bwe.W(kpaVar, i6, wueVar);
                    kpaVar.l(rf6.M0(2131753111, null), false);
                } else {
                    long j = s8dVar.id;
                    int i7 = this.x;
                    if (j == zhf.h(i7).e() || (((t9dVar = s8dVar.status) != null && t9dVar.expires > ConnectionsManager.getInstance(i7).getCurrentTime()) || gg7.w1(i7).f0.containsKey(Long.valueOf(s8dVar.id)))) {
                        int i8 = ave.h6;
                        kpaVar.setTag(Integer.valueOf(i8));
                        if (z2) {
                            i8 = ave.Yg;
                        }
                        bwe.W(kpaVar, i8, wueVar);
                        kpaVar.l(rf6.M0(2131747358, null), false);
                    } else {
                        int i9 = ave.s6;
                        kpaVar.setTag(Integer.valueOf(i9));
                        if (z2) {
                            i9 = ave.Xg;
                        }
                        bwe.W(kpaVar, i9, wueVar);
                        kpaVar.l(rf6.d0(i7, s8dVar, null, null), false);
                    }
                }
                kpaVar.setEmojiColor(kpaVar.getTextColor());
            }
            wf0Var.g(s8dVar, nd0Var);
        }
        iqbVar = null;
        wf0Var.setRoundRadius(pm.M((iqbVar == null && iqbVar.forum) ? 14.0f : 24.0f));
        charSequence = this.n;
        if (charSequence != null) {
        }
        g();
    }

    public final void g() {
        nrc nrcVar = null;
        if (this.V) {
            qrc qrcVar = this.U;
            if (qrcVar != null) {
                nrcVar = qrcVar;
            } else if (this.f instanceof s8d) {
                nrcVar = gg7.w1(this.x).R2(((s8d) this.f).id);
            }
        }
        boolean z = nrcVar instanceof qrc;
        if (this.S == z && this.T == nth.j(nrcVar)) {
            return;
        }
        this.S = z;
        this.T = nth.j(nrcVar);
        this.R.g(this.S, true);
        invalidate();
    }

    public xg2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public kpa getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.R.e(this.S);
        wue wueVar = this.Q;
        if (e <= 0.0f && this.w == 2 && (this.L || this.M > 0.0f)) {
            int u0 = ave.u0(ave.Q6, wueVar);
            Paint paint = this.N;
            paint.setColor(u0);
            wf0 wf0Var = this.a;
            canvas.drawCircle((wf0Var.getMeasuredWidth() / 2) + wf0Var.getLeft(), (wf0Var.getMeasuredHeight() / 2) + wf0Var.getTop(), (pm.M(4.0f) * this.M) + pm.M(18.0f), paint);
        }
        if (this.I) {
            boolean z = rf6.a0;
            byte b = this.J;
            int M = pm.M(z ? 0.0f : b + 72);
            int measuredWidth = getMeasuredWidth() - pm.M(rf6.a0 ? b + 72 : 0.0f);
            if (!this.O) {
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), ave.V0(wueVar));
            } else {
                ave.i0.setColor(ave.u0(ave.Pg, wueVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), ave.i0);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        xg2 xg2Var = this.d;
        if (xg2Var != null ? xg2Var.a.q : this.L) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        Object obj = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pm.M((!(obj instanceof String) || "premium".equalsIgnoreCase((String) obj) || "miniapps".equalsIgnoreCase((String) this.f)) ? 58.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setCheckBoxEnabled(boolean z) {
        xg2 xg2Var = this.d;
        if (xg2Var != null) {
            xg2Var.setEnabled(z);
        }
    }

    public void setDrawDivider(boolean z) {
        this.I = z;
        invalidate();
    }

    public void setForbiddenCheck(boolean z) {
        this.d.setForbidden(z);
    }

    @Override // tue
    public final void updateColors() {
        int textColor;
        kpa kpaVar = this.c;
        if (kpaVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = kpaVar.getTextColor()) != this.c0) {
                    this.c0 = textColor;
                    kpaVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        wf0 wf0Var = this.a;
        if (wf0Var != null) {
            wf0Var.invalidate();
        }
        try {
            if (!this.s || wf0Var == null) {
                return;
            }
            Drawable s = wf0Var.getImageReceiver().s();
            if (s instanceof nd0) {
                ((nd0) s).h(ave.v0(null, ave.N7, false), ave.v0(null, ave.U7, false));
                wf0Var.invalidate();
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    public tg5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
