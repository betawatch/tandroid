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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class g92 extends FrameLayout implements y94, kr7, xsb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final wxb G;
    public final ov1 H;
    public final d7b[] I;
    public final bc0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public d7b O;
    public int P;
    public int Q;
    public AnimatorSet R;
    public final boolean[] S;
    public final boolean[] T;
    public final boolean U;
    public int V;
    public int W;
    public final qm0 a;
    public CharSequence a0;
    public boolean b;
    public int b0;
    public Integer c;
    public Integer c0;
    public final byte d;
    public final xna d0;
    public final c92 e;
    public final atb e0;
    public final boolean f;
    public boolean f0;
    public final tl g0;
    public final bt1 h;
    public final tl h0;
    public final h51 i0;
    public final y82 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public final bt1 r;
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
    public g92(Context context, e eVar, boolean z, atb atbVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        TLRPC.Chat chat;
        int i3;
        d7b[] d7bVarArr;
        int i4;
        q53 q53Var = q53.h;
        this.a = new qm0(0, this, q53Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        d7b[] d7bVarArr2 = new d7b[6];
        this.I = d7bVarArr2;
        this.J = new bc0((atb) null);
        this.K = dgc.t0;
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
        this.i0 = new h51(this);
        this.j0 = new y82(this, (byte) 2);
        this.o0 = false;
        this.p0 = false;
        this.q0 = null;
        this.r0 = null;
        this.e0 = atbVar;
        boolean z3 = eVar instanceof ov1;
        if (z3) {
            this.H = (ov1) eVar;
        }
        ov1 ov1Var = this.H;
        boolean z4 = ov1Var != null && ((i4 = ov1Var.g4) == 0 || i4 == 8) && !rgc.B(ov1Var.i()) && (this.H.i() == null || this.H.i().id != 489000);
        c92 c92Var = new c92(this, context, eVar, z4, atbVar);
        this.e = c92Var;
        if (z3 || (eVar instanceof y4c)) {
            ov1 ov1Var2 = this.H;
            if (ov1Var2 == null || ((i = ov1Var2.g4) != 5 && i != 9 && i != 6 && i != 8 && !rgc.w(ov1Var2.f))) {
                this.d0 = new xna(eVar);
            }
            ov1 ov1Var3 = this.H;
            if (ov1Var3 != null) {
                if (ov1Var3.j8()) {
                    ov1 ov1Var4 = this.H;
                    if (ov1Var4.m4 != null) {
                    }
                    z2 = true;
                    this.f = z2;
                    if (z2) {
                        c92Var.setVisibility(8);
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
        c92Var.setContentDescription(ue6.M0(2131754793, null));
        c92Var.setRoundRadius(gl.M(21.0f));
        addView(c92Var);
        if (z4) {
            ov1 ov1Var5 = this.H;
            TLRPC.Chat chat2 = ov1Var5 != null ? ov1Var5.e : null;
            if (chat2 != null && chat2.linked_community_id != 0) {
                g4f.b(c92Var, 0.05f, 1.2f);
            }
            final byte b = 0;
            c92Var.setOnClickListener(new View.OnClickListener(this) { // from class: a92
                public final /* synthetic */ g92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    g92 g92Var = this.b;
                    switch (b2) {
                        case 0:
                            if (!g92Var.d()) {
                                g92Var.e(true, false);
                                break;
                            }
                            break;
                        default:
                            g92Var.e(false, false);
                            break;
                    }
                }
            });
        }
        bt1 bt1Var = new bt1(context, atomicReference);
        this.h = bt1Var;
        bt1Var.setEllipsizeByGradient(true);
        cub.W(bt1Var, etb.A8, atbVar);
        bt1Var.setTextSize(18);
        bt1Var.setGravity(3);
        bt1Var.setTypeface(gl.o());
        bt1Var.setLeftDrawableTopPadding(-gl.M(1.3f));
        bt1Var.setCanHideRightDrawable(false);
        bt1Var.setRightDrawableOutside(true);
        bt1Var.setPadding(0, gl.M(6.0f), 0, gl.M(12.0f));
        addView(bt1Var);
        if (o()) {
            hn hnVar = new hn(context, true, true, true);
            this.s = hnVar;
            hnVar.b(0.3f, 320L, q53Var);
            hnVar.setEllipsizeByGradient(true);
            int i6 = etb.B8;
            cub.U(hnVar, i6, atbVar);
            hnVar.setTag(Integer.valueOf(i6));
            hnVar.setTextSize(gl.M(14.0f));
            hnVar.setGravity(3);
            hnVar.setPadding(0, 0, gl.M(10.0f), 0);
            hnVar.setTranslationY(-gl.M(1.0f));
            addView(hnVar);
        } else {
            bt1 bt1Var2 = new bt1(context, atomicReference2);
            this.r = bt1Var2;
            bt1Var2.setEllipsizeByGradient(true);
            int i7 = etb.B8;
            cub.W(bt1Var2, i7, atbVar);
            bt1Var2.setTag(Integer.valueOf(i7));
            bt1Var2.setTextSize(14);
            bt1Var2.setGravity(3);
            bt1Var2.setPadding(0, 0, gl.M(10.0f), 0);
            addView(bt1Var2);
        }
        if (this.H != null) {
            ImageView imageView = new ImageView(context);
            this.y = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setVisibility(8);
            imageView.setImageDrawable(new el0());
            addView(imageView);
            ImageView imageView2 = new ImageView(context);
            this.x = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setVisibility(8);
            wxb wxbVar = new wxb(context, atbVar);
            this.G = wxbVar;
            imageView2.setImageDrawable(wxbVar);
            wxbVar.k = true;
            wxbVar.b.setColor(0);
            addView(imageView2);
            this.U = z;
            imageView2.setOnClickListener(new fc1((Object) this, (Object) atbVar, (byte) 13));
            if (z) {
                imageView2.setContentDescription(ue6.M0(2131745224, null));
            } else {
                imageView2.setContentDescription(ue6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.E = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            cub.s(imageView3, etb.s8, atbVar, PorterDuff.Mode.SRC_IN);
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
        ov1 ov1Var6 = this.H;
        if (ov1Var6 != null && ((i2 = ov1Var6.g4) == 0 || i2 == 8 || i2 == 3)) {
            if (ov1Var6.j8()) {
                ov1 ov1Var7 = this.H;
                if (!ov1Var7.x4) {
                }
            }
            if (!rgc.B(this.H.i()) && (this.H.i() == null || this.H.i().id != 489000)) {
                r7 = 1;
                final char c = 1 == true ? 1 : 0;
                setOnClickListener(new View.OnClickListener(this) { // from class: a92
                    public final /* synthetic */ g92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = c;
                        g92 g92Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!g92Var.d()) {
                                    g92Var.e(true, false);
                                    break;
                                }
                                break;
                            default:
                                g92Var.e(false, false);
                                break;
                        }
                    }
                });
                chat = this.H.e;
                d7bVarArr2[0] = new fdc(r7);
                d7bVarArr2[r7] = new ji2(r7);
                d7bVarArr2[2] = new cda(r7);
                d7bVarArr2[3] = new fl8(atbVar, false);
                d7bVarArr2[4] = new yr9(r7);
                d7bVarArr2[5] = new ji2();
                i3 = 0;
                while (true) {
                    d7bVarArr = this.I;
                    if (i3 < d7bVarArr.length) {
                        break;
                    }
                    d7bVarArr[i3].c(chat != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            chat = this.H.e;
            d7bVarArr2[0] = new fdc(r7);
            d7bVarArr2[r7] = new ji2(r7);
            d7bVarArr2[2] = new cda(r7);
            d7bVarArr2[3] = new fl8(atbVar, false);
            d7bVarArr2[4] = new yr9(r7);
            d7bVarArr2[5] = new ji2();
            i3 = 0;
            while (true) {
                d7bVarArr = this.I;
                if (i3 < d7bVarArr.length) {
                }
                d7bVarArr[i3].c(chat != null ? r7 : false);
                i3++;
            }
        }
        this.g0 = new tl(gl.M(24.0f), this.h);
        this.h0 = new tl(gl.M(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        ov1 ov1Var = this.H;
        bt1 bt1Var = this.r;
        if (bt1Var != null) {
            int i = 0;
            d7b[] d7bVarArr = this.I;
            if (!z) {
                this.O = null;
                bt1Var.setLeftDrawable((Drawable) null);
                bt1Var.g(null, null);
                while (i < d7bVarArr.length) {
                    d7b d7bVar = d7bVarArr[i];
                    if (d7bVar != null) {
                        d7bVar.e();
                    }
                    i++;
                }
                return;
            }
            try {
                int intValue = fg7.s1(this.K).D1(ov1Var.a(), ov1Var.s4).intValue();
                d7b d7bVar2 = d7bVarArr[intValue];
                if (d7bVar2 != null) {
                    atb atbVar = this.e0;
                    if (intValue == 5) {
                        bt1Var.g(d7bVar2, "**oo**");
                        d7bVarArr[intValue].b(etb.v0(etb.pa, atbVar));
                        bt1Var.setLeftDrawable((Drawable) null);
                    } else {
                        bt1Var.g(null, null);
                        d7bVarArr[intValue].b(etb.v0(etb.pa, atbVar));
                        bt1Var.setLeftDrawable(d7bVarArr[intValue]);
                    }
                    this.O = d7bVarArr[intValue];
                    while (i < d7bVarArr.length) {
                        d7b d7bVar3 = d7bVarArr[i];
                        if (d7bVar3 != null) {
                            if (i == intValue) {
                                d7bVar3.d();
                            } else {
                                d7bVar3.e();
                            }
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    public boolean a() {
        return false;
    }

    public final void b() {
        TLRPC.User user;
        int M;
        ov1 ov1Var = this.H;
        if (ov1Var != null) {
            TLRPC.User i = ov1Var.i();
            TLRPC.Chat chat = ov1Var.e;
            if (ov1Var.g4 == 3) {
                long e7 = ov1Var.e7();
                if (e7 >= 0) {
                    user = ov1Var.getMessagesController().X1(Long.valueOf(e7));
                    chat = null;
                } else {
                    chat = ov1Var.getMessagesController().M0(Long.valueOf(-e7));
                    user = null;
                }
            } else {
                user = i;
            }
            bc0 bc0Var = this.J;
            c92 c92Var = this.e;
            if (user == null) {
                if (!ae2.p0(chat)) {
                    if (chat != null) {
                        bc0Var.p = 1.0f;
                        bc0Var.p(chat);
                        if (c92Var != null) {
                            c92Var.setAnimatedEmojiDrawable(null);
                            c92Var.g(chat, bc0Var);
                            if (chat.forum) {
                                M = gl.M(fg7.s1(dgc.t0).O1().J(-chat.id) ? 11.0f : 16.0f);
                            } else {
                                M = gl.M(21.0f);
                            }
                            c92Var.setRoundRadius(M);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long c = ov1Var.c();
                int i2 = this.K;
                if (!ae2.A(i2, chat, 24) || c == 0) {
                    c92Var.setAnimatedEmojiDrawable(null);
                    qq4.o(i2, chat, bc0Var, c92Var);
                } else if (c > 0) {
                    TLRPC.User X1 = ov1Var.getMessagesController().X1(Long.valueOf(c));
                    bc0Var.q(X1);
                    c92Var.setAnimatedEmojiDrawable(null);
                    c92Var.g(X1, bc0Var);
                } else {
                    TLRPC.Chat M0 = ov1Var.getMessagesController().M0(Long.valueOf(-c));
                    bc0Var.p(M0);
                    c92Var.setAnimatedEmojiDrawable(null);
                    c92Var.g(M0, bc0Var);
                }
                c92Var.setRoundRadius(gl.M(21.0f));
                return;
            }
            bc0Var.q(user);
            if (rgc.B(user)) {
                bc0Var.p = 0.8f;
                bc0Var.f(12);
                if (c92Var != null) {
                    c92Var.setAnimatedEmojiDrawable(null);
                    c92Var.n(null, null, bc0Var, user);
                    return;
                }
                return;
            }
            if (rgc.u(user)) {
                bc0Var.p = 0.8f;
                bc0Var.f(21);
                if (c92Var != null) {
                    c92Var.setAnimatedEmojiDrawable(null);
                    c92Var.n(null, null, bc0Var, user);
                    return;
                }
                return;
            }
            if (rgc.D(user) && ov1Var.g4 == 3) {
                bc0Var.p = 0.8f;
                bc0Var.f(22);
                if (c92Var != null) {
                    c92Var.setAnimatedEmojiDrawable(null);
                    c92Var.n(null, null, bc0Var, user);
                    return;
                }
                return;
            }
            if (!rgc.D(user)) {
                bc0Var.p = 1.0f;
                if (c92Var != null) {
                    c92Var.setAnimatedEmojiDrawable(null);
                    c92Var.a.V(user, bc0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            bc0Var.p = 0.8f;
            bc0Var.f(1);
            if (c92Var != null) {
                c92Var.setAnimatedEmojiDrawable(null);
                c92Var.n(null, null, bc0Var, user);
            }
        }
    }

    public final tl c(long j) {
        if (j == 0) {
            return null;
        }
        tl tlVar = this.h0;
        tlVar.j(j, false);
        tlVar.k(Integer.valueOf(etb.v0(etb.qi, this.e0)));
        int M = gl.M(1.0f);
        tlVar.J = 0;
        tlVar.K = M;
        return tlVar;
    }

    public boolean d() {
        return false;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.T1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != or7.l4) {
            if (i == or7.h3) {
                n(true);
            }
        } else {
            bt1 bt1Var = this.h;
            if (bt1Var != null) {
                bt1Var.invalidate();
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
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - gl.O(0.33f), imageView.getScaleX() * gl.O(12.0f), etb.Gm);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * gl.O(7.66f), etb.Gm);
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
        ov1 ov1Var;
        TLRPC.Chat chat;
        ImageReceiver imageReceiver;
        String str;
        hq5 z4;
        long j;
        k02 k02Var;
        Drawable t;
        TLRPC.User X1;
        c92 c92Var = this.e;
        if (z) {
            if (!gl.P1()) {
                Point point = gl.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            ov1Var = this.H;
            TLRPC.User i = ov1Var.i();
            chat = ov1Var.e;
            boolean z5 = chat == null && chat.monoforum;
            if (chat != null && chat.monoforum) {
                chat = ov1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
                if (chat != null) {
                    return;
                }
                if (ov1Var.j7() != 0 && (X1 = ov1Var.getMessagesController().X1(Long.valueOf(ov1Var.j7()))) != null) {
                    chat = null;
                    i = X1;
                }
            }
            imageReceiver = c92Var.getImageReceiver();
            str = imageReceiver.R;
            z4 = hq5.z();
            if (str != null && !z4.F(str, false)) {
                t = imageReceiver.t();
                if ((t instanceof BitmapDrawable) && !(t instanceof km)) {
                    z4.K((BitmapDrawable) t, str, false);
                }
            }
            if (!ov1Var.v4) {
                if (chat != null) {
                    ov1Var.presentFragment(ProfileActivity.Q2(-chat.id), z2);
                    return;
                }
                return;
            }
            xna xnaVar = this.d0;
            if (i == null) {
                boolean z6 = z3;
                if (chat != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (ov1Var.g4 == 3) {
                        bundle.putLong("topic_id", ov1Var.e7());
                    } else if (ov1Var.x4) {
                        bundle.putLong("topic_id", ov1Var.m4.e1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, xnaVar);
                    if (!z5) {
                        profileActivity.r3(ov1Var.s8);
                    }
                    profileActivity.y3(z6 ? 2 : 1);
                    ov1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (i.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (rgc.D(i)) {
                    e eVar = xnaVar.x;
                    int[] iArr = xnaVar.c;
                    int i2 = 0;
                    while (true) {
                        if (i2 < iArr.length) {
                            if (iArr[i2] > 0) {
                                break;
                            } else {
                                i2++;
                            }
                        } else if (!xnaVar.f && (eVar == null || xnaVar.r != eVar.getUserConfig().e() || xnaVar.s != 0 || !eVar.getMessagesController().F1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", ov1Var.a());
                    if (ov1Var.g4 == 3) {
                        bundle2.putLong("topic_id", ov1Var.e7());
                    }
                    jp6 jp6Var = new jp6(bundle2, xnaVar);
                    jp6Var.c = ov1Var.s8;
                    ov1Var.presentFragment(jp6Var, z2);
                    return;
                }
                if (ov1Var.g4 != 0 || z5 || rgc.w(i)) {
                    j = 0;
                } else {
                    j = 0;
                    cs0 f0 = cs0.f0(ov1Var.getCurrentAccount(), i.id);
                    if (f0 != null) {
                        ov1Var.presentFragment(f0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (ov1Var.g4 == 3) {
                    long e7 = ov1Var.e7();
                    bundle2.putBoolean("saved", true);
                    if (e7 >= j) {
                        bundle2.putLong("user_id", e7);
                    } else {
                        bundle2.putLong("chat_id", -e7);
                    }
                } else {
                    bundle2.putLong("user_id", i.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", ov1Var.a());
                    }
                }
                if (rgc.w(i)) {
                    bundle2.putLong("topic_id", ov1Var.c());
                }
                k7 k7Var = ov1Var.Z1;
                bundle2.putBoolean("reportSpam", (k7Var == null || (k02Var = ov1Var.b1) == null || !k02Var.d(k7Var) || ov1Var.c2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", etb.v0(etb.s8, this.e0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, xnaVar);
                if (!z5) {
                    profileActivity2.z3(ov1Var.t8, ov1Var.u8, ov1Var.v8);
                }
                profileActivity2.y3(z7 ? 2 : 1);
                ov1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        ov1Var = this.H;
        TLRPC.User i3 = ov1Var.i();
        chat = ov1Var.e;
        if (chat == null) {
        }
        if (chat != null) {
            chat = ov1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
            if (chat != null) {
            }
        }
        imageReceiver = c92Var.getImageReceiver();
        str = imageReceiver.R;
        z4 = hq5.z();
        if (str != null) {
            t = imageReceiver.t();
            if (t instanceof BitmapDrawable) {
                z4.K((BitmapDrawable) t, str, false);
            }
        }
        if (!ov1Var.v4) {
        }
    }

    public final void g(int i, boolean z) {
        wxb wxbVar = this.G;
        if (wxbVar != null) {
            boolean z2 = this.n0;
            if (i != 0 || this.U) {
                qm0 qm0Var = this.a;
                if (z2) {
                    qm0Var.a(false, z);
                } else {
                    qm0Var.a(true, z);
                    wxbVar.b(i);
                }
            }
        }
    }

    public ne0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.b0;
    }

    public int getLeftPadding() {
        return this.M;
    }

    public xna getSharedMediaPreloader() {
        return this.d0;
    }

    public TextPaint getSubtitlePaint() {
        bt1 bt1Var = this.r;
        return bt1Var != null ? bt1Var.getTextPaint() : this.s.getPaint();
    }

    public View getSubtitleTextView() {
        bt1 bt1Var = this.r;
        if (bt1Var != null) {
            return bt1Var;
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

    public era getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        bt1 bt1Var = this.h;
        float max = bt1Var != null ? Math.max(0.0f, bt1Var.getExactWidthIncludeDrawables()) : 0.0f;
        bt1 bt1Var2 = this.r;
        if (bt1Var2 != null) {
            max = Math.max(max, bt1Var2.getExactWidthIncludeDrawables());
        }
        c92 c92Var = this.e;
        return (int) (max + ((c92Var == null || c92Var.getVisibility() != 0) ? gl.M(34.0f) : gl.M(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        if (charSequence != null) {
            charSequence = yw3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (z || z2 || z3) {
            this.p0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof sy9) || ((sy9) this.h.getRightDrawable2()).f != i) {
                sy9 sy9Var = new sy9(i);
                sy9Var.b(etb.v0(i == 2 ? etb.p7 : etb.B8, this.e0));
                this.h.j(sy9Var);
                this.r0 = ue6.M0(i == 2 ? 2131744987 : 2131745577, null);
                this.o0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.t0 = mutate;
            int i2 = etb.qi;
            atb atbVar = this.e0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            cub.x(this, mutate, i2, atbVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.u0 = mutate2;
            cub.x(this, mutate2, etb.ri, this.e0, mode);
            this.h.j(new co2(this.t0, this.u0));
            this.o0 = true;
            this.r0 = ue6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof sy9) {
            this.h.j(null);
            this.o0 = false;
            this.r0 = null;
        }
        if (z5 || bh3.f(emojiStatus) != 0) {
            if ((this.h.getRightDrawable() instanceof ul) && (((ul) this.h.getRightDrawable()).a instanceof vl)) {
                ((vl) ((ul) this.h.getRightDrawable()).a).o(this.h);
            }
            if (bh3.f(emojiStatus) != 0) {
                this.g0.j(bh3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.s0 = mutate3;
                cub.x(this, mutate3, etb.qi, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(etb.v0(etb.qi, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = ue6.M0(2131754797, null);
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
        bt1 bt1Var = this.h;
        cub.q(bt1Var);
        bt1 bt1Var2 = this.r;
        cub.q(bt1Var2);
        bt1Var.setTextColor(i);
        bt1Var2.setTextColor(i2);
        bt1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        bt1 bt1Var = this.h;
        bt1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = ue6.M0(2131747615, null);
            } else {
                this.r0 = null;
            }
            bt1Var.j(drawable2);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        bc0 bc0Var = this.J;
        bc0Var.q(user);
        boolean B = rgc.B(user);
        c92 c92Var = this.e;
        if (B) {
            bc0Var.f(12);
            bc0Var.p = 0.8f;
            if (c92Var != null) {
                c92Var.n(null, null, bc0Var, user);
                return;
            }
            return;
        }
        if (rgc.u(user)) {
            bc0Var.f(21);
            bc0Var.p = 0.8f;
            if (c92Var != null) {
                c92Var.n(null, null, bc0Var, user);
                return;
            }
            return;
        }
        if (!rgc.D(user) || z) {
            bc0Var.p = 1.0f;
            if (c92Var != null) {
                c92Var.g(user, bc0Var);
                return;
            }
            return;
        }
        bc0Var.f(1);
        bc0Var.p = 0.8f;
        if (c92Var != null) {
            c92Var.n(null, null, bc0Var, user);
        }
    }

    public final void l() {
        int i = this.W;
        String M0 = i == 2 ? ue6.M0(2131742851, null) : i == 1 ? ue6.M0(2131751766, null) : i == 5 ? ue6.M0(2131743452, null) : i == 4 ? ue6.M0(2131751764, null) : null;
        atb atbVar = this.e0;
        hn hnVar = this.s;
        bt1 bt1Var = this.r;
        if (M0 == null) {
            CharSequence charSequence = this.a0;
            if (charSequence != null) {
                if (bt1Var != null) {
                    bt1Var.k(charSequence);
                    this.a0 = null;
                    Integer num = this.c0;
                    if (num != null) {
                        bt1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.b0;
                        if (i2 >= 0) {
                            cub.W(bt1Var, i2, atbVar);
                            bt1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (hnVar != null) {
                    hnVar.c(charSequence, !ue6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        hnVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            cub.U(hnVar, i3, atbVar);
                            hnVar.setTag(Integer.valueOf(this.b0));
                        }
                    }
                }
            }
        } else if (bt1Var != null) {
            if (this.a0 == null) {
                this.a0 = bt1Var.getText();
            }
            bt1Var.k(M0);
            Integer num3 = this.c0;
            if (num3 != null) {
                bt1Var.setTextColor(num3.intValue());
            } else {
                int i4 = etb.B8;
                cub.W(bt1Var, i4, atbVar);
                bt1Var.setTag(Integer.valueOf(i4));
            }
        } else if (hnVar != null) {
            if (this.a0 == null) {
                this.a0 = hnVar.getText();
            }
            hnVar.c(M0, !ue6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                hnVar.setTextColor(num4.intValue());
            } else {
                int i5 = etb.B8;
                cub.U(hnVar, i5, atbVar);
                hnVar.setTag(Integer.valueOf(i5));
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
        ov1 ov1Var = this.H;
        if (ov1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = ov1Var.s8;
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
                    TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == dgc.h(i).e()) && X1.status.expires > 10000)) {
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
        atb atbVar = this.e0;
        boolean[] zArr = this.S;
        hn hnVar = this.s;
        bt1 bt1Var = this.r;
        bt1 bt1Var2 = this.h;
        int i7 = this.K;
        ov1 ov1Var = this.H;
        if (ov1Var != null) {
            if (ov1Var.g4 == 6) {
                String str = ov1Var.e4.link;
                d51[] d51VarArr = d51.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User i8 = ov1Var.i();
            TLRPC.Chat chat = ov1Var.e;
            boolean z4 = rgc.D(i8) && ov1Var.g4 == 0 && ov1Var.getMessagesController().F1().c() >= 3 && (this.v0 || fg7.e1().getInt("savedmsgschatshint", 0) < 3);
            if (((rgc.D(i8) && !z4) || rgc.B(i8) || ((i8 != null && i8.id == 489000) || ((i = ov1Var.g4) != 0 && i != 8))) && ov1Var.g4 != 3) {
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
                    fg7.e1().edit().putInt("savedmsgschatshint", fg7.e1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = fg7.s1(i7).C1(ov1Var.a(), ov1Var.s4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (C1 != null && C1.length() != 0 && (!ae2.T(chat) || chat.megagroup)) {
                if (ov1Var.j8() && bt1Var2.getTag() != null) {
                    bt1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.R;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.R = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(bt1Var2, (Property<bt1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 1.0f));
                        this.R.addListener(new f92(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        bt1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer D1 = fg7.s1(i7).D1(ov1Var.a(), ov1Var.s4);
                charSequence = (D1 == null || D1.intValue() != 5) ? C1 : yw3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (ov1Var.j8() && !ov1Var.x4) {
                    if (bt1Var2.getTag() == null) {
                        bt1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.R;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.R = null;
                        }
                        if (!z) {
                            bt1Var2.setTranslationY(gl.M(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.R = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(bt1Var2, (Property<bt1, Float>) property2, gl.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.R.addListener(new f92(this, (byte) 0));
                            this.R.setDuration(180L);
                            this.R.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i9 = ov1Var.g4;
                if (i9 != 8) {
                    if (i9 == 3) {
                        hy9 F1 = ov1Var.getMessagesController().F1();
                        long e7 = ov1Var.e7();
                        ArrayList arrayList = F1.j;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            gy9 gy9Var = (gy9) arrayList.get(i10);
                            if (gy9Var.a == e7) {
                                i5 = gy9Var.e;
                                break;
                            }
                            i10++;
                        }
                        charSequence = ue6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (ov1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f = fg7.s1(i7).h4.f(chat.id, ov1Var.c());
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
                                G = ue6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = ue6.a0(null, null, 2131743654, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = ov1Var.s8;
                            int i11 = this.V;
                            if (ae2.T(chat)) {
                                if (chatFull == null || (i2 = chatFull.participants_count) == 0) {
                                    G = chat.megagroup ? chatFull == null ? ue6.M0(2131748522, null).toLowerCase() : chat.has_geo ? ue6.M0(2131748385, null).toLowerCase() : ae2.t0(chat) ? ue6.M0(2131748381, null).toLowerCase() : ue6.M0(2131748384, null).toLowerCase() : ae2.t0(chat) ? ue6.M0(2131752280, null).toLowerCase() : ue6.M0(2131752291, null).toLowerCase();
                                } else if (chat.megagroup) {
                                    G = i11 > 1 ? rw6.o(ue6.G(i2, "Members", new Object[0]), ", ", ue6.G(Math.min(i11, chatFull.participants_count), "OnlineCount", new Object[0])) : ue6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean B1 = gl.B1();
                                    int i12 = chatFull.participants_count;
                                    if (B1) {
                                        iArr[0] = i12;
                                        S = String.valueOf(i12);
                                    } else {
                                        S = ue6.S(iArr, i12);
                                    }
                                    G = chat.megagroup ? ue6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : ue6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (ae2.k0(chat)) {
                                G = ue6.M0(2131742374, null);
                            } else if (ae2.l0(chat)) {
                                G = ue6.M0(2131742380, null);
                            } else {
                                int i13 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i13 = chatParticipants.participants.size();
                                }
                                G = (i11 <= 1 || i13 == 0) ? ue6.G(i13, "Members", new Object[0]) : rw6.o(ue6.G(i13, "Members", new Object[0]), ", ", ue6.G(i11, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (i8 != null) {
                                TLRPC.User X1 = fg7.s1(i7).X1(Long.valueOf(i8.id));
                                if (X1 != null) {
                                    i8 = X1;
                                }
                                if (!rgc.B(i8)) {
                                    long j = i8.id;
                                    if (j != 489000) {
                                        if (j == dgc.h(i7).e()) {
                                            charSequence = z5 ? gl.E2(ue6.M0(2131745607, null), false) : ue6.M0(2131752146, null);
                                        } else {
                                            long j2 = i8.id;
                                            if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                                z2 = false;
                                                charSequence = ue6.M0(2131745276, null);
                                            } else if (fg7.K2(i8)) {
                                                charSequence = ue6.M0(2131743965, null);
                                            } else if (i8.bot) {
                                                int i14 = i8.bot_active_users;
                                                charSequence = i14 != 0 ? ue6.H(',', "BotUsers", i14) : rgc.e(i8);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = ue6.d0(i7, i8, zArr, this.f0 ? this.T : null);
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
                } else if (ov1Var.i4) {
                    charSequence = ue6.M0(2131752176, null);
                    z3 = false;
                } else {
                    if (ov1Var.c() == 0) {
                        x3c x3cVar = ov1Var.getMessagesController().h4;
                        long j3 = -ov1Var.a();
                        int size = (!x3cVar.e(j3) || (l = x3cVar.l(j3)) == null) ? 0 : l.size();
                        G = size > 0 ? ue6.H(',', "Chats", size) : ue6.M0(2131752176, null);
                    } else {
                        TLRPC.TL_forumTopic f2 = fg7.s1(i7).h4.f(chat.id, ov1Var.c());
                        int i15 = f2 != null ? f2.totalMessagesCount : 0;
                        G = i15 > 0 ? ue6.G(i15, "messages", Integer.valueOf(i15)) : ue6.a0(null, null, 2131743654, qq4.j(i7, chat, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.b0 = z3 ? etb.pa : etb.B8;
            if (this.a0 != null) {
                this.a0 = charSequence;
            } else if (bt1Var != null) {
                bt1Var.k(charSequence);
                Integer num = this.c0;
                if (num == null) {
                    cub.W(bt1Var, this.b0, atbVar);
                    bt1Var.setTag(Integer.valueOf(this.b0));
                } else {
                    bt1Var.setTextColor(num.intValue());
                }
            } else {
                hnVar.c(charSequence, z, true);
                Integer num2 = this.c0;
                if (num2 == null) {
                    cub.U(hnVar, this.b0, atbVar);
                    hnVar.setTag(Integer.valueOf(this.b0));
                } else {
                    hnVar.setTextColor(num2.intValue());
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
        ov1 ov1Var = this.H;
        if (ov1Var != null) {
            int i = this.K;
            or7.f(i).b(this, or7.T1);
            or7.e().b(this, or7.l4);
            if (ov1Var.g4 == 3) {
                or7.f(i).b(this, or7.h3);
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
        ov1 ov1Var = this.H;
        if (ov1Var != null) {
            int i = this.K;
            or7.f(i).n(this, or7.T1);
            or7.e().n(this, or7.l4);
            if (ov1Var.g4 == 3) {
                or7.f(i).n(this, or7.h3);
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
        bt1 bt1Var = this.r;
        if (bt1Var != null) {
            sb.append(bt1Var.getText());
        } else {
            hn hnVar = this.s;
            if (hnVar != null) {
                sb.append(hnVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ue6.M0(2131747500, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        c92 c92Var = this.e;
        int measuredHeight = (((currentActionBarHeight - c92Var.getMeasuredHeight()) - 2) / 2) + (this.L ? gl.m : 0);
        int M = gl.M(this.m0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.M + 1;
        int i6 = measuredHeight + 1;
        c92Var.layout(i5, i6, c92Var.getMeasuredWidth() + i5, c92Var.getMeasuredHeight() + i6);
        int i7 = this.M;
        int visibility = c92Var.getVisibility();
        boolean z2 = this.m0;
        int M2 = i7 + gl.M(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.N;
        era eraVar = (era) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        bt1 bt1Var = this.h;
        if (visibility2 != 8) {
            bt1Var.layout(M2, (gl.M(1.66f) + measuredHeight) - bt1Var.getPaddingTop(), bt1Var.getMeasuredWidth() + M2, bt1Var.getPaddingBottom() + ((gl.M(1.66f) + (bt1Var.getTextHeight() + measuredHeight)) - bt1Var.getPaddingTop()));
            if (eraVar != null) {
                eraVar.layout(M2, gl.M(1.66f) + measuredHeight, eraVar.getMeasuredWidth() + M2, gl.M(1.66f) + eraVar.getTextHeight() + measuredHeight);
            }
        } else {
            bt1Var.layout(M2, (gl.M(11.0f) + measuredHeight) - bt1Var.getPaddingTop(), bt1Var.getMeasuredWidth() + M2, bt1Var.getPaddingBottom() + ((gl.M(11.0f) + (bt1Var.getTextHeight() + measuredHeight)) - bt1Var.getPaddingTop()));
            if (eraVar != null) {
                eraVar.layout(M2, gl.M(10.0f) + measuredHeight, eraVar.getMeasuredWidth() + M2, gl.M(10.0f) + eraVar.getTextHeight() + measuredHeight);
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
        bt1 bt1Var2 = this.r;
        if (bt1Var2 != null) {
            bt1Var2.layout(M2, M, bt1Var2.getMeasuredWidth() + M2, bt1Var2.getTextHeight() + M);
        } else {
            hn hnVar = this.s;
            if (hnVar != null) {
                hnVar.layout(M2, M, hnVar.getMeasuredWidth() + M2, hnVar.getTextHeight() + M);
            }
        }
        era eraVar2 = (era) this.w.get();
        if (eraVar2 != null) {
            eraVar2.layout(M2, M, eraVar2.getMeasuredWidth() + M2, eraVar2.getTextHeight() + M);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        c92 c92Var = this.e;
        int M = size - gl.M((c92Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        c92Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), TLObject.FLAG_31);
        bt1 bt1Var = this.h;
        bt1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        hn hnVar = this.s;
        bt1 bt1Var2 = this.r;
        if (bt1Var2 != null) {
            bt1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_31));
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
            View view = (era) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            era eraVar = new era(getContext());
            atomicReference.set(eraVar);
            int i4 = etb.A8;
            atb atbVar = this.e0;
            cub.W(eraVar, i4, atbVar);
            eraVar.setTextSizePx(gl.M(this.m0 ? 17.5f : 18.0f));
            eraVar.setGravity(3);
            eraVar.setTypeface(gl.o());
            eraVar.setLeftDrawableTopPadding(-gl.M(1.3f));
            eraVar.i(bt1Var.getRightDrawable());
            eraVar.j(bt1Var.getRightDrawable2());
            eraVar.setRightDrawableOutside(bt1Var.getRightDrawableOutside());
            eraVar.setLeftDrawable(bt1Var.getLeftDrawable());
            eraVar.l(bt1Var.getText(), false);
            ViewPropertyAnimator duration = eraVar.animate().alpha(0.0f).setDuration(350L);
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).withEndAction(new y82(this, (byte) 0)).start();
            addView(eraVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (era) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            era eraVar2 = new era(getContext());
            atomicReference2.set(eraVar2);
            int i5 = etb.B8;
            cub.W(eraVar2, i5, atbVar);
            eraVar2.setTag(Integer.valueOf(i5));
            eraVar2.setTextSizePx(gl.M(this.m0 ? 13.5f : 14.0f));
            eraVar2.setGravity(3);
            if (bt1Var2 != null) {
                eraVar2.l(bt1Var2.getText(), false);
            } else if (hnVar != null) {
                eraVar2.l(hnVar.getText(), false);
            }
            eraVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(q53Var).withEndAction(new y82(this, (byte) 1)).start();
            addView(eraVar2);
            setClipChildren(false);
        }
        era eraVar3 = (era) atomicReference.get();
        if (eraVar3 != null) {
            eraVar3.measure(zo8.f((c92Var.getVisibility() == 0 ? 54 : 0) + 16, this.Q, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), TLObject.FLAG_31));
        }
        this.P = size;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        h51 h51Var = this.i0;
        y82 y82Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            h51Var.c(true);
            gl.r(y82Var);
            gl.e3(y82Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            h51Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            gl.r(y82Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        bc0 bc0Var = this.J;
        bc0Var.p(chat);
        c92 c92Var = this.e;
        if (c92Var != null) {
            c92Var.g(chat, bc0Var);
            c92Var.setRoundRadius(gl.M(ae2.c0(chat) ? (chat == null || !fg7.s1(dgc.t0).O1().J(-chat.id)) ? 16.0f : 11.0f : 21.0f));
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
            bt1 bt1Var = this.r;
            if (bt1Var != null) {
                bt1Var.k(charSequence);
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
            aVar.o(true);
        }
    }

    public void setTitle(CharSequence charSequence) {
        h(charSequence, false, false, false, false, false, null, false);
    }

    public void setUserAvatar(TLRPC.User user) {
        k(user, false);
    }

    @Override // xsb
    public final void updateColors() {
        d7b d7bVar = this.O;
        atb atbVar = this.e0;
        if (d7bVar != null) {
            d7bVar.b(etb.v0(etb.pa, atbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int v0 = etb.v0(etb.qi, atbVar);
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
            tlVar.k(Integer.valueOf(etb.v0(etb.qi, atbVar)));
        }
        tl tlVar2 = this.g0;
        if (tlVar2 != null) {
            tlVar2.k(Integer.valueOf(etb.v0(etb.qi, atbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int v02 = etb.v0(etb.qi, atbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || v02 != this.y0) {
                this.y0 = v02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int v03 = etb.v0(etb.ri, atbVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || v03 != this.z0) {
                this.z0 = v03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        bt1 bt1Var = this.h;
        if (bt1Var != null) {
            try {
                if (bt1Var.getRightDrawable2() instanceof sy9) {
                    sy9 sy9Var = (sy9) bt1Var.getRightDrawable2();
                    sy9Var.b(etb.v0(sy9Var.f == 2 ? etb.p7 : etb.B8, atbVar));
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
        invalidate();
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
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

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
