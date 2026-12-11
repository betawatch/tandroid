// default package

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fee extends th0 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ byte[] r;
    public final /* synthetic */ String s;
    public final Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fee(mfd mfdVar, byte[] bArr, String str) {
        super(g0a.a, mfdVar);
        this.r = bArr;
        this.s = str;
        this.t = new smf(this);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, uh0
    public final /* bridge */ /* synthetic */ void a(wl9 wl9Var) {
        switch (this.q) {
            case 0:
                a(wl9Var);
                break;
            default:
                a(wl9Var);
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ wl9 d(Status status) {
        switch (this.q) {
            case 0:
                return new bge(status, -1);
            default:
                return new wkf(status, null);
        }
    }

    @Override // th0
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
                ade adeVar = (ade) ((wxe) h55Var).k();
                twe tweVar = new twe();
                tweVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(adeVar.c);
                int i = rud.a;
                obtain.writeStrongBinder(tweVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    adeVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                dkd dkdVar = (dkd) h55Var;
                smf smfVar = (smf) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = dkdVar.F;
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
                upe upeVar = (upe) dkdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = pud.a;
                if (smfVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(smfVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    upeVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fee(mfd mfdVar, String str, String str2, byte[] bArr) {
        super(l5d.a, mfdVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
