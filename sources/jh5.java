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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jh5 extends FrameLayout implements kvb {
    public int E;
    public boolean F;
    public final byte G;
    public ValueAnimator H;
    public boolean I;
    public float J;
    public final Paint K;
    public final boolean L;
    public final boolean M;
    public final nvb N;
    public final zm O;
    public boolean P;
    public long Q;
    public TL_account.requirementToContactPremium R;
    public boolean S;
    public wr8 T;
    public Drawable U;
    public Paint V;
    public int W;
    public final gf0 a;
    public final ig0 b;
    public final tta c;
    public final ii2 d;
    public final uc0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    /* JADX WARN: Multi-variable type inference failed */
    public jh5(int i, int i2, nvb nvbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = uic.t0;
        this.O = new zm(this, 0L, 350L, n63.h);
        this.N = nvbVar;
        this.w = i;
        this.L = z2;
        this.F = false;
        this.G = i2;
        this.M = z;
        this.e = new uc0((nvb) null);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(24.0f));
        boolean z3 = fg6.a0;
        addView(gf0Var, n0f.d(46, 46.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i2 + 13, 6.0f, z3 ? i2 + 13 : 0.0f, 0.0f));
        ig0 ig0Var = new ig0(context, (byte) 2);
        this.b = ig0Var;
        yt7.i(ig0Var);
        qwb.W(ig0Var, z2 ? svb.ch : svb.G6, nvbVar);
        ig0Var.setTypeface(ul.o());
        ig0Var.setTextSize(16);
        ig0Var.setGravity((fg6.a0 ? 5 : 3) | 48);
        boolean z4 = fg6.a0;
        addView(ig0Var, n0f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, (z4 ? 28 : 72) + i2, 10.0f, (z4 ? 72 : 28) + i2, 0.0f));
        tta ttaVar = new tta(context);
        this.c = ttaVar;
        ttaVar.setTextSize(14);
        ttaVar.setGravity((fg6.a0 ? 5 : 3) | 48);
        boolean z5 = fg6.a0;
        addView(ttaVar, n0f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, (z5 ? 28 : 72) + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            ii2 ii2Var = new ii2(21, nvbVar, context);
            this.d = ii2Var;
            ii2Var.b(-1, svb.d6, svb.k7);
            ii2Var.setDrawUnchecked(false);
            ii2Var.setDrawBackgroundAsArc(3);
            boolean z6 = fg6.a0;
            addView(ii2Var, n0f.d(24, 24.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : i2 + 40, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.K = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(ul.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static uc0 a(boolean z) {
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.f(8);
        uc0Var.p = z ? 0.8f : 1.1f;
        uc0Var.h(svb.x0(null, svb.T7, false), svb.x0(null, svb.a8, false));
        return uc0Var;
    }

    public static uo2 b(Context context, boolean z) {
        uo2 uo2Var = new uo2(new tk5(new wr8(svb.Bk, svb.Ak, -1, -1, null), (byte) 4), context.getResources().getDrawable(R.drawable.msg_settings_premium), 0, 0);
        if (z) {
            int M = ul.M(18.0f);
            int M2 = ul.M(18.0f);
            uo2Var.e = M;
            uo2Var.f = M2;
        }
        return uo2Var;
    }

    public final void c(boolean z, boolean z2) {
        ii2 ii2Var = this.d;
        if (ii2Var != null) {
            ii2Var.a(z, z2);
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
            ofFloat.addUpdateListener(new dc4((Object) this, (byte) 17));
            this.H.addListener(new xw4((Object) this, (byte) 6));
            this.H.setDuration(180L);
            this.H.setInterpolator(n63.g);
            this.H.start();
        } else {
            float f = this.I ? 0.82f : 1.0f;
            gf0 gf0Var = this.a;
            gf0Var.setScaleX(f);
            gf0Var.setScaleY(this.I ? 0.82f : 1.0f);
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
        wr8 wr8Var;
        super.dispatchDraw(canvas);
        float d = this.O.d(this.P);
        if (d > 0.0f) {
            gf0 gf0Var = this.a;
            float height = (gf0Var.getHeight() / 2.0f) + gf0Var.getY() + ul.M(18.0f);
            float width = (gf0Var.getWidth() / 2.0f) + gf0Var.getX() + ul.M(18.0f);
            canvas.save();
            Paint paint2 = svb.s0;
            int i = svb.d6;
            nvb nvbVar = this.N;
            paint2.setColor(svb.w0(i, nvbVar));
            canvas.drawCircle(width, height, ul.M(11.33f) * d, svb.s0);
            if (this.R == null) {
                wr8 wr8Var2 = this.T;
                if (wr8Var2 == null) {
                    wr8 wr8Var3 = new wr8(svb.Ak, svb.Bk, -1, -1, this.N);
                    this.T = wr8Var3;
                    wr8Var = wr8Var3;
                } else {
                    wr8Var = wr8Var2;
                }
                wr8Var.d((int) (width - ul.M(10.0f)), 0.0f, (int) (height - ul.M(10.0f)), (int) (ul.M(10.0f) + width), 0.0f, (int) (ul.M(10.0f) + height));
                paint = this.T.f;
            } else {
                Paint paint3 = this.V;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.V = paint3;
                }
                paint3.setColor(svb.w0(svb.c8, nvbVar));
                paint = this.V;
            }
            canvas.drawCircle(width, height, ul.M(10.0f) * d, paint);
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
        nvb nvbVar = this.N;
        ii2 ii2Var = this.d;
        boolean z2 = this.L;
        gf0 gf0Var = this.a;
        ig0 ig0Var = this.b;
        uc0 uc0Var = this.e;
        tta ttaVar = this.c;
        if (z) {
            ((FrameLayout.LayoutParams) ig0Var.getLayoutParams()).topMargin = ul.M(15.0f);
            ViewGroup.LayoutParams layoutParams = gf0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = gf0Var.getLayoutParams();
            int M = ul.M(38.0f);
            layoutParams2.height = M;
            layoutParams.width = M;
            if (ii2Var != null) {
                ((FrameLayout.LayoutParams) ii2Var.getLayoutParams()).topMargin = ul.M(25.0f);
                if (fg6.a0) {
                    ((FrameLayout.LayoutParams) ii2Var.getLayoutParams()).rightMargin = ul.M(31.0f);
                } else {
                    ((FrameLayout.LayoutParams) ii2Var.getLayoutParams()).leftMargin = ul.M(32.0f);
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
                    uc0Var.f(11);
                    break;
                case 1:
                    uc0Var.f(6);
                    break;
                case 2:
                    uc0Var.f(5);
                    break;
                case 3:
                    uc0Var.f(4);
                    break;
                case 4:
                    uc0Var.f(24);
                    break;
                case 5:
                    uc0Var.f(8);
                    break;
                case 6:
                    uc0Var.f(10);
                    break;
                case 7:
                    uc0Var.f(9);
                    break;
                case '\b':
                    uc0Var.f(23);
                    break;
                case '\t':
                    uc0Var.f(7);
                    break;
            }
            this.y = null;
            ig0Var.l(this.h, true);
            ttaVar.l(null, false);
            gf0Var.p(null, "50_50", uc0Var);
        } else {
            CharSequence charSequence2 = this.n;
            if (charSequence2 == null || !TextUtils.isEmpty(charSequence2)) {
                ((FrameLayout.LayoutParams) ig0Var.getLayoutParams()).topMargin = ul.M(10.0f);
            } else {
                ((FrameLayout.LayoutParams) ig0Var.getLayoutParams()).topMargin = ul.M(19.0f);
            }
            ViewGroup.LayoutParams layoutParams3 = gf0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams4 = gf0Var.getLayoutParams();
            int M2 = ul.M(46.0f);
            layoutParams4.height = M2;
            layoutParams3.width = M2;
            if (ii2Var != null) {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) ii2Var.getLayoutParams();
                int M3 = ul.M(29.0f);
                byte b = this.G;
                layoutParams5.topMargin = M3 + b;
                if (fg6.a0) {
                    ((FrameLayout.LayoutParams) ii2Var.getLayoutParams()).rightMargin = ul.M(40.0f) + b;
                } else {
                    ((FrameLayout.LayoutParams) ii2Var.getLayoutParams()).leftMargin = ul.M(40.0f) + b;
                }
            }
            Object obj2 = this.f;
            if (!(obj2 instanceof TLRPC.User)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
                TLRPC.ChatPhoto chatPhoto = chat2.photo;
                TLRPC.FileLocation fileLocation = chatPhoto != null ? chatPhoto.photo_small : null;
                if (i != 0) {
                    int i2 = qh7.w5;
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
                uc0Var.p(chat2);
                CharSequence charSequence3 = this.h;
                if (charSequence3 != null) {
                    this.y = null;
                    ig0Var.l(charSequence3, true);
                } else {
                    if (str == null) {
                        str = chat2.title;
                    }
                    this.y = str;
                    ig0Var.l(str, false);
                }
                if (this.n == null) {
                    int i3 = svb.y6;
                    ttaVar.setTag(Integer.valueOf(i3));
                    if (z2) {
                        i3 = svb.dh;
                    }
                    qwb.W(ttaVar, i3, null);
                    ttaVar.setEmojiColor(ttaVar.getTextColor());
                    if (chat2.participants_count != 0) {
                        if (!se2.T(chat2) || chat2.megagroup) {
                            ttaVar.l(fg6.G(chat2.participants_count, "Members", new Object[0]), false);
                        } else {
                            ttaVar.l(fg6.G(chat2.participants_count, "Subscribers", new Object[0]), false);
                        }
                    } else if (chat2.has_geo) {
                        ttaVar.l(fg6.M0(2131748386, null), false);
                    } else if (se2.t0(chat2)) {
                        if (!se2.T(chat2) || chat2.megagroup) {
                            ttaVar.l(fg6.M0(2131748382, null), false);
                        } else {
                            ttaVar.l(fg6.M0(2131752281, null), false);
                        }
                    } else if (!se2.T(chat2) || chat2.megagroup) {
                        ttaVar.l(fg6.M0(2131748385, null), false);
                    } else {
                        ttaVar.l(fg6.M0(2131752292, null), false);
                    }
                }
                gf0Var.g(chat2, uc0Var);
                chat = chat2;
                gf0Var.setRoundRadius(ul.M((chat == null && chat.forum) ? 14.0f : 24.0f));
                charSequence = this.n;
                if (charSequence != null) {
                    ttaVar.l(charSequence, true);
                    int i4 = svb.y6;
                    ttaVar.setTag(Integer.valueOf(i4));
                    if (z2) {
                        i4 = svb.dh;
                    }
                    qwb.W(ttaVar, i4, nvbVar);
                    ttaVar.setEmojiColor(ttaVar.getTextColor());
                }
                g();
            }
            TLRPC.User user = (TLRPC.User) obj2;
            if (this.M && ijc.D(user)) {
                ig0Var.l(fg6.M0(2131745574, null), true);
                ttaVar.l(null, false);
                uc0Var.f(1);
                gf0Var.n(null, "50_50", uc0Var, user);
                ((FrameLayout.LayoutParams) ig0Var.getLayoutParams()).topMargin = ul.M(19.0f);
                return;
            }
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation2 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i5 = qh7.w5;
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
                    str3 = ijc.r(user);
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
            uc0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            this.E = userStatus3 != null ? userStatus3.expires : 0;
            CharSequence charSequence4 = this.h;
            if (charSequence4 != null) {
                this.y = null;
                ig0Var.l(charSequence4, true);
            } else {
                if (str3 == null) {
                    str3 = ijc.r(user);
                }
                this.y = str3;
                ig0Var.l(str3, false);
            }
            if (this.n == null) {
                if (user.bot) {
                    int i6 = svb.y6;
                    ttaVar.setTag(Integer.valueOf(i6));
                    if (z2) {
                        i6 = svb.dh;
                    }
                    qwb.W(ttaVar, i6, nvbVar);
                    ttaVar.l(fg6.M0(2131753142, null), false);
                } else {
                    long j = user.id;
                    int i7 = this.x;
                    if (j == uic.h(i7).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i7).getCurrentTime()) || qh7.s1(i7).c0.containsKey(Long.valueOf(user.id)))) {
                        int i8 = svb.n6;
                        ttaVar.setTag(Integer.valueOf(i8));
                        if (z2) {
                            i8 = svb.eh;
                        }
                        qwb.W(ttaVar, i8, nvbVar);
                        ttaVar.l(fg6.M0(2131747501, null), false);
                    } else {
                        int i9 = svb.y6;
                        ttaVar.setTag(Integer.valueOf(i9));
                        if (z2) {
                            i9 = svb.dh;
                        }
                        qwb.W(ttaVar, i9, nvbVar);
                        ttaVar.l(fg6.d0(i7, user, null, null), false);
                    }
                }
                ttaVar.setEmojiColor(ttaVar.getTextColor());
            }
            gf0Var.g(user, uc0Var);
        }
        chat = null;
        gf0Var.setRoundRadius(ul.M((chat == null && chat.forum) ? 14.0f : 24.0f));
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
                requirementToContact = qh7.s1(this.x).P2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.P == z && this.Q == ai3.j(requirementToContact)) {
            return;
        }
        this.P = z;
        this.Q = ai3.j(requirementToContact);
        this.O.f(this.P, true);
        invalidate();
    }

    public ii2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public tta getStatusTextView() {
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
        nvb nvbVar = this.N;
        if (d <= 0.0f && this.w == 2 && (this.I || this.J > 0.0f)) {
            int w0 = svb.w0(svb.W6, nvbVar);
            Paint paint = this.K;
            paint.setColor(w0);
            gf0 gf0Var = this.a;
            canvas.drawCircle((gf0Var.getMeasuredWidth() / 2) + gf0Var.getLeft(), (gf0Var.getMeasuredHeight() / 2) + gf0Var.getTop(), (ul.M(4.0f) * this.J) + ul.M(18.0f), paint);
        }
        if (this.F) {
            boolean z = fg6.a0;
            byte b = this.G;
            int M = ul.M(z ? 0.0f : b + 72);
            int measuredWidth = getMeasuredWidth() - ul.M(fg6.a0 ? b + 72 : 0.0f);
            if (!this.L) {
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), svb.V0("paintDivider", nvbVar));
            } else {
                svb.k0.setColor(svb.w0(svb.Vg, nvbVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), svb.k0);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ii2 ii2Var = this.d;
        if (ii2Var != null ? ii2Var.a.q : this.I) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        Object obj = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ul.M((!(obj instanceof String) || "premium".equalsIgnoreCase((String) obj) || "miniapps".equalsIgnoreCase((String) this.f)) ? 58.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setCheckBoxEnabled(boolean z) {
        ii2 ii2Var = this.d;
        if (ii2Var != null) {
            ii2Var.setEnabled(z);
        }
    }

    public void setDrawDivider(boolean z) {
        this.F = z;
        invalidate();
    }

    public void setForbiddenCheck(boolean z) {
        this.d.setForbidden(z);
    }

    @Override // kvb
    public final void updateColors() {
        int textColor;
        tta ttaVar = this.c;
        if (ttaVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = ttaVar.getTextColor()) != this.W) {
                    this.W = textColor;
                    ttaVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                if4.g(e, true);
                return;
            }
        }
        gf0 gf0Var = this.a;
        if (gf0Var != null) {
            gf0Var.invalidate();
        }
        try {
            if (!this.s || gf0Var == null) {
                return;
            }
            Drawable t = gf0Var.getImageReceiver().t();
            if (t instanceof uc0) {
                ((uc0) t).h(svb.x0(null, svb.T7, false), svb.x0(null, svb.a8, false));
                gf0Var.invalidate();
            }
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    public jh5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
