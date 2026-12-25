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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ip5 extends FrameLayout implements w6c {
    public int H;
    public boolean I;
    public final byte J;
    public ValueAnimator K;
    public boolean L;
    public float M;
    public final Paint N;
    public final boolean O;
    public final boolean P;
    public final z6c Q;
    public final io R;
    public boolean S;
    public long T;
    public TL_account.requirementToContactPremium U;
    public boolean V;
    public d19 W;
    public final yg0 a;
    public Drawable a0;
    public final ai0 b;
    public Paint b0;
    public final q4b c;
    public int c0;
    public final dl2 d;
    public final le0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    /* JADX WARN: Multi-variable type inference failed */
    public ip5(int i, int i2, z6c z6cVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = yuc.w0;
        this.R = new io(this, 0L, 350L, k93.h);
        this.Q = z6cVar;
        this.w = i;
        this.O = z2;
        this.I = false;
        this.J = i2;
        this.P = z;
        this.e = new le0((z6c) null);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(24.0f));
        boolean z3 = uo6.a0;
        addView(yg0Var, eff.d(46, 46.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i2 + 13, 6.0f, z3 ? i2 + 13 : 0.0f, 0.0f));
        ai0 ai0Var = new ai0(context, (byte) 2);
        this.b = ai0Var;
        v28.i(ai0Var);
        f8c.W(ai0Var, z2 ? d7c.Wg : d7c.A6, z6cVar);
        ai0Var.setTypeface(cn.o());
        ai0Var.setTextSize(16);
        ai0Var.setGravity((uo6.a0 ? 5 : 3) | 48);
        boolean z4 = uo6.a0;
        addView(ai0Var, eff.d(-1, 20.0f, (z4 ? 5 : 3) | 48, (z4 ? 28 : 72) + i2, 10.0f, (z4 ? 72 : 28) + i2, 0.0f));
        q4b q4bVar = new q4b(context);
        this.c = q4bVar;
        q4bVar.setTextSize(14);
        q4bVar.setGravity((uo6.a0 ? 5 : 3) | 48);
        boolean z5 = uo6.a0;
        addView(q4bVar, eff.d(-1, 20.0f, (z5 ? 5 : 3) | 48, (z5 ? 28 : 72) + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            dl2 dl2Var = new dl2(21, z6cVar, context);
            this.d = dl2Var;
            dl2Var.b(-1, d7c.X5, d7c.e7);
            dl2Var.setDrawUnchecked(false);
            dl2Var.setDrawBackgroundAsArc(3);
            boolean z6 = uo6.a0;
            addView(dl2Var, eff.d(24, 24.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : i2 + 40, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.N = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cn.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static le0 a(boolean z) {
        le0 le0Var = new le0((z6c) null);
        le0Var.f(8);
        le0Var.p = z ? 0.8f : 1.1f;
        le0Var.h(d7c.v0(null, d7c.N7, false), d7c.v0(null, d7c.U7, false));
        return le0Var;
    }

    public static qr2 b(Context context, boolean z) {
        qr2 qr2Var = new qr2(new rs5(new d19(d7c.vk, d7c.uk, -1, -1, null), (byte) 5), context.getResources().getDrawable(R.drawable.msg_settings_premium), 0, 0);
        if (z) {
            int M = cn.M(18.0f);
            int M2 = cn.M(18.0f);
            qr2Var.e = M;
            qr2Var.f = M2;
        }
        return qr2Var;
    }

    public final void c(boolean z, boolean z2) {
        dl2 dl2Var = this.d;
        if (dl2Var != null) {
            dl2Var.a(z, z2);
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
            ofFloat.addUpdateListener(new lh4((Object) this, (byte) 22));
            this.K.addListener(new qo4((Object) this, (byte) 12));
            this.K.setDuration(180L);
            this.K.setInterpolator(k93.g);
            this.K.start();
        } else {
            float f = this.L ? 0.82f : 1.0f;
            yg0 yg0Var = this.a;
            yg0Var.setScaleX(f);
            yg0Var.setScaleY(this.L ? 0.82f : 1.0f);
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
        d19 d19Var;
        super.dispatchDraw(canvas);
        float e = this.R.e(this.S);
        if (e > 0.0f) {
            yg0 yg0Var = this.a;
            float height = (yg0Var.getHeight() / 2.0f) + yg0Var.getY() + cn.M(18.0f);
            float width = (yg0Var.getWidth() / 2.0f) + yg0Var.getX() + cn.M(18.0f);
            canvas.save();
            Paint paint2 = d7c.q0;
            int i = d7c.X5;
            z6c z6cVar = this.Q;
            paint2.setColor(d7c.u0(i, z6cVar));
            canvas.drawCircle(width, height, cn.M(11.33f) * e, d7c.q0);
            if (this.U == null) {
                d19 d19Var2 = this.W;
                if (d19Var2 == null) {
                    d19 d19Var3 = new d19(d7c.uk, d7c.vk, -1, -1, this.Q);
                    this.W = d19Var3;
                    d19Var = d19Var3;
                } else {
                    d19Var = d19Var2;
                }
                d19Var.d((int) (width - cn.M(10.0f)), 0.0f, (int) (height - cn.M(10.0f)), (int) (cn.M(10.0f) + width), 0.0f, (int) (cn.M(10.0f) + height));
                paint = this.W.f;
            } else {
                Paint paint3 = this.b0;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.b0 = paint3;
                }
                paint3.setColor(d7c.u0(d7c.W7, z6cVar));
                paint = this.b0;
            }
            canvas.drawCircle(width, height, cn.M(10.0f) * e, paint);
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
        z6c z6cVar = this.Q;
        dl2 dl2Var = this.d;
        boolean z2 = this.O;
        yg0 yg0Var = this.a;
        ai0 ai0Var = this.b;
        le0 le0Var = this.e;
        q4b q4bVar = this.c;
        if (z) {
            ((FrameLayout.LayoutParams) ai0Var.getLayoutParams()).topMargin = cn.M(15.0f);
            ViewGroup.LayoutParams layoutParams = yg0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = yg0Var.getLayoutParams();
            int M = cn.M(38.0f);
            layoutParams2.height = M;
            layoutParams.width = M;
            if (dl2Var != null) {
                ((FrameLayout.LayoutParams) dl2Var.getLayoutParams()).topMargin = cn.M(25.0f);
                if (uo6.a0) {
                    ((FrameLayout.LayoutParams) dl2Var.getLayoutParams()).rightMargin = cn.M(31.0f);
                } else {
                    ((FrameLayout.LayoutParams) dl2Var.getLayoutParams()).leftMargin = cn.M(32.0f);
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
                    le0Var.f(11);
                    break;
                case 1:
                    le0Var.f(6);
                    break;
                case 2:
                    le0Var.f(5);
                    break;
                case 3:
                    le0Var.f(4);
                    break;
                case 4:
                    le0Var.f(24);
                    break;
                case 5:
                    le0Var.f(8);
                    break;
                case 6:
                    le0Var.f(10);
                    break;
                case 7:
                    le0Var.f(9);
                    break;
                case '\b':
                    le0Var.f(23);
                    break;
                case '\t':
                    le0Var.f(7);
                    break;
            }
            this.y = null;
            ai0Var.l(this.h, true);
            q4bVar.l(null, false);
            yg0Var.p(null, "50_50", le0Var);
        } else {
            CharSequence charSequence2 = this.n;
            if (charSequence2 == null || !TextUtils.isEmpty(charSequence2)) {
                ((FrameLayout.LayoutParams) ai0Var.getLayoutParams()).topMargin = cn.M(10.0f);
            } else {
                ((FrameLayout.LayoutParams) ai0Var.getLayoutParams()).topMargin = cn.M(19.0f);
            }
            ViewGroup.LayoutParams layoutParams3 = yg0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams4 = yg0Var.getLayoutParams();
            int M2 = cn.M(46.0f);
            layoutParams4.height = M2;
            layoutParams3.width = M2;
            if (dl2Var != null) {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) dl2Var.getLayoutParams();
                int M3 = cn.M(29.0f);
                byte b = this.J;
                layoutParams5.topMargin = M3 + b;
                if (uo6.a0) {
                    ((FrameLayout.LayoutParams) dl2Var.getLayoutParams()).rightMargin = cn.M(40.0f) + b;
                } else {
                    ((FrameLayout.LayoutParams) dl2Var.getLayoutParams()).leftMargin = cn.M(40.0f) + b;
                }
            }
            Object obj2 = this.f;
            if (!(obj2 instanceof TLRPC.User)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
                TLRPC.ChatPhoto chatPhoto = chat2.photo;
                TLRPC.FileLocation fileLocation = chatPhoto != null ? chatPhoto.photo_small : null;
                if (i != 0) {
                    int i2 = cq7.A5;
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
                le0Var.p(chat2);
                CharSequence charSequence3 = this.h;
                if (charSequence3 != null) {
                    this.y = null;
                    ai0Var.l(charSequence3, true);
                } else {
                    if (str == null) {
                        str = chat2.title;
                    }
                    this.y = str;
                    ai0Var.l(str, false);
                }
                if (this.n == null) {
                    int i3 = d7c.s6;
                    q4bVar.setTag(Integer.valueOf(i3));
                    if (z2) {
                        i3 = d7c.Xg;
                    }
                    f8c.W(q4bVar, i3, null);
                    q4bVar.setEmojiColor(q4bVar.getTextColor());
                    if (chat2.participants_count != 0) {
                        if (!fh2.T(chat2) || chat2.megagroup) {
                            q4bVar.l(uo6.G(chat2.participants_count, "Members", new Object[0]), false);
                        } else {
                            q4bVar.l(uo6.G(chat2.participants_count, "Subscribers", new Object[0]), false);
                        }
                    } else if (chat2.has_geo) {
                        q4bVar.l(uo6.M0(2131748281, null), false);
                    } else if (fh2.t0(chat2)) {
                        if (!fh2.T(chat2) || chat2.megagroup) {
                            q4bVar.l(uo6.M0(2131748277, null), false);
                        } else {
                            q4bVar.l(uo6.M0(2131752247, null), false);
                        }
                    } else if (!fh2.T(chat2) || chat2.megagroup) {
                        q4bVar.l(uo6.M0(2131748280, null), false);
                    } else {
                        q4bVar.l(uo6.M0(2131752258, null), false);
                    }
                }
                yg0Var.g(chat2, le0Var);
                chat = chat2;
                yg0Var.setRoundRadius(cn.M((chat == null && chat.forum) ? 14.0f : 24.0f));
                charSequence = this.n;
                if (charSequence != null) {
                    q4bVar.l(charSequence, true);
                    int i4 = d7c.s6;
                    q4bVar.setTag(Integer.valueOf(i4));
                    if (z2) {
                        i4 = d7c.Xg;
                    }
                    f8c.W(q4bVar, i4, z6cVar);
                    q4bVar.setEmojiColor(q4bVar.getTextColor());
                }
                g();
            }
            TLRPC.User user = (TLRPC.User) obj2;
            if (this.P && lvc.D(user)) {
                ai0Var.l(uo6.M0(2131745463, null), true);
                q4bVar.l(null, false);
                le0Var.f(1);
                yg0Var.m(null, "50_50", le0Var, user);
                ((FrameLayout.LayoutParams) ai0Var.getLayoutParams()).topMargin = cn.M(19.0f);
                return;
            }
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation2 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i5 = cq7.A5;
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
                    str3 = lvc.r(user);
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
            le0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            this.H = userStatus3 != null ? userStatus3.expires : 0;
            CharSequence charSequence4 = this.h;
            if (charSequence4 != null) {
                this.y = null;
                ai0Var.l(charSequence4, true);
            } else {
                if (str3 == null) {
                    str3 = lvc.r(user);
                }
                this.y = str3;
                ai0Var.l(str3, false);
            }
            if (this.n == null) {
                if (user.bot) {
                    int i6 = d7c.s6;
                    q4bVar.setTag(Integer.valueOf(i6));
                    if (z2) {
                        i6 = d7c.Xg;
                    }
                    f8c.W(q4bVar, i6, z6cVar);
                    q4bVar.l(uo6.M0(2131753111, null), false);
                } else {
                    long j = user.id;
                    int i7 = this.x;
                    if (j == yuc.h(i7).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i7).getCurrentTime()) || cq7.w1(i7).f0.containsKey(Long.valueOf(user.id)))) {
                        int i8 = d7c.h6;
                        q4bVar.setTag(Integer.valueOf(i8));
                        if (z2) {
                            i8 = d7c.Yg;
                        }
                        f8c.W(q4bVar, i8, z6cVar);
                        q4bVar.l(uo6.M0(2131747391, null), false);
                    } else {
                        int i9 = d7c.s6;
                        q4bVar.setTag(Integer.valueOf(i9));
                        if (z2) {
                            i9 = d7c.Xg;
                        }
                        f8c.W(q4bVar, i9, z6cVar);
                        q4bVar.l(uo6.d0(i7, user, null, null), false);
                    }
                }
                q4bVar.setEmojiColor(q4bVar.getTextColor());
            }
            yg0Var.g(user, le0Var);
        }
        chat = null;
        yg0Var.setRoundRadius(cn.M((chat == null && chat.forum) ? 14.0f : 24.0f));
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
                requirementToContact = cq7.w1(this.x).T2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.S == z && this.T == im3.j(requirementToContact)) {
            return;
        }
        this.S = z;
        this.T = im3.j(requirementToContact);
        this.R.g(this.S, true);
        invalidate();
    }

    public dl2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public q4b getStatusTextView() {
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
        z6c z6cVar = this.Q;
        if (e <= 0.0f && this.w == 2 && (this.L || this.M > 0.0f)) {
            int u0 = d7c.u0(d7c.Q6, z6cVar);
            Paint paint = this.N;
            paint.setColor(u0);
            yg0 yg0Var = this.a;
            canvas.drawCircle((yg0Var.getMeasuredWidth() / 2) + yg0Var.getLeft(), (yg0Var.getMeasuredHeight() / 2) + yg0Var.getTop(), (cn.M(4.0f) * this.M) + cn.M(18.0f), paint);
        }
        if (this.I) {
            boolean z = uo6.a0;
            byte b = this.J;
            int M = cn.M(z ? 0.0f : b + 72);
            int measuredWidth = getMeasuredWidth() - cn.M(uo6.a0 ? b + 72 : 0.0f);
            if (!this.O) {
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), d7c.V0(z6cVar));
            } else {
                d7c.i0.setColor(d7c.u0(d7c.Pg, z6cVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), d7c.i0);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        dl2 dl2Var = this.d;
        if (dl2Var != null ? dl2Var.a.q : this.L) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        Object obj = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cn.M((!(obj instanceof String) || "premium".equalsIgnoreCase((String) obj) || "miniapps".equalsIgnoreCase((String) this.f)) ? 58.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setCheckBoxEnabled(boolean z) {
        dl2 dl2Var = this.d;
        if (dl2Var != null) {
            dl2Var.setEnabled(z);
        }
    }

    public void setDrawDivider(boolean z) {
        this.I = z;
        invalidate();
    }

    public void setForbiddenCheck(boolean z) {
        this.d.setForbidden(z);
    }

    @Override // w6c
    public final void updateColors() {
        int textColor;
        q4b q4bVar = this.c;
        if (q4bVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = q4bVar.getTextColor()) != this.c0) {
                    this.c0 = textColor;
                    q4bVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                rk4.g(e, true);
                return;
            }
        }
        yg0 yg0Var = this.a;
        if (yg0Var != null) {
            yg0Var.invalidate();
        }
        try {
            if (!this.s || yg0Var == null) {
                return;
            }
            Drawable s = yg0Var.getImageReceiver().s();
            if (s instanceof le0) {
                ((le0) s).h(d7c.v0(null, d7c.N7, false), d7c.v0(null, d7c.U7, false));
                yg0Var.invalidate();
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public ip5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
