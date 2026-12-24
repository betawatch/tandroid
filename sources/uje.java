// default package

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class uje extends th0 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ byte[] r;
    public final /* synthetic */ String s;
    public final Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uje(bld bldVar, byte[] bArr, String str) {
        super(l3a.a, bldVar);
        this.r = bArr;
        this.s = str;
        this.t = new hsf(this);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, uh0
    public final /* bridge */ /* synthetic */ void a(cp9 cp9Var) {
        switch (this.q) {
            case 0:
                a(cp9Var);
                break;
            default:
                a(cp9Var);
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ cp9 d(Status status) {
        switch (this.q) {
            case 0:
                return new qle(status, -1);
            default:
                return new lqf(status, null);
        }
    }

    @Override // th0
    public final void n(k65 k65Var) {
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
                pie pieVar = (pie) ((l3f) k65Var).k();
                i2f i2fVar = new i2f();
                i2fVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(pieVar.c);
                int i = h0e.a;
                obtain.writeStrongBinder(i2fVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    pieVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                spd spdVar = (spd) k65Var;
                hsf hsfVar = (hsf) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = spdVar.F;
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
                jve jveVar = (jve) spdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = f0e.a;
                if (hsfVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(hsfVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    jveVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uje(bld bldVar, String str, String str2, byte[] bArr) {
        super(abd.a, bldVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
