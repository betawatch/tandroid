// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ai9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final yl E;
    public final yl F;
    public final yl G;
    public final yl H;
    public final yl I;
    public final zm J;
    public final zm K;
    public final zm L;
    public final zm M;
    public final zm N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public nvb T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public zh9[] a0;
    public float b0;
    public boolean c0;
    public lf6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public hm t;
    public hm u;
    public long v;
    public long w;
    public int x;
    public int y;
    public int z;
    public final RectF a = new RectF();
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(3);
    public final Matrix d = new Matrix();
    public final float[] e = new float[8];
    private final Path f = new Path();
    public final Paint g = new Paint();
    public int q = 0;
    public float r = 1.0f;

    public ai9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new jd(this, (byte) 14));
        }
        n63 n63Var = n63.h;
        this.E = new yl(view, 400L, n63Var, 0);
        this.F = new yl(view, 400L, n63Var, 0);
        this.G = new yl(view, 400L, n63Var, 0);
        this.H = new yl(view, 400L, n63Var, 0);
        this.I = new yl(view, 400L, n63Var, 0);
        this.J = new zm(view, 0L, 400L, n63Var);
        this.K = new zm(view, 0L, 400L, n63Var);
        this.L = new zm(view, 0L, 440L, n63Var);
        this.M = new zm(view, 0L, 320L, n63Var);
        this.N = new zm(view, 0L, 320L, n63Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(k97 k97Var, TLRPC.User user, TLRPC.Chat chat, nvb nvbVar, int i) {
        yl ylVar;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        k97 k97Var2;
        TLRPC.Message message2;
        int F;
        TLRPC.MessageFwdHeader messageFwdHeader2;
        TLRPC.Peer peer;
        int f;
        TLRPC.PeerColor peerColor;
        TLRPC.Message message3;
        TLRPC.PeerColor peerColor2;
        TLRPC.MessageFwdHeader messageFwdHeader3;
        int w0;
        boolean z;
        View view;
        TLRPC.Message message4;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.User user2 = user;
        this.R = false;
        boolean b = nvbVar != null ? nvbVar.b() : svb.I.o();
        if (k97Var != null && !k97Var.P3() && i != 2 && (tL_peerColorCollectible = k97Var.g1) != null) {
            return l(k97Var, tL_peerColorCollectible, nvbVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        this.s = k97Var != null && k97Var.r4();
        yl ylVar2 = this.I;
        if (k97Var == null) {
            this.R = true;
            this.S = i;
            this.T = nvbVar;
            this.U = qwb.b;
            this.j = false;
            this.i = false;
            int w02 = svb.w0(svb.Ld, nvbVar);
            this.B = w02;
            this.A = w02;
            this.z = w02;
            this.x = svb.r1(b ? 0.12f : 0.1f, w02);
            this.C = h();
            int w03 = svb.w0(svb.Nd, nvbVar);
            this.y = w03;
            return ylVar2.a(w03, false);
        }
        int i3 = k97Var.K1;
        if (i != 4 || (message4 = k97Var.k) == null || k97.o1(message4) == null || !(k97.o1(k97Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            ylVar = ylVar2;
            if (i != 0 && (k97Var.e1 >= 0 || (k97Var.k != null && (((k97Var.q3() || ai3.B(k97.B0(k97Var.k))) && user2 != null) || ((k97Var.o3() && chat != null) || (((message3 = k97Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (k97Var.r4() && (peerColor2 = k97Var.Z0) != null && peerColor2.color != -1))))))) {
                int i4 = k97Var.e1;
                if (i4 < 0) {
                    if (!k97Var.r4() || (peerColor = k97Var.Z0) == null || (f = peerColor.color) == -1) {
                        TLRPC.Message message5 = k97Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = ai3.n(peer);
                            if (n < 0) {
                                TLRPC.Chat M0 = qh7.s1(i3).M0(Long.valueOf(-n));
                                if (!k97Var.P3() && i != 2 && M0 != null) {
                                    TLRPC.PeerColor peerColor3 = M0.color;
                                    if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(k97Var, (TLRPC.TL_peerColorCollectible) peerColor3, nvbVar);
                                    }
                                }
                                f = M0 != null ? se2.F(M0) : 5;
                                if (i == 3) {
                                    this.v = se2.G(M0);
                                }
                            } else {
                                TLRPC.User X1 = qh7.s1(i3).X1(Long.valueOf(n));
                                if (!k97Var.P3() && i != 2 && X1 != null) {
                                    TLRPC.PeerColor peerColor4 = X1.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(k97Var, (TLRPC.TL_peerColorCollectible) peerColor4, nvbVar);
                                    }
                                }
                                f = X1 != null ? ijc.f(X1) : 5;
                                if (i == 3) {
                                    this.v = ijc.g(X1);
                                }
                            }
                        } else if (ai3.B(k97.B0(message5)) && user2 != null) {
                            TLRPC.User f2 = k97Var.P3() ? uic.h(i3).f() : user2;
                            if (f2 != null) {
                                user2 = f2;
                            }
                            if (!k97Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor5 = user2.color;
                                if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(k97Var, (TLRPC.TL_peerColorCollectible) peerColor5, nvbVar);
                                }
                            }
                            i4 = ijc.f(user2);
                            if (i == 3) {
                                this.v = ijc.g(user2);
                            }
                        } else if (k97Var.q3() && user2 != null) {
                            if (!k97Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user2.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(k97Var, (TLRPC.TL_peerColorCollectible) peerColor6, nvbVar);
                                }
                            }
                            i4 = ijc.f(user2);
                            if (i == 3) {
                                this.v = ijc.g(user2);
                            }
                        } else if (!k97Var.o3() || chat == null) {
                            i4 = 0;
                        } else {
                            if (!k97Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor7 = chat.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(k97Var, (TLRPC.TL_peerColorCollectible) peerColor7, nvbVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long a1 = k97Var.a1();
                                if (a1 >= 0) {
                                    TLRPC.User X12 = qh7.s1(i3).X1(Long.valueOf(a1));
                                    F = ijc.f(X12);
                                    if (i == 3) {
                                        this.v = ijc.g(X12);
                                    }
                                } else {
                                    TLRPC.Chat M02 = qh7.s1(i3).M0(Long.valueOf(-a1));
                                    F = se2.F(M02);
                                    if (i == 3) {
                                        this.v = se2.G(M02);
                                    }
                                }
                                i4 = F;
                            } else {
                                i4 = se2.F(chat);
                                if (i == 3) {
                                    this.v = se2.G(chat);
                                }
                            }
                        }
                    } else if (i == 3) {
                        this.v = peerColor.background_emoji_id;
                    }
                    i4 = f;
                }
                m(k97Var, i4, nvbVar);
                this.x = svb.r1(0.1f, this.z);
                this.y = this.z;
            } else if (i != 0 || (k97Var.e1 < 0 && ((message = k97Var.k) == null || k97Var.C == null || (messageReplyHeader = message.reply_to) == null || (!((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) || (message2 = (k97Var2 = k97Var.C).k) == null || message2.from_id == null || !(k97Var2.q3() || ai3.B(k97.B0(k97Var.k)) || k97Var.C.o3()))))) {
                this.i = false;
                this.j = false;
                int w04 = svb.w0(svb.Ld, nvbVar);
                this.B = w04;
                this.A = w04;
                this.z = w04;
                this.x = svb.r1(0.1f, w04);
                this.y = svb.w0(svb.Nd, nvbVar);
            } else {
                int i5 = k97Var.e1;
                if (i5 < 0) {
                    boolean B = ai3.B(k97.B0(k97Var.C.k));
                    k97 k97Var3 = k97Var.C;
                    if (B) {
                        if (k97Var3.P3()) {
                            user2 = uic.h(k97Var.C.K1).f();
                        }
                        if (user2 != null) {
                            i5 = ijc.f(user2);
                            this.v = ijc.g(user2);
                        }
                        i5 = 0;
                    } else if (k97Var3.q3()) {
                        TLRPC.User X13 = qh7.s1(i3).X1(Long.valueOf(k97Var.C.k.from_id.user_id));
                        if (!k97Var.P3() && i != 2 && X13 != null) {
                            TLRPC.PeerColor peerColor8 = X13.color;
                            if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(k97Var, (TLRPC.TL_peerColorCollectible) peerColor8, nvbVar);
                            }
                        }
                        if (X13 != null) {
                            i5 = ijc.f(X13);
                            this.v = ijc.g(X13);
                        }
                        i5 = 0;
                    } else {
                        if (k97Var.C.o3()) {
                            TLRPC.Chat M03 = qh7.s1(i3).M0(Long.valueOf(k97Var.C.k.from_id.channel_id));
                            if (!k97Var.P3() && i != 2 && M03 != null) {
                                TLRPC.PeerColor peerColor9 = M03.color;
                                if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(k97Var, (TLRPC.TL_peerColorCollectible) peerColor9, nvbVar);
                                }
                            }
                            if (M03 != null) {
                                i5 = se2.F(M03);
                                this.v = se2.G(M03);
                            }
                        }
                        i5 = 0;
                    }
                }
                m(k97Var.C, i5, nvbVar);
                this.x = svb.r1(0.1f, this.z);
                this.y = this.z;
            }
        } else {
            long j = k97.o1(k97Var.k).user_id;
            TLRPC.User X14 = j != 0 ? qh7.s1(i3).X1(Long.valueOf(j)) : null;
            if (!k97Var.P3() && i != 2 && X14 != null) {
                TLRPC.PeerColor peerColor10 = X14.color;
                if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(k97Var, (TLRPC.TL_peerColorCollectible) peerColor10, nvbVar);
                }
            }
            if (X14 != null) {
                i2 = ijc.f(X14);
                ylVar = ylVar2;
                this.v = ijc.g(X14);
            } else {
                ylVar = ylVar2;
                i2 = 0;
            }
            m(k97Var, i2, nvbVar);
            this.x = svb.r1(0.1f, this.z);
            this.y = this.z;
        }
        if (k97Var.Q5()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = svb.w0(svb.Od, nvbVar);
        } else if (k97Var.P3() || i == 2) {
            if (i != 2 || k97Var.P3()) {
                int i6 = svb.Rb;
                Integer z0 = svb.z0(i6, nvbVar);
                if (z0 != null) {
                    w0 = z0.intValue();
                } else {
                    if (this.i || this.j) {
                        i6 = svb.Sb;
                    }
                    w0 = svb.w0(i6, nvbVar);
                }
                this.B = w0;
                this.A = w0;
                this.z = w0;
            } else {
                w0 = svb.w0(svb.el, nvbVar);
                this.B = w0;
                this.A = w0;
                this.z = w0;
            }
            if (this.j) {
                this.V = true;
                this.z = svb.r1(0.2f, w0);
                this.A = svb.r1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = svb.r1(0.35f, w0);
            }
            this.x = svb.r1(b ? 0.12f : 0.1f, this.B);
            int i7 = svb.Tb;
            this.y = svb.w0(i7, nvbVar);
            if (k97Var.Q2() && k97Var.P3()) {
                this.x = qo2.k(svb.w0(svb.Oa, nvbVar), qo2.k(svb.w0(svb.La, nvbVar), svb.w0(svb.ua, nvbVar)));
                this.y = svb.z0(i7, nvbVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = k97Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new hm(ul.M(20.0f), 13, view, false);
            if (!(view instanceof qd2) ? view.isAttachedToWindow() : ((qd2) view).N0) {
                this.t.a();
            }
        }
        hm hmVar = this.t;
        if (hmVar != null) {
            z = true;
            if (hmVar.j(this.v, true)) {
                this.c0 = false;
            }
        } else {
            z = true;
        }
        hm hmVar2 = this.u;
        if (hmVar2 != null) {
            hmVar2.j(this.w, z);
        }
        this.C = h();
        return ylVar.a(this.y, false);
    }

    public final void b() {
        ai9 ai9Var;
        if (!this.R || this.U == qwb.b) {
            return;
        }
        try {
            ai9Var = this;
        } catch (Exception e) {
            e = e;
            ai9Var = this;
        }
        try {
            ai9Var.a(null, null, null, this.T, this.S);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            ai9Var.R = false;
            if4.g(exc, true);
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(ul.M((int) Math.floor(fma.T0 / 3.0f)), ul.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = ul.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = ul.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(ul.M((int) Math.floor(fma.T0 / 3.0f)), ul.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        am amVar;
        float d;
        int i;
        hm hmVar;
        b();
        if (!z2) {
            int r1 = svb.r1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(r1);
            float[] fArr = this.e;
            if (s5f.a(fArr)) {
                float f2 = fArr[0];
                canvas.drawRoundRect(rectF, f2, f2, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        hm hmVar2 = this.t;
        if (hmVar2 != null) {
            if (!this.c0) {
                Drawable drawable = hmVar2.f[0];
                if ((drawable instanceof jm) && (amVar = ((jm) drawable).k) != null && amVar.C()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    d = this.L.d(z3);
                    if (d > 0.0f || this.r <= 0.0f) {
                    }
                    if (this.a0 == null) {
                        i = 0;
                        this.a0 = new zh9[]{new zh9(4.0f, -6.33f, 1.0f, 1.0f), new zh9(30.0f, 3.0f, 0.78f, 0.9f), new zh9(46.0f, -17.0f, 0.6f, 0.6f), new zh9(69.66f, -0.666f, 0.87f, 0.7f), new zh9(98.0f, -12.6f, 1.03f, 0.3f), new zh9(51.0f, 24.0f, 1.0f, 0.5f), new zh9(6.33f, 20.0f, 0.77f, 0.7f), new zh9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new zh9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                    } else {
                        i = 0;
                    }
                    canvas.save();
                    canvas.clipRect(rectF);
                    canvas.translate(0.0f, this.b0);
                    float max = Math.max(rectF.right - ul.M(15.0f), rectF.centerX());
                    if (z) {
                        max -= ul.M(12.0f);
                    }
                    float min = Math.min(rectF.centerY(), rectF.top + ul.M(21.0f));
                    hm hmVar3 = this.u;
                    if (hmVar3 != null) {
                        hmVar3.w = (int) (f * 255.0f);
                    }
                    this.t.k(Integer.valueOf(this.C));
                    int i2 = i;
                    while (true) {
                        zh9[] zh9VarArr = this.a0;
                        if (i2 >= zh9VarArr.length) {
                            canvas.restore();
                            return;
                        }
                        if (i2 != 0 || (hmVar = this.u) == null || this.w == 0) {
                            hmVar = this.t;
                        }
                        zh9 zh9Var = zh9VarArr[i2];
                        if (!zh9Var.e || z) {
                            hmVar.w = (int) ((hmVar == this.u ? 1.0f : 0.3f) * 255.0f * zh9Var.d * this.r);
                            float M = max - ul.M(zh9Var.a);
                            float M2 = ul.M(zh9Var.b) + min;
                            float M3 = ul.M(10.0f) * zh9Var.c * d;
                            hmVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                            hmVar.draw(canvas);
                        }
                        i2++;
                    }
                }
            }
            z3 = true;
            d = this.L.d(z3);
            if (d > 0.0f) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0182, code lost:
    
        if ((((r10 ^ r18) >> 31) | 1) > 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x01a5, code lost:
    
        r19 = r19 + r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x01a2, code lost:
    
        r10 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0244, code lost:
    
        if (r26.k.getHeight() == r10) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01a0, code lost:
    
        if ((((r10 ^ r18) >> 31) | 1) > 0) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Canvas canvas, RectF rectF, float f) {
        float f2;
        float height;
        int M;
        int i;
        int i2;
        float f3;
        b();
        int floor = (int) Math.floor(fma.T0 / (this.s ? 2.0f : 3.0f));
        float max = rectF.left + Math.max(ul.M(3.0f), ul.M(floor << 1));
        int a = this.F.a(this.z, false);
        int r1 = svb.r1(f, a);
        Paint paint = this.b;
        paint.setColor(r1);
        float d = this.M.d(this.W);
        float d2 = this.J.d(this.i);
        float d3 = this.K.d(this.j);
        RectF rectF2 = this.a;
        if (d > 0.0f && !this.i) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * 0.3f));
            rectF2.set(rectF.left, rectF.top, max, rectF.bottom);
            canvas.save();
            float f4 = rectF2.left;
            canvas.clipRect(f4, rectF2.top, ul.M(3.0f) + f4, rectF2.bottom);
            float f5 = floor;
            canvas.drawRoundRect(rectF2, ul.M(f5), ul.M(f5), paint);
            paint.setAlpha(alpha);
            i();
            float pow = ((float) Math.pow((this.X / 240.0f) / 4.0f, 0.8500000238418579d)) * 4.0f;
            rectF2.set(rectF.left, (ul.T1(0.0f, 1.0f - n63.i.getInterpolation(t1f.a(((Math.max(pow, 0.5f) + 1.5f) % 3.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top, rectF.left + ul.M(6.0f), (ul.T1(1.0f, 1.0f - n63.g.getInterpolation(t1f.a((((pow + 1.5f) % 3.5f) - 1.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top);
            canvas.drawRoundRect(rectF2, ul.M(4.0f), ul.M(4.0f), paint);
            canvas.restore();
            View view = this.D;
            if (view != null) {
                view.invalidate();
                return;
            }
            return;
        }
        if (d2 <= 0.0f) {
            rectF2.set(rectF.left, rectF.top, max, rectF.bottom);
            canvas.save();
            float f6 = rectF2.left;
            canvas.clipRect(f6, rectF2.top, ul.M(3.0f) + f6, rectF2.bottom);
            float f7 = floor;
            canvas.drawRoundRect(rectF2, ul.M(f7), ul.M(f7), paint);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        i();
        if (this.j) {
            height = rectF.height();
            f2 = 12.66f;
            int height2 = (int) rectF.height();
            M = ul.M(18.99f);
            i = height2 % M;
            if (i != 0) {
            }
            i2 = 0;
        } else {
            f2 = 12.66f;
            height = rectF.height();
            int height3 = (int) rectF.height();
            M = ul.M(12.66f);
            i = height3 % M;
            if (i != 0) {
            }
            i2 = 0;
        }
        float e = ((((this.N.e(false, this.q * 425) + this.Y) + (this.V ? 100 : 0)) / 1000.0f) * ul.M(30.0f)) % (height - i2);
        int a2 = this.G.a(this.A, false);
        int a3 = this.H.a(this.B, false);
        int r12 = svb.r1(f, a);
        int k = qo2.k(svb.r1(d2 * f, a2), r12);
        int k2 = this.j ? qo2.k(svb.r1(f * d3, a3), r12) : 0;
        int round = Math.round(ul.O(6.33f));
        int max2 = Math.max(1, ul.M(3.0f));
        int M2 = this.j ? ul.M(18.99f) : ul.M(f2);
        Bitmap bitmap = this.k;
        Paint paint2 = this.c;
        if (bitmap != null && this.l == r12 && this.m == k && this.n == k2) {
            f3 = max;
            if (this.p == this.j) {
                if (this.o == round) {
                    if (bitmap.getWidth() == max2) {
                    }
                }
            }
        } else {
            f3 = max;
        }
        this.l = r12;
        this.m = k;
        this.n = k2;
        this.p = this.j;
        this.o = round;
        Bitmap bitmap2 = this.k;
        if (bitmap2 == null || bitmap2.getWidth() != max2 || this.k.getHeight() != M2) {
            Bitmap bitmap3 = this.k;
            if (bitmap3 != null) {
                bitmap3.recycle();
            }
            this.k = Bitmap.createBitmap(max2, M2, Bitmap.Config.ARGB_8888);
            paint2.setShader(new BitmapShader(this.k, Shader.TileMode.CLAMP, Shader.TileMode.REPEAT));
        }
        Utilities.drawReplyLinePattern(this.k, r12, k, k2, round, this.j);
        Matrix matrix = this.d;
        matrix.setTranslate(0.0f, -e);
        paint2.getShader().setLocalMatrix(matrix);
        paint2.setAlpha(yt7.d4);
        rectF2.set(0.0f, 0.0f, f3 - rectF.left, rectF.bottom - rectF.top);
        float f8 = rectF2.left;
        canvas.clipRect(f8, rectF2.top, ul.M(3.0f) + f8, rectF2.bottom);
        float f9 = floor;
        canvas.drawRoundRect(rectF2, ul.M(f9), ul.M(f9), paint2);
        canvas.restore();
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        lf6 lf6Var;
        float max = Math.max(ul.M((int) Math.floor(fma.T0 / 3.0f)), ul.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = ul.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = ul.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(ul.M((int) Math.floor(fma.T0 / 3.0f)), ul.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((lf6Var = this.h) == null || !lf6Var.d())) {
            lf6 lf6Var2 = this.h;
            if (lf6Var2 != null) {
                lf6Var2.b = -1L;
                return;
            }
            return;
        }
        lf6 lf6Var3 = this.h;
        if (lf6Var3 == null) {
            lf6Var3 = new lf6();
            this.h = lf6Var3;
            lf6Var3.D = true;
            lf6Var3.t = 3.5f;
            lf6Var3.u = 0.5f;
        }
        lf6Var3.g(svb.r1(0.1f, this.z), svb.r1(0.3f, this.z), svb.r1(0.3f, this.z), svb.r1(1.25f, this.z));
        this.h.e(rectF);
        this.h.i(fArr);
        this.h.x.setStrokeWidth(ul.M(1.0f));
        this.h.setAlpha((int) (f4 * 255.0f));
        this.h.draw(canvas);
        View view = this.D;
        if (view != null) {
            view.invalidate();
        }
    }

    public final int h() {
        return this.V ? this.A : this.z;
    }

    public final void i() {
        long currentTimeMillis = System.currentTimeMillis();
        float d = this.M.d(this.W);
        this.X = (Math.min(30L, currentTimeMillis - this.Z) * d) + this.X;
        this.Y = (Math.min(30L, currentTimeMillis - this.Z) * d) + this.Y;
        this.Z = currentTimeMillis;
    }

    public final void j(float f) {
        this.b0 = f;
    }

    public final void k() {
        this.F.a(this.z, true);
        this.G.a(this.A, true);
        this.J.f(this.i, true);
        this.I.a(this.y, true);
        this.E.a(this.x, true);
        hm hmVar = this.t;
        if (hmVar != null) {
            hmVar.d.e(true, 1.0f);
        }
    }

    public final int l(k97 k97Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, nvb nvbVar) {
        boolean b = nvbVar != null ? nvbVar.b() : svb.I.o();
        int i = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
        ArrayList<Integer> arrayList = (!b || (tL_peerColorCollectible.flags & 2) == 0) ? tL_peerColorCollectible.colors : tL_peerColorCollectible.dark_colors;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        if (this.Q != tL_peerColorCollectible.collectible_id) {
            int f1 = k97Var != null ? k97Var.f1() : 0;
            if (f1 == this.O) {
                this.q++;
            }
            this.P = 0;
            this.Q = tL_peerColorCollectible.collectible_id;
            this.O = f1;
        }
        this.V = false;
        this.z = tL_peerColorCollectible.colors.get(0).intValue() | (-16777216);
        boolean z = arrayList.size() >= 2;
        this.i = z;
        if (z) {
            this.A = tL_peerColorCollectible.colors.get(1).intValue() | (-16777216);
        }
        boolean z2 = arrayList.size() >= 3;
        this.j = z2;
        if (z2) {
            this.B = tL_peerColorCollectible.colors.get(2).intValue() | (-16777216);
        }
        int i2 = i | (-16777216);
        this.y = i2;
        this.x = svb.r1(0.1f, i2);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        View view = this.D;
        if (j != 0 && this.t == null && view != null) {
            this.t = new hm(ul.M(20.0f), 13, view, false);
            if (!(view instanceof qd2) ? view.isAttachedToWindow() : ((qd2) view).N0) {
                this.t.a();
            }
        }
        hm hmVar = this.t;
        if (hmVar != null && hmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new hm(ul.M(20.0f), 13, view, false);
            if (!(view instanceof qd2) ? view.isAttachedToWindow() : ((qd2) view).N0) {
                this.u.a();
            }
        }
        hm hmVar2 = this.u;
        if (hmVar2 != null) {
            hmVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(k97 k97Var, int i, nvb nvbVar) {
        if (nvbVar != null) {
            nvbVar.b();
        } else {
            svb.j1();
        }
        if (this.P != i) {
            int f1 = k97Var != null ? k97Var.f1() : 0;
            if (f1 == this.O) {
                this.q++;
            }
            this.Q = 0L;
            this.P = i;
            this.O = f1;
        }
        if (i < 7) {
            int w0 = svb.w0(svb.r8[i], nvbVar);
            this.B = w0;
            this.A = w0;
            this.z = w0;
            this.j = false;
            this.i = false;
            return;
        }
        hh7 hh7Var = qh7.s1(k97Var != null ? k97Var.K1 : uic.t0).H3;
        gh7 d = hh7Var != null ? hh7Var.d(i) : null;
        if (d == null) {
            int w02 = svb.w0((k97Var == null || !k97Var.P3()) ? svb.Ld : svb.Rb, nvbVar);
            this.B = w02;
            this.A = w02;
            this.z = w02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = d.e(0, nvbVar);
        this.A = d.e(1, nvbVar);
        int e = d.e(2, nvbVar);
        this.B = e;
        int i2 = this.A;
        int i3 = this.z;
        this.i = i2 != i3;
        boolean z = e != i3;
        this.j = z;
        if (z) {
            this.B = i2;
            this.A = e;
        }
    }

    public final int n(nvb nvbVar) {
        View view;
        this.R = false;
        int i = svb.q7;
        this.y = svb.w0(i, nvbVar);
        this.z = svb.w0(i, nvbVar);
        this.i = false;
        this.j = false;
        this.x = svb.r1(0.1f, svb.w0(i, nvbVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new hm(ul.M(20.0f), 13, view, false);
            if (!(view instanceof qd2) ? view.isAttachedToWindow() : ((qd2) view).N0) {
                this.t.a();
            }
        }
        hm hmVar = this.t;
        if (hmVar != null && hmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        lf6 lf6Var;
        boolean z2 = this.W;
        if (z) {
            if (!z2 && (lf6Var = this.h) != null) {
                lf6Var.c = -1L;
                lf6Var.b = -1L;
            }
        } else if (z2) {
            this.X = 0.0f;
            lf6 lf6Var2 = this.h;
            if (lf6Var2 != null) {
                lf6Var2.a();
            }
        }
        this.W = z;
    }

    public final void p(int i, boolean z) {
        this.R = false;
        this.V = false;
        this.j = false;
        this.i = false;
        this.B = i;
        this.A = i;
        this.z = i;
        this.x = svb.r1(z ? 0.12f : 0.1f, i);
        this.C = i;
    }
}
