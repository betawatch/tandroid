// default package

import android.os.Bundle;
import android.os.SystemClock;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class i74 extends Exception {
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
    public final np4 h;
    public final int n;
    public final s17 r;
    public final boolean s;

    static {
        String str = ifc.a;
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
    public i74(int i, Throwable th, int i2, String str, int i3, np4 np4Var, int i4, s17 s17Var, boolean z) {
        this(r0, th, i2, i, r5, r6, r7, i4, s17Var, SystemClock.elapsedRealtime(), z);
        String str2;
        int i5;
        np4 np4Var2;
        String str3;
        String str4;
        if (i == 0) {
            str2 = str;
            i5 = i3;
            np4Var2 = np4Var;
            str3 = "Source error";
        } else if (i != 1) {
            str3 = i != 3 ? "Unexpected runtime error" : "Remote error";
            str2 = str;
            i5 = i3;
            np4Var2 = np4Var;
        } else {
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i5 = i3;
            sb.append(i5);
            sb.append(", format=");
            np4Var2 = np4Var;
            sb.append(np4Var2);
            sb.append(", format_supported=");
            String str5 = ifc.a;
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
                    okb.c();
                    throw null;
                }
                str4 = "YES";
            }
            sb.append(str4);
            str3 = sb.toString();
        }
    }

    public final i74 a(s17 s17Var) {
        String message = getMessage();
        String str = ifc.a;
        return new i74(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, s17Var, this.b, this.s);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i74(String str, Throwable th, int i, int i2, String str2, int i3, np4 np4Var, int i4, s17 s17Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        kze.f(!z || i2 == 1);
        kze.f(th != null || i2 == 3);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = np4Var;
        this.n = i4;
        this.r = s17Var;
        this.s = z;
    }

    public i74(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
