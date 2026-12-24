// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class gp9 implements Parcelable {
    public static final Parcelable.Creator<gp9> CREATOR = new w47(18);
    public zr5 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            zr5 zr5Var = this.a;
            if (zr5Var == null) {
                zr5Var = new fp9(this);
                this.a = zr5Var;
            }
            parcel.writeStrongBinder(zr5Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
