// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ri5 extends c4 {
    public static final Parcelable.Creator<ri5> CREATOR = new htd(3);
    public final String a;
    public final byte[] b;
    public final int c;

    public ri5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.c(parcel, 3, this.b);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q6f.s(parcel, r);
    }
}
