// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class q2f extends xed implements IInterface {
    public final int b;

    public q2f(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        n7f.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            l57.a(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // xed
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            kz7 kz7Var = new kz7(T());
            parcel2.writeNoException();
            hwd.b(parcel2, kz7Var);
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
        if (obj instanceof q2f) {
            try {
                q2f q2fVar = (q2f) obj;
                if (q2fVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) kz7.U(new kz7(q2fVar.T())));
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
