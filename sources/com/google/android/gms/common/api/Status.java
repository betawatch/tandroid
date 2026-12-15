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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class Status extends c4 implements an9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final mv2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new y4e(19);

    public Status(int i, String str, PendingIntent pendingIntent, mv2 mv2Var) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = mv2Var;
    }

    public final boolean b() {
        return this.a <= 0;
    }

    public final void c(Activity activity, int i) {
        PendingIntent pendingIntent = this.c;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            z6f.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && x5f.a(this.b, status.b) && x5f.a(this.c, status.c) && x5f.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        vt4 vt4Var = new vt4(this);
        String str = this.b;
        if (str == null) {
            str = y8e.a(this.a);
        }
        vt4Var.e(str, "statusCode");
        vt4Var.e(this.c, "resolution");
        return vt4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9f.l(parcel, 2, this.b);
        c9f.k(parcel, 3, this.c, i);
        c9f.k(parcel, 4, this.d, i);
        c9f.s(parcel, r2);
    }

    @Override // an9
    public final Status a() {
        return this;
    }
}
