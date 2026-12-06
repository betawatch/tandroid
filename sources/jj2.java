// default package

import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jj2 {
    public final String a;
    public final ay6 b;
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
    public jj2(ij2 ij2Var) {
        String str;
        int i;
        ay6 ay6Var;
        Bundle bundle;
        StringBuilder sb;
        StringBuilder sb2;
        String str2;
        String str3;
        int i2;
        str = (String) ij2Var.c;
        this.a = str;
        str.getClass();
        i = 3;
        switch (str) {
            case "image/jpeg":
            case "image/png":
                i = 4;
                ay6Var = (ay6) ij2Var.h;
                ay6Var = ay6Var == null ? new ay6(i) : ay6Var;
                bundle = ay6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) ij2Var.e;
                if (str2 != null) {
                    sb.append(str2);
                }
                str3 = (String) ij2Var.f;
                if (str3 != null) {
                    sb2.append(str3);
                }
                i2 = ij2Var.a;
                if (i2 != 0 && ij2Var.b != 0) {
                    ay6.c(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i3 = ij2Var.b;
                    ay6.c(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i3);
                    if (sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    sb2.append("(");
                    sb2.append(ij2Var.a);
                    sb2.append("x");
                    sb2.append(ij2Var.b);
                    sb2.append(")");
                }
                if (sb.length() > 0) {
                    ay6Var.b("com.google.android.gms.cast.metadata.TITLE", sb.toString());
                } else {
                    ay6Var.b("com.google.android.gms.cast.metadata.TITLE", "No Title");
                }
                if (sb2.length() > 0) {
                    ay6Var.b("com.google.android.gms.cast.metadata.SUBTITLE", sb2.toString());
                    break;
                }
                break;
            case "application/x-mpegURL":
            case "video/mp4":
                i = 1;
                ay6Var = (ay6) ij2Var.h;
                if (ay6Var == null) {
                }
                bundle = ay6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) ij2Var.e;
                if (str2 != null) {
                }
                str3 = (String) ij2Var.f;
                if (str3 != null) {
                }
                i2 = ij2Var.a;
                if (i2 != 0) {
                    ay6.c(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i32 = ij2Var.b;
                    ay6.c(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i32);
                    if (sb2.length() > 0) {
                    }
                    sb2.append("(");
                    sb2.append(ij2Var.a);
                    sb2.append("x");
                    sb2.append(ij2Var.b);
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
                    ay6Var = null;
                    break;
                }
                ay6Var = (ay6) ij2Var.h;
                if (ay6Var == null) {
                }
                bundle = ay6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) ij2Var.e;
                if (str2 != null) {
                }
                str3 = (String) ij2Var.f;
                if (str3 != null) {
                }
                i2 = ij2Var.a;
                if (i2 != 0) {
                }
                if (sb.length() > 0) {
                }
                if (sb2.length() > 0) {
                }
                break;
        }
        this.b = ay6Var;
        this.c = (Uri) ij2Var.g;
        this.d = (String) ij2Var.d;
        this.e = ij2Var.a;
        this.f = ij2Var.b;
    }
}
