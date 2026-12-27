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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class Status extends c4 implements ru9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final mx2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new yzf(19);

    public Status(int i, String str, PendingIntent pendingIntent, mx2 mx2Var) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = mx2Var;
    }

    public final boolean b() {
        return this.a <= 0;
    }

    public final void d(Activity activity, int i) {
        PendingIntent pendingIntent = this.c;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            t2h.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && m1h.a(this.b, status.b) && m1h.a(this.c, status.c) && m1h.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        ts4 ts4Var = new ts4(this);
        String str = this.b;
        if (str == null) {
            str = hjg.a(this.a);
        }
        ts4Var.d(str, "statusCode");
        ts4Var.d(this.c, "resolution");
        return ts4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        s4h.l(parcel, 2, this.b);
        s4h.k(parcel, 3, this.c, i);
        s4h.k(parcel, 4, this.d, i);
        s4h.s(parcel, r2);
    }

    @Override // ru9
    public final Status a() {
        return this;
    }
}
