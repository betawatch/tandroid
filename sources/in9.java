// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class in9 implements Parcelable {
    public static final Parcelable.Creator<in9> CREATOR = new r37(18);
    public mr5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            mr5 mr5Var = this.a;
            if (mr5Var == null) {
                mr5Var = new hn9(this);
                this.a = mr5Var;
            }
            parcel.writeStrongBinder(mr5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
