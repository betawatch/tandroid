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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class df5 extends FrameLayout implements qrb {
    public int E;
    public boolean F;
    public final byte G;
    public ValueAnimator H;
    public boolean I;
    public float J;
    public final Paint K;
    public final boolean L;
    public final boolean M;
    public final trb N;
    public final mm O;
    public boolean P;
    public long Q;
    public TL_account.requirementToContactPremium R;
    public boolean S;
    public lo8 T;
    public Drawable U;
    public Paint V;
    public int W;
    public final de0 a;
    public final ff0 b;
    public final xpa c;
    public final yg2 d;
    public final rb0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    /* JADX WARN: Multi-variable type inference failed */
    public df5(int i, int i2, trb trbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = wec.t0;
        this.O = new mm(this, 0L, 350L, v43.h);
        this.N = trbVar;
        this.w = i;
        this.L = z2;
        this.F = false;
        this.G = i2;
        this.M = z;
        this.e = new rb0((trb) null);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(hl.M(24.0f));
        boolean z3 = xd6.a0;
        addView(de0Var, rwe.d(46, 46.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i2 + 13, 6.0f, z3 ? i2 + 13 : 0.0f, 0.0f));
        ff0 ff0Var = new ff0(context, (byte) 2);
        this.b = ff0Var;
        lq7.i(ff0Var);
        vsb.W(ff0Var, z2 ? xrb.eh : xrb.G6, trbVar);
        ff0Var.setTypeface(hl.o());
        ff0Var.setTextSize(16);
        ff0Var.setGravity((xd6.a0 ? 5 : 3) | 48);
        boolean z4 = xd6.a0;
        addView(ff0Var, rwe.d(-1, 20.0f, (z4 ? 5 : 3) | 48, (z4 ? 28 : 72) + i2, 10.0f, (z4 ? 72 : 28) + i2, 0.0f));
        xpa xpaVar = new xpa(context);
        this.c = xpaVar;
        xpaVar.setTextSize(14);
        xpaVar.setGravity((xd6.a0 ? 5 : 3) | 48);
        boolean z5 = xd6.a0;
        addView(xpaVar, rwe.d(-1, 20.0f, (z5 ? 5 : 3) | 48, (z5 ? 28 : 72) + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            yg2 yg2Var = new yg2(21, trbVar, context);
            this.d = yg2Var;
            yg2Var.b(-1, xrb.d6, xrb.k7);
            yg2Var.setDrawUnchecked(false);
            yg2Var.setDrawBackgroundAsArc(3);
            boolean z6 = xd6.a0;
            addView(yg2Var, rwe.d(24, 24.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : i2 + 40, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.K = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(hl.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static rb0 a(boolean z) {
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.f(8);
        rb0Var.p = z ? 0.8f : 1.1f;
        rb0Var.h(xrb.w0(null, xrb.T7, false), xrb.w0(null, xrb.a8, false));
        return rb0Var;
    }

    public static jn2 b(Context context, boolean z) {
        jn2 jn2Var = new jn2(new mi5(new lo8(xrb.Dk, xrb.Ck, -1, -1, null), (byte) 4), context.getResources().getDrawable(R.drawable.msg_settings_premium), 0, 0);
        if (z) {
            int M = hl.M(18.0f);
            int M2 = hl.M(18.0f);
            jn2Var.e = M;
            jn2Var.f = M2;
        }
        return jn2Var;
    }

    public final void c(boolean z, boolean z2) {
        yg2 yg2Var = this.d;
        if (yg2Var != null) {
            yg2Var.a(z, z2);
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
            ofFloat.addUpdateListener(new gi4((Object) this, (byte) 10));
            this.H.addListener(new cf5((Object) this, (byte) 0));
            this.H.setDuration(180L);
            this.H.setInterpolator(v43.g);
            this.H.start();
        } else {
            float f = this.I ? 0.82f : 1.0f;
            de0 de0Var = this.a;
            de0Var.setScaleX(f);
            de0Var.setScaleY(this.I ? 0.82f : 1.0f);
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
        lo8 lo8Var;
        super.dispatchDraw(canvas);
        float d = this.O.d(this.P);
        if (d > 0.0f) {
            de0 de0Var = this.a;
            float height = (de0Var.getHeight() / 2.0f) + de0Var.getY() + hl.M(18.0f);
            float width = (de0Var.getWidth() / 2.0f) + de0Var.getX() + hl.M(18.0f);
            canvas.save();
            Paint paint2 = xrb.s0;
            int i = xrb.d6;
            trb trbVar = this.N;
            paint2.setColor(xrb.v0(i, trbVar));
            canvas.drawCircle(width, height, hl.M(11.33f) * d, xrb.s0);
            if (this.R == null) {
                lo8 lo8Var2 = this.T;
                if (lo8Var2 == null) {
                    lo8 lo8Var3 = new lo8(xrb.Ck, xrb.Dk, -1, -1, this.N);
                    this.T = lo8Var3;
                    lo8Var = lo8Var3;
                } else {
                    lo8Var = lo8Var2;
                }
                lo8Var.d((int) (width - hl.M(10.0f)), 0.0f, (int) (height - hl.M(10.0f)), (int) (hl.M(10.0f) + width), 0.0f, (int) (hl.M(10.0f) + height));
                paint = this.T.f;
            } else {
                Paint paint3 = this.V;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.V = paint3;
                }
                paint3.setColor(xrb.v0(xrb.c8, trbVar));
                paint = this.V;
            }
            canvas.drawCircle(width, height, hl.M(10.0f) * d, paint);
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
        trb trbVar = this.N;
        yg2 yg2Var = this.d;
        boolean z2 = this.L;
        de0 de0Var = this.a;
        ff0 ff0Var = this.b;
        rb0 rb0Var = this.e;
        xpa xpaVar = this.c;
        if (z) {
            ((FrameLayout.LayoutParams) ff0Var.getLayoutParams()).topMargin = hl.M(15.0f);
            ViewGroup.LayoutParams layoutParams = de0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = de0Var.getLayoutParams();
            int M = hl.M(38.0f);
            layoutParams2.height = M;
            layoutParams.width = M;
            if (yg2Var != null) {
                ((FrameLayout.LayoutParams) yg2Var.getLayoutParams()).topMargin = hl.M(25.0f);
                if (xd6.a0) {
                    ((FrameLayout.LayoutParams) yg2Var.getLayoutParams()).rightMargin = hl.M(31.0f);
                } else {
                    ((FrameLayout.LayoutParams) yg2Var.getLayoutParams()).leftMargin = hl.M(32.0f);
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
                    rb0Var.f(11);
                    break;
                case 1:
                    rb0Var.f(6);
                    break;
                case 2:
                    rb0Var.f(5);
                    break;
                case 3:
                    rb0Var.f(4);
                    break;
                case 4:
                    rb0Var.f(24);
                    break;
                case 5:
                    rb0Var.f(8);
                    break;
                case 6:
                    rb0Var.f(10);
                    break;
                case 7:
                    rb0Var.f(9);
                    break;
                case '\b':
                    rb0Var.f(23);
                    break;
                case '\t':
                    rb0Var.f(7);
                    break;
            }
            this.y = null;
            ff0Var.l(this.h, true);
            xpaVar.l(null, false);
            de0Var.p(null, "50_50", rb0Var);
        } else {
            CharSequence charSequence2 = this.n;
            if (charSequence2 == null || !TextUtils.isEmpty(charSequence2)) {
                ((FrameLayout.LayoutParams) ff0Var.getLayoutParams()).topMargin = hl.M(10.0f);
            } else {
                ((FrameLayout.LayoutParams) ff0Var.getLayoutParams()).topMargin = hl.M(19.0f);
            }
            ViewGroup.LayoutParams layoutParams3 = de0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams4 = de0Var.getLayoutParams();
            int M2 = hl.M(46.0f);
            layoutParams4.height = M2;
            layoutParams3.width = M2;
            if (yg2Var != null) {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) yg2Var.getLayoutParams();
                int M3 = hl.M(29.0f);
                byte b = this.G;
                layoutParams5.topMargin = M3 + b;
                if (xd6.a0) {
                    ((FrameLayout.LayoutParams) yg2Var.getLayoutParams()).rightMargin = hl.M(40.0f) + b;
                } else {
                    ((FrameLayout.LayoutParams) yg2Var.getLayoutParams()).leftMargin = hl.M(40.0f) + b;
                }
            }
            Object obj2 = this.f;
            if (!(obj2 instanceof TLRPC.User)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
                TLRPC.ChatPhoto chatPhoto = chat2.photo;
                TLRPC.FileLocation fileLocation = chatPhoto != null ? chatPhoto.photo_small : null;
                if (i != 0) {
                    int i2 = ef7.s5;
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
                rb0Var.p(chat2);
                CharSequence charSequence3 = this.h;
                if (charSequence3 != null) {
                    this.y = null;
                    ff0Var.l(charSequence3, true);
                } else {
                    if (str == null) {
                        str = chat2.title;
                    }
                    this.y = str;
                    ff0Var.l(str, false);
                }
                if (this.n == null) {
                    int i3 = xrb.y6;
                    xpaVar.setTag(Integer.valueOf(i3));
                    if (z2) {
                        i3 = xrb.fh;
                    }
                    vsb.W(xpaVar, i3, null);
                    xpaVar.setEmojiColor(xpaVar.getTextColor());
                    if (chat2.participants_count != 0) {
                        if (!gd2.T(chat2) || chat2.megagroup) {
                            xpaVar.l(xd6.G(chat2.participants_count, "Members", new Object[0]), false);
                        } else {
                            xpaVar.l(xd6.G(chat2.participants_count, "Subscribers", new Object[0]), false);
                        }
                    } else if (chat2.has_geo) {
                        xpaVar.l(xd6.M0(2131748388, null), false);
                    } else if (gd2.t0(chat2)) {
                        if (!gd2.T(chat2) || chat2.megagroup) {
                            xpaVar.l(xd6.M0(2131748384, null), false);
                        } else {
                            xpaVar.l(xd6.M0(2131752280, null), false);
                        }
                    } else if (!gd2.T(chat2) || chat2.megagroup) {
                        xpaVar.l(xd6.M0(2131748387, null), false);
                    } else {
                        xpaVar.l(xd6.M0(2131752291, null), false);
                    }
                }
                de0Var.g(chat2, rb0Var);
                chat = chat2;
                de0Var.setRoundRadius(hl.M((chat == null && chat.forum) ? 14.0f : 24.0f));
                charSequence = this.n;
                if (charSequence != null) {
                    xpaVar.l(charSequence, true);
                    int i4 = xrb.y6;
                    xpaVar.setTag(Integer.valueOf(i4));
                    if (z2) {
                        i4 = xrb.fh;
                    }
                    vsb.W(xpaVar, i4, trbVar);
                    xpaVar.setEmojiColor(xpaVar.getTextColor());
                }
                g();
            }
            TLRPC.User user = (TLRPC.User) obj2;
            if (this.M && jfc.D(user)) {
                ff0Var.l(xd6.M0(2131745621, null), true);
                xpaVar.l(null, false);
                rb0Var.f(1);
                de0Var.n(null, "50_50", rb0Var, user);
                ((FrameLayout.LayoutParams) ff0Var.getLayoutParams()).topMargin = hl.M(19.0f);
                return;
            }
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation2 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i5 = ef7.s5;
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
                    str3 = jfc.r(user);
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
            rb0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            this.E = userStatus3 != null ? userStatus3.expires : 0;
            CharSequence charSequence4 = this.h;
            if (charSequence4 != null) {
                this.y = null;
                ff0Var.l(charSequence4, true);
            } else {
                if (str3 == null) {
                    str3 = jfc.r(user);
                }
                this.y = str3;
                ff0Var.l(str3, false);
            }
            if (this.n == null) {
                if (user.bot) {
                    int i6 = xrb.y6;
                    xpaVar.setTag(Integer.valueOf(i6));
                    if (z2) {
                        i6 = xrb.fh;
                    }
                    vsb.W(xpaVar, i6, trbVar);
                    xpaVar.l(xd6.M0(2131753141, null), false);
                } else {
                    long j = user.id;
                    int i7 = this.x;
                    if (j == wec.h(i7).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i7).getCurrentTime()) || ef7.s1(i7).a0.containsKey(Long.valueOf(user.id)))) {
                        int i8 = xrb.n6;
                        xpaVar.setTag(Integer.valueOf(i8));
                        if (z2) {
                            i8 = xrb.gh;
                        }
                        vsb.W(xpaVar, i8, trbVar);
                        xpaVar.l(xd6.M0(2131747545, null), false);
                    } else {
                        int i9 = xrb.y6;
                        xpaVar.setTag(Integer.valueOf(i9));
                        if (z2) {
                            i9 = xrb.fh;
                        }
                        vsb.W(xpaVar, i9, trbVar);
                        xpaVar.l(xd6.d0(i7, user, null, null), false);
                    }
                }
                xpaVar.setEmojiColor(xpaVar.getTextColor());
            }
            de0Var.g(user, rb0Var);
        }
        chat = null;
        de0Var.setRoundRadius(hl.M((chat == null && chat.forum) ? 14.0f : 24.0f));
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
                requirementToContact = ef7.s1(this.x).P2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.P == z && this.Q == ig3.j(requirementToContact)) {
            return;
        }
        this.P = z;
        this.Q = ig3.j(requirementToContact);
        this.O.f(this.P, true);
        invalidate();
    }

    public yg2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public xpa getStatusTextView() {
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
        trb trbVar = this.N;
        if (d <= 0.0f && this.w == 2 && (this.I || this.J > 0.0f)) {
            int v0 = xrb.v0(xrb.W6, trbVar);
            Paint paint = this.K;
            paint.setColor(v0);
            de0 de0Var = this.a;
            canvas.drawCircle((de0Var.getMeasuredWidth() / 2) + de0Var.getLeft(), (de0Var.getMeasuredHeight() / 2) + de0Var.getTop(), (hl.M(4.0f) * this.J) + hl.M(18.0f), paint);
        }
        if (this.F) {
            boolean z = xd6.a0;
            byte b = this.G;
            int M = hl.M(z ? 0.0f : b + 72);
            int measuredWidth = getMeasuredWidth() - hl.M(xd6.a0 ? b + 72 : 0.0f);
            if (!this.L) {
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), xrb.U0("paintDivider", trbVar));
            } else {
                xrb.k0.setColor(xrb.v0(xrb.Xg, trbVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), xrb.k0);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        yg2 yg2Var = this.d;
        if (yg2Var != null ? yg2Var.a.q : this.I) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        Object obj = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hl.M((!(obj instanceof String) || "premium".equalsIgnoreCase((String) obj) || "miniapps".equalsIgnoreCase((String) this.f)) ? 58.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setCheckBoxEnabled(boolean z) {
        yg2 yg2Var = this.d;
        if (yg2Var != null) {
            yg2Var.setEnabled(z);
        }
    }

    public void setDrawDivider(boolean z) {
        this.F = z;
        invalidate();
    }

    public void setForbiddenCheck(boolean z) {
        this.d.setForbidden(z);
    }

    @Override // qrb
    public final void updateColors() {
        int textColor;
        xpa xpaVar = this.c;
        if (xpaVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = xpaVar.getTextColor()) != this.W) {
                    this.W = textColor;
                    xpaVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                ed4.g(e, true);
                return;
            }
        }
        de0 de0Var = this.a;
        if (de0Var != null) {
            de0Var.invalidate();
        }
        try {
            if (!this.s || de0Var == null) {
                return;
            }
            Drawable t = de0Var.getImageReceiver().t();
            if (t instanceof rb0) {
                ((rb0) t).h(xrb.w0(null, xrb.T7, false), xrb.w0(null, xrb.a8, false));
                de0Var.invalidate();
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }

    public df5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
