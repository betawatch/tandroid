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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class t92 extends FrameLayout implements sa4, zr7, otb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final oyb G;
    public final bw1 H;
    public final v7b[] I;
    public final oc0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public v7b O;
    public int P;
    public int Q;
    public AnimatorSet R;
    public final boolean[] S;
    public final boolean[] T;
    public final boolean U;
    public int V;
    public int W;
    public final cn0 a;
    public CharSequence a0;
    public boolean b;
    public int b0;
    public Integer c;
    public Integer c0;
    public final byte d;
    public final loa d0;
    public final p92 e;
    public final rtb e0;
    public final boolean f;
    public boolean f0;
    public final bm g0;
    public final ot1 h;
    public final bm h0;
    public final t51 i0;
    public final l92 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public final ot1 r;
    public String r0;
    public final un s;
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
    public t92(Context context, e eVar, boolean z, rtb rtbVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        TLRPC.Chat chat;
        int i3;
        v7b[] v7bVarArr;
        int i4;
        j63 j63Var = j63.h;
        this.a = new cn0(0, this, j63Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        v7b[] v7bVarArr2 = new v7b[6];
        this.I = v7bVarArr2;
        this.J = new oc0((rtb) null);
        this.K = xgc.t0;
        this.L = true;
        this.M = ol.M(8.0f);
        this.N = 0;
        this.P = -1;
        this.Q = -1;
        this.S = new boolean[1];
        this.T = new boolean[1];
        this.V = -1;
        this.b0 = -1;
        this.f0 = false;
        this.i0 = new t51(this);
        this.j0 = new l92(this, (byte) 2);
        this.o0 = false;
        this.p0 = false;
        this.q0 = null;
        this.r0 = null;
        this.e0 = rtbVar;
        boolean z3 = eVar instanceof bw1;
        if (z3) {
            this.H = (bw1) eVar;
        }
        bw1 bw1Var = this.H;
        boolean z4 = bw1Var != null && ((i4 = bw1Var.g4) == 0 || i4 == 8) && !lhc.B(bw1Var.i()) && (this.H.i() == null || this.H.i().id != 489000);
        p92 p92Var = new p92(this, context, eVar, z4, rtbVar);
        this.e = p92Var;
        if (z3 || (eVar instanceof q5c)) {
            bw1 bw1Var2 = this.H;
            if (bw1Var2 == null || ((i = bw1Var2.g4) != 5 && i != 9 && i != 6 && i != 8 && !lhc.w(bw1Var2.f))) {
                this.d0 = new loa(eVar);
            }
            bw1 bw1Var3 = this.H;
            if (bw1Var3 != null) {
                if (bw1Var3.j8()) {
                    bw1 bw1Var4 = this.H;
                    if (bw1Var4.m4 != null) {
                    }
                    z2 = true;
                    this.f = z2;
                    if (z2) {
                        p92Var.setVisibility(8);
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
        p92Var.setContentDescription(of6.M0(2131754793, null));
        p92Var.setRoundRadius(ol.M(21.0f));
        addView(p92Var);
        if (z4) {
            bw1 bw1Var5 = this.H;
            TLRPC.Chat chat2 = bw1Var5 != null ? bw1Var5.e : null;
            if (chat2 != null && chat2.linked_community_id != 0) {
                d5f.b(p92Var, 0.05f, 1.2f);
            }
            final byte b = 0;
            p92Var.setOnClickListener(new View.OnClickListener(this) { // from class: n92
                public final /* synthetic */ t92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    t92 t92Var = this.b;
                    switch (b2) {
                        case 0:
                            if (!t92Var.d()) {
                                t92Var.e(true, false);
                                break;
                            }
                            break;
                        default:
                            t92Var.e(false, false);
                            break;
                    }
                }
            });
        }
        ot1 ot1Var = new ot1(context, atomicReference);
        this.h = ot1Var;
        ot1Var.setEllipsizeByGradient(true);
        uub.W(ot1Var, wtb.A8, rtbVar);
        ot1Var.setTextSize(18);
        ot1Var.setGravity(3);
        ot1Var.setTypeface(ol.o());
        ot1Var.setLeftDrawableTopPadding(-ol.M(1.3f));
        ot1Var.setCanHideRightDrawable(false);
        ot1Var.setRightDrawableOutside(true);
        ot1Var.setPadding(0, ol.M(6.0f), 0, ol.M(12.0f));
        addView(ot1Var);
        if (o()) {
            un unVar = new un(context, true, true, true);
            this.s = unVar;
            unVar.b(0.3f, 320L, j63Var);
            unVar.setEllipsizeByGradient(true);
            int i6 = wtb.B8;
            uub.U(unVar, i6, rtbVar);
            unVar.setTag(Integer.valueOf(i6));
            unVar.setTextSize(ol.M(14.0f));
            unVar.setGravity(3);
            unVar.setPadding(0, 0, ol.M(10.0f), 0);
            unVar.setTranslationY(-ol.M(1.0f));
            addView(unVar);
        } else {
            ot1 ot1Var2 = new ot1(context, atomicReference2);
            this.r = ot1Var2;
            ot1Var2.setEllipsizeByGradient(true);
            int i7 = wtb.B8;
            uub.W(ot1Var2, i7, rtbVar);
            ot1Var2.setTag(Integer.valueOf(i7));
            ot1Var2.setTextSize(14);
            ot1Var2.setGravity(3);
            ot1Var2.setPadding(0, 0, ol.M(10.0f), 0);
            addView(ot1Var2);
        }
        if (this.H != null) {
            ImageView imageView = new ImageView(context);
            this.y = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setVisibility(8);
            imageView.setImageDrawable(new ql0());
            addView(imageView);
            ImageView imageView2 = new ImageView(context);
            this.x = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setVisibility(8);
            oyb oybVar = new oyb(context, rtbVar);
            this.G = oybVar;
            imageView2.setImageDrawable(oybVar);
            oybVar.k = true;
            oybVar.b.setColor(0);
            addView(imageView2);
            this.U = z;
            imageView2.setOnClickListener(new rc1((Object) this, (Object) rtbVar, (byte) 13));
            if (z) {
                imageView2.setContentDescription(of6.M0(2131745224, null));
            } else {
                imageView2.setContentDescription(of6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.E = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            uub.s(imageView3, wtb.s8, rtbVar, PorterDuff.Mode.SRC_IN);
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
        bw1 bw1Var6 = this.H;
        if (bw1Var6 != null && ((i2 = bw1Var6.g4) == 0 || i2 == 8 || i2 == 3)) {
            if (bw1Var6.j8()) {
                bw1 bw1Var7 = this.H;
                if (!bw1Var7.x4) {
                }
            }
            if (!lhc.B(this.H.i()) && (this.H.i() == null || this.H.i().id != 489000)) {
                r7 = 1;
                final char c = 1 == true ? 1 : 0;
                setOnClickListener(new View.OnClickListener(this) { // from class: n92
                    public final /* synthetic */ t92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = c;
                        t92 t92Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!t92Var.d()) {
                                    t92Var.e(true, false);
                                    break;
                                }
                                break;
                            default:
                                t92Var.e(false, false);
                                break;
                        }
                    }
                });
                chat = this.H.e;
                v7bVarArr2[0] = new zdc(r7);
                v7bVarArr2[r7] = new wi2(r7);
                v7bVarArr2[2] = new qda(r7);
                v7bVarArr2[3] = new ul8(rtbVar, false);
                v7bVarArr2[4] = new ns9(r7);
                v7bVarArr2[5] = new wi2();
                i3 = 0;
                while (true) {
                    v7bVarArr = this.I;
                    if (i3 < v7bVarArr.length) {
                        break;
                    }
                    v7bVarArr[i3].c(chat != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            chat = this.H.e;
            v7bVarArr2[0] = new zdc(r7);
            v7bVarArr2[r7] = new wi2(r7);
            v7bVarArr2[2] = new qda(r7);
            v7bVarArr2[3] = new ul8(rtbVar, false);
            v7bVarArr2[4] = new ns9(r7);
            v7bVarArr2[5] = new wi2();
            i3 = 0;
            while (true) {
                v7bVarArr = this.I;
                if (i3 < v7bVarArr.length) {
                }
                v7bVarArr[i3].c(chat != null ? r7 : false);
                i3++;
            }
        }
        this.g0 = new bm(ol.M(24.0f), this.h);
        this.h0 = new bm(ol.M(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        bw1 bw1Var = this.H;
        ot1 ot1Var = this.r;
        if (ot1Var != null) {
            int i = 0;
            v7b[] v7bVarArr = this.I;
            if (!z) {
                this.O = null;
                ot1Var.setLeftDrawable((Drawable) null);
                ot1Var.g(null, null);
                while (i < v7bVarArr.length) {
                    v7b v7bVar = v7bVarArr[i];
                    if (v7bVar != null) {
                        v7bVar.e();
                    }
                    i++;
                }
                return;
            }
            try {
                int intValue = yg7.s1(this.K).D1(bw1Var.a(), bw1Var.s4).intValue();
                v7b v7bVar2 = v7bVarArr[intValue];
                if (v7bVar2 != null) {
                    rtb rtbVar = this.e0;
                    if (intValue == 5) {
                        ot1Var.g(v7bVar2, "**oo**");
                        v7bVarArr[intValue].b(wtb.v0(wtb.pa, rtbVar));
                        ot1Var.setLeftDrawable((Drawable) null);
                    } else {
                        ot1Var.g(null, null);
                        v7bVarArr[intValue].b(wtb.v0(wtb.pa, rtbVar));
                        ot1Var.setLeftDrawable(v7bVarArr[intValue]);
                    }
                    this.O = v7bVarArr[intValue];
                    while (i < v7bVarArr.length) {
                        v7b v7bVar3 = v7bVarArr[i];
                        if (v7bVar3 != null) {
                            if (i == intValue) {
                                v7bVar3.d();
                            } else {
                                v7bVar3.e();
                            }
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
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
        bw1 bw1Var = this.H;
        if (bw1Var != null) {
            TLRPC.User i = bw1Var.i();
            TLRPC.Chat chat = bw1Var.e;
            if (bw1Var.g4 == 3) {
                long e7 = bw1Var.e7();
                if (e7 >= 0) {
                    user = bw1Var.getMessagesController().X1(Long.valueOf(e7));
                    chat = null;
                } else {
                    chat = bw1Var.getMessagesController().M0(Long.valueOf(-e7));
                    user = null;
                }
            } else {
                user = i;
            }
            oc0 oc0Var = this.J;
            p92 p92Var = this.e;
            if (user == null) {
                if (!ne2.p0(chat)) {
                    if (chat != null) {
                        oc0Var.p = 1.0f;
                        oc0Var.p(chat);
                        if (p92Var != null) {
                            p92Var.setAnimatedEmojiDrawable(null);
                            p92Var.g(chat, oc0Var);
                            if (chat.forum) {
                                M = ol.M(yg7.s1(xgc.t0).O1().J(-chat.id) ? 11.0f : 16.0f);
                            } else {
                                M = ol.M(21.0f);
                            }
                            p92Var.setRoundRadius(M);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long c = bw1Var.c();
                int i2 = this.K;
                if (!ne2.A(i2, chat, 24) || c == 0) {
                    p92Var.setAnimatedEmojiDrawable(null);
                    jr4.o(i2, chat, oc0Var, p92Var);
                } else if (c > 0) {
                    TLRPC.User X1 = bw1Var.getMessagesController().X1(Long.valueOf(c));
                    oc0Var.q(X1);
                    p92Var.setAnimatedEmojiDrawable(null);
                    p92Var.g(X1, oc0Var);
                } else {
                    TLRPC.Chat M0 = bw1Var.getMessagesController().M0(Long.valueOf(-c));
                    oc0Var.p(M0);
                    p92Var.setAnimatedEmojiDrawable(null);
                    p92Var.g(M0, oc0Var);
                }
                p92Var.setRoundRadius(ol.M(21.0f));
                return;
            }
            oc0Var.q(user);
            if (lhc.B(user)) {
                oc0Var.p = 0.8f;
                oc0Var.f(12);
                if (p92Var != null) {
                    p92Var.setAnimatedEmojiDrawable(null);
                    p92Var.n(null, null, oc0Var, user);
                    return;
                }
                return;
            }
            if (lhc.u(user)) {
                oc0Var.p = 0.8f;
                oc0Var.f(21);
                if (p92Var != null) {
                    p92Var.setAnimatedEmojiDrawable(null);
                    p92Var.n(null, null, oc0Var, user);
                    return;
                }
                return;
            }
            if (lhc.D(user) && bw1Var.g4 == 3) {
                oc0Var.p = 0.8f;
                oc0Var.f(22);
                if (p92Var != null) {
                    p92Var.setAnimatedEmojiDrawable(null);
                    p92Var.n(null, null, oc0Var, user);
                    return;
                }
                return;
            }
            if (!lhc.D(user)) {
                oc0Var.p = 1.0f;
                if (p92Var != null) {
                    p92Var.setAnimatedEmojiDrawable(null);
                    p92Var.a.V(user, oc0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            oc0Var.p = 0.8f;
            oc0Var.f(1);
            if (p92Var != null) {
                p92Var.setAnimatedEmojiDrawable(null);
                p92Var.n(null, null, oc0Var, user);
            }
        }
    }

    public final bm c(long j) {
        if (j == 0) {
            return null;
        }
        bm bmVar = this.h0;
        bmVar.j(j, false);
        bmVar.k(Integer.valueOf(wtb.v0(wtb.qi, this.e0)));
        int M = ol.M(1.0f);
        bmVar.J = 0;
        bmVar.K = M;
        return bmVar;
    }

    public boolean d() {
        return false;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.T1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != ds7.l4) {
            if (i == ds7.h3) {
                n(true);
            }
        } else {
            ot1 ot1Var = this.h;
            if (ot1Var != null) {
                ot1Var.invalidate();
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
                RectF rectF = ol.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-ol.M(3.0f), -ol.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z2) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - ol.O(0.33f), imageView.getScaleX() * ol.O(12.0f), wtb.Gm);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * ol.O(7.66f), wtb.Gm);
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
        bw1 bw1Var;
        TLRPC.Chat chat;
        ImageReceiver imageReceiver;
        String str;
        br5 z4;
        long j;
        x02 x02Var;
        Drawable t;
        TLRPC.User X1;
        p92 p92Var = this.e;
        if (z) {
            if (!ol.P1()) {
                Point point = ol.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            bw1Var = this.H;
            TLRPC.User i = bw1Var.i();
            chat = bw1Var.e;
            boolean z5 = chat == null && chat.monoforum;
            if (chat != null && chat.monoforum) {
                chat = bw1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
                if (chat != null) {
                    return;
                }
                if (bw1Var.j7() != 0 && (X1 = bw1Var.getMessagesController().X1(Long.valueOf(bw1Var.j7()))) != null) {
                    chat = null;
                    i = X1;
                }
            }
            imageReceiver = p92Var.getImageReceiver();
            str = imageReceiver.R;
            z4 = br5.z();
            if (str != null && !z4.F(str, false)) {
                t = imageReceiver.t();
                if ((t instanceof BitmapDrawable) && !(t instanceof sm)) {
                    z4.L((BitmapDrawable) t, str, false);
                }
            }
            if (!bw1Var.v4) {
                if (chat != null) {
                    bw1Var.presentFragment(ProfileActivity.Q2(-chat.id), z2);
                    return;
                }
                return;
            }
            loa loaVar = this.d0;
            if (i == null) {
                boolean z6 = z3;
                if (chat != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (bw1Var.g4 == 3) {
                        bundle.putLong("topic_id", bw1Var.e7());
                    } else if (bw1Var.x4) {
                        bundle.putLong("topic_id", bw1Var.m4.e1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, loaVar);
                    if (!z5) {
                        profileActivity.r3(bw1Var.s8);
                    }
                    profileActivity.y3(z6 ? 2 : 1);
                    bw1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (i.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (lhc.D(i)) {
                    e eVar = loaVar.x;
                    int[] iArr = loaVar.c;
                    int i2 = 0;
                    while (true) {
                        if (i2 < iArr.length) {
                            if (iArr[i2] > 0) {
                                break;
                            } else {
                                i2++;
                            }
                        } else if (!loaVar.f && (eVar == null || loaVar.r != eVar.getUserConfig().e() || loaVar.s != 0 || !eVar.getMessagesController().F1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", bw1Var.a());
                    if (bw1Var.g4 == 3) {
                        bundle2.putLong("topic_id", bw1Var.e7());
                    }
                    cq6 cq6Var = new cq6(bundle2, loaVar);
                    cq6Var.c = bw1Var.s8;
                    bw1Var.presentFragment(cq6Var, z2);
                    return;
                }
                if (bw1Var.g4 != 0 || z5 || lhc.w(i)) {
                    j = 0;
                } else {
                    j = 0;
                    os0 f0 = os0.f0(bw1Var.getCurrentAccount(), i.id);
                    if (f0 != null) {
                        bw1Var.presentFragment(f0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (bw1Var.g4 == 3) {
                    long e7 = bw1Var.e7();
                    bundle2.putBoolean("saved", true);
                    if (e7 >= j) {
                        bundle2.putLong("user_id", e7);
                    } else {
                        bundle2.putLong("chat_id", -e7);
                    }
                } else {
                    bundle2.putLong("user_id", i.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", bw1Var.a());
                    }
                }
                if (lhc.w(i)) {
                    bundle2.putLong("topic_id", bw1Var.c());
                }
                k7 k7Var = bw1Var.Z1;
                bundle2.putBoolean("reportSpam", (k7Var == null || (x02Var = bw1Var.b1) == null || !x02Var.d(k7Var) || bw1Var.c2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", wtb.v0(wtb.s8, this.e0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, loaVar);
                if (!z5) {
                    profileActivity2.z3(bw1Var.t8, bw1Var.u8, bw1Var.v8);
                }
                profileActivity2.y3(z7 ? 2 : 1);
                bw1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        bw1Var = this.H;
        TLRPC.User i3 = bw1Var.i();
        chat = bw1Var.e;
        if (chat == null) {
        }
        if (chat != null) {
            chat = bw1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
            if (chat != null) {
            }
        }
        imageReceiver = p92Var.getImageReceiver();
        str = imageReceiver.R;
        z4 = br5.z();
        if (str != null) {
            t = imageReceiver.t();
            if (t instanceof BitmapDrawable) {
                z4.L((BitmapDrawable) t, str, false);
            }
        }
        if (!bw1Var.v4) {
        }
    }

    public final void g(int i, boolean z) {
        oyb oybVar = this.G;
        if (oybVar != null) {
            boolean z2 = this.n0;
            if (i != 0 || this.U) {
                cn0 cn0Var = this.a;
                if (z2) {
                    cn0Var.a(false, z);
                } else {
                    cn0Var.a(true, z);
                    oybVar.b(i);
                }
            }
        }
    }

    public af0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.b0;
    }

    public int getLeftPadding() {
        return this.M;
    }

    public loa getSharedMediaPreloader() {
        return this.d0;
    }

    public TextPaint getSubtitlePaint() {
        ot1 ot1Var = this.r;
        return ot1Var != null ? ot1Var.getTextPaint() : this.s.getPaint();
    }

    public View getSubtitleTextView() {
        ot1 ot1Var = this.r;
        if (ot1Var != null) {
            return ot1Var;
        }
        un unVar = this.s;
        if (unVar != null) {
            return unVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public tra getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        ot1 ot1Var = this.h;
        float max = ot1Var != null ? Math.max(0.0f, ot1Var.getExactWidthIncludeDrawables()) : 0.0f;
        ot1 ot1Var2 = this.r;
        if (ot1Var2 != null) {
            max = Math.max(max, ot1Var2.getExactWidthIncludeDrawables());
        }
        p92 p92Var = this.e;
        return (int) (max + ((p92Var == null || p92Var.getVisibility() != 0) ? ol.M(34.0f) : ol.M(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        if (charSequence != null) {
            charSequence = sx3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (z || z2 || z3) {
            this.p0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof hz9) || ((hz9) this.h.getRightDrawable2()).f != i) {
                hz9 hz9Var = new hz9(i);
                hz9Var.b(wtb.v0(i == 2 ? wtb.p7 : wtb.B8, this.e0));
                this.h.j(hz9Var);
                this.r0 = of6.M0(i == 2 ? 2131744987 : 2131745577, null);
                this.o0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.t0 = mutate;
            int i2 = wtb.qi;
            rtb rtbVar = this.e0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.x(this, mutate, i2, rtbVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.u0 = mutate2;
            uub.x(this, mutate2, wtb.ri, this.e0, mode);
            this.h.j(new po2(this.t0, this.u0));
            this.o0 = true;
            this.r0 = of6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof hz9) {
            this.h.j(null);
            this.o0 = false;
            this.r0 = null;
        }
        if (z5 || uh3.f(emojiStatus) != 0) {
            if ((this.h.getRightDrawable() instanceof cm) && (((cm) this.h.getRightDrawable()).a instanceof dm)) {
                ((dm) ((cm) this.h.getRightDrawable()).a).o(this.h);
            }
            if (uh3.f(emojiStatus) != 0) {
                this.g0.j(uh3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.s0 = mutate3;
                uub.x(this, mutate3, wtb.qi, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(wtb.v0(wtb.qi, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = of6.M0(2131754797, null);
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
        ot1 ot1Var = this.h;
        uub.q(ot1Var);
        ot1 ot1Var2 = this.r;
        uub.q(ot1Var2);
        ot1Var.setTextColor(i);
        ot1Var2.setTextColor(i2);
        ot1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        ot1 ot1Var = this.h;
        ot1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = of6.M0(2131747615, null);
            } else {
                this.r0 = null;
            }
            ot1Var.j(drawable2);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        oc0 oc0Var = this.J;
        oc0Var.q(user);
        boolean B = lhc.B(user);
        p92 p92Var = this.e;
        if (B) {
            oc0Var.f(12);
            oc0Var.p = 0.8f;
            if (p92Var != null) {
                p92Var.n(null, null, oc0Var, user);
                return;
            }
            return;
        }
        if (lhc.u(user)) {
            oc0Var.f(21);
            oc0Var.p = 0.8f;
            if (p92Var != null) {
                p92Var.n(null, null, oc0Var, user);
                return;
            }
            return;
        }
        if (!lhc.D(user) || z) {
            oc0Var.p = 1.0f;
            if (p92Var != null) {
                p92Var.g(user, oc0Var);
                return;
            }
            return;
        }
        oc0Var.f(1);
        oc0Var.p = 0.8f;
        if (p92Var != null) {
            p92Var.n(null, null, oc0Var, user);
        }
    }

    public final void l() {
        int i = this.W;
        String M0 = i == 2 ? of6.M0(2131742850, null) : i == 1 ? of6.M0(2131751766, null) : i == 5 ? of6.M0(2131743451, null) : i == 4 ? of6.M0(2131751764, null) : null;
        rtb rtbVar = this.e0;
        un unVar = this.s;
        ot1 ot1Var = this.r;
        if (M0 == null) {
            CharSequence charSequence = this.a0;
            if (charSequence != null) {
                if (ot1Var != null) {
                    ot1Var.k(charSequence);
                    this.a0 = null;
                    Integer num = this.c0;
                    if (num != null) {
                        ot1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.b0;
                        if (i2 >= 0) {
                            uub.W(ot1Var, i2, rtbVar);
                            ot1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (unVar != null) {
                    unVar.c(charSequence, !of6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        unVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            uub.U(unVar, i3, rtbVar);
                            unVar.setTag(Integer.valueOf(this.b0));
                        }
                    }
                }
            }
        } else if (ot1Var != null) {
            if (this.a0 == null) {
                this.a0 = ot1Var.getText();
            }
            ot1Var.k(M0);
            Integer num3 = this.c0;
            if (num3 != null) {
                ot1Var.setTextColor(num3.intValue());
            } else {
                int i4 = wtb.B8;
                uub.W(ot1Var, i4, rtbVar);
                ot1Var.setTag(Integer.valueOf(i4));
            }
        } else if (unVar != null) {
            if (this.a0 == null) {
                this.a0 = unVar.getText();
            }
            unVar.c(M0, !of6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                unVar.setTextColor(num4.intValue());
            } else {
                int i5 = wtb.B8;
                uub.U(unVar, i5, rtbVar);
                unVar.setTag(Integer.valueOf(i5));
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
        bw1 bw1Var = this.H;
        if (bw1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = bw1Var.s8;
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
                    TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == xgc.h(i).e()) && X1.status.expires > 10000)) {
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
        rtb rtbVar = this.e0;
        boolean[] zArr = this.S;
        un unVar = this.s;
        ot1 ot1Var = this.r;
        ot1 ot1Var2 = this.h;
        int i7 = this.K;
        bw1 bw1Var = this.H;
        if (bw1Var != null) {
            if (bw1Var.g4 == 6) {
                String str = bw1Var.e4.link;
                p51[] p51VarArr = p51.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User i8 = bw1Var.i();
            TLRPC.Chat chat = bw1Var.e;
            boolean z4 = lhc.D(i8) && bw1Var.g4 == 0 && bw1Var.getMessagesController().F1().c() >= 3 && (this.v0 || yg7.e1().getInt("savedmsgschatshint", 0) < 3);
            if (((lhc.D(i8) && !z4) || lhc.B(i8) || ((i8 != null && i8.id == 489000) || ((i = bw1Var.g4) != 0 && i != 8))) && bw1Var.g4 != 3) {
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
                    yg7.e1().edit().putInt("savedmsgschatshint", yg7.e1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = yg7.s1(i7).C1(bw1Var.a(), bw1Var.s4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (C1 != null && C1.length() != 0 && (!ne2.T(chat) || chat.megagroup)) {
                if (bw1Var.j8() && ot1Var2.getTag() != null) {
                    ot1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.R;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.R = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ot1Var2, (Property<ot1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 1.0f));
                        this.R.addListener(new s92(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        ot1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer D1 = yg7.s1(i7).D1(bw1Var.a(), bw1Var.s4);
                charSequence = (D1 == null || D1.intValue() != 5) ? C1 : sx3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (bw1Var.j8() && !bw1Var.x4) {
                    if (ot1Var2.getTag() == null) {
                        ot1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.R;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.R = null;
                        }
                        if (!z) {
                            ot1Var2.setTranslationY(ol.M(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.R = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(ot1Var2, (Property<ot1, Float>) property2, ol.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.R.addListener(new s92(this, (byte) 0));
                            this.R.setDuration(180L);
                            this.R.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i9 = bw1Var.g4;
                if (i9 != 8) {
                    if (i9 == 3) {
                        wy9 F1 = bw1Var.getMessagesController().F1();
                        long e7 = bw1Var.e7();
                        ArrayList arrayList = F1.j;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            vy9 vy9Var = (vy9) arrayList.get(i10);
                            if (vy9Var.a == e7) {
                                i5 = vy9Var.e;
                                break;
                            }
                            i10++;
                        }
                        charSequence = of6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (bw1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f = yg7.s1(i7).h4.f(chat.id, bw1Var.c());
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
                                G = of6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = of6.a0(null, null, 2131743653, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = bw1Var.s8;
                            int i11 = this.V;
                            if (ne2.T(chat)) {
                                if (chatFull == null || (i2 = chatFull.participants_count) == 0) {
                                    G = chat.megagroup ? chatFull == null ? of6.M0(2131748522, null).toLowerCase() : chat.has_geo ? of6.M0(2131748385, null).toLowerCase() : ne2.t0(chat) ? of6.M0(2131748381, null).toLowerCase() : of6.M0(2131748384, null).toLowerCase() : ne2.t0(chat) ? of6.M0(2131752280, null).toLowerCase() : of6.M0(2131752291, null).toLowerCase();
                                } else if (chat.megagroup) {
                                    G = i11 > 1 ? ig4.y(of6.G(i2, "Members", new Object[0]), ", ", of6.G(Math.min(i11, chatFull.participants_count), "OnlineCount", new Object[0])) : of6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean B1 = ol.B1();
                                    int i12 = chatFull.participants_count;
                                    if (B1) {
                                        iArr[0] = i12;
                                        S = String.valueOf(i12);
                                    } else {
                                        S = of6.S(iArr, i12);
                                    }
                                    G = chat.megagroup ? of6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : of6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (ne2.k0(chat)) {
                                G = of6.M0(2131742373, null);
                            } else if (ne2.l0(chat)) {
                                G = of6.M0(2131742379, null);
                            } else {
                                int i13 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i13 = chatParticipants.participants.size();
                                }
                                G = (i11 <= 1 || i13 == 0) ? of6.G(i13, "Members", new Object[0]) : ig4.y(of6.G(i13, "Members", new Object[0]), ", ", of6.G(i11, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (i8 != null) {
                                TLRPC.User X1 = yg7.s1(i7).X1(Long.valueOf(i8.id));
                                if (X1 != null) {
                                    i8 = X1;
                                }
                                if (!lhc.B(i8)) {
                                    long j = i8.id;
                                    if (j != 489000) {
                                        if (j == xgc.h(i7).e()) {
                                            charSequence = z5 ? ol.E2(of6.M0(2131745607, null), false) : of6.M0(2131752146, null);
                                        } else {
                                            long j2 = i8.id;
                                            if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                                z2 = false;
                                                charSequence = of6.M0(2131745276, null);
                                            } else if (yg7.J2(i8)) {
                                                charSequence = of6.M0(2131743964, null);
                                            } else if (i8.bot) {
                                                int i14 = i8.bot_active_users;
                                                charSequence = i14 != 0 ? of6.H(',', "BotUsers", i14) : lhc.e(i8);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = of6.d0(i7, i8, zArr, this.f0 ? this.T : null);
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
                } else if (bw1Var.i4) {
                    charSequence = of6.M0(2131752176, null);
                    z3 = false;
                } else {
                    if (bw1Var.c() == 0) {
                        p4c p4cVar = bw1Var.getMessagesController().h4;
                        long j3 = -bw1Var.a();
                        int size = (!p4cVar.e(j3) || (l = p4cVar.l(j3)) == null) ? 0 : l.size();
                        G = size > 0 ? of6.H(',', "Chats", size) : of6.M0(2131752176, null);
                    } else {
                        TLRPC.TL_forumTopic f2 = yg7.s1(i7).h4.f(chat.id, bw1Var.c());
                        int i15 = f2 != null ? f2.totalMessagesCount : 0;
                        G = i15 > 0 ? of6.G(i15, "messages", Integer.valueOf(i15)) : of6.a0(null, null, 2131743653, jr4.j(i7, chat, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.b0 = z3 ? wtb.pa : wtb.B8;
            if (this.a0 != null) {
                this.a0 = charSequence;
            } else if (ot1Var != null) {
                ot1Var.k(charSequence);
                Integer num = this.c0;
                if (num == null) {
                    uub.W(ot1Var, this.b0, rtbVar);
                    ot1Var.setTag(Integer.valueOf(this.b0));
                } else {
                    ot1Var.setTextColor(num.intValue());
                }
            } else {
                unVar.c(charSequence, z, true);
                Integer num2 = this.c0;
                if (num2 == null) {
                    uub.U(unVar, this.b0, rtbVar);
                    unVar.setTag(Integer.valueOf(this.b0));
                } else {
                    unVar.setTextColor(num2.intValue());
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
        bw1 bw1Var = this.H;
        if (bw1Var != null) {
            int i = this.K;
            ds7.f(i).b(this, ds7.T1);
            ds7.e().b(this, ds7.l4);
            if (bw1Var.g4 == 3) {
                ds7.f(i).b(this, ds7.h3);
            }
            this.W = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        bm bmVar = this.g0;
        if (bmVar != null) {
            bmVar.a();
        }
        bm bmVar2 = this.h0;
        if (bmVar2 != null) {
            bmVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bw1 bw1Var = this.H;
        if (bw1Var != null) {
            int i = this.K;
            ds7.f(i).n(this, ds7.T1);
            ds7.e().n(this, ds7.l4);
            if (bw1Var.g4 == 3) {
                ds7.f(i).n(this, ds7.h3);
            }
        }
        bm bmVar = this.g0;
        if (bmVar != null) {
            bmVar.b();
        }
        bm bmVar2 = this.h0;
        if (bmVar2 != null) {
            bmVar2.b();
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
        ot1 ot1Var = this.r;
        if (ot1Var != null) {
            sb.append(ot1Var.getText());
        } else {
            un unVar = this.s;
            if (unVar != null) {
                sb.append(unVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, of6.M0(2131747500, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        p92 p92Var = this.e;
        int measuredHeight = (((currentActionBarHeight - p92Var.getMeasuredHeight()) - 2) / 2) + (this.L ? ol.m : 0);
        int M = ol.M(this.m0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.M + 1;
        int i6 = measuredHeight + 1;
        p92Var.layout(i5, i6, p92Var.getMeasuredWidth() + i5, p92Var.getMeasuredHeight() + i6);
        int i7 = this.M;
        int visibility = p92Var.getVisibility();
        boolean z2 = this.m0;
        int M2 = i7 + ol.M(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.N;
        tra traVar = (tra) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        ot1 ot1Var = this.h;
        if (visibility2 != 8) {
            ot1Var.layout(M2, (ol.M(1.66f) + measuredHeight) - ot1Var.getPaddingTop(), ot1Var.getMeasuredWidth() + M2, ot1Var.getPaddingBottom() + ((ol.M(1.66f) + (ot1Var.getTextHeight() + measuredHeight)) - ot1Var.getPaddingTop()));
            if (traVar != null) {
                traVar.layout(M2, ol.M(1.66f) + measuredHeight, traVar.getMeasuredWidth() + M2, ol.M(1.66f) + traVar.getTextHeight() + measuredHeight);
            }
        } else {
            ot1Var.layout(M2, (ol.M(11.0f) + measuredHeight) - ot1Var.getPaddingTop(), ot1Var.getMeasuredWidth() + M2, ot1Var.getPaddingBottom() + ((ol.M(11.0f) + (ot1Var.getTextHeight() + measuredHeight)) - ot1Var.getPaddingTop()));
            if (traVar != null) {
                traVar.layout(M2, ol.M(10.0f) + measuredHeight, traVar.getMeasuredWidth() + M2, ol.M(10.0f) + traVar.getTextHeight() + measuredHeight);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(ol.M(29.0f) + this.M, ol.M(27.33f) + measuredHeight, imageView.getMeasuredWidth() + ol.M(29.0f) + this.M, imageView.getMeasuredHeight() + ol.M(27.33f) + measuredHeight);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(ol.M(19.333f) + this.M, measuredHeight - ol.M(8.0f), imageView2.getMeasuredWidth() + ol.M(19.333f) + this.M, imageView2.getMeasuredHeight() + (measuredHeight - ol.M(8.0f)));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.layout(ol.M(28.0f) + this.M, ol.M(24.0f) + measuredHeight, imageView3.getMeasuredWidth() + ol.M(28.0f) + this.M, imageView3.getMeasuredHeight() + ol.M(24.0f) + measuredHeight);
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.layout(ol.M(28.0f) + this.M, ol.M(24.0f) + measuredHeight, imageView4.getMeasuredWidth() + ol.M(28.0f) + this.M, imageView4.getMeasuredHeight() + ol.M(24.0f) + measuredHeight);
        }
        ot1 ot1Var2 = this.r;
        if (ot1Var2 != null) {
            ot1Var2.layout(M2, M, ot1Var2.getMeasuredWidth() + M2, ot1Var2.getTextHeight() + M);
        } else {
            un unVar = this.s;
            if (unVar != null) {
                unVar.layout(M2, M, unVar.getMeasuredWidth() + M2, unVar.getTextHeight() + M);
            }
        }
        tra traVar2 = (tra) this.w.get();
        if (traVar2 != null) {
            traVar2.layout(M2, M, traVar2.getMeasuredWidth() + M2, traVar2.getTextHeight() + M);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        p92 p92Var = this.e;
        int M = size - ol.M((p92Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        p92Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(ol.M(32.0f), TLObject.FLAG_31);
        ot1 ot1Var = this.h;
        ot1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        un unVar = this.s;
        ot1 ot1Var2 = this.r;
        if (ot1Var2 != null) {
            ot1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_31));
        } else if (unVar != null) {
            unVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_31));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(ol.M(14.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(14.0f), TLObject.FLAG_30));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(ol.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(34.0f), TLObject.FLAG_30));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i3 = this.P;
        AtomicReference atomicReference = this.n;
        if (i3 != -1 && i3 != size && i3 > size) {
            this.Q = i3;
            View view = (tra) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            tra traVar = new tra(getContext());
            atomicReference.set(traVar);
            int i4 = wtb.A8;
            rtb rtbVar = this.e0;
            uub.W(traVar, i4, rtbVar);
            traVar.setTextSizePx(ol.M(this.m0 ? 17.5f : 18.0f));
            traVar.setGravity(3);
            traVar.setTypeface(ol.o());
            traVar.setLeftDrawableTopPadding(-ol.M(1.3f));
            traVar.i(ot1Var.getRightDrawable());
            traVar.j(ot1Var.getRightDrawable2());
            traVar.setRightDrawableOutside(ot1Var.getRightDrawableOutside());
            traVar.setLeftDrawable(ot1Var.getLeftDrawable());
            traVar.l(ot1Var.getText(), false);
            ViewPropertyAnimator duration = traVar.animate().alpha(0.0f).setDuration(350L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).withEndAction(new l92(this, (byte) 0)).start();
            addView(traVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (tra) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            tra traVar2 = new tra(getContext());
            atomicReference2.set(traVar2);
            int i5 = wtb.B8;
            uub.W(traVar2, i5, rtbVar);
            traVar2.setTag(Integer.valueOf(i5));
            traVar2.setTextSizePx(ol.M(this.m0 ? 13.5f : 14.0f));
            traVar2.setGravity(3);
            if (ot1Var2 != null) {
                traVar2.l(ot1Var2.getText(), false);
            } else if (unVar != null) {
                traVar2.l(unVar.getText(), false);
            }
            traVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).withEndAction(new l92(this, (byte) 1)).start();
            addView(traVar2);
            setClipChildren(false);
        }
        tra traVar3 = (tra) atomicReference.get();
        if (traVar3 != null) {
            traVar3.measure(np8.f((p92Var.getVisibility() == 0 ? 54 : 0) + 16, this.Q, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(24.0f), TLObject.FLAG_31));
        }
        this.P = size;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        t51 t51Var = this.i0;
        l92 l92Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            t51Var.c(true);
            ol.r(l92Var);
            ol.e3(l92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            t51Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            ol.r(l92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        oc0 oc0Var = this.J;
        oc0Var.p(chat);
        p92 p92Var = this.e;
        if (p92Var != null) {
            p92Var.g(chat, oc0Var);
            p92Var.setRoundRadius(ol.M(ne2.c0(chat) ? (chat == null || !yg7.s1(xgc.t0).O1().J(-chat.id)) ? 16.0f : 11.0f : 21.0f));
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
            ot1 ot1Var = this.r;
            if (ot1Var != null) {
                ot1Var.k(charSequence);
            } else {
                un unVar = this.s;
                if (unVar != null) {
                    unVar.setText(charSequence);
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

    @Override // otb
    public final void updateColors() {
        v7b v7bVar = this.O;
        rtb rtbVar = this.e0;
        if (v7bVar != null) {
            v7bVar.b(wtb.v0(wtb.pa, rtbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int v0 = wtb.v0(wtb.qi, rtbVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || v0 != this.y0) {
                this.y0 = v0;
                porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        bm bmVar = this.h0;
        if (bmVar != null) {
            bmVar.k(Integer.valueOf(wtb.v0(wtb.qi, rtbVar)));
        }
        bm bmVar2 = this.g0;
        if (bmVar2 != null) {
            bmVar2.k(Integer.valueOf(wtb.v0(wtb.qi, rtbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int v02 = wtb.v0(wtb.qi, rtbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || v02 != this.y0) {
                this.y0 = v02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int v03 = wtb.v0(wtb.ri, rtbVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || v03 != this.z0) {
                this.z0 = v03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        ot1 ot1Var = this.h;
        if (ot1Var != null) {
            try {
                if (ot1Var.getRightDrawable2() instanceof hz9) {
                    hz9 hz9Var = (hz9) ot1Var.getRightDrawable2();
                    hz9Var.b(wtb.v0(hz9Var.f == 2 ? wtb.p7 : wtb.B8, rtbVar));
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
        invalidate();
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void f() {
    }

    @Override // sa4
    public final void G(float f, int i) {
    }
}
