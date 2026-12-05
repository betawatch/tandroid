// default package

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ode extends ih0 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ byte[] r;
    public final /* synthetic */ String s;
    public final Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ode(ued uedVar, byte[] bArr, String str) {
        super(jz9.a, uedVar);
        this.r = bArr;
        this.s = str;
        this.t = new bmf(this);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, jh0
    public final /* bridge */ /* synthetic */ void a(zk9 zk9Var) {
        switch (this.q) {
            case 0:
                a(zk9Var);
                break;
            default:
                a(zk9Var);
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ zk9 d(Status status) {
        switch (this.q) {
            case 0:
                return new kfe(status, -1);
            default:
                return new fkf(status, null);
        }
    }

    @Override // ih0
    public final void n(w35 w35Var) {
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
                jce jceVar = (jce) ((hxe) w35Var).k();
                dwe dweVar = new dwe();
                dweVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(jceVar.c);
                int i = aud.a;
                obtain.writeStrongBinder(dweVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    jceVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                mjd mjdVar = (mjd) w35Var;
                bmf bmfVar = (bmf) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = mjdVar.F;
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
                dpe dpeVar = (dpe) mjdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = ytd.a;
                if (bmfVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(bmfVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    dpeVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ode(ued uedVar, String str, String str2, byte[] bArr) {
        super(t4d.a, uedVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
