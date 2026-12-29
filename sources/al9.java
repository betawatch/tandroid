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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class al9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final rm E;
    public final rm F;
    public final rm G;
    public final rm H;
    public final rm I;
    public final sn J;
    public final sn K;
    public final sn L;
    public final sn M;
    public final sn N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public ule T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public zk9[] a0;
    public float b0;
    public boolean c0;
    public uh6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public an t;
    public an u;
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

    public al9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new ge(this, (byte) 14));
        }
        i63 i63Var = i63.h;
        this.E = new rm(view, 400L, i63Var, 0);
        this.F = new rm(view, 400L, i63Var, 0);
        this.G = new rm(view, 400L, i63Var, 0);
        this.H = new rm(view, 400L, i63Var, 0);
        this.I = new rm(view, 400L, i63Var, 0);
        this.J = new sn(view, 0L, 400L, i63Var);
        this.K = new sn(view, 0L, 400L, i63Var);
        this.L = new sn(view, 0L, 440L, i63Var);
        this.M = new sn(view, 0L, 320L, i63Var);
        this.N = new sn(view, 0L, 320L, i63Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(dc7 dc7Var, k2d k2dVar, bxb bxbVar, ule uleVar, int i) {
        rm rmVar;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        zhc zhcVar;
        dc7 dc7Var2;
        TLRPC.Message message2;
        int F;
        zhc zhcVar2;
        ukc ukcVar;
        int f;
        TLRPC.PeerColor peerColor;
        TLRPC.Message message3;
        TLRPC.PeerColor peerColor2;
        zhc zhcVar3;
        int u0;
        TLRPC.Message message4;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        k2d k2dVar2 = k2dVar;
        this.R = false;
        boolean a = uleVar != null ? uleVar.a() : yle.I.o();
        if (dc7Var != null && !dc7Var.c4() && i != 2 && (tL_peerColorCollectible = dc7Var.g1) != null) {
            return l(dc7Var, tL_peerColorCollectible, uleVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        this.s = dc7Var != null && dc7Var.E4();
        rm rmVar2 = this.I;
        if (dc7Var == null) {
            this.R = true;
            this.S = i;
            this.T = uleVar;
            this.U = ane.b;
            this.j = false;
            this.i = false;
            int u02 = yle.u0(yle.Fd, uleVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.x = yle.q1(a ? 0.12f : 0.1f, u02);
            this.C = h();
            int u03 = yle.u0(yle.Hd, uleVar);
            this.y = u03;
            return rmVar2.a(u03, false);
        }
        int i3 = dc7Var.K1;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        if (i != 4 || (message4 = dc7Var.k) == null || dc7.s1(message4) == null || !(dc7.s1(dc7Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            rmVar = rmVar2;
            if (i != 0 && (dc7Var.e1 >= 0 || (dc7Var.k != null && (((dc7Var.D3() || gj3.B(dc7.E0(dc7Var.k))) && k2dVar2 != null) || ((dc7Var.B3() && bxbVar != null) || (((message3 = dc7Var.k) != null && (zhcVar3 = message3.fwd_from) != null && zhcVar3.from_id != null) || (dc7Var.E4() && (peerColor2 = dc7Var.Z0) != null && peerColor2.color != -1))))))) {
                int i4 = dc7Var.e1;
                if (i4 < 0) {
                    if (!dc7Var.E4() || (peerColor = dc7Var.Z0) == null || (f = peerColor.color) == -1) {
                        TLRPC.Message message5 = dc7Var.k;
                        if (message5 != null && (zhcVar2 = message5.fwd_from) != null && (ukcVar = zhcVar2.from_id) != null) {
                            long n = gj3.n(ukcVar);
                            if (n < 0) {
                                bxb O0 = mk7.w1(i3).O0(Long.valueOf(-n));
                                if (!dc7Var.c4() && i != 2 && O0 != null) {
                                    TLRPC.PeerColor peerColor3 = O0.color;
                                    if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(dc7Var, (TLRPC.TL_peerColorCollectible) peerColor3, uleVar);
                                    }
                                }
                                f = O0 != null ? qe2.F(O0) : 5;
                                if (i == 3) {
                                    this.v = qe2.G(O0);
                                }
                            } else {
                                k2d b2 = mk7.w1(i3).b2(Long.valueOf(n));
                                if (!dc7Var.c4() && i != 2 && b2 != null) {
                                    TLRPC.PeerColor peerColor4 = b2.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(dc7Var, (TLRPC.TL_peerColorCollectible) peerColor4, uleVar);
                                    }
                                }
                                f = b2 != null ? faf.f(b2) : 5;
                                if (i == 3) {
                                    this.v = faf.g(b2);
                                }
                            }
                        } else if (gj3.B(dc7.E0(message5)) && k2dVar2 != null) {
                            k2d f2 = dc7Var.c4() ? t9f.h(i3).f() : k2dVar2;
                            if (f2 != null) {
                                k2dVar2 = f2;
                            }
                            if (!dc7Var.c4() && i != 2) {
                                TLRPC.PeerColor peerColor5 = k2dVar2.color;
                                if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(dc7Var, (TLRPC.TL_peerColorCollectible) peerColor5, uleVar);
                                }
                            }
                            i4 = faf.f(k2dVar2);
                            if (i == 3) {
                                this.v = faf.g(k2dVar2);
                            }
                        } else if (dc7Var.D3() && k2dVar2 != null) {
                            if (!dc7Var.c4() && i != 2) {
                                TLRPC.PeerColor peerColor6 = k2dVar2.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(dc7Var, (TLRPC.TL_peerColorCollectible) peerColor6, uleVar);
                                }
                            }
                            i4 = faf.f(k2dVar2);
                            if (i == 3) {
                                this.v = faf.g(k2dVar2);
                            }
                        } else if (!dc7Var.B3() || bxbVar == null) {
                            i4 = 0;
                        } else {
                            if (!dc7Var.c4() && i != 2) {
                                TLRPC.PeerColor peerColor7 = bxbVar.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(dc7Var, (TLRPC.TL_peerColorCollectible) peerColor7, uleVar);
                                }
                            }
                            if (bxbVar.signature_profiles) {
                                long d1 = dc7Var.d1();
                                if (d1 >= 0) {
                                    k2d b22 = mk7.w1(i3).b2(Long.valueOf(d1));
                                    F = faf.f(b22);
                                    if (i == 3) {
                                        this.v = faf.g(b22);
                                    }
                                } else {
                                    bxb O02 = mk7.w1(i3).O0(Long.valueOf(-d1));
                                    F = qe2.F(O02);
                                    if (i == 3) {
                                        this.v = qe2.G(O02);
                                    }
                                }
                                i4 = F;
                            } else {
                                i4 = qe2.F(bxbVar);
                                if (i == 3) {
                                    this.v = qe2.G(bxbVar);
                                }
                            }
                        }
                    } else if (i == 3) {
                        this.v = peerColor.background_emoji_id;
                    }
                    i4 = f;
                }
                m(dc7Var, i4, uleVar);
                this.x = yle.q1(0.1f, this.z);
                this.y = this.z;
            } else if (i != 0 || (dc7Var.e1 < 0 && ((message = dc7Var.k) == null || dc7Var.C == null || (messageReplyHeader = message.reply_to) == null || (!((zhcVar = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(zhcVar.from_name)) || (message2 = (dc7Var2 = dc7Var.C).k) == null || message2.from_id == null || !(dc7Var2.D3() || gj3.B(dc7.E0(dc7Var.k)) || dc7Var.C.B3()))))) {
                this.i = false;
                this.j = false;
                int u04 = yle.u0(yle.Fd, uleVar);
                this.B = u04;
                this.A = u04;
                this.z = u04;
                this.x = yle.q1(0.1f, u04);
                this.y = yle.u0(yle.Hd, uleVar);
            } else {
                int i5 = dc7Var.e1;
                if (i5 < 0) {
                    boolean B = gj3.B(dc7.E0(dc7Var.C.k));
                    dc7 dc7Var3 = dc7Var.C;
                    if (B) {
                        if (dc7Var3.c4()) {
                            k2dVar2 = t9f.h(dc7Var.C.K1).f();
                        }
                        if (k2dVar2 != null) {
                            i5 = faf.f(k2dVar2);
                            this.v = faf.g(k2dVar2);
                        }
                        i5 = 0;
                    } else if (dc7Var3.D3()) {
                        k2d b23 = mk7.w1(i3).b2(Long.valueOf(dc7Var.C.k.from_id.user_id));
                        if (!dc7Var.c4() && i != 2 && b23 != null) {
                            TLRPC.PeerColor peerColor8 = b23.color;
                            if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(dc7Var, (TLRPC.TL_peerColorCollectible) peerColor8, uleVar);
                            }
                        }
                        if (b23 != null) {
                            TLRPC.PeerColor peerColor9 = b23.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor9;
                            }
                        }
                        if (b23 != null) {
                            i5 = faf.f(b23);
                            this.v = faf.g(b23);
                        }
                        i5 = 0;
                    } else {
                        if (dc7Var.C.B3()) {
                            bxb O03 = mk7.w1(i3).O0(Long.valueOf(dc7Var.C.k.from_id.channel_id));
                            if (!dc7Var.c4() && i != 2 && O03 != null) {
                                TLRPC.PeerColor peerColor10 = O03.color;
                                if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(dc7Var, (TLRPC.TL_peerColorCollectible) peerColor10, uleVar);
                                }
                            }
                            if (O03 != null) {
                                TLRPC.PeerColor peerColor11 = O03.color;
                                if (peerColor11 instanceof TLRPC.TL_peerColorCollectible) {
                                    tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor11;
                                }
                            }
                            if (O03 != null) {
                                i5 = qe2.F(O03);
                                this.v = qe2.G(O03);
                            }
                        }
                        i5 = 0;
                    }
                }
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = tL_peerColorCollectible2;
                m(dc7Var.C, i5, uleVar);
                if (tL_peerColorCollectible3 != null) {
                    ArrayList<Integer> arrayList = (!a || (tL_peerColorCollectible3.flags & 2) == 0) ? tL_peerColorCollectible3.colors : tL_peerColorCollectible3.dark_colors;
                    this.i = arrayList != null && arrayList.size() >= 2;
                    this.j = arrayList != null && arrayList.size() >= 3;
                    this.v = tL_peerColorCollectible3.background_emoji_id;
                    this.w = tL_peerColorCollectible3.gift_emoji_id;
                }
                this.x = yle.q1(0.1f, this.z);
                this.y = this.z;
            }
        } else {
            long j = dc7.s1(dc7Var.k).user_id;
            k2d b24 = j != 0 ? mk7.w1(i3).b2(Long.valueOf(j)) : null;
            if (!dc7Var.c4() && i != 2 && b24 != null) {
                TLRPC.PeerColor peerColor12 = b24.color;
                if (peerColor12 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(dc7Var, (TLRPC.TL_peerColorCollectible) peerColor12, uleVar);
                }
            }
            if (b24 != null) {
                i2 = faf.f(b24);
                rmVar = rmVar2;
                this.v = faf.g(b24);
            } else {
                rmVar = rmVar2;
                i2 = 0;
            }
            m(dc7Var, i2, uleVar);
            this.x = yle.q1(0.1f, this.z);
            this.y = this.z;
        }
        if (dc7Var.f6()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = yle.u0(yle.Id, uleVar);
        } else if (dc7Var.c4() || i == 2) {
            if (i != 2 || dc7Var.c4()) {
                int i6 = yle.Lb;
                Integer x0 = yle.x0(i6, uleVar);
                if (x0 != null) {
                    u0 = x0.intValue();
                } else {
                    if (this.i || this.j) {
                        i6 = yle.Mb;
                    }
                    u0 = yle.u0(i6, uleVar);
                }
                this.B = u0;
                this.A = u0;
                this.z = u0;
            } else {
                u0 = yle.u0(yle.Yk, uleVar);
                this.B = u0;
                this.A = u0;
                this.z = u0;
            }
            if (this.j) {
                this.V = true;
                this.z = yle.q1(0.2f, u0);
                this.A = yle.q1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = yle.q1(0.35f, u0);
            }
            this.x = yle.q1(a ? 0.12f : 0.1f, this.B);
            int i7 = yle.Nb;
            this.y = yle.u0(i7, uleVar);
            if (apa.B0 && dc7Var.c4()) {
                this.x = so2.l(yle.u0(yle.Ia, uleVar), yle.y0(uleVar));
                this.y = yle.x0(i7, uleVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = dc7Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        long j3 = this.v;
        View view = this.D;
        if (j3 != 0 && this.t == null && view != null) {
            this.t = new an(nm.M(20.0f), 13, view, false);
            if (!(view instanceof pd2) ? view.isAttachedToWindow() : ((pd2) view).R0) {
                this.t.a();
            }
        }
        an anVar = this.t;
        if (anVar != null && anVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new an(nm.M(20.0f), 13, view, false);
            if (!(view instanceof pd2) ? view.isAttachedToWindow() : ((pd2) view).R0) {
                this.u.a();
            }
        }
        an anVar2 = this.u;
        if (anVar2 != null) {
            anVar2.j(this.w, true);
        }
        this.C = h();
        return rmVar.a(this.y, false);
    }

    public final void b() {
        al9 al9Var;
        if (!this.R || this.U == ane.b) {
            return;
        }
        try {
            al9Var = this;
        } catch (Exception e) {
            e = e;
            al9Var = this;
        }
        try {
            al9Var.a(null, null, null, this.T, this.S);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            al9Var.R = false;
            ug4.g(exc, true);
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(nm.M((int) Math.floor(apa.U0 / 3.0f)), nm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = nm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = nm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(nm.M((int) Math.floor(apa.U0 / 3.0f)), nm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        tm tmVar;
        float e;
        int i;
        an anVar;
        b();
        if (!z2) {
            int q1 = yle.q1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(q1);
            float[] fArr = this.e;
            if (pzh.a(fArr)) {
                float f2 = fArr[0];
                canvas.drawRoundRect(rectF, f2, f2, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        an anVar2 = this.t;
        if (anVar2 != null) {
            if (!this.c0) {
                Drawable drawable = anVar2.f[0];
                if ((drawable instanceof cn) && (tmVar = ((cn) drawable).k) != null && tmVar.B()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    e = this.L.e(z3);
                    if (e > 0.0f || this.r <= 0.0f) {
                    }
                    if (this.a0 == null) {
                        i = 0;
                        this.a0 = new zk9[]{new zk9(4.0f, -6.33f, 1.0f, 1.0f), new zk9(30.0f, 3.0f, 0.78f, 0.9f), new zk9(46.0f, -17.0f, 0.6f, 0.6f), new zk9(69.66f, -0.666f, 0.87f, 0.7f), new zk9(98.0f, -12.6f, 1.03f, 0.3f), new zk9(51.0f, 24.0f, 1.0f, 0.5f), new zk9(6.33f, 20.0f, 0.77f, 0.7f), new zk9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new zk9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                    } else {
                        i = 0;
                    }
                    canvas.save();
                    canvas.clipRect(rectF);
                    canvas.translate(0.0f, this.b0);
                    float max = Math.max(rectF.right - nm.M(15.0f), rectF.centerX());
                    if (z) {
                        max -= nm.M(12.0f);
                    }
                    float min = Math.min(rectF.centerY(), rectF.top + nm.M(21.0f));
                    an anVar3 = this.u;
                    if (anVar3 != null) {
                        anVar3.w = (int) (f * 255.0f);
                    }
                    this.t.k(Integer.valueOf(this.C));
                    int i2 = i;
                    while (true) {
                        zk9[] zk9VarArr = this.a0;
                        if (i2 >= zk9VarArr.length) {
                            canvas.restore();
                            return;
                        }
                        if (i2 != 0 || (anVar = this.u) == null || this.w == 0) {
                            anVar = this.t;
                        }
                        zk9 zk9Var = zk9VarArr[i2];
                        if (!zk9Var.e || z) {
                            anVar.w = (int) ((anVar == this.u ? 1.0f : 0.3f) * 255.0f * zk9Var.d * this.r);
                            float M = max - nm.M(zk9Var.a);
                            float M2 = nm.M(zk9Var.b) + min;
                            float M3 = nm.M(10.0f) * zk9Var.c * e;
                            anVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                            anVar.draw(canvas);
                        }
                        i2++;
                    }
                }
            }
            z3 = true;
            e = this.L.e(z3);
            if (e > 0.0f) {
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
        int floor = (int) Math.floor(apa.U0 / (this.s ? 2.0f : 3.0f));
        float max = rectF.left + Math.max(nm.M(3.0f), nm.M(floor << 1));
        int a = this.F.a(this.z, false);
        int q1 = yle.q1(f, a);
        Paint paint = this.b;
        paint.setColor(q1);
        float e = this.M.e(this.W);
        float e2 = this.J.e(this.i);
        float e3 = this.K.e(this.j);
        RectF rectF2 = this.a;
        if (e > 0.0f && !this.i) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * 0.3f));
            rectF2.set(rectF.left, rectF.top, max, rectF.bottom);
            canvas.save();
            float f4 = rectF2.left;
            canvas.clipRect(f4, rectF2.top, nm.M(3.0f) + f4, rectF2.bottom);
            float f5 = floor;
            canvas.drawRoundRect(rectF2, nm.M(f5), nm.M(f5), paint);
            paint.setAlpha(alpha);
            i();
            float pow = ((float) Math.pow((this.X / 240.0f) / 4.0f, 0.8500000238418579d)) * 4.0f;
            rectF2.set(rectF.left, (nm.V1(0.0f, 1.0f - i63.i.getInterpolation(mvh.a(((Math.max(pow, 0.5f) + 1.5f) % 3.5f) * 0.5f, 0.0f, 1.0f)), e) * rectF.height()) + rectF.top, rectF.left + nm.M(6.0f), (nm.V1(1.0f, 1.0f - i63.g.getInterpolation(mvh.a((((pow + 1.5f) % 3.5f) - 1.5f) * 0.5f, 0.0f, 1.0f)), e) * rectF.height()) + rectF.top);
            canvas.drawRoundRect(rectF2, nm.M(4.0f), nm.M(4.0f), paint);
            canvas.restore();
            View view = this.D;
            if (view != null) {
                view.invalidate();
                return;
            }
            return;
        }
        if (e2 <= 0.0f) {
            rectF2.set(rectF.left, rectF.top, max, rectF.bottom);
            canvas.save();
            float f6 = rectF2.left;
            canvas.clipRect(f6, rectF2.top, nm.M(3.0f) + f6, rectF2.bottom);
            float f7 = floor;
            canvas.drawRoundRect(rectF2, nm.M(f7), nm.M(f7), paint);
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
            M = nm.M(18.99f);
            i = height2 % M;
            if (i != 0) {
            }
            i2 = 0;
        } else {
            f2 = 12.66f;
            height = rectF.height();
            int height3 = (int) rectF.height();
            M = nm.M(12.66f);
            i = height3 % M;
            if (i != 0) {
            }
            i2 = 0;
        }
        float f8 = ((((this.N.f(false, this.q * 425) + this.Y) + (this.V ? 100 : 0)) / 1000.0f) * nm.M(30.0f)) % (height - i2);
        int a2 = this.G.a(this.A, false);
        int a3 = this.H.a(this.B, false);
        int q12 = yle.q1(f, a);
        int l = so2.l(yle.q1(e2 * f, a2), q12);
        int l2 = this.j ? so2.l(yle.q1(f * e3, a3), q12) : 0;
        int round = Math.round(nm.O(6.33f));
        int max2 = Math.max(1, nm.M(3.0f));
        int M2 = this.j ? nm.M(18.99f) : nm.M(f2);
        Bitmap bitmap = this.k;
        Paint paint2 = this.c;
        if (bitmap != null && this.l == q12 && this.m == l && this.n == l2) {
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
        this.l = q12;
        this.m = l;
        this.n = l2;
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
        Utilities.drawReplyLinePattern(this.k, q12, l, l2, round, this.j);
        Matrix matrix = this.d;
        matrix.setTranslate(0.0f, -f8);
        paint2.getShader().setLocalMatrix(matrix);
        paint2.setAlpha(ex7.d4);
        rectF2.set(0.0f, 0.0f, f3 - rectF.left, rectF.bottom - rectF.top);
        float f9 = rectF2.left;
        canvas.clipRect(f9, rectF2.top, nm.M(3.0f) + f9, rectF2.bottom);
        float f10 = floor;
        canvas.drawRoundRect(rectF2, nm.M(f10), nm.M(f10), paint2);
        canvas.restore();
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        uh6 uh6Var;
        float max = Math.max(nm.M((int) Math.floor(apa.U0 / 3.0f)), nm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = nm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = nm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(nm.M((int) Math.floor(apa.U0 / 3.0f)), nm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((uh6Var = this.h) == null || !uh6Var.d())) {
            uh6 uh6Var2 = this.h;
            if (uh6Var2 != null) {
                uh6Var2.b = -1L;
                return;
            }
            return;
        }
        uh6 uh6Var3 = this.h;
        if (uh6Var3 == null) {
            uh6Var3 = new uh6();
            this.h = uh6Var3;
            uh6Var3.D = true;
            uh6Var3.t = 3.5f;
            uh6Var3.u = 0.5f;
        }
        uh6Var3.g(yle.q1(0.1f, this.z), yle.q1(0.3f, this.z), yle.q1(0.3f, this.z), yle.q1(1.25f, this.z));
        this.h.e(rectF);
        this.h.i(fArr);
        this.h.x.setStrokeWidth(nm.M(1.0f));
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
        float e = this.M.e(this.W);
        this.X = (Math.min(30L, currentTimeMillis - this.Z) * e) + this.X;
        this.Y = (Math.min(30L, currentTimeMillis - this.Z) * e) + this.Y;
        this.Z = currentTimeMillis;
    }

    public final void j(float f) {
        this.b0 = f;
    }

    public final void k() {
        this.F.a(this.z, true);
        this.G.a(this.A, true);
        this.J.g(this.i, true);
        this.I.a(this.y, true);
        this.E.a(this.x, true);
        an anVar = this.t;
        if (anVar != null) {
            anVar.d.f(true, 1.0f);
        }
    }

    public final int l(dc7 dc7Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, ule uleVar) {
        boolean a = uleVar != null ? uleVar.a() : yle.I.o();
        int i = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
        ArrayList<Integer> arrayList = (!a || (tL_peerColorCollectible.flags & 2) == 0) ? tL_peerColorCollectible.colors : tL_peerColorCollectible.dark_colors;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        if (this.Q != tL_peerColorCollectible.collectible_id) {
            int j1 = dc7Var != null ? dc7Var.j1() : 0;
            if (j1 == this.O) {
                this.q++;
            }
            this.P = 0;
            this.Q = tL_peerColorCollectible.collectible_id;
            this.O = j1;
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
        this.x = yle.q1(0.1f, i2);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        View view = this.D;
        if (j != 0 && this.t == null && view != null) {
            this.t = new an(nm.M(20.0f), 13, view, false);
            if (!(view instanceof pd2) ? view.isAttachedToWindow() : ((pd2) view).R0) {
                this.t.a();
            }
        }
        an anVar = this.t;
        if (anVar != null && anVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new an(nm.M(20.0f), 13, view, false);
            if (!(view instanceof pd2) ? view.isAttachedToWindow() : ((pd2) view).R0) {
                this.u.a();
            }
        }
        an anVar2 = this.u;
        if (anVar2 != null) {
            anVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(dc7 dc7Var, int i, ule uleVar) {
        if (uleVar != null) {
            uleVar.a();
        } else {
            yle.i1();
        }
        if (this.P != i) {
            int j1 = dc7Var != null ? dc7Var.j1() : 0;
            if (j1 == this.O) {
                this.q++;
            }
            this.Q = 0L;
            this.P = i;
            this.O = j1;
        }
        if (i < 7) {
            int u0 = yle.u0(yle.l8[i], uleVar);
            this.B = u0;
            this.A = u0;
            this.z = u0;
            this.j = false;
            this.i = false;
            return;
        }
        l01 l01Var = mk7.w1(dc7Var != null ? dc7Var.K1 : t9f.w0).K3;
        ck7 g = l01Var != null ? l01Var.g(i) : null;
        if (g == null) {
            int u02 = yle.u0((dc7Var == null || !dc7Var.c4()) ? yle.Fd : yle.Lb, uleVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = g.e(0, uleVar);
        this.A = g.e(1, uleVar);
        int e = g.e(2, uleVar);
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

    public final int n(ule uleVar) {
        View view;
        this.R = false;
        int i = yle.k7;
        this.y = yle.u0(i, uleVar);
        this.z = yle.u0(i, uleVar);
        this.i = false;
        this.j = false;
        this.x = yle.q1(0.1f, yle.u0(i, uleVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new an(nm.M(20.0f), 13, view, false);
            if (!(view instanceof pd2) ? view.isAttachedToWindow() : ((pd2) view).R0) {
                this.t.a();
            }
        }
        an anVar = this.t;
        if (anVar != null && anVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        uh6 uh6Var;
        boolean z2 = this.W;
        if (z) {
            if (!z2 && (uh6Var = this.h) != null) {
                uh6Var.c = -1L;
                uh6Var.b = -1L;
            }
        } else if (z2) {
            this.X = 0.0f;
            uh6 uh6Var2 = this.h;
            if (uh6Var2 != null) {
                uh6Var2.a();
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
        this.x = yle.q1(z ? 0.12f : 0.1f, i);
        this.C = i;
    }
}
