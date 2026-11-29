// default package

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class a9d extends c4 implements ch9 {
    public static final Parcelable.Creator<a9d> CREATOR = new b9d((byte) 2);
    public final int a;
    public final int b;
    public final Intent c;

    public a9d(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }

    @Override // ch9
    public final Status a() {
        return this.b == 0 ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m1f.k(parcel, 3, this.c, i);
        m1f.s(parcel, r);
    }
}
