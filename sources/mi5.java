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
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mi5 extends FrameLayout implements bwb {
    public int E;
    public boolean F;
    public final byte G;
    public ValueAnimator H;
    public boolean I;
    public float J;
    public final Paint K;
    public final boolean L;
    public final boolean M;
    public final ewb N;
    public final fn O;
    public boolean P;
    public long Q;
    public TL_account.requirementToContactPremium R;
    public boolean S;
    public rs8 T;
    public Drawable U;
    public Paint V;
    public int W;
    public final lf0 a;
    public final ng0 b;
    public final kua c;
    public final mi2 d;
    public final zc0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    /* JADX WARN: Multi-variable type inference failed */
    public mi5(int i, int i2, ewb ewbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = djc.t0;
        this.O = new fn(this, 0L, 350L, r63.h);
        this.N = ewbVar;
        this.w = i;
        this.L = z2;
        this.F = false;
        this.G = i2;
        this.M = z;
        this.e = new zc0((ewb) null);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(am.M(24.0f));
        boolean z3 = jh6.a0;
        addView(lf0Var, b1f.d(46, 46.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i2 + 13, 6.0f, z3 ? i2 + 13 : 0.0f, 0.0f));
        ng0 ng0Var = new ng0(context, (byte) 2);
        this.b = ng0Var;
        ru7.i(ng0Var);
        hxb.W(ng0Var, z2 ? jwb.ch : jwb.G6, ewbVar);
        ng0Var.setTypeface(am.o());
        ng0Var.setTextSize(16);
        ng0Var.setGravity((jh6.a0 ? 5 : 3) | 48);
        boolean z4 = jh6.a0;
        addView(ng0Var, b1f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, (z4 ? 28 : 72) + i2, 10.0f, (z4 ? 72 : 28) + i2, 0.0f));
        kua kuaVar = new kua(context);
        this.c = kuaVar;
        kuaVar.setTextSize(14);
        kuaVar.setGravity((jh6.a0 ? 5 : 3) | 48);
        boolean z5 = jh6.a0;
        addView(kuaVar, b1f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, (z5 ? 28 : 72) + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            mi2 mi2Var = new mi2(21, ewbVar, context);
            this.d = mi2Var;
            mi2Var.b(-1, jwb.d6, jwb.k7);
            mi2Var.setDrawUnchecked(false);
            mi2Var.setDrawBackgroundAsArc(3);
            boolean z6 = jh6.a0;
            addView(mi2Var, b1f.d(24, 24.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : i2 + 40, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.K = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(am.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static zc0 a(boolean z) {
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.f(8);
        zc0Var.p = z ? 0.8f : 1.1f;
        zc0Var.h(jwb.x0(null, jwb.T7, false), jwb.x0(null, jwb.a8, false));
        return zc0Var;
    }

    public static zo2 b(Context context, boolean z) {
        zo2 zo2Var = new zo2(new wl5(new rs8(jwb.Bk, jwb.Ak, -1, -1, null), (byte) 5), context.getResources().getDrawable(R.drawable.msg_settings_premium), 0, 0);
        if (z) {
            int M = am.M(18.0f);
            int M2 = am.M(18.0f);
            zo2Var.e = M;
            zo2Var.f = M2;
        }
        return zo2Var;
    }

    public final void c(boolean z, boolean z2) {
        mi2 mi2Var = this.d;
        if (mi2Var != null) {
            mi2Var.a(z, z2);
            return;
        }
        if (this.w != 2 || this.I == z) {
            return;
        }
        this.I = z;
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.H = ofFloat;
            ofFloat.addUpdateListener(new wc4((Object) this, (byte) 19));
            this.H.addListener(new ax4((Object) this, (byte) 8));
            this.H.setDuration(180L);
            this.H.setInterpolator(r63.g);
            this.H.start();
        } else {
            float f = this.I ? 0.82f : 1.0f;
            lf0 lf0Var = this.a;
            lf0Var.setScaleX(f);
            lf0Var.setScaleY(this.I ? 0.82f : 1.0f);
            this.J = this.I ? 1.0f : 0.0f;
        }
        invalidate();
    }

    public final void d(Object obj, CharSequence charSequence, CharSequence charSequence2) {
        this.f = obj;
        this.n = charSequence2;
        this.h = charSequence;
        this.F = false;
        this.r = false;
        this.s = false;
        f(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        rs8 rs8Var;
        super.dispatchDraw(canvas);
        float d = this.O.d(this.P);
        if (d > 0.0f) {
            lf0 lf0Var = this.a;
            float height = (lf0Var.getHeight() / 2.0f) + lf0Var.getY() + am.M(18.0f);
            float width = (lf0Var.getWidth() / 2.0f) + lf0Var.getX() + am.M(18.0f);
            canvas.save();
            Paint paint2 = jwb.s0;
            int i = jwb.d6;
            ewb ewbVar = this.N;
            paint2.setColor(jwb.w0(i, ewbVar));
            canvas.drawCircle(width, height, am.M(11.33f) * d, jwb.s0);
            if (this.R == null) {
                rs8 rs8Var2 = this.T;
                if (rs8Var2 == null) {
                    rs8 rs8Var3 = new rs8(jwb.Ak, jwb.Bk, -1, -1, this.N);
                    this.T = rs8Var3;
                    rs8Var = rs8Var3;
                } else {
                    rs8Var = rs8Var2;
                }
                rs8Var.d((int) (width - am.M(10.0f)), 0.0f, (int) (height - am.M(10.0f)), (int) (am.M(10.0f) + width), 0.0f, (int) (am.M(10.0f) + height));
                paint = this.T.f;
            } else {
                Paint paint3 = this.V;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.V = paint3;
                }
                paint3.setColor(jwb.w0(jwb.c8, ewbVar));
                paint = this.V;
            }
            canvas.drawCircle(width, height, am.M(10.0f) * d, paint);
            if (this.U == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.U = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.U.setBounds((int) (width - (((r2.getIntrinsicWidth() / 2.0f) * 0.875f) * d)), (int) (height - (((this.U.getIntrinsicHeight() / 2.0f) * 0.875f) * d)), (int) (((this.U.getIntrinsicWidth() / 2.0f) * 0.875f * d) + width), (int) (((this.U.getIntrinsicHeight() / 2.0f) * 0.875f * d) + height));
            this.U.setAlpha((int) (d * 255.0f));
            this.U.draw(canvas);
            canvas.restore();
        }
    }

    public final void e(TLObject tLObject, String str, String str2, boolean z) {
        d(tLObject, str, str2);
        this.F = z;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i) {
        String str;
        TLRPC.Chat chat;
        String str2;
        String str3;
        TLRPC.UserStatus userStatus;
        CharSequence charSequence;
        char c;
        Object obj = this.f;
        if (obj == null || this.r || this.s) {
            return;
        }
        boolean z = obj instanceof String;
        ewb ewbVar = this.N;
        mi2 mi2Var = this.d;
        boolean z2 = this.L;
        lf0 lf0Var = this.a;
        ng0 ng0Var = this.b;
        zc0 zc0Var = this.e;
        kua kuaVar = this.c;
        if (z) {
            ((FrameLayout.LayoutParams) ng0Var.getLayoutParams()).topMargin = am.M(15.0f);
            ViewGroup.LayoutParams layoutParams = lf0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = lf0Var.getLayoutParams();
            int M = am.M(38.0f);
            layoutParams2.height = M;
            layoutParams.width = M;
            if (mi2Var != null) {
                ((FrameLayout.LayoutParams) mi2Var.getLayoutParams()).topMargin = am.M(25.0f);
                if (jh6.a0) {
                    ((FrameLayout.LayoutParams) mi2Var.getLayoutParams()).rightMargin = am.M(31.0f);
                } else {
                    ((FrameLayout.LayoutParams) mi2Var.getLayoutParams()).leftMargin = am.M(32.0f);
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
                    zc0Var.f(11);
                    break;
                case 1:
                    zc0Var.f(6);
                    break;
                case 2:
                    zc0Var.f(5);
                    break;
                case 3:
                    zc0Var.f(4);
                    break;
                case 4:
                    zc0Var.f(24);
                    break;
                case 5:
                    zc0Var.f(8);
                    break;
                case 6:
                    zc0Var.f(10);
                    break;
                case 7:
                    zc0Var.f(9);
                    break;
                case '\b':
                    zc0Var.f(23);
                    break;
                case '\t':
                    zc0Var.f(7);
                    break;
            }
            this.y = null;
            ng0Var.l(this.h, true);
            kuaVar.l(null, false);
            lf0Var.p(null, "50_50", zc0Var);
        } else {
            CharSequence charSequence2 = this.n;
            if (charSequence2 == null || !TextUtils.isEmpty(charSequence2)) {
                ((FrameLayout.LayoutParams) ng0Var.getLayoutParams()).topMargin = am.M(10.0f);
            } else {
                ((FrameLayout.LayoutParams) ng0Var.getLayoutParams()).topMargin = am.M(19.0f);
            }
            ViewGroup.LayoutParams layoutParams3 = lf0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams4 = lf0Var.getLayoutParams();
            int M2 = am.M(46.0f);
            layoutParams4.height = M2;
            layoutParams3.width = M2;
            if (mi2Var != null) {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) mi2Var.getLayoutParams();
                int M3 = am.M(29.0f);
                byte b = this.G;
                layoutParams5.topMargin = M3 + b;
                if (jh6.a0) {
                    ((FrameLayout.LayoutParams) mi2Var.getLayoutParams()).rightMargin = am.M(40.0f) + b;
                } else {
                    ((FrameLayout.LayoutParams) mi2Var.getLayoutParams()).leftMargin = am.M(40.0f) + b;
                }
            }
            Object obj2 = this.f;
            if (!(obj2 instanceof TLRPC.User)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
                TLRPC.ChatPhoto chatPhoto = chat2.photo;
                TLRPC.FileLocation fileLocation = chatPhoto != null ? chatPhoto.photo_small : null;
                if (i != 0) {
                    int i2 = li7.w5;
                    boolean z3 = ((i & 2) == 0 || fileLocation == null) ? false : true;
                    if (z3 || this.h != null || (str2 = this.y) == null || (i & 1) == 0) {
                        str = null;
                    } else {
                        str = chat2.title;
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
                zc0Var.p(chat2);
                CharSequence charSequence3 = this.h;
                if (charSequence3 != null) {
                    this.y = null;
                    ng0Var.l(charSequence3, true);
                } else {
                    if (str == null) {
                        str = chat2.title;
                    }
                    this.y = str;
                    ng0Var.l(str, false);
                }
                if (this.n == null) {
                    int i3 = jwb.y6;
                    kuaVar.setTag(Integer.valueOf(i3));
                    if (z2) {
                        i3 = jwb.dh;
                    }
                    hxb.W(kuaVar, i3, null);
                    kuaVar.setEmojiColor(kuaVar.getTextColor());
                    if (chat2.participants_count != 0) {
                        if (!ve2.T(chat2) || chat2.megagroup) {
                            kuaVar.l(jh6.G(chat2.participants_count, "Members", new Object[0]), false);
                        } else {
                            kuaVar.l(jh6.G(chat2.participants_count, "Subscribers", new Object[0]), false);
                        }
                    } else if (chat2.has_geo) {
                        kuaVar.l(jh6.M0(2131748369, null), false);
                    } else if (ve2.t0(chat2)) {
                        if (!ve2.T(chat2) || chat2.megagroup) {
                            kuaVar.l(jh6.M0(2131748365, null), false);
                        } else {
                            kuaVar.l(jh6.M0(2131752282, null), false);
                        }
                    } else if (!ve2.T(chat2) || chat2.megagroup) {
                        kuaVar.l(jh6.M0(2131748368, null), false);
                    } else {
                        kuaVar.l(jh6.M0(2131752293, null), false);
                    }
                }
                lf0Var.g(chat2, zc0Var);
                chat = chat2;
                lf0Var.setRoundRadius(am.M((chat == null && chat.forum) ? 14.0f : 24.0f));
                charSequence = this.n;
                if (charSequence != null) {
                    kuaVar.l(charSequence, true);
                    int i4 = jwb.y6;
                    kuaVar.setTag(Integer.valueOf(i4));
                    if (z2) {
                        i4 = jwb.dh;
                    }
                    hxb.W(kuaVar, i4, ewbVar);
                    kuaVar.setEmojiColor(kuaVar.getTextColor());
                }
                g();
            }
            TLRPC.User user = (TLRPC.User) obj2;
            if (this.M && rjc.D(user)) {
                ng0Var.l(jh6.M0(2131745557, null), true);
                kuaVar.l(null, false);
                zc0Var.f(1);
                lf0Var.n(null, "50_50", zc0Var, user);
                ((FrameLayout.LayoutParams) ng0Var.getLayoutParams()).topMargin = am.M(19.0f);
                return;
            }
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation2 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i5 = li7.w5;
                boolean z4 = ((i & 2) == 0 || fileLocation2 == null) ? false : true;
                if (this.n == null && !z4 && (i & 4) != 0) {
                    TLRPC.UserStatus userStatus2 = user.status;
                    if ((userStatus2 != null ? userStatus2.expires : 0) != this.E) {
                        z4 = true;
                    }
                }
                if (z4 || this.h != null || this.y == null || (i & 1) == 0) {
                    str3 = null;
                } else {
                    str3 = rjc.r(user);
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
            zc0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            this.E = userStatus3 != null ? userStatus3.expires : 0;
            CharSequence charSequence4 = this.h;
            if (charSequence4 != null) {
                this.y = null;
                ng0Var.l(charSequence4, true);
            } else {
                if (str3 == null) {
                    str3 = rjc.r(user);
                }
                this.y = str3;
                ng0Var.l(str3, false);
            }
            if (this.n == null) {
                if (user.bot) {
                    int i6 = jwb.y6;
                    kuaVar.setTag(Integer.valueOf(i6));
                    if (z2) {
                        i6 = jwb.dh;
                    }
                    hxb.W(kuaVar, i6, ewbVar);
                    kuaVar.l(jh6.M0(2131753143, null), false);
                } else {
                    long j = user.id;
                    int i7 = this.x;
                    if (j == djc.h(i7).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i7).getCurrentTime()) || li7.s1(i7).c0.containsKey(Long.valueOf(user.id)))) {
                        int i8 = jwb.n6;
                        kuaVar.setTag(Integer.valueOf(i8));
                        if (z2) {
                            i8 = jwb.eh;
                        }
                        hxb.W(kuaVar, i8, ewbVar);
                        kuaVar.l(jh6.M0(2131747484, null), false);
                    } else {
                        int i9 = jwb.y6;
                        kuaVar.setTag(Integer.valueOf(i9));
                        if (z2) {
                            i9 = jwb.dh;
                        }
                        hxb.W(kuaVar, i9, ewbVar);
                        kuaVar.l(jh6.d0(i7, user, null, null), false);
                    }
                }
                kuaVar.setEmojiColor(kuaVar.getTextColor());
            }
            lf0Var.g(user, zc0Var);
        }
        chat = null;
        lf0Var.setRoundRadius(am.M((chat == null && chat.forum) ? 14.0f : 24.0f));
        charSequence = this.n;
        if (charSequence != null) {
        }
        g();
    }

    public final void g() {
        TL_account.RequirementToContact requirementToContact = null;
        if (this.S) {
            TL_account.requirementToContactPremium requirementtocontactpremium = this.R;
            if (requirementtocontactpremium != null) {
                requirementToContact = requirementtocontactpremium;
            } else if (this.f instanceof TLRPC.User) {
                requirementToContact = li7.s1(this.x).P2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.P == z && this.Q == fi3.j(requirementToContact)) {
            return;
        }
        this.P = z;
        this.Q = fi3.j(requirementToContact);
        this.O.f(this.P, true);
        invalidate();
    }

    public mi2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public kua getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float d = this.O.d(this.P);
        ewb ewbVar = this.N;
        if (d <= 0.0f && this.w == 2 && (this.I || this.J > 0.0f)) {
            int w0 = jwb.w0(jwb.W6, ewbVar);
            Paint paint = this.K;
            paint.setColor(w0);
            lf0 lf0Var = this.a;
            canvas.drawCircle((lf0Var.getMeasuredWidth() / 2) + lf0Var.getLeft(), (lf0Var.getMeasuredHeight() / 2) + lf0Var.getTop(), (am.M(4.0f) * this.J) + am.M(18.0f), paint);
        }
        if (this.F) {
            boolean z = jh6.a0;
            byte b = this.G;
            int M = am.M(z ? 0.0f : b + 72);
            int measuredWidth = getMeasuredWidth() - am.M(jh6.a0 ? b + 72 : 0.0f);
            if (!this.L) {
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), jwb.V0("paintDivider", ewbVar));
            } else {
                jwb.k0.setColor(jwb.w0(jwb.Vg, ewbVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), jwb.k0);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        mi2 mi2Var = this.d;
        if (mi2Var != null ? mi2Var.a.q : this.I) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        Object obj = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(am.M((!(obj instanceof String) || "premium".equalsIgnoreCase((String) obj) || "miniapps".equalsIgnoreCase((String) this.f)) ? 58.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setCheckBoxEnabled(boolean z) {
        mi2 mi2Var = this.d;
        if (mi2Var != null) {
            mi2Var.setEnabled(z);
        }
    }

    public void setDrawDivider(boolean z) {
        this.F = z;
        invalidate();
    }

    public void setForbiddenCheck(boolean z) {
        this.d.setForbidden(z);
    }

    @Override // bwb
    public final void updateColors() {
        int textColor;
        kua kuaVar = this.c;
        if (kuaVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = kuaVar.getTextColor()) != this.W) {
                    this.W = textColor;
                    kuaVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                lf4.g(e, true);
                return;
            }
        }
        lf0 lf0Var = this.a;
        if (lf0Var != null) {
            lf0Var.invalidate();
        }
        try {
            if (!this.s || lf0Var == null) {
                return;
            }
            Drawable t = lf0Var.getImageReceiver().t();
            if (t instanceof zc0) {
                ((zc0) t).h(jwb.x0(null, jwb.T7, false), jwb.x0(null, jwb.a8, false));
                lf0Var.invalidate();
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public mi5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
