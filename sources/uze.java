// default package

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class uze extends acd implements IInterface {
    public final int b;

    public uze(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        n4f.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] U(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            m37.b(e);
            return null;
        }
    }

    public abstract byte[] T();

    @Override // acd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            ix7 ix7Var = new ix7(T());
            parcel2.writeNoException();
            ltd.b(parcel2, ix7Var);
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
        if (obj instanceof uze) {
            try {
                uze uzeVar = (uze) obj;
                if (uzeVar.b == this.b) {
                    return Arrays.equals(T(), (byte[]) ix7.U(new ix7(uzeVar.T())));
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
