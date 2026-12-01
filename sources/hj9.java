// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class hj9 implements Parcelable {
    public static final Parcelable.Creator<hj9> CREATOR = new q07(18);
    public do5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            do5 do5Var = this.a;
            if (do5Var == null) {
                do5Var = new gj9(this);
                this.a = do5Var;
            }
            parcel.writeStrongBinder(do5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
