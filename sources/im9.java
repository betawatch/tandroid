// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class im9 implements Parcelable {
    public static final Parcelable.Creator<im9> CREATOR = new e37(18);
    public pq5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            pq5 pq5Var = this.a;
            if (pq5Var == null) {
                pq5Var = new hm9(this);
                this.a = pq5Var;
            }
            parcel.writeStrongBinder(pq5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
