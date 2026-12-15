// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class hn9 implements Parcelable {
    public static final Parcelable.Creator<hn9> CREATOR = new q37(18);
    public lr5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            lr5 lr5Var = this.a;
            if (lr5Var == null) {
                lr5Var = new gn9(this);
                this.a = lr5Var;
            }
            parcel.writeStrongBinder(lr5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
