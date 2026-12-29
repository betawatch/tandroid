// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class i2i implements pj9 {
    public Object a;
    public Object b;

    public /* synthetic */ i2i(String str, List list) {
        this.a = str;
        this.b = list;
    }

    public static String a(i2i i2iVar) {
        List<String> list = (List) i2iVar.b;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) i2iVar.a;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (!upperCase.matches("[A-F0-9]+")) {
                ej6.j("Invalid application ID: ".concat(str));
                return null;
            }
            sb.append("/");
            sb.append(upperCase);
        }
        if (list != null) {
            if (list.isEmpty()) {
                ej6.j("Must specify at least one namespace");
                return null;
            }
            if (str == null) {
                sb.append("/");
            }
            sb.append("/");
            boolean z = true;
            for (String str2 : list) {
                hf1.b(str2);
                if (!z) {
                    sb.append(",");
                }
                if (!hf1.a.matcher(str2).matches()) {
                    StringBuilder sb2 = new StringBuilder(str2.length());
                    for (int i = 0; i < str2.length(); i++) {
                        char charAt = str2.charAt(i);
                        if ((charAt < 'A' || charAt > 'Z') && ((charAt < 'a' || charAt > 'z') && !((charAt >= '0' && charAt <= '9') || charAt == '_' || charAt == '-' || charAt == '.' || charAt == ':'))) {
                            sb2.append(String.format("%%%04x", Integer.valueOf(charAt)));
                        } else {
                            sb2.append(charAt);
                        }
                    }
                    str2 = sb2.toString();
                }
                sb.append(str2);
                z = false;
            }
        }
        if (str == null && list == null) {
            sb.append("/");
        }
        if (list == null) {
            sb.append("/");
        }
        sb.append("//ALLOW_IPV6");
        return sb.toString();
    }

    @Override // pj9
    public final void accept(Object obj, Object obj2) {
        int i;
        if4 if4Var = (if4) this.a;
        zsg zsgVar = (zsg) obj;
        t4h t4hVar = new t4h(if4Var, (TaskCompletionSource) obj2);
        Context context = if4Var.a;
        try {
            i = v4g.a(context).a(0, context.getPackageName()).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            i = 0;
        }
        ui9 ui9Var = (ui9) this.b;
        ui9Var.f = i;
        bzg bzgVar = (bzg) zsgVar.k();
        up upVar = new up(new zr2(-1, -1, 0, true), true);
        upVar.c = false;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        int i2 = lmg.a;
        obtain.writeStrongBinder(t4hVar);
        obtain.writeInt(1);
        ui9Var.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        upVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            bzgVar.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
