// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qh9 extends c4 {
    public static final Parcelable.Creator<qh9> CREATOR = new s27((byte) 17);
    public final Bundle a;
    public ot b;

    public qh9(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.b(parcel, 2, this.a);
        i7f.s(parcel, r);
    }
}
