// default package

import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nj2 {
    public final String a;
    public final fz6 b;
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
    public nj2(mj2 mj2Var) {
        String str;
        int i;
        fz6 fz6Var;
        Bundle bundle;
        StringBuilder sb;
        StringBuilder sb2;
        String str2;
        String str3;
        int i2;
        str = (String) mj2Var.c;
        this.a = str;
        str.getClass();
        i = 3;
        switch (str) {
            case "image/jpeg":
            case "image/png":
                i = 4;
                fz6Var = (fz6) mj2Var.h;
                fz6Var = fz6Var == null ? new fz6(i) : fz6Var;
                bundle = fz6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) mj2Var.e;
                if (str2 != null) {
                    sb.append(str2);
                }
                str3 = (String) mj2Var.f;
                if (str3 != null) {
                    sb2.append(str3);
                }
                i2 = mj2Var.a;
                if (i2 != 0 && mj2Var.b != 0) {
                    fz6.c(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i3 = mj2Var.b;
                    fz6.c(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i3);
                    if (sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    sb2.append("(");
                    sb2.append(mj2Var.a);
                    sb2.append("x");
                    sb2.append(mj2Var.b);
                    sb2.append(")");
                }
                if (sb.length() > 0) {
                    fz6Var.b("com.google.android.gms.cast.metadata.TITLE", sb.toString());
                } else {
                    fz6Var.b("com.google.android.gms.cast.metadata.TITLE", "No Title");
                }
                if (sb2.length() > 0) {
                    fz6Var.b("com.google.android.gms.cast.metadata.SUBTITLE", sb2.toString());
                    break;
                }
                break;
            case "application/x-mpegURL":
            case "video/mp4":
                i = 1;
                fz6Var = (fz6) mj2Var.h;
                if (fz6Var == null) {
                }
                bundle = fz6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) mj2Var.e;
                if (str2 != null) {
                }
                str3 = (String) mj2Var.f;
                if (str3 != null) {
                }
                i2 = mj2Var.a;
                if (i2 != 0) {
                    fz6.c(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i32 = mj2Var.b;
                    fz6.c(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i32);
                    if (sb2.length() > 0) {
                    }
                    sb2.append("(");
                    sb2.append(mj2Var.a);
                    sb2.append("x");
                    sb2.append(mj2Var.b);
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
                    fz6Var = null;
                    break;
                }
                fz6Var = (fz6) mj2Var.h;
                if (fz6Var == null) {
                }
                bundle = fz6Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) mj2Var.e;
                if (str2 != null) {
                }
                str3 = (String) mj2Var.f;
                if (str3 != null) {
                }
                i2 = mj2Var.a;
                if (i2 != 0) {
                }
                if (sb.length() > 0) {
                }
                if (sb2.length() > 0) {
                }
                break;
        }
        this.b = fz6Var;
        this.c = (Uri) mj2Var.g;
        this.d = (String) mj2Var.d;
        this.e = mj2Var.a;
        this.f = mj2Var.b;
    }
}
