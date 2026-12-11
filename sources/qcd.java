// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class qcd implements mh9 {
    public final /* synthetic */ Object a;

    public /* synthetic */ qcd(Object obj) {
        this.a = obj;
    }

    @Override // mh9
    public final void accept(Object obj, Object obj2) {
        ded dedVar = (ded) this.a;
        zdd zddVar = (zdd) obj;
        zddVar.getClass();
        med medVar = new med((TaskCompletionSource) obj2);
        ked kedVar = (ked) zddVar.k();
        hp hpVar = new hp(new bs2(-1, -1, 0, true), false);
        hpVar.c = false;
        ged gedVar = (ged) kedVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = hdd.a;
        obtain.writeStrongBinder(medVar);
        obtain.writeInt(1);
        dedVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        hpVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            gedVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
