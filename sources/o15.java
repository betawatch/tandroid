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
import android.text.style.ClickableSpan;
import android.text.style.RelativeSizeSpan;
import android.util.StateSet;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class o15 {
    public TextPaint A;
    public Paint B;
    public Paint C;
    public Paint D;
    public Paint E;
    public RectF F;
    public RectF G;
    public Rect H;
    public Rect I;
    public int[] J;
    public int K;
    public eg0 L;
    public t87 M;
    public boolean N;
    public SpannableStringBuilder R;
    public int S;
    public int T;
    public ka6 U;
    public ImageReceiver[] a;
    public oc0[] b;
    public final ld2 c;
    public ImageReceiver d;
    public l79 e;
    public CharSequence[] f;
    public TLRPC.User[] g;
    public float[] h;
    public boolean[] i;
    public Rect[] j;
    public boolean[] k;
    public int n;
    public int o;
    public Drawable p;
    public String q;
    public int r;
    public StaticLayout s;
    public StaticLayout t;
    public StaticLayout u;
    public TextPaint v;
    public TextPaint w;
    public TextPaint x;
    public TextPaint y;
    public TextPaint z;
    public int l = 0;
    public int m = 0;
    public int O = -1;
    public boolean P = false;
    public boolean Q = false;

    public o15(ld2 ld2Var) {
        this.c = ld2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        StaticLayout staticLayout;
        int i;
        t87 t87Var = this.M;
        if (t87Var != null && t87Var.w3()) {
            ka6 ka6Var = this.U;
            ld2 ld2Var = this.c;
            if (ka6Var == null) {
                this.U = new ka6(ld2Var);
            }
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if ((action == 1 || action == 0) && this.R != null && (staticLayout = this.t) != null && (i = y - this.S) > 0) {
                int offsetForHorizontal = this.t.getOffsetForHorizontal(staticLayout.getLineForVertical(i - ol.M(10.0f)), x - this.T);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) this.R.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    if (action == 1) {
                        this.U.e(true);
                        clickableSpanArr[0].onClick(ld2Var);
                        return true;
                    }
                    oa6 oa6Var = new oa6(clickableSpanArr[0], null, x, y, 0);
                    this.U.a(oa6Var, null);
                    try {
                        int spanStart = this.R.getSpanStart(clickableSpanArr[0]);
                        da6 b = oa6Var.b();
                        b.e(this.t, spanStart, this.T, this.S);
                        this.t.getSelectionPath(spanStart, this.R.getSpanEnd(clickableSpanArr[0]), b);
                        return true;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return true;
                    }
                }
                this.U.e(true);
                ld2Var.invalidate();
            }
            if (action == 0) {
                int i2 = 0;
                while (true) {
                    Rect[] rectArr = this.j;
                    if (i2 < rectArr.length) {
                        if (rectArr[i2].contains(x, y)) {
                            this.O = i2;
                            this.L.setHotspot(x, y);
                            this.P = true;
                            c(true);
                            return true;
                        }
                        i2++;
                    } else if (this.I.contains(x, y)) {
                        this.Q = true;
                        return true;
                    }
                }
            } else if (action == 1) {
                if (this.P) {
                    if (ld2Var.getDelegate() != null) {
                        ld2Var.getDelegate().h0(ld2Var, this.O);
                    }
                    ld2Var.playSoundEffect(0);
                    c(false);
                    this.P = false;
                }
                if (this.Q) {
                    this.Q = false;
                    t87 t87Var2 = this.M;
                    if (t87Var2 != null && t87Var2.k != null) {
                        lo0.e(t87Var2, new jg2(t87Var2, (byte) 6), new ym0((byte) 1));
                        return false;
                    }
                }
            } else if (action != 2 && action == 3) {
                this.U.e(true);
                if (this.P) {
                    c(false);
                }
                this.P = false;
                this.Q = false;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Canvas canvas, int i, int i2, stb stbVar) {
        float f;
        int f2;
        int i3;
        t87 t87Var = this.M;
        if (t87Var == null || !t87Var.w3()) {
            return;
        }
        eg0 eg0Var = this.L;
        ld2 ld2Var = this.c;
        fr5 fr5Var = null;
        if (eg0Var == null) {
            int w0 = xtb.w0(null, xtb.i6, false);
            this.K = w0;
            eg0 Y = xtb.Y(w0, 12, 12);
            this.L = Y;
            Y.setCallback(ld2Var);
        }
        this.y.setColor(xtb.o2.getColor());
        this.z.setColor(xtb.w0(null, xtb.q5, false));
        this.A.setColor(xtb.o2.getColor());
        boolean O3 = this.M.O3();
        TextPaint textPaint = this.x;
        if (O3) {
            int i4 = xtb.Ob;
            textPaint.setColor(xtb.v0(i4, stbVar));
            this.B.setColor(xtb.v0(i4, stbVar));
            this.C.setColor(xtb.v0(xtb.Rb, stbVar));
        } else {
            int i5 = xtb.Bd;
            textPaint.setColor(xtb.v0(i5, stbVar));
            this.B.setColor(xtb.v0(i5, stbVar));
            this.C.setColor(xtb.v0(xtb.Ld, stbVar));
        }
        if (this.N) {
            this.B.setColor(xtb.v0(xtb.Wk, stbVar));
        }
        canvas.save();
        int M = i2 - ol.M(4.0f);
        float f3 = M;
        canvas.translate(f3, i);
        this.I.set(M, i, this.m + M, this.l + i);
        canvas.saveLayer(0.0f, 0.0f, this.m, this.l, this.D, 31);
        this.d.h(canvas, null);
        float f4 = this.m / 2.0f;
        float M2 = ol.M(106.0f);
        int M3 = ol.M(12.0f) + this.H.width();
        int M4 = ol.M(10.0f) + this.H.height();
        this.F.set(f4 - ((ol.M(2.0f) + M3) / 2.0f), M2 - ((ol.M(2.0f) + M4) / 2.0f), ((ol.M(2.0f) + M3) / 2.0f) + f4, ((ol.M(2.0f) + M4) / 2.0f) + M2);
        canvas.drawRoundRect(this.F, ol.M(11.0f), ol.M(11.0f), this.E);
        float f5 = M3 / 2.0f;
        float f6 = M4 / 2.0f;
        this.F.set(f4 - f5, M2 - f6, f4 + f5, M2 + f6);
        canvas.drawRoundRect(this.F, ol.M(10.0f), ol.M(10.0f), this.B);
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.setBounds(ol.M(5.0f) + ((int) this.F.left), ((int) this.F.centerY()) - ol.M(6.96f), ol.M(21.24f) + ((int) this.F.left), ol.M(6.96f) + ((int) this.F.centerY()));
            this.p.draw(canvas);
        }
        canvas.drawText(this.q, this.F.centerX() + ol.M(this.N ? 8.0f : 0.0f), this.F.centerY() + ol.M(4.0f), this.N ? this.w : this.v);
        canvas.restore();
        canvas.translate(0.0f, ol.M(128.0f));
        int M5 = ol.M(128.0f) + i;
        this.S = this.n + M5;
        this.T = (int) ((this.r / 2.0f) + f3);
        canvas.save();
        canvas.translate(this.r / 2.0f, 0.0f);
        this.s.draw(canvas);
        canvas.translate(0.0f, this.n);
        this.t.draw(canvas);
        canvas.restore();
        float f7 = 6.0f;
        canvas.translate(0.0f, ol.M(6.0f) + this.o);
        int w = dn9.w(6.0f, this.o, M5);
        int i6 = 0;
        int i7 = 0;
        while (true) {
            boolean[] zArr = this.k;
            if (i6 >= zArr.length) {
                break;
            }
            if (zArr[i6]) {
                canvas.save();
                int i8 = i6;
                float f8 = 0.0f;
                while (true) {
                    f = f7;
                    f8 += this.h[i8] + ol.M(40.0f);
                    i8++;
                    boolean[] zArr2 = this.k;
                    if (i8 >= zArr2.length || this.i[i8] || !zArr2[i8]) {
                        break;
                    } else {
                        f7 = f;
                    }
                }
                float f9 = f4 - (f8 / 2.0f);
                canvas.translate(f9, 0.0f);
                int i9 = ((int) f9) + M;
                int i10 = i6;
                while (true) {
                    TLRPC.User user = this.g[i10];
                    if (this.M.O3()) {
                        f2 = xtb.v0(xtb.Ob, stbVar);
                    } else {
                        int f10 = mhc.f(user);
                        if (f10 < 7) {
                            f2 = xtb.v0(xtb.r8[f10], stbVar);
                        } else {
                            qg7 qg7Var = zg7.s1(ygc.t0).F3;
                            pg7 d = qg7Var == null ? fr5Var : qg7Var.d(f10);
                            f2 = d != 0 ? d.f() : xtb.v0(xtb.r8[0], stbVar);
                        }
                    }
                    int i11 = this.O;
                    i3 = (i11 < 0 || i11 != i10) ? i7 : f2;
                    this.x.setColor(f2);
                    this.C.setColor(f2);
                    this.C.setAlpha(25);
                    this.a[i10].h(canvas, fr5Var);
                    CharSequence charSequence = this.f[i10];
                    int i12 = i9;
                    canvas.drawText(charSequence, 0, charSequence.length(), ol.M(30.0f), ol.M(16.0f), this.x);
                    this.G.set(0.0f, 0.0f, this.h[i10] + ol.M(40.0f), ol.M(24.0f));
                    canvas.drawRoundRect(this.G, ol.M(12.0f), ol.M(12.0f), this.C);
                    float f11 = i12;
                    this.j[i10].set(i12, w, (int) (this.G.width() + f11), ol.M(24.0f) + w);
                    canvas.translate(this.G.width() + ol.M(f), 0.0f);
                    i9 = (int) (this.G.width() + ol.M(f) + f11);
                    i10++;
                    boolean[] zArr3 = this.k;
                    if (i10 >= zArr3.length || this.i[i10] || !zArr3[i10]) {
                        break;
                    }
                    i7 = i3;
                    fr5Var = null;
                }
                canvas.restore();
                canvas.translate(0.0f, ol.M(30.0f));
                w += ol.M(30.0f);
                i6 = i10;
                i7 = i3;
                fr5Var = null;
                f7 = f;
            } else {
                i6++;
                fr5Var = null;
            }
        }
        canvas.translate(0.0f, ol.M(f7));
        canvas.save();
        canvas.translate(this.r / 2.0f, 0.0f);
        this.u.draw(canvas);
        canvas.restore();
        canvas.restore();
        if (this.O >= 0) {
            int p1 = xtb.p1(xtb.I.o() ? 0.12f : 0.1f, i7);
            if (this.K != p1) {
                eg0 eg0Var2 = this.L;
                this.K = p1;
                xtb.F1(eg0Var2, p1, true);
            }
            this.L.setBounds(this.j[this.O]);
            this.L.setCallback(ld2Var);
        }
        ka6 ka6Var = this.U;
        if (ka6Var == null || !ka6Var.g(canvas)) {
            return;
        }
        ld2Var.invalidate();
    }

    public final void c(boolean z) {
        t87 t87Var = this.M;
        if (t87Var == null || !t87Var.w3() || this.L == null) {
            return;
        }
        ka6 ka6Var = this.U;
        if (ka6Var != null) {
            ka6Var.e(true);
        }
        eg0 eg0Var = this.L;
        ld2 ld2Var = this.c;
        if (!z) {
            eg0Var.setState(StateSet.NOTHING);
            ld2Var.invalidate();
        } else {
            eg0Var.setCallback(new vn(this, (byte) 6));
            this.L.setState(this.J);
            ld2Var.invalidate();
        }
    }

    public final void d(int i, t87 t87Var) {
        String str;
        float f;
        this.M = null;
        this.s = null;
        this.t = null;
        this.u = null;
        byte b = 0;
        this.l = 0;
        this.m = 0;
        this.N = false;
        if (t87Var.w3()) {
            this.M = t87Var;
            if (this.v == null) {
                this.v = new TextPaint(1);
                this.w = new TextPaint(1);
                this.x = new TextPaint(1);
                this.y = new TextPaint(1);
                this.z = new TextPaint(1);
                this.A = new TextPaint(1);
                this.B = new Paint(1);
                this.C = new Paint(1);
                this.D = new Paint();
                this.E = new Paint();
                this.F = new RectF();
                this.G = new RectF();
                this.H = new Rect();
                this.I = new Rect();
                this.J = new int[]{R.attr.state_enabled, R.attr.state_pressed};
                this.f = new CharSequence[10];
                this.g = new TLRPC.User[10];
                this.h = new float[10];
                this.i = new boolean[10];
                this.j = new Rect[10];
                ImageReceiver imageReceiver = new ImageReceiver(this.c);
                this.d = imageReceiver;
                imageReceiver.A1 = true;
                Paint paint = this.E;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint.setXfermode(new PorterDuffXfermode(mode));
                this.v.setTypeface(ol.o());
                this.v.setXfermode(new PorterDuffXfermode(mode));
                this.v.setTextSize(ol.M(12.0f));
                TextPaint textPaint = this.v;
                Paint.Align align = Paint.Align.CENTER;
                textPaint.setTextAlign(align);
                this.w.setTypeface(ol.o());
                this.w.setTextSize(ol.M(12.0f));
                this.w.setTextAlign(align);
                this.w.setColor(-1);
                this.x.setTypeface(ol.o());
                this.x.setTextSize(ol.M(13.0f));
                this.A.setTextSize(ol.M(13.0f));
                this.y.setTextSize(ol.M(14.0f));
                this.z.setTextSize(ol.M(14.0f));
                this.z.setTextAlign(align);
            }
            if (this.a == null) {
                this.a = new ImageReceiver[10];
                this.b = new oc0[10];
                this.k = new boolean[10];
                int i2 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = this.a;
                    if (i2 >= imageReceiverArr.length) {
                        break;
                    }
                    imageReceiverArr[i2] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver2 = this.a[i2];
                    imageReceiver2.A1 = true;
                    imageReceiver2.q0(ol.M(12.0f));
                    this.b[i2] = new oc0((stb) null);
                    this.b[i2].s(ol.M(18.0f));
                    this.j[i2] = new Rect();
                    i2++;
                }
            }
            this.d.v0 = false;
            l79 l79Var = this.e;
            if (l79Var == null) {
                l79Var = new l79(org.telegram.messenger.beta.R.raw.giveaway_results, ol.M(120.0f), ol.M(120.0f));
                this.e = l79Var;
            }
            this.d.g0(l79Var);
            TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) t87Var.k.media;
            int size = tL_messageMediaGiveawayResults.winners.size();
            ImageReceiver[] imageReceiverArr2 = this.a;
            if (imageReceiverArr2.length < size) {
                int length = imageReceiverArr2.length;
                this.a = (ImageReceiver[]) Arrays.copyOf(imageReceiverArr2, size);
                this.b = (oc0[]) Arrays.copyOf(this.b, size);
                this.k = Arrays.copyOf(this.k, size);
                this.f = (CharSequence[]) Arrays.copyOf(this.f, size);
                this.h = Arrays.copyOf(this.h, size);
                this.i = Arrays.copyOf(this.i, size);
                this.j = (Rect[]) Arrays.copyOf(this.j, size);
                this.g = (TLRPC.User[]) Arrays.copyOf(this.g, size);
                for (int i3 = length - 1; i3 < size; i3++) {
                    this.a[i3] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver3 = this.a[i3];
                    imageReceiver3.A1 = true;
                    imageReceiver3.q0(ol.M(12.0f));
                    this.b[i3] = new oc0((stb) null);
                    this.b[i3].s(ol.M(18.0f));
                    this.j[i3] = new Rect();
                }
            }
            int M = ol.M(90.0f);
            int M2 = ol.M(230.0f);
            SpannableStringBuilder T2 = ol.T2(pf6.M0(2131753371, "BoostingGiveawayResultsMsgWinnersSelected"));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(T2);
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.05f), 0, T2.length(), 33);
            this.R = new SpannableStringBuilder();
            SpannableStringBuilder O2 = ol.O2(pf6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinnersTitle"), xtb.Xc, 0, new n15(this, t87Var, tL_messageMediaGiveawayResults, b), null);
            this.R.append((CharSequence) ol.H2(O2, ol.T2("**" + tL_messageMediaGiveawayResults.winners_count + "**"), "%1$d"));
            this.R.append((CharSequence) "\n\n");
            this.R.setSpan(new RelativeSizeSpan(0.4f), this.R.length() - 1, this.R.length(), 33);
            SpannableStringBuilder T22 = ol.T2(pf6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinners"));
            this.R.append((CharSequence) T22);
            this.R.setSpan(new RelativeSizeSpan(1.05f), O2.length() + 2, T22.length() + O2.length() + 2, 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (tL_messageMediaGiveawayResults.winners_count != tL_messageMediaGiveawayResults.winners.size()) {
                spannableStringBuilder2.append((CharSequence) ol.T2(pf6.G(tL_messageMediaGiveawayResults.winners_count - tL_messageMediaGiveawayResults.winners.size(), "BoostingGiveawayResultsMsgAllAndMoreWinners", new Object[0])));
                spannableStringBuilder2.setSpan(new RelativeSizeSpan(1.05f), 0, spannableStringBuilder2.length(), 33);
                spannableStringBuilder2.append((CharSequence) "\n");
            }
            boolean z = (tL_messageMediaGiveawayResults.flags & 32) != 0;
            this.N = z;
            if (z) {
                spannableStringBuilder2.append((CharSequence) pf6.H(' ', "BoostingStarsGiveawayResultsMsgAllWinnersReceivedLinks", (int) tL_messageMediaGiveawayResults.stars));
            } else {
                spannableStringBuilder2.append((CharSequence) pf6.M0(2131753373, null));
            }
            TextPaint textPaint2 = this.y;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            float M3 = ol.M(2.0f);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.s = g6b.c(spannableStringBuilder, textPaint2, M2, alignment, M3, truncateAt, M2, 10, true);
            this.t = g6b.c(this.R, this.y, M2, alignment, ol.M(2.0f), truncateAt, M2, 10, true);
            this.u = g6b.c(spannableStringBuilder2, this.y, M2, alignment, ol.M(3.0f), truncateAt, M2, 10, true);
            int max = Math.max(i, M2);
            this.r = max - M2;
            float f2 = max;
            float f3 = M;
            float f4 = f3 / 2.0f;
            this.d.i0((f2 / 2.0f) - f4, ol.M(70.0f) - f4, f3, f3);
            StaticLayout staticLayout = this.s;
            int M4 = ol.M(5.0f) + staticLayout.getLineBottom(staticLayout.getLineCount() - 1);
            this.n = M4;
            StaticLayout staticLayout2 = this.t;
            this.o = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M4;
            StaticLayout staticLayout3 = this.u;
            int lineBottom = this.l + this.o + staticLayout3.getLineBottom(staticLayout3.getLineCount() - 1);
            this.l = lineBottom;
            this.l = ol.M(128.0f) + lineBottom;
            this.m = max;
            if (this.N) {
                if (this.p == null) {
                    this.p = z00.e(a.b, org.telegram.messenger.beta.R.drawable.filled_giveaway_stars);
                }
                str = pf6.E((int) tL_messageMediaGiveawayResults.stars, ',');
                this.q = str;
            } else {
                this.p = null;
                str = "x" + tL_messageMediaGiveawayResults.winners_count;
                this.q = str;
            }
            this.v.getTextBounds(str, 0, str.length(), this.H);
            float f5 = 20.0f;
            if (this.N) {
                Rect rect = this.H;
                rect.right = ol.M(20.0f) + rect.right;
            }
            Arrays.fill(this.k, false);
            this.l = ol.M(30.0f) + this.l;
            ArrayList arrayList = new ArrayList(tL_messageMediaGiveawayResults.winners.size());
            ArrayList<Long> arrayList2 = tL_messageMediaGiveawayResults.winners;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Long l = arrayList2.get(i4);
                i4++;
                Long l2 = l;
                if (zg7.s1(ygc.t0).X1(l2) != null) {
                    arrayList.add(l2);
                }
            }
            int i5 = 0;
            float f6 = 0.0f;
            while (i5 < arrayList.size()) {
                Long l3 = (Long) arrayList.get(i5);
                long longValue = l3.longValue();
                TLRPC.User X1 = zg7.s1(ygc.t0).X1(l3);
                if (X1 != null) {
                    this.k[i5] = true;
                    this.g[i5] = X1;
                    f = f5;
                    this.f[i5] = TextUtils.ellipsize(sx3.m(mhc.r(X1), this.x.getFontMetricsInt(), false, null, 0), this.x, 0.8f * f2, TextUtils.TruncateAt.END);
                    float[] fArr = this.h;
                    TextPaint textPaint3 = this.x;
                    CharSequence charSequence = this.f[i5];
                    fArr[i5] = textPaint3.measureText(charSequence, 0, charSequence.length());
                    float M5 = this.h[i5] + ol.M(40.0f);
                    f6 += M5;
                    boolean[] zArr = this.i;
                    if (i5 > 0) {
                        boolean z2 = f6 > 0.9f * f2;
                        zArr[i5] = z2;
                        if (z2) {
                            this.l = ol.M(30.0f) + this.l;
                            f6 = M5;
                        }
                    } else {
                        zArr[i5] = false;
                    }
                    this.b[i5].q(X1);
                    this.a[i5].U(X1, this.b[i5], null);
                    this.a[i5].i0(0.0f, 0.0f, ol.M(24.0f), ol.M(24.0f));
                } else {
                    f = f5;
                    this.g[i5] = null;
                    this.k[i5] = false;
                    this.f[i5] = "";
                    this.i[i5] = false;
                    this.h[i5] = ol.M(f);
                    this.b[i5].j(longValue, "", "", null);
                }
                i5++;
                f5 = f;
            }
        }
    }
}
