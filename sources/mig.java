// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class mig extends tcg implements IInterface {
    public mig() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(gqh gqhVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // tcg
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw dja.o(parcel);
            case 3:
                throw dja.o(parcel);
            case 4:
                throw dja.o(parcel);
            case 5:
                throw dja.o(parcel);
            case 6:
                throw dja.o(parcel);
            case 7:
                gqh gqhVar = (gqh) jug.a(parcel, gqh.CREATOR);
                jug.b(parcel);
                T(gqhVar);
                break;
            case 8:
                throw dja.o(parcel);
            case 9:
                throw dja.o(parcel);
            case 10:
                throw dja.o(parcel);
            case 11:
                jug.b(parcel);
                U();
                break;
            case 12:
                throw dja.o(parcel);
            case 13:
                throw dja.o(parcel);
            case 14:
                throw dja.o(parcel);
            case 15:
                throw dja.o(parcel);
            case 16:
                throw dja.o(parcel);
            case 17:
                throw dja.o(parcel);
            case 18:
                throw dja.o(parcel);
            case 19:
                throw dja.o(parcel);
            case 20:
                throw dja.o(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw dja.o(parcel);
            case 23:
                throw dja.o(parcel);
            case 26:
                throw dja.o(parcel);
            case 27:
                throw dja.o(parcel);
            case 28:
                throw dja.o(parcel);
            case 29:
                throw dja.o(parcel);
            case jq7.S /* 30 */:
                throw dja.o(parcel);
            case 34:
                throw dja.o(parcel);
            case 35:
                throw dja.o(parcel);
            case 36:
                throw dja.o(parcel);
            case 37:
                throw dja.o(parcel);
            case 38:
                throw dja.o(parcel);
            case 39:
                throw dja.o(parcel);
            case 40:
                throw dja.o(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
