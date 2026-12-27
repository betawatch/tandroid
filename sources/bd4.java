// default package

import android.os.Bundle;
import android.os.SystemClock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bd4 extends Exception {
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
    public final bx4 h;
    public final int n;
    public final jc7 r;
    public final boolean s;

    static {
        String str = ufe.a;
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
    public bd4(int i, Throwable th, int i2, String str, int i3, bx4 bx4Var, int i4, jc7 jc7Var, boolean z) {
        this(r0, th, i2, i, r5, r6, r7, i4, jc7Var, SystemClock.elapsedRealtime(), z);
        String str2;
        int i5;
        bx4 bx4Var2;
        String str3;
        String str4;
        if (i == 0) {
            str2 = str;
            i5 = i3;
            bx4Var2 = bx4Var;
            str3 = "Source error";
        } else if (i != 1) {
            str3 = i != 3 ? "Unexpected runtime error" : "Remote error";
            str2 = str;
            i5 = i3;
            bx4Var2 = bx4Var;
        } else {
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i5 = i3;
            sb.append(i5);
            sb.append(", format=");
            bx4Var2 = bx4Var;
            sb.append(bx4Var2);
            sb.append(", format_supported=");
            String str5 = ufe.a;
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
                    ujd.a();
                    throw null;
                }
                str4 = "YES";
            }
            sb.append(str4);
            str3 = sb.toString();
        }
    }

    public final bd4 a(jc7 jc7Var) {
        String message = getMessage();
        String str = ufe.a;
        return new bd4(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, jc7Var, this.b, this.s);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public bd4(String str, Throwable th, int i, int i2, String str2, int i3, bx4 bx4Var, int i4, jc7 jc7Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        v2h.f(!z || i2 == 1);
        v2h.f(th != null || i2 == 3);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = bx4Var;
        this.n = i4;
        this.r = jc7Var;
        this.s = z;
    }

    public bd4(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
