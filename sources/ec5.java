// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ec5 extends FrameLayout implements kd5 {
    public ec7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final be2 G;
    public int G0;
    public final db5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final yoa M;
    public int N;
    public final ey0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final t49 U;
    public final ImageView V;
    public boolean W;
    public final ac5 a;
    public float a0;
    public boolean b;
    public final dc5 b0;
    public kb5 c;
    public ValueAnimator c0;
    public ib5 d;
    public boolean d0;
    public kb5 e;
    public float e0;
    public boolean f;
    public float f0;
    public float g0;
    public boolean h;
    public float h0;
    public float i0;
    public boolean j0;
    public float k0;
    public final ImageReceiver l0;
    public final ArrayList m0;
    public boolean n;
    public ld5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final j53 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public ce2 x;
    public ImageView x0;
    public final gd5 y;
    public boolean y0;
    public final Rect z0;

    public ec5(gd5 gd5Var, be2 be2Var, db5 db5Var) {
        super(gd5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = be2Var;
        int i = db5Var.a;
        this.L = i;
        j53 j53Var = new j53(gd5Var.getContext(), R.drawable.calls_video, -1);
        this.u0 = j53Var;
        j53Var.a(true, false);
        float f = -hm.L(4.0f);
        float L = hm.L(6.0f);
        float L2 = hm.L(6.0f);
        j53Var.i = f;
        j53Var.j = L;
        j53Var.k = L2;
        j53Var.invalidateSelf();
        float N = hm.N(3.4f);
        j53Var.c.setStrokeWidth(N);
        j53Var.d.setStrokeWidth(N * 1.47f);
        this.v0 = gd5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(hm.o());
        textPaint.setTextSize(hm.L(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(hm.o());
        textPaint2.setTextSize(hm.L(15.0f));
        textPaint2.setColor(-1);
        String M0 = nd6.M0(2131742844, null);
        String M02 = nd6.M0(2131742841, null);
        int L3 = hm.L(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, L3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(nd6.a0("VoipVideoNotAvailable", null, 2131742846, nd6.G(ye7.t1(i).m4.U0.f(), "Participants", new Object[0])), textPaint, hm.L(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = nd6.M0(2131742842, null);
        ac5 ac5Var = new ac5(this, gd5Var.getContext(), be2Var, gd5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, db5Var, M0, textPaint.measureText(M0));
        this.a = ac5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        jpc jpcVar = ac5Var.d;
        jpcVar.setScalingType(scalingType);
        this.y = gd5Var;
        this.H = db5Var;
        jpcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new bc5(this));
        TextureView textureView = ac5Var.e;
        if (textureView != null) {
            jpcVar.setBackgroundRenderer(textureView);
            if (!jpcVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        jpcVar.setAlpha(0.0f);
        addView(ac5Var);
        dc5 dc5Var = new dc5(this, getContext());
        this.b0 = dc5Var;
        addView(dc5Var);
        yoa yoaVar = new yoa(gd5Var.getContext());
        this.M = yoaVar;
        yoaVar.setTextSize(13);
        yoaVar.setTextColor(co2.p(-1, 229));
        yoaVar.setTypeface(hm.o());
        yoaVar.setFullTextMaxLines(1);
        yoaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(gd5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(yoaVar, dve.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, dve.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.L(2.0f));
        paint.setColor(brb.w0(null, brb.hh, false));
        frameLayout.setClipChildren(false);
        t49 t49Var = new t49(gd5Var.getContext());
        this.U = t49Var;
        addView(t49Var, dve.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(gd5Var.getContext());
        this.V = imageView;
        addView(imageView, dve.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        imageView.setImageDrawable(gd5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int L4 = hm.L(19.0f);
        int p = co2.p(-1, 100);
        hg0 i0 = brb.i0(L4, L4, L4, L4, 0, p, p);
        ey0 ey0Var = new ey0((byte) 3, gd5Var.getContext(), this);
        this.O = ey0Var;
        ey0Var.setText(nd6.M0(2131742840, null));
        ey0Var.setTextSize(1, 15.0f);
        ey0Var.setTypeface(hm.o());
        ey0Var.setPadding(hm.L(21.0f), 0, hm.L(21.0f), 0);
        ey0Var.setTextColor(-1);
        ey0Var.setBackground(i0);
        ey0Var.setGravity(17);
        ey0Var.setOnClickListener(new jg3(this, (byte) 29));
        addView(ey0Var, dve.e(-2, 38, 51));
    }

    public static ec5 c(ArrayList arrayList, y85 y85Var, kb5 kb5Var, ib5 ib5Var, kb5 kb5Var2, ce2 ce2Var, be2 be2Var, db5 db5Var) {
        ec5 ec5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                ec5Var = null;
                break;
            }
            if (ce2Var.equals(((ec5) arrayList.get(i)).x)) {
                ec5Var = (ec5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (ec5Var == null) {
            ec5Var = new ec5(y85Var, be2Var, db5Var);
        }
        if (kb5Var != null) {
            ec5Var.setPrimaryView(kb5Var);
        }
        if (ib5Var != null) {
            ec5Var.setSecondaryView(ib5Var);
        }
        if (kb5Var2 != null) {
            ec5Var.setTabletGridView(kb5Var2);
        }
        return ec5Var;
    }

    @Override // kd5
    public final void a() {
        invalidate();
        k(true);
        dc5 dc5Var = this.b0;
        if (dc5Var.getVisibility() == 0) {
            dc5Var.a(true);
        }
    }

    public final void b(boolean z) {
        this.P = true;
        this.w = false;
        this.y.e(this);
        if (z) {
            if (this.x.a.self) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                }
            } else if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                ce2 ce2Var = this.x;
                sharedInstance.removeRemoteSink(ce2Var.a, ce2Var.b);
            }
        }
        f();
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c0.cancel();
        }
        this.a.d.e();
    }

    public final void d() {
        if (this.q0 == null) {
            HashMap hashMap = this.G.h;
            ce2 ce2Var = this.x;
            boolean z = ce2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = ce2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long B1 = s67.B1(this.x.a.peer);
                ce2 ce2Var2 = this.x;
                boolean z2 = ce2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && ce2Var2.b) {
                    imageReceiver.g0(new lj7(-14602694, -13935795, -14395293, -14203560, true, false));
                    return;
                }
                int i = this.L;
                if (B1 > 0) {
                    TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(B1));
                    ep5 l = ep5.l(i, 1, Y1);
                    int c = Y1 != null ? rc0.c(Y1.id) : co2.f(0.2f, -16777216, -1);
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{co2.f(0.2f, c, -16777216), co2.f(0.4f, c, -16777216)}), null, Y1, 0);
                    return;
                }
                TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-B1));
                ep5 a = ep5.a(1, N0);
                int c2 = N0 != null ? rc0.c(N0.id) : co2.f(0.2f, -16777216, -1);
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{co2.f(0.2f, c2, -16777216), co2.f(0.4f, c2, -16777216)}), null, N0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        gd5 gd5Var = this.y;
        ac5 ac5Var = this.a;
        if (z) {
            float y = (ac5Var.getY() + ac5Var.getMeasuredHeight()) - ac5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            t49 t49Var = this.U;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - gd5Var.n);
                t49Var.setAlpha(1.0f - gd5Var.n);
            } else if (this.b || this.r) {
                if (!db5.u5 && !db5.v5) {
                    measuredHeight = ow6.B(1.0f, gd5Var.a0, hm.L(90.0f) * gd5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                t49Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - gd5Var.c);
                t49Var.setAlpha(1.0f - gd5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                t49Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            yoa yoaVar = this.M;
            if (z3 || this.r) {
                yoaVar.setFullAlpha(gd5Var.c);
            } else {
                yoaVar.setFullAlpha(0.0f);
            }
            t49Var.setTranslationX(frameLayout.getX());
            t49Var.setTranslationY(measuredHeight - hm.L(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((ac5Var.getMeasuredWidth() - (ac5Var.P * 2.0f)) - hm.L(32.0f));
                imageView.setTranslationY(measuredHeight - hm.L(2.0f));
                imageView.setAlpha(Math.min(1.0f - gd5Var.c, 1.0f - gd5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.y0 ? 0.0f : hm.L(6.0f) * gd5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            ld5 ld5Var = this.n0;
            if (ld5Var != null) {
                boolean z4 = ld5Var.e;
                float f = this.S;
                if (z4) {
                    if (f != 1.0f) {
                        float f2 = f + 0.053333335f;
                        this.S = f2;
                        if (f2 > 1.0f) {
                            this.S = 1.0f;
                        } else {
                            invalidate();
                        }
                    }
                } else if (f != 0.0f) {
                    float f3 = f - 0.053333335f;
                    this.S = f3;
                    if (f3 < 0.0f) {
                        this.S = 0.0f;
                    } else {
                        invalidate();
                    }
                }
            }
            float f4 = this.S;
            float f5 = (1.0f - gd5Var.n) * (1.0f - gd5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / hm.L(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = hm.P;
                rectF.set(ac5Var.getX() + ac5Var.P, ac5Var.getY() + ac5Var.O, (ac5Var.getX() + ac5Var.getMeasuredWidth()) - ac5Var.P, (ac5Var.getY() + ac5Var.getMeasuredHeight()) - ac5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = ac5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!this.o0 || (view != this.a && view != this.b0)) {
            return super.drawChild(canvas, view, j);
        }
        float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / hm.L(300.0f))) * 0.1f) + 0.9f;
        canvas.save();
        canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        canvas.translate(0.0f, this.p0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        this.a.d.e();
        ld5 ld5Var = this.n0;
        if (ld5Var != null) {
            this.H.l4.add(ld5Var);
            this.n0.b();
            ld5 ld5Var2 = this.n0;
            ld5Var2.c = null;
            ld5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        ux4 ux4Var = new ux4((Object) this, (byte) 10);
        bqb bqbVar = this.a.d.c;
        synchronized (bqbVar.c) {
            try {
                d1 d1Var = bqbVar.d;
                if (d1Var != null) {
                    d1Var.post(new mac(bqbVar, ux4Var, (byte) 29));
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    public final void g(boolean z, boolean z2) {
        if (this.n != z) {
            this.n = z;
            j(!(this.c == null && this.e == null) && z2);
        }
    }

    public String getName() {
        long B1 = s67.B1(this.x.a.peer);
        boolean D = fh3.D(B1);
        int i = aec.t0;
        return D ? nec.r(ye7.t1(k5.a(i).a).Y1(Long.valueOf(B1))) : ye7.t1(k5.a(i).a).N0(Long.valueOf(-B1)).title;
    }

    public kb5 getPrimaryView() {
        return this.c;
    }

    public final void h(boolean z, boolean z2) {
        if (this.b != z) {
            this.b = z;
            this.R = true;
            j(z2);
        }
    }

    public final void i(float f, float f2, float f3, float f4, float f5, boolean z) {
        if (this.e0 == f && this.f0 == f2 && this.g0 == f3 && this.h0 == f4 && this.i0 == f5) {
            return;
        }
        this.j0 = z;
        this.e0 = f;
        this.f0 = f2;
        this.g0 = f3;
        this.h0 = f4;
        this.i0 = f5;
        this.a.invalidate();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (!this.Q) {
            this.a.invalidate();
        }
        kb5 kb5Var = this.c;
        if (kb5Var != null) {
            kb5Var.invalidate();
            db5 db5Var = this.H;
            if (db5Var.M4 == this.c) {
                db5Var.b.invalidate();
            }
        }
        ib5 ib5Var = this.d;
        if (ib5Var != null) {
            ib5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:324:0x01ba, code lost:
    
        if (r1 != false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0074, code lost:
    
        if (r25.x != r6.z) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:295:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(boolean z) {
        ld5 ld5Var;
        boolean z2;
        boolean z3;
        ce2 ce2Var;
        ce2 ce2Var2;
        boolean z4;
        int L;
        boolean z5;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ce2 ce2Var3;
        boolean z6;
        jpc jpcVar;
        boolean E;
        dc5 dc5Var;
        long B1;
        ep5 a;
        ep5 a2;
        TLRPC.Chat chat;
        boolean z7;
        Drawable y;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        boolean z8;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2;
        ValueAnimator valueAnimator;
        byte b;
        boolean z9;
        boolean z10;
        ValueAnimator valueAnimator2;
        ce2 ce2Var4;
        kb5 kb5Var;
        if (this.P) {
            return;
        }
        if (this.x == null && ((kb5Var = this.c) != null || this.d != null || this.e != null)) {
            if (kb5Var != null) {
                this.x = kb5Var.getParticipant();
            } else {
                kb5 kb5Var2 = this.e;
                if (kb5Var2 != null) {
                    this.x = kb5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z11 = this.w;
        t49 t49Var = this.U;
        be2 be2Var = this.G;
        gd5 gd5Var = this.y;
        String str = null;
        float f = 1.0f;
        ac5 ac5Var = this.a;
        byte b2 = 1;
        byte b3 = 0;
        if (z11) {
            if (!this.b) {
                boolean z12 = VoIPService.getSharedInstance() == null;
                if (!db5.w5 && (ce2Var4 = this.x) != null) {
                    z9 = z12;
                    if (this.d == null) {
                        if (be2.E(ce2Var4.a, ce2Var4.b, be2Var)) {
                            z9 = z12;
                            if (!be2Var.x) {
                                z9 = z12;
                            }
                        }
                    }
                    if (!z9 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                        this.w = false;
                        f();
                        z10 = rha.o() > 0;
                        if (ac5Var.c0 == null || !z9) {
                            if (gd5Var.s) {
                                if (z10) {
                                    gd5Var.removeView(this);
                                }
                                setVisibility(8);
                            } else {
                                ec7 ec7Var = this.A0;
                                if (ec7Var != null) {
                                    hm.r(ec7Var);
                                    this.A0 = null;
                                }
                                ec7 ec7Var2 = new ec7((Object) this, z10, (Object) this, (byte) 23);
                                this.A0 = ec7Var2;
                                hm.c3(ec7Var2);
                            }
                            if (z10) {
                                gd5Var.e(this);
                                e();
                            }
                        } else {
                            if (z10) {
                                gd5Var.e(this);
                            }
                            animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new qx((Object) this, (Object) this, z10, (byte) 5)).setDuration(150L).start();
                        }
                        if (this.x.a.self) {
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService sharedInstance = VoIPService.getSharedInstance();
                                ce2 ce2Var5 = this.x;
                                sharedInstance.removeRemoteSink(ce2Var5.a, ce2Var5.b);
                            }
                        } else if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                        invalidate();
                        valueAnimator2 = this.c0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.removeAllListeners();
                            this.c0.cancel();
                        }
                    }
                }
                z9 = true;
                if (!z9) {
                }
                this.w = false;
                f();
                if (rha.o() > 0) {
                }
                if (ac5Var.c0 == null) {
                }
                if (gd5Var.s) {
                }
                if (z10) {
                }
                if (this.x.a.self) {
                }
                invalidate();
                valueAnimator2 = this.c0;
                if (valueAnimator2 != null) {
                }
            }
        } else {
            if (VoIPService.getSharedInstance() == null) {
                return;
            }
            kb5 kb5Var3 = this.c;
            if (kb5Var3 != null || this.d != null || this.e != null || this.b) {
                if (kb5Var3 != null) {
                    this.x = kb5Var3.getParticipant();
                } else {
                    ib5 ib5Var = this.d;
                    if (ib5Var != null) {
                        this.x = ib5Var.getVideoParticipant();
                    } else {
                        kb5 kb5Var4 = this.e;
                        if (kb5Var4 != null) {
                            this.x = kb5Var4.getParticipant();
                        }
                    }
                }
                ce2 ce2Var6 = this.x;
                TLRPC.GroupCallParticipant groupCallParticipant = ce2Var6.a;
                boolean z13 = !groupCallParticipant.self ? !((be2Var.x || ce2Var6 == be2Var.z) && be2.E(groupCallParticipant, ce2Var6.b, be2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    ce2 ce2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(ce2Var7.a, ce2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        ce2 ce2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(ce2Var8.a, ce2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                db5 db5Var = this.H;
                if (db5Var.l4.size() > 0) {
                    ld5Var = (ld5) te4.l(1, db5Var.l4);
                    this.n0 = ld5Var;
                } else {
                    ld5Var = new ld5();
                    this.n0 = ld5Var;
                }
                ld5Var.g = this;
                ld5Var.c = t49Var;
                ld5Var.c(false);
                k(false);
                ec7 ec7Var3 = this.A0;
                if (ec7Var3 != null) {
                    hm.r(ec7Var3);
                    this.A0 = null;
                }
                if (getParent() == null) {
                    gd5Var.addView(this, dve.e(46, 46, 51));
                    gd5Var.I.add(this);
                    long B12 = s67.B1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = gd5Var.x;
                    longSparseIntArray.put(B12, longSparseIntArray.get(B12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.R = true;
                this.F = false;
                animate().setListener(null).cancel();
                if (ac5Var.c0 != null || this.d == null || this.c != null || ac5Var.E == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.F = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new cc5(this, b3)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.V.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                ce2Var = this.x;
                ce2Var2 = be2Var.z;
                byte b4 = 4;
                yoa yoaVar = this.M;
                if (ce2Var != ce2Var2) {
                    if (yoaVar.getVisibility() != 4) {
                        yoaVar.setVisibility(4);
                        t49Var.setVisibility(4);
                    }
                } else if (yoaVar.getVisibility() != 0) {
                    yoaVar.setVisibility(0);
                    t49Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.L;
                if (z4) {
                    boolean z14 = db5.v5 && (!gd5Var.b || (this.d == null && this.c == null));
                    if (this.b) {
                        z5 = false;
                        i = 0;
                    } else {
                        ib5 ib5Var2 = this.d;
                        if (ib5Var2 == null || this.c != null || gd5Var.b) {
                            if (this.h) {
                                z5 = false;
                                i = 0;
                                L = -1;
                                f = 1.0f;
                                marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                                if (L != 0 && (marginLayoutParams.height != L || z2 || this.I != z5 || ((z5 && this.J != f) || i != 0))) {
                                    marginLayoutParams.height = L;
                                    if (z5) {
                                        L = -1;
                                    }
                                    marginLayoutParams.width = L;
                                    this.I = z5;
                                    this.J = f;
                                    this.R = true;
                                    if (z3) {
                                        ac5Var.requestLayout();
                                    } else {
                                        ac5Var.a();
                                        this.s = true;
                                    }
                                    hm.c3(new na5(this, b4));
                                    gd5Var.requestLayout();
                                    invalidate();
                                }
                                ce2Var3 = this.x;
                                if (ce2Var3.a.self || ce2Var3.b || VoIPService.getSharedInstance() == null) {
                                    jpc jpcVar2 = ac5Var.d;
                                    jpc jpcVar3 = ac5Var.d;
                                    jpcVar2.setMirror(false);
                                    jpcVar3.setRotateTextureWithScreen(true);
                                    jpcVar3.setUseCameraRotation(false);
                                } else {
                                    jpc jpcVar4 = ac5Var.d;
                                    jpc jpcVar5 = ac5Var.d;
                                    jpcVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                    jpcVar5.setRotateTextureWithScreen(true);
                                    jpcVar5.setUseCameraRotation(true);
                                }
                                z6 = ac5Var.a;
                                jpcVar = ac5Var.d;
                                if (!z6) {
                                    ((WindowManager) ac5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                }
                                if (this.x.a.self) {
                                    jpcVar.setMaxTextureSize(0);
                                } else {
                                    jpcVar.setMaxTextureSize(720);
                                }
                                ce2 ce2Var9 = this.x;
                                E = be2.E(ce2Var9.a, ce2Var9.b, be2Var);
                                dc5Var = this.b0;
                                if (E || !(be2Var.x || this.x == be2Var.z)) {
                                    ImageReceiver imageReceiver = dc5Var.a;
                                    rc0 rc0Var = dc5Var.c;
                                    imageReceiver.d = i2;
                                    B1 = s67.B1(this.x.a.peer);
                                    if (fh3.D(B1)) {
                                        TLRPC.Chat N0 = ye7.t1(k5.a(aec.t0).a).N0(Long.valueOf(-B1));
                                        rc0Var.p(N0);
                                        a = ep5.a(0, N0);
                                        a2 = ep5.a(1, N0);
                                        chat = N0;
                                    } else {
                                        TLRPC.User Y1 = ye7.t1(k5.a(i2).a).Y1(Long.valueOf(B1));
                                        rc0Var.q(Y1);
                                        a = ep5.l(i2, 0, Y1);
                                        a2 = ep5.l(i2, 1, Y1);
                                        chat = Y1;
                                    }
                                    TLRPC.Chat chat2 = chat;
                                    ep5 ep5Var = a;
                                    dc5Var.a.d0(ep5Var, null, (a2 != null || (y = dp5.z().y(a2.f)) == null) ? rc0Var : y, null, chat2, 0);
                                    dc5Var.b.d0(ep5Var, "50_50_b", new ColorDrawable(brb.w0(null, brb.kh, false)), null, chat2, 0);
                                    z7 = false;
                                } else {
                                    z7 = true;
                                }
                                boolean z15 = (z3 || this.d == null || this.b || z7) ? false : true;
                                if (z7 != this.W && !z15) {
                                    this.W = z7;
                                    valueAnimator = this.c0;
                                    if (valueAnimator != null) {
                                        valueAnimator.removeAllListeners();
                                        this.c0.cancel();
                                    }
                                    boolean z16 = this.W;
                                    if (z3) {
                                        this.a0 = z16 ? 0.0f : 1.0f;
                                        dc5Var.setVisibility(z16 ? 8 : 0);
                                        dc5Var.setAlpha(this.a0);
                                        ac5Var.invalidate();
                                    } else {
                                        if (z16 || dc5Var.getVisibility() == 0) {
                                            b = 0;
                                        } else {
                                            b = 0;
                                            dc5Var.setVisibility(0);
                                            dc5Var.setAlpha(0.0f);
                                        }
                                        float f2 = this.a0;
                                        float f3 = this.W ? 0.0f : 1.0f;
                                        float[] fArr = new float[2];
                                        fArr[b] = f2;
                                        fArr[1] = f3;
                                        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                                        this.c0 = ofFloat;
                                        ofFloat.addUpdateListener(new yb5(this, b));
                                        this.c0.addListener(new cc5(this, b2));
                                        this.c0.start();
                                    }
                                    if (this.W) {
                                        dc5Var.a(false);
                                    }
                                }
                                if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                    VoIPService.getSharedInstance().setLocalSink(jpcVar, this.x.b);
                                }
                                ld5 ld5Var2 = this.n0;
                                ld5Var2.h = this.x.a;
                                ld5Var2.c(z3);
                                if (dc5Var.getVisibility() == 0) {
                                    dc5Var.a(true);
                                }
                                ce2 ce2Var10 = this.x;
                                boolean z17 = ce2Var10.b;
                                TLRPC.GroupCallParticipant groupCallParticipant2 = ce2Var10.a;
                                z8 = z17 ? !((tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused) : !((tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused);
                                if (this.s0 != z8) {
                                    this.s0 = z8;
                                    jpcVar.animate().alpha(this.s0 ? 0.0f : 1.0f).setDuration(250L).start();
                                    ac5Var.invalidate();
                                }
                                if (db5.w5 && this.W) {
                                    if (!jpcVar.c.P) {
                                        d();
                                    }
                                    if (this.x.a.self) {
                                        if (VoIPService.getSharedInstance() != null) {
                                            VoIPService.getSharedInstance().setLocalSink(jpcVar, this.x.b);
                                        }
                                    } else if (VoIPService.getSharedInstance() != null) {
                                        VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                        ce2 ce2Var11 = this.x;
                                        str = null;
                                        sharedInstance4.addRemoteSink(ce2Var11.a, ce2Var11.b, jpcVar, null);
                                        VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                        ce2 ce2Var12 = this.x;
                                        sharedInstance5.addRemoteSink(ce2Var12.a, ce2Var12.b, jpcVar, null);
                                    }
                                    str = null;
                                } else {
                                    if (this.x.a.self) {
                                        str = null;
                                        if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                            ce2 ce2Var13 = this.x;
                                            sharedInstance6.removeRemoteSink(ce2Var13.a, ce2Var13.b);
                                            VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                            ce2 ce2Var14 = this.x;
                                            sharedInstance7.removeRemoteSink(ce2Var14.a, ce2Var14.b);
                                        }
                                    } else if (VoIPService.getSharedInstance() != null) {
                                        str = null;
                                        VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                    } else {
                                        str = null;
                                    }
                                    if (db5.w5 && jpcVar.c.P) {
                                        f();
                                        bqb bqbVar = jpcVar.c;
                                        bqbVar.a = false;
                                        bqbVar.P = false;
                                        jpcVar.setAlpha(0.0f);
                                        ac5Var.e.setAlpha(0.0f);
                                    }
                                }
                                k(true);
                            } else {
                                if (ib5Var2 == null || this.c != null) {
                                    kb5 kb5Var5 = this.e;
                                    if (kb5Var5 == null || !z14) {
                                        kb5 kb5Var6 = this.c;
                                        if ((kb5Var6 == null || ib5Var2 != null) && this.n) {
                                            if (kb5Var6 != null) {
                                                L = hm.L(80.0f);
                                            }
                                        } else if (kb5Var6 != null) {
                                            f = kb5Var6.a;
                                            z5 = true;
                                            i = 0;
                                        } else {
                                            L = hm.L(46.0f);
                                        }
                                    } else {
                                        float f4 = kb5Var5.a;
                                        i = kb5Var5.b.e.size();
                                        z5 = true;
                                        f = f4;
                                    }
                                } else {
                                    L = hm.L(80.0f);
                                }
                                z5 = false;
                                i = z5 ? 1 : 0;
                                f = 1.0f;
                                marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                                if (L != 0) {
                                    marginLayoutParams.height = L;
                                    if (z5) {
                                    }
                                    marginLayoutParams.width = L;
                                    this.I = z5;
                                    this.J = f;
                                    this.R = true;
                                    if (z3) {
                                    }
                                    hm.c3(new na5(this, b4));
                                    gd5Var.requestLayout();
                                    invalidate();
                                }
                                ce2Var3 = this.x;
                                if (ce2Var3.a.self) {
                                }
                                jpc jpcVar22 = ac5Var.d;
                                jpc jpcVar32 = ac5Var.d;
                                jpcVar22.setMirror(false);
                                jpcVar32.setRotateTextureWithScreen(true);
                                jpcVar32.setUseCameraRotation(false);
                                z6 = ac5Var.a;
                                jpcVar = ac5Var.d;
                                if (!z6) {
                                }
                                if (this.x.a.self) {
                                }
                                ce2 ce2Var92 = this.x;
                                E = be2.E(ce2Var92.a, ce2Var92.b, be2Var);
                                dc5Var = this.b0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = dc5Var.a;
                                rc0 rc0Var2 = dc5Var.c;
                                imageReceiver2.d = i2;
                                B1 = s67.B1(this.x.a.peer);
                                if (fh3.D(B1)) {
                                }
                                TLRPC.Chat chat22 = chat;
                                ep5 ep5Var2 = a;
                                dc5Var.a.d0(ep5Var2, null, (a2 != null || (y = dp5.z().y(a2.f)) == null) ? rc0Var2 : y, null, chat22, 0);
                                dc5Var.b.d0(ep5Var2, "50_50_b", new ColorDrawable(brb.w0(null, brb.kh, false)), null, chat22, 0);
                                z7 = false;
                                if (z3) {
                                }
                                if (z7 != this.W) {
                                    this.W = z7;
                                    valueAnimator = this.c0;
                                    if (valueAnimator != null) {
                                    }
                                    boolean z162 = this.W;
                                    if (z3) {
                                    }
                                    if (this.W) {
                                    }
                                }
                                if (this.x.a.self) {
                                    VoIPService.getSharedInstance().setLocalSink(jpcVar, this.x.b);
                                }
                                ld5 ld5Var22 = this.n0;
                                ld5Var22.h = this.x.a;
                                ld5Var22.c(z3);
                                if (dc5Var.getVisibility() == 0) {
                                }
                                ce2 ce2Var102 = this.x;
                                boolean z172 = ce2Var102.b;
                                TLRPC.GroupCallParticipant groupCallParticipant22 = ce2Var102.a;
                                if (z172) {
                                }
                                if (this.s0 != z8) {
                                }
                                if (db5.w5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (db5.w5) {
                                    f();
                                    bqb bqbVar2 = jpcVar.c;
                                    bqbVar2.a = false;
                                    bqbVar2.P = false;
                                    jpcVar.setAlpha(0.0f);
                                    ac5Var.e.setAlpha(0.0f);
                                }
                                k(true);
                            }
                        }
                        L = 0;
                        z5 = false;
                        i = z5 ? 1 : 0;
                        f = 1.0f;
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                        if (L != 0) {
                        }
                        ce2Var3 = this.x;
                        if (ce2Var3.a.self) {
                        }
                        jpc jpcVar222 = ac5Var.d;
                        jpc jpcVar322 = ac5Var.d;
                        jpcVar222.setMirror(false);
                        jpcVar322.setRotateTextureWithScreen(true);
                        jpcVar322.setUseCameraRotation(false);
                        z6 = ac5Var.a;
                        jpcVar = ac5Var.d;
                        if (!z6) {
                        }
                        if (this.x.a.self) {
                        }
                        ce2 ce2Var922 = this.x;
                        E = be2.E(ce2Var922.a, ce2Var922.b, be2Var);
                        dc5Var = this.b0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = dc5Var.a;
                        rc0 rc0Var22 = dc5Var.c;
                        imageReceiver22.d = i2;
                        B1 = s67.B1(this.x.a.peer);
                        if (fh3.D(B1)) {
                        }
                        TLRPC.Chat chat222 = chat;
                        ep5 ep5Var22 = a;
                        dc5Var.a.d0(ep5Var22, null, (a2 != null || (y = dp5.z().y(a2.f)) == null) ? rc0Var22 : y, null, chat222, 0);
                        dc5Var.b.d0(ep5Var22, "50_50_b", new ColorDrawable(brb.w0(null, brb.kh, false)), null, chat222, 0);
                        z7 = false;
                        if (z3) {
                        }
                        if (z7 != this.W) {
                        }
                        if (this.x.a.self) {
                        }
                        ld5 ld5Var222 = this.n0;
                        ld5Var222.h = this.x.a;
                        ld5Var222.c(z3);
                        if (dc5Var.getVisibility() == 0) {
                        }
                        ce2 ce2Var1022 = this.x;
                        boolean z1722 = ce2Var1022.b;
                        TLRPC.GroupCallParticipant groupCallParticipant222 = ce2Var1022.a;
                        if (z1722) {
                        }
                        if (this.s0 != z8) {
                        }
                        if (db5.w5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (db5.w5) {
                        }
                        k(true);
                    }
                    L = -1;
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                    if (L != 0) {
                    }
                    ce2Var3 = this.x;
                    if (ce2Var3.a.self) {
                    }
                    jpc jpcVar2222 = ac5Var.d;
                    jpc jpcVar3222 = ac5Var.d;
                    jpcVar2222.setMirror(false);
                    jpcVar3222.setRotateTextureWithScreen(true);
                    jpcVar3222.setUseCameraRotation(false);
                    z6 = ac5Var.a;
                    jpcVar = ac5Var.d;
                    if (!z6) {
                    }
                    if (this.x.a.self) {
                    }
                    ce2 ce2Var9222 = this.x;
                    E = be2.E(ce2Var9222.a, ce2Var9222.b, be2Var);
                    dc5Var = this.b0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = dc5Var.a;
                    rc0 rc0Var222 = dc5Var.c;
                    imageReceiver222.d = i2;
                    B1 = s67.B1(this.x.a.peer);
                    if (fh3.D(B1)) {
                    }
                    TLRPC.Chat chat2222 = chat;
                    ep5 ep5Var222 = a;
                    dc5Var.a.d0(ep5Var222, null, (a2 != null || (y = dp5.z().y(a2.f)) == null) ? rc0Var222 : y, null, chat2222, 0);
                    dc5Var.b.d0(ep5Var222, "50_50_b", new ColorDrawable(brb.w0(null, brb.kh, false)), null, chat2222, 0);
                    z7 = false;
                    if (z3) {
                    }
                    if (z7 != this.W) {
                    }
                    if (this.x.a.self) {
                    }
                    ld5 ld5Var2222 = this.n0;
                    ld5Var2222.h = this.x.a;
                    ld5Var2222.c(z3);
                    if (dc5Var.getVisibility() == 0) {
                    }
                    ce2 ce2Var10222 = this.x;
                    boolean z17222 = ce2Var10222.b;
                    TLRPC.GroupCallParticipant groupCallParticipant2222 = ce2Var10222.a;
                    if (z17222) {
                    }
                    if (this.s0 != z8) {
                    }
                    if (db5.w5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (db5.w5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long B13 = s67.B1(this.x.a.peer);
                if (fh3.D(B13)) {
                    str = nec.r(ye7.t1(k5.a(i2).a).Y1(Long.valueOf(B13)));
                } else {
                    TLRPC.Chat N02 = ye7.t1(k5.a(i2).a).N0(Long.valueOf(-B13));
                    if (N02 != null) {
                        str = N02.title;
                    }
                }
                yoaVar.l(str, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        ce2Var = this.x;
        ce2Var2 = be2Var.z;
        byte b42 = 4;
        yoa yoaVar2 = this.M;
        if (ce2Var != ce2Var2) {
        }
        z4 = this.w;
        int i22 = this.L;
        if (z4) {
        }
        if (this.w) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(boolean z) {
        int w0;
        int i;
        int w02;
        ld5 ld5Var = this.n0;
        if (ld5Var == null) {
            return;
        }
        if (ld5Var.k) {
            w02 = brb.w0(null, brb.jh, false);
        } else {
            if (!ld5Var.e) {
                w0 = brb.w0(null, brb.hh, false);
                i = -1;
                if (this.C0 != i) {
                    return;
                }
                ValueAnimator valueAnimator = this.E0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.E0.cancel();
                }
                if (!z) {
                    this.D0 = w0;
                    this.T.setColor(w0);
                    return;
                }
                int i2 = this.B0;
                int i3 = this.D0;
                this.C0 = i;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.E0 = ofFloat;
                ofFloat.addUpdateListener(new hb5(this, i2, i, i3, w0, (byte) 1));
                this.E0.addListener(new lx0(this, i, w0, (byte) 2));
                this.E0.start();
                return;
            }
            w02 = brb.w0(null, brb.hh, false);
        }
        i = w02;
        w0 = i;
        if (this.C0 != i) {
        }
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - hm.L(6.0f);
        if ((this.F0 == i || i <= 0) && (this.G0 == measuredWidth || measuredWidth <= 0)) {
            return;
        }
        if (i != 0) {
            this.F0 = i;
        }
        if (measuredWidth != 0) {
            this.G0 = measuredWidth;
        }
        this.M.h(measuredWidth - i, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.l0.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.l0.K();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0164  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        float size;
        int L;
        kb5 kb5Var;
        float f;
        int L2;
        FrameLayout frameLayout = this.K;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.d0;
        boolean z2 = db5.u5;
        if (z != z2) {
            this.R = true;
            this.d0 = z2;
        }
        int L3 = hm.L(2.0f);
        layoutParams.rightMargin = L3;
        layoutParams.leftMargin = L3;
        boolean z3 = this.s;
        t49 t49Var = this.U;
        yoa yoaVar = this.M;
        if (z3) {
            yoaVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            t49Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            yoaVar.animate().cancel();
            yoaVar.setScaleX(1.0f);
            yoaVar.setScaleY(1.0f);
            t49Var.animate().cancel();
            t49Var.setScaleX(1.0f);
            t49Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.w0 = 1.0f;
            if (db5.v5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - hm.L(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - hm.L(4.0f), TLObject.FLAG_30));
            } else if (db5.u5) {
                super.onMeasure(um8.f(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - hm.L(92.0f), TLObject.FLAG_30));
            }
        } else if (this.h) {
            this.w0 = 1.0f;
            int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) - (hm.L(14.0f) << 1);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, TLObject.FLAG_30));
        } else if (this.I) {
            this.w0 = 1.0f;
            int i4 = 6;
            if ((!db5.v5 || this.e == null) && !db5.u5) {
                i4 = 2;
            }
            if (this.e != null) {
                L = View.MeasureSpec.getSize(i) - hm.L(344.0f);
            } else if (db5.v5) {
                L = hm.L(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (hm.L(14.0f) << 1)) + (db5.u5 ? -hm.L(90.0f) : 0);
                float f2 = (this.J / i4) * size;
                kb5Var = this.e;
                if (kb5Var == null) {
                    f = kb5Var.getItemHeight() - hm.L(4.0f);
                    L2 = hm.L(4.0f);
                } else {
                    if (db5.v5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (db5.u5 ? 3 : 2);
                    }
                    L2 = hm.L(2.0f);
                }
                float f3 = f2 - L2;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                float L4 = this.V.getVisibility() != 0 ? f3 - hm.L(28.0f) : f3;
                l((int) L4);
                layoutParams2.width = (int) (L4 - (layoutParams2.leftMargin << 1));
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
            }
            size = L;
            float f22 = (this.J / i4) * size;
            kb5Var = this.e;
            if (kb5Var == null) {
            }
            float f32 = f22 - L2;
            FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            if (this.V.getVisibility() != 0) {
            }
            l((int) L4);
            layoutParams22.width = (int) (L4 - (layoutParams22.leftMargin << 1));
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f32, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
        } else {
            this.w0 = 0.0f;
            super.onMeasure(i, i2);
        }
        int size2 = View.MeasureSpec.getSize(i2) + (View.MeasureSpec.getSize(i) << 16);
        if (this.N != size2) {
            this.N = size2;
            this.E.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(120.0f), 0, co2.p(-16777216, op7.E1), Shader.TileMode.CLAMP));
        }
        yoaVar.setPivotX(0.0f);
        yoaVar.setPivotY(yoaVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.n0.a(d);
        dc5 dc5Var = this.b0;
        dc5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        dc5Var.r = f;
        dc5Var.s = (f - dc5Var.n) / 200.0f;
    }

    public void setPrimaryView(kb5 kb5Var) {
        if (this.c != kb5Var) {
            this.c = kb5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(ib5 ib5Var) {
        if (this.d != ib5Var) {
            this.d = ib5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(kb5 kb5Var) {
        if (this.e != kb5Var) {
            this.e = kb5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
