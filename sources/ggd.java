// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class ggd extends lad implements IInterface {
    public ggd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(loe loeVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // lad
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw zzb.m(parcel);
            case 3:
                throw zzb.m(parcel);
            case 4:
                throw zzb.m(parcel);
            case 5:
                throw zzb.m(parcel);
            case 6:
                throw zzb.m(parcel);
            case 7:
                loe loeVar = (loe) ksd.a(parcel, loe.CREATOR);
                ksd.b(parcel);
                T(loeVar);
                break;
            case 8:
                throw zzb.m(parcel);
            case 9:
                throw zzb.m(parcel);
            case 10:
                throw zzb.m(parcel);
            case 11:
                ksd.b(parcel);
                U();
                break;
            case 12:
                throw zzb.m(parcel);
            case 13:
                throw zzb.m(parcel);
            case 14:
                throw zzb.m(parcel);
            case 15:
                throw zzb.m(parcel);
            case 16:
                throw zzb.m(parcel);
            case 17:
                throw zzb.m(parcel);
            case 18:
                throw zzb.m(parcel);
            case 19:
                throw zzb.m(parcel);
            case 20:
                throw zzb.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw zzb.m(parcel);
            case 23:
                throw zzb.m(parcel);
            case 26:
                throw zzb.m(parcel);
            case 27:
                throw zzb.m(parcel);
            case 28:
                throw zzb.m(parcel);
            case 29:
                throw zzb.m(parcel);
            case es7.S /* 30 */:
                throw zzb.m(parcel);
            case 34:
                throw zzb.m(parcel);
            case 35:
                throw zzb.m(parcel);
            case 36:
                throw zzb.m(parcel);
            case 37:
                throw zzb.m(parcel);
            case 38:
                throw zzb.m(parcel);
            case 39:
                throw zzb.m(parcel);
            case 40:
                throw zzb.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
