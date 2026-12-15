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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mj5 extends FrameLayout implements zxb {
    public int E;
    public boolean F;
    public final byte G;
    public ValueAnimator H;
    public boolean I;
    public float J;
    public final Paint K;
    public final boolean L;
    public final boolean M;
    public final cyb N;
    public final gn O;
    public boolean P;
    public long Q;
    public TL_account.requirementToContactPremium R;
    public boolean S;
    public xt8 T;
    public Drawable U;
    public Paint V;
    public int W;
    public final mf0 a;
    public final og0 b;
    public final yva c;
    public final yi2 d;
    public final ad0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    /* JADX WARN: Multi-variable type inference failed */
    public mj5(int i, int i2, cyb cybVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = ilc.t0;
        this.O = new gn(this, 0L, 350L, f73.h);
        this.N = cybVar;
        this.w = i;
        this.L = z2;
        this.F = false;
        this.G = i2;
        this.M = z;
        this.e = new ad0((cyb) null);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(24.0f));
        boolean z3 = ki6.a0;
        addView(mf0Var, l3f.d(46, 46.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i2 + 13, 6.0f, z3 ? i2 + 13 : 0.0f, 0.0f));
        og0 og0Var = new og0(context, (byte) 2);
        this.b = og0Var;
        uv7.i(og0Var);
        izb.W(og0Var, z2 ? gyb.Wg : gyb.A6, cybVar);
        og0Var.setTypeface(bm.o());
        og0Var.setTextSize(16);
        og0Var.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z4 = ki6.a0;
        addView(og0Var, l3f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, (z4 ? 28 : 72) + i2, 10.0f, (z4 ? 72 : 28) + i2, 0.0f));
        yva yvaVar = new yva(context);
        this.c = yvaVar;
        yvaVar.setTextSize(14);
        yvaVar.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z5 = ki6.a0;
        addView(yvaVar, l3f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, (z5 ? 28 : 72) + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            yi2 yi2Var = new yi2(21, cybVar, context);
            this.d = yi2Var;
            yi2Var.b(-1, gyb.X5, gyb.e7);
            yi2Var.setDrawUnchecked(false);
            yi2Var.setDrawBackgroundAsArc(3);
            boolean z6 = ki6.a0;
            addView(yi2Var, l3f.d(24, 24.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : i2 + 40, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.K = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static ad0 a(boolean z) {
        ad0 ad0Var = new ad0((cyb) null);
        ad0Var.f(8);
        ad0Var.p = z ? 0.8f : 1.1f;
        ad0Var.h(gyb.v0(null, gyb.N7, false), gyb.v0(null, gyb.U7, false));
        return ad0Var;
    }

    public static lp2 b(Context context, boolean z) {
        lp2 lp2Var = new lp2(new wm5(new xt8(gyb.vk, gyb.uk, -1, -1, null), (byte) 5), context.getResources().getDrawable(R.drawable.msg_settings_premium), 0, 0);
        if (z) {
            int M = bm.M(18.0f);
            int M2 = bm.M(18.0f);
            lp2Var.e = M;
            lp2Var.f = M2;
        }
        return lp2Var;
    }

    public final void c(boolean z, boolean z2) {
        yi2 yi2Var = this.d;
        if (yi2Var != null) {
            yi2Var.a(z, z2);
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
            ofFloat.addUpdateListener(new nd4((Object) this, (byte) 19));
            this.H.addListener(new sx4((Object) this, (byte) 9));
            this.H.setDuration(180L);
            this.H.setInterpolator(f73.g);
            this.H.start();
        } else {
            float f = this.I ? 0.82f : 1.0f;
            mf0 mf0Var = this.a;
            mf0Var.setScaleX(f);
            mf0Var.setScaleY(this.I ? 0.82f : 1.0f);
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
        xt8 xt8Var;
        super.dispatchDraw(canvas);
        float d = this.O.d(this.P);
        if (d > 0.0f) {
            mf0 mf0Var = this.a;
            float height = (mf0Var.getHeight() / 2.0f) + mf0Var.getY() + bm.M(18.0f);
            float width = (mf0Var.getWidth() / 2.0f) + mf0Var.getX() + bm.M(18.0f);
            canvas.save();
            Paint paint2 = gyb.q0;
            int i = gyb.X5;
            cyb cybVar = this.N;
            paint2.setColor(gyb.u0(i, cybVar));
            canvas.drawCircle(width, height, bm.M(11.33f) * d, gyb.q0);
            if (this.R == null) {
                xt8 xt8Var2 = this.T;
                if (xt8Var2 == null) {
                    xt8 xt8Var3 = new xt8(gyb.uk, gyb.vk, -1, -1, this.N);
                    this.T = xt8Var3;
                    xt8Var = xt8Var3;
                } else {
                    xt8Var = xt8Var2;
                }
                xt8Var.d((int) (width - bm.M(10.0f)), 0.0f, (int) (height - bm.M(10.0f)), (int) (bm.M(10.0f) + width), 0.0f, (int) (bm.M(10.0f) + height));
                paint = this.T.f;
            } else {
                Paint paint3 = this.V;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.V = paint3;
                }
                paint3.setColor(gyb.u0(gyb.W7, cybVar));
                paint = this.V;
            }
            canvas.drawCircle(width, height, bm.M(10.0f) * d, paint);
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
        cyb cybVar = this.N;
        yi2 yi2Var = this.d;
        boolean z2 = this.L;
        mf0 mf0Var = this.a;
        og0 og0Var = this.b;
        ad0 ad0Var = this.e;
        yva yvaVar = this.c;
        if (z) {
            ((FrameLayout.LayoutParams) og0Var.getLayoutParams()).topMargin = bm.M(15.0f);
            ViewGroup.LayoutParams layoutParams = mf0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = mf0Var.getLayoutParams();
            int M = bm.M(38.0f);
            layoutParams2.height = M;
            layoutParams.width = M;
            if (yi2Var != null) {
                ((FrameLayout.LayoutParams) yi2Var.getLayoutParams()).topMargin = bm.M(25.0f);
                if (ki6.a0) {
                    ((FrameLayout.LayoutParams) yi2Var.getLayoutParams()).rightMargin = bm.M(31.0f);
                } else {
                    ((FrameLayout.LayoutParams) yi2Var.getLayoutParams()).leftMargin = bm.M(32.0f);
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
                    ad0Var.f(11);
                    break;
                case 1:
                    ad0Var.f(6);
                    break;
                case 2:
                    ad0Var.f(5);
                    break;
                case 3:
                    ad0Var.f(4);
                    break;
                case 4:
                    ad0Var.f(24);
                    break;
                case 5:
                    ad0Var.f(8);
                    break;
                case 6:
                    ad0Var.f(10);
                    break;
                case 7:
                    ad0Var.f(9);
                    break;
                case '\b':
                    ad0Var.f(23);
                    break;
                case '\t':
                    ad0Var.f(7);
                    break;
            }
            this.y = null;
            og0Var.l(this.h, true);
            yvaVar.l(null, false);
            mf0Var.p(null, "50_50", ad0Var);
        } else {
            CharSequence charSequence2 = this.n;
            if (charSequence2 == null || !TextUtils.isEmpty(charSequence2)) {
                ((FrameLayout.LayoutParams) og0Var.getLayoutParams()).topMargin = bm.M(10.0f);
            } else {
                ((FrameLayout.LayoutParams) og0Var.getLayoutParams()).topMargin = bm.M(19.0f);
            }
            ViewGroup.LayoutParams layoutParams3 = mf0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams4 = mf0Var.getLayoutParams();
            int M2 = bm.M(46.0f);
            layoutParams4.height = M2;
            layoutParams3.width = M2;
            if (yi2Var != null) {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) yi2Var.getLayoutParams();
                int M3 = bm.M(29.0f);
                byte b = this.G;
                layoutParams5.topMargin = M3 + b;
                if (ki6.a0) {
                    ((FrameLayout.LayoutParams) yi2Var.getLayoutParams()).rightMargin = bm.M(40.0f) + b;
                } else {
                    ((FrameLayout.LayoutParams) yi2Var.getLayoutParams()).leftMargin = bm.M(40.0f) + b;
                }
            }
            Object obj2 = this.f;
            if (!(obj2 instanceof TLRPC.User)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
                TLRPC.ChatPhoto chatPhoto = chat2.photo;
                TLRPC.FileLocation fileLocation = chatPhoto != null ? chatPhoto.photo_small : null;
                if (i != 0) {
                    int i2 = oj7.w5;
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
                ad0Var.p(chat2);
                CharSequence charSequence3 = this.h;
                if (charSequence3 != null) {
                    this.y = null;
                    og0Var.l(charSequence3, true);
                } else {
                    if (str == null) {
                        str = chat2.title;
                    }
                    this.y = str;
                    og0Var.l(str, false);
                }
                if (this.n == null) {
                    int i3 = gyb.s6;
                    yvaVar.setTag(Integer.valueOf(i3));
                    if (z2) {
                        i3 = gyb.Xg;
                    }
                    izb.W(yvaVar, i3, null);
                    yvaVar.setEmojiColor(yvaVar.getTextColor());
                    if (chat2.participants_count != 0) {
                        if (!bf2.T(chat2) || chat2.megagroup) {
                            yvaVar.l(ki6.G(chat2.participants_count, "Members", new Object[0]), false);
                        } else {
                            yvaVar.l(ki6.G(chat2.participants_count, "Subscribers", new Object[0]), false);
                        }
                    } else if (chat2.has_geo) {
                        yvaVar.l(ki6.M0(2131748360, null), false);
                    } else if (bf2.t0(chat2)) {
                        if (!bf2.T(chat2) || chat2.megagroup) {
                            yvaVar.l(ki6.M0(2131748356, null), false);
                        } else {
                            yvaVar.l(ki6.M0(2131752282, null), false);
                        }
                    } else if (!bf2.T(chat2) || chat2.megagroup) {
                        yvaVar.l(ki6.M0(2131748359, null), false);
                    } else {
                        yvaVar.l(ki6.M0(2131752293, null), false);
                    }
                }
                mf0Var.g(chat2, ad0Var);
                chat = chat2;
                mf0Var.setRoundRadius(bm.M((chat == null && chat.forum) ? 14.0f : 24.0f));
                charSequence = this.n;
                if (charSequence != null) {
                    yvaVar.l(charSequence, true);
                    int i4 = gyb.s6;
                    yvaVar.setTag(Integer.valueOf(i4));
                    if (z2) {
                        i4 = gyb.Xg;
                    }
                    izb.W(yvaVar, i4, cybVar);
                    yvaVar.setEmojiColor(yvaVar.getTextColor());
                }
                g();
            }
            TLRPC.User user = (TLRPC.User) obj2;
            if (this.M && wlc.D(user)) {
                og0Var.l(ki6.M0(2131745541, null), true);
                yvaVar.l(null, false);
                ad0Var.f(1);
                mf0Var.n(null, "50_50", ad0Var, user);
                ((FrameLayout.LayoutParams) og0Var.getLayoutParams()).topMargin = bm.M(19.0f);
                return;
            }
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation2 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i5 = oj7.w5;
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
                    str3 = wlc.r(user);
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
            ad0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            this.E = userStatus3 != null ? userStatus3.expires : 0;
            CharSequence charSequence4 = this.h;
            if (charSequence4 != null) {
                this.y = null;
                og0Var.l(charSequence4, true);
            } else {
                if (str3 == null) {
                    str3 = wlc.r(user);
                }
                this.y = str3;
                og0Var.l(str3, false);
            }
            if (this.n == null) {
                if (user.bot) {
                    int i6 = gyb.s6;
                    yvaVar.setTag(Integer.valueOf(i6));
                    if (z2) {
                        i6 = gyb.Xg;
                    }
                    izb.W(yvaVar, i6, cybVar);
                    yvaVar.l(ki6.M0(2131753143, null), false);
                } else {
                    long j = user.id;
                    int i7 = this.x;
                    if (j == ilc.h(i7).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i7).getCurrentTime()) || oj7.s1(i7).c0.containsKey(Long.valueOf(user.id)))) {
                        int i8 = gyb.h6;
                        yvaVar.setTag(Integer.valueOf(i8));
                        if (z2) {
                            i8 = gyb.Yg;
                        }
                        izb.W(yvaVar, i8, cybVar);
                        yvaVar.l(ki6.M0(2131747468, null), false);
                    } else {
                        int i9 = gyb.s6;
                        yvaVar.setTag(Integer.valueOf(i9));
                        if (z2) {
                            i9 = gyb.Xg;
                        }
                        izb.W(yvaVar, i9, cybVar);
                        yvaVar.l(ki6.d0(i7, user, null, null), false);
                    }
                }
                yvaVar.setEmojiColor(yvaVar.getTextColor());
            }
            mf0Var.g(user, ad0Var);
        }
        chat = null;
        mf0Var.setRoundRadius(bm.M((chat == null && chat.forum) ? 14.0f : 24.0f));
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
                requirementToContact = oj7.s1(this.x).P2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.P == z && this.Q == si3.j(requirementToContact)) {
            return;
        }
        this.P = z;
        this.Q = si3.j(requirementToContact);
        this.O.f(this.P, true);
        invalidate();
    }

    public yi2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public yva getStatusTextView() {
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
        cyb cybVar = this.N;
        if (d <= 0.0f && this.w == 2 && (this.I || this.J > 0.0f)) {
            int u0 = gyb.u0(gyb.Q6, cybVar);
            Paint paint = this.K;
            paint.setColor(u0);
            mf0 mf0Var = this.a;
            canvas.drawCircle((mf0Var.getMeasuredWidth() / 2) + mf0Var.getLeft(), (mf0Var.getMeasuredHeight() / 2) + mf0Var.getTop(), (bm.M(4.0f) * this.J) + bm.M(18.0f), paint);
        }
        if (this.F) {
            boolean z = ki6.a0;
            byte b = this.G;
            int M = bm.M(z ? 0.0f : b + 72);
            int measuredWidth = getMeasuredWidth() - bm.M(ki6.a0 ? b + 72 : 0.0f);
            if (!this.L) {
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), gyb.T0(cybVar));
            } else {
                gyb.i0.setColor(gyb.u0(gyb.Pg, cybVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), gyb.i0);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        yi2 yi2Var = this.d;
        if (yi2Var != null ? yi2Var.a.q : this.I) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        Object obj = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M((!(obj instanceof String) || "premium".equalsIgnoreCase((String) obj) || "miniapps".equalsIgnoreCase((String) this.f)) ? 58.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setCheckBoxEnabled(boolean z) {
        yi2 yi2Var = this.d;
        if (yi2Var != null) {
            yi2Var.setEnabled(z);
        }
    }

    public void setDrawDivider(boolean z) {
        this.F = z;
        invalidate();
    }

    public void setForbiddenCheck(boolean z) {
        this.d.setForbidden(z);
    }

    @Override // zxb
    public final void updateColors() {
        int textColor;
        yva yvaVar = this.c;
        if (yvaVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = yvaVar.getTextColor()) != this.W) {
                    this.W = textColor;
                    yvaVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                cg4.g(e, true);
                return;
            }
        }
        mf0 mf0Var = this.a;
        if (mf0Var != null) {
            mf0Var.invalidate();
        }
        try {
            if (!this.s || mf0Var == null) {
                return;
            }
            Drawable t = mf0Var.getImageReceiver().t();
            if (t instanceof ad0) {
                ((ad0) t).h(gyb.v0(null, gyb.N7, false), gyb.v0(null, gyb.U7, false));
                mf0Var.invalidate();
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public mj5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
