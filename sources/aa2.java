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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class aa2 extends FrameLayout implements za4, nu7, bwb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final a1c G;
    public final hw1 H;
    public final jab[] I;
    public final zc0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public jab O;
    public int P;
    public int Q;
    public AnimatorSet R;
    public final boolean[] S;
    public final boolean[] T;
    public final boolean U;
    public int V;
    public int W;
    public final on0 a;
    public CharSequence a0;
    public boolean b;
    public int b0;
    public Integer c;
    public Integer c0;
    public final byte d;
    public final wqa d0;
    public final w92 e;
    public final ewb e0;
    public final boolean f;
    public boolean f0;
    public final nm g0;
    public final ut1 h;
    public final nm h0;
    public final e61 i0;
    public final s92 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public final ut1 r;
    public String r0;
    public final io s;
    public Drawable s0;
    public Drawable t0;
    public Drawable u0;
    public boolean v0;
    public final AtomicReference w;
    public PorterDuffColorFilter w0;
    public final ImageView x;
    public PorterDuffColorFilter x0;
    public final ImageView y;
    public int y0;
    public int z0;

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0104, code lost:
    
        if (r3 != 6) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x02cd, code lost:
    
        if (r0.v4 == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00f6, code lost:
    
        if (r3.v4 != false) goto L41;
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
    public aa2(Context context, e eVar, boolean z, ewb ewbVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        TLRPC.Chat chat;
        int i3;
        jab[] jabVarArr;
        int i4;
        r63 r63Var = r63.h;
        this.a = new on0(0, this, r63Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        jab[] jabVarArr2 = new jab[6];
        this.I = jabVarArr2;
        this.J = new zc0((ewb) null);
        this.K = djc.t0;
        this.L = true;
        this.M = am.M(8.0f);
        this.N = 0;
        this.P = -1;
        this.Q = -1;
        this.S = new boolean[1];
        this.T = new boolean[1];
        this.V = -1;
        this.b0 = -1;
        this.f0 = false;
        this.i0 = new e61(this);
        this.j0 = new s92(this, (byte) 2);
        this.o0 = false;
        this.p0 = false;
        this.q0 = null;
        this.r0 = null;
        this.e0 = ewbVar;
        boolean z3 = eVar instanceof hw1;
        if (z3) {
            this.H = (hw1) eVar;
        }
        hw1 hw1Var = this.H;
        boolean z4 = hw1Var != null && ((i4 = hw1Var.g4) == 0 || i4 == 8) && !rjc.B(hw1Var.i()) && (this.H.i() == null || this.H.i().id != 489000);
        w92 w92Var = new w92(this, context, eVar, z4, ewbVar);
        this.e = w92Var;
        if (z3 || (eVar instanceof z7c)) {
            hw1 hw1Var2 = this.H;
            if (hw1Var2 == null || ((i = hw1Var2.g4) != 5 && i != 9 && i != 6 && i != 8 && !rjc.w(hw1Var2.f))) {
                this.d0 = new wqa(eVar);
            }
            hw1 hw1Var3 = this.H;
            if (hw1Var3 != null) {
                if (hw1Var3.k8()) {
                    hw1 hw1Var4 = this.H;
                    if (hw1Var4.m4 != null) {
                    }
                    z2 = true;
                    this.f = z2;
                    if (z2) {
                        w92Var.setVisibility(8);
                    }
                }
                int i5 = this.H.g4;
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
        w92Var.setContentDescription(jh6.M0(2131754793, null));
        w92Var.setRoundRadius(am.M(21.0f));
        addView(w92Var);
        if (z4) {
            hw1 hw1Var5 = this.H;
            TLRPC.Chat chat2 = hw1Var5 != null ? hw1Var5.e : null;
            if (chat2 != null && chat2.linked_community_id != 0) {
                n7f.b(w92Var, 0.05f, 1.2f);
            }
            final byte b = 0;
            w92Var.setOnClickListener(new View.OnClickListener(this) { // from class: u92
                public final /* synthetic */ aa2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    aa2 aa2Var = this.b;
                    switch (b2) {
                        case 0:
                            if (!aa2Var.d()) {
                                aa2Var.e(true, false);
                                break;
                            }
                            break;
                        default:
                            aa2Var.e(false, false);
                            break;
                    }
                }
            });
        }
        ut1 ut1Var = new ut1(context, atomicReference);
        this.h = ut1Var;
        ut1Var.setEllipsizeByGradient(true);
        hxb.W(ut1Var, jwb.A8, ewbVar);
        ut1Var.setTextSize(18);
        ut1Var.setGravity(3);
        ut1Var.setTypeface(am.o());
        ut1Var.setLeftDrawableTopPadding(-am.M(1.3f));
        ut1Var.setCanHideRightDrawable(false);
        ut1Var.setRightDrawableOutside(true);
        ut1Var.setPadding(0, am.M(6.0f), 0, am.M(12.0f));
        addView(ut1Var);
        if (o()) {
            io ioVar = new io(context, true, true, true);
            this.s = ioVar;
            ioVar.b(0.3f, 320L, r63Var);
            ioVar.setEllipsizeByGradient(true);
            int i6 = jwb.B8;
            hxb.U(ioVar, i6, ewbVar);
            ioVar.setTag(Integer.valueOf(i6));
            ioVar.setTextSize(am.M(14.0f));
            ioVar.setGravity(3);
            ioVar.setPadding(0, 0, am.M(10.0f), 0);
            ioVar.setTranslationY(-am.M(1.0f));
            addView(ioVar);
        } else {
            ut1 ut1Var2 = new ut1(context, atomicReference2);
            this.r = ut1Var2;
            ut1Var2.setEllipsizeByGradient(true);
            int i7 = jwb.B8;
            hxb.W(ut1Var2, i7, ewbVar);
            ut1Var2.setTag(Integer.valueOf(i7));
            ut1Var2.setTextSize(14);
            ut1Var2.setGravity(3);
            ut1Var2.setPadding(0, 0, am.M(10.0f), 0);
            addView(ut1Var2);
        }
        if (this.H != null) {
            ImageView imageView = new ImageView(context);
            this.y = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setVisibility(8);
            imageView.setImageDrawable(new dm0());
            addView(imageView);
            ImageView imageView2 = new ImageView(context);
            this.x = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setVisibility(8);
            a1c a1cVar = new a1c(context, ewbVar);
            this.G = a1cVar;
            imageView2.setImageDrawable(a1cVar);
            a1cVar.k = true;
            a1cVar.b.setColor(0);
            addView(imageView2);
            this.U = z;
            imageView2.setOnClickListener(new cd1((Object) this, (Object) ewbVar, (byte) 13));
            if (z) {
                imageView2.setContentDescription(jh6.M0(2131745159, null));
            } else {
                imageView2.setContentDescription(jh6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.E = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            hxb.s(imageView3, jwb.s8, ewbVar, PorterDuff.Mode.SRC_IN);
            imageView3.setAlpha(0.0f);
            imageView3.setVisibility(4);
            imageView3.setScaleY(0.0f);
            imageView3.setScaleX(0.0f);
            addView(imageView3);
            ImageView imageView4 = new ImageView(context);
            this.F = imageView4;
            imageView4.setImageResource(R.drawable.star_small_inner);
            imageView4.setAlpha(0.0f);
            imageView4.setVisibility(4);
            imageView4.setScaleY(0.0f);
            imageView4.setScaleX(0.0f);
            addView(imageView4);
        }
        hw1 hw1Var6 = this.H;
        if (hw1Var6 != null && ((i2 = hw1Var6.g4) == 0 || i2 == 8 || i2 == 3)) {
            if (hw1Var6.k8()) {
                hw1 hw1Var7 = this.H;
                if (!hw1Var7.x4) {
                }
            }
            if (!rjc.B(this.H.i()) && (this.H.i() == null || this.H.i().id != 489000)) {
                r7 = 1;
                final char c = 1 == true ? 1 : 0;
                setOnClickListener(new View.OnClickListener(this) { // from class: u92
                    public final /* synthetic */ aa2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = c;
                        aa2 aa2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!aa2Var.d()) {
                                    aa2Var.e(true, false);
                                    break;
                                }
                                break;
                            default:
                                aa2Var.e(false, false);
                                break;
                        }
                    }
                });
                chat = this.H.e;
                jabVarArr2[0] = new egc(r7);
                jabVarArr2[r7] = new fj2(r7);
                jabVarArr2[2] = new wfa(r7);
                jabVarArr2[3] = new go8(ewbVar, false);
                jabVarArr2[4] = new ru9(r7);
                jabVarArr2[5] = new fj2();
                i3 = 0;
                while (true) {
                    jabVarArr = this.I;
                    if (i3 < jabVarArr.length) {
                        break;
                    }
                    jabVarArr[i3].c(chat != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            chat = this.H.e;
            jabVarArr2[0] = new egc(r7);
            jabVarArr2[r7] = new fj2(r7);
            jabVarArr2[2] = new wfa(r7);
            jabVarArr2[3] = new go8(ewbVar, false);
            jabVarArr2[4] = new ru9(r7);
            jabVarArr2[5] = new fj2();
            i3 = 0;
            while (true) {
                jabVarArr = this.I;
                if (i3 < jabVarArr.length) {
                }
                jabVarArr[i3].c(chat != null ? r7 : false);
                i3++;
            }
        }
        this.g0 = new nm(am.M(24.0f), this.h);
        this.h0 = new nm(am.M(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        hw1 hw1Var = this.H;
        ut1 ut1Var = this.r;
        if (ut1Var != null) {
            int i = 0;
            jab[] jabVarArr = this.I;
            if (!z) {
                this.O = null;
                ut1Var.setLeftDrawable((Drawable) null);
                ut1Var.g(null, null);
                while (i < jabVarArr.length) {
                    jab jabVar = jabVarArr[i];
                    if (jabVar != null) {
                        jabVar.e();
                    }
                    i++;
                }
                return;
            }
            try {
                int intValue = li7.s1(this.K).D1(hw1Var.a(), hw1Var.s4).intValue();
                jab jabVar2 = jabVarArr[intValue];
                if (jabVar2 != null) {
                    ewb ewbVar = this.e0;
                    if (intValue == 5) {
                        ut1Var.g(jabVar2, "**oo**");
                        jabVarArr[intValue].b(jwb.w0(jwb.pa, ewbVar));
                        ut1Var.setLeftDrawable((Drawable) null);
                    } else {
                        ut1Var.g(null, null);
                        jabVarArr[intValue].b(jwb.w0(jwb.pa, ewbVar));
                        ut1Var.setLeftDrawable(jabVarArr[intValue]);
                    }
                    this.O = jabVarArr[intValue];
                    while (i < jabVarArr.length) {
                        jab jabVar3 = jabVarArr[i];
                        if (jabVar3 != null) {
                            if (i == intValue) {
                                jabVar3.d();
                            } else {
                                jabVar3.e();
                            }
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    public boolean a() {
        return false;
    }

    public final void b() {
        TLRPC.User user;
        int M;
        hw1 hw1Var = this.H;
        if (hw1Var != null) {
            TLRPC.User i = hw1Var.i();
            TLRPC.Chat chat = hw1Var.e;
            if (hw1Var.g4 == 3) {
                long f7 = hw1Var.f7();
                if (f7 >= 0) {
                    user = hw1Var.getMessagesController().X1(Long.valueOf(f7));
                    chat = null;
                } else {
                    chat = hw1Var.getMessagesController().M0(Long.valueOf(-f7));
                    user = null;
                }
            } else {
                user = i;
            }
            zc0 zc0Var = this.J;
            w92 w92Var = this.e;
            if (user == null) {
                if (!ve2.p0(chat)) {
                    if (chat != null) {
                        zc0Var.p = 1.0f;
                        zc0Var.p(chat);
                        if (w92Var != null) {
                            w92Var.setAnimatedEmojiDrawable(null);
                            w92Var.g(chat, zc0Var);
                            if (chat.forum) {
                                M = am.M(li7.s1(djc.t0).O1().J(-chat.id) ? 11.0f : 16.0f);
                            } else {
                                M = am.M(21.0f);
                            }
                            w92Var.setRoundRadius(M);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long c = hw1Var.c();
                int i2 = this.K;
                if (!ve2.A(i2, chat, 24) || c == 0) {
                    w92Var.setAnimatedEmojiDrawable(null);
                    zr4.o(i2, chat, zc0Var, w92Var);
                } else if (c > 0) {
                    TLRPC.User X1 = hw1Var.getMessagesController().X1(Long.valueOf(c));
                    zc0Var.q(X1);
                    w92Var.setAnimatedEmojiDrawable(null);
                    w92Var.g(X1, zc0Var);
                } else {
                    TLRPC.Chat M0 = hw1Var.getMessagesController().M0(Long.valueOf(-c));
                    zc0Var.p(M0);
                    w92Var.setAnimatedEmojiDrawable(null);
                    w92Var.g(M0, zc0Var);
                }
                w92Var.setRoundRadius(am.M(21.0f));
                return;
            }
            zc0Var.q(user);
            if (rjc.B(user)) {
                zc0Var.p = 0.8f;
                zc0Var.f(12);
                if (w92Var != null) {
                    w92Var.setAnimatedEmojiDrawable(null);
                    w92Var.n(null, null, zc0Var, user);
                    return;
                }
                return;
            }
            if (rjc.u(user)) {
                zc0Var.p = 0.8f;
                zc0Var.f(21);
                if (w92Var != null) {
                    w92Var.setAnimatedEmojiDrawable(null);
                    w92Var.n(null, null, zc0Var, user);
                    return;
                }
                return;
            }
            if (rjc.D(user) && hw1Var.g4 == 3) {
                zc0Var.p = 0.8f;
                zc0Var.f(22);
                if (w92Var != null) {
                    w92Var.setAnimatedEmojiDrawable(null);
                    w92Var.n(null, null, zc0Var, user);
                    return;
                }
                return;
            }
            if (!rjc.D(user)) {
                zc0Var.p = 1.0f;
                if (w92Var != null) {
                    w92Var.setAnimatedEmojiDrawable(null);
                    w92Var.a.V(user, zc0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            zc0Var.p = 0.8f;
            zc0Var.f(1);
            if (w92Var != null) {
                w92Var.setAnimatedEmojiDrawable(null);
                w92Var.n(null, null, zc0Var, user);
            }
        }
    }

    public final nm c(long j) {
        if (j == 0) {
            return null;
        }
        nm nmVar = this.h0;
        nmVar.j(j, false);
        nmVar.k(Integer.valueOf(jwb.w0(jwb.oi, this.e0)));
        int M = am.M(1.0f);
        nmVar.J = 0;
        nmVar.K = M;
        return nmVar;
    }

    public boolean d() {
        return false;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != ru7.n4) {
            if (i == ru7.j3) {
                n(true);
            }
        } else {
            ut1 ut1Var = this.h;
            if (ut1Var != null) {
                ut1Var.invalidate();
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
        float a = this.i0.a(0.02f);
        canvas.scale(a, a, getPivotX(), getHeight() - (a.getCurrentActionBarHeight() / 2.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.l0) {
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
                RectF rectF = am.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-am.M(3.0f), -am.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z2) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - am.O(0.33f), imageView.getScaleX() * am.O(12.0f), jwb.Em);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * am.O(7.66f), jwb.Em);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (r2.getImageReceiver().E() != false) goto L11;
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
        hw1 hw1Var;
        TLRPC.Chat chat;
        ImageReceiver imageReceiver;
        String str;
        us5 z4;
        long j;
        d12 d12Var;
        Drawable t;
        TLRPC.User X1;
        w92 w92Var = this.e;
        if (z) {
            if (!am.R1()) {
                Point point = am.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            hw1Var = this.H;
            TLRPC.User i = hw1Var.i();
            chat = hw1Var.e;
            boolean z5 = chat == null && chat.monoforum;
            if (chat != null && chat.monoforum) {
                chat = hw1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
                if (chat != null) {
                    return;
                }
                if (hw1Var.k7() != 0 && (X1 = hw1Var.getMessagesController().X1(Long.valueOf(hw1Var.k7()))) != null) {
                    chat = null;
                    i = X1;
                }
            }
            imageReceiver = w92Var.getImageReceiver();
            str = imageReceiver.R;
            z4 = us5.z();
            if (str != null && !z4.F(str, false)) {
                t = imageReceiver.t();
                if ((t instanceof BitmapDrawable) && !(t instanceof en)) {
                    z4.L((BitmapDrawable) t, str, false);
                }
            }
            if (!hw1Var.v4) {
                if (chat != null) {
                    hw1Var.presentFragment(ProfileActivity.b3(-chat.id), z2);
                    return;
                }
                return;
            }
            wqa wqaVar = this.d0;
            if (i == null) {
                boolean z6 = z3;
                if (chat != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (hw1Var.g4 == 3) {
                        bundle.putLong("topic_id", hw1Var.f7());
                    } else if (hw1Var.x4) {
                        bundle.putLong("topic_id", hw1Var.m4.f1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, wqaVar);
                    if (!z5) {
                        profileActivity.C3(hw1Var.s8);
                    }
                    profileActivity.J3(z6 ? 2 : 1);
                    hw1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (i.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (rjc.D(i)) {
                    e eVar = wqaVar.x;
                    int[] iArr = wqaVar.c;
                    int i2 = 0;
                    while (true) {
                        if (i2 < iArr.length) {
                            if (iArr[i2] > 0) {
                                break;
                            } else {
                                i2++;
                            }
                        } else if (!wqaVar.f && (eVar == null || wqaVar.r != eVar.getUserConfig().e() || wqaVar.s != 0 || !eVar.getMessagesController().F1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", hw1Var.a());
                    if (hw1Var.g4 == 3) {
                        bundle2.putLong("topic_id", hw1Var.f7());
                    }
                    zr6 zr6Var = new zr6(bundle2, wqaVar);
                    zr6Var.c = hw1Var.s8;
                    hw1Var.presentFragment(zr6Var, z2);
                    return;
                }
                if (hw1Var.g4 != 0 || z5 || rjc.w(i)) {
                    j = 0;
                } else {
                    j = 0;
                    zs0 g0 = zs0.g0(hw1Var.getCurrentAccount(), i.id);
                    if (g0 != null) {
                        hw1Var.presentFragment(g0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (hw1Var.g4 == 3) {
                    long f7 = hw1Var.f7();
                    bundle2.putBoolean("saved", true);
                    if (f7 >= j) {
                        bundle2.putLong("user_id", f7);
                    } else {
                        bundle2.putLong("chat_id", -f7);
                    }
                } else {
                    bundle2.putLong("user_id", i.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", hw1Var.a());
                    }
                }
                if (rjc.w(i)) {
                    bundle2.putLong("topic_id", hw1Var.c());
                }
                m7 m7Var = hw1Var.Z1;
                bundle2.putBoolean("reportSpam", (m7Var == null || (d12Var = hw1Var.b1) == null || !d12Var.e(m7Var) || hw1Var.c2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", jwb.w0(jwb.s8, this.e0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, wqaVar);
                if (!z5) {
                    profileActivity2.K3(hw1Var.t8, hw1Var.u8, hw1Var.v8);
                }
                profileActivity2.J3(z7 ? 2 : 1);
                hw1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        hw1Var = this.H;
        TLRPC.User i3 = hw1Var.i();
        chat = hw1Var.e;
        if (chat == null) {
        }
        if (chat != null) {
            chat = hw1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
            if (chat != null) {
            }
        }
        imageReceiver = w92Var.getImageReceiver();
        str = imageReceiver.R;
        z4 = us5.z();
        if (str != null) {
            t = imageReceiver.t();
            if (t instanceof BitmapDrawable) {
                z4.L((BitmapDrawable) t, str, false);
            }
        }
        if (!hw1Var.v4) {
        }
    }

    public final void g(int i, boolean z) {
        a1c a1cVar = this.G;
        if (a1cVar != null) {
            boolean z2 = this.n0;
            if (i != 0 || this.U) {
                on0 on0Var = this.a;
                if (z2) {
                    on0Var.a(false, z);
                } else {
                    on0Var.a(true, z);
                    a1cVar.b(i);
                }
            }
        }
    }

    public lf0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.b0;
    }

    public int getLeftPadding() {
        return this.M;
    }

    public wqa getSharedMediaPreloader() {
        return this.d0;
    }

    public TextPaint getSubtitlePaint() {
        ut1 ut1Var = this.r;
        return ut1Var != null ? ut1Var.getTextPaint() : this.s.getPaint();
    }

    public View getSubtitleTextView() {
        ut1 ut1Var = this.r;
        if (ut1Var != null) {
            return ut1Var;
        }
        io ioVar = this.s;
        if (ioVar != null) {
            return ioVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public kua getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        ut1 ut1Var = this.h;
        float max = ut1Var != null ? Math.max(0.0f, ut1Var.getExactWidthIncludeDrawables()) : 0.0f;
        ut1 ut1Var2 = this.r;
        if (ut1Var2 != null) {
            max = Math.max(max, ut1Var2.getExactWidthIncludeDrawables());
        }
        w92 w92Var = this.e;
        return (int) (max + ((w92Var == null || w92Var.getVisibility() != 0) ? am.M(34.0f) : am.M(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        if (charSequence != null) {
            charSequence = ay3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (z || z2 || z3) {
            this.p0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof m1a) || ((m1a) this.h.getRightDrawable2()).f != i) {
                m1a m1aVar = new m1a(i);
                m1aVar.b(jwb.w0(i == 2 ? jwb.p7 : jwb.B8, this.e0));
                this.h.j(m1aVar);
                this.r0 = jh6.M0(i == 2 ? 2131744922 : 2131745518, null);
                this.o0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.t0 = mutate;
            int i2 = jwb.oi;
            ewb ewbVar = this.e0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hxb.x(this, mutate, i2, ewbVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.u0 = mutate2;
            hxb.x(this, mutate2, jwb.pi, this.e0, mode);
            this.h.j(new zo2(this.t0, this.u0));
            this.o0 = true;
            this.r0 = jh6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof m1a) {
            this.h.j(null);
            this.o0 = false;
            this.r0 = null;
        }
        if (z5 || fi3.f(emojiStatus) != 0) {
            if ((this.h.getRightDrawable() instanceof om) && (((om) this.h.getRightDrawable()).a instanceof pm)) {
                ((pm) ((om) this.h.getRightDrawable()).a).o(this.h);
            }
            if (fi3.f(emojiStatus) != 0) {
                this.g0.j(fi3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.s0 = mutate3;
                hxb.x(this, mutate3, jwb.oi, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(jwb.w0(jwb.oi, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = jh6.M0(2131754797, null);
        } else {
            this.h.i(null);
            this.q0 = null;
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(z6);
        }
    }

    public final void i(int i, int i2) {
        ut1 ut1Var = this.h;
        hxb.q(ut1Var);
        ut1 ut1Var2 = this.r;
        hxb.q(ut1Var2);
        ut1Var.setTextColor(i);
        ut1Var2.setTextColor(i2);
        ut1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        ut1 ut1Var = this.h;
        ut1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = jh6.M0(2131747559, null);
            } else {
                this.r0 = null;
            }
            ut1Var.j(drawable2);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        zc0 zc0Var = this.J;
        zc0Var.q(user);
        boolean B = rjc.B(user);
        w92 w92Var = this.e;
        if (B) {
            zc0Var.f(12);
            zc0Var.p = 0.8f;
            if (w92Var != null) {
                w92Var.n(null, null, zc0Var, user);
                return;
            }
            return;
        }
        if (rjc.u(user)) {
            zc0Var.f(21);
            zc0Var.p = 0.8f;
            if (w92Var != null) {
                w92Var.n(null, null, zc0Var, user);
                return;
            }
            return;
        }
        if (!rjc.D(user) || z) {
            zc0Var.p = 1.0f;
            if (w92Var != null) {
                w92Var.g(user, zc0Var);
                return;
            }
            return;
        }
        zc0Var.f(1);
        zc0Var.p = 0.8f;
        if (w92Var != null) {
            w92Var.n(null, null, zc0Var, user);
        }
    }

    public final void l() {
        int i = this.W;
        String M0 = i == 2 ? jh6.M0(2131742783, null) : i == 1 ? jh6.M0(2131751768, null) : i == 5 ? jh6.M0(2131743384, null) : i == 4 ? jh6.M0(2131751766, null) : null;
        ewb ewbVar = this.e0;
        io ioVar = this.s;
        ut1 ut1Var = this.r;
        if (M0 == null) {
            CharSequence charSequence = this.a0;
            if (charSequence != null) {
                if (ut1Var != null) {
                    ut1Var.k(charSequence);
                    this.a0 = null;
                    Integer num = this.c0;
                    if (num != null) {
                        ut1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.b0;
                        if (i2 >= 0) {
                            hxb.W(ut1Var, i2, ewbVar);
                            ut1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (ioVar != null) {
                    ioVar.c(charSequence, !jh6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        ioVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            hxb.U(ioVar, i3, ewbVar);
                            ioVar.setTag(Integer.valueOf(this.b0));
                        }
                    }
                }
            }
        } else if (ut1Var != null) {
            if (this.a0 == null) {
                this.a0 = ut1Var.getText();
            }
            ut1Var.k(M0);
            Integer num3 = this.c0;
            if (num3 != null) {
                ut1Var.setTextColor(num3.intValue());
            } else {
                int i4 = jwb.B8;
                hxb.W(ut1Var, i4, ewbVar);
                ut1Var.setTag(Integer.valueOf(i4));
            }
        } else if (ioVar != null) {
            if (this.a0 == null) {
                this.a0 = ioVar.getText();
            }
            ioVar.c(M0, !jh6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                ioVar.setTextColor(num4.intValue());
            } else {
                int i5 = jwb.B8;
                hxb.U(ioVar, i5, ewbVar);
                ioVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void m() {
        TLRPC.UserStatus userStatus;
        boolean z;
        hw1 hw1Var = this.H;
        if (hw1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = hw1Var.s8;
            if (chatFull != null) {
                int i = this.K;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (!(chatFull instanceof TLRPC.TL_chatFull) && (!((z = chatFull instanceof TLRPC.TL_channelFull)) || chatFull.participants_count > 200 || chatFull.participants == null)) {
                    if (!z || chatFull.participants_count <= 200) {
                        return;
                    }
                    this.V = chatFull.online_count;
                    return;
                }
                for (int i2 = 0; i2 < chatFull.participants.participants.size(); i2++) {
                    TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == djc.h(i).e()) && X1.status.expires > 10000)) {
                        this.V++;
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
        ArrayList l;
        int i6;
        ewb ewbVar = this.e0;
        boolean[] zArr = this.S;
        io ioVar = this.s;
        ut1 ut1Var = this.r;
        ut1 ut1Var2 = this.h;
        int i7 = this.K;
        hw1 hw1Var = this.H;
        if (hw1Var != null) {
            if (hw1Var.g4 == 6) {
                String str = hw1Var.e4.link;
                a61[] a61VarArr = a61.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User i8 = hw1Var.i();
            TLRPC.Chat chat = hw1Var.e;
            boolean z4 = rjc.D(i8) && hw1Var.g4 == 0 && hw1Var.getMessagesController().F1().c() >= 3 && (this.v0 || li7.e1().getInt("savedmsgschatshint", 0) < 3);
            if (((rjc.D(i8) && !z4) || rjc.B(i8) || ((i8 != null && i8.id == 489000) || ((i = hw1Var.g4) != 0 && i != 8))) && hw1Var.g4 != 3) {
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
                if (!this.v0) {
                    li7.e1().edit().putInt("savedmsgschatshint", li7.e1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = li7.s1(i7).C1(hw1Var.a(), hw1Var.s4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (C1 != null && C1.length() != 0 && (!ve2.T(chat) || chat.megagroup)) {
                if (hw1Var.k8() && ut1Var2.getTag() != null) {
                    ut1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.R;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.R = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ut1Var2, (Property<ut1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 1.0f));
                        this.R.addListener(new z92(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        ut1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer D1 = li7.s1(i7).D1(hw1Var.a(), hw1Var.s4);
                charSequence = (D1 == null || D1.intValue() != 5) ? C1 : ay3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (hw1Var.k8() && !hw1Var.x4) {
                    if (ut1Var2.getTag() == null) {
                        ut1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.R;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.R = null;
                        }
                        if (!z) {
                            ut1Var2.setTranslationY(am.M(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.R = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(ut1Var2, (Property<ut1, Float>) property2, am.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.R.addListener(new z92(this, (byte) 0));
                            this.R.setDuration(180L);
                            this.R.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i9 = hw1Var.g4;
                if (i9 != 8) {
                    if (i9 == 3) {
                        b1a F1 = hw1Var.getMessagesController().F1();
                        long f7 = hw1Var.f7();
                        ArrayList arrayList = F1.j;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            a1a a1aVar = (a1a) arrayList.get(i10);
                            if (a1aVar.a == f7) {
                                i5 = a1aVar.e;
                                break;
                            }
                            i10++;
                        }
                        charSequence = jh6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (hw1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f = li7.s1(i7).j4.f(chat.id, hw1Var.c());
                            if (f != null) {
                                i3 = 1;
                                i4 = f.totalMessagesCount - 1;
                            } else {
                                i3 = 1;
                                i4 = 0;
                            }
                            if (i4 > 0) {
                                Object[] objArr = new Object[i3];
                                objArr[0] = Integer.valueOf(i4);
                                G = jh6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = jh6.a0(null, null, 2131743586, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = hw1Var.s8;
                            int i11 = this.V;
                            if (ve2.T(chat)) {
                                if (chatFull == null || (i2 = chatFull.participants_count) == 0) {
                                    G = chat.megagroup ? chatFull == null ? jh6.M0(2131748506, null).toLowerCase() : chat.has_geo ? jh6.M0(2131748369, null).toLowerCase() : ve2.t0(chat) ? jh6.M0(2131748365, null).toLowerCase() : jh6.M0(2131748368, null).toLowerCase() : ve2.t0(chat) ? jh6.M0(2131752282, null).toLowerCase() : jh6.M0(2131752293, null).toLowerCase();
                                } else if (chat.megagroup) {
                                    G = i11 > 1 ? ah4.y(jh6.G(i2, "Members", new Object[0]), ", ", jh6.G(Math.min(i11, chatFull.participants_count), "OnlineCount", new Object[0])) : jh6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean D12 = am.D1();
                                    int i12 = chatFull.participants_count;
                                    if (D12) {
                                        iArr[0] = i12;
                                        S = String.valueOf(i12);
                                    } else {
                                        S = jh6.S(iArr, i12);
                                    }
                                    G = chat.megagroup ? jh6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : jh6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (ve2.k0(chat)) {
                                G = jh6.M0(2131742306, null);
                            } else if (ve2.l0(chat)) {
                                G = jh6.M0(2131742312, null);
                            } else {
                                int i13 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i13 = chatParticipants.participants.size();
                                }
                                G = (i11 <= 1 || i13 == 0) ? jh6.G(i13, "Members", new Object[0]) : ah4.y(jh6.G(i13, "Members", new Object[0]), ", ", jh6.G(i11, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (i8 != null) {
                                TLRPC.User X1 = li7.s1(i7).X1(Long.valueOf(i8.id));
                                if (X1 != null) {
                                    i8 = X1;
                                }
                                if (!rjc.B(i8)) {
                                    long j = i8.id;
                                    if (j != 489000) {
                                        if (j == djc.h(i7).e()) {
                                            charSequence = z5 ? am.G2(jh6.M0(2131745548, null), false) : jh6.M0(2131752148, null);
                                        } else {
                                            long j2 = i8.id;
                                            if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                                z2 = false;
                                                charSequence = jh6.M0(2131745211, null);
                                            } else if (li7.K2(i8)) {
                                                charSequence = jh6.M0(2131743897, null);
                                            } else if (i8.bot) {
                                                int i14 = i8.bot_active_users;
                                                charSequence = i14 != 0 ? jh6.H(',', "BotUsers", i14) : rjc.e(i8);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = jh6.d0(i7, i8, zArr, this.f0 ? this.T : null);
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
                } else if (hw1Var.i4) {
                    charSequence = jh6.M0(2131752178, null);
                    z3 = false;
                } else {
                    if (hw1Var.c() == 0) {
                        z6c z6cVar = hw1Var.getMessagesController().j4;
                        long j3 = -hw1Var.a();
                        int size = (!z6cVar.e(j3) || (l = z6cVar.l(j3)) == null) ? 0 : l.size();
                        G = size > 0 ? jh6.H(',', "Chats", size) : jh6.M0(2131752178, null);
                    } else {
                        TLRPC.TL_forumTopic f2 = li7.s1(i7).j4.f(chat.id, hw1Var.c());
                        int i15 = f2 != null ? f2.totalMessagesCount : 0;
                        G = i15 > 0 ? jh6.G(i15, "messages", Integer.valueOf(i15)) : jh6.a0(null, null, 2131743586, zr4.j(i7, chat, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.b0 = z3 ? jwb.pa : jwb.B8;
            if (this.a0 != null) {
                this.a0 = charSequence;
            } else if (ut1Var != null) {
                ut1Var.k(charSequence);
                Integer num = this.c0;
                if (num == null) {
                    hxb.W(ut1Var, this.b0, ewbVar);
                    ut1Var.setTag(Integer.valueOf(this.b0));
                } else {
                    ut1Var.setTextColor(num.intValue());
                }
            } else {
                ioVar.c(charSequence, z, true);
                Integer num2 = this.c0;
                if (num2 == null) {
                    hxb.U(ioVar, this.b0, ewbVar);
                    ioVar.setTag(Integer.valueOf(this.b0));
                } else {
                    ioVar.setTextColor(num2.intValue());
                }
            }
            a aVar = this.A0;
            if (aVar != null) {
                aVar.o(z);
            }
        }
    }

    public boolean o() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        hw1 hw1Var = this.H;
        if (hw1Var != null) {
            int i = this.K;
            ru7.f(i).b(this, ru7.V1);
            ru7.e().b(this, ru7.n4);
            if (hw1Var.g4 == 3) {
                ru7.f(i).b(this, ru7.j3);
            }
            this.W = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        nm nmVar = this.g0;
        if (nmVar != null) {
            nmVar.a();
        }
        nm nmVar2 = this.h0;
        if (nmVar2 != null) {
            nmVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hw1 hw1Var = this.H;
        if (hw1Var != null) {
            int i = this.K;
            ru7.f(i).n(this, ru7.V1);
            ru7.e().n(this, ru7.n4);
            if (hw1Var.g4 == 3) {
                ru7.f(i).n(this, ru7.j3);
            }
        }
        nm nmVar = this.g0;
        if (nmVar != null) {
            nmVar.b();
        }
        nm nmVar2 = this.h0;
        if (nmVar2 != null) {
            nmVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append(this.h.getText());
        if (this.q0 != null) {
            sb.append(", ");
            sb.append(this.q0);
        }
        if (this.r0 != null) {
            sb.append(", ");
            sb.append(this.r0);
        }
        sb.append("\n");
        ut1 ut1Var = this.r;
        if (ut1Var != null) {
            sb.append(ut1Var.getText());
        } else {
            io ioVar = this.s;
            if (ioVar != null) {
                sb.append(ioVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, jh6.M0(2131747444, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        w92 w92Var = this.e;
        int measuredHeight = (((currentActionBarHeight - w92Var.getMeasuredHeight()) - 2) / 2) + (this.L ? am.m : 0);
        int M = am.M(this.m0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.M + 1;
        int i6 = measuredHeight + 1;
        w92Var.layout(i5, i6, w92Var.getMeasuredWidth() + i5, w92Var.getMeasuredHeight() + i6);
        int i7 = this.M;
        int visibility = w92Var.getVisibility();
        boolean z2 = this.m0;
        int M2 = i7 + am.M(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.N;
        kua kuaVar = (kua) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        ut1 ut1Var = this.h;
        if (visibility2 != 8) {
            ut1Var.layout(M2, (am.M(1.66f) + measuredHeight) - ut1Var.getPaddingTop(), ut1Var.getMeasuredWidth() + M2, ut1Var.getPaddingBottom() + ((am.M(1.66f) + (ut1Var.getTextHeight() + measuredHeight)) - ut1Var.getPaddingTop()));
            if (kuaVar != null) {
                kuaVar.layout(M2, am.M(1.66f) + measuredHeight, kuaVar.getMeasuredWidth() + M2, am.M(1.66f) + kuaVar.getTextHeight() + measuredHeight);
            }
        } else {
            ut1Var.layout(M2, (am.M(11.0f) + measuredHeight) - ut1Var.getPaddingTop(), ut1Var.getMeasuredWidth() + M2, ut1Var.getPaddingBottom() + ((am.M(11.0f) + (ut1Var.getTextHeight() + measuredHeight)) - ut1Var.getPaddingTop()));
            if (kuaVar != null) {
                kuaVar.layout(M2, am.M(10.0f) + measuredHeight, kuaVar.getMeasuredWidth() + M2, am.M(10.0f) + kuaVar.getTextHeight() + measuredHeight);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(am.M(29.0f) + this.M, am.M(27.33f) + measuredHeight, imageView.getMeasuredWidth() + am.M(29.0f) + this.M, imageView.getMeasuredHeight() + am.M(27.33f) + measuredHeight);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(am.M(19.333f) + this.M, measuredHeight - am.M(8.0f), imageView2.getMeasuredWidth() + am.M(19.333f) + this.M, imageView2.getMeasuredHeight() + (measuredHeight - am.M(8.0f)));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.layout(am.M(28.0f) + this.M, am.M(24.0f) + measuredHeight, imageView3.getMeasuredWidth() + am.M(28.0f) + this.M, imageView3.getMeasuredHeight() + am.M(24.0f) + measuredHeight);
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.layout(am.M(28.0f) + this.M, am.M(24.0f) + measuredHeight, imageView4.getMeasuredWidth() + am.M(28.0f) + this.M, imageView4.getMeasuredHeight() + am.M(24.0f) + measuredHeight);
        }
        ut1 ut1Var2 = this.r;
        if (ut1Var2 != null) {
            ut1Var2.layout(M2, M, ut1Var2.getMeasuredWidth() + M2, ut1Var2.getTextHeight() + M);
        } else {
            io ioVar = this.s;
            if (ioVar != null) {
                ioVar.layout(M2, M, ioVar.getMeasuredWidth() + M2, ioVar.getTextHeight() + M);
            }
        }
        kua kuaVar2 = (kua) this.w.get();
        if (kuaVar2 != null) {
            kuaVar2.layout(M2, M, kuaVar2.getMeasuredWidth() + M2, kuaVar2.getTextHeight() + M);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        w92 w92Var = this.e;
        int M = size - am.M((w92Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        w92Var.measure(View.MeasureSpec.makeMeasureSpec(am.M(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(am.M(32.0f), TLObject.FLAG_31);
        ut1 ut1Var = this.h;
        ut1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        io ioVar = this.s;
        ut1 ut1Var2 = this.r;
        if (ut1Var2 != null) {
            ut1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_31));
        } else if (ioVar != null) {
            ioVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_31));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(am.M(14.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(14.0f), TLObject.FLAG_30));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(am.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(34.0f), TLObject.FLAG_30));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i3 = this.P;
        AtomicReference atomicReference = this.n;
        if (i3 != -1 && i3 != size && i3 > size) {
            this.Q = i3;
            View view = (kua) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            kua kuaVar = new kua(getContext());
            atomicReference.set(kuaVar);
            int i4 = jwb.A8;
            ewb ewbVar = this.e0;
            hxb.W(kuaVar, i4, ewbVar);
            kuaVar.setTextSizePx(am.M(this.m0 ? 17.5f : 18.0f));
            kuaVar.setGravity(3);
            kuaVar.setTypeface(am.o());
            kuaVar.setLeftDrawableTopPadding(-am.M(1.3f));
            kuaVar.i(ut1Var.getRightDrawable());
            kuaVar.j(ut1Var.getRightDrawable2());
            kuaVar.setRightDrawableOutside(ut1Var.getRightDrawableOutside());
            kuaVar.setLeftDrawable(ut1Var.getLeftDrawable());
            kuaVar.l(ut1Var.getText(), false);
            ViewPropertyAnimator duration = kuaVar.animate().alpha(0.0f).setDuration(350L);
            r63 r63Var = r63.h;
            duration.setInterpolator(r63Var).withEndAction(new s92(this, (byte) 0)).start();
            addView(kuaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (kua) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            kua kuaVar2 = new kua(getContext());
            atomicReference2.set(kuaVar2);
            int i5 = jwb.B8;
            hxb.W(kuaVar2, i5, ewbVar);
            kuaVar2.setTag(Integer.valueOf(i5));
            kuaVar2.setTextSizePx(am.M(this.m0 ? 13.5f : 14.0f));
            kuaVar2.setGravity(3);
            if (ut1Var2 != null) {
                kuaVar2.l(ut1Var2.getText(), false);
            } else if (ioVar != null) {
                kuaVar2.l(ioVar.getText(), false);
            }
            kuaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(r63Var).withEndAction(new s92(this, (byte) 1)).start();
            addView(kuaVar2);
            setClipChildren(false);
        }
        kua kuaVar3 = (kua) atomicReference.get();
        if (kuaVar3 != null) {
            kuaVar3.measure(zr8.f((w92Var.getVisibility() == 0 ? 54 : 0) + 16, this.Q, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(24.0f), TLObject.FLAG_31));
        }
        this.P = size;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        e61 e61Var = this.i0;
        s92 s92Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            e61Var.c(true);
            am.r(s92Var);
            am.g3(s92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            e61Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            am.r(s92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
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

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        zc0 zc0Var = this.J;
        zc0Var.p(chat);
        w92 w92Var = this.e;
        if (w92Var != null) {
            w92Var.g(chat, zc0Var);
            w92Var.setRoundRadius(am.M(ve2.c0(chat) ? (chat == null || !li7.s1(djc.t0).O1().J(-chat.id)) ? 16.0f : 11.0f : 21.0f));
        }
    }

    public void setCommunityItemVisible(boolean z) {
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.setVisibility((!z || this.f) ? 8 : 0);
        }
    }

    public void setLeftPadding(int i) {
        this.M = i;
    }

    public void setOccupyStatusBar(boolean z) {
        this.L = z;
    }

    public void setOverrideSubtitleColor(Integer num) {
        this.c0 = num;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.i0.c(z);
    }

    public void setRightAvatarPadding(int i) {
        this.N = i;
    }

    public void setStoriesForceState(Integer num) {
        this.c = num;
    }

    public void setSubtitle(CharSequence charSequence) {
        if (this.a0 == null) {
            ut1 ut1Var = this.r;
            if (ut1Var != null) {
                ut1Var.k(charSequence);
            } else {
                io ioVar = this.s;
                if (ioVar != null) {
                    ioVar.setText(charSequence);
                }
            }
        } else {
            this.a0 = charSequence;
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public void setTitle(CharSequence charSequence) {
        h(charSequence, false, false, false, false, false, null, false);
    }

    public void setUserAvatar(TLRPC.User user) {
        k(user, false);
    }

    @Override // bwb
    public final void updateColors() {
        jab jabVar = this.O;
        ewb ewbVar = this.e0;
        if (jabVar != null) {
            jabVar.b(jwb.w0(jwb.pa, ewbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int w0 = jwb.w0(jwb.oi, ewbVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || w0 != this.y0) {
                this.y0 = w0;
                porterDuffColorFilter = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        nm nmVar = this.h0;
        if (nmVar != null) {
            nmVar.k(Integer.valueOf(jwb.w0(jwb.oi, ewbVar)));
        }
        nm nmVar2 = this.g0;
        if (nmVar2 != null) {
            nmVar2.k(Integer.valueOf(jwb.w0(jwb.oi, ewbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int w02 = jwb.w0(jwb.oi, ewbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || w02 != this.y0) {
                this.y0 = w02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int w03 = jwb.w0(jwb.pi, ewbVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || w03 != this.z0) {
                this.z0 = w03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(w03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        ut1 ut1Var = this.h;
        if (ut1Var != null) {
            try {
                if (ut1Var.getRightDrawable2() instanceof m1a) {
                    m1a m1aVar = (m1a) ut1Var.getRightDrawable2();
                    m1aVar.b(jwb.w0(m1aVar.f == 2 ? jwb.p7 : jwb.B8, ewbVar));
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        invalidate();
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void f() {
    }

    @Override // za4
    public final void I(float f, int i) {
    }
}
