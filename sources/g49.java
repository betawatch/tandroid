// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class g49 extends rg0 implements nv7, vxb {
    public final RectF A0;
    public final yi2 B0;
    public boolean C0;
    public xmc D0;
    public TLRPC.Chat E;
    public qmc E0;
    public TLRPC.EncryptedChat F;
    public boolean F0;
    public yx2 G;
    public TextPaint G0;
    public long H;
    public TextPaint H0;
    public String I;
    public boolean I0;
    public int J;
    public final e61 J0;
    public TLRPC.FileLocation K;
    public final Paint K0;
    public boolean L;
    public final RectF L0;
    public boolean M;
    public tub M0;
    public final int N;
    public boolean N0;
    public int O;
    public boolean O0;
    public int P;
    public ut8 P0;
    public StaticLayout Q;
    public Drawable Q0;
    public boolean R;
    public int R0;
    public int S;
    public int T;
    public int U;
    public nc1 V;
    public StaticLayout W;
    public int a0;
    public int b0;
    public int c0;
    public boolean d0;
    public boolean e;
    public int e0;
    public ug8 f;
    public final int f0;
    public int g0;
    public CharSequence h;
    public int h0;
    public StaticLayout i0;
    public boolean[] j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final ImageReceiver n;
    public final gn n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public final ad0 r;
    public int r0;
    public CharSequence s;
    public StaticLayout s0;
    public final om t0;
    public final om u0;
    public final ogb v0;
    public final yxb w;
    public final RectF w0;
    public TLRPC.TL_sponsoredPeer x;
    public tub x0;
    public TLRPC.User y;
    public Paint y0;
    public final e61 z0;

    public g49(Context context, yxb yxbVar) {
        super(context);
        this.N = dlc.t0;
        this.f0 = bm.M(19.0f);
        this.n0 = new gn(this, 0L, 350L, f73.h);
        this.v0 = new ogb(null, false);
        this.w0 = new RectF();
        this.z0 = new e61(this);
        this.A0 = new RectF();
        this.I0 = true;
        this.J0 = new e61(this);
        this.K0 = new Paint(1);
        this.L0 = new RectF();
        this.R0 = ezb.b;
        this.w = yxbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.q0(bm.M(23.0f));
        this.r = new ad0((yxb) null);
        yi2 yi2Var = new yi2(21, yxbVar, context);
        this.B0 = yi2Var;
        yi2Var.b(-1, cyb.X5, cyb.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        addView(yi2Var);
        om omVar = new om(bm.M(20.0f), this);
        this.t0 = omVar;
        omVar.setCallback(this);
        om omVar2 = new om(bm.M(20.0f), this);
        this.u0 = omVar2;
        omVar2.setCallback(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(int i) {
        Drawable drawable;
        TLRPC.FileLocation fileLocation;
        int M;
        TLRPC.Dialog dialog;
        String i2;
        boolean z;
        TLRPC.User user;
        TLRPC.FileLocation fileLocation2;
        Drawable drawable2;
        TLRPC.User user2 = this.y;
        ImageReceiver imageReceiver = this.n;
        int i3 = this.N;
        ad0 ad0Var = this.r;
        TLRPC.FileLocation fileLocation3 = null;
        if (user2 != null) {
            ad0Var.q(user2);
            if (rlc.B(this.y)) {
                ad0Var.f(12);
                imageReceiver.d0(null, null, ad0Var, null, null, 0);
            } else if (this.L) {
                ad0Var.f(1);
                imageReceiver.d0(null, null, ad0Var, null, null, 0);
            } else {
                TLRPC.User user3 = this.y;
                TLRPC.UserProfilePhoto userProfilePhoto = user3.photo;
                if (userProfilePhoto != null) {
                    fileLocation3 = userProfilePhoto.photo_small;
                    Drawable drawable3 = userProfilePhoto.strippedBitmap;
                    if (drawable3 != null) {
                        drawable2 = drawable3;
                        fileLocation = fileLocation3;
                        imageReceiver.a0(st5.m(i3, 1, user3), "50_50", st5.m(dlc.t0, 2, this.y), "50_50", drawable2, this.y, 0);
                        fileLocation3 = fileLocation;
                    }
                }
                drawable2 = ad0Var;
                fileLocation = fileLocation3;
                imageReceiver.a0(st5.m(i3, 1, user3), "50_50", st5.m(dlc.t0, 2, this.y), "50_50", drawable2, this.y, 0);
                fileLocation3 = fileLocation;
            }
        } else {
            TLRPC.Chat chat = this.E;
            if (chat != null) {
                TLRPC.ChatPhoto chatPhoto = chat.photo;
                if (chatPhoto != null) {
                    fileLocation3 = chatPhoto.photo_small;
                    Drawable drawable4 = chatPhoto.strippedBitmap;
                    if (drawable4 != null) {
                        drawable = drawable4;
                        fileLocation = fileLocation3;
                        if (chat.monoforum) {
                            ad0Var.p(chat);
                            imageReceiver.a0(st5.m(i3, 1, this.E), "50_50", st5.m(dlc.t0, 2, this.E), "50_50", drawable, this.E, 0);
                        } else {
                            os4.o(i3, chat, ad0Var, imageReceiver);
                        }
                        fileLocation3 = fileLocation;
                    }
                }
                drawable = ad0Var;
                fileLocation = fileLocation3;
                if (chat.monoforum) {
                }
                fileLocation3 = fileLocation;
            } else {
                yx2 yx2Var = this.G;
                if (yx2Var != null) {
                    ad0Var.j(0L, yx2Var.i, yx2Var.j, null);
                    imageReceiver.d0(null, null, ad0Var, null, null, 0);
                } else {
                    ad0Var.j(0L, null, null, null);
                    imageReceiver.d0(null, null, ad0Var, null, null, 0);
                }
            }
        }
        if (bf2.Y(this.E)) {
            int M2 = bm.M(46.0f);
            Rect rect = au3.a;
            M = (M2 * 20) / 72;
        } else {
            TLRPC.Chat chat2 = this.E;
            if (chat2 == null || !chat2.monoforum) {
                M = bm.M(this.O0 ? 10.0f : (chat2 == null || !chat2.forum) ? 23.0f : 16.0f);
            } else {
                M = 0;
            }
        }
        imageReceiver.q0(M);
        if (i != 0) {
            int i4 = lj7.w5;
            boolean z2 = !(((i & 2) == 0 || this.y == null) && ((i & 8) == 0 || this.E == null)) && ((fileLocation2 = this.K) == null ? fileLocation3 != null : !(fileLocation3 != null && fileLocation2.volume_id == fileLocation3.volume_id && fileLocation2.local_id == fileLocation3.local_id));
            if (!z2 && (i & 4) != 0 && (user = this.y) != null) {
                TLRPC.UserStatus userStatus = user.status;
                if ((userStatus != null ? userStatus.expires : 0) != this.J) {
                    z2 = true;
                }
            }
            if (!z2 && (524288 & i) != 0) {
                TLRPC.User user4 = this.y;
                if (user4 == null) {
                    TLRPC.Chat chat3 = this.E;
                    if (chat3 != null) {
                        z = chat3.verified;
                    }
                } else {
                    z = user4.verified;
                }
                B(z, user4, this.E, true);
            }
            if ((!z2 && (i & 1) != 0 && this.y != null) || ((i & 16) != 0 && this.E != null)) {
                if (this.y != null) {
                    i2 = this.y.first_name + this.y.last_name;
                } else {
                    TLRPC.Chat chat4 = this.E;
                    i2 = chat4.monoforum ? os4.i(i3, chat4, false) : chat4.title;
                }
                if (!i2.equals(this.I)) {
                    z2 = true;
                }
            }
            if (!((z2 || !this.d0 || (i & 256) == 0 || (dialog = (TLRPC.Dialog) lj7.s1(i3).T.f(this.H)) == null || lj7.s1(i3).V0(dialog) == this.e0) ? z2 : true)) {
                return;
            }
        }
        TLRPC.User user5 = this.y;
        if (user5 != null) {
            TLRPC.UserStatus userStatus2 = user5.status;
            if (userStatus2 != null) {
                this.J = userStatus2.expires;
            } else {
                this.J = 0;
            }
            this.I = this.y.first_name + this.y.last_name;
        } else {
            TLRPC.Chat chat5 = this.E;
            if (chat5 != null) {
                this.I = chat5.monoforum ? os4.i(i3, chat5, false) : chat5.title;
            }
        }
        this.K = fileLocation3;
        if (getMeasuredWidth() == 0 && getMeasuredHeight() == 0) {
            requestLayout();
        } else {
            w();
        }
        postInvalidate();
    }

    public final void B(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        boolean z3 = hi6.a0;
        om omVar = this.u0;
        omVar.a = z3;
        int i = this.N;
        yxb yxbVar = this.w;
        if (user == null || this.F != null || this.L || !lj7.s1(i).r2(user.id)) {
            if (this.I0) {
                if (z) {
                    omVar.g(new lp2(cyb.c1, cyb.g1, 0, 0), z2);
                    omVar.k(null);
                } else if (user != null && !this.L && si3.f(user.emoji_status) != 0) {
                    omVar.j(si3.f(user.emoji_status), z2);
                    omVar.k(Integer.valueOf(cyb.u0(cyb.t9, yxbVar)));
                }
            }
            if (!this.I0 || chat == null || this.L || si3.f(chat.emoji_status) == 0) {
                if (this.I0 && user != null && !this.L) {
                    lj7.s1(i);
                    if (lj7.F2(user)) {
                        omVar.g(vt8.d().e, z2);
                        omVar.k(Integer.valueOf(cyb.u0(cyb.t9, yxbVar)));
                    }
                }
                omVar.g(null, z2);
                omVar.k(Integer.valueOf(cyb.u0(cyb.t9, yxbVar)));
            } else {
                omVar.j(si3.f(chat.emoji_status), z2);
                omVar.k(Integer.valueOf(cyb.u0(cyb.t9, yxbVar)));
            }
        } else {
            omVar.g(null, z2);
            omVar.k(Integer.valueOf(cyb.u0(cyb.t9, yxbVar)));
        }
        long c = user != null ? si3.c(user) : chat != null ? si3.c(chat) : 0L;
        om omVar2 = this.t0;
        if (c == 0 || this.L) {
            omVar2.g(null, z2);
        } else {
            omVar2.j(c, z2);
        }
        omVar2.k(Integer.valueOf(cyb.u0(cyb.t9, yxbVar)));
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.t9));
        hashSet.add(Integer.valueOf(cyb.s6));
        hashSet.add(Integer.valueOf(cyb.T8));
        hashSet.add(Integer.valueOf(cyb.R8));
        hashSet.add(Integer.valueOf(cyb.u6));
        hashSet.add(Integer.valueOf(cyb.j6));
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.n4) {
            invalidate();
            return;
        }
        if (i == rv7.l3) {
            TLRPC.User user = this.y;
            TL_account.RequirementToContact requirementToContact = null;
            requirementToContact = null;
            requirementToContact = null;
            requirementToContact = null;
            int i3 = this.N;
            if (user == null) {
                TLRPC.Chat chat = this.E;
                if (chat == null) {
                    yx2 yx2Var = this.G;
                    if (yx2Var == null) {
                        return;
                    }
                    if (this.m0 && yx2Var.m != null) {
                        requirementToContact = lj7.s1(i3).P2(this.G.m.id);
                    }
                } else if (chat.send_paid_messages_stars != 0) {
                    TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = new TL_account.requirementToContactPaidMessages();
                    requirementtocontactpaidmessages.stars_amount = chat.send_paid_messages_stars;
                    requirementToContact = requirementtocontactpaidmessages;
                }
            } else if (this.m0) {
                requirementToContact = lj7.s1(i3).P2(this.y.id);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.o0 == z && this.p0 == si3.j(requirementToContact)) {
                return;
            }
            this.o0 = z;
            this.p0 = si3.j(requirementToContact);
            invalidate();
        }
    }

    public TLRPC.Chat getChat() {
        return this.E;
    }

    public long getDialogId() {
        return this.H;
    }

    public TLRPC.User getUser() {
        return this.y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n.I();
        rv7.e().b(this, rv7.n4);
        if (this.m0) {
            rv7.e().b(this, rv7.l3);
        }
        this.u0.a();
        this.t0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.K();
        rv7.e().n(this, rv7.n4);
        if (this.m0) {
            rv7.e().n(this, rv7.l3);
        }
        this.u0.b();
        this.t0.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        ut8 ut8Var;
        int ceil;
        if (this.y == null && this.E == null && this.F == null && this.G == null) {
            return;
        }
        boolean z = this.M;
        yxb yxbVar = this.w;
        if (z) {
            Paint c = (!this.F0 || yxbVar == null) ? null : yxbVar.c("paintDivider");
            if (c == null) {
                c = cyb.h0;
            }
            Paint paint = c;
            if (hi6.a0) {
                canvas2 = canvas;
                canvas2.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - bm.M(bm.C), getMeasuredHeight() - 1, paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(bm.M(bm.C), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
            }
        } else {
            canvas2 = canvas;
        }
        if (this.R) {
            rg0.r(this.S, this.T, cyb.X0);
            cyb.X0.draw(canvas2);
        }
        StaticLayout staticLayout = this.Q;
        if (staticLayout != null) {
            boolean z2 = hi6.a0;
            om omVar = this.t0;
            if (z2) {
                ceil = (int) (staticLayout.getLineRight(0) + this.O + bm.M(6.0f));
            } else if (staticLayout.getLineLeft(0) == 0.0f) {
                ceil = (this.O - bm.M(3.0f)) - omVar.s;
            } else {
                f = 6.0f;
                ceil = (int) ((((this.O + this.U) - Math.ceil(this.Q.getLineWidth(0))) - bm.M(3.0f)) - omVar.s);
                rg0.s(omVar, ceil, ((this.Q.getHeight() - omVar.s) / 2.0f) + this.P);
                omVar.draw(canvas2);
                canvas2.save();
                canvas2.translate(this.O, this.P);
                this.Q.draw(canvas2);
                canvas2.restore();
                boolean z3 = hi6.a0;
                om omVar2 = this.u0;
                rg0.s(omVar2, !z3 ? this.Q.getLineLeft(0) == 0.0f ? (this.O - bm.M(3.0f)) - omVar2.s : (int) ((((this.O + this.U) - Math.ceil(this.Q.getLineWidth(0))) - bm.M(3.0f)) - omVar2.s) : (int) (this.Q.getLineRight(0) + this.O + bm.M(f)), ((this.Q.getHeight() - omVar2.s) / 2.0f) + this.P);
                omVar2.draw(canvas2);
                if (this.l0) {
                    v2a v2aVar = cyb.f1;
                    int M = hi6.a0 ? this.Q.getLineLeft(0) == 0.0f ? (this.O - bm.M(f)) - v2aVar.getIntrinsicWidth() : (int) ((((this.O + this.U) - Math.ceil(this.Q.getLineWidth(0))) - bm.M(f)) - v2aVar.getIntrinsicWidth()) : (int) (this.Q.getLineRight(0) + this.O + bm.M(f));
                    float f6 = this.P;
                    int height = this.Q.getHeight();
                    v2aVar.getClass();
                    rg0.s(v2aVar, M, ((height - bm.M(16.0f)) / 2.0f) + f6);
                    v2aVar.draw(canvas2);
                }
            }
            f = 6.0f;
            rg0.s(omVar, ceil, ((this.Q.getHeight() - omVar.s) / 2.0f) + this.P);
            omVar.draw(canvas2);
            canvas2.save();
            canvas2.translate(this.O, this.P);
            this.Q.draw(canvas2);
            canvas2.restore();
            boolean z32 = hi6.a0;
            om omVar22 = this.u0;
            rg0.s(omVar22, !z32 ? this.Q.getLineLeft(0) == 0.0f ? (this.O - bm.M(3.0f)) - omVar22.s : (int) ((((this.O + this.U) - Math.ceil(this.Q.getLineWidth(0))) - bm.M(3.0f)) - omVar22.s) : (int) (this.Q.getLineRight(0) + this.O + bm.M(f)), ((this.Q.getHeight() - omVar22.s) / 2.0f) + this.P);
            omVar22.draw(canvas2);
            if (this.l0) {
            }
        } else {
            f = 6.0f;
        }
        if (this.x == null || this.x0 == null || this.y0 == null) {
            f2 = 16.0f;
            f3 = 2.0f;
        } else {
            int u0 = cyb.u0(cyb.xi, yxbVar);
            this.y0.setColor(cyb.p1(0.1f, u0));
            int M2 = bm.M(12.66f) + ((int) this.x0.j());
            int M3 = bm.M(17.33f);
            float M4 = hi6.a0 ? bm.M(12.0f) : d37.x(12.0f, getWidth(), M2);
            int i = this.P;
            f2 = 16.0f;
            f3 = 2.0f;
            RectF rectF = this.w0;
            rectF.set(M4, i, r6 + M2, i + M3);
            rectF.inset(-bm.M(f), -bm.M(f));
            canvas2.save();
            float a = this.z0.a(0.1f);
            canvas2.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas2.translate(M4, this.P);
            RectF rectF2 = bm.P;
            float f7 = M3;
            rectF2.set(0.0f, 0.0f, M2, f7);
            float f8 = f7 / 2.0f;
            canvas2.drawRoundRect(rectF2, f8, f8, this.y0);
            this.x0.c(bm.M(6.33f), f8, 1.0f, u0, canvas);
            canvas2 = canvas;
            canvas2.restore();
        }
        if (this.s0 != null) {
            canvas2.save();
            canvas2.translate(this.r0 + this.b0, bm.M(this.N0 ? 35.0f : 33.0f) + this.c0);
            this.s0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout2 = this.i0;
        int i2 = this.f0;
        if (staticLayout2 != null) {
            int M5 = this.g0 - bm.M(5.5f);
            float M6 = bm.M(11.0f) + M5 + this.h0;
            float M7 = bm.M(23.0f) + i2;
            RectF rectF3 = this.A0;
            rectF3.set(M5, i2, M6, M7);
            float f9 = bm.p * 11.5f;
            f4 = 23.0f;
            f5 = 4.0f;
            canvas2.drawRoundRect(rectF3, f9, f9, lj7.s1(this.N).p2(this.H, 0L, null) ? cyb.v0 : cyb.t0);
            canvas2.save();
            canvas2.translate(this.g0, bm.M(4.0f) + i2);
            this.i0.draw(canvas2);
            canvas2.restore();
        } else {
            f4 = 23.0f;
            f5 = 4.0f;
        }
        if (this.W != null) {
            nc1 nc1Var = this.V;
            int v0 = cyb.v0(null, cyb.O8, false);
            int v02 = cyb.v0(null, cyb.Q8, false);
            nc1Var.g.setColor(v0);
            wv9 wv9Var = nc1Var.e;
            if (wv9Var != null) {
                cyb.F1(wv9Var, v02, true);
            }
            RectF rectF4 = bm.P;
            rectF4.set(this.a0, i2, this.W.getWidth() + r4, bm.M(f4) + i2);
            rectF4.inset(-bm.M(f2), -bm.M(f5));
            nc1 nc1Var2 = this.V;
            nc1Var2.i = false;
            nc1Var2.c = 0;
            nc1Var2.a(rectF4);
            nc1 nc1Var3 = this.V;
            nc1Var3.n = true;
            nc1Var3.c(canvas2, nc1Var3.g);
            wv9 wv9Var2 = nc1Var3.e;
            if (wv9Var2 != null) {
                wv9Var2.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate(this.a0, bm.M(f5) + i2);
            this.W.draw(canvas2);
            canvas2.restore();
        }
        boolean z4 = this.e;
        ImageReceiver imageReceiver = this.n;
        if (!z4) {
            TLRPC.Chat chat = this.E;
            ogb ogbVar = this.v0;
            if (chat == null || !chat.monoforum) {
                TLRPC.User user = this.y;
                if (user != null) {
                    rgb.h(user.id, canvas2, imageReceiver, ogbVar);
                } else if (chat != null) {
                    if (bf2.Y(chat)) {
                        Drawable drawable = cyb.P0;
                        RectF rectF5 = ogbVar.F;
                        RectF rectF6 = ogbVar.F;
                        au3.a(canvas2, drawable, rectF5.centerX(), rectF6.centerY(), rectF6.width());
                    }
                    rgb.h(-this.E.id, canvas2, imageReceiver, ogbVar);
                } else {
                    imageReceiver.k0(ogbVar.F);
                    imageReceiver.h(canvas2, null);
                }
            } else {
                ug8 ug8Var = this.f;
                if (ug8Var == null) {
                    ug8Var = new ug8();
                    this.f = ug8Var;
                }
                RectF rectF7 = ogbVar.F;
                RectF rectF8 = ogbVar.F;
                ug8Var.a((int) rectF7.centerX(), (int) rectF8.centerY(), (int) (rectF8.width() / f3));
                canvas2.save();
                canvas2.clipPath(this.f);
                imageReceiver.k0(rectF8);
                imageReceiver.h(canvas2, null);
                canvas2.restore();
            }
        }
        float d = this.n0.d(this.o0);
        if (d > 0.0f) {
            float s = imageReceiver.s() + bm.M(14.0f);
            float r = imageReceiver.r() + bm.M(f2);
            canvas2.save();
            cyb.q0.setColor(cyb.u0(cyb.X5, yxbVar));
            canvas2.drawCircle(r, s, bm.M(11.33f) * d, cyb.q0);
            ut8 ut8Var2 = this.P0;
            if (ut8Var2 == null) {
                ut8Var = new ut8(cyb.uk, cyb.vk, -1, -1, this.w);
                this.P0 = ut8Var;
            } else {
                ut8Var = ut8Var2;
            }
            ut8Var.d((int) (r - bm.M(10.0f)), 0.0f, (int) (s - bm.M(10.0f)), (int) (bm.M(10.0f) + r), 0.0f, (int) (bm.M(10.0f) + s));
            canvas2.drawCircle(r, s, bm.M(10.0f) * d, this.P0.f);
            if (this.Q0 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.Q0 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.Q0.setBounds((int) (r - (((r6.getIntrinsicWidth() / f3) * 0.875f) * d)), (int) (s - (((this.Q0.getIntrinsicHeight() / f3) * 0.875f) * d)), (int) (((this.Q0.getIntrinsicWidth() / f3) * 0.875f * d) + r), (int) (((this.Q0.getIntrinsicHeight() / f3) * 0.875f * d) + s));
            this.Q0.setAlpha((int) (d * 255.0f));
            this.Q0.draw(canvas2);
            canvas2.restore();
        }
        if (!this.q0 || this.M0 == null) {
            return;
        }
        float M8 = bm.M(28.0f) + this.M0.c;
        float M9 = hi6.a0 ? bm.M(15.0f) : (getWidth() - M8) - bm.M(15.0f);
        float M10 = bm.M(28.0f);
        int v03 = cyb.v0(null, cyb.xi, false);
        Paint paint2 = this.K0;
        paint2.setColor(v03);
        float height2 = (getHeight() + M10) / f3;
        RectF rectF9 = this.L0;
        rectF9.set(M9, (getHeight() - M10) / f3, M8 + M9, height2);
        canvas2.save();
        float a2 = this.J0.a(0.06f);
        canvas2.scale(a2, a2, rectF9.centerX(), rectF9.centerY());
        canvas2.drawRoundRect(rectF9, rectF9.height() / f3, rectF9.height() / f3, paint2);
        this.M0.c(M9 + bm.M(14.0f), getHeight() / f3, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        StaticLayout staticLayout = this.Q;
        if (staticLayout != null) {
            sb.append(staticLayout.getText());
        }
        if (this.k0) {
            sb.append(", ");
            sb.append(hi6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.s0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.s0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        yi2 yi2Var = this.B0;
        if (yi2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(yi2Var.a.q);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.y == null && this.E == null && this.F == null && this.G == null) {
            return;
        }
        yi2 yi2Var = this.B0;
        if (yi2Var != null) {
            int M = hi6.a0 ? (i3 - i) - bm.M(42.0f) : bm.M(42.0f);
            int M2 = bm.M(36.0f);
            yi2Var.layout(M, M2, yi2Var.getMeasuredWidth() + M, yi2Var.getMeasuredHeight() + M2);
        }
        if (z) {
            w();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        yi2 yi2Var = this.B0;
        if (yi2Var != null) {
            yi2Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.N0 ? bm.M(56.0f) : bm.M(60.0f) + (this.M ? 1 : 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        if (r6.i == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x009f, code lost:
    
        if (r6.i == false) goto L51;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nc1 nc1Var;
        if (this.q0 && this.D0 != null && this.y != null) {
            boolean contains = this.L0.contains(motionEvent.getX(), motionEvent.getY());
            int action = motionEvent.getAction();
            e61 e61Var = this.J0;
            if (action == 0 || motionEvent.getAction() == 2) {
                e61Var.c(contains);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (e61Var.i) {
                        this.D0.a(this.y);
                    }
                    e61Var.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    e61Var.c(false);
                    return true;
                }
            }
            if (!contains) {
            }
            return true;
        }
        if (this.x != null && this.E0 != null) {
            boolean contains2 = this.w0.contains(motionEvent.getX(), motionEvent.getY());
            int action2 = motionEvent.getAction();
            e61 e61Var2 = this.z0;
            if (action2 == 0 || motionEvent.getAction() == 2) {
                e61Var2.c(contains2);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (e61Var2.i) {
                        this.E0.a(this, this.x);
                    }
                    e61Var2.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    e61Var2.c(false);
                    return true;
                }
            }
            if (!contains2) {
            }
            return true;
        }
        if (((this.y == null && this.E == null) || !this.v0.a(this, motionEvent)) && ((nc1Var = this.V) == null || !nc1Var.b(motionEvent))) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setAd(TLRPC.TL_sponsoredPeer tL_sponsoredPeer) {
        this.x = tL_sponsoredPeer;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.I0 = z;
    }

    public void setOnSponsoredOptionsClick(qmc qmcVar) {
        this.E0 = qmcVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.q0 == z) {
            return;
        }
        tub tubVar = this.M0;
        if (tubVar == null) {
            tubVar = new tub(hi6.M0(2131752998, null), 14.0f, bm.o());
            this.M0 = tubVar;
        }
        if (z) {
            i = bm.M(30.0f) + ((int) tubVar.c);
        } else {
            i = 0;
        }
        if (hi6.a0) {
            i2 = i;
            i = 0;
        } else {
            i2 = 0;
        }
        setPadding(i2, 0, i, 0);
        this.q0 = z;
        this.J0.c(false);
    }

    public void setRectangularAvatar(boolean z) {
        this.O0 = z;
    }

    public void setSubLabel(CharSequence charSequence) {
        this.s = charSequence;
        A(0);
    }

    @Override // vxb
    public final void updateColors() {
        int i = this.R0;
        int i2 = ezb.b;
        if (i == i2) {
            if (this.Q == null || getMeasuredWidth() <= 0) {
                return;
            }
            w();
            return;
        }
        this.R0 = i2;
        try {
            A(0);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.u0 == drawable || this.t0 == drawable || super.verifyDrawable(drawable);
    }

    public final void w() {
        TLRPC.Chat M0;
        TextPaint textPaint;
        int measuredWidth;
        CharSequence charSequence;
        TLRPC.UserStatus userStatus;
        int i;
        int M;
        this.R = false;
        this.k0 = false;
        this.l0 = false;
        TLRPC.EncryptedChat encryptedChat = this.F;
        int i2 = this.N;
        if (encryptedChat != null) {
            this.R = true;
            this.H = si3.E(encryptedChat.id);
            if (hi6.a0) {
                this.S = (getMeasuredWidth() - bm.M(bm.C + 2)) - cyb.X0.getIntrinsicWidth();
                this.O = bm.M(11.0f);
            } else {
                this.S = bm.M(bm.C);
                this.O = cyb.X0.getIntrinsicWidth() + bm.M(r2 + 4);
            }
            this.T = bm.M(22.0f);
            B(false, null, null, false);
        } else {
            TLRPC.Chat chat = this.E;
            if (chat != null) {
                this.H = -chat.id;
                this.k0 = chat.verified;
                if (chat.monoforum && (M0 = lj7.s1(i2).M0(Long.valueOf(this.E.linked_monoforum_id))) != null) {
                    this.k0 = M0.verified;
                }
                if (hi6.a0) {
                    this.O = bm.M(11.0f);
                } else {
                    this.O = bm.M(bm.C);
                }
                B(this.k0, null, this.E, false);
            } else {
                TLRPC.User user = this.y;
                if (user != null) {
                    this.H = user.id;
                    if (hi6.a0) {
                        this.O = bm.M(11.0f);
                    } else {
                        this.O = bm.M(bm.C);
                    }
                    this.T = bm.M(21.0f);
                    TLRPC.User user2 = this.y;
                    boolean z = user2 != null && this.F == null && !this.L && lj7.s1(i2).r2(user2.id);
                    this.l0 = z;
                    this.k0 = !z && this.y.verified;
                    if (!z && !this.L) {
                        lj7.s1(i2);
                    }
                    B(this.k0, this.y, null, false);
                    if (this.l0) {
                        cyb.f1.a();
                    }
                } else if (this.G != null) {
                    this.H = 0L;
                    if (hi6.a0) {
                        this.O = bm.M(11.0f);
                    } else {
                        this.O = bm.M(bm.C);
                    }
                    if (this.V == null) {
                        nc1 nc1Var = new nc1(this);
                        this.V = nc1Var;
                        nc1Var.h = new gl8(this, (byte) 29);
                    }
                }
            }
        }
        if (hi6.a0) {
            this.r0 = bm.M(11.0f);
        } else {
            this.r0 = bm.M(bm.C);
        }
        if (this.x != null) {
            if (this.x0 == null) {
                SpannableStringBuilder append = new SpannableStringBuilder(hi6.M0(2131745475, null)).append((CharSequence) " i");
                ip2 ip2Var = new ip2(R.drawable.ic_ab_other, 0);
                ip2Var.I = 0.55f;
                ip2Var.J = 0.55f;
                ip2Var.H = 0.7f;
                ip2Var.r = -bm.M(2.0f);
                ip2Var.s = 0.0f;
                append.setSpan(ip2Var, append.length() - 1, append.length(), 33);
                this.x0 = new tub(append, 12.0f, null);
            }
            if (this.y0 == null) {
                this.y0 = new Paint(1);
            }
        }
        CharSequence charSequence2 = this.h;
        CharSequence charSequence3 = charSequence2;
        if (charSequence2 == null) {
            charSequence3 = null;
        }
        TLRPC.Chat chat2 = this.E;
        yxb yxbVar = this.w;
        CharSequence charSequence4 = charSequence3;
        if (chat2 != null) {
            charSequence4 = charSequence3;
            if (chat2.monoforum) {
                TLRPC.Chat M02 = lj7.s1(i2).M0(Long.valueOf(this.E.linked_monoforum_id));
                charSequence4 = charSequence3;
                if (M02 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.V(M02.title));
                    spannableStringBuilder.append((CharSequence) " ");
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) hi6.M0(2131748058, null));
                    spannableStringBuilder.setSpan(new lj4(hi6.M0(2131748058, null), cyb.s6, yxbVar), length, spannableStringBuilder.length(), 33);
                    charSequence4 = spannableStringBuilder;
                } else if (charSequence3 == null) {
                    charSequence4 = bm.F2(bm.D2(this.E.title));
                }
            } else if (charSequence3 == null) {
                charSequence4 = bm.F2(bm.D2(chat2.title));
            }
        } else if (charSequence3 == null) {
            TLRPC.User user3 = this.y;
            charSequence4 = charSequence3;
            if (user3 != null) {
                charSequence4 = bm.F2(bm.D2(rlc.r(user3)));
            }
        }
        CharSequence M2 = bm.M2(charSequence4);
        if (TextUtils.isEmpty(M2)) {
            TLRPC.User user4 = this.y;
            M2 = (user4 == null || TextUtils.isEmpty(user4.phone)) ? hi6.M0(2131749049, null) : j4c.k(new StringBuilder("+"), this.y.phone, vf8.g());
        }
        if (this.F0) {
            if (this.G0 == null) {
                TextPaint textPaint2 = new TextPaint(1);
                this.G0 = textPaint2;
                textPaint2.setTypeface(bm.o());
            }
            this.G0.setTextSize(bm.M(this.N0 ? 15.0f : 16.0f));
            TLRPC.EncryptedChat encryptedChat2 = this.F;
            TextPaint textPaint3 = this.G0;
            if (encryptedChat2 != null) {
                textPaint3.setColor(cyb.u0(cyb.T8, yxbVar));
            } else {
                textPaint3.setColor(cyb.u0(cyb.R8, yxbVar));
            }
            textPaint = this.G0;
        } else {
            textPaint = this.F != null ? cyb.B0 : cyb.A0;
        }
        TextPaint textPaint4 = textPaint;
        if (hi6.a0) {
            measuredWidth = (getMeasuredWidth() - this.O) - bm.M(bm.C);
            this.U = measuredWidth;
        } else {
            measuredWidth = (getMeasuredWidth() - this.O) - bm.M(14.0f);
            this.U = measuredWidth;
        }
        int i3 = measuredWidth;
        if (this.R) {
            i3 -= cyb.X0.getIntrinsicWidth() + bm.M(6.0f);
            this.U = i3;
        }
        if (this.x != null) {
            int M3 = bm.M(20.66f) + ((int) this.x0.c);
            i3 = this.U - M3;
            this.U = i3;
            if (hi6.a0) {
                this.O += M3;
            }
        }
        if (this.G != null) {
            int measureText = (int) (cyb.I0.measureText(hi6.M0(2131748895, null)) + 1.0f);
            this.W = new StaticLayout(hi6.M0(2131748895, null), cyb.I0, measureText, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            if (hi6.a0) {
                this.a0 = bm.M(16.0f) + bm.M(19.0f);
                this.O += measureText;
                this.r0 += measureText;
            } else {
                this.a0 = ((getMeasuredWidth() - measureText) - bm.M(19.0f)) - bm.M(16.0f);
            }
            i3 = ct8.C(32.0f, measureText, this.U);
            this.U = i3;
        }
        this.U = i3 - (getPaddingRight() + getPaddingLeft());
        int paddingRight = measuredWidth - (getPaddingRight() + getPaddingLeft());
        if (this.d0) {
            int V0 = lj7.s1(i2).V0((TLRPC.Dialog) lj7.s1(i2).T.f(this.H));
            if (V0 != 0) {
                this.e0 = V0;
                Locale locale = Locale.US;
                String valueOf = String.valueOf(V0);
                this.h0 = Math.max(bm.M(12.0f), (int) Math.ceil(cyb.I0.measureText(valueOf)));
                this.i0 = new StaticLayout(valueOf, cyb.I0, this.h0, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                int M4 = bm.M(18.0f) + this.h0;
                this.U -= M4;
                paddingRight -= M4;
                if (hi6.a0) {
                    this.g0 = bm.M(19.0f);
                    this.O += M4;
                    this.r0 += M4;
                } else {
                    this.g0 = (getMeasuredWidth() - this.h0) - bm.M(19.0f);
                }
            } else {
                this.e0 = 0;
                this.i0 = null;
            }
        } else {
            this.e0 = 0;
            this.i0 = null;
        }
        int i4 = paddingRight;
        om omVar = this.t0;
        boolean d = omVar.d();
        int i5 = omVar.s;
        if (!d) {
            if (hi6.a0) {
                this.U -= i5;
            } else {
                this.O += i5;
            }
        }
        om omVar2 = this.u0;
        if (!omVar2.d() && !hi6.a0) {
            this.U -= omVar2.s;
        }
        if (this.l0) {
            int intrinsicWidth = cyb.f1.getIntrinsicWidth() + bm.M(6.0f);
            this.U -= intrinsicWidth;
            if (hi6.a0) {
                this.O += intrinsicWidth;
            }
        }
        int i6 = this.U;
        if (i6 < 0) {
            this.U = 0;
            i6 = 0;
        }
        float M5 = i6 - bm.M(12.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        CharSequence ellipsize = TextUtils.ellipsize(M2, textPaint4, M5, truncateAt);
        if (ellipsize != null) {
            ellipsize = qy3.m(ellipsize, textPaint4.getFontMetricsInt(), false, null, 0);
        }
        CharSequence charSequence5 = ellipsize;
        int i7 = this.U;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.Q = new StaticLayout(charSequence5, textPaint4, i7, alignment, 1.0f, 0.0f, false);
        TextPaint textPaint5 = cyb.N0;
        TLRPC.Chat chat3 = this.E;
        if (chat3 == null || this.s != null) {
            charSequence = this.s;
            if (charSequence == null) {
                TLRPC.User user5 = this.y;
                if (user5 == null) {
                    charSequence = null;
                } else if (lj7.K2(user5)) {
                    charSequence = hi6.M0(2131743881, null);
                } else {
                    TLRPC.User user6 = this.y;
                    if (user6.bot) {
                        int i8 = user6.bot_active_users;
                        charSequence = i8 != 0 ? hi6.H(' ', "BotUsersShort", i8) : hi6.M0(2131753143, null);
                    } else {
                        long j = user6.id;
                        if (j == 489000) {
                            charSequence = hi6.M0(2131743174, null);
                        } else if (rlc.C(j)) {
                            charSequence = hi6.M0(2131745195, null);
                        } else {
                            boolean[] zArr = this.j0;
                            if (zArr == null) {
                                zArr = new boolean[1];
                                this.j0 = zArr;
                            }
                            zArr[0] = false;
                            charSequence = hi6.d0(i2, this.y, zArr, null);
                            if (this.j0[0]) {
                                textPaint5 = cyb.M0;
                            }
                            TLRPC.User user7 = this.y;
                            if (user7 != null && (user7.id == dlc.h(i2).e() || ((userStatus = this.y.status) != null && userStatus.expires > ConnectionsManager.getInstance(i2).getCurrentTime()))) {
                                textPaint5 = cyb.M0;
                                charSequence = hi6.M0(2131747468, null);
                            }
                        }
                    }
                }
            }
            if (this.L || rlc.B(this.y)) {
                this.P = bm.M(20.0f);
                charSequence = null;
            }
        } else {
            if (bf2.Y(chat3)) {
                charSequence = hi6.M0(2131751949, null).toLowerCase();
            } else {
                boolean V = bf2.V(this.E);
                TLRPC.Chat chat4 = this.E;
                if (V) {
                    int i9 = chat4.participants_count;
                    charSequence = i9 != 0 ? hi6.H(',', "Subscribers", i9) : !bf2.t0(chat4) ? hi6.M0(2131752293, null).toLowerCase() : hi6.M0(2131752282, null).toLowerCase();
                } else {
                    int i10 = chat4.participants_count;
                    charSequence = i10 != 0 ? hi6.H(',', "Members", i10) : chat4.has_geo ? hi6.M0(2131748360, null) : bf2.p0(chat4) ? hi6.M0(2131748059, null) : !bf2.t0(this.E) ? hi6.M0(2131748359, null).toLowerCase() : hi6.M0(2131748356, null).toLowerCase();
                }
            }
            this.P = bm.M(19.0f);
        }
        if (this.F0) {
            TextPaint textPaint6 = this.H0;
            if (textPaint6 == null) {
                textPaint6 = new TextPaint(1);
                this.H0 = textPaint6;
            }
            textPaint6.setTextSize(bm.M(this.N0 ? 13.0f : 15.0f));
            if (textPaint5 == cyb.N0) {
                this.H0.setColor(cyb.u0(cyb.u6, yxbVar));
            } else if (textPaint5 == cyb.M0) {
                this.H0.setColor(cyb.u0(cyb.j6, yxbVar));
            }
            textPaint5 = this.H0;
        }
        if (TextUtils.isEmpty(charSequence)) {
            i = i4;
            this.P = bm.M(20.0f);
            this.s0 = null;
        } else {
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, textPaint5, i4 - bm.M(12.0f), truncateAt), textPaint5, i4, alignment, 1.0f, 0.0f, false);
            i = i4;
            this.s0 = staticLayout;
            this.P = bm.M(9.0f);
            this.T -= bm.M(10.0f);
        }
        if (hi6.a0) {
            M = (getMeasuredWidth() - bm.M(57.0f)) - getPaddingRight();
        } else {
            M = bm.M(this.N0 ? 14.0f : this.O0 ? 15.0f : 11.0f) + getPaddingLeft();
        }
        this.v0.F.set(M, bm.M(this.N0 ? 6.0f : 7.0f), bm.M(this.N0 ? 44.0f : this.O0 ? 42.0f : 46.0f) + M, bm.M(this.N0 ? 44.0f : 46.0f) + bm.M(this.N0 ? 6.0f : 7.0f));
        boolean z2 = hi6.a0;
        StaticLayout staticLayout2 = this.Q;
        if (z2) {
            if (staticLayout2.getLineCount() > 0 && this.Q.getLineLeft(0) == 0.0f) {
                double ceil = Math.ceil(this.Q.getLineWidth(0));
                double d2 = this.U;
                if (ceil < d2) {
                    this.O = (int) ((d2 - ceil) + this.O);
                }
            }
            StaticLayout staticLayout3 = this.s0;
            if (staticLayout3 != null && staticLayout3.getLineCount() > 0 && this.s0.getLineLeft(0) == 0.0f) {
                double ceil2 = Math.ceil(this.s0.getLineWidth(0));
                double d3 = i;
                if (ceil2 < d3) {
                    this.r0 = (int) ((d3 - ceil2) + this.r0);
                }
            }
        } else {
            if (staticLayout2.getLineCount() > 0 && this.Q.getLineRight(0) == this.U) {
                double ceil3 = Math.ceil(this.Q.getLineWidth(0));
                double d4 = this.U;
                if (ceil3 < d4) {
                    this.O = (int) (this.O - (d4 - ceil3));
                }
            }
            StaticLayout staticLayout4 = this.s0;
            if (staticLayout4 != null && staticLayout4.getLineCount() > 0 && this.s0.getLineRight(0) == i) {
                double ceil4 = Math.ceil(this.s0.getLineWidth(0));
                double d5 = i;
                if (ceil4 < d5) {
                    this.r0 = (int) (this.r0 - (d5 - ceil4));
                }
            }
        }
        this.O = getPaddingLeft() + this.O;
        this.r0 = getPaddingLeft() + this.r0;
        this.S = getPaddingLeft() + this.S;
        if (this.N0) {
            this.O = bm.M(1.0f) + this.O;
            this.P = bm.M(1.0f) + this.P;
        }
    }

    public final void y(boolean z, boolean z2) {
        yi2 yi2Var = this.B0;
        if (yi2Var == null) {
            return;
        }
        yi2Var.a(z, z2);
    }

    public final void z(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.h = charSequence;
        boolean z3 = obj instanceof TLRPC.User;
        int i = this.N;
        TL_account.RequirementToContact requirementToContact = null;
        TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
        requirementToContact = null;
        if (z3) {
            this.y = (TLRPC.User) obj;
            this.E = null;
            this.G = null;
            TL_account.RequirementToContact P2 = this.m0 ? lj7.s1(i).P2(this.y.id) : null;
            this.o0 = P2 instanceof TL_account.requirementToContactPremium;
            this.p0 = si3.j(P2);
            setOpenBotButton(this.C0 && this.y.bot_has_main_app);
        } else if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            this.E = chat;
            this.y = null;
            this.G = null;
            if (chat.send_paid_messages_stars != 0) {
                requirementtocontactpaidmessages = new TL_account.requirementToContactPaidMessages();
                requirementtocontactpaidmessages.stars_amount = chat.send_paid_messages_stars;
            }
            this.o0 = false;
            this.p0 = si3.j(requirementtocontactpaidmessages);
            setOpenBotButton(false);
        } else if (obj instanceof yx2) {
            yx2 yx2Var = (yx2) obj;
            this.G = yx2Var;
            this.E = null;
            this.y = null;
            if (this.m0 && yx2Var.m != null) {
                requirementToContact = lj7.s1(i).P2(this.G.m.id);
            }
            this.o0 = requirementToContact instanceof TL_account.requirementToContactPremium;
            this.p0 = si3.j(requirementToContact);
            setOpenBotButton(false);
        } else {
            setOpenBotButton(false);
        }
        this.F = encryptedChat;
        this.s = charSequence2;
        this.d0 = z;
        this.L = z2;
        A(0);
    }
}
