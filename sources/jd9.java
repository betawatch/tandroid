// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class jd9 extends x1 {
    public static final Parcelable.Creator<jd9> CREATOR = new w1((byte) 1);
    public Parcelable c;

    public jd9(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.c = parcel.readParcelable(classLoader == null ? ad9.class.getClassLoader() : classLoader);
    }

    @Override // x1, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.c, 0);
    }
}
