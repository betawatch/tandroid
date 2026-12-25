// default package

import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dm2 {
    public final String a;
    public final k67 b;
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
    public dm2(cm2 cm2Var) {
        String str;
        int i;
        k67 k67Var;
        Bundle bundle;
        StringBuilder sb;
        StringBuilder sb2;
        String str2;
        String str3;
        int i2;
        str = (String) cm2Var.c;
        this.a = str;
        str.getClass();
        i = 3;
        switch (str) {
            case "image/jpeg":
            case "image/png":
                i = 4;
                k67Var = (k67) cm2Var.h;
                k67Var = k67Var == null ? new k67(i) : k67Var;
                bundle = k67Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) cm2Var.e;
                if (str2 != null) {
                    sb.append(str2);
                }
                str3 = (String) cm2Var.f;
                if (str3 != null) {
                    sb2.append(str3);
                }
                i2 = cm2Var.a;
                if (i2 != 0 && cm2Var.b != 0) {
                    k67.d(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i3 = cm2Var.b;
                    k67.d(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i3);
                    if (sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    sb2.append("(");
                    sb2.append(cm2Var.a);
                    sb2.append("x");
                    sb2.append(cm2Var.b);
                    sb2.append(")");
                }
                if (sb.length() > 0) {
                    k67Var.b("com.google.android.gms.cast.metadata.TITLE", sb.toString());
                } else {
                    k67Var.b("com.google.android.gms.cast.metadata.TITLE", "No Title");
                }
                if (sb2.length() > 0) {
                    k67Var.b("com.google.android.gms.cast.metadata.SUBTITLE", sb2.toString());
                    break;
                }
                break;
            case "application/x-mpegURL":
            case "video/mp4":
                i = 1;
                k67Var = (k67) cm2Var.h;
                if (k67Var == null) {
                }
                bundle = k67Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) cm2Var.e;
                if (str2 != null) {
                }
                str3 = (String) cm2Var.f;
                if (str3 != null) {
                }
                i2 = cm2Var.a;
                if (i2 != 0) {
                    k67.d(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i32 = cm2Var.b;
                    k67.d(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i32);
                    if (sb2.length() > 0) {
                    }
                    sb2.append("(");
                    sb2.append(cm2Var.a);
                    sb2.append("x");
                    sb2.append(cm2Var.b);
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
                    k67Var = null;
                    break;
                }
                k67Var = (k67) cm2Var.h;
                if (k67Var == null) {
                }
                bundle = k67Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) cm2Var.e;
                if (str2 != null) {
                }
                str3 = (String) cm2Var.f;
                if (str3 != null) {
                }
                i2 = cm2Var.a;
                if (i2 != 0) {
                }
                if (sb.length() > 0) {
                }
                if (sb2.length() > 0) {
                }
                break;
        }
        this.b = k67Var;
        this.c = (Uri) cm2Var.g;
        this.d = (String) cm2Var.d;
        this.e = cm2Var.a;
        this.f = cm2Var.b;
    }
}
