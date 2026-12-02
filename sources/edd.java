// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class edd extends c4 implements dj9 {
    public static final Parcelable.Creator<edd> CREATOR = new lbd((byte) 10);
    public final ArrayList a;
    public final String b;

    public edd(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // dj9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.n(parcel, 1, this.a);
        y3f.l(parcel, 2, this.b);
        y3f.s(parcel, r);
    }
}
