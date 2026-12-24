// default package

import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fm2 {
    public final String a;
    public final z67 b;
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
    public fm2(em2 em2Var) {
        String str;
        int i;
        z67 z67Var;
        Bundle bundle;
        StringBuilder sb;
        StringBuilder sb2;
        String str2;
        String str3;
        int i2;
        str = (String) em2Var.c;
        this.a = str;
        str.getClass();
        i = 3;
        switch (str) {
            case "image/jpeg":
            case "image/png":
                i = 4;
                z67Var = (z67) em2Var.h;
                z67Var = z67Var == null ? new z67(i) : z67Var;
                bundle = z67Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) em2Var.e;
                if (str2 != null) {
                    sb.append(str2);
                }
                str3 = (String) em2Var.f;
                if (str3 != null) {
                    sb2.append(str3);
                }
                i2 = em2Var.a;
                if (i2 != 0 && em2Var.b != 0) {
                    z67.d(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i3 = em2Var.b;
                    z67.d(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i3);
                    if (sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    sb2.append("(");
                    sb2.append(em2Var.a);
                    sb2.append("x");
                    sb2.append(em2Var.b);
                    sb2.append(")");
                }
                if (sb.length() > 0) {
                    z67Var.b("com.google.android.gms.cast.metadata.TITLE", sb.toString());
                } else {
                    z67Var.b("com.google.android.gms.cast.metadata.TITLE", "No Title");
                }
                if (sb2.length() > 0) {
                    z67Var.b("com.google.android.gms.cast.metadata.SUBTITLE", sb2.toString());
                    break;
                }
                break;
            case "application/x-mpegURL":
            case "video/mp4":
                i = 1;
                z67Var = (z67) em2Var.h;
                if (z67Var == null) {
                }
                bundle = z67Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) em2Var.e;
                if (str2 != null) {
                }
                str3 = (String) em2Var.f;
                if (str3 != null) {
                }
                i2 = em2Var.a;
                if (i2 != 0) {
                    z67.d(2, "com.google.android.gms.cast.metadata.WIDTH");
                    bundle.putInt("com.google.android.gms.cast.metadata.WIDTH", i2);
                    int i32 = em2Var.b;
                    z67.d(2, "com.google.android.gms.cast.metadata.HEIGHT");
                    bundle.putInt("com.google.android.gms.cast.metadata.HEIGHT", i32);
                    if (sb2.length() > 0) {
                    }
                    sb2.append("(");
                    sb2.append(em2Var.a);
                    sb2.append("x");
                    sb2.append(em2Var.b);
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
                    z67Var = null;
                    break;
                }
                z67Var = (z67) em2Var.h;
                if (z67Var == null) {
                }
                bundle = z67Var.b;
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                str2 = (String) em2Var.e;
                if (str2 != null) {
                }
                str3 = (String) em2Var.f;
                if (str3 != null) {
                }
                i2 = em2Var.a;
                if (i2 != 0) {
                }
                if (sb.length() > 0) {
                }
                if (sb2.length() > 0) {
                }
                break;
        }
        this.b = z67Var;
        this.c = (Uri) em2Var.g;
        this.d = (String) em2Var.d;
        this.e = em2Var.a;
        this.f = em2Var.b;
    }
}
