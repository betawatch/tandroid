// default package

import android.R;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.util.StateSet;
import android.view.MotionEvent;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l05 {
    public static final HashMap Y;
    public StaticLayout A;
    public TextPaint B;
    public TextPaint C;
    public TextPaint D;
    public TextPaint E;
    public TextPaint F;
    public Paint G;
    public TextPaint H;
    public Paint I;
    public Paint J;
    public Paint K;
    public Paint L;
    public RectF M;
    public RectF N;
    public Rect O;
    public Rect P;
    public int[] Q;
    public int R;
    public km9 S;
    public n57 T;
    public boolean U;
    public ImageReceiver[] a;
    public md0[] b;
    public final nb2 c;
    public ImageReceiver d;
    public CharSequence[] e;
    public jlb[] f;
    public float[] g;
    public boolean[] h;
    public Rect[] i;
    public boolean[] j;
    public int m;
    public float n;
    public String o;
    public int p;
    public int q;
    public int r;
    public int s;
    public Drawable t;
    public String u;
    public int v;
    public StaticLayout w;
    public StaticLayout x;
    public StaticLayout y;
    public StaticLayout z;
    public int k = 0;
    public int l = 0;
    public int V = -1;
    public boolean W = false;
    public boolean X = false;

    static {
        HashMap hashMap = new HashMap();
        Y = hashMap;
        b50.s(1, hashMap, "1⃣", 3, "2⃣");
        b50.s(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public l05(nb2 nb2Var) {
        this.c = nb2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        n57 n57Var = this.T;
        if (n57Var != null && n57Var.I3()) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (motionEvent.getAction() == 0) {
                int i = 0;
                while (true) {
                    Rect[] rectArr = this.i;
                    if (i < rectArr.length) {
                        if (rectArr[i].contains(x, y)) {
                            this.V = i;
                            this.S.setHotspot(x, y);
                            this.W = true;
                            c(true);
                            return true;
                        }
                        i++;
                    } else if (this.P.contains(x, y)) {
                        this.X = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.W) {
                    nb2 nb2Var = this.c;
                    if (nb2Var.getDelegate() != null) {
                        nb2Var.getDelegate().F0(nb2Var, this.V);
                    }
                    nb2Var.playSoundEffect(0);
                    c(false);
                    this.W = false;
                }
                if (this.X) {
                    this.X = false;
                    n57 n57Var2 = this.T;
                    if (n57Var2 != null && n57Var2.k != null) {
                        cp0.e(n57Var2, new fe2(n57Var2, (byte) 5), new rn0((byte) 1));
                        return false;
                    }
                }
            } else if (motionEvent.getAction() != 2 && motionEvent.getAction() == 3) {
                if (this.W) {
                    c(false);
                }
                this.W = false;
                this.X = false;
            }
        }
        return false;
    }

    public final void b(Canvas canvas, int i, int i2, ave aveVar) {
        float f;
        float f2;
        int e;
        int i3;
        Canvas canvas2 = canvas;
        n57 n57Var = this.T;
        if (n57Var == null || !n57Var.I3()) {
            return;
        }
        km9 km9Var = this.S;
        nb2 nb2Var = this.c;
        int i4 = 0;
        if (km9Var == null) {
            int v0 = eve.v0(null, eve.c6, false);
            this.R = v0;
            km9 W = eve.W(v0, 12, 12);
            this.S = W;
            W.setCallback(nb2Var);
        }
        this.E.setColor(eve.i2.getColor());
        this.F.setColor(eve.q1(0.45f, eve.i2.getColor()));
        this.G.setColor(eve.q1(0.15f, eve.i2.getColor()));
        this.H.setColor(eve.i2.getColor());
        boolean c4 = this.T.c4();
        TextPaint textPaint = this.D;
        if (c4) {
            int i5 = eve.Ib;
            textPaint.setColor(eve.u0(i5, aveVar));
            this.I.setColor(eve.u0(i5, aveVar));
            this.J.setColor(eve.u0(eve.Lb, aveVar));
        } else {
            int i6 = eve.vd;
            textPaint.setColor(eve.u0(i6, aveVar));
            this.I.setColor(eve.u0(i6, aveVar));
            this.J.setColor(eve.u0(eve.Fd, aveVar));
        }
        if (this.U) {
            this.I.setColor(eve.u0(eve.Ok, aveVar));
        }
        canvas2.save();
        int M = i2 - pm.M(4.0f);
        canvas2.translate(M, i);
        this.P.set(M, i, this.l + M, this.k + i);
        canvas2.saveLayer(0.0f, 0.0f, this.l, this.k, this.K, 31);
        this.d.g(canvas2);
        float f3 = this.l / 2.0f;
        float M2 = pm.M(106.0f);
        int M3 = pm.M(12.0f) + this.O.width();
        int M4 = pm.M(10.0f) + this.O.height();
        this.M.set(f3 - ((pm.M(2.0f) + M3) / 2.0f), M2 - ((pm.M(2.0f) + M4) / 2.0f), ((pm.M(2.0f) + M3) / 2.0f) + f3, ((pm.M(2.0f) + M4) / 2.0f) + M2);
        canvas2.drawRoundRect(this.M, pm.M(11.0f), pm.M(11.0f), this.L);
        float f4 = M3 / 2.0f;
        float f5 = M4 / 2.0f;
        this.M.set(f3 - f4, M2 - f5, f3 + f4, M2 + f5);
        canvas2.drawRoundRect(this.M, pm.M(10.0f), pm.M(10.0f), this.I);
        Drawable drawable = this.t;
        if (drawable != null) {
            drawable.setBounds(pm.M(5.0f) + ((int) this.M.left), ((int) this.M.centerY()) - pm.M(6.96f), pm.M(21.24f) + ((int) this.M.left), pm.M(6.96f) + ((int) this.M.centerY()));
            this.t.draw(canvas2);
        }
        canvas2.drawText(this.u, this.M.centerX() + pm.M(this.U ? 8.0f : 0.0f), this.M.centerY() + pm.M(4.0f), this.U ? this.C : this.B);
        canvas2.restore();
        canvas2.translate(0.0f, pm.M(128.0f));
        int M5 = pm.M(128.0f) + i;
        canvas2.save();
        canvas2.translate(this.v / 2.0f, 0.0f);
        this.w.draw(canvas2);
        canvas2.translate(0.0f, this.p);
        float f6 = 6.0f;
        if (this.x != null) {
            canvas2.restore();
            canvas2.save();
            float M6 = (this.p + this.m) - pm.M(6.0f);
            float f7 = this.l / 2.0f;
            canvas2.drawText(this.o, f7, M6, this.F);
            f = 16.0f;
            canvas2.drawLine(pm.M(17.0f), M6 - pm.M(4.0f), (f7 - (this.n / 2.0f)) - pm.M(6.0f), M6 - pm.M(4.0f), this.G);
            canvas2 = canvas;
            canvas2.drawLine(pm.M(6.0f) + (this.n / 2.0f) + f7, M6 - pm.M(4.0f), this.l - pm.M(16.0f), M6 - pm.M(4.0f), this.G);
            canvas2.translate((this.l - this.x.getWidth()) / 2.0f, this.p);
            this.x.draw(canvas2);
            canvas2.restore();
            canvas2.save();
            canvas2.translate(this.v / 2.0f, this.m + this.p);
        } else {
            f = 16.0f;
        }
        this.y.draw(canvas2);
        canvas2.restore();
        canvas2.translate(0.0f, pm.M(6.0f) + this.q);
        int u = s98.u(6.0f, this.q, M5);
        int i7 = 0;
        int i8 = 0;
        while (true) {
            boolean[] zArr = this.j;
            if (i7 >= zArr.length) {
                break;
            }
            if (zArr[i7]) {
                canvas2.save();
                int i9 = i7;
                float f8 = 0.0f;
                while (true) {
                    f2 = f6;
                    f8 += this.g[i9] + pm.M(40.0f);
                    i9++;
                    boolean[] zArr2 = this.j;
                    if (i9 >= zArr2.length || this.h[i9] || !zArr2[i9]) {
                        break;
                    } else {
                        f6 = f2;
                    }
                }
                float f9 = f3 - (f8 / 2.0f);
                canvas2.translate(f9, 0.0f);
                int i10 = ((int) f9) + M;
                int i11 = i7;
                while (true) {
                    jlb jlbVar = this.f[i11];
                    if (this.T.c4()) {
                        e = eve.u0(eve.Ib, aveVar);
                    } else {
                        int F = lc2.F(jlbVar);
                        if (F < 7) {
                            e = eve.u0(eve.l8[F], aveVar);
                        } else {
                            vz0 vz0Var = rd7.w1(yhf.w0).K3;
                            hd7 g = vz0Var == null ? null : vz0Var.g(F);
                            e = g != null ? g.e(i4, aveVar) : eve.u0(eve.l8[i4], aveVar);
                        }
                    }
                    int i12 = this.V;
                    i3 = (i12 < 0 || i12 != i11) ? i8 : e;
                    this.D.setColor(e);
                    this.J.setColor(e);
                    this.J.setAlpha(25);
                    this.a[i11].g(canvas2);
                    CharSequence charSequence = this.e[i11];
                    int i13 = i10;
                    canvas2.drawText(charSequence, 0, charSequence.length(), pm.M(30.0f), pm.M(f), this.D);
                    this.N.set(0.0f, 0.0f, this.g[i11] + pm.M(40.0f), pm.M(24.0f));
                    canvas2.drawRoundRect(this.N, pm.M(12.0f), pm.M(12.0f), this.J);
                    float f10 = i13;
                    this.i[i11].set(i13, u, (int) (this.N.width() + f10), pm.M(24.0f) + u);
                    canvas2.translate(this.N.width() + pm.M(f2), 0.0f);
                    i10 = (int) (this.N.width() + pm.M(f2) + f10);
                    i11++;
                    boolean[] zArr3 = this.j;
                    if (i11 >= zArr3.length || this.h[i11] || !zArr3[i11]) {
                        break;
                    }
                    i8 = i3;
                    i4 = 0;
                }
                canvas2.restore();
                canvas2.translate(0.0f, pm.M(30.0f));
                u += pm.M(30.0f);
                i7 = i11;
                i8 = i3;
                i4 = 0;
                f6 = f2;
            } else {
                i7++;
                i4 = 0;
            }
        }
        float f11 = f6;
        if (this.A != null) {
            canvas2.save();
            canvas2.translate((this.l - this.A.getWidth()) / 2.0f, pm.M(4.0f));
            this.A.draw(canvas2);
            canvas2.restore();
            canvas2.translate(0.0f, this.s);
        }
        canvas2.translate(0.0f, pm.M(f11));
        canvas2.save();
        canvas2.translate(this.v / 2.0f, 0.0f);
        this.z.draw(canvas2);
        canvas2.restore();
        canvas2.restore();
        if (this.V >= 0) {
            int q1 = eve.q1(eve.I.o() ? 0.12f : 0.1f, i8);
            if (this.R != q1) {
                km9 km9Var2 = this.S;
                this.R = q1;
                eve.G1(km9Var2, q1, true);
            }
            this.S.setBounds(this.i[this.V]);
            this.S.setCallback(nb2Var);
        }
    }

    public final void c(boolean z) {
        km9 km9Var;
        n57 n57Var = this.T;
        if (n57Var == null || !n57Var.I3() || (km9Var = this.S) == null) {
            return;
        }
        nb2 nb2Var = this.c;
        if (!z) {
            km9Var.setState(StateSet.NOTHING);
            nb2Var.invalidate();
        } else {
            km9Var.setCallback(new yo(this, (byte) 5));
            this.S.setState(this.Q);
            nb2Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v57 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [int] */
    /* JADX WARN: Type inference failed for: r9v47 */
    public final void d(int i, int i2, n57 n57Var) {
        float f;
        boolean z;
        float f2;
        dsb dsbVar;
        String str;
        String str2;
        this.T = null;
        this.w = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = null;
        boolean z2 = false;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0.0f;
        if (n57Var.I3()) {
            this.T = n57Var;
            float f3 = 12.0f;
            boolean z3 = true;
            if (this.B == null) {
                this.B = new TextPaint(1);
                this.C = new TextPaint(1);
                this.D = new TextPaint(1);
                this.E = new TextPaint(1);
                this.F = new TextPaint(1);
                this.G = new Paint(1);
                this.H = new TextPaint(1);
                this.I = new Paint(1);
                this.J = new Paint(1);
                this.K = new Paint();
                this.L = new Paint();
                this.M = new RectF();
                this.N = new RectF();
                this.O = new Rect();
                this.P = new Rect();
                this.Q = new int[]{R.attr.state_enabled, R.attr.state_pressed};
                this.e = new CharSequence[10];
                this.f = new jlb[10];
                this.g = new float[10];
                this.h = new boolean[10];
                this.i = new Rect[10];
                ImageReceiver imageReceiver = new ImageReceiver(this.c);
                this.d = imageReceiver;
                imageReceiver.C1 = true;
                Paint paint = this.L;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint.setXfermode(new PorterDuffXfermode(mode));
                this.B.setTypeface(pm.o());
                this.B.setXfermode(new PorterDuffXfermode(mode));
                this.B.setTextSize(pm.M(12.0f));
                TextPaint textPaint = this.B;
                Paint.Align align = Paint.Align.CENTER;
                textPaint.setTextAlign(align);
                this.C.setTypeface(pm.o());
                this.C.setTextSize(pm.M(12.0f));
                this.C.setTextAlign(align);
                this.C.setColor(-1);
                this.D.setTypeface(pm.o());
                this.D.setTextSize(pm.M(13.0f));
                this.H.setTextSize(pm.M(13.0f));
                this.E.setTextSize(pm.M(14.0f));
                this.F.setTextSize(pm.M(14.0f));
                this.F.setTextAlign(align);
            }
            float f4 = 18.0f;
            if (this.a == null) {
                this.a = new ImageReceiver[10];
                this.b = new md0[10];
                this.j = new boolean[10];
                int i3 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = this.a;
                    if (i3 >= imageReceiverArr.length) {
                        break;
                    }
                    imageReceiverArr[i3] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver2 = this.a[i3];
                    imageReceiver2.C1 = true;
                    imageReceiver2.o0(pm.M(12.0f));
                    this.b[i3] = new md0((ave) null);
                    this.b[i3].s(pm.M(18.0f));
                    this.i[i3] = new Rect();
                    i3++;
                }
            }
            sec secVar = (sec) n57Var.k.media;
            String str3 = yhf.h(yhf.w0).f0;
            int i4 = yhf.w0;
            if (str3 == null) {
                ut6.e0(i4).C();
                f = 12.0f;
                z = true;
                f2 = 18.0f;
            } else {
                jpd r0 = ut6.e0(i4).r0(str3);
                if (r0 == null) {
                    r0 = ut6.e0(yhf.w0).p0(str3);
                }
                if (r0 != null) {
                    String str4 = (String) Y.get(Integer.valueOf(secVar.months));
                    ArrayList<tzc> arrayList = r0.packs;
                    int size = arrayList.size();
                    dsbVar = null;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size) {
                            f = f3;
                            z = z3;
                            f2 = f4;
                            break;
                        }
                        tzc tzcVar = arrayList.get(i5);
                        i5++;
                        tzc tzcVar2 = tzcVar;
                        f = f3;
                        if (Objects.equals(tzcVar2.emoticon, str4)) {
                            ArrayList<Long> arrayList2 = tzcVar2.documents;
                            int size2 = arrayList2.size();
                            f2 = f4;
                            ?? r9 = z2;
                            while (true) {
                                if (r9 >= size2) {
                                    str = str4;
                                    z = z3;
                                    break;
                                }
                                Long l = arrayList2.get(r9);
                                int i6 = r9 + 1;
                                long longValue = l.longValue();
                                ArrayList<dsb> arrayList3 = r0.documents;
                                int size3 = arrayList3.size();
                                z = z3;
                                ?? r8 = z2;
                                while (true) {
                                    if (r8 >= size3) {
                                        str = str4;
                                        break;
                                    }
                                    dsb dsbVar2 = arrayList3.get(r8);
                                    int i7 = r8 + 1;
                                    dsb dsbVar3 = dsbVar2;
                                    ArrayList<dsb> arrayList4 = arrayList3;
                                    str = str4;
                                    if (dsbVar3.id == longValue) {
                                        dsbVar = dsbVar3;
                                        break;
                                    } else {
                                        str4 = str;
                                        arrayList3 = arrayList4;
                                        r8 = i7;
                                    }
                                }
                                if (dsbVar != null) {
                                    break;
                                }
                                z3 = z;
                                str4 = str;
                                z2 = false;
                                r9 = i6;
                            }
                        } else {
                            str = str4;
                            z = z3;
                            f2 = f4;
                        }
                        if (dsbVar != null) {
                            break;
                        }
                        f3 = f;
                        f4 = f2;
                        z3 = z;
                        str4 = str;
                        z2 = false;
                    }
                    if (dsbVar != null || r0.documents.isEmpty()) {
                        z2 = false;
                    } else {
                        z2 = false;
                        dsbVar = r0.documents.get(0);
                    }
                } else {
                    f = 12.0f;
                    z = true;
                    f2 = 18.0f;
                    dsbVar = null;
                }
                if (dsbVar != null) {
                    aeb f5 = iuh.f(dsbVar.thumbs, eve.W6, 0.2f, z2);
                    if (f5 != null) {
                        f5.d = 512;
                        f5.e = 512;
                    }
                    this.d.b0(vo5.b(dsbVar), "160_160_firstframe", f5, "tgs", r0, 1);
                } else {
                    ut6.e0(yhf.w0).f1(str3, false, r0 == null ? z : false);
                }
            }
            sec secVar2 = (sec) n57Var.k.media;
            this.U = (secVar2.flags & 32) != 0 ? z : false;
            int size4 = secVar2.channels.size();
            ImageReceiver[] imageReceiverArr2 = this.a;
            if (imageReceiverArr2.length < size4) {
                int length = imageReceiverArr2.length;
                this.a = (ImageReceiver[]) Arrays.copyOf(imageReceiverArr2, size4);
                this.b = (md0[]) Arrays.copyOf(this.b, size4);
                this.j = Arrays.copyOf(this.j, size4);
                this.e = (CharSequence[]) Arrays.copyOf(this.e, size4);
                this.g = Arrays.copyOf(this.g, size4);
                this.h = Arrays.copyOf(this.h, size4);
                this.i = (Rect[]) Arrays.copyOf(this.i, size4);
                this.f = (jlb[]) Arrays.copyOf(this.f, size4);
                int i8 = length - 1;
                while (i8 < size4) {
                    this.a[i8] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver3 = this.a[i8];
                    imageReceiver3.C1 = z;
                    imageReceiver3.o0(pm.M(f));
                    this.b[i8] = new md0((ave) null);
                    this.b[i8].s(pm.M(f2));
                    this.i[i8] = new Rect();
                    i8++;
                    z = true;
                }
            }
            int M = pm.M(148.0f);
            int S0 = pm.S1() ? pm.S0() - pm.M(80.0f) : i - pm.M(80.0f);
            rd7 w1 = rd7.w1(yhf.w0);
            boolean z32 = n57.z3(n57Var.k);
            a9c a9cVar = n57Var.k;
            boolean V = lc2.V(w1.O0(Long.valueOf(-n57.G1(z32 ? a9cVar.fwd_from.from_id : a9cVar.peer_id))));
            SpannableStringBuilder X2 = pm.X2(md6.M0(2131753348, null));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(X2);
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.05f), 0, X2.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (this.U) {
                spannableStringBuilder2.append((CharSequence) pm.X2(md6.H(',', "BoostingStarsGiveawayMsgInfoPlural1", (int) secVar2.stars)));
                spannableStringBuilder2.append((CharSequence) "\n");
                spannableStringBuilder2.append((CharSequence) pm.X2(md6.G(secVar2.quantity, "BoostingStarsGiveawayMsgInfoPlural2", new Object[0])));
            } else {
                spannableStringBuilder2.append((CharSequence) pm.X2(md6.H(',', "BoostingGiveawayMsgInfoPlural1", secVar2.quantity)));
                spannableStringBuilder2.append((CharSequence) "\n");
                spannableStringBuilder2.append((CharSequence) pm.X2(md6.G(secVar2.quantity, "BoostingGiveawayMsgInfoPlural2", md6.G(secVar2.months, "BoldMonths", new Object[0]))));
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
            spannableStringBuilder3.append((CharSequence) "\n\n");
            spannableStringBuilder3.setSpan(new RelativeSizeSpan(0.4f), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
            SpannableStringBuilder X22 = pm.X2(md6.M0(2131753365, "BoostingGiveawayMsgParticipants"));
            spannableStringBuilder3.append((CharSequence) X22);
            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.05f), spannableStringBuilder2.length() + 2, X22.length() + spannableStringBuilder2.length() + 2, 33);
            spannableStringBuilder3.append((CharSequence) "\n");
            if (secVar2.only_new_subscribers) {
                spannableStringBuilder3.append((CharSequence) md6.G(secVar2.channels.size(), V ? "BoostingGiveawayMsgNewSubsPlural" : "BoostingGiveawayMsgNewSubsGroupPlural", new Object[0]));
            } else {
                spannableStringBuilder3.append((CharSequence) md6.G(secVar2.channels.size(), V ? "BoostingGiveawayMsgAllSubsPlural" : "BoostingGiveawayMsgAllSubsGroupPlural", new Object[0]));
            }
            SpannableStringBuilder X23 = pm.X2(md6.M0(2131753123, "BoostingWinnersDate"));
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(X23);
            spannableStringBuilder4.setSpan(new RelativeSizeSpan(1.05f), 0, X23.length(), 33);
            Date date = new Date(secVar2.until_date * 1000);
            String format = md6.D0().r0().format(date);
            String format2 = md6.D0().o0().format(date);
            spannableStringBuilder4.append((CharSequence) "\n");
            spannableStringBuilder4.append((CharSequence) md6.a0("formatDateAtTime", null, 2131742030, format, format2));
            TextPaint textPaint2 = this.E;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            float M2 = pm.M(2.0f);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.w = pya.c(spannableStringBuilder, textPaint2, S0, alignment, M2, truncateAt, S0, 10, true);
            this.y = pya.c(spannableStringBuilder3, this.E, S0, alignment, pm.M(2.0f), truncateAt, S0, 10, true);
            this.z = pya.c(spannableStringBuilder4, this.E, S0, alignment, pm.M(3.0f), truncateAt, S0, 10, true);
            int i9 = 0;
            for (int i10 = 0; i10 < this.w.getLineCount(); i10++) {
                i9 = (int) Math.max(i9, Math.ceil(this.w.getLineWidth(i10)));
            }
            for (int i11 = 0; i11 < this.y.getLineCount(); i11++) {
                i9 = (int) Math.max(i9, Math.ceil(this.y.getLineWidth(i11)));
            }
            for (int i12 = 0; i12 < this.z.getLineCount(); i12++) {
                i9 = (int) Math.max(i9, Math.ceil(this.z.getLineWidth(i12)));
            }
            if (i9 < pm.M(180.0f)) {
                i9 = pm.M(180.0f);
            }
            int i13 = i9;
            String str5 = secVar2.prize_description;
            if (str5 != null && !str5.isEmpty()) {
                StaticLayout c = pya.c(lw3.m(pm.X2(md6.G(secVar2.quantity, "BoostingGiveawayMsgPrizes", secVar2.prize_description)), this.H.getFontMetricsInt(), false, null, 0), this.E, i13, Layout.Alignment.ALIGN_CENTER, pm.M(2.0f), TextUtils.TruncateAt.END, i13, 20, true);
                this.x = c;
                this.m = pm.M(22.0f) + c.getLineBottom(c.getLineCount() - 1);
                String M0 = md6.M0(2131753361, null);
                this.o = M0;
                this.n = this.F.measureText(M0, 0, M0.length());
            }
            if (secVar2.countries_iso2.size() > 0) {
                ArrayList arrayList5 = new ArrayList();
                ArrayList<String> arrayList6 = secVar2.countries_iso2;
                int size5 = arrayList6.size();
                int i14 = 0;
                while (i14 < size5) {
                    String str6 = arrayList6.get(i14);
                    i14++;
                    String str7 = str6;
                    String displayCountry = new Locale("", str7).getDisplayCountry(Locale.getDefault());
                    String E0 = md6.E0(str7);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    if (E0 != null) {
                        spannableStringBuilder5.append((CharSequence) E0).append((CharSequence) " ");
                    }
                    spannableStringBuilder5.append((CharSequence) displayCountry);
                    arrayList5.add(spannableStringBuilder5);
                }
                if (!arrayList5.isEmpty()) {
                    this.A = pya.c(lw3.m(pm.X2(md6.a0("BoostingGiveAwayFromCountries", null, 2131753448, TextUtils.join(", ", arrayList5))), this.H.getFontMetricsInt(), false, null, 0), this.H, i13, Layout.Alignment.ALIGN_CENTER, 0.0f, TextUtils.TruncateAt.END, i13, 10, true);
                }
            }
            int max = Math.max(i2, Math.min(pm.M(38.0f) + i13, S0));
            this.v = max - S0;
            float f6 = max;
            float f7 = M;
            float f8 = f7 / 2.0f;
            this.d.g0((f6 / 2.0f) - f8, pm.M(42.0f) - f8, f7, f7);
            int M3 = pm.M(5.0f) + this.w.getLineBottom(r1.getLineCount() - 1);
            this.p = M3;
            this.q = this.y.getLineBottom(r1.getLineCount() - 1) + M3 + this.m;
            this.r = this.z.getLineBottom(r1.getLineCount() - 1);
            StaticLayout staticLayout = this.A;
            int lineBottom = staticLayout != null ? staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + pm.M(f) : 0;
            this.s = lineBottom;
            int i15 = this.k + this.q + lineBottom + this.r;
            this.k = i15;
            this.k = pm.M(128.0f) + i15;
            this.l = max;
            if (this.U) {
                if (this.t == null) {
                    this.t = b50.e(a.b, org.telegram.messenger.beta.R.drawable.filled_giveaway_stars);
                }
                str2 = md6.E((int) secVar2.stars, ',');
                this.u = str2;
            } else {
                this.t = null;
                str2 = "x" + secVar2.quantity;
                this.u = str2;
            }
            this.B.getTextBounds(str2, 0, str2.length(), this.O);
            if (secVar2.stars != 0) {
                Rect rect = this.O;
                rect.right = pm.M(20.0f) + rect.right;
            }
            Arrays.fill(this.j, false);
            this.k = pm.M(30.0f) + this.k;
            ArrayList arrayList7 = new ArrayList(secVar2.channels.size());
            ArrayList<Long> arrayList8 = secVar2.channels;
            int size6 = arrayList8.size();
            int i16 = 0;
            while (i16 < size6) {
                Long l2 = arrayList8.get(i16);
                i16++;
                Long l3 = l2;
                if (rd7.w1(yhf.w0).O0(l3) != null) {
                    arrayList7.add(l3);
                }
            }
            float f9 = 0.0f;
            for (int i17 = 0; i17 < arrayList7.size(); i17++) {
                Long l4 = (Long) arrayList7.get(i17);
                long longValue2 = l4.longValue();
                jlb O0 = rd7.w1(yhf.w0).O0(l4);
                if (O0 != null) {
                    this.j[i17] = true;
                    this.f[i17] = O0;
                    this.e[i17] = TextUtils.ellipsize(lw3.m(O0.title, this.D.getFontMetricsInt(), false, null, 0), this.D, 0.8f * f6, TextUtils.TruncateAt.END);
                    float[] fArr = this.g;
                    TextPaint textPaint3 = this.D;
                    CharSequence charSequence = this.e[i17];
                    fArr[i17] = textPaint3.measureText(charSequence, 0, charSequence.length());
                    float M4 = this.g[i17] + pm.M(40.0f);
                    f9 += M4;
                    boolean[] zArr = this.h;
                    if (i17 > 0) {
                        boolean z4 = f9 > 0.9f * f6;
                        zArr[i17] = z4;
                        if (z4) {
                            this.k = pm.M(30.0f) + this.k;
                            f9 = M4;
                        }
                    } else {
                        zArr[i17] = false;
                    }
                    this.b[i17].o(O0);
                    this.a[i17].S(O0, this.b[i17], null);
                    this.a[i17].g0(0.0f, 0.0f, pm.M(24.0f), pm.M(24.0f));
                } else {
                    this.f[i17] = null;
                    this.j[i17] = false;
                    this.e[i17] = "";
                    this.h[i17] = false;
                    this.g[i17] = pm.M(20.0f);
                    this.b[i17].j(longValue2, "", "", null);
                }
            }
        }
    }
}
