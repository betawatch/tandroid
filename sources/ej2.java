// default package

import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ej2 {
    public final String a;
    public final ix6 b;
    public final Uri c;
    public final String d;
    public final int e;
    public final int f;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ej2(dj2 dj2Var) {
        String str;
        int i;
        ix6 ix6Var;
        Bundle bundle;
        StringBuilder sb;
        StringBuilder sb2;
        String str2;
        String str3;
        int i2;
        str = (String) dj2Var.c;
        this.a = str;
        str.getClass();
        i = 3;
        switch (str) {
            case "image/jpeg":
            case "image/png":
                i = 4;
                ix6Var = (ix6) dj2Var.h;
                ix6Var = ix6Var == null ? new ix6(i) : ix6Var;
                bundle = ix6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) dj2Var.e;
                if (str2 != null) {
                    sb.append(str2);
                }
                str3 = (String) dj2Var.f;
                if (str3 != null) {
                    sb2.append(str3);
                }
                i2 = dj2Var.a;
                if (i2 != 0 && dj2Var.b != 0) {
                    ix6.c(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i3 = dj2Var.b;
                    ix6.c(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i3);
                    if (sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    sb2.append("(");
                    sb2.append(dj2Var.a);
                    sb2.append("x");
                    sb2.append(dj2Var.b);
                    sb2.append(")");
                }
                if (sb.length() > 0) {
                    ix6Var.b("com.google.android.gms.cast.metadata.TITLE", sb.toString());
                } else {
                    ix6Var.b("com.google.android.gms.cast.metadata.TITLE", "No Title");
                }
                if (sb2.length() > 0) {
                    ix6Var.b("com.google.android.gms.cast.metadata.SUBTITLE", sb2.toString());
                    break;
                }
                break;
            case "application/x-mpegURL":
            case "video/mp4":
                i = 1;
                ix6Var = (ix6) dj2Var.h;
                if (ix6Var == null) {
                }
                bundle = ix6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) dj2Var.e;
                if (str2 != null) {
                }
                str3 = (String) dj2Var.f;
                if (str3 != null) {
                }
                i2 = dj2Var.a;
                if (i2 != 0) {
                    ix6.c(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i32 = dj2Var.b;
                    ix6.c(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i32);
                    if (sb2.length() > 0) {
                    }
                    sb2.append("(");
                    sb2.append(dj2Var.a);
                    sb2.append("x");
                    sb2.append(dj2Var.b);
                    sb2.append(")");
                    break;
                }
                if (sb.length() > 0) {
                }
                if (sb2.length() > 0) {
                }
                break;
            default:
                if (!str.startsWith("audio/")) {
                    ix6Var = null;
                    break;
                }
                ix6Var = (ix6) dj2Var.h;
                if (ix6Var == null) {
                }
                bundle = ix6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) dj2Var.e;
                if (str2 != null) {
                }
                str3 = (String) dj2Var.f;
                if (str3 != null) {
                }
                i2 = dj2Var.a;
                if (i2 != 0) {
                }
                if (sb.length() > 0) {
                }
                if (sb2.length() > 0) {
                }
                break;
        }
        this.b = ix6Var;
        this.c = (Uri) dj2Var.g;
        this.d = (String) dj2Var.d;
        this.e = dj2Var.a;
        this.f = dj2Var.b;
    }
}
