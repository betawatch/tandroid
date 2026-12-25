// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mq9 extends c4 {
    public static final Parcelable.Creator<mq9> CREATOR = new ha7((byte) 17);
    public final Bundle a;
    public ru b;

    public mq9(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.b(parcel, 2, this.a);
        nlf.s(parcel, r);
    }
}
