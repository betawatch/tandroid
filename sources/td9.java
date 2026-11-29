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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class td9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final lm E;
    public final lm F;
    public final lm G;
    public final lm H;
    public final lm I;
    public final mn J;
    public final mn K;
    public final mn L;
    public final mn M;
    public final mn N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public wqb T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public sd9[] a0;
    public float b0;
    public boolean c0;
    public uc6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public um t;
    public um u;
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

    public td9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new xd(this, (byte) 13));
        }
        r53 r53Var = r53.h;
        this.E = new lm(view, 400L, r53Var, 0);
        this.F = new lm(view, 400L, r53Var, 0);
        this.G = new lm(view, 400L, r53Var, 0);
        this.H = new lm(view, 400L, r53Var, 0);
        this.I = new lm(view, 400L, r53Var, 0);
        this.J = new mn(view, 0L, 400L, r53Var);
        this.K = new mn(view, 0L, 400L, r53Var);
        this.L = new mn(view, 0L, 440L, r53Var);
        this.M = new mn(view, 0L, 320L, r53Var);
        this.N = new mn(view, 0L, 320L, r53Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(s67 s67Var, TLRPC.User user, TLRPC.Chat chat, wqb wqbVar, int i) {
        lm lmVar;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        s67 s67Var2;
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
        boolean a = wqbVar != null ? wqbVar.a() : brb.I.o();
        if (s67Var != null && !s67Var.O3() && i != 2 && (tL_peerColorCollectible = s67Var.g1) != null) {
            return l(s67Var, tL_peerColorCollectible, wqbVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        this.s = s67Var != null && s67Var.q4();
        lm lmVar2 = this.I;
        if (s67Var == null) {
            this.R = true;
            this.S = i;
            this.T = wqbVar;
            this.U = asb.b;
            this.j = false;
            this.i = false;
            int v02 = brb.v0(brb.Ld, wqbVar);
            this.B = v02;
            this.A = v02;
            this.z = v02;
            this.x = brb.p1(a ? 0.12f : 0.1f, v02);
            this.C = h();
            int v03 = brb.v0(brb.Nd, wqbVar);
            this.y = v03;
            return lmVar2.a(v03, false);
        }
        int i3 = s67Var.K1;
        if (i != 4 || (message4 = s67Var.k) == null || s67.n1(message4) == null || !(s67.n1(s67Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            lmVar = lmVar2;
            if (i != 0 && (s67Var.e1 >= 0 || (s67Var.k != null && (((s67Var.p3() || fh3.B(s67.B0(s67Var.k))) && user2 != null) || ((s67Var.n3() && chat != null) || (((message3 = s67Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (s67Var.q4() && (peerColor2 = s67Var.Z0) != null && peerColor2.color != -1))))))) {
                int i4 = s67Var.e1;
                if (i4 < 0) {
                    if (!s67Var.q4() || (peerColor = s67Var.Z0) == null || (f = peerColor.color) == -1) {
                        TLRPC.Message message5 = s67Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = fh3.n(peer);
                            if (n < 0) {
                                TLRPC.Chat N0 = ye7.t1(i3).N0(Long.valueOf(-n));
                                if (!s67Var.O3() && i != 2 && N0 != null) {
                                    TLRPC.PeerColor peerColor3 = N0.color;
                                    if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(s67Var, (TLRPC.TL_peerColorCollectible) peerColor3, wqbVar);
                                    }
                                }
                                f = N0 != null ? de2.F(N0) : 5;
                                if (i == 3) {
                                    this.v = de2.G(N0);
                                }
                            } else {
                                TLRPC.User Y1 = ye7.t1(i3).Y1(Long.valueOf(n));
                                if (!s67Var.O3() && i != 2 && Y1 != null) {
                                    TLRPC.PeerColor peerColor4 = Y1.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(s67Var, (TLRPC.TL_peerColorCollectible) peerColor4, wqbVar);
                                    }
                                }
                                f = Y1 != null ? nec.f(Y1) : 5;
                                if (i == 3) {
                                    this.v = nec.g(Y1);
                                }
                            }
                        } else if (fh3.B(s67.B0(message5)) && user2 != null) {
                            TLRPC.User f2 = s67Var.O3() ? aec.h(i3).f() : user2;
                            if (f2 != null) {
                                user2 = f2;
                            }
                            if (!s67Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor5 = user2.color;
                                if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(s67Var, (TLRPC.TL_peerColorCollectible) peerColor5, wqbVar);
                                }
                            }
                            i4 = nec.f(user2);
                            if (i == 3) {
                                this.v = nec.g(user2);
                            }
                        } else if (s67Var.p3() && user2 != null) {
                            if (!s67Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user2.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(s67Var, (TLRPC.TL_peerColorCollectible) peerColor6, wqbVar);
                                }
                            }
                            i4 = nec.f(user2);
                            if (i == 3) {
                                this.v = nec.g(user2);
                            }
                        } else if (!s67Var.n3() || chat == null) {
                            i4 = 0;
                        } else {
                            if (!s67Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor7 = chat.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(s67Var, (TLRPC.TL_peerColorCollectible) peerColor7, wqbVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long Z0 = s67Var.Z0();
                                if (Z0 >= 0) {
                                    TLRPC.User Y12 = ye7.t1(i3).Y1(Long.valueOf(Z0));
                                    F = nec.f(Y12);
                                    if (i == 3) {
                                        this.v = nec.g(Y12);
                                    }
                                } else {
                                    TLRPC.Chat N02 = ye7.t1(i3).N0(Long.valueOf(-Z0));
                                    F = de2.F(N02);
                                    if (i == 3) {
                                        this.v = de2.G(N02);
                                    }
                                }
                                i4 = F;
                            } else {
                                i4 = de2.F(chat);
                                if (i == 3) {
                                    this.v = de2.G(chat);
                                }
                            }
                        }
                    } else if (i == 3) {
                        this.v = peerColor.background_emoji_id;
                    }
                    i4 = f;
                }
                m(s67Var, i4, wqbVar);
                this.x = brb.p1(0.1f, this.z);
                this.y = this.z;
            } else if (i != 0 || (s67Var.e1 < 0 && ((message = s67Var.k) == null || s67Var.C == null || (messageReplyHeader = message.reply_to) == null || (!((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) || (message2 = (s67Var2 = s67Var.C).k) == null || message2.from_id == null || !(s67Var2.p3() || fh3.B(s67.B0(s67Var.k)) || s67Var.C.n3()))))) {
                this.i = false;
                this.j = false;
                int v04 = brb.v0(brb.Ld, wqbVar);
                this.B = v04;
                this.A = v04;
                this.z = v04;
                this.x = brb.p1(0.1f, v04);
                this.y = brb.v0(brb.Nd, wqbVar);
            } else {
                int i5 = s67Var.e1;
                if (i5 < 0) {
                    boolean B = fh3.B(s67.B0(s67Var.C.k));
                    s67 s67Var3 = s67Var.C;
                    if (B) {
                        if (s67Var3.O3()) {
                            user2 = aec.h(s67Var.C.K1).f();
                        }
                        if (user2 != null) {
                            i5 = nec.f(user2);
                            this.v = nec.g(user2);
                        }
                        i5 = 0;
                    } else if (s67Var3.p3()) {
                        TLRPC.User Y13 = ye7.t1(i3).Y1(Long.valueOf(s67Var.C.k.from_id.user_id));
                        if (!s67Var.O3() && i != 2 && Y13 != null) {
                            TLRPC.PeerColor peerColor8 = Y13.color;
                            if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(s67Var, (TLRPC.TL_peerColorCollectible) peerColor8, wqbVar);
                            }
                        }
                        if (Y13 != null) {
                            i5 = nec.f(Y13);
                            this.v = nec.g(Y13);
                        }
                        i5 = 0;
                    } else {
                        if (s67Var.C.n3()) {
                            TLRPC.Chat N03 = ye7.t1(i3).N0(Long.valueOf(s67Var.C.k.from_id.channel_id));
                            if (!s67Var.O3() && i != 2 && N03 != null) {
                                TLRPC.PeerColor peerColor9 = N03.color;
                                if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(s67Var, (TLRPC.TL_peerColorCollectible) peerColor9, wqbVar);
                                }
                            }
                            if (N03 != null) {
                                i5 = de2.F(N03);
                                this.v = de2.G(N03);
                            }
                        }
                        i5 = 0;
                    }
                }
                m(s67Var.C, i5, wqbVar);
                this.x = brb.p1(0.1f, this.z);
                this.y = this.z;
            }
        } else {
            long j = s67.n1(s67Var.k).user_id;
            TLRPC.User Y14 = j != 0 ? ye7.t1(i3).Y1(Long.valueOf(j)) : null;
            if (!s67Var.O3() && i != 2 && Y14 != null) {
                TLRPC.PeerColor peerColor10 = Y14.color;
                if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(s67Var, (TLRPC.TL_peerColorCollectible) peerColor10, wqbVar);
                }
            }
            if (Y14 != null) {
                i2 = nec.f(Y14);
                lmVar = lmVar2;
                this.v = nec.g(Y14);
            } else {
                lmVar = lmVar2;
                i2 = 0;
            }
            m(s67Var, i2, wqbVar);
            this.x = brb.p1(0.1f, this.z);
            this.y = this.z;
        }
        if (s67Var.O5()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = brb.v0(brb.Od, wqbVar);
        } else if (s67Var.O3() || i == 2) {
            if (i != 2 || s67Var.O3()) {
                int i6 = brb.Rb;
                Integer y0 = brb.y0(i6, wqbVar);
                if (y0 != null) {
                    v0 = y0.intValue();
                } else {
                    if (this.i || this.j) {
                        i6 = brb.Sb;
                    }
                    v0 = brb.v0(i6, wqbVar);
                }
                this.B = v0;
                this.A = v0;
                this.z = v0;
            } else {
                v0 = brb.v0(brb.gl, wqbVar);
                this.B = v0;
                this.A = v0;
                this.z = v0;
            }
            if (this.j) {
                this.V = true;
                this.z = brb.p1(0.2f, v0);
                this.A = brb.p1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = brb.p1(0.35f, v0);
            }
            this.x = brb.p1(a ? 0.12f : 0.1f, this.B);
            int i7 = brb.Tb;
            this.y = brb.v0(i7, wqbVar);
            if (s67Var.P2() && s67Var.O3()) {
                this.x = co2.l(brb.v0(brb.Oa, wqbVar), co2.l(brb.v0(brb.La, wqbVar), brb.v0(brb.ua, wqbVar)));
                this.y = brb.y0(i7, wqbVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = s67Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new um(hm.L(20.0f), 13, view, false);
            if (!(view instanceof bd2) ? view.isAttachedToWindow() : ((bd2) view).O0) {
                this.t.a();
            }
        }
        um umVar = this.t;
        if (umVar != null) {
            z = true;
            if (umVar.j(this.v, true)) {
                this.c0 = false;
            }
        } else {
            z = true;
        }
        um umVar2 = this.u;
        if (umVar2 != null) {
            umVar2.j(this.w, z);
        }
        this.C = h();
        return lmVar.a(this.y, false);
    }

    public final void b() {
        td9 td9Var;
        if (!this.R || this.U == asb.b) {
            return;
        }
        try {
            td9Var = this;
        } catch (Exception e) {
            e = e;
            td9Var = this;
        }
        try {
            td9Var.a(null, null, null, this.T, this.S);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            td9Var.R = false;
            fd4.g(exc, true);
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(hm.L((int) Math.floor(rha.U0 / 3.0f)), hm.L(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float L = hm.L(f2);
        fArr[3] = L;
        fArr[2] = L;
        float L2 = hm.L(f3);
        fArr[5] = L2;
        fArr[4] = L2;
        float max2 = Math.max(hm.L((int) Math.floor(rha.U0 / 3.0f)), hm.L(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        nm nmVar;
        float d;
        int i;
        um umVar;
        b();
        if (!z2) {
            int p1 = brb.p1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(p1);
            float[] fArr = this.e;
            if (k0f.a(fArr)) {
                float f2 = fArr[0];
                canvas.drawRoundRect(rectF, f2, f2, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        um umVar2 = this.t;
        if (umVar2 != null) {
            if (!this.c0) {
                Drawable drawable = umVar2.f[0];
                if ((drawable instanceof wm) && (nmVar = ((wm) drawable).k) != null && nmVar.C()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    d = this.L.d(z3);
                    if (d > 0.0f || this.r <= 0.0f) {
                    }
                    if (this.a0 == null) {
                        i = 0;
                        this.a0 = new sd9[]{new sd9(4.0f, -6.33f, 1.0f, 1.0f), new sd9(30.0f, 3.0f, 0.78f, 0.9f), new sd9(46.0f, -17.0f, 0.6f, 0.6f), new sd9(69.66f, -0.666f, 0.87f, 0.7f), new sd9(98.0f, -12.6f, 1.03f, 0.3f), new sd9(51.0f, 24.0f, 1.0f, 0.5f), new sd9(6.33f, 20.0f, 0.77f, 0.7f), new sd9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new sd9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                    } else {
                        i = 0;
                    }
                    canvas.save();
                    canvas.clipRect(rectF);
                    canvas.translate(0.0f, this.b0);
                    float max = Math.max(rectF.right - hm.L(15.0f), rectF.centerX());
                    if (z) {
                        max -= hm.L(12.0f);
                    }
                    float min = Math.min(rectF.centerY(), rectF.top + hm.L(21.0f));
                    um umVar3 = this.u;
                    if (umVar3 != null) {
                        umVar3.w = (int) (f * 255.0f);
                    }
                    this.t.k(Integer.valueOf(this.C));
                    int i2 = i;
                    while (true) {
                        sd9[] sd9VarArr = this.a0;
                        if (i2 >= sd9VarArr.length) {
                            canvas.restore();
                            return;
                        }
                        if (i2 != 0 || (umVar = this.u) == null || this.w == 0) {
                            umVar = this.t;
                        }
                        sd9 sd9Var = sd9VarArr[i2];
                        if (!sd9Var.e || z) {
                            umVar.w = (int) ((umVar == this.u ? 1.0f : 0.3f) * 255.0f * sd9Var.d * this.r);
                            float L = max - hm.L(sd9Var.a);
                            float L2 = hm.L(sd9Var.b) + min;
                            float L3 = hm.L(10.0f) * sd9Var.c * d;
                            umVar.setBounds((int) (L - L3), (int) (L2 - L3), (int) (L + L3), (int) (L2 + L3));
                            umVar.draw(canvas);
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
        int L;
        int i;
        int i2;
        float f3;
        b();
        int floor = (int) Math.floor(rha.U0 / (this.s ? 2.0f : 3.0f));
        float max = rectF.left + Math.max(hm.L(3.0f), hm.L(floor << 1));
        int a = this.F.a(this.z, false);
        int p1 = brb.p1(f, a);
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
            canvas.clipRect(f4, rectF2.top, hm.L(3.0f) + f4, rectF2.bottom);
            float f5 = floor;
            canvas.drawRoundRect(rectF2, hm.L(f5), hm.L(f5), paint);
            paint.setAlpha(alpha);
            i();
            float pow = ((float) Math.pow((this.X / 240.0f) / 4.0f, 0.8500000238418579d)) * 4.0f;
            rectF2.set(rectF.left, (hm.R1(0.0f, 1.0f - r53.i.getInterpolation(owe.a(((Math.max(pow, 0.5f) + 1.5f) % 3.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top, rectF.left + hm.L(6.0f), (hm.R1(1.0f, 1.0f - r53.g.getInterpolation(owe.a((((pow + 1.5f) % 3.5f) - 1.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top);
            canvas.drawRoundRect(rectF2, hm.L(4.0f), hm.L(4.0f), paint);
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
            canvas.clipRect(f6, rectF2.top, hm.L(3.0f) + f6, rectF2.bottom);
            float f7 = floor;
            canvas.drawRoundRect(rectF2, hm.L(f7), hm.L(f7), paint);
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
            L = hm.L(18.99f);
            i = height2 % L;
            if (i != 0) {
            }
            i2 = 0;
        } else {
            f2 = 12.66f;
            height = rectF.height();
            int height3 = (int) rectF.height();
            L = hm.L(12.66f);
            i = height3 % L;
            if (i != 0) {
            }
            i2 = 0;
        }
        float e = ((((this.N.e(false, this.q * 425) + this.Y) + (this.V ? 100 : 0)) / 1000.0f) * hm.L(30.0f)) % (height - i2);
        int a2 = this.G.a(this.A, false);
        int a3 = this.H.a(this.B, false);
        int p12 = brb.p1(f, a);
        int l = co2.l(brb.p1(d2 * f, a2), p12);
        int l2 = this.j ? co2.l(brb.p1(f * d3, a3), p12) : 0;
        int round = Math.round(hm.N(6.33f));
        int max2 = Math.max(1, hm.L(3.0f));
        int L2 = this.j ? hm.L(18.99f) : hm.L(f2);
        Bitmap bitmap = this.k;
        Paint paint2 = this.c;
        if (bitmap != null && this.l == p12 && this.m == l && this.n == l2) {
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
        this.m = l;
        this.n = l2;
        this.p = this.j;
        this.o = round;
        Bitmap bitmap2 = this.k;
        if (bitmap2 == null || bitmap2.getWidth() != max2 || this.k.getHeight() != L2) {
            Bitmap bitmap3 = this.k;
            if (bitmap3 != null) {
                bitmap3.recycle();
            }
            this.k = Bitmap.createBitmap(max2, L2, Bitmap.Config.ARGB_8888);
            paint2.setShader(new BitmapShader(this.k, Shader.TileMode.CLAMP, Shader.TileMode.REPEAT));
        }
        Utilities.drawReplyLinePattern(this.k, p12, l, l2, round, this.j);
        Matrix matrix = this.d;
        matrix.setTranslate(0.0f, -e);
        paint2.getShader().setLocalMatrix(matrix);
        paint2.setAlpha(op7.d4);
        rectF2.set(0.0f, 0.0f, f3 - rectF.left, rectF.bottom - rectF.top);
        float f8 = rectF2.left;
        canvas.clipRect(f8, rectF2.top, hm.L(3.0f) + f8, rectF2.bottom);
        float f9 = floor;
        canvas.drawRoundRect(rectF2, hm.L(f9), hm.L(f9), paint2);
        canvas.restore();
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        uc6 uc6Var;
        float max = Math.max(hm.L((int) Math.floor(rha.U0 / 3.0f)), hm.L(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float L = hm.L(f2);
        fArr[3] = L;
        fArr[2] = L;
        float L2 = hm.L(f3);
        fArr[5] = L2;
        fArr[4] = L2;
        float max2 = Math.max(hm.L((int) Math.floor(rha.U0 / 3.0f)), hm.L(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((uc6Var = this.h) == null || !uc6Var.d())) {
            uc6 uc6Var2 = this.h;
            if (uc6Var2 != null) {
                uc6Var2.b = -1L;
                return;
            }
            return;
        }
        uc6 uc6Var3 = this.h;
        if (uc6Var3 == null) {
            uc6Var3 = new uc6();
            this.h = uc6Var3;
            uc6Var3.D = true;
            uc6Var3.t = 3.5f;
            uc6Var3.u = 0.5f;
        }
        uc6Var3.g(brb.p1(0.1f, this.z), brb.p1(0.3f, this.z), brb.p1(0.3f, this.z), brb.p1(1.25f, this.z));
        this.h.e(rectF);
        this.h.i(fArr);
        this.h.x.setStrokeWidth(hm.L(1.0f));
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
        um umVar = this.t;
        if (umVar != null) {
            umVar.d.e(true, 1.0f);
        }
    }

    public final int l(s67 s67Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, wqb wqbVar) {
        boolean a = wqbVar != null ? wqbVar.a() : brb.I.o();
        int i = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
        ArrayList<Integer> arrayList = (!a || (tL_peerColorCollectible.flags & 2) == 0) ? tL_peerColorCollectible.colors : tL_peerColorCollectible.dark_colors;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        if (this.Q != tL_peerColorCollectible.collectible_id) {
            int e1 = s67Var != null ? s67Var.e1() : 0;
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
        this.x = brb.p1(0.1f, i2);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        View view = this.D;
        if (j != 0 && this.t == null && view != null) {
            this.t = new um(hm.L(20.0f), 13, view, false);
            if (!(view instanceof bd2) ? view.isAttachedToWindow() : ((bd2) view).O0) {
                this.t.a();
            }
        }
        um umVar = this.t;
        if (umVar != null && umVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new um(hm.L(20.0f), 13, view, false);
            if (!(view instanceof bd2) ? view.isAttachedToWindow() : ((bd2) view).O0) {
                this.u.a();
            }
        }
        um umVar2 = this.u;
        if (umVar2 != null) {
            umVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(s67 s67Var, int i, wqb wqbVar) {
        if (wqbVar != null) {
            wqbVar.a();
        } else {
            brb.h1();
        }
        if (this.P != i) {
            int e1 = s67Var != null ? s67Var.e1() : 0;
            if (e1 == this.O) {
                this.q++;
            }
            this.Q = 0L;
            this.P = i;
            this.O = e1;
        }
        if (i < 7) {
            int v0 = brb.v0(brb.r8[i], wqbVar);
            this.B = v0;
            this.A = v0;
            this.z = v0;
            this.j = false;
            this.i = false;
            return;
        }
        pe7 pe7Var = ye7.t1(s67Var != null ? s67Var.K1 : aec.t0).F3;
        oe7 d = pe7Var != null ? pe7Var.d(i) : null;
        if (d == null) {
            int v02 = brb.v0((s67Var == null || !s67Var.O3()) ? brb.Ld : brb.Rb, wqbVar);
            this.B = v02;
            this.A = v02;
            this.z = v02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = d.e(0, wqbVar);
        this.A = d.e(1, wqbVar);
        int e = d.e(2, wqbVar);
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

    public final int n(wqb wqbVar) {
        View view;
        this.R = false;
        int i = brb.q7;
        this.y = brb.v0(i, wqbVar);
        this.z = brb.v0(i, wqbVar);
        this.i = false;
        this.j = false;
        this.x = brb.p1(0.1f, brb.v0(i, wqbVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new um(hm.L(20.0f), 13, view, false);
            if (!(view instanceof bd2) ? view.isAttachedToWindow() : ((bd2) view).O0) {
                this.t.a();
            }
        }
        um umVar = this.t;
        if (umVar != null && umVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        uc6 uc6Var;
        boolean z2 = this.W;
        if (z) {
            if (!z2 && (uc6Var = this.h) != null) {
                uc6Var.c = -1L;
                uc6Var.b = -1L;
            }
        } else if (z2) {
            this.X = 0.0f;
            uc6 uc6Var2 = this.h;
            if (uc6Var2 != null) {
                uc6Var2.a();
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
        this.x = brb.p1(z ? 0.12f : 0.1f, i);
        this.C = i;
    }
}
