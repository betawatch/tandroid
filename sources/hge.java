// default package

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hge extends th0 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ byte[] r;
    public final /* synthetic */ String s;
    public final Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hge(nhd nhdVar, byte[] bArr, String str) {
        super(p1a.a, nhdVar);
        this.r = bArr;
        this.s = str;
        this.t = new uof(this);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, uh0
    public final /* bridge */ /* synthetic */ void a(dn9 dn9Var) {
        switch (this.q) {
            case 0:
                a(dn9Var);
                break;
            default:
                a(dn9Var);
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ dn9 d(Status status) {
        switch (this.q) {
            case 0:
                return new die(status, -1);
            default:
                return new ymf(status, null);
        }
    }

    @Override // th0
    public final void n(y55 y55Var) {
        Parcel obtain;
        Parcel obtain2;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        byte b = this.q;
        String str = this.s;
        byte[] bArr = this.r;
        Object obj = this.t;
        switch (b) {
            case 0:
                cfe cfeVar = (cfe) ((zze) y55Var).k();
                wye wyeVar = new wye();
                wyeVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(cfeVar.c);
                int i = swd.a;
                obtain.writeStrongBinder(wyeVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    cfeVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                gmd gmdVar = (gmd) y55Var;
                uof uofVar = (uof) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = gmdVar.F;
                    str = "";
                    try {
                        PackageManager packageManager = context.getPackageManager();
                        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null) {
                            String str2 = (String) bundle.get("com.google.android.safetynet.ATTEST_API_KEY");
                            if (str2 != null) {
                                str = str2;
                            }
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                xre xreVar = (xre) gmdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = qwd.a;
                if (uofVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(uofVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    xreVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hge(nhd nhdVar, String str, String str2, byte[] bArr) {
        super(p7d.a, nhdVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
