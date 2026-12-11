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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ui9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final em E;
    public final em F;
    public final em G;
    public final em H;
    public final em I;
    public final fn J;
    public final fn K;
    public final fn L;
    public final fn M;
    public final fn N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public ewb T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public ti9[] a0;
    public float b0;
    public boolean c0;
    public pg6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public nm t;
    public nm u;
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

    public ui9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new hd(this, (byte) 14));
        }
        r63 r63Var = r63.h;
        this.E = new em(view, 400L, r63Var, 0);
        this.F = new em(view, 400L, r63Var, 0);
        this.G = new em(view, 400L, r63Var, 0);
        this.H = new em(view, 400L, r63Var, 0);
        this.I = new em(view, 400L, r63Var, 0);
        this.J = new fn(view, 0L, 400L, r63Var);
        this.K = new fn(view, 0L, 400L, r63Var);
        this.L = new fn(view, 0L, 440L, r63Var);
        this.M = new fn(view, 0L, 320L, r63Var);
        this.N = new fn(view, 0L, 320L, r63Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(ca7 ca7Var, TLRPC.User user, TLRPC.Chat chat, ewb ewbVar, int i) {
        em emVar;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        ca7 ca7Var2;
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
        TLRPC.Message message4;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.User user2 = user;
        this.R = false;
        boolean b = ewbVar != null ? ewbVar.b() : jwb.I.o();
        if (ca7Var != null && !ca7Var.P3() && i != 2 && (tL_peerColorCollectible = ca7Var.g1) != null) {
            return l(ca7Var, tL_peerColorCollectible, ewbVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        this.s = ca7Var != null && ca7Var.r4();
        em emVar2 = this.I;
        if (ca7Var == null) {
            this.R = true;
            this.S = i;
            this.T = ewbVar;
            this.U = hxb.b;
            this.j = false;
            this.i = false;
            int w02 = jwb.w0(jwb.Ld, ewbVar);
            this.B = w02;
            this.A = w02;
            this.z = w02;
            this.x = jwb.r1(b ? 0.12f : 0.1f, w02);
            this.C = h();
            int w03 = jwb.w0(jwb.Nd, ewbVar);
            this.y = w03;
            return emVar2.a(w03, false);
        }
        int i3 = ca7Var.K1;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        if (i != 4 || (message4 = ca7Var.k) == null || ca7.o1(message4) == null || !(ca7.o1(ca7Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            emVar = emVar2;
            if (i != 0 && (ca7Var.e1 >= 0 || (ca7Var.k != null && (((ca7Var.q3() || fi3.B(ca7.B0(ca7Var.k))) && user2 != null) || ((ca7Var.o3() && chat != null) || (((message3 = ca7Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (ca7Var.r4() && (peerColor2 = ca7Var.Z0) != null && peerColor2.color != -1))))))) {
                int i4 = ca7Var.e1;
                if (i4 < 0) {
                    if (!ca7Var.r4() || (peerColor = ca7Var.Z0) == null || (f = peerColor.color) == -1) {
                        TLRPC.Message message5 = ca7Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = fi3.n(peer);
                            if (n < 0) {
                                TLRPC.Chat M0 = li7.s1(i3).M0(Long.valueOf(-n));
                                if (!ca7Var.P3() && i != 2 && M0 != null) {
                                    TLRPC.PeerColor peerColor3 = M0.color;
                                    if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(ca7Var, (TLRPC.TL_peerColorCollectible) peerColor3, ewbVar);
                                    }
                                }
                                f = M0 != null ? ve2.F(M0) : 5;
                                if (i == 3) {
                                    this.v = ve2.G(M0);
                                }
                            } else {
                                TLRPC.User X1 = li7.s1(i3).X1(Long.valueOf(n));
                                if (!ca7Var.P3() && i != 2 && X1 != null) {
                                    TLRPC.PeerColor peerColor4 = X1.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(ca7Var, (TLRPC.TL_peerColorCollectible) peerColor4, ewbVar);
                                    }
                                }
                                f = X1 != null ? rjc.f(X1) : 5;
                                if (i == 3) {
                                    this.v = rjc.g(X1);
                                }
                            }
                        } else if (fi3.B(ca7.B0(message5)) && user2 != null) {
                            TLRPC.User f2 = ca7Var.P3() ? djc.h(i3).f() : user2;
                            if (f2 != null) {
                                user2 = f2;
                            }
                            if (!ca7Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor5 = user2.color;
                                if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(ca7Var, (TLRPC.TL_peerColorCollectible) peerColor5, ewbVar);
                                }
                            }
                            i4 = rjc.f(user2);
                            if (i == 3) {
                                this.v = rjc.g(user2);
                            }
                        } else if (ca7Var.q3() && user2 != null) {
                            if (!ca7Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user2.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(ca7Var, (TLRPC.TL_peerColorCollectible) peerColor6, ewbVar);
                                }
                            }
                            i4 = rjc.f(user2);
                            if (i == 3) {
                                this.v = rjc.g(user2);
                            }
                        } else if (!ca7Var.o3() || chat == null) {
                            i4 = 0;
                        } else {
                            if (!ca7Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor7 = chat.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(ca7Var, (TLRPC.TL_peerColorCollectible) peerColor7, ewbVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long a1 = ca7Var.a1();
                                if (a1 >= 0) {
                                    TLRPC.User X12 = li7.s1(i3).X1(Long.valueOf(a1));
                                    F = rjc.f(X12);
                                    if (i == 3) {
                                        this.v = rjc.g(X12);
                                    }
                                } else {
                                    TLRPC.Chat M02 = li7.s1(i3).M0(Long.valueOf(-a1));
                                    F = ve2.F(M02);
                                    if (i == 3) {
                                        this.v = ve2.G(M02);
                                    }
                                }
                                i4 = F;
                            } else {
                                i4 = ve2.F(chat);
                                if (i == 3) {
                                    this.v = ve2.G(chat);
                                }
                            }
                        }
                    } else if (i == 3) {
                        this.v = peerColor.background_emoji_id;
                    }
                    i4 = f;
                }
                m(ca7Var, i4, ewbVar);
                this.x = jwb.r1(0.1f, this.z);
                this.y = this.z;
            } else if (i != 0 || (ca7Var.e1 < 0 && ((message = ca7Var.k) == null || ca7Var.C == null || (messageReplyHeader = message.reply_to) == null || (!((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) || (message2 = (ca7Var2 = ca7Var.C).k) == null || message2.from_id == null || !(ca7Var2.q3() || fi3.B(ca7.B0(ca7Var.k)) || ca7Var.C.o3()))))) {
                this.i = false;
                this.j = false;
                int w04 = jwb.w0(jwb.Ld, ewbVar);
                this.B = w04;
                this.A = w04;
                this.z = w04;
                this.x = jwb.r1(0.1f, w04);
                this.y = jwb.w0(jwb.Nd, ewbVar);
            } else {
                int i5 = ca7Var.e1;
                if (i5 < 0) {
                    boolean B = fi3.B(ca7.B0(ca7Var.C.k));
                    ca7 ca7Var3 = ca7Var.C;
                    if (B) {
                        if (ca7Var3.P3()) {
                            user2 = djc.h(ca7Var.C.K1).f();
                        }
                        if (user2 != null) {
                            i5 = rjc.f(user2);
                            this.v = rjc.g(user2);
                        }
                        i5 = 0;
                    } else if (ca7Var3.q3()) {
                        TLRPC.User X13 = li7.s1(i3).X1(Long.valueOf(ca7Var.C.k.from_id.user_id));
                        if (!ca7Var.P3() && i != 2 && X13 != null) {
                            TLRPC.PeerColor peerColor8 = X13.color;
                            if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(ca7Var, (TLRPC.TL_peerColorCollectible) peerColor8, ewbVar);
                            }
                        }
                        if (X13 != null) {
                            TLRPC.PeerColor peerColor9 = X13.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor9;
                            }
                        }
                        if (X13 != null) {
                            i5 = rjc.f(X13);
                            this.v = rjc.g(X13);
                        }
                        i5 = 0;
                    } else {
                        if (ca7Var.C.o3()) {
                            TLRPC.Chat M03 = li7.s1(i3).M0(Long.valueOf(ca7Var.C.k.from_id.channel_id));
                            if (!ca7Var.P3() && i != 2 && M03 != null) {
                                TLRPC.PeerColor peerColor10 = M03.color;
                                if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(ca7Var, (TLRPC.TL_peerColorCollectible) peerColor10, ewbVar);
                                }
                            }
                            if (M03 != null) {
                                TLRPC.PeerColor peerColor11 = M03.color;
                                if (peerColor11 instanceof TLRPC.TL_peerColorCollectible) {
                                    tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor11;
                                }
                            }
                            if (M03 != null) {
                                i5 = ve2.F(M03);
                                this.v = ve2.G(M03);
                            }
                        }
                        i5 = 0;
                    }
                }
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = tL_peerColorCollectible2;
                m(ca7Var.C, i5, ewbVar);
                if (tL_peerColorCollectible3 != null) {
                    ArrayList<Integer> arrayList = (!b || (tL_peerColorCollectible3.flags & 2) == 0) ? tL_peerColorCollectible3.colors : tL_peerColorCollectible3.dark_colors;
                    this.i = arrayList != null && arrayList.size() >= 2;
                    this.j = arrayList != null && arrayList.size() >= 3;
                    this.v = tL_peerColorCollectible3.background_emoji_id;
                    this.w = tL_peerColorCollectible3.gift_emoji_id;
                }
                this.x = jwb.r1(0.1f, this.z);
                this.y = this.z;
            }
        } else {
            long j = ca7.o1(ca7Var.k).user_id;
            TLRPC.User X14 = j != 0 ? li7.s1(i3).X1(Long.valueOf(j)) : null;
            if (!ca7Var.P3() && i != 2 && X14 != null) {
                TLRPC.PeerColor peerColor12 = X14.color;
                if (peerColor12 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(ca7Var, (TLRPC.TL_peerColorCollectible) peerColor12, ewbVar);
                }
            }
            if (X14 != null) {
                i2 = rjc.f(X14);
                emVar = emVar2;
                this.v = rjc.g(X14);
            } else {
                emVar = emVar2;
                i2 = 0;
            }
            m(ca7Var, i2, ewbVar);
            this.x = jwb.r1(0.1f, this.z);
            this.y = this.z;
        }
        if (ca7Var.R5()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = jwb.w0(jwb.Od, ewbVar);
        } else if (ca7Var.P3() || i == 2) {
            if (i != 2 || ca7Var.P3()) {
                int i6 = jwb.Rb;
                Integer z0 = jwb.z0(i6, ewbVar);
                if (z0 != null) {
                    w0 = z0.intValue();
                } else {
                    if (this.i || this.j) {
                        i6 = jwb.Sb;
                    }
                    w0 = jwb.w0(i6, ewbVar);
                }
                this.B = w0;
                this.A = w0;
                this.z = w0;
            } else {
                w0 = jwb.w0(jwb.el, ewbVar);
                this.B = w0;
                this.A = w0;
                this.z = w0;
            }
            if (this.j) {
                this.V = true;
                this.z = jwb.r1(0.2f, w0);
                this.A = jwb.r1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = jwb.r1(0.35f, w0);
            }
            this.x = jwb.r1(b ? 0.12f : 0.1f, this.B);
            int i7 = jwb.Tb;
            this.y = jwb.w0(i7, ewbVar);
            if (ca7Var.Q2() && ca7Var.P3()) {
                this.x = vo2.k(jwb.w0(jwb.Oa, ewbVar), vo2.k(jwb.w0(jwb.La, ewbVar), jwb.w0(jwb.ua, ewbVar)));
                this.y = jwb.z0(i7, ewbVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = ca7Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        long j3 = this.v;
        View view = this.D;
        if (j3 != 0 && this.t == null && view != null) {
            this.t = new nm(am.M(20.0f), 13, view, false);
            if (!(view instanceof td2) ? view.isAttachedToWindow() : ((td2) view).N0) {
                this.t.a();
            }
        }
        nm nmVar = this.t;
        if (nmVar != null && nmVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new nm(am.M(20.0f), 13, view, false);
            if (!(view instanceof td2) ? view.isAttachedToWindow() : ((td2) view).N0) {
                this.u.a();
            }
        }
        nm nmVar2 = this.u;
        if (nmVar2 != null) {
            nmVar2.j(this.w, true);
        }
        this.C = h();
        return emVar.a(this.y, false);
    }

    public final void b() {
        ui9 ui9Var;
        if (!this.R || this.U == hxb.b) {
            return;
        }
        try {
            ui9Var = this;
        } catch (Exception e) {
            e = e;
            ui9Var = this;
        }
        try {
            ui9Var.a(null, null, null, this.T, this.S);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            ui9Var.R = false;
            lf4.g(exc, true);
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(am.M((int) Math.floor(uma.T0 / 3.0f)), am.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = am.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = am.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(am.M((int) Math.floor(uma.T0 / 3.0f)), am.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        gm gmVar;
        float d;
        int i;
        nm nmVar;
        b();
        if (!z2) {
            int r1 = jwb.r1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(r1);
            float[] fArr = this.e;
            if (e6f.a(fArr)) {
                float f2 = fArr[0];
                canvas.drawRoundRect(rectF, f2, f2, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        nm nmVar2 = this.t;
        if (nmVar2 != null) {
            if (!this.c0) {
                Drawable drawable = nmVar2.f[0];
                if ((drawable instanceof pm) && (gmVar = ((pm) drawable).k) != null && gmVar.C()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    d = this.L.d(z3);
                    if (d > 0.0f || this.r <= 0.0f) {
                    }
                    if (this.a0 == null) {
                        i = 0;
                        this.a0 = new ti9[]{new ti9(4.0f, -6.33f, 1.0f, 1.0f), new ti9(30.0f, 3.0f, 0.78f, 0.9f), new ti9(46.0f, -17.0f, 0.6f, 0.6f), new ti9(69.66f, -0.666f, 0.87f, 0.7f), new ti9(98.0f, -12.6f, 1.03f, 0.3f), new ti9(51.0f, 24.0f, 1.0f, 0.5f), new ti9(6.33f, 20.0f, 0.77f, 0.7f), new ti9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new ti9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                    } else {
                        i = 0;
                    }
                    canvas.save();
                    canvas.clipRect(rectF);
                    canvas.translate(0.0f, this.b0);
                    float max = Math.max(rectF.right - am.M(15.0f), rectF.centerX());
                    if (z) {
                        max -= am.M(12.0f);
                    }
                    float min = Math.min(rectF.centerY(), rectF.top + am.M(21.0f));
                    nm nmVar3 = this.u;
                    if (nmVar3 != null) {
                        nmVar3.w = (int) (f * 255.0f);
                    }
                    this.t.k(Integer.valueOf(this.C));
                    int i2 = i;
                    while (true) {
                        ti9[] ti9VarArr = this.a0;
                        if (i2 >= ti9VarArr.length) {
                            canvas.restore();
                            return;
                        }
                        if (i2 != 0 || (nmVar = this.u) == null || this.w == 0) {
                            nmVar = this.t;
                        }
                        ti9 ti9Var = ti9VarArr[i2];
                        if (!ti9Var.e || z) {
                            nmVar.w = (int) ((nmVar == this.u ? 1.0f : 0.3f) * 255.0f * ti9Var.d * this.r);
                            float M = max - am.M(ti9Var.a);
                            float M2 = am.M(ti9Var.b) + min;
                            float M3 = am.M(10.0f) * ti9Var.c * d;
                            nmVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                            nmVar.draw(canvas);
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
        int floor = (int) Math.floor(uma.T0 / (this.s ? 2.0f : 3.0f));
        float max = rectF.left + Math.max(am.M(3.0f), am.M(floor << 1));
        int a = this.F.a(this.z, false);
        int r1 = jwb.r1(f, a);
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
            canvas.clipRect(f4, rectF2.top, am.M(3.0f) + f4, rectF2.bottom);
            float f5 = floor;
            canvas.drawRoundRect(rectF2, am.M(f5), am.M(f5), paint);
            paint.setAlpha(alpha);
            i();
            float pow = ((float) Math.pow((this.X / 240.0f) / 4.0f, 0.8500000238418579d)) * 4.0f;
            rectF2.set(rectF.left, (am.U1(0.0f, 1.0f - r63.i.getInterpolation(i2f.a(((Math.max(pow, 0.5f) + 1.5f) % 3.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top, rectF.left + am.M(6.0f), (am.U1(1.0f, 1.0f - r63.g.getInterpolation(i2f.a((((pow + 1.5f) % 3.5f) - 1.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top);
            canvas.drawRoundRect(rectF2, am.M(4.0f), am.M(4.0f), paint);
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
            canvas.clipRect(f6, rectF2.top, am.M(3.0f) + f6, rectF2.bottom);
            float f7 = floor;
            canvas.drawRoundRect(rectF2, am.M(f7), am.M(f7), paint);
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
            M = am.M(18.99f);
            i = height2 % M;
            if (i != 0) {
            }
            i2 = 0;
        } else {
            f2 = 12.66f;
            height = rectF.height();
            int height3 = (int) rectF.height();
            M = am.M(12.66f);
            i = height3 % M;
            if (i != 0) {
            }
            i2 = 0;
        }
        float e = ((((this.N.e(false, this.q * 425) + this.Y) + (this.V ? 100 : 0)) / 1000.0f) * am.M(30.0f)) % (height - i2);
        int a2 = this.G.a(this.A, false);
        int a3 = this.H.a(this.B, false);
        int r12 = jwb.r1(f, a);
        int k = vo2.k(jwb.r1(d2 * f, a2), r12);
        int k2 = this.j ? vo2.k(jwb.r1(f * d3, a3), r12) : 0;
        int round = Math.round(am.O(6.33f));
        int max2 = Math.max(1, am.M(3.0f));
        int M2 = this.j ? am.M(18.99f) : am.M(f2);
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
        paint2.setAlpha(ru7.d4);
        rectF2.set(0.0f, 0.0f, f3 - rectF.left, rectF.bottom - rectF.top);
        float f8 = rectF2.left;
        canvas.clipRect(f8, rectF2.top, am.M(3.0f) + f8, rectF2.bottom);
        float f9 = floor;
        canvas.drawRoundRect(rectF2, am.M(f9), am.M(f9), paint2);
        canvas.restore();
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        pg6 pg6Var;
        float max = Math.max(am.M((int) Math.floor(uma.T0 / 3.0f)), am.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = am.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = am.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(am.M((int) Math.floor(uma.T0 / 3.0f)), am.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((pg6Var = this.h) == null || !pg6Var.d())) {
            pg6 pg6Var2 = this.h;
            if (pg6Var2 != null) {
                pg6Var2.b = -1L;
                return;
            }
            return;
        }
        pg6 pg6Var3 = this.h;
        if (pg6Var3 == null) {
            pg6Var3 = new pg6();
            this.h = pg6Var3;
            pg6Var3.D = true;
            pg6Var3.t = 3.5f;
            pg6Var3.u = 0.5f;
        }
        pg6Var3.g(jwb.r1(0.1f, this.z), jwb.r1(0.3f, this.z), jwb.r1(0.3f, this.z), jwb.r1(1.25f, this.z));
        this.h.e(rectF);
        this.h.i(fArr);
        this.h.x.setStrokeWidth(am.M(1.0f));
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
        nm nmVar = this.t;
        if (nmVar != null) {
            nmVar.d.e(true, 1.0f);
        }
    }

    public final int l(ca7 ca7Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, ewb ewbVar) {
        boolean b = ewbVar != null ? ewbVar.b() : jwb.I.o();
        int i = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
        ArrayList<Integer> arrayList = (!b || (tL_peerColorCollectible.flags & 2) == 0) ? tL_peerColorCollectible.colors : tL_peerColorCollectible.dark_colors;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        if (this.Q != tL_peerColorCollectible.collectible_id) {
            int f1 = ca7Var != null ? ca7Var.f1() : 0;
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
        this.x = jwb.r1(0.1f, i2);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        View view = this.D;
        if (j != 0 && this.t == null && view != null) {
            this.t = new nm(am.M(20.0f), 13, view, false);
            if (!(view instanceof td2) ? view.isAttachedToWindow() : ((td2) view).N0) {
                this.t.a();
            }
        }
        nm nmVar = this.t;
        if (nmVar != null && nmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new nm(am.M(20.0f), 13, view, false);
            if (!(view instanceof td2) ? view.isAttachedToWindow() : ((td2) view).N0) {
                this.u.a();
            }
        }
        nm nmVar2 = this.u;
        if (nmVar2 != null) {
            nmVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(ca7 ca7Var, int i, ewb ewbVar) {
        if (ewbVar != null) {
            ewbVar.b();
        } else {
            jwb.j1();
        }
        if (this.P != i) {
            int f1 = ca7Var != null ? ca7Var.f1() : 0;
            if (f1 == this.O) {
                this.q++;
            }
            this.Q = 0L;
            this.P = i;
            this.O = f1;
        }
        if (i < 7) {
            int w0 = jwb.w0(jwb.r8[i], ewbVar);
            this.B = w0;
            this.A = w0;
            this.z = w0;
            this.j = false;
            this.i = false;
            return;
        }
        bi7 bi7Var = li7.s1(ca7Var != null ? ca7Var.K1 : djc.t0).H3;
        ai7 d = bi7Var != null ? bi7Var.d(i) : null;
        if (d == null) {
            int w02 = jwb.w0((ca7Var == null || !ca7Var.P3()) ? jwb.Ld : jwb.Rb, ewbVar);
            this.B = w02;
            this.A = w02;
            this.z = w02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = d.e(0, ewbVar);
        this.A = d.e(1, ewbVar);
        int e = d.e(2, ewbVar);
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

    public final int n(ewb ewbVar) {
        View view;
        this.R = false;
        int i = jwb.q7;
        this.y = jwb.w0(i, ewbVar);
        this.z = jwb.w0(i, ewbVar);
        this.i = false;
        this.j = false;
        this.x = jwb.r1(0.1f, jwb.w0(i, ewbVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new nm(am.M(20.0f), 13, view, false);
            if (!(view instanceof td2) ? view.isAttachedToWindow() : ((td2) view).N0) {
                this.t.a();
            }
        }
        nm nmVar = this.t;
        if (nmVar != null && nmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        pg6 pg6Var;
        boolean z2 = this.W;
        if (z) {
            if (!z2 && (pg6Var = this.h) != null) {
                pg6Var.c = -1L;
                pg6Var.b = -1L;
            }
        } else if (z2) {
            this.X = 0.0f;
            pg6 pg6Var2 = this.h;
            if (pg6Var2 != null) {
                pg6Var2.a();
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
        this.x = jwb.r1(z ? 0.12f : 0.1f, i);
        this.C = i;
    }
}
