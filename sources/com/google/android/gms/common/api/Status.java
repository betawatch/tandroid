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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class Status extends c4 implements qv9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final nx2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new n1g(19);

    public Status(int i, String str, PendingIntent pendingIntent, nx2 nx2Var) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = nx2Var;
    }

    public final boolean b() {
        return this.a <= 0;
    }

    public final void d(Activity activity, int i) {
        PendingIntent pendingIntent = this.c;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            g4h.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && a3h.a(this.b, status.b) && a3h.a(this.c, status.c) && a3h.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        us4 us4Var = new us4(this);
        String str = this.b;
        if (str == null) {
            str = qkg.a(this.a);
        }
        us4Var.d(str, "statusCode");
        us4Var.d(this.c, "resolution");
        return us4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.l(parcel, 2, this.b);
        g6h.k(parcel, 3, this.c, i);
        g6h.k(parcel, 4, this.d, i);
        g6h.s(parcel, r2);
    }

    @Override // qv9
    public final Status a() {
        return this;
    }
}
