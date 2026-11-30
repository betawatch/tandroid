// default package

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fk2 extends c4 {
    public static final Parcelable.Creator<fk2> CREATOR = new bed((byte) 1);
    public final Intent a;

    public fk2(Intent intent) {
        this.a = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 1, this.a, i);
        u2f.s(parcel, r);
    }
}
