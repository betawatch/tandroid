// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class d53 extends c4 {
    public static final Parcelable.Creator<d53> CREATOR = new e41((byte) 14);
    public final Bundle a;

    public d53(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = w4f.r(parcel, 20293);
        w4f.b(parcel, 1, this.a);
        w4f.s(parcel, r);
    }
}
