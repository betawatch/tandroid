// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class kff extends xrd implements IInterface {
    public final int b;

    public kff(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        zkf.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            ft7.h(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // xrd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            a78 a78Var = new a78(T());
            parcel2.writeNoException();
            d9e.b(parcel2, a78Var);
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
        if (obj instanceof kff) {
            try {
                kff kffVar = (kff) obj;
                if (kffVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) a78.U(new a78(kffVar.T())));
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
