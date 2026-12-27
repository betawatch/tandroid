// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class uv9 implements Parcelable {
    public static final Parcelable.Creator<uv9> CREATOR = new oa7(18);
    public ex5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            ex5 ex5Var = this.a;
            if (ex5Var == null) {
                ex5Var = new tv9(this);
                this.a = ex5Var;
            }
            parcel.writeStrongBinder(ex5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
