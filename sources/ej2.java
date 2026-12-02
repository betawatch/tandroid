// default package

import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ej2 {
    public final String a;
    public final jx6 b;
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
        jx6 jx6Var;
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
                jx6Var = (jx6) dj2Var.h;
                jx6Var = jx6Var == null ? new jx6(i) : jx6Var;
                bundle = jx6Var.b;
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
                    jx6.c(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i3 = dj2Var.b;
                    jx6.c(2, "com.google.android.gms.cast.metadata.HEIGHT");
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
                    jx6Var.b("com.google.android.gms.cast.metadata.TITLE", sb.toString());
                } else {
                    jx6Var.b("com.google.android.gms.cast.metadata.TITLE", "No Title");
                }
                if (sb2.length() > 0) {
                    jx6Var.b("com.google.android.gms.cast.metadata.SUBTITLE", sb2.toString());
                    break;
                }
                break;
            case "application/x-mpegURL":
            case "video/mp4":
                i = 1;
                jx6Var = (jx6) dj2Var.h;
                if (jx6Var == null) {
                }
                bundle = jx6Var.b;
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
                    jx6.c(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i32 = dj2Var.b;
                    jx6.c(2, "com.google.android.gms.cast.metadata.HEIGHT");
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
                    jx6Var = null;
                    break;
                }
                jx6Var = (jx6) dj2Var.h;
                if (jx6Var == null) {
                }
                bundle = jx6Var.b;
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
        this.b = jx6Var;
        this.c = (Uri) dj2Var.g;
        this.d = (String) dj2Var.d;
        this.e = dj2Var.a;
        this.f = dj2Var.b;
    }
}
