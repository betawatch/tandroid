// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class di9 implements Parcelable {
    public static final Parcelable.Creator<di9> CREATOR = new rz6(18);
    public fn5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            fn5 fn5Var = this.a;
            if (fn5Var == null) {
                fn5Var = new ci9(this);
                this.a = fn5Var;
            }
            parcel.writeStrongBinder(fn5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
