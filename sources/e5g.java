// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e5g extends c4 implements km9 {
    public static final Parcelable.Creator<e5g> CREATOR = new l3g((byte) 10);
    public final ArrayList a;
    public final String b;

    public e5g(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // km9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.n(parcel, 1, this.a);
        wwh.l(parcel, 2, this.b);
        wwh.s(parcel, r);
    }
}
