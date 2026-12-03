// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
