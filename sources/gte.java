// default package

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gte extends fj0 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ byte[] r;
    public final /* synthetic */ String s;
    public final Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gte(rud rudVar, byte[] bArr, String str) {
        super(saa.a, rudVar);
        this.r = bArr;
        this.s = str;
        this.t = new r1g(this);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, gj0
    public final /* bridge */ /* synthetic */ void a(vv9 vv9Var) {
        switch (this.q) {
            case 0:
                a(vv9Var);
                break;
            default:
                a(vv9Var);
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ vv9 d(Status status) {
        switch (this.q) {
            case 0:
                return new cve(status, -1);
            default:
                return new vzf(status, null);
        }
    }

    @Override // fj0
    public final void n(yb5 yb5Var) {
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
                bse bseVar = (bse) ((xcf) yb5Var).k();
                ubf ubfVar = new ubf();
                ubfVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(bseVar.c);
                int i = s9e.a;
                obtain.writeStrongBinder(ubfVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    bseVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                izd izdVar = (izd) yb5Var;
                r1g r1gVar = (r1g) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = izdVar.F;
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
                v4f v4fVar = (v4f) izdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = q9e.a;
                if (r1gVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(r1gVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    v4fVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gte(rud rudVar, String str, String str2, byte[] bArr) {
        super(okd.a, rudVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
