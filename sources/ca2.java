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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class ca2 extends FrameLayout implements ab4, zu7, fwb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final f1c G;
    public final kw1 H;
    public final oab[] I;
    public final zc0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public oab O;
    public int P;
    public int Q;
    public AnimatorSet R;
    public final boolean[] S;
    public final boolean[] T;
    public final boolean U;
    public int V;
    public int W;
    public final nn0 a;
    public CharSequence a0;
    public boolean b;
    public int b0;
    public Integer c;
    public Integer c0;
    public final byte d;
    public final cra d0;
    public final y92 e;
    public final iwb e0;
    public final boolean f;
    public boolean f0;
    public final om g0;
    public final xt1 h;
    public final om h0;
    public final e61 i0;
    public final u92 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public final xt1 r;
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
    public ca2(Context context, e eVar, boolean z, iwb iwbVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        TLRPC.Chat chat;
        int i3;
        oab[] oabVarArr;
        int i4;
        t63 t63Var = t63.h;
        this.a = new nn0(0, this, t63Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        oab[] oabVarArr2 = new oab[6];
        this.I = oabVarArr2;
        this.J = new zc0((iwb) null);
        this.K = njc.t0;
        this.L = true;
        this.M = bm.M(8.0f);
        this.N = 0;
        this.P = -1;
        this.Q = -1;
        this.S = new boolean[1];
        this.T = new boolean[1];
        this.V = -1;
        this.b0 = -1;
        this.f0 = false;
        this.i0 = new e61(this);
        this.j0 = new u92(this, (byte) 2);
        this.o0 = false;
        this.p0 = false;
        this.q0 = null;
        this.r0 = null;
        this.e0 = iwbVar;
        boolean z3 = eVar instanceof kw1;
        if (z3) {
            this.H = (kw1) eVar;
        }
        kw1 kw1Var = this.H;
        boolean z4 = kw1Var != null && ((i4 = kw1Var.g4) == 0 || i4 == 8) && !bkc.B(kw1Var.i()) && (this.H.i() == null || this.H.i().id != 489000);
        y92 y92Var = new y92(this, context, eVar, z4, iwbVar);
        this.e = y92Var;
        if (z3 || (eVar instanceof f8c)) {
            kw1 kw1Var2 = this.H;
            if (kw1Var2 == null || ((i = kw1Var2.g4) != 5 && i != 9 && i != 6 && i != 8 && !bkc.w(kw1Var2.f))) {
                this.d0 = new cra(eVar);
            }
            kw1 kw1Var3 = this.H;
            if (kw1Var3 != null) {
                if (kw1Var3.j8()) {
                    kw1 kw1Var4 = this.H;
                    if (kw1Var4.m4 != null) {
                    }
                    z2 = true;
                    this.f = z2;
                    if (z2) {
                        y92Var.setVisibility(8);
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
        y92Var.setContentDescription(kh6.M0(2131754793, null));
        y92Var.setRoundRadius(bm.M(21.0f));
        addView(y92Var);
        if (z4) {
            kw1 kw1Var5 = this.H;
            TLRPC.Chat chat2 = kw1Var5 != null ? kw1Var5.e : null;
            if (chat2 != null && chat2.linked_community_id != 0) {
                w7f.b(y92Var, 0.05f, 1.2f);
            }
            final byte b = 0;
            y92Var.setOnClickListener(new View.OnClickListener(this) { // from class: w92
                public final /* synthetic */ ca2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    ca2 ca2Var = this.b;
                    switch (b2) {
                        case 0:
                            if (!ca2Var.d()) {
                                ca2Var.e(true, false);
                                break;
                            }
                            break;
                        default:
                            ca2Var.e(false, false);
                            break;
                    }
                }
            });
        }
        xt1 xt1Var = new xt1(context, atomicReference);
        this.h = xt1Var;
        xt1Var.setEllipsizeByGradient(true);
        lxb.W(xt1Var, nwb.A8, iwbVar);
        xt1Var.setTextSize(18);
        xt1Var.setGravity(3);
        xt1Var.setTypeface(bm.o());
        xt1Var.setLeftDrawableTopPadding(-bm.M(1.3f));
        xt1Var.setCanHideRightDrawable(false);
        xt1Var.setRightDrawableOutside(true);
        xt1Var.setPadding(0, bm.M(6.0f), 0, bm.M(12.0f));
        addView(xt1Var);
        if (o()) {
            io ioVar = new io(context, true, true, true);
            this.s = ioVar;
            ioVar.b(0.3f, 320L, t63Var);
            ioVar.setEllipsizeByGradient(true);
            int i6 = nwb.B8;
            lxb.U(ioVar, i6, iwbVar);
            ioVar.setTag(Integer.valueOf(i6));
            ioVar.setTextSize(bm.M(14.0f));
            ioVar.setGravity(3);
            ioVar.setPadding(0, 0, bm.M(10.0f), 0);
            ioVar.setTranslationY(-bm.M(1.0f));
            addView(ioVar);
        } else {
            xt1 xt1Var2 = new xt1(context, atomicReference2);
            this.r = xt1Var2;
            xt1Var2.setEllipsizeByGradient(true);
            int i7 = nwb.B8;
            lxb.W(xt1Var2, i7, iwbVar);
            xt1Var2.setTag(Integer.valueOf(i7));
            xt1Var2.setTextSize(14);
            xt1Var2.setGravity(3);
            xt1Var2.setPadding(0, 0, bm.M(10.0f), 0);
            addView(xt1Var2);
        }
        if (this.H != null) {
            ImageView imageView = new ImageView(context);
            this.y = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setVisibility(8);
            imageView.setImageDrawable(new cm0());
            addView(imageView);
            ImageView imageView2 = new ImageView(context);
            this.x = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setVisibility(8);
            f1c f1cVar = new f1c(context, iwbVar);
            this.G = f1cVar;
            imageView2.setImageDrawable(f1cVar);
            f1cVar.k = true;
            f1cVar.b.setColor(0);
            addView(imageView2);
            this.U = z;
            imageView2.setOnClickListener(new cd1((Object) this, (Object) iwbVar, (byte) 13));
            if (z) {
                imageView2.setContentDescription(kh6.M0(2131745173, null));
            } else {
                imageView2.setContentDescription(kh6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.E = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            lxb.s(imageView3, nwb.s8, iwbVar, PorterDuff.Mode.SRC_IN);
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
        kw1 kw1Var6 = this.H;
        if (kw1Var6 != null && ((i2 = kw1Var6.g4) == 0 || i2 == 8 || i2 == 3)) {
            if (kw1Var6.j8()) {
                kw1 kw1Var7 = this.H;
                if (!kw1Var7.x4) {
                }
            }
            if (!bkc.B(this.H.i()) && (this.H.i() == null || this.H.i().id != 489000)) {
                r7 = 1;
                final char c = 1 == true ? 1 : 0;
                setOnClickListener(new View.OnClickListener(this) { // from class: w92
                    public final /* synthetic */ ca2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = c;
                        ca2 ca2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!ca2Var.d()) {
                                    ca2Var.e(true, false);
                                    break;
                                }
                                break;
                            default:
                                ca2Var.e(false, false);
                                break;
                        }
                    }
                });
                chat = this.H.e;
                oabVarArr2[0] = new qgc(r7);
                oabVarArr2[r7] = new fj2(r7);
                oabVarArr2[2] = new ega(r7);
                oabVarArr2[3] = new qo8(iwbVar, false);
                oabVarArr2[4] = new av9(r7);
                oabVarArr2[5] = new fj2();
                i3 = 0;
                while (true) {
                    oabVarArr = this.I;
                    if (i3 < oabVarArr.length) {
                        break;
                    }
                    oabVarArr[i3].c(chat != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            chat = this.H.e;
            oabVarArr2[0] = new qgc(r7);
            oabVarArr2[r7] = new fj2(r7);
            oabVarArr2[2] = new ega(r7);
            oabVarArr2[3] = new qo8(iwbVar, false);
            oabVarArr2[4] = new av9(r7);
            oabVarArr2[5] = new fj2();
            i3 = 0;
            while (true) {
                oabVarArr = this.I;
                if (i3 < oabVarArr.length) {
                }
                oabVarArr[i3].c(chat != null ? r7 : false);
                i3++;
            }
        }
        this.g0 = new om(bm.M(24.0f), this.h);
        this.h0 = new om(bm.M(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        kw1 kw1Var = this.H;
        xt1 xt1Var = this.r;
        if (xt1Var != null) {
            int i = 0;
            oab[] oabVarArr = this.I;
            if (!z) {
                this.O = null;
                xt1Var.setLeftDrawable((Drawable) null);
                xt1Var.g(null, null);
                while (i < oabVarArr.length) {
                    oab oabVar = oabVarArr[i];
                    if (oabVar != null) {
                        oabVar.e();
                    }
                    i++;
                }
                return;
            }
            try {
                int intValue = xi7.s1(this.K).D1(kw1Var.a(), kw1Var.s4).intValue();
                oab oabVar2 = oabVarArr[intValue];
                if (oabVar2 != null) {
                    iwb iwbVar = this.e0;
                    if (intValue == 5) {
                        xt1Var.g(oabVar2, "**oo**");
                        oabVarArr[intValue].b(nwb.w0(nwb.pa, iwbVar));
                        xt1Var.setLeftDrawable((Drawable) null);
                    } else {
                        xt1Var.g(null, null);
                        oabVarArr[intValue].b(nwb.w0(nwb.pa, iwbVar));
                        xt1Var.setLeftDrawable(oabVarArr[intValue]);
                    }
                    this.O = oabVarArr[intValue];
                    while (i < oabVarArr.length) {
                        oab oabVar3 = oabVarArr[i];
                        if (oabVar3 != null) {
                            if (i == intValue) {
                                oabVar3.d();
                            } else {
                                oabVar3.e();
                            }
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    public boolean a() {
        return false;
    }

    public final void b() {
        TLRPC.User user;
        int M;
        kw1 kw1Var = this.H;
        if (kw1Var != null) {
            TLRPC.User i = kw1Var.i();
            TLRPC.Chat chat = kw1Var.e;
            if (kw1Var.g4 == 3) {
                long e7 = kw1Var.e7();
                if (e7 >= 0) {
                    user = kw1Var.getMessagesController().X1(Long.valueOf(e7));
                    chat = null;
                } else {
                    chat = kw1Var.getMessagesController().M0(Long.valueOf(-e7));
                    user = null;
                }
            } else {
                user = i;
            }
            zc0 zc0Var = this.J;
            y92 y92Var = this.e;
            if (user == null) {
                if (!we2.p0(chat)) {
                    if (chat != null) {
                        zc0Var.p = 1.0f;
                        zc0Var.p(chat);
                        if (y92Var != null) {
                            y92Var.setAnimatedEmojiDrawable(null);
                            y92Var.g(chat, zc0Var);
                            if (chat.forum) {
                                M = bm.M(xi7.s1(njc.t0).O1().J(-chat.id) ? 11.0f : 16.0f);
                            } else {
                                M = bm.M(21.0f);
                            }
                            y92Var.setRoundRadius(M);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long c = kw1Var.c();
                int i2 = this.K;
                if (!we2.A(i2, chat, 24) || c == 0) {
                    y92Var.setAnimatedEmojiDrawable(null);
                    bs4.o(i2, chat, zc0Var, y92Var);
                } else if (c > 0) {
                    TLRPC.User X1 = kw1Var.getMessagesController().X1(Long.valueOf(c));
                    zc0Var.q(X1);
                    y92Var.setAnimatedEmojiDrawable(null);
                    y92Var.g(X1, zc0Var);
                } else {
                    TLRPC.Chat M0 = kw1Var.getMessagesController().M0(Long.valueOf(-c));
                    zc0Var.p(M0);
                    y92Var.setAnimatedEmojiDrawable(null);
                    y92Var.g(M0, zc0Var);
                }
                y92Var.setRoundRadius(bm.M(21.0f));
                return;
            }
            zc0Var.q(user);
            if (bkc.B(user)) {
                zc0Var.p = 0.8f;
                zc0Var.f(12);
                if (y92Var != null) {
                    y92Var.setAnimatedEmojiDrawable(null);
                    y92Var.n(null, null, zc0Var, user);
                    return;
                }
                return;
            }
            if (bkc.u(user)) {
                zc0Var.p = 0.8f;
                zc0Var.f(21);
                if (y92Var != null) {
                    y92Var.setAnimatedEmojiDrawable(null);
                    y92Var.n(null, null, zc0Var, user);
                    return;
                }
                return;
            }
            if (bkc.D(user) && kw1Var.g4 == 3) {
                zc0Var.p = 0.8f;
                zc0Var.f(22);
                if (y92Var != null) {
                    y92Var.setAnimatedEmojiDrawable(null);
                    y92Var.n(null, null, zc0Var, user);
                    return;
                }
                return;
            }
            if (!bkc.D(user)) {
                zc0Var.p = 1.0f;
                if (y92Var != null) {
                    y92Var.setAnimatedEmojiDrawable(null);
                    y92Var.a.V(user, zc0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            zc0Var.p = 0.8f;
            zc0Var.f(1);
            if (y92Var != null) {
                y92Var.setAnimatedEmojiDrawable(null);
                y92Var.n(null, null, zc0Var, user);
            }
        }
    }

    public final om c(long j) {
        if (j == 0) {
            return null;
        }
        om omVar = this.h0;
        omVar.j(j, false);
        omVar.k(Integer.valueOf(nwb.w0(nwb.oi, this.e0)));
        int M = bm.M(1.0f);
        omVar.J = 0;
        omVar.K = M;
        return omVar;
    }

    public boolean d() {
        return false;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != dv7.n4) {
            if (i == dv7.j3) {
                n(true);
            }
        } else {
            xt1 xt1Var = this.h;
            if (xt1Var != null) {
                xt1Var.invalidate();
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
                RectF rectF = bm.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-bm.M(3.0f), -bm.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z2) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - bm.O(0.33f), imageView.getScaleX() * bm.O(12.0f), nwb.Em);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * bm.O(7.66f), nwb.Em);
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
        kw1 kw1Var;
        TLRPC.Chat chat;
        ImageReceiver imageReceiver;
        String str;
        vs5 z4;
        long j;
        g12 g12Var;
        Drawable t;
        TLRPC.User X1;
        y92 y92Var = this.e;
        if (z) {
            if (!bm.R1()) {
                Point point = bm.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            kw1Var = this.H;
            TLRPC.User i = kw1Var.i();
            chat = kw1Var.e;
            boolean z5 = chat == null && chat.monoforum;
            if (chat != null && chat.monoforum) {
                chat = kw1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
                if (chat != null) {
                    return;
                }
                if (kw1Var.j7() != 0 && (X1 = kw1Var.getMessagesController().X1(Long.valueOf(kw1Var.j7()))) != null) {
                    chat = null;
                    i = X1;
                }
            }
            imageReceiver = y92Var.getImageReceiver();
            str = imageReceiver.R;
            z4 = vs5.z();
            if (str != null && !z4.F(str, false)) {
                t = imageReceiver.t();
                if ((t instanceof BitmapDrawable) && !(t instanceof fn)) {
                    z4.L((BitmapDrawable) t, str, false);
                }
            }
            if (!kw1Var.v4) {
                if (chat != null) {
                    kw1Var.presentFragment(ProfileActivity.a3(-chat.id), z2);
                    return;
                }
                return;
            }
            cra craVar = this.d0;
            if (i == null) {
                boolean z6 = z3;
                if (chat != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (kw1Var.g4 == 3) {
                        bundle.putLong("topic_id", kw1Var.e7());
                    } else if (kw1Var.x4) {
                        bundle.putLong("topic_id", kw1Var.m4.f1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, craVar);
                    if (!z5) {
                        profileActivity.B3(kw1Var.s8);
                    }
                    profileActivity.I3(z6 ? 2 : 1);
                    kw1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (i.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (bkc.D(i)) {
                    e eVar = craVar.x;
                    int[] iArr = craVar.c;
                    int i2 = 0;
                    while (true) {
                        if (i2 < iArr.length) {
                            if (iArr[i2] > 0) {
                                break;
                            } else {
                                i2++;
                            }
                        } else if (!craVar.f && (eVar == null || craVar.r != eVar.getUserConfig().e() || craVar.s != 0 || !eVar.getMessagesController().F1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", kw1Var.a());
                    if (kw1Var.g4 == 3) {
                        bundle2.putLong("topic_id", kw1Var.e7());
                    }
                    as6 as6Var = new as6(bundle2, craVar);
                    as6Var.c = kw1Var.s8;
                    kw1Var.presentFragment(as6Var, z2);
                    return;
                }
                if (kw1Var.g4 != 0 || z5 || bkc.w(i)) {
                    j = 0;
                } else {
                    j = 0;
                    zs0 f0 = zs0.f0(kw1Var.getCurrentAccount(), i.id);
                    if (f0 != null) {
                        kw1Var.presentFragment(f0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (kw1Var.g4 == 3) {
                    long e7 = kw1Var.e7();
                    bundle2.putBoolean("saved", true);
                    if (e7 >= j) {
                        bundle2.putLong("user_id", e7);
                    } else {
                        bundle2.putLong("chat_id", -e7);
                    }
                } else {
                    bundle2.putLong("user_id", i.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", kw1Var.a());
                    }
                }
                if (bkc.w(i)) {
                    bundle2.putLong("topic_id", kw1Var.c());
                }
                m7 m7Var = kw1Var.Z1;
                bundle2.putBoolean("reportSpam", (m7Var == null || (g12Var = kw1Var.b1) == null || !g12Var.e(m7Var) || kw1Var.c2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", nwb.w0(nwb.s8, this.e0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, craVar);
                if (!z5) {
                    profileActivity2.J3(kw1Var.t8, kw1Var.u8, kw1Var.v8);
                }
                profileActivity2.I3(z7 ? 2 : 1);
                kw1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        kw1Var = this.H;
        TLRPC.User i3 = kw1Var.i();
        chat = kw1Var.e;
        if (chat == null) {
        }
        if (chat != null) {
            chat = kw1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
            if (chat != null) {
            }
        }
        imageReceiver = y92Var.getImageReceiver();
        str = imageReceiver.R;
        z4 = vs5.z();
        if (str != null) {
            t = imageReceiver.t();
            if (t instanceof BitmapDrawable) {
                z4.L((BitmapDrawable) t, str, false);
            }
        }
        if (!kw1Var.v4) {
        }
    }

    public final void g(int i, boolean z) {
        f1c f1cVar = this.G;
        if (f1cVar != null) {
            boolean z2 = this.n0;
            if (i != 0 || this.U) {
                nn0 nn0Var = this.a;
                if (z2) {
                    nn0Var.a(false, z);
                } else {
                    nn0Var.a(true, z);
                    f1cVar.b(i);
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

    public cra getSharedMediaPreloader() {
        return this.d0;
    }

    public TextPaint getSubtitlePaint() {
        xt1 xt1Var = this.r;
        return xt1Var != null ? xt1Var.getTextPaint() : this.s.getPaint();
    }

    public View getSubtitleTextView() {
        xt1 xt1Var = this.r;
        if (xt1Var != null) {
            return xt1Var;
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

    public qua getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        xt1 xt1Var = this.h;
        float max = xt1Var != null ? Math.max(0.0f, xt1Var.getExactWidthIncludeDrawables()) : 0.0f;
        xt1 xt1Var2 = this.r;
        if (xt1Var2 != null) {
            max = Math.max(max, xt1Var2.getExactWidthIncludeDrawables());
        }
        y92 y92Var = this.e;
        return (int) (max + ((y92Var == null || y92Var.getVisibility() != 0) ? bm.M(34.0f) : bm.M(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        if (charSequence != null) {
            charSequence = dy3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (z || z2 || z3) {
            this.p0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof v1a) || ((v1a) this.h.getRightDrawable2()).f != i) {
                v1a v1aVar = new v1a(i);
                v1aVar.b(nwb.w0(i == 2 ? nwb.p7 : nwb.B8, this.e0));
                this.h.j(v1aVar);
                this.r0 = kh6.M0(i == 2 ? 2131744936 : 2131745526, null);
                this.o0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.t0 = mutate;
            int i2 = nwb.oi;
            iwb iwbVar = this.e0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            lxb.x(this, mutate, i2, iwbVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.u0 = mutate2;
            lxb.x(this, mutate2, nwb.pi, this.e0, mode);
            this.h.j(new zo2(this.t0, this.u0));
            this.o0 = true;
            this.r0 = kh6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof v1a) {
            this.h.j(null);
            this.o0 = false;
            this.r0 = null;
        }
        if (z5 || gi3.f(emojiStatus) != 0) {
            if ((this.h.getRightDrawable() instanceof pm) && (((pm) this.h.getRightDrawable()).a instanceof qm)) {
                ((qm) ((pm) this.h.getRightDrawable()).a).o(this.h);
            }
            if (gi3.f(emojiStatus) != 0) {
                this.g0.j(gi3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.s0 = mutate3;
                lxb.x(this, mutate3, nwb.oi, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(nwb.w0(nwb.oi, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = kh6.M0(2131754797, null);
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
        xt1 xt1Var = this.h;
        lxb.q(xt1Var);
        xt1 xt1Var2 = this.r;
        lxb.q(xt1Var2);
        xt1Var.setTextColor(i);
        xt1Var2.setTextColor(i2);
        xt1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        xt1 xt1Var = this.h;
        xt1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = kh6.M0(2131747567, null);
            } else {
                this.r0 = null;
            }
            xt1Var.j(drawable2);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        zc0 zc0Var = this.J;
        zc0Var.q(user);
        boolean B = bkc.B(user);
        y92 y92Var = this.e;
        if (B) {
            zc0Var.f(12);
            zc0Var.p = 0.8f;
            if (y92Var != null) {
                y92Var.n(null, null, zc0Var, user);
                return;
            }
            return;
        }
        if (bkc.u(user)) {
            zc0Var.f(21);
            zc0Var.p = 0.8f;
            if (y92Var != null) {
                y92Var.n(null, null, zc0Var, user);
                return;
            }
            return;
        }
        if (!bkc.D(user) || z) {
            zc0Var.p = 1.0f;
            if (y92Var != null) {
                y92Var.g(user, zc0Var);
                return;
            }
            return;
        }
        zc0Var.f(1);
        zc0Var.p = 0.8f;
        if (y92Var != null) {
            y92Var.n(null, null, zc0Var, user);
        }
    }

    public final void l() {
        int i = this.W;
        String M0 = i == 2 ? kh6.M0(2131742797, null) : i == 1 ? kh6.M0(2131751767, null) : i == 5 ? kh6.M0(2131743398, null) : i == 4 ? kh6.M0(2131751765, null) : null;
        iwb iwbVar = this.e0;
        io ioVar = this.s;
        xt1 xt1Var = this.r;
        if (M0 == null) {
            CharSequence charSequence = this.a0;
            if (charSequence != null) {
                if (xt1Var != null) {
                    xt1Var.k(charSequence);
                    this.a0 = null;
                    Integer num = this.c0;
                    if (num != null) {
                        xt1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.b0;
                        if (i2 >= 0) {
                            lxb.W(xt1Var, i2, iwbVar);
                            xt1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (ioVar != null) {
                    ioVar.c(charSequence, !kh6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        ioVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            lxb.U(ioVar, i3, iwbVar);
                            ioVar.setTag(Integer.valueOf(this.b0));
                        }
                    }
                }
            }
        } else if (xt1Var != null) {
            if (this.a0 == null) {
                this.a0 = xt1Var.getText();
            }
            xt1Var.k(M0);
            Integer num3 = this.c0;
            if (num3 != null) {
                xt1Var.setTextColor(num3.intValue());
            } else {
                int i4 = nwb.B8;
                lxb.W(xt1Var, i4, iwbVar);
                xt1Var.setTag(Integer.valueOf(i4));
            }
        } else if (ioVar != null) {
            if (this.a0 == null) {
                this.a0 = ioVar.getText();
            }
            ioVar.c(M0, !kh6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                ioVar.setTextColor(num4.intValue());
            } else {
                int i5 = nwb.B8;
                lxb.U(ioVar, i5, iwbVar);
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
        kw1 kw1Var = this.H;
        if (kw1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = kw1Var.s8;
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
                    TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == njc.h(i).e()) && X1.status.expires > 10000)) {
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
        iwb iwbVar = this.e0;
        boolean[] zArr = this.S;
        io ioVar = this.s;
        xt1 xt1Var = this.r;
        xt1 xt1Var2 = this.h;
        int i7 = this.K;
        kw1 kw1Var = this.H;
        if (kw1Var != null) {
            if (kw1Var.g4 == 6) {
                String str = kw1Var.e4.link;
                a61[] a61VarArr = a61.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User i8 = kw1Var.i();
            TLRPC.Chat chat = kw1Var.e;
            boolean z4 = bkc.D(i8) && kw1Var.g4 == 0 && kw1Var.getMessagesController().F1().c() >= 3 && (this.v0 || xi7.e1().getInt("savedmsgschatshint", 0) < 3);
            if (((bkc.D(i8) && !z4) || bkc.B(i8) || ((i8 != null && i8.id == 489000) || ((i = kw1Var.g4) != 0 && i != 8))) && kw1Var.g4 != 3) {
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
                    xi7.e1().edit().putInt("savedmsgschatshint", xi7.e1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = xi7.s1(i7).C1(kw1Var.a(), kw1Var.s4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (C1 != null && C1.length() != 0 && (!we2.T(chat) || chat.megagroup)) {
                if (kw1Var.j8() && xt1Var2.getTag() != null) {
                    xt1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.R;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.R = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(xt1Var2, (Property<xt1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 1.0f));
                        this.R.addListener(new ba2(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        xt1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer D1 = xi7.s1(i7).D1(kw1Var.a(), kw1Var.s4);
                charSequence = (D1 == null || D1.intValue() != 5) ? C1 : dy3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (kw1Var.j8() && !kw1Var.x4) {
                    if (xt1Var2.getTag() == null) {
                        xt1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.R;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.R = null;
                        }
                        if (!z) {
                            xt1Var2.setTranslationY(bm.M(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.R = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(xt1Var2, (Property<xt1, Float>) property2, bm.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.R.addListener(new ba2(this, (byte) 0));
                            this.R.setDuration(180L);
                            this.R.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i9 = kw1Var.g4;
                if (i9 != 8) {
                    if (i9 == 3) {
                        k1a F1 = kw1Var.getMessagesController().F1();
                        long e7 = kw1Var.e7();
                        ArrayList arrayList = F1.j;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            j1a j1aVar = (j1a) arrayList.get(i10);
                            if (j1aVar.a == e7) {
                                i5 = j1aVar.e;
                                break;
                            }
                            i10++;
                        }
                        charSequence = kh6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (kw1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f = xi7.s1(i7).j4.f(chat.id, kw1Var.c());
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
                                G = kh6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = kh6.a0(null, null, 2131743600, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = kw1Var.s8;
                            int i11 = this.V;
                            if (we2.T(chat)) {
                                if (chatFull == null || (i2 = chatFull.participants_count) == 0) {
                                    G = chat.megagroup ? chatFull == null ? kh6.M0(2131748514, null).toLowerCase() : chat.has_geo ? kh6.M0(2131748377, null).toLowerCase() : we2.t0(chat) ? kh6.M0(2131748373, null).toLowerCase() : kh6.M0(2131748376, null).toLowerCase() : we2.t0(chat) ? kh6.M0(2131752281, null).toLowerCase() : kh6.M0(2131752292, null).toLowerCase();
                                } else if (chat.megagroup) {
                                    G = i11 > 1 ? bh4.y(kh6.G(i2, "Members", new Object[0]), ", ", kh6.G(Math.min(i11, chatFull.participants_count), "OnlineCount", new Object[0])) : kh6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean D12 = bm.D1();
                                    int i12 = chatFull.participants_count;
                                    if (D12) {
                                        iArr[0] = i12;
                                        S = String.valueOf(i12);
                                    } else {
                                        S = kh6.S(iArr, i12);
                                    }
                                    G = chat.megagroup ? kh6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : kh6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (we2.k0(chat)) {
                                G = kh6.M0(2131742320, null);
                            } else if (we2.l0(chat)) {
                                G = kh6.M0(2131742326, null);
                            } else {
                                int i13 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i13 = chatParticipants.participants.size();
                                }
                                G = (i11 <= 1 || i13 == 0) ? kh6.G(i13, "Members", new Object[0]) : bh4.y(kh6.G(i13, "Members", new Object[0]), ", ", kh6.G(i11, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (i8 != null) {
                                TLRPC.User X1 = xi7.s1(i7).X1(Long.valueOf(i8.id));
                                if (X1 != null) {
                                    i8 = X1;
                                }
                                if (!bkc.B(i8)) {
                                    long j = i8.id;
                                    if (j != 489000) {
                                        if (j == njc.h(i7).e()) {
                                            charSequence = z5 ? bm.G2(kh6.M0(2131745556, null), false) : kh6.M0(2131752147, null);
                                        } else {
                                            long j2 = i8.id;
                                            if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                                z2 = false;
                                                charSequence = kh6.M0(2131745225, null);
                                            } else if (xi7.K2(i8)) {
                                                charSequence = kh6.M0(2131743911, null);
                                            } else if (i8.bot) {
                                                int i14 = i8.bot_active_users;
                                                charSequence = i14 != 0 ? kh6.H(',', "BotUsers", i14) : bkc.e(i8);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = kh6.d0(i7, i8, zArr, this.f0 ? this.T : null);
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
                } else if (kw1Var.i4) {
                    charSequence = kh6.M0(2131752177, null);
                    z3 = false;
                } else {
                    if (kw1Var.c() == 0) {
                        f7c f7cVar = kw1Var.getMessagesController().j4;
                        long j3 = -kw1Var.a();
                        int size = (!f7cVar.e(j3) || (l = f7cVar.l(j3)) == null) ? 0 : l.size();
                        G = size > 0 ? kh6.H(',', "Chats", size) : kh6.M0(2131752177, null);
                    } else {
                        TLRPC.TL_forumTopic f2 = xi7.s1(i7).j4.f(chat.id, kw1Var.c());
                        int i15 = f2 != null ? f2.totalMessagesCount : 0;
                        G = i15 > 0 ? kh6.G(i15, "messages", Integer.valueOf(i15)) : kh6.a0(null, null, 2131743600, bs4.j(i7, chat, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.b0 = z3 ? nwb.pa : nwb.B8;
            if (this.a0 != null) {
                this.a0 = charSequence;
            } else if (xt1Var != null) {
                xt1Var.k(charSequence);
                Integer num = this.c0;
                if (num == null) {
                    lxb.W(xt1Var, this.b0, iwbVar);
                    xt1Var.setTag(Integer.valueOf(this.b0));
                } else {
                    xt1Var.setTextColor(num.intValue());
                }
            } else {
                ioVar.c(charSequence, z, true);
                Integer num2 = this.c0;
                if (num2 == null) {
                    lxb.U(ioVar, this.b0, iwbVar);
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
        kw1 kw1Var = this.H;
        if (kw1Var != null) {
            int i = this.K;
            dv7.f(i).b(this, dv7.V1);
            dv7.e().b(this, dv7.n4);
            if (kw1Var.g4 == 3) {
                dv7.f(i).b(this, dv7.j3);
            }
            this.W = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        om omVar = this.g0;
        if (omVar != null) {
            omVar.a();
        }
        om omVar2 = this.h0;
        if (omVar2 != null) {
            omVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kw1 kw1Var = this.H;
        if (kw1Var != null) {
            int i = this.K;
            dv7.f(i).n(this, dv7.V1);
            dv7.e().n(this, dv7.n4);
            if (kw1Var.g4 == 3) {
                dv7.f(i).n(this, dv7.j3);
            }
        }
        om omVar = this.g0;
        if (omVar != null) {
            omVar.b();
        }
        om omVar2 = this.h0;
        if (omVar2 != null) {
            omVar2.b();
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
        xt1 xt1Var = this.r;
        if (xt1Var != null) {
            sb.append(xt1Var.getText());
        } else {
            io ioVar = this.s;
            if (ioVar != null) {
                sb.append(ioVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, kh6.M0(2131747452, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        y92 y92Var = this.e;
        int measuredHeight = (((currentActionBarHeight - y92Var.getMeasuredHeight()) - 2) / 2) + (this.L ? bm.m : 0);
        int M = bm.M(this.m0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.M + 1;
        int i6 = measuredHeight + 1;
        y92Var.layout(i5, i6, y92Var.getMeasuredWidth() + i5, y92Var.getMeasuredHeight() + i6);
        int i7 = this.M;
        int visibility = y92Var.getVisibility();
        boolean z2 = this.m0;
        int M2 = i7 + bm.M(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.N;
        qua quaVar = (qua) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        xt1 xt1Var = this.h;
        if (visibility2 != 8) {
            xt1Var.layout(M2, (bm.M(1.66f) + measuredHeight) - xt1Var.getPaddingTop(), xt1Var.getMeasuredWidth() + M2, xt1Var.getPaddingBottom() + ((bm.M(1.66f) + (xt1Var.getTextHeight() + measuredHeight)) - xt1Var.getPaddingTop()));
            if (quaVar != null) {
                quaVar.layout(M2, bm.M(1.66f) + measuredHeight, quaVar.getMeasuredWidth() + M2, bm.M(1.66f) + quaVar.getTextHeight() + measuredHeight);
            }
        } else {
            xt1Var.layout(M2, (bm.M(11.0f) + measuredHeight) - xt1Var.getPaddingTop(), xt1Var.getMeasuredWidth() + M2, xt1Var.getPaddingBottom() + ((bm.M(11.0f) + (xt1Var.getTextHeight() + measuredHeight)) - xt1Var.getPaddingTop()));
            if (quaVar != null) {
                quaVar.layout(M2, bm.M(10.0f) + measuredHeight, quaVar.getMeasuredWidth() + M2, bm.M(10.0f) + quaVar.getTextHeight() + measuredHeight);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(bm.M(29.0f) + this.M, bm.M(27.33f) + measuredHeight, imageView.getMeasuredWidth() + bm.M(29.0f) + this.M, imageView.getMeasuredHeight() + bm.M(27.33f) + measuredHeight);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(bm.M(19.333f) + this.M, measuredHeight - bm.M(8.0f), imageView2.getMeasuredWidth() + bm.M(19.333f) + this.M, imageView2.getMeasuredHeight() + (measuredHeight - bm.M(8.0f)));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.layout(bm.M(28.0f) + this.M, bm.M(24.0f) + measuredHeight, imageView3.getMeasuredWidth() + bm.M(28.0f) + this.M, imageView3.getMeasuredHeight() + bm.M(24.0f) + measuredHeight);
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.layout(bm.M(28.0f) + this.M, bm.M(24.0f) + measuredHeight, imageView4.getMeasuredWidth() + bm.M(28.0f) + this.M, imageView4.getMeasuredHeight() + bm.M(24.0f) + measuredHeight);
        }
        xt1 xt1Var2 = this.r;
        if (xt1Var2 != null) {
            xt1Var2.layout(M2, M, xt1Var2.getMeasuredWidth() + M2, xt1Var2.getTextHeight() + M);
        } else {
            io ioVar = this.s;
            if (ioVar != null) {
                ioVar.layout(M2, M, ioVar.getMeasuredWidth() + M2, ioVar.getTextHeight() + M);
            }
        }
        qua quaVar2 = (qua) this.w.get();
        if (quaVar2 != null) {
            quaVar2.layout(M2, M, quaVar2.getMeasuredWidth() + M2, quaVar2.getTextHeight() + M);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        y92 y92Var = this.e;
        int M = size - bm.M((y92Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        y92Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_31);
        xt1 xt1Var = this.h;
        xt1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        io ioVar = this.s;
        xt1 xt1Var2 = this.r;
        if (xt1Var2 != null) {
            xt1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_31));
        } else if (ioVar != null) {
            ioVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_31));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(bm.M(14.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(14.0f), TLObject.FLAG_30));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(bm.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(34.0f), TLObject.FLAG_30));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i3 = this.P;
        AtomicReference atomicReference = this.n;
        if (i3 != -1 && i3 != size && i3 > size) {
            this.Q = i3;
            View view = (qua) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            qua quaVar = new qua(getContext());
            atomicReference.set(quaVar);
            int i4 = nwb.A8;
            iwb iwbVar = this.e0;
            lxb.W(quaVar, i4, iwbVar);
            quaVar.setTextSizePx(bm.M(this.m0 ? 17.5f : 18.0f));
            quaVar.setGravity(3);
            quaVar.setTypeface(bm.o());
            quaVar.setLeftDrawableTopPadding(-bm.M(1.3f));
            quaVar.i(xt1Var.getRightDrawable());
            quaVar.j(xt1Var.getRightDrawable2());
            quaVar.setRightDrawableOutside(xt1Var.getRightDrawableOutside());
            quaVar.setLeftDrawable(xt1Var.getLeftDrawable());
            quaVar.l(xt1Var.getText(), false);
            ViewPropertyAnimator duration = quaVar.animate().alpha(0.0f).setDuration(350L);
            t63 t63Var = t63.h;
            duration.setInterpolator(t63Var).withEndAction(new u92(this, (byte) 0)).start();
            addView(quaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (qua) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            qua quaVar2 = new qua(getContext());
            atomicReference2.set(quaVar2);
            int i5 = nwb.B8;
            lxb.W(quaVar2, i5, iwbVar);
            quaVar2.setTag(Integer.valueOf(i5));
            quaVar2.setTextSizePx(bm.M(this.m0 ? 13.5f : 14.0f));
            quaVar2.setGravity(3);
            if (xt1Var2 != null) {
                quaVar2.l(xt1Var2.getText(), false);
            } else if (ioVar != null) {
                quaVar2.l(ioVar.getText(), false);
            }
            quaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(t63Var).withEndAction(new u92(this, (byte) 1)).start();
            addView(quaVar2);
            setClipChildren(false);
        }
        qua quaVar3 = (qua) atomicReference.get();
        if (quaVar3 != null) {
            quaVar3.measure(js8.f((y92Var.getVisibility() == 0 ? 54 : 0) + 16, this.Q, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_31));
        }
        this.P = size;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        e61 e61Var = this.i0;
        u92 u92Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            e61Var.c(true);
            bm.r(u92Var);
            bm.g3(u92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            e61Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            bm.r(u92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        zc0 zc0Var = this.J;
        zc0Var.p(chat);
        y92 y92Var = this.e;
        if (y92Var != null) {
            y92Var.g(chat, zc0Var);
            y92Var.setRoundRadius(bm.M(we2.c0(chat) ? (chat == null || !xi7.s1(njc.t0).O1().J(-chat.id)) ? 16.0f : 11.0f : 21.0f));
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
            xt1 xt1Var = this.r;
            if (xt1Var != null) {
                xt1Var.k(charSequence);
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

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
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

    @Override // fwb
    public final void updateColors() {
        oab oabVar = this.O;
        iwb iwbVar = this.e0;
        if (oabVar != null) {
            oabVar.b(nwb.w0(nwb.pa, iwbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int w0 = nwb.w0(nwb.oi, iwbVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || w0 != this.y0) {
                this.y0 = w0;
                porterDuffColorFilter = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        om omVar = this.h0;
        if (omVar != null) {
            omVar.k(Integer.valueOf(nwb.w0(nwb.oi, iwbVar)));
        }
        om omVar2 = this.g0;
        if (omVar2 != null) {
            omVar2.k(Integer.valueOf(nwb.w0(nwb.oi, iwbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int w02 = nwb.w0(nwb.oi, iwbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || w02 != this.y0) {
                this.y0 = w02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int w03 = nwb.w0(nwb.pi, iwbVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || w03 != this.z0) {
                this.z0 = w03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(w03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        xt1 xt1Var = this.h;
        if (xt1Var != null) {
            try {
                if (xt1Var.getRightDrawable2() instanceof v1a) {
                    v1a v1aVar = (v1a) xt1Var.getRightDrawable2();
                    v1aVar.b(nwb.w0(v1aVar.f == 2 ? nwb.p7 : nwb.B8, iwbVar));
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        invalidate();
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void f() {
    }

    @Override // ab4
    public final void D(float f, int i) {
    }
}
