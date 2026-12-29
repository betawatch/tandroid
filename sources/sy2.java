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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sy2 extends FrameLayout implements zt3 {
    public int H;
    public StaticLayout I;
    public final int J;
    public StaticLayout K;
    public final int L;
    public StaticLayout M;
    public ntb N;
    public k2d O;
    public TLRPC.Document P;
    public int Q;
    public TLRPC.Photo R;
    public TLRPC.PhotoSize S;
    public byte T;
    public boolean U;
    public dc7 V;
    public AnimatorSet W;
    public final ImageReceiver a;
    public final Paint a0;
    public boolean b;
    public final int b0;
    public final r96 c;
    public int c0;
    public final int d;
    public final RadialProgress2 d0;
    public Object e;
    public boolean e0;
    public final ule f;
    public final ki2 f0;
    public ry2 g0;
    public s1g h;
    public m61 h0;
    public boolean i0;
    public String j0;
    public boolean k0;
    public float l0;
    public final w30 m0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    static {
        new AccelerateInterpolator(0.5f);
    }

    public sy2(ule uleVar, Context context, boolean z) {
        super(context);
        int i = t9f.w0;
        this.d = i;
        this.J = nm.M(7.0f);
        this.L = nm.M(27.0f);
        this.l0 = 1.0f;
        this.m0 = new w30(this, (byte) 2);
        this.f = uleVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.k0(1);
        imageReceiver.z0 = true;
        this.c = new r96(0, uleVar);
        this.d0 = new RadialProgress2(this, null);
        this.b0 = bu3.q(i).k();
        setFocusable(true);
        if (z) {
            Paint paint = new Paint();
            this.a0 = paint;
            int i2 = yle.ui;
            paint.setColor(yle.u0(i2, uleVar));
            ki2 ki2Var = new ki2(21, uleVar, context);
            this.f0 = ki2Var;
            ki2Var.setVisibility(4);
            ki2Var.b(-1, i2, yle.e7);
            ki2Var.setDrawUnchecked(false);
            ki2Var.setDrawBackgroundAsArc(1);
            addView(ki2Var, euh.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
        }
        setWillNotDraw(false);
    }

    private int getIconForCurrentState() {
        byte b = this.T;
        RadialProgress2 radialProgress2 = this.d0;
        if (b != 3 && b != 5) {
            radialProgress2.f(yle.We, yle.Xe, yle.Ye, yle.Ze);
            return this.c0 == 1 ? 10 : 4;
        }
        radialProgress2.f(yle.Te, yle.Ue, yle.fd, yle.gd);
        int i = this.c0;
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        return i == 4 ? 3 : 0;
    }

    @Override // zt3
    public final void H(boolean z) {
        f(true, z);
    }

    @Override // zt3
    public final void T(String str) {
        this.k0 = true;
        this.d0.n(true, 1.0f);
        f(false, true);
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
                        pg4.I(i3).g(this.P);
                    } else if (this.N.content instanceof a5d) {
                        pg4.I(i3).e(null, null, wyf.c(this.N.content), null, null, null);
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
                pg4.I(i3).a0(this.P, this.N, 1, 0);
            } else if (this.N.content instanceof a5d) {
                i = 4;
                pg4.I(i3).Z(null, null, wyf.c(this.N.content), null, null, null, null, 0L, 3, 1);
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
        TLRPC.Document document = this.P;
        if (document == null) {
            ntb ntbVar = this.N;
            if (ntbVar != null) {
                if (ntbVar.photo != null) {
                    this.T = (byte) 7;
                } else if (ntbVar.type.equals(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                    this.T = (byte) 5;
                } else if (this.N.type.equals("voice")) {
                    this.T = (byte) 3;
                }
            }
        } else if (dc7.G3(document, false)) {
            this.T = (byte) 2;
        } else if (dc7.H4(this.P) || dc7.W2(this.P, true)) {
            this.T = (byte) 6;
        } else if (dc7.X3(this.P)) {
            this.T = (byte) 5;
        } else if (dc7.e5(this.P)) {
            this.T = (byte) 3;
        }
        byte b = this.T;
        if (b == 3 || b == 5) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = -Utilities.b.nextInt();
            tL_message.peer_id = new llc();
            llc llcVar = new llc();
            tL_message.from_id = llcVar;
            ukc ukcVar = tL_message.peer_id;
            int i = this.d;
            long e = t9f.h(i).e();
            llcVar.user_id = e;
            ukcVar.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            TLRPC.MessageMedia messageMedia = tL_message.media;
            messageMedia.document.file_reference = new byte[0];
            tL_message.flags |= 768;
            TLRPC.Document document2 = this.P;
            if (document2 != null) {
                messageMedia.document = document2;
                tL_message.attachPath = "";
            } else {
                String x = zt5.x(this.N.content.url, this.T == 5 ? "mp3" : "ogg");
                TLRPC.Document document3 = tL_message.media.document;
                document3.id = 0L;
                document3.access_hash = 0L;
                document3.date = tL_message.date;
                document3.mime_type = h50.i("audio/", x);
                TLRPC.Document document4 = tL_message.media.document;
                document4.size = 0L;
                document4.dc_id = 0;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                tL_documentAttributeAudio.duration = dc7.k1(this.N);
                ntb ntbVar2 = this.N;
                String str = ntbVar2.title;
                if (str == null) {
                    str = "";
                }
                tL_documentAttributeAudio.title = str;
                String str2 = ntbVar2.description;
                tL_documentAttributeAudio.performer = str2 != null ? str2 : "";
                tL_documentAttributeAudio.flags |= 3;
                if (this.T == 3) {
                    tL_documentAttributeAudio.voice = true;
                }
                tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                x0c x0cVar = new x0c();
                StringBuilder sb = new StringBuilder();
                sb.append(Utilities.a(this.N.content.url));
                sb.append(".");
                sb.append(zt5.x(this.N.content.url, this.T == 5 ? "mp3" : "ogg"));
                x0cVar.file_name = sb.toString();
                tL_message.media.document.attributes.add(x0cVar);
                File B = pg4.B(4);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Utilities.a(this.N.content.url));
                sb2.append(".");
                sb2.append(zt5.x(this.N.content.url, this.T == 5 ? "mp3" : "ogg"));
                tL_message.attachPath = new File(B, sb2.toString()).getAbsolutePath();
            }
            this.V = new dc7(i, tL_message, false, true);
        }
    }

    public final void c(boolean z, boolean z2) {
        ki2 ki2Var = this.f0;
        if (ki2Var == null) {
            return;
        }
        if (ki2Var.getVisibility() != 0) {
            ki2Var.setVisibility(0);
        }
        ki2Var.a(z, z2);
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
        this.W.addListener(new y7((Object) this, z, (byte) 24));
        this.W.start();
    }

    public final void d(int i, Object obj, TLRPC.Document document) {
        this.n = false;
        this.s = false;
        this.Q = i;
        this.N = null;
        this.e = obj;
        this.P = document;
        this.R = null;
        this.U = true;
        this.y = true;
        b();
        this.T = (byte) 2;
        requestLayout();
        this.j0 = null;
        this.k0 = false;
        this.i0 = false;
        f(false, false);
    }

    public final void e(ntb ntbVar, k2d k2dVar, boolean z, boolean z2, boolean z3, boolean z4) {
        this.n = z2;
        this.s = z3;
        this.O = k2dVar;
        this.N = ntbVar;
        this.e = ntbVar;
        if (ntbVar != null) {
            this.P = ntbVar.document;
            this.R = ntbVar.photo;
        } else {
            this.P = null;
            this.R = null;
        }
        this.U = z;
        this.y = z4;
        s1g s1gVar = this.h;
        if (s1gVar != null && s1gVar.r) {
            s1gVar.r = false;
            s1gVar.h.q(false);
            s1gVar.h.r();
            z1g.r(s1gVar.c);
        }
        this.h = (ntbVar == null || !(ntbVar.send_message instanceof mtb)) ? null : new s1g(this, this.d, ntbVar, this.f);
        b();
        if (z4) {
            this.T = (byte) 2;
        }
        requestLayout();
        this.j0 = null;
        this.k0 = false;
        this.i0 = false;
        f(false, false);
    }

    public final void f(boolean z, boolean z2) {
        boolean containsKey;
        String str = this.j0;
        if (str == null && !this.i0) {
            this.i0 = true;
            Utilities.g.b(new qy2(this, z));
            this.d0.setIcon(4, z, false);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.c0 = -1;
            this.d0.setIcon(4, z, false);
            return;
        }
        if (this.P != null) {
            containsKey = pg4.I(this.d).V(this.j0);
        } else {
            containsKey = zt5.z().C.containsKey(this.j0);
        }
        if (containsKey || !this.k0) {
            bu3.q(this.d).a(this.j0, null, this);
            byte b = this.T;
            if (b != 5 && b != 3) {
                this.c0 = 1;
                Float s = zt5.z().s(this.j0);
                this.d0.n(false, s != null ? s.floatValue() : 0.0f);
            } else if (containsKey) {
                this.c0 = 4;
                Float s2 = zt5.z().s(this.j0);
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
            bu3.q(this.d).v(this);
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

    public ntb getBotInlineResult() {
        return this.N;
    }

    public int getDate() {
        return this.Q;
    }

    public TLRPC.Document getDocument() {
        return this.P;
    }

    public k2d getInlineBot() {
        return this.O;
    }

    public dc7 getMessageObject() {
        return this.V;
    }

    @Override // zt3
    public int getObserverTag() {
        return this.b0;
    }

    public Object getParentObject() {
        return this.e;
    }

    public ImageReceiver getPhotoImage() {
        return this.a;
    }

    public ntb getResult() {
        return this.N;
    }

    @Override // zt3
    public final void j(long j, long j2) {
        this.d0.n(true, Math.min(1.0f, j / j2));
        byte b = this.T;
        if (b == 3 || b == 5) {
            if (this.c0 != 4) {
                f(false, true);
            }
        } else if (this.c0 != 1) {
            f(false, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a.H()) {
            f(false, false);
        }
        this.d0.d();
        if (this.h == null || getMeasuredWidth() <= 0) {
            return;
        }
        this.h.e(getMeasuredWidth() - nm.M(this.U ? 4.0f : 16.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        this.d0.e();
        bu3.q(this.d).v(this);
        s1g s1gVar = this.h;
        if (s1gVar == null || !s1gVar.r) {
            return;
        }
        s1gVar.r = false;
        s1gVar.h.q(false);
        s1gVar.h.r();
        z1g.r(s1gVar.c);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b;
        s1g s1gVar = this.h;
        if (s1gVar != null) {
            s1gVar.a(canvas, nm.M(this.U ? 2.0f : 8.0f), nm.M(this.U ? 2.0f : 6.0f));
            if (!this.n || this.U) {
                return;
            }
            canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, yle.h0);
            return;
        }
        ImageReceiver imageReceiver = this.a;
        ki2 ki2Var = this.f0;
        if (ki2Var != null && (ki2Var.a.q || !imageReceiver.A() || imageReceiver.l1 != 1.0f || PhotoViewer.Q0((dc7) this.e))) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.a0);
        }
        if (this.K != null) {
            canvas.save();
            canvas.translate(nm.M(fj6.a0 ? 8.0f : nm.C), this.J);
            this.K.draw(canvas);
            canvas.restore();
        }
        StaticLayout staticLayout = this.M;
        ule uleVar = this.f;
        if (staticLayout != null) {
            yle.a3.setColor(yle.u0(yle.t6, uleVar));
            canvas.save();
            canvas.translate(nm.M(fj6.a0 ? 8.0f : nm.C), this.L);
            this.M.draw(canvas);
            canvas.restore();
        }
        if (this.I != null) {
            yle.a3.setColor(yle.u0(yle.D6, uleVar));
            canvas.save();
            canvas.translate(nm.M(fj6.a0 ? 8.0f : nm.C), this.H);
            this.I.draw(canvas);
            canvas.restore();
        }
        boolean z = this.U;
        RadialProgress2 radialProgress2 = this.d0;
        if (z) {
            ntb ntbVar = this.N;
            if (ntbVar != null) {
                btb btbVar = ntbVar.send_message;
                if ((btbVar instanceof etb) || (btbVar instanceof itb)) {
                    int intrinsicWidth = yle.i4.getIntrinsicWidth();
                    int intrinsicHeight = yle.i4.getIntrinsicHeight();
                    float f = imageReceiver.O0;
                    float f2 = imageReceiver.Q0;
                    int x = (int) oq1.x(f2, intrinsicWidth, 2.0f, f);
                    float f3 = imageReceiver.P0;
                    float f4 = imageReceiver.R0;
                    int x2 = (int) oq1.x(f4, intrinsicHeight, 2.0f, f3);
                    canvas.drawRect(f, f3, f2 + f, f3 + f4, r96.k);
                    yle.i4.setBounds(x, x2, intrinsicWidth + x, intrinsicHeight + x2);
                    yle.i4.draw(canvas);
                }
            }
        } else {
            boolean z2 = this.b;
            r96 r96Var = this.c;
            if (!z2 || PhotoViewer.R0(this.N)) {
                r96Var.setAlpha(ex7.d4);
            } else {
                r96Var.setAlpha((int) ((1.0f - imageReceiver.l1) * 255.0f));
            }
            byte b2 = this.T;
            if (b2 == 3 || b2 == 5) {
                radialProgress2.d = yle.u0(this.r ? yle.Ud : yle.Td, uleVar);
                radialProgress2.draw(canvas);
            } else {
                ntb ntbVar2 = this.N;
                if (ntbVar2 == null || !ntbVar2.type.equals("file")) {
                    ntb ntbVar3 = this.N;
                    if (ntbVar3 == null || !(ntbVar3.type.equals(MediaStreamTrack.AUDIO_TRACK_KIND) || this.N.type.equals("voice"))) {
                        ntb ntbVar4 = this.N;
                        if (ntbVar4 == null || !(ntbVar4.type.equals("venue") || this.N.type.equals("geo"))) {
                            r96Var.draw(canvas);
                        } else {
                            int intrinsicWidth2 = yle.i4.getIntrinsicWidth();
                            int intrinsicHeight2 = yle.i4.getIntrinsicHeight();
                            int M = (int) (imageReceiver.O0 + ((nm.M(52.0f) - intrinsicWidth2) / 2));
                            int M2 = (int) (imageReceiver.P0 + ((nm.M(52.0f) - intrinsicHeight2) / 2));
                            float f5 = imageReceiver.O0;
                            canvas.drawRect(f5, imageReceiver.P0, nm.M(52.0f) + f5, imageReceiver.P0 + nm.M(52.0f), r96.k);
                            yle.i4.setBounds(M, M2, intrinsicWidth2 + M, intrinsicHeight2 + M2);
                            yle.i4.draw(canvas);
                        }
                    } else {
                        int intrinsicWidth3 = yle.h4.getIntrinsicWidth();
                        int intrinsicHeight3 = yle.h4.getIntrinsicHeight();
                        int M3 = (int) (imageReceiver.O0 + ((nm.M(52.0f) - intrinsicWidth3) / 2));
                        int M4 = (int) (imageReceiver.P0 + ((nm.M(52.0f) - intrinsicHeight3) / 2));
                        float f6 = imageReceiver.O0;
                        canvas.drawRect(f6, imageReceiver.P0, nm.M(52.0f) + f6, imageReceiver.P0 + nm.M(52.0f), r96.k);
                        yle.h4.setBounds(M3, M4, intrinsicWidth3 + M3, intrinsicHeight3 + M4);
                        yle.h4.draw(canvas);
                    }
                } else {
                    int intrinsicWidth4 = yle.g4.getIntrinsicWidth();
                    int intrinsicHeight4 = yle.g4.getIntrinsicHeight();
                    int M5 = (int) (imageReceiver.O0 + ((nm.M(52.0f) - intrinsicWidth4) / 2));
                    int M6 = (int) (imageReceiver.P0 + ((nm.M(52.0f) - intrinsicHeight4) / 2));
                    float f7 = imageReceiver.O0;
                    canvas.drawRect(f7, imageReceiver.P0, nm.M(52.0f) + f7, imageReceiver.P0 + nm.M(52.0f), r96.k);
                    yle.g4.setBounds(M5, M6, intrinsicWidth4 + M5, intrinsicHeight4 + M6);
                    yle.g4.draw(canvas);
                }
            }
        }
        if (this.b) {
            if (this.N != null) {
                imageReceiver.t0(!PhotoViewer.R0(r14), false);
            }
            canvas.save();
            float f8 = this.l0;
            m61 m61Var = this.h0;
            if (m61Var != null) {
                f8 *= m61Var.a(0.1f);
            }
            canvas.scale(f8, f8, getMeasuredWidth() / 2, getMeasuredHeight() / 2);
            imageReceiver.g(canvas);
            canvas.restore();
        }
        if (this.U && ((b = this.T) == 7 || b == 2)) {
            radialProgress2.draw(canvas);
        }
        if (this.n && !this.U) {
            if (fj6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - nm.M(nm.C), getMeasuredHeight() - 1, yle.h0);
            } else {
                canvas.drawLine(nm.M(nm.C), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, yle.h0);
            }
        }
        if (this.s) {
            yle.j4.setBounds(0, 0, getMeasuredWidth(), nm.M(3.0f));
            yle.j4.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        switch (this.T) {
            case 1:
                sb.append(fj6.M0(2131753928, null));
                break;
            case 2:
                sb.append(fj6.M0(2131753924, null));
                break;
            case 3:
                sb.append(fj6.M0(2131753935, null));
                break;
            case 4:
                sb.append(fj6.M0(2131753886, null));
                break;
            case 5:
                sb.append(fj6.M0(2131753905, null));
                break;
            case 6:
                sb.append(fj6.M0(2131753889, null));
                break;
            case 7:
                sb.append(fj6.M0(2131753901, null));
                break;
        }
        StaticLayout staticLayout = this.K;
        boolean z = (staticLayout == null || TextUtils.isEmpty(staticLayout.getText())) ? false : true;
        StaticLayout staticLayout2 = this.M;
        boolean z2 = (staticLayout2 == null || TextUtils.isEmpty(staticLayout2.getText())) ? false : true;
        if (this.T == 5 && z && z2) {
            sb.append(", ");
            sb.append(fj6.a0("AccDescrMusicInfo", null, 2131754827, this.M.getText(), this.K.getText()));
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
        ki2 ki2Var = this.f0;
        if (ki2Var != null && ki2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
        byte b = this.T;
        if (b == 3 || b == 5) {
            int iconForCurrentState = getIconForCurrentState();
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState != 1 ? iconForCurrentState != 2 ? iconForCurrentState != 3 ? fj6.M0(2131754925, "AccActionPlay") : fj6.M0(2131754937, "AccActionCancelDownload") : fj6.M0(2131754934, "AccActionDownload") : fj6.M0(2131754926, "AccActionPause")));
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
        r96 r96Var;
        float f;
        float f2;
        r96 r96Var2;
        ?? r7;
        float f3;
        float f4;
        TLRPC.Document document;
        TLRPC.PhotoSize y;
        String str;
        ntb ntbVar;
        byte b;
        ArrayList arrayList3;
        wyf wyfVar;
        String str2;
        int i3;
        int i4;
        TLRPC.PhotoSize photoSize;
        TLRPC.Document document2;
        ImageReceiver imageReceiver;
        String str3;
        String str4;
        TLRPC.TL_photoStrippedSize T;
        au5 au5Var;
        ImageReceiver imageReceiver2;
        ImageReceiver imageReceiver3;
        au5 i5;
        String o;
        String concat;
        boolean z2;
        float f5;
        int M;
        ki2 ki2Var;
        a5d a5dVar;
        btb btbVar;
        String str5;
        ntb ntbVar2;
        String str6;
        boolean z3;
        char c;
        boolean z4;
        int i6 = 0;
        this.b = false;
        this.M = null;
        this.K = null;
        this.I = null;
        this.S = null;
        this.H = nm.M(27.0f);
        if (this.N == null && this.P == null) {
            setMeasuredDimension(nm.M(100.0f), nm.M(100.0f));
            return;
        }
        if (this.h != null) {
            int size = View.MeasureSpec.getSize(i);
            int M2 = size - nm.M(this.U ? 4.0f : 16.0f);
            s1g s1gVar = this.h;
            setMeasuredDimension(size, nm.M(this.U ? 4.0f : 12.0f) + Math.min(z1g.c(s1gVar.b, s1gVar.c, M2), nm.M(320.0f)) + (this.n ? 1 : 0));
            if (isAttachedToWindow()) {
                this.h.e(M2);
                return;
            }
            return;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int M3 = (size2 - nm.M(nm.C)) - nm.M(8.0f);
        if (this.P != null) {
            arrayList2 = new ArrayList(this.P.thumbs);
        } else {
            ntb ntbVar3 = this.N;
            if (ntbVar3 == null || ntbVar3.photo == null) {
                arrayList = null;
                z = this.U;
                r96Var = this.c;
                if (!z || (ntbVar2 = this.N) == null) {
                    f = 100.0f;
                    f2 = 1.0f;
                    r96Var2 = r96Var;
                    r7 = 1;
                    f3 = 12.0f;
                    f4 = 4.0f;
                } else {
                    f = 100.0f;
                    if (ntbVar2.title != null) {
                        f3 = 12.0f;
                        try {
                            f4 = 4.0f;
                            try {
                                this.K = new StaticLayout(TextUtils.ellipsize(oz3.m(this.N.title.replace('\n', ' '), yle.Z2.getFontMetricsInt(), false, null, 0), yle.Z2, Math.min((int) Math.ceil(yle.Z2.measureText(r0)), M3), TextUtils.TruncateAt.END), yle.Z2, M3 + nm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            } catch (Exception e) {
                                e = e;
                                ug4.g(e, true);
                                r96Var.a(this.N.title);
                                str6 = this.N.description;
                                if (str6 == null) {
                                }
                                r7 = z4;
                                if (this.N.url != null) {
                                }
                                document = this.P;
                                if (document != null) {
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            f4 = 4.0f;
                        }
                        r96Var.a(this.N.title);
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
                            r96Var2 = r96Var;
                        }
                        try {
                            z3 = true;
                            c = ' ';
                            r96Var2 = r96Var;
                            f2 = 1.0f;
                        } catch (Exception e4) {
                            e = e4;
                            r96Var2 = r96Var;
                            f2 = 1.0f;
                            z3 = true;
                            c = ' ';
                            ug4.g(e, z3);
                            z4 = z3;
                            r7 = z4;
                            if (this.N.url != null) {
                            }
                            document = this.P;
                            if (document != null) {
                            }
                        }
                        try {
                            StaticLayout Q1 = pd2.Q1(oz3.m(str6, yle.a3.getFontMetricsInt(), false, null, 0), yle.a3, M3, M3, 0, 3);
                            this.M = Q1;
                            z4 = z3;
                            if (Q1.getLineCount() > 0) {
                                int i7 = this.L;
                                StaticLayout staticLayout = this.M;
                                this.H = i7 + staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + nm.M(1.0f);
                                z4 = z3;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            ug4.g(e, z3);
                            z4 = z3;
                            r7 = z4;
                            if (this.N.url != null) {
                            }
                            document = this.P;
                            if (document != null) {
                            }
                        }
                    } else {
                        f2 = 1.0f;
                        r96Var2 = r96Var;
                        z4 = true;
                        c = ' ';
                    }
                    r7 = z4;
                    if (this.N.url != null) {
                        try {
                            this.I = new StaticLayout(TextUtils.ellipsize(this.N.url.replace('\n', c), yle.a3, Math.min((int) Math.ceil(yle.a3.measureText(r0)), M3), TextUtils.TruncateAt.MIDDLE), yle.a3, M3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            r7 = z4;
                        } catch (Exception e6) {
                            ug4.g(e6, z4);
                            r7 = z4;
                        }
                    }
                }
                document = this.P;
                if (document != null) {
                    if (this.y || dc7.G3(document, false)) {
                        this.S = pg4.y(this.P.thumbs, 90, false, null, r7);
                    } else {
                        if (dc7.H4(this.P) || dc7.W2(this.P, r7)) {
                            this.S = pg4.y(this.P.thumbs, 90, false, null, r7);
                            str = "webp";
                            y = null;
                            ntbVar = this.N;
                            if (ntbVar == null) {
                                if ((ntbVar.content instanceof a5d) && (str5 = ntbVar.type) != null) {
                                    boolean startsWith = str5.startsWith("gif");
                                    ntb ntbVar4 = this.N;
                                    if (startsWith) {
                                        z4d z4dVar = ntbVar4.thumb;
                                        a5dVar = ((z4dVar instanceof a5d) && "video/mp4".equals(z4dVar.mime_type)) ? (a5d) this.N.thumb : (a5d) this.N.content;
                                        this.T = (byte) 2;
                                    } else if (ntbVar4.type.equals("photo")) {
                                        ntb ntbVar5 = this.N;
                                        z4d z4dVar2 = ntbVar5.thumb;
                                        a5dVar = z4dVar2 instanceof a5d ? (a5d) z4dVar2 : (a5d) ntbVar5.content;
                                    }
                                    if (a5dVar == null) {
                                        z4d z4dVar3 = this.N.thumb;
                                        if (z4dVar3 instanceof a5d) {
                                            a5dVar = (a5d) z4dVar3;
                                        }
                                    }
                                    if (a5dVar == null && this.S == null && y == null) {
                                        btbVar = this.N.send_message;
                                        if (!(btbVar instanceof itb) || (btbVar instanceof etb)) {
                                            k3c k3cVar = btbVar.geo;
                                            double d = k3cVar.lat;
                                            b = 3;
                                            arrayList3 = arrayList;
                                            double d2 = k3cVar._long;
                                            if (mk7.w1(this.d).k3 != 2) {
                                                wyfVar = wyf.b(this.N.send_message.geo, 72, 72, 15, Math.min(2, (int) Math.ceil(nm.p)));
                                                str2 = null;
                                            } else {
                                                str2 = nm.f0(this.d, d, d2, 72, 72, true, 15, -1);
                                                wyfVar = null;
                                            }
                                            if (a5dVar != null) {
                                                wyfVar = wyf.c(a5dVar);
                                            }
                                        }
                                    }
                                    b = 3;
                                    arrayList3 = arrayList;
                                    wyfVar = null;
                                    str2 = null;
                                    if (a5dVar != null) {
                                    }
                                }
                                a5dVar = null;
                                if (a5dVar == null) {
                                }
                                if (a5dVar == null) {
                                    btbVar = this.N.send_message;
                                    if (!(btbVar instanceof itb)) {
                                    }
                                    k3c k3cVar2 = btbVar.geo;
                                    double d3 = k3cVar2.lat;
                                    b = 3;
                                    arrayList3 = arrayList;
                                    double d22 = k3cVar2._long;
                                    if (mk7.w1(this.d).k3 != 2) {
                                    }
                                    if (a5dVar != null) {
                                    }
                                }
                                b = 3;
                                arrayList3 = arrayList;
                                wyfVar = null;
                                str2 = null;
                                if (a5dVar != null) {
                                }
                            } else {
                                b = 3;
                                arrayList3 = arrayList;
                                wyfVar = null;
                                str2 = null;
                            }
                            if (this.P != null) {
                                for (int i8 = 0; i8 < this.P.attributes.size(); i8++) {
                                    u0c u0cVar = this.P.attributes.get(i8);
                                    if ((u0cVar instanceof z0c) || (u0cVar instanceof b1c)) {
                                        i3 = u0cVar.w;
                                        i4 = u0cVar.h;
                                        break;
                                    }
                                }
                            }
                            i3 = 0;
                            i4 = 0;
                            if (i3 != 0 || i4 == 0) {
                                photoSize = this.S;
                                if (photoSize == null) {
                                    if (y != null) {
                                        y.size = -1;
                                    }
                                    i3 = photoSize.w;
                                    i4 = photoSize.h;
                                } else {
                                    ntb ntbVar6 = this.N;
                                    if (ntbVar6 != null) {
                                        int[] l1 = dc7.l1(ntbVar6);
                                        int i9 = l1[0];
                                        i4 = l1[r7];
                                        i3 = i9;
                                    }
                                }
                            }
                            if (i3 != 0 || i4 == 0) {
                                i3 = nm.M(80.0f);
                                i4 = i3;
                            }
                            document2 = this.P;
                            imageReceiver = this.a;
                            if (document2 != null && this.S == null && wyfVar == null && str2 == null) {
                                imageReceiver3 = imageReceiver;
                            } else {
                                if (this.U) {
                                    str3 = "52_52_b";
                                    str4 = "52_52";
                                } else {
                                    int min = Math.min(i3, i4) / 3;
                                    if (this.T == 2) {
                                        Locale locale = Locale.US;
                                        String o2 = oq1.o((int) (min / nm.p), "_80_b");
                                        boolean z5 = apa.a;
                                        if (tuh.e(2048) || this.x) {
                                            str4 = o2;
                                            str3 = str4;
                                        } else {
                                            concat = o2.concat("_firstframe");
                                            o = o2.concat("_firstframe");
                                        }
                                    } else {
                                        Locale locale2 = Locale.US;
                                        o = oq1.o((int) (min / nm.p), "_80");
                                        concat = o.concat("_b");
                                    }
                                    str4 = o;
                                    str3 = concat;
                                }
                                imageReceiver.V0 = this.T != 6 ? r7 : false;
                                T = pg4.T(arrayList3);
                                if (T != null) {
                                    TLRPC.Document document3 = this.P;
                                    if (document3 != null) {
                                        i5 = au5.c(T, document3);
                                    } else {
                                        TLRPC.Photo photo = this.R;
                                        if (photo != null) {
                                            i5 = au5.i(T, photo);
                                        }
                                    }
                                    au5Var = i5;
                                    if (this.T == 2) {
                                        TLRPC.Document document4 = this.P;
                                        if (document4 != null) {
                                            TLRPC.VideoSize N0 = dc7.N0(document4);
                                            TLRPC.Document document5 = this.P;
                                            if (N0 != null) {
                                                au5 d4 = au5.d(N0, document5);
                                                StringBuilder sb = new StringBuilder("100_100");
                                                boolean z6 = apa.a;
                                                sb.append((tuh.e(2048) || this.x) ? "" : "_firstframe");
                                                imageReceiver2 = imageReceiver;
                                                imageReceiver2.W(d4, sb.toString(), au5.c(this.S, this.P), str4, au5Var, str3, null, -1L, str, this.e, 1);
                                            } else {
                                                imageReceiver2 = imageReceiver;
                                                au5 b2 = au5.b(document5);
                                                if (this.y) {
                                                    b2.p = (byte) 2;
                                                }
                                                StringBuilder sb2 = new StringBuilder("100_100");
                                                boolean z7 = apa.a;
                                                sb2.append((tuh.e(2048) || this.x) ? "" : "_firstframe");
                                                imageReceiver2.W(b2, sb2.toString(), au5.c(this.S, this.P), str4, au5Var, str3, null, this.P.size, str, this.e, 0);
                                            }
                                        } else {
                                            imageReceiver2 = imageReceiver;
                                            if (wyfVar != null) {
                                                imageReceiver2.W(au5.p(wyfVar), "100_100", au5.i(this.S, this.R), str4, au5Var, str3, null, -1L, str, this.e, 1);
                                            } else {
                                                imageReceiver2.W(au5.g(str2), "100_100", au5.i(this.S, this.R), str4, au5Var, str3, null, -1L, str, this.e, 1);
                                            }
                                        }
                                    } else {
                                        imageReceiver2 = imageReceiver;
                                        if (this.S != null) {
                                            tqb f6 = bt3.f(this.P, yle.U6, f2, null);
                                            if (dc7.p(this.P)) {
                                                TLRPC.Document document6 = this.P;
                                                if (f6 != null) {
                                                    imageReceiver2.W(au5.b(document6), "80_80", null, null, au5Var, str3, f6, this.S.size, str, this.e, 0);
                                                } else {
                                                    imageReceiver2.W(au5.b(document6), "80_80", au5.c(this.S, this.P), str3, au5Var, str3, null, this.S.size, str, this.e, 0);
                                                }
                                            } else {
                                                TLRPC.Document document7 = this.P;
                                                if (document7 != null) {
                                                    TLRPC.PhotoSize photoSize2 = this.S;
                                                    if (f6 != null) {
                                                        imageReceiver2.W(au5.c(photoSize2, document7), str4, null, null, au5Var, str3, f6, this.S.size, str, this.e, 0);
                                                    } else {
                                                        imageReceiver2.W(au5.c(photoSize2, document7), str4, au5.i(y, this.R), str3, au5Var, str3, null, this.S.size, str, this.e, 0);
                                                    }
                                                } else {
                                                    imageReceiver2.W(au5.i(this.S, this.R), str4, au5.i(y, this.R), str3, au5Var, str3, null, this.S.size, str, this.e, 0);
                                                }
                                            }
                                        } else if (wyfVar != null) {
                                            imageReceiver2.W(au5.p(wyfVar), str4, au5.i(y, this.R), str3, au5Var, str3, null, -1L, str, this.e, 1);
                                        } else {
                                            imageReceiver2.W(au5.g(str2), str4, au5.i(y, this.R), str3, au5Var, str3, null, -1L, str, this.e, 1);
                                        }
                                    }
                                    imageReceiver3 = imageReceiver2;
                                    boolean z8 = apa.a;
                                    if (!tuh.e(2048) || this.x) {
                                        imageReceiver3.x0 = r7;
                                        imageReceiver3.u0(false);
                                    } else {
                                        imageReceiver3.x0 = false;
                                        imageReceiver3.v0();
                                    }
                                    this.b = r7;
                                }
                                au5Var = null;
                                if (this.T == 2) {
                                }
                                imageReceiver3 = imageReceiver2;
                                boolean z82 = apa.a;
                                if (tuh.e(2048)) {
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
                                    i6 = staticLayout3.getLineBottom(staticLayout3.getLineCount() - r7);
                                }
                                StaticLayout staticLayout4 = this.M;
                                if (staticLayout4 != null && staticLayout4.getLineCount() != 0) {
                                    StaticLayout staticLayout5 = this.M;
                                    i6 += staticLayout5.getLineBottom(staticLayout5.getLineCount() - r7);
                                }
                                StaticLayout staticLayout6 = this.I;
                                if (staticLayout6 != null && staticLayout6.getLineCount() > 0) {
                                    StaticLayout staticLayout7 = this.I;
                                    i6 += staticLayout7.getLineBottom(staticLayout7.getLineCount() - r7);
                                }
                                setMeasuredDimension(View.MeasureSpec.getSize(i), zt6.e(16.0f, Math.max(nm.M(52.0f), i6), nm.M(68.0f)) + (this.n ? 1 : 0));
                                int M4 = nm.M(52.0f);
                                if (fj6.a0) {
                                    f5 = 8.0f;
                                    M = zt6.A(8.0f, View.MeasureSpec.getSize(i), M4);
                                } else {
                                    f5 = 8.0f;
                                    M = nm.M(8.0f);
                                }
                                r96Var2.setBounds(M, nm.M(f5), M + M4, nm.M(60.0f));
                                float f7 = M4;
                                imageReceiver3.g0(M, nm.M(f5), f7, f7);
                                byte b3 = this.T;
                                if (b3 == b || b3 == 5) {
                                    radialProgress2.setCircleRadius(nm.M(24.0f));
                                    radialProgress2.o(nm.M(f4) + M, nm.M(f3), nm.M(48.0f) + M, nm.M(56.0f));
                                }
                            } else {
                                int size3 = View.MeasureSpec.getSize(i2);
                                if (size3 == 0) {
                                    size3 = nm.M(f);
                                }
                                setMeasuredDimension(size2, size3);
                                int E = nu8.E(24.0f, size2, 2);
                                int E2 = nu8.E(24.0f, size3, 2);
                                radialProgress2.o(E, E2, nm.M(24.0f) + E, nm.M(24.0f) + E2);
                                radialProgress2.setCircleRadius(nm.M(f3));
                                imageReceiver3.g0(0.0f, 0.0f, size2, size3);
                            }
                            ki2Var = this.f0;
                            if (ki2Var == null) {
                                measureChildWithMargins(ki2Var, i, 0, i2, 0);
                                return;
                            }
                            return;
                        }
                        byte b4 = this.T;
                        if (b4 != 5 && b4 != 3) {
                            this.S = pg4.y(this.P.thumbs, 90, false, null, r7);
                        }
                    }
                    y = null;
                    str = null;
                    ntbVar = this.N;
                    if (ntbVar == null) {
                    }
                    if (this.P != null) {
                    }
                    i3 = 0;
                    i4 = 0;
                    if (i3 != 0) {
                    }
                    photoSize = this.S;
                    if (photoSize == null) {
                    }
                    if (i3 != 0) {
                    }
                    i3 = nm.M(80.0f);
                    i4 = i3;
                    document2 = this.P;
                    imageReceiver = this.a;
                    if (document2 != null) {
                    }
                    if (this.U) {
                    }
                    imageReceiver.V0 = this.T != 6 ? r7 : false;
                    T = pg4.T(arrayList3);
                    if (T != null) {
                    }
                    au5Var = null;
                    if (this.T == 2) {
                    }
                    imageReceiver3 = imageReceiver2;
                    boolean z822 = apa.a;
                    if (tuh.e(2048)) {
                    }
                    imageReceiver3.x0 = r7;
                    imageReceiver3.u0(false);
                    this.b = r7;
                    z2 = this.U;
                    RadialProgress2 radialProgress22 = this.d0;
                    if (z2) {
                    }
                    ki2Var = this.f0;
                    if (ki2Var == null) {
                    }
                } else {
                    ntb ntbVar7 = this.N;
                    if (ntbVar7 != null && ntbVar7.photo != null) {
                        this.S = pg4.y(arrayList, nm.b1(false), r7, null, r7);
                        y = pg4.y(arrayList, 80, false, null, r7);
                        if (y != this.S) {
                            str = null;
                            ntbVar = this.N;
                            if (ntbVar == null) {
                            }
                            if (this.P != null) {
                            }
                            i3 = 0;
                            i4 = 0;
                            if (i3 != 0) {
                            }
                            photoSize = this.S;
                            if (photoSize == null) {
                            }
                            if (i3 != 0) {
                            }
                            i3 = nm.M(80.0f);
                            i4 = i3;
                            document2 = this.P;
                            imageReceiver = this.a;
                            if (document2 != null) {
                            }
                            if (this.U) {
                            }
                            imageReceiver.V0 = this.T != 6 ? r7 : false;
                            T = pg4.T(arrayList3);
                            if (T != null) {
                            }
                            au5Var = null;
                            if (this.T == 2) {
                            }
                            imageReceiver3 = imageReceiver2;
                            boolean z8222 = apa.a;
                            if (tuh.e(2048)) {
                            }
                            imageReceiver3.x0 = r7;
                            imageReceiver3.u0(false);
                            this.b = r7;
                            z2 = this.U;
                            RadialProgress2 radialProgress222 = this.d0;
                            if (z2) {
                            }
                            ki2Var = this.f0;
                            if (ki2Var == null) {
                            }
                        }
                    }
                    y = null;
                    str = null;
                    ntbVar = this.N;
                    if (ntbVar == null) {
                    }
                    if (this.P != null) {
                    }
                    i3 = 0;
                    i4 = 0;
                    if (i3 != 0) {
                    }
                    photoSize = this.S;
                    if (photoSize == null) {
                    }
                    if (i3 != 0) {
                    }
                    i3 = nm.M(80.0f);
                    i4 = i3;
                    document2 = this.P;
                    imageReceiver = this.a;
                    if (document2 != null) {
                    }
                    if (this.U) {
                    }
                    imageReceiver.V0 = this.T != 6 ? r7 : false;
                    T = pg4.T(arrayList3);
                    if (T != null) {
                    }
                    au5Var = null;
                    if (this.T == 2) {
                    }
                    imageReceiver3 = imageReceiver2;
                    boolean z82222 = apa.a;
                    if (tuh.e(2048)) {
                    }
                    imageReceiver3.x0 = r7;
                    imageReceiver3.u0(false);
                    this.b = r7;
                    z2 = this.U;
                    RadialProgress2 radialProgress2222 = this.d0;
                    if (z2) {
                    }
                    ki2Var = this.f0;
                    if (ki2Var == null) {
                    }
                }
            } else {
                arrayList2 = new ArrayList(this.N.photo.sizes);
            }
        }
        arrayList = arrayList2;
        z = this.U;
        r96Var = this.c;
        if (z) {
        }
        f = 100.0f;
        f2 = 1.0f;
        r96Var2 = r96Var;
        r7 = 1;
        f3 = 12.0f;
        f4 = 4.0f;
        document = this.P;
        if (document != null) {
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        z4d z4dVar;
        if (this.U || this.g0 == null || this.N == null) {
            return super.onTouchEvent(motionEvent);
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        Typeface typeface = nm.a;
        byte b = this.T;
        r96 r96Var = this.c;
        boolean z = true;
        if (b == 3 || b == 5) {
            boolean contains = r96Var.getBounds().contains(x, y);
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
            ntb ntbVar = this.N;
            if (ntbVar != null && (z4dVar = ntbVar.content) != null && !TextUtils.isEmpty(z4dVar.url)) {
                if (motionEvent.getAction() == 0) {
                    if (r96Var.getBounds().contains(x, y)) {
                        this.r = true;
                    }
                } else if (this.r) {
                    if (motionEvent.getAction() == 1) {
                        this.r = false;
                        playSoundEffect(0);
                        ((l97) ((t87) this.g0).a.Z.c).k(getResult());
                    } else if (motionEvent.getAction() == 3) {
                        this.r = false;
                    } else if (motionEvent.getAction() == 2 && !r96Var.getBounds().contains(x, y)) {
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

    public void setDelegate(ry2 ry2Var) {
        this.g0 = ry2Var;
    }

    public void setIsKeyboard(boolean z) {
        this.x = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        m61 m61Var = this.h0;
        if (m61Var != null) {
            m61Var.c(z || this.e0);
        }
    }

    public void setScaled(boolean z) {
        this.e0 = z;
        m61 m61Var = this.h0;
        if (m61Var != null) {
            m61Var.c(isPressed() || this.e0);
        }
    }

    @Override // zt3
    public final void n(long j, long j2) {
    }

    public sy2(Context context) {
        this(null, context, false);
    }
}
