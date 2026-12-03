// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class dye extends lad implements IInterface {
    public final int b;

    public dye(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        u2f.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            a37.c(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // lad
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            yv7 yv7Var = new yv7(T());
            parcel2.writeNoException();
            vrd.b(parcel2, yv7Var);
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
        if (obj instanceof dye) {
            try {
                dye dyeVar = (dye) obj;
                if (dyeVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) yv7.U(new yv7(dyeVar.T())));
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
