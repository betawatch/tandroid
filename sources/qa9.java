// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qa9 extends e4 {
    public static final Parcelable.Creator<qa9> CREATOR = new ty6((byte) 17);
    public final Bundle a;
    public cu b;

    public qa9(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.b(parcel, 2, this.a);
        c9i.s(parcel, r);
    }
}
