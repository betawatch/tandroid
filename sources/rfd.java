// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rfd extends c4 implements zk9 {
    public static final Parcelable.Creator<rfd> CREATOR = new ydd((byte) 10);
    public final ArrayList a;
    public final String b;

    public rfd(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // zk9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.n(parcel, 1, this.a);
        q6f.l(parcel, 2, this.b);
        q6f.s(parcel, r);
    }
}
