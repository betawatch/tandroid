// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class sig extends xcg implements IInterface {
    public sig() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(nqh nqhVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // xcg
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw loa.p(parcel);
            case 3:
                throw loa.p(parcel);
            case 4:
                throw loa.p(parcel);
            case 5:
                throw loa.p(parcel);
            case 6:
                throw loa.p(parcel);
            case 7:
                nqh nqhVar = (nqh) qug.a(parcel, nqh.CREATOR);
                qug.b(parcel);
                T(nqhVar);
                break;
            case 8:
                throw loa.p(parcel);
            case 9:
                throw loa.p(parcel);
            case 10:
                throw loa.p(parcel);
            case 11:
                qug.b(parcel);
                U();
                break;
            case 12:
                throw loa.p(parcel);
            case 13:
                throw loa.p(parcel);
            case 14:
                throw loa.p(parcel);
            case 15:
                throw loa.p(parcel);
            case 16:
                throw loa.p(parcel);
            case 17:
                throw loa.p(parcel);
            case 18:
                throw loa.p(parcel);
            case 19:
                throw loa.p(parcel);
            case 20:
                throw loa.p(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw loa.p(parcel);
            case 23:
                throw loa.p(parcel);
            case 26:
                throw loa.p(parcel);
            case 27:
                throw loa.p(parcel);
            case 28:
                throw loa.p(parcel);
            case 29:
                throw loa.p(parcel);
            case ws7.S /* 30 */:
                throw loa.p(parcel);
            case 34:
                throw loa.p(parcel);
            case 35:
                throw loa.p(parcel);
            case 36:
                throw loa.p(parcel);
            case 37:
                throw loa.p(parcel);
            case 38:
                throw loa.p(parcel);
            case 39:
                throw loa.p(parcel);
            case 40:
                throw loa.p(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
