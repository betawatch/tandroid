// default package

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class mq4 {
    public static final km6 a = new km6(2);
    public static final b23 b = new b23((byte) 20);

    public static yq4 a(Context context, List list) {
        yq4 yq4Var;
        d8f.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                if (i >= list.size()) {
                    yq4Var = new yq4(arrayList);
                    break;
                }
                nq4 nq4Var = (nq4) list.get(i);
                ProviderInfo b2 = b(context.getPackageManager(), nq4Var, context.getResources());
                if (b2 == null) {
                    yq4Var = new yq4();
                    break;
                }
                arrayList.add(c(context, nq4Var, b2.authority));
                i++;
            }
            return yq4Var;
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, nq4 nq4Var, Resources resources) {
        b23 b23Var = b;
        km6 km6Var = a;
        d8f.a("FontProvider.getProvider");
        try {
            List list = nq4Var.d;
            String str = nq4Var.a;
            String str2 = nq4Var.b;
            if (list == null) {
                list = wte.b(resources, 0);
            }
            lq4 lq4Var = new lq4();
            lq4Var.a = str;
            lq4Var.b = str2;
            lq4Var.c = list;
            ProviderInfo providerInfo = (ProviderInfo) km6Var.a(lq4Var);
            if (providerInfo == null) {
                providerInfo = packageManager.resolveContentProvider(str, 0);
                if (providerInfo == null) {
                    throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
                }
                if (!providerInfo.packageName.equals(str2)) {
                    throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
                }
                Signature[] signatureArr = packageManager.getPackageInfo(providerInfo.packageName, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                Collections.sort(arrayList, b23Var);
                for (int i = 0; i < list.size(); i++) {
                    ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
                    Collections.sort(arrayList2, b23Var);
                    if (arrayList.size() == arrayList2.size()) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                break;
                            }
                        }
                        km6Var.b(lq4Var, providerInfo);
                    }
                }
                Trace.endSection();
                return null;
            }
            return providerInfo;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Finally extract failed */
    public static zq4[] c(Context context, nq4 nq4Var, String str) {
        d8f.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            kq4 nz3Var = Build.VERSION.SDK_INT < 24 ? new nz3(context, build) : new co4(context, build);
            Cursor cursor = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                d8f.a("ContentQueryWrapper.query");
                try {
                    cursor = nz3Var.A(build, strArr, new String[]{nq4Var.c});
                    Trace.endSection();
                    if (cursor != null && cursor.getCount() > 0) {
                        int columnIndex = cursor.getColumnIndex("result_code");
                        ArrayList arrayList2 = new ArrayList();
                        int columnIndex2 = cursor.getColumnIndex("_id");
                        int columnIndex3 = cursor.getColumnIndex("file_id");
                        int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                        int columnIndex5 = cursor.getColumnIndex("font_weight");
                        int columnIndex6 = cursor.getColumnIndex("font_italic");
                        while (cursor.moveToNext()) {
                            int i = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                            arrayList2.add(new zq4(columnIndex3 == -1 ? ContentUris.withAppendedId(build, cursor.getLong(columnIndex2)) : ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3)), columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1, i));
                        }
                        arrayList = arrayList2;
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    nz3Var.close();
                    return (zq4[]) arrayList.toArray(new zq4[0]);
                } finally {
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                nz3Var.close();
                throw th;
            }
        } finally {
        }
    }
}
