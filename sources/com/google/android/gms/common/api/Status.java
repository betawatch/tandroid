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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class Status extends c4 implements zk9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final su2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new p2e(19);

    public Status(int i, String str, PendingIntent pendingIntent, su2 su2Var) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = su2Var;
    }

    public final boolean b() {
        return this.a <= 0;
    }

    public final void c(Activity activity, int i) {
        PendingIntent pendingIntent = this.c;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            n4f.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && k3f.a(this.b, status.b) && k3f.a(this.c, status.c) && k3f.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        cq4 cq4Var = new cq4(this);
        String str = this.b;
        if (str == null) {
            str = x5e.a(this.a);
        }
        cq4Var.a(str, "statusCode");
        cq4Var.a(this.c, "resolution");
        return cq4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q6f.l(parcel, 2, this.b);
        q6f.k(parcel, 3, this.c, i);
        q6f.k(parcel, 4, this.d, i);
        q6f.s(parcel, r2);
    }

    @Override // zk9
    public final Status a() {
        return this;
    }
}
