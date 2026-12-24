// default package

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.TreeSet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class u77 {
    public final Context a;
    public final String b;

    public u77(Context context) {
        this.b = Build.VERSION.SDK_INT > 28 ? "date_modified" : "datetaken";
        this.a = context;
    }

    public final long[] a(Uri uri, boolean z) {
        Cursor query = this.a.getContentResolver().query(uri, new String[]{"_id"}, "_data IS NOT NULL AND _data != ''", null, null);
        try {
            if (query == null) {
                throw new IllegalStateException("MediaStore returned no cursor for " + uri);
            }
            int count = query.getCount();
            long[] jArr = new long[count];
            int i = 0;
            while (query.moveToNext() && i < count) {
                int i2 = i + 1;
                jArr[i] = (z ? 4294967296L : 0L) | (query.getInt(0) & 4294967295L);
                i = i2;
            }
            if (i != count) {
                jArr = Arrays.copyOf(jArr, i);
            }
            query.close();
            return jArr;
        } catch (Throwable th) {
            if (query == null) {
                throw th;
            }
            try {
                query.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public final ue3 b(String str, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, str, strArr, arrayList, hashMap);
        c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str, strArr, arrayList2, hashMap);
        return new ue3(arrayList.toArray(new sx4[0]), arrayList2.toArray(new sx4[0]), (Object) hashMap, false, (byte) 6);
    }

    public final void c(Uri uri, boolean z, String str, String[] strArr, ArrayList arrayList, HashMap hashMap) {
        int i;
        int i2;
        int i3;
        String str2 = this.b;
        int i4 = 8;
        int i5 = 7;
        int i6 = 6;
        int i7 = 4;
        int i8 = 2;
        int i9 = 5;
        Cursor query = this.a.getContentResolver().query(uri, z ? new String[]{"_id", "bucket_id", "bucket_display_name", "_data", str2, "duration", "width", "height", "_size"} : new String[]{"_id", "bucket_id", "bucket_display_name", "_data", str2, "orientation", "width", "height", "_size"}, str, strArr, str2.concat(" DESC"));
        try {
            if (query == null) {
                throw new IllegalStateException("MediaStore returned no cursor for " + uri);
            }
            arrayList.ensureCapacity(arrayList.size() + query.getCount());
            while (query.moveToNext()) {
                String string = query.getString(3);
                if (!TextUtils.isEmpty(string)) {
                    int i10 = query.getInt(1);
                    if (hashMap.containsKey(Integer.valueOf(i10))) {
                        i = i8;
                    } else {
                        i = i8;
                        hashMap.put(Integer.valueOf(i10), query.getString(i));
                    }
                    int i11 = query.getInt(0);
                    int i12 = i7;
                    long j = query.getLong(i12);
                    if (z) {
                        i3 = 0;
                        i2 = i9;
                    } else {
                        i2 = i9;
                        i3 = query.getInt(i2);
                    }
                    int i13 = i6;
                    int i14 = i5;
                    int i15 = i4;
                    arrayList.add(new sx4(i11, i10, i3, z ? (int) (query.getLong(i2) / 1000) : 0, query.getInt(i13), query.getInt(i14), j, query.getLong(i15), string, z));
                    i7 = i12;
                    i8 = i;
                    i9 = i2;
                    i6 = i13;
                    i5 = i14;
                    i4 = i15;
                }
            }
            query.close();
        } finally {
        }
    }

    public final je4 d() {
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        Context context = this.a;
        TreeSet treeSet = new TreeSet(MediaStore.getExternalVolumeNames(context));
        if (treeSet.size() != 1) {
            return null;
        }
        String str = (String) treeSet.iterator().next();
        String str2 = str + ":" + MediaStore.getVersion(context, str);
        long generation = MediaStore.getGeneration(context, str);
        je4 je4Var = new je4();
        je4Var.a = str2;
        je4Var.b = generation;
        return je4Var;
    }
}
