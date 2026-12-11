// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class j0f extends scd implements IInterface {
    public final int b;

    public j0f(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        f5f.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            k47.b(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // scd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            hy7 hy7Var = new hy7(T());
            parcel2.writeNoException();
            cud.b(parcel2, hy7Var);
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
        if (obj instanceof j0f) {
            try {
                j0f j0fVar = (j0f) obj;
                if (j0fVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) hy7.U(new hy7(j0fVar.T())));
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
