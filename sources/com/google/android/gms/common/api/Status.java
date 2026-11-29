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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class Status extends c4 implements ch9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final cu2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new rxd(19);

    public Status(int i, String str, PendingIntent pendingIntent, cu2 cu2Var) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = cu2Var;
    }

    public final boolean b() {
        return this.a <= 0;
    }

    public final void c(Activity activity, int i) {
        PendingIntent pendingIntent = this.c;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            hze.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && fye.a(this.b, status.b) && fye.a(this.c, status.c) && fye.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        do4 do4Var = new do4(this);
        String str = this.b;
        if (str == null) {
            str = d0e.a(this.a);
        }
        do4Var.a(str, "statusCode");
        do4Var.a(this.c, "resolution");
        return do4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m1f.l(parcel, 2, this.b);
        m1f.k(parcel, 3, this.c, i);
        m1f.k(parcel, 4, this.d, i);
        m1f.s(parcel, r2);
    }

    @Override // ch9
    public final Status a() {
        return this;
    }
}
