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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ar9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final gm E;
    public final gm F;
    public final gm G;
    public final gm H;
    public final gm I;
    public final hn J;
    public final hn K;
    public final hn L;
    public final hn M;
    public final hn N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public f6c T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public zq9[] a0;
    public float b0;
    public boolean c0;
    public um6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public pm t;
    public pm u;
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

    public ar9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new jd(this, (byte) 14));
        }
        i83 i83Var = i83.h;
        this.E = new gm(view, 400L, i83Var, 0);
        this.F = new gm(view, 400L, i83Var, 0);
        this.G = new gm(view, 400L, i83Var, 0);
        this.H = new gm(view, 400L, i83Var, 0);
        this.I = new gm(view, 400L, i83Var, 0);
        this.J = new hn(view, 0L, 400L, i83Var);
        this.K = new hn(view, 0L, 400L, i83Var);
        this.L = new hn(view, 0L, 440L, i83Var);
        this.M = new hn(view, 0L, 320L, i83Var);
        this.N = new hn(view, 0L, 320L, i83Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(ug7 ug7Var, TLRPC.User user, TLRPC.Chat chat, f6c f6cVar, int i) {
        gm gmVar;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        ug7 ug7Var2;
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
        boolean a = f6cVar != null ? f6cVar.a() : j6c.I.o();
        if (ug7Var != null && !ug7Var.T3() && i != 2 && (tL_peerColorCollectible = ug7Var.g1) != null) {
            return l(ug7Var, tL_peerColorCollectible, f6cVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        this.s = ug7Var != null && ug7Var.v4();
        gm gmVar2 = this.I;
        if (ug7Var == null) {
            this.R = true;
            this.S = i;
            this.T = f6cVar;
            this.U = m7c.b;
            this.j = false;
            this.i = false;
            int u02 = j6c.u0(j6c.Fd, f6cVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.x = j6c.p1(a ? 0.12f : 0.1f, u02);
            this.C = h();
            int u03 = j6c.u0(j6c.Hd, f6cVar);
            this.y = u03;
            return gmVar2.a(u03, false);
        }
        int i3 = ug7Var.K1;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        if (i != 4 || (message4 = ug7Var.k) == null || ug7.o1(message4) == null || !(ug7.o1(ug7Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            gmVar = gmVar2;
            if (i != 0 && (ug7Var.e1 >= 0 || (ug7Var.k != null && (((ug7Var.u3() || gl3.B(ug7.B0(ug7Var.k))) && user2 != null) || ((ug7Var.s3() && chat != null) || (((message3 = ug7Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (ug7Var.v4() && (peerColor2 = ug7Var.Z0) != null && peerColor2.color != -1))))))) {
                int i4 = ug7Var.e1;
                if (i4 < 0) {
                    if (!ug7Var.v4() || (peerColor = ug7Var.Z0) == null || (f = peerColor.color) == -1) {
                        TLRPC.Message message5 = ug7Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = gl3.n(peer);
                            if (n < 0) {
                                TLRPC.Chat M0 = ep7.s1(i3).M0(Long.valueOf(-n));
                                if (!ug7Var.T3() && i != 2 && M0 != null) {
                                    TLRPC.PeerColor peerColor3 = M0.color;
                                    if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(ug7Var, (TLRPC.TL_peerColorCollectible) peerColor3, f6cVar);
                                    }
                                }
                                f = M0 != null ? dg2.F(M0) : 5;
                                if (i == 3) {
                                    this.v = dg2.G(M0);
                                }
                            } else {
                                TLRPC.User X1 = ep7.s1(i3).X1(Long.valueOf(n));
                                if (!ug7Var.T3() && i != 2 && X1 != null) {
                                    TLRPC.PeerColor peerColor4 = X1.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(ug7Var, (TLRPC.TL_peerColorCollectible) peerColor4, f6cVar);
                                    }
                                }
                                f = X1 != null ? muc.f(X1) : 5;
                                if (i == 3) {
                                    this.v = muc.g(X1);
                                }
                            }
                        } else if (gl3.B(ug7.B0(message5)) && user2 != null) {
                            TLRPC.User f2 = ug7Var.T3() ? ztc.h(i3).f() : user2;
                            if (f2 != null) {
                                user2 = f2;
                            }
                            if (!ug7Var.T3() && i != 2) {
                                TLRPC.PeerColor peerColor5 = user2.color;
                                if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(ug7Var, (TLRPC.TL_peerColorCollectible) peerColor5, f6cVar);
                                }
                            }
                            i4 = muc.f(user2);
                            if (i == 3) {
                                this.v = muc.g(user2);
                            }
                        } else if (ug7Var.u3() && user2 != null) {
                            if (!ug7Var.T3() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user2.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(ug7Var, (TLRPC.TL_peerColorCollectible) peerColor6, f6cVar);
                                }
                            }
                            i4 = muc.f(user2);
                            if (i == 3) {
                                this.v = muc.g(user2);
                            }
                        } else if (!ug7Var.s3() || chat == null) {
                            i4 = 0;
                        } else {
                            if (!ug7Var.T3() && i != 2) {
                                TLRPC.PeerColor peerColor7 = chat.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(ug7Var, (TLRPC.TL_peerColorCollectible) peerColor7, f6cVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long a1 = ug7Var.a1();
                                if (a1 >= 0) {
                                    TLRPC.User X12 = ep7.s1(i3).X1(Long.valueOf(a1));
                                    F = muc.f(X12);
                                    if (i == 3) {
                                        this.v = muc.g(X12);
                                    }
                                } else {
                                    TLRPC.Chat M02 = ep7.s1(i3).M0(Long.valueOf(-a1));
                                    F = dg2.F(M02);
                                    if (i == 3) {
                                        this.v = dg2.G(M02);
                                    }
                                }
                                i4 = F;
                            } else {
                                i4 = dg2.F(chat);
                                if (i == 3) {
                                    this.v = dg2.G(chat);
                                }
                            }
                        }
                    } else if (i == 3) {
                        this.v = peerColor.background_emoji_id;
                    }
                    i4 = f;
                }
                m(ug7Var, i4, f6cVar);
                this.x = j6c.p1(0.1f, this.z);
                this.y = this.z;
            } else if (i != 0 || (ug7Var.e1 < 0 && ((message = ug7Var.k) == null || ug7Var.C == null || (messageReplyHeader = message.reply_to) == null || (!((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) || (message2 = (ug7Var2 = ug7Var.C).k) == null || message2.from_id == null || !(ug7Var2.u3() || gl3.B(ug7.B0(ug7Var.k)) || ug7Var.C.s3()))))) {
                this.i = false;
                this.j = false;
                int u04 = j6c.u0(j6c.Fd, f6cVar);
                this.B = u04;
                this.A = u04;
                this.z = u04;
                this.x = j6c.p1(0.1f, u04);
                this.y = j6c.u0(j6c.Hd, f6cVar);
            } else {
                int i5 = ug7Var.e1;
                if (i5 < 0) {
                    boolean B = gl3.B(ug7.B0(ug7Var.C.k));
                    ug7 ug7Var3 = ug7Var.C;
                    if (B) {
                        if (ug7Var3.T3()) {
                            user2 = ztc.h(ug7Var.C.K1).f();
                        }
                        if (user2 != null) {
                            i5 = muc.f(user2);
                            this.v = muc.g(user2);
                        }
                        i5 = 0;
                    } else if (ug7Var3.u3()) {
                        TLRPC.User X13 = ep7.s1(i3).X1(Long.valueOf(ug7Var.C.k.from_id.user_id));
                        if (!ug7Var.T3() && i != 2 && X13 != null) {
                            TLRPC.PeerColor peerColor8 = X13.color;
                            if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(ug7Var, (TLRPC.TL_peerColorCollectible) peerColor8, f6cVar);
                            }
                        }
                        if (X13 != null) {
                            TLRPC.PeerColor peerColor9 = X13.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor9;
                            }
                        }
                        if (X13 != null) {
                            i5 = muc.f(X13);
                            this.v = muc.g(X13);
                        }
                        i5 = 0;
                    } else {
                        if (ug7Var.C.s3()) {
                            TLRPC.Chat M03 = ep7.s1(i3).M0(Long.valueOf(ug7Var.C.k.from_id.channel_id));
                            if (!ug7Var.T3() && i != 2 && M03 != null) {
                                TLRPC.PeerColor peerColor10 = M03.color;
                                if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(ug7Var, (TLRPC.TL_peerColorCollectible) peerColor10, f6cVar);
                                }
                            }
                            if (M03 != null) {
                                TLRPC.PeerColor peerColor11 = M03.color;
                                if (peerColor11 instanceof TLRPC.TL_peerColorCollectible) {
                                    tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor11;
                                }
                            }
                            if (M03 != null) {
                                i5 = dg2.F(M03);
                                this.v = dg2.G(M03);
                            }
                        }
                        i5 = 0;
                    }
                }
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = tL_peerColorCollectible2;
                m(ug7Var.C, i5, f6cVar);
                if (tL_peerColorCollectible3 != null) {
                    ArrayList<Integer> arrayList = (!a || (tL_peerColorCollectible3.flags & 2) == 0) ? tL_peerColorCollectible3.colors : tL_peerColorCollectible3.dark_colors;
                    this.i = arrayList != null && arrayList.size() >= 2;
                    this.j = arrayList != null && arrayList.size() >= 3;
                    this.v = tL_peerColorCollectible3.background_emoji_id;
                    this.w = tL_peerColorCollectible3.gift_emoji_id;
                }
                this.x = j6c.p1(0.1f, this.z);
                this.y = this.z;
            }
        } else {
            long j = ug7.o1(ug7Var.k).user_id;
            TLRPC.User X14 = j != 0 ? ep7.s1(i3).X1(Long.valueOf(j)) : null;
            if (!ug7Var.T3() && i != 2 && X14 != null) {
                TLRPC.PeerColor peerColor12 = X14.color;
                if (peerColor12 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(ug7Var, (TLRPC.TL_peerColorCollectible) peerColor12, f6cVar);
                }
            }
            if (X14 != null) {
                i2 = muc.f(X14);
                gmVar = gmVar2;
                this.v = muc.g(X14);
            } else {
                gmVar = gmVar2;
                i2 = 0;
            }
            m(ug7Var, i2, f6cVar);
            this.x = j6c.p1(0.1f, this.z);
            this.y = this.z;
        }
        if (ug7Var.W5()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = j6c.u0(j6c.Id, f6cVar);
        } else if (ug7Var.T3() || i == 2) {
            if (i != 2 || ug7Var.T3()) {
                int i6 = j6c.Lb;
                Integer x0 = j6c.x0(i6, f6cVar);
                if (x0 != null) {
                    u0 = x0.intValue();
                } else {
                    if (this.i || this.j) {
                        i6 = j6c.Mb;
                    }
                    u0 = j6c.u0(i6, f6cVar);
                }
                this.B = u0;
                this.A = u0;
                this.z = u0;
            } else {
                u0 = j6c.u0(j6c.Yk, f6cVar);
                this.B = u0;
                this.A = u0;
                this.z = u0;
            }
            if (this.j) {
                this.V = true;
                this.z = j6c.p1(0.2f, u0);
                this.A = j6c.p1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = j6c.p1(0.35f, u0);
            }
            this.x = j6c.p1(a ? 0.12f : 0.1f, this.B);
            int i7 = j6c.Nb;
            this.y = j6c.u0(i7, f6cVar);
            if (ug7Var.U2() && ug7Var.T3()) {
                this.x = lq2.k(j6c.u0(j6c.Ia, f6cVar), lq2.k(j6c.u0(j6c.Fa, f6cVar), j6c.u0(j6c.oa, f6cVar)));
                this.y = j6c.x0(i7, f6cVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = ug7Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        long j3 = this.v;
        View view = this.D;
        if (j3 != 0 && this.t == null && view != null) {
            this.t = new pm(cm.M(20.0f), 13, view, false);
            if (!(view instanceof bf2) ? view.isAttachedToWindow() : ((bf2) view).R0) {
                this.t.a();
            }
        }
        pm pmVar = this.t;
        if (pmVar != null && pmVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new pm(cm.M(20.0f), 13, view, false);
            if (!(view instanceof bf2) ? view.isAttachedToWindow() : ((bf2) view).R0) {
                this.u.a();
            }
        }
        pm pmVar2 = this.u;
        if (pmVar2 != null) {
            pmVar2.j(this.w, true);
        }
        this.C = h();
        return gmVar.a(this.y, false);
    }

    public final void b() {
        ar9 ar9Var;
        if (!this.R || this.U == m7c.b) {
            return;
        }
        try {
            ar9Var = this;
        } catch (Exception e) {
            e = e;
            ar9Var = this;
        }
        try {
            ar9Var.a(null, null, null, this.T, this.S);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            ar9Var.R = false;
            pj4.g(exc, true);
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(cm.M((int) Math.floor(hwa.U0 / 3.0f)), cm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = cm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = cm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(cm.M((int) Math.floor(hwa.U0 / 3.0f)), cm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        im imVar;
        float d;
        int i;
        pm pmVar;
        b();
        if (!z2) {
            int p1 = j6c.p1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(p1);
            float[] fArr = this.e;
            if (ljf.a(fArr)) {
                float f2 = fArr[0];
                canvas.drawRoundRect(rectF, f2, f2, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        pm pmVar2 = this.t;
        if (pmVar2 != null) {
            if (!this.c0) {
                Drawable drawable = pmVar2.f[0];
                if ((drawable instanceof rm) && (imVar = ((rm) drawable).k) != null && imVar.B()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    d = this.L.d(z3);
                    if (d > 0.0f || this.r <= 0.0f) {
                    }
                    if (this.a0 == null) {
                        i = 0;
                        this.a0 = new zq9[]{new zq9(4.0f, -6.33f, 1.0f, 1.0f), new zq9(30.0f, 3.0f, 0.78f, 0.9f), new zq9(46.0f, -17.0f, 0.6f, 0.6f), new zq9(69.66f, -0.666f, 0.87f, 0.7f), new zq9(98.0f, -12.6f, 1.03f, 0.3f), new zq9(51.0f, 24.0f, 1.0f, 0.5f), new zq9(6.33f, 20.0f, 0.77f, 0.7f), new zq9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new zq9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                    } else {
                        i = 0;
                    }
                    canvas.save();
                    canvas.clipRect(rectF);
                    canvas.translate(0.0f, this.b0);
                    float max = Math.max(rectF.right - cm.M(15.0f), rectF.centerX());
                    if (z) {
                        max -= cm.M(12.0f);
                    }
                    float min = Math.min(rectF.centerY(), rectF.top + cm.M(21.0f));
                    pm pmVar3 = this.u;
                    if (pmVar3 != null) {
                        pmVar3.w = (int) (f * 255.0f);
                    }
                    this.t.k(Integer.valueOf(this.C));
                    int i2 = i;
                    while (true) {
                        zq9[] zq9VarArr = this.a0;
                        if (i2 >= zq9VarArr.length) {
                            canvas.restore();
                            return;
                        }
                        if (i2 != 0 || (pmVar = this.u) == null || this.w == 0) {
                            pmVar = this.t;
                        }
                        zq9 zq9Var = zq9VarArr[i2];
                        if (!zq9Var.e || z) {
                            pmVar.w = (int) ((pmVar == this.u ? 1.0f : 0.3f) * 255.0f * zq9Var.d * this.r);
                            float M = max - cm.M(zq9Var.a);
                            float M2 = cm.M(zq9Var.b) + min;
                            float M3 = cm.M(10.0f) * zq9Var.c * d;
                            pmVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                            pmVar.draw(canvas);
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
        int floor = (int) Math.floor(hwa.U0 / (this.s ? 2.0f : 3.0f));
        float max = rectF.left + Math.max(cm.M(3.0f), cm.M(floor << 1));
        int a = this.F.a(this.z, false);
        int p1 = j6c.p1(f, a);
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
            canvas.clipRect(f4, rectF2.top, cm.M(3.0f) + f4, rectF2.bottom);
            float f5 = floor;
            canvas.drawRoundRect(rectF2, cm.M(f5), cm.M(f5), paint);
            paint.setAlpha(alpha);
            i();
            float pow = ((float) Math.pow((this.X / 240.0f) / 4.0f, 0.8500000238418579d)) * 4.0f;
            rectF2.set(rectF.left, (cm.U1(0.0f, 1.0f - i83.i.getInterpolation(dff.a(((Math.max(pow, 0.5f) + 1.5f) % 3.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top, rectF.left + cm.M(6.0f), (cm.U1(1.0f, 1.0f - i83.g.getInterpolation(dff.a((((pow + 1.5f) % 3.5f) - 1.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top);
            canvas.drawRoundRect(rectF2, cm.M(4.0f), cm.M(4.0f), paint);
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
            canvas.clipRect(f6, rectF2.top, cm.M(3.0f) + f6, rectF2.bottom);
            float f7 = floor;
            canvas.drawRoundRect(rectF2, cm.M(f7), cm.M(f7), paint);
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
            M = cm.M(18.99f);
            i = height2 % M;
            if (i != 0) {
            }
            i2 = 0;
        } else {
            f2 = 12.66f;
            height = rectF.height();
            int height3 = (int) rectF.height();
            M = cm.M(12.66f);
            i = height3 % M;
            if (i != 0) {
            }
            i2 = 0;
        }
        float e = ((((this.N.e(false, this.q * 425) + this.Y) + (this.V ? 100 : 0)) / 1000.0f) * cm.M(30.0f)) % (height - i2);
        int a2 = this.G.a(this.A, false);
        int a3 = this.H.a(this.B, false);
        int p12 = j6c.p1(f, a);
        int k = lq2.k(j6c.p1(d2 * f, a2), p12);
        int k2 = this.j ? lq2.k(j6c.p1(f * d3, a3), p12) : 0;
        int round = Math.round(cm.O(6.33f));
        int max2 = Math.max(1, cm.M(3.0f));
        int M2 = this.j ? cm.M(18.99f) : cm.M(f2);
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
        paint2.setAlpha(v18.d4);
        rectF2.set(0.0f, 0.0f, f3 - rectF.left, rectF.bottom - rectF.top);
        float f8 = rectF2.left;
        canvas.clipRect(f8, rectF2.top, cm.M(3.0f) + f8, rectF2.bottom);
        float f9 = floor;
        canvas.drawRoundRect(rectF2, cm.M(f9), cm.M(f9), paint2);
        canvas.restore();
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        um6 um6Var;
        float max = Math.max(cm.M((int) Math.floor(hwa.U0 / 3.0f)), cm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = cm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = cm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(cm.M((int) Math.floor(hwa.U0 / 3.0f)), cm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((um6Var = this.h) == null || !um6Var.d())) {
            um6 um6Var2 = this.h;
            if (um6Var2 != null) {
                um6Var2.b = -1L;
                return;
            }
            return;
        }
        um6 um6Var3 = this.h;
        if (um6Var3 == null) {
            um6Var3 = new um6();
            this.h = um6Var3;
            um6Var3.D = true;
            um6Var3.t = 3.5f;
            um6Var3.u = 0.5f;
        }
        um6Var3.h(j6c.p1(0.1f, this.z), j6c.p1(0.3f, this.z), j6c.p1(0.3f, this.z), j6c.p1(1.25f, this.z));
        this.h.f(rectF);
        this.h.j(fArr);
        this.h.x.setStrokeWidth(cm.M(1.0f));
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
        pm pmVar = this.t;
        if (pmVar != null) {
            pmVar.d.e(true, 1.0f);
        }
    }

    public final int l(ug7 ug7Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, f6c f6cVar) {
        boolean a = f6cVar != null ? f6cVar.a() : j6c.I.o();
        int i = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
        ArrayList<Integer> arrayList = (!a || (tL_peerColorCollectible.flags & 2) == 0) ? tL_peerColorCollectible.colors : tL_peerColorCollectible.dark_colors;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        if (this.Q != tL_peerColorCollectible.collectible_id) {
            int f1 = ug7Var != null ? ug7Var.f1() : 0;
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
        this.x = j6c.p1(0.1f, i2);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        View view = this.D;
        if (j != 0 && this.t == null && view != null) {
            this.t = new pm(cm.M(20.0f), 13, view, false);
            if (!(view instanceof bf2) ? view.isAttachedToWindow() : ((bf2) view).R0) {
                this.t.a();
            }
        }
        pm pmVar = this.t;
        if (pmVar != null && pmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new pm(cm.M(20.0f), 13, view, false);
            if (!(view instanceof bf2) ? view.isAttachedToWindow() : ((bf2) view).R0) {
                this.u.a();
            }
        }
        pm pmVar2 = this.u;
        if (pmVar2 != null) {
            pmVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(ug7 ug7Var, int i, f6c f6cVar) {
        if (f6cVar != null) {
            f6cVar.a();
        } else {
            j6c.h1();
        }
        if (this.P != i) {
            int f1 = ug7Var != null ? ug7Var.f1() : 0;
            if (f1 == this.O) {
                this.q++;
            }
            this.Q = 0L;
            this.P = i;
            this.O = f1;
        }
        if (i < 7) {
            int u0 = j6c.u0(j6c.l8[i], f6cVar);
            this.B = u0;
            this.A = u0;
            this.z = u0;
            this.j = false;
            this.i = false;
            return;
        }
        vo7 vo7Var = ep7.s1(ug7Var != null ? ug7Var.K1 : ztc.w0).K3;
        uo7 d = vo7Var != null ? vo7Var.d(i) : null;
        if (d == null) {
            int u02 = j6c.u0((ug7Var == null || !ug7Var.T3()) ? j6c.Fd : j6c.Lb, f6cVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = d.e(0, f6cVar);
        this.A = d.e(1, f6cVar);
        int e = d.e(2, f6cVar);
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

    public final int n(f6c f6cVar) {
        View view;
        this.R = false;
        int i = j6c.k7;
        this.y = j6c.u0(i, f6cVar);
        this.z = j6c.u0(i, f6cVar);
        this.i = false;
        this.j = false;
        this.x = j6c.p1(0.1f, j6c.u0(i, f6cVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new pm(cm.M(20.0f), 13, view, false);
            if (!(view instanceof bf2) ? view.isAttachedToWindow() : ((bf2) view).R0) {
                this.t.a();
            }
        }
        pm pmVar = this.t;
        if (pmVar != null && pmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        um6 um6Var;
        boolean z2 = this.W;
        if (z) {
            if (!z2 && (um6Var = this.h) != null) {
                um6Var.c = -1L;
                um6Var.b = -1L;
            }
        } else if (z2) {
            this.X = 0.0f;
            um6 um6Var2 = this.h;
            if (um6Var2 != null) {
                um6Var2.a();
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
        this.x = j6c.p1(z ? 0.12f : 0.1f, i);
        this.C = i;
    }
}
