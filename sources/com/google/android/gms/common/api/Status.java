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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class Status extends c4 implements vu9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final tx2 d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status n = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new yge(19);

    public Status(int i, String str, PendingIntent pendingIntent, tx2 tx2Var) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = tx2Var;
    }

    public final boolean b() {
        return this.a <= 0;
    }

    public final void d(Activity activity, int i) {
        PendingIntent pendingIntent = this.c;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            rjf.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && lif.a(this.b, status.b) && lif.a(this.c, status.c) && lif.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        at4 at4Var = new at4(this);
        String str = this.b;
        if (str == null) {
            str = b0f.a(this.a);
        }
        at4Var.b(str, "statusCode");
        at4Var.b(this.c, "resolution");
        return at4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r2 = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.l(parcel, 2, this.b);
        nlf.k(parcel, 3, this.c, i);
        nlf.k(parcel, 4, this.d, i);
        nlf.s(parcel, r2);
    }

    @Override // vu9
    public final Status a() {
        return this;
    }
}
