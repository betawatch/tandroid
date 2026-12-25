// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bwf extends c4 implements vu9 {
    public static final Parcelable.Creator<bwf> CREATOR = new grf(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // vu9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 1, this.a, i);
        nlf.p(parcel, 2, this.b);
        nlf.m(parcel, 3, this.c);
        nlf.s(parcel, r);
    }
}
