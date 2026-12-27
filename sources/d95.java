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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d95 {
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
    public f3a L;
    public hh7 M;
    public boolean N;
    public SpannableStringBuilder R;
    public int S;
    public int T;
    public kj6 U;
    public ImageReceiver[] a;
    public je0[] b;
    public final vf2 c;
    public ImageReceiver d;
    public qi9 e;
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

    public d95(vf2 vf2Var) {
        this.c = vf2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        StaticLayout staticLayout;
        int i;
        hh7 hh7Var = this.M;
        if (hh7Var != null && hh7Var.I3()) {
            kj6 kj6Var = this.U;
            vf2 vf2Var = this.c;
            if (kj6Var == null) {
                this.U = new kj6(vf2Var);
            }
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if ((action == 1 || action == 0) && this.R != null && (staticLayout = this.t) != null && (i = y - this.S) > 0) {
                int offsetForHorizontal = this.t.getOffsetForHorizontal(staticLayout.getLineForVertical(i - an.M(10.0f)), x - this.T);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) this.R.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    if (action == 1) {
                        this.U.e(true);
                        clickableSpanArr[0].onClick(vf2Var);
                        return true;
                    }
                    oj6 oj6Var = new oj6(clickableSpanArr[0], null, x, y, 0);
                    this.U.a(oj6Var, null);
                    try {
                        int spanStart = this.R.getSpanStart(clickableSpanArr[0]);
                        dj6 b = oj6Var.b();
                        b.e(this.t, spanStart, this.T, this.S);
                        this.t.getSelectionPath(spanStart, this.R.getSpanEnd(clickableSpanArr[0]), b);
                        return true;
                    } catch (Exception e) {
                        lk4.g(e, true);
                        return true;
                    }
                }
                this.U.e(true);
                vf2Var.invalidate();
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
                    if (vf2Var.getDelegate() != null) {
                        vf2Var.getDelegate().f0(vf2Var, this.O);
                    }
                    vf2Var.playSoundEffect(0);
                    c(false);
                    this.P = false;
                }
                if (this.Q) {
                    this.Q = false;
                    hh7 hh7Var2 = this.M;
                    if (hh7Var2 != null && hh7Var2.k != null) {
                        jq0.e(hh7Var2, new xi2(hh7Var2, (byte) 5), new wo0((byte) 1));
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

    public final void b(Canvas canvas, int i, int i2, bqd bqdVar) {
        boolean[] zArr;
        int f;
        int i3;
        float f2;
        hh7 hh7Var = this.M;
        if (hh7Var == null || !hh7Var.I3()) {
            return;
        }
        f3a f3aVar = this.L;
        vf2 vf2Var = this.c;
        if (f3aVar == null) {
            int v0 = fqd.v0(null, fqd.c6, false);
            this.K = v0;
            f3a W = fqd.W(v0, 12, 12);
            this.L = W;
            W.setCallback(vf2Var);
        }
        this.y.setColor(fqd.i2.getColor());
        this.z.setColor(fqd.v0(null, fqd.k5, false));
        this.A.setColor(fqd.i2.getColor());
        boolean a4 = this.M.a4();
        TextPaint textPaint = this.x;
        if (a4) {
            int i4 = fqd.Ib;
            textPaint.setColor(fqd.u0(i4, bqdVar));
            this.B.setColor(fqd.u0(i4, bqdVar));
            this.C.setColor(fqd.u0(fqd.Lb, bqdVar));
        } else {
            int i5 = fqd.vd;
            textPaint.setColor(fqd.u0(i5, bqdVar));
            this.B.setColor(fqd.u0(i5, bqdVar));
            this.C.setColor(fqd.u0(fqd.Fd, bqdVar));
        }
        if (this.N) {
            this.B.setColor(fqd.u0(fqd.Ok, bqdVar));
        }
        canvas.save();
        int M = i2 - an.M(4.0f);
        float f3 = M;
        canvas.translate(f3, i);
        this.I.set(M, i, this.m + M, this.l + i);
        canvas.saveLayer(0.0f, 0.0f, this.m, this.l, this.D, 31);
        this.d.g(canvas);
        float f4 = this.m / 2.0f;
        float M2 = an.M(106.0f);
        int M3 = an.M(12.0f) + this.H.width();
        int M4 = an.M(10.0f) + this.H.height();
        this.F.set(f4 - ((an.M(2.0f) + M3) / 2.0f), M2 - ((an.M(2.0f) + M4) / 2.0f), ((an.M(2.0f) + M3) / 2.0f) + f4, ((an.M(2.0f) + M4) / 2.0f) + M2);
        canvas.drawRoundRect(this.F, an.M(11.0f), an.M(11.0f), this.E);
        float f5 = M3 / 2.0f;
        float f6 = M4 / 2.0f;
        this.F.set(f4 - f5, M2 - f6, f4 + f5, M2 + f6);
        canvas.drawRoundRect(this.F, an.M(10.0f), an.M(10.0f), this.B);
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.setBounds(an.M(5.0f) + ((int) this.F.left), ((int) this.F.centerY()) - an.M(6.96f), an.M(21.24f) + ((int) this.F.left), an.M(6.96f) + ((int) this.F.centerY()));
            this.p.draw(canvas);
        }
        canvas.drawText(this.q, this.F.centerX() + an.M(this.N ? 8.0f : 0.0f), this.F.centerY() + an.M(4.0f), this.N ? this.w : this.v);
        canvas.restore();
        canvas.translate(0.0f, an.M(128.0f));
        int M5 = an.M(128.0f) + i;
        this.S = this.n + M5;
        this.T = (int) ((this.r / 2.0f) + f3);
        canvas.save();
        canvas.translate(this.r / 2.0f, 0.0f);
        this.s.draw(canvas);
        canvas.translate(0.0f, this.n);
        this.t.draw(canvas);
        canvas.restore();
        float f7 = 6.0f;
        canvas.translate(0.0f, an.M(6.0f) + this.o);
        int v = dd9.v(6.0f, this.o, M5);
        int i6 = 0;
        int i7 = 0;
        while (true) {
            boolean[] zArr2 = this.k;
            if (i6 >= zArr2.length) {
                break;
            }
            if (zArr2[i6]) {
                canvas.save();
                int i8 = i6;
                float f8 = 0.0f;
                do {
                    f8 += this.h[i8] + an.M(40.0f);
                    i8++;
                    zArr = this.k;
                    if (i8 >= zArr.length || this.i[i8]) {
                        break;
                    }
                } while (zArr[i8]);
                float f9 = f4 - (f8 / 2.0f);
                canvas.translate(f9, 0.0f);
                int i9 = ((int) f9) + M;
                int i10 = i6;
                while (true) {
                    TLRPC.User user = this.g[i10];
                    if (this.M.a4()) {
                        f = fqd.u0(fqd.Ib, bqdVar);
                    } else {
                        int f10 = nee.f(user);
                        if (f10 < 7) {
                            f = fqd.u0(fqd.l8[f10], bqdVar);
                        } else {
                            np7 np7Var = wp7.w1(aee.w0).K3;
                            mp7 d = np7Var == null ? null : np7Var.d(f10);
                            f = d != null ? d.f() : fqd.u0(fqd.l8[0], bqdVar);
                        }
                    }
                    int i11 = this.O;
                    i3 = (i11 < 0 || i11 != i10) ? i7 : f;
                    this.x.setColor(f);
                    this.C.setColor(f);
                    this.C.setAlpha(25);
                    this.a[i10].g(canvas);
                    CharSequence charSequence = this.f[i10];
                    int i12 = i9;
                    f2 = f7;
                    canvas.drawText(charSequence, 0, charSequence.length(), an.M(30.0f), an.M(16.0f), this.x);
                    this.G.set(0.0f, 0.0f, this.h[i10] + an.M(40.0f), an.M(24.0f));
                    canvas.drawRoundRect(this.G, an.M(12.0f), an.M(12.0f), this.C);
                    float f11 = i12;
                    this.j[i10].set(i12, v, (int) (this.G.width() + f11), an.M(24.0f) + v);
                    canvas.translate(this.G.width() + an.M(f2), 0.0f);
                    i9 = (int) (this.G.width() + an.M(f2) + f11);
                    i10++;
                    boolean[] zArr3 = this.k;
                    if (i10 >= zArr3.length || this.i[i10] || !zArr3[i10]) {
                        break;
                    }
                    f7 = f2;
                    i7 = i3;
                }
                canvas.restore();
                canvas.translate(0.0f, an.M(30.0f));
                v += an.M(30.0f);
                f7 = f2;
                i6 = i10;
                i7 = i3;
            } else {
                i6++;
            }
        }
        canvas.translate(0.0f, an.M(f7));
        canvas.save();
        canvas.translate(this.r / 2.0f, 0.0f);
        this.u.draw(canvas);
        canvas.restore();
        canvas.restore();
        if (this.O >= 0) {
            int q1 = fqd.q1(fqd.I.o() ? 0.12f : 0.1f, i7);
            if (this.K != q1) {
                f3a f3aVar2 = this.L;
                this.K = q1;
                fqd.G1(f3aVar2, q1, true);
            }
            this.L.setBounds(this.j[this.O]);
            this.L.setCallback(vf2Var);
        }
        kj6 kj6Var = this.U;
        if (kj6Var == null || !kj6Var.g(canvas)) {
            return;
        }
        vf2Var.invalidate();
    }

    public final void c(boolean z) {
        hh7 hh7Var = this.M;
        if (hh7Var == null || !hh7Var.I3() || this.L == null) {
            return;
        }
        kj6 kj6Var = this.U;
        if (kj6Var != null) {
            kj6Var.e(true);
        }
        f3a f3aVar = this.L;
        vf2 vf2Var = this.c;
        if (!z) {
            f3aVar.setState(StateSet.NOTHING);
            vf2Var.invalidate();
        } else {
            f3aVar.setCallback(new jp(this, (byte) 6));
            this.L.setState(this.J);
            vf2Var.invalidate();
        }
    }

    public final void d(int i, hh7 hh7Var) {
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
        if (hh7Var.I3()) {
            this.M = hh7Var;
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
                imageReceiver.C1 = true;
                Paint paint = this.E;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint.setXfermode(new PorterDuffXfermode(mode));
                this.v.setTypeface(an.o());
                this.v.setXfermode(new PorterDuffXfermode(mode));
                this.v.setTextSize(an.M(12.0f));
                TextPaint textPaint = this.v;
                Paint.Align align = Paint.Align.CENTER;
                textPaint.setTextAlign(align);
                this.w.setTypeface(an.o());
                this.w.setTextSize(an.M(12.0f));
                this.w.setTextAlign(align);
                this.w.setColor(-1);
                this.x.setTypeface(an.o());
                this.x.setTextSize(an.M(13.0f));
                this.A.setTextSize(an.M(13.0f));
                this.y.setTextSize(an.M(14.0f));
                this.z.setTextSize(an.M(14.0f));
                this.z.setTextAlign(align);
            }
            if (this.a == null) {
                this.a = new ImageReceiver[10];
                this.b = new je0[10];
                this.k = new boolean[10];
                int i2 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = this.a;
                    if (i2 >= imageReceiverArr.length) {
                        break;
                    }
                    imageReceiverArr[i2] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver2 = this.a[i2];
                    imageReceiver2.C1 = true;
                    imageReceiver2.p0(an.M(12.0f));
                    this.b[i2] = new je0((bqd) null);
                    this.b[i2].s(an.M(18.0f));
                    this.j[i2] = new Rect();
                    i2++;
                }
            }
            this.d.y0 = false;
            qi9 qi9Var = this.e;
            if (qi9Var == null) {
                qi9Var = new qi9(org.telegram.messenger.beta.R.raw.giveaway_results, an.M(120.0f), an.M(120.0f));
                this.e = qi9Var;
            }
            this.d.f0(qi9Var);
            TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) hh7Var.k.media;
            int size = tL_messageMediaGiveawayResults.winners.size();
            ImageReceiver[] imageReceiverArr2 = this.a;
            if (imageReceiverArr2.length < size) {
                int length = imageReceiverArr2.length;
                this.a = (ImageReceiver[]) Arrays.copyOf(imageReceiverArr2, size);
                this.b = (je0[]) Arrays.copyOf(this.b, size);
                this.k = Arrays.copyOf(this.k, size);
                this.f = (CharSequence[]) Arrays.copyOf(this.f, size);
                this.h = Arrays.copyOf(this.h, size);
                this.i = Arrays.copyOf(this.i, size);
                this.j = (Rect[]) Arrays.copyOf(this.j, size);
                this.g = (TLRPC.User[]) Arrays.copyOf(this.g, size);
                for (int i3 = length - 1; i3 < size; i3++) {
                    this.a[i3] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver3 = this.a[i3];
                    imageReceiver3.C1 = true;
                    imageReceiver3.p0(an.M(12.0f));
                    this.b[i3] = new je0((bqd) null);
                    this.b[i3].s(an.M(18.0f));
                    this.j[i3] = new Rect();
                }
            }
            int M = an.M(90.0f);
            int M2 = an.M(230.0f);
            SpannableStringBuilder X2 = an.X2(oo6.M0(2131753341, "BoostingGiveawayResultsMsgWinnersSelected"));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(X2);
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.05f), 0, X2.length(), 33);
            this.R = new SpannableStringBuilder();
            SpannableStringBuilder S2 = an.S2(oo6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinnersTitle"), fqd.Rc, 0, new c95(this, hh7Var, tL_messageMediaGiveawayResults, b), null);
            this.R.append((CharSequence) an.L2(S2, an.X2("**" + tL_messageMediaGiveawayResults.winners_count + "**"), "%1$d"));
            this.R.append((CharSequence) "\n\n");
            this.R.setSpan(new RelativeSizeSpan(0.4f), this.R.length() - 1, this.R.length(), 33);
            SpannableStringBuilder X22 = an.X2(oo6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinners"));
            this.R.append((CharSequence) X22);
            this.R.setSpan(new RelativeSizeSpan(1.05f), S2.length() + 2, X22.length() + S2.length() + 2, 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (tL_messageMediaGiveawayResults.winners_count != tL_messageMediaGiveawayResults.winners.size()) {
                spannableStringBuilder2.append((CharSequence) an.X2(oo6.G(tL_messageMediaGiveawayResults.winners_count - tL_messageMediaGiveawayResults.winners.size(), "BoostingGiveawayResultsMsgAllAndMoreWinners", new Object[0])));
                spannableStringBuilder2.setSpan(new RelativeSizeSpan(1.05f), 0, spannableStringBuilder2.length(), 33);
                spannableStringBuilder2.append((CharSequence) "\n");
            }
            boolean z = (tL_messageMediaGiveawayResults.flags & 32) != 0;
            this.N = z;
            if (z) {
                spannableStringBuilder2.append((CharSequence) oo6.H(' ', "BoostingStarsGiveawayResultsMsgAllWinnersReceivedLinks", (int) tL_messageMediaGiveawayResults.stars));
            } else {
                spannableStringBuilder2.append((CharSequence) oo6.M0(2131753343, null));
            }
            TextPaint textPaint2 = this.y;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            float M3 = an.M(2.0f);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.s = yib.c(spannableStringBuilder, textPaint2, M2, alignment, M3, truncateAt, M2, 10, true);
            this.t = yib.c(this.R, this.y, M2, alignment, an.M(2.0f), truncateAt, M2, 10, true);
            this.u = yib.c(spannableStringBuilder2, this.y, M2, alignment, an.M(3.0f), truncateAt, M2, 10, true);
            int max = Math.max(i, M2);
            this.r = max - M2;
            float f2 = max;
            float f3 = M;
            float f4 = f3 / 2.0f;
            this.d.h0((f2 / 2.0f) - f4, an.M(70.0f) - f4, f3, f3);
            StaticLayout staticLayout = this.s;
            int M4 = an.M(5.0f) + staticLayout.getLineBottom(staticLayout.getLineCount() - 1);
            this.n = M4;
            StaticLayout staticLayout2 = this.t;
            this.o = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M4;
            StaticLayout staticLayout3 = this.u;
            int lineBottom = this.l + this.o + staticLayout3.getLineBottom(staticLayout3.getLineCount() - 1);
            this.l = lineBottom;
            this.l = an.M(128.0f) + lineBottom;
            this.m = max;
            if (this.N) {
                if (this.p == null) {
                    this.p = w50.e(a.b, org.telegram.messenger.beta.R.drawable.filled_giveaway_stars);
                }
                str = oo6.E((int) tL_messageMediaGiveawayResults.stars, ',');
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
                rect.right = an.M(20.0f) + rect.right;
            }
            Arrays.fill(this.k, false);
            this.l = an.M(30.0f) + this.l;
            ArrayList arrayList = new ArrayList(tL_messageMediaGiveawayResults.winners.size());
            ArrayList<Long> arrayList2 = tL_messageMediaGiveawayResults.winners;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Long l = arrayList2.get(i4);
                i4++;
                Long l2 = l;
                if (wp7.w1(aee.w0).b2(l2) != null) {
                    arrayList.add(l2);
                }
            }
            int i5 = 0;
            float f6 = 0.0f;
            while (i5 < arrayList.size()) {
                Long l3 = (Long) arrayList.get(i5);
                long longValue = l3.longValue();
                TLRPC.User b2 = wp7.w1(aee.w0).b2(l3);
                if (b2 != null) {
                    this.k[i5] = true;
                    this.g[i5] = b2;
                    f = f5;
                    this.f[i5] = TextUtils.ellipsize(o24.m(nee.r(b2), this.x.getFontMetricsInt(), false, null, 0), this.x, 0.8f * f2, TextUtils.TruncateAt.END);
                    float[] fArr = this.h;
                    TextPaint textPaint3 = this.x;
                    CharSequence charSequence = this.f[i5];
                    fArr[i5] = textPaint3.measureText(charSequence, 0, charSequence.length());
                    float M5 = this.h[i5] + an.M(40.0f);
                    f6 += M5;
                    boolean[] zArr = this.i;
                    if (i5 > 0) {
                        boolean z2 = f6 > 0.9f * f2;
                        zArr[i5] = z2;
                        if (z2) {
                            this.l = an.M(30.0f) + this.l;
                            f6 = M5;
                        }
                    } else {
                        zArr[i5] = false;
                    }
                    this.b[i5].q(b2);
                    this.a[i5].T(b2, this.b[i5], null);
                    this.a[i5].h0(0.0f, 0.0f, an.M(24.0f), an.M(24.0f));
                } else {
                    f = f5;
                    this.g[i5] = null;
                    this.k[i5] = false;
                    this.f[i5] = "";
                    this.i[i5] = false;
                    this.h[i5] = an.M(f);
                    this.b[i5].j(longValue, "", "", null);
                }
                i5++;
                f5 = f;
            }
        }
    }
}
