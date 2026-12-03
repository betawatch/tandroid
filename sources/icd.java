// default package

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class icd extends c4 implements tj9 {
    public static final Parcelable.Creator<icd> CREATOR = new jcd((byte) 2);
    public final int a;
    public final int b;
    public final Intent c;

    public icd(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }

    @Override // tj9
    public final Status a() {
        return this.b == 0 ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        v4f.k(parcel, 3, this.c, i);
        v4f.s(parcel, r);
    }
}
