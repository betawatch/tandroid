// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class eye extends mad implements IInterface {
    public final int b;

    public eye(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        v2f.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            b37.c(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // mad
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            zv7 zv7Var = new zv7(T());
            parcel2.writeNoException();
            wrd.b(parcel2, zv7Var);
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
        if (obj instanceof eye) {
            try {
                eye eyeVar = (eye) obj;
                if (eyeVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) zv7.U(new zv7(eyeVar.T())));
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
