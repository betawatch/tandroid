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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class db2 extends FrameLayout implements df4, r18, c6c {
    public PorterDuffColorFilter A0;
    public int B0;
    public int C0;
    public a D0;
    public final ImageView H;
    public final ImageView I;
    public final mbc J;
    public final zw1 K;
    public final ujb[] L;
    public final ld0 M;
    public final int N;
    public boolean O;
    public int P;
    public int Q;
    public ujb R;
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
    public final za2 e;
    public int e0;
    public final boolean f;
    public Integer f0;
    public final e0b g0;
    public final mu1 h;
    public final f6c h0;
    public boolean i0;
    public final pm j0;
    public final pm k0;
    public final v61 l0;
    public final va2 m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final mu1 r;
    public boolean r0;
    public final ko s;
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
    
        if (r0.y4 == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00f6, code lost:
    
        if (r3.y4 != false) goto L41;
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
    public db2(Context context, e eVar, boolean z, f6c f6cVar) {
        super(context);
        boolean z2;
        int i;
        int i2;
        ?? r7;
        TLRPC.Chat chat;
        int i3;
        ujb[] ujbVarArr;
        int i4;
        i83 i83Var = i83.h;
        this.a = new fo0(0, this, i83Var, 320L, false);
        this.d = (byte) 42;
        AtomicReference atomicReference = new AtomicReference();
        this.n = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.w = atomicReference2;
        ujb[] ujbVarArr2 = new ujb[6];
        this.L = ujbVarArr2;
        this.M = new ld0((f6c) null);
        this.N = ztc.w0;
        this.O = true;
        this.P = cm.M(8.0f);
        this.Q = 0;
        this.S = -1;
        this.T = -1;
        this.V = new boolean[1];
        this.W = new boolean[1];
        this.b0 = -1;
        this.e0 = -1;
        this.i0 = false;
        this.l0 = new v61(this);
        this.m0 = new va2(this, (byte) 2);
        this.r0 = false;
        this.s0 = false;
        this.t0 = null;
        this.u0 = null;
        this.h0 = f6cVar;
        boolean z3 = eVar instanceof zw1;
        if (z3) {
            this.K = (zw1) eVar;
        }
        zw1 zw1Var = this.K;
        boolean z4 = zw1Var != null && ((i4 = zw1Var.j4) == 0 || i4 == 8) && !muc.B(zw1Var.j()) && (this.K.j() == null || this.K.j().id != 489000);
        za2 za2Var = new za2(this, context, eVar, z4, f6cVar);
        this.e = za2Var;
        if (z3 || (eVar instanceof lic)) {
            zw1 zw1Var2 = this.K;
            if (zw1Var2 == null || ((i = zw1Var2.j4) != 5 && i != 9 && i != 6 && i != 8 && !muc.w(zw1Var2.f))) {
                this.g0 = new e0b(eVar);
            }
            zw1 zw1Var3 = this.K;
            if (zw1Var3 != null) {
                if (zw1Var3.n8()) {
                    zw1 zw1Var4 = this.K;
                    if (zw1Var4.p4 != null) {
                    }
                    z2 = true;
                    this.f = z2;
                    if (z2) {
                        za2Var.setVisibility(8);
                    }
                }
                int i5 = this.K.j4;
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
        za2Var.setContentDescription(on6.M0(2131754793, null));
        za2Var.setRoundRadius(cm.M(21.0f));
        addView(za2Var);
        if (z4) {
            zw1 zw1Var5 = this.K;
            TLRPC.Chat chat2 = zw1Var5 != null ? zw1Var5.e : null;
            if (chat2 != null && chat2.linked_community_id != 0) {
                nkf.b(za2Var, 0.05f, 1.2f);
            }
            final byte b = 0;
            za2Var.setOnClickListener(new View.OnClickListener(this) { // from class: xa2
                public final /* synthetic */ db2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    db2 db2Var = this.b;
                    switch (b2) {
                        case 0:
                            if (!db2Var.d()) {
                                db2Var.e(true, false);
                                break;
                            }
                            break;
                        default:
                            db2Var.e(false, false);
                            break;
                    }
                }
            });
        }
        mu1 mu1Var = new mu1(context, atomicReference);
        this.h = mu1Var;
        mu1Var.setEllipsizeByGradient(true);
        m7c.W(mu1Var, j6c.u8, f6cVar);
        mu1Var.setTextSize(18);
        mu1Var.setGravity(3);
        mu1Var.setTypeface(cm.o());
        mu1Var.setLeftDrawableTopPadding(-cm.M(1.3f));
        mu1Var.setCanHideRightDrawable(false);
        mu1Var.setRightDrawableOutside(true);
        mu1Var.setPadding(0, cm.M(6.0f), 0, cm.M(12.0f));
        addView(mu1Var);
        if (o()) {
            ko koVar = new ko(context, true, true, true);
            this.s = koVar;
            koVar.b(0.3f, 320L, i83Var);
            koVar.setEllipsizeByGradient(true);
            int i6 = j6c.v8;
            m7c.U(koVar, i6, f6cVar);
            koVar.setTag(Integer.valueOf(i6));
            koVar.setTextSize(cm.M(14.0f));
            koVar.setGravity(3);
            koVar.setPadding(0, 0, cm.M(10.0f), 0);
            koVar.setTranslationY(-cm.M(1.0f));
            addView(koVar);
        } else {
            mu1 mu1Var2 = new mu1(context, atomicReference2);
            this.r = mu1Var2;
            mu1Var2.setEllipsizeByGradient(true);
            int i7 = j6c.v8;
            m7c.W(mu1Var2, i7, f6cVar);
            mu1Var2.setTag(Integer.valueOf(i7));
            mu1Var2.setTextSize(14);
            mu1Var2.setGravity(3);
            mu1Var2.setPadding(0, 0, cm.M(10.0f), 0);
            addView(mu1Var2);
        }
        if (this.K != null) {
            ImageView imageView = new ImageView(context);
            this.y = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setVisibility(8);
            imageView.setImageDrawable(new tm0());
            addView(imageView);
            ImageView imageView2 = new ImageView(context);
            this.x = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setVisibility(8);
            mbc mbcVar = new mbc(context, f6cVar);
            this.J = mbcVar;
            imageView2.setImageDrawable(mbcVar);
            mbcVar.k = true;
            mbcVar.b.setColor(0);
            addView(imageView2);
            this.a0 = z;
            imageView2.setOnClickListener(new wd1((Object) this, (Object) f6cVar, (byte) 13));
            if (z) {
                imageView2.setContentDescription(on6.M0(2131745107, null));
            } else {
                imageView2.setContentDescription(on6.M0(2131754921, null));
            }
            ImageView imageView3 = new ImageView(context);
            this.H = imageView3;
            imageView3.setImageResource(R.drawable.star_small_outline);
            m7c.s(imageView3, j6c.m8, f6cVar, PorterDuff.Mode.SRC_IN);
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
        zw1 zw1Var6 = this.K;
        if (zw1Var6 != null && ((i2 = zw1Var6.j4) == 0 || i2 == 8 || i2 == 3)) {
            if (zw1Var6.n8()) {
                zw1 zw1Var7 = this.K;
                if (!zw1Var7.A4) {
                }
            }
            if (!muc.B(this.K.j()) && (this.K.j() == null || this.K.j().id != 489000)) {
                r7 = 1;
                final char c = 1 == true ? 1 : 0;
                setOnClickListener(new View.OnClickListener(this) { // from class: xa2
                    public final /* synthetic */ db2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = c;
                        db2 db2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!db2Var.d()) {
                                    db2Var.e(true, false);
                                    break;
                                }
                                break;
                            default:
                                db2Var.e(false, false);
                                break;
                        }
                    }
                });
                chat = this.K.e;
                ujbVarArr2[0] = new xqc(r7);
                ujbVarArr2[r7] = new uk2(r7);
                ujbVarArr2[2] = new bpa(r7);
                ujbVarArr2[3] = new dw8(f6cVar, false);
                ujbVarArr2[4] = new b3a(r7);
                ujbVarArr2[5] = new uk2();
                i3 = 0;
                while (true) {
                    ujbVarArr = this.L;
                    if (i3 < ujbVarArr.length) {
                        break;
                    }
                    ujbVarArr[i3].c(chat != null ? r7 : false);
                    i3++;
                }
            }
            r7 = 1;
            chat = this.K.e;
            ujbVarArr2[0] = new xqc(r7);
            ujbVarArr2[r7] = new uk2(r7);
            ujbVarArr2[2] = new bpa(r7);
            ujbVarArr2[3] = new dw8(f6cVar, false);
            ujbVarArr2[4] = new b3a(r7);
            ujbVarArr2[5] = new uk2();
            i3 = 0;
            while (true) {
                ujbVarArr = this.L;
                if (i3 < ujbVarArr.length) {
                }
                ujbVarArr[i3].c(chat != null ? r7 : false);
                i3++;
            }
        }
        this.j0 = new pm(cm.M(24.0f), this.h);
        this.k0 = new pm(cm.M(17.0f), this.h);
    }

    private void setTypingAnimation(boolean z) {
        zw1 zw1Var = this.K;
        mu1 mu1Var = this.r;
        if (mu1Var != null) {
            int i = 0;
            ujb[] ujbVarArr = this.L;
            if (!z) {
                this.R = null;
                mu1Var.setLeftDrawable((Drawable) null);
                mu1Var.g(null, null);
                while (i < ujbVarArr.length) {
                    ujb ujbVar = ujbVarArr[i];
                    if (ujbVar != null) {
                        ujbVar.e();
                    }
                    i++;
                }
                return;
            }
            try {
                int intValue = ep7.s1(this.N).D1(zw1Var.a(), zw1Var.v4).intValue();
                ujb ujbVar2 = ujbVarArr[intValue];
                if (ujbVar2 != null) {
                    f6c f6cVar = this.h0;
                    if (intValue == 5) {
                        mu1Var.g(ujbVar2, "**oo**");
                        ujbVarArr[intValue].b(j6c.u0(j6c.ja, f6cVar));
                        mu1Var.setLeftDrawable((Drawable) null);
                    } else {
                        mu1Var.g(null, null);
                        ujbVarArr[intValue].b(j6c.u0(j6c.ja, f6cVar));
                        mu1Var.setLeftDrawable(ujbVarArr[intValue]);
                    }
                    this.R = ujbVarArr[intValue];
                    while (i < ujbVarArr.length) {
                        ujb ujbVar3 = ujbVarArr[i];
                        if (ujbVar3 != null) {
                            if (i == intValue) {
                                ujbVar3.d();
                            } else {
                                ujbVar3.e();
                            }
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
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
        zw1 zw1Var = this.K;
        if (zw1Var != null) {
            TLRPC.User j = zw1Var.j();
            TLRPC.Chat chat = zw1Var.e;
            if (zw1Var.j4 == 3) {
                long k7 = zw1Var.k7();
                if (k7 >= 0) {
                    user = zw1Var.getMessagesController().X1(Long.valueOf(k7));
                    chat = null;
                } else {
                    chat = zw1Var.getMessagesController().M0(Long.valueOf(-k7));
                    user = null;
                }
            } else {
                user = j;
            }
            ld0 ld0Var = this.M;
            za2 za2Var = this.e;
            if (user == null) {
                if (!dg2.p0(chat)) {
                    if (chat != null) {
                        ld0Var.p = 1.0f;
                        ld0Var.p(chat);
                        if (za2Var != null) {
                            za2Var.setAnimatedEmojiDrawable(null);
                            za2Var.g(chat, ld0Var);
                            if (chat.forum) {
                                M = cm.M(ep7.s1(ztc.w0).O1().J(-chat.id) ? 11.0f : 16.0f);
                            } else {
                                M = cm.M(21.0f);
                            }
                            za2Var.setRoundRadius(M);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long c = zw1Var.c();
                int i = this.N;
                if (!dg2.A(i, chat, 24) || c == 0) {
                    za2Var.setAnimatedEmojiDrawable(null);
                    lw4.n(i, chat, ld0Var, za2Var);
                } else if (c > 0) {
                    TLRPC.User X1 = zw1Var.getMessagesController().X1(Long.valueOf(c));
                    ld0Var.q(X1);
                    za2Var.setAnimatedEmojiDrawable(null);
                    za2Var.g(X1, ld0Var);
                } else {
                    TLRPC.Chat M0 = zw1Var.getMessagesController().M0(Long.valueOf(-c));
                    ld0Var.p(M0);
                    za2Var.setAnimatedEmojiDrawable(null);
                    za2Var.g(M0, ld0Var);
                }
                za2Var.setRoundRadius(cm.M(21.0f));
                return;
            }
            ld0Var.q(user);
            if (muc.B(user)) {
                ld0Var.p = 0.8f;
                ld0Var.f(12);
                if (za2Var != null) {
                    za2Var.setAnimatedEmojiDrawable(null);
                    za2Var.m(null, null, ld0Var, user);
                    return;
                }
                return;
            }
            if (muc.u(user)) {
                ld0Var.p = 0.8f;
                ld0Var.f(21);
                if (za2Var != null) {
                    za2Var.setAnimatedEmojiDrawable(null);
                    za2Var.m(null, null, ld0Var, user);
                    return;
                }
                return;
            }
            if (muc.D(user) && zw1Var.j4 == 3) {
                ld0Var.p = 0.8f;
                ld0Var.f(22);
                if (za2Var != null) {
                    za2Var.setAnimatedEmojiDrawable(null);
                    za2Var.m(null, null, ld0Var, user);
                    return;
                }
                return;
            }
            if (!muc.D(user)) {
                ld0Var.p = 1.0f;
                if (za2Var != null) {
                    za2Var.setAnimatedEmojiDrawable(null);
                    za2Var.a.U(user, ld0Var, null, true, 3, false);
                    return;
                }
                return;
            }
            ld0Var.p = 0.8f;
            ld0Var.f(1);
            if (za2Var != null) {
                za2Var.setAnimatedEmojiDrawable(null);
                za2Var.m(null, null, ld0Var, user);
            }
        }
    }

    public final pm c(long j) {
        if (j == 0) {
            return null;
        }
        pm pmVar = this.k0;
        pmVar.j(j, false);
        pmVar.k(Integer.valueOf(j6c.u0(j6c.ii, this.h0)));
        int M = cm.M(1.0f);
        pmVar.M = 0;
        pmVar.N = M;
        return pmVar;
    }

    public boolean d() {
        return false;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.V1) {
            int connectionState = ConnectionsManager.getInstance(this.N).getConnectionState();
            if (this.c0 != connectionState) {
                this.c0 = connectionState;
                l();
                return;
            }
            return;
        }
        if (i != v18.n4) {
            if (i == v18.j3) {
                n(true);
            }
        } else {
            mu1 mu1Var = this.h;
            if (mu1Var != null) {
                mu1Var.invalidate();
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
                RectF rectF = cm.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-cm.M(3.0f), -cm.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z2) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - cm.O(0.33f), imageView.getScaleX() * cm.O(12.0f), j6c.ym);
                }
                if (z) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * cm.O(7.66f), j6c.ym);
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
        zw1 zw1Var;
        TLRPC.Chat chat;
        ImageReceiver imageReceiver;
        String str;
        py5 z4;
        long j;
        f22 f22Var;
        Drawable s;
        TLRPC.User X1;
        za2 za2Var = this.e;
        if (z) {
            if (!cm.R1()) {
                Point point = cm.q;
                if (point.x <= point.y) {
                }
            }
            z3 = false;
            zw1Var = this.K;
            TLRPC.User j2 = zw1Var.j();
            chat = zw1Var.e;
            boolean z5 = chat == null && chat.monoforum;
            if (chat != null && chat.monoforum) {
                chat = zw1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
                if (chat != null) {
                    return;
                }
                if (zw1Var.p7() != 0 && (X1 = zw1Var.getMessagesController().X1(Long.valueOf(zw1Var.p7()))) != null) {
                    chat = null;
                    j2 = X1;
                }
            }
            imageReceiver = za2Var.getImageReceiver();
            str = imageReceiver.U;
            z4 = py5.z();
            if (str != null && !z4.F(str, false)) {
                s = imageReceiver.s();
                if ((s instanceof BitmapDrawable) && !(s instanceof gn)) {
                    z4.L((BitmapDrawable) s, str, false);
                }
            }
            if (!zw1Var.y4) {
                if (chat != null) {
                    zw1Var.presentFragment(ProfileActivity.i3(-chat.id), z2);
                    return;
                }
                return;
            }
            e0b e0bVar = this.g0;
            if (j2 == null) {
                boolean z6 = z3;
                if (chat != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (zw1Var.j4 == 3) {
                        bundle.putLong("topic_id", zw1Var.k7());
                    } else if (zw1Var.A4) {
                        bundle.putLong("topic_id", zw1Var.p4.f1());
                    }
                    ProfileActivity profileActivity = new ProfileActivity(bundle, e0bVar);
                    if (!z5) {
                        profileActivity.J3(zw1Var.v8);
                    }
                    profileActivity.Q3(z6 ? 2 : 1);
                    zw1Var.presentFragment(profileActivity, z2);
                    return;
                }
                return;
            }
            if (j2.id != 489000) {
                Bundle bundle2 = new Bundle();
                if (muc.D(j2)) {
                    e eVar = e0bVar.x;
                    int[] iArr = e0bVar.c;
                    int i = 0;
                    while (true) {
                        if (i < iArr.length) {
                            if (iArr[i] > 0) {
                                break;
                            } else {
                                i++;
                            }
                        } else if (!e0bVar.f && (eVar == null || e0bVar.r != eVar.getUserConfig().e() || e0bVar.s != 0 || !eVar.getMessagesController().F1().e())) {
                            return;
                        }
                    }
                    bundle2.putLong("dialog_id", zw1Var.a());
                    if (zw1Var.j4 == 3) {
                        bundle2.putLong("topic_id", zw1Var.k7());
                    }
                    uy6 uy6Var = new uy6(bundle2, e0bVar);
                    uy6Var.c = zw1Var.v8;
                    zw1Var.presentFragment(uy6Var, z2);
                    return;
                }
                if (zw1Var.j4 != 0 || z5 || muc.w(j2)) {
                    j = 0;
                } else {
                    j = 0;
                    nt0 m0 = nt0.m0(zw1Var.getCurrentAccount(), j2.id);
                    if (m0 != null) {
                        zw1Var.presentFragment(m0, z2);
                        return;
                    }
                }
                boolean z7 = z3;
                if (zw1Var.j4 == 3) {
                    long k7 = zw1Var.k7();
                    bundle2.putBoolean("saved", true);
                    if (k7 >= j) {
                        bundle2.putLong("user_id", k7);
                    } else {
                        bundle2.putLong("chat_id", -k7);
                    }
                } else {
                    bundle2.putLong("user_id", j2.id);
                    if (this.x != null && !z5) {
                        bundle2.putLong("dialog_id", zw1Var.a());
                    }
                }
                if (muc.w(j2)) {
                    bundle2.putLong("topic_id", zw1Var.c());
                }
                m7 m7Var = zw1Var.c2;
                bundle2.putBoolean("reportSpam", (m7Var == null || (f22Var = zw1Var.e1) == null || !f22Var.e(m7Var) || zw1Var.f2.getVisibility() == 8) ? false : true);
                bundle2.putInt("actionBarColor", j6c.u0(j6c.m8, this.h0));
                ProfileActivity profileActivity2 = new ProfileActivity(bundle2, e0bVar);
                if (!z5) {
                    profileActivity2.R3(zw1Var.w8, zw1Var.x8, zw1Var.y8);
                }
                profileActivity2.Q3(z7 ? 2 : 1);
                zw1Var.presentFragment(profileActivity2, z2);
                return;
            }
            return;
        }
        z3 = z;
        zw1Var = this.K;
        TLRPC.User j22 = zw1Var.j();
        chat = zw1Var.e;
        if (chat == null) {
        }
        if (chat != null) {
            chat = zw1Var.getMessagesController().M0(Long.valueOf(chat.linked_monoforum_id));
            if (chat != null) {
            }
        }
        imageReceiver = za2Var.getImageReceiver();
        str = imageReceiver.U;
        z4 = py5.z();
        if (str != null) {
            s = imageReceiver.s();
            if (s instanceof BitmapDrawable) {
                z4.L((BitmapDrawable) s, str, false);
            }
        }
        if (!zw1Var.y4) {
        }
    }

    public final void g(int i, boolean z) {
        mbc mbcVar = this.J;
        if (mbcVar != null) {
            boolean z2 = this.q0;
            if (i != 0 || this.a0) {
                fo0 fo0Var = this.a;
                if (z2) {
                    fo0Var.a(false, z);
                } else {
                    fo0Var.a(true, z);
                    mbcVar.b(i);
                }
            }
        }
    }

    public xf0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.e0;
    }

    public int getLeftPadding() {
        return this.P;
    }

    public e0b getSharedMediaPreloader() {
        return this.g0;
    }

    public TextPaint getSubtitlePaint() {
        mu1 mu1Var = this.r;
        return mu1Var != null ? mu1Var.getTextPaint() : this.s.getPaint();
    }

    public View getSubtitleTextView() {
        mu1 mu1Var = this.r;
        if (mu1Var != null) {
            return mu1Var;
        }
        ko koVar = this.s;
        if (koVar != null) {
            return koVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public t3b getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        mu1 mu1Var = this.h;
        float max = mu1Var != null ? Math.max(0.0f, mu1Var.getExactWidthIncludeDrawables()) : 0.0f;
        mu1 mu1Var2 = this.r;
        if (mu1Var2 != null) {
            max = Math.max(max, mu1Var2.getExactWidthIncludeDrawables());
        }
        za2 za2Var = this.e;
        return (int) (max + ((za2Var == null || za2Var.getVisibility() != 0) ? cm.M(34.0f) : cm.M(70.0f)));
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        if (charSequence != null) {
            charSequence = m14.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.s0 = false;
        if (z || z2 || z3) {
            this.s0 = true;
            int i = z ? 0 : z2 ? 1 : 2;
            if (!(this.h.getRightDrawable2() instanceof oaa) || ((oaa) this.h.getRightDrawable2()).f != i) {
                oaa oaaVar = new oaa(i);
                oaaVar.b(j6c.u0(i == 2 ? j6c.j7 : j6c.v8, this.h0));
                this.h.j(oaaVar);
                this.u0 = on6.M0(i == 2 ? 2131744870 : 2131745466, null);
                this.r0 = true;
            }
        } else if (z4) {
            Drawable mutate = getResources().getDrawable(R.drawable.verified_area).mutate();
            this.w0 = mutate;
            int i2 = j6c.ii;
            f6c f6cVar = this.h0;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            m7c.x(this, mutate, i2, f6cVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.verified_check).mutate();
            this.x0 = mutate2;
            m7c.x(this, mutate2, j6c.ji, this.h0, mode);
            this.h.j(new pq2(this.w0, this.x0));
            this.r0 = true;
            this.u0 = on6.M0(2131754734, null);
        } else if (this.h.getRightDrawable2() instanceof oaa) {
            this.h.j(null);
            this.r0 = false;
            this.u0 = null;
        }
        if (z5 || gl3.f(emojiStatus) != 0) {
            if ((this.h.getRightDrawable() instanceof qm) && (((qm) this.h.getRightDrawable()).a instanceof rm)) {
                ((rm) ((qm) this.h.getRightDrawable()).a).o(this.h);
            }
            if (gl3.f(emojiStatus) != 0) {
                this.j0.j(gl3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
                this.v0 = mutate3;
                m7c.x(this, mutate3, j6c.ii, this.h0, PorterDuff.Mode.MULTIPLY);
                this.j0.g(this.v0, z6);
            } else {
                this.j0.g(null, z6);
            }
            this.j0.k(Integer.valueOf(j6c.u0(j6c.ii, this.h0)));
            this.h.i(this.j0);
            this.r0 = false;
            this.t0 = on6.M0(2131754797, null);
        } else {
            this.h.i(null);
            this.t0 = null;
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.o(z6);
        }
    }

    public final void i(int i, int i2) {
        mu1 mu1Var = this.h;
        m7c.q(mu1Var);
        mu1 mu1Var2 = this.r;
        m7c.q(mu1Var2);
        mu1Var.setTextColor(i);
        mu1Var2.setTextColor(i2);
        mu1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        mu1 mu1Var = this.h;
        mu1Var.setLeftDrawable(drawable);
        if (!this.r0 && !this.s0) {
            if (drawable2 != null) {
                this.u0 = on6.M0(2131747507, null);
            } else {
                this.u0 = null;
            }
            mu1Var.j(drawable2);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        ld0 ld0Var = this.M;
        ld0Var.q(user);
        boolean B = muc.B(user);
        za2 za2Var = this.e;
        if (B) {
            ld0Var.f(12);
            ld0Var.p = 0.8f;
            if (za2Var != null) {
                za2Var.m(null, null, ld0Var, user);
                return;
            }
            return;
        }
        if (muc.u(user)) {
            ld0Var.f(21);
            ld0Var.p = 0.8f;
            if (za2Var != null) {
                za2Var.m(null, null, ld0Var, user);
                return;
            }
            return;
        }
        if (!muc.D(user) || z) {
            ld0Var.p = 1.0f;
            if (za2Var != null) {
                za2Var.g(user, ld0Var);
                return;
            }
            return;
        }
        ld0Var.f(1);
        ld0Var.p = 0.8f;
        if (za2Var != null) {
            za2Var.m(null, null, ld0Var, user);
        }
    }

    public final void l() {
        int i = this.c0;
        String M0 = i == 2 ? on6.M0(2131742730, null) : i == 1 ? on6.M0(2131751768, null) : i == 5 ? on6.M0(2131743332, null) : i == 4 ? on6.M0(2131751766, null) : null;
        f6c f6cVar = this.h0;
        ko koVar = this.s;
        mu1 mu1Var = this.r;
        if (M0 == null) {
            CharSequence charSequence = this.d0;
            if (charSequence != null) {
                if (mu1Var != null) {
                    mu1Var.k(charSequence);
                    this.d0 = null;
                    Integer num = this.f0;
                    if (num != null) {
                        mu1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.e0;
                        if (i2 >= 0) {
                            m7c.W(mu1Var, i2, f6cVar);
                            mu1Var.setTag(Integer.valueOf(this.e0));
                        }
                    }
                } else if (koVar != null) {
                    koVar.c(charSequence, !on6.a0, true);
                    this.d0 = null;
                    Integer num2 = this.f0;
                    if (num2 != null) {
                        koVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.e0;
                        if (i3 >= 0) {
                            m7c.U(koVar, i3, f6cVar);
                            koVar.setTag(Integer.valueOf(this.e0));
                        }
                    }
                }
            }
        } else if (mu1Var != null) {
            if (this.d0 == null) {
                this.d0 = mu1Var.getText();
            }
            mu1Var.k(M0);
            Integer num3 = this.f0;
            if (num3 != null) {
                mu1Var.setTextColor(num3.intValue());
            } else {
                int i4 = j6c.v8;
                m7c.W(mu1Var, i4, f6cVar);
                mu1Var.setTag(Integer.valueOf(i4));
            }
        } else if (koVar != null) {
            if (this.d0 == null) {
                this.d0 = koVar.getText();
            }
            koVar.c(M0, !on6.a0, true);
            Integer num4 = this.f0;
            if (num4 != null) {
                koVar.setTextColor(num4.intValue());
            } else {
                int i5 = j6c.v8;
                m7c.U(koVar, i5, f6cVar);
                koVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void m() {
        TLRPC.UserStatus userStatus;
        boolean z;
        zw1 zw1Var = this.K;
        if (zw1Var != null) {
            this.b0 = 0;
            TLRPC.ChatFull chatFull = zw1Var.v8;
            if (chatFull != null) {
                int i = this.N;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (!(chatFull instanceof TLRPC.TL_chatFull) && (!((z = chatFull instanceof TLRPC.TL_channelFull)) || chatFull.participants_count > 200 || chatFull.participants == null)) {
                    if (!z || chatFull.participants_count <= 200) {
                        return;
                    }
                    this.b0 = chatFull.online_count;
                    return;
                }
                for (int i2 = 0; i2 < chatFull.participants.participants.size(); i2++) {
                    TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == ztc.h(i).e()) && X1.status.expires > 10000)) {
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
        TLRPC.ChatParticipants chatParticipants;
        int i2;
        String S;
        int i3;
        int i4;
        int i5;
        ArrayList l;
        int i6;
        f6c f6cVar = this.h0;
        boolean[] zArr = this.V;
        ko koVar = this.s;
        mu1 mu1Var = this.r;
        mu1 mu1Var2 = this.h;
        int i7 = this.N;
        zw1 zw1Var = this.K;
        if (zw1Var != null) {
            if (zw1Var.j4 == 6) {
                String str = zw1Var.h4.link;
                r61[] r61VarArr = r61.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User j = zw1Var.j();
            TLRPC.Chat chat = zw1Var.e;
            boolean z4 = muc.D(j) && zw1Var.j4 == 0 && zw1Var.getMessagesController().F1().c() >= 3 && (this.y0 || ep7.e1().getInt("savedmsgschatshint", 0) < 3);
            if (((muc.D(j) && !z4) || muc.B(j) || ((j != null && j.id == 489000) || ((i = zw1Var.j4) != 0 && i != 8))) && zw1Var.j4 != 3) {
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
                    ep7.e1().edit().putInt("savedmsgschatshint", ep7.e1().getInt("savedmsgschatshint", i6) + 1).apply();
                    this.y0 = true;
                }
            }
            CharSequence C1 = ep7.s1(i7).C1(zw1Var.a(), zw1Var.v4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z4;
            if (C1 != null && C1.length() != 0 && (!dg2.T(chat) || chat.megagroup)) {
                if (zw1Var.n8() && mu1Var2.getTag() != null) {
                    mu1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.U;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.U = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(mu1Var2, (Property<mu1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 1.0f));
                        this.U.addListener(new cb2(this, (byte) 1));
                        this.U.setDuration(180L);
                        this.U.start();
                    } else {
                        mu1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer D1 = ep7.s1(i7).D1(zw1Var.a(), zw1Var.v4);
                charSequence = (D1 == null || D1.intValue() != 5) ? C1 : m14.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                setTypingAnimation(true);
                z3 = true;
            } else {
                if (zw1Var.n8() && !zw1Var.A4) {
                    if (mu1Var2.getTag() == null) {
                        mu1Var2.setTag(1);
                        AnimatorSet animatorSet3 = this.U;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.U = null;
                        }
                        if (!z) {
                            mu1Var2.setTranslationY(cm.M(9.7f));
                            getSubtitleTextView().setAlpha(0.0f);
                            getSubtitleTextView().setVisibility(4);
                            return;
                        } else {
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            this.U = animatorSet4;
                            animatorSet4.playTogether(ObjectAnimator.ofFloat(mu1Var2, (Property<mu1, Float>) property2, cm.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), (Property<View, Float>) property, 0.0f));
                            this.U.addListener(new cb2(this, (byte) 0));
                            this.U.setDuration(180L);
                            this.U.start();
                            return;
                        }
                    }
                    return;
                }
                setTypingAnimation(false);
                int i8 = zw1Var.j4;
                if (i8 != 8) {
                    if (i8 == 3) {
                        caa F1 = zw1Var.getMessagesController().F1();
                        long k7 = zw1Var.k7();
                        ArrayList arrayList = F1.j;
                        int i9 = 0;
                        while (true) {
                            if (i9 >= arrayList.size()) {
                                i5 = 0;
                                break;
                            }
                            baa baaVar = (baa) arrayList.get(i9);
                            if (baaVar.a == k7) {
                                i5 = baaVar.e;
                                break;
                            }
                            i9++;
                        }
                        charSequence = on6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (zw1Var.A4 && chat != null) {
                            TLRPC.TL_forumTopic f = ep7.s1(i7).m4.f(chat.id, zw1Var.c());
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
                                G = on6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = on6.a0(null, null, 2131743534, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = zw1Var.v8;
                            int i10 = this.b0;
                            if (dg2.T(chat)) {
                                if (chatFull == null || (i2 = chatFull.participants_count) == 0) {
                                    G = chat.megagroup ? chatFull == null ? on6.M0(2131748461, null).toLowerCase() : chat.has_geo ? on6.M0(2131748324, null).toLowerCase() : dg2.t0(chat) ? on6.M0(2131748320, null).toLowerCase() : on6.M0(2131748323, null).toLowerCase() : dg2.t0(chat) ? on6.M0(2131752282, null).toLowerCase() : on6.M0(2131752293, null).toLowerCase();
                                } else if (chat.megagroup) {
                                    G = i10 > 1 ? ny6.m(on6.G(i2, "Members", new Object[0]), ", ", on6.G(Math.min(i10, chatFull.participants_count), "OnlineCount", new Object[0])) : on6.G(i2, "Members", new Object[0]);
                                } else {
                                    int[] iArr = new int[1];
                                    boolean D12 = cm.D1();
                                    int i11 = chatFull.participants_count;
                                    if (D12) {
                                        iArr[0] = i11;
                                        S = String.valueOf(i11);
                                    } else {
                                        S = on6.S(iArr, i11);
                                    }
                                    G = chat.megagroup ? on6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S) : on6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                }
                            } else if (dg2.k0(chat)) {
                                G = on6.M0(2131742248, null);
                            } else if (dg2.l0(chat)) {
                                G = on6.M0(2131742254, null);
                            } else {
                                int i12 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i12 = chatParticipants.participants.size();
                                }
                                G = (i10 <= 1 || i12 == 0) ? on6.G(i12, "Members", new Object[0]) : ny6.m(on6.G(i12, "Members", new Object[0]), ", ", on6.G(i10, "OnlineCount", new Object[0]));
                            }
                        } else {
                            if (j != null) {
                                TLRPC.User X1 = ep7.s1(i7).X1(Long.valueOf(j.id));
                                if (X1 != null) {
                                    j = X1;
                                }
                                if (!muc.B(j)) {
                                    long j2 = j.id;
                                    if (j2 != 489000) {
                                        if (j2 == ztc.h(i7).e()) {
                                            charSequence = z5 ? cm.G2(on6.M0(2131745496, null), false) : on6.M0(2131752148, null);
                                        } else {
                                            long j3 = j.id;
                                            if (j3 == 333000 || j3 == 777000 || j3 == 42777) {
                                                z2 = false;
                                                charSequence = on6.M0(2131745159, null);
                                            } else if (ep7.K2(j)) {
                                                charSequence = on6.M0(2131743845, null);
                                            } else if (j.bot) {
                                                int i13 = j.bot_active_users;
                                                charSequence = i13 != 0 ? on6.H(',', "BotUsers", i13) : muc.e(j);
                                            } else {
                                                zArr[0] = false;
                                                charSequence = on6.d0(i7, j, zArr, this.i0 ? this.W : null);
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
                } else if (zw1Var.l4) {
                    charSequence = on6.M0(2131752178, null);
                    z3 = false;
                } else {
                    if (zw1Var.c() == 0) {
                        khc khcVar = zw1Var.getMessagesController().m4;
                        long j4 = -zw1Var.a();
                        int size = (!khcVar.e(j4) || (l = khcVar.l(j4)) == null) ? 0 : l.size();
                        G = size > 0 ? on6.H(',', "Chats", size) : on6.M0(2131752178, null);
                    } else {
                        TLRPC.TL_forumTopic f2 = ep7.s1(i7).m4.f(chat.id, zw1Var.c());
                        int i14 = f2 != null ? f2.totalMessagesCount : 0;
                        G = i14 > 0 ? on6.G(i14, "messages", Integer.valueOf(i14)) : on6.a0(null, null, 2131743534, lw4.i(i7, chat, false));
                    }
                    charSequence = G;
                    z3 = false;
                }
            }
            this.e0 = z3 ? j6c.ja : j6c.v8;
            if (this.d0 != null) {
                this.d0 = charSequence;
            } else if (mu1Var != null) {
                mu1Var.k(charSequence);
                Integer num = this.f0;
                if (num == null) {
                    m7c.W(mu1Var, this.e0, f6cVar);
                    mu1Var.setTag(Integer.valueOf(this.e0));
                } else {
                    mu1Var.setTextColor(num.intValue());
                }
            } else {
                koVar.c(charSequence, z, true);
                Integer num2 = this.f0;
                if (num2 == null) {
                    m7c.U(koVar, this.e0, f6cVar);
                    koVar.setTag(Integer.valueOf(this.e0));
                } else {
                    koVar.setTextColor(num2.intValue());
                }
            }
            a aVar = this.D0;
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
        zw1 zw1Var = this.K;
        if (zw1Var != null) {
            int i = this.N;
            v18.f(i).b(this, v18.V1);
            v18.e().b(this, v18.n4);
            if (zw1Var.j4 == 3) {
                v18.f(i).b(this, v18.j3);
            }
            this.c0 = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        pm pmVar = this.j0;
        if (pmVar != null) {
            pmVar.a();
        }
        pm pmVar2 = this.k0;
        if (pmVar2 != null) {
            pmVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zw1 zw1Var = this.K;
        if (zw1Var != null) {
            int i = this.N;
            v18.f(i).n(this, v18.V1);
            v18.e().n(this, v18.n4);
            if (zw1Var.j4 == 3) {
                v18.f(i).n(this, v18.j3);
            }
        }
        pm pmVar = this.j0;
        if (pmVar != null) {
            pmVar.b();
        }
        pm pmVar2 = this.k0;
        if (pmVar2 != null) {
            pmVar2.b();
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
        mu1 mu1Var = this.r;
        if (mu1Var != null) {
            sb.append(mu1Var.getText());
        } else {
            ko koVar = this.s;
            if (koVar != null) {
                sb.append(koVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, on6.M0(2131747392, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        za2 za2Var = this.e;
        int measuredHeight = (((currentActionBarHeight - za2Var.getMeasuredHeight()) - 2) / 2) + (this.O ? cm.m : 0);
        int M = cm.M(this.p0 ? 23.66f : 24.0f) + measuredHeight;
        int i5 = this.P + 1;
        int i6 = measuredHeight + 1;
        za2Var.layout(i5, i6, za2Var.getMeasuredWidth() + i5, za2Var.getMeasuredHeight() + i6);
        int i7 = this.P;
        int visibility = za2Var.getVisibility();
        boolean z2 = this.p0;
        int M2 = i7 + cm.M(visibility == 0 ? z2 ? 49.66f : 55.0f : z2 ? 13.0f : 1.0f) + this.Q;
        t3b t3bVar = (t3b) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        mu1 mu1Var = this.h;
        if (visibility2 != 8) {
            mu1Var.layout(M2, (cm.M(1.66f) + measuredHeight) - mu1Var.getPaddingTop(), mu1Var.getMeasuredWidth() + M2, mu1Var.getPaddingBottom() + ((cm.M(1.66f) + (mu1Var.getTextHeight() + measuredHeight)) - mu1Var.getPaddingTop()));
            if (t3bVar != null) {
                t3bVar.layout(M2, cm.M(1.66f) + measuredHeight, t3bVar.getMeasuredWidth() + M2, cm.M(1.66f) + t3bVar.getTextHeight() + measuredHeight);
            }
        } else {
            mu1Var.layout(M2, (cm.M(11.0f) + measuredHeight) - mu1Var.getPaddingTop(), mu1Var.getMeasuredWidth() + M2, mu1Var.getPaddingBottom() + ((cm.M(11.0f) + (mu1Var.getTextHeight() + measuredHeight)) - mu1Var.getPaddingTop()));
            if (t3bVar != null) {
                t3bVar.layout(M2, cm.M(10.0f) + measuredHeight, t3bVar.getMeasuredWidth() + M2, cm.M(10.0f) + t3bVar.getTextHeight() + measuredHeight);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(cm.M(29.0f) + this.P, cm.M(27.33f) + measuredHeight, imageView.getMeasuredWidth() + cm.M(29.0f) + this.P, imageView.getMeasuredHeight() + cm.M(27.33f) + measuredHeight);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(cm.M(19.333f) + this.P, measuredHeight - cm.M(8.0f), imageView2.getMeasuredWidth() + cm.M(19.333f) + this.P, imageView2.getMeasuredHeight() + (measuredHeight - cm.M(8.0f)));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.layout(cm.M(28.0f) + this.P, cm.M(24.0f) + measuredHeight, imageView3.getMeasuredWidth() + cm.M(28.0f) + this.P, imageView3.getMeasuredHeight() + cm.M(24.0f) + measuredHeight);
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.layout(cm.M(28.0f) + this.P, cm.M(24.0f) + measuredHeight, imageView4.getMeasuredWidth() + cm.M(28.0f) + this.P, imageView4.getMeasuredHeight() + cm.M(24.0f) + measuredHeight);
        }
        mu1 mu1Var2 = this.r;
        if (mu1Var2 != null) {
            mu1Var2.layout(M2, M, mu1Var2.getMeasuredWidth() + M2, mu1Var2.getTextHeight() + M);
        } else {
            ko koVar = this.s;
            if (koVar != null) {
                koVar.layout(M2, M, koVar.getMeasuredWidth() + M2, koVar.getTextHeight() + M);
            }
        }
        t3b t3bVar2 = (t3b) this.w.get();
        if (t3bVar2 != null) {
            t3bVar2.layout(M2, M, t3bVar2.getMeasuredWidth() + M2, t3bVar2.getTextHeight() + M);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        za2 za2Var = this.e;
        int M = size - cm.M((za2Var.getVisibility() == 0 ? 54 : 0) + 16);
        float f = this.d;
        za2Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(f) - 2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(f) - 2, TLObject.FLAG_30));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), TLObject.FLAG_31);
        mu1 mu1Var = this.h;
        mu1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        ko koVar = this.s;
        mu1 mu1Var2 = this.r;
        if (mu1Var2 != null) {
            mu1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_31));
        } else if (koVar != null) {
            koVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_31));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(cm.M(14.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(14.0f), TLObject.FLAG_30));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(cm.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(34.0f), TLObject.FLAG_30));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i3 = this.S;
        AtomicReference atomicReference = this.n;
        if (i3 != -1 && i3 != size && i3 > size) {
            this.T = i3;
            View view = (t3b) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            t3b t3bVar = new t3b(getContext());
            atomicReference.set(t3bVar);
            int i4 = j6c.u8;
            f6c f6cVar = this.h0;
            m7c.W(t3bVar, i4, f6cVar);
            t3bVar.setTextSizePx(cm.M(this.p0 ? 17.5f : 18.0f));
            t3bVar.setGravity(3);
            t3bVar.setTypeface(cm.o());
            t3bVar.setLeftDrawableTopPadding(-cm.M(1.3f));
            t3bVar.i(mu1Var.getRightDrawable());
            t3bVar.j(mu1Var.getRightDrawable2());
            t3bVar.setRightDrawableOutside(mu1Var.getRightDrawableOutside());
            t3bVar.setLeftDrawable(mu1Var.getLeftDrawable());
            t3bVar.l(mu1Var.getText(), false);
            ViewPropertyAnimator duration = t3bVar.animate().alpha(0.0f).setDuration(350L);
            i83 i83Var = i83.h;
            duration.setInterpolator(i83Var).withEndAction(new va2(this, (byte) 0)).start();
            addView(t3bVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (t3b) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            t3b t3bVar2 = new t3b(getContext());
            atomicReference2.set(t3bVar2);
            int i5 = j6c.v8;
            m7c.W(t3bVar2, i5, f6cVar);
            t3bVar2.setTag(Integer.valueOf(i5));
            t3bVar2.setTextSizePx(cm.M(this.p0 ? 13.5f : 14.0f));
            t3bVar2.setGravity(3);
            if (mu1Var2 != null) {
                t3bVar2.l(mu1Var2.getText(), false);
            } else if (koVar != null) {
                t3bVar2.l(koVar.getText(), false);
            }
            t3bVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(i83Var).withEndAction(new va2(this, (byte) 1)).start();
            addView(t3bVar2);
            setClipChildren(false);
        }
        t3b t3bVar3 = (t3b) atomicReference.get();
        if (t3bVar3 != null) {
            t3bVar3.measure(wz8.f((za2Var.getVisibility() == 0 ? 54 : 0) + 16, this.T, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), TLObject.FLAG_31));
        }
        this.S = size;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        v61 v61Var = this.l0;
        va2 va2Var = this.m0;
        if (action == 0 && a()) {
            this.n0 = true;
            v61Var.c(true);
            cm.r(va2Var);
            cm.g3(va2Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.n0) {
            v61Var.c(false);
            this.n0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            cm.r(va2Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.D0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        ld0 ld0Var = this.M;
        ld0Var.p(chat);
        za2 za2Var = this.e;
        if (za2Var != null) {
            za2Var.g(chat, ld0Var);
            za2Var.setRoundRadius(cm.M(dg2.c0(chat) ? (chat == null || !ep7.s1(ztc.w0).O1().J(-chat.id)) ? 16.0f : 11.0f : 21.0f));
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
            mu1 mu1Var = this.r;
            if (mu1Var != null) {
                mu1Var.k(charSequence);
            } else {
                ko koVar = this.s;
                if (koVar != null) {
                    koVar.setText(charSequence);
                }
            }
        } else {
            this.d0 = charSequence;
        }
        a aVar = this.D0;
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

    @Override // c6c
    public final void updateColors() {
        ujb ujbVar = this.R;
        f6c f6cVar = this.h0;
        if (ujbVar != null) {
            ujbVar.b(j6c.u0(j6c.ja, f6cVar));
        }
        Drawable drawable = this.v0;
        if (drawable != null) {
            int u0 = j6c.u0(j6c.ii, f6cVar);
            PorterDuffColorFilter porterDuffColorFilter = this.z0;
            if (porterDuffColorFilter == null || u0 != this.B0) {
                this.B0 = u0;
                porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        pm pmVar = this.k0;
        if (pmVar != null) {
            pmVar.k(Integer.valueOf(j6c.u0(j6c.ii, f6cVar)));
        }
        pm pmVar2 = this.j0;
        if (pmVar2 != null) {
            pmVar2.k(Integer.valueOf(j6c.u0(j6c.ii, f6cVar)));
        }
        Drawable drawable2 = this.w0;
        if (drawable2 != null) {
            int u02 = j6c.u0(j6c.ii, f6cVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.z0;
            if (porterDuffColorFilter2 == null || u02 != this.B0) {
                this.B0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.x0 != null) {
            int u03 = j6c.u0(j6c.ji, f6cVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.A0;
            if (porterDuffColorFilter3 == null || u03 != this.C0) {
                this.C0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.A0 = porterDuffColorFilter3;
            }
            this.x0.setColorFilter(porterDuffColorFilter3);
        }
        mu1 mu1Var = this.h;
        if (mu1Var != null) {
            try {
                if (mu1Var.getRightDrawable2() instanceof oaa) {
                    oaa oaaVar = (oaa) mu1Var.getRightDrawable2();
                    oaaVar.b(j6c.u0(oaaVar.f == 2 ? j6c.j7 : j6c.v8, f6cVar));
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        invalidate();
    }

    public void f() {
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
