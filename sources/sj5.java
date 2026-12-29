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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sj5 extends FrameLayout implements rle {
    public int H;
    public boolean I;
    public final byte J;
    public ValueAnimator K;
    public boolean L;
    public float M;
    public final Paint N;
    public final boolean O;
    public final boolean P;
    public final ule Q;
    public final sn R;
    public boolean S;
    public long T;
    public noc U;
    public boolean V;
    public gv8 W;
    public final cg0 a;
    public Drawable a0;
    public final eh0 b;
    public Paint b0;
    public final bwa c;
    public int c0;
    public final ki2 d;
    public final sd0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    /* JADX WARN: Multi-variable type inference failed */
    public sj5(int i, int i2, ule uleVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = t9f.w0;
        this.R = new sn(this, 0L, 350L, i63.h);
        this.Q = uleVar;
        this.w = i;
        this.O = z2;
        this.I = false;
        this.J = i2;
        this.P = z;
        this.e = new sd0((ule) null);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(24.0f));
        boolean z3 = fj6.a0;
        addView(cg0Var, euh.d(46, 46.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i2 + 13, 6.0f, z3 ? i2 + 13 : 0.0f, 0.0f));
        eh0 eh0Var = new eh0(context, (byte) 2);
        this.b = eh0Var;
        ex7.i(eh0Var);
        ane.W(eh0Var, z2 ? yle.Wg : yle.A6, uleVar);
        eh0Var.setTypeface(nm.o());
        eh0Var.setTextSize(16);
        eh0Var.setGravity((fj6.a0 ? 5 : 3) | 48);
        boolean z4 = fj6.a0;
        addView(eh0Var, euh.d(-1, 20.0f, (z4 ? 5 : 3) | 48, (z4 ? 28 : 72) + i2, 10.0f, (z4 ? 72 : 28) + i2, 0.0f));
        bwa bwaVar = new bwa(context);
        this.c = bwaVar;
        bwaVar.setTextSize(14);
        bwaVar.setGravity((fj6.a0 ? 5 : 3) | 48);
        boolean z5 = fj6.a0;
        addView(bwaVar, euh.d(-1, 20.0f, (z5 ? 5 : 3) | 48, (z5 ? 28 : 72) + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            ki2 ki2Var = new ki2(21, uleVar, context);
            this.d = ki2Var;
            ki2Var.b(-1, yle.X5, yle.e7);
            ki2Var.setDrawUnchecked(false);
            ki2Var.setDrawBackgroundAsArc(3);
            boolean z6 = fj6.a0;
            addView(ki2Var, euh.d(24, 24.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : i2 + 40, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.N = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(nm.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static sd0 a(boolean z) {
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.f(8);
        sd0Var.p = z ? 0.8f : 1.1f;
        sd0Var.h(yle.v0(null, yle.N7, false), yle.v0(null, yle.U7, false));
        return sd0Var;
    }

    public static wo2 b(Context context, boolean z) {
        wo2 wo2Var = new wo2(new zm5(new gv8(yle.vk, yle.uk, -1, -1, null), (byte) 5), context.getResources().getDrawable(R.drawable.msg_settings_premium), 0, 0);
        if (z) {
            int M = nm.M(18.0f);
            int M2 = nm.M(18.0f);
            wo2Var.e = M;
            wo2Var.f = M2;
        }
        return wo2Var;
    }

    public final void c(boolean z, boolean z2) {
        ki2 ki2Var = this.d;
        if (ki2Var != null) {
            ki2Var.a(z, z2);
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
            ofFloat.addUpdateListener(new od4((Object) this, (byte) 22));
            this.K.addListener(new ui4((Object) this, (byte) 13));
            this.K.setDuration(180L);
            this.K.setInterpolator(i63.g);
            this.K.start();
        } else {
            float f = this.L ? 0.82f : 1.0f;
            cg0 cg0Var = this.a;
            cg0Var.setScaleX(f);
            cg0Var.setScaleY(this.L ? 0.82f : 1.0f);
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
        gv8 gv8Var;
        super.dispatchDraw(canvas);
        float e = this.R.e(this.S);
        if (e > 0.0f) {
            cg0 cg0Var = this.a;
            float height = (cg0Var.getHeight() / 2.0f) + cg0Var.getY() + nm.M(18.0f);
            float width = (cg0Var.getWidth() / 2.0f) + cg0Var.getX() + nm.M(18.0f);
            canvas.save();
            Paint paint2 = yle.q0;
            int i = yle.X5;
            ule uleVar = this.Q;
            paint2.setColor(yle.u0(i, uleVar));
            canvas.drawCircle(width, height, nm.M(11.33f) * e, yle.q0);
            if (this.U == null) {
                gv8 gv8Var2 = this.W;
                if (gv8Var2 == null) {
                    gv8 gv8Var3 = new gv8(yle.uk, yle.vk, -1, -1, this.Q);
                    this.W = gv8Var3;
                    gv8Var = gv8Var3;
                } else {
                    gv8Var = gv8Var2;
                }
                gv8Var.d((int) (width - nm.M(10.0f)), 0.0f, (int) (height - nm.M(10.0f)), (int) (nm.M(10.0f) + width), 0.0f, (int) (nm.M(10.0f) + height));
                paint = this.W.f;
            } else {
                Paint paint3 = this.b0;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.b0 = paint3;
                }
                paint3.setColor(yle.u0(yle.W7, uleVar));
                paint = this.b0;
            }
            canvas.drawCircle(width, height, nm.M(10.0f) * e, paint);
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
        bxb bxbVar;
        String str2;
        String str3;
        h3d h3dVar;
        CharSequence charSequence;
        char c;
        Object obj = this.f;
        if (obj == null || this.r || this.s) {
            return;
        }
        boolean z = obj instanceof String;
        ule uleVar = this.Q;
        ki2 ki2Var = this.d;
        boolean z2 = this.O;
        cg0 cg0Var = this.a;
        eh0 eh0Var = this.b;
        sd0 sd0Var = this.e;
        bwa bwaVar = this.c;
        if (z) {
            ((FrameLayout.LayoutParams) eh0Var.getLayoutParams()).topMargin = nm.M(15.0f);
            ViewGroup.LayoutParams layoutParams = cg0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = cg0Var.getLayoutParams();
            int M = nm.M(38.0f);
            layoutParams2.height = M;
            layoutParams.width = M;
            if (ki2Var != null) {
                ((FrameLayout.LayoutParams) ki2Var.getLayoutParams()).topMargin = nm.M(25.0f);
                if (fj6.a0) {
                    ((FrameLayout.LayoutParams) ki2Var.getLayoutParams()).rightMargin = nm.M(31.0f);
                } else {
                    ((FrameLayout.LayoutParams) ki2Var.getLayoutParams()).leftMargin = nm.M(32.0f);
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
                    sd0Var.f(11);
                    break;
                case 1:
                    sd0Var.f(6);
                    break;
                case 2:
                    sd0Var.f(5);
                    break;
                case 3:
                    sd0Var.f(4);
                    break;
                case 4:
                    sd0Var.f(24);
                    break;
                case 5:
                    sd0Var.f(8);
                    break;
                case 6:
                    sd0Var.f(10);
                    break;
                case 7:
                    sd0Var.f(9);
                    break;
                case '\b':
                    sd0Var.f(23);
                    break;
                case '\t':
                    sd0Var.f(7);
                    break;
            }
            this.y = null;
            eh0Var.l(this.h, true);
            bwaVar.l(null, false);
            cg0Var.p(null, "50_50", sd0Var);
        } else {
            CharSequence charSequence2 = this.n;
            if (charSequence2 == null || !TextUtils.isEmpty(charSequence2)) {
                ((FrameLayout.LayoutParams) eh0Var.getLayoutParams()).topMargin = nm.M(10.0f);
            } else {
                ((FrameLayout.LayoutParams) eh0Var.getLayoutParams()).topMargin = nm.M(19.0f);
            }
            ViewGroup.LayoutParams layoutParams3 = cg0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams4 = cg0Var.getLayoutParams();
            int M2 = nm.M(46.0f);
            layoutParams4.height = M2;
            layoutParams3.width = M2;
            if (ki2Var != null) {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) ki2Var.getLayoutParams();
                int M3 = nm.M(29.0f);
                byte b = this.J;
                layoutParams5.topMargin = M3 + b;
                if (fj6.a0) {
                    ((FrameLayout.LayoutParams) ki2Var.getLayoutParams()).rightMargin = nm.M(40.0f) + b;
                } else {
                    ((FrameLayout.LayoutParams) ki2Var.getLayoutParams()).leftMargin = nm.M(40.0f) + b;
                }
            }
            Object obj2 = this.f;
            if (!(obj2 instanceof k2d)) {
                bxb bxbVar2 = (bxb) obj2;
                TLRPC.ChatPhoto chatPhoto = bxbVar2.photo;
                TLRPC.FileLocation fileLocation = chatPhoto != null ? chatPhoto.photo_small : null;
                if (i != 0) {
                    int i2 = mk7.A5;
                    boolean z3 = ((i & 2) == 0 || fileLocation == null) ? false : true;
                    if (z3 || this.h != null || (str2 = this.y) == null || (i & 1) == 0) {
                        str = null;
                    } else {
                        str = bxbVar2.title;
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
                sd0Var.o(bxbVar2);
                CharSequence charSequence3 = this.h;
                if (charSequence3 != null) {
                    this.y = null;
                    eh0Var.l(charSequence3, true);
                } else {
                    if (str == null) {
                        str = bxbVar2.title;
                    }
                    this.y = str;
                    eh0Var.l(str, false);
                }
                if (this.n == null) {
                    int i3 = yle.s6;
                    bwaVar.setTag(Integer.valueOf(i3));
                    if (z2) {
                        i3 = yle.Xg;
                    }
                    ane.W(bwaVar, i3, null);
                    bwaVar.setEmojiColor(bwaVar.getTextColor());
                    if (bxbVar2.participants_count != 0) {
                        if (!qe2.T(bxbVar2) || bxbVar2.megagroup) {
                            bwaVar.l(fj6.G(bxbVar2.participants_count, "Members", new Object[0]), false);
                        } else {
                            bwaVar.l(fj6.G(bxbVar2.participants_count, "Subscribers", new Object[0]), false);
                        }
                    } else if (bxbVar2.has_geo) {
                        bwaVar.l(fj6.M0(2131748248, null), false);
                    } else if (qe2.t0(bxbVar2)) {
                        if (!qe2.T(bxbVar2) || bxbVar2.megagroup) {
                            bwaVar.l(fj6.M0(2131748244, null), false);
                        } else {
                            bwaVar.l(fj6.M0(2131752247, null), false);
                        }
                    } else if (!qe2.T(bxbVar2) || bxbVar2.megagroup) {
                        bwaVar.l(fj6.M0(2131748247, null), false);
                    } else {
                        bwaVar.l(fj6.M0(2131752258, null), false);
                    }
                }
                cg0Var.g(bxbVar2, sd0Var);
                bxbVar = bxbVar2;
                cg0Var.setRoundRadius(nm.M((bxbVar == null && bxbVar.forum) ? 14.0f : 24.0f));
                charSequence = this.n;
                if (charSequence != null) {
                    bwaVar.l(charSequence, true);
                    int i4 = yle.s6;
                    bwaVar.setTag(Integer.valueOf(i4));
                    if (z2) {
                        i4 = yle.Xg;
                    }
                    ane.W(bwaVar, i4, uleVar);
                    bwaVar.setEmojiColor(bwaVar.getTextColor());
                }
                g();
            }
            k2d k2dVar = (k2d) obj2;
            if (this.P && faf.D(k2dVar)) {
                eh0Var.l(fj6.M0(2131745430, null), true);
                bwaVar.l(null, false);
                sd0Var.f(1);
                cg0Var.m(null, "50_50", sd0Var, k2dVar);
                ((FrameLayout.LayoutParams) eh0Var.getLayoutParams()).topMargin = nm.M(19.0f);
                return;
            }
            TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
            TLRPC.FileLocation fileLocation2 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i5 = mk7.A5;
                boolean z4 = ((i & 2) == 0 || fileLocation2 == null) ? false : true;
                if (this.n == null && !z4 && (i & 4) != 0) {
                    h3d h3dVar2 = k2dVar.status;
                    if ((h3dVar2 != null ? h3dVar2.expires : 0) != this.H) {
                        z4 = true;
                    }
                }
                if (z4 || this.h != null || this.y == null || (i & 1) == 0) {
                    str3 = null;
                } else {
                    str3 = faf.r(k2dVar);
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
            sd0Var.p(k2dVar);
            h3d h3dVar3 = k2dVar.status;
            this.H = h3dVar3 != null ? h3dVar3.expires : 0;
            CharSequence charSequence4 = this.h;
            if (charSequence4 != null) {
                this.y = null;
                eh0Var.l(charSequence4, true);
            } else {
                if (str3 == null) {
                    str3 = faf.r(k2dVar);
                }
                this.y = str3;
                eh0Var.l(str3, false);
            }
            if (this.n == null) {
                if (k2dVar.bot) {
                    int i6 = yle.s6;
                    bwaVar.setTag(Integer.valueOf(i6));
                    if (z2) {
                        i6 = yle.Xg;
                    }
                    ane.W(bwaVar, i6, uleVar);
                    bwaVar.l(fj6.M0(2131753111, null), false);
                } else {
                    long j = k2dVar.id;
                    int i7 = this.x;
                    if (j == t9f.h(i7).e() || (((h3dVar = k2dVar.status) != null && h3dVar.expires > ConnectionsManager.getInstance(i7).getCurrentTime()) || mk7.w1(i7).f0.containsKey(Long.valueOf(k2dVar.id)))) {
                        int i8 = yle.h6;
                        bwaVar.setTag(Integer.valueOf(i8));
                        if (z2) {
                            i8 = yle.Yg;
                        }
                        ane.W(bwaVar, i8, uleVar);
                        bwaVar.l(fj6.M0(2131747358, null), false);
                    } else {
                        int i9 = yle.s6;
                        bwaVar.setTag(Integer.valueOf(i9));
                        if (z2) {
                            i9 = yle.Xg;
                        }
                        ane.W(bwaVar, i9, uleVar);
                        bwaVar.l(fj6.d0(i7, k2dVar, null, null), false);
                    }
                }
                bwaVar.setEmojiColor(bwaVar.getTextColor());
            }
            cg0Var.g(k2dVar, sd0Var);
        }
        bxbVar = null;
        cg0Var.setRoundRadius(nm.M((bxbVar == null && bxbVar.forum) ? 14.0f : 24.0f));
        charSequence = this.n;
        if (charSequence != null) {
        }
        g();
    }

    public final void g() {
        koc kocVar = null;
        if (this.V) {
            noc nocVar = this.U;
            if (nocVar != null) {
                kocVar = nocVar;
            } else if (this.f instanceof k2d) {
                kocVar = mk7.w1(this.x).R2(((k2d) this.f).id);
            }
        }
        boolean z = kocVar instanceof noc;
        if (this.S == z && this.T == gj3.j(kocVar)) {
            return;
        }
        this.S = z;
        this.T = gj3.j(kocVar);
        this.R.g(this.S, true);
        invalidate();
    }

    public ki2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public bwa getStatusTextView() {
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
        ule uleVar = this.Q;
        if (e <= 0.0f && this.w == 2 && (this.L || this.M > 0.0f)) {
            int u0 = yle.u0(yle.Q6, uleVar);
            Paint paint = this.N;
            paint.setColor(u0);
            cg0 cg0Var = this.a;
            canvas.drawCircle((cg0Var.getMeasuredWidth() / 2) + cg0Var.getLeft(), (cg0Var.getMeasuredHeight() / 2) + cg0Var.getTop(), (nm.M(4.0f) * this.M) + nm.M(18.0f), paint);
        }
        if (this.I) {
            boolean z = fj6.a0;
            byte b = this.J;
            int M = nm.M(z ? 0.0f : b + 72);
            int measuredWidth = getMeasuredWidth() - nm.M(fj6.a0 ? b + 72 : 0.0f);
            if (!this.O) {
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), yle.V0(uleVar));
            } else {
                yle.i0.setColor(yle.u0(yle.Pg, uleVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), yle.i0);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ki2 ki2Var = this.d;
        if (ki2Var != null ? ki2Var.a.q : this.L) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        Object obj = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(nm.M((!(obj instanceof String) || "premium".equalsIgnoreCase((String) obj) || "miniapps".equalsIgnoreCase((String) this.f)) ? 58.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setCheckBoxEnabled(boolean z) {
        ki2 ki2Var = this.d;
        if (ki2Var != null) {
            ki2Var.setEnabled(z);
        }
    }

    public void setDrawDivider(boolean z) {
        this.I = z;
        invalidate();
    }

    public void setForbiddenCheck(boolean z) {
        this.d.setForbidden(z);
    }

    @Override // rle
    public final void updateColors() {
        int textColor;
        bwa bwaVar = this.c;
        if (bwaVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = bwaVar.getTextColor()) != this.c0) {
                    this.c0 = textColor;
                    bwaVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        cg0 cg0Var = this.a;
        if (cg0Var != null) {
            cg0Var.invalidate();
        }
        try {
            if (!this.s || cg0Var == null) {
                return;
            }
            Drawable s = cg0Var.getImageReceiver().s();
            if (s instanceof sd0) {
                ((sd0) s).h(yle.v0(null, yle.N7, false), yle.v0(null, yle.U7, false));
                cg0Var.invalidate();
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    public sj5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
