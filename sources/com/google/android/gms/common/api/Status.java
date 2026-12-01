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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class Status extends c4 implements dj9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final zt2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new a0e(19);

    public Status(int i, String str, PendingIntent pendingIntent, zt2 zt2Var) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = zt2Var;
    }

    public final boolean b() {
        return this.a <= 0;
    }

    public final void c(Activity activity, int i) {
        PendingIntent pendingIntent = this.c;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            x1f.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && s0f.a(this.b, status.b) && s0f.a(this.c, status.c) && s0f.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        zo4 zo4Var = new zo4(this);
        String str = this.b;
        if (str == null) {
            str = i3e.a(this.a);
        }
        zo4Var.a(str, "statusCode");
        zo4Var.a(this.c, "resolution");
        return zo4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.l(parcel, 2, this.b);
        y3f.k(parcel, 3, this.c, i);
        y3f.k(parcel, 4, this.d, i);
        y3f.s(parcel, r2);
    }

    @Override // dj9
    public final Status a() {
        return this;
    }
}
