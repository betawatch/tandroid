// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class uid extends zcd implements IInterface {
    public uid() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(zqe zqeVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // zcd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw kwb.m(parcel);
            case 3:
                throw kwb.m(parcel);
            case 4:
                throw kwb.m(parcel);
            case 5:
                throw kwb.m(parcel);
            case 6:
                throw kwb.m(parcel);
            case 7:
                zqe zqeVar = (zqe) xud.a(parcel, zqe.CREATOR);
                xud.b(parcel);
                T(zqeVar);
                break;
            case 8:
                throw kwb.m(parcel);
            case 9:
                throw kwb.m(parcel);
            case 10:
                throw kwb.m(parcel);
            case 11:
                xud.b(parcel);
                U();
                break;
            case 12:
                throw kwb.m(parcel);
            case 13:
                throw kwb.m(parcel);
            case 14:
                throw kwb.m(parcel);
            case 15:
                throw kwb.m(parcel);
            case 16:
                throw kwb.m(parcel);
            case 17:
                throw kwb.m(parcel);
            case 18:
                throw kwb.m(parcel);
            case 19:
                throw kwb.m(parcel);
            case 20:
                throw kwb.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw kwb.m(parcel);
            case 23:
                throw kwb.m(parcel);
            case 26:
                throw kwb.m(parcel);
            case 27:
                throw kwb.m(parcel);
            case 28:
                throw kwb.m(parcel);
            case 29:
                throw kwb.m(parcel);
            case dv7.S /* 30 */:
                throw kwb.m(parcel);
            case 34:
                throw kwb.m(parcel);
            case 35:
                throw kwb.m(parcel);
            case 36:
                throw kwb.m(parcel);
            case 37:
                throw kwb.m(parcel);
            case 38:
                throw kwb.m(parcel);
            case 39:
                throw kwb.m(parcel);
            case 40:
                throw kwb.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
