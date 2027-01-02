// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class d9i {
    public static gs9 a(byte[] bArr, Parcelable.Creator creator) {
        c7i.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        gs9 gs9Var = (gs9) creator.createFromParcel(obtain);
        obtain.recycle();
        return gs9Var;
    }
}
