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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class u92 extends FrameLayout implements kc4, uv7, tie {
    public PorterDuffColorFilter A0;
    public int B0;
    public int C0;
    public a D0;
    public final ImageView H;
    public final ImageView I;
    public final xne J;
    public final yv1 K;
    public final eab[] L;
    public final sd0 M;
    public final int N;
    public boolean O;
    public int P;
    public int Q;
    public eab R;
    public int S;
    public int T;
    public AnimatorSet U;
    public final boolean[] V;
    public final boolean[] W;
    public final fo0 a;
    public final boolean a0;
    public boolean b;
    public int b0;
    public Integer c;
    public int c0;
    public final byte d;
    public CharSequence d0;
    public final r92 e;
    public int e0;
    public final boolean f;
    public Integer f0;
    public final nqa g0;
    public final pt1 h;
    public final wie h0;
    public boolean i0;
    public final an j0;
    public final an k0;
    public final l61 l0;
    public final n92 m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final pt1 r;
    public boolean r0;
    public final vo s;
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
    public u92(Context context, e eVar, boolean z, wie wieVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        tub tubVar;
        int i3;
        eab[] eabVarArr;
        int i4;
        h63 h63Var = h63.h;
        this.a = new fo0(0, this, h63Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        eab[] eabVarArr2 = new eab[6];
        this.L = eabVarArr2;
        this.M = new sd0((wie) null);
        this.N = b6f.w0;
        this.O = true;
        this.P = nm.M(8.0f);
        this.Q = 0;
        this.S = -1;
        this.T = -1;
        this.V = new boolean[1];
        this.W = new boolean[1];
        this.b0 = -1;
        this.e0 = -1;
        this.i0 = false;
        this.l0 = new l61(this);
        this.m0 = new n92(this, (byte) 2);
        this.r0 = false;
        this.s0 = false;
        this.t0 = null;
        this.u0 = null;
        this.h0 = wieVar;
        boolean z3 = eVar instanceof yv1;
        if (z3) {
            this.K = (yv1) eVar;
        }
        yv1 yv1Var = this.K;
        boolean z4 = yv1Var != null && ((i4 = yv1Var.k4) == 0 || i4 == 8) && !n6f.B(yv1Var.i()) && (this.K.i() == null || this.K.i().id != 489000);
        r92 r92Var = new r92(this, context, eVar, z4, wieVar);
        this.e = r92Var;
        if (z3 || (eVar instanceof uue)) {
            yv1 yv1Var2 = this.K;
            if (yv1Var2 == null || ((i = yv1Var2.k4) != 5 && i != 9 && i != 6 && i != 8 && !n6f.w(yv1Var2.f))) {
                this.g0 = new nqa(eVar);
            }
            yv1 yv1Var3 = this.K;
            if (yv1Var3 != null) {
                if (yv1Var3.u8()) {
                    yv1 yv1Var4 = this.K;
                    if (yv1Var4.q4 != null) {
                    }
                    z2 = true;
                    this.f = z2;
                    if (z2) {
                        r92Var.setVisibility(8);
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
        r92Var.setContentDescription(ki6.M0(2131754793, null));
        r92Var.setRoundRadius(nm.M(21.0f));
        addView(r92Var);
        if (z4) {
            yv1 yv1Var5 = this.K;
            tub tubVar2 = yv1Var5 != null ? yv1Var5.e : null;
            if (tubVar2 != null && tubVar2.linked_community_id != 0) {
                cxh.b(r92Var, 0.05f, 1.2f);
            }
            final byte b = 0;
            r92Var.setOnClickListener(new View.OnClickListener(this) { // from class: p92
                public final /* synthetic */ u92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    u92 u92Var = this.b;
                    switch (b2) {
                        case 0:
                            if (!u92Var.d()) {
                                u92Var.e(true, false);
                                break;
                            }
                            break;
                        default:
                            u92Var.e(false, false);
                            break;
                    }
                }
            });
        }
        pt1 pt1Var = new pt1(context, atomicReference);
        this.h = pt1Var;
        pt1Var.setEllipsizeByGradient(true);
        cke.W(pt1Var, aje.u8, wieVar);
        pt1Var.setTextSize(18);
        pt1Var.setGravity(3);
        pt1Var.setTypeface(nm.o());
        pt1Var.setLeftDrawableTopPadding(-nm.M(1.3f));
        pt1Var.setCanHideRightDrawable(false);
        pt1Var.setRightDrawableOutside(true);
        pt1Var.setPadding(0, nm.M(6.0f), 0, nm.M(12.0f));
        addView(pt1Var);
        if (o()) {
            vo voVar = new vo(context, true, true, true);
            this.s = voVar;
            voVar.b(0.3f, 320L, h63Var);
            voVar.setEllipsizeByGradient(true);
            int i6 = aje.v8;
            cke.U(voVar, i6, wieVar);
            voVar.setTag(Integer.valueOf(i6));
            voVar.setTextSize(nm.M(14.0f));
            voVar.setGravity(3);
            voVar.setPadding(0, 0, nm.M(10.0f), 0);
            voVar.setTranslationY(-nm.M(1.0f));
            addView(voVar);
        } else {
            pt1 pt1Var2 = new pt1(context, atomicReference2);
            this.r = pt1Var2;
            pt1Var2.setEllipsizeByGradient(true);
            int i7 = aje.v8;
            cke.W(pt1Var2, i7, wieVar);
            pt1Var2.setTag(Integer.valueOf(i7));
            pt1Var2.setTextSize(14);
            pt1Var2.setGravity(3);
            pt1Var2.setPadding(0, 0, nm.M(10.0f), 0);
            addView(pt1Var2);
        }
        if (this.K != null) {
            ImageView imageView = new ImageView(context);
            this.y = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setVisibility(8);
            imageView.setImageDrawable(new um0());
            addView(imageView);
            ImageView imageView2 = new ImageView(context);
            this.x = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setVisibility(8);
            xne xneVar = new xne(context, wieVar);
            this.J = xneVar;
            imageView2.setImageDrawable(xneVar);
            xneVar.k = true;
            xneVar.b.setColor(0);
            addView(imageView2);
            this.a0 = z;
            imageView2.setOnClickListener(new gd1((Object) this, (Object) wieVar, (byte) 13));
            if (z) {
                imageView2.setContentDescription(ki6.M0(2131745065, null));
            } else {
                imageView2.setContentDescription(ki6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.H = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            cke.s(imageView3, aje.m8, wieVar, PorterDuff.Mode.SRC_IN);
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
        yv1 yv1Var6 = this.K;
        if (yv1Var6 != null && ((i2 = yv1Var6.k4) == 0 || i2 == 8 || i2 == 3)) {
            if (yv1Var6.u8()) {
                yv1 yv1Var7 = this.K;
                if (!yv1Var7.B4) {
                }
            }
            if (!n6f.B(this.K.i()) && (this.K.i() == null || this.K.i().id != 489000)) {
                r7 = 1;
                final char c = 1 == true ? 1 : 0;
                setOnClickListener(new View.OnClickListener(this) { // from class: p92
                    public final /* synthetic */ u92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = c;
                        u92 u92Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!u92Var.d()) {
                                    u92Var.e(true, false);
                                    break;
                                }
                                break;
                            default:
                                u92Var.e(false, false);
                                break;
                        }
                    }
                });
                tubVar = this.K.e;
                eabVarArr2[0] = new b3f(r7);
                eabVarArr2[r7] = new bj2(r7);
                eabVarArr2[2] = new hga(r7);
                eabVarArr2[3] = new bp8(wieVar, false);
                eabVarArr2[4] = new bv9(r7);
                eabVarArr2[5] = new bj2();
                i3 = 0;
                while (true) {
                    eabVarArr = this.L;
                    if (i3 < eabVarArr.length) {
                        break;
                    }
                    eabVarArr[i3].c(tubVar != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            tubVar = this.K.e;
            eabVarArr2[0] = new b3f(r7);
            eabVarArr2[r7] = new bj2(r7);
            eabVarArr2[2] = new hga(r7);
            eabVarArr2[3] = new bp8(wieVar, false);
            eabVarArr2[4] = new bv9(r7);
            eabVarArr2[5] = new bj2();
            i3 = 0;
            while (true) {
                eabVarArr = this.L;
                if (i3 < eabVarArr.length) {
                }
                eabVarArr[i3].c(tubVar != null ? r7 : false);
                i3++;
            }
        }
        this.j0 = new an(nm.M(24.0f), this.h);
        this.k0 = new an(nm.M(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        yv1 yv1Var = this.K;
        pt1 pt1Var = this.r;
        if (pt1Var != null) {
            int i = 0;
            eab[] eabVarArr = this.L;
            if (!z) {
                this.R = null;
                pt1Var.setLeftDrawable((Drawable) null);
                pt1Var.g(null, null);
                while (i < eabVarArr.length) {
                    eab eabVar = eabVarArr[i];
                    if (eabVar != null) {
                        eabVar.e();
                    }
                    i++;
                }
                return;
            }
            try {
                int intValue = gj7.w1(this.N).H1(yv1Var.a(), yv1Var.w4).intValue();
                eab eabVar2 = eabVarArr[intValue];
                if (eabVar2 != null) {
                    wie wieVar = this.h0;
                    if (intValue == 5) {
                        pt1Var.g(eabVar2, "**oo**");
                        eabVarArr[intValue].b(aje.u0(aje.ja, wieVar));
                        pt1Var.setLeftDrawable((Drawable) null);
                    } else {
                        pt1Var.g(null, null);
                        eabVarArr[intValue].b(aje.u0(aje.ja, wieVar));
                        pt1Var.setLeftDrawable(eabVarArr[intValue]);
                    }
                    this.R = eabVarArr[intValue];
                    while (i < eabVarArr.length) {
                        eab eabVar3 = eabVarArr[i];
                        if (eabVar3 != null) {
                            if (i == intValue) {
                                eabVar3.d();
                            } else {
                                eabVar3.e();
                            }
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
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
        qzc qzcVar;
        int M;
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            qzc i = yv1Var.i();
            tub tubVar = yv1Var.e;
            if (yv1Var.k4 == 3) {
                long o7 = yv1Var.o7();
                if (o7 >= 0) {
                    qzcVar = yv1Var.getMessagesController().b2(Long.valueOf(o7));
                    tubVar = null;
                } else {
                    tubVar = yv1Var.getMessagesController().O0(Long.valueOf(-o7));
                    qzcVar = null;
                }
            } else {
                qzcVar = i;
            }
            sd0 sd0Var = this.M;
            r92 r92Var = this.e;
            if (qzcVar == null) {
                if (!pe2.p0(tubVar)) {
                    if (tubVar != null) {
                        sd0Var.p = 1.0f;
                        sd0Var.o(tubVar);
                        if (r92Var != null) {
                            r92Var.setAnimatedEmojiDrawable(null);
                            r92Var.g(tubVar, sd0Var);
                            if (tubVar.forum) {
                                M = nm.M(gj7.w1(b6f.w0).S1().J(-tubVar.id) ? 11.0f : 16.0f);
                            } else {
                                M = nm.M(21.0f);
                            }
                            r92Var.setRoundRadius(M);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long b = yv1Var.b();
                int i2 = this.N;
                if (!pe2.A(i2, tubVar, 24) || b == 0) {
                    r92Var.setAnimatedEmojiDrawable(null);
                    kt4.n(i2, tubVar, sd0Var, r92Var);
                } else if (b > 0) {
                    qzc b2 = yv1Var.getMessagesController().b2(Long.valueOf(b));
                    sd0Var.p(b2);
                    r92Var.setAnimatedEmojiDrawable(null);
                    r92Var.g(b2, sd0Var);
                } else {
                    tub O0 = yv1Var.getMessagesController().O0(Long.valueOf(-b));
                    sd0Var.o(O0);
                    r92Var.setAnimatedEmojiDrawable(null);
                    r92Var.g(O0, sd0Var);
                }
                r92Var.setRoundRadius(nm.M(21.0f));
                return;
            }
            sd0Var.p(qzcVar);
            if (n6f.B(qzcVar)) {
                sd0Var.p = 0.8f;
                sd0Var.f(12);
                if (r92Var != null) {
                    r92Var.setAnimatedEmojiDrawable(null);
                    r92Var.m(null, null, sd0Var, qzcVar);
                    return;
                }
                return;
            }
            if (n6f.u(qzcVar)) {
                sd0Var.p = 0.8f;
                sd0Var.f(21);
                if (r92Var != null) {
                    r92Var.setAnimatedEmojiDrawable(null);
                    r92Var.m(null, null, sd0Var, qzcVar);
                    return;
                }
                return;
            }
            if (n6f.D(qzcVar) && yv1Var.k4 == 3) {
                sd0Var.p = 0.8f;
                sd0Var.f(22);
                if (r92Var != null) {
                    r92Var.setAnimatedEmojiDrawable(null);
                    r92Var.m(null, null, sd0Var, qzcVar);
                    return;
                }
                return;
            }
            if (!n6f.D(qzcVar)) {
                sd0Var.p = 1.0f;
                if (r92Var != null) {
                    r92Var.setAnimatedEmojiDrawable(null);
                    r92Var.a.T(qzcVar, sd0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            sd0Var.p = 0.8f;
            sd0Var.f(1);
            if (r92Var != null) {
                r92Var.setAnimatedEmojiDrawable(null);
                r92Var.m(null, null, sd0Var, qzcVar);
            }
        }
    }

    public final an c(long j) {
        if (j == 0) {
            return null;
        }
        an anVar = this.k0;
        anVar.j(j, false);
        anVar.k(Integer.valueOf(aje.u0(aje.ii, this.h0)));
        int M = nm.M(1.0f);
        anVar.M = 0;
        anVar.N = M;
        return anVar;
    }

    public boolean d() {
        return false;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.N).getConnectionState();
            if (this.c0 != connectionState) {
                this.c0 = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != yv7.r4) {
            if (i == yv7.m3) {
                n(true);
            }
        } else {
            pt1 pt1Var = this.h;
            if (pt1Var != null) {
                pt1Var.invalidate();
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
                RectF rectF = nm.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-nm.M(3.0f), -nm.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z2) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - nm.O(0.33f), imageView.getScaleX() * nm.O(12.0f), aje.ym);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * nm.O(7.66f), aje.ym);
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
        yv1 yv1Var;
        tub tubVar;
        ImageReceiver imageReceiver;
        String str;
        xt5 z4;
        long j;
        a12 a12Var;
        Drawable s;
        qzc b2;
        r92 r92Var = this.e;
        if (z) {
            if (!nm.S1()) {
                Point point = nm.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            yv1Var = this.K;
            qzc i = yv1Var.i();
            tubVar = yv1Var.e;
            boolean z5 = tubVar == null && tubVar.monoforum;
            if (tubVar != null && tubVar.monoforum) {
                tubVar = yv1Var.getMessagesController().O0(Long.valueOf(tubVar.linked_monoforum_id));
                if (tubVar != null) {
                    return;
                }
                if (yv1Var.t7() != 0 && (b2 = yv1Var.getMessagesController().b2(Long.valueOf(yv1Var.t7()))) != null) {
                    tubVar = null;
                    i = b2;
                }
            }
            imageReceiver = r92Var.getImageReceiver();
            str = imageReceiver.U;
            z4 = xt5.z();
            if (str != null && !z4.F(str, false)) {
                s = imageReceiver.s();
                if ((s instanceof BitmapDrawable) && !(s instanceof rn)) {
                    z4.L((BitmapDrawable) s, str, false);
                }
            }
            if (!yv1Var.z4) {
                if (tubVar != null) {
                    yv1Var.presentFragment(ProfileActivity.m3(-tubVar.id), z2);
                    return;
                }
                return;
            }
            nqa nqaVar = this.g0;
            if (i == null) {
                boolean z6 = z3;
                if (tubVar != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tubVar.id);
                    if (yv1Var.k4 == 3) {
                        bundle.putLong("topic_id", yv1Var.o7());
                    } else if (yv1Var.B4) {
                        bundle.putLong("topic_id", yv1Var.q4.j1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, nqaVar);
                    if (!z5) {
                        profileActivity.O3(yv1Var.y8);
                    }
                    profileActivity.V3(z6 ? 2 : 1);
                    yv1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (i.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (n6f.D(i)) {
                    e eVar = nqaVar.x;
                    int[] iArr = nqaVar.c;
                    int i2 = 0;
                    while (true) {
                        if (i2 < iArr.length) {
                            if (iArr[i2] > 0) {
                                break;
                            } else {
                                i2++;
                            }
                        } else if (!nqaVar.f && (eVar == null || nqaVar.r != eVar.getUserConfig().e() || nqaVar.s != 0 || !eVar.getMessagesController().J1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", yv1Var.a());
                    if (yv1Var.k4 == 3) {
                        bundle2.putLong("topic_id", yv1Var.o7());
                    }
                    zs6 zs6Var = new zs6(bundle2, nqaVar);
                    zs6Var.c = yv1Var.y8;
                    yv1Var.presentFragment(zs6Var, z2);
                    return;
                }
                if (yv1Var.k4 != 0 || z5 || n6f.w(i)) {
                    j = 0;
                } else {
                    j = 0;
                    kt0 n0 = kt0.n0(yv1Var.getCurrentAccount(), i.id);
                    if (n0 != null) {
                        yv1Var.presentFragment(n0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (yv1Var.k4 == 3) {
                    long o7 = yv1Var.o7();
                    bundle2.putBoolean("saved", true);
                    if (o7 >= j) {
                        bundle2.putLong("user_id", o7);
                    } else {
                        bundle2.putLong("chat_id", -o7);
                    }
                } else {
                    bundle2.putLong("user_id", i.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", yv1Var.a());
                    }
                }
                if (n6f.w(i)) {
                    bundle2.putLong("topic_id", yv1Var.b());
                }
                k7 k7Var = yv1Var.d2;
                bundle2.putBoolean("reportSpam", (k7Var == null || (a12Var = yv1Var.f1) == null || !a12Var.d(k7Var) || yv1Var.g2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", aje.u0(aje.m8, this.h0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, nqaVar);
                if (!z5) {
                    profileActivity2.W3(yv1Var.z8, yv1Var.A8, yv1Var.B8);
                }
                profileActivity2.V3(z7 ? 2 : 1);
                yv1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        yv1Var = this.K;
        qzc i3 = yv1Var.i();
        tubVar = yv1Var.e;
        if (tubVar == null) {
        }
        if (tubVar != null) {
            tubVar = yv1Var.getMessagesController().O0(Long.valueOf(tubVar.linked_monoforum_id));
            if (tubVar != null) {
            }
        }
        imageReceiver = r92Var.getImageReceiver();
        str = imageReceiver.U;
        z4 = xt5.z();
        if (str != null) {
            s = imageReceiver.s();
            if (s instanceof BitmapDrawable) {
                z4.L((BitmapDrawable) s, str, false);
            }
        }
        if (!yv1Var.z4) {
        }
    }

    public final void g(int i, boolean z) {
        xne xneVar = this.J;
        if (xneVar != null) {
            boolean z2 = this.q0;
            if (i != 0 || this.a0) {
                fo0 fo0Var = this.a;
                if (z2) {
                    fo0Var.a(false, z);
                } else {
                    fo0Var.a(true, z);
                    xneVar.b(i);
                }
            }
        }
    }

    public cg0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.e0;
    }

    public int getLeftPadding() {
        return this.P;
    }

    public nqa getSharedMediaPreloader() {
        return this.g0;
    }

    public TextPaint getSubtitlePaint() {
        pt1 pt1Var = this.r;
        return pt1Var != null ? pt1Var.getTextPaint() : this.s.getPaint();
    }

    public View getSubtitleTextView() {
        pt1 pt1Var = this.r;
        if (pt1Var != null) {
            return pt1Var;
        }
        vo voVar = this.s;
        if (voVar != null) {
            return voVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public hua getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        pt1 pt1Var = this.h;
        float max = pt1Var != null ? Math.max(0.0f, pt1Var.getExactWidthIncludeDrawables()) : 0.0f;
        pt1 pt1Var2 = this.r;
        if (pt1Var2 != null) {
            max = Math.max(max, pt1Var2.getExactWidthIncludeDrawables());
        }
        r92 r92Var = this.e;
        return (int) (max + ((r92Var == null || r92Var.getVisibility() != 0) ? nm.M(34.0f) : nm.M(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        if (charSequence != null) {
            charSequence = nz3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.s0 = false;
        if (z || z2 || z3) {
            this.s0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof e2a) || ((e2a) this.h.getRightDrawable2()).f != i) {
                e2a e2aVar = new e2a(i);
                e2aVar.b(aje.u0(i == 2 ? aje.j7 : aje.v8, this.h0));
                this.h.j(e2aVar);
                this.u0 = ki6.M0(i == 2 ? 2131744799 : 2131745424, null);
                this.r0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.w0 = mutate;
            int i2 = aje.ii;
            wie wieVar = this.h0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            cke.x(this, mutate, i2, wieVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.x0 = mutate2;
            cke.x(this, mutate2, aje.ji, this.h0, mode);
            this.h.j(new vo2(this.w0, this.x0));
            this.r0 = true;
            this.u0 = ki6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof e2a) {
            this.h.j(null);
            this.r0 = false;
            this.u0 = null;
        }
        if (z5 || fj3.f(emojiStatus) != 0) {
            if ((this.h.getRightDrawable() instanceof bn) && (((bn) this.h.getRightDrawable()).a instanceof cn)) {
                ((cn) ((bn) this.h.getRightDrawable()).a).o(this.h);
            }
            if (fj3.f(emojiStatus) != 0) {
                this.j0.j(fj3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.v0 = mutate3;
                cke.x(this, mutate3, aje.ii, this.h0, PorterDuff.Mode.MULTIPLY);
                this.j0.g(this.v0, z6);
            } else {
                this.j0.g(null, z6);
            }
            this.j0.k(Integer.valueOf(aje.u0(aje.ii, this.h0)));
            this.h.i(this.j0);
            this.r0 = false;
            this.t0 = ki6.M0(2131754797, null);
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
        pt1 pt1Var = this.h;
        cke.q(pt1Var);
        pt1 pt1Var2 = this.r;
        cke.q(pt1Var2);
        pt1Var.setTextColor(i);
        pt1Var2.setTextColor(i2);
        pt1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        pt1 pt1Var = this.h;
        pt1Var.setLeftDrawable(drawable);
        if (!this.r0 && !this.s0) {
            if (drawable2 != null) {
                this.u0 = ki6.M0(2131747466, null);
            } else {
                this.u0 = null;
            }
            pt1Var.j(drawable2);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void k(qzc qzcVar, boolean z) {
        sd0 sd0Var = this.M;
        sd0Var.p(qzcVar);
        boolean B = n6f.B(qzcVar);
        r92 r92Var = this.e;
        if (B) {
            sd0Var.f(12);
            sd0Var.p = 0.8f;
            if (r92Var != null) {
                r92Var.m(null, null, sd0Var, qzcVar);
                return;
            }
            return;
        }
        if (n6f.u(qzcVar)) {
            sd0Var.f(21);
            sd0Var.p = 0.8f;
            if (r92Var != null) {
                r92Var.m(null, null, sd0Var, qzcVar);
                return;
            }
            return;
        }
        if (!n6f.D(qzcVar) || z) {
            sd0Var.p = 1.0f;
            if (r92Var != null) {
                r92Var.g(qzcVar, sd0Var);
                return;
            }
            return;
        }
        sd0Var.f(1);
        sd0Var.p = 0.8f;
        if (r92Var != null) {
            r92Var.m(null, null, sd0Var, qzcVar);
        }
    }

    public final void l() {
        int i = this.c0;
        String M0 = i == 2 ? ki6.M0(2131742657, null) : i == 1 ? ki6.M0(2131751732, null) : i == 5 ? ki6.M0(2131743259, null) : i == 4 ? ki6.M0(2131751730, null) : null;
        wie wieVar = this.h0;
        vo voVar = this.s;
        pt1 pt1Var = this.r;
        if (M0 == null) {
            CharSequence charSequence = this.d0;
            if (charSequence != null) {
                if (pt1Var != null) {
                    pt1Var.k(charSequence);
                    this.d0 = null;
                    Integer num = this.f0;
                    if (num != null) {
                        pt1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.e0;
                        if (i2 >= 0) {
                            cke.W(pt1Var, i2, wieVar);
                            pt1Var.setTag(Integer.valueOf(this.e0));
                        }
                    }
                } else if (voVar != null) {
                    voVar.c(charSequence, !ki6.a0, true);
                    this.d0 = null;
                    Integer num2 = this.f0;
                    if (num2 != null) {
                        voVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.e0;
                        if (i3 >= 0) {
                            cke.U(voVar, i3, wieVar);
                            voVar.setTag(Integer.valueOf(this.e0));
                        }
                    }
                }
            }
        } else if (pt1Var != null) {
            if (this.d0 == null) {
                this.d0 = pt1Var.getText();
            }
            pt1Var.k(M0);
            Integer num3 = this.f0;
            if (num3 != null) {
                pt1Var.setTextColor(num3.intValue());
            } else {
                int i4 = aje.v8;
                cke.W(pt1Var, i4, wieVar);
                pt1Var.setTag(Integer.valueOf(i4));
            }
        } else if (voVar != null) {
            if (this.d0 == null) {
                this.d0 = voVar.getText();
            }
            voVar.c(M0, !ki6.a0, true);
            Integer num4 = this.f0;
            if (num4 != null) {
                voVar.setTextColor(num4.intValue());
            } else {
                int i5 = aje.v8;
                cke.U(voVar, i5, wieVar);
                voVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void m() {
        n0d n0dVar;
        boolean z;
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            this.b0 = 0;
            vub vubVar = yv1Var.y8;
            if (vubVar != null) {
                int i = this.N;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (!(vubVar instanceof qvb) && (!((z = vubVar instanceof wub)) || vubVar.participants_count > 200 || vubVar.participants == null)) {
                    if (!z || vubVar.participants_count <= 200) {
                        return;
                    }
                    this.b0 = vubVar.online_count;
                    return;
                }
                for (int i2 = 0; i2 < vubVar.participants.participants.size(); i2++) {
                    qzc b2 = gj7.w1(i).b2(Long.valueOf(vubVar.participants.participants.get(i2).user_id));
                    if (b2 != null && (n0dVar = b2.status) != null && ((n0dVar.expires > currentTime || b2.id == b6f.h(i).e()) && b2.status.expires > 10000)) {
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
        lwb lwbVar;
        int i2;
        String S;
        int i3;
        int i4;
        int i5;
        ArrayList m;
        int i6;
        wie wieVar = this.h0;
        boolean[] zArr = this.V;
        vo voVar = this.s;
        pt1 pt1Var = this.r;
        pt1 pt1Var2 = this.h;
        int i7 = this.N;
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            if (yv1Var.k4 == 6) {
                String str = yv1Var.i4.link;
                i61[] i61VarArr = i61.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            qzc i8 = yv1Var.i();
            tub tubVar = yv1Var.e;
            boolean z4 = n6f.D(i8) && yv1Var.k4 == 0 && yv1Var.getMessagesController().J1().c() >= 3 && (this.y0 || gj7.g1().getInt("savedmsgschatshint", 0) < 3);
            if (((n6f.D(i8) && !z4) || n6f.B(i8) || ((i8 != null && i8.id == 489000) || ((i = yv1Var.k4) != 0 && i != 8))) && yv1Var.k4 != 3) {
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
                    gj7.g1().edit().putInt("savedmsgschatshint", gj7.g1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.y0 = true;
                }
            }
            CharSequence G1 = gj7.w1(i7).G1(yv1Var.a(), yv1Var.w4, false);
            CharSequence charSequence = "";
            if (G1 != null) {
                G1 = TextUtils.replace(G1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (G1 != null && G1.length() != 0 && (!pe2.T(tubVar) || tubVar.megagroup)) {
                if (yv1Var.u8() && pt1Var2.getTag() != null) {
                    pt1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.U;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.U = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(pt1Var2, (Property<pt1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 1.0f));
                        this.U.addListener(new t92(this, (byte) 1));
                        this.U.setDuration(180L);
                        this.U.start();
                    } else {
                        pt1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer H1 = gj7.w1(i7).H1(yv1Var.a(), yv1Var.w4);
                charSequence = (H1 == null || H1.intValue() != 5) ? G1 : nz3.m(G1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (yv1Var.u8() && !yv1Var.B4) {
                    if (pt1Var2.getTag() == null) {
                        pt1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.U;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.U = null;
                        }
                        if (!z) {
                            pt1Var2.setTranslationY(nm.M(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.U = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(pt1Var2, (Property<pt1, Float>) property2, nm.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.U.addListener(new t92(this, (byte) 0));
                            this.U.setDuration(180L);
                            this.U.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i9 = yv1Var.k4;
                if (i9 != 8) {
                    if (i9 == 3) {
                        s1a J1 = yv1Var.getMessagesController().J1();
                        long o7 = yv1Var.o7();
                        ArrayList arrayList = J1.j;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            r1a r1aVar = (r1a) arrayList.get(i10);
                            if (r1aVar.a == o7) {
                                i5 = r1aVar.e;
                                break;
                            }
                            i10++;
                        }
                        charSequence = ki6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (yv1Var.B4 && tubVar != null) {
                            TLRPC.TL_forumTopic g = gj7.w1(i7).m4.g(tubVar.id, yv1Var.b());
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
                                G = ki6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = tubVar.title;
                                G = ki6.a0(null, null, 2131743461, objArr2);
                            }
                        } else if (tubVar != null) {
                            vub vubVar = yv1Var.y8;
                            int i11 = this.b0;
                            if (pe2.T(tubVar)) {
                                if (vubVar == null || (i2 = vubVar.participants_count) == 0) {
                                    G = tubVar.megagroup ? vubVar == null ? ki6.M0(2131748418, null).toLowerCase() : tubVar.has_geo ? ki6.M0(2131748281, null).toLowerCase() : pe2.t0(tubVar) ? ki6.M0(2131748277, null).toLowerCase() : ki6.M0(2131748280, null).toLowerCase() : pe2.t0(tubVar) ? ki6.M0(2131752247, null).toLowerCase() : ki6.M0(2131752258, null).toLowerCase();
                                } else if (tubVar.megagroup) {
                                    G = i11 > 1 ? ss6.o(ki6.G(i2, "Members", new Object[0]), ", ", ki6.G(Math.min(i11, vubVar.participants_count), "OnlineCount", new Object[0])) : ki6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean E1 = nm.E1();
                                    int i12 = vubVar.participants_count;
                                    if (E1) {
                                        iArr[0] = i12;
                                        S = String.valueOf(i12);
                                    } else {
                                        S = ki6.S(iArr, i12);
                                    }
                                    G = tubVar.megagroup ? ki6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : ki6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (pe2.k0(tubVar)) {
                                G = ki6.M0(2131742175, null);
                            } else if (pe2.l0(tubVar)) {
                                G = ki6.M0(2131742181, null);
                            } else {
                                int i13 = tubVar.participants_count;
                                if (vubVar != null && (lwbVar = vubVar.participants) != null) {
                                    i13 = lwbVar.participants.size();
                                }
                                G = (i11 <= 1 || i13 == 0) ? ki6.G(i13, "Members", new Object[0]) : ss6.o(ki6.G(i13, "Members", new Object[0]), ", ", ki6.G(i11, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (i8 != null) {
                                qzc b2 = gj7.w1(i7).b2(Long.valueOf(i8.id));
                                if (b2 != null) {
                                    i8 = b2;
                                }
                                if (!n6f.B(i8)) {
                                    long j = i8.id;
                                    if (j != 489000) {
                                        if (j == b6f.h(i7).e()) {
                                            charSequence = z5 ? nm.I2(ki6.M0(2131745454, null), false) : ki6.M0(2131752112, null);
                                        } else {
                                            long j2 = i8.id;
                                            if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                                z2 = false;
                                                charSequence = ki6.M0(2131745117, null);
                                            } else if (gj7.O2(i8)) {
                                                charSequence = ki6.M0(2131743774, null);
                                            } else if (i8.bot) {
                                                int i14 = i8.bot_active_users;
                                                charSequence = i14 != 0 ? ki6.H(',', "BotUsers", i14) : n6f.e(i8);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = ki6.d0(i7, i8, zArr, this.i0 ? this.W : null);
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
                } else if (yv1Var.m4) {
                    charSequence = ki6.M0(2131752143, null);
                    z3 = false;
                } else {
                    if (yv1Var.b() == 0) {
                        tte tteVar = yv1Var.getMessagesController().m4;
                        long j3 = -yv1Var.a();
                        int size = (!tteVar.f(j3) || (m = tteVar.m(j3)) == null) ? 0 : m.size();
                        G = size > 0 ? ki6.H(',', "Chats", size) : ki6.M0(2131752143, null);
                    } else {
                        TLRPC.TL_forumTopic g2 = gj7.w1(i7).m4.g(tubVar.id, yv1Var.b());
                        int i15 = g2 != null ? g2.totalMessagesCount : 0;
                        G = i15 > 0 ? ki6.G(i15, "messages", Integer.valueOf(i15)) : ki6.a0(null, null, 2131743461, kt4.i(i7, tubVar, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.e0 = z3 ? aje.ja : aje.v8;
            if (this.d0 != null) {
                this.d0 = charSequence;
            } else if (pt1Var != null) {
                pt1Var.k(charSequence);
                Integer num = this.f0;
                if (num == null) {
                    cke.W(pt1Var, this.e0, wieVar);
                    pt1Var.setTag(Integer.valueOf(this.e0));
                } else {
                    pt1Var.setTextColor(num.intValue());
                }
            } else {
                voVar.c(charSequence, z, true);
                Integer num2 = this.f0;
                if (num2 == null) {
                    cke.U(voVar, this.e0, wieVar);
                    voVar.setTag(Integer.valueOf(this.e0));
                } else {
                    voVar.setTextColor(num2.intValue());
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
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            int i = this.N;
            yv7.f(i).b(this, yv7.V1);
            yv7.e().b(this, yv7.r4);
            if (yv1Var.k4 == 3) {
                yv7.f(i).b(this, yv7.m3);
            }
            this.c0 = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        an anVar = this.j0;
        if (anVar != null) {
            anVar.a();
        }
        an anVar2 = this.k0;
        if (anVar2 != null) {
            anVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            int i = this.N;
            yv7.f(i).n(this, yv7.V1);
            yv7.e().n(this, yv7.r4);
            if (yv1Var.k4 == 3) {
                yv7.f(i).n(this, yv7.m3);
            }
        }
        an anVar = this.j0;
        if (anVar != null) {
            anVar.b();
        }
        an anVar2 = this.k0;
        if (anVar2 != null) {
            anVar2.b();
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
        pt1 pt1Var = this.r;
        if (pt1Var != null) {
            sb.append(pt1Var.getText());
        } else {
            vo voVar = this.s;
            if (voVar != null) {
                sb.append(voVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ki6.M0(2131747351, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        r92 r92Var = this.e;
        int measuredHeight = (((currentActionBarHeight - r92Var.getMeasuredHeight()) - 2) / 2) + (this.O ? nm.m : 0);
        int M = nm.M(this.p0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.P + 1;
        int i6 = measuredHeight + 1;
        r92Var.layout(i5, i6, r92Var.getMeasuredWidth() + i5, r92Var.getMeasuredHeight() + i6);
        int i7 = this.P;
        int visibility = r92Var.getVisibility();
        boolean z2 = this.p0;
        int M2 = i7 + nm.M(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.Q;
        hua huaVar = (hua) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        pt1 pt1Var = this.h;
        if (visibility2 != 8) {
            pt1Var.layout(M2, (nm.M(1.66f) + measuredHeight) - pt1Var.getPaddingTop(), pt1Var.getMeasuredWidth() + M2, pt1Var.getPaddingBottom() + ((nm.M(1.66f) + (pt1Var.getTextHeight() + measuredHeight)) - pt1Var.getPaddingTop()));
            if (huaVar != null) {
                huaVar.layout(M2, nm.M(1.66f) + measuredHeight, huaVar.getMeasuredWidth() + M2, nm.M(1.66f) + huaVar.getTextHeight() + measuredHeight);
            }
        } else {
            pt1Var.layout(M2, (nm.M(11.0f) + measuredHeight) - pt1Var.getPaddingTop(), pt1Var.getMeasuredWidth() + M2, pt1Var.getPaddingBottom() + ((nm.M(11.0f) + (pt1Var.getTextHeight() + measuredHeight)) - pt1Var.getPaddingTop()));
            if (huaVar != null) {
                huaVar.layout(M2, nm.M(10.0f) + measuredHeight, huaVar.getMeasuredWidth() + M2, nm.M(10.0f) + huaVar.getTextHeight() + measuredHeight);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(nm.M(29.0f) + this.P, nm.M(27.33f) + measuredHeight, imageView.getMeasuredWidth() + nm.M(29.0f) + this.P, imageView.getMeasuredHeight() + nm.M(27.33f) + measuredHeight);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(nm.M(19.333f) + this.P, measuredHeight - nm.M(8.0f), imageView2.getMeasuredWidth() + nm.M(19.333f) + this.P, imageView2.getMeasuredHeight() + (measuredHeight - nm.M(8.0f)));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.layout(nm.M(28.0f) + this.P, nm.M(24.0f) + measuredHeight, imageView3.getMeasuredWidth() + nm.M(28.0f) + this.P, imageView3.getMeasuredHeight() + nm.M(24.0f) + measuredHeight);
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.layout(nm.M(28.0f) + this.P, nm.M(24.0f) + measuredHeight, imageView4.getMeasuredWidth() + nm.M(28.0f) + this.P, imageView4.getMeasuredHeight() + nm.M(24.0f) + measuredHeight);
        }
        pt1 pt1Var2 = this.r;
        if (pt1Var2 != null) {
            pt1Var2.layout(M2, M, pt1Var2.getMeasuredWidth() + M2, pt1Var2.getTextHeight() + M);
        } else {
            vo voVar = this.s;
            if (voVar != null) {
                voVar.layout(M2, M, voVar.getMeasuredWidth() + M2, voVar.getTextHeight() + M);
            }
        }
        hua huaVar2 = (hua) this.w.get();
        if (huaVar2 != null) {
            huaVar2.layout(M2, M, huaVar2.getMeasuredWidth() + M2, huaVar2.getTextHeight() + M);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        r92 r92Var = this.e;
        int M = size - nm.M((r92Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        r92Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), TLObject.FLAG_31);
        pt1 pt1Var = this.h;
        pt1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        vo voVar = this.s;
        pt1 pt1Var2 = this.r;
        if (pt1Var2 != null) {
            pt1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_31));
        } else if (voVar != null) {
            voVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_31));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(nm.M(14.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(14.0f), TLObject.FLAG_30));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(nm.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(34.0f), TLObject.FLAG_30));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i3 = this.S;
        AtomicReference atomicReference = this.n;
        if (i3 != -1 && i3 != size && i3 > size) {
            this.T = i3;
            View view = (hua) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            hua huaVar = new hua(getContext());
            atomicReference.set(huaVar);
            int i4 = aje.u8;
            wie wieVar = this.h0;
            cke.W(huaVar, i4, wieVar);
            huaVar.setTextSizePx(nm.M(this.p0 ? 17.5f : 18.0f));
            huaVar.setGravity(3);
            huaVar.setTypeface(nm.o());
            huaVar.setLeftDrawableTopPadding(-nm.M(1.3f));
            huaVar.i(pt1Var.getRightDrawable());
            huaVar.j(pt1Var.getRightDrawable2());
            huaVar.setRightDrawableOutside(pt1Var.getRightDrawableOutside());
            huaVar.setLeftDrawable(pt1Var.getLeftDrawable());
            huaVar.l(pt1Var.getText(), false);
            ViewPropertyAnimator duration = huaVar.animate().alpha(0.0f).setDuration(350L);
            h63 h63Var = h63.h;
            duration.setInterpolator(h63Var).withEndAction(new n92(this, (byte) 0)).start();
            addView(huaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (hua) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            hua huaVar2 = new hua(getContext());
            atomicReference2.set(huaVar2);
            int i5 = aje.v8;
            cke.W(huaVar2, i5, wieVar);
            huaVar2.setTag(Integer.valueOf(i5));
            huaVar2.setTextSizePx(nm.M(this.p0 ? 13.5f : 14.0f));
            huaVar2.setGravity(3);
            if (pt1Var2 != null) {
                huaVar2.l(pt1Var2.getText(), false);
            } else if (voVar != null) {
                huaVar2.l(voVar.getText(), false);
            }
            huaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(h63Var).withEndAction(new n92(this, (byte) 1)).start();
            addView(huaVar2);
            setClipChildren(false);
        }
        hua huaVar3 = (hua) atomicReference.get();
        if (huaVar3 != null) {
            huaVar3.measure(vs8.g((r92Var.getVisibility() == 0 ? 54 : 0) + 16, this.T, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), TLObject.FLAG_31));
        }
        this.S = size;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        l61 l61Var = this.l0;
        n92 n92Var = this.m0;
        if (action == 0 && a()) {
            this.n0 = true;
            l61Var.c(true);
            nm.r(n92Var);
            nm.i3(n92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.n0) {
            l61Var.c(false);
            this.n0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            nm.r(n92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.D0 = aVar;
    }

    public void setChatAvatar(tub tubVar) {
        sd0 sd0Var = this.M;
        sd0Var.o(tubVar);
        r92 r92Var = this.e;
        if (r92Var != null) {
            r92Var.g(tubVar, sd0Var);
            r92Var.setRoundRadius(nm.M(pe2.c0(tubVar) ? (tubVar == null || !gj7.w1(b6f.w0).S1().J(-tubVar.id)) ? 16.0f : 11.0f : 21.0f));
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
            pt1 pt1Var = this.r;
            if (pt1Var != null) {
                pt1Var.k(charSequence);
            } else {
                vo voVar = this.s;
                if (voVar != null) {
                    voVar.setText(charSequence);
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

    public void setUserAvatar(qzc qzcVar) {
        k(qzcVar, false);
    }

    @Override // tie
    public final void updateColors() {
        eab eabVar = this.R;
        wie wieVar = this.h0;
        if (eabVar != null) {
            eabVar.b(aje.u0(aje.ja, wieVar));
        }
        Drawable drawable = this.v0;
        if (drawable != null) {
            int u0 = aje.u0(aje.ii, wieVar);
            PorterDuffColorFilter porterDuffColorFilter = this.z0;
            if (porterDuffColorFilter == null || u0 != this.B0) {
                this.B0 = u0;
                porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        an anVar = this.k0;
        if (anVar != null) {
            anVar.k(Integer.valueOf(aje.u0(aje.ii, wieVar)));
        }
        an anVar2 = this.j0;
        if (anVar2 != null) {
            anVar2.k(Integer.valueOf(aje.u0(aje.ii, wieVar)));
        }
        Drawable drawable2 = this.w0;
        if (drawable2 != null) {
            int u02 = aje.u0(aje.ii, wieVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.z0;
            if (porterDuffColorFilter2 == null || u02 != this.B0) {
                this.B0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.x0 != null) {
            int u03 = aje.u0(aje.ji, wieVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.A0;
            if (porterDuffColorFilter3 == null || u03 != this.C0) {
                this.C0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.A0 = porterDuffColorFilter3;
            }
            this.x0.setColorFilter(porterDuffColorFilter3);
        }
        pt1 pt1Var = this.h;
        if (pt1Var != null) {
            try {
                if (pt1Var.getRightDrawable2() instanceof e2a) {
                    e2a e2aVar = (e2a) pt1Var.getRightDrawable2();
                    e2aVar.b(aje.u0(e2aVar.f == 2 ? aje.j7 : aje.v8, wieVar));
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        invalidate();
    }

    public void f() {
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
