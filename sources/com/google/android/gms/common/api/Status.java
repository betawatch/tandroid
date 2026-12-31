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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class Status extends e4 implements qi9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final gt2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new d3h(19);

    public Status(int i, String str, PendingIntent pendingIntent, gt2 gt2Var) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = gt2Var;
    }

    public final boolean b() {
        return this.a <= 0;
    }

    public final void d(Activity activity, int i) {
        PendingIntent pendingIntent = this.c;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            z6i.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && t5i.a(this.b, status.b) && t5i.a(this.c, status.c) && t5i.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        nw3 nw3Var = new nw3(this);
        String str = this.b;
        if (str == null) {
            str = loh.a(this.a);
        }
        nw3Var.j(str, "statusCode");
        nw3Var.j(this.c, "resolution");
        return nw3Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.l(parcel, 2, this.b);
        o8i.k(parcel, 3, this.c, i);
        o8i.k(parcel, 4, this.d, i);
        o8i.s(parcel, r2);
    }

    @Override // qi9
    public final Status a() {
        return this;
    }
}
