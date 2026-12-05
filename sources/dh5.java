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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dh5 extends FrameLayout implements evb {
    public int E;
    public boolean F;
    public final byte G;
    public ValueAnimator H;
    public boolean I;
    public float J;
    public final Paint K;
    public final boolean L;
    public final boolean M;
    public final hvb N;
    public final um O;
    public boolean P;
    public long Q;
    public TL_account.requirementToContactPremium R;
    public boolean S;
    public pr8 T;
    public Drawable U;
    public Paint V;
    public int W;
    public final bf0 a;
    public final dg0 b;
    public final gta c;
    public final di2 d;
    public final pc0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    /* JADX WARN: Multi-variable type inference failed */
    public dh5(int i, int i2, hvb hvbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = nic.t0;
        this.O = new um(this, 0L, 350L, j63.h);
        this.N = hvbVar;
        this.w = i;
        this.L = z2;
        this.F = false;
        this.G = i2;
        this.M = z;
        this.e = new pc0((hvb) null);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(24.0f));
        boolean z3 = ag6.a0;
        addView(bf0Var, j0f.d(46, 46.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i2 + 13, 6.0f, z3 ? i2 + 13 : 0.0f, 0.0f));
        dg0 dg0Var = new dg0(context, (byte) 2);
        this.b = dg0Var;
        rt7.i(dg0Var);
        jwb.W(dg0Var, z2 ? lvb.eh : lvb.G6, hvbVar);
        dg0Var.setTypeface(pl.o());
        dg0Var.setTextSize(16);
        dg0Var.setGravity((ag6.a0 ? 5 : 3) | 48);
        boolean z4 = ag6.a0;
        addView(dg0Var, j0f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, (z4 ? 28 : 72) + i2, 10.0f, (z4 ? 72 : 28) + i2, 0.0f));
        gta gtaVar = new gta(context);
        this.c = gtaVar;
        gtaVar.setTextSize(14);
        gtaVar.setGravity((ag6.a0 ? 5 : 3) | 48);
        boolean z5 = ag6.a0;
        addView(gtaVar, j0f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, (z5 ? 28 : 72) + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            di2 di2Var = new di2(21, hvbVar, context);
            this.d = di2Var;
            di2Var.b(-1, lvb.d6, lvb.k7);
            di2Var.setDrawUnchecked(false);
            di2Var.setDrawBackgroundAsArc(3);
            boolean z6 = ag6.a0;
            addView(di2Var, j0f.d(24, 24.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : i2 + 40, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.K = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pl.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static pc0 a(boolean z) {
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.f(8);
        pc0Var.p = z ? 0.8f : 1.1f;
        pc0Var.h(lvb.w0(null, lvb.T7, false), lvb.w0(null, lvb.a8, false));
        return pc0Var;
    }

    public static qo2 b(Context context, boolean z) {
        qo2 qo2Var = new qo2(new nk5(new pr8(lvb.Dk, lvb.Ck, -1, -1, null), (byte) 4), context.getResources().getDrawable(R.drawable.msg_settings_premium), 0, 0);
        if (z) {
            int M = pl.M(18.0f);
            int M2 = pl.M(18.0f);
            qo2Var.e = M;
            qo2Var.f = M2;
        }
        return qo2Var;
    }

    public final void c(boolean z, boolean z2) {
        di2 di2Var = this.d;
        if (di2Var != null) {
            di2Var.a(z, z2);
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
            ofFloat.addUpdateListener(new zb4((Object) this, (byte) 17));
            this.H.addListener(new sw4((Object) this, (byte) 6));
            this.H.setDuration(180L);
            this.H.setInterpolator(j63.g);
            this.H.start();
        } else {
            float f = this.I ? 0.82f : 1.0f;
            bf0 bf0Var = this.a;
            bf0Var.setScaleX(f);
            bf0Var.setScaleY(this.I ? 0.82f : 1.0f);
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
        pr8 pr8Var;
        super.dispatchDraw(canvas);
        float d = this.O.d(this.P);
        if (d > 0.0f) {
            bf0 bf0Var = this.a;
            float height = (bf0Var.getHeight() / 2.0f) + bf0Var.getY() + pl.M(18.0f);
            float width = (bf0Var.getWidth() / 2.0f) + bf0Var.getX() + pl.M(18.0f);
            canvas.save();
            Paint paint2 = lvb.s0;
            int i = lvb.d6;
            hvb hvbVar = this.N;
            paint2.setColor(lvb.v0(i, hvbVar));
            canvas.drawCircle(width, height, pl.M(11.33f) * d, lvb.s0);
            if (this.R == null) {
                pr8 pr8Var2 = this.T;
                if (pr8Var2 == null) {
                    pr8 pr8Var3 = new pr8(lvb.Ck, lvb.Dk, -1, -1, this.N);
                    this.T = pr8Var3;
                    pr8Var = pr8Var3;
                } else {
                    pr8Var = pr8Var2;
                }
                pr8Var.d((int) (width - pl.M(10.0f)), 0.0f, (int) (height - pl.M(10.0f)), (int) (pl.M(10.0f) + width), 0.0f, (int) (pl.M(10.0f) + height));
                paint = this.T.f;
            } else {
                Paint paint3 = this.V;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.V = paint3;
                }
                paint3.setColor(lvb.v0(lvb.c8, hvbVar));
                paint = this.V;
            }
            canvas.drawCircle(width, height, pl.M(10.0f) * d, paint);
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
        hvb hvbVar = this.N;
        di2 di2Var = this.d;
        boolean z2 = this.L;
        bf0 bf0Var = this.a;
        dg0 dg0Var = this.b;
        pc0 pc0Var = this.e;
        gta gtaVar = this.c;
        if (z) {
            ((FrameLayout.LayoutParams) dg0Var.getLayoutParams()).topMargin = pl.M(15.0f);
            ViewGroup.LayoutParams layoutParams = bf0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = bf0Var.getLayoutParams();
            int M = pl.M(38.0f);
            layoutParams2.height = M;
            layoutParams.width = M;
            if (di2Var != null) {
                ((FrameLayout.LayoutParams) di2Var.getLayoutParams()).topMargin = pl.M(25.0f);
                if (ag6.a0) {
                    ((FrameLayout.LayoutParams) di2Var.getLayoutParams()).rightMargin = pl.M(31.0f);
                } else {
                    ((FrameLayout.LayoutParams) di2Var.getLayoutParams()).leftMargin = pl.M(32.0f);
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
                    pc0Var.f(11);
                    break;
                case 1:
                    pc0Var.f(6);
                    break;
                case 2:
                    pc0Var.f(5);
                    break;
                case 3:
                    pc0Var.f(4);
                    break;
                case 4:
                    pc0Var.f(24);
                    break;
                case 5:
                    pc0Var.f(8);
                    break;
                case 6:
                    pc0Var.f(10);
                    break;
                case 7:
                    pc0Var.f(9);
                    break;
                case '\b':
                    pc0Var.f(23);
                    break;
                case '\t':
                    pc0Var.f(7);
                    break;
            }
            this.y = null;
            dg0Var.l(this.h, true);
            gtaVar.l(null, false);
            bf0Var.p(null, "50_50", pc0Var);
        } else {
            CharSequence charSequence2 = this.n;
            if (charSequence2 == null || !TextUtils.isEmpty(charSequence2)) {
                ((FrameLayout.LayoutParams) dg0Var.getLayoutParams()).topMargin = pl.M(10.0f);
            } else {
                ((FrameLayout.LayoutParams) dg0Var.getLayoutParams()).topMargin = pl.M(19.0f);
            }
            ViewGroup.LayoutParams layoutParams3 = bf0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams4 = bf0Var.getLayoutParams();
            int M2 = pl.M(46.0f);
            layoutParams4.height = M2;
            layoutParams3.width = M2;
            if (di2Var != null) {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) di2Var.getLayoutParams();
                int M3 = pl.M(29.0f);
                byte b = this.G;
                layoutParams5.topMargin = M3 + b;
                if (ag6.a0) {
                    ((FrameLayout.LayoutParams) di2Var.getLayoutParams()).rightMargin = pl.M(40.0f) + b;
                } else {
                    ((FrameLayout.LayoutParams) di2Var.getLayoutParams()).leftMargin = pl.M(40.0f) + b;
                }
            }
            Object obj2 = this.f;
            if (!(obj2 instanceof TLRPC.User)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
                TLRPC.ChatPhoto chatPhoto = chat2.photo;
                TLRPC.FileLocation fileLocation = chatPhoto != null ? chatPhoto.photo_small : null;
                if (i != 0) {
                    int i2 = kh7.u5;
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
                pc0Var.p(chat2);
                CharSequence charSequence3 = this.h;
                if (charSequence3 != null) {
                    this.y = null;
                    dg0Var.l(charSequence3, true);
                } else {
                    if (str == null) {
                        str = chat2.title;
                    }
                    this.y = str;
                    dg0Var.l(str, false);
                }
                if (this.n == null) {
                    int i3 = lvb.y6;
                    gtaVar.setTag(Integer.valueOf(i3));
                    if (z2) {
                        i3 = lvb.fh;
                    }
                    jwb.W(gtaVar, i3, null);
                    gtaVar.setEmojiColor(gtaVar.getTextColor());
                    if (chat2.participants_count != 0) {
                        if (!ne2.T(chat2) || chat2.megagroup) {
                            gtaVar.l(ag6.G(chat2.participants_count, "Members", new Object[0]), false);
                        } else {
                            gtaVar.l(ag6.G(chat2.participants_count, "Subscribers", new Object[0]), false);
                        }
                    } else if (chat2.has_geo) {
                        gtaVar.l(ag6.M0(2131748385, null), false);
                    } else if (ne2.t0(chat2)) {
                        if (!ne2.T(chat2) || chat2.megagroup) {
                            gtaVar.l(ag6.M0(2131748381, null), false);
                        } else {
                            gtaVar.l(ag6.M0(2131752280, null), false);
                        }
                    } else if (!ne2.T(chat2) || chat2.megagroup) {
                        gtaVar.l(ag6.M0(2131748384, null), false);
                    } else {
                        gtaVar.l(ag6.M0(2131752291, null), false);
                    }
                }
                bf0Var.g(chat2, pc0Var);
                chat = chat2;
                bf0Var.setRoundRadius(pl.M((chat == null && chat.forum) ? 14.0f : 24.0f));
                charSequence = this.n;
                if (charSequence != null) {
                    gtaVar.l(charSequence, true);
                    int i4 = lvb.y6;
                    gtaVar.setTag(Integer.valueOf(i4));
                    if (z2) {
                        i4 = lvb.fh;
                    }
                    jwb.W(gtaVar, i4, hvbVar);
                    gtaVar.setEmojiColor(gtaVar.getTextColor());
                }
                g();
            }
            TLRPC.User user = (TLRPC.User) obj2;
            if (this.M && bjc.D(user)) {
                dg0Var.l(ag6.M0(2131745573, null), true);
                gtaVar.l(null, false);
                pc0Var.f(1);
                bf0Var.n(null, "50_50", pc0Var, user);
                ((FrameLayout.LayoutParams) dg0Var.getLayoutParams()).topMargin = pl.M(19.0f);
                return;
            }
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation2 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i5 = kh7.u5;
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
                    str3 = bjc.r(user);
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
            pc0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            this.E = userStatus3 != null ? userStatus3.expires : 0;
            CharSequence charSequence4 = this.h;
            if (charSequence4 != null) {
                this.y = null;
                dg0Var.l(charSequence4, true);
            } else {
                if (str3 == null) {
                    str3 = bjc.r(user);
                }
                this.y = str3;
                dg0Var.l(str3, false);
            }
            if (this.n == null) {
                if (user.bot) {
                    int i6 = lvb.y6;
                    gtaVar.setTag(Integer.valueOf(i6));
                    if (z2) {
                        i6 = lvb.fh;
                    }
                    jwb.W(gtaVar, i6, hvbVar);
                    gtaVar.l(ag6.M0(2131753141, null), false);
                } else {
                    long j = user.id;
                    int i7 = this.x;
                    if (j == nic.h(i7).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i7).getCurrentTime()) || kh7.s1(i7).c0.containsKey(Long.valueOf(user.id)))) {
                        int i8 = lvb.n6;
                        gtaVar.setTag(Integer.valueOf(i8));
                        if (z2) {
                            i8 = lvb.gh;
                        }
                        jwb.W(gtaVar, i8, hvbVar);
                        gtaVar.l(ag6.M0(2131747500, null), false);
                    } else {
                        int i9 = lvb.y6;
                        gtaVar.setTag(Integer.valueOf(i9));
                        if (z2) {
                            i9 = lvb.fh;
                        }
                        jwb.W(gtaVar, i9, hvbVar);
                        gtaVar.l(ag6.d0(i7, user, null, null), false);
                    }
                }
                gtaVar.setEmojiColor(gtaVar.getTextColor());
            }
            bf0Var.g(user, pc0Var);
        }
        chat = null;
        bf0Var.setRoundRadius(pl.M((chat == null && chat.forum) ? 14.0f : 24.0f));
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
                requirementToContact = kh7.s1(this.x).P2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.P == z && this.Q == uh3.j(requirementToContact)) {
            return;
        }
        this.P = z;
        this.Q = uh3.j(requirementToContact);
        this.O.f(this.P, true);
        invalidate();
    }

    public di2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public gta getStatusTextView() {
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
        hvb hvbVar = this.N;
        if (d <= 0.0f && this.w == 2 && (this.I || this.J > 0.0f)) {
            int v0 = lvb.v0(lvb.W6, hvbVar);
            Paint paint = this.K;
            paint.setColor(v0);
            bf0 bf0Var = this.a;
            canvas.drawCircle((bf0Var.getMeasuredWidth() / 2) + bf0Var.getLeft(), (bf0Var.getMeasuredHeight() / 2) + bf0Var.getTop(), (pl.M(4.0f) * this.J) + pl.M(18.0f), paint);
        }
        if (this.F) {
            boolean z = ag6.a0;
            byte b = this.G;
            int M = pl.M(z ? 0.0f : b + 72);
            int measuredWidth = getMeasuredWidth() - pl.M(ag6.a0 ? b + 72 : 0.0f);
            if (!this.L) {
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), lvb.U0("paintDivider", hvbVar));
            } else {
                lvb.k0.setColor(lvb.v0(lvb.Xg, hvbVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), lvb.k0);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        di2 di2Var = this.d;
        if (di2Var != null ? di2Var.a.q : this.I) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        Object obj = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pl.M((!(obj instanceof String) || "premium".equalsIgnoreCase((String) obj) || "miniapps".equalsIgnoreCase((String) this.f)) ? 58.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setCheckBoxEnabled(boolean z) {
        di2 di2Var = this.d;
        if (di2Var != null) {
            di2Var.setEnabled(z);
        }
    }

    public void setDrawDivider(boolean z) {
        this.F = z;
        invalidate();
    }

    public void setForbiddenCheck(boolean z) {
        this.d.setForbidden(z);
    }

    @Override // evb
    public final void updateColors() {
        int textColor;
        gta gtaVar = this.c;
        if (gtaVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = gtaVar.getTextColor()) != this.W) {
                    this.W = textColor;
                    gtaVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                ef4.g(e, true);
                return;
            }
        }
        bf0 bf0Var = this.a;
        if (bf0Var != null) {
            bf0Var.invalidate();
        }
        try {
            if (!this.s || bf0Var == null) {
                return;
            }
            Drawable t = bf0Var.getImageReceiver().t();
            if (t instanceof pc0) {
                ((pc0) t).h(lvb.w0(null, lvb.T7, false), lvb.w0(null, lvb.a8, false));
                bf0Var.invalidate();
            }
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }

    public dh5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
