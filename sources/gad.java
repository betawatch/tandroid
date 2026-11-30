// default package

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gad extends c4 implements zh9 {
    public static final Parcelable.Creator<gad> CREATOR = new had((byte) 2);
    public final int a;
    public final int b;
    public final Intent c;

    public gad(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }

    @Override // zh9
    public final Status a() {
        return this.b == 0 ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u2f.k(parcel, 3, this.c, i);
        u2f.s(parcel, r);
    }
}
