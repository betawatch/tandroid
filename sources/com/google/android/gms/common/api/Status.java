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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class Status extends c4 implements zh9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final gt2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new xyd(19);

    public Status(int i, String str, PendingIntent pendingIntent, gt2 gt2Var) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = gt2Var;
    }

    public final boolean b() {
        return this.a <= 0;
    }

    public final void c(Activity activity, int i) {
        PendingIntent pendingIntent = this.c;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            r0f.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && nze.a(this.b, status.b) && nze.a(this.c, status.c) && nze.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        wn4 wn4Var = new wn4(this);
        String str = this.b;
        if (str == null) {
            str = n1e.a(this.a);
        }
        wn4Var.a(str, "statusCode");
        wn4Var.a(this.c, "resolution");
        return wn4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.l(parcel, 2, this.b);
        u2f.k(parcel, 3, this.c, i);
        u2f.k(parcel, 4, this.d, i);
        u2f.s(parcel, r2);
    }

    @Override // zh9
    public final Status a() {
        return this;
    }
}
