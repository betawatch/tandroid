// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ux5 extends c4 {
    public static final Parcelable.Creator<ux5> CREATOR = new zcf((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.h(parcel, 2, this.a);
        q6f.l(parcel, 4, this.b);
        q6f.l(parcel, 5, this.c);
        q6f.h(parcel, 6, this.d);
        boolean z = this.e;
        q6f.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        q6f.l(parcel, 8, this.f);
        q6f.s(parcel, r);
    }
}
