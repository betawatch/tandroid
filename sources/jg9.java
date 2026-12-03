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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jg9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final sl E;
    public final sl F;
    public final sl G;
    public final sl H;
    public final sl I;
    public final tm J;
    public final tm K;
    public final tm L;
    public final tm M;
    public final tm N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public rtb T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public ig9[] a0;
    public float b0;
    public boolean c0;
    public ue6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public bm t;
    public bm u;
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

    public jg9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new ed(this, (byte) 14));
        }
        j63 j63Var = j63.h;
        this.E = new sl(view, 400L, j63Var, 0);
        this.F = new sl(view, 400L, j63Var, 0);
        this.G = new sl(view, 400L, j63Var, 0);
        this.H = new sl(view, 400L, j63Var, 0);
        this.I = new sl(view, 400L, j63Var, 0);
        this.J = new tm(view, 0L, 400L, j63Var);
        this.K = new tm(view, 0L, 400L, j63Var);
        this.L = new tm(view, 0L, 440L, j63Var);
        this.M = new tm(view, 0L, 320L, j63Var);
        this.N = new tm(view, 0L, 320L, j63Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(s87 s87Var, TLRPC.User user, TLRPC.Chat chat, rtb rtbVar, int i) {
        sl slVar;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        s87 s87Var2;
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
        boolean b = rtbVar != null ? rtbVar.b() : wtb.I.o();
        if (s87Var != null && !s87Var.O3() && i != 2 && (tL_peerColorCollectible = s87Var.g1) != null) {
            return l(s87Var, tL_peerColorCollectible, rtbVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        this.s = s87Var != null && s87Var.q4();
        sl slVar2 = this.I;
        if (s87Var == null) {
            this.R = true;
            this.S = i;
            this.T = rtbVar;
            this.U = uub.b;
            this.j = false;
            this.i = false;
            int v02 = wtb.v0(wtb.Ld, rtbVar);
            this.B = v02;
            this.A = v02;
            this.z = v02;
            this.x = wtb.p1(b ? 0.12f : 0.1f, v02);
            this.C = h();
            int v03 = wtb.v0(wtb.Nd, rtbVar);
            this.y = v03;
            return slVar2.a(v03, false);
        }
        int i3 = s87Var.K1;
        if (i != 4 || (message4 = s87Var.k) == null || s87.n1(message4) == null || !(s87.n1(s87Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            slVar = slVar2;
            if (i != 0 && (s87Var.e1 >= 0 || (s87Var.k != null && (((s87Var.p3() || uh3.B(s87.B0(s87Var.k))) && user2 != null) || ((s87Var.n3() && chat != null) || (((message3 = s87Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (s87Var.q4() && (peerColor2 = s87Var.Z0) != null && peerColor2.color != -1))))))) {
                int i4 = s87Var.e1;
                if (i4 < 0) {
                    if (!s87Var.q4() || (peerColor = s87Var.Z0) == null || (f = peerColor.color) == -1) {
                        TLRPC.Message message5 = s87Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = uh3.n(peer);
                            if (n < 0) {
                                TLRPC.Chat M0 = yg7.s1(i3).M0(Long.valueOf(-n));
                                if (!s87Var.O3() && i != 2 && M0 != null) {
                                    TLRPC.PeerColor peerColor3 = M0.color;
                                    if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(s87Var, (TLRPC.TL_peerColorCollectible) peerColor3, rtbVar);
                                    }
                                }
                                f = M0 != null ? ne2.F(M0) : 5;
                                if (i == 3) {
                                    this.v = ne2.G(M0);
                                }
                            } else {
                                TLRPC.User X1 = yg7.s1(i3).X1(Long.valueOf(n));
                                if (!s87Var.O3() && i != 2 && X1 != null) {
                                    TLRPC.PeerColor peerColor4 = X1.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(s87Var, (TLRPC.TL_peerColorCollectible) peerColor4, rtbVar);
                                    }
                                }
                                f = X1 != null ? lhc.f(X1) : 5;
                                if (i == 3) {
                                    this.v = lhc.g(X1);
                                }
                            }
                        } else if (uh3.B(s87.B0(message5)) && user2 != null) {
                            TLRPC.User f2 = s87Var.O3() ? xgc.h(i3).f() : user2;
                            if (f2 != null) {
                                user2 = f2;
                            }
                            if (!s87Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor5 = user2.color;
                                if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(s87Var, (TLRPC.TL_peerColorCollectible) peerColor5, rtbVar);
                                }
                            }
                            i4 = lhc.f(user2);
                            if (i == 3) {
                                this.v = lhc.g(user2);
                            }
                        } else if (s87Var.p3() && user2 != null) {
                            if (!s87Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user2.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(s87Var, (TLRPC.TL_peerColorCollectible) peerColor6, rtbVar);
                                }
                            }
                            i4 = lhc.f(user2);
                            if (i == 3) {
                                this.v = lhc.g(user2);
                            }
                        } else if (!s87Var.n3() || chat == null) {
                            i4 = 0;
                        } else {
                            if (!s87Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor7 = chat.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(s87Var, (TLRPC.TL_peerColorCollectible) peerColor7, rtbVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long Z0 = s87Var.Z0();
                                if (Z0 >= 0) {
                                    TLRPC.User X12 = yg7.s1(i3).X1(Long.valueOf(Z0));
                                    F = lhc.f(X12);
                                    if (i == 3) {
                                        this.v = lhc.g(X12);
                                    }
                                } else {
                                    TLRPC.Chat M02 = yg7.s1(i3).M0(Long.valueOf(-Z0));
                                    F = ne2.F(M02);
                                    if (i == 3) {
                                        this.v = ne2.G(M02);
                                    }
                                }
                                i4 = F;
                            } else {
                                i4 = ne2.F(chat);
                                if (i == 3) {
                                    this.v = ne2.G(chat);
                                }
                            }
                        }
                    } else if (i == 3) {
                        this.v = peerColor.background_emoji_id;
                    }
                    i4 = f;
                }
                m(s87Var, i4, rtbVar);
                this.x = wtb.p1(0.1f, this.z);
                this.y = this.z;
            } else if (i != 0 || (s87Var.e1 < 0 && ((message = s87Var.k) == null || s87Var.C == null || (messageReplyHeader = message.reply_to) == null || (!((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) || (message2 = (s87Var2 = s87Var.C).k) == null || message2.from_id == null || !(s87Var2.p3() || uh3.B(s87.B0(s87Var.k)) || s87Var.C.n3()))))) {
                this.i = false;
                this.j = false;
                int v04 = wtb.v0(wtb.Ld, rtbVar);
                this.B = v04;
                this.A = v04;
                this.z = v04;
                this.x = wtb.p1(0.1f, v04);
                this.y = wtb.v0(wtb.Nd, rtbVar);
            } else {
                int i5 = s87Var.e1;
                if (i5 < 0) {
                    boolean B = uh3.B(s87.B0(s87Var.C.k));
                    s87 s87Var3 = s87Var.C;
                    if (B) {
                        if (s87Var3.O3()) {
                            user2 = xgc.h(s87Var.C.K1).f();
                        }
                        if (user2 != null) {
                            i5 = lhc.f(user2);
                            this.v = lhc.g(user2);
                        }
                        i5 = 0;
                    } else if (s87Var3.p3()) {
                        TLRPC.User X13 = yg7.s1(i3).X1(Long.valueOf(s87Var.C.k.from_id.user_id));
                        if (!s87Var.O3() && i != 2 && X13 != null) {
                            TLRPC.PeerColor peerColor8 = X13.color;
                            if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(s87Var, (TLRPC.TL_peerColorCollectible) peerColor8, rtbVar);
                            }
                        }
                        if (X13 != null) {
                            i5 = lhc.f(X13);
                            this.v = lhc.g(X13);
                        }
                        i5 = 0;
                    } else {
                        if (s87Var.C.n3()) {
                            TLRPC.Chat M03 = yg7.s1(i3).M0(Long.valueOf(s87Var.C.k.from_id.channel_id));
                            if (!s87Var.O3() && i != 2 && M03 != null) {
                                TLRPC.PeerColor peerColor9 = M03.color;
                                if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(s87Var, (TLRPC.TL_peerColorCollectible) peerColor9, rtbVar);
                                }
                            }
                            if (M03 != null) {
                                i5 = ne2.F(M03);
                                this.v = ne2.G(M03);
                            }
                        }
                        i5 = 0;
                    }
                }
                m(s87Var.C, i5, rtbVar);
                this.x = wtb.p1(0.1f, this.z);
                this.y = this.z;
            }
        } else {
            long j = s87.n1(s87Var.k).user_id;
            TLRPC.User X14 = j != 0 ? yg7.s1(i3).X1(Long.valueOf(j)) : null;
            if (!s87Var.O3() && i != 2 && X14 != null) {
                TLRPC.PeerColor peerColor10 = X14.color;
                if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(s87Var, (TLRPC.TL_peerColorCollectible) peerColor10, rtbVar);
                }
            }
            if (X14 != null) {
                i2 = lhc.f(X14);
                slVar = slVar2;
                this.v = lhc.g(X14);
            } else {
                slVar = slVar2;
                i2 = 0;
            }
            m(s87Var, i2, rtbVar);
            this.x = wtb.p1(0.1f, this.z);
            this.y = this.z;
        }
        if (s87Var.P5()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = wtb.v0(wtb.Od, rtbVar);
        } else if (s87Var.O3() || i == 2) {
            if (i != 2 || s87Var.O3()) {
                int i6 = wtb.Rb;
                Integer y0 = wtb.y0(i6, rtbVar);
                if (y0 != null) {
                    v0 = y0.intValue();
                } else {
                    if (this.i || this.j) {
                        i6 = wtb.Sb;
                    }
                    v0 = wtb.v0(i6, rtbVar);
                }
                this.B = v0;
                this.A = v0;
                this.z = v0;
            } else {
                v0 = wtb.v0(wtb.gl, rtbVar);
                this.B = v0;
                this.A = v0;
                this.z = v0;
            }
            if (this.j) {
                this.V = true;
                this.z = wtb.p1(0.2f, v0);
                this.A = wtb.p1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = wtb.p1(0.35f, v0);
            }
            this.x = wtb.p1(b ? 0.12f : 0.1f, this.B);
            int i7 = wtb.Tb;
            this.y = wtb.v0(i7, rtbVar);
            if (s87Var.P2() && s87Var.O3()) {
                this.x = lo2.k(wtb.v0(wtb.Oa, rtbVar), lo2.k(wtb.v0(wtb.La, rtbVar), wtb.v0(wtb.ua, rtbVar)));
                this.y = wtb.y0(i7, rtbVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = s87Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new bm(ol.M(20.0f), 13, view, false);
            if (!(view instanceof ld2) ? view.isAttachedToWindow() : ((ld2) view).O0) {
                this.t.a();
            }
        }
        bm bmVar = this.t;
        if (bmVar != null) {
            z = true;
            if (bmVar.j(this.v, true)) {
                this.c0 = false;
            }
        } else {
            z = true;
        }
        bm bmVar2 = this.u;
        if (bmVar2 != null) {
            bmVar2.j(this.w, z);
        }
        this.C = h();
        return slVar.a(this.y, false);
    }

    public final void b() {
        jg9 jg9Var;
        if (!this.R || this.U == uub.b) {
            return;
        }
        try {
            jg9Var = this;
        } catch (Exception e) {
            e = e;
            jg9Var = this;
        }
        try {
            jg9Var.a(null, null, null, this.T, this.S);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            jg9Var.R = false;
            ue4.g(exc, true);
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(ol.M((int) Math.floor(lka.T0 / 3.0f)), ol.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = ol.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = ol.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(ol.M((int) Math.floor(lka.T0 / 3.0f)), ol.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        ul ulVar;
        float d;
        int i;
        bm bmVar;
        b();
        if (!z2) {
            int p1 = wtb.p1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(p1);
            float[] fArr = this.e;
            if (t3f.a(fArr)) {
                float f2 = fArr[0];
                canvas.drawRoundRect(rectF, f2, f2, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        bm bmVar2 = this.t;
        if (bmVar2 != null) {
            if (!this.c0) {
                Drawable drawable = bmVar2.f[0];
                if ((drawable instanceof dm) && (ulVar = ((dm) drawable).k) != null && ulVar.C()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    d = this.L.d(z3);
                    if (d > 0.0f || this.r <= 0.0f) {
                    }
                    if (this.a0 == null) {
                        i = 0;
                        this.a0 = new ig9[]{new ig9(4.0f, -6.33f, 1.0f, 1.0f), new ig9(30.0f, 3.0f, 0.78f, 0.9f), new ig9(46.0f, -17.0f, 0.6f, 0.6f), new ig9(69.66f, -0.666f, 0.87f, 0.7f), new ig9(98.0f, -12.6f, 1.03f, 0.3f), new ig9(51.0f, 24.0f, 1.0f, 0.5f), new ig9(6.33f, 20.0f, 0.77f, 0.7f), new ig9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new ig9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                    } else {
                        i = 0;
                    }
                    canvas.save();
                    canvas.clipRect(rectF);
                    canvas.translate(0.0f, this.b0);
                    float max = Math.max(rectF.right - ol.M(15.0f), rectF.centerX());
                    if (z) {
                        max -= ol.M(12.0f);
                    }
                    float min = Math.min(rectF.centerY(), rectF.top + ol.M(21.0f));
                    bm bmVar3 = this.u;
                    if (bmVar3 != null) {
                        bmVar3.w = (int) (f * 255.0f);
                    }
                    this.t.k(Integer.valueOf(this.C));
                    int i2 = i;
                    while (true) {
                        ig9[] ig9VarArr = this.a0;
                        if (i2 >= ig9VarArr.length) {
                            canvas.restore();
                            return;
                        }
                        if (i2 != 0 || (bmVar = this.u) == null || this.w == 0) {
                            bmVar = this.t;
                        }
                        ig9 ig9Var = ig9VarArr[i2];
                        if (!ig9Var.e || z) {
                            bmVar.w = (int) ((bmVar == this.u ? 1.0f : 0.3f) * 255.0f * ig9Var.d * this.r);
                            float M = max - ol.M(ig9Var.a);
                            float M2 = ol.M(ig9Var.b) + min;
                            float M3 = ol.M(10.0f) * ig9Var.c * d;
                            bmVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                            bmVar.draw(canvas);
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
        int floor = (int) Math.floor(lka.T0 / (this.s ? 2.0f : 3.0f));
        float max = rectF.left + Math.max(ol.M(3.0f), ol.M(floor << 1));
        int a = this.F.a(this.z, false);
        int p1 = wtb.p1(f, a);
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
            canvas.clipRect(f4, rectF2.top, ol.M(3.0f) + f4, rectF2.bottom);
            float f5 = floor;
            canvas.drawRoundRect(rectF2, ol.M(f5), ol.M(f5), paint);
            paint.setAlpha(alpha);
            i();
            float pow = ((float) Math.pow((this.X / 240.0f) / 4.0f, 0.8500000238418579d)) * 4.0f;
            rectF2.set(rectF.left, (ol.S1(0.0f, 1.0f - j63.i.getInterpolation(yze.a(((Math.max(pow, 0.5f) + 1.5f) % 3.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top, rectF.left + ol.M(6.0f), (ol.S1(1.0f, 1.0f - j63.g.getInterpolation(yze.a((((pow + 1.5f) % 3.5f) - 1.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top);
            canvas.drawRoundRect(rectF2, ol.M(4.0f), ol.M(4.0f), paint);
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
            canvas.clipRect(f6, rectF2.top, ol.M(3.0f) + f6, rectF2.bottom);
            float f7 = floor;
            canvas.drawRoundRect(rectF2, ol.M(f7), ol.M(f7), paint);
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
            M = ol.M(18.99f);
            i = height2 % M;
            if (i != 0) {
            }
            i2 = 0;
        } else {
            f2 = 12.66f;
            height = rectF.height();
            int height3 = (int) rectF.height();
            M = ol.M(12.66f);
            i = height3 % M;
            if (i != 0) {
            }
            i2 = 0;
        }
        float e = ((((this.N.e(false, this.q * 425) + this.Y) + (this.V ? 100 : 0)) / 1000.0f) * ol.M(30.0f)) % (height - i2);
        int a2 = this.G.a(this.A, false);
        int a3 = this.H.a(this.B, false);
        int p12 = wtb.p1(f, a);
        int k = lo2.k(wtb.p1(d2 * f, a2), p12);
        int k2 = this.j ? lo2.k(wtb.p1(f * d3, a3), p12) : 0;
        int round = Math.round(ol.O(6.33f));
        int max2 = Math.max(1, ol.M(3.0f));
        int M2 = this.j ? ol.M(18.99f) : ol.M(f2);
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
        paint2.setAlpha(ds7.d4);
        rectF2.set(0.0f, 0.0f, f3 - rectF.left, rectF.bottom - rectF.top);
        float f8 = rectF2.left;
        canvas.clipRect(f8, rectF2.top, ol.M(3.0f) + f8, rectF2.bottom);
        float f9 = floor;
        canvas.drawRoundRect(rectF2, ol.M(f9), ol.M(f9), paint2);
        canvas.restore();
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        ue6 ue6Var;
        float max = Math.max(ol.M((int) Math.floor(lka.T0 / 3.0f)), ol.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = ol.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = ol.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(ol.M((int) Math.floor(lka.T0 / 3.0f)), ol.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((ue6Var = this.h) == null || !ue6Var.d())) {
            ue6 ue6Var2 = this.h;
            if (ue6Var2 != null) {
                ue6Var2.b = -1L;
                return;
            }
            return;
        }
        ue6 ue6Var3 = this.h;
        if (ue6Var3 == null) {
            ue6Var3 = new ue6();
            this.h = ue6Var3;
            ue6Var3.D = true;
            ue6Var3.t = 3.5f;
            ue6Var3.u = 0.5f;
        }
        ue6Var3.g(wtb.p1(0.1f, this.z), wtb.p1(0.3f, this.z), wtb.p1(0.3f, this.z), wtb.p1(1.25f, this.z));
        this.h.e(rectF);
        this.h.i(fArr);
        this.h.x.setStrokeWidth(ol.M(1.0f));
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
        bm bmVar = this.t;
        if (bmVar != null) {
            bmVar.d.e(true, 1.0f);
        }
    }

    public final int l(s87 s87Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, rtb rtbVar) {
        boolean b = rtbVar != null ? rtbVar.b() : wtb.I.o();
        int i = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
        ArrayList<Integer> arrayList = (!b || (tL_peerColorCollectible.flags & 2) == 0) ? tL_peerColorCollectible.colors : tL_peerColorCollectible.dark_colors;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        if (this.Q != tL_peerColorCollectible.collectible_id) {
            int e1 = s87Var != null ? s87Var.e1() : 0;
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
        this.x = wtb.p1(0.1f, i2);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        View view = this.D;
        if (j != 0 && this.t == null && view != null) {
            this.t = new bm(ol.M(20.0f), 13, view, false);
            if (!(view instanceof ld2) ? view.isAttachedToWindow() : ((ld2) view).O0) {
                this.t.a();
            }
        }
        bm bmVar = this.t;
        if (bmVar != null && bmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new bm(ol.M(20.0f), 13, view, false);
            if (!(view instanceof ld2) ? view.isAttachedToWindow() : ((ld2) view).O0) {
                this.u.a();
            }
        }
        bm bmVar2 = this.u;
        if (bmVar2 != null) {
            bmVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(s87 s87Var, int i, rtb rtbVar) {
        if (rtbVar != null) {
            rtbVar.b();
        } else {
            wtb.h1();
        }
        if (this.P != i) {
            int e1 = s87Var != null ? s87Var.e1() : 0;
            if (e1 == this.O) {
                this.q++;
            }
            this.Q = 0L;
            this.P = i;
            this.O = e1;
        }
        if (i < 7) {
            int v0 = wtb.v0(wtb.r8[i], rtbVar);
            this.B = v0;
            this.A = v0;
            this.z = v0;
            this.j = false;
            this.i = false;
            return;
        }
        pg7 pg7Var = yg7.s1(s87Var != null ? s87Var.K1 : xgc.t0).F3;
        og7 d = pg7Var != null ? pg7Var.d(i) : null;
        if (d == null) {
            int v02 = wtb.v0((s87Var == null || !s87Var.O3()) ? wtb.Ld : wtb.Rb, rtbVar);
            this.B = v02;
            this.A = v02;
            this.z = v02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = d.e(0, rtbVar);
        this.A = d.e(1, rtbVar);
        int e = d.e(2, rtbVar);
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

    public final int n(rtb rtbVar) {
        View view;
        this.R = false;
        int i = wtb.q7;
        this.y = wtb.v0(i, rtbVar);
        this.z = wtb.v0(i, rtbVar);
        this.i = false;
        this.j = false;
        this.x = wtb.p1(0.1f, wtb.v0(i, rtbVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new bm(ol.M(20.0f), 13, view, false);
            if (!(view instanceof ld2) ? view.isAttachedToWindow() : ((ld2) view).O0) {
                this.t.a();
            }
        }
        bm bmVar = this.t;
        if (bmVar != null && bmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        ue6 ue6Var;
        boolean z2 = this.W;
        if (z) {
            if (!z2 && (ue6Var = this.h) != null) {
                ue6Var.c = -1L;
                ue6Var.b = -1L;
            }
        } else if (z2) {
            this.X = 0.0f;
            ue6 ue6Var2 = this.h;
            if (ue6Var2 != null) {
                ue6Var2.a();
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
        this.x = wtb.p1(z ? 0.12f : 0.1f, i);
        this.C = i;
    }
}
