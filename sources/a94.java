// default package

import android.os.Bundle;
import android.os.SystemClock;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class a94 extends Exception {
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
    public final fs4 h;
    public final int n;
    public final w57 r;
    public final boolean s;

    static {
        String str = gmc.a;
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
    public a94(int i, Throwable th, int i2, String str, int i3, fs4 fs4Var, int i4, w57 w57Var, boolean z) {
        this(r0, th, i2, i, r5, r6, r7, i4, w57Var, SystemClock.elapsedRealtime(), z);
        String str2;
        int i5;
        fs4 fs4Var2;
        String str3;
        String str4;
        if (i == 0) {
            str2 = str;
            i5 = i3;
            fs4Var2 = fs4Var;
            str3 = "Source error";
        } else if (i != 1) {
            str3 = i != 3 ? "Unexpected runtime error" : "Remote error";
            str2 = str;
            i5 = i3;
            fs4Var2 = fs4Var;
        } else {
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i5 = i3;
            sb.append(i5);
            sb.append(", format=");
            fs4Var2 = fs4Var;
            sb.append(fs4Var2);
            sb.append(", format_supported=");
            String str5 = gmc.a;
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
                    irb.a();
                    throw null;
                }
                str4 = "YES";
            }
            sb.append(str4);
            str3 = sb.toString();
        }
    }

    public final a94 a(w57 w57Var) {
        String message = getMessage();
        String str = gmc.a;
        return new a94(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, w57Var, this.b, this.s);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a94(String str, Throwable th, int i, int i2, String str2, int i3, fs4 fs4Var, int i4, w57 w57Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        a7f.f(!z || i2 == 1);
        a7f.f(th != null || i2 == 3);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = fs4Var;
        this.n = i4;
        this.r = w57Var;
        this.s = z;
    }

    public a94(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
