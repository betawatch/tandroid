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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ag5 extends FrameLayout implements xsb {
    public int E;
    public boolean F;
    public final byte G;
    public ValueAnimator H;
    public boolean I;
    public float J;
    public final Paint K;
    public final boolean L;
    public final boolean M;
    public final atb N;
    public final lm O;
    public boolean P;
    public long Q;
    public TL_account.requirementToContactPremium R;
    public boolean S;
    public rp8 T;
    public Drawable U;
    public Paint V;
    public int W;
    public final ne0 a;
    public final pf0 b;
    public final era c;
    public final qh2 d;
    public final bc0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    /* JADX WARN: Multi-variable type inference failed */
    public ag5(int i, int i2, atb atbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = dgc.t0;
        this.O = new lm(this, 0L, 350L, q53.h);
        this.N = atbVar;
        this.w = i;
        this.L = z2;
        this.F = false;
        this.G = i2;
        this.M = z;
        this.e = new bc0((atb) null);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(24.0f));
        boolean z3 = ue6.a0;
        addView(ne0Var, vxe.d(46, 46.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i2 + 13, 6.0f, z3 ? i2 + 13 : 0.0f, 0.0f));
        pf0 pf0Var = new pf0(context, (byte) 2);
        this.b = pf0Var;
        or7.i(pf0Var);
        cub.W(pf0Var, z2 ? etb.eh : etb.G6, atbVar);
        pf0Var.setTypeface(gl.o());
        pf0Var.setTextSize(16);
        pf0Var.setGravity((ue6.a0 ? 5 : 3) | 48);
        boolean z4 = ue6.a0;
        addView(pf0Var, vxe.d(-1, 20.0f, (z4 ? 5 : 3) | 48, (z4 ? 28 : 72) + i2, 10.0f, (z4 ? 72 : 28) + i2, 0.0f));
        era eraVar = new era(context);
        this.c = eraVar;
        eraVar.setTextSize(14);
        eraVar.setGravity((ue6.a0 ? 5 : 3) | 48);
        boolean z5 = ue6.a0;
        addView(eraVar, vxe.d(-1, 20.0f, (z5 ? 5 : 3) | 48, (z5 ? 28 : 72) + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            qh2 qh2Var = new qh2(21, atbVar, context);
            this.d = qh2Var;
            qh2Var.b(-1, etb.d6, etb.k7);
            qh2Var.setDrawUnchecked(false);
            qh2Var.setDrawBackgroundAsArc(3);
            boolean z6 = ue6.a0;
            addView(qh2Var, vxe.d(24, 24.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : i2 + 40, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.K = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(gl.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static bc0 a(boolean z) {
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.f(8);
        bc0Var.p = z ? 0.8f : 1.1f;
        bc0Var.h(etb.w0(null, etb.T7, false), etb.w0(null, etb.a8, false));
        return bc0Var;
    }

    public static co2 b(Context context, boolean z) {
        co2 co2Var = new co2(new jj5(new rp8(etb.Dk, etb.Ck, -1, -1, null), (byte) 4), context.getResources().getDrawable(R.drawable.msg_settings_premium), 0, 0);
        if (z) {
            int M = gl.M(18.0f);
            int M2 = gl.M(18.0f);
            co2Var.e = M;
            co2Var.f = M2;
        }
        return co2Var;
    }

    public final void c(boolean z, boolean z2) {
        qh2 qh2Var = this.d;
        if (qh2Var != null) {
            qh2Var.a(z, z2);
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
            ofFloat.addUpdateListener(new ch4((Object) this, (byte) 13));
            this.H.addListener(new fd5(this, b));
            this.H.setDuration(180L);
            this.H.setInterpolator(q53.g);
            this.H.start();
        } else {
            float f = this.I ? 0.82f : 1.0f;
            ne0 ne0Var = this.a;
            ne0Var.setScaleX(f);
            ne0Var.setScaleY(this.I ? 0.82f : 1.0f);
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
        rp8 rp8Var;
        super.dispatchDraw(canvas);
        float d = this.O.d(this.P);
        if (d > 0.0f) {
            ne0 ne0Var = this.a;
            float height = (ne0Var.getHeight() / 2.0f) + ne0Var.getY() + gl.M(18.0f);
            float width = (ne0Var.getWidth() / 2.0f) + ne0Var.getX() + gl.M(18.0f);
            canvas.save();
            Paint paint2 = etb.s0;
            int i = etb.d6;
            atb atbVar = this.N;
            paint2.setColor(etb.v0(i, atbVar));
            canvas.drawCircle(width, height, gl.M(11.33f) * d, etb.s0);
            if (this.R == null) {
                rp8 rp8Var2 = this.T;
                if (rp8Var2 == null) {
                    rp8 rp8Var3 = new rp8(etb.Ck, etb.Dk, -1, -1, this.N);
                    this.T = rp8Var3;
                    rp8Var = rp8Var3;
                } else {
                    rp8Var = rp8Var2;
                }
                rp8Var.d((int) (width - gl.M(10.0f)), 0.0f, (int) (height - gl.M(10.0f)), (int) (gl.M(10.0f) + width), 0.0f, (int) (gl.M(10.0f) + height));
                paint = this.T.f;
            } else {
                Paint paint3 = this.V;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.V = paint3;
                }
                paint3.setColor(etb.v0(etb.c8, atbVar));
                paint = this.V;
            }
            canvas.drawCircle(width, height, gl.M(10.0f) * d, paint);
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
        atb atbVar = this.N;
        qh2 qh2Var = this.d;
        boolean z2 = this.L;
        ne0 ne0Var = this.a;
        pf0 pf0Var = this.b;
        bc0 bc0Var = this.e;
        era eraVar = this.c;
        if (z) {
            ((FrameLayout.LayoutParams) pf0Var.getLayoutParams()).topMargin = gl.M(15.0f);
            ViewGroup.LayoutParams layoutParams = ne0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = ne0Var.getLayoutParams();
            int M = gl.M(38.0f);
            layoutParams2.height = M;
            layoutParams.width = M;
            if (qh2Var != null) {
                ((FrameLayout.LayoutParams) qh2Var.getLayoutParams()).topMargin = gl.M(25.0f);
                if (ue6.a0) {
                    ((FrameLayout.LayoutParams) qh2Var.getLayoutParams()).rightMargin = gl.M(31.0f);
                } else {
                    ((FrameLayout.LayoutParams) qh2Var.getLayoutParams()).leftMargin = gl.M(32.0f);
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
                    bc0Var.f(11);
                    break;
                case 1:
                    bc0Var.f(6);
                    break;
                case 2:
                    bc0Var.f(5);
                    break;
                case 3:
                    bc0Var.f(4);
                    break;
                case 4:
                    bc0Var.f(24);
                    break;
                case 5:
                    bc0Var.f(8);
                    break;
                case 6:
                    bc0Var.f(10);
                    break;
                case 7:
                    bc0Var.f(9);
                    break;
                case '\b':
                    bc0Var.f(23);
                    break;
                case '\t':
                    bc0Var.f(7);
                    break;
            }
            this.y = null;
            pf0Var.l(this.h, true);
            eraVar.l(null, false);
            ne0Var.p(null, "50_50", bc0Var);
        } else {
            CharSequence charSequence2 = this.n;
            if (charSequence2 == null || !TextUtils.isEmpty(charSequence2)) {
                ((FrameLayout.LayoutParams) pf0Var.getLayoutParams()).topMargin = gl.M(10.0f);
            } else {
                ((FrameLayout.LayoutParams) pf0Var.getLayoutParams()).topMargin = gl.M(19.0f);
            }
            ViewGroup.LayoutParams layoutParams3 = ne0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams4 = ne0Var.getLayoutParams();
            int M2 = gl.M(46.0f);
            layoutParams4.height = M2;
            layoutParams3.width = M2;
            if (qh2Var != null) {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) qh2Var.getLayoutParams();
                int M3 = gl.M(29.0f);
                byte b = this.G;
                layoutParams5.topMargin = M3 + b;
                if (ue6.a0) {
                    ((FrameLayout.LayoutParams) qh2Var.getLayoutParams()).rightMargin = gl.M(40.0f) + b;
                } else {
                    ((FrameLayout.LayoutParams) qh2Var.getLayoutParams()).leftMargin = gl.M(40.0f) + b;
                }
            }
            Object obj2 = this.f;
            if (!(obj2 instanceof TLRPC.User)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
                TLRPC.ChatPhoto chatPhoto = chat2.photo;
                TLRPC.FileLocation fileLocation = chatPhoto != null ? chatPhoto.photo_small : null;
                if (i != 0) {
                    int i2 = fg7.s5;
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
                bc0Var.p(chat2);
                CharSequence charSequence3 = this.h;
                if (charSequence3 != null) {
                    this.y = null;
                    pf0Var.l(charSequence3, true);
                } else {
                    if (str == null) {
                        str = chat2.title;
                    }
                    this.y = str;
                    pf0Var.l(str, false);
                }
                if (this.n == null) {
                    int i3 = etb.y6;
                    eraVar.setTag(Integer.valueOf(i3));
                    if (z2) {
                        i3 = etb.fh;
                    }
                    cub.W(eraVar, i3, null);
                    eraVar.setEmojiColor(eraVar.getTextColor());
                    if (chat2.participants_count != 0) {
                        if (!ae2.T(chat2) || chat2.megagroup) {
                            eraVar.l(ue6.G(chat2.participants_count, "Members", new Object[0]), false);
                        } else {
                            eraVar.l(ue6.G(chat2.participants_count, "Subscribers", new Object[0]), false);
                        }
                    } else if (chat2.has_geo) {
                        eraVar.l(ue6.M0(2131748388, null), false);
                    } else if (ae2.t0(chat2)) {
                        if (!ae2.T(chat2) || chat2.megagroup) {
                            eraVar.l(ue6.M0(2131748384, null), false);
                        } else {
                            eraVar.l(ue6.M0(2131752280, null), false);
                        }
                    } else if (!ae2.T(chat2) || chat2.megagroup) {
                        eraVar.l(ue6.M0(2131748387, null), false);
                    } else {
                        eraVar.l(ue6.M0(2131752291, null), false);
                    }
                }
                ne0Var.g(chat2, bc0Var);
                chat = chat2;
                ne0Var.setRoundRadius(gl.M((chat == null && chat.forum) ? 14.0f : 24.0f));
                charSequence = this.n;
                if (charSequence != null) {
                    eraVar.l(charSequence, true);
                    int i4 = etb.y6;
                    eraVar.setTag(Integer.valueOf(i4));
                    if (z2) {
                        i4 = etb.fh;
                    }
                    cub.W(eraVar, i4, atbVar);
                    eraVar.setEmojiColor(eraVar.getTextColor());
                }
                g();
            }
            TLRPC.User user = (TLRPC.User) obj2;
            if (this.M && rgc.D(user)) {
                pf0Var.l(ue6.M0(2131745619, null), true);
                eraVar.l(null, false);
                bc0Var.f(1);
                ne0Var.n(null, "50_50", bc0Var, user);
                ((FrameLayout.LayoutParams) pf0Var.getLayoutParams()).topMargin = gl.M(19.0f);
                return;
            }
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation2 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i5 = fg7.s5;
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
                    str3 = rgc.r(user);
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
            bc0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            this.E = userStatus3 != null ? userStatus3.expires : 0;
            CharSequence charSequence4 = this.h;
            if (charSequence4 != null) {
                this.y = null;
                pf0Var.l(charSequence4, true);
            } else {
                if (str3 == null) {
                    str3 = rgc.r(user);
                }
                this.y = str3;
                pf0Var.l(str3, false);
            }
            if (this.n == null) {
                if (user.bot) {
                    int i6 = etb.y6;
                    eraVar.setTag(Integer.valueOf(i6));
                    if (z2) {
                        i6 = etb.fh;
                    }
                    cub.W(eraVar, i6, atbVar);
                    eraVar.l(ue6.M0(2131753141, null), false);
                } else {
                    long j = user.id;
                    int i7 = this.x;
                    if (j == dgc.h(i7).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i7).getCurrentTime()) || fg7.s1(i7).a0.containsKey(Long.valueOf(user.id)))) {
                        int i8 = etb.n6;
                        eraVar.setTag(Integer.valueOf(i8));
                        if (z2) {
                            i8 = etb.gh;
                        }
                        cub.W(eraVar, i8, atbVar);
                        eraVar.l(ue6.M0(2131747543, null), false);
                    } else {
                        int i9 = etb.y6;
                        eraVar.setTag(Integer.valueOf(i9));
                        if (z2) {
                            i9 = etb.fh;
                        }
                        cub.W(eraVar, i9, atbVar);
                        eraVar.l(ue6.d0(i7, user, null, null), false);
                    }
                }
                eraVar.setEmojiColor(eraVar.getTextColor());
            }
            ne0Var.g(user, bc0Var);
        }
        chat = null;
        ne0Var.setRoundRadius(gl.M((chat == null && chat.forum) ? 14.0f : 24.0f));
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
                requirementToContact = fg7.s1(this.x).P2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.P == z && this.Q == bh3.j(requirementToContact)) {
            return;
        }
        this.P = z;
        this.Q = bh3.j(requirementToContact);
        this.O.f(this.P, true);
        invalidate();
    }

    public qh2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public era getStatusTextView() {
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
        atb atbVar = this.N;
        if (d <= 0.0f && this.w == 2 && (this.I || this.J > 0.0f)) {
            int v0 = etb.v0(etb.W6, atbVar);
            Paint paint = this.K;
            paint.setColor(v0);
            ne0 ne0Var = this.a;
            canvas.drawCircle((ne0Var.getMeasuredWidth() / 2) + ne0Var.getLeft(), (ne0Var.getMeasuredHeight() / 2) + ne0Var.getTop(), (gl.M(4.0f) * this.J) + gl.M(18.0f), paint);
        }
        if (this.F) {
            boolean z = ue6.a0;
            byte b = this.G;
            int M = gl.M(z ? 0.0f : b + 72);
            int measuredWidth = getMeasuredWidth() - gl.M(ue6.a0 ? b + 72 : 0.0f);
            if (!this.L) {
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), etb.U0("paintDivider", atbVar));
            } else {
                etb.k0.setColor(etb.v0(etb.Xg, atbVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), etb.k0);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        qh2 qh2Var = this.d;
        if (qh2Var != null ? qh2Var.a.q : this.I) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        Object obj = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M((!(obj instanceof String) || "premium".equalsIgnoreCase((String) obj) || "miniapps".equalsIgnoreCase((String) this.f)) ? 58.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setCheckBoxEnabled(boolean z) {
        qh2 qh2Var = this.d;
        if (qh2Var != null) {
            qh2Var.setEnabled(z);
        }
    }

    public void setDrawDivider(boolean z) {
        this.F = z;
        invalidate();
    }

    public void setForbiddenCheck(boolean z) {
        this.d.setForbidden(z);
    }

    @Override // xsb
    public final void updateColors() {
        int textColor;
        era eraVar = this.c;
        if (eraVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = eraVar.getTextColor()) != this.W) {
                    this.W = textColor;
                    eraVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                zd4.g(e, true);
                return;
            }
        }
        ne0 ne0Var = this.a;
        if (ne0Var != null) {
            ne0Var.invalidate();
        }
        try {
            if (!this.s || ne0Var == null) {
                return;
            }
            Drawable t = ne0Var.getImageReceiver().t();
            if (t instanceof bc0) {
                ((bc0) t).h(etb.w0(null, etb.T7, false), etb.w0(null, etb.a8, false));
                ne0Var.invalidate();
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public ag5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
