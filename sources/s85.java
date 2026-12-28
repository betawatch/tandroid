// default package

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s85 {
    public static s85 b;
    public final Context a;

    public s85(Context context) {
        this.a = context.getApplicationContext();
    }

    public static s85 a(Context context) {
        s85 s85Var;
        dvh.h(context);
        synchronized (s85.class) {
            s85Var = b;
            if (s85Var == null) {
                i7i.a(context);
                s85Var = new s85(context);
                b = s85Var;
            }
        }
        return s85Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f0, code lost:
    
        r5 = r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean b(PackageInfo packageInfo, boolean z) {
        z9g z9gVar;
        z9g z9gVar2;
        int i;
        if (packageInfo != null) {
            if (z && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & yv7.M1) == 0) ? false : true;
            }
            try {
                z9gVar = z ? y4i.c : y4i.b;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 28) {
                    Signature[] signatureArr = packageInfo.signatures;
                    byte[] bArr = null;
                    if (signatureArr != null && signatureArr.length == 1) {
                        bArr = signatureArr[0].toByteArray();
                    }
                    if (bArr != null) {
                        q8g q8gVar = j9g.n;
                        Object[] objArr = {bArr};
                        k3i.a(1, objArr);
                        z9gVar2 = new z9g(1, objArr);
                    } else {
                        q8g q8gVar2 = j9g.n;
                        z9gVar2 = z9g.w;
                    }
                } else {
                    if (i2 < 28) {
                        throw new IllegalStateException();
                    }
                    SigningInfo signingInfo = packageInfo.signingInfo;
                    if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                        q8g q8gVar3 = j9g.n;
                        z9gVar2 = z9g.w;
                    } else {
                        q8g q8gVar4 = j9g.n;
                        Object[] objArr2 = new Object[4];
                        Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                        int length = signingCertificateHistory.length;
                        int i3 = 0;
                        int i4 = 0;
                        while (i3 < length) {
                            byte[] byteArray = signingCertificateHistory[i3].toByteArray();
                            byteArray.getClass();
                            int length2 = objArr2.length;
                            int i5 = i4 + 1;
                            if (i5 < 0) {
                                throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
                            }
                            if (i5 <= length2) {
                                i = length2;
                            } else {
                                i = (length2 >> 1) + length2 + 1;
                                if (i < i5) {
                                    i = Integer.highestOneBit(i4) << 1;
                                }
                                if (i < 0) {
                                    i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                }
                            }
                            if (i > length2) {
                                objArr2 = Arrays.copyOf(objArr2, i);
                            }
                            objArr2[i4] = byteArray;
                            i3++;
                            i4 = i5;
                        }
                        z9gVar2 = i4 == 0 ? z9g.w : new z9g(i4, objArr2);
                    }
                }
            } catch (IllegalArgumentException unused) {
                Log.i("GoogleSignatureVerifier", "package info is not set correctly");
                if ((z ? c(packageInfo, y4i.a) : c(packageInfo, y4i.a[0])) != null) {
                }
            }
            if (z9gVar2.isEmpty()) {
                throw new IllegalArgumentException("Unable to obtain package certificate history.");
            }
            j9g y = z9gVar2.y();
            int size = y.size();
            int i6 = 0;
            while (i6 < size) {
                byte[] bArr2 = (byte[]) y.get(i6);
                q8g listIterator = z9gVar.listIterator(0);
                do {
                    int i7 = i6 + 1;
                    if (listIterator.hasNext()) {
                    }
                } while (!Arrays.equals(bArr2, (byte[]) listIterator.next()));
                return true;
            }
        }
        return false;
    }

    public static xoh c(PackageInfo packageInfo, xoh... xohVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            euh euhVar = new euh(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < xohVarArr.length; i++) {
                if (xohVarArr[i].equals(euhVar)) {
                    return xohVarArr[i];
                }
            }
        }
        return null;
    }
}
