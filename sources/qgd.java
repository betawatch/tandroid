// default package

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qgd extends c4 implements dn9 {
    public static final Parcelable.Creator<qgd> CREATOR = new rgd((byte) 2);
    public final int a;
    public final int b;
    public final Intent c;

    public qgd(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }

    @Override // dn9
    public final Status a() {
        return this.b == 0 ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m9f.k(parcel, 3, this.c, i);
        m9f.s(parcel, r);
    }
}
