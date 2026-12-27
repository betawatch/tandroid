// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class uef extends c4 implements qv9 {
    public static final Parcelable.Creator<uef> CREATOR = new bdf((byte) 10);
    public final ArrayList a;
    public final String b;

    public uef(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // qv9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.n(parcel, 1, this.a);
        g6h.l(parcel, 2, this.b);
        g6h.s(parcel, r);
    }
}
