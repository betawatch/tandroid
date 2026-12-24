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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class Status extends c4 implements cp9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final kv2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new u8e(19);

    public Status(int i, String str, PendingIntent pendingIntent, kv2 kv2Var) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = kv2Var;
    }

    public final boolean b() {
        return this.a <= 0;
    }

    public final void d(Activity activity, int i) {
        PendingIntent pendingIntent = this.c;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            raf.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && o9f.a(this.b, status.b) && o9f.a(this.c, status.c) && o9f.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        xq4 xq4Var = new xq4(this);
        String str = this.b;
        if (str == null) {
            str = kbe.a(this.a);
        }
        xq4Var.l(str, "statusCode");
        xq4Var.l(this.c, "resolution");
        return xq4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        ucf.l(parcel, 2, this.b);
        ucf.k(parcel, 3, this.c, i);
        ucf.k(parcel, 4, this.d, i);
        ucf.s(parcel, r2);
    }

    @Override // cp9
    public final Status a() {
        return this;
    }
}
