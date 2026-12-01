// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pe9 extends c4 {
    public static final Parcelable.Creator<pe9> CREATOR = new q07((byte) 17);
    public final Bundle a;
    public os b;

    public pe9(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.b(parcel, 2, this.a);
        x3f.s(parcel, r);
    }
}
