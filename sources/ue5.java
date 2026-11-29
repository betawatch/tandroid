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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ue5 extends FrameLayout implements tqb {
    public int E;
    public boolean F;
    public final byte G;
    public ValueAnimator H;
    public boolean I;
    public float J;
    public final Paint K;
    public final boolean L;
    public final boolean M;
    public final wqb N;
    public final mn O;
    public boolean P;
    public long Q;
    public TL_account.requirementToContactPremium R;
    public boolean S;
    public mn8 T;
    public Drawable U;
    public Paint V;
    public int W;
    public final df0 a;
    public final fg0 b;
    public final yoa c;
    public final vh2 d;
    public final rc0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    /* JADX WARN: Multi-variable type inference failed */
    public ue5(int i, int i2, wqb wqbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = aec.t0;
        this.O = new mn(this, 0L, 350L, r53.h);
        this.N = wqbVar;
        this.w = i;
        this.L = z2;
        this.F = false;
        this.G = i2;
        this.M = z;
        this.e = new rc0((wqb) null);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(24.0f));
        boolean z3 = nd6.a0;
        addView(df0Var, dve.d(46, 46.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i2 + 13, 6.0f, z3 ? i2 + 13 : 0.0f, 0.0f));
        fg0 fg0Var = new fg0(context, (byte) 2);
        this.b = fg0Var;
        op7.i(fg0Var);
        asb.W(fg0Var, z2 ? brb.eh : brb.G6, wqbVar);
        fg0Var.setTypeface(hm.o());
        fg0Var.setTextSize(16);
        fg0Var.setGravity((nd6.a0 ? 5 : 3) | 48);
        boolean z4 = nd6.a0;
        addView(fg0Var, dve.d(-1, 20.0f, (z4 ? 5 : 3) | 48, (z4 ? 28 : 72) + i2, 10.0f, (z4 ? 72 : 28) + i2, 0.0f));
        yoa yoaVar = new yoa(context);
        this.c = yoaVar;
        yoaVar.setTextSize(14);
        yoaVar.setGravity((nd6.a0 ? 5 : 3) | 48);
        boolean z5 = nd6.a0;
        addView(yoaVar, dve.d(-1, 20.0f, (z5 ? 5 : 3) | 48, (z5 ? 28 : 72) + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            vh2 vh2Var = new vh2(21, wqbVar, context);
            this.d = vh2Var;
            vh2Var.b(-1, brb.d6, brb.k7);
            vh2Var.setDrawUnchecked(false);
            vh2Var.setDrawBackgroundAsArc(3);
            boolean z6 = nd6.a0;
            addView(vh2Var, dve.d(24, 24.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : i2 + 40, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.K = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(hm.L(2.0f));
        }
        setWillNotDraw(false);
    }

    public static rc0 a(boolean z) {
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.f(8);
        rc0Var.p = z ? 0.8f : 1.1f;
        rc0Var.h(brb.w0(null, brb.T7, false), brb.w0(null, brb.a8, false));
        return rc0Var;
    }

    public static go2 b(Context context, boolean z) {
        go2 go2Var = new go2(new di5(new mn8(brb.Dk, brb.Ck, -1, -1, null), (byte) 4), context.getResources().getDrawable(R.drawable.msg_settings_premium), 0, 0);
        if (z) {
            int L = hm.L(18.0f);
            int L2 = hm.L(18.0f);
            go2Var.e = L;
            go2Var.f = L2;
        }
        return go2Var;
    }

    public final void c(boolean z, boolean z2) {
        vh2 vh2Var = this.d;
        if (vh2Var != null) {
            vh2Var.a(z, z2);
            return;
        }
        byte b = 2;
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
            ofFloat.addUpdateListener(new ah4(this, (byte) 11));
            this.H.addListener(new zb5(this, b));
            this.H.setDuration(180L);
            this.H.setInterpolator(r53.g);
            this.H.start();
        } else {
            float f = this.I ? 0.82f : 1.0f;
            df0 df0Var = this.a;
            df0Var.setScaleX(f);
            df0Var.setScaleY(this.I ? 0.82f : 1.0f);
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
        mn8 mn8Var;
        super.dispatchDraw(canvas);
        float d = this.O.d(this.P);
        if (d > 0.0f) {
            df0 df0Var = this.a;
            float height = (df0Var.getHeight() / 2.0f) + df0Var.getY() + hm.L(18.0f);
            float width = (df0Var.getWidth() / 2.0f) + df0Var.getX() + hm.L(18.0f);
            canvas.save();
            Paint paint2 = brb.s0;
            int i = brb.d6;
            wqb wqbVar = this.N;
            paint2.setColor(brb.v0(i, wqbVar));
            canvas.drawCircle(width, height, hm.L(11.33f) * d, brb.s0);
            if (this.R == null) {
                mn8 mn8Var2 = this.T;
                if (mn8Var2 == null) {
                    mn8 mn8Var3 = new mn8(brb.Ck, brb.Dk, -1, -1, this.N);
                    this.T = mn8Var3;
                    mn8Var = mn8Var3;
                } else {
                    mn8Var = mn8Var2;
                }
                mn8Var.d((int) (width - hm.L(10.0f)), 0.0f, (int) (height - hm.L(10.0f)), (int) (hm.L(10.0f) + width), 0.0f, (int) (hm.L(10.0f) + height));
                paint = this.T.f;
            } else {
                Paint paint3 = this.V;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.V = paint3;
                }
                paint3.setColor(brb.v0(brb.c8, wqbVar));
                paint = this.V;
            }
            canvas.drawCircle(width, height, hm.L(10.0f) * d, paint);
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
        wqb wqbVar = this.N;
        vh2 vh2Var = this.d;
        boolean z2 = this.L;
        df0 df0Var = this.a;
        fg0 fg0Var = this.b;
        rc0 rc0Var = this.e;
        yoa yoaVar = this.c;
        if (z) {
            ((FrameLayout.LayoutParams) fg0Var.getLayoutParams()).topMargin = hm.L(15.0f);
            ViewGroup.LayoutParams layoutParams = df0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = df0Var.getLayoutParams();
            int L = hm.L(38.0f);
            layoutParams2.height = L;
            layoutParams.width = L;
            if (vh2Var != null) {
                ((FrameLayout.LayoutParams) vh2Var.getLayoutParams()).topMargin = hm.L(25.0f);
                if (nd6.a0) {
                    ((FrameLayout.LayoutParams) vh2Var.getLayoutParams()).rightMargin = hm.L(31.0f);
                } else {
                    ((FrameLayout.LayoutParams) vh2Var.getLayoutParams()).leftMargin = hm.L(32.0f);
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
                    rc0Var.f(11);
                    break;
                case 1:
                    rc0Var.f(6);
                    break;
                case 2:
                    rc0Var.f(5);
                    break;
                case 3:
                    rc0Var.f(4);
                    break;
                case 4:
                    rc0Var.f(24);
                    break;
                case 5:
                    rc0Var.f(8);
                    break;
                case 6:
                    rc0Var.f(10);
                    break;
                case 7:
                    rc0Var.f(9);
                    break;
                case '\b':
                    rc0Var.f(23);
                    break;
                case '\t':
                    rc0Var.f(7);
                    break;
            }
            this.y = null;
            fg0Var.l(this.h, true);
            yoaVar.l(null, false);
            df0Var.p(null, "50_50", rc0Var);
        } else {
            CharSequence charSequence2 = this.n;
            if (charSequence2 == null || !TextUtils.isEmpty(charSequence2)) {
                ((FrameLayout.LayoutParams) fg0Var.getLayoutParams()).topMargin = hm.L(10.0f);
            } else {
                ((FrameLayout.LayoutParams) fg0Var.getLayoutParams()).topMargin = hm.L(19.0f);
            }
            ViewGroup.LayoutParams layoutParams3 = df0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams4 = df0Var.getLayoutParams();
            int L2 = hm.L(46.0f);
            layoutParams4.height = L2;
            layoutParams3.width = L2;
            if (vh2Var != null) {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) vh2Var.getLayoutParams();
                int L3 = hm.L(29.0f);
                byte b = this.G;
                layoutParams5.topMargin = L3 + b;
                if (nd6.a0) {
                    ((FrameLayout.LayoutParams) vh2Var.getLayoutParams()).rightMargin = hm.L(40.0f) + b;
                } else {
                    ((FrameLayout.LayoutParams) vh2Var.getLayoutParams()).leftMargin = hm.L(40.0f) + b;
                }
            }
            Object obj2 = this.f;
            if (!(obj2 instanceof TLRPC.User)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
                TLRPC.ChatPhoto chatPhoto = chat2.photo;
                TLRPC.FileLocation fileLocation = chatPhoto != null ? chatPhoto.photo_small : null;
                if (i != 0) {
                    int i2 = ye7.t5;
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
                rc0Var.p(chat2);
                CharSequence charSequence3 = this.h;
                if (charSequence3 != null) {
                    this.y = null;
                    fg0Var.l(charSequence3, true);
                } else {
                    if (str == null) {
                        str = chat2.title;
                    }
                    this.y = str;
                    fg0Var.l(str, false);
                }
                if (this.n == null) {
                    int i3 = brb.y6;
                    yoaVar.setTag(Integer.valueOf(i3));
                    if (z2) {
                        i3 = brb.fh;
                    }
                    asb.W(yoaVar, i3, null);
                    yoaVar.setEmojiColor(yoaVar.getTextColor());
                    if (chat2.participants_count != 0) {
                        if (!de2.T(chat2) || chat2.megagroup) {
                            yoaVar.l(nd6.G(chat2.participants_count, "Members", new Object[0]), false);
                        } else {
                            yoaVar.l(nd6.G(chat2.participants_count, "Subscribers", new Object[0]), false);
                        }
                    } else if (chat2.has_geo) {
                        yoaVar.l(nd6.M0(2131748364, null), false);
                    } else if (de2.t0(chat2)) {
                        if (!de2.T(chat2) || chat2.megagroup) {
                            yoaVar.l(nd6.M0(2131748360, null), false);
                        } else {
                            yoaVar.l(nd6.M0(2131752256, null), false);
                        }
                    } else if (!de2.T(chat2) || chat2.megagroup) {
                        yoaVar.l(nd6.M0(2131748363, null), false);
                    } else {
                        yoaVar.l(nd6.M0(2131752267, null), false);
                    }
                }
                df0Var.g(chat2, rc0Var);
                chat = chat2;
                df0Var.setRoundRadius(hm.L((chat == null && chat.forum) ? 14.0f : 24.0f));
                charSequence = this.n;
                if (charSequence != null) {
                    yoaVar.l(charSequence, true);
                    int i4 = brb.y6;
                    yoaVar.setTag(Integer.valueOf(i4));
                    if (z2) {
                        i4 = brb.fh;
                    }
                    asb.W(yoaVar, i4, wqbVar);
                    yoaVar.setEmojiColor(yoaVar.getTextColor());
                }
                g();
            }
            TLRPC.User user = (TLRPC.User) obj2;
            if (this.M && nec.D(user)) {
                fg0Var.l(nd6.M0(2131745597, null), true);
                yoaVar.l(null, false);
                rc0Var.f(1);
                df0Var.n(null, "50_50", rc0Var, user);
                ((FrameLayout.LayoutParams) fg0Var.getLayoutParams()).topMargin = hm.L(19.0f);
                return;
            }
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation2 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i5 = ye7.t5;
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
                    str3 = nec.r(user);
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
            rc0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            this.E = userStatus3 != null ? userStatus3.expires : 0;
            CharSequence charSequence4 = this.h;
            if (charSequence4 != null) {
                this.y = null;
                fg0Var.l(charSequence4, true);
            } else {
                if (str3 == null) {
                    str3 = nec.r(user);
                }
                this.y = str3;
                fg0Var.l(str3, false);
            }
            if (this.n == null) {
                if (user.bot) {
                    int i6 = brb.y6;
                    yoaVar.setTag(Integer.valueOf(i6));
                    if (z2) {
                        i6 = brb.fh;
                    }
                    asb.W(yoaVar, i6, wqbVar);
                    yoaVar.l(nd6.M0(2131753117, null), false);
                } else {
                    long j = user.id;
                    int i7 = this.x;
                    if (j == aec.h(i7).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i7).getCurrentTime()) || ye7.t1(i7).a0.containsKey(Long.valueOf(user.id)))) {
                        int i8 = brb.n6;
                        yoaVar.setTag(Integer.valueOf(i8));
                        if (z2) {
                            i8 = brb.gh;
                        }
                        asb.W(yoaVar, i8, wqbVar);
                        yoaVar.l(nd6.M0(2131747521, null), false);
                    } else {
                        int i9 = brb.y6;
                        yoaVar.setTag(Integer.valueOf(i9));
                        if (z2) {
                            i9 = brb.fh;
                        }
                        asb.W(yoaVar, i9, wqbVar);
                        yoaVar.l(nd6.d0(i7, user, null, null), false);
                    }
                }
                yoaVar.setEmojiColor(yoaVar.getTextColor());
            }
            df0Var.g(user, rc0Var);
        }
        chat = null;
        df0Var.setRoundRadius(hm.L((chat == null && chat.forum) ? 14.0f : 24.0f));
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
                requirementToContact = ye7.t1(this.x).Q2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.P == z && this.Q == fh3.j(requirementToContact)) {
            return;
        }
        this.P = z;
        this.Q = fh3.j(requirementToContact);
        this.O.f(this.P, true);
        invalidate();
    }

    public vh2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public yoa getStatusTextView() {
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
        wqb wqbVar = this.N;
        if (d <= 0.0f && this.w == 2 && (this.I || this.J > 0.0f)) {
            int v0 = brb.v0(brb.W6, wqbVar);
            Paint paint = this.K;
            paint.setColor(v0);
            df0 df0Var = this.a;
            canvas.drawCircle((df0Var.getMeasuredWidth() / 2) + df0Var.getLeft(), (df0Var.getMeasuredHeight() / 2) + df0Var.getTop(), (hm.L(4.0f) * this.J) + hm.L(18.0f), paint);
        }
        if (this.F) {
            boolean z = nd6.a0;
            byte b = this.G;
            int L = hm.L(z ? 0.0f : b + 72);
            int measuredWidth = getMeasuredWidth() - hm.L(nd6.a0 ? b + 72 : 0.0f);
            if (!this.L) {
                canvas.drawRect(L, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), brb.U0("paintDivider", wqbVar));
            } else {
                brb.k0.setColor(brb.v0(brb.Xg, wqbVar));
                canvas.drawRect(L, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), brb.k0);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        vh2 vh2Var = this.d;
        if (vh2Var != null ? vh2Var.a.q : this.I) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        Object obj = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hm.L((!(obj instanceof String) || "premium".equalsIgnoreCase((String) obj) || "miniapps".equalsIgnoreCase((String) this.f)) ? 58.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setCheckBoxEnabled(boolean z) {
        vh2 vh2Var = this.d;
        if (vh2Var != null) {
            vh2Var.setEnabled(z);
        }
    }

    public void setDrawDivider(boolean z) {
        this.F = z;
        invalidate();
    }

    public void setForbiddenCheck(boolean z) {
        this.d.setForbidden(z);
    }

    @Override // tqb
    public final void updateColors() {
        int textColor;
        yoa yoaVar = this.c;
        if (yoaVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = yoaVar.getTextColor()) != this.W) {
                    this.W = textColor;
                    yoaVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                fd4.g(e, true);
                return;
            }
        }
        df0 df0Var = this.a;
        if (df0Var != null) {
            df0Var.invalidate();
        }
        try {
            if (!this.s || df0Var == null) {
                return;
            }
            Drawable t = df0Var.getImageReceiver().t();
            if (t instanceof rc0) {
                ((rc0) t).h(brb.w0(null, brb.T7, false), brb.w0(null, brb.a8, false));
                df0Var.invalidate();
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public ue5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
