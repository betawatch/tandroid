// default package

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class abe extends ug0 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ byte[] r;
    public final /* synthetic */ String s;
    public final Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public abe(hcd hcdVar, byte[] bArr, String str) {
        super(mx9.a, hcdVar);
        this.r = bArr;
        this.s = str;
        this.t = new njf(this);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, vg0
    public final /* bridge */ /* synthetic */ void a(dj9 dj9Var) {
        switch (this.q) {
            case 0:
                a(dj9Var);
                break;
            default:
                a(dj9Var);
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ dj9 d(Status status) {
        switch (this.q) {
            case 0:
                return new wce(status, -1);
            default:
                return new rhf(status, null);
        }
    }

    @Override // ug0
    public final void n(s25 s25Var) {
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
                v9e v9eVar = (v9e) ((tue) s25Var).k();
                pte pteVar = new pte();
                pteVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(v9eVar.c);
                int i = lrd.a;
                obtain.writeStrongBinder(pteVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    v9eVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                zgd zgdVar = (zgd) s25Var;
                njf njfVar = (njf) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = zgdVar.F;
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
                qme qmeVar = (qme) zgdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = jrd.a;
                if (njfVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(njfVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    qmeVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public abe(hcd hcdVar, String str, String str2, byte[] bArr) {
        super(f2d.a, hcdVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
