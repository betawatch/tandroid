// default package

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jbd extends c4 implements dj9 {
    public static final Parcelable.Creator<jbd> CREATOR = new kbd((byte) 2);
    public final int a;
    public final int b;
    public final Intent c;

    public jbd(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }

    @Override // dj9
    public final Status a() {
        return this.b == 0 ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        x3f.k(parcel, 3, this.c, i);
        x3f.s(parcel, r);
    }
}
