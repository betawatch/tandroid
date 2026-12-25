// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class bef extends oqd implements IInterface {
    public final int b;

    public bef(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        rjf.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            rs7.h(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // oqd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            m68 m68Var = new m68(T());
            parcel2.writeNoException();
            u7e.b(parcel2, m68Var);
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
        if (obj instanceof bef) {
            try {
                bef befVar = (bef) obj;
                if (befVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) m68.U(new m68(befVar.T())));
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
