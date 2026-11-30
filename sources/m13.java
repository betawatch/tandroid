// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class m13 extends c4 {
    public static final Parcelable.Creator<m13> CREATOR = new h31((byte) 12);
    public final String a;
    public final Bundle b;

    public m13(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.b(parcel, 2, this.b);
        u2f.s(parcel, r);
    }
}
