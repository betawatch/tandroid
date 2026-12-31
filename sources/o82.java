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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class o82 extends FrameLayout implements ka4, ss7, tue {
    public PorterDuffColorFilter A0;
    public int B0;
    public int C0;
    public a D0;
    public final ImageView H;
    public final ImageView I;
    public final vze J;
    public final wu1 K;
    public final x4b[] L;
    public final nd0 M;
    public final int N;
    public boolean O;
    public int P;
    public int Q;
    public x4b R;
    public int S;
    public int T;
    public AnimatorSet U;
    public final boolean[] V;
    public final boolean[] W;
    public final zn0 a;
    public final boolean a0;
    public boolean b;
    public int b0;
    public Integer c;
    public int c0;
    public final byte d;
    public CharSequence d0;
    public final l82 e;
    public int e0;
    public final boolean f;
    public Integer f0;
    public final nla g0;
    public final ts1 h;
    public final wue h0;
    public boolean i0;
    public final cn j0;
    public final cn k0;
    public final a61 l0;
    public final h82 m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final ts1 r;
    public boolean r0;
    public final xo s;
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
    public o82(Context context, e eVar, boolean z, wue wueVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        iqb iqbVar;
        int i3;
        x4b[] x4bVarArr;
        int i4;
        t43 t43Var = t43.h;
        this.a = new zn0(0, this, t43Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        x4b[] x4bVarArr2 = new x4b[6];
        this.L = x4bVarArr2;
        this.M = new nd0((wue) null);
        this.N = zhf.w0;
        this.O = true;
        this.P = pm.M(8.0f);
        this.Q = 0;
        this.S = -1;
        this.T = -1;
        this.V = new boolean[1];
        this.W = new boolean[1];
        this.b0 = -1;
        this.e0 = -1;
        this.i0 = false;
        this.l0 = new a61(this);
        this.m0 = new h82(this, (byte) 2);
        this.r0 = false;
        this.s0 = false;
        this.t0 = null;
        this.u0 = null;
        this.h0 = wueVar;
        boolean z3 = eVar instanceof wu1;
        if (z3) {
            this.K = (wu1) eVar;
        }
        wu1 wu1Var = this.K;
        boolean z4 = wu1Var != null && ((i4 = wu1Var.k4) == 0 || i4 == 8) && !iif.B(wu1Var.h()) && (this.K.h() == null || this.K.h().id != 489000);
        l82 l82Var = new l82(this, context, eVar, z4, wueVar);
        this.e = l82Var;
        if (z3 || (eVar instanceof l6f)) {
            wu1 wu1Var2 = this.K;
            if (wu1Var2 == null || ((i = wu1Var2.k4) != 5 && i != 9 && i != 6 && i != 8 && !iif.w(wu1Var2.f))) {
                this.g0 = new nla(eVar);
            }
            wu1 wu1Var3 = this.K;
            if (wu1Var3 != null) {
                if (wu1Var3.u8()) {
                    wu1 wu1Var4 = this.K;
                    if (wu1Var4.q4 != null) {
                    }
                    z2 = true;
                    this.f = z2;
                    if (z2) {
                        l82Var.setVisibility(8);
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
        l82Var.setContentDescription(rf6.M0(2131754793, null));
        l82Var.setRoundRadius(pm.M(21.0f));
        addView(l82Var);
        if (z4) {
            wu1 wu1Var5 = this.K;
            iqb iqbVar2 = wu1Var5 != null ? wu1Var5.e : null;
            if (iqbVar2 != null && iqbVar2.linked_community_id != 0) {
                u8i.b(l82Var, 0.05f, 1.2f);
            }
            final byte b = 0;
            l82Var.setOnClickListener(new View.OnClickListener(this) { // from class: j82
                public final /* synthetic */ o82 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    o82 o82Var = this.b;
                    switch (b2) {
                        case 0:
                            if (!o82Var.d()) {
                                o82Var.e(true, false);
                                break;
                            }
                            break;
                        default:
                            o82Var.e(false, false);
                            break;
                    }
                }
            });
        }
        ts1 ts1Var = new ts1(context, atomicReference);
        this.h = ts1Var;
        ts1Var.setEllipsizeByGradient(true);
        bwe.W(ts1Var, ave.u8, wueVar);
        ts1Var.setTextSize(18);
        ts1Var.setGravity(3);
        ts1Var.setTypeface(pm.o());
        ts1Var.setLeftDrawableTopPadding(-pm.M(1.3f));
        ts1Var.setCanHideRightDrawable(false);
        ts1Var.setRightDrawableOutside(true);
        ts1Var.setPadding(0, pm.M(6.0f), 0, pm.M(12.0f));
        addView(ts1Var);
        if (o()) {
            xo xoVar = new xo(context, true, true, true);
            this.s = xoVar;
            xoVar.b(0.3f, 320L, t43Var);
            xoVar.setEllipsizeByGradient(true);
            int i6 = ave.v8;
            bwe.U(xoVar, i6, wueVar);
            xoVar.setTag(Integer.valueOf(i6));
            xoVar.setTextSize(pm.M(14.0f));
            xoVar.setGravity(3);
            xoVar.setPadding(0, 0, pm.M(10.0f), 0);
            xoVar.setTranslationY(-pm.M(1.0f));
            addView(xoVar);
        } else {
            ts1 ts1Var2 = new ts1(context, atomicReference2);
            this.r = ts1Var2;
            ts1Var2.setEllipsizeByGradient(true);
            int i7 = ave.v8;
            bwe.W(ts1Var2, i7, wueVar);
            ts1Var2.setTag(Integer.valueOf(i7));
            ts1Var2.setTextSize(14);
            ts1Var2.setGravity(3);
            ts1Var2.setPadding(0, 0, pm.M(10.0f), 0);
            addView(ts1Var2);
        }
        if (this.K != null) {
            ImageView imageView = new ImageView(context);
            this.y = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setVisibility(8);
            imageView.setImageDrawable(new om0());
            addView(imageView);
            ImageView imageView2 = new ImageView(context);
            this.x = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setVisibility(8);
            vze vzeVar = new vze(context, wueVar);
            this.J = vzeVar;
            imageView2.setImageDrawable(vzeVar);
            vzeVar.k = true;
            vzeVar.b.setColor(0);
            addView(imageView2);
            this.a0 = z;
            imageView2.setOnClickListener(new sc1((Object) this, (Object) wueVar, (byte) 12));
            if (z) {
                imageView2.setContentDescription(rf6.M0(2131745032, null));
            } else {
                imageView2.setContentDescription(rf6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.H = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            bwe.s(imageView3, ave.m8, wueVar, PorterDuff.Mode.SRC_IN);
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
        wu1 wu1Var6 = this.K;
        if (wu1Var6 != null && ((i2 = wu1Var6.k4) == 0 || i2 == 8 || i2 == 3)) {
            if (wu1Var6.u8()) {
                wu1 wu1Var7 = this.K;
                if (!wu1Var7.B4) {
                }
            }
            if (!iif.B(this.K.h()) && (this.K.h() == null || this.K.h().id != 489000)) {
                r7 = 1;
                final char c = 1 == true ? 1 : 0;
                setOnClickListener(new View.OnClickListener(this) { // from class: j82
                    public final /* synthetic */ o82 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = c;
                        o82 o82Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!o82Var.d()) {
                                    o82Var.e(true, false);
                                    break;
                                }
                                break;
                            default:
                                o82Var.e(false, false);
                                break;
                        }
                    }
                });
                iqbVar = this.K.e;
                x4bVarArr2[0] = new yef(r7);
                x4bVarArr2[r7] = new qh2(r7);
                x4bVarArr2[2] = new uba(r7);
                x4bVarArr2[3] = new zl8(wueVar, false);
                x4bVarArr2[4] = new wq9(r7);
                x4bVarArr2[5] = new qh2();
                i3 = 0;
                while (true) {
                    x4bVarArr = this.L;
                    if (i3 < x4bVarArr.length) {
                        break;
                    }
                    x4bVarArr[i3].c(iqbVar != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            iqbVar = this.K.e;
            x4bVarArr2[0] = new yef(r7);
            x4bVarArr2[r7] = new qh2(r7);
            x4bVarArr2[2] = new uba(r7);
            x4bVarArr2[3] = new zl8(wueVar, false);
            x4bVarArr2[4] = new wq9(r7);
            x4bVarArr2[5] = new qh2();
            i3 = 0;
            while (true) {
                x4bVarArr = this.L;
                if (i3 < x4bVarArr.length) {
                }
                x4bVarArr[i3].c(iqbVar != null ? r7 : false);
                i3++;
            }
        }
        this.j0 = new cn(pm.M(24.0f), this.h);
        this.k0 = new cn(pm.M(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        wu1 wu1Var = this.K;
        ts1 ts1Var = this.r;
        if (ts1Var != null) {
            int i = 0;
            x4b[] x4bVarArr = this.L;
            if (!z) {
                this.R = null;
                ts1Var.setLeftDrawable((Drawable) null);
                ts1Var.g(null, null);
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
                int intValue = gg7.w1(this.N).H1(wu1Var.a(), wu1Var.w4).intValue();
                x4b x4bVar2 = x4bVarArr[intValue];
                if (x4bVar2 != null) {
                    wue wueVar = this.h0;
                    if (intValue == 5) {
                        ts1Var.g(x4bVar2, "**oo**");
                        x4bVarArr[intValue].b(ave.u0(ave.ja, wueVar));
                        ts1Var.setLeftDrawable((Drawable) null);
                    } else {
                        ts1Var.g(null, null);
                        x4bVarArr[intValue].b(ave.u0(ave.ja, wueVar));
                        ts1Var.setLeftDrawable(x4bVarArr[intValue]);
                    }
                    this.R = x4bVarArr[intValue];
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
                qe4.g(e, true);
            }
        }
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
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
        s8d s8dVar;
        int M;
        wu1 wu1Var = this.K;
        if (wu1Var != null) {
            s8d h = wu1Var.h();
            iqb iqbVar = wu1Var.e;
            if (wu1Var.k4 == 3) {
                long o7 = wu1Var.o7();
                if (o7 >= 0) {
                    s8dVar = wu1Var.getMessagesController().b2(Long.valueOf(o7));
                    iqbVar = null;
                } else {
                    iqbVar = wu1Var.getMessagesController().O0(Long.valueOf(-o7));
                    s8dVar = null;
                }
            } else {
                s8dVar = h;
            }
            nd0 nd0Var = this.M;
            l82 l82Var = this.e;
            if (s8dVar == null) {
                if (!gd2.p0(iqbVar)) {
                    if (iqbVar != null) {
                        nd0Var.p = 1.0f;
                        nd0Var.o(iqbVar);
                        if (l82Var != null) {
                            l82Var.setAnimatedEmojiDrawable(null);
                            l82Var.g(iqbVar, nd0Var);
                            if (iqbVar.forum) {
                                M = pm.M(gg7.w1(zhf.w0).S1().J(-iqbVar.id) ? 11.0f : 16.0f);
                            } else {
                                M = pm.M(21.0f);
                            }
                            l82Var.setRoundRadius(M);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long b = wu1Var.b();
                int i = this.N;
                if (!gd2.A(i, iqbVar, 24) || b == 0) {
                    l82Var.setAnimatedEmojiDrawable(null);
                    xq4.n(i, iqbVar, nd0Var, l82Var);
                } else if (b > 0) {
                    s8d b2 = wu1Var.getMessagesController().b2(Long.valueOf(b));
                    nd0Var.p(b2);
                    l82Var.setAnimatedEmojiDrawable(null);
                    l82Var.g(b2, nd0Var);
                } else {
                    iqb O0 = wu1Var.getMessagesController().O0(Long.valueOf(-b));
                    nd0Var.o(O0);
                    l82Var.setAnimatedEmojiDrawable(null);
                    l82Var.g(O0, nd0Var);
                }
                l82Var.setRoundRadius(pm.M(21.0f));
                return;
            }
            nd0Var.p(s8dVar);
            if (iif.B(s8dVar)) {
                nd0Var.p = 0.8f;
                nd0Var.f(12);
                if (l82Var != null) {
                    l82Var.setAnimatedEmojiDrawable(null);
                    l82Var.n(null, null, nd0Var, s8dVar);
                    return;
                }
                return;
            }
            if (iif.u(s8dVar)) {
                nd0Var.p = 0.8f;
                nd0Var.f(21);
                if (l82Var != null) {
                    l82Var.setAnimatedEmojiDrawable(null);
                    l82Var.n(null, null, nd0Var, s8dVar);
                    return;
                }
                return;
            }
            if (iif.D(s8dVar) && wu1Var.k4 == 3) {
                nd0Var.p = 0.8f;
                nd0Var.f(22);
                if (l82Var != null) {
                    l82Var.setAnimatedEmojiDrawable(null);
                    l82Var.n(null, null, nd0Var, s8dVar);
                    return;
                }
                return;
            }
            if (!iif.D(s8dVar)) {
                nd0Var.p = 1.0f;
                if (l82Var != null) {
                    l82Var.setAnimatedEmojiDrawable(null);
                    l82Var.a.T(s8dVar, nd0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            nd0Var.p = 0.8f;
            nd0Var.f(1);
            if (l82Var != null) {
                l82Var.setAnimatedEmojiDrawable(null);
                l82Var.n(null, null, nd0Var, s8dVar);
            }
        }
    }

    public final cn c(long j) {
        if (j == 0) {
            return null;
        }
        cn cnVar = this.k0;
        cnVar.j(j, false);
        cnVar.k(Integer.valueOf(ave.u0(ave.ii, this.h0)));
        int M = pm.M(1.0f);
        cnVar.M = 0;
        cnVar.N = M;
        return cnVar;
    }

    public boolean d() {
        return false;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.N).getConnectionState();
            if (this.c0 != connectionState) {
                this.c0 = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != ws7.r4) {
            if (i == ws7.m3) {
                n(true);
            }
        } else {
            ts1 ts1Var = this.h;
            if (ts1Var != null) {
                ts1Var.invalidate();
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
                RectF rectF = pm.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-pm.M(3.0f), -pm.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z2) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - pm.O(0.33f), imageView.getScaleX() * pm.O(12.0f), ave.ym);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * pm.O(7.66f), ave.ym);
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
        wu1 wu1Var;
        iqb iqbVar;
        ImageReceiver imageReceiver;
        String str;
        sq5 z4;
        long j;
        xz1 xz1Var;
        Drawable s;
        s8d b2;
        l82 l82Var = this.e;
        if (z) {
            if (!pm.S1()) {
                Point point = pm.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            wu1Var = this.K;
            s8d h = wu1Var.h();
            iqbVar = wu1Var.e;
            boolean z5 = iqbVar == null && iqbVar.monoforum;
            if (iqbVar != null && iqbVar.monoforum) {
                iqbVar = wu1Var.getMessagesController().O0(Long.valueOf(iqbVar.linked_monoforum_id));
                if (iqbVar != null) {
                    return;
                }
                if (wu1Var.t7() != 0 && (b2 = wu1Var.getMessagesController().b2(Long.valueOf(wu1Var.t7()))) != null) {
                    iqbVar = null;
                    h = b2;
                }
            }
            imageReceiver = l82Var.getImageReceiver();
            str = imageReceiver.U;
            z4 = sq5.z();
            if (str != null && !z4.F(str, false)) {
                s = imageReceiver.s();
                if ((s instanceof BitmapDrawable) && !(s instanceof tn)) {
                    z4.L((BitmapDrawable) s, str, false);
                }
            }
            if (!wu1Var.z4) {
                if (iqbVar != null) {
                    wu1Var.presentFragment(ProfileActivity.m3(-iqbVar.id), z2);
                    return;
                }
                return;
            }
            nla nlaVar = this.g0;
            if (h == null) {
                boolean z6 = z3;
                if (iqbVar != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", iqbVar.id);
                    if (wu1Var.k4 == 3) {
                        bundle.putLong("topic_id", wu1Var.o7());
                    } else if (wu1Var.B4) {
                        bundle.putLong("topic_id", wu1Var.q4.j1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, nlaVar);
                    if (!z5) {
                        profileActivity.O3(wu1Var.y8);
                    }
                    profileActivity.V3(z6 ? 2 : 1);
                    wu1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (h.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (iif.D(h)) {
                    e eVar = nlaVar.x;
                    int[] iArr = nlaVar.c;
                    int i = 0;
                    while (true) {
                        if (i < iArr.length) {
                            if (iArr[i] > 0) {
                                break;
                            } else {
                                i++;
                            }
                        } else if (!nlaVar.f && (eVar == null || nlaVar.r != eVar.getUserConfig().e() || nlaVar.s != 0 || !eVar.getMessagesController().J1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", wu1Var.a());
                    if (wu1Var.k4 == 3) {
                        bundle2.putLong("topic_id", wu1Var.o7());
                    }
                    jq6 jq6Var = new jq6(bundle2, nlaVar);
                    jq6Var.c = wu1Var.y8;
                    wu1Var.presentFragment(jq6Var, z2);
                    return;
                }
                if (wu1Var.k4 != 0 || z5 || iif.w(h)) {
                    j = 0;
                } else {
                    j = 0;
                    zs0 m0 = zs0.m0(wu1Var.getCurrentAccount(), h.id);
                    if (m0 != null) {
                        wu1Var.presentFragment(m0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (wu1Var.k4 == 3) {
                    long o7 = wu1Var.o7();
                    bundle2.putBoolean("saved", true);
                    if (o7 >= j) {
                        bundle2.putLong("user_id", o7);
                    } else {
                        bundle2.putLong("chat_id", -o7);
                    }
                } else {
                    bundle2.putLong("user_id", h.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", wu1Var.a());
                    }
                }
                if (iif.w(h)) {
                    bundle2.putLong("topic_id", wu1Var.b());
                }
                m7 m7Var = wu1Var.d2;
                bundle2.putBoolean("reportSpam", (m7Var == null || (xz1Var = wu1Var.f1) == null || !xz1Var.d(m7Var) || wu1Var.g2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", ave.u0(ave.m8, this.h0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, nlaVar);
                if (!z5) {
                    profileActivity2.W3(wu1Var.z8, wu1Var.A8, wu1Var.B8);
                }
                profileActivity2.V3(z7 ? 2 : 1);
                wu1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        wu1Var = this.K;
        s8d h2 = wu1Var.h();
        iqbVar = wu1Var.e;
        if (iqbVar == null) {
        }
        if (iqbVar != null) {
            iqbVar = wu1Var.getMessagesController().O0(Long.valueOf(iqbVar.linked_monoforum_id));
            if (iqbVar != null) {
            }
        }
        imageReceiver = l82Var.getImageReceiver();
        str = imageReceiver.U;
        z4 = sq5.z();
        if (str != null) {
            s = imageReceiver.s();
            if (s instanceof BitmapDrawable) {
                z4.L((BitmapDrawable) s, str, false);
            }
        }
        if (!wu1Var.z4) {
        }
    }

    public final void g(int i, boolean z) {
        vze vzeVar = this.J;
        if (vzeVar != null) {
            boolean z2 = this.q0;
            if (i != 0 || this.a0) {
                zn0 zn0Var = this.a;
                if (z2) {
                    zn0Var.a(false, z);
                } else {
                    zn0Var.a(true, z);
                    vzeVar.b(i);
                }
            }
        }
    }

    public wf0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.e0;
    }

    public int getLeftPadding() {
        return this.P;
    }

    public nla getSharedMediaPreloader() {
        return this.g0;
    }

    public TextPaint getSubtitlePaint() {
        ts1 ts1Var = this.r;
        return ts1Var != null ? ts1Var.getTextPaint() : this.s.getPaint();
    }

    public View getSubtitleTextView() {
        ts1 ts1Var = this.r;
        if (ts1Var != null) {
            return ts1Var;
        }
        xo xoVar = this.s;
        if (xoVar != null) {
            return xoVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public kpa getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        ts1 ts1Var = this.h;
        float max = ts1Var != null ? Math.max(0.0f, ts1Var.getExactWidthIncludeDrawables()) : 0.0f;
        ts1 ts1Var2 = this.r;
        if (ts1Var2 != null) {
            max = Math.max(max, ts1Var2.getExactWidthIncludeDrawables());
        }
        l82 l82Var = this.e;
        return (int) (max + ((l82Var == null || l82Var.getVisibility() != 0) ? pm.M(34.0f) : pm.M(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, rwb rwbVar, boolean z6) {
        if (charSequence != null) {
            charSequence = wx3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.s0 = false;
        if (z || z2 || z3) {
            this.s0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof by9) || ((by9) this.h.getRightDrawable2()).f != i) {
                by9 by9Var = new by9(i);
                by9Var.b(ave.u0(i == 2 ? ave.j7 : ave.v8, this.h0));
                this.h.j(by9Var);
                this.u0 = rf6.M0(i == 2 ? 2131744764 : 2131745391, null);
                this.r0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.w0 = mutate;
            int i2 = ave.ii;
            wue wueVar = this.h0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            bwe.x(this, mutate, i2, wueVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.x0 = mutate2;
            bwe.x(this, mutate2, ave.ji, this.h0, mode);
            this.h.j(new in2(this.w0, this.x0));
            this.r0 = true;
            this.u0 = rf6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof by9) {
            this.h.j(null);
            this.r0 = false;
            this.u0 = null;
        }
        if (z5 || nth.f(rwbVar) != 0) {
            if ((this.h.getRightDrawable() instanceof dn) && (((dn) this.h.getRightDrawable()).a instanceof en)) {
                ((en) ((dn) this.h.getRightDrawable()).a).o(this.h);
            }
            if (nth.f(rwbVar) != 0) {
                this.j0.j(nth.f(rwbVar), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.v0 = mutate3;
                bwe.x(this, mutate3, ave.ii, this.h0, PorterDuff.Mode.MULTIPLY);
                this.j0.g(this.v0, z6);
            } else {
                this.j0.g(null, z6);
            }
            this.j0.k(Integer.valueOf(ave.u0(ave.ii, this.h0)));
            this.h.i(this.j0);
            this.r0 = false;
            this.t0 = rf6.M0(2131754797, null);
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
        ts1 ts1Var = this.h;
        bwe.q(ts1Var);
        ts1 ts1Var2 = this.r;
        bwe.q(ts1Var2);
        ts1Var.setTextColor(i);
        ts1Var2.setTextColor(i2);
        ts1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        ts1 ts1Var = this.h;
        ts1Var.setLeftDrawable(drawable);
        if (!this.r0 && !this.s0) {
            if (drawable2 != null) {
                this.u0 = rf6.M0(2131747433, null);
            } else {
                this.u0 = null;
            }
            ts1Var.j(drawable2);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void k(s8d s8dVar, boolean z) {
        nd0 nd0Var = this.M;
        nd0Var.p(s8dVar);
        boolean B = iif.B(s8dVar);
        l82 l82Var = this.e;
        if (B) {
            nd0Var.f(12);
            nd0Var.p = 0.8f;
            if (l82Var != null) {
                l82Var.n(null, null, nd0Var, s8dVar);
                return;
            }
            return;
        }
        if (iif.u(s8dVar)) {
            nd0Var.f(21);
            nd0Var.p = 0.8f;
            if (l82Var != null) {
                l82Var.n(null, null, nd0Var, s8dVar);
                return;
            }
            return;
        }
        if (!iif.D(s8dVar) || z) {
            nd0Var.p = 1.0f;
            if (l82Var != null) {
                l82Var.g(s8dVar, nd0Var);
                return;
            }
            return;
        }
        nd0Var.f(1);
        nd0Var.p = 0.8f;
        if (l82Var != null) {
            l82Var.n(null, null, nd0Var, s8dVar);
        }
    }

    public final void l() {
        int i = this.c0;
        String M0 = i == 2 ? rf6.M0(2131742620, null) : i == 1 ? rf6.M0(2131751732, null) : i == 5 ? rf6.M0(2131743223, null) : i == 4 ? rf6.M0(2131751730, null) : null;
        wue wueVar = this.h0;
        xo xoVar = this.s;
        ts1 ts1Var = this.r;
        if (M0 == null) {
            CharSequence charSequence = this.d0;
            if (charSequence != null) {
                if (ts1Var != null) {
                    ts1Var.k(charSequence);
                    this.d0 = null;
                    Integer num = this.f0;
                    if (num != null) {
                        ts1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.e0;
                        if (i2 >= 0) {
                            bwe.W(ts1Var, i2, wueVar);
                            ts1Var.setTag(Integer.valueOf(this.e0));
                        }
                    }
                } else if (xoVar != null) {
                    xoVar.c(charSequence, !rf6.a0, true);
                    this.d0 = null;
                    Integer num2 = this.f0;
                    if (num2 != null) {
                        xoVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.e0;
                        if (i3 >= 0) {
                            bwe.U(xoVar, i3, wueVar);
                            xoVar.setTag(Integer.valueOf(this.e0));
                        }
                    }
                }
            }
        } else if (ts1Var != null) {
            if (this.d0 == null) {
                this.d0 = ts1Var.getText();
            }
            ts1Var.k(M0);
            Integer num3 = this.f0;
            if (num3 != null) {
                ts1Var.setTextColor(num3.intValue());
            } else {
                int i4 = ave.v8;
                bwe.W(ts1Var, i4, wueVar);
                ts1Var.setTag(Integer.valueOf(i4));
            }
        } else if (xoVar != null) {
            if (this.d0 == null) {
                this.d0 = xoVar.getText();
            }
            xoVar.c(M0, !rf6.a0, true);
            Integer num4 = this.f0;
            if (num4 != null) {
                xoVar.setTextColor(num4.intValue());
            } else {
                int i5 = ave.v8;
                bwe.U(xoVar, i5, wueVar);
                xoVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void m() {
        t9d t9dVar;
        boolean z;
        wu1 wu1Var = this.K;
        if (wu1Var != null) {
            this.b0 = 0;
            lqb lqbVar = wu1Var.y8;
            if (lqbVar != null) {
                int i = this.N;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (!(lqbVar instanceof lrb) && (!((z = lqbVar instanceof mqb)) || lqbVar.participants_count > 200 || lqbVar.participants == null)) {
                    if (!z || lqbVar.participants_count <= 200) {
                        return;
                    }
                    this.b0 = lqbVar.online_count;
                    return;
                }
                for (int i2 = 0; i2 < lqbVar.participants.participants.size(); i2++) {
                    s8d b2 = gg7.w1(i).b2(Long.valueOf(lqbVar.participants.participants.get(i2).user_id));
                    if (b2 != null && (t9dVar = b2.status) != null && ((t9dVar.expires > currentTime || b2.id == zhf.h(i).e()) && b2.status.expires > 10000)) {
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
        rsb rsbVar;
        int i2;
        String S;
        int i3;
        int i4;
        int i5;
        ArrayList m;
        int i6;
        wue wueVar = this.h0;
        boolean[] zArr = this.V;
        xo xoVar = this.s;
        ts1 ts1Var = this.r;
        ts1 ts1Var2 = this.h;
        int i7 = this.N;
        wu1 wu1Var = this.K;
        if (wu1Var != null) {
            if (wu1Var.k4 == 6) {
                String str = wu1Var.i4.link;
                x51[] x51VarArr = x51.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            s8d h = wu1Var.h();
            iqb iqbVar = wu1Var.e;
            boolean z4 = iif.D(h) && wu1Var.k4 == 0 && wu1Var.getMessagesController().J1().c() >= 3 && (this.y0 || gg7.g1().getInt("savedmsgschatshint", 0) < 3);
            if (((iif.D(h) && !z4) || iif.B(h) || ((h != null && h.id == 489000) || ((i = wu1Var.k4) != 0 && i != 8))) && wu1Var.k4 != 3) {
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
                    gg7.g1().edit().putInt("savedmsgschatshint", gg7.g1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.y0 = true;
                }
            }
            CharSequence G1 = gg7.w1(i7).G1(wu1Var.a(), wu1Var.w4, false);
            CharSequence charSequence = "";
            if (G1 != null) {
                G1 = TextUtils.replace(G1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (G1 != null && G1.length() != 0 && (!gd2.T(iqbVar) || iqbVar.megagroup)) {
                if (wu1Var.u8() && ts1Var2.getTag() != null) {
                    ts1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.U;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.U = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ts1Var2, (Property<ts1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 1.0f));
                        this.U.addListener(new n82(this, (byte) 1));
                        this.U.setDuration(180L);
                        this.U.start();
                    } else {
                        ts1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer H1 = gg7.w1(i7).H1(wu1Var.a(), wu1Var.w4);
                charSequence = (H1 == null || H1.intValue() != 5) ? G1 : wx3.m(G1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (wu1Var.u8() && !wu1Var.B4) {
                    if (ts1Var2.getTag() == null) {
                        ts1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.U;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.U = null;
                        }
                        if (!z) {
                            ts1Var2.setTranslationY(pm.M(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.U = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(ts1Var2, (Property<ts1, Float>) property2, pm.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.U.addListener(new n82(this, (byte) 0));
                            this.U.setDuration(180L);
                            this.U.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i8 = wu1Var.k4;
                if (i8 != 8) {
                    if (i8 == 3) {
                        px9 J1 = wu1Var.getMessagesController().J1();
                        long o7 = wu1Var.o7();
                        ArrayList arrayList = J1.j;
                        int i9 = 0;
                        while (true) {
                            if (i9 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            ox9 ox9Var = (ox9) arrayList.get(i9);
                            if (ox9Var.a == o7) {
                                i5 = ox9Var.e;
                                break;
                            }
                            i9++;
                        }
                        charSequence = rf6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (wu1Var.B4 && iqbVar != null) {
                            fyb g = gg7.w1(i7).m4.g(iqbVar.id, wu1Var.b());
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
                                G = rf6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = iqbVar.title;
                                G = rf6.a0(null, null, 2131743425, objArr2);
                            }
                        } else if (iqbVar != null) {
                            lqb lqbVar = wu1Var.y8;
                            int i10 = this.b0;
                            if (gd2.T(iqbVar)) {
                                if (lqbVar == null || (i2 = lqbVar.participants_count) == 0) {
                                    G = iqbVar.megagroup ? lqbVar == null ? rf6.M0(2131748415, null).toLowerCase() : iqbVar.has_geo ? rf6.M0(2131748248, null).toLowerCase() : gd2.t0(iqbVar) ? rf6.M0(2131748244, null).toLowerCase() : rf6.M0(2131748247, null).toLowerCase() : gd2.t0(iqbVar) ? rf6.M0(2131752247, null).toLowerCase() : rf6.M0(2131752258, null).toLowerCase();
                                } else if (iqbVar.megagroup) {
                                    G = i10 > 1 ? zo6.o(rf6.G(i2, "Members", new Object[0]), ", ", rf6.G(Math.min(i10, lqbVar.participants_count), "OnlineCount", new Object[0])) : rf6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean E1 = pm.E1();
                                    int i11 = lqbVar.participants_count;
                                    if (E1) {
                                        iArr[0] = i11;
                                        S = String.valueOf(i11);
                                    } else {
                                        S = rf6.S(iArr, i11);
                                    }
                                    G = iqbVar.megagroup ? rf6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : rf6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (gd2.k0(iqbVar)) {
                                G = rf6.M0(2131742138, null);
                            } else if (gd2.l0(iqbVar)) {
                                G = rf6.M0(2131742144, null);
                            } else {
                                int i12 = iqbVar.participants_count;
                                if (lqbVar != null && (rsbVar = lqbVar.participants) != null) {
                                    i12 = rsbVar.participants.size();
                                }
                                G = (i10 <= 1 || i12 == 0) ? rf6.G(i12, "Members", new Object[0]) : zo6.o(rf6.G(i12, "Members", new Object[0]), ", ", rf6.G(i10, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (h != null) {
                                s8d b2 = gg7.w1(i7).b2(Long.valueOf(h.id));
                                if (b2 != null) {
                                    h = b2;
                                }
                                if (!iif.B(h)) {
                                    long j = h.id;
                                    if (j != 489000) {
                                        if (j == zhf.h(i7).e()) {
                                            charSequence = z5 ? pm.I2(rf6.M0(2131745421, null), false) : rf6.M0(2131752112, null);
                                        } else {
                                            long j2 = h.id;
                                            if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                                z2 = false;
                                                charSequence = rf6.M0(2131745084, null);
                                            } else if (gg7.O2(h)) {
                                                charSequence = rf6.M0(2131743738, null);
                                            } else if (h.bot) {
                                                int i13 = h.bot_active_users;
                                                charSequence = i13 != 0 ? rf6.H(',', "BotUsers", i13) : iif.e(h);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = rf6.d0(i7, h, zArr, this.i0 ? this.W : null);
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
                } else if (wu1Var.m4) {
                    charSequence = rf6.M0(2131752143, null);
                    z3 = false;
                } else {
                    if (wu1Var.b() == 0) {
                        r5f r5fVar = wu1Var.getMessagesController().m4;
                        long j3 = -wu1Var.a();
                        int size = (!r5fVar.f(j3) || (m = r5fVar.m(j3)) == null) ? 0 : m.size();
                        G = size > 0 ? rf6.H(',', "Chats", size) : rf6.M0(2131752143, null);
                    } else {
                        fyb g2 = gg7.w1(i7).m4.g(iqbVar.id, wu1Var.b());
                        int i14 = g2 != null ? g2.totalMessagesCount : 0;
                        G = i14 > 0 ? rf6.G(i14, "messages", Integer.valueOf(i14)) : rf6.a0(null, null, 2131743425, xq4.i(i7, iqbVar, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.e0 = z3 ? ave.ja : ave.v8;
            if (this.d0 != null) {
                this.d0 = charSequence;
            } else if (ts1Var != null) {
                ts1Var.k(charSequence);
                Integer num = this.f0;
                if (num == null) {
                    bwe.W(ts1Var, this.e0, wueVar);
                    ts1Var.setTag(Integer.valueOf(this.e0));
                } else {
                    ts1Var.setTextColor(num.intValue());
                }
            } else {
                xoVar.c(charSequence, z, true);
                Integer num2 = this.f0;
                if (num2 == null) {
                    bwe.U(xoVar, this.e0, wueVar);
                    xoVar.setTag(Integer.valueOf(this.e0));
                } else {
                    xoVar.setTextColor(num2.intValue());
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
        wu1 wu1Var = this.K;
        if (wu1Var != null) {
            int i = this.N;
            ws7.f(i).b(this, ws7.V1);
            ws7.e().b(this, ws7.r4);
            if (wu1Var.k4 == 3) {
                ws7.f(i).b(this, ws7.m3);
            }
            this.c0 = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        cn cnVar = this.j0;
        if (cnVar != null) {
            cnVar.a();
        }
        cn cnVar2 = this.k0;
        if (cnVar2 != null) {
            cnVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        wu1 wu1Var = this.K;
        if (wu1Var != null) {
            int i = this.N;
            ws7.f(i).n(this, ws7.V1);
            ws7.e().n(this, ws7.r4);
            if (wu1Var.k4 == 3) {
                ws7.f(i).n(this, ws7.m3);
            }
        }
        cn cnVar = this.j0;
        if (cnVar != null) {
            cnVar.b();
        }
        cn cnVar2 = this.k0;
        if (cnVar2 != null) {
            cnVar2.b();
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
        ts1 ts1Var = this.r;
        if (ts1Var != null) {
            sb.append(ts1Var.getText());
        } else {
            xo xoVar = this.s;
            if (xoVar != null) {
                sb.append(xoVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, rf6.M0(2131747318, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        l82 l82Var = this.e;
        int measuredHeight = (((currentActionBarHeight - l82Var.getMeasuredHeight()) - 2) / 2) + (this.O ? pm.m : 0);
        int M = pm.M(this.p0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.P + 1;
        int i6 = measuredHeight + 1;
        l82Var.layout(i5, i6, l82Var.getMeasuredWidth() + i5, l82Var.getMeasuredHeight() + i6);
        int i7 = this.P;
        int visibility = l82Var.getVisibility();
        boolean z2 = this.p0;
        int M2 = i7 + pm.M(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.Q;
        kpa kpaVar = (kpa) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        ts1 ts1Var = this.h;
        if (visibility2 != 8) {
            ts1Var.layout(M2, (pm.M(1.66f) + measuredHeight) - ts1Var.getPaddingTop(), ts1Var.getMeasuredWidth() + M2, ts1Var.getPaddingBottom() + ((pm.M(1.66f) + (ts1Var.getTextHeight() + measuredHeight)) - ts1Var.getPaddingTop()));
            if (kpaVar != null) {
                kpaVar.layout(M2, pm.M(1.66f) + measuredHeight, kpaVar.getMeasuredWidth() + M2, pm.M(1.66f) + kpaVar.getTextHeight() + measuredHeight);
            }
        } else {
            ts1Var.layout(M2, (pm.M(11.0f) + measuredHeight) - ts1Var.getPaddingTop(), ts1Var.getMeasuredWidth() + M2, ts1Var.getPaddingBottom() + ((pm.M(11.0f) + (ts1Var.getTextHeight() + measuredHeight)) - ts1Var.getPaddingTop()));
            if (kpaVar != null) {
                kpaVar.layout(M2, pm.M(10.0f) + measuredHeight, kpaVar.getMeasuredWidth() + M2, pm.M(10.0f) + kpaVar.getTextHeight() + measuredHeight);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(pm.M(29.0f) + this.P, pm.M(27.33f) + measuredHeight, imageView.getMeasuredWidth() + pm.M(29.0f) + this.P, imageView.getMeasuredHeight() + pm.M(27.33f) + measuredHeight);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(pm.M(19.333f) + this.P, measuredHeight - pm.M(8.0f), imageView2.getMeasuredWidth() + pm.M(19.333f) + this.P, imageView2.getMeasuredHeight() + (measuredHeight - pm.M(8.0f)));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.layout(pm.M(28.0f) + this.P, pm.M(24.0f) + measuredHeight, imageView3.getMeasuredWidth() + pm.M(28.0f) + this.P, imageView3.getMeasuredHeight() + pm.M(24.0f) + measuredHeight);
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.layout(pm.M(28.0f) + this.P, pm.M(24.0f) + measuredHeight, imageView4.getMeasuredWidth() + pm.M(28.0f) + this.P, imageView4.getMeasuredHeight() + pm.M(24.0f) + measuredHeight);
        }
        ts1 ts1Var2 = this.r;
        if (ts1Var2 != null) {
            ts1Var2.layout(M2, M, ts1Var2.getMeasuredWidth() + M2, ts1Var2.getTextHeight() + M);
        } else {
            xo xoVar = this.s;
            if (xoVar != null) {
                xoVar.layout(M2, M, xoVar.getMeasuredWidth() + M2, xoVar.getTextHeight() + M);
            }
        }
        kpa kpaVar2 = (kpa) this.w.get();
        if (kpaVar2 != null) {
            kpaVar2.layout(M2, M, kpaVar2.getMeasuredWidth() + M2, kpaVar2.getTextHeight() + M);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        l82 l82Var = this.e;
        int M = size - pm.M((l82Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        l82Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_31);
        ts1 ts1Var = this.h;
        ts1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        xo xoVar = this.s;
        ts1 ts1Var2 = this.r;
        if (ts1Var2 != null) {
            ts1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_31));
        } else if (xoVar != null) {
            xoVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_31));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(pm.M(14.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(14.0f), TLObject.FLAG_30));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(pm.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(34.0f), TLObject.FLAG_30));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i3 = this.S;
        AtomicReference atomicReference = this.n;
        if (i3 != -1 && i3 != size && i3 > size) {
            this.T = i3;
            View view = (kpa) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            kpa kpaVar = new kpa(getContext());
            atomicReference.set(kpaVar);
            int i4 = ave.u8;
            wue wueVar = this.h0;
            bwe.W(kpaVar, i4, wueVar);
            kpaVar.setTextSizePx(pm.M(this.p0 ? 17.5f : 18.0f));
            kpaVar.setGravity(3);
            kpaVar.setTypeface(pm.o());
            kpaVar.setLeftDrawableTopPadding(-pm.M(1.3f));
            kpaVar.i(ts1Var.getRightDrawable());
            kpaVar.j(ts1Var.getRightDrawable2());
            kpaVar.setRightDrawableOutside(ts1Var.getRightDrawableOutside());
            kpaVar.setLeftDrawable(ts1Var.getLeftDrawable());
            kpaVar.l(ts1Var.getText(), false);
            ViewPropertyAnimator duration = kpaVar.animate().alpha(0.0f).setDuration(350L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).withEndAction(new h82(this, (byte) 0)).start();
            addView(kpaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (kpa) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            kpa kpaVar2 = new kpa(getContext());
            atomicReference2.set(kpaVar2);
            int i5 = ave.v8;
            bwe.W(kpaVar2, i5, wueVar);
            kpaVar2.setTag(Integer.valueOf(i5));
            kpaVar2.setTextSizePx(pm.M(this.p0 ? 13.5f : 14.0f));
            kpaVar2.setGravity(3);
            if (ts1Var2 != null) {
                kpaVar2.l(ts1Var2.getText(), false);
            } else if (xoVar != null) {
                kpaVar2.l(xoVar.getText(), false);
            }
            kpaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).withEndAction(new h82(this, (byte) 1)).start();
            addView(kpaVar2);
            setClipChildren(false);
        }
        kpa kpaVar3 = (kpa) atomicReference.get();
        if (kpaVar3 != null) {
            kpaVar3.measure(qp8.g((l82Var.getVisibility() == 0 ? 54 : 0) + 16, this.T, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_31));
        }
        this.S = size;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        a61 a61Var = this.l0;
        h82 h82Var = this.m0;
        if (action == 0 && a()) {
            this.n0 = true;
            a61Var.c(true);
            pm.r(h82Var);
            pm.i3(h82Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.n0) {
            a61Var.c(false);
            this.n0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            pm.r(h82Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.D0 = aVar;
    }

    public void setChatAvatar(iqb iqbVar) {
        nd0 nd0Var = this.M;
        nd0Var.o(iqbVar);
        l82 l82Var = this.e;
        if (l82Var != null) {
            l82Var.g(iqbVar, nd0Var);
            l82Var.setRoundRadius(pm.M(gd2.c0(iqbVar) ? (iqbVar == null || !gg7.w1(zhf.w0).S1().J(-iqbVar.id)) ? 16.0f : 11.0f : 21.0f));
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
            ts1 ts1Var = this.r;
            if (ts1Var != null) {
                ts1Var.k(charSequence);
            } else {
                xo xoVar = this.s;
                if (xoVar != null) {
                    xoVar.setText(charSequence);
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

    public void setUserAvatar(s8d s8dVar) {
        k(s8dVar, false);
    }

    @Override // tue
    public final void updateColors() {
        x4b x4bVar = this.R;
        wue wueVar = this.h0;
        if (x4bVar != null) {
            x4bVar.b(ave.u0(ave.ja, wueVar));
        }
        Drawable drawable = this.v0;
        if (drawable != null) {
            int u0 = ave.u0(ave.ii, wueVar);
            PorterDuffColorFilter porterDuffColorFilter = this.z0;
            if (porterDuffColorFilter == null || u0 != this.B0) {
                this.B0 = u0;
                porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        cn cnVar = this.k0;
        if (cnVar != null) {
            cnVar.k(Integer.valueOf(ave.u0(ave.ii, wueVar)));
        }
        cn cnVar2 = this.j0;
        if (cnVar2 != null) {
            cnVar2.k(Integer.valueOf(ave.u0(ave.ii, wueVar)));
        }
        Drawable drawable2 = this.w0;
        if (drawable2 != null) {
            int u02 = ave.u0(ave.ii, wueVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.z0;
            if (porterDuffColorFilter2 == null || u02 != this.B0) {
                this.B0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.x0 != null) {
            int u03 = ave.u0(ave.ji, wueVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.A0;
            if (porterDuffColorFilter3 == null || u03 != this.C0) {
                this.C0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.A0 = porterDuffColorFilter3;
            }
            this.x0.setColorFilter(porterDuffColorFilter3);
        }
        ts1 ts1Var = this.h;
        if (ts1Var != null) {
            try {
                if (ts1Var.getRightDrawable2() instanceof by9) {
                    by9 by9Var = (by9) ts1Var.getRightDrawable2();
                    by9Var.b(ave.u0(by9Var.f == 2 ? ave.j7 : ave.v8, wueVar));
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        invalidate();
    }

    public void f() {
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }
}
