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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class Status extends c4 implements eu9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final sw2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new rfe(19);

    public Status(int i, String str, PendingIntent pendingIntent, sw2 sw2Var) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = sw2Var;
    }

    public final boolean b() {
        return this.a <= 0;
    }

    public final void c(Activity activity, int i) {
        PendingIntent pendingIntent = this.c;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            mif.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && ghf.a(this.b, status.b) && ghf.a(this.c, status.c) && ghf.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        lu4 lu4Var = new lu4(this);
        String str = this.b;
        if (str == null) {
            str = rpe.a(this.a);
        }
        lu4Var.f(str, "statusCode");
        lu4Var.f(this.c, "resolution");
        return lu4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.l(parcel, 2, this.b);
        hkf.k(parcel, 3, this.c, i);
        hkf.k(parcel, 4, this.d, i);
        hkf.s(parcel, r2);
    }

    @Override // eu9
    public final Status a() {
        return this;
    }
}
