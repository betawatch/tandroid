// default package

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hb2 {
    public final boolean a;
    public final ImageReceiver b;
    public final md0 c;
    public final RectF d;
    public final u51 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public StaticLayout i;
    public boolean j;
    public int k;
    public float l;
    public int[] m;
    public int[] n;
    public boolean o;
    public int p;
    public int q;
    public float r;
    public km9 s;
    public int t;
    public ec6 u;
    public boolean v;
    public final float[] w;
    public final /* synthetic */ nb2 x;

    public hb2(nb2 nb2Var, boolean z) {
        this.x = nb2Var;
        ImageReceiver imageReceiver = new ImageReceiver(nb2Var);
        this.b = imageReceiver;
        this.c = new md0((ave) null);
        this.d = new RectF();
        this.e = new u51(nb2Var);
        this.w = new float[8];
        this.a = z;
        imageReceiver.o0(pm.M(16.0f) / 2);
        if (nb2Var.R0) {
            imageReceiver.H();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0210  */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, TLObject tLObject, CharSequence charSequence, TextPaint textPaint, CharSequence charSequence2, int i, boolean z) {
        int i2;
        int F;
        boolean z2;
        boolean z3;
        SpannableStringBuilder j4;
        float f;
        float f2;
        int min;
        int i3;
        float f3;
        int i4;
        StaticLayout l3;
        int i5;
        boolean z4;
        StaticLayout staticLayout;
        cob cobVar;
        u9d u9dVar;
        CharSequence charSequence3 = charSequence;
        int M = i - (z ? 0 : pm.M(22.0f));
        int i6 = i - M;
        this.q = pm.M(16.0f);
        StaticLayout l32 = nb2.l3(M, nb2.Ve, str);
        this.f = l32;
        if (l32 != null) {
            int M2 = pm.M(4.0f) + nb2.T1(l32);
            M -= M2;
            this.q = s98.u(6.0f, M2, this.q);
        }
        boolean z5 = tLObject instanceof w8d;
        nb2 nb2Var = this.x;
        if (z5) {
            F = hif.f((w8d) tLObject);
        } else {
            if (!(tLObject instanceof jlb)) {
                i2 = 0;
                this.p = i2;
                z2 = this.a;
                z3 = tLObject == null && (!z2 ? TextUtils.isEmpty(charSequence3) : !(tLObject instanceof w8d) ? !(!(tLObject instanceof jlb) || (cobVar = ((jlb) tLObject).photo) == null || cobVar.photo_small == null) : !((u9dVar = ((w8d) tLObject).photo) == null || u9dVar.photo_small == null));
                this.o = z3;
                ImageReceiver imageReceiver = this.b;
                if (z3) {
                    imageReceiver.f();
                } else {
                    md0 md0Var = this.c;
                    md0Var.q(tLObject);
                    imageReceiver.S(tLObject, md0Var, null);
                    M -= pm.M(20.0f);
                    this.q = s98.u(20.0f, this.f == null ? pm.M(6.0f) : 0, this.q);
                }
                j4 = nb2.j4(charSequence2);
                int i7 = i / 2;
                if (j4 != null) {
                    f = 6.0f;
                    f2 = 4.0f;
                    min = 0;
                } else {
                    f = 6.0f;
                    f2 = 4.0f;
                    min = Math.min(i7, (int) Math.ceil(nb2.Ue.measureText(j4, 0, j4.length())));
                }
                mb2 mb2Var = nb2Var.Q6;
                int i8 = (mb2Var == null || z2) ? ConnectionsManager.DEFAULT_DATACENTER_ID : (int) (i * 0.3f);
                if (j4 != null) {
                    min = 0;
                } else if (!z2 && mb2Var == null) {
                    min = Math.min(min, pm.M(48.0f));
                }
                if (z2 && charSequence3 != null && charSequence3.length() > 14) {
                    int i9 = 13;
                    if (Character.isLowSurrogate(charSequence3.charAt(13)) && Character.isHighSurrogate(charSequence3.charAt(12))) {
                        i9 = 12;
                    }
                    if (charSequence3 instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence3;
                        f3 = 20.0f;
                        Object[] spans = spanned.getSpans(0, charSequence3.length(), Object.class);
                        int length = spans.length;
                        int i10 = 0;
                        i4 = 1;
                        while (i10 < length) {
                            Object obj = spans[i10];
                            int i11 = M;
                            int spanStart = spanned.getSpanStart(obj);
                            int spanEnd = spanned.getSpanEnd(obj);
                            if (spanStart < i9 && spanEnd > i9) {
                                i9 = spanStart;
                            }
                            i10++;
                            M = i11;
                        }
                        i3 = M;
                    } else {
                        i3 = M;
                        f3 = 20.0f;
                        i4 = 1;
                    }
                    while (true) {
                        if (i9 > 0) {
                            if (!Character.isWhitespace(charSequence3.charAt(i9 - 1))) {
                                charSequence3 = new SpannableStringBuilder(charSequence3.subSequence(0, i9)).append((char) 8230);
                                break;
                            }
                            i9--;
                        } else {
                            break;
                        }
                    }
                } else {
                    i3 = M;
                    f3 = 20.0f;
                    i4 = 1;
                }
                l3 = nb2.l3(Math.min(i8, i3 - (j4 == null ? pm.M(f2) + min : 0)), textPaint, charSequence3);
                this.g = l3;
                if (l3 == null) {
                    int M3 = pm.M(f2) + nb2.T1(l3);
                    i5 = i3 - M3;
                    this.q = ((this.f != null || this.o) ? 0 : pm.M(f)) + M3 + this.q;
                } else {
                    i5 = i3;
                }
                this.i = null;
                this.k = 0;
                z4 = (!z2 || nb2Var.Q6 != null || j4 == null || i5 <= pm.M(24.0f)) ? false : i4;
                this.j = z4;
                if (z4) {
                    if (i5 > pm.M(24.0f)) {
                        TextPaint textPaint2 = nb2.Ue;
                        if (nb2Var.Q6 == null) {
                            i5 = Math.min(i7, i5);
                        }
                        staticLayout = nb2.l3(i5, textPaint2, j4);
                    } else {
                        staticLayout = null;
                    }
                    this.h = staticLayout;
                } else {
                    int M4 = this.o ? pm.M(f3) : 0;
                    StaticLayout staticLayout2 = this.g;
                    int T1 = M4 + (staticLayout2 != null ? nb2.T1(staticLayout2) + pm.M(f2) : 0);
                    this.k = T1;
                    int i12 = i5 + T1;
                    this.m = new int[]{T1, 0};
                    int[] iArr = {0, Math.max(0, Math.min(tm6.B(12.0f, pm.M(60.0f), i6), i12 / 2))};
                    this.n = iArr;
                    StaticLayout v = nb2.v(j4, nb2.Ue, i12, this.m, iArr);
                    this.h = v;
                    boolean z6 = v.getParagraphDirection(0) == -1 ? i4 : false;
                    if (z6) {
                        int[] iArr2 = this.m;
                        int[] iArr3 = this.n;
                        iArr2[i4] = iArr3[i4];
                        iArr3[i4] = 0;
                        this.h = nb2.v(j4, nb2.Ue, i12, iArr2, iArr3);
                    }
                    if (this.h.getLineCount() > i4) {
                        this.i = this.h;
                    }
                    this.l = this.k;
                    if (z6) {
                        float lineLeft = this.h.getLineLeft(0);
                        this.l = lineLeft;
                        StaticLayout staticLayout3 = this.i;
                        if (staticLayout3 != null) {
                            lineLeft = Math.min(lineLeft, staticLayout3.getLineLeft(1) + this.k);
                            this.l = lineLeft;
                        }
                        this.l = Math.max(lineLeft, this.k);
                    }
                }
                if (this.h != null) {
                    if (this.g == null && this.f == null) {
                        return;
                    }
                    this.q -= pm.M(f2);
                    return;
                }
                int M5 = this.q + ((this.f == null && !this.o && this.g == null) ? pm.M(f) : 0);
                boolean z7 = this.j;
                StaticLayout staticLayout4 = this.h;
                if (!z7) {
                    this.q = nb2.T1(staticLayout4) + M5;
                    return;
                }
                boolean z8 = staticLayout4.getParagraphDirection(0) == -1;
                StaticLayout staticLayout5 = this.h;
                int ceil = ((int) Math.ceil(z8 ? staticLayout5.getWidth() - this.l : staticLayout5.getLineWidth(0))) + M5;
                this.q = ceil;
                if (this.i == null || z8) {
                    return;
                }
                this.q = Math.max(ceil, (M5 - this.k) + ((int) Math.ceil(r3.getLineWidth(1))));
                return;
            }
            F = lc2.F((jlb) tLObject);
        }
        if (F < 7) {
            i2 = eve.u0(eve.l8[F], nb2Var.Dc);
        } else {
            vz0 vz0Var = rd7.w1(nb2Var.g6).K3;
            hd7 g = vz0Var != null ? vz0Var.g(F) : null;
            i2 = g != null ? g.e(0, nb2Var.Dc) : eve.u0(eve.zd, nb2Var.Dc);
        }
        this.p = i2;
        z2 = this.a;
        if (tLObject == null) {
        }
        this.o = z3;
        ImageReceiver imageReceiver2 = this.b;
        if (z3) {
        }
        j4 = nb2.j4(charSequence2);
        int i72 = i / 2;
        if (j4 != null) {
        }
        mb2 mb2Var2 = nb2Var.Q6;
        if (mb2Var2 == null) {
        }
        if (j4 != null) {
        }
        if (z2) {
        }
        i3 = M;
        f3 = 20.0f;
        i4 = 1;
        l3 = nb2.l3(Math.min(i8, i3 - (j4 == null ? pm.M(f2) + min : 0)), textPaint, charSequence3);
        this.g = l3;
        if (l3 == null) {
        }
        this.i = null;
        this.k = 0;
        if (z2) {
        }
        this.j = z4;
        if (z4) {
        }
        if (this.h != null) {
        }
    }
}
