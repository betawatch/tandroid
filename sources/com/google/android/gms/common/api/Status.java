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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class Status extends c4 implements gn9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final mv2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new m5e(19);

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
            n7f.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && l6f.a(this.b, status.b) && l6f.a(this.c, status.c) && l6f.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        yt4 yt4Var = new yt4(this);
        String str = this.b;
        if (str == null) {
            str = m9e.a(this.a);
        }
        yt4Var.e(str, "statusCode");
        yt4Var.e(this.c, "resolution");
        return yt4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.l(parcel, 2, this.b);
        q9f.k(parcel, 3, this.c, i);
        q9f.k(parcel, 4, this.d, i);
        q9f.s(parcel, r2);
    }

    @Override // gn9
    public final Status a() {
        return this;
    }
}
