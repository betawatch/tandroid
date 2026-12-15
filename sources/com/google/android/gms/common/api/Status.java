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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class Status extends c4 implements dn9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final mv2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new i5e(19);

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
            j7f.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && h6f.a(this.b, status.b) && h6f.a(this.c, status.c) && h6f.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        xt4 xt4Var = new xt4(this);
        String str = this.b;
        if (str == null) {
            str = i9e.a(this.a);
        }
        xt4Var.e(str, "statusCode");
        xt4Var.e(this.c, "resolution");
        return xt4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.l(parcel, 2, this.b);
        m9f.k(parcel, 3, this.c, i);
        m9f.k(parcel, 4, this.d, i);
        m9f.s(parcel, r2);
    }

    @Override // dn9
    public final Status a() {
        return this;
    }
}
