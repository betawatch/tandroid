// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class en9 implements Parcelable {
    public static final Parcelable.Creator<en9> CREATOR = new n37(18);
    public jr5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            jr5 jr5Var = this.a;
            if (jr5Var == null) {
                jr5Var = new dn9(this);
                this.a = jr5Var;
            }
            parcel.writeStrongBinder(jr5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
