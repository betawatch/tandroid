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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ms9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final en E;
    public final en F;
    public final en G;
    public final en H;
    public final en I;
    public final go J;
    public final go K;
    public final go L;
    public final go M;
    public final go N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public krd T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public ls9[] a0;
    public float b0;
    public boolean c0;
    public wn6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public nn t;
    public nn u;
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

    public ms9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new ke(this, (byte) 14));
        }
        d93 d93Var = d93.h;
        this.E = new en(view, 400L, d93Var, 0);
        this.F = new en(view, 400L, d93Var, 0);
        this.G = new en(view, 400L, d93Var, 0);
        this.H = new en(view, 400L, d93Var, 0);
        this.I = new en(view, 400L, d93Var, 0);
        this.J = new go(view, 0L, 400L, d93Var);
        this.K = new go(view, 0L, 400L, d93Var);
        this.L = new go(view, 0L, 440L, d93Var);
        this.M = new go(view, 0L, 320L, d93Var);
        this.N = new go(view, 0L, 320L, d93Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(vh7 vh7Var, TLRPC.User user, TLRPC.Chat chat, krd krdVar, int i) {
        en enVar;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        vh7 vh7Var2;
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
        boolean a = krdVar != null ? krdVar.a() : ord.I.o();
        if (vh7Var != null && !vh7Var.a4() && i != 2 && (tL_peerColorCollectible = vh7Var.g1) != null) {
            return l(vh7Var, tL_peerColorCollectible, krdVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        this.s = vh7Var != null && vh7Var.C4();
        en enVar2 = this.I;
        if (vh7Var == null) {
            this.R = true;
            this.S = i;
            this.T = krdVar;
            this.U = qsd.b;
            this.j = false;
            this.i = false;
            int u02 = ord.u0(ord.Fd, krdVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.x = ord.q1(a ? 0.12f : 0.1f, u02);
            this.C = h();
            int u03 = ord.u0(ord.Hd, krdVar);
            this.y = u03;
            return enVar2.a(u03, false);
        }
        int i3 = vh7Var.K1;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        if (i != 4 || (message4 = vh7Var.k) == null || vh7.r1(message4) == null || !(vh7.r1(vh7Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            enVar = enVar2;
            if (i != 0 && (vh7Var.e1 >= 0 || (vh7Var.k != null && (((vh7Var.B3() || dm3.B(vh7.E0(vh7Var.k))) && user2 != null) || ((vh7Var.z3() && chat != null) || (((message3 = vh7Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (vh7Var.C4() && (peerColor2 = vh7Var.Z0) != null && peerColor2.color != -1))))))) {
                int i4 = vh7Var.e1;
                if (i4 < 0) {
                    if (!vh7Var.C4() || (peerColor = vh7Var.Z0) == null || (f = peerColor.color) == -1) {
                        TLRPC.Message message5 = vh7Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = dm3.n(peer);
                            if (n < 0) {
                                TLRPC.Chat O0 = kq7.w1(i3).O0(Long.valueOf(-n));
                                if (!vh7Var.a4() && i != 2 && O0 != null) {
                                    TLRPC.PeerColor peerColor3 = O0.color;
                                    if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(vh7Var, (TLRPC.TL_peerColorCollectible) peerColor3, krdVar);
                                    }
                                }
                                f = O0 != null ? yg2.F(O0) : 5;
                                if (i == 3) {
                                    this.v = yg2.G(O0);
                                }
                            } else {
                                TLRPC.User b2 = kq7.w1(i3).b2(Long.valueOf(n));
                                if (!vh7Var.a4() && i != 2 && b2 != null) {
                                    TLRPC.PeerColor peerColor4 = b2.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(vh7Var, (TLRPC.TL_peerColorCollectible) peerColor4, krdVar);
                                    }
                                }
                                f = b2 != null ? zfe.f(b2) : 5;
                                if (i == 3) {
                                    this.v = zfe.g(b2);
                                }
                            }
                        } else if (dm3.B(vh7.E0(message5)) && user2 != null) {
                            TLRPC.User f2 = vh7Var.a4() ? mfe.h(i3).f() : user2;
                            if (f2 != null) {
                                user2 = f2;
                            }
                            if (!vh7Var.a4() && i != 2) {
                                TLRPC.PeerColor peerColor5 = user2.color;
                                if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(vh7Var, (TLRPC.TL_peerColorCollectible) peerColor5, krdVar);
                                }
                            }
                            i4 = zfe.f(user2);
                            if (i == 3) {
                                this.v = zfe.g(user2);
                            }
                        } else if (vh7Var.B3() && user2 != null) {
                            if (!vh7Var.a4() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user2.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(vh7Var, (TLRPC.TL_peerColorCollectible) peerColor6, krdVar);
                                }
                            }
                            i4 = zfe.f(user2);
                            if (i == 3) {
                                this.v = zfe.g(user2);
                            }
                        } else if (!vh7Var.z3() || chat == null) {
                            i4 = 0;
                        } else {
                            if (!vh7Var.a4() && i != 2) {
                                TLRPC.PeerColor peerColor7 = chat.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(vh7Var, (TLRPC.TL_peerColorCollectible) peerColor7, krdVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long d1 = vh7Var.d1();
                                if (d1 >= 0) {
                                    TLRPC.User b22 = kq7.w1(i3).b2(Long.valueOf(d1));
                                    F = zfe.f(b22);
                                    if (i == 3) {
                                        this.v = zfe.g(b22);
                                    }
                                } else {
                                    TLRPC.Chat O02 = kq7.w1(i3).O0(Long.valueOf(-d1));
                                    F = yg2.F(O02);
                                    if (i == 3) {
                                        this.v = yg2.G(O02);
                                    }
                                }
                                i4 = F;
                            } else {
                                i4 = yg2.F(chat);
                                if (i == 3) {
                                    this.v = yg2.G(chat);
                                }
                            }
                        }
                    } else if (i == 3) {
                        this.v = peerColor.background_emoji_id;
                    }
                    i4 = f;
                }
                m(vh7Var, i4, krdVar);
                this.x = ord.q1(0.1f, this.z);
                this.y = this.z;
            } else if (i != 0 || (vh7Var.e1 < 0 && ((message = vh7Var.k) == null || vh7Var.C == null || (messageReplyHeader = message.reply_to) == null || (!((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) || (message2 = (vh7Var2 = vh7Var.C).k) == null || message2.from_id == null || !(vh7Var2.B3() || dm3.B(vh7.E0(vh7Var.k)) || vh7Var.C.z3()))))) {
                this.i = false;
                this.j = false;
                int u04 = ord.u0(ord.Fd, krdVar);
                this.B = u04;
                this.A = u04;
                this.z = u04;
                this.x = ord.q1(0.1f, u04);
                this.y = ord.u0(ord.Hd, krdVar);
            } else {
                int i5 = vh7Var.e1;
                if (i5 < 0) {
                    boolean B = dm3.B(vh7.E0(vh7Var.C.k));
                    vh7 vh7Var3 = vh7Var.C;
                    if (B) {
                        if (vh7Var3.a4()) {
                            user2 = mfe.h(vh7Var.C.K1).f();
                        }
                        if (user2 != null) {
                            i5 = zfe.f(user2);
                            this.v = zfe.g(user2);
                        }
                        i5 = 0;
                    } else if (vh7Var3.B3()) {
                        TLRPC.User b23 = kq7.w1(i3).b2(Long.valueOf(vh7Var.C.k.from_id.user_id));
                        if (!vh7Var.a4() && i != 2 && b23 != null) {
                            TLRPC.PeerColor peerColor8 = b23.color;
                            if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(vh7Var, (TLRPC.TL_peerColorCollectible) peerColor8, krdVar);
                            }
                        }
                        if (b23 != null) {
                            TLRPC.PeerColor peerColor9 = b23.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor9;
                            }
                        }
                        if (b23 != null) {
                            i5 = zfe.f(b23);
                            this.v = zfe.g(b23);
                        }
                        i5 = 0;
                    } else {
                        if (vh7Var.C.z3()) {
                            TLRPC.Chat O03 = kq7.w1(i3).O0(Long.valueOf(vh7Var.C.k.from_id.channel_id));
                            if (!vh7Var.a4() && i != 2 && O03 != null) {
                                TLRPC.PeerColor peerColor10 = O03.color;
                                if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(vh7Var, (TLRPC.TL_peerColorCollectible) peerColor10, krdVar);
                                }
                            }
                            if (O03 != null) {
                                TLRPC.PeerColor peerColor11 = O03.color;
                                if (peerColor11 instanceof TLRPC.TL_peerColorCollectible) {
                                    tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor11;
                                }
                            }
                            if (O03 != null) {
                                i5 = yg2.F(O03);
                                this.v = yg2.G(O03);
                            }
                        }
                        i5 = 0;
                    }
                }
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = tL_peerColorCollectible2;
                m(vh7Var.C, i5, krdVar);
                if (tL_peerColorCollectible3 != null) {
                    ArrayList<Integer> arrayList = (!a || (tL_peerColorCollectible3.flags & 2) == 0) ? tL_peerColorCollectible3.colors : tL_peerColorCollectible3.dark_colors;
                    this.i = arrayList != null && arrayList.size() >= 2;
                    this.j = arrayList != null && arrayList.size() >= 3;
                    this.v = tL_peerColorCollectible3.background_emoji_id;
                    this.w = tL_peerColorCollectible3.gift_emoji_id;
                }
                this.x = ord.q1(0.1f, this.z);
                this.y = this.z;
            }
        } else {
            long j = vh7.r1(vh7Var.k).user_id;
            TLRPC.User b24 = j != 0 ? kq7.w1(i3).b2(Long.valueOf(j)) : null;
            if (!vh7Var.a4() && i != 2 && b24 != null) {
                TLRPC.PeerColor peerColor12 = b24.color;
                if (peerColor12 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(vh7Var, (TLRPC.TL_peerColorCollectible) peerColor12, krdVar);
                }
            }
            if (b24 != null) {
                i2 = zfe.f(b24);
                enVar = enVar2;
                this.v = zfe.g(b24);
            } else {
                enVar = enVar2;
                i2 = 0;
            }
            m(vh7Var, i2, krdVar);
            this.x = ord.q1(0.1f, this.z);
            this.y = this.z;
        }
        if (vh7Var.d6()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = ord.u0(ord.Id, krdVar);
        } else if (vh7Var.a4() || i == 2) {
            if (i != 2 || vh7Var.a4()) {
                int i6 = ord.Lb;
                Integer x0 = ord.x0(i6, krdVar);
                if (x0 != null) {
                    u0 = x0.intValue();
                } else {
                    if (this.i || this.j) {
                        i6 = ord.Mb;
                    }
                    u0 = ord.u0(i6, krdVar);
                }
                this.B = u0;
                this.A = u0;
                this.z = u0;
            } else {
                u0 = ord.u0(ord.Yk, krdVar);
                this.B = u0;
                this.A = u0;
                this.z = u0;
            }
            if (this.j) {
                this.V = true;
                this.z = ord.q1(0.2f, u0);
                this.A = ord.q1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = ord.q1(0.35f, u0);
            }
            this.x = ord.q1(a ? 0.12f : 0.1f, this.B);
            int i7 = ord.Nb;
            this.y = ord.u0(i7, krdVar);
            if (pxa.B0 && vh7Var.a4()) {
                this.x = gr2.l(ord.u0(ord.Ia, krdVar), ord.y0(krdVar));
                this.y = ord.x0(i7, krdVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = vh7Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        long j3 = this.v;
        View view = this.D;
        if (j3 != 0 && this.t == null && view != null) {
            this.t = new nn(an.M(20.0f), 13, view, false);
            if (!(view instanceof wf2) ? view.isAttachedToWindow() : ((wf2) view).R0) {
                this.t.a();
            }
        }
        nn nnVar = this.t;
        if (nnVar != null && nnVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new nn(an.M(20.0f), 13, view, false);
            if (!(view instanceof wf2) ? view.isAttachedToWindow() : ((wf2) view).R0) {
                this.u.a();
            }
        }
        nn nnVar2 = this.u;
        if (nnVar2 != null) {
            nnVar2.j(this.w, true);
        }
        this.C = h();
        return enVar.a(this.y, false);
    }

    public final void b() {
        ms9 ms9Var;
        if (!this.R || this.U == qsd.b) {
            return;
        }
        try {
            ms9Var = this;
        } catch (Exception e) {
            e = e;
            ms9Var = this;
        }
        try {
            ms9Var.a(null, null, null, this.T, this.S);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            ms9Var.R = false;
            mk4.g(exc, true);
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(an.M((int) Math.floor(pxa.U0 / 3.0f)), an.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = an.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = an.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(an.M((int) Math.floor(pxa.U0 / 3.0f)), an.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        gn gnVar;
        float e;
        int i;
        nn nnVar;
        b();
        if (!z2) {
            int q1 = ord.q1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(q1);
            float[] fArr = this.e;
            if (g5h.a(fArr)) {
                float f2 = fArr[0];
                canvas.drawRoundRect(rectF, f2, f2, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        nn nnVar2 = this.t;
        if (nnVar2 != null) {
            if (!this.c0) {
                Drawable drawable = nnVar2.f[0];
                if ((drawable instanceof pn) && (gnVar = ((pn) drawable).k) != null && gnVar.B()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    e = this.L.e(z3);
                    if (e > 0.0f || this.r <= 0.0f) {
                    }
                    if (this.a0 == null) {
                        i = 0;
                        this.a0 = new ls9[]{new ls9(4.0f, -6.33f, 1.0f, 1.0f), new ls9(30.0f, 3.0f, 0.78f, 0.9f), new ls9(46.0f, -17.0f, 0.6f, 0.6f), new ls9(69.66f, -0.666f, 0.87f, 0.7f), new ls9(98.0f, -12.6f, 1.03f, 0.3f), new ls9(51.0f, 24.0f, 1.0f, 0.5f), new ls9(6.33f, 20.0f, 0.77f, 0.7f), new ls9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new ls9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                    } else {
                        i = 0;
                    }
                    canvas.save();
                    canvas.clipRect(rectF);
                    canvas.translate(0.0f, this.b0);
                    float max = Math.max(rectF.right - an.M(15.0f), rectF.centerX());
                    if (z) {
                        max -= an.M(12.0f);
                    }
                    float min = Math.min(rectF.centerY(), rectF.top + an.M(21.0f));
                    nn nnVar3 = this.u;
                    if (nnVar3 != null) {
                        nnVar3.w = (int) (f * 255.0f);
                    }
                    this.t.k(Integer.valueOf(this.C));
                    int i2 = i;
                    while (true) {
                        ls9[] ls9VarArr = this.a0;
                        if (i2 >= ls9VarArr.length) {
                            canvas.restore();
                            return;
                        }
                        if (i2 != 0 || (nnVar = this.u) == null || this.w == 0) {
                            nnVar = this.t;
                        }
                        ls9 ls9Var = ls9VarArr[i2];
                        if (!ls9Var.e || z) {
                            nnVar.w = (int) ((nnVar == this.u ? 1.0f : 0.3f) * 255.0f * ls9Var.d * this.r);
                            float M = max - an.M(ls9Var.a);
                            float M2 = an.M(ls9Var.b) + min;
                            float M3 = an.M(10.0f) * ls9Var.c * e;
                            nnVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                            nnVar.draw(canvas);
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
        int floor = (int) Math.floor(pxa.U0 / (this.s ? 2.0f : 3.0f));
        float max = rectF.left + Math.max(an.M(3.0f), an.M(floor << 1));
        int a = this.F.a(this.z, false);
        int q1 = ord.q1(f, a);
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
            canvas.clipRect(f4, rectF2.top, an.M(3.0f) + f4, rectF2.bottom);
            float f5 = floor;
            canvas.drawRoundRect(rectF2, an.M(f5), an.M(f5), paint);
            paint.setAlpha(alpha);
            i();
            float pow = ((float) Math.pow((this.X / 240.0f) / 4.0f, 0.8500000238418579d)) * 4.0f;
            rectF2.set(rectF.left, (an.V1(0.0f, 1.0f - d93.i.getInterpolation(x0h.a(((Math.max(pow, 0.5f) + 1.5f) % 3.5f) * 0.5f, 0.0f, 1.0f)), e) * rectF.height()) + rectF.top, rectF.left + an.M(6.0f), (an.V1(1.0f, 1.0f - d93.g.getInterpolation(x0h.a((((pow + 1.5f) % 3.5f) - 1.5f) * 0.5f, 0.0f, 1.0f)), e) * rectF.height()) + rectF.top);
            canvas.drawRoundRect(rectF2, an.M(4.0f), an.M(4.0f), paint);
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
            canvas.clipRect(f6, rectF2.top, an.M(3.0f) + f6, rectF2.bottom);
            float f7 = floor;
            canvas.drawRoundRect(rectF2, an.M(f7), an.M(f7), paint);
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
            M = an.M(18.99f);
            i = height2 % M;
            if (i != 0) {
            }
            i2 = 0;
        } else {
            f2 = 12.66f;
            height = rectF.height();
            int height3 = (int) rectF.height();
            M = an.M(12.66f);
            i = height3 % M;
            if (i != 0) {
            }
            i2 = 0;
        }
        float f8 = ((((this.N.f(false, this.q * 425) + this.Y) + (this.V ? 100 : 0)) / 1000.0f) * an.M(30.0f)) % (height - i2);
        int a2 = this.G.a(this.A, false);
        int a3 = this.H.a(this.B, false);
        int q12 = ord.q1(f, a);
        int l = gr2.l(ord.q1(e2 * f, a2), q12);
        int l2 = this.j ? gr2.l(ord.q1(f * e3, a3), q12) : 0;
        int round = Math.round(an.O(6.33f));
        int max2 = Math.max(1, an.M(3.0f));
        int M2 = this.j ? an.M(18.99f) : an.M(f2);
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
        paint2.setAlpha(e38.d4);
        rectF2.set(0.0f, 0.0f, f3 - rectF.left, rectF.bottom - rectF.top);
        float f9 = rectF2.left;
        canvas.clipRect(f9, rectF2.top, an.M(3.0f) + f9, rectF2.bottom);
        float f10 = floor;
        canvas.drawRoundRect(rectF2, an.M(f10), an.M(f10), paint2);
        canvas.restore();
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        wn6 wn6Var;
        float max = Math.max(an.M((int) Math.floor(pxa.U0 / 3.0f)), an.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = an.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = an.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(an.M((int) Math.floor(pxa.U0 / 3.0f)), an.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((wn6Var = this.h) == null || !wn6Var.d())) {
            wn6 wn6Var2 = this.h;
            if (wn6Var2 != null) {
                wn6Var2.b = -1L;
                return;
            }
            return;
        }
        wn6 wn6Var3 = this.h;
        if (wn6Var3 == null) {
            wn6Var3 = new wn6();
            this.h = wn6Var3;
            wn6Var3.D = true;
            wn6Var3.t = 3.5f;
            wn6Var3.u = 0.5f;
        }
        wn6Var3.h(ord.q1(0.1f, this.z), ord.q1(0.3f, this.z), ord.q1(0.3f, this.z), ord.q1(1.25f, this.z));
        this.h.f(rectF);
        this.h.j(fArr);
        this.h.x.setStrokeWidth(an.M(1.0f));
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
        nn nnVar = this.t;
        if (nnVar != null) {
            nnVar.d.f(true, 1.0f);
        }
    }

    public final int l(vh7 vh7Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, krd krdVar) {
        boolean a = krdVar != null ? krdVar.a() : ord.I.o();
        int i = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
        ArrayList<Integer> arrayList = (!a || (tL_peerColorCollectible.flags & 2) == 0) ? tL_peerColorCollectible.colors : tL_peerColorCollectible.dark_colors;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        if (this.Q != tL_peerColorCollectible.collectible_id) {
            int i1 = vh7Var != null ? vh7Var.i1() : 0;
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
        this.x = ord.q1(0.1f, i2);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        View view = this.D;
        if (j != 0 && this.t == null && view != null) {
            this.t = new nn(an.M(20.0f), 13, view, false);
            if (!(view instanceof wf2) ? view.isAttachedToWindow() : ((wf2) view).R0) {
                this.t.a();
            }
        }
        nn nnVar = this.t;
        if (nnVar != null && nnVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new nn(an.M(20.0f), 13, view, false);
            if (!(view instanceof wf2) ? view.isAttachedToWindow() : ((wf2) view).R0) {
                this.u.a();
            }
        }
        nn nnVar2 = this.u;
        if (nnVar2 != null) {
            nnVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(vh7 vh7Var, int i, krd krdVar) {
        if (krdVar != null) {
            krdVar.a();
        } else {
            ord.i1();
        }
        if (this.P != i) {
            int i1 = vh7Var != null ? vh7Var.i1() : 0;
            if (i1 == this.O) {
                this.q++;
            }
            this.Q = 0L;
            this.P = i;
            this.O = i1;
        }
        if (i < 7) {
            int u0 = ord.u0(ord.l8[i], krdVar);
            this.B = u0;
            this.A = u0;
            this.z = u0;
            this.j = false;
            this.i = false;
            return;
        }
        bq7 bq7Var = kq7.w1(vh7Var != null ? vh7Var.K1 : mfe.w0).K3;
        aq7 d = bq7Var != null ? bq7Var.d(i) : null;
        if (d == null) {
            int u02 = ord.u0((vh7Var == null || !vh7Var.a4()) ? ord.Fd : ord.Lb, krdVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = d.e(0, krdVar);
        this.A = d.e(1, krdVar);
        int e = d.e(2, krdVar);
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

    public final int n(krd krdVar) {
        View view;
        this.R = false;
        int i = ord.k7;
        this.y = ord.u0(i, krdVar);
        this.z = ord.u0(i, krdVar);
        this.i = false;
        this.j = false;
        this.x = ord.q1(0.1f, ord.u0(i, krdVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new nn(an.M(20.0f), 13, view, false);
            if (!(view instanceof wf2) ? view.isAttachedToWindow() : ((wf2) view).R0) {
                this.t.a();
            }
        }
        nn nnVar = this.t;
        if (nnVar != null && nnVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        wn6 wn6Var;
        boolean z2 = this.W;
        if (z) {
            if (!z2 && (wn6Var = this.h) != null) {
                wn6Var.c = -1L;
                wn6Var.b = -1L;
            }
        } else if (z2) {
            this.X = 0.0f;
            wn6 wn6Var2 = this.h;
            if (wn6Var2 != null) {
                wn6Var2.a();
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
        this.x = ord.q1(z ? 0.12f : 0.1f, i);
        this.C = i;
    }
}
