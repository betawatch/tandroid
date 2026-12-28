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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class Status extends c4 implements km9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final vu2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new urg(19);

    public Status(int i, String str, PendingIntent pendingIntent, vu2 vu2Var) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = vu2Var;
    }

    public final boolean b() {
        return this.a <= 0;
    }

    public final void d(Activity activity, int i) {
        PendingIntent pendingIntent = this.c;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            dvh.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && tth.a(this.b, status.b) && tth.a(this.c, status.c) && tth.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        jf4 jf4Var = new jf4(this);
        String str = this.b;
        if (str == null) {
            str = bch.a(this.a);
        }
        jf4Var.r(str, "statusCode");
        jf4Var.r(this.c, "resolution");
        return jf4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.l(parcel, 2, this.b);
        wwh.k(parcel, 3, this.c, i);
        wwh.k(parcel, 4, this.d, i);
        wwh.s(parcel, r2);
    }

    @Override // km9
    public final Status a() {
        return this;
    }
}
