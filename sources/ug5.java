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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ug5 extends FrameLayout implements otb {
    public int E;
    public boolean F;
    public final byte G;
    public ValueAnimator H;
    public boolean I;
    public float J;
    public final Paint K;
    public final boolean L;
    public final boolean M;
    public final rtb N;
    public final tm O;
    public boolean P;
    public long Q;
    public TL_account.requirementToContactPremium R;
    public boolean S;
    public fq8 T;
    public Drawable U;
    public Paint V;
    public int W;
    public final af0 a;
    public final cg0 b;
    public final tra c;
    public final di2 d;
    public final oc0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    /* JADX WARN: Multi-variable type inference failed */
    public ug5(int i, int i2, rtb rtbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = xgc.t0;
        this.O = new tm(this, 0L, 350L, j63.h);
        this.N = rtbVar;
        this.w = i;
        this.L = z2;
        this.F = false;
        this.G = i2;
        this.M = z;
        this.e = new oc0((rtb) null);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(24.0f));
        boolean z3 = of6.a0;
        addView(af0Var, sye.d(46, 46.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i2 + 13, 6.0f, z3 ? i2 + 13 : 0.0f, 0.0f));
        cg0 cg0Var = new cg0(context, (byte) 2);
        this.b = cg0Var;
        ds7.i(cg0Var);
        uub.W(cg0Var, z2 ? wtb.eh : wtb.G6, rtbVar);
        cg0Var.setTypeface(ol.o());
        cg0Var.setTextSize(16);
        cg0Var.setGravity((of6.a0 ? 5 : 3) | 48);
        boolean z4 = of6.a0;
        addView(cg0Var, sye.d(-1, 20.0f, (z4 ? 5 : 3) | 48, (z4 ? 28 : 72) + i2, 10.0f, (z4 ? 72 : 28) + i2, 0.0f));
        tra traVar = new tra(context);
        this.c = traVar;
        traVar.setTextSize(14);
        traVar.setGravity((of6.a0 ? 5 : 3) | 48);
        boolean z5 = of6.a0;
        addView(traVar, sye.d(-1, 20.0f, (z5 ? 5 : 3) | 48, (z5 ? 28 : 72) + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            di2 di2Var = new di2(21, rtbVar, context);
            this.d = di2Var;
            di2Var.b(-1, wtb.d6, wtb.k7);
            di2Var.setDrawUnchecked(false);
            di2Var.setDrawBackgroundAsArc(3);
            boolean z6 = of6.a0;
            addView(di2Var, sye.d(24, 24.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : i2 + 40, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.K = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(ol.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static oc0 a(boolean z) {
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.f(8);
        oc0Var.p = z ? 0.8f : 1.1f;
        oc0Var.h(wtb.w0(null, wtb.T7, false), wtb.w0(null, wtb.a8, false));
        return oc0Var;
    }

    public static po2 b(Context context, boolean z) {
        po2 po2Var = new po2(new dk5(new fq8(wtb.Dk, wtb.Ck, -1, -1, null), (byte) 4), context.getResources().getDrawable(R.drawable.msg_settings_premium), 0, 0);
        if (z) {
            int M = ol.M(18.0f);
            int M2 = ol.M(18.0f);
            po2Var.e = M;
            po2Var.f = M2;
        }
        return po2Var;
    }

    public final void c(boolean z, boolean z2) {
        di2 di2Var = this.d;
        if (di2Var != null) {
            di2Var.a(z, z2);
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
            ofFloat.addUpdateListener(new xh4((Object) this, (byte) 13));
            this.H.addListener(new zd5(this, b));
            this.H.setDuration(180L);
            this.H.setInterpolator(j63.g);
            this.H.start();
        } else {
            float f = this.I ? 0.82f : 1.0f;
            af0 af0Var = this.a;
            af0Var.setScaleX(f);
            af0Var.setScaleY(this.I ? 0.82f : 1.0f);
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
        fq8 fq8Var;
        super.dispatchDraw(canvas);
        float d = this.O.d(this.P);
        if (d > 0.0f) {
            af0 af0Var = this.a;
            float height = (af0Var.getHeight() / 2.0f) + af0Var.getY() + ol.M(18.0f);
            float width = (af0Var.getWidth() / 2.0f) + af0Var.getX() + ol.M(18.0f);
            canvas.save();
            Paint paint2 = wtb.s0;
            int i = wtb.d6;
            rtb rtbVar = this.N;
            paint2.setColor(wtb.v0(i, rtbVar));
            canvas.drawCircle(width, height, ol.M(11.33f) * d, wtb.s0);
            if (this.R == null) {
                fq8 fq8Var2 = this.T;
                if (fq8Var2 == null) {
                    fq8 fq8Var3 = new fq8(wtb.Ck, wtb.Dk, -1, -1, this.N);
                    this.T = fq8Var3;
                    fq8Var = fq8Var3;
                } else {
                    fq8Var = fq8Var2;
                }
                fq8Var.d((int) (width - ol.M(10.0f)), 0.0f, (int) (height - ol.M(10.0f)), (int) (ol.M(10.0f) + width), 0.0f, (int) (ol.M(10.0f) + height));
                paint = this.T.f;
            } else {
                Paint paint3 = this.V;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.V = paint3;
                }
                paint3.setColor(wtb.v0(wtb.c8, rtbVar));
                paint = this.V;
            }
            canvas.drawCircle(width, height, ol.M(10.0f) * d, paint);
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
        rtb rtbVar = this.N;
        di2 di2Var = this.d;
        boolean z2 = this.L;
        af0 af0Var = this.a;
        cg0 cg0Var = this.b;
        oc0 oc0Var = this.e;
        tra traVar = this.c;
        if (z) {
            ((FrameLayout.LayoutParams) cg0Var.getLayoutParams()).topMargin = ol.M(15.0f);
            ViewGroup.LayoutParams layoutParams = af0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = af0Var.getLayoutParams();
            int M = ol.M(38.0f);
            layoutParams2.height = M;
            layoutParams.width = M;
            if (di2Var != null) {
                ((FrameLayout.LayoutParams) di2Var.getLayoutParams()).topMargin = ol.M(25.0f);
                if (of6.a0) {
                    ((FrameLayout.LayoutParams) di2Var.getLayoutParams()).rightMargin = ol.M(31.0f);
                } else {
                    ((FrameLayout.LayoutParams) di2Var.getLayoutParams()).leftMargin = ol.M(32.0f);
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
                    oc0Var.f(11);
                    break;
                case 1:
                    oc0Var.f(6);
                    break;
                case 2:
                    oc0Var.f(5);
                    break;
                case 3:
                    oc0Var.f(4);
                    break;
                case 4:
                    oc0Var.f(24);
                    break;
                case 5:
                    oc0Var.f(8);
                    break;
                case 6:
                    oc0Var.f(10);
                    break;
                case 7:
                    oc0Var.f(9);
                    break;
                case '\b':
                    oc0Var.f(23);
                    break;
                case '\t':
                    oc0Var.f(7);
                    break;
            }
            this.y = null;
            cg0Var.l(this.h, true);
            traVar.l(null, false);
            af0Var.p(null, "50_50", oc0Var);
        } else {
            CharSequence charSequence2 = this.n;
            if (charSequence2 == null || !TextUtils.isEmpty(charSequence2)) {
                ((FrameLayout.LayoutParams) cg0Var.getLayoutParams()).topMargin = ol.M(10.0f);
            } else {
                ((FrameLayout.LayoutParams) cg0Var.getLayoutParams()).topMargin = ol.M(19.0f);
            }
            ViewGroup.LayoutParams layoutParams3 = af0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams4 = af0Var.getLayoutParams();
            int M2 = ol.M(46.0f);
            layoutParams4.height = M2;
            layoutParams3.width = M2;
            if (di2Var != null) {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) di2Var.getLayoutParams();
                int M3 = ol.M(29.0f);
                byte b = this.G;
                layoutParams5.topMargin = M3 + b;
                if (of6.a0) {
                    ((FrameLayout.LayoutParams) di2Var.getLayoutParams()).rightMargin = ol.M(40.0f) + b;
                } else {
                    ((FrameLayout.LayoutParams) di2Var.getLayoutParams()).leftMargin = ol.M(40.0f) + b;
                }
            }
            Object obj2 = this.f;
            if (!(obj2 instanceof TLRPC.User)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
                TLRPC.ChatPhoto chatPhoto = chat2.photo;
                TLRPC.FileLocation fileLocation = chatPhoto != null ? chatPhoto.photo_small : null;
                if (i != 0) {
                    int i2 = yg7.s5;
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
                oc0Var.p(chat2);
                CharSequence charSequence3 = this.h;
                if (charSequence3 != null) {
                    this.y = null;
                    cg0Var.l(charSequence3, true);
                } else {
                    if (str == null) {
                        str = chat2.title;
                    }
                    this.y = str;
                    cg0Var.l(str, false);
                }
                if (this.n == null) {
                    int i3 = wtb.y6;
                    traVar.setTag(Integer.valueOf(i3));
                    if (z2) {
                        i3 = wtb.fh;
                    }
                    uub.W(traVar, i3, null);
                    traVar.setEmojiColor(traVar.getTextColor());
                    if (chat2.participants_count != 0) {
                        if (!ne2.T(chat2) || chat2.megagroup) {
                            traVar.l(of6.G(chat2.participants_count, "Members", new Object[0]), false);
                        } else {
                            traVar.l(of6.G(chat2.participants_count, "Subscribers", new Object[0]), false);
                        }
                    } else if (chat2.has_geo) {
                        traVar.l(of6.M0(2131748385, null), false);
                    } else if (ne2.t0(chat2)) {
                        if (!ne2.T(chat2) || chat2.megagroup) {
                            traVar.l(of6.M0(2131748381, null), false);
                        } else {
                            traVar.l(of6.M0(2131752280, null), false);
                        }
                    } else if (!ne2.T(chat2) || chat2.megagroup) {
                        traVar.l(of6.M0(2131748384, null), false);
                    } else {
                        traVar.l(of6.M0(2131752291, null), false);
                    }
                }
                af0Var.g(chat2, oc0Var);
                chat = chat2;
                af0Var.setRoundRadius(ol.M((chat == null && chat.forum) ? 14.0f : 24.0f));
                charSequence = this.n;
                if (charSequence != null) {
                    traVar.l(charSequence, true);
                    int i4 = wtb.y6;
                    traVar.setTag(Integer.valueOf(i4));
                    if (z2) {
                        i4 = wtb.fh;
                    }
                    uub.W(traVar, i4, rtbVar);
                    traVar.setEmojiColor(traVar.getTextColor());
                }
                g();
            }
            TLRPC.User user = (TLRPC.User) obj2;
            if (this.M && lhc.D(user)) {
                cg0Var.l(of6.M0(2131745616, null), true);
                traVar.l(null, false);
                oc0Var.f(1);
                af0Var.n(null, "50_50", oc0Var, user);
                ((FrameLayout.LayoutParams) cg0Var.getLayoutParams()).topMargin = ol.M(19.0f);
                return;
            }
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation2 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i5 = yg7.s5;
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
                    str3 = lhc.r(user);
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
            oc0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            this.E = userStatus3 != null ? userStatus3.expires : 0;
            CharSequence charSequence4 = this.h;
            if (charSequence4 != null) {
                this.y = null;
                cg0Var.l(charSequence4, true);
            } else {
                if (str3 == null) {
                    str3 = lhc.r(user);
                }
                this.y = str3;
                cg0Var.l(str3, false);
            }
            if (this.n == null) {
                if (user.bot) {
                    int i6 = wtb.y6;
                    traVar.setTag(Integer.valueOf(i6));
                    if (z2) {
                        i6 = wtb.fh;
                    }
                    uub.W(traVar, i6, rtbVar);
                    traVar.l(of6.M0(2131753141, null), false);
                } else {
                    long j = user.id;
                    int i7 = this.x;
                    if (j == xgc.h(i7).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i7).getCurrentTime()) || yg7.s1(i7).a0.containsKey(Long.valueOf(user.id)))) {
                        int i8 = wtb.n6;
                        traVar.setTag(Integer.valueOf(i8));
                        if (z2) {
                            i8 = wtb.gh;
                        }
                        uub.W(traVar, i8, rtbVar);
                        traVar.l(of6.M0(2131747540, null), false);
                    } else {
                        int i9 = wtb.y6;
                        traVar.setTag(Integer.valueOf(i9));
                        if (z2) {
                            i9 = wtb.fh;
                        }
                        uub.W(traVar, i9, rtbVar);
                        traVar.l(of6.d0(i7, user, null, null), false);
                    }
                }
                traVar.setEmojiColor(traVar.getTextColor());
            }
            af0Var.g(user, oc0Var);
        }
        chat = null;
        af0Var.setRoundRadius(ol.M((chat == null && chat.forum) ? 14.0f : 24.0f));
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
                requirementToContact = yg7.s1(this.x).O2(((TLRPC.User) this.f).id);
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

    public tra getStatusTextView() {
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
        rtb rtbVar = this.N;
        if (d <= 0.0f && this.w == 2 && (this.I || this.J > 0.0f)) {
            int v0 = wtb.v0(wtb.W6, rtbVar);
            Paint paint = this.K;
            paint.setColor(v0);
            af0 af0Var = this.a;
            canvas.drawCircle((af0Var.getMeasuredWidth() / 2) + af0Var.getLeft(), (af0Var.getMeasuredHeight() / 2) + af0Var.getTop(), (ol.M(4.0f) * this.J) + ol.M(18.0f), paint);
        }
        if (this.F) {
            boolean z = of6.a0;
            byte b = this.G;
            int M = ol.M(z ? 0.0f : b + 72);
            int measuredWidth = getMeasuredWidth() - ol.M(of6.a0 ? b + 72 : 0.0f);
            if (!this.L) {
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), wtb.U0("paintDivider", rtbVar));
            } else {
                wtb.k0.setColor(wtb.v0(wtb.Xg, rtbVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), wtb.k0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ol.M((!(obj instanceof String) || "premium".equalsIgnoreCase((String) obj) || "miniapps".equalsIgnoreCase((String) this.f)) ? 58.0f : 50.0f), TLObject.FLAG_30));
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

    @Override // otb
    public final void updateColors() {
        int textColor;
        tra traVar = this.c;
        if (traVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = traVar.getTextColor()) != this.W) {
                    this.W = textColor;
                    traVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                ue4.g(e, true);
                return;
            }
        }
        af0 af0Var = this.a;
        if (af0Var != null) {
            af0Var.invalidate();
        }
        try {
            if (!this.s || af0Var == null) {
                return;
            }
            Drawable t = af0Var.getImageReceiver().t();
            if (t instanceof oc0) {
                ((oc0) t).h(wtb.w0(null, wtb.T7, false), wtb.w0(null, wtb.a8, false));
                af0Var.invalidate();
            }
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }

    public ug5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
