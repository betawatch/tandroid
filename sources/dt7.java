// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dt7 extends c4 {
    public static final Parcelable.Creator<dt7> CREATOR = new tsf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public dt7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q6f.l(parcel, 4, this.c);
        q6f.s(parcel, r);
    }
}
