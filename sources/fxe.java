// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class fxe extends m9d implements IInterface {
    public final int b;

    public fxe(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        w1f.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            i27.c(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // m9d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            iv7 iv7Var = new iv7(T());
            parcel2.writeNoException();
            vqd.b(parcel2, iv7Var);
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
        if (obj instanceof fxe) {
            try {
                fxe fxeVar = (fxe) obj;
                if (fxeVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) iv7.U(new iv7(fxeVar.T())));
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
