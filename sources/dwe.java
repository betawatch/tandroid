// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class dwe extends j8d implements IInterface {
    public final int b;

    public dwe(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        r0f.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            j17.c(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // j8d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            eu7 eu7Var = new eu7(T());
            parcel2.writeNoException();
            spd.b(parcel2, eu7Var);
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
        if (obj instanceof dwe) {
            try {
                dwe dweVar = (dwe) obj;
                if (dweVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) eu7.U(new eu7(dweVar.T())));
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
