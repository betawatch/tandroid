// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.PhotoViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ew2 extends FrameLayout implements ar3 {
    public int H;
    public StaticLayout I;
    public final int J;
    public StaticLayout K;
    public final int L;
    public StaticLayout M;
    public ghb N;
    public w8d O;
    public dsb P;
    public int Q;
    public TLRPC.Photo R;
    public qnc S;
    public byte T;
    public boolean U;
    public n57 V;
    public AnimatorSet W;
    public final ImageReceiver a;
    public final Paint a0;
    public boolean b;
    public final int b0;
    public final b46 c;
    public int c0;
    public final int d;
    public final RadialProgress2 d0;
    public Object e;
    public boolean e0;
    public final ave f;
    public final cg2 f0;
    public dw2 g0;
    public e9g h;
    public u51 h0;
    public boolean i0;
    public String j0;
    public boolean k0;
    public float l0;
    public final q30 m0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    static {
        new AccelerateInterpolator(0.5f);
    }

    public ew2(ave aveVar, Context context, boolean z) {
        super(context);
        int i = yhf.w0;
        this.d = i;
        this.J = pm.M(7.0f);
        this.L = pm.M(27.0f);
        this.l0 = 1.0f;
        this.m0 = new q30(this, (byte) 2);
        this.f = aveVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.k0(1);
        imageReceiver.z0 = true;
        this.c = new b46(0, aveVar);
        this.d0 = new RadialProgress2(this, null);
        this.b0 = cr3.q(i).k();
        setFocusable(true);
        if (z) {
            Paint paint = new Paint();
            this.a0 = paint;
            int i2 = eve.ui;
            paint.setColor(eve.u0(i2, aveVar));
            cg2 cg2Var = new cg2(21, aveVar, context);
            this.f0 = cg2Var;
            cg2Var.setVisibility(4);
            cg2Var.b(-1, i2, eve.e7);
            cg2Var.setDrawUnchecked(false);
            cg2Var.setDrawBackgroundAsArc(1);
            addView(cg2Var, f2i.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
        }
        setWillNotDraw(false);
    }

    private int getIconForCurrentState() {
        byte b = this.T;
        RadialProgress2 radialProgress2 = this.d0;
        if (b != 3 && b != 5) {
            radialProgress2.f(eve.We, eve.Xe, eve.Ye, eve.Ze);
            return this.c0 == 1 ? 10 : 4;
        }
        radialProgress2.f(eve.Te, eve.Ue, eve.fd, eve.gd);
        int i = this.c0;
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        return i == 4 ? 3 : 0;
    }

    @Override // ar3
    public final void F(boolean z) {
        g(true, z);
    }

    @Override // ar3
    public final void T(String str) {
        this.k0 = true;
        this.d0.n(true, 1.0f);
        g(false, true);
    }

    public final void a() {
        int i;
        byte b = this.T;
        if (b == 3 || b == 5) {
            int i2 = this.c0;
            RadialProgress2 radialProgress2 = this.d0;
            if (i2 == 0) {
                if (MediaController.x().Q(this.V)) {
                    this.c0 = 1;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                    return;
                }
                return;
            }
            if (i2 == 1) {
                if (MediaController.x().P(this.V, true)) {
                    this.c0 = 0;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                    return;
                }
                return;
            }
            int i3 = this.d;
            if (i2 != 2) {
                if (i2 == 4) {
                    if (this.P != null) {
                        sc4.I(i3).g(this.P);
                    } else if (this.N.content instanceof tcd) {
                        sc4.I(i3).e(null, null, k6g.c(this.N.content), null, null, null);
                    }
                    this.c0 = 2;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                    return;
                }
                return;
            }
            radialProgress2.n(false, 0.0f);
            if (this.P != null) {
                sc4.I(i3).a0(this.P, this.N, 1, 0);
            } else if (this.N.content instanceof tcd) {
                i = 4;
                sc4.I(i3).Z(null, null, k6g.c(this.N.content), null, null, null, null, 0L, 3, 1);
                this.c0 = i;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
            i = 4;
            this.c0 = i;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b() {
        this.V = null;
        this.T = (byte) 0;
        dsb dsbVar = this.P;
        if (dsbVar == null) {
            ghb ghbVar = this.N;
            if (ghbVar != null) {
                if (ghbVar.photo != null) {
                    this.T = (byte) 7;
                } else if (ghbVar.type.equals(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                    this.T = (byte) 5;
                } else if (this.N.type.equals("voice")) {
                    this.T = (byte) 3;
                }
            }
        } else if (n57.F3(dsbVar, false)) {
            this.T = (byte) 2;
        } else if (n57.H4(this.P) || n57.W2(this.P, true)) {
            this.T = (byte) 6;
        } else if (n57.X3(this.P)) {
            this.T = (byte) 5;
        } else if (n57.e5(this.P)) {
            this.T = (byte) 3;
        }
        byte b = this.T;
        if (b == 3 || b == 5) {
            lgc lgcVar = new lgc();
            lgcVar.out = true;
            lgcVar.id = -Utilities.b.nextInt();
            lgcVar.peer_id = new umc();
            umc umcVar = new umc();
            lgcVar.from_id = umcVar;
            ylc ylcVar = lgcVar.peer_id;
            int i = this.d;
            long e = yhf.h(i).e();
            umcVar.user_id = e;
            ylcVar.user_id = e;
            lgcVar.date = (int) (System.currentTimeMillis() / 1000);
            lgcVar.message = "";
            kec kecVar = new kec();
            lgcVar.media = kecVar;
            kecVar.flags |= 3;
            kecVar.document = new rsb();
            fec fecVar = lgcVar.media;
            fecVar.document.file_reference = new byte[0];
            lgcVar.flags |= 768;
            dsb dsbVar2 = this.P;
            if (dsbVar2 != null) {
                fecVar.document = dsbVar2;
                lgcVar.attachPath = "";
            } else {
                String x = uo5.x(this.N.content.url, this.T == 5 ? "mp3" : "ogg");
                dsb dsbVar3 = lgcVar.media.document;
                dsbVar3.id = 0L;
                dsbVar3.access_hash = 0L;
                dsbVar3.date = lgcVar.date;
                dsbVar3.mime_type = b50.i("audio/", x);
                dsb dsbVar4 = lgcVar.media.document;
                dsbVar4.size = 0L;
                dsbVar4.dc_id = 0;
                gsb gsbVar = new gsb();
                gsbVar.duration = n57.k1(this.N);
                ghb ghbVar2 = this.N;
                String str = ghbVar2.title;
                if (str == null) {
                    str = "";
                }
                gsbVar.title = str;
                String str2 = ghbVar2.description;
                gsbVar.performer = str2 != null ? str2 : "";
                gsbVar.flags |= 3;
                if (this.T == 3) {
                    gsbVar.voice = true;
                }
                lgcVar.media.document.attributes.add(gsbVar);
                jsb jsbVar = new jsb();
                StringBuilder sb = new StringBuilder();
                sb.append(Utilities.a(this.N.content.url));
                sb.append(".");
                sb.append(uo5.x(this.N.content.url, this.T == 5 ? "mp3" : "ogg"));
                jsbVar.file_name = sb.toString();
                lgcVar.media.document.attributes.add(jsbVar);
                File B = sc4.B(4);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Utilities.a(this.N.content.url));
                sb2.append(".");
                sb2.append(uo5.x(this.N.content.url, this.T == 5 ? "mp3" : "ogg"));
                lgcVar.attachPath = new File(B, sb2.toString()).getAbsolutePath();
            }
            this.V = new n57(i, lgcVar, false, true);
        }
    }

    public final void c(boolean z, boolean z2) {
        cg2 cg2Var = this.f0;
        if (cg2Var == null) {
            return;
        }
        if (cg2Var.getVisibility() != 0) {
            cg2Var.setVisibility(0);
        }
        cg2Var.a(z, z2);
        AnimatorSet animatorSet = this.W;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.W = null;
        }
        if (!z2) {
            this.l0 = z ? 0.85f : 1.0f;
            invalidate();
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.W = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.m0, z ? 0.81f : 1.0f));
        this.W.setDuration(200L);
        this.W.addListener(new a8((Object) this, z, (byte) 24));
        this.W.start();
    }

    public final void d(int i, dsb dsbVar, Object obj) {
        this.n = false;
        this.s = false;
        this.Q = i;
        this.N = null;
        this.e = obj;
        this.P = dsbVar;
        this.R = null;
        this.U = true;
        this.y = true;
        b();
        this.T = (byte) 2;
        requestLayout();
        this.j0 = null;
        this.k0 = false;
        this.i0 = false;
        g(false, false);
    }

    public final void e(ghb ghbVar, w8d w8dVar, boolean z, boolean z2, boolean z3, boolean z4) {
        this.n = z2;
        this.s = z3;
        this.O = w8dVar;
        this.N = ghbVar;
        this.e = ghbVar;
        if (ghbVar != null) {
            this.P = ghbVar.document;
            this.R = ghbVar.photo;
        } else {
            this.P = null;
            this.R = null;
        }
        this.U = z;
        this.y = z4;
        e9g e9gVar = this.h;
        if (e9gVar != null && e9gVar.r) {
            e9gVar.r = false;
            e9gVar.h.q(false);
            e9gVar.h.r();
            l9g.r(e9gVar.c);
        }
        this.h = (ghbVar == null || !(ghbVar.send_message instanceof fhb)) ? null : new e9g(this, this.d, ghbVar, this.f);
        b();
        if (z4) {
            this.T = (byte) 2;
        }
        requestLayout();
        this.j0 = null;
        this.k0 = false;
        this.i0 = false;
        g(false, false);
    }

    @Override // ar3
    public final void f(long j, long j2) {
        this.d0.n(true, Math.min(1.0f, j / j2));
        byte b = this.T;
        if (b == 3 || b == 5) {
            if (this.c0 != 4) {
                g(false, true);
            }
        } else if (this.c0 != 1) {
            g(false, true);
        }
    }

    public final void g(boolean z, boolean z2) {
        boolean containsKey;
        String str = this.j0;
        if (str == null && !this.i0) {
            this.i0 = true;
            Utilities.g.b(new cw2(this, z));
            this.d0.setIcon(4, z, false);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.c0 = -1;
            this.d0.setIcon(4, z, false);
            return;
        }
        if (this.P != null) {
            containsKey = sc4.I(this.d).V(this.j0);
        } else {
            containsKey = uo5.z().C.containsKey(this.j0);
        }
        if (containsKey || !this.k0) {
            cr3.q(this.d).a(this.j0, null, this);
            byte b = this.T;
            if (b != 5 && b != 3) {
                this.c0 = 1;
                Float s = uo5.z().s(this.j0);
                this.d0.n(false, s != null ? s.floatValue() : 0.0f);
            } else if (containsKey) {
                this.c0 = 4;
                Float s2 = uo5.z().s(this.j0);
                RadialProgress2 radialProgress2 = this.d0;
                if (s2 != null) {
                    radialProgress2.n(z2, s2.floatValue());
                } else {
                    radialProgress2.n(z2, 0.0f);
                }
            } else {
                this.c0 = 2;
            }
        } else {
            cr3.q(this.d).v(this);
            byte b2 = this.T;
            if (b2 == 5 || b2 == 3) {
                boolean H = MediaController.x().H(this.V);
                if (!H || (H && MediaController.x().G())) {
                    this.c0 = 0;
                } else {
                    this.c0 = 1;
                }
                this.d0.n(z2, 1.0f);
            } else {
                this.c0 = -1;
            }
        }
        this.d0.setIcon(getIconForCurrentState(), z, z2);
        invalidate();
    }

    public ghb getBotInlineResult() {
        return this.N;
    }

    public int getDate() {
        return this.Q;
    }

    public dsb getDocument() {
        return this.P;
    }

    public w8d getInlineBot() {
        return this.O;
    }

    public n57 getMessageObject() {
        return this.V;
    }

    @Override // ar3
    public int getObserverTag() {
        return this.b0;
    }

    public Object getParentObject() {
        return this.e;
    }

    public ImageReceiver getPhotoImage() {
        return this.a;
    }

    public ghb getResult() {
        return this.N;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a.H()) {
            g(false, false);
        }
        this.d0.d();
        if (this.h == null || getMeasuredWidth() <= 0) {
            return;
        }
        this.h.b(getMeasuredWidth() - pm.M(this.U ? 4.0f : 16.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        this.d0.e();
        cr3.q(this.d).v(this);
        e9g e9gVar = this.h;
        if (e9gVar == null || !e9gVar.r) {
            return;
        }
        e9gVar.r = false;
        e9gVar.h.q(false);
        e9gVar.h.r();
        l9g.r(e9gVar.c);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b;
        e9g e9gVar = this.h;
        if (e9gVar != null) {
            e9gVar.a(canvas, pm.M(this.U ? 2.0f : 8.0f), pm.M(this.U ? 2.0f : 6.0f));
            if (!this.n || this.U) {
                return;
            }
            canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, eve.h0);
            return;
        }
        ImageReceiver imageReceiver = this.a;
        cg2 cg2Var = this.f0;
        if (cg2Var != null && (cg2Var.a.q || !imageReceiver.A() || imageReceiver.l1 != 1.0f || PhotoViewer.Q0((n57) this.e))) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.a0);
        }
        if (this.K != null) {
            canvas.save();
            canvas.translate(pm.M(md6.a0 ? 8.0f : pm.C), this.J);
            this.K.draw(canvas);
            canvas.restore();
        }
        StaticLayout staticLayout = this.M;
        ave aveVar = this.f;
        if (staticLayout != null) {
            eve.a3.setColor(eve.u0(eve.t6, aveVar));
            canvas.save();
            canvas.translate(pm.M(md6.a0 ? 8.0f : pm.C), this.L);
            this.M.draw(canvas);
            canvas.restore();
        }
        if (this.I != null) {
            eve.a3.setColor(eve.u0(eve.D6, aveVar));
            canvas.save();
            canvas.translate(pm.M(md6.a0 ? 8.0f : pm.C), this.H);
            this.I.draw(canvas);
            canvas.restore();
        }
        boolean z = this.U;
        RadialProgress2 radialProgress2 = this.d0;
        if (z) {
            ghb ghbVar = this.N;
            if (ghbVar != null) {
                sgb sgbVar = ghbVar.send_message;
                if ((sgbVar instanceof xgb) || (sgbVar instanceof ahb)) {
                    int intrinsicWidth = eve.i4.getIntrinsicWidth();
                    int intrinsicHeight = eve.i4.getIntrinsicHeight();
                    float f = imageReceiver.O0;
                    float f2 = imageReceiver.Q0;
                    int x = (int) op1.x(f2, intrinsicWidth, 2.0f, f);
                    float f3 = imageReceiver.P0;
                    float f4 = imageReceiver.R0;
                    int x2 = (int) op1.x(f4, intrinsicHeight, 2.0f, f3);
                    canvas.drawRect(f, f3, f2 + f, f3 + f4, b46.k);
                    eve.i4.setBounds(x, x2, intrinsicWidth + x, intrinsicHeight + x2);
                    eve.i4.draw(canvas);
                }
            }
        } else {
            boolean z2 = this.b;
            b46 b46Var = this.c;
            if (!z2 || PhotoViewer.R0(this.N)) {
                b46Var.setAlpha(jq7.d4);
            } else {
                b46Var.setAlpha((int) ((1.0f - imageReceiver.l1) * 255.0f));
            }
            byte b2 = this.T;
            if (b2 == 3 || b2 == 5) {
                radialProgress2.d = eve.u0(this.r ? eve.Ud : eve.Td, aveVar);
                radialProgress2.draw(canvas);
            } else {
                ghb ghbVar2 = this.N;
                if (ghbVar2 == null || !ghbVar2.type.equals("file")) {
                    ghb ghbVar3 = this.N;
                    if (ghbVar3 == null || !(ghbVar3.type.equals(MediaStreamTrack.AUDIO_TRACK_KIND) || this.N.type.equals("voice"))) {
                        ghb ghbVar4 = this.N;
                        if (ghbVar4 == null || !(ghbVar4.type.equals("venue") || this.N.type.equals("geo"))) {
                            b46Var.draw(canvas);
                        } else {
                            int intrinsicWidth2 = eve.i4.getIntrinsicWidth();
                            int intrinsicHeight2 = eve.i4.getIntrinsicHeight();
                            int M = (int) (imageReceiver.O0 + ((pm.M(52.0f) - intrinsicWidth2) / 2));
                            int M2 = (int) (imageReceiver.P0 + ((pm.M(52.0f) - intrinsicHeight2) / 2));
                            float f5 = imageReceiver.O0;
                            canvas.drawRect(f5, imageReceiver.P0, pm.M(52.0f) + f5, imageReceiver.P0 + pm.M(52.0f), b46.k);
                            eve.i4.setBounds(M, M2, intrinsicWidth2 + M, intrinsicHeight2 + M2);
                            eve.i4.draw(canvas);
                        }
                    } else {
                        int intrinsicWidth3 = eve.h4.getIntrinsicWidth();
                        int intrinsicHeight3 = eve.h4.getIntrinsicHeight();
                        int M3 = (int) (imageReceiver.O0 + ((pm.M(52.0f) - intrinsicWidth3) / 2));
                        int M4 = (int) (imageReceiver.P0 + ((pm.M(52.0f) - intrinsicHeight3) / 2));
                        float f6 = imageReceiver.O0;
                        canvas.drawRect(f6, imageReceiver.P0, pm.M(52.0f) + f6, imageReceiver.P0 + pm.M(52.0f), b46.k);
                        eve.h4.setBounds(M3, M4, intrinsicWidth3 + M3, intrinsicHeight3 + M4);
                        eve.h4.draw(canvas);
                    }
                } else {
                    int intrinsicWidth4 = eve.g4.getIntrinsicWidth();
                    int intrinsicHeight4 = eve.g4.getIntrinsicHeight();
                    int M5 = (int) (imageReceiver.O0 + ((pm.M(52.0f) - intrinsicWidth4) / 2));
                    int M6 = (int) (imageReceiver.P0 + ((pm.M(52.0f) - intrinsicHeight4) / 2));
                    float f7 = imageReceiver.O0;
                    canvas.drawRect(f7, imageReceiver.P0, pm.M(52.0f) + f7, imageReceiver.P0 + pm.M(52.0f), b46.k);
                    eve.g4.setBounds(M5, M6, intrinsicWidth4 + M5, intrinsicHeight4 + M6);
                    eve.g4.draw(canvas);
                }
            }
        }
        if (this.b) {
            if (this.N != null) {
                imageReceiver.t0(!PhotoViewer.R0(r14), false);
            }
            canvas.save();
            float f8 = this.l0;
            u51 u51Var = this.h0;
            if (u51Var != null) {
                f8 *= u51Var.a(0.1f);
            }
            canvas.scale(f8, f8, getMeasuredWidth() / 2, getMeasuredHeight() / 2);
            imageReceiver.g(canvas);
            canvas.restore();
        }
        if (this.U && ((b = this.T) == 7 || b == 2)) {
            radialProgress2.draw(canvas);
        }
        if (this.n && !this.U) {
            if (md6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - pm.M(pm.C), getMeasuredHeight() - 1, eve.h0);
            } else {
                canvas.drawLine(pm.M(pm.C), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, eve.h0);
            }
        }
        if (this.s) {
            eve.j4.setBounds(0, 0, getMeasuredWidth(), pm.M(3.0f));
            eve.j4.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        switch (this.T) {
            case 1:
                sb.append(md6.M0(2131753928, null));
                break;
            case 2:
                sb.append(md6.M0(2131753924, null));
                break;
            case 3:
                sb.append(md6.M0(2131753935, null));
                break;
            case 4:
                sb.append(md6.M0(2131753886, null));
                break;
            case 5:
                sb.append(md6.M0(2131753905, null));
                break;
            case 6:
                sb.append(md6.M0(2131753889, null));
                break;
            case 7:
                sb.append(md6.M0(2131753901, null));
                break;
        }
        StaticLayout staticLayout = this.K;
        boolean z = (staticLayout == null || TextUtils.isEmpty(staticLayout.getText())) ? false : true;
        StaticLayout staticLayout2 = this.M;
        boolean z2 = (staticLayout2 == null || TextUtils.isEmpty(staticLayout2.getText())) ? false : true;
        if (this.T == 5 && z && z2) {
            sb.append(", ");
            sb.append(md6.a0("AccDescrMusicInfo", null, 2131754827, this.M.getText(), this.K.getText()));
        } else {
            if (z) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(this.K.getText());
            }
            if (z2) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(this.M.getText());
            }
        }
        accessibilityNodeInfo.setText(sb);
        cg2 cg2Var = this.f0;
        if (cg2Var != null && cg2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
        byte b = this.T;
        if (b == 3 || b == 5) {
            int iconForCurrentState = getIconForCurrentState();
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState != 1 ? iconForCurrentState != 2 ? iconForCurrentState != 3 ? md6.M0(2131754925, "AccActionPlay") : md6.M0(2131754937, "AccActionCancelDownload") : md6.M0(2131754934, "AccActionDownload") : md6.M0(2131754926, "AccActionPause")));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x032e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0351 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x017d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x012a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0305  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        b46 b46Var;
        float f;
        float f2;
        b46 b46Var2;
        ?? r7;
        float f3;
        float f4;
        dsb dsbVar;
        qnc y;
        String str;
        ghb ghbVar;
        byte b;
        ArrayList arrayList3;
        k6g k6gVar;
        String str2;
        int i3;
        int i4;
        qnc qncVar;
        dsb dsbVar2;
        ImageReceiver imageReceiver;
        String str3;
        String str4;
        znc T;
        vo5 vo5Var;
        ImageReceiver imageReceiver2;
        ImageReceiver imageReceiver3;
        vo5 h;
        String o;
        String concat;
        boolean z2;
        float f5;
        int M;
        cg2 cg2Var;
        tcd tcdVar;
        sgb sgbVar;
        String str5;
        ghb ghbVar2;
        String str6;
        boolean z3;
        char c;
        boolean z4;
        int i5 = 0;
        this.b = false;
        this.M = null;
        this.K = null;
        this.I = null;
        this.S = null;
        this.H = pm.M(27.0f);
        if (this.N == null && this.P == null) {
            setMeasuredDimension(pm.M(100.0f), pm.M(100.0f));
            return;
        }
        if (this.h != null) {
            int size = View.MeasureSpec.getSize(i);
            int M2 = size - pm.M(this.U ? 4.0f : 16.0f);
            e9g e9gVar = this.h;
            setMeasuredDimension(size, pm.M(this.U ? 4.0f : 12.0f) + Math.min(l9g.c(e9gVar.b, e9gVar.c, M2), pm.M(320.0f)) + (this.n ? 1 : 0));
            if (isAttachedToWindow()) {
                this.h.b(M2);
                return;
            }
            return;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int M3 = (size2 - pm.M(pm.C)) - pm.M(8.0f);
        if (this.P != null) {
            arrayList2 = new ArrayList(this.P.thumbs);
        } else {
            ghb ghbVar3 = this.N;
            if (ghbVar3 == null || ghbVar3.photo == null) {
                arrayList = null;
                z = this.U;
                b46Var = this.c;
                if (!z || (ghbVar2 = this.N) == null) {
                    f = 100.0f;
                    f2 = 1.0f;
                    b46Var2 = b46Var;
                    r7 = 1;
                    f3 = 12.0f;
                    f4 = 4.0f;
                } else {
                    f = 100.0f;
                    if (ghbVar2.title != null) {
                        f3 = 12.0f;
                        try {
                            f4 = 4.0f;
                            try {
                                this.K = new StaticLayout(TextUtils.ellipsize(lw3.m(this.N.title.replace('\n', ' '), eve.Z2.getFontMetricsInt(), false, null, 0), eve.Z2, Math.min((int) Math.ceil(eve.Z2.measureText(r0)), M3), TextUtils.TruncateAt.END), eve.Z2, M3 + pm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            } catch (Exception e) {
                                e = e;
                                xc4.g(e, true);
                                b46Var.a(this.N.title);
                                str6 = this.N.description;
                                if (str6 == null) {
                                }
                                r7 = z4;
                                if (this.N.url != null) {
                                }
                                dsbVar = this.P;
                                if (dsbVar != null) {
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            f4 = 4.0f;
                        }
                        b46Var.a(this.N.title);
                    } else {
                        f3 = 12.0f;
                        f4 = 4.0f;
                    }
                    str6 = this.N.description;
                    if (str6 == null) {
                        try {
                        } catch (Exception e3) {
                            e = e3;
                            f2 = 1.0f;
                            b46Var2 = b46Var;
                        }
                        try {
                            z3 = true;
                            c = ' ';
                            b46Var2 = b46Var;
                            f2 = 1.0f;
                        } catch (Exception e4) {
                            e = e4;
                            b46Var2 = b46Var;
                            f2 = 1.0f;
                            z3 = true;
                            c = ' ';
                            xc4.g(e, z3);
                            z4 = z3;
                            r7 = z4;
                            if (this.N.url != null) {
                            }
                            dsbVar = this.P;
                            if (dsbVar != null) {
                            }
                        }
                        try {
                            StaticLayout Q1 = nb2.Q1(lw3.m(str6, eve.a3.getFontMetricsInt(), false, null, 0), eve.a3, M3, M3, 0, 3);
                            this.M = Q1;
                            z4 = z3;
                            if (Q1.getLineCount() > 0) {
                                int i6 = this.L;
                                StaticLayout staticLayout = this.M;
                                this.H = i6 + staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + pm.M(1.0f);
                                z4 = z3;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            xc4.g(e, z3);
                            z4 = z3;
                            r7 = z4;
                            if (this.N.url != null) {
                            }
                            dsbVar = this.P;
                            if (dsbVar != null) {
                            }
                        }
                    } else {
                        f2 = 1.0f;
                        b46Var2 = b46Var;
                        z4 = true;
                        c = ' ';
                    }
                    r7 = z4;
                    if (this.N.url != null) {
                        try {
                            this.I = new StaticLayout(TextUtils.ellipsize(this.N.url.replace('\n', c), eve.a3, Math.min((int) Math.ceil(eve.a3.measureText(r0)), M3), TextUtils.TruncateAt.MIDDLE), eve.a3, M3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            r7 = z4;
                        } catch (Exception e6) {
                            xc4.g(e6, z4);
                            r7 = z4;
                        }
                    }
                }
                dsbVar = this.P;
                if (dsbVar != null) {
                    if (this.y || n57.F3(dsbVar, false)) {
                        this.S = sc4.y(this.P.thumbs, 90, false, null, r7);
                    } else {
                        if (n57.H4(this.P) || n57.W2(this.P, r7)) {
                            this.S = sc4.y(this.P.thumbs, 90, false, null, r7);
                            str = "webp";
                            y = null;
                            ghbVar = this.N;
                            if (ghbVar == null) {
                                if ((ghbVar.content instanceof tcd) && (str5 = ghbVar.type) != null) {
                                    boolean startsWith = str5.startsWith("gif");
                                    ghb ghbVar4 = this.N;
                                    if (startsWith) {
                                        scd scdVar = ghbVar4.thumb;
                                        tcdVar = ((scdVar instanceof tcd) && "video/mp4".equals(scdVar.mime_type)) ? (tcd) this.N.thumb : (tcd) this.N.content;
                                        this.T = (byte) 2;
                                    } else if (ghbVar4.type.equals("photo")) {
                                        ghb ghbVar5 = this.N;
                                        scd scdVar2 = ghbVar5.thumb;
                                        tcdVar = scdVar2 instanceof tcd ? (tcd) scdVar2 : (tcd) ghbVar5.content;
                                    }
                                    if (tcdVar == null) {
                                        scd scdVar3 = this.N.thumb;
                                        if (scdVar3 instanceof tcd) {
                                            tcdVar = (tcd) scdVar3;
                                        }
                                    }
                                    if (tcdVar == null && this.S == null && y == null) {
                                        sgbVar = this.N.send_message;
                                        if (!(sgbVar instanceof ahb) || (sgbVar instanceof xgb)) {
                                            dwb dwbVar = sgbVar.geo;
                                            double d = dwbVar.lat;
                                            b = 3;
                                            arrayList3 = arrayList;
                                            double d2 = dwbVar._long;
                                            if (rd7.w1(this.d).k3 != 2) {
                                                k6gVar = k6g.b(this.N.send_message.geo, 72, 72, 15, Math.min(2, (int) Math.ceil(pm.p)));
                                                str2 = null;
                                            } else {
                                                str2 = pm.f0(this.d, d, d2, 72, 72, true, 15, -1);
                                                k6gVar = null;
                                            }
                                            if (tcdVar != null) {
                                                k6gVar = k6g.c(tcdVar);
                                            }
                                        }
                                    }
                                    b = 3;
                                    arrayList3 = arrayList;
                                    k6gVar = null;
                                    str2 = null;
                                    if (tcdVar != null) {
                                    }
                                }
                                tcdVar = null;
                                if (tcdVar == null) {
                                }
                                if (tcdVar == null) {
                                    sgbVar = this.N.send_message;
                                    if (!(sgbVar instanceof ahb)) {
                                    }
                                    dwb dwbVar2 = sgbVar.geo;
                                    double d3 = dwbVar2.lat;
                                    b = 3;
                                    arrayList3 = arrayList;
                                    double d22 = dwbVar2._long;
                                    if (rd7.w1(this.d).k3 != 2) {
                                    }
                                    if (tcdVar != null) {
                                    }
                                }
                                b = 3;
                                arrayList3 = arrayList;
                                k6gVar = null;
                                str2 = null;
                                if (tcdVar != null) {
                                }
                            } else {
                                b = 3;
                                arrayList3 = arrayList;
                                k6gVar = null;
                                str2 = null;
                            }
                            if (this.P != null) {
                                for (int i7 = 0; i7 < this.P.attributes.size(); i7++) {
                                    esb esbVar = this.P.attributes.get(i7);
                                    if ((esbVar instanceof lsb) || (esbVar instanceof psb)) {
                                        i3 = esbVar.w;
                                        i4 = esbVar.h;
                                        break;
                                    }
                                }
                            }
                            i3 = 0;
                            i4 = 0;
                            if (i3 != 0 || i4 == 0) {
                                qncVar = this.S;
                                if (qncVar == null) {
                                    if (y != null) {
                                        y.size = -1;
                                    }
                                    i3 = qncVar.w;
                                    i4 = qncVar.h;
                                } else {
                                    ghb ghbVar6 = this.N;
                                    if (ghbVar6 != null) {
                                        int[] l1 = n57.l1(ghbVar6);
                                        int i8 = l1[0];
                                        i4 = l1[r7];
                                        i3 = i8;
                                    }
                                }
                            }
                            if (i3 != 0 || i4 == 0) {
                                i3 = pm.M(80.0f);
                                i4 = i3;
                            }
                            dsbVar2 = this.P;
                            imageReceiver = this.a;
                            if (dsbVar2 != null && this.S == null && k6gVar == null && str2 == null) {
                                imageReceiver3 = imageReceiver;
                            } else {
                                if (this.U) {
                                    str3 = "52_52_b";
                                    str4 = "52_52";
                                } else {
                                    int min = Math.min(i3, i4) / 3;
                                    if (this.T == 2) {
                                        Locale locale = Locale.US;
                                        String o2 = op1.o((int) (min / pm.p), "_80_b");
                                        boolean z5 = yda.a;
                                        if (a3i.e(2048) || this.x) {
                                            str4 = o2;
                                            str3 = str4;
                                        } else {
                                            concat = o2.concat("_firstframe");
                                            o = o2.concat("_firstframe");
                                        }
                                    } else {
                                        Locale locale2 = Locale.US;
                                        o = op1.o((int) (min / pm.p), "_80");
                                        concat = o.concat("_b");
                                    }
                                    str4 = o;
                                    str3 = concat;
                                }
                                imageReceiver.V0 = this.T != 6 ? r7 : false;
                                T = sc4.T(arrayList3);
                                if (T != null) {
                                    dsb dsbVar3 = this.P;
                                    if (dsbVar3 != null) {
                                        h = vo5.c(T, dsbVar3);
                                    } else {
                                        TLRPC.Photo photo = this.R;
                                        if (photo != null) {
                                            h = vo5.h(T, photo);
                                        }
                                    }
                                    vo5Var = h;
                                    if (this.T == 2) {
                                        dsb dsbVar4 = this.P;
                                        if (dsbVar4 != null) {
                                            hbd N0 = n57.N0(dsbVar4);
                                            dsb dsbVar5 = this.P;
                                            if (N0 != null) {
                                                vo5 d4 = vo5.d(N0, dsbVar5);
                                                StringBuilder sb = new StringBuilder("100_100");
                                                boolean z6 = yda.a;
                                                sb.append((a3i.e(2048) || this.x) ? "" : "_firstframe");
                                                imageReceiver2 = imageReceiver;
                                                imageReceiver2.W(d4, sb.toString(), vo5.c(this.S, this.P), str4, vo5Var, str3, null, -1L, str, this.e, 1);
                                            } else {
                                                imageReceiver2 = imageReceiver;
                                                vo5 b2 = vo5.b(dsbVar5);
                                                if (this.y) {
                                                    b2.p = (byte) 2;
                                                }
                                                StringBuilder sb2 = new StringBuilder("100_100");
                                                boolean z7 = yda.a;
                                                sb2.append((a3i.e(2048) || this.x) ? "" : "_firstframe");
                                                imageReceiver2.W(b2, sb2.toString(), vo5.c(this.S, this.P), str4, vo5Var, str3, null, this.P.size, str, this.e, 0);
                                            }
                                        } else {
                                            imageReceiver2 = imageReceiver;
                                            if (k6gVar != null) {
                                                imageReceiver2.W(vo5.p(k6gVar), "100_100", vo5.h(this.S, this.R), str4, vo5Var, str3, null, -1L, str, this.e, 1);
                                            } else {
                                                imageReceiver2.W(vo5.g(str2), "100_100", vo5.h(this.S, this.R), str4, vo5Var, str3, null, -1L, str, this.e, 1);
                                            }
                                        }
                                    } else {
                                        imageReceiver2 = imageReceiver;
                                        if (this.S != null) {
                                            aeb e7 = iuh.e(this.P, eve.U6, f2, null);
                                            if (n57.p(this.P)) {
                                                dsb dsbVar6 = this.P;
                                                if (e7 != null) {
                                                    imageReceiver2.W(vo5.b(dsbVar6), "80_80", null, null, vo5Var, str3, e7, this.S.size, str, this.e, 0);
                                                } else {
                                                    imageReceiver2.W(vo5.b(dsbVar6), "80_80", vo5.c(this.S, this.P), str3, vo5Var, str3, null, this.S.size, str, this.e, 0);
                                                }
                                            } else {
                                                dsb dsbVar7 = this.P;
                                                if (dsbVar7 != null) {
                                                    qnc qncVar2 = this.S;
                                                    if (e7 != null) {
                                                        imageReceiver2.W(vo5.c(qncVar2, dsbVar7), str4, null, null, vo5Var, str3, e7, this.S.size, str, this.e, 0);
                                                    } else {
                                                        imageReceiver2.W(vo5.c(qncVar2, dsbVar7), str4, vo5.h(y, this.R), str3, vo5Var, str3, null, this.S.size, str, this.e, 0);
                                                    }
                                                } else {
                                                    imageReceiver2.W(vo5.h(this.S, this.R), str4, vo5.h(y, this.R), str3, vo5Var, str3, null, this.S.size, str, this.e, 0);
                                                }
                                            }
                                        } else if (k6gVar != null) {
                                            imageReceiver2.W(vo5.p(k6gVar), str4, vo5.h(y, this.R), str3, vo5Var, str3, null, -1L, str, this.e, 1);
                                        } else {
                                            imageReceiver2.W(vo5.g(str2), str4, vo5.h(y, this.R), str3, vo5Var, str3, null, -1L, str, this.e, 1);
                                        }
                                    }
                                    imageReceiver3 = imageReceiver2;
                                    boolean z8 = yda.a;
                                    if (!a3i.e(2048) || this.x) {
                                        imageReceiver3.x0 = r7;
                                        imageReceiver3.u0(false);
                                    } else {
                                        imageReceiver3.x0 = false;
                                        imageReceiver3.v0();
                                    }
                                    this.b = r7;
                                }
                                vo5Var = null;
                                if (this.T == 2) {
                                }
                                imageReceiver3 = imageReceiver2;
                                boolean z82 = yda.a;
                                if (a3i.e(2048)) {
                                }
                                imageReceiver3.x0 = r7;
                                imageReceiver3.u0(false);
                                this.b = r7;
                            }
                            z2 = this.U;
                            RadialProgress2 radialProgress2 = this.d0;
                            if (z2) {
                                StaticLayout staticLayout2 = this.K;
                                if (staticLayout2 != null && staticLayout2.getLineCount() != 0) {
                                    StaticLayout staticLayout3 = this.K;
                                    i5 = staticLayout3.getLineBottom(staticLayout3.getLineCount() - r7);
                                }
                                StaticLayout staticLayout4 = this.M;
                                if (staticLayout4 != null && staticLayout4.getLineCount() != 0) {
                                    StaticLayout staticLayout5 = this.M;
                                    i5 += staticLayout5.getLineBottom(staticLayout5.getLineCount() - r7);
                                }
                                StaticLayout staticLayout6 = this.I;
                                if (staticLayout6 != null && staticLayout6.getLineCount() > 0) {
                                    StaticLayout staticLayout7 = this.I;
                                    i5 += staticLayout7.getLineBottom(staticLayout7.getLineCount() - r7);
                                }
                                setMeasuredDimension(View.MeasureSpec.getSize(i), tm6.g(16.0f, Math.max(pm.M(52.0f), i5), pm.M(68.0f)) + (this.n ? 1 : 0));
                                int M4 = pm.M(52.0f);
                                if (md6.a0) {
                                    f5 = 8.0f;
                                    M = tm6.B(8.0f, View.MeasureSpec.getSize(i), M4);
                                } else {
                                    f5 = 8.0f;
                                    M = pm.M(8.0f);
                                }
                                b46Var2.setBounds(M, pm.M(f5), M + M4, pm.M(60.0f));
                                float f6 = M4;
                                imageReceiver3.g0(M, pm.M(f5), f6, f6);
                                byte b3 = this.T;
                                if (b3 == b || b3 == 5) {
                                    radialProgress2.setCircleRadius(pm.M(24.0f));
                                    radialProgress2.o(pm.M(f4) + M, pm.M(f3), pm.M(48.0f) + M, pm.M(56.0f));
                                }
                            } else {
                                int size3 = View.MeasureSpec.getSize(i2);
                                if (size3 == 0) {
                                    size3 = pm.M(f);
                                }
                                setMeasuredDimension(size2, size3);
                                int E = qm8.E(24.0f, size2, 2);
                                int E2 = qm8.E(24.0f, size3, 2);
                                radialProgress2.o(E, E2, pm.M(24.0f) + E, pm.M(24.0f) + E2);
                                radialProgress2.setCircleRadius(pm.M(f3));
                                imageReceiver3.g0(0.0f, 0.0f, size2, size3);
                            }
                            cg2Var = this.f0;
                            if (cg2Var == null) {
                                measureChildWithMargins(cg2Var, i, 0, i2, 0);
                                return;
                            }
                            return;
                        }
                        byte b4 = this.T;
                        if (b4 != 5 && b4 != 3) {
                            this.S = sc4.y(this.P.thumbs, 90, false, null, r7);
                        }
                    }
                    y = null;
                    str = null;
                    ghbVar = this.N;
                    if (ghbVar == null) {
                    }
                    if (this.P != null) {
                    }
                    i3 = 0;
                    i4 = 0;
                    if (i3 != 0) {
                    }
                    qncVar = this.S;
                    if (qncVar == null) {
                    }
                    if (i3 != 0) {
                    }
                    i3 = pm.M(80.0f);
                    i4 = i3;
                    dsbVar2 = this.P;
                    imageReceiver = this.a;
                    if (dsbVar2 != null) {
                    }
                    if (this.U) {
                    }
                    imageReceiver.V0 = this.T != 6 ? r7 : false;
                    T = sc4.T(arrayList3);
                    if (T != null) {
                    }
                    vo5Var = null;
                    if (this.T == 2) {
                    }
                    imageReceiver3 = imageReceiver2;
                    boolean z822 = yda.a;
                    if (a3i.e(2048)) {
                    }
                    imageReceiver3.x0 = r7;
                    imageReceiver3.u0(false);
                    this.b = r7;
                    z2 = this.U;
                    RadialProgress2 radialProgress22 = this.d0;
                    if (z2) {
                    }
                    cg2Var = this.f0;
                    if (cg2Var == null) {
                    }
                } else {
                    ghb ghbVar7 = this.N;
                    if (ghbVar7 != null && ghbVar7.photo != null) {
                        this.S = sc4.y(arrayList, pm.b1(false), r7, null, r7);
                        y = sc4.y(arrayList, 80, false, null, r7);
                        if (y != this.S) {
                            str = null;
                            ghbVar = this.N;
                            if (ghbVar == null) {
                            }
                            if (this.P != null) {
                            }
                            i3 = 0;
                            i4 = 0;
                            if (i3 != 0) {
                            }
                            qncVar = this.S;
                            if (qncVar == null) {
                            }
                            if (i3 != 0) {
                            }
                            i3 = pm.M(80.0f);
                            i4 = i3;
                            dsbVar2 = this.P;
                            imageReceiver = this.a;
                            if (dsbVar2 != null) {
                            }
                            if (this.U) {
                            }
                            imageReceiver.V0 = this.T != 6 ? r7 : false;
                            T = sc4.T(arrayList3);
                            if (T != null) {
                            }
                            vo5Var = null;
                            if (this.T == 2) {
                            }
                            imageReceiver3 = imageReceiver2;
                            boolean z8222 = yda.a;
                            if (a3i.e(2048)) {
                            }
                            imageReceiver3.x0 = r7;
                            imageReceiver3.u0(false);
                            this.b = r7;
                            z2 = this.U;
                            RadialProgress2 radialProgress222 = this.d0;
                            if (z2) {
                            }
                            cg2Var = this.f0;
                            if (cg2Var == null) {
                            }
                        }
                    }
                    y = null;
                    str = null;
                    ghbVar = this.N;
                    if (ghbVar == null) {
                    }
                    if (this.P != null) {
                    }
                    i3 = 0;
                    i4 = 0;
                    if (i3 != 0) {
                    }
                    qncVar = this.S;
                    if (qncVar == null) {
                    }
                    if (i3 != 0) {
                    }
                    i3 = pm.M(80.0f);
                    i4 = i3;
                    dsbVar2 = this.P;
                    imageReceiver = this.a;
                    if (dsbVar2 != null) {
                    }
                    if (this.U) {
                    }
                    imageReceiver.V0 = this.T != 6 ? r7 : false;
                    T = sc4.T(arrayList3);
                    if (T != null) {
                    }
                    vo5Var = null;
                    if (this.T == 2) {
                    }
                    imageReceiver3 = imageReceiver2;
                    boolean z82222 = yda.a;
                    if (a3i.e(2048)) {
                    }
                    imageReceiver3.x0 = r7;
                    imageReceiver3.u0(false);
                    this.b = r7;
                    z2 = this.U;
                    RadialProgress2 radialProgress2222 = this.d0;
                    if (z2) {
                    }
                    cg2Var = this.f0;
                    if (cg2Var == null) {
                    }
                }
            } else {
                arrayList2 = new ArrayList(this.N.photo.sizes);
            }
        }
        arrayList = arrayList2;
        z = this.U;
        b46Var = this.c;
        if (z) {
        }
        f = 100.0f;
        f2 = 1.0f;
        b46Var2 = b46Var;
        r7 = 1;
        f3 = 12.0f;
        f4 = 4.0f;
        dsbVar = this.P;
        if (dsbVar != null) {
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        scd scdVar;
        if (this.U || this.g0 == null || this.N == null) {
            return super.onTouchEvent(motionEvent);
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        Typeface typeface = pm.a;
        byte b = this.T;
        b46 b46Var = this.c;
        boolean z = true;
        if (b == 3 || b == 5) {
            boolean contains = b46Var.getBounds().contains(x, y);
            int action = motionEvent.getAction();
            RadialProgress2 radialProgress2 = this.d0;
            if (action == 0) {
                if (contains) {
                    this.r = true;
                    radialProgress2.m(true, false);
                    invalidate();
                }
            } else if (this.r) {
                if (motionEvent.getAction() == 1) {
                    this.r = false;
                    playSoundEffect(0);
                    a();
                    invalidate();
                } else if (motionEvent.getAction() == 3) {
                    this.r = false;
                    invalidate();
                } else if (motionEvent.getAction() == 2 && !contains) {
                    this.r = false;
                    invalidate();
                }
                radialProgress2.m(this.r, false);
            }
            z = false;
        } else {
            ghb ghbVar = this.N;
            if (ghbVar != null && (scdVar = ghbVar.content) != null && !TextUtils.isEmpty(scdVar.url)) {
                if (motionEvent.getAction() == 0) {
                    if (b46Var.getBounds().contains(x, y)) {
                        this.r = true;
                    }
                } else if (this.r) {
                    if (motionEvent.getAction() == 1) {
                        this.r = false;
                        playSoundEffect(0);
                        ((b37) ((m27) this.g0).a.Z.c).k(getResult());
                    } else if (motionEvent.getAction() == 3) {
                        this.r = false;
                    } else if (motionEvent.getAction() == 2 && !b46Var.getBounds().contains(x, y)) {
                        this.r = false;
                    }
                }
            }
            z = false;
        }
        return !z ? super.onTouchEvent(motionEvent) : z;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        byte b;
        if (i != 16 || ((b = this.T) != 3 && b != 5)) {
            return super.performAccessibilityAction(i, bundle);
        }
        a();
        return true;
    }

    public void setCanPreviewGif(boolean z) {
        this.w = z;
    }

    public void setDelegate(dw2 dw2Var) {
        this.g0 = dw2Var;
    }

    public void setIsKeyboard(boolean z) {
        this.x = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        u51 u51Var = this.h0;
        if (u51Var != null) {
            u51Var.c(z || this.e0);
        }
    }

    public void setScaled(boolean z) {
        this.e0 = z;
        u51 u51Var = this.h0;
        if (u51Var != null) {
            u51Var.c(isPressed() || this.e0);
        }
    }

    @Override // ar3
    public final void o(long j, long j2) {
    }

    public ew2(Context context) {
        this(null, context, false);
    }
}
