// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class am9 implements Parcelable {
    public static final Parcelable.Creator<am9> CREATOR = new s27(18);
    public oq5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            oq5 oq5Var = this.a;
            if (oq5Var == null) {
                oq5Var = new zl9(this);
                this.a = oq5Var;
            }
            parcel.writeStrongBinder(oq5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
