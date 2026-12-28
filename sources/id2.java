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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class id2 {
    public final boolean a;
    public final ImageReceiver b;
    public final sd0 c;
    public final RectF d;
    public final l61 e;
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
    public wu9 s;
    public int t;
    public qh6 u;
    public boolean v;
    public final float[] w;
    public final /* synthetic */ od2 x;

    public id2(od2 od2Var, boolean z) {
        this.x = od2Var;
        ImageReceiver imageReceiver = new ImageReceiver(od2Var);
        this.b = imageReceiver;
        this.c = new sd0((wie) null);
        this.d = new RectF();
        this.e = new l61(od2Var);
        this.w = new float[8];
        this.a = z;
        imageReceiver.o0(nm.M(16.0f) / 2);
        if (od2Var.R0) {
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
        SpannableStringBuilder f4;
        float f;
        float f2;
        int min;
        int i3;
        float f3;
        int i4;
        StaticLayout j3;
        int i5;
        boolean z4;
        StaticLayout staticLayout;
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.UserProfilePhoto userProfilePhoto;
        CharSequence charSequence3 = charSequence;
        int M = i - (z ? 0 : nm.M(22.0f));
        int i6 = i - M;
        this.q = nm.M(16.0f);
        StaticLayout j32 = od2.j3(M, od2.He, str);
        this.f = j32;
        if (j32 != null) {
            int M2 = nm.M(4.0f) + od2.R1(j32);
            M -= M2;
            this.q = g59.v(6.0f, M2, this.q);
        }
        boolean z5 = tLObject instanceof qzc;
        od2 od2Var = this.x;
        if (z5) {
            F = n6f.f((qzc) tLObject);
        } else {
            if (!(tLObject instanceof tub)) {
                i2 = 0;
                this.p = i2;
                z2 = this.a;
                z3 = tLObject == null && (!z2 ? TextUtils.isEmpty(charSequence3) : !(tLObject instanceof qzc) ? !(!(tLObject instanceof tub) || (chatPhoto = ((tub) tLObject).photo) == null || chatPhoto.photo_small == null) : !((userProfilePhoto = ((qzc) tLObject).photo) == null || userProfilePhoto.photo_small == null));
                this.o = z3;
                ImageReceiver imageReceiver = this.b;
                if (z3) {
                    imageReceiver.f();
                } else {
                    sd0 sd0Var = this.c;
                    sd0Var.q(tLObject);
                    imageReceiver.S(tLObject, sd0Var, null);
                    M -= nm.M(20.0f);
                    this.q = g59.v(20.0f, this.f == null ? nm.M(6.0f) : 0, this.q);
                }
                f4 = od2.f4(charSequence2);
                int i7 = i / 2;
                if (f4 != null) {
                    f = 6.0f;
                    f2 = 4.0f;
                    min = 0;
                } else {
                    f = 6.0f;
                    f2 = 4.0f;
                    min = Math.min(i7, (int) Math.ceil(od2.Ge.measureText(f4, 0, f4.length())));
                }
                nd2 nd2Var = od2Var.Q6;
                int i8 = (nd2Var == null || z2) ? ConnectionsManager.DEFAULT_DATACENTER_ID : (int) (i * 0.3f);
                if (f4 != null) {
                    min = 0;
                } else if (!z2 && nd2Var == null) {
                    min = Math.min(min, nm.M(48.0f));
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
                j3 = od2.j3(Math.min(i8, i3 - (f4 == null ? nm.M(f2) + min : 0)), textPaint, charSequence3);
                this.g = j3;
                if (j3 == null) {
                    int M3 = nm.M(f2) + od2.R1(j3);
                    i5 = i3 - M3;
                    this.q = ((this.f != null || this.o) ? 0 : nm.M(f)) + M3 + this.q;
                } else {
                    i5 = i3;
                }
                this.i = null;
                this.k = 0;
                z4 = (!z2 || od2Var.Q6 != null || f4 == null || i5 <= nm.M(24.0f)) ? false : i4;
                this.j = z4;
                if (z4) {
                    if (i5 > nm.M(24.0f)) {
                        TextPaint textPaint2 = od2.Ge;
                        if (od2Var.Q6 == null) {
                            i5 = Math.min(i7, i5);
                        }
                        staticLayout = od2.j3(i5, textPaint2, f4);
                    } else {
                        staticLayout = null;
                    }
                    this.h = staticLayout;
                } else {
                    int M4 = this.o ? nm.M(f3) : 0;
                    StaticLayout staticLayout2 = this.g;
                    int R1 = M4 + (staticLayout2 != null ? od2.R1(staticLayout2) + nm.M(f2) : 0);
                    this.k = R1;
                    int i12 = i5 + R1;
                    this.m = new int[]{R1, 0};
                    int[] iArr = {0, Math.max(0, Math.min(ss6.A(12.0f, nm.M(60.0f), i6), i12 / 2))};
                    this.n = iArr;
                    StaticLayout w = od2.w(f4, od2.Ge, i12, this.m, iArr);
                    this.h = w;
                    boolean z6 = w.getParagraphDirection(0) == -1 ? i4 : false;
                    if (z6) {
                        int[] iArr2 = this.m;
                        int[] iArr3 = this.n;
                        iArr2[i4] = iArr3[i4];
                        iArr3[i4] = 0;
                        this.h = od2.w(f4, od2.Ge, i12, iArr2, iArr3);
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
                    this.q -= nm.M(f2);
                    return;
                }
                int M5 = this.q + ((this.f == null && !this.o && this.g == null) ? nm.M(f) : 0);
                boolean z7 = this.j;
                StaticLayout staticLayout4 = this.h;
                if (!z7) {
                    this.q = od2.R1(staticLayout4) + M5;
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
            F = pe2.F((tub) tLObject);
        }
        if (F < 7) {
            i2 = aje.u0(aje.l8[F], od2Var.pc);
        } else {
            l01 l01Var = gj7.w1(od2Var.g6).K3;
            xi7 g = l01Var != null ? l01Var.g(F) : null;
            i2 = g != null ? g.e(0, od2Var.pc) : aje.u0(aje.zd, od2Var.pc);
        }
        this.p = i2;
        z2 = this.a;
        if (tLObject == null) {
        }
        this.o = z3;
        ImageReceiver imageReceiver2 = this.b;
        if (z3) {
        }
        f4 = od2.f4(charSequence2);
        int i72 = i / 2;
        if (f4 != null) {
        }
        nd2 nd2Var2 = od2Var.Q6;
        if (nd2Var2 == null) {
        }
        if (f4 != null) {
        }
        if (z2) {
        }
        i3 = M;
        f3 = 20.0f;
        i4 = 1;
        j3 = od2.j3(Math.min(i8, i3 - (f4 == null ? nm.M(f2) + min : 0)), textPaint, charSequence3);
        this.g = j3;
        if (j3 == null) {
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
