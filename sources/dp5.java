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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dp5 extends FrameLayout implements hrd {
    public int H;
    public boolean I;
    public final byte J;
    public ValueAnimator K;
    public boolean L;
    public float M;
    public final Paint N;
    public final boolean O;
    public final boolean P;
    public final krd Q;
    public final go R;
    public boolean S;
    public long T;
    public TL_account.requirementToContactPremium U;
    public boolean V;
    public z19 W;
    public final vg0 a;
    public Drawable a0;
    public final xh0 b;
    public Paint b0;
    public final i5b c;
    public int c0;
    public final wk2 d;
    public final je0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    /* JADX WARN: Multi-variable type inference failed */
    public dp5(int i, int i2, krd krdVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = mfe.w0;
        this.R = new go(this, 0L, 350L, d93.h);
        this.Q = krdVar;
        this.w = i;
        this.O = z2;
        this.I = false;
        this.J = i2;
        this.P = z;
        this.e = new je0((krd) null);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(24.0f));
        boolean z3 = qo6.a0;
        addView(vg0Var, tzg.d(46, 46.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i2 + 13, 6.0f, z3 ? i2 + 13 : 0.0f, 0.0f));
        xh0 xh0Var = new xh0(context, (byte) 2);
        this.b = xh0Var;
        e38.i(xh0Var);
        qsd.W(xh0Var, z2 ? ord.Wg : ord.A6, krdVar);
        xh0Var.setTypeface(an.o());
        xh0Var.setTextSize(16);
        xh0Var.setGravity((qo6.a0 ? 5 : 3) | 48);
        boolean z4 = qo6.a0;
        addView(xh0Var, tzg.d(-1, 20.0f, (z4 ? 5 : 3) | 48, (z4 ? 28 : 72) + i2, 10.0f, (z4 ? 72 : 28) + i2, 0.0f));
        i5b i5bVar = new i5b(context);
        this.c = i5bVar;
        i5bVar.setTextSize(14);
        i5bVar.setGravity((qo6.a0 ? 5 : 3) | 48);
        boolean z5 = qo6.a0;
        addView(i5bVar, tzg.d(-1, 20.0f, (z5 ? 5 : 3) | 48, (z5 ? 28 : 72) + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            wk2 wk2Var = new wk2(21, krdVar, context);
            this.d = wk2Var;
            wk2Var.b(-1, ord.X5, ord.e7);
            wk2Var.setDrawUnchecked(false);
            wk2Var.setDrawBackgroundAsArc(3);
            boolean z6 = qo6.a0;
            addView(wk2Var, tzg.d(24, 24.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : i2 + 40, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.N = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(an.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static je0 a(boolean z) {
        je0 je0Var = new je0((krd) null);
        je0Var.f(8);
        je0Var.p = z ? 0.8f : 1.1f;
        je0Var.h(ord.v0(null, ord.N7, false), ord.v0(null, ord.U7, false));
        return je0Var;
    }

    public static kr2 b(Context context, boolean z) {
        kr2 kr2Var = new kr2(new ms5(new z19(ord.vk, ord.uk, -1, -1, null), (byte) 5), context.getResources().getDrawable(R.drawable.msg_settings_premium), 0, 0);
        if (z) {
            int M = an.M(18.0f);
            int M2 = an.M(18.0f);
            kr2Var.e = M;
            kr2Var.f = M2;
        }
        return kr2Var;
    }

    public final void c(boolean z, boolean z2) {
        wk2 wk2Var = this.d;
        if (wk2Var != null) {
            wk2Var.a(z, z2);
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
            ofFloat.addUpdateListener(new gh4((Object) this, (byte) 22));
            this.K.addListener(new jo4((Object) this, (byte) 12));
            this.K.setDuration(180L);
            this.K.setInterpolator(d93.g);
            this.K.start();
        } else {
            float f = this.L ? 0.82f : 1.0f;
            vg0 vg0Var = this.a;
            vg0Var.setScaleX(f);
            vg0Var.setScaleY(this.L ? 0.82f : 1.0f);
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
        z19 z19Var;
        super.dispatchDraw(canvas);
        float e = this.R.e(this.S);
        if (e > 0.0f) {
            vg0 vg0Var = this.a;
            float height = (vg0Var.getHeight() / 2.0f) + vg0Var.getY() + an.M(18.0f);
            float width = (vg0Var.getWidth() / 2.0f) + vg0Var.getX() + an.M(18.0f);
            canvas.save();
            Paint paint2 = ord.q0;
            int i = ord.X5;
            krd krdVar = this.Q;
            paint2.setColor(ord.u0(i, krdVar));
            canvas.drawCircle(width, height, an.M(11.33f) * e, ord.q0);
            if (this.U == null) {
                z19 z19Var2 = this.W;
                if (z19Var2 == null) {
                    z19 z19Var3 = new z19(ord.uk, ord.vk, -1, -1, this.Q);
                    this.W = z19Var3;
                    z19Var = z19Var3;
                } else {
                    z19Var = z19Var2;
                }
                z19Var.d((int) (width - an.M(10.0f)), 0.0f, (int) (height - an.M(10.0f)), (int) (an.M(10.0f) + width), 0.0f, (int) (an.M(10.0f) + height));
                paint = this.W.f;
            } else {
                Paint paint3 = this.b0;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.b0 = paint3;
                }
                paint3.setColor(ord.u0(ord.W7, krdVar));
                paint = this.b0;
            }
            canvas.drawCircle(width, height, an.M(10.0f) * e, paint);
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
        krd krdVar = this.Q;
        wk2 wk2Var = this.d;
        boolean z2 = this.O;
        vg0 vg0Var = this.a;
        xh0 xh0Var = this.b;
        je0 je0Var = this.e;
        i5b i5bVar = this.c;
        if (z) {
            ((FrameLayout.LayoutParams) xh0Var.getLayoutParams()).topMargin = an.M(15.0f);
            ViewGroup.LayoutParams layoutParams = vg0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = vg0Var.getLayoutParams();
            int M = an.M(38.0f);
            layoutParams2.height = M;
            layoutParams.width = M;
            if (wk2Var != null) {
                ((FrameLayout.LayoutParams) wk2Var.getLayoutParams()).topMargin = an.M(25.0f);
                if (qo6.a0) {
                    ((FrameLayout.LayoutParams) wk2Var.getLayoutParams()).rightMargin = an.M(31.0f);
                } else {
                    ((FrameLayout.LayoutParams) wk2Var.getLayoutParams()).leftMargin = an.M(32.0f);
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
                    je0Var.f(11);
                    break;
                case 1:
                    je0Var.f(6);
                    break;
                case 2:
                    je0Var.f(5);
                    break;
                case 3:
                    je0Var.f(4);
                    break;
                case 4:
                    je0Var.f(24);
                    break;
                case 5:
                    je0Var.f(8);
                    break;
                case 6:
                    je0Var.f(10);
                    break;
                case 7:
                    je0Var.f(9);
                    break;
                case '\b':
                    je0Var.f(23);
                    break;
                case '\t':
                    je0Var.f(7);
                    break;
            }
            this.y = null;
            xh0Var.l(this.h, true);
            i5bVar.l(null, false);
            vg0Var.p(null, "50_50", je0Var);
        } else {
            CharSequence charSequence2 = this.n;
            if (charSequence2 == null || !TextUtils.isEmpty(charSequence2)) {
                ((FrameLayout.LayoutParams) xh0Var.getLayoutParams()).topMargin = an.M(10.0f);
            } else {
                ((FrameLayout.LayoutParams) xh0Var.getLayoutParams()).topMargin = an.M(19.0f);
            }
            ViewGroup.LayoutParams layoutParams3 = vg0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams4 = vg0Var.getLayoutParams();
            int M2 = an.M(46.0f);
            layoutParams4.height = M2;
            layoutParams3.width = M2;
            if (wk2Var != null) {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) wk2Var.getLayoutParams();
                int M3 = an.M(29.0f);
                byte b = this.J;
                layoutParams5.topMargin = M3 + b;
                if (qo6.a0) {
                    ((FrameLayout.LayoutParams) wk2Var.getLayoutParams()).rightMargin = an.M(40.0f) + b;
                } else {
                    ((FrameLayout.LayoutParams) wk2Var.getLayoutParams()).leftMargin = an.M(40.0f) + b;
                }
            }
            Object obj2 = this.f;
            if (!(obj2 instanceof TLRPC.User)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
                TLRPC.ChatPhoto chatPhoto = chat2.photo;
                TLRPC.FileLocation fileLocation = chatPhoto != null ? chatPhoto.photo_small : null;
                if (i != 0) {
                    int i2 = kq7.A5;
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
                je0Var.p(chat2);
                CharSequence charSequence3 = this.h;
                if (charSequence3 != null) {
                    this.y = null;
                    xh0Var.l(charSequence3, true);
                } else {
                    if (str == null) {
                        str = chat2.title;
                    }
                    this.y = str;
                    xh0Var.l(str, false);
                }
                if (this.n == null) {
                    int i3 = ord.s6;
                    i5bVar.setTag(Integer.valueOf(i3));
                    if (z2) {
                        i3 = ord.Xg;
                    }
                    qsd.W(i5bVar, i3, null);
                    i5bVar.setEmojiColor(i5bVar.getTextColor());
                    if (chat2.participants_count != 0) {
                        if (!yg2.T(chat2) || chat2.megagroup) {
                            i5bVar.l(qo6.G(chat2.participants_count, "Members", new Object[0]), false);
                        } else {
                            i5bVar.l(qo6.G(chat2.participants_count, "Subscribers", new Object[0]), false);
                        }
                    } else if (chat2.has_geo) {
                        i5bVar.l(qo6.M0(2131748281, null), false);
                    } else if (yg2.t0(chat2)) {
                        if (!yg2.T(chat2) || chat2.megagroup) {
                            i5bVar.l(qo6.M0(2131748277, null), false);
                        } else {
                            i5bVar.l(qo6.M0(2131752247, null), false);
                        }
                    } else if (!yg2.T(chat2) || chat2.megagroup) {
                        i5bVar.l(qo6.M0(2131748280, null), false);
                    } else {
                        i5bVar.l(qo6.M0(2131752258, null), false);
                    }
                }
                vg0Var.g(chat2, je0Var);
                chat = chat2;
                vg0Var.setRoundRadius(an.M((chat == null && chat.forum) ? 14.0f : 24.0f));
                charSequence = this.n;
                if (charSequence != null) {
                    i5bVar.l(charSequence, true);
                    int i4 = ord.s6;
                    i5bVar.setTag(Integer.valueOf(i4));
                    if (z2) {
                        i4 = ord.Xg;
                    }
                    qsd.W(i5bVar, i4, krdVar);
                    i5bVar.setEmojiColor(i5bVar.getTextColor());
                }
                g();
            }
            TLRPC.User user = (TLRPC.User) obj2;
            if (this.P && zfe.D(user)) {
                xh0Var.l(qo6.M0(2131745463, null), true);
                i5bVar.l(null, false);
                je0Var.f(1);
                vg0Var.m(null, "50_50", je0Var, user);
                ((FrameLayout.LayoutParams) xh0Var.getLayoutParams()).topMargin = an.M(19.0f);
                return;
            }
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation2 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i5 = kq7.A5;
                boolean z4 = ((i & 2) == 0 || fileLocation2 == null) ? false : true;
                if (this.n == null && !z4 && (i & 4) != 0) {
                    TLRPC.UserStatus userStatus2 = user.status;
                    if ((userStatus2 != null ? userStatus2.expires : 0) != this.H) {
                        z4 = true;
                    }
                }
                if (z4 || this.h != null || this.y == null || (i & 1) == 0) {
                    str3 = null;
                } else {
                    str3 = zfe.r(user);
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
            je0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            this.H = userStatus3 != null ? userStatus3.expires : 0;
            CharSequence charSequence4 = this.h;
            if (charSequence4 != null) {
                this.y = null;
                xh0Var.l(charSequence4, true);
            } else {
                if (str3 == null) {
                    str3 = zfe.r(user);
                }
                this.y = str3;
                xh0Var.l(str3, false);
            }
            if (this.n == null) {
                if (user.bot) {
                    int i6 = ord.s6;
                    i5bVar.setTag(Integer.valueOf(i6));
                    if (z2) {
                        i6 = ord.Xg;
                    }
                    qsd.W(i5bVar, i6, krdVar);
                    i5bVar.l(qo6.M0(2131753111, null), false);
                } else {
                    long j = user.id;
                    int i7 = this.x;
                    if (j == mfe.h(i7).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i7).getCurrentTime()) || kq7.w1(i7).f0.containsKey(Long.valueOf(user.id)))) {
                        int i8 = ord.h6;
                        i5bVar.setTag(Integer.valueOf(i8));
                        if (z2) {
                            i8 = ord.Yg;
                        }
                        qsd.W(i5bVar, i8, krdVar);
                        i5bVar.l(qo6.M0(2131747391, null), false);
                    } else {
                        int i9 = ord.s6;
                        i5bVar.setTag(Integer.valueOf(i9));
                        if (z2) {
                            i9 = ord.Xg;
                        }
                        qsd.W(i5bVar, i9, krdVar);
                        i5bVar.l(qo6.d0(i7, user, null, null), false);
                    }
                }
                i5bVar.setEmojiColor(i5bVar.getTextColor());
            }
            vg0Var.g(user, je0Var);
        }
        chat = null;
        vg0Var.setRoundRadius(an.M((chat == null && chat.forum) ? 14.0f : 24.0f));
        charSequence = this.n;
        if (charSequence != null) {
        }
        g();
    }

    public final void g() {
        TL_account.RequirementToContact requirementToContact = null;
        if (this.V) {
            TL_account.requirementToContactPremium requirementtocontactpremium = this.U;
            if (requirementtocontactpremium != null) {
                requirementToContact = requirementtocontactpremium;
            } else if (this.f instanceof TLRPC.User) {
                requirementToContact = kq7.w1(this.x).T2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.S == z && this.T == dm3.j(requirementToContact)) {
            return;
        }
        this.S = z;
        this.T = dm3.j(requirementToContact);
        this.R.g(this.S, true);
        invalidate();
    }

    public wk2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public i5b getStatusTextView() {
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
        krd krdVar = this.Q;
        if (e <= 0.0f && this.w == 2 && (this.L || this.M > 0.0f)) {
            int u0 = ord.u0(ord.Q6, krdVar);
            Paint paint = this.N;
            paint.setColor(u0);
            vg0 vg0Var = this.a;
            canvas.drawCircle((vg0Var.getMeasuredWidth() / 2) + vg0Var.getLeft(), (vg0Var.getMeasuredHeight() / 2) + vg0Var.getTop(), (an.M(4.0f) * this.M) + an.M(18.0f), paint);
        }
        if (this.I) {
            boolean z = qo6.a0;
            byte b = this.J;
            int M = an.M(z ? 0.0f : b + 72);
            int measuredWidth = getMeasuredWidth() - an.M(qo6.a0 ? b + 72 : 0.0f);
            if (!this.O) {
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), ord.V0(krdVar));
            } else {
                ord.i0.setColor(ord.u0(ord.Pg, krdVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), ord.i0);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        wk2 wk2Var = this.d;
        if (wk2Var != null ? wk2Var.a.q : this.L) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        Object obj = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(an.M((!(obj instanceof String) || "premium".equalsIgnoreCase((String) obj) || "miniapps".equalsIgnoreCase((String) this.f)) ? 58.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setCheckBoxEnabled(boolean z) {
        wk2 wk2Var = this.d;
        if (wk2Var != null) {
            wk2Var.setEnabled(z);
        }
    }

    public void setDrawDivider(boolean z) {
        this.I = z;
        invalidate();
    }

    public void setForbiddenCheck(boolean z) {
        this.d.setForbidden(z);
    }

    @Override // hrd
    public final void updateColors() {
        int textColor;
        i5b i5bVar = this.c;
        if (i5bVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = i5bVar.getTextColor()) != this.c0) {
                    this.c0 = textColor;
                    i5bVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                mk4.g(e, true);
                return;
            }
        }
        vg0 vg0Var = this.a;
        if (vg0Var != null) {
            vg0Var.invalidate();
        }
        try {
            if (!this.s || vg0Var == null) {
                return;
            }
            Drawable s = vg0Var.getImageReceiver().s();
            if (s instanceof je0) {
                ((je0) s).h(ord.v0(null, ord.N7, false), ord.v0(null, ord.U7, false));
                vg0Var.invalidate();
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    public dp5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
