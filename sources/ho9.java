// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class ho9 implements Parcelable {
    public static final Parcelable.Creator<ho9> CREATOR = new y47(18);
    public rr5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            rr5 rr5Var = this.a;
            if (rr5Var == null) {
                rr5Var = new go9(this);
                this.a = rr5Var;
            }
            parcel.writeStrongBinder(rr5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
