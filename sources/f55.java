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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class f55 {
    public static f55 b;
    public final Context a;

    public f55(Context context) {
        this.a = context.getApplicationContext();
    }

    public static f55 a(Context context) {
        f55 f55Var;
        r4f.h(context);
        synchronized (f55.class) {
            f55Var = b;
            if (f55Var == null) {
                jif.a(context);
                f55Var = new f55(context);
                b = f55Var;
            }
        }
        return f55Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f0, code lost:
    
        r5 = r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean b(PackageInfo packageInfo, boolean z) {
        vkd vkdVar;
        vkd vkdVar2;
        int i;
        if (packageInfo != null) {
            if (z && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & yt7.M1) == 0) ? false : true;
            }
            try {
                vkdVar = z ? zff.c : zff.b;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 28) {
                    Signature[] signatureArr = packageInfo.signatures;
                    byte[] bArr = null;
                    if (signatureArr != null && signatureArr.length == 1) {
                        bArr = signatureArr[0].toByteArray();
                    }
                    if (bArr != null) {
                        mjd mjdVar = fkd.n;
                        Object[] objArr = {bArr};
                        scf.a(1, objArr);
                        vkdVar2 = new vkd(1, objArr);
                    } else {
                        mjd mjdVar2 = fkd.n;
                        vkdVar2 = vkd.w;
                    }
                } else {
                    if (i2 < 28) {
                        throw new IllegalStateException();
                    }
                    SigningInfo signingInfo = packageInfo.signingInfo;
                    if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                        mjd mjdVar3 = fkd.n;
                        vkdVar2 = vkd.w;
                    } else {
                        mjd mjdVar4 = fkd.n;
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
                        vkdVar2 = i4 == 0 ? vkd.w : new vkd(i4, objArr2);
                    }
                }
            } catch (IllegalArgumentException unused) {
                Log.i("GoogleSignatureVerifier", "package info is not set correctly");
                if ((z ? c(packageInfo, zff.a) : c(packageInfo, zff.a[0])) != null) {
                }
            }
            if (vkdVar2.isEmpty()) {
                throw new IllegalArgumentException("Unable to obtain package certificate history.");
            }
            fkd y = vkdVar2.y();
            int size = y.size();
            int i6 = 0;
            while (i6 < size) {
                byte[] bArr2 = (byte[]) y.get(i6);
                mjd listIterator = vkdVar.listIterator(0);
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

    public static yze c(PackageInfo packageInfo, yze... yzeVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            f5f f5fVar = new f5f(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < yzeVarArr.length; i++) {
                if (yzeVarArr[i].equals(f5fVar)) {
                    return yzeVarArr[i];
                }
            }
        }
        return null;
    }
}
