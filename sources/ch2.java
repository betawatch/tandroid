// default package

import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ch2 {
    public final String a;
    public final wu6 b;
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
    public ch2(bh2 bh2Var) {
        String str;
        int i;
        wu6 wu6Var;
        Bundle bundle;
        StringBuilder sb;
        StringBuilder sb2;
        String str2;
        String str3;
        int i2;
        str = (String) bh2Var.c;
        this.a = str;
        str.getClass();
        i = 3;
        switch (str) {
            case "image/jpeg":
            case "image/png":
                i = 4;
                wu6Var = (wu6) bh2Var.h;
                wu6Var = wu6Var == null ? new wu6(i) : wu6Var;
                bundle = wu6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) bh2Var.e;
                if (str2 != null) {
                    sb.append(str2);
                }
                str3 = (String) bh2Var.f;
                if (str3 != null) {
                    sb2.append(str3);
                }
                i2 = bh2Var.a;
                if (i2 != 0 && bh2Var.b != 0) {
                    wu6.d(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i3 = bh2Var.b;
                    wu6.d(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i3);
                    if (sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    sb2.append("(");
                    sb2.append(bh2Var.a);
                    sb2.append("x");
                    sb2.append(bh2Var.b);
                    sb2.append(")");
                }
                if (sb.length() > 0) {
                    wu6Var.b("com.google.android.gms.cast.metadata.TITLE", sb.toString());
                } else {
                    wu6Var.b("com.google.android.gms.cast.metadata.TITLE", "No Title");
                }
                if (sb2.length() > 0) {
                    wu6Var.b("com.google.android.gms.cast.metadata.SUBTITLE", sb2.toString());
                    break;
                }
                break;
            case "application/x-mpegURL":
            case "video/mp4":
                i = 1;
                wu6Var = (wu6) bh2Var.h;
                if (wu6Var == null) {
                }
                bundle = wu6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) bh2Var.e;
                if (str2 != null) {
                }
                str3 = (String) bh2Var.f;
                if (str3 != null) {
                }
                i2 = bh2Var.a;
                if (i2 != 0) {
                    wu6.d(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i32 = bh2Var.b;
                    wu6.d(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i32);
                    if (sb2.length() > 0) {
                    }
                    sb2.append("(");
                    sb2.append(bh2Var.a);
                    sb2.append("x");
                    sb2.append(bh2Var.b);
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
                    wu6Var = null;
                    break;
                }
                wu6Var = (wu6) bh2Var.h;
                if (wu6Var == null) {
                }
                bundle = wu6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) bh2Var.e;
                if (str2 != null) {
                }
                str3 = (String) bh2Var.f;
                if (str3 != null) {
                }
                i2 = bh2Var.a;
                if (i2 != 0) {
                }
                if (sb.length() > 0) {
                }
                if (sb2.length() > 0) {
                }
                break;
        }
        this.b = wu6Var;
        this.c = (Uri) bh2Var.g;
        this.d = (String) bh2Var.d;
        this.e = bh2Var.a;
        this.f = bh2Var.b;
    }
}
