// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qgd extends c4 implements em9 {
    public static final Parcelable.Creator<qgd> CREATOR = new xed((byte) 10);
    public final ArrayList a;
    public final String b;

    public qgd(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // em9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.n(parcel, 1, this.a);
        r7f.l(parcel, 2, this.b);
        r7f.s(parcel, r);
    }
}
