package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class Status extends c4 implements dj9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final zt2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new zzd(19);

    public Status(int i, String str, PendingIntent pendingIntent, zt2 zt2Var) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = zt2Var;
    }

    public final boolean b() {
        return this.a <= 0;
    }

    public final void c(Activity activity, int i) {
        PendingIntent pendingIntent = this.c;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            w1f.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && r0f.a(this.b, status.b) && r0f.a(this.c, status.c) && r0f.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        ap4 ap4Var = new ap4(this);
        String str = this.b;
        if (str == null) {
            str = h3e.a(this.a);
        }
        ap4Var.a(str, "statusCode");
        ap4Var.a(this.c, "resolution");
        return ap4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.l(parcel, 2, this.b);
        x3f.k(parcel, 3, this.c, i);
        x3f.k(parcel, 4, this.d, i);
        x3f.s(parcel, r2);
    }

    @Override // dj9
    public final Status a() {
        return this;
    }
}
