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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ph9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final tl E;
    public final tl F;
    public final tl G;
    public final tl H;
    public final tl I;
    public final um J;
    public final um K;
    public final um L;
    public final um M;
    public final um N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public hvb T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public oh9[] a0;
    public float b0;
    public boolean c0;
    public gf6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public cm t;
    public cm u;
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

    public ph9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new fd(this, (byte) 14));
        }
        j63 j63Var = j63.h;
        this.E = new tl(view, 400L, j63Var, 0);
        this.F = new tl(view, 400L, j63Var, 0);
        this.G = new tl(view, 400L, j63Var, 0);
        this.H = new tl(view, 400L, j63Var, 0);
        this.I = new tl(view, 400L, j63Var, 0);
        this.J = new um(view, 0L, 400L, j63Var);
        this.K = new um(view, 0L, 400L, j63Var);
        this.L = new um(view, 0L, 440L, j63Var);
        this.M = new um(view, 0L, 320L, j63Var);
        this.N = new um(view, 0L, 320L, j63Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(e97 e97Var, TLRPC.User user, TLRPC.Chat chat, hvb hvbVar, int i) {
        tl tlVar;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        e97 e97Var2;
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
        boolean b = hvbVar != null ? hvbVar.b() : lvb.I.o();
        if (e97Var != null && !e97Var.P3() && i != 2 && (tL_peerColorCollectible = e97Var.g1) != null) {
            return l(e97Var, tL_peerColorCollectible, hvbVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        this.s = e97Var != null && e97Var.r4();
        tl tlVar2 = this.I;
        if (e97Var == null) {
            this.R = true;
            this.S = i;
            this.T = hvbVar;
            this.U = jwb.b;
            this.j = false;
            this.i = false;
            int v02 = lvb.v0(lvb.Ld, hvbVar);
            this.B = v02;
            this.A = v02;
            this.z = v02;
            this.x = lvb.p1(b ? 0.12f : 0.1f, v02);
            this.C = h();
            int v03 = lvb.v0(lvb.Nd, hvbVar);
            this.y = v03;
            return tlVar2.a(v03, false);
        }
        int i3 = e97Var.K1;
        if (i != 4 || (message4 = e97Var.k) == null || e97.o1(message4) == null || !(e97.o1(e97Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            tlVar = tlVar2;
            if (i != 0 && (e97Var.e1 >= 0 || (e97Var.k != null && (((e97Var.q3() || uh3.B(e97.B0(e97Var.k))) && user2 != null) || ((e97Var.o3() && chat != null) || (((message3 = e97Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (e97Var.r4() && (peerColor2 = e97Var.Z0) != null && peerColor2.color != -1))))))) {
                int i4 = e97Var.e1;
                if (i4 < 0) {
                    if (!e97Var.r4() || (peerColor = e97Var.Z0) == null || (f = peerColor.color) == -1) {
                        TLRPC.Message message5 = e97Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = uh3.n(peer);
                            if (n < 0) {
                                TLRPC.Chat M0 = kh7.s1(i3).M0(Long.valueOf(-n));
                                if (!e97Var.P3() && i != 2 && M0 != null) {
                                    TLRPC.PeerColor peerColor3 = M0.color;
                                    if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(e97Var, (TLRPC.TL_peerColorCollectible) peerColor3, hvbVar);
                                    }
                                }
                                f = M0 != null ? ne2.F(M0) : 5;
                                if (i == 3) {
                                    this.v = ne2.G(M0);
                                }
                            } else {
                                TLRPC.User X1 = kh7.s1(i3).X1(Long.valueOf(n));
                                if (!e97Var.P3() && i != 2 && X1 != null) {
                                    TLRPC.PeerColor peerColor4 = X1.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(e97Var, (TLRPC.TL_peerColorCollectible) peerColor4, hvbVar);
                                    }
                                }
                                f = X1 != null ? bjc.f(X1) : 5;
                                if (i == 3) {
                                    this.v = bjc.g(X1);
                                }
                            }
                        } else if (uh3.B(e97.B0(message5)) && user2 != null) {
                            TLRPC.User f2 = e97Var.P3() ? nic.h(i3).f() : user2;
                            if (f2 != null) {
                                user2 = f2;
                            }
                            if (!e97Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor5 = user2.color;
                                if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(e97Var, (TLRPC.TL_peerColorCollectible) peerColor5, hvbVar);
                                }
                            }
                            i4 = bjc.f(user2);
                            if (i == 3) {
                                this.v = bjc.g(user2);
                            }
                        } else if (e97Var.q3() && user2 != null) {
                            if (!e97Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user2.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(e97Var, (TLRPC.TL_peerColorCollectible) peerColor6, hvbVar);
                                }
                            }
                            i4 = bjc.f(user2);
                            if (i == 3) {
                                this.v = bjc.g(user2);
                            }
                        } else if (!e97Var.o3() || chat == null) {
                            i4 = 0;
                        } else {
                            if (!e97Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor7 = chat.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(e97Var, (TLRPC.TL_peerColorCollectible) peerColor7, hvbVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long a1 = e97Var.a1();
                                if (a1 >= 0) {
                                    TLRPC.User X12 = kh7.s1(i3).X1(Long.valueOf(a1));
                                    F = bjc.f(X12);
                                    if (i == 3) {
                                        this.v = bjc.g(X12);
                                    }
                                } else {
                                    TLRPC.Chat M02 = kh7.s1(i3).M0(Long.valueOf(-a1));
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
                m(e97Var, i4, hvbVar);
                this.x = lvb.p1(0.1f, this.z);
                this.y = this.z;
            } else if (i != 0 || (e97Var.e1 < 0 && ((message = e97Var.k) == null || e97Var.C == null || (messageReplyHeader = message.reply_to) == null || (!((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) || (message2 = (e97Var2 = e97Var.C).k) == null || message2.from_id == null || !(e97Var2.q3() || uh3.B(e97.B0(e97Var.k)) || e97Var.C.o3()))))) {
                this.i = false;
                this.j = false;
                int v04 = lvb.v0(lvb.Ld, hvbVar);
                this.B = v04;
                this.A = v04;
                this.z = v04;
                this.x = lvb.p1(0.1f, v04);
                this.y = lvb.v0(lvb.Nd, hvbVar);
            } else {
                int i5 = e97Var.e1;
                if (i5 < 0) {
                    boolean B = uh3.B(e97.B0(e97Var.C.k));
                    e97 e97Var3 = e97Var.C;
                    if (B) {
                        if (e97Var3.P3()) {
                            user2 = nic.h(e97Var.C.K1).f();
                        }
                        if (user2 != null) {
                            i5 = bjc.f(user2);
                            this.v = bjc.g(user2);
                        }
                        i5 = 0;
                    } else if (e97Var3.q3()) {
                        TLRPC.User X13 = kh7.s1(i3).X1(Long.valueOf(e97Var.C.k.from_id.user_id));
                        if (!e97Var.P3() && i != 2 && X13 != null) {
                            TLRPC.PeerColor peerColor8 = X13.color;
                            if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(e97Var, (TLRPC.TL_peerColorCollectible) peerColor8, hvbVar);
                            }
                        }
                        if (X13 != null) {
                            i5 = bjc.f(X13);
                            this.v = bjc.g(X13);
                        }
                        i5 = 0;
                    } else {
                        if (e97Var.C.o3()) {
                            TLRPC.Chat M03 = kh7.s1(i3).M0(Long.valueOf(e97Var.C.k.from_id.channel_id));
                            if (!e97Var.P3() && i != 2 && M03 != null) {
                                TLRPC.PeerColor peerColor9 = M03.color;
                                if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(e97Var, (TLRPC.TL_peerColorCollectible) peerColor9, hvbVar);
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
                m(e97Var.C, i5, hvbVar);
                this.x = lvb.p1(0.1f, this.z);
                this.y = this.z;
            }
        } else {
            long j = e97.o1(e97Var.k).user_id;
            TLRPC.User X14 = j != 0 ? kh7.s1(i3).X1(Long.valueOf(j)) : null;
            if (!e97Var.P3() && i != 2 && X14 != null) {
                TLRPC.PeerColor peerColor10 = X14.color;
                if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(e97Var, (TLRPC.TL_peerColorCollectible) peerColor10, hvbVar);
                }
            }
            if (X14 != null) {
                i2 = bjc.f(X14);
                tlVar = tlVar2;
                this.v = bjc.g(X14);
            } else {
                tlVar = tlVar2;
                i2 = 0;
            }
            m(e97Var, i2, hvbVar);
            this.x = lvb.p1(0.1f, this.z);
            this.y = this.z;
        }
        if (e97Var.Q5()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = lvb.v0(lvb.Od, hvbVar);
        } else if (e97Var.P3() || i == 2) {
            if (i != 2 || e97Var.P3()) {
                int i6 = lvb.Rb;
                Integer y0 = lvb.y0(i6, hvbVar);
                if (y0 != null) {
                    v0 = y0.intValue();
                } else {
                    if (this.i || this.j) {
                        i6 = lvb.Sb;
                    }
                    v0 = lvb.v0(i6, hvbVar);
                }
                this.B = v0;
                this.A = v0;
                this.z = v0;
            } else {
                v0 = lvb.v0(lvb.gl, hvbVar);
                this.B = v0;
                this.A = v0;
                this.z = v0;
            }
            if (this.j) {
                this.V = true;
                this.z = lvb.p1(0.2f, v0);
                this.A = lvb.p1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = lvb.p1(0.35f, v0);
            }
            this.x = lvb.p1(b ? 0.12f : 0.1f, this.B);
            int i7 = lvb.Tb;
            this.y = lvb.v0(i7, hvbVar);
            if (e97Var.Q2() && e97Var.P3()) {
                this.x = mo2.k(lvb.v0(lvb.Oa, hvbVar), mo2.k(lvb.v0(lvb.La, hvbVar), lvb.v0(lvb.ua, hvbVar)));
                this.y = lvb.y0(i7, hvbVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = e97Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new cm(pl.M(20.0f), 13, view, false);
            if (!(view instanceof ld2) ? view.isAttachedToWindow() : ((ld2) view).O0) {
                this.t.a();
            }
        }
        cm cmVar = this.t;
        if (cmVar != null) {
            z = true;
            if (cmVar.j(this.v, true)) {
                this.c0 = false;
            }
        } else {
            z = true;
        }
        cm cmVar2 = this.u;
        if (cmVar2 != null) {
            cmVar2.j(this.w, z);
        }
        this.C = h();
        return tlVar.a(this.y, false);
    }

    public final void b() {
        ph9 ph9Var;
        if (!this.R || this.U == jwb.b) {
            return;
        }
        try {
            ph9Var = this;
        } catch (Exception e) {
            e = e;
            ph9Var = this;
        }
        try {
            ph9Var.a(null, null, null, this.T, this.S);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            ph9Var.R = false;
            ef4.g(exc, true);
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(pl.M((int) Math.floor(tla.T0 / 3.0f)), pl.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = pl.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = pl.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(pl.M((int) Math.floor(tla.T0 / 3.0f)), pl.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        vl vlVar;
        float d;
        int i;
        cm cmVar;
        b();
        if (!z2) {
            int p1 = lvb.p1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(p1);
            float[] fArr = this.e;
            if (o5f.a(fArr)) {
                float f2 = fArr[0];
                canvas.drawRoundRect(rectF, f2, f2, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        cm cmVar2 = this.t;
        if (cmVar2 != null) {
            if (!this.c0) {
                Drawable drawable = cmVar2.f[0];
                if ((drawable instanceof em) && (vlVar = ((em) drawable).k) != null && vlVar.C()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    d = this.L.d(z3);
                    if (d > 0.0f || this.r <= 0.0f) {
                    }
                    if (this.a0 == null) {
                        i = 0;
                        this.a0 = new oh9[]{new oh9(4.0f, -6.33f, 1.0f, 1.0f), new oh9(30.0f, 3.0f, 0.78f, 0.9f), new oh9(46.0f, -17.0f, 0.6f, 0.6f), new oh9(69.66f, -0.666f, 0.87f, 0.7f), new oh9(98.0f, -12.6f, 1.03f, 0.3f), new oh9(51.0f, 24.0f, 1.0f, 0.5f), new oh9(6.33f, 20.0f, 0.77f, 0.7f), new oh9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new oh9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                    } else {
                        i = 0;
                    }
                    canvas.save();
                    canvas.clipRect(rectF);
                    canvas.translate(0.0f, this.b0);
                    float max = Math.max(rectF.right - pl.M(15.0f), rectF.centerX());
                    if (z) {
                        max -= pl.M(12.0f);
                    }
                    float min = Math.min(rectF.centerY(), rectF.top + pl.M(21.0f));
                    cm cmVar3 = this.u;
                    if (cmVar3 != null) {
                        cmVar3.w = (int) (f * 255.0f);
                    }
                    this.t.k(Integer.valueOf(this.C));
                    int i2 = i;
                    while (true) {
                        oh9[] oh9VarArr = this.a0;
                        if (i2 >= oh9VarArr.length) {
                            canvas.restore();
                            return;
                        }
                        if (i2 != 0 || (cmVar = this.u) == null || this.w == 0) {
                            cmVar = this.t;
                        }
                        oh9 oh9Var = oh9VarArr[i2];
                        if (!oh9Var.e || z) {
                            cmVar.w = (int) ((cmVar == this.u ? 1.0f : 0.3f) * 255.0f * oh9Var.d * this.r);
                            float M = max - pl.M(oh9Var.a);
                            float M2 = pl.M(oh9Var.b) + min;
                            float M3 = pl.M(10.0f) * oh9Var.c * d;
                            cmVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                            cmVar.draw(canvas);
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
        int floor = (int) Math.floor(tla.T0 / (this.s ? 2.0f : 3.0f));
        float max = rectF.left + Math.max(pl.M(3.0f), pl.M(floor << 1));
        int a = this.F.a(this.z, false);
        int p1 = lvb.p1(f, a);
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
            canvas.clipRect(f4, rectF2.top, pl.M(3.0f) + f4, rectF2.bottom);
            float f5 = floor;
            canvas.drawRoundRect(rectF2, pl.M(f5), pl.M(f5), paint);
            paint.setAlpha(alpha);
            i();
            float pow = ((float) Math.pow((this.X / 240.0f) / 4.0f, 0.8500000238418579d)) * 4.0f;
            rectF2.set(rectF.left, (pl.T1(0.0f, 1.0f - j63.i.getInterpolation(p1f.a(((Math.max(pow, 0.5f) + 1.5f) % 3.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top, rectF.left + pl.M(6.0f), (pl.T1(1.0f, 1.0f - j63.g.getInterpolation(p1f.a((((pow + 1.5f) % 3.5f) - 1.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top);
            canvas.drawRoundRect(rectF2, pl.M(4.0f), pl.M(4.0f), paint);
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
            canvas.clipRect(f6, rectF2.top, pl.M(3.0f) + f6, rectF2.bottom);
            float f7 = floor;
            canvas.drawRoundRect(rectF2, pl.M(f7), pl.M(f7), paint);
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
            M = pl.M(18.99f);
            i = height2 % M;
            if (i != 0) {
            }
            i2 = 0;
        } else {
            f2 = 12.66f;
            height = rectF.height();
            int height3 = (int) rectF.height();
            M = pl.M(12.66f);
            i = height3 % M;
            if (i != 0) {
            }
            i2 = 0;
        }
        float e = ((((this.N.e(false, this.q * 425) + this.Y) + (this.V ? 100 : 0)) / 1000.0f) * pl.M(30.0f)) % (height - i2);
        int a2 = this.G.a(this.A, false);
        int a3 = this.H.a(this.B, false);
        int p12 = lvb.p1(f, a);
        int k = mo2.k(lvb.p1(d2 * f, a2), p12);
        int k2 = this.j ? mo2.k(lvb.p1(f * d3, a3), p12) : 0;
        int round = Math.round(pl.O(6.33f));
        int max2 = Math.max(1, pl.M(3.0f));
        int M2 = this.j ? pl.M(18.99f) : pl.M(f2);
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
        paint2.setAlpha(rt7.d4);
        rectF2.set(0.0f, 0.0f, f3 - rectF.left, rectF.bottom - rectF.top);
        float f8 = rectF2.left;
        canvas.clipRect(f8, rectF2.top, pl.M(3.0f) + f8, rectF2.bottom);
        float f9 = floor;
        canvas.drawRoundRect(rectF2, pl.M(f9), pl.M(f9), paint2);
        canvas.restore();
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        gf6 gf6Var;
        float max = Math.max(pl.M((int) Math.floor(tla.T0 / 3.0f)), pl.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = pl.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = pl.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(pl.M((int) Math.floor(tla.T0 / 3.0f)), pl.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((gf6Var = this.h) == null || !gf6Var.d())) {
            gf6 gf6Var2 = this.h;
            if (gf6Var2 != null) {
                gf6Var2.b = -1L;
                return;
            }
            return;
        }
        gf6 gf6Var3 = this.h;
        if (gf6Var3 == null) {
            gf6Var3 = new gf6();
            this.h = gf6Var3;
            gf6Var3.D = true;
            gf6Var3.t = 3.5f;
            gf6Var3.u = 0.5f;
        }
        gf6Var3.g(lvb.p1(0.1f, this.z), lvb.p1(0.3f, this.z), lvb.p1(0.3f, this.z), lvb.p1(1.25f, this.z));
        this.h.e(rectF);
        this.h.i(fArr);
        this.h.x.setStrokeWidth(pl.M(1.0f));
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
        cm cmVar = this.t;
        if (cmVar != null) {
            cmVar.d.e(true, 1.0f);
        }
    }

    public final int l(e97 e97Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, hvb hvbVar) {
        boolean b = hvbVar != null ? hvbVar.b() : lvb.I.o();
        int i = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
        ArrayList<Integer> arrayList = (!b || (tL_peerColorCollectible.flags & 2) == 0) ? tL_peerColorCollectible.colors : tL_peerColorCollectible.dark_colors;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        if (this.Q != tL_peerColorCollectible.collectible_id) {
            int f1 = e97Var != null ? e97Var.f1() : 0;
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
        this.x = lvb.p1(0.1f, i2);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        View view = this.D;
        if (j != 0 && this.t == null && view != null) {
            this.t = new cm(pl.M(20.0f), 13, view, false);
            if (!(view instanceof ld2) ? view.isAttachedToWindow() : ((ld2) view).O0) {
                this.t.a();
            }
        }
        cm cmVar = this.t;
        if (cmVar != null && cmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new cm(pl.M(20.0f), 13, view, false);
            if (!(view instanceof ld2) ? view.isAttachedToWindow() : ((ld2) view).O0) {
                this.u.a();
            }
        }
        cm cmVar2 = this.u;
        if (cmVar2 != null) {
            cmVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(e97 e97Var, int i, hvb hvbVar) {
        if (hvbVar != null) {
            hvbVar.b();
        } else {
            lvb.h1();
        }
        if (this.P != i) {
            int f1 = e97Var != null ? e97Var.f1() : 0;
            if (f1 == this.O) {
                this.q++;
            }
            this.Q = 0L;
            this.P = i;
            this.O = f1;
        }
        if (i < 7) {
            int v0 = lvb.v0(lvb.r8[i], hvbVar);
            this.B = v0;
            this.A = v0;
            this.z = v0;
            this.j = false;
            this.i = false;
            return;
        }
        bh7 bh7Var = kh7.s1(e97Var != null ? e97Var.K1 : nic.t0).H3;
        ah7 d = bh7Var != null ? bh7Var.d(i) : null;
        if (d == null) {
            int v02 = lvb.v0((e97Var == null || !e97Var.P3()) ? lvb.Ld : lvb.Rb, hvbVar);
            this.B = v02;
            this.A = v02;
            this.z = v02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = d.e(0, hvbVar);
        this.A = d.e(1, hvbVar);
        int e = d.e(2, hvbVar);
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

    public final int n(hvb hvbVar) {
        View view;
        this.R = false;
        int i = lvb.q7;
        this.y = lvb.v0(i, hvbVar);
        this.z = lvb.v0(i, hvbVar);
        this.i = false;
        this.j = false;
        this.x = lvb.p1(0.1f, lvb.v0(i, hvbVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new cm(pl.M(20.0f), 13, view, false);
            if (!(view instanceof ld2) ? view.isAttachedToWindow() : ((ld2) view).O0) {
                this.t.a();
            }
        }
        cm cmVar = this.t;
        if (cmVar != null && cmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        gf6 gf6Var;
        boolean z2 = this.W;
        if (z) {
            if (!z2 && (gf6Var = this.h) != null) {
                gf6Var.c = -1L;
                gf6Var.b = -1L;
            }
        } else if (z2) {
            this.X = 0.0f;
            gf6 gf6Var2 = this.h;
            if (gf6Var2 != null) {
                gf6Var2.a();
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
        this.x = lvb.p1(z ? 0.12f : 0.1f, i);
        this.C = i;
    }
}
