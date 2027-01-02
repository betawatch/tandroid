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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class Status extends e4 implements ve9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final ks2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new w2h(19);

    public Status(int i, String str, PendingIntent pendingIntent, ks2 ks2Var) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = ks2Var;
    }

    public final boolean b() {
        return this.a <= 0;
    }

    public final void d(Activity activity, int i) {
        PendingIntent pendingIntent = this.c;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            c7i.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && y5i.a(this.b, status.b) && y5i.a(this.c, status.c) && y5i.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        nf3 nf3Var = new nf3(this);
        String str = this.b;
        if (str == null) {
            str = joh.a(this.a);
        }
        nf3Var.b(str, "statusCode");
        nf3Var.b(this.c, "resolution");
        return nf3Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9i.l(parcel, 2, this.b);
        c9i.k(parcel, 3, this.c, i);
        c9i.k(parcel, 4, this.d, i);
        c9i.s(parcel, r2);
    }

    @Override // ve9
    public final Status a() {
        return this;
    }
}
