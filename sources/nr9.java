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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nr9 {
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
    public bqd T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public mr9[] a0;
    public float b0;
    public boolean c0;
    public un6 h;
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

    public nr9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new ke(this, (byte) 14));
        }
        c93 c93Var = c93.h;
        this.E = new en(view, 400L, c93Var, 0);
        this.F = new en(view, 400L, c93Var, 0);
        this.G = new en(view, 400L, c93Var, 0);
        this.H = new en(view, 400L, c93Var, 0);
        this.I = new en(view, 400L, c93Var, 0);
        this.J = new go(view, 0L, 400L, c93Var);
        this.K = new go(view, 0L, 400L, c93Var);
        this.L = new go(view, 0L, 440L, c93Var);
        this.M = new go(view, 0L, 320L, c93Var);
        this.N = new go(view, 0L, 320L, c93Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(hh7 hh7Var, TLRPC.User user, TLRPC.Chat chat, bqd bqdVar, int i) {
        en enVar;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        hh7 hh7Var2;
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
        boolean a = bqdVar != null ? bqdVar.a() : fqd.I.o();
        if (hh7Var != null && !hh7Var.a4() && i != 2 && (tL_peerColorCollectible = hh7Var.g1) != null) {
            return l(hh7Var, tL_peerColorCollectible, bqdVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        this.s = hh7Var != null && hh7Var.C4();
        en enVar2 = this.I;
        if (hh7Var == null) {
            this.R = true;
            this.S = i;
            this.T = bqdVar;
            this.U = hrd.b;
            this.j = false;
            this.i = false;
            int u02 = fqd.u0(fqd.Fd, bqdVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.x = fqd.q1(a ? 0.12f : 0.1f, u02);
            this.C = h();
            int u03 = fqd.u0(fqd.Hd, bqdVar);
            this.y = u03;
            return enVar2.a(u03, false);
        }
        int i3 = hh7Var.K1;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        if (i != 4 || (message4 = hh7Var.k) == null || hh7.r1(message4) == null || !(hh7.r1(hh7Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            enVar = enVar2;
            if (i != 0 && (hh7Var.e1 >= 0 || (hh7Var.k != null && (((hh7Var.B3() || cm3.B(hh7.E0(hh7Var.k))) && user2 != null) || ((hh7Var.z3() && chat != null) || (((message3 = hh7Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (hh7Var.C4() && (peerColor2 = hh7Var.Z0) != null && peerColor2.color != -1))))))) {
                int i4 = hh7Var.e1;
                if (i4 < 0) {
                    if (!hh7Var.C4() || (peerColor = hh7Var.Z0) == null || (f = peerColor.color) == -1) {
                        TLRPC.Message message5 = hh7Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = cm3.n(peer);
                            if (n < 0) {
                                TLRPC.Chat O0 = wp7.w1(i3).O0(Long.valueOf(-n));
                                if (!hh7Var.a4() && i != 2 && O0 != null) {
                                    TLRPC.PeerColor peerColor3 = O0.color;
                                    if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(hh7Var, (TLRPC.TL_peerColorCollectible) peerColor3, bqdVar);
                                    }
                                }
                                f = O0 != null ? xg2.F(O0) : 5;
                                if (i == 3) {
                                    this.v = xg2.G(O0);
                                }
                            } else {
                                TLRPC.User b2 = wp7.w1(i3).b2(Long.valueOf(n));
                                if (!hh7Var.a4() && i != 2 && b2 != null) {
                                    TLRPC.PeerColor peerColor4 = b2.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(hh7Var, (TLRPC.TL_peerColorCollectible) peerColor4, bqdVar);
                                    }
                                }
                                f = b2 != null ? nee.f(b2) : 5;
                                if (i == 3) {
                                    this.v = nee.g(b2);
                                }
                            }
                        } else if (cm3.B(hh7.E0(message5)) && user2 != null) {
                            TLRPC.User f2 = hh7Var.a4() ? aee.h(i3).f() : user2;
                            if (f2 != null) {
                                user2 = f2;
                            }
                            if (!hh7Var.a4() && i != 2) {
                                TLRPC.PeerColor peerColor5 = user2.color;
                                if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(hh7Var, (TLRPC.TL_peerColorCollectible) peerColor5, bqdVar);
                                }
                            }
                            i4 = nee.f(user2);
                            if (i == 3) {
                                this.v = nee.g(user2);
                            }
                        } else if (hh7Var.B3() && user2 != null) {
                            if (!hh7Var.a4() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user2.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(hh7Var, (TLRPC.TL_peerColorCollectible) peerColor6, bqdVar);
                                }
                            }
                            i4 = nee.f(user2);
                            if (i == 3) {
                                this.v = nee.g(user2);
                            }
                        } else if (!hh7Var.z3() || chat == null) {
                            i4 = 0;
                        } else {
                            if (!hh7Var.a4() && i != 2) {
                                TLRPC.PeerColor peerColor7 = chat.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(hh7Var, (TLRPC.TL_peerColorCollectible) peerColor7, bqdVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long d1 = hh7Var.d1();
                                if (d1 >= 0) {
                                    TLRPC.User b22 = wp7.w1(i3).b2(Long.valueOf(d1));
                                    F = nee.f(b22);
                                    if (i == 3) {
                                        this.v = nee.g(b22);
                                    }
                                } else {
                                    TLRPC.Chat O02 = wp7.w1(i3).O0(Long.valueOf(-d1));
                                    F = xg2.F(O02);
                                    if (i == 3) {
                                        this.v = xg2.G(O02);
                                    }
                                }
                                i4 = F;
                            } else {
                                i4 = xg2.F(chat);
                                if (i == 3) {
                                    this.v = xg2.G(chat);
                                }
                            }
                        }
                    } else if (i == 3) {
                        this.v = peerColor.background_emoji_id;
                    }
                    i4 = f;
                }
                m(hh7Var, i4, bqdVar);
                this.x = fqd.q1(0.1f, this.z);
                this.y = this.z;
            } else if (i != 0 || (hh7Var.e1 < 0 && ((message = hh7Var.k) == null || hh7Var.C == null || (messageReplyHeader = message.reply_to) == null || (!((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) || (message2 = (hh7Var2 = hh7Var.C).k) == null || message2.from_id == null || !(hh7Var2.B3() || cm3.B(hh7.E0(hh7Var.k)) || hh7Var.C.z3()))))) {
                this.i = false;
                this.j = false;
                int u04 = fqd.u0(fqd.Fd, bqdVar);
                this.B = u04;
                this.A = u04;
                this.z = u04;
                this.x = fqd.q1(0.1f, u04);
                this.y = fqd.u0(fqd.Hd, bqdVar);
            } else {
                int i5 = hh7Var.e1;
                if (i5 < 0) {
                    boolean B = cm3.B(hh7.E0(hh7Var.C.k));
                    hh7 hh7Var3 = hh7Var.C;
                    if (B) {
                        if (hh7Var3.a4()) {
                            user2 = aee.h(hh7Var.C.K1).f();
                        }
                        if (user2 != null) {
                            i5 = nee.f(user2);
                            this.v = nee.g(user2);
                        }
                        i5 = 0;
                    } else if (hh7Var3.B3()) {
                        TLRPC.User b23 = wp7.w1(i3).b2(Long.valueOf(hh7Var.C.k.from_id.user_id));
                        if (!hh7Var.a4() && i != 2 && b23 != null) {
                            TLRPC.PeerColor peerColor8 = b23.color;
                            if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(hh7Var, (TLRPC.TL_peerColorCollectible) peerColor8, bqdVar);
                            }
                        }
                        if (b23 != null) {
                            TLRPC.PeerColor peerColor9 = b23.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor9;
                            }
                        }
                        if (b23 != null) {
                            i5 = nee.f(b23);
                            this.v = nee.g(b23);
                        }
                        i5 = 0;
                    } else {
                        if (hh7Var.C.z3()) {
                            TLRPC.Chat O03 = wp7.w1(i3).O0(Long.valueOf(hh7Var.C.k.from_id.channel_id));
                            if (!hh7Var.a4() && i != 2 && O03 != null) {
                                TLRPC.PeerColor peerColor10 = O03.color;
                                if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(hh7Var, (TLRPC.TL_peerColorCollectible) peerColor10, bqdVar);
                                }
                            }
                            if (O03 != null) {
                                TLRPC.PeerColor peerColor11 = O03.color;
                                if (peerColor11 instanceof TLRPC.TL_peerColorCollectible) {
                                    tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor11;
                                }
                            }
                            if (O03 != null) {
                                i5 = xg2.F(O03);
                                this.v = xg2.G(O03);
                            }
                        }
                        i5 = 0;
                    }
                }
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = tL_peerColorCollectible2;
                m(hh7Var.C, i5, bqdVar);
                if (tL_peerColorCollectible3 != null) {
                    ArrayList<Integer> arrayList = (!a || (tL_peerColorCollectible3.flags & 2) == 0) ? tL_peerColorCollectible3.colors : tL_peerColorCollectible3.dark_colors;
                    this.i = arrayList != null && arrayList.size() >= 2;
                    this.j = arrayList != null && arrayList.size() >= 3;
                    this.v = tL_peerColorCollectible3.background_emoji_id;
                    this.w = tL_peerColorCollectible3.gift_emoji_id;
                }
                this.x = fqd.q1(0.1f, this.z);
                this.y = this.z;
            }
        } else {
            long j = hh7.r1(hh7Var.k).user_id;
            TLRPC.User b24 = j != 0 ? wp7.w1(i3).b2(Long.valueOf(j)) : null;
            if (!hh7Var.a4() && i != 2 && b24 != null) {
                TLRPC.PeerColor peerColor12 = b24.color;
                if (peerColor12 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(hh7Var, (TLRPC.TL_peerColorCollectible) peerColor12, bqdVar);
                }
            }
            if (b24 != null) {
                i2 = nee.f(b24);
                enVar = enVar2;
                this.v = nee.g(b24);
            } else {
                enVar = enVar2;
                i2 = 0;
            }
            m(hh7Var, i2, bqdVar);
            this.x = fqd.q1(0.1f, this.z);
            this.y = this.z;
        }
        if (hh7Var.d6()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = fqd.u0(fqd.Id, bqdVar);
        } else if (hh7Var.a4() || i == 2) {
            if (i != 2 || hh7Var.a4()) {
                int i6 = fqd.Lb;
                Integer x0 = fqd.x0(i6, bqdVar);
                if (x0 != null) {
                    u0 = x0.intValue();
                } else {
                    if (this.i || this.j) {
                        i6 = fqd.Mb;
                    }
                    u0 = fqd.u0(i6, bqdVar);
                }
                this.B = u0;
                this.A = u0;
                this.z = u0;
            } else {
                u0 = fqd.u0(fqd.Yk, bqdVar);
                this.B = u0;
                this.A = u0;
                this.z = u0;
            }
            if (this.j) {
                this.V = true;
                this.z = fqd.q1(0.2f, u0);
                this.A = fqd.q1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = fqd.q1(0.35f, u0);
            }
            this.x = fqd.q1(a ? 0.12f : 0.1f, this.B);
            int i7 = fqd.Nb;
            this.y = fqd.u0(i7, bqdVar);
            if (pwa.B0 && hh7Var.a4()) {
                this.x = fr2.l(fqd.u0(fqd.Ia, bqdVar), fqd.y0(bqdVar));
                this.y = fqd.x0(i7, bqdVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = hh7Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        long j3 = this.v;
        View view = this.D;
        if (j3 != 0 && this.t == null && view != null) {
            this.t = new nn(an.M(20.0f), 13, view, false);
            if (!(view instanceof vf2) ? view.isAttachedToWindow() : ((vf2) view).R0) {
                this.t.a();
            }
        }
        nn nnVar = this.t;
        if (nnVar != null && nnVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new nn(an.M(20.0f), 13, view, false);
            if (!(view instanceof vf2) ? view.isAttachedToWindow() : ((vf2) view).R0) {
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
        nr9 nr9Var;
        if (!this.R || this.U == hrd.b) {
            return;
        }
        try {
            nr9Var = this;
        } catch (Exception e) {
            e = e;
            nr9Var = this;
        }
        try {
            nr9Var.a(null, null, null, this.T, this.S);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            nr9Var.R = false;
            lk4.g(exc, true);
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(an.M((int) Math.floor(pwa.U0 / 3.0f)), an.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = an.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = an.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(an.M((int) Math.floor(pwa.U0 / 3.0f)), an.M(f3));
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
            int q1 = fqd.q1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(q1);
            float[] fArr = this.e;
            if (s3h.a(fArr)) {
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
                        this.a0 = new mr9[]{new mr9(4.0f, -6.33f, 1.0f, 1.0f), new mr9(30.0f, 3.0f, 0.78f, 0.9f), new mr9(46.0f, -17.0f, 0.6f, 0.6f), new mr9(69.66f, -0.666f, 0.87f, 0.7f), new mr9(98.0f, -12.6f, 1.03f, 0.3f), new mr9(51.0f, 24.0f, 1.0f, 0.5f), new mr9(6.33f, 20.0f, 0.77f, 0.7f), new mr9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new mr9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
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
                        mr9[] mr9VarArr = this.a0;
                        if (i2 >= mr9VarArr.length) {
                            canvas.restore();
                            return;
                        }
                        if (i2 != 0 || (nnVar = this.u) == null || this.w == 0) {
                            nnVar = this.t;
                        }
                        mr9 mr9Var = mr9VarArr[i2];
                        if (!mr9Var.e || z) {
                            nnVar.w = (int) ((nnVar == this.u ? 1.0f : 0.3f) * 255.0f * mr9Var.d * this.r);
                            float M = max - an.M(mr9Var.a);
                            float M2 = an.M(mr9Var.b) + min;
                            float M3 = an.M(10.0f) * mr9Var.c * e;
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
        int floor = (int) Math.floor(pwa.U0 / (this.s ? 2.0f : 3.0f));
        float max = rectF.left + Math.max(an.M(3.0f), an.M(floor << 1));
        int a = this.F.a(this.z, false);
        int q1 = fqd.q1(f, a);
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
            rectF2.set(rectF.left, (an.V1(0.0f, 1.0f - c93.i.getInterpolation(lzg.a(((Math.max(pow, 0.5f) + 1.5f) % 3.5f) * 0.5f, 0.0f, 1.0f)), e) * rectF.height()) + rectF.top, rectF.left + an.M(6.0f), (an.V1(1.0f, 1.0f - c93.g.getInterpolation(lzg.a((((pow + 1.5f) % 3.5f) - 1.5f) * 0.5f, 0.0f, 1.0f)), e) * rectF.height()) + rectF.top);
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
        int q12 = fqd.q1(f, a);
        int l = fr2.l(fqd.q1(e2 * f, a2), q12);
        int l2 = this.j ? fr2.l(fqd.q1(f * e3, a3), q12) : 0;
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
        paint2.setAlpha(q28.d4);
        rectF2.set(0.0f, 0.0f, f3 - rectF.left, rectF.bottom - rectF.top);
        float f9 = rectF2.left;
        canvas.clipRect(f9, rectF2.top, an.M(3.0f) + f9, rectF2.bottom);
        float f10 = floor;
        canvas.drawRoundRect(rectF2, an.M(f10), an.M(f10), paint2);
        canvas.restore();
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        un6 un6Var;
        float max = Math.max(an.M((int) Math.floor(pwa.U0 / 3.0f)), an.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = an.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = an.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(an.M((int) Math.floor(pwa.U0 / 3.0f)), an.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((un6Var = this.h) == null || !un6Var.d())) {
            un6 un6Var2 = this.h;
            if (un6Var2 != null) {
                un6Var2.b = -1L;
                return;
            }
            return;
        }
        un6 un6Var3 = this.h;
        if (un6Var3 == null) {
            un6Var3 = new un6();
            this.h = un6Var3;
            un6Var3.D = true;
            un6Var3.t = 3.5f;
            un6Var3.u = 0.5f;
        }
        un6Var3.h(fqd.q1(0.1f, this.z), fqd.q1(0.3f, this.z), fqd.q1(0.3f, this.z), fqd.q1(1.25f, this.z));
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

    public final int l(hh7 hh7Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, bqd bqdVar) {
        boolean a = bqdVar != null ? bqdVar.a() : fqd.I.o();
        int i = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
        ArrayList<Integer> arrayList = (!a || (tL_peerColorCollectible.flags & 2) == 0) ? tL_peerColorCollectible.colors : tL_peerColorCollectible.dark_colors;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        if (this.Q != tL_peerColorCollectible.collectible_id) {
            int i1 = hh7Var != null ? hh7Var.i1() : 0;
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
        this.x = fqd.q1(0.1f, i2);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        View view = this.D;
        if (j != 0 && this.t == null && view != null) {
            this.t = new nn(an.M(20.0f), 13, view, false);
            if (!(view instanceof vf2) ? view.isAttachedToWindow() : ((vf2) view).R0) {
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
            if (!(view instanceof vf2) ? view.isAttachedToWindow() : ((vf2) view).R0) {
                this.u.a();
            }
        }
        nn nnVar2 = this.u;
        if (nnVar2 != null) {
            nnVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(hh7 hh7Var, int i, bqd bqdVar) {
        if (bqdVar != null) {
            bqdVar.a();
        } else {
            fqd.i1();
        }
        if (this.P != i) {
            int i1 = hh7Var != null ? hh7Var.i1() : 0;
            if (i1 == this.O) {
                this.q++;
            }
            this.Q = 0L;
            this.P = i;
            this.O = i1;
        }
        if (i < 7) {
            int u0 = fqd.u0(fqd.l8[i], bqdVar);
            this.B = u0;
            this.A = u0;
            this.z = u0;
            this.j = false;
            this.i = false;
            return;
        }
        np7 np7Var = wp7.w1(hh7Var != null ? hh7Var.K1 : aee.w0).K3;
        mp7 d = np7Var != null ? np7Var.d(i) : null;
        if (d == null) {
            int u02 = fqd.u0((hh7Var == null || !hh7Var.a4()) ? fqd.Fd : fqd.Lb, bqdVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = d.e(0, bqdVar);
        this.A = d.e(1, bqdVar);
        int e = d.e(2, bqdVar);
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

    public final int n(bqd bqdVar) {
        View view;
        this.R = false;
        int i = fqd.k7;
        this.y = fqd.u0(i, bqdVar);
        this.z = fqd.u0(i, bqdVar);
        this.i = false;
        this.j = false;
        this.x = fqd.q1(0.1f, fqd.u0(i, bqdVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new nn(an.M(20.0f), 13, view, false);
            if (!(view instanceof vf2) ? view.isAttachedToWindow() : ((vf2) view).R0) {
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
        un6 un6Var;
        boolean z2 = this.W;
        if (z) {
            if (!z2 && (un6Var = this.h) != null) {
                un6Var.c = -1L;
                un6Var.b = -1L;
            }
        } else if (z2) {
            this.X = 0.0f;
            un6 un6Var2 = this.h;
            if (un6Var2 != null) {
                un6Var2.a();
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
        this.x = fqd.q1(z ? 0.12f : 0.1f, i);
        this.C = i;
    }
}
