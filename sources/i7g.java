// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class i7g extends n1g implements IInterface {
    public i7g() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(ffh ffhVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // n1g
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw emb.o(parcel);
            case 3:
                throw emb.o(parcel);
            case 4:
                throw emb.o(parcel);
            case 5:
                throw emb.o(parcel);
            case 6:
                throw emb.o(parcel);
            case 7:
                ffh ffhVar = (ffh) hjg.a(parcel, ffh.CREATOR);
                hjg.b(parcel);
                T(ffhVar);
                break;
            case 8:
                throw emb.o(parcel);
            case 9:
                throw emb.o(parcel);
            case 10:
                throw emb.o(parcel);
            case 11:
                hjg.b(parcel);
                U();
                break;
            case 12:
                throw emb.o(parcel);
            case 13:
                throw emb.o(parcel);
            case 14:
                throw emb.o(parcel);
            case 15:
                throw emb.o(parcel);
            case 16:
                throw emb.o(parcel);
            case 17:
                throw emb.o(parcel);
            case 18:
                throw emb.o(parcel);
            case 19:
                throw emb.o(parcel);
            case 20:
                throw emb.o(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw emb.o(parcel);
            case 23:
                throw emb.o(parcel);
            case 26:
                throw emb.o(parcel);
            case 27:
                throw emb.o(parcel);
            case 28:
                throw emb.o(parcel);
            case 29:
                throw emb.o(parcel);
            case yv7.S /* 30 */:
                throw emb.o(parcel);
            case 34:
                throw emb.o(parcel);
            case 35:
                throw emb.o(parcel);
            case 36:
                throw emb.o(parcel);
            case 37:
                throw emb.o(parcel);
            case 38:
                throw emb.o(parcel);
            case 39:
                throw emb.o(parcel);
            case 40:
                throw emb.o(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
