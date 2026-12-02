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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class uf9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final kl E;
    public final kl F;
    public final kl G;
    public final kl H;
    public final kl I;
    public final lm J;
    public final lm K;
    public final lm L;
    public final lm M;
    public final lm N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public atb T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public tf9[] a0;
    public float b0;
    public boolean c0;
    public ae6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public tl t;
    public tl u;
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

    public uf9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new wc(this, (byte) 14));
        }
        q53 q53Var = q53.h;
        this.E = new kl(view, 400L, q53Var, 0);
        this.F = new kl(view, 400L, q53Var, 0);
        this.G = new kl(view, 400L, q53Var, 0);
        this.H = new kl(view, 400L, q53Var, 0);
        this.I = new kl(view, 400L, q53Var, 0);
        this.J = new lm(view, 0L, 400L, q53Var);
        this.K = new lm(view, 0L, 400L, q53Var);
        this.L = new lm(view, 0L, 440L, q53Var);
        this.M = new lm(view, 0L, 320L, q53Var);
        this.N = new lm(view, 0L, 320L, q53Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(z77 z77Var, TLRPC.User user, TLRPC.Chat chat, atb atbVar, int i) {
        kl klVar;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        z77 z77Var2;
        TLRPC.Message message2;
        int F;
        TLRPC.MessageFwdHeader messageFwdHeader2;
        TLRPC.Peer peer;
        int f;
        TLRPC.PeerColor peerColor;
        TLRPC.Message message3;
        TLRPC.PeerColor peerColor2;
        TLRPC.MessageFwdHeader messageFwdHeader3;
        int v0;
        boolean z;
        View view;
        TLRPC.Message message4;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.User user2 = user;
        this.R = false;
        boolean b = atbVar != null ? atbVar.b() : etb.I.o();
        if (z77Var != null && !z77Var.O3() && i != 2 && (tL_peerColorCollectible = z77Var.g1) != null) {
            return l(z77Var, tL_peerColorCollectible, atbVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        this.s = z77Var != null && z77Var.q4();
        kl klVar2 = this.I;
        if (z77Var == null) {
            this.R = true;
            this.S = i;
            this.T = atbVar;
            this.U = cub.b;
            this.j = false;
            this.i = false;
            int v02 = etb.v0(etb.Ld, atbVar);
            this.B = v02;
            this.A = v02;
            this.z = v02;
            this.x = etb.p1(b ? 0.12f : 0.1f, v02);
            this.C = h();
            int v03 = etb.v0(etb.Nd, atbVar);
            this.y = v03;
            return klVar2.a(v03, false);
        }
        int i3 = z77Var.K1;
        if (i != 4 || (message4 = z77Var.k) == null || z77.n1(message4) == null || !(z77.n1(z77Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            klVar = klVar2;
            if (i != 0 && (z77Var.e1 >= 0 || (z77Var.k != null && (((z77Var.p3() || bh3.B(z77.B0(z77Var.k))) && user2 != null) || ((z77Var.n3() && chat != null) || (((message3 = z77Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (z77Var.q4() && (peerColor2 = z77Var.Z0) != null && peerColor2.color != -1))))))) {
                int i4 = z77Var.e1;
                if (i4 < 0) {
                    if (!z77Var.q4() || (peerColor = z77Var.Z0) == null || (f = peerColor.color) == -1) {
                        TLRPC.Message message5 = z77Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = bh3.n(peer);
                            if (n < 0) {
                                TLRPC.Chat M0 = fg7.s1(i3).M0(Long.valueOf(-n));
                                if (!z77Var.O3() && i != 2 && M0 != null) {
                                    TLRPC.PeerColor peerColor3 = M0.color;
                                    if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(z77Var, (TLRPC.TL_peerColorCollectible) peerColor3, atbVar);
                                    }
                                }
                                f = M0 != null ? ae2.F(M0) : 5;
                                if (i == 3) {
                                    this.v = ae2.G(M0);
                                }
                            } else {
                                TLRPC.User X1 = fg7.s1(i3).X1(Long.valueOf(n));
                                if (!z77Var.O3() && i != 2 && X1 != null) {
                                    TLRPC.PeerColor peerColor4 = X1.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(z77Var, (TLRPC.TL_peerColorCollectible) peerColor4, atbVar);
                                    }
                                }
                                f = X1 != null ? rgc.f(X1) : 5;
                                if (i == 3) {
                                    this.v = rgc.g(X1);
                                }
                            }
                        } else if (bh3.B(z77.B0(message5)) && user2 != null) {
                            TLRPC.User f2 = z77Var.O3() ? dgc.h(i3).f() : user2;
                            if (f2 != null) {
                                user2 = f2;
                            }
                            if (!z77Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor5 = user2.color;
                                if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(z77Var, (TLRPC.TL_peerColorCollectible) peerColor5, atbVar);
                                }
                            }
                            i4 = rgc.f(user2);
                            if (i == 3) {
                                this.v = rgc.g(user2);
                            }
                        } else if (z77Var.p3() && user2 != null) {
                            if (!z77Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user2.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(z77Var, (TLRPC.TL_peerColorCollectible) peerColor6, atbVar);
                                }
                            }
                            i4 = rgc.f(user2);
                            if (i == 3) {
                                this.v = rgc.g(user2);
                            }
                        } else if (!z77Var.n3() || chat == null) {
                            i4 = 0;
                        } else {
                            if (!z77Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor7 = chat.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(z77Var, (TLRPC.TL_peerColorCollectible) peerColor7, atbVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long Z0 = z77Var.Z0();
                                if (Z0 >= 0) {
                                    TLRPC.User X12 = fg7.s1(i3).X1(Long.valueOf(Z0));
                                    F = rgc.f(X12);
                                    if (i == 3) {
                                        this.v = rgc.g(X12);
                                    }
                                } else {
                                    TLRPC.Chat M02 = fg7.s1(i3).M0(Long.valueOf(-Z0));
                                    F = ae2.F(M02);
                                    if (i == 3) {
                                        this.v = ae2.G(M02);
                                    }
                                }
                                i4 = F;
                            } else {
                                i4 = ae2.F(chat);
                                if (i == 3) {
                                    this.v = ae2.G(chat);
                                }
                            }
                        }
                    } else if (i == 3) {
                        this.v = peerColor.background_emoji_id;
                    }
                    i4 = f;
                }
                m(z77Var, i4, atbVar);
                this.x = etb.p1(0.1f, this.z);
                this.y = this.z;
            } else if (i != 0 || (z77Var.e1 < 0 && ((message = z77Var.k) == null || z77Var.C == null || (messageReplyHeader = message.reply_to) == null || (!((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) || (message2 = (z77Var2 = z77Var.C).k) == null || message2.from_id == null || !(z77Var2.p3() || bh3.B(z77.B0(z77Var.k)) || z77Var.C.n3()))))) {
                this.i = false;
                this.j = false;
                int v04 = etb.v0(etb.Ld, atbVar);
                this.B = v04;
                this.A = v04;
                this.z = v04;
                this.x = etb.p1(0.1f, v04);
                this.y = etb.v0(etb.Nd, atbVar);
            } else {
                int i5 = z77Var.e1;
                if (i5 < 0) {
                    boolean B = bh3.B(z77.B0(z77Var.C.k));
                    z77 z77Var3 = z77Var.C;
                    if (B) {
                        if (z77Var3.O3()) {
                            user2 = dgc.h(z77Var.C.K1).f();
                        }
                        if (user2 != null) {
                            i5 = rgc.f(user2);
                            this.v = rgc.g(user2);
                        }
                        i5 = 0;
                    } else if (z77Var3.p3()) {
                        TLRPC.User X13 = fg7.s1(i3).X1(Long.valueOf(z77Var.C.k.from_id.user_id));
                        if (!z77Var.O3() && i != 2 && X13 != null) {
                            TLRPC.PeerColor peerColor8 = X13.color;
                            if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(z77Var, (TLRPC.TL_peerColorCollectible) peerColor8, atbVar);
                            }
                        }
                        if (X13 != null) {
                            i5 = rgc.f(X13);
                            this.v = rgc.g(X13);
                        }
                        i5 = 0;
                    } else {
                        if (z77Var.C.n3()) {
                            TLRPC.Chat M03 = fg7.s1(i3).M0(Long.valueOf(z77Var.C.k.from_id.channel_id));
                            if (!z77Var.O3() && i != 2 && M03 != null) {
                                TLRPC.PeerColor peerColor9 = M03.color;
                                if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(z77Var, (TLRPC.TL_peerColorCollectible) peerColor9, atbVar);
                                }
                            }
                            if (M03 != null) {
                                i5 = ae2.F(M03);
                                this.v = ae2.G(M03);
                            }
                        }
                        i5 = 0;
                    }
                }
                m(z77Var.C, i5, atbVar);
                this.x = etb.p1(0.1f, this.z);
                this.y = this.z;
            }
        } else {
            long j = z77.n1(z77Var.k).user_id;
            TLRPC.User X14 = j != 0 ? fg7.s1(i3).X1(Long.valueOf(j)) : null;
            if (!z77Var.O3() && i != 2 && X14 != null) {
                TLRPC.PeerColor peerColor10 = X14.color;
                if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(z77Var, (TLRPC.TL_peerColorCollectible) peerColor10, atbVar);
                }
            }
            if (X14 != null) {
                i2 = rgc.f(X14);
                klVar = klVar2;
                this.v = rgc.g(X14);
            } else {
                klVar = klVar2;
                i2 = 0;
            }
            m(z77Var, i2, atbVar);
            this.x = etb.p1(0.1f, this.z);
            this.y = this.z;
        }
        if (z77Var.O5()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = etb.v0(etb.Od, atbVar);
        } else if (z77Var.O3() || i == 2) {
            if (i != 2 || z77Var.O3()) {
                int i6 = etb.Rb;
                Integer y0 = etb.y0(i6, atbVar);
                if (y0 != null) {
                    v0 = y0.intValue();
                } else {
                    if (this.i || this.j) {
                        i6 = etb.Sb;
                    }
                    v0 = etb.v0(i6, atbVar);
                }
                this.B = v0;
                this.A = v0;
                this.z = v0;
            } else {
                v0 = etb.v0(etb.gl, atbVar);
                this.B = v0;
                this.A = v0;
                this.z = v0;
            }
            if (this.j) {
                this.V = true;
                this.z = etb.p1(0.2f, v0);
                this.A = etb.p1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = etb.p1(0.35f, v0);
            }
            this.x = etb.p1(b ? 0.12f : 0.1f, this.B);
            int i7 = etb.Tb;
            this.y = etb.v0(i7, atbVar);
            if (z77Var.P2() && z77Var.O3()) {
                this.x = yn2.k(etb.v0(etb.Oa, atbVar), yn2.k(etb.v0(etb.La, atbVar), etb.v0(etb.ua, atbVar)));
                this.y = etb.y0(i7, atbVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = z77Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new tl(gl.M(20.0f), 13, view, false);
            if (!(view instanceof yc2) ? view.isAttachedToWindow() : ((yc2) view).O0) {
                this.t.a();
            }
        }
        tl tlVar = this.t;
        if (tlVar != null) {
            z = true;
            if (tlVar.j(this.v, true)) {
                this.c0 = false;
            }
        } else {
            z = true;
        }
        tl tlVar2 = this.u;
        if (tlVar2 != null) {
            tlVar2.j(this.w, z);
        }
        this.C = h();
        return klVar.a(this.y, false);
    }

    public final void b() {
        uf9 uf9Var;
        if (!this.R || this.U == cub.b) {
            return;
        }
        try {
            uf9Var = this;
        } catch (Exception e) {
            e = e;
            uf9Var = this;
        }
        try {
            uf9Var.a(null, null, null, this.T, this.S);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            uf9Var.R = false;
            zd4.g(exc, true);
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(gl.M((int) Math.floor(wja.U0 / 3.0f)), gl.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = gl.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = gl.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(gl.M((int) Math.floor(wja.U0 / 3.0f)), gl.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        ml mlVar;
        float d;
        int i;
        tl tlVar;
        b();
        if (!z2) {
            int p1 = etb.p1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(p1);
            float[] fArr = this.e;
            if (w2f.a(fArr)) {
                float f2 = fArr[0];
                canvas.drawRoundRect(rectF, f2, f2, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        tl tlVar2 = this.t;
        if (tlVar2 != null) {
            if (!this.c0) {
                Drawable drawable = tlVar2.f[0];
                if ((drawable instanceof vl) && (mlVar = ((vl) drawable).k) != null && mlVar.C()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    d = this.L.d(z3);
                    if (d > 0.0f || this.r <= 0.0f) {
                    }
                    if (this.a0 == null) {
                        i = 0;
                        this.a0 = new tf9[]{new tf9(4.0f, -6.33f, 1.0f, 1.0f), new tf9(30.0f, 3.0f, 0.78f, 0.9f), new tf9(46.0f, -17.0f, 0.6f, 0.6f), new tf9(69.66f, -0.666f, 0.87f, 0.7f), new tf9(98.0f, -12.6f, 1.03f, 0.3f), new tf9(51.0f, 24.0f, 1.0f, 0.5f), new tf9(6.33f, 20.0f, 0.77f, 0.7f), new tf9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new tf9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                    } else {
                        i = 0;
                    }
                    canvas.save();
                    canvas.clipRect(rectF);
                    canvas.translate(0.0f, this.b0);
                    float max = Math.max(rectF.right - gl.M(15.0f), rectF.centerX());
                    if (z) {
                        max -= gl.M(12.0f);
                    }
                    float min = Math.min(rectF.centerY(), rectF.top + gl.M(21.0f));
                    tl tlVar3 = this.u;
                    if (tlVar3 != null) {
                        tlVar3.w = (int) (f * 255.0f);
                    }
                    this.t.k(Integer.valueOf(this.C));
                    int i2 = i;
                    while (true) {
                        tf9[] tf9VarArr = this.a0;
                        if (i2 >= tf9VarArr.length) {
                            canvas.restore();
                            return;
                        }
                        if (i2 != 0 || (tlVar = this.u) == null || this.w == 0) {
                            tlVar = this.t;
                        }
                        tf9 tf9Var = tf9VarArr[i2];
                        if (!tf9Var.e || z) {
                            tlVar.w = (int) ((tlVar == this.u ? 1.0f : 0.3f) * 255.0f * tf9Var.d * this.r);
                            float M = max - gl.M(tf9Var.a);
                            float M2 = gl.M(tf9Var.b) + min;
                            float M3 = gl.M(10.0f) * tf9Var.c * d;
                            tlVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                            tlVar.draw(canvas);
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
        int floor = (int) Math.floor(wja.U0 / (this.s ? 2.0f : 3.0f));
        float max = rectF.left + Math.max(gl.M(3.0f), gl.M(floor << 1));
        int a = this.F.a(this.z, false);
        int p1 = etb.p1(f, a);
        Paint paint = this.b;
        paint.setColor(p1);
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
            canvas.clipRect(f4, rectF2.top, gl.M(3.0f) + f4, rectF2.bottom);
            float f5 = floor;
            canvas.drawRoundRect(rectF2, gl.M(f5), gl.M(f5), paint);
            paint.setAlpha(alpha);
            i();
            float pow = ((float) Math.pow((this.X / 240.0f) / 4.0f, 0.8500000238418579d)) * 4.0f;
            rectF2.set(rectF.left, (gl.S1(0.0f, 1.0f - q53.i.getInterpolation(bze.a(((Math.max(pow, 0.5f) + 1.5f) % 3.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top, rectF.left + gl.M(6.0f), (gl.S1(1.0f, 1.0f - q53.g.getInterpolation(bze.a((((pow + 1.5f) % 3.5f) - 1.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top);
            canvas.drawRoundRect(rectF2, gl.M(4.0f), gl.M(4.0f), paint);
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
            canvas.clipRect(f6, rectF2.top, gl.M(3.0f) + f6, rectF2.bottom);
            float f7 = floor;
            canvas.drawRoundRect(rectF2, gl.M(f7), gl.M(f7), paint);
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
            M = gl.M(18.99f);
            i = height2 % M;
            if (i != 0) {
            }
            i2 = 0;
        } else {
            f2 = 12.66f;
            height = rectF.height();
            int height3 = (int) rectF.height();
            M = gl.M(12.66f);
            i = height3 % M;
            if (i != 0) {
            }
            i2 = 0;
        }
        float e = ((((this.N.e(false, this.q * 425) + this.Y) + (this.V ? 100 : 0)) / 1000.0f) * gl.M(30.0f)) % (height - i2);
        int a2 = this.G.a(this.A, false);
        int a3 = this.H.a(this.B, false);
        int p12 = etb.p1(f, a);
        int k = yn2.k(etb.p1(d2 * f, a2), p12);
        int k2 = this.j ? yn2.k(etb.p1(f * d3, a3), p12) : 0;
        int round = Math.round(gl.O(6.33f));
        int max2 = Math.max(1, gl.M(3.0f));
        int M2 = this.j ? gl.M(18.99f) : gl.M(f2);
        Bitmap bitmap = this.k;
        Paint paint2 = this.c;
        if (bitmap != null && this.l == p12 && this.m == k && this.n == k2) {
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
        this.l = p12;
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
        Utilities.drawReplyLinePattern(this.k, p12, k, k2, round, this.j);
        Matrix matrix = this.d;
        matrix.setTranslate(0.0f, -e);
        paint2.getShader().setLocalMatrix(matrix);
        paint2.setAlpha(or7.d4);
        rectF2.set(0.0f, 0.0f, f3 - rectF.left, rectF.bottom - rectF.top);
        float f8 = rectF2.left;
        canvas.clipRect(f8, rectF2.top, gl.M(3.0f) + f8, rectF2.bottom);
        float f9 = floor;
        canvas.drawRoundRect(rectF2, gl.M(f9), gl.M(f9), paint2);
        canvas.restore();
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        ae6 ae6Var;
        float max = Math.max(gl.M((int) Math.floor(wja.U0 / 3.0f)), gl.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = gl.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = gl.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(gl.M((int) Math.floor(wja.U0 / 3.0f)), gl.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((ae6Var = this.h) == null || !ae6Var.d())) {
            ae6 ae6Var2 = this.h;
            if (ae6Var2 != null) {
                ae6Var2.b = -1L;
                return;
            }
            return;
        }
        ae6 ae6Var3 = this.h;
        if (ae6Var3 == null) {
            ae6Var3 = new ae6();
            this.h = ae6Var3;
            ae6Var3.D = true;
            ae6Var3.t = 3.5f;
            ae6Var3.u = 0.5f;
        }
        ae6Var3.g(etb.p1(0.1f, this.z), etb.p1(0.3f, this.z), etb.p1(0.3f, this.z), etb.p1(1.25f, this.z));
        this.h.e(rectF);
        this.h.i(fArr);
        this.h.x.setStrokeWidth(gl.M(1.0f));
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
        tl tlVar = this.t;
        if (tlVar != null) {
            tlVar.d.e(true, 1.0f);
        }
    }

    public final int l(z77 z77Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, atb atbVar) {
        boolean b = atbVar != null ? atbVar.b() : etb.I.o();
        int i = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
        ArrayList<Integer> arrayList = (!b || (tL_peerColorCollectible.flags & 2) == 0) ? tL_peerColorCollectible.colors : tL_peerColorCollectible.dark_colors;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        if (this.Q != tL_peerColorCollectible.collectible_id) {
            int e1 = z77Var != null ? z77Var.e1() : 0;
            if (e1 == this.O) {
                this.q++;
            }
            this.P = 0;
            this.Q = tL_peerColorCollectible.collectible_id;
            this.O = e1;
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
        this.x = etb.p1(0.1f, i2);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        View view = this.D;
        if (j != 0 && this.t == null && view != null) {
            this.t = new tl(gl.M(20.0f), 13, view, false);
            if (!(view instanceof yc2) ? view.isAttachedToWindow() : ((yc2) view).O0) {
                this.t.a();
            }
        }
        tl tlVar = this.t;
        if (tlVar != null && tlVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new tl(gl.M(20.0f), 13, view, false);
            if (!(view instanceof yc2) ? view.isAttachedToWindow() : ((yc2) view).O0) {
                this.u.a();
            }
        }
        tl tlVar2 = this.u;
        if (tlVar2 != null) {
            tlVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(z77 z77Var, int i, atb atbVar) {
        if (atbVar != null) {
            atbVar.b();
        } else {
            etb.h1();
        }
        if (this.P != i) {
            int e1 = z77Var != null ? z77Var.e1() : 0;
            if (e1 == this.O) {
                this.q++;
            }
            this.Q = 0L;
            this.P = i;
            this.O = e1;
        }
        if (i < 7) {
            int v0 = etb.v0(etb.r8[i], atbVar);
            this.B = v0;
            this.A = v0;
            this.z = v0;
            this.j = false;
            this.i = false;
            return;
        }
        wf7 wf7Var = fg7.s1(z77Var != null ? z77Var.K1 : dgc.t0).F3;
        vf7 d = wf7Var != null ? wf7Var.d(i) : null;
        if (d == null) {
            int v02 = etb.v0((z77Var == null || !z77Var.O3()) ? etb.Ld : etb.Rb, atbVar);
            this.B = v02;
            this.A = v02;
            this.z = v02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = d.e(0, atbVar);
        this.A = d.e(1, atbVar);
        int e = d.e(2, atbVar);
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

    public final int n(atb atbVar) {
        View view;
        this.R = false;
        int i = etb.q7;
        this.y = etb.v0(i, atbVar);
        this.z = etb.v0(i, atbVar);
        this.i = false;
        this.j = false;
        this.x = etb.p1(0.1f, etb.v0(i, atbVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new tl(gl.M(20.0f), 13, view, false);
            if (!(view instanceof yc2) ? view.isAttachedToWindow() : ((yc2) view).O0) {
                this.t.a();
            }
        }
        tl tlVar = this.t;
        if (tlVar != null && tlVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        ae6 ae6Var;
        boolean z2 = this.W;
        if (z) {
            if (!z2 && (ae6Var = this.h) != null) {
                ae6Var.c = -1L;
                ae6Var.b = -1L;
            }
        } else if (z2) {
            this.X = 0.0f;
            ae6 ae6Var2 = this.h;
            if (ae6Var2 != null) {
                ae6Var2.a();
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
        this.x = etb.p1(z ? 0.12f : 0.1f, i);
        this.C = i;
    }
}
