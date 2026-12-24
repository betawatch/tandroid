// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class ec2 extends FrameLayout implements hg4, f38, e8c {
    public PorterDuffColorFilter A0;
    public int B0;
    public int C0;
    public a D0;
    public final ImageView H;
    public final ImageView I;
    public final rdc J;
    public final yx1 K;
    public final slb[] L;
    public final le0 M;
    public final int N;
    public boolean O;
    public int P;
    public int Q;
    public slb R;
    public int S;
    public int T;
    public AnimatorSet U;
    public final boolean[] V;
    public final boolean[] W;
    public final fp0 a;
    public final boolean a0;
    public boolean b;
    public int b0;
    public Integer c;
    public int c0;
    public final byte d;
    public CharSequence d0;
    public final ac2 e;
    public int e0;
    public final boolean f;
    public Integer f0;
    public final s1b g0;
    public final kv1 h;
    public final h8c h0;
    public boolean i0;
    public final pn j0;
    public final pn k0;
    public final v71 l0;
    public final wb2 m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final kv1 r;
    public boolean r0;
    public final kp s;
    public boolean s0;
    public String t0;
    public String u0;
    public Drawable v0;
    public final AtomicReference w;
    public Drawable w0;
    public final ImageView x;
    public Drawable x0;
    public final ImageView y;
    public boolean y0;
    public PorterDuffColorFilter z0;

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0104, code lost:
    
        if (r3 != 6) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x02cd, code lost:
    
        if (r0.z4 == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00f6, code lost:
    
        if (r3.z4 != false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x033e A[EDGE_INSN: B:65:0x033e->B:73:0x033e BREAK  A[LOOP:0: B:56:0x032c->B:62:0x0338], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010d  */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ec2(Context context, e eVar, boolean z, h8c h8cVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        TLRPC.Chat chat;
        int i3;
        slb[] slbVarArr;
        int i4;
        m93 m93Var = m93.h;
        this.a = new fp0(0, this, m93Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        slb[] slbVarArr2 = new slb[6];
        this.L = slbVarArr2;
        this.M = new le0((h8c) null);
        this.N = hwc.w0;
        this.O = true;
        this.P = cn.M(8.0f);
        this.Q = 0;
        this.S = -1;
        this.T = -1;
        this.V = new boolean[1];
        this.W = new boolean[1];
        this.b0 = -1;
        this.e0 = -1;
        this.i0 = false;
        this.l0 = new v71(this);
        this.m0 = new wb2(this, (byte) 2);
        this.r0 = false;
        this.s0 = false;
        this.t0 = null;
        this.u0 = null;
        this.h0 = h8cVar;
        boolean z3 = eVar instanceof yx1;
        if (z3) {
            this.K = (yx1) eVar;
        }
        yx1 yx1Var = this.K;
        boolean z4 = yx1Var != null && ((i4 = yx1Var.k4) == 0 || i4 == 8) && !uwc.B(yx1Var.j()) && (this.K.j() == null || this.K.j().id != 489000);
        ac2 ac2Var = new ac2(this, context, eVar, z4, h8cVar);
        this.e = ac2Var;
        if (z3 || (eVar instanceof qkc)) {
            yx1 yx1Var2 = this.K;
            if (yx1Var2 == null || ((i = yx1Var2.k4) != 5 && i != 9 && i != 6 && i != 8 && !uwc.w(yx1Var2.f))) {
                this.g0 = new s1b(eVar);
            }
            yx1 yx1Var3 = this.K;
            if (yx1Var3 != null) {
                if (yx1Var3.q8()) {
                    yx1 yx1Var4 = this.K;
                    if (yx1Var4.q4 != null) {
                    }
                    z2 = true;
                    this.f = z2;
                    if (z2) {
                        ac2Var.setVisibility(8);
                    }
                }
                int i5 = this.K.k4;
                if (i5 != 2) {
                    if (i5 != 5) {
                        if (i5 != 9) {
                        }
                    }
                }
                z2 = true;
                this.f = z2;
                if (z2) {
                }
            }
            z2 = false;
            this.f = z2;
            if (z2) {
            }
        }
        ac2Var.setContentDescription(xo6.M0(2131754793, null));
        ac2Var.setRoundRadius(cn.M(21.0f));
        addView(ac2Var);
        if (z4) {
            yx1 yx1Var5 = this.K;
            TLRPC.Chat chat2 = yx1Var5 != null ? yx1Var5.e : null;
            if (chat2 != null && chat2.linked_community_id != 0) {
                anf.b(ac2Var, 0.05f, 1.2f);
            }
            final byte b = 0;
            ac2Var.setOnClickListener(new View.OnClickListener(this) { // from class: yb2
                public final /* synthetic */ ec2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    ec2 ec2Var = this.b;
                    switch (b2) {
                        case 0:
                            if (!ec2Var.d()) {
                                ec2Var.e(true, false);
                                break;
                            }
                            break;
                        default:
                            ec2Var.e(false, false);
                            break;
                    }
                }
            });
        }
        kv1 kv1Var = new kv1(context, atomicReference);
        this.h = kv1Var;
        kv1Var.setEllipsizeByGradient(true);
        n9c.W(kv1Var, l8c.u8, h8cVar);
        kv1Var.setTextSize(18);
        kv1Var.setGravity(3);
        kv1Var.setTypeface(cn.o());
        kv1Var.setLeftDrawableTopPadding(-cn.M(1.3f));
        kv1Var.setCanHideRightDrawable(false);
        kv1Var.setRightDrawableOutside(true);
        kv1Var.setPadding(0, cn.M(6.0f), 0, cn.M(12.0f));
        addView(kv1Var);
        if (o()) {
            kp kpVar = new kp(context, true, true, true);
            this.s = kpVar;
            kpVar.b(0.3f, 320L, m93Var);
            kpVar.setEllipsizeByGradient(true);
            int i6 = l8c.v8;
            n9c.U(kpVar, i6, h8cVar);
            kpVar.setTag(Integer.valueOf(i6));
            kpVar.setTextSize(cn.M(14.0f));
            kpVar.setGravity(3);
            kpVar.setPadding(0, 0, cn.M(10.0f), 0);
            kpVar.setTranslationY(-cn.M(1.0f));
            addView(kpVar);
        } else {
            kv1 kv1Var2 = new kv1(context, atomicReference2);
            this.r = kv1Var2;
            kv1Var2.setEllipsizeByGradient(true);
            int i7 = l8c.v8;
            n9c.W(kv1Var2, i7, h8cVar);
            kv1Var2.setTag(Integer.valueOf(i7));
            kv1Var2.setTextSize(14);
            kv1Var2.setGravity(3);
            kv1Var2.setPadding(0, 0, cn.M(10.0f), 0);
            addView(kv1Var2);
        }
        if (this.K != null) {
            ImageView imageView = new ImageView(context);
            this.y = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setVisibility(8);
            imageView.setImageDrawable(new un0());
            addView(imageView);
            ImageView imageView2 = new ImageView(context);
            this.x = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setVisibility(8);
            rdc rdcVar = new rdc(context, h8cVar);
            this.J = rdcVar;
            imageView2.setImageDrawable(rdcVar);
            rdcVar.k = true;
            rdcVar.b.setColor(0);
            addView(imageView2);
            this.a0 = z;
            imageView2.setOnClickListener(new ve1((Object) this, (Object) h8cVar, (byte) 13));
            if (z) {
                imageView2.setContentDescription(xo6.M0(2131745062, null));
            } else {
                imageView2.setContentDescription(xo6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.H = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            n9c.s(imageView3, l8c.m8, h8cVar, PorterDuff.Mode.SRC_IN);
            imageView3.setAlpha(0.0f);
            imageView3.setVisibility(4);
            imageView3.setScaleY(0.0f);
            imageView3.setScaleX(0.0f);
            addView(imageView3);
            ImageView imageView4 = new ImageView(context);
            this.I = imageView4;
            imageView4.setImageResource(R.drawable.star_small_inner);
            imageView4.setAlpha(0.0f);
            imageView4.setVisibility(4);
            imageView4.setScaleY(0.0f);
            imageView4.setScaleX(0.0f);
            addView(imageView4);
        }
        yx1 yx1Var6 = this.K;
        if (yx1Var6 != null && ((i2 = yx1Var6.k4) == 0 || i2 == 8 || i2 == 3)) {
            if (yx1Var6.q8()) {
                yx1 yx1Var7 = this.K;
                if (!yx1Var7.B4) {
                }
            }
            if (!uwc.B(this.K.j()) && (this.K.j() == null || this.K.j().id != 489000)) {
                r7 = 1;
                final char c = 1 == true ? 1 : 0;
                setOnClickListener(new View.OnClickListener(this) { // from class: yb2
                    public final /* synthetic */ ec2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = c;
                        ec2 ec2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!ec2Var.d()) {
                                    ec2Var.e(true, false);
                                    break;
                                }
                                break;
                            default:
                                ec2Var.e(false, false);
                                break;
                        }
                    }
                });
                chat = this.K.e;
                slbVarArr2[0] = new ftc(r7);
                slbVarArr2[r7] = new xl2(r7);
                slbVarArr2[2] = new sqa(r7);
                slbVarArr2[3] = new qx8(h8cVar, false);
                slbVarArr2[4] = new q4a(r7);
                slbVarArr2[5] = new xl2();
                i3 = 0;
                while (true) {
                    slbVarArr = this.L;
                    if (i3 < slbVarArr.length) {
                        break;
                    }
                    slbVarArr[i3].c(chat != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            chat = this.K.e;
            slbVarArr2[0] = new ftc(r7);
            slbVarArr2[r7] = new xl2(r7);
            slbVarArr2[2] = new sqa(r7);
            slbVarArr2[3] = new qx8(h8cVar, false);
            slbVarArr2[4] = new q4a(r7);
            slbVarArr2[5] = new xl2();
            i3 = 0;
            while (true) {
                slbVarArr = this.L;
                if (i3 < slbVarArr.length) {
                }
                slbVarArr[i3].c(chat != null ? r7 : false);
                i3++;
            }
        }
        this.j0 = new pn(cn.M(24.0f), this.h);
        this.k0 = new pn(cn.M(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        yx1 yx1Var = this.K;
        kv1 kv1Var = this.r;
        if (kv1Var != null) {
            int i = 0;
            slb[] slbVarArr = this.L;
            if (!z) {
                this.R = null;
                kv1Var.setLeftDrawable((Drawable) null);
                kv1Var.g(null, null);
                while (i < slbVarArr.length) {
                    slb slbVar = slbVarArr[i];
                    if (slbVar != null) {
                        slbVar.e();
                    }
                    i++;
                }
                return;
            }
            try {
                int intValue = pq7.v1(this.N).G1(yx1Var.a(), yx1Var.w4).intValue();
                slb slbVar2 = slbVarArr[intValue];
                if (slbVar2 != null) {
                    h8c h8cVar = this.h0;
                    if (intValue == 5) {
                        kv1Var.g(slbVar2, "**oo**");
                        slbVarArr[intValue].b(l8c.u0(l8c.ja, h8cVar));
                        kv1Var.setLeftDrawable((Drawable) null);
                    } else {
                        kv1Var.g(null, null);
                        slbVarArr[intValue].b(l8c.u0(l8c.ja, h8cVar));
                        kv1Var.setLeftDrawable(slbVarArr[intValue]);
                    }
                    this.R = slbVarArr[intValue];
                    while (i < slbVarArr.length) {
                        slb slbVar3 = slbVarArr[i];
                        if (slbVar3 != null) {
                            if (i == intValue) {
                                slbVar3.d();
                            } else {
                                slbVar3.e();
                            }
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public boolean a() {
        return false;
    }

    public final void b() {
        TLRPC.User user;
        int M;
        yx1 yx1Var = this.K;
        if (yx1Var != null) {
            TLRPC.User j = yx1Var.j();
            TLRPC.Chat chat = yx1Var.e;
            if (yx1Var.k4 == 3) {
                long l7 = yx1Var.l7();
                if (l7 >= 0) {
                    user = yx1Var.getMessagesController().a2(Long.valueOf(l7));
                    chat = null;
                } else {
                    chat = yx1Var.getMessagesController().N0(Long.valueOf(-l7));
                    user = null;
                }
            } else {
                user = j;
            }
            le0 le0Var = this.M;
            ac2 ac2Var = this.e;
            if (user == null) {
                if (!hh2.p0(chat)) {
                    if (chat != null) {
                        le0Var.p = 1.0f;
                        le0Var.p(chat);
                        if (ac2Var != null) {
                            ac2Var.setAnimatedEmojiDrawable(null);
                            ac2Var.g(chat, le0Var);
                            if (chat.forum) {
                                M = cn.M(pq7.v1(hwc.w0).R1().J(-chat.id) ? 11.0f : 16.0f);
                            } else {
                                M = cn.M(21.0f);
                            }
                            ac2Var.setRoundRadius(M);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long c = yx1Var.c();
                int i = this.N;
                if (!hh2.A(i, chat, 24) || c == 0) {
                    ac2Var.setAnimatedEmojiDrawable(null);
                    px4.n(i, chat, le0Var, ac2Var);
                } else if (c > 0) {
                    TLRPC.User a2 = yx1Var.getMessagesController().a2(Long.valueOf(c));
                    le0Var.q(a2);
                    ac2Var.setAnimatedEmojiDrawable(null);
                    ac2Var.g(a2, le0Var);
                } else {
                    TLRPC.Chat N0 = yx1Var.getMessagesController().N0(Long.valueOf(-c));
                    le0Var.p(N0);
                    ac2Var.setAnimatedEmojiDrawable(null);
                    ac2Var.g(N0, le0Var);
                }
                ac2Var.setRoundRadius(cn.M(21.0f));
                return;
            }
            le0Var.q(user);
            if (uwc.B(user)) {
                le0Var.p = 0.8f;
                le0Var.f(12);
                if (ac2Var != null) {
                    ac2Var.setAnimatedEmojiDrawable(null);
                    ac2Var.m(null, null, le0Var, user);
                    return;
                }
                return;
            }
            if (uwc.u(user)) {
                le0Var.p = 0.8f;
                le0Var.f(21);
                if (ac2Var != null) {
                    ac2Var.setAnimatedEmojiDrawable(null);
                    ac2Var.m(null, null, le0Var, user);
                    return;
                }
                return;
            }
            if (uwc.D(user) && yx1Var.k4 == 3) {
                le0Var.p = 0.8f;
                le0Var.f(22);
                if (ac2Var != null) {
                    ac2Var.setAnimatedEmojiDrawable(null);
                    ac2Var.m(null, null, le0Var, user);
                    return;
                }
                return;
            }
            if (!uwc.D(user)) {
                le0Var.p = 1.0f;
                if (ac2Var != null) {
                    ac2Var.setAnimatedEmojiDrawable(null);
                    ac2Var.a.U(user, le0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            le0Var.p = 0.8f;
            le0Var.f(1);
            if (ac2Var != null) {
                ac2Var.setAnimatedEmojiDrawable(null);
                ac2Var.m(null, null, le0Var, user);
            }
        }
    }

    public final pn c(long j) {
        if (j == 0) {
            return null;
        }
        pn pnVar = this.k0;
        pnVar.j(j, false);
        pnVar.k(Integer.valueOf(l8c.u0(l8c.ii, this.h0)));
        int M = cn.M(1.0f);
        pnVar.M = 0;
        pnVar.N = M;
        return pnVar;
    }

    public boolean d() {
        return false;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.V1) {
            int connectionState = ConnectionsManager.getInstance(this.N).getConnectionState();
            if (this.c0 != connectionState) {
                this.c0 = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != j38.r4) {
            if (i == j38.m3) {
                n(true);
            }
        } else {
            kv1 kv1Var = this.h;
            if (kv1Var != null) {
                kv1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        float a = this.l0.a(0.02f);
        canvas.scale(a, a, getPivotX(), getHeight() - (a.getCurrentActionBarHeight() / 2.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.o0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.e) {
            boolean z = false;
            ImageView imageView = this.x;
            boolean z2 = imageView != null && imageView.getVisibility() == 0;
            ImageView imageView2 = this.y;
            if (imageView2 != null && imageView2.getVisibility() == 0) {
                z = true;
            }
            if (z2 || z) {
                RectF rectF = cn.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-cn.M(3.0f), -cn.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z2) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - cn.O(0.33f), imageView.getScaleX() * cn.O(12.0f), l8c.ym);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * cn.O(7.66f), l8c.ym);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (r2.getImageReceiver().D() != false) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(boolean z, boolean z2) {
        boolean z3;
        yx1 yx1Var;
        TLRPC.Chat chat;
        ImageReceiver imageReceiver;
        String str;
        wz5 z4;
        long j;
        c32 c32Var;
        Drawable s;
        TLRPC.User a2;
        ac2 ac2Var = this.e;
        if (z) {
            if (!cn.S1()) {
                Point point = cn.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            yx1Var = this.K;
            TLRPC.User j2 = yx1Var.j();
            chat = yx1Var.e;
            boolean z5 = chat == null && chat.monoforum;
            if (chat != null && chat.monoforum) {
                chat = yx1Var.getMessagesController().N0(Long.valueOf(chat.linked_monoforum_id));
                if (chat != null) {
                    return;
                }
                if (yx1Var.q7() != 0 && (a2 = yx1Var.getMessagesController().a2(Long.valueOf(yx1Var.q7()))) != null) {
                    chat = null;
                    j2 = a2;
                }
            }
            imageReceiver = ac2Var.getImageReceiver();
            str = imageReceiver.U;
            z4 = wz5.z();
            if (str != null && !z4.F(str, false)) {
                s = imageReceiver.s();
                if ((s instanceof BitmapDrawable) && !(s instanceof ho)) {
                    z4.L((BitmapDrawable) s, str, false);
                }
            }
            if (!yx1Var.z4) {
                if (chat != null) {
                    yx1Var.presentFragment(ProfileActivity.m3(-chat.id), z2);
                    return;
                }
                return;
            }
            s1b s1bVar = this.g0;
            if (j2 == null) {
                boolean z6 = z3;
                if (chat != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (yx1Var.k4 == 3) {
                        bundle.putLong("topic_id", yx1Var.l7());
                    } else if (yx1Var.B4) {
                        bundle.putLong("topic_id", yx1Var.q4.i1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, s1bVar);
                    if (!z5) {
                        profileActivity.O3(yx1Var.x8);
                    }
                    profileActivity.V3(z6 ? 2 : 1);
                    yx1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (j2.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (uwc.D(j2)) {
                    e eVar = s1bVar.x;
                    int[] iArr = s1bVar.c;
                    int i = 0;
                    while (true) {
                        if (i < iArr.length) {
                            if (iArr[i] > 0) {
                                break;
                            } else {
                                i++;
                            }
                        } else if (!s1bVar.f && (eVar == null || s1bVar.r != eVar.getUserConfig().e() || s1bVar.s != 0 || !eVar.getMessagesController().I1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", yx1Var.a());
                    if (yx1Var.k4 == 3) {
                        bundle2.putLong("topic_id", yx1Var.l7());
                    }
                    f07 f07Var = new f07(bundle2, s1bVar);
                    f07Var.c = yx1Var.x8;
                    yx1Var.presentFragment(f07Var, z2);
                    return;
                }
                if (yx1Var.k4 != 0 || z5 || uwc.w(j2)) {
                    j = 0;
                } else {
                    j = 0;
                    nu0 m0 = nu0.m0(yx1Var.getCurrentAccount(), j2.id);
                    if (m0 != null) {
                        yx1Var.presentFragment(m0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (yx1Var.k4 == 3) {
                    long l7 = yx1Var.l7();
                    bundle2.putBoolean("saved", true);
                    if (l7 >= j) {
                        bundle2.putLong("user_id", l7);
                    } else {
                        bundle2.putLong("chat_id", -l7);
                    }
                } else {
                    bundle2.putLong("user_id", j2.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", yx1Var.a());
                    }
                }
                if (uwc.w(j2)) {
                    bundle2.putLong("topic_id", yx1Var.c());
                }
                m7 m7Var = yx1Var.d2;
                bundle2.putBoolean("reportSpam", (m7Var == null || (c32Var = yx1Var.f1) == null || !c32Var.d(m7Var) || yx1Var.g2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", l8c.u0(l8c.m8, this.h0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, s1bVar);
                if (!z5) {
                    profileActivity2.W3(yx1Var.y8, yx1Var.z8, yx1Var.A8);
                }
                profileActivity2.V3(z7 ? 2 : 1);
                yx1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        yx1Var = this.K;
        TLRPC.User j22 = yx1Var.j();
        chat = yx1Var.e;
        if (chat == null) {
        }
        if (chat != null) {
            chat = yx1Var.getMessagesController().N0(Long.valueOf(chat.linked_monoforum_id));
            if (chat != null) {
            }
        }
        imageReceiver = ac2Var.getImageReceiver();
        str = imageReceiver.U;
        z4 = wz5.z();
        if (str != null) {
            s = imageReceiver.s();
            if (s instanceof BitmapDrawable) {
                z4.L((BitmapDrawable) s, str, false);
            }
        }
        if (!yx1Var.z4) {
        }
    }

    public final void g(int i, boolean z) {
        rdc rdcVar = this.J;
        if (rdcVar != null) {
            boolean z2 = this.q0;
            if (i != 0 || this.a0) {
                fp0 fp0Var = this.a;
                if (z2) {
                    fp0Var.a(false, z);
                } else {
                    fp0Var.a(true, z);
                    rdcVar.b(i);
                }
            }
        }
    }

    public yg0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.e0;
    }

    public int getLeftPadding() {
        return this.P;
    }

    public s1b getSharedMediaPreloader() {
        return this.g0;
    }

    public TextPaint getSubtitlePaint() {
        kv1 kv1Var = this.r;
        return kv1Var != null ? kv1Var.getTextPaint() : this.s.getPaint();
    }

    public View getSubtitleTextView() {
        kv1 kv1Var = this.r;
        if (kv1Var != null) {
            return kv1Var;
        }
        kp kpVar = this.s;
        if (kpVar != null) {
            return kpVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public p5b getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        kv1 kv1Var = this.h;
        float max = kv1Var != null ? Math.max(0.0f, kv1Var.getExactWidthIncludeDrawables()) : 0.0f;
        kv1 kv1Var2 = this.r;
        if (kv1Var2 != null) {
            max = Math.max(max, kv1Var2.getExactWidthIncludeDrawables());
        }
        ac2 ac2Var = this.e;
        return (int) (max + ((ac2Var == null || ac2Var.getVisibility() != 0) ? cn.M(34.0f) : cn.M(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        if (charSequence != null) {
            charSequence = u24.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.s0 = false;
        if (z || z2 || z3) {
            this.s0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof cca) || ((cca) this.h.getRightDrawable2()).f != i) {
                cca ccaVar = new cca(i);
                ccaVar.b(l8c.u0(i == 2 ? l8c.j7 : l8c.v8, this.h0));
                this.h.j(ccaVar);
                this.u0 = xo6.M0(i == 2 ? 2131744796 : 2131745421, null);
                this.r0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.w0 = mutate;
            int i2 = l8c.ii;
            h8c h8cVar = this.h0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            n9c.x(this, mutate, i2, h8cVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.x0 = mutate2;
            n9c.x(this, mutate2, l8c.ji, this.h0, mode);
            this.h.j(new sr2(this.w0, this.x0));
            this.r0 = true;
            this.u0 = xo6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof cca) {
            this.h.j(null);
            this.r0 = false;
            this.u0 = null;
        }
        if (z5 || km3.f(emojiStatus) != 0) {
            if ((this.h.getRightDrawable() instanceof qn) && (((qn) this.h.getRightDrawable()).a instanceof rn)) {
                ((rn) ((qn) this.h.getRightDrawable()).a).o(this.h);
            }
            if (km3.f(emojiStatus) != 0) {
                this.j0.j(km3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.v0 = mutate3;
                n9c.x(this, mutate3, l8c.ii, this.h0, PorterDuff.Mode.MULTIPLY);
                this.j0.g(this.v0, z6);
            } else {
                this.j0.g(null, z6);
            }
            this.j0.k(Integer.valueOf(l8c.u0(l8c.ii, this.h0)));
            this.h.i(this.j0);
            this.r0 = false;
            this.t0 = xo6.M0(2131754797, null);
        } else {
            this.h.i(null);
            this.t0 = null;
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.p(z6);
        }
    }

    public final void i(int i, int i2) {
        kv1 kv1Var = this.h;
        n9c.q(kv1Var);
        kv1 kv1Var2 = this.r;
        n9c.q(kv1Var2);
        kv1Var.setTextColor(i);
        kv1Var2.setTextColor(i2);
        kv1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        kv1 kv1Var = this.h;
        kv1Var.setLeftDrawable(drawable);
        if (!this.r0 && !this.s0) {
            if (drawable2 != null) {
                this.u0 = xo6.M0(2131747463, null);
            } else {
                this.u0 = null;
            }
            kv1Var.j(drawable2);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.p(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        le0 le0Var = this.M;
        le0Var.q(user);
        boolean B = uwc.B(user);
        ac2 ac2Var = this.e;
        if (B) {
            le0Var.f(12);
            le0Var.p = 0.8f;
            if (ac2Var != null) {
                ac2Var.m(null, null, le0Var, user);
                return;
            }
            return;
        }
        if (uwc.u(user)) {
            le0Var.f(21);
            le0Var.p = 0.8f;
            if (ac2Var != null) {
                ac2Var.m(null, null, le0Var, user);
                return;
            }
            return;
        }
        if (!uwc.D(user) || z) {
            le0Var.p = 1.0f;
            if (ac2Var != null) {
                ac2Var.g(user, le0Var);
                return;
            }
            return;
        }
        le0Var.f(1);
        le0Var.p = 0.8f;
        if (ac2Var != null) {
            ac2Var.m(null, null, le0Var, user);
        }
    }

    public final void l() {
        int i = this.c0;
        String M0 = i == 2 ? xo6.M0(2131742654, null) : i == 1 ? xo6.M0(2131751732, null) : i == 5 ? xo6.M0(2131743256, null) : i == 4 ? xo6.M0(2131751730, null) : null;
        h8c h8cVar = this.h0;
        kp kpVar = this.s;
        kv1 kv1Var = this.r;
        if (M0 == null) {
            CharSequence charSequence = this.d0;
            if (charSequence != null) {
                if (kv1Var != null) {
                    kv1Var.k(charSequence);
                    this.d0 = null;
                    Integer num = this.f0;
                    if (num != null) {
                        kv1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.e0;
                        if (i2 >= 0) {
                            n9c.W(kv1Var, i2, h8cVar);
                            kv1Var.setTag(Integer.valueOf(this.e0));
                        }
                    }
                } else if (kpVar != null) {
                    kpVar.c(charSequence, !xo6.a0, true);
                    this.d0 = null;
                    Integer num2 = this.f0;
                    if (num2 != null) {
                        kpVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.e0;
                        if (i3 >= 0) {
                            n9c.U(kpVar, i3, h8cVar);
                            kpVar.setTag(Integer.valueOf(this.e0));
                        }
                    }
                }
            }
        } else if (kv1Var != null) {
            if (this.d0 == null) {
                this.d0 = kv1Var.getText();
            }
            kv1Var.k(M0);
            Integer num3 = this.f0;
            if (num3 != null) {
                kv1Var.setTextColor(num3.intValue());
            } else {
                int i4 = l8c.v8;
                n9c.W(kv1Var, i4, h8cVar);
                kv1Var.setTag(Integer.valueOf(i4));
            }
        } else if (kpVar != null) {
            if (this.d0 == null) {
                this.d0 = kpVar.getText();
            }
            kpVar.c(M0, !xo6.a0, true);
            Integer num4 = this.f0;
            if (num4 != null) {
                kpVar.setTextColor(num4.intValue());
            } else {
                int i5 = l8c.v8;
                n9c.U(kpVar, i5, h8cVar);
                kpVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.p(true);
        }
    }

    public final void m() {
        TLRPC.UserStatus userStatus;
        boolean z;
        yx1 yx1Var = this.K;
        if (yx1Var != null) {
            this.b0 = 0;
            TLRPC.ChatFull chatFull = yx1Var.x8;
            if (chatFull != null) {
                int i = this.N;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (!(chatFull instanceof TLRPC.TL_chatFull) && (!((z = chatFull instanceof TLRPC.TL_channelFull)) || chatFull.participants_count > 200 || chatFull.participants == null)) {
                    if (!z || chatFull.participants_count <= 200) {
                        return;
                    }
                    this.b0 = chatFull.online_count;
                    return;
                }
                for (int i2 = 0; i2 < chatFull.participants.participants.size(); i2++) {
                    TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (a2 != null && (userStatus = a2.status) != null && ((userStatus.expires > currentTime || a2.id == hwc.h(i).e()) && a2.status.expires > 10000)) {
                        this.b0++;
                    }
                }
            }
        }
    }

    public final void n(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        String G;
        TLRPC.ChatParticipants chatParticipants;
        int i2;
        String S;
        int i3;
        int i4;
        int i5;
        ArrayList m;
        int i6;
        h8c h8cVar = this.h0;
        boolean[] zArr = this.V;
        kp kpVar = this.s;
        kv1 kv1Var = this.r;
        kv1 kv1Var2 = this.h;
        int i7 = this.N;
        yx1 yx1Var = this.K;
        if (yx1Var != null) {
            if (yx1Var.k4 == 6) {
                String str = yx1Var.i4.link;
                r71[] r71VarArr = r71.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User j = yx1Var.j();
            TLRPC.Chat chat = yx1Var.e;
            boolean z4 = uwc.D(j) && yx1Var.k4 == 0 && yx1Var.getMessagesController().I1().c() >= 3 && (this.y0 || pq7.f1().getInt("savedmsgschatshint", 0) < 3);
            if (((uwc.D(j) && !z4) || uwc.B(j) || ((j != null && j.id == 489000) || ((i = yx1Var.k4) != 0 && i != 8))) && yx1Var.k4 != 3) {
                if (getSubtitleTextView().getVisibility() != 8) {
                    getSubtitleTextView().setVisibility(8);
                    return;
                }
                return;
            }
            if (z4) {
                if (getSubtitleTextView().getVisibility() != 0) {
                    i6 = 0;
                    getSubtitleTextView().setVisibility(0);
                } else {
                    i6 = 0;
                }
                if (!this.y0) {
                    pq7.f1().edit().putInt("savedmsgschatshint", pq7.f1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.y0 = true;
                }
            }
            CharSequence F1 = pq7.v1(i7).F1(yx1Var.a(), yx1Var.w4, false);
            CharSequence charSequence = "";
            if (F1 != null) {
                F1 = TextUtils.replace(F1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (F1 != null && F1.length() != 0 && (!hh2.T(chat) || chat.megagroup)) {
                if (yx1Var.q8() && kv1Var2.getTag() != null) {
                    kv1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.U;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.U = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(kv1Var2, (Property<kv1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 1.0f));
                        this.U.addListener(new dc2(this, (byte) 1));
                        this.U.setDuration(180L);
                        this.U.start();
                    } else {
                        kv1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer G1 = pq7.v1(i7).G1(yx1Var.a(), yx1Var.w4);
                charSequence = (G1 == null || G1.intValue() != 5) ? F1 : u24.m(F1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (yx1Var.q8() && !yx1Var.B4) {
                    if (kv1Var2.getTag() == null) {
                        kv1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.U;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.U = null;
                        }
                        if (!z) {
                            kv1Var2.setTranslationY(cn.M(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.U = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(kv1Var2, (Property<kv1, Float>) property2, cn.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.U.addListener(new dc2(this, (byte) 0));
                            this.U.setDuration(180L);
                            this.U.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i8 = yx1Var.k4;
                if (i8 != 8) {
                    if (i8 == 3) {
                        qba I1 = yx1Var.getMessagesController().I1();
                        long l7 = yx1Var.l7();
                        ArrayList arrayList = I1.j;
                        int i9 = 0;
                        while (true) {
                            if (i9 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            pba pbaVar = (pba) arrayList.get(i9);
                            if (pbaVar.a == l7) {
                                i5 = pbaVar.e;
                                break;
                            }
                            i9++;
                        }
                        charSequence = xo6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (yx1Var.B4 && chat != null) {
                            TLRPC.TL_forumTopic g = pq7.v1(i7).m4.g(chat.id, yx1Var.c());
                            if (g != null) {
                                i3 = 1;
                                i4 = g.totalMessagesCount - 1;
                            } else {
                                i3 = 1;
                                i4 = 0;
                            }
                            if (i4 > 0) {
                                Object[] objArr = new Object[i3];
                                objArr[0] = Integer.valueOf(i4);
                                G = xo6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = xo6.a0(null, null, 2131743458, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = yx1Var.x8;
                            int i10 = this.b0;
                            if (hh2.T(chat)) {
                                if (chatFull == null || (i2 = chatFull.participants_count) == 0) {
                                    G = chat.megagroup ? chatFull == null ? xo6.M0(2131748415, null).toLowerCase() : chat.has_geo ? xo6.M0(2131748278, null).toLowerCase() : hh2.t0(chat) ? xo6.M0(2131748274, null).toLowerCase() : xo6.M0(2131748277, null).toLowerCase() : hh2.t0(chat) ? xo6.M0(2131752247, null).toLowerCase() : xo6.M0(2131752258, null).toLowerCase();
                                } else if (chat.megagroup) {
                                    G = i10 > 1 ? yz6.m(xo6.G(i2, "Members", new Object[0]), ", ", xo6.G(Math.min(i10, chatFull.participants_count), "OnlineCount", new Object[0])) : xo6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean E1 = cn.E1();
                                    int i11 = chatFull.participants_count;
                                    if (E1) {
                                        iArr[0] = i11;
                                        S = String.valueOf(i11);
                                    } else {
                                        S = xo6.S(iArr, i11);
                                    }
                                    G = chat.megagroup ? xo6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : xo6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (hh2.k0(chat)) {
                                G = xo6.M0(2131742172, null);
                            } else if (hh2.l0(chat)) {
                                G = xo6.M0(2131742178, null);
                            } else {
                                int i12 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i12 = chatParticipants.participants.size();
                                }
                                G = (i10 <= 1 || i12 == 0) ? xo6.G(i12, "Members", new Object[0]) : yz6.m(xo6.G(i12, "Members", new Object[0]), ", ", xo6.G(i10, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (j != null) {
                                TLRPC.User a2 = pq7.v1(i7).a2(Long.valueOf(j.id));
                                if (a2 != null) {
                                    j = a2;
                                }
                                if (!uwc.B(j)) {
                                    long j2 = j.id;
                                    if (j2 != 489000) {
                                        if (j2 == hwc.h(i7).e()) {
                                            charSequence = z5 ? cn.H2(xo6.M0(2131745451, null), false) : xo6.M0(2131752112, null);
                                        } else {
                                            long j3 = j.id;
                                            if (j3 == 333000 || j3 == 777000 || j3 == 42777) {
                                                z2 = false;
                                                charSequence = xo6.M0(2131745114, null);
                                            } else if (pq7.N2(j)) {
                                                charSequence = xo6.M0(2131743771, null);
                                            } else if (j.bot) {
                                                int i13 = j.bot_active_users;
                                                charSequence = i13 != 0 ? xo6.H(',', "BotUsers", i13) : uwc.e(j);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = xo6.d0(i7, j, zArr, this.i0 ? this.W : null);
                                                z3 = zArr[0];
                                            }
                                        }
                                    }
                                }
                            } else {
                                z2 = false;
                            }
                            z3 = z2;
                        }
                        charSequence = G;
                    }
                    z3 = false;
                } else if (yx1Var.m4) {
                    charSequence = xo6.M0(2131752143, null);
                    z3 = false;
                } else {
                    if (yx1Var.c() == 0) {
                        qjc qjcVar = yx1Var.getMessagesController().m4;
                        long j4 = -yx1Var.a();
                        int size = (!qjcVar.f(j4) || (m = qjcVar.m(j4)) == null) ? 0 : m.size();
                        G = size > 0 ? xo6.H(',', "Chats", size) : xo6.M0(2131752143, null);
                    } else {
                        TLRPC.TL_forumTopic g2 = pq7.v1(i7).m4.g(chat.id, yx1Var.c());
                        int i14 = g2 != null ? g2.totalMessagesCount : 0;
                        G = i14 > 0 ? xo6.G(i14, "messages", Integer.valueOf(i14)) : xo6.a0(null, null, 2131743458, px4.i(i7, chat, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.e0 = z3 ? l8c.ja : l8c.v8;
            if (this.d0 != null) {
                this.d0 = charSequence;
            } else if (kv1Var != null) {
                kv1Var.k(charSequence);
                Integer num = this.f0;
                if (num == null) {
                    n9c.W(kv1Var, this.e0, h8cVar);
                    kv1Var.setTag(Integer.valueOf(this.e0));
                } else {
                    kv1Var.setTextColor(num.intValue());
                }
            } else {
                kpVar.c(charSequence, z, true);
                Integer num2 = this.f0;
                if (num2 == null) {
                    n9c.U(kpVar, this.e0, h8cVar);
                    kpVar.setTag(Integer.valueOf(this.e0));
                } else {
                    kpVar.setTextColor(num2.intValue());
                }
            }
            a aVar = this.D0;
            if (aVar != null) {
                aVar.p(z);
            }
        }
    }

    public boolean o() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx1 yx1Var = this.K;
        if (yx1Var != null) {
            int i = this.N;
            j38.f(i).b(this, j38.V1);
            j38.e().b(this, j38.r4);
            if (yx1Var.k4 == 3) {
                j38.f(i).b(this, j38.m3);
            }
            this.c0 = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        pn pnVar = this.j0;
        if (pnVar != null) {
            pnVar.a();
        }
        pn pnVar2 = this.k0;
        if (pnVar2 != null) {
            pnVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx1 yx1Var = this.K;
        if (yx1Var != null) {
            int i = this.N;
            j38.f(i).n(this, j38.V1);
            j38.e().n(this, j38.r4);
            if (yx1Var.k4 == 3) {
                j38.f(i).n(this, j38.m3);
            }
        }
        pn pnVar = this.j0;
        if (pnVar != null) {
            pnVar.b();
        }
        pn pnVar2 = this.k0;
        if (pnVar2 != null) {
            pnVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append(this.h.getText());
        if (this.t0 != null) {
            sb.append(", ");
            sb.append(this.t0);
        }
        if (this.u0 != null) {
            sb.append(", ");
            sb.append(this.u0);
        }
        sb.append("\n");
        kv1 kv1Var = this.r;
        if (kv1Var != null) {
            sb.append(kv1Var.getText());
        } else {
            kp kpVar = this.s;
            if (kpVar != null) {
                sb.append(kpVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, xo6.M0(2131747348, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        ac2 ac2Var = this.e;
        int measuredHeight = (((currentActionBarHeight - ac2Var.getMeasuredHeight()) - 2) / 2) + (this.O ? cn.m : 0);
        int M = cn.M(this.p0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.P + 1;
        int i6 = measuredHeight + 1;
        ac2Var.layout(i5, i6, ac2Var.getMeasuredWidth() + i5, ac2Var.getMeasuredHeight() + i6);
        int i7 = this.P;
        int visibility = ac2Var.getVisibility();
        boolean z2 = this.p0;
        int M2 = i7 + cn.M(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.Q;
        p5b p5bVar = (p5b) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        kv1 kv1Var = this.h;
        if (visibility2 != 8) {
            kv1Var.layout(M2, (cn.M(1.66f) + measuredHeight) - kv1Var.getPaddingTop(), kv1Var.getMeasuredWidth() + M2, kv1Var.getPaddingBottom() + ((cn.M(1.66f) + (kv1Var.getTextHeight() + measuredHeight)) - kv1Var.getPaddingTop()));
            if (p5bVar != null) {
                p5bVar.layout(M2, cn.M(1.66f) + measuredHeight, p5bVar.getMeasuredWidth() + M2, cn.M(1.66f) + p5bVar.getTextHeight() + measuredHeight);
            }
        } else {
            kv1Var.layout(M2, (cn.M(11.0f) + measuredHeight) - kv1Var.getPaddingTop(), kv1Var.getMeasuredWidth() + M2, kv1Var.getPaddingBottom() + ((cn.M(11.0f) + (kv1Var.getTextHeight() + measuredHeight)) - kv1Var.getPaddingTop()));
            if (p5bVar != null) {
                p5bVar.layout(M2, cn.M(10.0f) + measuredHeight, p5bVar.getMeasuredWidth() + M2, cn.M(10.0f) + p5bVar.getTextHeight() + measuredHeight);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(cn.M(29.0f) + this.P, cn.M(27.33f) + measuredHeight, imageView.getMeasuredWidth() + cn.M(29.0f) + this.P, imageView.getMeasuredHeight() + cn.M(27.33f) + measuredHeight);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(cn.M(19.333f) + this.P, measuredHeight - cn.M(8.0f), imageView2.getMeasuredWidth() + cn.M(19.333f) + this.P, imageView2.getMeasuredHeight() + (measuredHeight - cn.M(8.0f)));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.layout(cn.M(28.0f) + this.P, cn.M(24.0f) + measuredHeight, imageView3.getMeasuredWidth() + cn.M(28.0f) + this.P, imageView3.getMeasuredHeight() + cn.M(24.0f) + measuredHeight);
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.layout(cn.M(28.0f) + this.P, cn.M(24.0f) + measuredHeight, imageView4.getMeasuredWidth() + cn.M(28.0f) + this.P, imageView4.getMeasuredHeight() + cn.M(24.0f) + measuredHeight);
        }
        kv1 kv1Var2 = this.r;
        if (kv1Var2 != null) {
            kv1Var2.layout(M2, M, kv1Var2.getMeasuredWidth() + M2, kv1Var2.getTextHeight() + M);
        } else {
            kp kpVar = this.s;
            if (kpVar != null) {
                kpVar.layout(M2, M, kpVar.getMeasuredWidth() + M2, kpVar.getTextHeight() + M);
            }
        }
        p5b p5bVar2 = (p5b) this.w.get();
        if (p5bVar2 != null) {
            p5bVar2.layout(M2, M, p5bVar2.getMeasuredWidth() + M2, p5bVar2.getTextHeight() + M);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        ac2 ac2Var = this.e;
        int M = size - cn.M((ac2Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        ac2Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_31);
        kv1 kv1Var = this.h;
        kv1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        kp kpVar = this.s;
        kv1 kv1Var2 = this.r;
        if (kv1Var2 != null) {
            kv1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_31));
        } else if (kpVar != null) {
            kpVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_31));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(cn.M(14.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(14.0f), TLObject.FLAG_30));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(cn.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(34.0f), TLObject.FLAG_30));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i3 = this.S;
        AtomicReference atomicReference = this.n;
        if (i3 != -1 && i3 != size && i3 > size) {
            this.T = i3;
            View view = (p5b) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            p5b p5bVar = new p5b(getContext());
            atomicReference.set(p5bVar);
            int i4 = l8c.u8;
            h8c h8cVar = this.h0;
            n9c.W(p5bVar, i4, h8cVar);
            p5bVar.setTextSizePx(cn.M(this.p0 ? 17.5f : 18.0f));
            p5bVar.setGravity(3);
            p5bVar.setTypeface(cn.o());
            p5bVar.setLeftDrawableTopPadding(-cn.M(1.3f));
            p5bVar.i(kv1Var.getRightDrawable());
            p5bVar.j(kv1Var.getRightDrawable2());
            p5bVar.setRightDrawableOutside(kv1Var.getRightDrawableOutside());
            p5bVar.setLeftDrawable(kv1Var.getLeftDrawable());
            p5bVar.l(kv1Var.getText(), false);
            ViewPropertyAnimator duration = p5bVar.animate().alpha(0.0f).setDuration(350L);
            m93 m93Var = m93.h;
            duration.setInterpolator(m93Var).withEndAction(new wb2(this, (byte) 0)).start();
            addView(p5bVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (p5b) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            p5b p5bVar2 = new p5b(getContext());
            atomicReference2.set(p5bVar2);
            int i5 = l8c.v8;
            n9c.W(p5bVar2, i5, h8cVar);
            p5bVar2.setTag(Integer.valueOf(i5));
            p5bVar2.setTextSizePx(cn.M(this.p0 ? 13.5f : 14.0f));
            p5bVar2.setGravity(3);
            if (kv1Var2 != null) {
                p5bVar2.l(kv1Var2.getText(), false);
            } else if (kpVar != null) {
                p5bVar2.l(kpVar.getText(), false);
            }
            p5bVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(m93Var).withEndAction(new wb2(this, (byte) 1)).start();
            addView(p5bVar2);
            setClipChildren(false);
        }
        p5b p5bVar3 = (p5b) atomicReference.get();
        if (p5bVar3 != null) {
            p5bVar3.measure(j19.g((ac2Var.getVisibility() == 0 ? 54 : 0) + 16, this.T, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), TLObject.FLAG_31));
        }
        this.S = size;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        v71 v71Var = this.l0;
        wb2 wb2Var = this.m0;
        if (action == 0 && a()) {
            this.n0 = true;
            v71Var.c(true);
            cn.r(wb2Var);
            cn.h3(wb2Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.n0) {
            v71Var.c(false);
            this.n0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            cn.r(wb2Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.D0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        le0 le0Var = this.M;
        le0Var.p(chat);
        ac2 ac2Var = this.e;
        if (ac2Var != null) {
            ac2Var.g(chat, le0Var);
            ac2Var.setRoundRadius(cn.M(hh2.c0(chat) ? (chat == null || !pq7.v1(hwc.w0).R1().J(-chat.id)) ? 16.0f : 11.0f : 21.0f));
        }
    }

    public void setCommunityItemVisible(boolean z) {
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.setVisibility((!z || this.f) ? 8 : 0);
        }
    }

    public void setLeftPadding(int i) {
        this.P = i;
    }

    public void setOccupyStatusBar(boolean z) {
        this.O = z;
    }

    public void setOverrideSubtitleColor(Integer num) {
        this.f0 = num;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.l0.c(z);
    }

    public void setRightAvatarPadding(int i) {
        this.Q = i;
    }

    public void setStoriesForceState(Integer num) {
        this.c = num;
    }

    public void setSubtitle(CharSequence charSequence) {
        if (this.d0 == null) {
            kv1 kv1Var = this.r;
            if (kv1Var != null) {
                kv1Var.k(charSequence);
            } else {
                kp kpVar = this.s;
                if (kpVar != null) {
                    kpVar.setText(charSequence);
                }
            }
        } else {
            this.d0 = charSequence;
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.p(true);
        }
    }

    public void setTitle(CharSequence charSequence) {
        h(charSequence, false, false, false, false, false, null, false);
    }

    public void setUserAvatar(TLRPC.User user) {
        k(user, false);
    }

    @Override // e8c
    public final void updateColors() {
        slb slbVar = this.R;
        h8c h8cVar = this.h0;
        if (slbVar != null) {
            slbVar.b(l8c.u0(l8c.ja, h8cVar));
        }
        Drawable drawable = this.v0;
        if (drawable != null) {
            int u0 = l8c.u0(l8c.ii, h8cVar);
            PorterDuffColorFilter porterDuffColorFilter = this.z0;
            if (porterDuffColorFilter == null || u0 != this.B0) {
                this.B0 = u0;
                porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        pn pnVar = this.k0;
        if (pnVar != null) {
            pnVar.k(Integer.valueOf(l8c.u0(l8c.ii, h8cVar)));
        }
        pn pnVar2 = this.j0;
        if (pnVar2 != null) {
            pnVar2.k(Integer.valueOf(l8c.u0(l8c.ii, h8cVar)));
        }
        Drawable drawable2 = this.w0;
        if (drawable2 != null) {
            int u02 = l8c.u0(l8c.ii, h8cVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.z0;
            if (porterDuffColorFilter2 == null || u02 != this.B0) {
                this.B0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.x0 != null) {
            int u03 = l8c.u0(l8c.ji, h8cVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.A0;
            if (porterDuffColorFilter3 == null || u03 != this.C0) {
                this.C0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.A0 = porterDuffColorFilter3;
            }
            this.x0.setColorFilter(porterDuffColorFilter3);
        }
        kv1 kv1Var = this.h;
        if (kv1Var != null) {
            try {
                if (kv1Var.getRightDrawable2() instanceof cca) {
                    cca ccaVar = (cca) kv1Var.getRightDrawable2();
                    ccaVar.b(l8c.u0(ccaVar.f == 2 ? l8c.j7 : l8c.v8, h8cVar));
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        invalidate();
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        ImageView imageView;
        if (i != 0 || (imageView = this.x) == null) {
            return;
        }
        imageView.setAlpha(f);
        float f3 = 0.85f * f;
        imageView.setScaleX(f3);
        imageView.setScaleY(f3);
        imageView.setVisibility(f > 0.0f ? 0 : 8);
    }

    public void f() {
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
