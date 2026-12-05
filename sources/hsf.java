// default package

import android.os.Parcel;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hsf extends bcd {
    public final psf Z(ix7 ix7Var, bsf bsfVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = vtd.a;
        obtain.writeStrongBinder(ix7Var);
        obtain.writeInt(1);
        bsfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        psf createFromParcel = T.readInt() == 0 ? null : psf.CREATOR.createFromParcel(T);
        T.recycle();
        return createFromParcel;
    }
}
