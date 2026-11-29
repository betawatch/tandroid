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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class i92 extends FrameLayout implements v94, kp7, tqb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final tvb G;
    public final zv1 H;
    public final x4b[] I;
    public final rc0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public x4b O;
    public int P;
    public int Q;
    public AnimatorSet R;
    public final boolean[] S;
    public final boolean[] T;
    public final boolean U;
    public int V;
    public int W;
    public final fn0 a;
    public CharSequence a0;
    public boolean b;
    public int b0;
    public Integer c;
    public Integer c0;
    public final byte d;
    public final rla d0;
    public final e92 e;
    public final wqb e0;
    public final boolean f;
    public boolean f0;
    public final um g0;
    public final nt1 h;
    public final um h0;
    public final v51 i0;
    public final a92 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public final nt1 r;
    public String r0;
    public final jo s;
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
    public i92(Context context, e eVar, boolean z, wqb wqbVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        TLRPC.Chat chat;
        int i3;
        x4b[] x4bVarArr;
        int i4;
        r53 r53Var = r53.h;
        this.a = new fn0(0, this, r53Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        x4b[] x4bVarArr2 = new x4b[6];
        this.I = x4bVarArr2;
        this.J = new rc0((wqb) null);
        this.K = aec.t0;
        this.L = true;
        this.M = hm.L(8.0f);
        this.N = 0;
        this.P = -1;
        this.Q = -1;
        this.S = new boolean[1];
        this.T = new boolean[1];
        this.V = -1;
        this.b0 = -1;
        this.f0 = false;
        this.i0 = new v51(this);
        this.j0 = new a92(this, (byte) 2);
        this.o0 = false;
        this.p0 = false;
        this.q0 = null;
        this.r0 = null;
        this.e0 = wqbVar;
        boolean z3 = eVar instanceof zv1;
        if (z3) {
            this.H = (zv1) eVar;
        }
        zv1 zv1Var = this.H;
        boolean z4 = zv1Var != null && ((i4 = zv1Var.g4) == 0 || i4 == 8) && !nec.B(zv1Var.i()) && (this.H.i() == null || this.H.i().id != 489000);
        e92 e92Var = new e92(this, context, eVar, z4, wqbVar);
        this.e = e92Var;
        if (z3 || (eVar instanceof u2c)) {
            zv1 zv1Var2 = this.H;
            if (zv1Var2 == null || ((i = zv1Var2.g4) != 5 && i != 9 && i != 6 && i != 8 && !nec.w(zv1Var2.f))) {
                this.d0 = new rla(eVar);
            }
            zv1 zv1Var3 = this.H;
            if (zv1Var3 != null) {
                if (zv1Var3.k8()) {
                    zv1 zv1Var4 = this.H;
                    if (zv1Var4.m4 != null) {
                    }
                    z2 = true;
                    this.f = z2;
                    if (z2) {
                        e92Var.setVisibility(8);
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
        e92Var.setContentDescription(nd6.M0(2131754793, null));
        e92Var.setRoundRadius(hm.L(21.0f));
        addView(e92Var);
        if (z4) {
            zv1 zv1Var5 = this.H;
            TLRPC.Chat chat2 = zv1Var5 != null ? zv1Var5.e : null;
            if (chat2 != null && chat2.linked_community_id != 0) {
                s1f.b(e92Var, 0.05f, 1.2f);
            }
            final byte b = 0;
            e92Var.setOnClickListener(new View.OnClickListener(this) { // from class: c92
                public final /* synthetic */ i92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    i92 i92Var = this.b;
                    switch (b2) {
                        case 0:
                            if (!i92Var.d()) {
                                i92Var.e(true, false);
                                break;
                            }
                            break;
                        default:
                            i92Var.e(false, false);
                            break;
                    }
                }
            });
        }
        nt1 nt1Var = new nt1(context, atomicReference);
        this.h = nt1Var;
        nt1Var.setEllipsizeByGradient(true);
        asb.W(nt1Var, brb.A8, wqbVar);
        nt1Var.setTextSize(18);
        nt1Var.setGravity(3);
        nt1Var.setTypeface(hm.o());
        nt1Var.setLeftDrawableTopPadding(-hm.L(1.3f));
        nt1Var.setCanHideRightDrawable(false);
        nt1Var.setRightDrawableOutside(true);
        nt1Var.setPadding(0, hm.L(6.0f), 0, hm.L(12.0f));
        addView(nt1Var);
        if (o()) {
            jo joVar = new jo(context, true, true, true);
            this.s = joVar;
            joVar.b(0.3f, 320L, r53Var);
            joVar.setEllipsizeByGradient(true);
            int i6 = brb.B8;
            asb.U(joVar, i6, wqbVar);
            joVar.setTag(Integer.valueOf(i6));
            joVar.setTextSize(hm.L(14.0f));
            joVar.setGravity(3);
            joVar.setPadding(0, 0, hm.L(10.0f), 0);
            joVar.setTranslationY(-hm.L(1.0f));
            addView(joVar);
        } else {
            nt1 nt1Var2 = new nt1(context, atomicReference2);
            this.r = nt1Var2;
            nt1Var2.setEllipsizeByGradient(true);
            int i7 = brb.B8;
            asb.W(nt1Var2, i7, wqbVar);
            nt1Var2.setTag(Integer.valueOf(i7));
            nt1Var2.setTextSize(14);
            nt1Var2.setGravity(3);
            nt1Var2.setPadding(0, 0, hm.L(10.0f), 0);
            addView(nt1Var2);
        }
        if (this.H != null) {
            ImageView imageView = new ImageView(context);
            this.y = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setVisibility(8);
            imageView.setImageDrawable(new tl0());
            addView(imageView);
            ImageView imageView2 = new ImageView(context);
            this.x = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setVisibility(8);
            tvb tvbVar = new tvb(context, wqbVar);
            this.G = tvbVar;
            imageView2.setImageDrawable(tvbVar);
            tvbVar.k = true;
            tvbVar.b.setColor(0);
            addView(imageView2);
            this.U = z;
            imageView2.setOnClickListener(new tc1((Object) this, (Object) wqbVar, (byte) 13));
            if (z) {
                imageView2.setContentDescription(nd6.M0(2131745205, null));
            } else {
                imageView2.setContentDescription(nd6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.E = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            asb.s(imageView3, brb.s8, wqbVar, PorterDuff.Mode.SRC_IN);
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
        zv1 zv1Var6 = this.H;
        if (zv1Var6 != null && ((i2 = zv1Var6.g4) == 0 || i2 == 8 || i2 == 3)) {
            if (zv1Var6.k8()) {
                zv1 zv1Var7 = this.H;
                if (!zv1Var7.x4) {
                }
            }
            if (!nec.B(this.H.i()) && (this.H.i() == null || this.H.i().id != 489000)) {
                r7 = 1;
                final char c = 1 == true ? 1 : 0;
                setOnClickListener(new View.OnClickListener(this) { // from class: c92
                    public final /* synthetic */ i92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = c;
                        i92 i92Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!i92Var.d()) {
                                    i92Var.e(true, false);
                                    break;
                                }
                                break;
                            default:
                                i92Var.e(false, false);
                                break;
                        }
                    }
                });
                chat = this.H.e;
                x4bVarArr2[0] = new cbc(r7);
                x4bVarArr2[r7] = new oi2(r7);
                x4bVarArr2[2] = new xaa(r7);
                x4bVarArr2[3] = new bj8(wqbVar, false);
                x4bVarArr2[4] = new wp9(r7);
                x4bVarArr2[5] = new oi2();
                i3 = 0;
                while (true) {
                    x4bVarArr = this.I;
                    if (i3 < x4bVarArr.length) {
                        break;
                    }
                    x4bVarArr[i3].c(chat != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            chat = this.H.e;
            x4bVarArr2[0] = new cbc(r7);
            x4bVarArr2[r7] = new oi2(r7);
            x4bVarArr2[2] = new xaa(r7);
            x4bVarArr2[3] = new bj8(wqbVar, false);
            x4bVarArr2[4] = new wp9(r7);
            x4bVarArr2[5] = new oi2();
            i3 = 0;
            while (true) {
                x4bVarArr = this.I;
                if (i3 < x4bVarArr.length) {
                }
                x4bVarArr[i3].c(chat != null ? r7 : false);
                i3++;
            }
        }
        this.g0 = new um(hm.L(24.0f), this.h);
        this.h0 = new um(hm.L(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        zv1 zv1Var = this.H;
        nt1 nt1Var = this.r;
        if (nt1Var != null) {
            int i = 0;
            x4b[] x4bVarArr = this.I;
            if (!z) {
                this.O = null;
                nt1Var.setLeftDrawable((Drawable) null);
                nt1Var.g(null, null);
                while (i < x4bVarArr.length) {
                    x4b x4bVar = x4bVarArr[i];
                    if (x4bVar != null) {
                        x4bVar.e();
                    }
                    i++;
                }
                return;
            }
            try {
                int intValue = ye7.t1(this.K).E1(zv1Var.a(), zv1Var.s4).intValue();
                x4b x4bVar2 = x4bVarArr[intValue];
                if (x4bVar2 != null) {
                    wqb wqbVar = this.e0;
                    if (intValue == 5) {
                        nt1Var.g(x4bVar2, "**oo**");
                        x4bVarArr[intValue].b(brb.v0(brb.pa, wqbVar));
                        nt1Var.setLeftDrawable((Drawable) null);
                    } else {
                        nt1Var.g(null, null);
                        x4bVarArr[intValue].b(brb.v0(brb.pa, wqbVar));
                        nt1Var.setLeftDrawable(x4bVarArr[intValue]);
                    }
                    this.O = x4bVarArr[intValue];
                    while (i < x4bVarArr.length) {
                        x4b x4bVar3 = x4bVarArr[i];
                        if (x4bVar3 != null) {
                            if (i == intValue) {
                                x4bVar3.d();
                            } else {
                                x4bVar3.e();
                            }
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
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
        int L;
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            TLRPC.User i = zv1Var.i();
            TLRPC.Chat chat = zv1Var.e;
            if (zv1Var.g4 == 3) {
                long f7 = zv1Var.f7();
                if (f7 >= 0) {
                    user = zv1Var.getMessagesController().Y1(Long.valueOf(f7));
                    chat = null;
                } else {
                    chat = zv1Var.getMessagesController().N0(Long.valueOf(-f7));
                    user = null;
                }
            } else {
                user = i;
            }
            rc0 rc0Var = this.J;
            e92 e92Var = this.e;
            if (user == null) {
                if (!de2.p0(chat)) {
                    if (chat != null) {
                        rc0Var.p = 1.0f;
                        rc0Var.p(chat);
                        if (e92Var != null) {
                            e92Var.setAnimatedEmojiDrawable(null);
                            e92Var.g(chat, rc0Var);
                            if (chat.forum) {
                                L = hm.L(ye7.t1(aec.t0).P1().J(-chat.id) ? 11.0f : 16.0f);
                            } else {
                                L = hm.L(21.0f);
                            }
                            e92Var.setRoundRadius(L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long c = zv1Var.c();
                int i2 = this.K;
                if (!de2.A(i2, chat, 24) || c == 0) {
                    e92Var.setAnimatedEmojiDrawable(null);
                    up4.o(i2, chat, rc0Var, e92Var);
                } else if (c > 0) {
                    TLRPC.User Y1 = zv1Var.getMessagesController().Y1(Long.valueOf(c));
                    rc0Var.q(Y1);
                    e92Var.setAnimatedEmojiDrawable(null);
                    e92Var.g(Y1, rc0Var);
                } else {
                    TLRPC.Chat N0 = zv1Var.getMessagesController().N0(Long.valueOf(-c));
                    rc0Var.p(N0);
                    e92Var.setAnimatedEmojiDrawable(null);
                    e92Var.g(N0, rc0Var);
                }
                e92Var.setRoundRadius(hm.L(21.0f));
                return;
            }
            rc0Var.q(user);
            if (nec.B(user)) {
                rc0Var.p = 0.8f;
                rc0Var.f(12);
                if (e92Var != null) {
                    e92Var.setAnimatedEmojiDrawable(null);
                    e92Var.n(null, null, rc0Var, user);
                    return;
                }
                return;
            }
            if (nec.u(user)) {
                rc0Var.p = 0.8f;
                rc0Var.f(21);
                if (e92Var != null) {
                    e92Var.setAnimatedEmojiDrawable(null);
                    e92Var.n(null, null, rc0Var, user);
                    return;
                }
                return;
            }
            if (nec.D(user) && zv1Var.g4 == 3) {
                rc0Var.p = 0.8f;
                rc0Var.f(22);
                if (e92Var != null) {
                    e92Var.setAnimatedEmojiDrawable(null);
                    e92Var.n(null, null, rc0Var, user);
                    return;
                }
                return;
            }
            if (!nec.D(user)) {
                rc0Var.p = 1.0f;
                if (e92Var != null) {
                    e92Var.setAnimatedEmojiDrawable(null);
                    e92Var.a.V(user, rc0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            rc0Var.p = 0.8f;
            rc0Var.f(1);
            if (e92Var != null) {
                e92Var.setAnimatedEmojiDrawable(null);
                e92Var.n(null, null, rc0Var, user);
            }
        }
    }

    public final um c(long j) {
        if (j == 0) {
            return null;
        }
        um umVar = this.h0;
        umVar.j(j, false);
        umVar.k(Integer.valueOf(brb.v0(brb.qi, this.e0)));
        int L = hm.L(1.0f);
        umVar.J = 0;
        umVar.K = L;
        return umVar;
    }

    public boolean d() {
        return false;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.T1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != op7.l4) {
            if (i == op7.h3) {
                n(true);
            }
        } else {
            nt1 nt1Var = this.h;
            if (nt1Var != null) {
                nt1Var.invalidate();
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
                RectF rectF = hm.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-hm.L(3.0f), -hm.L(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z2) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - hm.N(0.33f), imageView.getScaleX() * hm.N(12.0f), brb.Gm);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * hm.N(7.66f), brb.Gm);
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
        zv1 zv1Var;
        TLRPC.Chat chat;
        ImageReceiver imageReceiver;
        String str;
        dp5 z4;
        long j;
        v02 v02Var;
        Drawable t;
        TLRPC.User Y1;
        e92 e92Var = this.e;
        if (z) {
            if (!hm.O1()) {
                Point point = hm.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            zv1Var = this.H;
            TLRPC.User i = zv1Var.i();
            chat = zv1Var.e;
            boolean z5 = chat == null && chat.monoforum;
            if (chat != null && chat.monoforum) {
                chat = zv1Var.getMessagesController().N0(Long.valueOf(chat.linked_monoforum_id));
                if (chat != null) {
                    return;
                }
                if (zv1Var.k7() != 0 && (Y1 = zv1Var.getMessagesController().Y1(Long.valueOf(zv1Var.k7()))) != null) {
                    chat = null;
                    i = Y1;
                }
            }
            imageReceiver = e92Var.getImageReceiver();
            str = imageReceiver.R;
            z4 = dp5.z();
            if (str != null && !z4.F(str, false)) {
                t = imageReceiver.t();
                if ((t instanceof BitmapDrawable) && !(t instanceof ln)) {
                    z4.K((BitmapDrawable) t, str, false);
                }
            }
            if (!zv1Var.v4) {
                if (chat != null) {
                    zv1Var.presentFragment(ProfileActivity.S2(-chat.id), z2);
                    return;
                }
                return;
            }
            rla rlaVar = this.d0;
            if (i == null) {
                boolean z6 = z3;
                if (chat != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (zv1Var.g4 == 3) {
                        bundle.putLong("topic_id", zv1Var.f7());
                    } else if (zv1Var.x4) {
                        bundle.putLong("topic_id", zv1Var.m4.e1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, rlaVar);
                    if (!z5) {
                        profileActivity.u3(zv1Var.r8);
                    }
                    profileActivity.B3(z6 ? 2 : 1);
                    zv1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (i.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (nec.D(i)) {
                    e eVar = rlaVar.x;
                    int[] iArr = rlaVar.c;
                    int i2 = 0;
                    while (true) {
                        if (i2 < iArr.length) {
                            if (iArr[i2] > 0) {
                                break;
                            } else {
                                i2++;
                            }
                        } else if (!rlaVar.f && (eVar == null || rlaVar.r != eVar.getUserConfig().e() || rlaVar.s != 0 || !eVar.getMessagesController().G1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", zv1Var.a());
                    if (zv1Var.g4 == 3) {
                        bundle2.putLong("topic_id", zv1Var.f7());
                    }
                    co6 co6Var = new co6(bundle2, rlaVar);
                    co6Var.c = zv1Var.r8;
                    zv1Var.presentFragment(co6Var, z2);
                    return;
                }
                if (zv1Var.g4 != 0 || z5 || nec.w(i)) {
                    j = 0;
                } else {
                    j = 0;
                    rs0 f0 = rs0.f0(zv1Var.getCurrentAccount(), i.id);
                    if (f0 != null) {
                        zv1Var.presentFragment(f0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (zv1Var.g4 == 3) {
                    long f7 = zv1Var.f7();
                    bundle2.putBoolean("saved", true);
                    if (f7 >= j) {
                        bundle2.putLong("user_id", f7);
                    } else {
                        bundle2.putLong("chat_id", -f7);
                    }
                } else {
                    bundle2.putLong("user_id", i.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", zv1Var.a());
                    }
                }
                if (nec.w(i)) {
                    bundle2.putLong("topic_id", zv1Var.c());
                }
                k7 k7Var = zv1Var.Z1;
                bundle2.putBoolean("reportSpam", (k7Var == null || (v02Var = zv1Var.b1) == null || !v02Var.d(k7Var) || zv1Var.c2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", brb.v0(brb.s8, this.e0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, rlaVar);
                if (!z5) {
                    profileActivity2.C3(zv1Var.s8, zv1Var.t8, zv1Var.u8);
                }
                profileActivity2.B3(z7 ? 2 : 1);
                zv1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        zv1Var = this.H;
        TLRPC.User i3 = zv1Var.i();
        chat = zv1Var.e;
        if (chat == null) {
        }
        if (chat != null) {
            chat = zv1Var.getMessagesController().N0(Long.valueOf(chat.linked_monoforum_id));
            if (chat != null) {
            }
        }
        imageReceiver = e92Var.getImageReceiver();
        str = imageReceiver.R;
        z4 = dp5.z();
        if (str != null) {
            t = imageReceiver.t();
            if (t instanceof BitmapDrawable) {
                z4.K((BitmapDrawable) t, str, false);
            }
        }
        if (!zv1Var.v4) {
        }
    }

    public final void g(int i, boolean z) {
        tvb tvbVar = this.G;
        if (tvbVar != null) {
            boolean z2 = this.n0;
            if (i != 0 || this.U) {
                fn0 fn0Var = this.a;
                if (z2) {
                    fn0Var.a(false, z);
                } else {
                    fn0Var.a(true, z);
                    tvbVar.b(i);
                }
            }
        }
    }

    public df0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.b0;
    }

    public int getLeftPadding() {
        return this.M;
    }

    public rla getSharedMediaPreloader() {
        return this.d0;
    }

    public TextPaint getSubtitlePaint() {
        nt1 nt1Var = this.r;
        return nt1Var != null ? nt1Var.getTextPaint() : this.s.getPaint();
    }

    public View getSubtitleTextView() {
        nt1 nt1Var = this.r;
        if (nt1Var != null) {
            return nt1Var;
        }
        jo joVar = this.s;
        if (joVar != null) {
            return joVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public yoa getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        nt1 nt1Var = this.h;
        float max = nt1Var != null ? Math.max(0.0f, nt1Var.getExactWidthIncludeDrawables()) : 0.0f;
        nt1 nt1Var2 = this.r;
        if (nt1Var2 != null) {
            max = Math.max(max, nt1Var2.getExactWidthIncludeDrawables());
        }
        e92 e92Var = this.e;
        return (int) (max + ((e92Var == null || e92Var.getVisibility() != 0) ? hm.L(34.0f) : hm.L(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        if (charSequence != null) {
            charSequence = uw3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (z || z2 || z3) {
            this.p0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof rw9) || ((rw9) this.h.getRightDrawable2()).f != i) {
                rw9 rw9Var = new rw9(i);
                rw9Var.b(brb.v0(i == 2 ? brb.p7 : brb.B8, this.e0));
                this.h.j(rw9Var);
                this.r0 = nd6.M0(i == 2 ? 2131744968 : 2131745558, null);
                this.o0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.t0 = mutate;
            int i2 = brb.qi;
            wqb wqbVar = this.e0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            asb.x(this, mutate, i2, wqbVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.u0 = mutate2;
            asb.x(this, mutate2, brb.ri, this.e0, mode);
            this.h.j(new go2(this.t0, this.u0));
            this.o0 = true;
            this.r0 = nd6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof rw9) {
            this.h.j(null);
            this.o0 = false;
            this.r0 = null;
        }
        if (z5 || fh3.f(emojiStatus) != 0) {
            if ((this.h.getRightDrawable() instanceof vm) && (((vm) this.h.getRightDrawable()).a instanceof wm)) {
                ((wm) ((vm) this.h.getRightDrawable()).a).o(this.h);
            }
            if (fh3.f(emojiStatus) != 0) {
                this.g0.j(fh3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.s0 = mutate3;
                asb.x(this, mutate3, brb.qi, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(brb.v0(brb.qi, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = nd6.M0(2131754797, null);
        } else {
            this.h.i(null);
            this.q0 = null;
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.m(z6);
        }
    }

    public final void i(int i, int i2) {
        nt1 nt1Var = this.h;
        asb.q(nt1Var);
        nt1 nt1Var2 = this.r;
        asb.q(nt1Var2);
        nt1Var.setTextColor(i);
        nt1Var2.setTextColor(i2);
        nt1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        nt1 nt1Var = this.h;
        nt1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = nd6.M0(2131747596, null);
            } else {
                this.r0 = null;
            }
            nt1Var.j(drawable2);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.m(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        rc0 rc0Var = this.J;
        rc0Var.q(user);
        boolean B = nec.B(user);
        e92 e92Var = this.e;
        if (B) {
            rc0Var.f(12);
            rc0Var.p = 0.8f;
            if (e92Var != null) {
                e92Var.n(null, null, rc0Var, user);
                return;
            }
            return;
        }
        if (nec.u(user)) {
            rc0Var.f(21);
            rc0Var.p = 0.8f;
            if (e92Var != null) {
                e92Var.n(null, null, rc0Var, user);
                return;
            }
            return;
        }
        if (!nec.D(user) || z) {
            rc0Var.p = 1.0f;
            if (e92Var != null) {
                e92Var.g(user, rc0Var);
                return;
            }
            return;
        }
        rc0Var.f(1);
        rc0Var.p = 0.8f;
        if (e92Var != null) {
            e92Var.n(null, null, rc0Var, user);
        }
    }

    public final void l() {
        int i = this.W;
        String M0 = i == 2 ? nd6.M0(2131742832, null) : i == 1 ? nd6.M0(2131751742, null) : i == 5 ? nd6.M0(2131743433, null) : i == 4 ? nd6.M0(2131751740, null) : null;
        wqb wqbVar = this.e0;
        jo joVar = this.s;
        nt1 nt1Var = this.r;
        if (M0 == null) {
            CharSequence charSequence = this.a0;
            if (charSequence != null) {
                if (nt1Var != null) {
                    nt1Var.k(charSequence);
                    this.a0 = null;
                    Integer num = this.c0;
                    if (num != null) {
                        nt1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.b0;
                        if (i2 >= 0) {
                            asb.W(nt1Var, i2, wqbVar);
                            nt1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (joVar != null) {
                    joVar.c(charSequence, !nd6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        joVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            asb.U(joVar, i3, wqbVar);
                            joVar.setTag(Integer.valueOf(this.b0));
                        }
                    }
                }
            }
        } else if (nt1Var != null) {
            if (this.a0 == null) {
                this.a0 = nt1Var.getText();
            }
            nt1Var.k(M0);
            Integer num3 = this.c0;
            if (num3 != null) {
                nt1Var.setTextColor(num3.intValue());
            } else {
                int i4 = brb.B8;
                asb.W(nt1Var, i4, wqbVar);
                nt1Var.setTag(Integer.valueOf(i4));
            }
        } else if (joVar != null) {
            if (this.a0 == null) {
                this.a0 = joVar.getText();
            }
            joVar.c(M0, !nd6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                joVar.setTextColor(num4.intValue());
            } else {
                int i5 = brb.B8;
                asb.U(joVar, i5, wqbVar);
                joVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.m(true);
        }
    }

    public final void m() {
        TLRPC.UserStatus userStatus;
        boolean z;
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = zv1Var.r8;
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
                    TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (Y1 != null && (userStatus = Y1.status) != null && ((userStatus.expires > currentTime || Y1.id == aec.h(i).e()) && Y1.status.expires > 10000)) {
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
        wqb wqbVar = this.e0;
        boolean[] zArr = this.S;
        jo joVar = this.s;
        nt1 nt1Var = this.r;
        nt1 nt1Var2 = this.h;
        int i7 = this.K;
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            if (zv1Var.g4 == 6) {
                String str = zv1Var.e4.link;
                r51[] r51VarArr = r51.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User i8 = zv1Var.i();
            TLRPC.Chat chat = zv1Var.e;
            boolean z4 = nec.D(i8) && zv1Var.g4 == 0 && zv1Var.getMessagesController().G1().c() >= 3 && (this.v0 || ye7.f1().getInt("savedmsgschatshint", 0) < 3);
            if (((nec.D(i8) && !z4) || nec.B(i8) || ((i8 != null && i8.id == 489000) || ((i = zv1Var.g4) != 0 && i != 8))) && zv1Var.g4 != 3) {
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
                    ye7.f1().edit().putInt("savedmsgschatshint", ye7.f1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence D1 = ye7.t1(i7).D1(zv1Var.a(), zv1Var.s4, false);
            CharSequence charSequence = "";
            if (D1 != null) {
                D1 = TextUtils.replace(D1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (D1 != null && D1.length() != 0 && (!de2.T(chat) || chat.megagroup)) {
                if (zv1Var.k8() && nt1Var2.getTag() != null) {
                    nt1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.R;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.R = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nt1Var2, (Property<nt1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 1.0f));
                        this.R.addListener(new h92(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        nt1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer E1 = ye7.t1(i7).E1(zv1Var.a(), zv1Var.s4);
                charSequence = (E1 == null || E1.intValue() != 5) ? D1 : uw3.m(D1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (zv1Var.k8() && !zv1Var.x4) {
                    if (nt1Var2.getTag() == null) {
                        nt1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.R;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.R = null;
                        }
                        if (!z) {
                            nt1Var2.setTranslationY(hm.L(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.R = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(nt1Var2, (Property<nt1, Float>) property2, hm.L(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.R.addListener(new h92(this, (byte) 0));
                            this.R.setDuration(180L);
                            this.R.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i9 = zv1Var.g4;
                if (i9 != 8) {
                    if (i9 == 3) {
                        gw9 G1 = zv1Var.getMessagesController().G1();
                        long f7 = zv1Var.f7();
                        ArrayList arrayList = G1.j;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            fw9 fw9Var = (fw9) arrayList.get(i10);
                            if (fw9Var.a == f7) {
                                i5 = fw9Var.e;
                                break;
                            }
                            i10++;
                        }
                        charSequence = nd6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (zv1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f = ye7.t1(i7).h4.f(chat.id, zv1Var.c());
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
                                G = nd6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = nd6.a0(null, null, 2131743635, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = zv1Var.r8;
                            int i11 = this.V;
                            if (de2.T(chat)) {
                                if (chatFull == null || (i2 = chatFull.participants_count) == 0) {
                                    G = chat.megagroup ? chatFull == null ? nd6.M0(2131748501, null).toLowerCase() : chat.has_geo ? nd6.M0(2131748364, null).toLowerCase() : de2.t0(chat) ? nd6.M0(2131748360, null).toLowerCase() : nd6.M0(2131748363, null).toLowerCase() : de2.t0(chat) ? nd6.M0(2131752256, null).toLowerCase() : nd6.M0(2131752267, null).toLowerCase();
                                } else if (chat.megagroup) {
                                    G = i11 > 1 ? te4.y(nd6.G(i2, "Members", new Object[0]), ", ", nd6.G(Math.min(i11, chatFull.participants_count), "OnlineCount", new Object[0])) : nd6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean A1 = hm.A1();
                                    int i12 = chatFull.participants_count;
                                    if (A1) {
                                        iArr[0] = i12;
                                        S = String.valueOf(i12);
                                    } else {
                                        S = nd6.S(iArr, i12);
                                    }
                                    G = chat.megagroup ? nd6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : nd6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (de2.k0(chat)) {
                                G = nd6.M0(2131742428, null);
                            } else if (de2.l0(chat)) {
                                G = nd6.M0(2131742434, null);
                            } else {
                                int i13 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i13 = chatParticipants.participants.size();
                                }
                                G = (i11 <= 1 || i13 == 0) ? nd6.G(i13, "Members", new Object[0]) : te4.y(nd6.G(i13, "Members", new Object[0]), ", ", nd6.G(i11, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (i8 != null) {
                                TLRPC.User Y1 = ye7.t1(i7).Y1(Long.valueOf(i8.id));
                                if (Y1 != null) {
                                    i8 = Y1;
                                }
                                if (!nec.B(i8)) {
                                    long j = i8.id;
                                    if (j != 489000) {
                                        if (j == aec.h(i7).e()) {
                                            charSequence = z5 ? hm.D2(nd6.M0(2131745588, null), false) : nd6.M0(2131752122, null);
                                        } else {
                                            long j2 = i8.id;
                                            if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                                z2 = false;
                                                charSequence = nd6.M0(2131745257, null);
                                            } else if (ye7.L2(i8)) {
                                                charSequence = nd6.M0(2131743946, null);
                                            } else if (i8.bot) {
                                                int i14 = i8.bot_active_users;
                                                charSequence = i14 != 0 ? nd6.H(',', "BotUsers", i14) : nec.e(i8);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = nd6.d0(i7, i8, zArr, this.f0 ? this.T : null);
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
                } else if (zv1Var.i4) {
                    charSequence = nd6.M0(2131752152, null);
                    z3 = false;
                } else {
                    if (zv1Var.c() == 0) {
                        s1c s1cVar = zv1Var.getMessagesController().h4;
                        long j3 = -zv1Var.a();
                        int size = (!s1cVar.e(j3) || (l = s1cVar.l(j3)) == null) ? 0 : l.size();
                        G = size > 0 ? nd6.H(',', "Chats", size) : nd6.M0(2131752152, null);
                    } else {
                        TLRPC.TL_forumTopic f2 = ye7.t1(i7).h4.f(chat.id, zv1Var.c());
                        int i15 = f2 != null ? f2.totalMessagesCount : 0;
                        G = i15 > 0 ? nd6.G(i15, "messages", Integer.valueOf(i15)) : nd6.a0(null, null, 2131743635, up4.j(i7, chat, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.b0 = z3 ? brb.pa : brb.B8;
            if (this.a0 != null) {
                this.a0 = charSequence;
            } else if (nt1Var != null) {
                nt1Var.k(charSequence);
                Integer num = this.c0;
                if (num == null) {
                    asb.W(nt1Var, this.b0, wqbVar);
                    nt1Var.setTag(Integer.valueOf(this.b0));
                } else {
                    nt1Var.setTextColor(num.intValue());
                }
            } else {
                joVar.c(charSequence, z, true);
                Integer num2 = this.c0;
                if (num2 == null) {
                    asb.U(joVar, this.b0, wqbVar);
                    joVar.setTag(Integer.valueOf(this.b0));
                } else {
                    joVar.setTextColor(num2.intValue());
                }
            }
            a aVar = this.A0;
            if (aVar != null) {
                aVar.m(z);
            }
        }
    }

    public boolean o() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            int i = this.K;
            op7.f(i).b(this, op7.T1);
            op7.e().b(this, op7.l4);
            if (zv1Var.g4 == 3) {
                op7.f(i).b(this, op7.h3);
            }
            this.W = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        um umVar = this.g0;
        if (umVar != null) {
            umVar.a();
        }
        um umVar2 = this.h0;
        if (umVar2 != null) {
            umVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            int i = this.K;
            op7.f(i).n(this, op7.T1);
            op7.e().n(this, op7.l4);
            if (zv1Var.g4 == 3) {
                op7.f(i).n(this, op7.h3);
            }
        }
        um umVar = this.g0;
        if (umVar != null) {
            umVar.b();
        }
        um umVar2 = this.h0;
        if (umVar2 != null) {
            umVar2.b();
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
        nt1 nt1Var = this.r;
        if (nt1Var != null) {
            sb.append(nt1Var.getText());
        } else {
            jo joVar = this.s;
            if (joVar != null) {
                sb.append(joVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, nd6.M0(2131747481, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        e92 e92Var = this.e;
        int measuredHeight = (((currentActionBarHeight - e92Var.getMeasuredHeight()) - 2) / 2) + (this.L ? hm.m : 0);
        int L = hm.L(this.m0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.M + 1;
        int i6 = measuredHeight + 1;
        e92Var.layout(i5, i6, e92Var.getMeasuredWidth() + i5, e92Var.getMeasuredHeight() + i6);
        int i7 = this.M;
        int visibility = e92Var.getVisibility();
        boolean z2 = this.m0;
        int L2 = i7 + hm.L(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.N;
        yoa yoaVar = (yoa) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        nt1 nt1Var = this.h;
        if (visibility2 != 8) {
            nt1Var.layout(L2, (hm.L(1.66f) + measuredHeight) - nt1Var.getPaddingTop(), nt1Var.getMeasuredWidth() + L2, nt1Var.getPaddingBottom() + ((hm.L(1.66f) + (nt1Var.getTextHeight() + measuredHeight)) - nt1Var.getPaddingTop()));
            if (yoaVar != null) {
                yoaVar.layout(L2, hm.L(1.66f) + measuredHeight, yoaVar.getMeasuredWidth() + L2, hm.L(1.66f) + yoaVar.getTextHeight() + measuredHeight);
            }
        } else {
            nt1Var.layout(L2, (hm.L(11.0f) + measuredHeight) - nt1Var.getPaddingTop(), nt1Var.getMeasuredWidth() + L2, nt1Var.getPaddingBottom() + ((hm.L(11.0f) + (nt1Var.getTextHeight() + measuredHeight)) - nt1Var.getPaddingTop()));
            if (yoaVar != null) {
                yoaVar.layout(L2, hm.L(10.0f) + measuredHeight, yoaVar.getMeasuredWidth() + L2, hm.L(10.0f) + yoaVar.getTextHeight() + measuredHeight);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(hm.L(29.0f) + this.M, hm.L(27.33f) + measuredHeight, imageView.getMeasuredWidth() + hm.L(29.0f) + this.M, imageView.getMeasuredHeight() + hm.L(27.33f) + measuredHeight);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(hm.L(19.333f) + this.M, measuredHeight - hm.L(8.0f), imageView2.getMeasuredWidth() + hm.L(19.333f) + this.M, imageView2.getMeasuredHeight() + (measuredHeight - hm.L(8.0f)));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.layout(hm.L(28.0f) + this.M, hm.L(24.0f) + measuredHeight, imageView3.getMeasuredWidth() + hm.L(28.0f) + this.M, imageView3.getMeasuredHeight() + hm.L(24.0f) + measuredHeight);
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.layout(hm.L(28.0f) + this.M, hm.L(24.0f) + measuredHeight, imageView4.getMeasuredWidth() + hm.L(28.0f) + this.M, imageView4.getMeasuredHeight() + hm.L(24.0f) + measuredHeight);
        }
        nt1 nt1Var2 = this.r;
        if (nt1Var2 != null) {
            nt1Var2.layout(L2, L, nt1Var2.getMeasuredWidth() + L2, nt1Var2.getTextHeight() + L);
        } else {
            jo joVar = this.s;
            if (joVar != null) {
                joVar.layout(L2, L, joVar.getMeasuredWidth() + L2, joVar.getTextHeight() + L);
            }
        }
        yoa yoaVar2 = (yoa) this.w.get();
        if (yoaVar2 != null) {
            yoaVar2.layout(L2, L, yoaVar2.getMeasuredWidth() + L2, yoaVar2.getTextHeight() + L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        e92 e92Var = this.e;
        int L = size - hm.L((e92Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        e92Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(hm.L(32.0f), TLObject.FLAG_31);
        nt1 nt1Var = this.h;
        nt1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        jo joVar = this.s;
        nt1 nt1Var2 = this.r;
        if (nt1Var2 != null) {
            nt1Var2.measure(View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_31));
        } else if (joVar != null) {
            joVar.measure(View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_31));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(hm.L(14.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(14.0f), TLObject.FLAG_30));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(hm.L(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(34.0f), TLObject.FLAG_30));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i3 = this.P;
        AtomicReference atomicReference = this.n;
        if (i3 != -1 && i3 != size && i3 > size) {
            this.Q = i3;
            View view = (yoa) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            yoa yoaVar = new yoa(getContext());
            atomicReference.set(yoaVar);
            int i4 = brb.A8;
            wqb wqbVar = this.e0;
            asb.W(yoaVar, i4, wqbVar);
            yoaVar.setTextSizePx(hm.L(this.m0 ? 17.5f : 18.0f));
            yoaVar.setGravity(3);
            yoaVar.setTypeface(hm.o());
            yoaVar.setLeftDrawableTopPadding(-hm.L(1.3f));
            yoaVar.i(nt1Var.getRightDrawable());
            yoaVar.j(nt1Var.getRightDrawable2());
            yoaVar.setRightDrawableOutside(nt1Var.getRightDrawableOutside());
            yoaVar.setLeftDrawable(nt1Var.getLeftDrawable());
            yoaVar.l(nt1Var.getText(), false);
            ViewPropertyAnimator duration = yoaVar.animate().alpha(0.0f).setDuration(350L);
            r53 r53Var = r53.h;
            duration.setInterpolator(r53Var).withEndAction(new a92(this, (byte) 0)).start();
            addView(yoaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (yoa) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            yoa yoaVar2 = new yoa(getContext());
            atomicReference2.set(yoaVar2);
            int i5 = brb.B8;
            asb.W(yoaVar2, i5, wqbVar);
            yoaVar2.setTag(Integer.valueOf(i5));
            yoaVar2.setTextSizePx(hm.L(this.m0 ? 13.5f : 14.0f));
            yoaVar2.setGravity(3);
            if (nt1Var2 != null) {
                yoaVar2.l(nt1Var2.getText(), false);
            } else if (joVar != null) {
                yoaVar2.l(joVar.getText(), false);
            }
            yoaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(r53Var).withEndAction(new a92(this, (byte) 1)).start();
            addView(yoaVar2);
            setClipChildren(false);
        }
        yoa yoaVar3 = (yoa) atomicReference.get();
        if (yoaVar3 != null) {
            yoaVar3.measure(um8.f((e92Var.getVisibility() == 0 ? 54 : 0) + 16, this.Q, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(24.0f), TLObject.FLAG_31));
        }
        this.P = size;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        v51 v51Var = this.i0;
        a92 a92Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            v51Var.c(true);
            hm.r(a92Var);
            hm.d3(a92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            v51Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            hm.r(a92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        rc0 rc0Var = this.J;
        rc0Var.p(chat);
        e92 e92Var = this.e;
        if (e92Var != null) {
            e92Var.g(chat, rc0Var);
            e92Var.setRoundRadius(hm.L(de2.c0(chat) ? (chat == null || !ye7.t1(aec.t0).P1().J(-chat.id)) ? 16.0f : 11.0f : 21.0f));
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
            nt1 nt1Var = this.r;
            if (nt1Var != null) {
                nt1Var.k(charSequence);
            } else {
                jo joVar = this.s;
                if (joVar != null) {
                    joVar.setText(charSequence);
                }
            }
        } else {
            this.a0 = charSequence;
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.m(true);
        }
    }

    public void setTitle(CharSequence charSequence) {
        h(charSequence, false, false, false, false, false, null, false);
    }

    public void setUserAvatar(TLRPC.User user) {
        k(user, false);
    }

    @Override // tqb
    public final void updateColors() {
        x4b x4bVar = this.O;
        wqb wqbVar = this.e0;
        if (x4bVar != null) {
            x4bVar.b(brb.v0(brb.pa, wqbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int v0 = brb.v0(brb.qi, wqbVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || v0 != this.y0) {
                this.y0 = v0;
                porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        um umVar = this.h0;
        if (umVar != null) {
            umVar.k(Integer.valueOf(brb.v0(brb.qi, wqbVar)));
        }
        um umVar2 = this.g0;
        if (umVar2 != null) {
            umVar2.k(Integer.valueOf(brb.v0(brb.qi, wqbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int v02 = brb.v0(brb.qi, wqbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || v02 != this.y0) {
                this.y0 = v02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int v03 = brb.v0(brb.ri, wqbVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || v03 != this.z0) {
                this.z0 = v03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        nt1 nt1Var = this.h;
        if (nt1Var != null) {
            try {
                if (nt1Var.getRightDrawable2() instanceof rw9) {
                    rw9 rw9Var = (rw9) nt1Var.getRightDrawable2();
                    rw9Var.b(brb.v0(rw9Var.f == 2 ? brb.p7 : brb.B8, wqbVar));
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        invalidate();
    }

    public void f() {
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
