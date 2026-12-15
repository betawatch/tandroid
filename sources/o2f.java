// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class o2f extends ved implements IInterface {
    public final int b;

    public o2f(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        l7f.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            j57.a(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // ved
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            iz7 iz7Var = new iz7(T());
            parcel2.writeNoException();
            fwd.b(parcel2, iz7Var);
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
        if (obj instanceof o2f) {
            try {
                o2f o2fVar = (o2f) obj;
                if (o2fVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) iz7.U(new iz7(o2fVar.T())));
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
