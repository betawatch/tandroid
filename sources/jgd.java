// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class jgd extends c4 implements wl9 {
    public static final Parcelable.Creator<jgd> CREATOR = new qed((byte) 10);
    public final ArrayList a;
    public final String b;

    public jgd(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // wl9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.n(parcel, 1, this.a);
        i7f.l(parcel, 2, this.b);
        i7f.s(parcel, r);
    }
}
