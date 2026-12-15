// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class m2f extends ted implements IInterface {
    public final int b;

    public m2f(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        j7f.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            i57.a(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // ted
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            hz7 hz7Var = new hz7(T());
            parcel2.writeNoException();
            dwd.b(parcel2, hz7Var);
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
        if (obj instanceof m2f) {
            try {
                m2f m2fVar = (m2f) obj;
                if (m2fVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) hz7.U(new hz7(m2fVar.T())));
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
