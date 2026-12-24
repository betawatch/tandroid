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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class Status extends c4 implements vv9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final vx2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new hie(19);

    public Status(int i, String str, PendingIntent pendingIntent, vx2 vx2Var) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = vx2Var;
    }

    public final boolean b() {
        return this.a <= 0;
    }

    public final void d(Activity activity, int i) {
        PendingIntent pendingIntent = this.c;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            zkf.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && tjf.a(this.b, status.b) && tjf.a(this.c, status.c) && tjf.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        ct4 ct4Var = new ct4(this);
        String str = this.b;
        if (str == null) {
            str = gse.a(this.a);
        }
        ct4Var.b(str, "statusCode");
        ct4Var.b(this.c, "resolution");
        return ct4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.l(parcel, 2, this.b);
        umf.k(parcel, 3, this.c, i);
        umf.k(parcel, 4, this.d, i);
        umf.s(parcel, r2);
    }

    @Override // vv9
    public final Status a() {
        return this;
    }
}
