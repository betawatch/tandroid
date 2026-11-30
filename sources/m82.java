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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class m82 extends FrameLayout implements d94, hq7, qrb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final owb G;
    public final cv1 H;
    public final x5b[] I;
    public final rb0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public x5b O;
    public int P;
    public int Q;
    public AnimatorSet R;
    public final boolean[] S;
    public final boolean[] T;
    public final boolean U;
    public int V;
    public int W;
    public final fm0 a;
    public CharSequence a0;
    public boolean b;
    public int b0;
    public Integer c;
    public Integer c0;
    public final byte d;
    public final qma d0;
    public final i82 e;
    public final trb e0;
    public final boolean f;
    public boolean f0;
    public final ul g0;
    public final ps1 h;
    public final ul h0;
    public final w41 i0;
    public final e82 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public final ps1 r;
    public String r0;
    public final in s;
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
    public m82(Context context, e eVar, boolean z, trb trbVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        TLRPC.Chat chat;
        int i3;
        x5b[] x5bVarArr;
        int i4;
        v43 v43Var = v43.h;
        this.a = new fm0(0, this, v43Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        x5b[] x5bVarArr2 = new x5b[6];
        this.I = x5bVarArr2;
        this.J = new rb0((trb) null);
        this.K = wec.t0;
        this.L = true;
        this.M = hl.M(8.0f);
        this.N = 0;
        this.P = -1;
        this.Q = -1;
        this.S = new boolean[1];
        this.T = new boolean[1];
        this.V = -1;
        this.b0 = -1;
        this.f0 = false;
        this.i0 = new w41(this);
        this.j0 = new e82(this, (byte) 2);
        this.o0 = false;
        this.p0 = false;
        this.q0 = null;
        this.r0 = null;
        this.e0 = trbVar;
        boolean z3 = eVar instanceof cv1;
        if (z3) {
            this.H = (cv1) eVar;
        }
        cv1 cv1Var = this.H;
        boolean z4 = cv1Var != null && ((i4 = cv1Var.g4) == 0 || i4 == 8) && !jfc.B(cv1Var.i()) && (this.H.i() == null || this.H.i().id != 489000);
        i82 i82Var = new i82(this, context, eVar, z4, trbVar);
        this.e = i82Var;
        if (z3 || (eVar instanceof r3c)) {
            cv1 cv1Var2 = this.H;
            if (cv1Var2 == null || ((i = cv1Var2.g4) != 5 && i != 9 && i != 6 && i != 8 && !jfc.w(cv1Var2.f))) {
                this.d0 = new qma(eVar);
            }
            cv1 cv1Var3 = this.H;
            if (cv1Var3 != null) {
                if (cv1Var3.i8()) {
                    cv1 cv1Var4 = this.H;
                    if (cv1Var4.m4 != null) {
                    }
                    z2 = true;
                    this.f = z2;
                    if (z2) {
                        i82Var.setVisibility(8);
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
        i82Var.setContentDescription(xd6.M0(2131754793, null));
        i82Var.setRoundRadius(hl.M(21.0f));
        addView(i82Var);
        if (z4) {
            cv1 cv1Var5 = this.H;
            TLRPC.Chat chat2 = cv1Var5 != null ? cv1Var5.e : null;
            if (chat2 != null && chat2.linked_community_id != 0) {
                c3f.b(i82Var, 0.05f, 1.2f);
            }
            final byte b = 0;
            i82Var.setOnClickListener(new View.OnClickListener(this) { // from class: g82
                public final /* synthetic */ m82 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    m82 m82Var = this.b;
                    switch (b2) {
                        case 0:
                            if (!m82Var.d()) {
                                m82Var.e(true, false);
                                break;
                            }
                            break;
                        default:
                            m82Var.e(false, false);
                            break;
                    }
                }
            });
        }
        ps1 ps1Var = new ps1(context, atomicReference);
        this.h = ps1Var;
        ps1Var.setEllipsizeByGradient(true);
        vsb.W(ps1Var, xrb.A8, trbVar);
        ps1Var.setTextSize(18);
        ps1Var.setGravity(3);
        ps1Var.setTypeface(hl.o());
        ps1Var.setLeftDrawableTopPadding(-hl.M(1.3f));
        ps1Var.setCanHideRightDrawable(false);
        ps1Var.setRightDrawableOutside(true);
        ps1Var.setPadding(0, hl.M(6.0f), 0, hl.M(12.0f));
        addView(ps1Var);
        if (o()) {
            in inVar = new in(context, true, true, true);
            this.s = inVar;
            inVar.b(0.3f, 320L, v43Var);
            inVar.setEllipsizeByGradient(true);
            int i6 = xrb.B8;
            vsb.U(inVar, i6, trbVar);
            inVar.setTag(Integer.valueOf(i6));
            inVar.setTextSize(hl.M(14.0f));
            inVar.setGravity(3);
            inVar.setPadding(0, 0, hl.M(10.0f), 0);
            inVar.setTranslationY(-hl.M(1.0f));
            addView(inVar);
        } else {
            ps1 ps1Var2 = new ps1(context, atomicReference2);
            this.r = ps1Var2;
            ps1Var2.setEllipsizeByGradient(true);
            int i7 = xrb.B8;
            vsb.W(ps1Var2, i7, trbVar);
            ps1Var2.setTag(Integer.valueOf(i7));
            ps1Var2.setTextSize(14);
            ps1Var2.setGravity(3);
            ps1Var2.setPadding(0, 0, hl.M(10.0f), 0);
            addView(ps1Var2);
        }
        if (this.H != null) {
            ImageView imageView = new ImageView(context);
            this.y = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setVisibility(8);
            imageView.setImageDrawable(new tk0());
            addView(imageView);
            ImageView imageView2 = new ImageView(context);
            this.x = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setVisibility(8);
            owb owbVar = new owb(context, trbVar);
            this.G = owbVar;
            imageView2.setImageDrawable(owbVar);
            owbVar.k = true;
            owbVar.b.setColor(0);
            addView(imageView2);
            this.U = z;
            imageView2.setOnClickListener(new ub1((Object) this, (Object) trbVar, (byte) 13));
            if (z) {
                imageView2.setContentDescription(xd6.M0(2131745229, null));
            } else {
                imageView2.setContentDescription(xd6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.E = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            vsb.s(imageView3, xrb.s8, trbVar, PorterDuff.Mode.SRC_IN);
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
        cv1 cv1Var6 = this.H;
        if (cv1Var6 != null && ((i2 = cv1Var6.g4) == 0 || i2 == 8 || i2 == 3)) {
            if (cv1Var6.i8()) {
                cv1 cv1Var7 = this.H;
                if (!cv1Var7.x4) {
                }
            }
            if (!jfc.B(this.H.i()) && (this.H.i() == null || this.H.i().id != 489000)) {
                r7 = 1;
                final char c = 1 == true ? 1 : 0;
                setOnClickListener(new View.OnClickListener(this) { // from class: g82
                    public final /* synthetic */ m82 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = c;
                        m82 m82Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!m82Var.d()) {
                                    m82Var.e(true, false);
                                    break;
                                }
                                break;
                            default:
                                m82Var.e(false, false);
                                break;
                        }
                    }
                });
                chat = this.H.e;
                x5bVarArr2[0] = new ybc(r7);
                x5bVarArr2[r7] = new qh2(r7);
                x5bVarArr2[2] = new xba(r7);
                x5bVarArr2[3] = new zj8(trbVar, false);
                x5bVarArr2[4] = new uq9(r7);
                x5bVarArr2[5] = new qh2();
                i3 = 0;
                while (true) {
                    x5bVarArr = this.I;
                    if (i3 < x5bVarArr.length) {
                        break;
                    }
                    x5bVarArr[i3].c(chat != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            chat = this.H.e;
            x5bVarArr2[0] = new ybc(r7);
            x5bVarArr2[r7] = new qh2(r7);
            x5bVarArr2[2] = new xba(r7);
            x5bVarArr2[3] = new zj8(trbVar, false);
            x5bVarArr2[4] = new uq9(r7);
            x5bVarArr2[5] = new qh2();
            i3 = 0;
            while (true) {
                x5bVarArr = this.I;
                if (i3 < x5bVarArr.length) {
                }
                x5bVarArr[i3].c(chat != null ? r7 : false);
                i3++;
            }
        }
        this.g0 = new ul(hl.M(24.0f), this.h);
        this.h0 = new ul(hl.M(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        cv1 cv1Var = this.H;
        ps1 ps1Var = this.r;
        if (ps1Var != null) {
            int i = 0;
            x5b[] x5bVarArr = this.I;
            if (!z) {
                this.O = null;
                ps1Var.setLeftDrawable((Drawable) null);
                ps1Var.g(null, null);
                while (i < x5bVarArr.length) {
                    x5b x5bVar = x5bVarArr[i];
                    if (x5bVar != null) {
                        x5bVar.e();
                    }
                    i++;
                }
                return;
            }
            try {
                int intValue = ef7.s1(this.K).D1(cv1Var.a(), cv1Var.s4).intValue();
                x5b x5bVar2 = x5bVarArr[intValue];
                if (x5bVar2 != null) {
                    trb trbVar = this.e0;
                    if (intValue == 5) {
                        ps1Var.g(x5bVar2, "**oo**");
                        x5bVarArr[intValue].b(xrb.v0(xrb.pa, trbVar));
                        ps1Var.setLeftDrawable((Drawable) null);
                    } else {
                        ps1Var.g(null, null);
                        x5bVarArr[intValue].b(xrb.v0(xrb.pa, trbVar));
                        ps1Var.setLeftDrawable(x5bVarArr[intValue]);
                    }
                    this.O = x5bVarArr[intValue];
                    while (i < x5bVarArr.length) {
                        x5b x5bVar3 = x5bVarArr[i];
                        if (x5bVar3 != null) {
                            if (i == intValue) {
                                x5bVar3.d();
                            } else {
                                x5bVar3.e();
                            }
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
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

    public boolean a() {
        return false;
    }

    public final void b() {
        TLRPC.User user;
        int M;
        cv1 cv1Var = this.H;
        if (cv1Var != null) {
            TLRPC.User i = cv1Var.i();
            TLRPC.Chat chat = cv1Var.e;
            if (cv1Var.g4 == 3) {
                long d7 = cv1Var.d7();
                if (d7 >= 0) {
                    user = cv1Var.getMessagesController().X1(Long.valueOf(d7));
                    chat = null;
                } else {
                    chat = cv1Var.getMessagesController().M0(Long.valueOf(-d7));
                    user = null;
                }
            } else {
                user = i;
            }
            rb0 rb0Var = this.J;
            i82 i82Var = this.e;
            if (user == null) {
                if (!gd2.p0(chat)) {
                    if (chat != null) {
                        rb0Var.p = 1.0f;
                        rb0Var.p(chat);
                        if (i82Var != null) {
                            i82Var.setAnimatedEmojiDrawable(null);
                            i82Var.g(chat, rb0Var);
                            if (chat.forum) {
                                M = hl.M(ef7.s1(wec.t0).O1().J(-chat.id) ? 11.0f : 16.0f);
                            } else {
                                M = hl.M(21.0f);
                            }
                            i82Var.setRoundRadius(M);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long c = cv1Var.c();
                int i2 = this.K;
                if (!gd2.A(i2, chat, 24) || c == 0) {
                    i82Var.setAnimatedEmojiDrawable(null);
                    up4.o(i2, chat, rb0Var, i82Var);
                } else if (c > 0) {
                    TLRPC.User X1 = cv1Var.getMessagesController().X1(Long.valueOf(c));
                    rb0Var.q(X1);
                    i82Var.setAnimatedEmojiDrawable(null);
                    i82Var.g(X1, rb0Var);
                } else {
                    TLRPC.Chat M0 = cv1Var.getMessagesController().M0(Long.valueOf(-c));
                    rb0Var.p(M0);
                    i82Var.setAnimatedEmojiDrawable(null);
                    i82Var.g(M0, rb0Var);
                }
                i82Var.setRoundRadius(hl.M(21.0f));
                return;
            }
            rb0Var.q(user);
            if (jfc.B(user)) {
                rb0Var.p = 0.8f;
                rb0Var.f(12);
                if (i82Var != null) {
                    i82Var.setAnimatedEmojiDrawable(null);
                    i82Var.n(null, null, rb0Var, user);
                    return;
                }
                return;
            }
            if (jfc.u(user)) {
                rb0Var.p = 0.8f;
                rb0Var.f(21);
                if (i82Var != null) {
                    i82Var.setAnimatedEmojiDrawable(null);
                    i82Var.n(null, null, rb0Var, user);
                    return;
                }
                return;
            }
            if (jfc.D(user) && cv1Var.g4 == 3) {
                rb0Var.p = 0.8f;
                rb0Var.f(22);
                if (i82Var != null) {
                    i82Var.setAnimatedEmojiDrawable(null);
                    i82Var.n(null, null, rb0Var, user);
                    return;
                }
                return;
            }
            if (!jfc.D(user)) {
                rb0Var.p = 1.0f;
                if (i82Var != null) {
                    i82Var.setAnimatedEmojiDrawable(null);
                    i82Var.a.V(user, rb0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            rb0Var.p = 0.8f;
            rb0Var.f(1);
            if (i82Var != null) {
                i82Var.setAnimatedEmojiDrawable(null);
                i82Var.n(null, null, rb0Var, user);
            }
        }
    }

    public final ul c(long j) {
        if (j == 0) {
            return null;
        }
        ul ulVar = this.h0;
        ulVar.j(j, false);
        ulVar.k(Integer.valueOf(xrb.v0(xrb.qi, this.e0)));
        int M = hl.M(1.0f);
        ulVar.J = 0;
        ulVar.K = M;
        return ulVar;
    }

    public boolean d() {
        return false;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.T1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != lq7.l4) {
            if (i == lq7.h3) {
                n(true);
            }
        } else {
            ps1 ps1Var = this.h;
            if (ps1Var != null) {
                ps1Var.invalidate();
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
                RectF rectF = hl.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-hl.M(3.0f), -hl.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z2) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - hl.O(0.33f), imageView.getScaleX() * hl.O(12.0f), xrb.Gm);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * hl.O(7.66f), xrb.Gm);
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
        cv1 cv1Var;
        TLRPC.Chat chat;
        ImageReceiver imageReceiver;
        String str;
        lp5 z4;
        long j;
        zz1 zz1Var;
        Drawable t;
        TLRPC.User X1;
        i82 i82Var = this.e;
        if (z) {
            if (!hl.P1()) {
                Point point = hl.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            cv1Var = this.H;
            TLRPC.User i = cv1Var.i();
            chat = cv1Var.e;
            boolean z5 = chat == null && chat.monoforum;
            if (chat != null && chat.monoforum) {
                chat = cv1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
                if (chat != null) {
                    return;
                }
                if (cv1Var.i7() != 0 && (X1 = cv1Var.getMessagesController().X1(Long.valueOf(cv1Var.i7()))) != null) {
                    chat = null;
                    i = X1;
                }
            }
            imageReceiver = i82Var.getImageReceiver();
            str = imageReceiver.R;
            z4 = lp5.z();
            if (str != null && !z4.F(str, false)) {
                t = imageReceiver.t();
                if ((t instanceof BitmapDrawable) && !(t instanceof lm)) {
                    z4.K((BitmapDrawable) t, str, false);
                }
            }
            if (!cv1Var.v4) {
                if (chat != null) {
                    cv1Var.presentFragment(ProfileActivity.P2(-chat.id), z2);
                    return;
                }
                return;
            }
            qma qmaVar = this.d0;
            if (i == null) {
                boolean z6 = z3;
                if (chat != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (cv1Var.g4 == 3) {
                        bundle.putLong("topic_id", cv1Var.d7());
                    } else if (cv1Var.x4) {
                        bundle.putLong("topic_id", cv1Var.m4.e1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, qmaVar);
                    if (!z5) {
                        profileActivity.q3(cv1Var.s8);
                    }
                    profileActivity.x3(z6 ? 2 : 1);
                    cv1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (i.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (jfc.D(i)) {
                    e eVar = qmaVar.x;
                    int[] iArr = qmaVar.c;
                    int i2 = 0;
                    while (true) {
                        if (i2 < iArr.length) {
                            if (iArr[i2] > 0) {
                                break;
                            } else {
                                i2++;
                            }
                        } else if (!qmaVar.f && (eVar == null || qmaVar.r != eVar.getUserConfig().e() || qmaVar.s != 0 || !eVar.getMessagesController().F1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", cv1Var.a());
                    if (cv1Var.g4 == 3) {
                        bundle2.putLong("topic_id", cv1Var.d7());
                    }
                    lo6 lo6Var = new lo6(bundle2, qmaVar);
                    lo6Var.c = cv1Var.s8;
                    cv1Var.presentFragment(lo6Var, z2);
                    return;
                }
                if (cv1Var.g4 != 0 || z5 || jfc.w(i)) {
                    j = 0;
                } else {
                    j = 0;
                    rr0 e0 = rr0.e0(cv1Var.getCurrentAccount(), i.id);
                    if (e0 != null) {
                        cv1Var.presentFragment(e0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (cv1Var.g4 == 3) {
                    long d7 = cv1Var.d7();
                    bundle2.putBoolean("saved", true);
                    if (d7 >= j) {
                        bundle2.putLong("user_id", d7);
                    } else {
                        bundle2.putLong("chat_id", -d7);
                    }
                } else {
                    bundle2.putLong("user_id", i.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", cv1Var.a());
                    }
                }
                if (jfc.w(i)) {
                    bundle2.putLong("topic_id", cv1Var.c());
                }
                k7 k7Var = cv1Var.Z1;
                bundle2.putBoolean("reportSpam", (k7Var == null || (zz1Var = cv1Var.b1) == null || !zz1Var.d(k7Var) || cv1Var.c2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", xrb.v0(xrb.s8, this.e0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, qmaVar);
                if (!z5) {
                    profileActivity2.y3(cv1Var.t8, cv1Var.u8, cv1Var.v8);
                }
                profileActivity2.x3(z7 ? 2 : 1);
                cv1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        cv1Var = this.H;
        TLRPC.User i3 = cv1Var.i();
        chat = cv1Var.e;
        if (chat == null) {
        }
        if (chat != null) {
            chat = cv1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
            if (chat != null) {
            }
        }
        imageReceiver = i82Var.getImageReceiver();
        str = imageReceiver.R;
        z4 = lp5.z();
        if (str != null) {
            t = imageReceiver.t();
            if (t instanceof BitmapDrawable) {
                z4.K((BitmapDrawable) t, str, false);
            }
        }
        if (!cv1Var.v4) {
        }
    }

    public final void g(int i, boolean z) {
        owb owbVar = this.G;
        if (owbVar != null) {
            boolean z2 = this.n0;
            if (i != 0 || this.U) {
                fm0 fm0Var = this.a;
                if (z2) {
                    fm0Var.a(false, z);
                } else {
                    fm0Var.a(true, z);
                    owbVar.b(i);
                }
            }
        }
    }

    public de0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.b0;
    }

    public int getLeftPadding() {
        return this.M;
    }

    public qma getSharedMediaPreloader() {
        return this.d0;
    }

    public TextPaint getSubtitlePaint() {
        ps1 ps1Var = this.r;
        return ps1Var != null ? ps1Var.getTextPaint() : this.s.getPaint();
    }

    public View getSubtitleTextView() {
        ps1 ps1Var = this.r;
        if (ps1Var != null) {
            return ps1Var;
        }
        in inVar = this.s;
        if (inVar != null) {
            return inVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public xpa getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        ps1 ps1Var = this.h;
        float max = ps1Var != null ? Math.max(0.0f, ps1Var.getExactWidthIncludeDrawables()) : 0.0f;
        ps1 ps1Var2 = this.r;
        if (ps1Var2 != null) {
            max = Math.max(max, ps1Var2.getExactWidthIncludeDrawables());
        }
        i82 i82Var = this.e;
        return (int) (max + ((i82Var == null || i82Var.getVisibility() != 0) ? hl.M(34.0f) : hl.M(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        if (charSequence != null) {
            charSequence = bw3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (z || z2 || z3) {
            this.p0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof px9) || ((px9) this.h.getRightDrawable2()).f != i) {
                px9 px9Var = new px9(i);
                px9Var.b(xrb.v0(i == 2 ? xrb.p7 : xrb.B8, this.e0));
                this.h.j(px9Var);
                this.r0 = xd6.M0(i == 2 ? 2131744992 : 2131745582, null);
                this.o0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.t0 = mutate;
            int i2 = xrb.qi;
            trb trbVar = this.e0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            vsb.x(this, mutate, i2, trbVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.u0 = mutate2;
            vsb.x(this, mutate2, xrb.ri, this.e0, mode);
            this.h.j(new jn2(this.t0, this.u0));
            this.o0 = true;
            this.r0 = xd6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof px9) {
            this.h.j(null);
            this.o0 = false;
            this.r0 = null;
        }
        if (z5 || ig3.f(emojiStatus) != 0) {
            if ((this.h.getRightDrawable() instanceof vl) && (((vl) this.h.getRightDrawable()).a instanceof wl)) {
                ((wl) ((vl) this.h.getRightDrawable()).a).o(this.h);
            }
            if (ig3.f(emojiStatus) != 0) {
                this.g0.j(ig3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.s0 = mutate3;
                vsb.x(this, mutate3, xrb.qi, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(xrb.v0(xrb.qi, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = xd6.M0(2131754797, null);
        } else {
            this.h.i(null);
            this.q0 = null;
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.l(z6);
        }
    }

    public final void i(int i, int i2) {
        ps1 ps1Var = this.h;
        vsb.q(ps1Var);
        ps1 ps1Var2 = this.r;
        vsb.q(ps1Var2);
        ps1Var.setTextColor(i);
        ps1Var2.setTextColor(i2);
        ps1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        ps1 ps1Var = this.h;
        ps1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = xd6.M0(2131747620, null);
            } else {
                this.r0 = null;
            }
            ps1Var.j(drawable2);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.l(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        rb0 rb0Var = this.J;
        rb0Var.q(user);
        boolean B = jfc.B(user);
        i82 i82Var = this.e;
        if (B) {
            rb0Var.f(12);
            rb0Var.p = 0.8f;
            if (i82Var != null) {
                i82Var.n(null, null, rb0Var, user);
                return;
            }
            return;
        }
        if (jfc.u(user)) {
            rb0Var.f(21);
            rb0Var.p = 0.8f;
            if (i82Var != null) {
                i82Var.n(null, null, rb0Var, user);
                return;
            }
            return;
        }
        if (!jfc.D(user) || z) {
            rb0Var.p = 1.0f;
            if (i82Var != null) {
                i82Var.g(user, rb0Var);
                return;
            }
            return;
        }
        rb0Var.f(1);
        rb0Var.p = 0.8f;
        if (i82Var != null) {
            i82Var.n(null, null, rb0Var, user);
        }
    }

    public final void l() {
        int i = this.W;
        String M0 = i == 2 ? xd6.M0(2131742856, null) : i == 1 ? xd6.M0(2131751766, null) : i == 5 ? xd6.M0(2131743457, null) : i == 4 ? xd6.M0(2131751764, null) : null;
        trb trbVar = this.e0;
        in inVar = this.s;
        ps1 ps1Var = this.r;
        if (M0 == null) {
            CharSequence charSequence = this.a0;
            if (charSequence != null) {
                if (ps1Var != null) {
                    ps1Var.k(charSequence);
                    this.a0 = null;
                    Integer num = this.c0;
                    if (num != null) {
                        ps1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.b0;
                        if (i2 >= 0) {
                            vsb.W(ps1Var, i2, trbVar);
                            ps1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (inVar != null) {
                    inVar.c(charSequence, !xd6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        inVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            vsb.U(inVar, i3, trbVar);
                            inVar.setTag(Integer.valueOf(this.b0));
                        }
                    }
                }
            }
        } else if (ps1Var != null) {
            if (this.a0 == null) {
                this.a0 = ps1Var.getText();
            }
            ps1Var.k(M0);
            Integer num3 = this.c0;
            if (num3 != null) {
                ps1Var.setTextColor(num3.intValue());
            } else {
                int i4 = xrb.B8;
                vsb.W(ps1Var, i4, trbVar);
                ps1Var.setTag(Integer.valueOf(i4));
            }
        } else if (inVar != null) {
            if (this.a0 == null) {
                this.a0 = inVar.getText();
            }
            inVar.c(M0, !xd6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                inVar.setTextColor(num4.intValue());
            } else {
                int i5 = xrb.B8;
                vsb.U(inVar, i5, trbVar);
                inVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.l(true);
        }
    }

    public final void m() {
        TLRPC.UserStatus userStatus;
        boolean z;
        cv1 cv1Var = this.H;
        if (cv1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = cv1Var.s8;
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
                    TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == wec.h(i).e()) && X1.status.expires > 10000)) {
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
        trb trbVar = this.e0;
        boolean[] zArr = this.S;
        in inVar = this.s;
        ps1 ps1Var = this.r;
        ps1 ps1Var2 = this.h;
        int i7 = this.K;
        cv1 cv1Var = this.H;
        if (cv1Var != null) {
            if (cv1Var.g4 == 6) {
                String str = cv1Var.e4.link;
                s41[] s41VarArr = s41.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User i8 = cv1Var.i();
            TLRPC.Chat chat = cv1Var.e;
            boolean z4 = jfc.D(i8) && cv1Var.g4 == 0 && cv1Var.getMessagesController().F1().c() >= 3 && (this.v0 || ef7.e1().getInt("savedmsgschatshint", 0) < 3);
            if (((jfc.D(i8) && !z4) || jfc.B(i8) || ((i8 != null && i8.id == 489000) || ((i = cv1Var.g4) != 0 && i != 8))) && cv1Var.g4 != 3) {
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
                    ef7.e1().edit().putInt("savedmsgschatshint", ef7.e1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = ef7.s1(i7).C1(cv1Var.a(), cv1Var.s4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (C1 != null && C1.length() != 0 && (!gd2.T(chat) || chat.megagroup)) {
                if (cv1Var.i8() && ps1Var2.getTag() != null) {
                    ps1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.R;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.R = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ps1Var2, (Property<ps1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 1.0f));
                        this.R.addListener(new l82(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        ps1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer D1 = ef7.s1(i7).D1(cv1Var.a(), cv1Var.s4);
                charSequence = (D1 == null || D1.intValue() != 5) ? C1 : bw3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (cv1Var.i8() && !cv1Var.x4) {
                    if (ps1Var2.getTag() == null) {
                        ps1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.R;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.R = null;
                        }
                        if (!z) {
                            ps1Var2.setTranslationY(hl.M(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.R = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(ps1Var2, (Property<ps1, Float>) property2, hl.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.R.addListener(new l82(this, (byte) 0));
                            this.R.setDuration(180L);
                            this.R.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i9 = cv1Var.g4;
                if (i9 != 8) {
                    if (i9 == 3) {
                        ex9 F1 = cv1Var.getMessagesController().F1();
                        long d7 = cv1Var.d7();
                        ArrayList arrayList = F1.j;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            dx9 dx9Var = (dx9) arrayList.get(i10);
                            if (dx9Var.a == d7) {
                                i5 = dx9Var.e;
                                break;
                            }
                            i10++;
                        }
                        charSequence = xd6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (cv1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f = ef7.s1(i7).h4.f(chat.id, cv1Var.c());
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
                                G = xd6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = xd6.a0(null, null, 2131743659, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = cv1Var.s8;
                            int i11 = this.V;
                            if (gd2.T(chat)) {
                                if (chatFull == null || (i2 = chatFull.participants_count) == 0) {
                                    G = chat.megagroup ? chatFull == null ? xd6.M0(2131748525, null).toLowerCase() : chat.has_geo ? xd6.M0(2131748388, null).toLowerCase() : gd2.t0(chat) ? xd6.M0(2131748384, null).toLowerCase() : xd6.M0(2131748387, null).toLowerCase() : gd2.t0(chat) ? xd6.M0(2131752280, null).toLowerCase() : xd6.M0(2131752291, null).toLowerCase();
                                } else if (chat.megagroup) {
                                    G = i11 > 1 ? uv6.o(xd6.G(i2, "Members", new Object[0]), ", ", xd6.G(Math.min(i11, chatFull.participants_count), "OnlineCount", new Object[0])) : xd6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean B1 = hl.B1();
                                    int i12 = chatFull.participants_count;
                                    if (B1) {
                                        iArr[0] = i12;
                                        S = String.valueOf(i12);
                                    } else {
                                        S = xd6.S(iArr, i12);
                                    }
                                    G = chat.megagroup ? xd6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : xd6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (gd2.k0(chat)) {
                                G = xd6.M0(2131742379, null);
                            } else if (gd2.l0(chat)) {
                                G = xd6.M0(2131742385, null);
                            } else {
                                int i13 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i13 = chatParticipants.participants.size();
                                }
                                G = (i11 <= 1 || i13 == 0) ? xd6.G(i13, "Members", new Object[0]) : uv6.o(xd6.G(i13, "Members", new Object[0]), ", ", xd6.G(i11, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (i8 != null) {
                                TLRPC.User X1 = ef7.s1(i7).X1(Long.valueOf(i8.id));
                                if (X1 != null) {
                                    i8 = X1;
                                }
                                if (!jfc.B(i8)) {
                                    long j = i8.id;
                                    if (j != 489000) {
                                        if (j == wec.h(i7).e()) {
                                            charSequence = z5 ? hl.E2(xd6.M0(2131745612, null), false) : xd6.M0(2131752146, null);
                                        } else {
                                            long j2 = i8.id;
                                            if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                                z2 = false;
                                                charSequence = xd6.M0(2131745281, null);
                                            } else if (ef7.K2(i8)) {
                                                charSequence = xd6.M0(2131743970, null);
                                            } else if (i8.bot) {
                                                int i14 = i8.bot_active_users;
                                                charSequence = i14 != 0 ? xd6.H(',', "BotUsers", i14) : jfc.e(i8);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = xd6.d0(i7, i8, zArr, this.f0 ? this.T : null);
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
                } else if (cv1Var.i4) {
                    charSequence = xd6.M0(2131752176, null);
                    z3 = false;
                } else {
                    if (cv1Var.c() == 0) {
                        p2c p2cVar = cv1Var.getMessagesController().h4;
                        long j3 = -cv1Var.a();
                        int size = (!p2cVar.e(j3) || (l = p2cVar.l(j3)) == null) ? 0 : l.size();
                        G = size > 0 ? xd6.H(',', "Chats", size) : xd6.M0(2131752176, null);
                    } else {
                        TLRPC.TL_forumTopic f2 = ef7.s1(i7).h4.f(chat.id, cv1Var.c());
                        int i15 = f2 != null ? f2.totalMessagesCount : 0;
                        G = i15 > 0 ? xd6.G(i15, "messages", Integer.valueOf(i15)) : xd6.a0(null, null, 2131743659, up4.j(i7, chat, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.b0 = z3 ? xrb.pa : xrb.B8;
            if (this.a0 != null) {
                this.a0 = charSequence;
            } else if (ps1Var != null) {
                ps1Var.k(charSequence);
                Integer num = this.c0;
                if (num == null) {
                    vsb.W(ps1Var, this.b0, trbVar);
                    ps1Var.setTag(Integer.valueOf(this.b0));
                } else {
                    ps1Var.setTextColor(num.intValue());
                }
            } else {
                inVar.c(charSequence, z, true);
                Integer num2 = this.c0;
                if (num2 == null) {
                    vsb.U(inVar, this.b0, trbVar);
                    inVar.setTag(Integer.valueOf(this.b0));
                } else {
                    inVar.setTextColor(num2.intValue());
                }
            }
            a aVar = this.A0;
            if (aVar != null) {
                aVar.l(z);
            }
        }
    }

    public boolean o() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        cv1 cv1Var = this.H;
        if (cv1Var != null) {
            int i = this.K;
            lq7.f(i).b(this, lq7.T1);
            lq7.e().b(this, lq7.l4);
            if (cv1Var.g4 == 3) {
                lq7.f(i).b(this, lq7.h3);
            }
            this.W = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        ul ulVar = this.g0;
        if (ulVar != null) {
            ulVar.a();
        }
        ul ulVar2 = this.h0;
        if (ulVar2 != null) {
            ulVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cv1 cv1Var = this.H;
        if (cv1Var != null) {
            int i = this.K;
            lq7.f(i).n(this, lq7.T1);
            lq7.e().n(this, lq7.l4);
            if (cv1Var.g4 == 3) {
                lq7.f(i).n(this, lq7.h3);
            }
        }
        ul ulVar = this.g0;
        if (ulVar != null) {
            ulVar.b();
        }
        ul ulVar2 = this.h0;
        if (ulVar2 != null) {
            ulVar2.b();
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
        ps1 ps1Var = this.r;
        if (ps1Var != null) {
            sb.append(ps1Var.getText());
        } else {
            in inVar = this.s;
            if (inVar != null) {
                sb.append(inVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, xd6.M0(2131747505, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        i82 i82Var = this.e;
        int measuredHeight = (((currentActionBarHeight - i82Var.getMeasuredHeight()) - 2) / 2) + (this.L ? hl.m : 0);
        int M = hl.M(this.m0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.M + 1;
        int i6 = measuredHeight + 1;
        i82Var.layout(i5, i6, i82Var.getMeasuredWidth() + i5, i82Var.getMeasuredHeight() + i6);
        int i7 = this.M;
        int visibility = i82Var.getVisibility();
        boolean z2 = this.m0;
        int M2 = i7 + hl.M(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.N;
        xpa xpaVar = (xpa) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        ps1 ps1Var = this.h;
        if (visibility2 != 8) {
            ps1Var.layout(M2, (hl.M(1.66f) + measuredHeight) - ps1Var.getPaddingTop(), ps1Var.getMeasuredWidth() + M2, ps1Var.getPaddingBottom() + ((hl.M(1.66f) + (ps1Var.getTextHeight() + measuredHeight)) - ps1Var.getPaddingTop()));
            if (xpaVar != null) {
                xpaVar.layout(M2, hl.M(1.66f) + measuredHeight, xpaVar.getMeasuredWidth() + M2, hl.M(1.66f) + xpaVar.getTextHeight() + measuredHeight);
            }
        } else {
            ps1Var.layout(M2, (hl.M(11.0f) + measuredHeight) - ps1Var.getPaddingTop(), ps1Var.getMeasuredWidth() + M2, ps1Var.getPaddingBottom() + ((hl.M(11.0f) + (ps1Var.getTextHeight() + measuredHeight)) - ps1Var.getPaddingTop()));
            if (xpaVar != null) {
                xpaVar.layout(M2, hl.M(10.0f) + measuredHeight, xpaVar.getMeasuredWidth() + M2, hl.M(10.0f) + xpaVar.getTextHeight() + measuredHeight);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(hl.M(29.0f) + this.M, hl.M(27.33f) + measuredHeight, imageView.getMeasuredWidth() + hl.M(29.0f) + this.M, imageView.getMeasuredHeight() + hl.M(27.33f) + measuredHeight);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(hl.M(19.333f) + this.M, measuredHeight - hl.M(8.0f), imageView2.getMeasuredWidth() + hl.M(19.333f) + this.M, imageView2.getMeasuredHeight() + (measuredHeight - hl.M(8.0f)));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.layout(hl.M(28.0f) + this.M, hl.M(24.0f) + measuredHeight, imageView3.getMeasuredWidth() + hl.M(28.0f) + this.M, imageView3.getMeasuredHeight() + hl.M(24.0f) + measuredHeight);
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.layout(hl.M(28.0f) + this.M, hl.M(24.0f) + measuredHeight, imageView4.getMeasuredWidth() + hl.M(28.0f) + this.M, imageView4.getMeasuredHeight() + hl.M(24.0f) + measuredHeight);
        }
        ps1 ps1Var2 = this.r;
        if (ps1Var2 != null) {
            ps1Var2.layout(M2, M, ps1Var2.getMeasuredWidth() + M2, ps1Var2.getTextHeight() + M);
        } else {
            in inVar = this.s;
            if (inVar != null) {
                inVar.layout(M2, M, inVar.getMeasuredWidth() + M2, inVar.getTextHeight() + M);
            }
        }
        xpa xpaVar2 = (xpa) this.w.get();
        if (xpaVar2 != null) {
            xpaVar2.layout(M2, M, xpaVar2.getMeasuredWidth() + M2, xpaVar2.getTextHeight() + M);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        i82 i82Var = this.e;
        int M = size - hl.M((i82Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        i82Var.measure(View.MeasureSpec.makeMeasureSpec(hl.M(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(hl.M(32.0f), TLObject.FLAG_31);
        ps1 ps1Var = this.h;
        ps1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        in inVar = this.s;
        ps1 ps1Var2 = this.r;
        if (ps1Var2 != null) {
            ps1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_31));
        } else if (inVar != null) {
            inVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_31));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(hl.M(14.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(14.0f), TLObject.FLAG_30));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(hl.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(34.0f), TLObject.FLAG_30));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i3 = this.P;
        AtomicReference atomicReference = this.n;
        if (i3 != -1 && i3 != size && i3 > size) {
            this.Q = i3;
            View view = (xpa) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            xpa xpaVar = new xpa(getContext());
            atomicReference.set(xpaVar);
            int i4 = xrb.A8;
            trb trbVar = this.e0;
            vsb.W(xpaVar, i4, trbVar);
            xpaVar.setTextSizePx(hl.M(this.m0 ? 17.5f : 18.0f));
            xpaVar.setGravity(3);
            xpaVar.setTypeface(hl.o());
            xpaVar.setLeftDrawableTopPadding(-hl.M(1.3f));
            xpaVar.i(ps1Var.getRightDrawable());
            xpaVar.j(ps1Var.getRightDrawable2());
            xpaVar.setRightDrawableOutside(ps1Var.getRightDrawableOutside());
            xpaVar.setLeftDrawable(ps1Var.getLeftDrawable());
            xpaVar.l(ps1Var.getText(), false);
            ViewPropertyAnimator duration = xpaVar.animate().alpha(0.0f).setDuration(350L);
            v43 v43Var = v43.h;
            duration.setInterpolator(v43Var).withEndAction(new e82(this, (byte) 0)).start();
            addView(xpaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (xpa) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            xpa xpaVar2 = new xpa(getContext());
            atomicReference2.set(xpaVar2);
            int i5 = xrb.B8;
            vsb.W(xpaVar2, i5, trbVar);
            xpaVar2.setTag(Integer.valueOf(i5));
            xpaVar2.setTextSizePx(hl.M(this.m0 ? 13.5f : 14.0f));
            xpaVar2.setGravity(3);
            if (ps1Var2 != null) {
                xpaVar2.l(ps1Var2.getText(), false);
            } else if (inVar != null) {
                xpaVar2.l(inVar.getText(), false);
            }
            xpaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(v43Var).withEndAction(new e82(this, (byte) 1)).start();
            addView(xpaVar2);
            setClipChildren(false);
        }
        xpa xpaVar3 = (xpa) atomicReference.get();
        if (xpaVar3 != null) {
            xpaVar3.measure(tn8.f((i82Var.getVisibility() == 0 ? 54 : 0) + 16, this.Q, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(24.0f), TLObject.FLAG_31));
        }
        this.P = size;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        w41 w41Var = this.i0;
        e82 e82Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            w41Var.c(true);
            hl.r(e82Var);
            hl.e3(e82Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            w41Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            hl.r(e82Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        rb0 rb0Var = this.J;
        rb0Var.p(chat);
        i82 i82Var = this.e;
        if (i82Var != null) {
            i82Var.g(chat, rb0Var);
            i82Var.setRoundRadius(hl.M(gd2.c0(chat) ? (chat == null || !ef7.s1(wec.t0).O1().J(-chat.id)) ? 16.0f : 11.0f : 21.0f));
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
            ps1 ps1Var = this.r;
            if (ps1Var != null) {
                ps1Var.k(charSequence);
            } else {
                in inVar = this.s;
                if (inVar != null) {
                    inVar.setText(charSequence);
                }
            }
        } else {
            this.a0 = charSequence;
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.l(true);
        }
    }

    public void setTitle(CharSequence charSequence) {
        h(charSequence, false, false, false, false, false, null, false);
    }

    public void setUserAvatar(TLRPC.User user) {
        k(user, false);
    }

    @Override // qrb
    public final void updateColors() {
        x5b x5bVar = this.O;
        trb trbVar = this.e0;
        if (x5bVar != null) {
            x5bVar.b(xrb.v0(xrb.pa, trbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int v0 = xrb.v0(xrb.qi, trbVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || v0 != this.y0) {
                this.y0 = v0;
                porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        ul ulVar = this.h0;
        if (ulVar != null) {
            ulVar.k(Integer.valueOf(xrb.v0(xrb.qi, trbVar)));
        }
        ul ulVar2 = this.g0;
        if (ulVar2 != null) {
            ulVar2.k(Integer.valueOf(xrb.v0(xrb.qi, trbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int v02 = xrb.v0(xrb.qi, trbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || v02 != this.y0) {
                this.y0 = v02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int v03 = xrb.v0(xrb.ri, trbVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || v03 != this.z0) {
                this.z0 = v03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        ps1 ps1Var = this.h;
        if (ps1Var != null) {
            try {
                if (ps1Var.getRightDrawable2() instanceof px9) {
                    px9 px9Var = (px9) ps1Var.getRightDrawable2();
                    px9Var.b(xrb.v0(px9Var.f == 2 ? xrb.p7 : xrb.B8, trbVar));
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        invalidate();
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void f() {
    }

    @Override // d94
    public final void X(float f, int i) {
    }
}
