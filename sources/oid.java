// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class oid extends c4 implements gn9 {
    public static final Parcelable.Creator<oid> CREATOR = new vgd((byte) 10);
    public final ArrayList a;
    public final String b;

    public oid(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // gn9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.n(parcel, 1, this.a);
        q9f.l(parcel, 2, this.b);
        q9f.s(parcel, r);
    }
}
