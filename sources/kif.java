// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kif extends c4 implements wl9 {
    public static final Parcelable.Creator<kif> CREATOR = new qdf(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // wl9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 1, this.a, i);
        i7f.p(parcel, 2, this.b);
        i7f.m(parcel, 3, this.c);
        i7f.s(parcel, r);
    }
}
