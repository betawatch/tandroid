// default package

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nae implements nxb {
    public final td8 a = new td8();
    public final boolean b;
    public final int c;
    public final int d;
    public final String e;
    public final float f;
    public final int h;

    public nae(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.c = 0;
            this.d = -1;
            this.e = "sans-serif";
            this.b = false;
            this.f = 0.85f;
            this.h = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.c = bArr[24];
        this.d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.e = "Serif".equals(new String(bArr, 43, bArr.length - 43, StandardCharsets.UTF_8)) ? "serif" : "sans-serif";
        int i = bArr[25] * 20;
        this.h = i;
        boolean z = (bArr[0] & 32) != 0;
        this.b = z;
        if (z) {
            this.f = ufe.i((((bArr[10] & 255) << 8) | (bArr[11] & 255)) / i, 0.0f, 0.95f);
        } else {
            this.f = 0.85f;
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(((i & q28.d4) << 24) | (i >>> 8)), i3, i4, i5 | 33);
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z = (i & 1) != 0;
            boolean z2 = (i & 2) != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            }
            if ((i & 4) != 0) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            } else {
                if (z || z2) {
                    return;
                }
                spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
            }
        }
    }

    @Override // nxb
    public final /* synthetic */ dxb p(int i, int i2, byte[] bArr) {
        return uwb.d(this, bArr, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nxb
    public final void u(byte[] bArr, int i, int i2, mxb mxbVar, ey2 ey2Var) {
        String y;
        int i3;
        int i4;
        td8 td8Var = this.a;
        td8Var.L(i + i2, bArr);
        td8Var.N(i);
        int i5 = 1;
        int i6 = 0;
        int i7 = 2;
        v2h.f(td8Var.a() >= 2);
        int H = td8Var.H();
        if (H == 0) {
            y = "";
        } else {
            int i8 = td8Var.b;
            Charset J = td8Var.J();
            int i9 = H - (td8Var.b - i8);
            if (J == null) {
                J = StandardCharsets.UTF_8;
            }
            y = td8Var.y(i9, J);
        }
        if (y.isEmpty()) {
            uv4 uv4Var = r06.b;
            ey2Var.accept(new h93(-9223372036854775807L, -9223372036854775807L, up9.e));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(y);
        b(spannableStringBuilder, this.c, 0, 0, spannableStringBuilder.length(), 16711680);
        a(spannableStringBuilder, this.d, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str = this.e;
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float f = this.f;
        while (td8Var.a() >= 8) {
            int i10 = td8Var.b;
            int m = td8Var.m();
            int m2 = td8Var.m();
            if (m2 == 1937013100) {
                v2h.f(td8Var.a() >= i7 ? i5 : i6);
                int H2 = td8Var.H();
                int i11 = i6;
                while (i11 < H2) {
                    v2h.f(td8Var.a() >= 12 ? i5 : i6);
                    int H3 = td8Var.H();
                    int H4 = td8Var.H();
                    td8Var.O(i7);
                    int i12 = i11;
                    int A = td8Var.A();
                    td8Var.O(i5);
                    int m3 = td8Var.m();
                    if (H4 > spannableStringBuilder.length()) {
                        StringBuilder l = uwb.l(H4, "Truncating styl end (", ") to cueText.length() (");
                        l.append(spannableStringBuilder.length());
                        l.append(").");
                        flf.g("Tx3gParser", l.toString());
                        H4 = spannableStringBuilder.length();
                    }
                    if (H3 >= H4) {
                        flf.g("Tx3gParser", "Ignoring styl with start (" + H3 + ") >= end (" + H4 + ").");
                        i4 = i12;
                    } else {
                        i4 = i12;
                        int i13 = H4;
                        b(spannableStringBuilder, A, this.c, H3, i13, 0);
                        a(spannableStringBuilder, m3, this.d, H3, i13, 0);
                    }
                    i11 = i4 + 1;
                    i5 = 1;
                    i6 = 0;
                    i7 = 2;
                }
                i3 = i7;
            } else if (m2 == 1952608120 && this.b) {
                i3 = 2;
                v2h.f(td8Var.a() >= 2);
                f = ufe.i(td8Var.H() / this.h, 0.0f, 0.95f);
            } else {
                i3 = 2;
            }
            td8Var.N(i10 + m);
            i7 = i3;
            i5 = 1;
            i6 = 0;
        }
        ey2Var.accept(new h93(-9223372036854775807L, -9223372036854775807L, r06.u(new e93(spannableStringBuilder, null, null, null, f, 0, 0, -3.4028235E38f, TLObject.FLAG_31, TLObject.FLAG_31, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, TLObject.FLAG_31, 0.0f, 0))));
    }

    @Override // nxb
    public final int w() {
        return 2;
    }

    @Override // nxb
    public final void reset() {
    }
}
