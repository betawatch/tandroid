// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
            c37.c(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // lad
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            zv7 zv7Var = new zv7(T());
            parcel2.writeNoException();
            vrd.b(parcel2, zv7Var);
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
                    return Arrays.equals(T(), (byte[]) zv7.U(new zv7(dyeVar.T())));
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
