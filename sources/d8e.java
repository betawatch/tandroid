// default package

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class d8e extends jg0 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ byte[] r;
    public final /* synthetic */ String s;
    public final Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8e(l9d l9dVar, byte[] bArr, String str) {
        super(bv9.a, l9dVar);
        this.r = bArr;
        this.s = str;
        this.t = new sgf(this);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, kg0
    public final /* bridge */ /* synthetic */ void a(sg9 sg9Var) {
        switch (this.q) {
            case 0:
                a(sg9Var);
                break;
            default:
                a(sg9Var);
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ sg9 d(Status status) {
        switch (this.q) {
            case 0:
                return new z9e(status, -1);
            default:
                return new wef(status, null);
        }
    }

    @Override // jg0
    public final void n(a15 a15Var) {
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
                y6e y6eVar = (y6e) ((xre) a15Var).k();
                uqe uqeVar = new uqe();
                uqeVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(y6eVar.c);
                int i = pod.a;
                obtain.writeStrongBinder(uqeVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    y6eVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                ded dedVar = (ded) a15Var;
                sgf sgfVar = (sgf) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = dedVar.F;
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
                uje ujeVar = (uje) dedVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = nod.a;
                if (sgfVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(sgfVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    ujeVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8e(l9d l9dVar, String str, String str2, byte[] bArr) {
        super(lzc.a, l9dVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
