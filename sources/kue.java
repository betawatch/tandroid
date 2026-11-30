// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class kue extends r6d implements IInterface {
    public final int b;

    public kue(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        vye.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            l07.e(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // r6d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            ws7 ws7Var = new ws7(T());
            parcel2.writeNoException();
            aod.b(parcel2, ws7Var);
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.b);
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kue) {
            try {
                kue kueVar = (kue) obj;
                if (kueVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) ws7.U(new ws7(kueVar.T())));
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b;
    }
}
