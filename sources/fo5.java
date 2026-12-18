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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fo5 extends FrameLayout implements c6c {
    public int H;
    public boolean I;
    public final byte J;
    public ValueAnimator K;
    public boolean L;
    public float M;
    public final Paint N;
    public final boolean O;
    public final boolean P;
    public final f6c Q;
    public final hn R;
    public boolean S;
    public long T;
    public TL_account.requirementToContactPremium U;
    public boolean V;
    public p09 W;
    public final xf0 a;
    public Drawable a0;
    public final zg0 b;
    public Paint b0;
    public final t3b c;
    public int c0;
    public final ck2 d;
    public final ld0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    /* JADX WARN: Multi-variable type inference failed */
    public fo5(int i, int i2, f6c f6cVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = ztc.w0;
        this.R = new hn(this, 0L, 350L, i83.h);
        this.Q = f6cVar;
        this.w = i;
        this.O = z2;
        this.I = false;
        this.J = i2;
        this.P = z;
        this.e = new ld0((f6c) null);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(24.0f));
        boolean z3 = on6.a0;
        addView(xf0Var, zdf.d(46, 46.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i2 + 13, 6.0f, z3 ? i2 + 13 : 0.0f, 0.0f));
        zg0 zg0Var = new zg0(context, (byte) 2);
        this.b = zg0Var;
        v18.i(zg0Var);
        m7c.W(zg0Var, z2 ? j6c.Wg : j6c.A6, f6cVar);
        zg0Var.setTypeface(cm.o());
        zg0Var.setTextSize(16);
        zg0Var.setGravity((on6.a0 ? 5 : 3) | 48);
        boolean z4 = on6.a0;
        addView(zg0Var, zdf.d(-1, 20.0f, (z4 ? 5 : 3) | 48, (z4 ? 28 : 72) + i2, 10.0f, (z4 ? 72 : 28) + i2, 0.0f));
        t3b t3bVar = new t3b(context);
        this.c = t3bVar;
        t3bVar.setTextSize(14);
        t3bVar.setGravity((on6.a0 ? 5 : 3) | 48);
        boolean z5 = on6.a0;
        addView(t3bVar, zdf.d(-1, 20.0f, (z5 ? 5 : 3) | 48, (z5 ? 28 : 72) + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            ck2 ck2Var = new ck2(21, f6cVar, context);
            this.d = ck2Var;
            ck2Var.b(-1, j6c.X5, j6c.e7);
            ck2Var.setDrawUnchecked(false);
            ck2Var.setDrawBackgroundAsArc(3);
            boolean z6 = on6.a0;
            addView(ck2Var, zdf.d(24, 24.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : i2 + 40, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.N = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cm.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static ld0 a(boolean z) {
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.f(8);
        ld0Var.p = z ? 0.8f : 1.1f;
        ld0Var.h(j6c.v0(null, j6c.N7, false), j6c.v0(null, j6c.U7, false));
        return ld0Var;
    }

    public static pq2 b(Context context, boolean z) {
        pq2 pq2Var = new pq2(new or5(new p09(j6c.vk, j6c.uk, -1, -1, null), (byte) 5), context.getResources().getDrawable(R.drawable.msg_settings_premium), 0, 0);
        if (z) {
            int M = cm.M(18.0f);
            int M2 = cm.M(18.0f);
            pq2Var.e = M;
            pq2Var.f = M2;
        }
        return pq2Var;
    }

    public final void c(boolean z, boolean z2) {
        ck2 ck2Var = this.d;
        if (ck2Var != null) {
            ck2Var.a(z, z2);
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
            ofFloat.addUpdateListener(new kg4((Object) this, (byte) 20));
            this.K.addListener(new g15((Object) this, (byte) 10));
            this.K.setDuration(180L);
            this.K.setInterpolator(i83.g);
            this.K.start();
        } else {
            float f = this.L ? 0.82f : 1.0f;
            xf0 xf0Var = this.a;
            xf0Var.setScaleX(f);
            xf0Var.setScaleY(this.L ? 0.82f : 1.0f);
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
        p09 p09Var;
        super.dispatchDraw(canvas);
        float d = this.R.d(this.S);
        if (d > 0.0f) {
            xf0 xf0Var = this.a;
            float height = (xf0Var.getHeight() / 2.0f) + xf0Var.getY() + cm.M(18.0f);
            float width = (xf0Var.getWidth() / 2.0f) + xf0Var.getX() + cm.M(18.0f);
            canvas.save();
            Paint paint2 = j6c.q0;
            int i = j6c.X5;
            f6c f6cVar = this.Q;
            paint2.setColor(j6c.u0(i, f6cVar));
            canvas.drawCircle(width, height, cm.M(11.33f) * d, j6c.q0);
            if (this.U == null) {
                p09 p09Var2 = this.W;
                if (p09Var2 == null) {
                    p09 p09Var3 = new p09(j6c.uk, j6c.vk, -1, -1, this.Q);
                    this.W = p09Var3;
                    p09Var = p09Var3;
                } else {
                    p09Var = p09Var2;
                }
                p09Var.d((int) (width - cm.M(10.0f)), 0.0f, (int) (height - cm.M(10.0f)), (int) (cm.M(10.0f) + width), 0.0f, (int) (cm.M(10.0f) + height));
                paint = this.W.f;
            } else {
                Paint paint3 = this.b0;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.b0 = paint3;
                }
                paint3.setColor(j6c.u0(j6c.W7, f6cVar));
                paint = this.b0;
            }
            canvas.drawCircle(width, height, cm.M(10.0f) * d, paint);
            if (this.a0 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.a0 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.a0.setBounds((int) (width - (((r2.getIntrinsicWidth() / 2.0f) * 0.875f) * d)), (int) (height - (((this.a0.getIntrinsicHeight() / 2.0f) * 0.875f) * d)), (int) (((this.a0.getIntrinsicWidth() / 2.0f) * 0.875f * d) + width), (int) (((this.a0.getIntrinsicHeight() / 2.0f) * 0.875f * d) + height));
            this.a0.setAlpha((int) (d * 255.0f));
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
        f6c f6cVar = this.Q;
        ck2 ck2Var = this.d;
        boolean z2 = this.O;
        xf0 xf0Var = this.a;
        zg0 zg0Var = this.b;
        ld0 ld0Var = this.e;
        t3b t3bVar = this.c;
        if (z) {
            ((FrameLayout.LayoutParams) zg0Var.getLayoutParams()).topMargin = cm.M(15.0f);
            ViewGroup.LayoutParams layoutParams = xf0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = xf0Var.getLayoutParams();
            int M = cm.M(38.0f);
            layoutParams2.height = M;
            layoutParams.width = M;
            if (ck2Var != null) {
                ((FrameLayout.LayoutParams) ck2Var.getLayoutParams()).topMargin = cm.M(25.0f);
                if (on6.a0) {
                    ((FrameLayout.LayoutParams) ck2Var.getLayoutParams()).rightMargin = cm.M(31.0f);
                } else {
                    ((FrameLayout.LayoutParams) ck2Var.getLayoutParams()).leftMargin = cm.M(32.0f);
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
                    ld0Var.f(11);
                    break;
                case 1:
                    ld0Var.f(6);
                    break;
                case 2:
                    ld0Var.f(5);
                    break;
                case 3:
                    ld0Var.f(4);
                    break;
                case 4:
                    ld0Var.f(24);
                    break;
                case 5:
                    ld0Var.f(8);
                    break;
                case 6:
                    ld0Var.f(10);
                    break;
                case 7:
                    ld0Var.f(9);
                    break;
                case '\b':
                    ld0Var.f(23);
                    break;
                case '\t':
                    ld0Var.f(7);
                    break;
            }
            this.y = null;
            zg0Var.l(this.h, true);
            t3bVar.l(null, false);
            xf0Var.p(null, "50_50", ld0Var);
        } else {
            CharSequence charSequence2 = this.n;
            if (charSequence2 == null || !TextUtils.isEmpty(charSequence2)) {
                ((FrameLayout.LayoutParams) zg0Var.getLayoutParams()).topMargin = cm.M(10.0f);
            } else {
                ((FrameLayout.LayoutParams) zg0Var.getLayoutParams()).topMargin = cm.M(19.0f);
            }
            ViewGroup.LayoutParams layoutParams3 = xf0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams4 = xf0Var.getLayoutParams();
            int M2 = cm.M(46.0f);
            layoutParams4.height = M2;
            layoutParams3.width = M2;
            if (ck2Var != null) {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) ck2Var.getLayoutParams();
                int M3 = cm.M(29.0f);
                byte b = this.J;
                layoutParams5.topMargin = M3 + b;
                if (on6.a0) {
                    ((FrameLayout.LayoutParams) ck2Var.getLayoutParams()).rightMargin = cm.M(40.0f) + b;
                } else {
                    ((FrameLayout.LayoutParams) ck2Var.getLayoutParams()).leftMargin = cm.M(40.0f) + b;
                }
            }
            Object obj2 = this.f;
            if (!(obj2 instanceof TLRPC.User)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
                TLRPC.ChatPhoto chatPhoto = chat2.photo;
                TLRPC.FileLocation fileLocation = chatPhoto != null ? chatPhoto.photo_small : null;
                if (i != 0) {
                    int i2 = ep7.z5;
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
                ld0Var.p(chat2);
                CharSequence charSequence3 = this.h;
                if (charSequence3 != null) {
                    this.y = null;
                    zg0Var.l(charSequence3, true);
                } else {
                    if (str == null) {
                        str = chat2.title;
                    }
                    this.y = str;
                    zg0Var.l(str, false);
                }
                if (this.n == null) {
                    int i3 = j6c.s6;
                    t3bVar.setTag(Integer.valueOf(i3));
                    if (z2) {
                        i3 = j6c.Xg;
                    }
                    m7c.W(t3bVar, i3, null);
                    t3bVar.setEmojiColor(t3bVar.getTextColor());
                    if (chat2.participants_count != 0) {
                        if (!dg2.T(chat2) || chat2.megagroup) {
                            t3bVar.l(on6.G(chat2.participants_count, "Members", new Object[0]), false);
                        } else {
                            t3bVar.l(on6.G(chat2.participants_count, "Subscribers", new Object[0]), false);
                        }
                    } else if (chat2.has_geo) {
                        t3bVar.l(on6.M0(2131748324, null), false);
                    } else if (dg2.t0(chat2)) {
                        if (!dg2.T(chat2) || chat2.megagroup) {
                            t3bVar.l(on6.M0(2131748320, null), false);
                        } else {
                            t3bVar.l(on6.M0(2131752282, null), false);
                        }
                    } else if (!dg2.T(chat2) || chat2.megagroup) {
                        t3bVar.l(on6.M0(2131748323, null), false);
                    } else {
                        t3bVar.l(on6.M0(2131752293, null), false);
                    }
                }
                xf0Var.g(chat2, ld0Var);
                chat = chat2;
                xf0Var.setRoundRadius(cm.M((chat == null && chat.forum) ? 14.0f : 24.0f));
                charSequence = this.n;
                if (charSequence != null) {
                    t3bVar.l(charSequence, true);
                    int i4 = j6c.s6;
                    t3bVar.setTag(Integer.valueOf(i4));
                    if (z2) {
                        i4 = j6c.Xg;
                    }
                    m7c.W(t3bVar, i4, f6cVar);
                    t3bVar.setEmojiColor(t3bVar.getTextColor());
                }
                g();
            }
            TLRPC.User user = (TLRPC.User) obj2;
            if (this.P && muc.D(user)) {
                zg0Var.l(on6.M0(2131745505, null), true);
                t3bVar.l(null, false);
                ld0Var.f(1);
                xf0Var.m(null, "50_50", ld0Var, user);
                ((FrameLayout.LayoutParams) zg0Var.getLayoutParams()).topMargin = cm.M(19.0f);
                return;
            }
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation2 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i5 = ep7.z5;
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
                    str3 = muc.r(user);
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
            ld0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            this.H = userStatus3 != null ? userStatus3.expires : 0;
            CharSequence charSequence4 = this.h;
            if (charSequence4 != null) {
                this.y = null;
                zg0Var.l(charSequence4, true);
            } else {
                if (str3 == null) {
                    str3 = muc.r(user);
                }
                this.y = str3;
                zg0Var.l(str3, false);
            }
            if (this.n == null) {
                if (user.bot) {
                    int i6 = j6c.s6;
                    t3bVar.setTag(Integer.valueOf(i6));
                    if (z2) {
                        i6 = j6c.Xg;
                    }
                    m7c.W(t3bVar, i6, f6cVar);
                    t3bVar.l(on6.M0(2131753143, null), false);
                } else {
                    long j = user.id;
                    int i7 = this.x;
                    if (j == ztc.h(i7).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i7).getCurrentTime()) || ep7.s1(i7).f0.containsKey(Long.valueOf(user.id)))) {
                        int i8 = j6c.h6;
                        t3bVar.setTag(Integer.valueOf(i8));
                        if (z2) {
                            i8 = j6c.Yg;
                        }
                        m7c.W(t3bVar, i8, f6cVar);
                        t3bVar.l(on6.M0(2131747432, null), false);
                    } else {
                        int i9 = j6c.s6;
                        t3bVar.setTag(Integer.valueOf(i9));
                        if (z2) {
                            i9 = j6c.Xg;
                        }
                        m7c.W(t3bVar, i9, f6cVar);
                        t3bVar.l(on6.d0(i7, user, null, null), false);
                    }
                }
                t3bVar.setEmojiColor(t3bVar.getTextColor());
            }
            xf0Var.g(user, ld0Var);
        }
        chat = null;
        xf0Var.setRoundRadius(cm.M((chat == null && chat.forum) ? 14.0f : 24.0f));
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
                requirementToContact = ep7.s1(this.x).P2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.S == z && this.T == gl3.j(requirementToContact)) {
            return;
        }
        this.S = z;
        this.T = gl3.j(requirementToContact);
        this.R.f(this.S, true);
        invalidate();
    }

    public ck2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public t3b getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float d = this.R.d(this.S);
        f6c f6cVar = this.Q;
        if (d <= 0.0f && this.w == 2 && (this.L || this.M > 0.0f)) {
            int u0 = j6c.u0(j6c.Q6, f6cVar);
            Paint paint = this.N;
            paint.setColor(u0);
            xf0 xf0Var = this.a;
            canvas.drawCircle((xf0Var.getMeasuredWidth() / 2) + xf0Var.getLeft(), (xf0Var.getMeasuredHeight() / 2) + xf0Var.getTop(), (cm.M(4.0f) * this.M) + cm.M(18.0f), paint);
        }
        if (this.I) {
            boolean z = on6.a0;
            byte b = this.J;
            int M = cm.M(z ? 0.0f : b + 72);
            int measuredWidth = getMeasuredWidth() - cm.M(on6.a0 ? b + 72 : 0.0f);
            if (!this.O) {
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), j6c.T0(f6cVar));
            } else {
                j6c.i0.setColor(j6c.u0(j6c.Pg, f6cVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), j6c.i0);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ck2 ck2Var = this.d;
        if (ck2Var != null ? ck2Var.a.q : this.L) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        Object obj = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cm.M((!(obj instanceof String) || "premium".equalsIgnoreCase((String) obj) || "miniapps".equalsIgnoreCase((String) this.f)) ? 58.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setCheckBoxEnabled(boolean z) {
        ck2 ck2Var = this.d;
        if (ck2Var != null) {
            ck2Var.setEnabled(z);
        }
    }

    public void setDrawDivider(boolean z) {
        this.I = z;
        invalidate();
    }

    public void setForbiddenCheck(boolean z) {
        this.d.setForbidden(z);
    }

    @Override // c6c
    public final void updateColors() {
        int textColor;
        t3b t3bVar = this.c;
        if (t3bVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = t3bVar.getTextColor()) != this.c0) {
                    this.c0 = textColor;
                    t3bVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        xf0 xf0Var = this.a;
        if (xf0Var != null) {
            xf0Var.invalidate();
        }
        try {
            if (!this.s || xf0Var == null) {
                return;
            }
            Drawable s = xf0Var.getImageReceiver().s();
            if (s instanceof ld0) {
                ((ld0) s).h(j6c.v0(null, j6c.N7, false), j6c.v0(null, j6c.U7, false));
                xf0Var.invalidate();
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public fo5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
