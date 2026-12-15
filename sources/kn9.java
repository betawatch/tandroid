// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class kn9 implements Parcelable {
    public static final Parcelable.Creator<kn9> CREATOR = new t37(18);
    public or5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            or5 or5Var = this.a;
            if (or5Var == null) {
                or5Var = new jn9(this);
                this.a = or5Var;
            }
            parcel.writeStrongBinder(or5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
