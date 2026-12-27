// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class bxg extends o9f implements IInterface {
    public final int b;

    public bxg(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        t2h.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            ns7.j(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // o9f
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            h68 h68Var = new h68(T());
            parcel2.writeNoException();
            vqf.b(parcel2, h68Var);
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
        if (obj instanceof bxg) {
            try {
                bxg bxgVar = (bxg) obj;
                if (bxgVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) h68.U(new h68(bxgVar.T())));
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
