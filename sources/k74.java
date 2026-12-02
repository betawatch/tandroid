// default package

import android.os.Bundle;
import android.os.SystemClock;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class k74 extends Exception {
    public static final String E;
    public static final String F;
    public static final String G;
    public static final String w;
    public static final String x;
    public static final String y;
    public final int a;
    public final long b;
    public final Bundle c;
    public final byte d;
    public final String e;
    public final int f;
    public final jq4 h;
    public final int n;
    public final y27 r;
    public final boolean s;

    static {
        String str = mhc.a;
        w = "0";
        x = "1";
        y = "2";
        E = "3";
        F = "4";
        G = "5";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k74(int i, Throwable th, int i2, String str, int i3, jq4 jq4Var, int i4, y27 y27Var, boolean z) {
        this(r0, th, i2, i, r5, r6, r7, i4, y27Var, SystemClock.elapsedRealtime(), z);
        String str2;
        int i5;
        jq4 jq4Var2;
        String str3;
        String str4;
        if (i == 0) {
            str2 = str;
            i5 = i3;
            jq4Var2 = jq4Var;
            str3 = "Source error";
        } else if (i != 1) {
            str3 = i != 3 ? "Unexpected runtime error" : "Remote error";
            str2 = str;
            i5 = i3;
            jq4Var2 = jq4Var;
        } else {
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i5 = i3;
            sb.append(i5);
            sb.append(", format=");
            jq4Var2 = jq4Var;
            sb.append(jq4Var2);
            sb.append(", format_supported=");
            String str5 = mhc.a;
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
                    rmb.c();
                    throw null;
                }
                str4 = "YES";
            }
            sb.append(str4);
            str3 = sb.toString();
        }
    }

    public final k74 a(y27 y27Var) {
        String message = getMessage();
        String str = mhc.a;
        return new k74(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, y27Var, this.b, this.s);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k74(String str, Throwable th, int i, int i2, String str2, int i3, jq4 jq4Var, int i4, y27 y27Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        y1f.f(!z || i2 == 1);
        y1f.f(th != null || i2 == 3);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = jq4Var;
        this.n = i4;
        this.r = y27Var;
        this.s = z;
    }

    public k74(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
