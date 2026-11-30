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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class l82 extends FrameLayout implements b94, ap7, hqb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final hvb G;
    public final cv1 H;
    public final r4b[] I;
    public final rb0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public r4b O;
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
    public final kla d0;
    public final h82 e;
    public final kqb e0;
    public final boolean f;
    public boolean f0;
    public final tl g0;
    public final ps1 h;
    public final tl h0;
    public final w41 i0;
    public final d82 j0;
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
    public final hn s;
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
    public l82(Context context, e eVar, boolean z, kqb kqbVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        TLRPC.Chat chat;
        int i3;
        r4b[] r4bVarArr;
        int i4;
        t43 t43Var = t43.h;
        this.a = new fm0(0, this, t43Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        r4b[] r4bVarArr2 = new r4b[6];
        this.I = r4bVarArr2;
        this.J = new rb0((kqb) null);
        this.K = pdc.t0;
        this.L = true;
        this.M = gl.M(8.0f);
        this.N = 0;
        this.P = -1;
        this.Q = -1;
        this.S = new boolean[1];
        this.T = new boolean[1];
        this.V = -1;
        this.b0 = -1;
        this.f0 = false;
        this.i0 = new w41(this);
        this.j0 = new d82(this, (byte) 2);
        this.o0 = false;
        this.p0 = false;
        this.q0 = null;
        this.r0 = null;
        this.e0 = kqbVar;
        boolean z3 = eVar instanceof cv1;
        if (z3) {
            this.H = (cv1) eVar;
        }
        cv1 cv1Var = this.H;
        boolean z4 = cv1Var != null && ((i4 = cv1Var.g4) == 0 || i4 == 8) && !cec.B(cv1Var.h()) && (this.H.h() == null || this.H.h().id != 489000);
        h82 h82Var = new h82(this, context, eVar, z4, kqbVar);
        this.e = h82Var;
        if (z3 || (eVar instanceof k2c)) {
            cv1 cv1Var2 = this.H;
            if (cv1Var2 == null || ((i = cv1Var2.g4) != 5 && i != 9 && i != 6 && i != 8 && !cec.w(cv1Var2.f))) {
                this.d0 = new kla(eVar);
            }
            cv1 cv1Var3 = this.H;
            if (cv1Var3 != null) {
                if (cv1Var3.j8()) {
                    cv1 cv1Var4 = this.H;
                    if (cv1Var4.m4 != null) {
                    }
                    z2 = true;
                    this.f = z2;
                    if (z2) {
                        h82Var.setVisibility(8);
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
        h82Var.setContentDescription(sc6.M0(2131754793, null));
        h82Var.setRoundRadius(gl.M(21.0f));
        addView(h82Var);
        if (z4) {
            cv1 cv1Var5 = this.H;
            TLRPC.Chat chat2 = cv1Var5 != null ? cv1Var5.e : null;
            if (chat2 != null && chat2.linked_community_id != 0) {
                g1f.b(h82Var, 0.05f, 1.2f);
            }
            final byte b = 0;
            h82Var.setOnClickListener(new View.OnClickListener(this) { // from class: f82
                public final /* synthetic */ l82 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    l82 l82Var = this.b;
                    switch (b2) {
                        case 0:
                            if (!l82Var.d()) {
                                l82Var.e(true, false);
                                break;
                            }
                            break;
                        default:
                            l82Var.e(false, false);
                            break;
                    }
                }
            });
        }
        ps1 ps1Var = new ps1(context, atomicReference);
        this.h = ps1Var;
        ps1Var.setEllipsizeByGradient(true);
        nrb.W(ps1Var, pqb.A8, kqbVar);
        ps1Var.setTextSize(18);
        ps1Var.setGravity(3);
        ps1Var.setTypeface(gl.o());
        ps1Var.setLeftDrawableTopPadding(-gl.M(1.3f));
        ps1Var.setCanHideRightDrawable(false);
        ps1Var.setRightDrawableOutside(true);
        ps1Var.setPadding(0, gl.M(6.0f), 0, gl.M(12.0f));
        addView(ps1Var);
        if (o()) {
            hn hnVar = new hn(context, true, true, true);
            this.s = hnVar;
            hnVar.b(0.3f, 320L, t43Var);
            hnVar.setEllipsizeByGradient(true);
            int i6 = pqb.B8;
            nrb.U(hnVar, i6, kqbVar);
            hnVar.setTag(Integer.valueOf(i6));
            hnVar.setTextSize(gl.M(14.0f));
            hnVar.setGravity(3);
            hnVar.setPadding(0, 0, gl.M(10.0f), 0);
            hnVar.setTranslationY(-gl.M(1.0f));
            addView(hnVar);
        } else {
            ps1 ps1Var2 = new ps1(context, atomicReference2);
            this.r = ps1Var2;
            ps1Var2.setEllipsizeByGradient(true);
            int i7 = pqb.B8;
            nrb.W(ps1Var2, i7, kqbVar);
            ps1Var2.setTag(Integer.valueOf(i7));
            ps1Var2.setTextSize(14);
            ps1Var2.setGravity(3);
            ps1Var2.setPadding(0, 0, gl.M(10.0f), 0);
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
            hvb hvbVar = new hvb(context, kqbVar);
            this.G = hvbVar;
            imageView2.setImageDrawable(hvbVar);
            hvbVar.k = true;
            hvbVar.b.setColor(0);
            addView(imageView2);
            this.U = z;
            imageView2.setOnClickListener(new ub1((Object) this, (Object) kqbVar, (byte) 13));
            if (z) {
                imageView2.setContentDescription(sc6.M0(2131745229, null));
            } else {
                imageView2.setContentDescription(sc6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.E = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            nrb.s(imageView3, pqb.s8, kqbVar, PorterDuff.Mode.SRC_IN);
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
            if (cv1Var6.j8()) {
                cv1 cv1Var7 = this.H;
                if (!cv1Var7.x4) {
                }
            }
            if (!cec.B(this.H.h()) && (this.H.h() == null || this.H.h().id != 489000)) {
                r7 = 1;
                final char c = 1 == true ? 1 : 0;
                setOnClickListener(new View.OnClickListener(this) { // from class: f82
                    public final /* synthetic */ l82 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = c;
                        l82 l82Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!l82Var.d()) {
                                    l82Var.e(true, false);
                                    break;
                                }
                                break;
                            default:
                                l82Var.e(false, false);
                                break;
                        }
                    }
                });
                chat = this.H.e;
                r4bVarArr2[0] = new rac(r7);
                r4bVarArr2[r7] = new ph2(r7);
                r4bVarArr2[2] = new raa(r7);
                r4bVarArr2[3] = new ri8(kqbVar, false);
                r4bVarArr2[4] = new np9(r7);
                r4bVarArr2[5] = new ph2();
                i3 = 0;
                while (true) {
                    r4bVarArr = this.I;
                    if (i3 < r4bVarArr.length) {
                        break;
                    }
                    r4bVarArr[i3].c(chat != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            chat = this.H.e;
            r4bVarArr2[0] = new rac(r7);
            r4bVarArr2[r7] = new ph2(r7);
            r4bVarArr2[2] = new raa(r7);
            r4bVarArr2[3] = new ri8(kqbVar, false);
            r4bVarArr2[4] = new np9(r7);
            r4bVarArr2[5] = new ph2();
            i3 = 0;
            while (true) {
                r4bVarArr = this.I;
                if (i3 < r4bVarArr.length) {
                }
                r4bVarArr[i3].c(chat != null ? r7 : false);
                i3++;
            }
        }
        this.g0 = new tl(gl.M(24.0f), this.h);
        this.h0 = new tl(gl.M(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        cv1 cv1Var = this.H;
        ps1 ps1Var = this.r;
        if (ps1Var != null) {
            int i = 0;
            r4b[] r4bVarArr = this.I;
            if (!z) {
                this.O = null;
                ps1Var.setLeftDrawable((Drawable) null);
                ps1Var.g(null, null);
                while (i < r4bVarArr.length) {
                    r4b r4bVar = r4bVarArr[i];
                    if (r4bVar != null) {
                        r4bVar.e();
                    }
                    i++;
                }
                return;
            }
            try {
                int intValue = ce7.s1(this.K).D1(cv1Var.a(), cv1Var.s4).intValue();
                r4b r4bVar2 = r4bVarArr[intValue];
                if (r4bVar2 != null) {
                    kqb kqbVar = this.e0;
                    if (intValue == 5) {
                        ps1Var.g(r4bVar2, "**oo**");
                        r4bVarArr[intValue].b(pqb.v0(pqb.pa, kqbVar));
                        ps1Var.setLeftDrawable((Drawable) null);
                    } else {
                        ps1Var.g(null, null);
                        r4bVarArr[intValue].b(pqb.v0(pqb.pa, kqbVar));
                        ps1Var.setLeftDrawable(r4bVarArr[intValue]);
                    }
                    this.O = r4bVarArr[intValue];
                    while (i < r4bVarArr.length) {
                        r4b r4bVar3 = r4bVarArr[i];
                        if (r4bVar3 != null) {
                            if (i == intValue) {
                                r4bVar3.d();
                            } else {
                                r4bVar3.e();
                            }
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    public boolean a() {
        return false;
    }

    public final void b() {
        TLRPC.User user;
        int M;
        cv1 cv1Var = this.H;
        if (cv1Var != null) {
            TLRPC.User h = cv1Var.h();
            TLRPC.Chat chat = cv1Var.e;
            if (cv1Var.g4 == 3) {
                long e7 = cv1Var.e7();
                if (e7 >= 0) {
                    user = cv1Var.getMessagesController().X1(Long.valueOf(e7));
                    chat = null;
                } else {
                    chat = cv1Var.getMessagesController().M0(Long.valueOf(-e7));
                    user = null;
                }
            } else {
                user = h;
            }
            rb0 rb0Var = this.J;
            h82 h82Var = this.e;
            if (user == null) {
                if (!fd2.p0(chat)) {
                    if (chat != null) {
                        rb0Var.p = 1.0f;
                        rb0Var.p(chat);
                        if (h82Var != null) {
                            h82Var.setAnimatedEmojiDrawable(null);
                            h82Var.g(chat, rb0Var);
                            if (chat.forum) {
                                M = gl.M(ce7.s1(pdc.t0).O1().J(-chat.id) ? 11.0f : 16.0f);
                            } else {
                                M = gl.M(21.0f);
                            }
                            h82Var.setRoundRadius(M);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long c = cv1Var.c();
                int i = this.K;
                if (!fd2.A(i, chat, 24) || c == 0) {
                    h82Var.setAnimatedEmojiDrawable(null);
                    pp4.o(i, chat, rb0Var, h82Var);
                } else if (c > 0) {
                    TLRPC.User X1 = cv1Var.getMessagesController().X1(Long.valueOf(c));
                    rb0Var.q(X1);
                    h82Var.setAnimatedEmojiDrawable(null);
                    h82Var.g(X1, rb0Var);
                } else {
                    TLRPC.Chat M0 = cv1Var.getMessagesController().M0(Long.valueOf(-c));
                    rb0Var.p(M0);
                    h82Var.setAnimatedEmojiDrawable(null);
                    h82Var.g(M0, rb0Var);
                }
                h82Var.setRoundRadius(gl.M(21.0f));
                return;
            }
            rb0Var.q(user);
            if (cec.B(user)) {
                rb0Var.p = 0.8f;
                rb0Var.f(12);
                if (h82Var != null) {
                    h82Var.setAnimatedEmojiDrawable(null);
                    h82Var.n(null, null, rb0Var, user);
                    return;
                }
                return;
            }
            if (cec.u(user)) {
                rb0Var.p = 0.8f;
                rb0Var.f(21);
                if (h82Var != null) {
                    h82Var.setAnimatedEmojiDrawable(null);
                    h82Var.n(null, null, rb0Var, user);
                    return;
                }
                return;
            }
            if (cec.D(user) && cv1Var.g4 == 3) {
                rb0Var.p = 0.8f;
                rb0Var.f(22);
                if (h82Var != null) {
                    h82Var.setAnimatedEmojiDrawable(null);
                    h82Var.n(null, null, rb0Var, user);
                    return;
                }
                return;
            }
            if (!cec.D(user)) {
                rb0Var.p = 1.0f;
                if (h82Var != null) {
                    h82Var.setAnimatedEmojiDrawable(null);
                    h82Var.a.V(user, rb0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            rb0Var.p = 0.8f;
            rb0Var.f(1);
            if (h82Var != null) {
                h82Var.setAnimatedEmojiDrawable(null);
                h82Var.n(null, null, rb0Var, user);
            }
        }
    }

    public final tl c(long j) {
        if (j == 0) {
            return null;
        }
        tl tlVar = this.h0;
        tlVar.j(j, false);
        tlVar.k(Integer.valueOf(pqb.v0(pqb.qi, this.e0)));
        int M = gl.M(1.0f);
        tlVar.J = 0;
        tlVar.K = M;
        return tlVar;
    }

    public boolean d() {
        return false;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.T1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != ep7.l4) {
            if (i == ep7.i3) {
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
                RectF rectF = gl.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-gl.M(3.0f), -gl.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z2) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - gl.O(0.33f), imageView.getScaleX() * gl.O(12.0f), pqb.Gm);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * gl.O(7.66f), pqb.Gm);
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
        ho5 z4;
        long j;
        zz1 zz1Var;
        Drawable t;
        TLRPC.User X1;
        h82 h82Var = this.e;
        if (z) {
            if (!gl.P1()) {
                Point point = gl.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            cv1Var = this.H;
            TLRPC.User h = cv1Var.h();
            chat = cv1Var.e;
            boolean z5 = chat == null && chat.monoforum;
            if (chat != null && chat.monoforum) {
                chat = cv1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
                if (chat != null) {
                    return;
                }
                if (cv1Var.j7() != 0 && (X1 = cv1Var.getMessagesController().X1(Long.valueOf(cv1Var.j7()))) != null) {
                    chat = null;
                    h = X1;
                }
            }
            imageReceiver = h82Var.getImageReceiver();
            str = imageReceiver.R;
            z4 = ho5.z();
            if (str != null && !z4.F(str, false)) {
                t = imageReceiver.t();
                if ((t instanceof BitmapDrawable) && !(t instanceof km)) {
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
            kla klaVar = this.d0;
            if (h == null) {
                boolean z6 = z3;
                if (chat != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (cv1Var.g4 == 3) {
                        bundle.putLong("topic_id", cv1Var.e7());
                    } else if (cv1Var.x4) {
                        bundle.putLong("topic_id", cv1Var.m4.e1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, klaVar);
                    if (!z5) {
                        profileActivity.q3(cv1Var.r8);
                    }
                    profileActivity.x3(z6 ? 2 : 1);
                    cv1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (h.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (cec.D(h)) {
                    e eVar = klaVar.x;
                    int[] iArr = klaVar.c;
                    int i = 0;
                    while (true) {
                        if (i < iArr.length) {
                            if (iArr[i] > 0) {
                                break;
                            } else {
                                i++;
                            }
                        } else if (!klaVar.f && (eVar == null || klaVar.r != eVar.getUserConfig().e() || klaVar.s != 0 || !eVar.getMessagesController().F1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", cv1Var.a());
                    if (cv1Var.g4 == 3) {
                        bundle2.putLong("topic_id", cv1Var.e7());
                    }
                    jn6 jn6Var = new jn6(bundle2, klaVar);
                    jn6Var.c = cv1Var.r8;
                    cv1Var.presentFragment(jn6Var, z2);
                    return;
                }
                if (cv1Var.g4 != 0 || z5 || cec.w(h)) {
                    j = 0;
                } else {
                    j = 0;
                    rr0 d0 = rr0.d0(cv1Var.getCurrentAccount(), h.id);
                    if (d0 != null) {
                        cv1Var.presentFragment(d0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (cv1Var.g4 == 3) {
                    long e7 = cv1Var.e7();
                    bundle2.putBoolean("saved", true);
                    if (e7 >= j) {
                        bundle2.putLong("user_id", e7);
                    } else {
                        bundle2.putLong("chat_id", -e7);
                    }
                } else {
                    bundle2.putLong("user_id", h.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", cv1Var.a());
                    }
                }
                if (cec.w(h)) {
                    bundle2.putLong("topic_id", cv1Var.c());
                }
                k7 k7Var = cv1Var.Z1;
                bundle2.putBoolean("reportSpam", (k7Var == null || (zz1Var = cv1Var.b1) == null || !zz1Var.d(k7Var) || cv1Var.c2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", pqb.v0(pqb.s8, this.e0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, klaVar);
                if (!z5) {
                    profileActivity2.y3(cv1Var.s8, cv1Var.t8, cv1Var.u8);
                }
                profileActivity2.x3(z7 ? 2 : 1);
                cv1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        cv1Var = this.H;
        TLRPC.User h2 = cv1Var.h();
        chat = cv1Var.e;
        if (chat == null) {
        }
        if (chat != null) {
            chat = cv1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
            if (chat != null) {
            }
        }
        imageReceiver = h82Var.getImageReceiver();
        str = imageReceiver.R;
        z4 = ho5.z();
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
        hvb hvbVar = this.G;
        if (hvbVar != null) {
            boolean z2 = this.n0;
            if (i != 0 || this.U) {
                fm0 fm0Var = this.a;
                if (z2) {
                    fm0Var.a(false, z);
                } else {
                    fm0Var.a(true, z);
                    hvbVar.b(i);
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

    public kla getSharedMediaPreloader() {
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
        hn hnVar = this.s;
        if (hnVar != null) {
            return hnVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public qoa getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        ps1 ps1Var = this.h;
        float max = ps1Var != null ? Math.max(0.0f, ps1Var.getExactWidthIncludeDrawables()) : 0.0f;
        ps1 ps1Var2 = this.r;
        if (ps1Var2 != null) {
            max = Math.max(max, ps1Var2.getExactWidthIncludeDrawables());
        }
        h82 h82Var = this.e;
        return (int) (max + ((h82Var == null || h82Var.getVisibility() != 0) ? gl.M(34.0f) : gl.M(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        if (charSequence != null) {
            charSequence = yv3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (z || z2 || z3) {
            this.p0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof hw9) || ((hw9) this.h.getRightDrawable2()).f != i) {
                hw9 hw9Var = new hw9(i);
                hw9Var.b(pqb.v0(i == 2 ? pqb.p7 : pqb.B8, this.e0));
                this.h.j(hw9Var);
                this.r0 = sc6.M0(i == 2 ? 2131744992 : 2131745582, null);
                this.o0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.t0 = mutate;
            int i2 = pqb.qi;
            kqb kqbVar = this.e0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            nrb.x(this, mutate, i2, kqbVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.u0 = mutate2;
            nrb.x(this, mutate2, pqb.ri, this.e0, mode);
            this.h.j(new in2(this.t0, this.u0));
            this.o0 = true;
            this.r0 = sc6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof hw9) {
            this.h.j(null);
            this.o0 = false;
            this.r0 = null;
        }
        if (z5 || fg3.f(emojiStatus) != 0) {
            if ((this.h.getRightDrawable() instanceof ul) && (((ul) this.h.getRightDrawable()).a instanceof vl)) {
                ((vl) ((ul) this.h.getRightDrawable()).a).o(this.h);
            }
            if (fg3.f(emojiStatus) != 0) {
                this.g0.j(fg3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.s0 = mutate3;
                nrb.x(this, mutate3, pqb.qi, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(pqb.v0(pqb.qi, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = sc6.M0(2131754797, null);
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
        nrb.q(ps1Var);
        ps1 ps1Var2 = this.r;
        nrb.q(ps1Var2);
        ps1Var.setTextColor(i);
        ps1Var2.setTextColor(i2);
        ps1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        ps1 ps1Var = this.h;
        ps1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = sc6.M0(2131747620, null);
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
        boolean B = cec.B(user);
        h82 h82Var = this.e;
        if (B) {
            rb0Var.f(12);
            rb0Var.p = 0.8f;
            if (h82Var != null) {
                h82Var.n(null, null, rb0Var, user);
                return;
            }
            return;
        }
        if (cec.u(user)) {
            rb0Var.f(21);
            rb0Var.p = 0.8f;
            if (h82Var != null) {
                h82Var.n(null, null, rb0Var, user);
                return;
            }
            return;
        }
        if (!cec.D(user) || z) {
            rb0Var.p = 1.0f;
            if (h82Var != null) {
                h82Var.g(user, rb0Var);
                return;
            }
            return;
        }
        rb0Var.f(1);
        rb0Var.p = 0.8f;
        if (h82Var != null) {
            h82Var.n(null, null, rb0Var, user);
        }
    }

    public final void l() {
        int i = this.W;
        String M0 = i == 2 ? sc6.M0(2131742856, null) : i == 1 ? sc6.M0(2131751766, null) : i == 5 ? sc6.M0(2131743457, null) : i == 4 ? sc6.M0(2131751764, null) : null;
        kqb kqbVar = this.e0;
        hn hnVar = this.s;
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
                            nrb.W(ps1Var, i2, kqbVar);
                            ps1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (hnVar != null) {
                    hnVar.c(charSequence, !sc6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        hnVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            nrb.U(hnVar, i3, kqbVar);
                            hnVar.setTag(Integer.valueOf(this.b0));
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
                int i4 = pqb.B8;
                nrb.W(ps1Var, i4, kqbVar);
                ps1Var.setTag(Integer.valueOf(i4));
            }
        } else if (hnVar != null) {
            if (this.a0 == null) {
                this.a0 = hnVar.getText();
            }
            hnVar.c(M0, !sc6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                hnVar.setTextColor(num4.intValue());
            } else {
                int i5 = pqb.B8;
                nrb.U(hnVar, i5, kqbVar);
                hnVar.setTag(Integer.valueOf(i5));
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
            TLRPC.ChatFull chatFull = cv1Var.r8;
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
                    TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == pdc.h(i).e()) && X1.status.expires > 10000)) {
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
        kqb kqbVar = this.e0;
        boolean[] zArr = this.S;
        hn hnVar = this.s;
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
            TLRPC.User h = cv1Var.h();
            TLRPC.Chat chat = cv1Var.e;
            boolean z4 = cec.D(h) && cv1Var.g4 == 0 && cv1Var.getMessagesController().F1().c() >= 3 && (this.v0 || ce7.e1().getInt("savedmsgschatshint", 0) < 3);
            if (((cec.D(h) && !z4) || cec.B(h) || ((h != null && h.id == 489000) || ((i = cv1Var.g4) != 0 && i != 8))) && cv1Var.g4 != 3) {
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
                    ce7.e1().edit().putInt("savedmsgschatshint", ce7.e1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = ce7.s1(i7).C1(cv1Var.a(), cv1Var.s4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (C1 != null && C1.length() != 0 && (!fd2.T(chat) || chat.megagroup)) {
                if (cv1Var.j8() && ps1Var2.getTag() != null) {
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
                        this.R.addListener(new k82(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        ps1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer D1 = ce7.s1(i7).D1(cv1Var.a(), cv1Var.s4);
                charSequence = (D1 == null || D1.intValue() != 5) ? C1 : yv3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (cv1Var.j8() && !cv1Var.x4) {
                    if (ps1Var2.getTag() == null) {
                        ps1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.R;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.R = null;
                        }
                        if (!z) {
                            ps1Var2.setTranslationY(gl.M(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.R = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(ps1Var2, (Property<ps1, Float>) property2, gl.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.R.addListener(new k82(this, (byte) 0));
                            this.R.setDuration(180L);
                            this.R.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i8 = cv1Var.g4;
                if (i8 != 8) {
                    if (i8 == 3) {
                        wv9 F1 = cv1Var.getMessagesController().F1();
                        long e7 = cv1Var.e7();
                        ArrayList arrayList = F1.j;
                        int i9 = 0;
                        while (true) {
                            if (i9 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            vv9 vv9Var = (vv9) arrayList.get(i9);
                            if (vv9Var.a == e7) {
                                i5 = vv9Var.e;
                                break;
                            }
                            i9++;
                        }
                        charSequence = sc6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (cv1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f = ce7.s1(i7).h4.f(chat.id, cv1Var.c());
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
                                G = sc6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = sc6.a0(null, null, 2131743659, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = cv1Var.r8;
                            int i10 = this.V;
                            if (fd2.T(chat)) {
                                if (chatFull == null || (i2 = chatFull.participants_count) == 0) {
                                    G = chat.megagroup ? chatFull == null ? sc6.M0(2131748525, null).toLowerCase() : chat.has_geo ? sc6.M0(2131748388, null).toLowerCase() : fd2.t0(chat) ? sc6.M0(2131748384, null).toLowerCase() : sc6.M0(2131748387, null).toLowerCase() : fd2.t0(chat) ? sc6.M0(2131752280, null).toLowerCase() : sc6.M0(2131752291, null).toLowerCase();
                                } else if (chat.megagroup) {
                                    G = i10 > 1 ? me4.y(sc6.G(i2, "Members", new Object[0]), ", ", sc6.G(Math.min(i10, chatFull.participants_count), "OnlineCount", new Object[0])) : sc6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean B1 = gl.B1();
                                    int i11 = chatFull.participants_count;
                                    if (B1) {
                                        iArr[0] = i11;
                                        S = String.valueOf(i11);
                                    } else {
                                        S = sc6.S(iArr, i11);
                                    }
                                    G = chat.megagroup ? sc6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : sc6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (fd2.k0(chat)) {
                                G = sc6.M0(2131742452, null);
                            } else if (fd2.l0(chat)) {
                                G = sc6.M0(2131742458, null);
                            } else {
                                int i12 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i12 = chatParticipants.participants.size();
                                }
                                G = (i10 <= 1 || i12 == 0) ? sc6.G(i12, "Members", new Object[0]) : me4.y(sc6.G(i12, "Members", new Object[0]), ", ", sc6.G(i10, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (h != null) {
                                TLRPC.User X1 = ce7.s1(i7).X1(Long.valueOf(h.id));
                                if (X1 != null) {
                                    h = X1;
                                }
                                if (!cec.B(h)) {
                                    long j = h.id;
                                    if (j != 489000) {
                                        if (j == pdc.h(i7).e()) {
                                            charSequence = z5 ? gl.E2(sc6.M0(2131745612, null), false) : sc6.M0(2131752146, null);
                                        } else {
                                            long j2 = h.id;
                                            if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                                z2 = false;
                                                charSequence = sc6.M0(2131745281, null);
                                            } else if (ce7.K2(h)) {
                                                charSequence = sc6.M0(2131743970, null);
                                            } else if (h.bot) {
                                                int i13 = h.bot_active_users;
                                                charSequence = i13 != 0 ? sc6.H(',', "BotUsers", i13) : cec.e(h);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = sc6.d0(i7, h, zArr, this.f0 ? this.T : null);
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
                    charSequence = sc6.M0(2131752176, null);
                    z3 = false;
                } else {
                    if (cv1Var.c() == 0) {
                        h1c h1cVar = cv1Var.getMessagesController().h4;
                        long j3 = -cv1Var.a();
                        int size = (!h1cVar.e(j3) || (l = h1cVar.l(j3)) == null) ? 0 : l.size();
                        G = size > 0 ? sc6.H(',', "Chats", size) : sc6.M0(2131752176, null);
                    } else {
                        TLRPC.TL_forumTopic f2 = ce7.s1(i7).h4.f(chat.id, cv1Var.c());
                        int i14 = f2 != null ? f2.totalMessagesCount : 0;
                        G = i14 > 0 ? sc6.G(i14, "messages", Integer.valueOf(i14)) : sc6.a0(null, null, 2131743659, pp4.j(i7, chat, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.b0 = z3 ? pqb.pa : pqb.B8;
            if (this.a0 != null) {
                this.a0 = charSequence;
            } else if (ps1Var != null) {
                ps1Var.k(charSequence);
                Integer num = this.c0;
                if (num == null) {
                    nrb.W(ps1Var, this.b0, kqbVar);
                    ps1Var.setTag(Integer.valueOf(this.b0));
                } else {
                    ps1Var.setTextColor(num.intValue());
                }
            } else {
                hnVar.c(charSequence, z, true);
                Integer num2 = this.c0;
                if (num2 == null) {
                    nrb.U(hnVar, this.b0, kqbVar);
                    hnVar.setTag(Integer.valueOf(this.b0));
                } else {
                    hnVar.setTextColor(num2.intValue());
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
            ep7.f(i).b(this, ep7.T1);
            ep7.e().b(this, ep7.l4);
            if (cv1Var.g4 == 3) {
                ep7.f(i).b(this, ep7.i3);
            }
            this.W = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        tl tlVar = this.g0;
        if (tlVar != null) {
            tlVar.a();
        }
        tl tlVar2 = this.h0;
        if (tlVar2 != null) {
            tlVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cv1 cv1Var = this.H;
        if (cv1Var != null) {
            int i = this.K;
            ep7.f(i).n(this, ep7.T1);
            ep7.e().n(this, ep7.l4);
            if (cv1Var.g4 == 3) {
                ep7.f(i).n(this, ep7.i3);
            }
        }
        tl tlVar = this.g0;
        if (tlVar != null) {
            tlVar.b();
        }
        tl tlVar2 = this.h0;
        if (tlVar2 != null) {
            tlVar2.b();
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
            hn hnVar = this.s;
            if (hnVar != null) {
                sb.append(hnVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, sc6.M0(2131747505, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        h82 h82Var = this.e;
        int measuredHeight = (((currentActionBarHeight - h82Var.getMeasuredHeight()) - 2) / 2) + (this.L ? gl.m : 0);
        int M = gl.M(this.m0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.M + 1;
        int i6 = measuredHeight + 1;
        h82Var.layout(i5, i6, h82Var.getMeasuredWidth() + i5, h82Var.getMeasuredHeight() + i6);
        int i7 = this.M;
        int visibility = h82Var.getVisibility();
        boolean z2 = this.m0;
        int M2 = i7 + gl.M(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.N;
        qoa qoaVar = (qoa) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        ps1 ps1Var = this.h;
        if (visibility2 != 8) {
            ps1Var.layout(M2, (gl.M(1.66f) + measuredHeight) - ps1Var.getPaddingTop(), ps1Var.getMeasuredWidth() + M2, ps1Var.getPaddingBottom() + ((gl.M(1.66f) + (ps1Var.getTextHeight() + measuredHeight)) - ps1Var.getPaddingTop()));
            if (qoaVar != null) {
                qoaVar.layout(M2, gl.M(1.66f) + measuredHeight, qoaVar.getMeasuredWidth() + M2, gl.M(1.66f) + qoaVar.getTextHeight() + measuredHeight);
            }
        } else {
            ps1Var.layout(M2, (gl.M(11.0f) + measuredHeight) - ps1Var.getPaddingTop(), ps1Var.getMeasuredWidth() + M2, ps1Var.getPaddingBottom() + ((gl.M(11.0f) + (ps1Var.getTextHeight() + measuredHeight)) - ps1Var.getPaddingTop()));
            if (qoaVar != null) {
                qoaVar.layout(M2, gl.M(10.0f) + measuredHeight, qoaVar.getMeasuredWidth() + M2, gl.M(10.0f) + qoaVar.getTextHeight() + measuredHeight);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(gl.M(29.0f) + this.M, gl.M(27.33f) + measuredHeight, imageView.getMeasuredWidth() + gl.M(29.0f) + this.M, imageView.getMeasuredHeight() + gl.M(27.33f) + measuredHeight);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(gl.M(19.333f) + this.M, measuredHeight - gl.M(8.0f), imageView2.getMeasuredWidth() + gl.M(19.333f) + this.M, imageView2.getMeasuredHeight() + (measuredHeight - gl.M(8.0f)));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.layout(gl.M(28.0f) + this.M, gl.M(24.0f) + measuredHeight, imageView3.getMeasuredWidth() + gl.M(28.0f) + this.M, imageView3.getMeasuredHeight() + gl.M(24.0f) + measuredHeight);
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.layout(gl.M(28.0f) + this.M, gl.M(24.0f) + measuredHeight, imageView4.getMeasuredWidth() + gl.M(28.0f) + this.M, imageView4.getMeasuredHeight() + gl.M(24.0f) + measuredHeight);
        }
        ps1 ps1Var2 = this.r;
        if (ps1Var2 != null) {
            ps1Var2.layout(M2, M, ps1Var2.getMeasuredWidth() + M2, ps1Var2.getTextHeight() + M);
        } else {
            hn hnVar = this.s;
            if (hnVar != null) {
                hnVar.layout(M2, M, hnVar.getMeasuredWidth() + M2, hnVar.getTextHeight() + M);
            }
        }
        qoa qoaVar2 = (qoa) this.w.get();
        if (qoaVar2 != null) {
            qoaVar2.layout(M2, M, qoaVar2.getMeasuredWidth() + M2, qoaVar2.getTextHeight() + M);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        h82 h82Var = this.e;
        int M = size - gl.M((h82Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        h82Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), TLObject.FLAG_31);
        ps1 ps1Var = this.h;
        ps1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        hn hnVar = this.s;
        ps1 ps1Var2 = this.r;
        if (ps1Var2 != null) {
            ps1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_31));
        } else if (hnVar != null) {
            hnVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_31));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(gl.M(14.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(14.0f), TLObject.FLAG_30));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(gl.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(34.0f), TLObject.FLAG_30));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i3 = this.P;
        AtomicReference atomicReference = this.n;
        if (i3 != -1 && i3 != size && i3 > size) {
            this.Q = i3;
            View view = (qoa) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            qoa qoaVar = new qoa(getContext());
            atomicReference.set(qoaVar);
            int i4 = pqb.A8;
            kqb kqbVar = this.e0;
            nrb.W(qoaVar, i4, kqbVar);
            qoaVar.setTextSizePx(gl.M(this.m0 ? 17.5f : 18.0f));
            qoaVar.setGravity(3);
            qoaVar.setTypeface(gl.o());
            qoaVar.setLeftDrawableTopPadding(-gl.M(1.3f));
            qoaVar.i(ps1Var.getRightDrawable());
            qoaVar.j(ps1Var.getRightDrawable2());
            qoaVar.setRightDrawableOutside(ps1Var.getRightDrawableOutside());
            qoaVar.setLeftDrawable(ps1Var.getLeftDrawable());
            qoaVar.l(ps1Var.getText(), false);
            ViewPropertyAnimator duration = qoaVar.animate().alpha(0.0f).setDuration(350L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).withEndAction(new d82(this, (byte) 0)).start();
            addView(qoaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (qoa) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            qoa qoaVar2 = new qoa(getContext());
            atomicReference2.set(qoaVar2);
            int i5 = pqb.B8;
            nrb.W(qoaVar2, i5, kqbVar);
            qoaVar2.setTag(Integer.valueOf(i5));
            qoaVar2.setTextSizePx(gl.M(this.m0 ? 13.5f : 14.0f));
            qoaVar2.setGravity(3);
            if (ps1Var2 != null) {
                qoaVar2.l(ps1Var2.getText(), false);
            } else if (hnVar != null) {
                qoaVar2.l(hnVar.getText(), false);
            }
            qoaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).withEndAction(new d82(this, (byte) 1)).start();
            addView(qoaVar2);
            setClipChildren(false);
        }
        qoa qoaVar3 = (qoa) atomicReference.get();
        if (qoaVar3 != null) {
            qoaVar3.measure(km8.f((h82Var.getVisibility() == 0 ? 54 : 0) + 16, this.Q, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), TLObject.FLAG_31));
        }
        this.P = size;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        w41 w41Var = this.i0;
        d82 d82Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            w41Var.c(true);
            gl.r(d82Var);
            gl.e3(d82Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            w41Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            gl.r(d82Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        rb0 rb0Var = this.J;
        rb0Var.p(chat);
        h82 h82Var = this.e;
        if (h82Var != null) {
            h82Var.g(chat, rb0Var);
            h82Var.setRoundRadius(gl.M(fd2.c0(chat) ? (chat == null || !ce7.s1(pdc.t0).O1().J(-chat.id)) ? 16.0f : 11.0f : 21.0f));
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
                hn hnVar = this.s;
                if (hnVar != null) {
                    hnVar.setText(charSequence);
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

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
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

    @Override // hqb
    public final void updateColors() {
        r4b r4bVar = this.O;
        kqb kqbVar = this.e0;
        if (r4bVar != null) {
            r4bVar.b(pqb.v0(pqb.pa, kqbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int v0 = pqb.v0(pqb.qi, kqbVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || v0 != this.y0) {
                this.y0 = v0;
                porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        tl tlVar = this.h0;
        if (tlVar != null) {
            tlVar.k(Integer.valueOf(pqb.v0(pqb.qi, kqbVar)));
        }
        tl tlVar2 = this.g0;
        if (tlVar2 != null) {
            tlVar2.k(Integer.valueOf(pqb.v0(pqb.qi, kqbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int v02 = pqb.v0(pqb.qi, kqbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || v02 != this.y0) {
                this.y0 = v02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int v03 = pqb.v0(pqb.ri, kqbVar);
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
                if (ps1Var.getRightDrawable2() instanceof hw9) {
                    hw9 hw9Var = (hw9) ps1Var.getRightDrawable2();
                    hw9Var.b(pqb.v0(hw9Var.f == 2 ? pqb.p7 : pqb.B8, kqbVar));
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        invalidate();
    }

    public void f() {
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // b94
    public final void v0(float f, int i) {
    }
}
