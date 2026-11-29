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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rx8 extends jg0 implements kp7, tqb {
    public final v51 A0;
    public final RectF B0;
    public final vh2 C0;
    public boolean D0;
    public TLRPC.User E;
    public rfc E0;
    public TLRPC.Chat F;
    public kfc F0;
    public TLRPC.EncryptedChat G;
    public boolean G0;
    public ow2 H;
    public TextPaint H0;
    public long I;
    public TextPaint I0;
    public String J;
    public boolean J0;
    public int K;
    public final v51 K0;
    public TLRPC.FileLocation L;
    public final Paint L0;
    public boolean M;
    public final RectF M0;
    public boolean N;
    public qnb N0;
    public final int O;
    public boolean O0;
    public int P;
    public boolean P0;
    public int Q;
    public mn8 Q0;
    public StaticLayout R;
    public Drawable R0;
    public boolean S;
    public int S0;
    public int T;
    public int U;
    public int V;
    public bc1 W;
    public StaticLayout a0;
    public int b0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f;
    public int f0;
    public final int g0;
    public na8 h;
    public int h0;
    public int i0;
    public StaticLayout j0;
    public boolean[] k0;
    public boolean l0;
    public boolean m0;
    public CharSequence n;
    public boolean n0;
    public final mn o0;
    public boolean p0;
    public long q0;
    public final ImageReceiver r;
    public boolean r0;
    public final rc0 s;
    public int s0;
    public StaticLayout t0;
    public final um u0;
    public final um v0;
    public CharSequence w;
    public final n9b w0;
    public final wqb x;
    public final RectF x0;
    public TLRPC.TL_sponsoredPeer y;
    public qnb y0;
    public Paint z0;

    public rx8(Context context, wqb wqbVar) {
        super(context);
        this.O = aec.t0;
        this.g0 = hm.L(19.0f);
        this.o0 = new mn(this, 0L, 350L, r53.h);
        this.w0 = new n9b(null, false);
        this.x0 = new RectF();
        this.A0 = new v51(this);
        this.B0 = new RectF();
        this.J0 = true;
        this.K0 = new v51(this);
        this.L0 = new Paint(1);
        this.M0 = new RectF();
        this.S0 = asb.b;
        this.x = wqbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        imageReceiver.q0(hm.L(23.0f));
        this.s = new rc0((wqb) null);
        vh2 vh2Var = new vh2(21, wqbVar, context);
        this.C0 = vh2Var;
        vh2Var.b(-1, brb.d6, brb.k7);
        vh2Var.setDrawUnchecked(false);
        vh2Var.setDrawBackgroundAsArc(3);
        addView(vh2Var);
        um umVar = new um(hm.L(20.0f), this);
        this.u0 = umVar;
        umVar.setCallback(this);
        um umVar2 = new um(hm.L(20.0f), this);
        this.v0 = umVar2;
        umVar2.setCallback(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i) {
        Drawable drawable;
        TLRPC.FileLocation fileLocation;
        int L;
        TLRPC.Dialog dialog;
        String j;
        boolean z;
        TLRPC.User user;
        TLRPC.FileLocation fileLocation2;
        Drawable drawable2;
        TLRPC.User user2 = this.E;
        ImageReceiver imageReceiver = this.r;
        int i2 = this.O;
        rc0 rc0Var = this.s;
        TLRPC.FileLocation fileLocation3 = null;
        if (user2 != null) {
            rc0Var.q(user2);
            if (nec.B(this.E)) {
                rc0Var.f(12);
                imageReceiver.d0(null, null, rc0Var, null, null, 0);
            } else if (this.M) {
                rc0Var.f(1);
                imageReceiver.d0(null, null, rc0Var, null, null, 0);
            } else {
                TLRPC.User user3 = this.E;
                TLRPC.UserProfilePhoto userProfilePhoto = user3.photo;
                if (userProfilePhoto != null) {
                    fileLocation3 = userProfilePhoto.photo_small;
                    Drawable drawable3 = userProfilePhoto.strippedBitmap;
                    if (drawable3 != null) {
                        drawable2 = drawable3;
                        fileLocation = fileLocation3;
                        imageReceiver.a0(ep5.m(i2, 1, user3), "50_50", ep5.m(aec.t0, 2, this.E), "50_50", drawable2, this.E, 0);
                        fileLocation3 = fileLocation;
                    }
                }
                drawable2 = rc0Var;
                fileLocation = fileLocation3;
                imageReceiver.a0(ep5.m(i2, 1, user3), "50_50", ep5.m(aec.t0, 2, this.E), "50_50", drawable2, this.E, 0);
                fileLocation3 = fileLocation;
            }
        } else {
            TLRPC.Chat chat = this.F;
            if (chat != null) {
                TLRPC.ChatPhoto chatPhoto = chat.photo;
                if (chatPhoto != null) {
                    fileLocation3 = chatPhoto.photo_small;
                    Drawable drawable4 = chatPhoto.strippedBitmap;
                    if (drawable4 != null) {
                        drawable = drawable4;
                        fileLocation = fileLocation3;
                        if (chat.monoforum) {
                            rc0Var.p(chat);
                            imageReceiver.a0(ep5.m(i2, 1, this.F), "50_50", ep5.m(aec.t0, 2, this.F), "50_50", drawable, this.F, 0);
                        } else {
                            up4.p(i2, chat, rc0Var, imageReceiver);
                        }
                        fileLocation3 = fileLocation;
                    }
                }
                drawable = rc0Var;
                fileLocation = fileLocation3;
                if (chat.monoforum) {
                }
                fileLocation3 = fileLocation;
            } else {
                ow2 ow2Var = this.H;
                if (ow2Var != null) {
                    rc0Var.j(0L, ow2Var.i, ow2Var.j, null);
                    imageReceiver.d0(null, null, rc0Var, null, null, 0);
                } else {
                    rc0Var.j(0L, null, null, null);
                    imageReceiver.d0(null, null, rc0Var, null, null, 0);
                }
            }
        }
        if (de2.Y(this.F)) {
            int L2 = hm.L(46.0f);
            Rect rect = is3.a;
            L = (L2 * 20) / 72;
        } else {
            TLRPC.Chat chat2 = this.F;
            if (chat2 == null || !chat2.monoforum) {
                L = hm.L(this.P0 ? 10.0f : (chat2 == null || !chat2.forum) ? 23.0f : 16.0f);
            } else {
                L = 0;
            }
        }
        imageReceiver.q0(L);
        if (i != 0) {
            int i3 = ye7.t5;
            boolean z2 = !(((i & 2) == 0 || this.E == null) && ((i & 8) == 0 || this.F == null)) && ((fileLocation2 = this.L) == null ? fileLocation3 != null : !(fileLocation3 != null && fileLocation2.volume_id == fileLocation3.volume_id && fileLocation2.local_id == fileLocation3.local_id));
            if (!z2 && (i & 4) != 0 && (user = this.E) != null) {
                TLRPC.UserStatus userStatus = user.status;
                if ((userStatus != null ? userStatus.expires : 0) != this.K) {
                    z2 = true;
                }
            }
            if (!z2 && (524288 & i) != 0) {
                TLRPC.User user4 = this.E;
                if (user4 == null) {
                    TLRPC.Chat chat3 = this.F;
                    if (chat3 != null) {
                        z = chat3.verified;
                    }
                } else {
                    z = user4.verified;
                }
                D(z, user4, this.F, true);
            }
            if ((!z2 && (i & 1) != 0 && this.E != null) || ((i & 16) != 0 && this.F != null)) {
                if (this.E != null) {
                    j = this.E.first_name + this.E.last_name;
                } else {
                    TLRPC.Chat chat4 = this.F;
                    j = chat4.monoforum ? up4.j(i2, chat4, false) : chat4.title;
                }
                if (!j.equals(this.J)) {
                    z2 = true;
                }
            }
            if (!((z2 || !this.e0 || (i & 256) == 0 || (dialog = (TLRPC.Dialog) ye7.t1(i2).R.f(this.I)) == null || ye7.t1(i2).W0(dialog) == this.f0) ? z2 : true)) {
                return;
            }
        }
        TLRPC.User user5 = this.E;
        if (user5 != null) {
            TLRPC.UserStatus userStatus2 = user5.status;
            if (userStatus2 != null) {
                this.K = userStatus2.expires;
            } else {
                this.K = 0;
            }
            this.J = this.E.first_name + this.E.last_name;
        } else {
            TLRPC.Chat chat5 = this.F;
            if (chat5 != null) {
                this.J = chat5.monoforum ? up4.j(i2, chat5, false) : chat5.title;
            }
        }
        this.L = fileLocation3;
        if (getMeasuredWidth() == 0 && getMeasuredHeight() == 0) {
            requestLayout();
        } else {
            x();
        }
        postInvalidate();
    }

    public final void D(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        boolean z3 = nd6.a0;
        um umVar = this.v0;
        umVar.a = z3;
        int i = this.O;
        wqb wqbVar = this.x;
        if (user == null || this.G != null || this.M || !ye7.t1(i).s2(user.id)) {
            if (this.J0) {
                if (z) {
                    umVar.g(new go2(brb.e1, brb.i1, 0, 0), z2);
                    umVar.k(null);
                } else if (user != null && !this.M && fh3.f(user.emoji_status) != 0) {
                    umVar.j(fh3.f(user.emoji_status), z2);
                    umVar.k(Integer.valueOf(brb.v0(brb.z9, wqbVar)));
                }
            }
            if (!this.J0 || chat == null || this.M || fh3.f(chat.emoji_status) == 0) {
                if (this.J0 && user != null && !this.M) {
                    ye7.t1(i);
                    if (ye7.G2(user)) {
                        umVar.g(nn8.d().e, z2);
                        umVar.k(Integer.valueOf(brb.v0(brb.z9, wqbVar)));
                    }
                }
                umVar.g(null, z2);
                umVar.k(Integer.valueOf(brb.v0(brb.z9, wqbVar)));
            } else {
                umVar.j(fh3.f(chat.emoji_status), z2);
                umVar.k(Integer.valueOf(brb.v0(brb.z9, wqbVar)));
            }
        } else {
            umVar.g(null, z2);
            umVar.k(Integer.valueOf(brb.v0(brb.z9, wqbVar)));
        }
        long c = user != null ? fh3.c(user) : chat != null ? fh3.c(chat) : 0L;
        um umVar2 = this.u0;
        if (c == 0 || this.M) {
            umVar2.g(null, z2);
        } else {
            umVar2.j(c, z2);
        }
        umVar2.k(Integer.valueOf(brb.v0(brb.z9, wqbVar)));
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.z9));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.Z8));
        hashSet.add(Integer.valueOf(brb.X8));
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.p6));
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.l4) {
            invalidate();
            return;
        }
        if (i == op7.j3) {
            TLRPC.User user = this.E;
            TL_account.RequirementToContact requirementToContact = null;
            requirementToContact = null;
            requirementToContact = null;
            requirementToContact = null;
            int i3 = this.O;
            if (user == null) {
                TLRPC.Chat chat = this.F;
                if (chat == null) {
                    ow2 ow2Var = this.H;
                    if (ow2Var == null) {
                        return;
                    }
                    if (this.n0 && ow2Var.m != null) {
                        requirementToContact = ye7.t1(i3).Q2(this.H.m.id);
                    }
                } else if (chat.send_paid_messages_stars != 0) {
                    TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = new TL_account.requirementToContactPaidMessages();
                    requirementtocontactpaidmessages.stars_amount = chat.send_paid_messages_stars;
                    requirementToContact = requirementtocontactpaidmessages;
                }
            } else if (this.n0) {
                requirementToContact = ye7.t1(i3).Q2(this.E.id);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.p0 == z && this.q0 == fh3.j(requirementToContact)) {
                return;
            }
            this.p0 = z;
            this.q0 = fh3.j(requirementToContact);
            invalidate();
        }
    }

    public TLRPC.Chat getChat() {
        return this.F;
    }

    public long getDialogId() {
        return this.I;
    }

    public TLRPC.User getUser() {
        return this.E;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.I();
        op7.e().b(this, op7.l4);
        if (this.n0) {
            op7.e().b(this, op7.j3);
        }
        this.v0.a();
        this.u0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.K();
        op7.e().n(this, op7.l4);
        if (this.n0) {
            op7.e().n(this, op7.j3);
        }
        this.v0.b();
        this.u0.b();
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
        mn8 mn8Var;
        int ceil;
        if (this.E == null && this.F == null && this.G == null && this.H == null) {
            return;
        }
        boolean z = this.N;
        wqb wqbVar = this.x;
        if (z) {
            Paint d = (!this.G0 || wqbVar == null) ? null : wqbVar.d("paintDivider");
            if (d == null) {
                d = brb.j0;
            }
            Paint paint = d;
            if (nd6.a0) {
                canvas2 = canvas;
                canvas2.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - hm.L(hm.C), getMeasuredHeight() - 1, paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(hm.L(hm.C), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
            }
        } else {
            canvas2 = canvas;
        }
        if (this.S) {
            jg0.s(this.T, this.U, brb.Z0);
            brb.Z0.draw(canvas2);
        }
        StaticLayout staticLayout = this.R;
        if (staticLayout != null) {
            boolean z2 = nd6.a0;
            um umVar = this.u0;
            if (z2) {
                ceil = (int) (staticLayout.getLineRight(0) + this.P + hm.L(6.0f));
            } else if (staticLayout.getLineLeft(0) == 0.0f) {
                ceil = (this.P - hm.L(3.0f)) - umVar.s;
            } else {
                f = 6.0f;
                ceil = (int) ((((this.P + this.V) - Math.ceil(this.R.getLineWidth(0))) - hm.L(3.0f)) - umVar.s);
                jg0.u(umVar, ceil, ((this.R.getHeight() - umVar.s) / 2.0f) + this.Q);
                umVar.draw(canvas2);
                canvas2.save();
                canvas2.translate(this.P, this.Q);
                this.R.draw(canvas2);
                canvas2.restore();
                boolean z3 = nd6.a0;
                um umVar2 = this.v0;
                jg0.u(umVar2, !z3 ? this.R.getLineLeft(0) == 0.0f ? (this.P - hm.L(3.0f)) - umVar2.s : (int) ((((this.P + this.V) - Math.ceil(this.R.getLineWidth(0))) - hm.L(3.0f)) - umVar2.s) : (int) (this.R.getLineRight(0) + this.P + hm.L(f)), ((this.R.getHeight() - umVar2.s) / 2.0f) + this.Q);
                umVar2.draw(canvas2);
                if (this.m0) {
                    rw9 rw9Var = brb.h1;
                    int L = nd6.a0 ? this.R.getLineLeft(0) == 0.0f ? (this.P - hm.L(f)) - rw9Var.getIntrinsicWidth() : (int) ((((this.P + this.V) - Math.ceil(this.R.getLineWidth(0))) - hm.L(f)) - rw9Var.getIntrinsicWidth()) : (int) (this.R.getLineRight(0) + this.P + hm.L(f));
                    float f6 = this.Q;
                    int height = this.R.getHeight();
                    rw9Var.getClass();
                    jg0.u(rw9Var, L, ((height - hm.L(16.0f)) / 2.0f) + f6);
                    rw9Var.draw(canvas2);
                }
            }
            f = 6.0f;
            jg0.u(umVar, ceil, ((this.R.getHeight() - umVar.s) / 2.0f) + this.Q);
            umVar.draw(canvas2);
            canvas2.save();
            canvas2.translate(this.P, this.Q);
            this.R.draw(canvas2);
            canvas2.restore();
            boolean z32 = nd6.a0;
            um umVar22 = this.v0;
            jg0.u(umVar22, !z32 ? this.R.getLineLeft(0) == 0.0f ? (this.P - hm.L(3.0f)) - umVar22.s : (int) ((((this.P + this.V) - Math.ceil(this.R.getLineWidth(0))) - hm.L(3.0f)) - umVar22.s) : (int) (this.R.getLineRight(0) + this.P + hm.L(f)), ((this.R.getHeight() - umVar22.s) / 2.0f) + this.Q);
            umVar22.draw(canvas2);
            if (this.m0) {
            }
        } else {
            f = 6.0f;
        }
        if (this.y == null || this.y0 == null || this.z0 == null) {
            f2 = 16.0f;
            f3 = 2.0f;
        } else {
            int v0 = brb.v0(brb.Fi, wqbVar);
            this.z0.setColor(brb.p1(0.1f, v0));
            int L2 = hm.L(12.66f) + ((int) this.y0.j());
            int L3 = hm.L(17.33f);
            float L4 = nd6.a0 ? hm.L(12.0f) : ow6.x(12.0f, getWidth(), L2);
            int i = this.Q;
            f2 = 16.0f;
            f3 = 2.0f;
            RectF rectF = this.x0;
            rectF.set(L4, i, r6 + L2, i + L3);
            rectF.inset(-hm.L(f), -hm.L(f));
            canvas2.save();
            float a = this.A0.a(0.1f);
            canvas2.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas2.translate(L4, this.Q);
            RectF rectF2 = hm.P;
            float f7 = L3;
            rectF2.set(0.0f, 0.0f, L2, f7);
            float f8 = f7 / 2.0f;
            canvas2.drawRoundRect(rectF2, f8, f8, this.z0);
            this.y0.c(hm.L(6.33f), f8, 1.0f, v0, canvas);
            canvas2 = canvas;
            canvas2.restore();
        }
        if (this.t0 != null) {
            canvas2.save();
            canvas2.translate(this.s0 + this.c0, hm.L(this.O0 ? 35.0f : 33.0f) + this.d0);
            this.t0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout2 = this.j0;
        int i2 = this.g0;
        if (staticLayout2 != null) {
            int L5 = this.h0 - hm.L(5.5f);
            float L6 = hm.L(11.0f) + L5 + this.i0;
            float L7 = hm.L(23.0f) + i2;
            RectF rectF3 = this.B0;
            rectF3.set(L5, i2, L6, L7);
            float f9 = hm.p * 11.5f;
            f4 = 23.0f;
            f5 = 4.0f;
            canvas2.drawRoundRect(rectF3, f9, f9, ye7.t1(this.O).q2(this.I, 0L, null) ? brb.x0 : brb.v0);
            canvas2.save();
            canvas2.translate(this.h0, hm.L(4.0f) + i2);
            this.j0.draw(canvas2);
            canvas2.restore();
        } else {
            f4 = 23.0f;
            f5 = 4.0f;
        }
        if (this.a0 != null) {
            bc1 bc1Var = this.W;
            int w0 = brb.w0(null, brb.U8, false);
            int w02 = brb.w0(null, brb.W8, false);
            bc1Var.g.setColor(w0);
            hg0 hg0Var = bc1Var.e;
            if (hg0Var != null) {
                brb.F1(hg0Var, w02, true);
            }
            RectF rectF4 = hm.P;
            rectF4.set(this.b0, i2, this.a0.getWidth() + r4, hm.L(f4) + i2);
            rectF4.inset(-hm.L(f2), -hm.L(f5));
            bc1 bc1Var2 = this.W;
            bc1Var2.i = false;
            bc1Var2.c = 0;
            bc1Var2.a(rectF4);
            bc1 bc1Var3 = this.W;
            bc1Var3.n = true;
            bc1Var3.c(canvas2, bc1Var3.g);
            hg0 hg0Var2 = bc1Var3.e;
            if (hg0Var2 != null) {
                hg0Var2.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate(this.b0, hm.L(f5) + i2);
            this.a0.draw(canvas2);
            canvas2.restore();
        }
        boolean z4 = this.f;
        ImageReceiver imageReceiver = this.r;
        if (!z4) {
            TLRPC.Chat chat = this.F;
            n9b n9bVar = this.w0;
            if (chat == null || !chat.monoforum) {
                TLRPC.User user = this.E;
                if (user != null) {
                    q9b.h(user.id, canvas2, imageReceiver, n9bVar);
                } else if (chat != null) {
                    if (de2.Y(chat)) {
                        Drawable drawable = brb.R0;
                        RectF rectF5 = n9bVar.F;
                        RectF rectF6 = n9bVar.F;
                        is3.a(canvas2, drawable, rectF5.centerX(), rectF6.centerY(), rectF6.width());
                    }
                    q9b.h(-this.F.id, canvas2, imageReceiver, n9bVar);
                } else {
                    imageReceiver.k0(n9bVar.F);
                    imageReceiver.h(canvas2, null);
                }
            } else {
                na8 na8Var = this.h;
                if (na8Var == null) {
                    na8Var = new na8();
                    this.h = na8Var;
                }
                RectF rectF7 = n9bVar.F;
                RectF rectF8 = n9bVar.F;
                na8Var.a((int) rectF7.centerX(), (int) rectF8.centerY(), (int) (rectF8.width() / f3));
                canvas2.save();
                canvas2.clipPath(this.h);
                imageReceiver.k0(rectF8);
                imageReceiver.h(canvas2, null);
                canvas2.restore();
            }
        }
        float d2 = this.o0.d(this.p0);
        if (d2 > 0.0f) {
            float s = imageReceiver.s() + hm.L(14.0f);
            float r = imageReceiver.r() + hm.L(f2);
            canvas2.save();
            brb.s0.setColor(brb.v0(brb.d6, wqbVar));
            canvas2.drawCircle(r, s, hm.L(11.33f) * d2, brb.s0);
            mn8 mn8Var2 = this.Q0;
            if (mn8Var2 == null) {
                mn8Var = new mn8(brb.Ck, brb.Dk, -1, -1, this.x);
                this.Q0 = mn8Var;
            } else {
                mn8Var = mn8Var2;
            }
            mn8Var.d((int) (r - hm.L(10.0f)), 0.0f, (int) (s - hm.L(10.0f)), (int) (hm.L(10.0f) + r), 0.0f, (int) (hm.L(10.0f) + s));
            canvas2.drawCircle(r, s, hm.L(10.0f) * d2, this.Q0.f);
            if (this.R0 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.R0 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.R0.setBounds((int) (r - (((r6.getIntrinsicWidth() / f3) * 0.875f) * d2)), (int) (s - (((this.R0.getIntrinsicHeight() / f3) * 0.875f) * d2)), (int) (((this.R0.getIntrinsicWidth() / f3) * 0.875f * d2) + r), (int) (((this.R0.getIntrinsicHeight() / f3) * 0.875f * d2) + s));
            this.R0.setAlpha((int) (d2 * 255.0f));
            this.R0.draw(canvas2);
            canvas2.restore();
        }
        if (!this.r0 || this.N0 == null) {
            return;
        }
        float L8 = hm.L(28.0f) + this.N0.c;
        float L9 = nd6.a0 ? hm.L(15.0f) : (getWidth() - L8) - hm.L(15.0f);
        float L10 = hm.L(28.0f);
        int w03 = brb.w0(null, brb.Fi, false);
        Paint paint2 = this.L0;
        paint2.setColor(w03);
        float height2 = (getHeight() + L10) / f3;
        RectF rectF9 = this.M0;
        rectF9.set(L9, (getHeight() - L10) / f3, L8 + L9, height2);
        canvas2.save();
        float a2 = this.K0.a(0.06f);
        canvas2.scale(a2, a2, rectF9.centerX(), rectF9.centerY());
        canvas2.drawRoundRect(rectF9, rectF9.height() / f3, rectF9.height() / f3, paint2);
        this.N0.c(L9 + hm.L(14.0f), getHeight() / f3, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        StaticLayout staticLayout = this.R;
        if (staticLayout != null) {
            sb.append(staticLayout.getText());
        }
        if (this.l0) {
            sb.append(", ");
            sb.append(nd6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.t0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.t0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        vh2 vh2Var = this.C0;
        if (vh2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(vh2Var.a.q);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.E == null && this.F == null && this.G == null && this.H == null) {
            return;
        }
        vh2 vh2Var = this.C0;
        if (vh2Var != null) {
            int L = nd6.a0 ? (i3 - i) - hm.L(42.0f) : hm.L(42.0f);
            int L2 = hm.L(36.0f);
            vh2Var.layout(L, L2, vh2Var.getMeasuredWidth() + L, vh2Var.getMeasuredHeight() + L2);
        }
        if (z) {
            x();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        vh2 vh2Var = this.C0;
        if (vh2Var != null) {
            vh2Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(24.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.O0 ? hm.L(56.0f) : hm.L(60.0f) + (this.N ? 1 : 0));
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
        bc1 bc1Var;
        if (this.r0 && this.E0 != null && this.E != null) {
            boolean contains = this.M0.contains(motionEvent.getX(), motionEvent.getY());
            int action = motionEvent.getAction();
            v51 v51Var = this.K0;
            if (action == 0 || motionEvent.getAction() == 2) {
                v51Var.c(contains);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (v51Var.i) {
                        this.E0.a(this.E);
                    }
                    v51Var.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    v51Var.c(false);
                    return true;
                }
            }
            if (!contains) {
            }
            return true;
        }
        if (this.y != null && this.F0 != null) {
            boolean contains2 = this.x0.contains(motionEvent.getX(), motionEvent.getY());
            int action2 = motionEvent.getAction();
            v51 v51Var2 = this.A0;
            if (action2 == 0 || motionEvent.getAction() == 2) {
                v51Var2.c(contains2);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (v51Var2.i) {
                        this.F0.a(this, this.y);
                    }
                    v51Var2.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    v51Var2.c(false);
                    return true;
                }
            }
            if (!contains2) {
            }
            return true;
        }
        if (((this.E == null && this.F == null) || !this.w0.a(this, motionEvent)) && ((bc1Var = this.W) == null || !bc1Var.b(motionEvent))) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setAd(TLRPC.TL_sponsoredPeer tL_sponsoredPeer) {
        this.y = tL_sponsoredPeer;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.J0 = z;
    }

    public void setOnSponsoredOptionsClick(kfc kfcVar) {
        this.F0 = kfcVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.r0 == z) {
            return;
        }
        qnb qnbVar = this.N0;
        if (qnbVar == null) {
            qnbVar = new qnb(nd6.M0(2131752972, null), 14.0f, hm.o());
            this.N0 = qnbVar;
        }
        if (z) {
            i = hm.L(30.0f) + ((int) qnbVar.c);
        } else {
            i = 0;
        }
        if (nd6.a0) {
            i2 = i;
            i = 0;
        } else {
            i2 = 0;
        }
        setPadding(i2, 0, i, 0);
        this.r0 = z;
        this.K0.c(false);
    }

    public void setRectangularAvatar(boolean z) {
        this.P0 = z;
    }

    public void setSubLabel(CharSequence charSequence) {
        this.w = charSequence;
        C(0);
    }

    @Override // tqb
    public final void updateColors() {
        int i = this.S0;
        int i2 = asb.b;
        if (i == i2) {
            if (this.R == null || getMeasuredWidth() <= 0) {
                return;
            }
            x();
            return;
        }
        this.S0 = i2;
        try {
            C(0);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.v0 == drawable || this.u0 == drawable || super.verifyDrawable(drawable);
    }

    public final void x() {
        TLRPC.Chat N0;
        TextPaint textPaint;
        int measuredWidth;
        CharSequence charSequence;
        TLRPC.UserStatus userStatus;
        int i;
        int L;
        this.S = false;
        this.l0 = false;
        this.m0 = false;
        TLRPC.EncryptedChat encryptedChat = this.G;
        int i2 = this.O;
        if (encryptedChat != null) {
            this.S = true;
            this.I = fh3.E(encryptedChat.id);
            if (nd6.a0) {
                this.T = (getMeasuredWidth() - hm.L(hm.C + 2)) - brb.Z0.getIntrinsicWidth();
                this.P = hm.L(11.0f);
            } else {
                this.T = hm.L(hm.C);
                this.P = brb.Z0.getIntrinsicWidth() + hm.L(r2 + 4);
            }
            this.U = hm.L(22.0f);
            D(false, null, null, false);
        } else {
            TLRPC.Chat chat = this.F;
            if (chat != null) {
                this.I = -chat.id;
                this.l0 = chat.verified;
                if (chat.monoforum && (N0 = ye7.t1(i2).N0(Long.valueOf(this.F.linked_monoforum_id))) != null) {
                    this.l0 = N0.verified;
                }
                if (nd6.a0) {
                    this.P = hm.L(11.0f);
                } else {
                    this.P = hm.L(hm.C);
                }
                D(this.l0, null, this.F, false);
            } else {
                TLRPC.User user = this.E;
                if (user != null) {
                    this.I = user.id;
                    if (nd6.a0) {
                        this.P = hm.L(11.0f);
                    } else {
                        this.P = hm.L(hm.C);
                    }
                    this.U = hm.L(21.0f);
                    TLRPC.User user2 = this.E;
                    boolean z = user2 != null && this.G == null && !this.M && ye7.t1(i2).s2(user2.id);
                    this.m0 = z;
                    this.l0 = !z && this.E.verified;
                    if (!z && !this.M) {
                        ye7.t1(i2);
                    }
                    D(this.l0, this.E, null, false);
                    if (this.m0) {
                        brb.h1.a();
                    }
                } else if (this.H != null) {
                    this.I = 0L;
                    if (nd6.a0) {
                        this.P = hm.L(11.0f);
                    } else {
                        this.P = hm.L(hm.C);
                    }
                    if (this.W == null) {
                        bc1 bc1Var = new bc1(this);
                        this.W = bc1Var;
                        bc1Var.h = new aj8(this, (byte) 17);
                    }
                }
            }
        }
        if (nd6.a0) {
            this.s0 = hm.L(11.0f);
        } else {
            this.s0 = hm.L(hm.C);
        }
        if (this.y != null) {
            if (this.y0 == null) {
                SpannableStringBuilder append = new SpannableStringBuilder(nd6.M0(2131745531, null)).append((CharSequence) " i");
                do2 do2Var = new do2(R.drawable.ic_ab_other, 0);
                do2Var.I = 0.55f;
                do2Var.J = 0.55f;
                do2Var.H = 0.7f;
                do2Var.r = -hm.L(2.0f);
                do2Var.s = 0.0f;
                append.setSpan(do2Var, append.length() - 1, append.length(), 33);
                this.y0 = new qnb(append, 12.0f, null);
            }
            if (this.z0 == null) {
                this.z0 = new Paint(1);
            }
        }
        CharSequence charSequence2 = this.n;
        CharSequence charSequence3 = charSequence2;
        if (charSequence2 == null) {
            charSequence3 = null;
        }
        TLRPC.Chat chat2 = this.F;
        wqb wqbVar = this.x;
        CharSequence charSequence4 = charSequence3;
        if (chat2 != null) {
            charSequence4 = charSequence3;
            if (chat2.monoforum) {
                TLRPC.Chat N02 = ye7.t1(i2).N0(Long.valueOf(this.F.linked_monoforum_id));
                charSequence4 = charSequence3;
                if (N02 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hm.U(N02.title));
                    spannableStringBuilder.append((CharSequence) " ");
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) nd6.M0(2131748069, null));
                    spannableStringBuilder.setSpan(new qg4(nd6.M0(2131748069, null), brb.y6, wqbVar), length, spannableStringBuilder.length(), 33);
                    charSequence4 = spannableStringBuilder;
                } else if (charSequence3 == null) {
                    charSequence4 = hm.C2(hm.A2(this.F.title));
                }
            } else if (charSequence3 == null) {
                charSequence4 = hm.C2(hm.A2(chat2.title));
            }
        } else if (charSequence3 == null) {
            TLRPC.User user3 = this.E;
            charSequence4 = charSequence3;
            if (user3 != null) {
                charSequence4 = hm.C2(hm.A2(nec.r(user3)));
            }
        }
        CharSequence J2 = hm.J2(charSequence4);
        if (TextUtils.isEmpty(J2)) {
            TLRPC.User user4 = this.E;
            J2 = (user4 == null || TextUtils.isEmpty(user4.phone)) ? nd6.M0(2131749050, null) : yqb.k(new StringBuilder("+"), this.E.phone, o98.f());
        }
        if (this.G0) {
            if (this.H0 == null) {
                TextPaint textPaint2 = new TextPaint(1);
                this.H0 = textPaint2;
                textPaint2.setTypeface(hm.o());
            }
            this.H0.setTextSize(hm.L(this.O0 ? 15.0f : 16.0f));
            TLRPC.EncryptedChat encryptedChat2 = this.G;
            TextPaint textPaint3 = this.H0;
            if (encryptedChat2 != null) {
                textPaint3.setColor(brb.v0(brb.Z8, wqbVar));
            } else {
                textPaint3.setColor(brb.v0(brb.X8, wqbVar));
            }
            textPaint = this.H0;
        } else {
            textPaint = this.G != null ? brb.D0 : brb.C0;
        }
        TextPaint textPaint4 = textPaint;
        if (nd6.a0) {
            measuredWidth = (getMeasuredWidth() - this.P) - hm.L(hm.C);
            this.V = measuredWidth;
        } else {
            measuredWidth = (getMeasuredWidth() - this.P) - hm.L(14.0f);
            this.V = measuredWidth;
        }
        int i3 = measuredWidth;
        if (this.S) {
            i3 -= brb.Z0.getIntrinsicWidth() + hm.L(6.0f);
            this.V = i3;
        }
        if (this.y != null) {
            int L2 = hm.L(20.66f) + ((int) this.y0.c);
            i3 = this.V - L2;
            this.V = i3;
            if (nd6.a0) {
                this.P += L2;
            }
        }
        if (this.H != null) {
            int measureText = (int) (brb.K0.measureText(nd6.M0(2131748896, null)) + 1.0f);
            this.a0 = new StaticLayout(nd6.M0(2131748896, null), brb.K0, measureText, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            if (nd6.a0) {
                this.b0 = hm.L(16.0f) + hm.L(19.0f);
                this.P += measureText;
                this.s0 += measureText;
            } else {
                this.b0 = ((getMeasuredWidth() - measureText) - hm.L(19.0f)) - hm.L(16.0f);
            }
            i3 = um8.B(32.0f, measureText, this.V);
            this.V = i3;
        }
        this.V = i3 - (getPaddingRight() + getPaddingLeft());
        int paddingRight = measuredWidth - (getPaddingRight() + getPaddingLeft());
        if (this.e0) {
            int W0 = ye7.t1(i2).W0((TLRPC.Dialog) ye7.t1(i2).R.f(this.I));
            if (W0 != 0) {
                this.f0 = W0;
                Locale locale = Locale.US;
                String valueOf = String.valueOf(W0);
                this.i0 = Math.max(hm.L(12.0f), (int) Math.ceil(brb.K0.measureText(valueOf)));
                this.j0 = new StaticLayout(valueOf, brb.K0, this.i0, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                int L3 = hm.L(18.0f) + this.i0;
                this.V -= L3;
                paddingRight -= L3;
                if (nd6.a0) {
                    this.h0 = hm.L(19.0f);
                    this.P += L3;
                    this.s0 += L3;
                } else {
                    this.h0 = (getMeasuredWidth() - this.i0) - hm.L(19.0f);
                }
            } else {
                this.f0 = 0;
                this.j0 = null;
            }
        } else {
            this.f0 = 0;
            this.j0 = null;
        }
        int i4 = paddingRight;
        um umVar = this.u0;
        boolean d = umVar.d();
        int i5 = umVar.s;
        if (!d) {
            if (nd6.a0) {
                this.V -= i5;
            } else {
                this.P += i5;
            }
        }
        um umVar2 = this.v0;
        if (!umVar2.d() && !nd6.a0) {
            this.V -= umVar2.s;
        }
        if (this.m0) {
            int intrinsicWidth = brb.h1.getIntrinsicWidth() + hm.L(6.0f);
            this.V -= intrinsicWidth;
            if (nd6.a0) {
                this.P += intrinsicWidth;
            }
        }
        int i6 = this.V;
        if (i6 < 0) {
            this.V = 0;
            i6 = 0;
        }
        float L4 = i6 - hm.L(12.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        CharSequence ellipsize = TextUtils.ellipsize(J2, textPaint4, L4, truncateAt);
        if (ellipsize != null) {
            ellipsize = uw3.m(ellipsize, textPaint4.getFontMetricsInt(), false, null, 0);
        }
        CharSequence charSequence5 = ellipsize;
        int i7 = this.V;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.R = new StaticLayout(charSequence5, textPaint4, i7, alignment, 1.0f, 0.0f, false);
        TextPaint textPaint5 = brb.P0;
        TLRPC.Chat chat3 = this.F;
        if (chat3 == null || this.w != null) {
            charSequence = this.w;
            if (charSequence == null) {
                TLRPC.User user5 = this.E;
                if (user5 == null) {
                    charSequence = null;
                } else if (ye7.L2(user5)) {
                    charSequence = nd6.M0(2131743946, null);
                } else {
                    TLRPC.User user6 = this.E;
                    if (user6.bot) {
                        int i8 = user6.bot_active_users;
                        charSequence = i8 != 0 ? nd6.H(' ', "BotUsersShort", i8) : nd6.M0(2131753117, null);
                    } else {
                        long j = user6.id;
                        if (j == 489000) {
                            charSequence = nd6.M0(2131743239, null);
                        } else if (nec.C(j)) {
                            charSequence = nd6.M0(2131745257, null);
                        } else {
                            boolean[] zArr = this.k0;
                            if (zArr == null) {
                                zArr = new boolean[1];
                                this.k0 = zArr;
                            }
                            zArr[0] = false;
                            charSequence = nd6.d0(i2, this.E, zArr, null);
                            if (this.k0[0]) {
                                textPaint5 = brb.O0;
                            }
                            TLRPC.User user7 = this.E;
                            if (user7 != null && (user7.id == aec.h(i2).e() || ((userStatus = this.E.status) != null && userStatus.expires > ConnectionsManager.getInstance(i2).getCurrentTime()))) {
                                textPaint5 = brb.O0;
                                charSequence = nd6.M0(2131747521, null);
                            }
                        }
                    }
                }
            }
            if (this.M || nec.B(this.E)) {
                this.Q = hm.L(20.0f);
                charSequence = null;
            }
        } else {
            if (de2.Y(chat3)) {
                charSequence = nd6.M0(2131751923, null).toLowerCase();
            } else {
                boolean V = de2.V(this.F);
                TLRPC.Chat chat4 = this.F;
                if (V) {
                    int i9 = chat4.participants_count;
                    charSequence = i9 != 0 ? nd6.H(',', "Subscribers", i9) : !de2.t0(chat4) ? nd6.M0(2131752267, null).toLowerCase() : nd6.M0(2131752256, null).toLowerCase();
                } else {
                    int i10 = chat4.participants_count;
                    charSequence = i10 != 0 ? nd6.H(',', "Members", i10) : chat4.has_geo ? nd6.M0(2131748364, null) : de2.p0(chat4) ? nd6.M0(2131748070, null) : !de2.t0(this.F) ? nd6.M0(2131748363, null).toLowerCase() : nd6.M0(2131748360, null).toLowerCase();
                }
            }
            this.Q = hm.L(19.0f);
        }
        if (this.G0) {
            TextPaint textPaint6 = this.I0;
            if (textPaint6 == null) {
                textPaint6 = new TextPaint(1);
                this.I0 = textPaint6;
            }
            textPaint6.setTextSize(hm.L(this.O0 ? 13.0f : 15.0f));
            if (textPaint5 == brb.P0) {
                this.I0.setColor(brb.v0(brb.A6, wqbVar));
            } else if (textPaint5 == brb.O0) {
                this.I0.setColor(brb.v0(brb.p6, wqbVar));
            }
            textPaint5 = this.I0;
        }
        if (TextUtils.isEmpty(charSequence)) {
            i = i4;
            this.Q = hm.L(20.0f);
            this.t0 = null;
        } else {
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, textPaint5, i4 - hm.L(12.0f), truncateAt), textPaint5, i4, alignment, 1.0f, 0.0f, false);
            i = i4;
            this.t0 = staticLayout;
            this.Q = hm.L(9.0f);
            this.U -= hm.L(10.0f);
        }
        if (nd6.a0) {
            L = (getMeasuredWidth() - hm.L(57.0f)) - getPaddingRight();
        } else {
            L = hm.L(this.O0 ? 14.0f : this.P0 ? 15.0f : 11.0f) + getPaddingLeft();
        }
        this.w0.F.set(L, hm.L(this.O0 ? 6.0f : 7.0f), hm.L(this.O0 ? 44.0f : this.P0 ? 42.0f : 46.0f) + L, hm.L(this.O0 ? 44.0f : 46.0f) + hm.L(this.O0 ? 6.0f : 7.0f));
        boolean z2 = nd6.a0;
        StaticLayout staticLayout2 = this.R;
        if (z2) {
            if (staticLayout2.getLineCount() > 0 && this.R.getLineLeft(0) == 0.0f) {
                double ceil = Math.ceil(this.R.getLineWidth(0));
                double d2 = this.V;
                if (ceil < d2) {
                    this.P = (int) ((d2 - ceil) + this.P);
                }
            }
            StaticLayout staticLayout3 = this.t0;
            if (staticLayout3 != null && staticLayout3.getLineCount() > 0 && this.t0.getLineLeft(0) == 0.0f) {
                double ceil2 = Math.ceil(this.t0.getLineWidth(0));
                double d3 = i;
                if (ceil2 < d3) {
                    this.s0 = (int) ((d3 - ceil2) + this.s0);
                }
            }
        } else {
            if (staticLayout2.getLineCount() > 0 && this.R.getLineRight(0) == this.V) {
                double ceil3 = Math.ceil(this.R.getLineWidth(0));
                double d4 = this.V;
                if (ceil3 < d4) {
                    this.P = (int) (this.P - (d4 - ceil3));
                }
            }
            StaticLayout staticLayout4 = this.t0;
            if (staticLayout4 != null && staticLayout4.getLineCount() > 0 && this.t0.getLineRight(0) == i) {
                double ceil4 = Math.ceil(this.t0.getLineWidth(0));
                double d5 = i;
                if (ceil4 < d5) {
                    this.s0 = (int) (this.s0 - (d5 - ceil4));
                }
            }
        }
        this.P = getPaddingLeft() + this.P;
        this.s0 = getPaddingLeft() + this.s0;
        this.T = getPaddingLeft() + this.T;
        if (this.O0) {
            this.P = hm.L(1.0f) + this.P;
            this.Q = hm.L(1.0f) + this.Q;
        }
    }

    public final void y(boolean z, boolean z2) {
        vh2 vh2Var = this.C0;
        if (vh2Var == null) {
            return;
        }
        vh2Var.a(z, z2);
    }

    public final void z(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.n = charSequence;
        boolean z3 = obj instanceof TLRPC.User;
        int i = this.O;
        TL_account.RequirementToContact requirementToContact = null;
        TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
        requirementToContact = null;
        if (z3) {
            this.E = (TLRPC.User) obj;
            this.F = null;
            this.H = null;
            TL_account.RequirementToContact Q2 = this.n0 ? ye7.t1(i).Q2(this.E.id) : null;
            this.p0 = Q2 instanceof TL_account.requirementToContactPremium;
            this.q0 = fh3.j(Q2);
            setOpenBotButton(this.D0 && this.E.bot_has_main_app);
        } else if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            this.F = chat;
            this.E = null;
            this.H = null;
            if (chat.send_paid_messages_stars != 0) {
                requirementtocontactpaidmessages = new TL_account.requirementToContactPaidMessages();
                requirementtocontactpaidmessages.stars_amount = chat.send_paid_messages_stars;
            }
            this.p0 = false;
            this.q0 = fh3.j(requirementtocontactpaidmessages);
            setOpenBotButton(false);
        } else if (obj instanceof ow2) {
            ow2 ow2Var = (ow2) obj;
            this.H = ow2Var;
            this.F = null;
            this.E = null;
            if (this.n0 && ow2Var.m != null) {
                requirementToContact = ye7.t1(i).Q2(this.H.m.id);
            }
            this.p0 = requirementToContact instanceof TL_account.requirementToContactPremium;
            this.q0 = fh3.j(requirementToContact);
            setOpenBotButton(false);
        } else {
            setOpenBotButton(false);
        }
        this.G = encryptedChat;
        this.w = charSequence2;
        this.e0 = z;
        this.M = z2;
        C(0);
    }
}
