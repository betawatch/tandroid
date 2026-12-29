// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class rsh extends h5g implements IInterface {
    public final int b;

    public rsh(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        ryh.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            dn7.j(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // h5g
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            u08 u08Var = new u08(T());
            parcel2.writeNoException();
            mmg.b(parcel2, u08Var);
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
        if (obj instanceof rsh) {
            try {
                rsh rshVar = (rsh) obj;
                if (rshVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) u08.U(new u08(rshVar.T())));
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
