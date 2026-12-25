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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class cc2 extends FrameLayout implements fg4, r28, w6c {
    public PorterDuffColorFilter A0;
    public int B0;
    public int C0;
    public a D0;
    public final ImageView H;
    public final ImageView I;
    public final hcc J;
    public final wx1 K;
    public final tkb[] L;
    public final le0 M;
    public final int N;
    public boolean O;
    public int P;
    public int Q;
    public tkb R;
    public int S;
    public int T;
    public AnimatorSet U;
    public final boolean[] V;
    public final boolean[] W;
    public final ep0 a;
    public final boolean a0;
    public boolean b;
    public int b0;
    public Integer c;
    public int c0;
    public final byte d;
    public CharSequence d0;
    public final yb2 e;
    public int e0;
    public final boolean f;
    public Integer f0;
    public final s0b g0;
    public final iv1 h;
    public final z6c h0;
    public boolean i0;
    public final pn j0;
    public final pn k0;
    public final t71 l0;
    public final ub2 m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final iv1 r;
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
    public cc2(Context context, e eVar, boolean z, z6c z6cVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        TLRPC.Chat chat;
        int i3;
        tkb[] tkbVarArr;
        int i4;
        k93 k93Var = k93.h;
        this.a = new ep0(0, this, k93Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        tkb[] tkbVarArr2 = new tkb[6];
        this.L = tkbVarArr2;
        this.M = new le0((z6c) null);
        this.N = yuc.w0;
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
        this.l0 = new t71(this);
        this.m0 = new ub2(this, (byte) 2);
        this.r0 = false;
        this.s0 = false;
        this.t0 = null;
        this.u0 = null;
        this.h0 = z6cVar;
        boolean z3 = eVar instanceof wx1;
        if (z3) {
            this.K = (wx1) eVar;
        }
        wx1 wx1Var = this.K;
        boolean z4 = wx1Var != null && ((i4 = wx1Var.k4) == 0 || i4 == 8) && !lvc.B(wx1Var.j()) && (this.K.j() == null || this.K.j().id != 489000);
        yb2 yb2Var = new yb2(this, context, eVar, z4, z6cVar);
        this.e = yb2Var;
        if (z3 || (eVar instanceof gjc)) {
            wx1 wx1Var2 = this.K;
            if (wx1Var2 == null || ((i = wx1Var2.k4) != 5 && i != 9 && i != 6 && i != 8 && !lvc.w(wx1Var2.f))) {
                this.g0 = new s0b(eVar);
            }
            wx1 wx1Var3 = this.K;
            if (wx1Var3 != null) {
                if (wx1Var3.r8()) {
                    wx1 wx1Var4 = this.K;
                    if (wx1Var4.q4 != null) {
                    }
                    z2 = true;
                    this.f = z2;
                    if (z2) {
                        yb2Var.setVisibility(8);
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
        yb2Var.setContentDescription(uo6.M0(2131754793, null));
        yb2Var.setRoundRadius(cn.M(21.0f));
        addView(yb2Var);
        if (z4) {
            wx1 wx1Var5 = this.K;
            TLRPC.Chat chat2 = wx1Var5 != null ? wx1Var5.e : null;
            if (chat2 != null && chat2.linked_community_id != 0) {
                slf.b(yb2Var, 0.05f, 1.2f);
            }
            final byte b = 0;
            yb2Var.setOnClickListener(new View.OnClickListener(this) { // from class: wb2
                public final /* synthetic */ cc2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    cc2 cc2Var = this.b;
                    switch (b2) {
                        case 0:
                            if (!cc2Var.d()) {
                                cc2Var.e(true, false);
                                break;
                            }
                            break;
                        default:
                            cc2Var.e(false, false);
                            break;
                    }
                }
            });
        }
        iv1 iv1Var = new iv1(context, atomicReference);
        this.h = iv1Var;
        iv1Var.setEllipsizeByGradient(true);
        f8c.W(iv1Var, d7c.u8, z6cVar);
        iv1Var.setTextSize(18);
        iv1Var.setGravity(3);
        iv1Var.setTypeface(cn.o());
        iv1Var.setLeftDrawableTopPadding(-cn.M(1.3f));
        iv1Var.setCanHideRightDrawable(false);
        iv1Var.setRightDrawableOutside(true);
        iv1Var.setPadding(0, cn.M(6.0f), 0, cn.M(12.0f));
        addView(iv1Var);
        if (o()) {
            kp kpVar = new kp(context, true, true, true);
            this.s = kpVar;
            kpVar.b(0.3f, 320L, k93Var);
            kpVar.setEllipsizeByGradient(true);
            int i6 = d7c.v8;
            f8c.U(kpVar, i6, z6cVar);
            kpVar.setTag(Integer.valueOf(i6));
            kpVar.setTextSize(cn.M(14.0f));
            kpVar.setGravity(3);
            kpVar.setPadding(0, 0, cn.M(10.0f), 0);
            kpVar.setTranslationY(-cn.M(1.0f));
            addView(kpVar);
        } else {
            iv1 iv1Var2 = new iv1(context, atomicReference2);
            this.r = iv1Var2;
            iv1Var2.setEllipsizeByGradient(true);
            int i7 = d7c.v8;
            f8c.W(iv1Var2, i7, z6cVar);
            iv1Var2.setTag(Integer.valueOf(i7));
            iv1Var2.setTextSize(14);
            iv1Var2.setGravity(3);
            iv1Var2.setPadding(0, 0, cn.M(10.0f), 0);
            addView(iv1Var2);
        }
        if (this.K != null) {
            ImageView imageView = new ImageView(context);
            this.y = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setVisibility(8);
            imageView.setImageDrawable(new tn0());
            addView(imageView);
            ImageView imageView2 = new ImageView(context);
            this.x = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setVisibility(8);
            hcc hccVar = new hcc(context, z6cVar);
            this.J = hccVar;
            imageView2.setImageDrawable(hccVar);
            hccVar.k = true;
            hccVar.b.setColor(0);
            addView(imageView2);
            this.a0 = z;
            imageView2.setOnClickListener(new te1((Object) this, (Object) z6cVar, (byte) 13));
            if (z) {
                imageView2.setContentDescription(uo6.M0(2131745065, null));
            } else {
                imageView2.setContentDescription(uo6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.H = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            f8c.s(imageView3, d7c.m8, z6cVar, PorterDuff.Mode.SRC_IN);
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
        wx1 wx1Var6 = this.K;
        if (wx1Var6 != null && ((i2 = wx1Var6.k4) == 0 || i2 == 8 || i2 == 3)) {
            if (wx1Var6.r8()) {
                wx1 wx1Var7 = this.K;
                if (!wx1Var7.B4) {
                }
            }
            if (!lvc.B(this.K.j()) && (this.K.j() == null || this.K.j().id != 489000)) {
                r7 = 1;
                final char c = 1 == true ? 1 : 0;
                setOnClickListener(new View.OnClickListener(this) { // from class: wb2
                    public final /* synthetic */ cc2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = c;
                        cc2 cc2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!cc2Var.d()) {
                                    cc2Var.e(true, false);
                                    break;
                                }
                                break;
                            default:
                                cc2Var.e(false, false);
                                break;
                        }
                    }
                });
                chat = this.K.e;
                tkbVarArr2[0] = new wrc(r7);
                tkbVarArr2[r7] = new vl2(r7);
                tkbVarArr2[2] = new spa(r7);
                tkbVarArr2[3] = new qw8(z6cVar, false);
                tkbVarArr2[4] = new p3a(r7);
                tkbVarArr2[5] = new vl2();
                i3 = 0;
                while (true) {
                    tkbVarArr = this.L;
                    if (i3 < tkbVarArr.length) {
                        break;
                    }
                    tkbVarArr[i3].c(chat != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            chat = this.K.e;
            tkbVarArr2[0] = new wrc(r7);
            tkbVarArr2[r7] = new vl2(r7);
            tkbVarArr2[2] = new spa(r7);
            tkbVarArr2[3] = new qw8(z6cVar, false);
            tkbVarArr2[4] = new p3a(r7);
            tkbVarArr2[5] = new vl2();
            i3 = 0;
            while (true) {
                tkbVarArr = this.L;
                if (i3 < tkbVarArr.length) {
                }
                tkbVarArr[i3].c(chat != null ? r7 : false);
                i3++;
            }
        }
        this.j0 = new pn(cn.M(24.0f), this.h);
        this.k0 = new pn(cn.M(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        wx1 wx1Var = this.K;
        iv1 iv1Var = this.r;
        if (iv1Var != null) {
            int i = 0;
            tkb[] tkbVarArr = this.L;
            if (!z) {
                this.R = null;
                iv1Var.setLeftDrawable((Drawable) null);
                iv1Var.g(null, null);
                while (i < tkbVarArr.length) {
                    tkb tkbVar = tkbVarArr[i];
                    if (tkbVar != null) {
                        tkbVar.e();
                    }
                    i++;
                }
                return;
            }
            try {
                int intValue = cq7.w1(this.N).H1(wx1Var.a(), wx1Var.w4).intValue();
                tkb tkbVar2 = tkbVarArr[intValue];
                if (tkbVar2 != null) {
                    z6c z6cVar = this.h0;
                    if (intValue == 5) {
                        iv1Var.g(tkbVar2, "**oo**");
                        tkbVarArr[intValue].b(d7c.u0(d7c.ja, z6cVar));
                        iv1Var.setLeftDrawable((Drawable) null);
                    } else {
                        iv1Var.g(null, null);
                        tkbVarArr[intValue].b(d7c.u0(d7c.ja, z6cVar));
                        iv1Var.setLeftDrawable(tkbVarArr[intValue]);
                    }
                    this.R = tkbVarArr[intValue];
                    while (i < tkbVarArr.length) {
                        tkb tkbVar3 = tkbVarArr[i];
                        if (tkbVar3 != null) {
                            if (i == intValue) {
                                tkbVar3.d();
                            } else {
                                tkbVar3.e();
                            }
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public boolean a() {
        return false;
    }

    public final void b() {
        TLRPC.User user;
        int M;
        wx1 wx1Var = this.K;
        if (wx1Var != null) {
            TLRPC.User j = wx1Var.j();
            TLRPC.Chat chat = wx1Var.e;
            if (wx1Var.k4 == 3) {
                long l7 = wx1Var.l7();
                if (l7 >= 0) {
                    user = wx1Var.getMessagesController().b2(Long.valueOf(l7));
                    chat = null;
                } else {
                    chat = wx1Var.getMessagesController().O0(Long.valueOf(-l7));
                    user = null;
                }
            } else {
                user = j;
            }
            le0 le0Var = this.M;
            yb2 yb2Var = this.e;
            if (user == null) {
                if (!fh2.p0(chat)) {
                    if (chat != null) {
                        le0Var.p = 1.0f;
                        le0Var.p(chat);
                        if (yb2Var != null) {
                            yb2Var.setAnimatedEmojiDrawable(null);
                            yb2Var.g(chat, le0Var);
                            if (chat.forum) {
                                M = cn.M(cq7.w1(yuc.w0).S1().J(-chat.id) ? 11.0f : 16.0f);
                            } else {
                                M = cn.M(21.0f);
                            }
                            yb2Var.setRoundRadius(M);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long c = wx1Var.c();
                int i = this.N;
                if (!fh2.A(i, chat, 24) || c == 0) {
                    yb2Var.setAnimatedEmojiDrawable(null);
                    nx4.n(i, chat, le0Var, yb2Var);
                } else if (c > 0) {
                    TLRPC.User b2 = wx1Var.getMessagesController().b2(Long.valueOf(c));
                    le0Var.q(b2);
                    yb2Var.setAnimatedEmojiDrawable(null);
                    yb2Var.g(b2, le0Var);
                } else {
                    TLRPC.Chat O0 = wx1Var.getMessagesController().O0(Long.valueOf(-c));
                    le0Var.p(O0);
                    yb2Var.setAnimatedEmojiDrawable(null);
                    yb2Var.g(O0, le0Var);
                }
                yb2Var.setRoundRadius(cn.M(21.0f));
                return;
            }
            le0Var.q(user);
            if (lvc.B(user)) {
                le0Var.p = 0.8f;
                le0Var.f(12);
                if (yb2Var != null) {
                    yb2Var.setAnimatedEmojiDrawable(null);
                    yb2Var.m(null, null, le0Var, user);
                    return;
                }
                return;
            }
            if (lvc.u(user)) {
                le0Var.p = 0.8f;
                le0Var.f(21);
                if (yb2Var != null) {
                    yb2Var.setAnimatedEmojiDrawable(null);
                    yb2Var.m(null, null, le0Var, user);
                    return;
                }
                return;
            }
            if (lvc.D(user) && wx1Var.k4 == 3) {
                le0Var.p = 0.8f;
                le0Var.f(22);
                if (yb2Var != null) {
                    yb2Var.setAnimatedEmojiDrawable(null);
                    yb2Var.m(null, null, le0Var, user);
                    return;
                }
                return;
            }
            if (!lvc.D(user)) {
                le0Var.p = 1.0f;
                if (yb2Var != null) {
                    yb2Var.setAnimatedEmojiDrawable(null);
                    yb2Var.a.U(user, le0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            le0Var.p = 0.8f;
            le0Var.f(1);
            if (yb2Var != null) {
                yb2Var.setAnimatedEmojiDrawable(null);
                yb2Var.m(null, null, le0Var, user);
            }
        }
    }

    public final pn c(long j) {
        if (j == 0) {
            return null;
        }
        pn pnVar = this.k0;
        pnVar.j(j, false);
        pnVar.k(Integer.valueOf(d7c.u0(d7c.ii, this.h0)));
        int M = cn.M(1.0f);
        pnVar.M = 0;
        pnVar.N = M;
        return pnVar;
    }

    public boolean d() {
        return false;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.V1) {
            int connectionState = ConnectionsManager.getInstance(this.N).getConnectionState();
            if (this.c0 != connectionState) {
                this.c0 = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != v28.r4) {
            if (i == v28.m3) {
                n(true);
            }
        } else {
            iv1 iv1Var = this.h;
            if (iv1Var != null) {
                iv1Var.invalidate();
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
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - cn.O(0.33f), imageView.getScaleX() * cn.O(12.0f), d7c.ym);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * cn.O(7.66f), d7c.ym);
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
        wx1 wx1Var;
        TLRPC.Chat chat;
        ImageReceiver imageReceiver;
        String str;
        sz5 z4;
        long j;
        a32 a32Var;
        Drawable s;
        TLRPC.User b2;
        yb2 yb2Var = this.e;
        if (z) {
            if (!cn.S1()) {
                Point point = cn.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            wx1Var = this.K;
            TLRPC.User j2 = wx1Var.j();
            chat = wx1Var.e;
            boolean z5 = chat == null && chat.monoforum;
            if (chat != null && chat.monoforum) {
                chat = wx1Var.getMessagesController().O0(Long.valueOf(chat.linked_monoforum_id));
                if (chat != null) {
                    return;
                }
                if (wx1Var.q7() != 0 && (b2 = wx1Var.getMessagesController().b2(Long.valueOf(wx1Var.q7()))) != null) {
                    chat = null;
                    j2 = b2;
                }
            }
            imageReceiver = yb2Var.getImageReceiver();
            str = imageReceiver.U;
            z4 = sz5.z();
            if (str != null && !z4.F(str, false)) {
                s = imageReceiver.s();
                if ((s instanceof BitmapDrawable) && !(s instanceof ho)) {
                    z4.L((BitmapDrawable) s, str, false);
                }
            }
            if (!wx1Var.z4) {
                if (chat != null) {
                    wx1Var.presentFragment(ProfileActivity.m3(-chat.id), z2);
                    return;
                }
                return;
            }
            s0b s0bVar = this.g0;
            if (j2 == null) {
                boolean z6 = z3;
                if (chat != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (wx1Var.k4 == 3) {
                        bundle.putLong("topic_id", wx1Var.l7());
                    } else if (wx1Var.B4) {
                        bundle.putLong("topic_id", wx1Var.q4.i1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, s0bVar);
                    if (!z5) {
                        profileActivity.O3(wx1Var.x8);
                    }
                    profileActivity.V3(z6 ? 2 : 1);
                    wx1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (j2.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (lvc.D(j2)) {
                    e eVar = s0bVar.x;
                    int[] iArr = s0bVar.c;
                    int i = 0;
                    while (true) {
                        if (i < iArr.length) {
                            if (iArr[i] > 0) {
                                break;
                            } else {
                                i++;
                            }
                        } else if (!s0bVar.f && (eVar == null || s0bVar.r != eVar.getUserConfig().e() || s0bVar.s != 0 || !eVar.getMessagesController().J1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", wx1Var.a());
                    if (wx1Var.k4 == 3) {
                        bundle2.putLong("topic_id", wx1Var.l7());
                    }
                    qz6 qz6Var = new qz6(bundle2, s0bVar);
                    qz6Var.c = wx1Var.x8;
                    wx1Var.presentFragment(qz6Var, z2);
                    return;
                }
                if (wx1Var.k4 != 0 || z5 || lvc.w(j2)) {
                    j = 0;
                } else {
                    j = 0;
                    mu0 m0 = mu0.m0(wx1Var.getCurrentAccount(), j2.id);
                    if (m0 != null) {
                        wx1Var.presentFragment(m0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (wx1Var.k4 == 3) {
                    long l7 = wx1Var.l7();
                    bundle2.putBoolean("saved", true);
                    if (l7 >= j) {
                        bundle2.putLong("user_id", l7);
                    } else {
                        bundle2.putLong("chat_id", -l7);
                    }
                } else {
                    bundle2.putLong("user_id", j2.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", wx1Var.a());
                    }
                }
                if (lvc.w(j2)) {
                    bundle2.putLong("topic_id", wx1Var.c());
                }
                m7 m7Var = wx1Var.d2;
                bundle2.putBoolean("reportSpam", (m7Var == null || (a32Var = wx1Var.f1) == null || !a32Var.d(m7Var) || wx1Var.g2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", d7c.u0(d7c.m8, this.h0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, s0bVar);
                if (!z5) {
                    profileActivity2.W3(wx1Var.y8, wx1Var.z8, wx1Var.A8);
                }
                profileActivity2.V3(z7 ? 2 : 1);
                wx1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        wx1Var = this.K;
        TLRPC.User j22 = wx1Var.j();
        chat = wx1Var.e;
        if (chat == null) {
        }
        if (chat != null) {
            chat = wx1Var.getMessagesController().O0(Long.valueOf(chat.linked_monoforum_id));
            if (chat != null) {
            }
        }
        imageReceiver = yb2Var.getImageReceiver();
        str = imageReceiver.U;
        z4 = sz5.z();
        if (str != null) {
            s = imageReceiver.s();
            if (s instanceof BitmapDrawable) {
                z4.L((BitmapDrawable) s, str, false);
            }
        }
        if (!wx1Var.z4) {
        }
    }

    public final void g(int i, boolean z) {
        hcc hccVar = this.J;
        if (hccVar != null) {
            boolean z2 = this.q0;
            if (i != 0 || this.a0) {
                ep0 ep0Var = this.a;
                if (z2) {
                    ep0Var.a(false, z);
                } else {
                    ep0Var.a(true, z);
                    hccVar.b(i);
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

    public s0b getSharedMediaPreloader() {
        return this.g0;
    }

    public TextPaint getSubtitlePaint() {
        iv1 iv1Var = this.r;
        return iv1Var != null ? iv1Var.getTextPaint() : this.s.getPaint();
    }

    public View getSubtitleTextView() {
        iv1 iv1Var = this.r;
        if (iv1Var != null) {
            return iv1Var;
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

    public q4b getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        iv1 iv1Var = this.h;
        float max = iv1Var != null ? Math.max(0.0f, iv1Var.getExactWidthIncludeDrawables()) : 0.0f;
        iv1 iv1Var2 = this.r;
        if (iv1Var2 != null) {
            max = Math.max(max, iv1Var2.getExactWidthIncludeDrawables());
        }
        yb2 yb2Var = this.e;
        return (int) (max + ((yb2Var == null || yb2Var.getVisibility() != 0) ? cn.M(34.0f) : cn.M(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        if (charSequence != null) {
            charSequence = s24.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.s0 = false;
        if (z || z2 || z3) {
            this.s0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof cba) || ((cba) this.h.getRightDrawable2()).f != i) {
                cba cbaVar = new cba(i);
                cbaVar.b(d7c.u0(i == 2 ? d7c.j7 : d7c.v8, this.h0));
                this.h.j(cbaVar);
                this.u0 = uo6.M0(i == 2 ? 2131744799 : 2131745424, null);
                this.r0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.w0 = mutate;
            int i2 = d7c.ii;
            z6c z6cVar = this.h0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            f8c.x(this, mutate, i2, z6cVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.x0 = mutate2;
            f8c.x(this, mutate2, d7c.ji, this.h0, mode);
            this.h.j(new qr2(this.w0, this.x0));
            this.r0 = true;
            this.u0 = uo6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof cba) {
            this.h.j(null);
            this.r0 = false;
            this.u0 = null;
        }
        if (z5 || im3.f(emojiStatus) != 0) {
            if ((this.h.getRightDrawable() instanceof qn) && (((qn) this.h.getRightDrawable()).a instanceof rn)) {
                ((rn) ((qn) this.h.getRightDrawable()).a).o(this.h);
            }
            if (im3.f(emojiStatus) != 0) {
                this.j0.j(im3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.v0 = mutate3;
                f8c.x(this, mutate3, d7c.ii, this.h0, PorterDuff.Mode.MULTIPLY);
                this.j0.g(this.v0, z6);
            } else {
                this.j0.g(null, z6);
            }
            this.j0.k(Integer.valueOf(d7c.u0(d7c.ii, this.h0)));
            this.h.i(this.j0);
            this.r0 = false;
            this.t0 = uo6.M0(2131754797, null);
        } else {
            this.h.i(null);
            this.t0 = null;
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(z6);
        }
    }

    public final void i(int i, int i2) {
        iv1 iv1Var = this.h;
        f8c.q(iv1Var);
        iv1 iv1Var2 = this.r;
        f8c.q(iv1Var2);
        iv1Var.setTextColor(i);
        iv1Var2.setTextColor(i2);
        iv1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        iv1 iv1Var = this.h;
        iv1Var.setLeftDrawable(drawable);
        if (!this.r0 && !this.s0) {
            if (drawable2 != null) {
                this.u0 = uo6.M0(2131747466, null);
            } else {
                this.u0 = null;
            }
            iv1Var.j(drawable2);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        le0 le0Var = this.M;
        le0Var.q(user);
        boolean B = lvc.B(user);
        yb2 yb2Var = this.e;
        if (B) {
            le0Var.f(12);
            le0Var.p = 0.8f;
            if (yb2Var != null) {
                yb2Var.m(null, null, le0Var, user);
                return;
            }
            return;
        }
        if (lvc.u(user)) {
            le0Var.f(21);
            le0Var.p = 0.8f;
            if (yb2Var != null) {
                yb2Var.m(null, null, le0Var, user);
                return;
            }
            return;
        }
        if (!lvc.D(user) || z) {
            le0Var.p = 1.0f;
            if (yb2Var != null) {
                yb2Var.g(user, le0Var);
                return;
            }
            return;
        }
        le0Var.f(1);
        le0Var.p = 0.8f;
        if (yb2Var != null) {
            yb2Var.m(null, null, le0Var, user);
        }
    }

    public final void l() {
        int i = this.c0;
        String M0 = i == 2 ? uo6.M0(2131742657, null) : i == 1 ? uo6.M0(2131751732, null) : i == 5 ? uo6.M0(2131743259, null) : i == 4 ? uo6.M0(2131751730, null) : null;
        z6c z6cVar = this.h0;
        kp kpVar = this.s;
        iv1 iv1Var = this.r;
        if (M0 == null) {
            CharSequence charSequence = this.d0;
            if (charSequence != null) {
                if (iv1Var != null) {
                    iv1Var.k(charSequence);
                    this.d0 = null;
                    Integer num = this.f0;
                    if (num != null) {
                        iv1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.e0;
                        if (i2 >= 0) {
                            f8c.W(iv1Var, i2, z6cVar);
                            iv1Var.setTag(Integer.valueOf(this.e0));
                        }
                    }
                } else if (kpVar != null) {
                    kpVar.c(charSequence, !uo6.a0, true);
                    this.d0 = null;
                    Integer num2 = this.f0;
                    if (num2 != null) {
                        kpVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.e0;
                        if (i3 >= 0) {
                            f8c.U(kpVar, i3, z6cVar);
                            kpVar.setTag(Integer.valueOf(this.e0));
                        }
                    }
                }
            }
        } else if (iv1Var != null) {
            if (this.d0 == null) {
                this.d0 = iv1Var.getText();
            }
            iv1Var.k(M0);
            Integer num3 = this.f0;
            if (num3 != null) {
                iv1Var.setTextColor(num3.intValue());
            } else {
                int i4 = d7c.v8;
                f8c.W(iv1Var, i4, z6cVar);
                iv1Var.setTag(Integer.valueOf(i4));
            }
        } else if (kpVar != null) {
            if (this.d0 == null) {
                this.d0 = kpVar.getText();
            }
            kpVar.c(M0, !uo6.a0, true);
            Integer num4 = this.f0;
            if (num4 != null) {
                kpVar.setTextColor(num4.intValue());
            } else {
                int i5 = d7c.v8;
                f8c.U(kpVar, i5, z6cVar);
                kpVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void m() {
        TLRPC.UserStatus userStatus;
        boolean z;
        wx1 wx1Var = this.K;
        if (wx1Var != null) {
            this.b0 = 0;
            TLRPC.ChatFull chatFull = wx1Var.x8;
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
                    TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (b2 != null && (userStatus = b2.status) != null && ((userStatus.expires > currentTime || b2.id == yuc.h(i).e()) && b2.status.expires > 10000)) {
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
        z6c z6cVar = this.h0;
        boolean[] zArr = this.V;
        kp kpVar = this.s;
        iv1 iv1Var = this.r;
        iv1 iv1Var2 = this.h;
        int i7 = this.N;
        wx1 wx1Var = this.K;
        if (wx1Var != null) {
            if (wx1Var.k4 == 6) {
                String str = wx1Var.i4.link;
                p71[] p71VarArr = p71.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User j = wx1Var.j();
            TLRPC.Chat chat = wx1Var.e;
            boolean z4 = lvc.D(j) && wx1Var.k4 == 0 && wx1Var.getMessagesController().J1().c() >= 3 && (this.y0 || cq7.g1().getInt("savedmsgschatshint", 0) < 3);
            if (((lvc.D(j) && !z4) || lvc.B(j) || ((j != null && j.id == 489000) || ((i = wx1Var.k4) != 0 && i != 8))) && wx1Var.k4 != 3) {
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
                    cq7.g1().edit().putInt("savedmsgschatshint", cq7.g1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.y0 = true;
                }
            }
            CharSequence G1 = cq7.w1(i7).G1(wx1Var.a(), wx1Var.w4, false);
            CharSequence charSequence = "";
            if (G1 != null) {
                G1 = TextUtils.replace(G1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (G1 != null && G1.length() != 0 && (!fh2.T(chat) || chat.megagroup)) {
                if (wx1Var.r8() && iv1Var2.getTag() != null) {
                    iv1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.U;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.U = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(iv1Var2, (Property<iv1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 1.0f));
                        this.U.addListener(new bc2(this, (byte) 1));
                        this.U.setDuration(180L);
                        this.U.start();
                    } else {
                        iv1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer H1 = cq7.w1(i7).H1(wx1Var.a(), wx1Var.w4);
                charSequence = (H1 == null || H1.intValue() != 5) ? G1 : s24.m(G1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (wx1Var.r8() && !wx1Var.B4) {
                    if (iv1Var2.getTag() == null) {
                        iv1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.U;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.U = null;
                        }
                        if (!z) {
                            iv1Var2.setTranslationY(cn.M(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.U = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(iv1Var2, (Property<iv1, Float>) property2, cn.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.U.addListener(new bc2(this, (byte) 0));
                            this.U.setDuration(180L);
                            this.U.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i8 = wx1Var.k4;
                if (i8 != 8) {
                    if (i8 == 3) {
                        qaa J1 = wx1Var.getMessagesController().J1();
                        long l7 = wx1Var.l7();
                        ArrayList arrayList = J1.j;
                        int i9 = 0;
                        while (true) {
                            if (i9 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            paa paaVar = (paa) arrayList.get(i9);
                            if (paaVar.a == l7) {
                                i5 = paaVar.e;
                                break;
                            }
                            i9++;
                        }
                        charSequence = uo6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (wx1Var.B4 && chat != null) {
                            TLRPC.TL_forumTopic g = cq7.w1(i7).m4.g(chat.id, wx1Var.c());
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
                                G = uo6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = uo6.a0(null, null, 2131743461, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = wx1Var.x8;
                            int i10 = this.b0;
                            if (fh2.T(chat)) {
                                if (chatFull == null || (i2 = chatFull.participants_count) == 0) {
                                    G = chat.megagroup ? chatFull == null ? uo6.M0(2131748418, null).toLowerCase() : chat.has_geo ? uo6.M0(2131748281, null).toLowerCase() : fh2.t0(chat) ? uo6.M0(2131748277, null).toLowerCase() : uo6.M0(2131748280, null).toLowerCase() : fh2.t0(chat) ? uo6.M0(2131752247, null).toLowerCase() : uo6.M0(2131752258, null).toLowerCase();
                                } else if (chat.megagroup) {
                                    G = i10 > 1 ? jz6.n(uo6.G(i2, "Members", new Object[0]), ", ", uo6.G(Math.min(i10, chatFull.participants_count), "OnlineCount", new Object[0])) : uo6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean E1 = cn.E1();
                                    int i11 = chatFull.participants_count;
                                    if (E1) {
                                        iArr[0] = i11;
                                        S = String.valueOf(i11);
                                    } else {
                                        S = uo6.S(iArr, i11);
                                    }
                                    G = chat.megagroup ? uo6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : uo6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (fh2.k0(chat)) {
                                G = uo6.M0(2131742175, null);
                            } else if (fh2.l0(chat)) {
                                G = uo6.M0(2131742181, null);
                            } else {
                                int i12 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i12 = chatParticipants.participants.size();
                                }
                                G = (i10 <= 1 || i12 == 0) ? uo6.G(i12, "Members", new Object[0]) : jz6.n(uo6.G(i12, "Members", new Object[0]), ", ", uo6.G(i10, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (j != null) {
                                TLRPC.User b2 = cq7.w1(i7).b2(Long.valueOf(j.id));
                                if (b2 != null) {
                                    j = b2;
                                }
                                if (!lvc.B(j)) {
                                    long j2 = j.id;
                                    if (j2 != 489000) {
                                        if (j2 == yuc.h(i7).e()) {
                                            charSequence = z5 ? cn.H2(uo6.M0(2131745454, null), false) : uo6.M0(2131752112, null);
                                        } else {
                                            long j3 = j.id;
                                            if (j3 == 333000 || j3 == 777000 || j3 == 42777) {
                                                z2 = false;
                                                charSequence = uo6.M0(2131745117, null);
                                            } else if (cq7.O2(j)) {
                                                charSequence = uo6.M0(2131743774, null);
                                            } else if (j.bot) {
                                                int i13 = j.bot_active_users;
                                                charSequence = i13 != 0 ? uo6.H(',', "BotUsers", i13) : lvc.e(j);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = uo6.d0(i7, j, zArr, this.i0 ? this.W : null);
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
                } else if (wx1Var.m4) {
                    charSequence = uo6.M0(2131752143, null);
                    z3 = false;
                } else {
                    if (wx1Var.c() == 0) {
                        gic gicVar = wx1Var.getMessagesController().m4;
                        long j4 = -wx1Var.a();
                        int size = (!gicVar.f(j4) || (m = gicVar.m(j4)) == null) ? 0 : m.size();
                        G = size > 0 ? uo6.H(',', "Chats", size) : uo6.M0(2131752143, null);
                    } else {
                        TLRPC.TL_forumTopic g2 = cq7.w1(i7).m4.g(chat.id, wx1Var.c());
                        int i14 = g2 != null ? g2.totalMessagesCount : 0;
                        G = i14 > 0 ? uo6.G(i14, "messages", Integer.valueOf(i14)) : uo6.a0(null, null, 2131743461, nx4.i(i7, chat, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.e0 = z3 ? d7c.ja : d7c.v8;
            if (this.d0 != null) {
                this.d0 = charSequence;
            } else if (iv1Var != null) {
                iv1Var.k(charSequence);
                Integer num = this.f0;
                if (num == null) {
                    f8c.W(iv1Var, this.e0, z6cVar);
                    iv1Var.setTag(Integer.valueOf(this.e0));
                } else {
                    iv1Var.setTextColor(num.intValue());
                }
            } else {
                kpVar.c(charSequence, z, true);
                Integer num2 = this.f0;
                if (num2 == null) {
                    f8c.U(kpVar, this.e0, z6cVar);
                    kpVar.setTag(Integer.valueOf(this.e0));
                } else {
                    kpVar.setTextColor(num2.intValue());
                }
            }
            a aVar = this.D0;
            if (aVar != null) {
                aVar.q(z);
            }
        }
    }

    public boolean o() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        wx1 wx1Var = this.K;
        if (wx1Var != null) {
            int i = this.N;
            v28.f(i).b(this, v28.V1);
            v28.e().b(this, v28.r4);
            if (wx1Var.k4 == 3) {
                v28.f(i).b(this, v28.m3);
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
        wx1 wx1Var = this.K;
        if (wx1Var != null) {
            int i = this.N;
            v28.f(i).n(this, v28.V1);
            v28.e().n(this, v28.r4);
            if (wx1Var.k4 == 3) {
                v28.f(i).n(this, v28.m3);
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
        iv1 iv1Var = this.r;
        if (iv1Var != null) {
            sb.append(iv1Var.getText());
        } else {
            kp kpVar = this.s;
            if (kpVar != null) {
                sb.append(kpVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, uo6.M0(2131747351, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        yb2 yb2Var = this.e;
        int measuredHeight = (((currentActionBarHeight - yb2Var.getMeasuredHeight()) - 2) / 2) + (this.O ? cn.m : 0);
        int M = cn.M(this.p0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.P + 1;
        int i6 = measuredHeight + 1;
        yb2Var.layout(i5, i6, yb2Var.getMeasuredWidth() + i5, yb2Var.getMeasuredHeight() + i6);
        int i7 = this.P;
        int visibility = yb2Var.getVisibility();
        boolean z2 = this.p0;
        int M2 = i7 + cn.M(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.Q;
        q4b q4bVar = (q4b) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        iv1 iv1Var = this.h;
        if (visibility2 != 8) {
            iv1Var.layout(M2, (cn.M(1.66f) + measuredHeight) - iv1Var.getPaddingTop(), iv1Var.getMeasuredWidth() + M2, iv1Var.getPaddingBottom() + ((cn.M(1.66f) + (iv1Var.getTextHeight() + measuredHeight)) - iv1Var.getPaddingTop()));
            if (q4bVar != null) {
                q4bVar.layout(M2, cn.M(1.66f) + measuredHeight, q4bVar.getMeasuredWidth() + M2, cn.M(1.66f) + q4bVar.getTextHeight() + measuredHeight);
            }
        } else {
            iv1Var.layout(M2, (cn.M(11.0f) + measuredHeight) - iv1Var.getPaddingTop(), iv1Var.getMeasuredWidth() + M2, iv1Var.getPaddingBottom() + ((cn.M(11.0f) + (iv1Var.getTextHeight() + measuredHeight)) - iv1Var.getPaddingTop()));
            if (q4bVar != null) {
                q4bVar.layout(M2, cn.M(10.0f) + measuredHeight, q4bVar.getMeasuredWidth() + M2, cn.M(10.0f) + q4bVar.getTextHeight() + measuredHeight);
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
        iv1 iv1Var2 = this.r;
        if (iv1Var2 != null) {
            iv1Var2.layout(M2, M, iv1Var2.getMeasuredWidth() + M2, iv1Var2.getTextHeight() + M);
        } else {
            kp kpVar = this.s;
            if (kpVar != null) {
                kpVar.layout(M2, M, kpVar.getMeasuredWidth() + M2, kpVar.getTextHeight() + M);
            }
        }
        q4b q4bVar2 = (q4b) this.w.get();
        if (q4bVar2 != null) {
            q4bVar2.layout(M2, M, q4bVar2.getMeasuredWidth() + M2, q4bVar2.getTextHeight() + M);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        yb2 yb2Var = this.e;
        int M = size - cn.M((yb2Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        yb2Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_31);
        iv1 iv1Var = this.h;
        iv1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        kp kpVar = this.s;
        iv1 iv1Var2 = this.r;
        if (iv1Var2 != null) {
            iv1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_31));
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
            View view = (q4b) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            q4b q4bVar = new q4b(getContext());
            atomicReference.set(q4bVar);
            int i4 = d7c.u8;
            z6c z6cVar = this.h0;
            f8c.W(q4bVar, i4, z6cVar);
            q4bVar.setTextSizePx(cn.M(this.p0 ? 17.5f : 18.0f));
            q4bVar.setGravity(3);
            q4bVar.setTypeface(cn.o());
            q4bVar.setLeftDrawableTopPadding(-cn.M(1.3f));
            q4bVar.i(iv1Var.getRightDrawable());
            q4bVar.j(iv1Var.getRightDrawable2());
            q4bVar.setRightDrawableOutside(iv1Var.getRightDrawableOutside());
            q4bVar.setLeftDrawable(iv1Var.getLeftDrawable());
            q4bVar.l(iv1Var.getText(), false);
            ViewPropertyAnimator duration = q4bVar.animate().alpha(0.0f).setDuration(350L);
            k93 k93Var = k93.h;
            duration.setInterpolator(k93Var).withEndAction(new ub2(this, (byte) 0)).start();
            addView(q4bVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (q4b) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            q4b q4bVar2 = new q4b(getContext());
            atomicReference2.set(q4bVar2);
            int i5 = d7c.v8;
            f8c.W(q4bVar2, i5, z6cVar);
            q4bVar2.setTag(Integer.valueOf(i5));
            q4bVar2.setTextSizePx(cn.M(this.p0 ? 13.5f : 14.0f));
            q4bVar2.setGravity(3);
            if (iv1Var2 != null) {
                q4bVar2.l(iv1Var2.getText(), false);
            } else if (kpVar != null) {
                q4bVar2.l(kpVar.getText(), false);
            }
            q4bVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(k93Var).withEndAction(new ub2(this, (byte) 1)).start();
            addView(q4bVar2);
            setClipChildren(false);
        }
        q4b q4bVar3 = (q4b) atomicReference.get();
        if (q4bVar3 != null) {
            q4bVar3.measure(k09.g((yb2Var.getVisibility() == 0 ? 54 : 0) + 16, this.T, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), TLObject.FLAG_31));
        }
        this.S = size;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        t71 t71Var = this.l0;
        ub2 ub2Var = this.m0;
        if (action == 0 && a()) {
            this.n0 = true;
            t71Var.c(true);
            cn.r(ub2Var);
            cn.h3(ub2Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.n0) {
            t71Var.c(false);
            this.n0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            cn.r(ub2Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.D0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        le0 le0Var = this.M;
        le0Var.p(chat);
        yb2 yb2Var = this.e;
        if (yb2Var != null) {
            yb2Var.g(chat, le0Var);
            yb2Var.setRoundRadius(cn.M(fh2.c0(chat) ? (chat == null || !cq7.w1(yuc.w0).S1().J(-chat.id)) ? 16.0f : 11.0f : 21.0f));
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
            iv1 iv1Var = this.r;
            if (iv1Var != null) {
                iv1Var.k(charSequence);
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
            aVar.q(true);
        }
    }

    public void setTitle(CharSequence charSequence) {
        h(charSequence, false, false, false, false, false, null, false);
    }

    public void setUserAvatar(TLRPC.User user) {
        k(user, false);
    }

    @Override // w6c
    public final void updateColors() {
        tkb tkbVar = this.R;
        z6c z6cVar = this.h0;
        if (tkbVar != null) {
            tkbVar.b(d7c.u0(d7c.ja, z6cVar));
        }
        Drawable drawable = this.v0;
        if (drawable != null) {
            int u0 = d7c.u0(d7c.ii, z6cVar);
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
            pnVar.k(Integer.valueOf(d7c.u0(d7c.ii, z6cVar)));
        }
        pn pnVar2 = this.j0;
        if (pnVar2 != null) {
            pnVar2.k(Integer.valueOf(d7c.u0(d7c.ii, z6cVar)));
        }
        Drawable drawable2 = this.w0;
        if (drawable2 != null) {
            int u02 = d7c.u0(d7c.ii, z6cVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.z0;
            if (porterDuffColorFilter2 == null || u02 != this.B0) {
                this.B0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.x0 != null) {
            int u03 = d7c.u0(d7c.ji, z6cVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.A0;
            if (porterDuffColorFilter3 == null || u03 != this.C0) {
                this.C0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.A0 = porterDuffColorFilter3;
            }
            this.x0.setColorFilter(porterDuffColorFilter3);
        }
        iv1 iv1Var = this.h;
        if (iv1Var != null) {
            try {
                if (iv1Var.getRightDrawable2() instanceof cba) {
                    cba cbaVar = (cba) iv1Var.getRightDrawable2();
                    cbaVar.b(d7c.u0(cbaVar.f == 2 ? d7c.j7 : d7c.v8, z6cVar));
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        invalidate();
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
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

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }
}
