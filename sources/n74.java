// default package

import android.os.Bundle;
import android.os.SystemClock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class n74 extends Exception {
    public static final String H;
    public static final String I;
    public static final String J;
    public static final String w;
    public static final String x;
    public static final String y;
    public final int a;
    public final long b;
    public final Bundle c;
    public final byte d;
    public final String e;
    public final int f;
    public final qq4 h;
    public final int n;
    public final k37 r;
    public final boolean s;

    static {
        String str = pjf.a;
        w = "0";
        x = "1";
        y = "2";
        H = "3";
        I = "4";
        J = "5";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n74(int i, Throwable th, int i2, String str, int i3, qq4 qq4Var, int i4, k37 k37Var, boolean z) {
        this(r0, th, i2, i, r5, r6, r7, i4, k37Var, SystemClock.elapsedRealtime(), z);
        String str2;
        int i5;
        qq4 qq4Var2;
        String str3;
        String str4;
        if (i == 0) {
            str2 = str;
            i5 = i3;
            qq4Var2 = qq4Var;
            str3 = "Source error";
        } else if (i != 1) {
            str3 = i != 3 ? "Unexpected runtime error" : "Remote error";
            str2 = str;
            i5 = i3;
            qq4Var2 = qq4Var;
        } else {
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i5 = i3;
            sb.append(i5);
            sb.append(", format=");
            qq4Var2 = qq4Var;
            sb.append(qq4Var2);
            sb.append(", format_supported=");
            String str5 = pjf.a;
            if (i4 == 0) {
                str4 = "NO";
            } else if (i4 == 1) {
                str4 = "NO_UNSUPPORTED_SUBTYPE";
            } else if (i4 == 2) {
                str4 = "NO_UNSUPPORTED_DRM";
            } else if (i4 == 3) {
                str4 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i4 != 4) {
                    une.a();
                    throw null;
                }
                str4 = "YES";
            }
            sb.append(str4);
            str3 = sb.toString();
        }
    }

    public final n74 a(k37 k37Var) {
        String message = getMessage();
        String str = pjf.a;
        return new n74(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, k37Var, this.b, this.s);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public n74(String str, Throwable th, int i, int i2, String str2, int i3, qq4 qq4Var, int i4, k37 k37Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        a7i.f(!z || i2 == 1);
        a7i.f(th != null || i2 == 3);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = qq4Var;
        this.n = i4;
        this.r = k37Var;
        this.s = z;
    }

    public n74(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
