// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dxe extends c4 implements vu9 {
    public static final Parcelable.Creator<dxe> CREATOR = new xpe(20);
    public final Status a;

    public dxe(Status status) {
        this.a = status;
    }

    @Override // vu9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 1, this.a, i);
        nlf.s(parcel, r);
    }
}
