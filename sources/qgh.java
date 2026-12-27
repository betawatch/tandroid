// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qgh extends c4 implements qv9 {
    public static final Parcelable.Creator<qgh> CREATOR = new vbh(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // qv9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 1, this.a, i);
        g6h.p(parcel, 2, this.b);
        g6h.m(parcel, 3, this.c);
        g6h.s(parcel, r);
    }
}
