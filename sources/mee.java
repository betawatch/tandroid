// default package

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mee extends sh0 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ byte[] r;
    public final /* synthetic */ String s;
    public final Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mee(tfd tfdVar, byte[] bArr, String str) {
        super(p0a.a, tfdVar);
        this.r = bArr;
        this.s = str;
        this.t = new anf(this);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, th0
    public final /* bridge */ /* synthetic */ void a(em9 em9Var) {
        switch (this.q) {
            case 0:
                a(em9Var);
                break;
            default:
                a(em9Var);
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ em9 d(Status status) {
        switch (this.q) {
            case 0:
                return new ige(status, -1);
            default:
                return new elf(status, null);
        }
    }

    @Override // sh0
    public final void n(h55 h55Var) {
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
                hde hdeVar = (hde) ((fye) h55Var).k();
                bxe bxeVar = new bxe();
                bxeVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(hdeVar.c);
                int i = xud.a;
                obtain.writeStrongBinder(bxeVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    hdeVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                lkd lkdVar = (lkd) h55Var;
                anf anfVar = (anf) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = lkdVar.F;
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
                cqe cqeVar = (cqe) lkdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = vud.a;
                if (anfVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(anfVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    cqeVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mee(tfd tfdVar, String str, String str2, byte[] bArr) {
        super(v5d.a, tfdVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
