// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fud extends c4 implements vu9 {
    public static final Parcelable.Creator<fud> CREATOR = new msd((byte) 10);
    public final ArrayList a;
    public final String b;

    public fud(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // vu9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.n(parcel, 1, this.a);
        nlf.l(parcel, 2, this.b);
        nlf.s(parcel, r);
    }
}
