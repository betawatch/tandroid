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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class aa2 extends FrameLayout implements qb4, qv7, zxb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final d3c G;
    public final gw1 H;
    public final ccb[] I;
    public final ad0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public ccb O;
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
    public final lsa d0;
    public final w92 e;
    public final cyb e0;
    public final boolean f;
    public boolean f0;
    public final om g0;
    public final ut1 h;
    public final om h0;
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
    public aa2(Context context, e eVar, boolean z, cyb cybVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        TLRPC.Chat chat;
        int i3;
        ccb[] ccbVarArr;
        int i4;
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        ccb[] ccbVarArr2 = new ccb[6];
        this.I = ccbVarArr2;
        this.J = new ad0((cyb) null);
        this.K = ilc.t0;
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
        this.j0 = new s92(this, (byte) 2);
        this.o0 = false;
        this.p0 = false;
        this.q0 = null;
        this.r0 = null;
        this.e0 = cybVar;
        boolean z3 = eVar instanceof gw1;
        if (z3) {
            this.H = (gw1) eVar;
        }
        gw1 gw1Var = this.H;
        boolean z4 = gw1Var != null && ((i4 = gw1Var.g4) == 0 || i4 == 8) && !wlc.B(gw1Var.h()) && (this.H.h() == null || this.H.h().id != 489000);
        w92 w92Var = new w92(this, context, eVar, z4, cybVar);
        this.e = w92Var;
        if (z3 || (eVar instanceof dac)) {
            gw1 gw1Var2 = this.H;
            if (gw1Var2 == null || ((i = gw1Var2.g4) != 5 && i != 9 && i != 6 && i != 8 && !wlc.w(gw1Var2.f))) {
                this.d0 = new lsa(eVar);
            }
            gw1 gw1Var3 = this.H;
            if (gw1Var3 != null) {
                if (gw1Var3.g8()) {
                    gw1 gw1Var4 = this.H;
                    if (gw1Var4.m4 != null) {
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
        w92Var.setContentDescription(ki6.M0(2131754793, null));
        w92Var.setRoundRadius(bm.M(21.0f));
        addView(w92Var);
        if (z4) {
            gw1 gw1Var5 = this.H;
            TLRPC.Chat chat2 = gw1Var5 != null ? gw1Var5.e : null;
            if (chat2 != null && chat2.linked_community_id != 0) {
                v9f.b(w92Var, 0.05f, 1.2f);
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
        izb.W(ut1Var, gyb.u8, cybVar);
        ut1Var.setTextSize(18);
        ut1Var.setGravity(3);
        ut1Var.setTypeface(bm.o());
        ut1Var.setLeftDrawableTopPadding(-bm.M(1.3f));
        ut1Var.setCanHideRightDrawable(false);
        ut1Var.setRightDrawableOutside(true);
        ut1Var.setPadding(0, bm.M(6.0f), 0, bm.M(12.0f));
        addView(ut1Var);
        if (o()) {
            jo joVar = new jo(context, true, true, true);
            this.s = joVar;
            joVar.b(0.3f, 320L, f73Var);
            joVar.setEllipsizeByGradient(true);
            int i6 = gyb.v8;
            izb.U(joVar, i6, cybVar);
            joVar.setTag(Integer.valueOf(i6));
            joVar.setTextSize(bm.M(14.0f));
            joVar.setGravity(3);
            joVar.setPadding(0, 0, bm.M(10.0f), 0);
            joVar.setTranslationY(-bm.M(1.0f));
            addView(joVar);
        } else {
            ut1 ut1Var2 = new ut1(context, atomicReference2);
            this.r = ut1Var2;
            ut1Var2.setEllipsizeByGradient(true);
            int i7 = gyb.v8;
            izb.W(ut1Var2, i7, cybVar);
            ut1Var2.setTag(Integer.valueOf(i7));
            ut1Var2.setTextSize(14);
            ut1Var2.setGravity(3);
            ut1Var2.setPadding(0, 0, bm.M(10.0f), 0);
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
            d3c d3cVar = new d3c(context, cybVar);
            this.G = d3cVar;
            imageView2.setImageDrawable(d3cVar);
            d3cVar.k = true;
            d3cVar.b.setColor(0);
            addView(imageView2);
            this.U = z;
            imageView2.setOnClickListener(new fd1((Object) this, (Object) cybVar, (byte) 13));
            if (z) {
                imageView2.setContentDescription(ki6.M0(2131745143, null));
            } else {
                imageView2.setContentDescription(ki6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.E = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            izb.s(imageView3, gyb.m8, cybVar, PorterDuff.Mode.SRC_IN);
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
        gw1 gw1Var6 = this.H;
        if (gw1Var6 != null && ((i2 = gw1Var6.g4) == 0 || i2 == 8 || i2 == 3)) {
            if (gw1Var6.g8()) {
                gw1 gw1Var7 = this.H;
                if (!gw1Var7.x4) {
                }
            }
            if (!wlc.B(this.H.h()) && (this.H.h() == null || this.H.h().id != 489000)) {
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
                ccbVarArr2[0] = new iic(r7);
                ccbVarArr2[r7] = new rj2(r7);
                ccbVarArr2[2] = new hha(r7);
                ccbVarArr2[3] = new mp8(cybVar, false);
                ccbVarArr2[4] = new ew9(r7);
                ccbVarArr2[5] = new rj2();
                i3 = 0;
                while (true) {
                    ccbVarArr = this.I;
                    if (i3 < ccbVarArr.length) {
                        break;
                    }
                    ccbVarArr[i3].c(chat != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            chat = this.H.e;
            ccbVarArr2[0] = new iic(r7);
            ccbVarArr2[r7] = new rj2(r7);
            ccbVarArr2[2] = new hha(r7);
            ccbVarArr2[3] = new mp8(cybVar, false);
            ccbVarArr2[4] = new ew9(r7);
            ccbVarArr2[5] = new rj2();
            i3 = 0;
            while (true) {
                ccbVarArr = this.I;
                if (i3 < ccbVarArr.length) {
                }
                ccbVarArr[i3].c(chat != null ? r7 : false);
                i3++;
            }
        }
        this.g0 = new om(bm.M(24.0f), this.h);
        this.h0 = new om(bm.M(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        gw1 gw1Var = this.H;
        ut1 ut1Var = this.r;
        if (ut1Var != null) {
            int i = 0;
            ccb[] ccbVarArr = this.I;
            if (!z) {
                this.O = null;
                ut1Var.setLeftDrawable((Drawable) null);
                ut1Var.g(null, null);
                while (i < ccbVarArr.length) {
                    ccb ccbVar = ccbVarArr[i];
                    if (ccbVar != null) {
                        ccbVar.e();
                    }
                    i++;
                }
                return;
            }
            try {
                int intValue = oj7.s1(this.K).D1(gw1Var.a(), gw1Var.s4).intValue();
                ccb ccbVar2 = ccbVarArr[intValue];
                if (ccbVar2 != null) {
                    cyb cybVar = this.e0;
                    if (intValue == 5) {
                        ut1Var.g(ccbVar2, "**oo**");
                        ccbVarArr[intValue].b(gyb.u0(gyb.ja, cybVar));
                        ut1Var.setLeftDrawable((Drawable) null);
                    } else {
                        ut1Var.g(null, null);
                        ccbVarArr[intValue].b(gyb.u0(gyb.ja, cybVar));
                        ut1Var.setLeftDrawable(ccbVarArr[intValue]);
                    }
                    this.O = ccbVarArr[intValue];
                    while (i < ccbVarArr.length) {
                        ccb ccbVar3 = ccbVarArr[i];
                        if (ccbVar3 != null) {
                            if (i == intValue) {
                                ccbVar3.d();
                            } else {
                                ccbVar3.e();
                            }
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    public boolean a() {
        return false;
    }

    public final void b() {
        TLRPC.User user;
        int M;
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            TLRPC.User h = gw1Var.h();
            TLRPC.Chat chat = gw1Var.e;
            if (gw1Var.g4 == 3) {
                long d7 = gw1Var.d7();
                if (d7 >= 0) {
                    user = gw1Var.getMessagesController().X1(Long.valueOf(d7));
                    chat = null;
                } else {
                    chat = gw1Var.getMessagesController().M0(Long.valueOf(-d7));
                    user = null;
                }
            } else {
                user = h;
            }
            ad0 ad0Var = this.J;
            w92 w92Var = this.e;
            if (user == null) {
                if (!bf2.p0(chat)) {
                    if (chat != null) {
                        ad0Var.p = 1.0f;
                        ad0Var.p(chat);
                        if (w92Var != null) {
                            w92Var.setAnimatedEmojiDrawable(null);
                            w92Var.g(chat, ad0Var);
                            if (chat.forum) {
                                M = bm.M(oj7.s1(ilc.t0).O1().J(-chat.id) ? 11.0f : 16.0f);
                            } else {
                                M = bm.M(21.0f);
                            }
                            w92Var.setRoundRadius(M);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long c = gw1Var.c();
                int i = this.K;
                if (!bf2.A(i, chat, 24) || c == 0) {
                    w92Var.setAnimatedEmojiDrawable(null);
                    ps4.n(i, chat, ad0Var, w92Var);
                } else if (c > 0) {
                    TLRPC.User X1 = gw1Var.getMessagesController().X1(Long.valueOf(c));
                    ad0Var.q(X1);
                    w92Var.setAnimatedEmojiDrawable(null);
                    w92Var.g(X1, ad0Var);
                } else {
                    TLRPC.Chat M0 = gw1Var.getMessagesController().M0(Long.valueOf(-c));
                    ad0Var.p(M0);
                    w92Var.setAnimatedEmojiDrawable(null);
                    w92Var.g(M0, ad0Var);
                }
                w92Var.setRoundRadius(bm.M(21.0f));
                return;
            }
            ad0Var.q(user);
            if (wlc.B(user)) {
                ad0Var.p = 0.8f;
                ad0Var.f(12);
                if (w92Var != null) {
                    w92Var.setAnimatedEmojiDrawable(null);
                    w92Var.n(null, null, ad0Var, user);
                    return;
                }
                return;
            }
            if (wlc.u(user)) {
                ad0Var.p = 0.8f;
                ad0Var.f(21);
                if (w92Var != null) {
                    w92Var.setAnimatedEmojiDrawable(null);
                    w92Var.n(null, null, ad0Var, user);
                    return;
                }
                return;
            }
            if (wlc.D(user) && gw1Var.g4 == 3) {
                ad0Var.p = 0.8f;
                ad0Var.f(22);
                if (w92Var != null) {
                    w92Var.setAnimatedEmojiDrawable(null);
                    w92Var.n(null, null, ad0Var, user);
                    return;
                }
                return;
            }
            if (!wlc.D(user)) {
                ad0Var.p = 1.0f;
                if (w92Var != null) {
                    w92Var.setAnimatedEmojiDrawable(null);
                    w92Var.a.V(user, ad0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            ad0Var.p = 0.8f;
            ad0Var.f(1);
            if (w92Var != null) {
                w92Var.setAnimatedEmojiDrawable(null);
                w92Var.n(null, null, ad0Var, user);
            }
        }
    }

    public final om c(long j) {
        if (j == 0) {
            return null;
        }
        om omVar = this.h0;
        omVar.j(j, false);
        omVar.k(Integer.valueOf(gyb.u0(gyb.ii, this.e0)));
        int M = bm.M(1.0f);
        omVar.J = 0;
        omVar.K = M;
        return omVar;
    }

    public boolean d() {
        return false;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != uv7.n4) {
            if (i == uv7.j3) {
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
                RectF rectF = bm.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-bm.M(3.0f), -bm.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z2) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - bm.O(0.33f), imageView.getScaleX() * bm.O(12.0f), gyb.ym);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * bm.O(7.66f), gyb.ym);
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
        gw1 gw1Var;
        TLRPC.Chat chat;
        ImageReceiver imageReceiver;
        String str;
        ut5 z4;
        long j;
        d12 d12Var;
        Drawable t;
        TLRPC.User X1;
        w92 w92Var = this.e;
        if (z) {
            if (!bm.R1()) {
                Point point = bm.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            gw1Var = this.H;
            TLRPC.User h = gw1Var.h();
            chat = gw1Var.e;
            boolean z5 = chat == null && chat.monoforum;
            if (chat != null && chat.monoforum) {
                chat = gw1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
                if (chat != null) {
                    return;
                }
                if (gw1Var.i7() != 0 && (X1 = gw1Var.getMessagesController().X1(Long.valueOf(gw1Var.i7()))) != null) {
                    chat = null;
                    h = X1;
                }
            }
            imageReceiver = w92Var.getImageReceiver();
            str = imageReceiver.R;
            z4 = ut5.z();
            if (str != null && !z4.F(str, false)) {
                t = imageReceiver.t();
                if ((t instanceof BitmapDrawable) && !(t instanceof fn)) {
                    z4.L((BitmapDrawable) t, str, false);
                }
            }
            if (!gw1Var.v4) {
                if (chat != null) {
                    gw1Var.presentFragment(ProfileActivity.b3(-chat.id), z2);
                    return;
                }
                return;
            }
            lsa lsaVar = this.d0;
            if (h == null) {
                boolean z6 = z3;
                if (chat != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (gw1Var.g4 == 3) {
                        bundle.putLong("topic_id", gw1Var.d7());
                    } else if (gw1Var.x4) {
                        bundle.putLong("topic_id", gw1Var.m4.f1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, lsaVar);
                    if (!z5) {
                        profileActivity.C3(gw1Var.s8);
                    }
                    profileActivity.J3(z6 ? 2 : 1);
                    gw1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (h.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (wlc.D(h)) {
                    e eVar = lsaVar.x;
                    int[] iArr = lsaVar.c;
                    int i = 0;
                    while (true) {
                        if (i < iArr.length) {
                            if (iArr[i] > 0) {
                                break;
                            } else {
                                i++;
                            }
                        } else if (!lsaVar.f && (eVar == null || lsaVar.r != eVar.getUserConfig().e() || lsaVar.s != 0 || !eVar.getMessagesController().F1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", gw1Var.a());
                    if (gw1Var.g4 == 3) {
                        bundle2.putLong("topic_id", gw1Var.d7());
                    }
                    zs6 zs6Var = new zs6(bundle2, lsaVar);
                    zs6Var.c = gw1Var.s8;
                    gw1Var.presentFragment(zs6Var, z2);
                    return;
                }
                if (gw1Var.g4 != 0 || z5 || wlc.w(h)) {
                    j = 0;
                } else {
                    j = 0;
                    zs0 g0 = zs0.g0(gw1Var.getCurrentAccount(), h.id);
                    if (g0 != null) {
                        gw1Var.presentFragment(g0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (gw1Var.g4 == 3) {
                    long d7 = gw1Var.d7();
                    bundle2.putBoolean("saved", true);
                    if (d7 >= j) {
                        bundle2.putLong("user_id", d7);
                    } else {
                        bundle2.putLong("chat_id", -d7);
                    }
                } else {
                    bundle2.putLong("user_id", h.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", gw1Var.a());
                    }
                }
                if (wlc.w(h)) {
                    bundle2.putLong("topic_id", gw1Var.c());
                }
                m7 m7Var = gw1Var.Z1;
                bundle2.putBoolean("reportSpam", (m7Var == null || (d12Var = gw1Var.b1) == null || !d12Var.e(m7Var) || gw1Var.c2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", gyb.u0(gyb.m8, this.e0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, lsaVar);
                if (!z5) {
                    profileActivity2.K3(gw1Var.t8, gw1Var.u8, gw1Var.v8);
                }
                profileActivity2.J3(z7 ? 2 : 1);
                gw1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        gw1Var = this.H;
        TLRPC.User h2 = gw1Var.h();
        chat = gw1Var.e;
        if (chat == null) {
        }
        if (chat != null) {
            chat = gw1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
            if (chat != null) {
            }
        }
        imageReceiver = w92Var.getImageReceiver();
        str = imageReceiver.R;
        z4 = ut5.z();
        if (str != null) {
            t = imageReceiver.t();
            if (t instanceof BitmapDrawable) {
                z4.L((BitmapDrawable) t, str, false);
            }
        }
        if (!gw1Var.v4) {
        }
    }

    public final void g(int i, boolean z) {
        d3c d3cVar = this.G;
        if (d3cVar != null) {
            boolean z2 = this.n0;
            if (i != 0 || this.U) {
                on0 on0Var = this.a;
                if (z2) {
                    on0Var.a(false, z);
                } else {
                    on0Var.a(true, z);
                    d3cVar.b(i);
                }
            }
        }
    }

    public mf0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.b0;
    }

    public int getLeftPadding() {
        return this.M;
    }

    public lsa getSharedMediaPreloader() {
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
        jo joVar = this.s;
        if (joVar != null) {
            return joVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public yva getTitleTextView() {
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
        return (int) (max + ((w92Var == null || w92Var.getVisibility() != 0) ? bm.M(34.0f) : bm.M(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        if (charSequence != null) {
            charSequence = ry3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (z || z2 || z3) {
            this.p0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof y2a) || ((y2a) this.h.getRightDrawable2()).f != i) {
                y2a y2aVar = new y2a(i);
                y2aVar.b(gyb.u0(i == 2 ? gyb.j7 : gyb.v8, this.e0));
                this.h.j(y2aVar);
                this.r0 = ki6.M0(i == 2 ? 2131744906 : 2131745502, null);
                this.o0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.t0 = mutate;
            int i2 = gyb.ii;
            cyb cybVar = this.e0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            izb.x(this, mutate, i2, cybVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.u0 = mutate2;
            izb.x(this, mutate2, gyb.ji, this.e0, mode);
            this.h.j(new lp2(this.t0, this.u0));
            this.o0 = true;
            this.r0 = ki6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof y2a) {
            this.h.j(null);
            this.o0 = false;
            this.r0 = null;
        }
        if (z5 || si3.f(emojiStatus) != 0) {
            if ((this.h.getRightDrawable() instanceof pm) && (((pm) this.h.getRightDrawable()).a instanceof qm)) {
                ((qm) ((pm) this.h.getRightDrawable()).a).o(this.h);
            }
            if (si3.f(emojiStatus) != 0) {
                this.g0.j(si3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.s0 = mutate3;
                izb.x(this, mutate3, gyb.ii, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(gyb.u0(gyb.ii, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = ki6.M0(2131754797, null);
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
        izb.q(ut1Var);
        ut1 ut1Var2 = this.r;
        izb.q(ut1Var2);
        ut1Var.setTextColor(i);
        ut1Var2.setTextColor(i2);
        ut1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        ut1 ut1Var = this.h;
        ut1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = ki6.M0(2131747543, null);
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
        ad0 ad0Var = this.J;
        ad0Var.q(user);
        boolean B = wlc.B(user);
        w92 w92Var = this.e;
        if (B) {
            ad0Var.f(12);
            ad0Var.p = 0.8f;
            if (w92Var != null) {
                w92Var.n(null, null, ad0Var, user);
                return;
            }
            return;
        }
        if (wlc.u(user)) {
            ad0Var.f(21);
            ad0Var.p = 0.8f;
            if (w92Var != null) {
                w92Var.n(null, null, ad0Var, user);
                return;
            }
            return;
        }
        if (!wlc.D(user) || z) {
            ad0Var.p = 1.0f;
            if (w92Var != null) {
                w92Var.g(user, ad0Var);
                return;
            }
            return;
        }
        ad0Var.f(1);
        ad0Var.p = 0.8f;
        if (w92Var != null) {
            w92Var.n(null, null, ad0Var, user);
        }
    }

    public final void l() {
        int i = this.W;
        String M0 = i == 2 ? ki6.M0(2131742766, null) : i == 1 ? ki6.M0(2131751768, null) : i == 5 ? ki6.M0(2131743368, null) : i == 4 ? ki6.M0(2131751766, null) : null;
        cyb cybVar = this.e0;
        jo joVar = this.s;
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
                            izb.W(ut1Var, i2, cybVar);
                            ut1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (joVar != null) {
                    joVar.c(charSequence, !ki6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        joVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            izb.U(joVar, i3, cybVar);
                            joVar.setTag(Integer.valueOf(this.b0));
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
                int i4 = gyb.v8;
                izb.W(ut1Var, i4, cybVar);
                ut1Var.setTag(Integer.valueOf(i4));
            }
        } else if (joVar != null) {
            if (this.a0 == null) {
                this.a0 = joVar.getText();
            }
            joVar.c(M0, !ki6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                joVar.setTextColor(num4.intValue());
            } else {
                int i5 = gyb.v8;
                izb.U(joVar, i5, cybVar);
                joVar.setTag(Integer.valueOf(i5));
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
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = gw1Var.s8;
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
                    TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == ilc.h(i).e()) && X1.status.expires > 10000)) {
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
        cyb cybVar = this.e0;
        boolean[] zArr = this.S;
        jo joVar = this.s;
        ut1 ut1Var = this.r;
        ut1 ut1Var2 = this.h;
        int i7 = this.K;
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            if (gw1Var.g4 == 6) {
                String str = gw1Var.e4.link;
                a61[] a61VarArr = a61.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User h = gw1Var.h();
            TLRPC.Chat chat = gw1Var.e;
            boolean z4 = wlc.D(h) && gw1Var.g4 == 0 && gw1Var.getMessagesController().F1().c() >= 3 && (this.v0 || oj7.e1().getInt("savedmsgschatshint", 0) < 3);
            if (((wlc.D(h) && !z4) || wlc.B(h) || ((h != null && h.id == 489000) || ((i = gw1Var.g4) != 0 && i != 8))) && gw1Var.g4 != 3) {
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
                    oj7.e1().edit().putInt("savedmsgschatshint", oj7.e1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = oj7.s1(i7).C1(gw1Var.a(), gw1Var.s4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (C1 != null && C1.length() != 0 && (!bf2.T(chat) || chat.megagroup)) {
                if (gw1Var.g8() && ut1Var2.getTag() != null) {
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
                Integer D1 = oj7.s1(i7).D1(gw1Var.a(), gw1Var.s4);
                charSequence = (D1 == null || D1.intValue() != 5) ? C1 : ry3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (gw1Var.g8() && !gw1Var.x4) {
                    if (ut1Var2.getTag() == null) {
                        ut1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.R;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.R = null;
                        }
                        if (!z) {
                            ut1Var2.setTranslationY(bm.M(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.R = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(ut1Var2, (Property<ut1, Float>) property2, bm.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.R.addListener(new z92(this, (byte) 0));
                            this.R.setDuration(180L);
                            this.R.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i8 = gw1Var.g4;
                if (i8 != 8) {
                    if (i8 == 3) {
                        n2a F1 = gw1Var.getMessagesController().F1();
                        long d7 = gw1Var.d7();
                        ArrayList arrayList = F1.j;
                        int i9 = 0;
                        while (true) {
                            if (i9 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            m2a m2aVar = (m2a) arrayList.get(i9);
                            if (m2aVar.a == d7) {
                                i5 = m2aVar.e;
                                break;
                            }
                            i9++;
                        }
                        charSequence = ki6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (gw1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f = oj7.s1(i7).j4.f(chat.id, gw1Var.c());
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
                                G = ki6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = ki6.a0(null, null, 2131743570, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = gw1Var.s8;
                            int i10 = this.V;
                            if (bf2.T(chat)) {
                                if (chatFull == null || (i2 = chatFull.participants_count) == 0) {
                                    G = chat.megagroup ? chatFull == null ? ki6.M0(2131748497, null).toLowerCase() : chat.has_geo ? ki6.M0(2131748360, null).toLowerCase() : bf2.t0(chat) ? ki6.M0(2131748356, null).toLowerCase() : ki6.M0(2131748359, null).toLowerCase() : bf2.t0(chat) ? ki6.M0(2131752282, null).toLowerCase() : ki6.M0(2131752293, null).toLowerCase();
                                } else if (chat.megagroup) {
                                    G = i10 > 1 ? jo4.x(ki6.G(i2, "Members", new Object[0]), ", ", ki6.G(Math.min(i10, chatFull.participants_count), "OnlineCount", new Object[0])) : ki6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean D12 = bm.D1();
                                    int i11 = chatFull.participants_count;
                                    if (D12) {
                                        iArr[0] = i11;
                                        S = String.valueOf(i11);
                                    } else {
                                        S = ki6.S(iArr, i11);
                                    }
                                    G = chat.megagroup ? ki6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : ki6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (bf2.k0(chat)) {
                                G = ki6.M0(2131742286, null);
                            } else if (bf2.l0(chat)) {
                                G = ki6.M0(2131742292, null);
                            } else {
                                int i12 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i12 = chatParticipants.participants.size();
                                }
                                G = (i10 <= 1 || i12 == 0) ? ki6.G(i12, "Members", new Object[0]) : jo4.x(ki6.G(i12, "Members", new Object[0]), ", ", ki6.G(i10, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (h != null) {
                                TLRPC.User X1 = oj7.s1(i7).X1(Long.valueOf(h.id));
                                if (X1 != null) {
                                    h = X1;
                                }
                                if (!wlc.B(h)) {
                                    long j = h.id;
                                    if (j != 489000) {
                                        if (j == ilc.h(i7).e()) {
                                            charSequence = z5 ? bm.G2(ki6.M0(2131745532, null), false) : ki6.M0(2131752148, null);
                                        } else {
                                            long j2 = h.id;
                                            if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                                z2 = false;
                                                charSequence = ki6.M0(2131745195, null);
                                            } else if (oj7.K2(h)) {
                                                charSequence = ki6.M0(2131743881, null);
                                            } else if (h.bot) {
                                                int i13 = h.bot_active_users;
                                                charSequence = i13 != 0 ? ki6.H(',', "BotUsers", i13) : wlc.e(h);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = ki6.d0(i7, h, zArr, this.f0 ? this.T : null);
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
                } else if (gw1Var.i4) {
                    charSequence = ki6.M0(2131752178, null);
                    z3 = false;
                } else {
                    if (gw1Var.c() == 0) {
                        d9c d9cVar = gw1Var.getMessagesController().j4;
                        long j3 = -gw1Var.a();
                        int size = (!d9cVar.e(j3) || (l = d9cVar.l(j3)) == null) ? 0 : l.size();
                        G = size > 0 ? ki6.H(',', "Chats", size) : ki6.M0(2131752178, null);
                    } else {
                        TLRPC.TL_forumTopic f2 = oj7.s1(i7).j4.f(chat.id, gw1Var.c());
                        int i14 = f2 != null ? f2.totalMessagesCount : 0;
                        G = i14 > 0 ? ki6.G(i14, "messages", Integer.valueOf(i14)) : ki6.a0(null, null, 2131743570, ps4.i(i7, chat, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.b0 = z3 ? gyb.ja : gyb.v8;
            if (this.a0 != null) {
                this.a0 = charSequence;
            } else if (ut1Var != null) {
                ut1Var.k(charSequence);
                Integer num = this.c0;
                if (num == null) {
                    izb.W(ut1Var, this.b0, cybVar);
                    ut1Var.setTag(Integer.valueOf(this.b0));
                } else {
                    ut1Var.setTextColor(num.intValue());
                }
            } else {
                joVar.c(charSequence, z, true);
                Integer num2 = this.c0;
                if (num2 == null) {
                    izb.U(joVar, this.b0, cybVar);
                    joVar.setTag(Integer.valueOf(this.b0));
                } else {
                    joVar.setTextColor(num2.intValue());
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
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            int i = this.K;
            uv7.f(i).b(this, uv7.V1);
            uv7.e().b(this, uv7.n4);
            if (gw1Var.g4 == 3) {
                uv7.f(i).b(this, uv7.j3);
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
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            int i = this.K;
            uv7.f(i).n(this, uv7.V1);
            uv7.e().n(this, uv7.n4);
            if (gw1Var.g4 == 3) {
                uv7.f(i).n(this, uv7.j3);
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
        ut1 ut1Var = this.r;
        if (ut1Var != null) {
            sb.append(ut1Var.getText());
        } else {
            jo joVar = this.s;
            if (joVar != null) {
                sb.append(joVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ki6.M0(2131747428, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        w92 w92Var = this.e;
        int measuredHeight = (((currentActionBarHeight - w92Var.getMeasuredHeight()) - 2) / 2) + (this.L ? bm.m : 0);
        int M = bm.M(this.m0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.M + 1;
        int i6 = measuredHeight + 1;
        w92Var.layout(i5, i6, w92Var.getMeasuredWidth() + i5, w92Var.getMeasuredHeight() + i6);
        int i7 = this.M;
        int visibility = w92Var.getVisibility();
        boolean z2 = this.m0;
        int M2 = i7 + bm.M(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.N;
        yva yvaVar = (yva) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        ut1 ut1Var = this.h;
        if (visibility2 != 8) {
            ut1Var.layout(M2, (bm.M(1.66f) + measuredHeight) - ut1Var.getPaddingTop(), ut1Var.getMeasuredWidth() + M2, ut1Var.getPaddingBottom() + ((bm.M(1.66f) + (ut1Var.getTextHeight() + measuredHeight)) - ut1Var.getPaddingTop()));
            if (yvaVar != null) {
                yvaVar.layout(M2, bm.M(1.66f) + measuredHeight, yvaVar.getMeasuredWidth() + M2, bm.M(1.66f) + yvaVar.getTextHeight() + measuredHeight);
            }
        } else {
            ut1Var.layout(M2, (bm.M(11.0f) + measuredHeight) - ut1Var.getPaddingTop(), ut1Var.getMeasuredWidth() + M2, ut1Var.getPaddingBottom() + ((bm.M(11.0f) + (ut1Var.getTextHeight() + measuredHeight)) - ut1Var.getPaddingTop()));
            if (yvaVar != null) {
                yvaVar.layout(M2, bm.M(10.0f) + measuredHeight, yvaVar.getMeasuredWidth() + M2, bm.M(10.0f) + yvaVar.getTextHeight() + measuredHeight);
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
        ut1 ut1Var2 = this.r;
        if (ut1Var2 != null) {
            ut1Var2.layout(M2, M, ut1Var2.getMeasuredWidth() + M2, ut1Var2.getTextHeight() + M);
        } else {
            jo joVar = this.s;
            if (joVar != null) {
                joVar.layout(M2, M, joVar.getMeasuredWidth() + M2, joVar.getTextHeight() + M);
            }
        }
        yva yvaVar2 = (yva) this.w.get();
        if (yvaVar2 != null) {
            yvaVar2.layout(M2, M, yvaVar2.getMeasuredWidth() + M2, yvaVar2.getTextHeight() + M);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        w92 w92Var = this.e;
        int M = size - bm.M((w92Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        w92Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_31);
        ut1 ut1Var = this.h;
        ut1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        jo joVar = this.s;
        ut1 ut1Var2 = this.r;
        if (ut1Var2 != null) {
            ut1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_31));
        } else if (joVar != null) {
            joVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_31));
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
            View view = (yva) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            yva yvaVar = new yva(getContext());
            atomicReference.set(yvaVar);
            int i4 = gyb.u8;
            cyb cybVar = this.e0;
            izb.W(yvaVar, i4, cybVar);
            yvaVar.setTextSizePx(bm.M(this.m0 ? 17.5f : 18.0f));
            yvaVar.setGravity(3);
            yvaVar.setTypeface(bm.o());
            yvaVar.setLeftDrawableTopPadding(-bm.M(1.3f));
            yvaVar.i(ut1Var.getRightDrawable());
            yvaVar.j(ut1Var.getRightDrawable2());
            yvaVar.setRightDrawableOutside(ut1Var.getRightDrawableOutside());
            yvaVar.setLeftDrawable(ut1Var.getLeftDrawable());
            yvaVar.l(ut1Var.getText(), false);
            ViewPropertyAnimator duration = yvaVar.animate().alpha(0.0f).setDuration(350L);
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).withEndAction(new s92(this, (byte) 0)).start();
            addView(yvaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (yva) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            yva yvaVar2 = new yva(getContext());
            atomicReference2.set(yvaVar2);
            int i5 = gyb.v8;
            izb.W(yvaVar2, i5, cybVar);
            yvaVar2.setTag(Integer.valueOf(i5));
            yvaVar2.setTextSizePx(bm.M(this.m0 ? 13.5f : 14.0f));
            yvaVar2.setGravity(3);
            if (ut1Var2 != null) {
                yvaVar2.l(ut1Var2.getText(), false);
            } else if (joVar != null) {
                yvaVar2.l(joVar.getText(), false);
            }
            yvaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73Var).withEndAction(new s92(this, (byte) 1)).start();
            addView(yvaVar2);
            setClipChildren(false);
        }
        yva yvaVar3 = (yva) atomicReference.get();
        if (yvaVar3 != null) {
            yvaVar3.measure(ft8.f((w92Var.getVisibility() == 0 ? 54 : 0) + 16, this.Q, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_31));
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
            bm.r(s92Var);
            bm.g3(s92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            e61Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            bm.r(s92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        ad0 ad0Var = this.J;
        ad0Var.p(chat);
        w92 w92Var = this.e;
        if (w92Var != null) {
            w92Var.g(chat, ad0Var);
            w92Var.setRoundRadius(bm.M(bf2.c0(chat) ? (chat == null || !oj7.s1(ilc.t0).O1().J(-chat.id)) ? 16.0f : 11.0f : 21.0f));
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
            aVar.o(true);
        }
    }

    public void setTitle(CharSequence charSequence) {
        h(charSequence, false, false, false, false, false, null, false);
    }

    public void setUserAvatar(TLRPC.User user) {
        k(user, false);
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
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

    @Override // zxb
    public final void updateColors() {
        ccb ccbVar = this.O;
        cyb cybVar = this.e0;
        if (ccbVar != null) {
            ccbVar.b(gyb.u0(gyb.ja, cybVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int u0 = gyb.u0(gyb.ii, cybVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || u0 != this.y0) {
                this.y0 = u0;
                porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        om omVar = this.h0;
        if (omVar != null) {
            omVar.k(Integer.valueOf(gyb.u0(gyb.ii, cybVar)));
        }
        om omVar2 = this.g0;
        if (omVar2 != null) {
            omVar2.k(Integer.valueOf(gyb.u0(gyb.ii, cybVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int u02 = gyb.u0(gyb.ii, cybVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || u02 != this.y0) {
                this.y0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int u03 = gyb.u0(gyb.ji, cybVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || u03 != this.z0) {
                this.z0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        ut1 ut1Var = this.h;
        if (ut1Var != null) {
            try {
                if (ut1Var.getRightDrawable2() instanceof y2a) {
                    y2a y2aVar = (y2a) ut1Var.getRightDrawable2();
                    y2aVar.b(gyb.u0(y2aVar.f == 2 ? gyb.j7 : gyb.v8, cybVar));
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        invalidate();
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void f() {
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
