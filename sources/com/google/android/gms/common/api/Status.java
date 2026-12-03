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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class Status extends c4 implements tj9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final ru2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new a1e(19);

    public Status(int i, String str, PendingIntent pendingIntent, ru2 ru2Var) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = ru2Var;
    }

    public final boolean b() {
        return this.a <= 0;
    }

    public final void c(Activity activity, int i) {
        PendingIntent pendingIntent = this.c;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            v2f.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && q1f.a(this.b, status.b) && q1f.a(this.c, status.c) && q1f.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        tp4 tp4Var = new tp4(this);
        String str = this.b;
        if (str == null) {
            str = i4e.a(this.a);
        }
        tp4Var.a(str, "statusCode");
        tp4Var.a(this.c, "resolution");
        return tp4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.l(parcel, 2, this.b);
        w4f.k(parcel, 3, this.c, i);
        w4f.k(parcel, 4, this.d, i);
        w4f.s(parcel, r2);
    }

    @Override // tj9
    public final Status a() {
        return this;
    }
}
