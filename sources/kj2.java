// default package

import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kj2 {
    public final String a;
    public final b17 b;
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
    public kj2(jj2 jj2Var) {
        String str;
        int i;
        b17 b17Var;
        Bundle bundle;
        StringBuilder sb;
        StringBuilder sb2;
        String str2;
        String str3;
        int i2;
        str = (String) jj2Var.c;
        this.a = str;
        str.getClass();
        i = 3;
        switch (str) {
            case "image/jpeg":
            case "image/png":
                i = 4;
                b17Var = (b17) jj2Var.h;
                b17Var = b17Var == null ? new b17(i) : b17Var;
                bundle = b17Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) jj2Var.e;
                if (str2 != null) {
                    sb.append(str2);
                }
                str3 = (String) jj2Var.f;
                if (str3 != null) {
                    sb2.append(str3);
                }
                i2 = jj2Var.a;
                if (i2 != 0 && jj2Var.b != 0) {
                    b17.d(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i3 = jj2Var.b;
                    b17.d(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i3);
                    if (sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    sb2.append("(");
                    sb2.append(jj2Var.a);
                    sb2.append("x");
                    sb2.append(jj2Var.b);
                    sb2.append(")");
                }
                if (sb.length() > 0) {
                    b17Var.b("com.google.android.gms.cast.metadata.TITLE", sb.toString());
                } else {
                    b17Var.b("com.google.android.gms.cast.metadata.TITLE", "No Title");
                }
                if (sb2.length() > 0) {
                    b17Var.b("com.google.android.gms.cast.metadata.SUBTITLE", sb2.toString());
                    break;
                }
                break;
            case "application/x-mpegURL":
            case "video/mp4":
                i = 1;
                b17Var = (b17) jj2Var.h;
                if (b17Var == null) {
                }
                bundle = b17Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) jj2Var.e;
                if (str2 != null) {
                }
                str3 = (String) jj2Var.f;
                if (str3 != null) {
                }
                i2 = jj2Var.a;
                if (i2 != 0) {
                    b17.d(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i32 = jj2Var.b;
                    b17.d(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i32);
                    if (sb2.length() > 0) {
                    }
                    sb2.append("(");
                    sb2.append(jj2Var.a);
                    sb2.append("x");
                    sb2.append(jj2Var.b);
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
                    b17Var = null;
                    break;
                }
                b17Var = (b17) jj2Var.h;
                if (b17Var == null) {
                }
                bundle = b17Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) jj2Var.e;
                if (str2 != null) {
                }
                str3 = (String) jj2Var.f;
                if (str3 != null) {
                }
                i2 = jj2Var.a;
                if (i2 != 0) {
                }
                if (sb.length() > 0) {
                }
                if (sb2.length() > 0) {
                }
                break;
        }
        this.b = b17Var;
        this.c = (Uri) jj2Var.g;
        this.d = (String) jj2Var.d;
        this.e = jj2Var.a;
        this.f = jj2Var.b;
    }
}
