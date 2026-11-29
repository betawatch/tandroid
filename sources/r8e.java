// default package

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class r8e extends kh0 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ byte[] r;
    public final /* synthetic */ String s;
    public final Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8e(x9d x9dVar, byte[] bArr, String str) {
        super(lv9.a, x9dVar);
        this.r = bArr;
        this.s = str;
        this.t = new ehf(this);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, lh0
    public final /* bridge */ /* synthetic */ void a(ch9 ch9Var) {
        switch (this.q) {
            case 0:
                a(ch9Var);
                break;
            default:
                a(ch9Var);
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ ch9 d(Status status) {
        switch (this.q) {
            case 0:
                return new nae(status, -1);
            default:
                return new iff(status, null);
        }
    }

    @Override // kh0
    public final void n(w15 w15Var) {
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
                m7e m7eVar = (m7e) ((jse) w15Var).k();
                gre greVar = new gre();
                greVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(m7eVar.c);
                int i = bpd.a;
                obtain.writeStrongBinder(greVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    m7eVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                ped pedVar = (ped) w15Var;
                ehf ehfVar = (ehf) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = pedVar.F;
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
                hke hkeVar = (hke) pedVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = zod.a;
                if (ehfVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(ehfVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    hkeVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8e(x9d x9dVar, String str, String str2, byte[] bArr) {
        super(vzc.a, x9dVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
