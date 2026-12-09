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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dj9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final fm E;
    public final fm F;
    public final fm G;
    public final fm H;
    public final fm I;
    public final gn J;
    public final gn K;
    public final gn L;
    public final gn M;
    public final gn N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public iwb T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public cj9[] a0;
    public float b0;
    public boolean c0;
    public qg6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public om t;
    public om u;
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

    public dj9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new id(this, (byte) 14));
        }
        t63 t63Var = t63.h;
        this.E = new fm(view, 400L, t63Var, 0);
        this.F = new fm(view, 400L, t63Var, 0);
        this.G = new fm(view, 400L, t63Var, 0);
        this.H = new fm(view, 400L, t63Var, 0);
        this.I = new fm(view, 400L, t63Var, 0);
        this.J = new gn(view, 0L, 400L, t63Var);
        this.K = new gn(view, 0L, 400L, t63Var);
        this.L = new gn(view, 0L, 440L, t63Var);
        this.M = new gn(view, 0L, 320L, t63Var);
        this.N = new gn(view, 0L, 320L, t63Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(pa7 pa7Var, TLRPC.User user, TLRPC.Chat chat, iwb iwbVar, int i) {
        fm fmVar;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        pa7 pa7Var2;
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
        boolean b = iwbVar != null ? iwbVar.b() : nwb.I.o();
        if (pa7Var != null && !pa7Var.P3() && i != 2 && (tL_peerColorCollectible = pa7Var.g1) != null) {
            return l(pa7Var, tL_peerColorCollectible, iwbVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        this.s = pa7Var != null && pa7Var.r4();
        fm fmVar2 = this.I;
        if (pa7Var == null) {
            this.R = true;
            this.S = i;
            this.T = iwbVar;
            this.U = lxb.b;
            this.j = false;
            this.i = false;
            int w02 = nwb.w0(nwb.Ld, iwbVar);
            this.B = w02;
            this.A = w02;
            this.z = w02;
            this.x = nwb.r1(b ? 0.12f : 0.1f, w02);
            this.C = h();
            int w03 = nwb.w0(nwb.Nd, iwbVar);
            this.y = w03;
            return fmVar2.a(w03, false);
        }
        int i3 = pa7Var.K1;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        if (i != 4 || (message4 = pa7Var.k) == null || pa7.o1(message4) == null || !(pa7.o1(pa7Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            fmVar = fmVar2;
            if (i != 0 && (pa7Var.e1 >= 0 || (pa7Var.k != null && (((pa7Var.q3() || gi3.B(pa7.B0(pa7Var.k))) && user2 != null) || ((pa7Var.o3() && chat != null) || (((message3 = pa7Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (pa7Var.r4() && (peerColor2 = pa7Var.Z0) != null && peerColor2.color != -1))))))) {
                int i4 = pa7Var.e1;
                if (i4 < 0) {
                    if (!pa7Var.r4() || (peerColor = pa7Var.Z0) == null || (f = peerColor.color) == -1) {
                        TLRPC.Message message5 = pa7Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = gi3.n(peer);
                            if (n < 0) {
                                TLRPC.Chat M0 = xi7.s1(i3).M0(Long.valueOf(-n));
                                if (!pa7Var.P3() && i != 2 && M0 != null) {
                                    TLRPC.PeerColor peerColor3 = M0.color;
                                    if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(pa7Var, (TLRPC.TL_peerColorCollectible) peerColor3, iwbVar);
                                    }
                                }
                                f = M0 != null ? we2.F(M0) : 5;
                                if (i == 3) {
                                    this.v = we2.G(M0);
                                }
                            } else {
                                TLRPC.User X1 = xi7.s1(i3).X1(Long.valueOf(n));
                                if (!pa7Var.P3() && i != 2 && X1 != null) {
                                    TLRPC.PeerColor peerColor4 = X1.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(pa7Var, (TLRPC.TL_peerColorCollectible) peerColor4, iwbVar);
                                    }
                                }
                                f = X1 != null ? bkc.f(X1) : 5;
                                if (i == 3) {
                                    this.v = bkc.g(X1);
                                }
                            }
                        } else if (gi3.B(pa7.B0(message5)) && user2 != null) {
                            TLRPC.User f2 = pa7Var.P3() ? njc.h(i3).f() : user2;
                            if (f2 != null) {
                                user2 = f2;
                            }
                            if (!pa7Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor5 = user2.color;
                                if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(pa7Var, (TLRPC.TL_peerColorCollectible) peerColor5, iwbVar);
                                }
                            }
                            i4 = bkc.f(user2);
                            if (i == 3) {
                                this.v = bkc.g(user2);
                            }
                        } else if (pa7Var.q3() && user2 != null) {
                            if (!pa7Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user2.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(pa7Var, (TLRPC.TL_peerColorCollectible) peerColor6, iwbVar);
                                }
                            }
                            i4 = bkc.f(user2);
                            if (i == 3) {
                                this.v = bkc.g(user2);
                            }
                        } else if (!pa7Var.o3() || chat == null) {
                            i4 = 0;
                        } else {
                            if (!pa7Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor7 = chat.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(pa7Var, (TLRPC.TL_peerColorCollectible) peerColor7, iwbVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long a1 = pa7Var.a1();
                                if (a1 >= 0) {
                                    TLRPC.User X12 = xi7.s1(i3).X1(Long.valueOf(a1));
                                    F = bkc.f(X12);
                                    if (i == 3) {
                                        this.v = bkc.g(X12);
                                    }
                                } else {
                                    TLRPC.Chat M02 = xi7.s1(i3).M0(Long.valueOf(-a1));
                                    F = we2.F(M02);
                                    if (i == 3) {
                                        this.v = we2.G(M02);
                                    }
                                }
                                i4 = F;
                            } else {
                                i4 = we2.F(chat);
                                if (i == 3) {
                                    this.v = we2.G(chat);
                                }
                            }
                        }
                    } else if (i == 3) {
                        this.v = peerColor.background_emoji_id;
                    }
                    i4 = f;
                }
                m(pa7Var, i4, iwbVar);
                this.x = nwb.r1(0.1f, this.z);
                this.y = this.z;
            } else if (i != 0 || (pa7Var.e1 < 0 && ((message = pa7Var.k) == null || pa7Var.C == null || (messageReplyHeader = message.reply_to) == null || (!((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) || (message2 = (pa7Var2 = pa7Var.C).k) == null || message2.from_id == null || !(pa7Var2.q3() || gi3.B(pa7.B0(pa7Var.k)) || pa7Var.C.o3()))))) {
                this.i = false;
                this.j = false;
                int w04 = nwb.w0(nwb.Ld, iwbVar);
                this.B = w04;
                this.A = w04;
                this.z = w04;
                this.x = nwb.r1(0.1f, w04);
                this.y = nwb.w0(nwb.Nd, iwbVar);
            } else {
                int i5 = pa7Var.e1;
                if (i5 < 0) {
                    boolean B = gi3.B(pa7.B0(pa7Var.C.k));
                    pa7 pa7Var3 = pa7Var.C;
                    if (B) {
                        if (pa7Var3.P3()) {
                            user2 = njc.h(pa7Var.C.K1).f();
                        }
                        if (user2 != null) {
                            i5 = bkc.f(user2);
                            this.v = bkc.g(user2);
                        }
                        i5 = 0;
                    } else if (pa7Var3.q3()) {
                        TLRPC.User X13 = xi7.s1(i3).X1(Long.valueOf(pa7Var.C.k.from_id.user_id));
                        if (!pa7Var.P3() && i != 2 && X13 != null) {
                            TLRPC.PeerColor peerColor8 = X13.color;
                            if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(pa7Var, (TLRPC.TL_peerColorCollectible) peerColor8, iwbVar);
                            }
                        }
                        if (X13 != null) {
                            TLRPC.PeerColor peerColor9 = X13.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor9;
                            }
                        }
                        if (X13 != null) {
                            i5 = bkc.f(X13);
                            this.v = bkc.g(X13);
                        }
                        i5 = 0;
                    } else {
                        if (pa7Var.C.o3()) {
                            TLRPC.Chat M03 = xi7.s1(i3).M0(Long.valueOf(pa7Var.C.k.from_id.channel_id));
                            if (!pa7Var.P3() && i != 2 && M03 != null) {
                                TLRPC.PeerColor peerColor10 = M03.color;
                                if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(pa7Var, (TLRPC.TL_peerColorCollectible) peerColor10, iwbVar);
                                }
                            }
                            if (M03 != null) {
                                TLRPC.PeerColor peerColor11 = M03.color;
                                if (peerColor11 instanceof TLRPC.TL_peerColorCollectible) {
                                    tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor11;
                                }
                            }
                            if (M03 != null) {
                                i5 = we2.F(M03);
                                this.v = we2.G(M03);
                            }
                        }
                        i5 = 0;
                    }
                }
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = tL_peerColorCollectible2;
                m(pa7Var.C, i5, iwbVar);
                if (tL_peerColorCollectible3 != null) {
                    ArrayList<Integer> arrayList = (!b || (tL_peerColorCollectible3.flags & 2) == 0) ? tL_peerColorCollectible3.colors : tL_peerColorCollectible3.dark_colors;
                    this.i = arrayList != null && arrayList.size() >= 2;
                    this.j = arrayList != null && arrayList.size() >= 3;
                    this.v = tL_peerColorCollectible3.background_emoji_id;
                    this.w = tL_peerColorCollectible3.gift_emoji_id;
                }
                this.x = nwb.r1(0.1f, this.z);
                this.y = this.z;
            }
        } else {
            long j = pa7.o1(pa7Var.k).user_id;
            TLRPC.User X14 = j != 0 ? xi7.s1(i3).X1(Long.valueOf(j)) : null;
            if (!pa7Var.P3() && i != 2 && X14 != null) {
                TLRPC.PeerColor peerColor12 = X14.color;
                if (peerColor12 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(pa7Var, (TLRPC.TL_peerColorCollectible) peerColor12, iwbVar);
                }
            }
            if (X14 != null) {
                i2 = bkc.f(X14);
                fmVar = fmVar2;
                this.v = bkc.g(X14);
            } else {
                fmVar = fmVar2;
                i2 = 0;
            }
            m(pa7Var, i2, iwbVar);
            this.x = nwb.r1(0.1f, this.z);
            this.y = this.z;
        }
        if (pa7Var.Q5()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = nwb.w0(nwb.Od, iwbVar);
        } else if (pa7Var.P3() || i == 2) {
            if (i != 2 || pa7Var.P3()) {
                int i6 = nwb.Rb;
                Integer z0 = nwb.z0(i6, iwbVar);
                if (z0 != null) {
                    w0 = z0.intValue();
                } else {
                    if (this.i || this.j) {
                        i6 = nwb.Sb;
                    }
                    w0 = nwb.w0(i6, iwbVar);
                }
                this.B = w0;
                this.A = w0;
                this.z = w0;
            } else {
                w0 = nwb.w0(nwb.el, iwbVar);
                this.B = w0;
                this.A = w0;
                this.z = w0;
            }
            if (this.j) {
                this.V = true;
                this.z = nwb.r1(0.2f, w0);
                this.A = nwb.r1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = nwb.r1(0.35f, w0);
            }
            this.x = nwb.r1(b ? 0.12f : 0.1f, this.B);
            int i7 = nwb.Tb;
            this.y = nwb.w0(i7, iwbVar);
            if (pa7Var.Q2() && pa7Var.P3()) {
                this.x = vo2.k(nwb.w0(nwb.Oa, iwbVar), vo2.k(nwb.w0(nwb.La, iwbVar), nwb.w0(nwb.ua, iwbVar)));
                this.y = nwb.z0(i7, iwbVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = pa7Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        long j3 = this.v;
        View view = this.D;
        if (j3 != 0 && this.t == null && view != null) {
            this.t = new om(bm.M(20.0f), 13, view, false);
            if (!(view instanceof vd2) ? view.isAttachedToWindow() : ((vd2) view).N0) {
                this.t.a();
            }
        }
        om omVar = this.t;
        if (omVar != null && omVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new om(bm.M(20.0f), 13, view, false);
            if (!(view instanceof vd2) ? view.isAttachedToWindow() : ((vd2) view).N0) {
                this.u.a();
            }
        }
        om omVar2 = this.u;
        if (omVar2 != null) {
            omVar2.j(this.w, true);
        }
        this.C = h();
        return fmVar.a(this.y, false);
    }

    public final void b() {
        dj9 dj9Var;
        if (!this.R || this.U == lxb.b) {
            return;
        }
        try {
            dj9Var = this;
        } catch (Exception e) {
            e = e;
            dj9Var = this;
        }
        try {
            dj9Var.a(null, null, null, this.T, this.S);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            dj9Var.R = false;
            mf4.g(exc, true);
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(bm.M((int) Math.floor(bna.T0 / 3.0f)), bm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = bm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = bm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(bm.M((int) Math.floor(bna.T0 / 3.0f)), bm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        hm hmVar;
        float d;
        int i;
        om omVar;
        b();
        if (!z2) {
            int r1 = nwb.r1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(r1);
            float[] fArr = this.e;
            if (n6f.a(fArr)) {
                float f2 = fArr[0];
                canvas.drawRoundRect(rectF, f2, f2, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        om omVar2 = this.t;
        if (omVar2 != null) {
            if (!this.c0) {
                Drawable drawable = omVar2.f[0];
                if ((drawable instanceof qm) && (hmVar = ((qm) drawable).k) != null && hmVar.C()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    d = this.L.d(z3);
                    if (d > 0.0f || this.r <= 0.0f) {
                    }
                    if (this.a0 == null) {
                        i = 0;
                        this.a0 = new cj9[]{new cj9(4.0f, -6.33f, 1.0f, 1.0f), new cj9(30.0f, 3.0f, 0.78f, 0.9f), new cj9(46.0f, -17.0f, 0.6f, 0.6f), new cj9(69.66f, -0.666f, 0.87f, 0.7f), new cj9(98.0f, -12.6f, 1.03f, 0.3f), new cj9(51.0f, 24.0f, 1.0f, 0.5f), new cj9(6.33f, 20.0f, 0.77f, 0.7f), new cj9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new cj9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                    } else {
                        i = 0;
                    }
                    canvas.save();
                    canvas.clipRect(rectF);
                    canvas.translate(0.0f, this.b0);
                    float max = Math.max(rectF.right - bm.M(15.0f), rectF.centerX());
                    if (z) {
                        max -= bm.M(12.0f);
                    }
                    float min = Math.min(rectF.centerY(), rectF.top + bm.M(21.0f));
                    om omVar3 = this.u;
                    if (omVar3 != null) {
                        omVar3.w = (int) (f * 255.0f);
                    }
                    this.t.k(Integer.valueOf(this.C));
                    int i2 = i;
                    while (true) {
                        cj9[] cj9VarArr = this.a0;
                        if (i2 >= cj9VarArr.length) {
                            canvas.restore();
                            return;
                        }
                        if (i2 != 0 || (omVar = this.u) == null || this.w == 0) {
                            omVar = this.t;
                        }
                        cj9 cj9Var = cj9VarArr[i2];
                        if (!cj9Var.e || z) {
                            omVar.w = (int) ((omVar == this.u ? 1.0f : 0.3f) * 255.0f * cj9Var.d * this.r);
                            float M = max - bm.M(cj9Var.a);
                            float M2 = bm.M(cj9Var.b) + min;
                            float M3 = bm.M(10.0f) * cj9Var.c * d;
                            omVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                            omVar.draw(canvas);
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
        int floor = (int) Math.floor(bna.T0 / (this.s ? 2.0f : 3.0f));
        float max = rectF.left + Math.max(bm.M(3.0f), bm.M(floor << 1));
        int a = this.F.a(this.z, false);
        int r1 = nwb.r1(f, a);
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
            canvas.clipRect(f4, rectF2.top, bm.M(3.0f) + f4, rectF2.bottom);
            float f5 = floor;
            canvas.drawRoundRect(rectF2, bm.M(f5), bm.M(f5), paint);
            paint.setAlpha(alpha);
            i();
            float pow = ((float) Math.pow((this.X / 240.0f) / 4.0f, 0.8500000238418579d)) * 4.0f;
            rectF2.set(rectF.left, (bm.U1(0.0f, 1.0f - t63.i.getInterpolation(r2f.a(((Math.max(pow, 0.5f) + 1.5f) % 3.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top, rectF.left + bm.M(6.0f), (bm.U1(1.0f, 1.0f - t63.g.getInterpolation(r2f.a((((pow + 1.5f) % 3.5f) - 1.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top);
            canvas.drawRoundRect(rectF2, bm.M(4.0f), bm.M(4.0f), paint);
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
            canvas.clipRect(f6, rectF2.top, bm.M(3.0f) + f6, rectF2.bottom);
            float f7 = floor;
            canvas.drawRoundRect(rectF2, bm.M(f7), bm.M(f7), paint);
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
            M = bm.M(18.99f);
            i = height2 % M;
            if (i != 0) {
            }
            i2 = 0;
        } else {
            f2 = 12.66f;
            height = rectF.height();
            int height3 = (int) rectF.height();
            M = bm.M(12.66f);
            i = height3 % M;
            if (i != 0) {
            }
            i2 = 0;
        }
        float e = ((((this.N.e(false, this.q * 425) + this.Y) + (this.V ? 100 : 0)) / 1000.0f) * bm.M(30.0f)) % (height - i2);
        int a2 = this.G.a(this.A, false);
        int a3 = this.H.a(this.B, false);
        int r12 = nwb.r1(f, a);
        int k = vo2.k(nwb.r1(d2 * f, a2), r12);
        int k2 = this.j ? vo2.k(nwb.r1(f * d3, a3), r12) : 0;
        int round = Math.round(bm.O(6.33f));
        int max2 = Math.max(1, bm.M(3.0f));
        int M2 = this.j ? bm.M(18.99f) : bm.M(f2);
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
        paint2.setAlpha(dv7.d4);
        rectF2.set(0.0f, 0.0f, f3 - rectF.left, rectF.bottom - rectF.top);
        float f8 = rectF2.left;
        canvas.clipRect(f8, rectF2.top, bm.M(3.0f) + f8, rectF2.bottom);
        float f9 = floor;
        canvas.drawRoundRect(rectF2, bm.M(f9), bm.M(f9), paint2);
        canvas.restore();
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        qg6 qg6Var;
        float max = Math.max(bm.M((int) Math.floor(bna.T0 / 3.0f)), bm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = bm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = bm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(bm.M((int) Math.floor(bna.T0 / 3.0f)), bm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((qg6Var = this.h) == null || !qg6Var.d())) {
            qg6 qg6Var2 = this.h;
            if (qg6Var2 != null) {
                qg6Var2.b = -1L;
                return;
            }
            return;
        }
        qg6 qg6Var3 = this.h;
        if (qg6Var3 == null) {
            qg6Var3 = new qg6();
            this.h = qg6Var3;
            qg6Var3.D = true;
            qg6Var3.t = 3.5f;
            qg6Var3.u = 0.5f;
        }
        qg6Var3.g(nwb.r1(0.1f, this.z), nwb.r1(0.3f, this.z), nwb.r1(0.3f, this.z), nwb.r1(1.25f, this.z));
        this.h.e(rectF);
        this.h.i(fArr);
        this.h.x.setStrokeWidth(bm.M(1.0f));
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
        om omVar = this.t;
        if (omVar != null) {
            omVar.d.e(true, 1.0f);
        }
    }

    public final int l(pa7 pa7Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, iwb iwbVar) {
        boolean b = iwbVar != null ? iwbVar.b() : nwb.I.o();
        int i = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
        ArrayList<Integer> arrayList = (!b || (tL_peerColorCollectible.flags & 2) == 0) ? tL_peerColorCollectible.colors : tL_peerColorCollectible.dark_colors;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        if (this.Q != tL_peerColorCollectible.collectible_id) {
            int f1 = pa7Var != null ? pa7Var.f1() : 0;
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
        this.x = nwb.r1(0.1f, i2);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        View view = this.D;
        if (j != 0 && this.t == null && view != null) {
            this.t = new om(bm.M(20.0f), 13, view, false);
            if (!(view instanceof vd2) ? view.isAttachedToWindow() : ((vd2) view).N0) {
                this.t.a();
            }
        }
        om omVar = this.t;
        if (omVar != null && omVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new om(bm.M(20.0f), 13, view, false);
            if (!(view instanceof vd2) ? view.isAttachedToWindow() : ((vd2) view).N0) {
                this.u.a();
            }
        }
        om omVar2 = this.u;
        if (omVar2 != null) {
            omVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(pa7 pa7Var, int i, iwb iwbVar) {
        if (iwbVar != null) {
            iwbVar.b();
        } else {
            nwb.j1();
        }
        if (this.P != i) {
            int f1 = pa7Var != null ? pa7Var.f1() : 0;
            if (f1 == this.O) {
                this.q++;
            }
            this.Q = 0L;
            this.P = i;
            this.O = f1;
        }
        if (i < 7) {
            int w0 = nwb.w0(nwb.r8[i], iwbVar);
            this.B = w0;
            this.A = w0;
            this.z = w0;
            this.j = false;
            this.i = false;
            return;
        }
        oi7 oi7Var = xi7.s1(pa7Var != null ? pa7Var.K1 : njc.t0).H3;
        ni7 d = oi7Var != null ? oi7Var.d(i) : null;
        if (d == null) {
            int w02 = nwb.w0((pa7Var == null || !pa7Var.P3()) ? nwb.Ld : nwb.Rb, iwbVar);
            this.B = w02;
            this.A = w02;
            this.z = w02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = d.e(0, iwbVar);
        this.A = d.e(1, iwbVar);
        int e = d.e(2, iwbVar);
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

    public final int n(iwb iwbVar) {
        View view;
        this.R = false;
        int i = nwb.q7;
        this.y = nwb.w0(i, iwbVar);
        this.z = nwb.w0(i, iwbVar);
        this.i = false;
        this.j = false;
        this.x = nwb.r1(0.1f, nwb.w0(i, iwbVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new om(bm.M(20.0f), 13, view, false);
            if (!(view instanceof vd2) ? view.isAttachedToWindow() : ((vd2) view).N0) {
                this.t.a();
            }
        }
        om omVar = this.t;
        if (omVar != null && omVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        qg6 qg6Var;
        boolean z2 = this.W;
        if (z) {
            if (!z2 && (qg6Var = this.h) != null) {
                qg6Var.c = -1L;
                qg6Var.b = -1L;
            }
        } else if (z2) {
            this.X = 0.0f;
            qg6 qg6Var2 = this.h;
            if (qg6Var2 != null) {
                qg6Var2.a();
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
        this.x = nwb.r1(z ? 0.12f : 0.1f, i);
        this.C = i;
    }
}
