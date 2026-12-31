// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class l41 extends Binder {
    public final vr5 a;

    public l41(List list) {
        this.a = vr5.q(list);
    }

    public static vr5 a(IBinder iBinder) {
        int readInt;
        if (iBinder instanceof l41) {
            return ((l41) iBinder).a;
        }
        tr5 p = vr5.p();
        int i = 0;
        int i2 = 1;
        while (i2 != 0) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInt(i);
                try {
                    iBinder.transact(1, obtain, obtain2, 0);
                    while (true) {
                        readInt = obtain2.readInt();
                        if (readInt == 1) {
                            Bundle readBundle = obtain2.readBundle();
                            readBundle.getClass();
                            p.c(readBundle);
                            i++;
                        }
                    }
                    obtain2.recycle();
                    obtain.recycle();
                    i2 = readInt;
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                obtain2.recycle();
                obtain.recycle();
                throw th;
            }
        }
        return p.g();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int i3 = 0;
        if (parcel2 == null) {
            return false;
        }
        vr5 vr5Var = this.a;
        int size = vr5Var.size();
        int readInt = parcel.readInt();
        while (true) {
            if (readInt < size) {
                if (parcel2.dataSize() >= w61.a) {
                    i3 = 2;
                    break;
                }
                parcel2.writeInt(1);
                parcel2.writeBundle((Bundle) vr5Var.get(readInt));
                readInt++;
            } else {
                break;
            }
        }
        parcel2.writeInt(i3);
        return true;
    }
}
