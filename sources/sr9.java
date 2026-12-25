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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sr9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final gn E;
    public final gn F;
    public final gn G;
    public final gn H;
    public final gn I;
    public final io J;
    public final io K;
    public final io L;
    public final io M;
    public final io N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public z6c T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public rr9[] a0;
    public float b0;
    public boolean c0;
    public ao6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public pn t;
    public pn u;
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

    public sr9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new ke(this, (byte) 14));
        }
        k93 k93Var = k93.h;
        this.E = new gn(view, 400L, k93Var, 0);
        this.F = new gn(view, 400L, k93Var, 0);
        this.G = new gn(view, 400L, k93Var, 0);
        this.H = new gn(view, 400L, k93Var, 0);
        this.I = new gn(view, 400L, k93Var, 0);
        this.J = new io(view, 0L, 400L, k93Var);
        this.K = new io(view, 0L, 400L, k93Var);
        this.L = new io(view, 0L, 440L, k93Var);
        this.M = new io(view, 0L, 320L, k93Var);
        this.N = new io(view, 0L, 320L, k93Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(qh7 qh7Var, TLRPC.User user, TLRPC.Chat chat, z6c z6cVar, int i) {
        gn gnVar;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        qh7 qh7Var2;
        TLRPC.Message message2;
        int F;
        TLRPC.MessageFwdHeader messageFwdHeader2;
        TLRPC.Peer peer;
        int f;
        TLRPC.PeerColor peerColor;
        TLRPC.Message message3;
        TLRPC.PeerColor peerColor2;
        TLRPC.MessageFwdHeader messageFwdHeader3;
        int u0;
        TLRPC.Message message4;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.User user2 = user;
        this.R = false;
        boolean a = z6cVar != null ? z6cVar.a() : d7c.I.o();
        if (qh7Var != null && !qh7Var.a4() && i != 2 && (tL_peerColorCollectible = qh7Var.g1) != null) {
            return l(qh7Var, tL_peerColorCollectible, z6cVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        this.s = qh7Var != null && qh7Var.C4();
        gn gnVar2 = this.I;
        if (qh7Var == null) {
            this.R = true;
            this.S = i;
            this.T = z6cVar;
            this.U = f8c.b;
            this.j = false;
            this.i = false;
            int u02 = d7c.u0(d7c.Fd, z6cVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.x = d7c.q1(a ? 0.12f : 0.1f, u02);
            this.C = h();
            int u03 = d7c.u0(d7c.Hd, z6cVar);
            this.y = u03;
            return gnVar2.a(u03, false);
        }
        int i3 = qh7Var.K1;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        if (i != 4 || (message4 = qh7Var.k) == null || qh7.r1(message4) == null || !(qh7.r1(qh7Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            gnVar = gnVar2;
            if (i != 0 && (qh7Var.e1 >= 0 || (qh7Var.k != null && (((qh7Var.B3() || im3.B(qh7.E0(qh7Var.k))) && user2 != null) || ((qh7Var.z3() && chat != null) || (((message3 = qh7Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (qh7Var.C4() && (peerColor2 = qh7Var.Z0) != null && peerColor2.color != -1))))))) {
                int i4 = qh7Var.e1;
                if (i4 < 0) {
                    if (!qh7Var.C4() || (peerColor = qh7Var.Z0) == null || (f = peerColor.color) == -1) {
                        TLRPC.Message message5 = qh7Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = im3.n(peer);
                            if (n < 0) {
                                TLRPC.Chat O0 = cq7.w1(i3).O0(Long.valueOf(-n));
                                if (!qh7Var.a4() && i != 2 && O0 != null) {
                                    TLRPC.PeerColor peerColor3 = O0.color;
                                    if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(qh7Var, (TLRPC.TL_peerColorCollectible) peerColor3, z6cVar);
                                    }
                                }
                                f = O0 != null ? fh2.F(O0) : 5;
                                if (i == 3) {
                                    this.v = fh2.G(O0);
                                }
                            } else {
                                TLRPC.User b2 = cq7.w1(i3).b2(Long.valueOf(n));
                                if (!qh7Var.a4() && i != 2 && b2 != null) {
                                    TLRPC.PeerColor peerColor4 = b2.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(qh7Var, (TLRPC.TL_peerColorCollectible) peerColor4, z6cVar);
                                    }
                                }
                                f = b2 != null ? lvc.f(b2) : 5;
                                if (i == 3) {
                                    this.v = lvc.g(b2);
                                }
                            }
                        } else if (im3.B(qh7.E0(message5)) && user2 != null) {
                            TLRPC.User f2 = qh7Var.a4() ? yuc.h(i3).f() : user2;
                            if (f2 != null) {
                                user2 = f2;
                            }
                            if (!qh7Var.a4() && i != 2) {
                                TLRPC.PeerColor peerColor5 = user2.color;
                                if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(qh7Var, (TLRPC.TL_peerColorCollectible) peerColor5, z6cVar);
                                }
                            }
                            i4 = lvc.f(user2);
                            if (i == 3) {
                                this.v = lvc.g(user2);
                            }
                        } else if (qh7Var.B3() && user2 != null) {
                            if (!qh7Var.a4() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user2.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(qh7Var, (TLRPC.TL_peerColorCollectible) peerColor6, z6cVar);
                                }
                            }
                            i4 = lvc.f(user2);
                            if (i == 3) {
                                this.v = lvc.g(user2);
                            }
                        } else if (!qh7Var.z3() || chat == null) {
                            i4 = 0;
                        } else {
                            if (!qh7Var.a4() && i != 2) {
                                TLRPC.PeerColor peerColor7 = chat.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(qh7Var, (TLRPC.TL_peerColorCollectible) peerColor7, z6cVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long d1 = qh7Var.d1();
                                if (d1 >= 0) {
                                    TLRPC.User b22 = cq7.w1(i3).b2(Long.valueOf(d1));
                                    F = lvc.f(b22);
                                    if (i == 3) {
                                        this.v = lvc.g(b22);
                                    }
                                } else {
                                    TLRPC.Chat O02 = cq7.w1(i3).O0(Long.valueOf(-d1));
                                    F = fh2.F(O02);
                                    if (i == 3) {
                                        this.v = fh2.G(O02);
                                    }
                                }
                                i4 = F;
                            } else {
                                i4 = fh2.F(chat);
                                if (i == 3) {
                                    this.v = fh2.G(chat);
                                }
                            }
                        }
                    } else if (i == 3) {
                        this.v = peerColor.background_emoji_id;
                    }
                    i4 = f;
                }
                m(qh7Var, i4, z6cVar);
                this.x = d7c.q1(0.1f, this.z);
                this.y = this.z;
            } else if (i != 0 || (qh7Var.e1 < 0 && ((message = qh7Var.k) == null || qh7Var.C == null || (messageReplyHeader = message.reply_to) == null || (!((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) || (message2 = (qh7Var2 = qh7Var.C).k) == null || message2.from_id == null || !(qh7Var2.B3() || im3.B(qh7.E0(qh7Var.k)) || qh7Var.C.z3()))))) {
                this.i = false;
                this.j = false;
                int u04 = d7c.u0(d7c.Fd, z6cVar);
                this.B = u04;
                this.A = u04;
                this.z = u04;
                this.x = d7c.q1(0.1f, u04);
                this.y = d7c.u0(d7c.Hd, z6cVar);
            } else {
                int i5 = qh7Var.e1;
                if (i5 < 0) {
                    boolean B = im3.B(qh7.E0(qh7Var.C.k));
                    qh7 qh7Var3 = qh7Var.C;
                    if (B) {
                        if (qh7Var3.a4()) {
                            user2 = yuc.h(qh7Var.C.K1).f();
                        }
                        if (user2 != null) {
                            i5 = lvc.f(user2);
                            this.v = lvc.g(user2);
                        }
                        i5 = 0;
                    } else if (qh7Var3.B3()) {
                        TLRPC.User b23 = cq7.w1(i3).b2(Long.valueOf(qh7Var.C.k.from_id.user_id));
                        if (!qh7Var.a4() && i != 2 && b23 != null) {
                            TLRPC.PeerColor peerColor8 = b23.color;
                            if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(qh7Var, (TLRPC.TL_peerColorCollectible) peerColor8, z6cVar);
                            }
                        }
                        if (b23 != null) {
                            TLRPC.PeerColor peerColor9 = b23.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor9;
                            }
                        }
                        if (b23 != null) {
                            i5 = lvc.f(b23);
                            this.v = lvc.g(b23);
                        }
                        i5 = 0;
                    } else {
                        if (qh7Var.C.z3()) {
                            TLRPC.Chat O03 = cq7.w1(i3).O0(Long.valueOf(qh7Var.C.k.from_id.channel_id));
                            if (!qh7Var.a4() && i != 2 && O03 != null) {
                                TLRPC.PeerColor peerColor10 = O03.color;
                                if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(qh7Var, (TLRPC.TL_peerColorCollectible) peerColor10, z6cVar);
                                }
                            }
                            if (O03 != null) {
                                TLRPC.PeerColor peerColor11 = O03.color;
                                if (peerColor11 instanceof TLRPC.TL_peerColorCollectible) {
                                    tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor11;
                                }
                            }
                            if (O03 != null) {
                                i5 = fh2.F(O03);
                                this.v = fh2.G(O03);
                            }
                        }
                        i5 = 0;
                    }
                }
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = tL_peerColorCollectible2;
                m(qh7Var.C, i5, z6cVar);
                if (tL_peerColorCollectible3 != null) {
                    ArrayList<Integer> arrayList = (!a || (tL_peerColorCollectible3.flags & 2) == 0) ? tL_peerColorCollectible3.colors : tL_peerColorCollectible3.dark_colors;
                    this.i = arrayList != null && arrayList.size() >= 2;
                    this.j = arrayList != null && arrayList.size() >= 3;
                    this.v = tL_peerColorCollectible3.background_emoji_id;
                    this.w = tL_peerColorCollectible3.gift_emoji_id;
                }
                this.x = d7c.q1(0.1f, this.z);
                this.y = this.z;
            }
        } else {
            long j = qh7.r1(qh7Var.k).user_id;
            TLRPC.User b24 = j != 0 ? cq7.w1(i3).b2(Long.valueOf(j)) : null;
            if (!qh7Var.a4() && i != 2 && b24 != null) {
                TLRPC.PeerColor peerColor12 = b24.color;
                if (peerColor12 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(qh7Var, (TLRPC.TL_peerColorCollectible) peerColor12, z6cVar);
                }
            }
            if (b24 != null) {
                i2 = lvc.f(b24);
                gnVar = gnVar2;
                this.v = lvc.g(b24);
            } else {
                gnVar = gnVar2;
                i2 = 0;
            }
            m(qh7Var, i2, z6cVar);
            this.x = d7c.q1(0.1f, this.z);
            this.y = this.z;
        }
        if (qh7Var.d6()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = d7c.u0(d7c.Id, z6cVar);
        } else if (qh7Var.a4() || i == 2) {
            if (i != 2 || qh7Var.a4()) {
                int i6 = d7c.Lb;
                Integer x0 = d7c.x0(i6, z6cVar);
                if (x0 != null) {
                    u0 = x0.intValue();
                } else {
                    if (this.i || this.j) {
                        i6 = d7c.Mb;
                    }
                    u0 = d7c.u0(i6, z6cVar);
                }
                this.B = u0;
                this.A = u0;
                this.z = u0;
            } else {
                u0 = d7c.u0(d7c.Yk, z6cVar);
                this.B = u0;
                this.A = u0;
                this.z = u0;
            }
            if (this.j) {
                this.V = true;
                this.z = d7c.q1(0.2f, u0);
                this.A = d7c.q1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = d7c.q1(0.35f, u0);
            }
            this.x = d7c.q1(a ? 0.12f : 0.1f, this.B);
            int i7 = d7c.Nb;
            this.y = d7c.u0(i7, z6cVar);
            if (xwa.B0 && qh7Var.a4()) {
                this.x = mr2.l(d7c.u0(d7c.Ia, z6cVar), d7c.y0(z6cVar));
                this.y = d7c.x0(i7, z6cVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = qh7Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        long j3 = this.v;
        View view = this.D;
        if (j3 != 0 && this.t == null && view != null) {
            this.t = new pn(cn.M(20.0f), 13, view, false);
            if (!(view instanceof dg2) ? view.isAttachedToWindow() : ((dg2) view).R0) {
                this.t.a();
            }
        }
        pn pnVar = this.t;
        if (pnVar != null && pnVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new pn(cn.M(20.0f), 13, view, false);
            if (!(view instanceof dg2) ? view.isAttachedToWindow() : ((dg2) view).R0) {
                this.u.a();
            }
        }
        pn pnVar2 = this.u;
        if (pnVar2 != null) {
            pnVar2.j(this.w, true);
        }
        this.C = h();
        return gnVar.a(this.y, false);
    }

    public final void b() {
        sr9 sr9Var;
        if (!this.R || this.U == f8c.b) {
            return;
        }
        try {
            sr9Var = this;
        } catch (Exception e) {
            e = e;
            sr9Var = this;
        }
        try {
            sr9Var.a(null, null, null, this.T, this.S);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            sr9Var.R = false;
            rk4.g(exc, true);
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(cn.M((int) Math.floor(xwa.U0 / 3.0f)), cn.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = cn.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = cn.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(cn.M((int) Math.floor(xwa.U0 / 3.0f)), cn.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        in inVar;
        float e;
        int i;
        pn pnVar;
        b();
        if (!z2) {
            int q1 = d7c.q1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(q1);
            float[] fArr = this.e;
            if (rkf.a(fArr)) {
                float f2 = fArr[0];
                canvas.drawRoundRect(rectF, f2, f2, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        pn pnVar2 = this.t;
        if (pnVar2 != null) {
            if (!this.c0) {
                Drawable drawable = pnVar2.f[0];
                if ((drawable instanceof rn) && (inVar = ((rn) drawable).k) != null && inVar.B()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    e = this.L.e(z3);
                    if (e > 0.0f || this.r <= 0.0f) {
                    }
                    if (this.a0 == null) {
                        i = 0;
                        this.a0 = new rr9[]{new rr9(4.0f, -6.33f, 1.0f, 1.0f), new rr9(30.0f, 3.0f, 0.78f, 0.9f), new rr9(46.0f, -17.0f, 0.6f, 0.6f), new rr9(69.66f, -0.666f, 0.87f, 0.7f), new rr9(98.0f, -12.6f, 1.03f, 0.3f), new rr9(51.0f, 24.0f, 1.0f, 0.5f), new rr9(6.33f, 20.0f, 0.77f, 0.7f), new rr9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new rr9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                    } else {
                        i = 0;
                    }
                    canvas.save();
                    canvas.clipRect(rectF);
                    canvas.translate(0.0f, this.b0);
                    float max = Math.max(rectF.right - cn.M(15.0f), rectF.centerX());
                    if (z) {
                        max -= cn.M(12.0f);
                    }
                    float min = Math.min(rectF.centerY(), rectF.top + cn.M(21.0f));
                    pn pnVar3 = this.u;
                    if (pnVar3 != null) {
                        pnVar3.w = (int) (f * 255.0f);
                    }
                    this.t.k(Integer.valueOf(this.C));
                    int i2 = i;
                    while (true) {
                        rr9[] rr9VarArr = this.a0;
                        if (i2 >= rr9VarArr.length) {
                            canvas.restore();
                            return;
                        }
                        if (i2 != 0 || (pnVar = this.u) == null || this.w == 0) {
                            pnVar = this.t;
                        }
                        rr9 rr9Var = rr9VarArr[i2];
                        if (!rr9Var.e || z) {
                            pnVar.w = (int) ((pnVar == this.u ? 1.0f : 0.3f) * 255.0f * rr9Var.d * this.r);
                            float M = max - cn.M(rr9Var.a);
                            float M2 = cn.M(rr9Var.b) + min;
                            float M3 = cn.M(10.0f) * rr9Var.c * e;
                            pnVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                            pnVar.draw(canvas);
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
        int floor = (int) Math.floor(xwa.U0 / (this.s ? 2.0f : 3.0f));
        float max = rectF.left + Math.max(cn.M(3.0f), cn.M(floor << 1));
        int a = this.F.a(this.z, false);
        int q1 = d7c.q1(f, a);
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
            canvas.clipRect(f4, rectF2.top, cn.M(3.0f) + f4, rectF2.bottom);
            float f5 = floor;
            canvas.drawRoundRect(rectF2, cn.M(f5), cn.M(f5), paint);
            paint.setAlpha(alpha);
            i();
            float pow = ((float) Math.pow((this.X / 240.0f) / 4.0f, 0.8500000238418579d)) * 4.0f;
            rectF2.set(rectF.left, (cn.V1(0.0f, 1.0f - k93.i.getInterpolation(igf.a(((Math.max(pow, 0.5f) + 1.5f) % 3.5f) * 0.5f, 0.0f, 1.0f)), e) * rectF.height()) + rectF.top, rectF.left + cn.M(6.0f), (cn.V1(1.0f, 1.0f - k93.g.getInterpolation(igf.a((((pow + 1.5f) % 3.5f) - 1.5f) * 0.5f, 0.0f, 1.0f)), e) * rectF.height()) + rectF.top);
            canvas.drawRoundRect(rectF2, cn.M(4.0f), cn.M(4.0f), paint);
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
            canvas.clipRect(f6, rectF2.top, cn.M(3.0f) + f6, rectF2.bottom);
            float f7 = floor;
            canvas.drawRoundRect(rectF2, cn.M(f7), cn.M(f7), paint);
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
            M = cn.M(18.99f);
            i = height2 % M;
            if (i != 0) {
            }
            i2 = 0;
        } else {
            f2 = 12.66f;
            height = rectF.height();
            int height3 = (int) rectF.height();
            M = cn.M(12.66f);
            i = height3 % M;
            if (i != 0) {
            }
            i2 = 0;
        }
        float f8 = ((((this.N.f(false, this.q * 425) + this.Y) + (this.V ? 100 : 0)) / 1000.0f) * cn.M(30.0f)) % (height - i2);
        int a2 = this.G.a(this.A, false);
        int a3 = this.H.a(this.B, false);
        int q12 = d7c.q1(f, a);
        int l = mr2.l(d7c.q1(e2 * f, a2), q12);
        int l2 = this.j ? mr2.l(d7c.q1(f * e3, a3), q12) : 0;
        int round = Math.round(cn.O(6.33f));
        int max2 = Math.max(1, cn.M(3.0f));
        int M2 = this.j ? cn.M(18.99f) : cn.M(f2);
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
        paint2.setAlpha(v28.d4);
        rectF2.set(0.0f, 0.0f, f3 - rectF.left, rectF.bottom - rectF.top);
        float f9 = rectF2.left;
        canvas.clipRect(f9, rectF2.top, cn.M(3.0f) + f9, rectF2.bottom);
        float f10 = floor;
        canvas.drawRoundRect(rectF2, cn.M(f10), cn.M(f10), paint2);
        canvas.restore();
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        ao6 ao6Var;
        float max = Math.max(cn.M((int) Math.floor(xwa.U0 / 3.0f)), cn.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = cn.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = cn.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(cn.M((int) Math.floor(xwa.U0 / 3.0f)), cn.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((ao6Var = this.h) == null || !ao6Var.d())) {
            ao6 ao6Var2 = this.h;
            if (ao6Var2 != null) {
                ao6Var2.b = -1L;
                return;
            }
            return;
        }
        ao6 ao6Var3 = this.h;
        if (ao6Var3 == null) {
            ao6Var3 = new ao6();
            this.h = ao6Var3;
            ao6Var3.D = true;
            ao6Var3.t = 3.5f;
            ao6Var3.u = 0.5f;
        }
        ao6Var3.h(d7c.q1(0.1f, this.z), d7c.q1(0.3f, this.z), d7c.q1(0.3f, this.z), d7c.q1(1.25f, this.z));
        this.h.f(rectF);
        this.h.j(fArr);
        this.h.x.setStrokeWidth(cn.M(1.0f));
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
        pn pnVar = this.t;
        if (pnVar != null) {
            pnVar.d.f(true, 1.0f);
        }
    }

    public final int l(qh7 qh7Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, z6c z6cVar) {
        boolean a = z6cVar != null ? z6cVar.a() : d7c.I.o();
        int i = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
        ArrayList<Integer> arrayList = (!a || (tL_peerColorCollectible.flags & 2) == 0) ? tL_peerColorCollectible.colors : tL_peerColorCollectible.dark_colors;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        if (this.Q != tL_peerColorCollectible.collectible_id) {
            int i1 = qh7Var != null ? qh7Var.i1() : 0;
            if (i1 == this.O) {
                this.q++;
            }
            this.P = 0;
            this.Q = tL_peerColorCollectible.collectible_id;
            this.O = i1;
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
        this.x = d7c.q1(0.1f, i2);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        View view = this.D;
        if (j != 0 && this.t == null && view != null) {
            this.t = new pn(cn.M(20.0f), 13, view, false);
            if (!(view instanceof dg2) ? view.isAttachedToWindow() : ((dg2) view).R0) {
                this.t.a();
            }
        }
        pn pnVar = this.t;
        if (pnVar != null && pnVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new pn(cn.M(20.0f), 13, view, false);
            if (!(view instanceof dg2) ? view.isAttachedToWindow() : ((dg2) view).R0) {
                this.u.a();
            }
        }
        pn pnVar2 = this.u;
        if (pnVar2 != null) {
            pnVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(qh7 qh7Var, int i, z6c z6cVar) {
        if (z6cVar != null) {
            z6cVar.a();
        } else {
            d7c.i1();
        }
        if (this.P != i) {
            int i1 = qh7Var != null ? qh7Var.i1() : 0;
            if (i1 == this.O) {
                this.q++;
            }
            this.Q = 0L;
            this.P = i;
            this.O = i1;
        }
        if (i < 7) {
            int u0 = d7c.u0(d7c.l8[i], z6cVar);
            this.B = u0;
            this.A = u0;
            this.z = u0;
            this.j = false;
            this.i = false;
            return;
        }
        tp7 tp7Var = cq7.w1(qh7Var != null ? qh7Var.K1 : yuc.w0).K3;
        sp7 d = tp7Var != null ? tp7Var.d(i) : null;
        if (d == null) {
            int u02 = d7c.u0((qh7Var == null || !qh7Var.a4()) ? d7c.Fd : d7c.Lb, z6cVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = d.e(0, z6cVar);
        this.A = d.e(1, z6cVar);
        int e = d.e(2, z6cVar);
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

    public final int n(z6c z6cVar) {
        View view;
        this.R = false;
        int i = d7c.k7;
        this.y = d7c.u0(i, z6cVar);
        this.z = d7c.u0(i, z6cVar);
        this.i = false;
        this.j = false;
        this.x = d7c.q1(0.1f, d7c.u0(i, z6cVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new pn(cn.M(20.0f), 13, view, false);
            if (!(view instanceof dg2) ? view.isAttachedToWindow() : ((dg2) view).R0) {
                this.t.a();
            }
        }
        pn pnVar = this.t;
        if (pnVar != null && pnVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        ao6 ao6Var;
        boolean z2 = this.W;
        if (z) {
            if (!z2 && (ao6Var = this.h) != null) {
                ao6Var.c = -1L;
                ao6Var.b = -1L;
            }
        } else if (z2) {
            this.X = 0.0f;
            ao6 ao6Var2 = this.h;
            if (ao6Var2 != null) {
                ao6Var2.a();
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
        this.x = d7c.q1(z ? 0.12f : 0.1f, i);
        this.C = i;
    }
}
