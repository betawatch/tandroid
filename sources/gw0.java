// default package

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.SparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.NotificationRepeat;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ gw0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:212:0x0497, code lost:
    
        if (r0.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x0174, code lost:
    
        if (r0.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x073e, code lost:
    
        if (r7 == null) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x074b, code lost:
    
        if (r1 == r8) goto L541;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x074d, code lost:
    
        r0 = org.telegram.messenger.MediaController.Z1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x074f, code lost:
    
        if (r0 == null) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:444:0x0751, code lost:
    
        gl.r(r0);
        org.telegram.messenger.MediaController.Z1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:445:0x0758, code lost:
    
        org.telegram.messenger.MediaController.R(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x075d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0608 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0616 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0487 A[Catch: all -> 0x060f, TryCatch #31 {all -> 0x060f, blocks: (B:76:0x0478, B:78:0x0480, B:109:0x049c, B:112:0x04b4, B:207:0x0487, B:209:0x048d, B:211:0x0493), top: B:75:0x0478 }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x01b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x046c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0164 A[Catch: all -> 0x042f, TryCatch #8 {all -> 0x042f, blocks: (B:65:0x015d, B:214:0x0196, B:217:0x01a7, B:389:0x0164, B:391:0x016a, B:393:0x0170), top: B:63:0x015b }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015d A[Catch: all -> 0x042f, TRY_ENTER, TryCatch #8 {all -> 0x042f, blocks: (B:65:0x015d, B:214:0x0196, B:217:0x01a7, B:389:0x0164, B:391:0x016a, B:393:0x0170), top: B:63:0x015b }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0425 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0480 A[Catch: all -> 0x060f, TryCatch #31 {all -> 0x060f, blocks: (B:76:0x0478, B:78:0x0480, B:109:0x049c, B:112:0x04b4, B:207:0x0487, B:209:0x048d, B:211:0x0493), top: B:75:0x0478 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x062a A[LOOP:1: B:84:0x0624->B:86:0x062a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0645 A[LOOP:2: B:89:0x063f->B:91:0x0645, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0658 A[LOOP:3: B:94:0x0652->B:96:0x0658, LOOP_END] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Cursor cursor;
        int i;
        int i2;
        SparseArray sparseArray;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        ArrayList arrayList;
        SparseArray sparseArray2;
        String str9;
        ArrayList arrayList2;
        boolean z;
        hp6 hp6Var;
        hp6 hp6Var2;
        Integer num;
        Cursor cursor2;
        hp6 hp6Var3;
        hp6 hp6Var4;
        hp6 hp6Var5;
        boolean z2;
        int i3;
        int i4;
        int i5;
        rt rtVar;
        int i6;
        Cursor query;
        Cursor cursor3;
        int i7;
        int i8;
        int i9;
        int i10;
        hp6 hp6Var6;
        Context context;
        int i11;
        ArrayList arrayList3;
        Cursor query2;
        int columnIndex;
        int columnIndex2;
        int columnIndex3;
        int columnIndex4;
        int columnIndex5;
        int columnIndex6;
        int columnIndex7;
        int columnIndex8;
        int i12;
        int i13;
        int i14;
        hp6 hp6Var7;
        hp6 hp6Var8;
        int i15;
        int i16;
        int i17;
        StringBuilder sb;
        File P0;
        n3d n3dVar;
        byte b = 1;
        switch (this.a) {
            case 0:
                ot6.d0(this.b).H0(false, true, null);
                return;
            case 1:
                ConnectionsManager.lambda$onUpdate$13(this.b);
                return;
            case 2:
                ConnectionsManager.lambda$onSessionCreated$14(this.b);
                return;
            case 3:
                ConnectionsManager.lambda$onLogout$16(this.b);
                return;
            case 4:
                try {
                    rg7.a0(this.b).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 5:
                int i18 = this.b;
                String str10 = LaunchActivity.C1;
                a.F = true;
                a.H = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    ce7.s1(i18).a4 = false;
                    return;
                }
                return;
            case 6:
                int i19 = this.b;
                String[] strArr = MediaController.W1;
                while (true) {
                    try {
                        new gw0(i19, (byte) 8).run();
                    } catch (Throwable th) {
                        yc4.g(th, true);
                    }
                    synchronized (MediaController.i2) {
                        if (!MediaController.k2) {
                            MediaController.j2 = false;
                            return;
                        } else {
                            MediaController.k2 = false;
                            i19 = MediaController.l2;
                        }
                    }
                }
            case 7:
                int i20 = this.b;
                String[] strArr2 = MediaController.W1;
                try {
                    Context context2 = a.b;
                    if ((Build.VERSION.SDK_INT < 33 || !(context2.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context2.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context2.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) && context2.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                        i2 = 0;
                        cursor = null;
                    } else {
                        cursor = MediaStore.Images.Media.query(context2.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"COUNT(_id)"}, null, null, null);
                        if (cursor != null) {
                            try {
                                if (cursor.moveToNext()) {
                                    i2 = cursor.getInt(0);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    yc4.g(th, true);
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    i = 0;
                                    Context context3 = a.b;
                                    if (Build.VERSION.SDK_INT >= 33) {
                                        i += cursor.getInt(0);
                                        break;
                                    }
                                    i += cursor.getInt(0);
                                } finally {
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                }
                            }
                        }
                        i2 = 0;
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    i = i2;
                } catch (Throwable th3) {
                    th = th3;
                    cursor = null;
                }
                try {
                    Context context32 = a.b;
                    if (((Build.VERSION.SDK_INT >= 33 && (context32.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context32.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context32.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) || context32.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) && (cursor = MediaStore.Images.Media.query(context32.getContentResolver(), MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"COUNT(_id)"}, null, null, null)) != null && cursor.moveToNext()) {
                        i += cursor.getInt(0);
                    }
                } catch (Throwable th4) {
                    try {
                        yc4.g(th4, true);
                        break;
                    } finally {
                        if (cursor != null) {
                            cursor.close();
                        }
                    }
                }
                break;
            case 8:
                int i21 = this.b;
                String[] strArr3 = MediaController.W1;
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList4;
                SparseArray sparseArray3 = new SparseArray();
                SparseArray sparseArray4 = new SparseArray();
                try {
                    sb = new StringBuilder();
                    sparseArray = sparseArray4;
                } catch (Exception e2) {
                    e = e2;
                    sparseArray = sparseArray4;
                }
                try {
                    try {
                        try {
                            sb.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath());
                            sb.append("/Camera/");
                            str = sb.toString();
                        } catch (Exception e3) {
                            e = e3;
                            yc4.g(e, true);
                            str = null;
                            context = a.b;
                            i11 = Build.VERSION.SDK_INT;
                            arrayList3 = arrayList5;
                            if (i11 < 33) {
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        str2 = "height";
                        str3 = "width";
                        str4 = "orientation";
                        str5 = "_data";
                        str6 = "bucket_display_name";
                        str7 = "bucket_id";
                        str8 = "_id";
                        arrayList = arrayList6;
                        sparseArray2 = sparseArray3;
                        str9 = str;
                        arrayList2 = arrayList3;
                        z = true;
                        hp6Var = null;
                        hp6Var2 = null;
                        num = null;
                        cursor2 = null;
                        try {
                            yc4.g(th, z);
                            if (cursor2 != null) {
                            }
                            hp6Var3 = hp6Var;
                            hp6Var4 = hp6Var2;
                            try {
                                Context context4 = a.b;
                                i6 = Build.VERSION.SDK_INT;
                                if (i6 < 33) {
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                            hp6 hp6Var9 = hp6Var5;
                            hp6 hp6Var10 = hp6Var4;
                            Integer num2 = num;
                            while (i3 < arrayList.size()) {
                            }
                            while (i4 < arrayList.size()) {
                            }
                            while (i5 < arrayList2.size()) {
                            }
                            rtVar = MediaController.e2;
                            if (rtVar != null) {
                            }
                            rt rtVar2 = new rt(i21, arrayList, arrayList2, num2, hp6Var10, hp6Var3, hp6Var9);
                            MediaController.e2 = rtVar2;
                            gl.e3(rtVar2, 0L);
                            return;
                        } finally {
                        }
                    }
                    context = a.b;
                    i11 = Build.VERSION.SDK_INT;
                    arrayList3 = arrayList5;
                } catch (Throwable th7) {
                    th = th7;
                    str2 = "height";
                    str3 = "width";
                    str4 = "orientation";
                    str5 = "_data";
                    str6 = "bucket_display_name";
                    str7 = "bucket_id";
                    str8 = "_id";
                    arrayList = arrayList6;
                    sparseArray2 = sparseArray3;
                    str9 = str;
                    arrayList2 = arrayList5;
                }
                if (i11 < 33) {
                    if (context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                        if (context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                            break;
                        }
                    }
                    query2 = MediaStore.Images.Media.query(context.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, MediaController.W1, null, null, (i11 <= 28 ? "date_modified" : "datetaken").concat(" DESC"));
                    if (query2 == null) {
                    }
                    if (cursor2 != null) {
                    }
                    Context context42 = a.b;
                    i6 = Build.VERSION.SDK_INT;
                    if (i6 < 33) {
                    }
                    hp6 hp6Var92 = hp6Var5;
                    hp6 hp6Var102 = hp6Var4;
                    Integer num22 = num;
                    while (i3 < arrayList.size()) {
                    }
                    while (i4 < arrayList.size()) {
                    }
                    while (i5 < arrayList2.size()) {
                    }
                    rtVar = MediaController.e2;
                    if (rtVar != null) {
                    }
                    rt rtVar22 = new rt(i21, arrayList, arrayList2, num22, hp6Var102, hp6Var3, hp6Var92);
                    MediaController.e2 = rtVar22;
                    gl.e3(rtVar22, 0L);
                    return;
                }
                if (context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                    str2 = "height";
                    str3 = "width";
                    str4 = "orientation";
                    str5 = "_data";
                    str6 = "bucket_display_name";
                    str7 = "bucket_id";
                    str8 = "_id";
                    arrayList = arrayList6;
                    sparseArray2 = sparseArray3;
                    str9 = str;
                    arrayList2 = arrayList3;
                    hp6Var3 = null;
                    hp6Var4 = null;
                    num = null;
                    cursor2 = null;
                    if (cursor2 != null) {
                        try {
                            cursor2.close();
                        } catch (Exception e4) {
                            yc4.g(e4, true);
                        }
                    }
                    Context context422 = a.b;
                    i6 = Build.VERSION.SDK_INT;
                    if (i6 < 33) {
                        if (context422.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                            hp6Var5 = null;
                            if (cursor2 != null) {
                                try {
                                    cursor2.close();
                                } catch (Exception e5) {
                                    e = e5;
                                    z2 = true;
                                    yc4.g(e, z2);
                                    hp6 hp6Var922 = hp6Var5;
                                    hp6 hp6Var1022 = hp6Var4;
                                    Integer num222 = num;
                                    while (i3 < arrayList.size()) {
                                    }
                                    while (i4 < arrayList.size()) {
                                    }
                                    while (i5 < arrayList2.size()) {
                                    }
                                    rtVar = MediaController.e2;
                                    if (rtVar != null) {
                                    }
                                    rt rtVar222 = new rt(i21, arrayList, arrayList2, num222, hp6Var1022, hp6Var3, hp6Var922);
                                    MediaController.e2 = rtVar222;
                                    gl.e3(rtVar222, 0L);
                                    return;
                                }
                            }
                        }
                        ContentResolver contentResolver = a.b.getContentResolver();
                        Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                        String[] strArr4 = MediaController.X1;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i6 <= 28 ? "date_modified" : "datetaken");
                        sb2.append(" DESC");
                        query = MediaStore.Images.Media.query(contentResolver, uri, strArr4, null, null, sb2.toString());
                        if (query == null) {
                            try {
                                int columnIndex9 = query.getColumnIndex(str8);
                                int columnIndex10 = query.getColumnIndex(str7);
                                int columnIndex11 = query.getColumnIndex(str6);
                                int columnIndex12 = query.getColumnIndex(str5);
                                int columnIndex13 = query.getColumnIndex(i6 > 28 ? "date_modified" : "datetaken");
                                int columnIndex14 = query.getColumnIndex("duration");
                                int columnIndex15 = query.getColumnIndex(str3);
                                int columnIndex16 = query.getColumnIndex(str2);
                                int columnIndex17 = query.getColumnIndex("_size");
                                query.getColumnIndex(str4);
                                hp6 hp6Var11 = null;
                                while (query.moveToNext()) {
                                    try {
                                        String string = query.getString(columnIndex12);
                                        if (!TextUtils.isEmpty(string)) {
                                            int i22 = query.getInt(columnIndex9);
                                            int i23 = query.getInt(columnIndex10);
                                            String string2 = query.getString(columnIndex11);
                                            int i24 = columnIndex9;
                                            int i25 = columnIndex17;
                                            rp6 rp6Var = new rp6(i23, i22, query.getLong(columnIndex13), string, 0, (int) (query.getLong(columnIndex14) / 1000), true, query.getInt(columnIndex15), query.getInt(columnIndex16), query.getLong(columnIndex17));
                                            cursor3 = query;
                                            if (hp6Var11 == null) {
                                                i7 = columnIndex10;
                                                try {
                                                    i8 = columnIndex11;
                                                    i9 = columnIndex12;
                                                    hp6 hp6Var12 = new hp6(0, sc6.M0(2131754272, null), rp6Var);
                                                    try {
                                                        hp6Var12.b = true;
                                                        int i26 = hp6Var4 != null ? 1 : 0;
                                                        if (hp6Var3 != null) {
                                                            i26++;
                                                        }
                                                        arrayList.add(i26, hp6Var12);
                                                        hp6Var11 = hp6Var12;
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        hp6Var5 = hp6Var12;
                                                        cursor2 = cursor3;
                                                        z2 = true;
                                                        try {
                                                            yc4.g(th, true);
                                                            if (cursor2 != null) {
                                                            }
                                                            hp6 hp6Var9222 = hp6Var5;
                                                            hp6 hp6Var10222 = hp6Var4;
                                                            Integer num2222 = num;
                                                            while (i3 < arrayList.size()) {
                                                            }
                                                            while (i4 < arrayList.size()) {
                                                            }
                                                            while (i5 < arrayList2.size()) {
                                                            }
                                                            rtVar = MediaController.e2;
                                                            if (rtVar != null) {
                                                            }
                                                            rt rtVar2222 = new rt(i21, arrayList, arrayList2, num2222, hp6Var10222, hp6Var3, hp6Var9222);
                                                            MediaController.e2 = rtVar2222;
                                                            gl.e3(rtVar2222, 0L);
                                                            return;
                                                        } finally {
                                                        }
                                                    }
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    hp6Var5 = hp6Var11;
                                                    cursor2 = cursor3;
                                                    z2 = true;
                                                    yc4.g(th, true);
                                                    if (cursor2 != null) {
                                                    }
                                                    hp6 hp6Var92222 = hp6Var5;
                                                    hp6 hp6Var102222 = hp6Var4;
                                                    Integer num22222 = num;
                                                    while (i3 < arrayList.size()) {
                                                    }
                                                    while (i4 < arrayList.size()) {
                                                    }
                                                    while (i5 < arrayList2.size()) {
                                                    }
                                                    rtVar = MediaController.e2;
                                                    if (rtVar != null) {
                                                    }
                                                    rt rtVar22222 = new rt(i21, arrayList, arrayList2, num22222, hp6Var102222, hp6Var3, hp6Var92222);
                                                    MediaController.e2 = rtVar22222;
                                                    gl.e3(rtVar22222, 0L);
                                                    return;
                                                }
                                            } else {
                                                i7 = columnIndex10;
                                                i8 = columnIndex11;
                                                i9 = columnIndex12;
                                            }
                                            if (hp6Var4 == null) {
                                                i10 = columnIndex13;
                                                hp6Var6 = new hp6(0, sc6.M0(2131754284, null), rp6Var);
                                                try {
                                                    arrayList.add(0, hp6Var6);
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    hp6Var4 = hp6Var6;
                                                    hp6Var5 = hp6Var11;
                                                    cursor2 = cursor3;
                                                    z2 = true;
                                                    yc4.g(th, true);
                                                    if (cursor2 != null) {
                                                        try {
                                                            cursor2.close();
                                                        } catch (Exception e6) {
                                                            e = e6;
                                                            yc4.g(e, z2);
                                                            hp6 hp6Var922222 = hp6Var5;
                                                            hp6 hp6Var1022222 = hp6Var4;
                                                            Integer num222222 = num;
                                                            while (i3 < arrayList.size()) {
                                                            }
                                                            while (i4 < arrayList.size()) {
                                                            }
                                                            while (i5 < arrayList2.size()) {
                                                            }
                                                            rtVar = MediaController.e2;
                                                            if (rtVar != null) {
                                                            }
                                                            rt rtVar222222 = new rt(i21, arrayList, arrayList2, num222222, hp6Var1022222, hp6Var3, hp6Var922222);
                                                            MediaController.e2 = rtVar222222;
                                                            gl.e3(rtVar222222, 0L);
                                                            return;
                                                        }
                                                    }
                                                    hp6 hp6Var9222222 = hp6Var5;
                                                    hp6 hp6Var10222222 = hp6Var4;
                                                    Integer num2222222 = num;
                                                    while (i3 < arrayList.size()) {
                                                    }
                                                    while (i4 < arrayList.size()) {
                                                    }
                                                    while (i5 < arrayList2.size()) {
                                                    }
                                                    rtVar = MediaController.e2;
                                                    if (rtVar != null) {
                                                    }
                                                    rt rtVar2222222 = new rt(i21, arrayList, arrayList2, num2222222, hp6Var10222222, hp6Var3, hp6Var9222222);
                                                    MediaController.e2 = rtVar2222222;
                                                    gl.e3(rtVar2222222, 0L);
                                                    return;
                                                }
                                            } else {
                                                i10 = columnIndex13;
                                                hp6Var6 = hp6Var4;
                                            }
                                            hp6Var11.a(rp6Var);
                                            hp6Var6.a(rp6Var);
                                            hp6 hp6Var13 = (hp6) sparseArray2.get(i23);
                                            if (hp6Var13 == null) {
                                                hp6Var13 = new hp6(i23, string2, rp6Var);
                                                sparseArray2.put(i23, hp6Var13);
                                                if (num != null || str9 == null || string == null || !string.startsWith(str9)) {
                                                    arrayList.add(hp6Var13);
                                                } else {
                                                    arrayList.add(0, hp6Var13);
                                                    num = Integer.valueOf(i23);
                                                }
                                            }
                                            hp6Var13.a(rp6Var);
                                            hp6Var4 = hp6Var6;
                                            query = cursor3;
                                            columnIndex10 = i7;
                                            columnIndex9 = i24;
                                            columnIndex11 = i8;
                                            columnIndex12 = i9;
                                            columnIndex17 = i25;
                                            columnIndex13 = i10;
                                        }
                                    } catch (Throwable th11) {
                                        th = th11;
                                        cursor3 = query;
                                    }
                                }
                                hp6Var5 = hp6Var11;
                                cursor2 = query;
                                if (cursor2 != null) {
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                cursor2 = query;
                                hp6Var5 = null;
                                z2 = true;
                                yc4.g(th, true);
                                if (cursor2 != null) {
                                }
                                hp6 hp6Var92222222 = hp6Var5;
                                hp6 hp6Var102222222 = hp6Var4;
                                Integer num22222222 = num;
                                while (i3 < arrayList.size()) {
                                }
                                while (i4 < arrayList.size()) {
                                }
                                while (i5 < arrayList2.size()) {
                                }
                                rtVar = MediaController.e2;
                                if (rtVar != null) {
                                }
                                rt rtVar22222222 = new rt(i21, arrayList, arrayList2, num22222222, hp6Var102222222, hp6Var3, hp6Var92222222);
                                MediaController.e2 = rtVar22222222;
                                gl.e3(rtVar22222222, 0L);
                                return;
                            }
                        } else {
                            cursor2 = query;
                            hp6Var5 = null;
                            if (cursor2 != null) {
                            }
                        }
                    } else {
                        if (context422.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                            if (context422.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                break;
                            }
                        }
                        ContentResolver contentResolver2 = a.b.getContentResolver();
                        Uri uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                        String[] strArr42 = MediaController.X1;
                        StringBuilder sb22 = new StringBuilder();
                        sb22.append(i6 <= 28 ? "date_modified" : "datetaken");
                        sb22.append(" DESC");
                        query = MediaStore.Images.Media.query(contentResolver2, uri2, strArr42, null, null, sb22.toString());
                        if (query == null) {
                        }
                    }
                    hp6 hp6Var922222222 = hp6Var5;
                    hp6 hp6Var1022222222 = hp6Var4;
                    Integer num222222222 = num;
                    for (i3 = 0; i3 < arrayList.size(); i3++) {
                        Collections.sort(((hp6) arrayList.get(i3)).e, new am6((byte) 2));
                    }
                    for (i4 = 0; i4 < arrayList.size(); i4++) {
                        ((hp6) arrayList.get(i4)).b();
                    }
                    for (i5 = 0; i5 < arrayList2.size(); i5++) {
                        ((hp6) arrayList2.get(i5)).b();
                    }
                    rtVar = MediaController.e2;
                    if (rtVar != null) {
                        gl.r(rtVar);
                    }
                    rt rtVar222222222 = new rt(i21, arrayList, arrayList2, num222222222, hp6Var1022222222, hp6Var3, hp6Var922222222);
                    MediaController.e2 = rtVar222222222;
                    gl.e3(rtVar222222222, 0L);
                    return;
                }
                query2 = MediaStore.Images.Media.query(context.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, MediaController.W1, null, null, (i11 <= 28 ? "date_modified" : "datetaken").concat(" DESC"));
                if (query2 == null) {
                    try {
                        columnIndex = query2.getColumnIndex("_id");
                        str8 = "_id";
                        try {
                            columnIndex2 = query2.getColumnIndex("bucket_id");
                            str7 = "bucket_id";
                            try {
                                columnIndex3 = query2.getColumnIndex("bucket_display_name");
                                str6 = "bucket_display_name";
                                try {
                                    columnIndex4 = query2.getColumnIndex("_data");
                                    str5 = "_data";
                                    try {
                                        columnIndex5 = query2.getColumnIndex(i11 > 28 ? "date_modified" : "datetaken");
                                        columnIndex6 = query2.getColumnIndex("orientation");
                                        str4 = "orientation";
                                        try {
                                            columnIndex7 = query2.getColumnIndex("width");
                                            str3 = "width";
                                            try {
                                                columnIndex8 = query2.getColumnIndex("height");
                                                str2 = "height";
                                            } catch (Throwable th13) {
                                                th = th13;
                                                str2 = "height";
                                            }
                                        } catch (Throwable th14) {
                                            th = th14;
                                            str2 = "height";
                                            cursor2 = query2;
                                            str3 = "width";
                                        }
                                    } catch (Throwable th15) {
                                        th = th15;
                                        str2 = "height";
                                        cursor2 = query2;
                                        str3 = "width";
                                        str4 = "orientation";
                                    }
                                } catch (Throwable th16) {
                                    th = th16;
                                    str2 = "height";
                                    cursor2 = query2;
                                    str3 = "width";
                                    str4 = "orientation";
                                    str5 = "_data";
                                }
                            } catch (Throwable th17) {
                                th = th17;
                                str2 = "height";
                                cursor2 = query2;
                                str3 = "width";
                                str4 = "orientation";
                                str5 = "_data";
                                str6 = "bucket_display_name";
                            }
                        } catch (Throwable th18) {
                            th = th18;
                            str2 = "height";
                            cursor2 = query2;
                            str3 = "width";
                            str4 = "orientation";
                            str5 = "_data";
                            str6 = "bucket_display_name";
                            str7 = "bucket_id";
                        }
                    } catch (Throwable th19) {
                        th = th19;
                        str2 = "height";
                        cursor2 = query2;
                        str3 = "width";
                        str4 = "orientation";
                        str5 = "_data";
                        str6 = "bucket_display_name";
                        str7 = "bucket_id";
                        str8 = "_id";
                    }
                    try {
                        int columnIndex18 = query2.getColumnIndex("_size");
                        hp6Var3 = null;
                        hp6Var4 = null;
                        num = null;
                        Integer num3 = null;
                        while (query2.moveToNext()) {
                            try {
                                String string3 = query2.getString(columnIndex4);
                                if (!TextUtils.isEmpty(string3)) {
                                    int i27 = query2.getInt(columnIndex);
                                    int i28 = query2.getInt(columnIndex2);
                                    int i29 = columnIndex;
                                    String string4 = query2.getString(columnIndex3);
                                    rp6 rp6Var2 = new rp6(i28, i27, query2.getLong(columnIndex5), string3, query2.getInt(columnIndex6), 0, false, query2.getInt(columnIndex7), query2.getInt(columnIndex8), query2.getLong(columnIndex18));
                                    int i30 = columnIndex18;
                                    cursor2 = query2;
                                    int i31 = columnIndex5;
                                    if (hp6Var3 == null) {
                                        i12 = columnIndex8;
                                        try {
                                            i13 = columnIndex7;
                                            i14 = columnIndex6;
                                            hp6Var7 = new hp6(0, sc6.M0(2131754277, null), rp6Var2);
                                            arrayList2 = arrayList3;
                                        } catch (Throwable th20) {
                                            th = th20;
                                            arrayList2 = arrayList3;
                                            arrayList = arrayList6;
                                            sparseArray2 = sparseArray3;
                                            str9 = str;
                                            hp6Var = hp6Var3;
                                            hp6Var2 = hp6Var4;
                                            z = true;
                                            yc4.g(th, z);
                                            if (cursor2 != null) {
                                            }
                                            hp6Var3 = hp6Var;
                                            hp6Var4 = hp6Var2;
                                            Context context4222 = a.b;
                                            i6 = Build.VERSION.SDK_INT;
                                            if (i6 < 33) {
                                            }
                                            hp6 hp6Var9222222222 = hp6Var5;
                                            hp6 hp6Var10222222222 = hp6Var4;
                                            Integer num2222222222 = num;
                                            while (i3 < arrayList.size()) {
                                            }
                                            while (i4 < arrayList.size()) {
                                            }
                                            while (i5 < arrayList2.size()) {
                                            }
                                            rtVar = MediaController.e2;
                                            if (rtVar != null) {
                                            }
                                            rt rtVar2222222222 = new rt(i21, arrayList, arrayList2, num2222222222, hp6Var10222222222, hp6Var3, hp6Var9222222222);
                                            MediaController.e2 = rtVar2222222222;
                                            gl.e3(rtVar2222222222, 0L);
                                            return;
                                        }
                                        try {
                                            arrayList2.add(0, hp6Var7);
                                        } catch (Throwable th21) {
                                            th = th21;
                                            arrayList = arrayList6;
                                            sparseArray2 = sparseArray3;
                                            hp6Var2 = hp6Var4;
                                            z = true;
                                            hp6Var = hp6Var7;
                                            str9 = str;
                                            yc4.g(th, z);
                                            if (cursor2 != null) {
                                            }
                                            hp6Var3 = hp6Var;
                                            hp6Var4 = hp6Var2;
                                            Context context42222 = a.b;
                                            i6 = Build.VERSION.SDK_INT;
                                            if (i6 < 33) {
                                            }
                                            hp6 hp6Var92222222222 = hp6Var5;
                                            hp6 hp6Var102222222222 = hp6Var4;
                                            Integer num22222222222 = num;
                                            while (i3 < arrayList.size()) {
                                            }
                                            while (i4 < arrayList.size()) {
                                            }
                                            while (i5 < arrayList2.size()) {
                                            }
                                            rtVar = MediaController.e2;
                                            if (rtVar != null) {
                                            }
                                            rt rtVar22222222222 = new rt(i21, arrayList, arrayList2, num22222222222, hp6Var102222222222, hp6Var3, hp6Var92222222222);
                                            MediaController.e2 = rtVar22222222222;
                                            gl.e3(rtVar22222222222, 0L);
                                            return;
                                        }
                                    } else {
                                        i12 = columnIndex8;
                                        i13 = columnIndex7;
                                        i14 = columnIndex6;
                                        arrayList2 = arrayList3;
                                        hp6Var7 = hp6Var3;
                                    }
                                    if (hp6Var4 == null) {
                                        try {
                                            i15 = columnIndex4;
                                            i16 = columnIndex3;
                                            i17 = columnIndex2;
                                            hp6Var8 = new hp6(0, sc6.M0(2131754284, null), rp6Var2);
                                            arrayList = arrayList6;
                                        } catch (Throwable th22) {
                                            th = th22;
                                            arrayList = arrayList6;
                                            hp6Var = hp6Var7;
                                            sparseArray2 = sparseArray3;
                                            str9 = str;
                                            hp6Var2 = hp6Var4;
                                            z = true;
                                            yc4.g(th, z);
                                            if (cursor2 != null) {
                                                try {
                                                    cursor2.close();
                                                } catch (Exception e7) {
                                                    yc4.g(e7, z);
                                                }
                                            }
                                            hp6Var3 = hp6Var;
                                            hp6Var4 = hp6Var2;
                                            Context context422222 = a.b;
                                            i6 = Build.VERSION.SDK_INT;
                                            if (i6 < 33) {
                                            }
                                            hp6 hp6Var922222222222 = hp6Var5;
                                            hp6 hp6Var1022222222222 = hp6Var4;
                                            Integer num222222222222 = num;
                                            while (i3 < arrayList.size()) {
                                            }
                                            while (i4 < arrayList.size()) {
                                            }
                                            while (i5 < arrayList2.size()) {
                                            }
                                            rtVar = MediaController.e2;
                                            if (rtVar != null) {
                                            }
                                            rt rtVar222222222222 = new rt(i21, arrayList, arrayList2, num222222222222, hp6Var1022222222222, hp6Var3, hp6Var922222222222);
                                            MediaController.e2 = rtVar222222222222;
                                            gl.e3(rtVar222222222222, 0L);
                                            return;
                                        }
                                        try {
                                            arrayList.add(0, hp6Var8);
                                        } catch (Throwable th23) {
                                            th = th23;
                                            hp6Var = hp6Var7;
                                            sparseArray2 = sparseArray3;
                                            str9 = str;
                                            z = true;
                                            hp6Var2 = hp6Var8;
                                            yc4.g(th, z);
                                            if (cursor2 != null) {
                                            }
                                            hp6Var3 = hp6Var;
                                            hp6Var4 = hp6Var2;
                                            Context context4222222 = a.b;
                                            i6 = Build.VERSION.SDK_INT;
                                            if (i6 < 33) {
                                            }
                                            hp6 hp6Var9222222222222 = hp6Var5;
                                            hp6 hp6Var10222222222222 = hp6Var4;
                                            Integer num2222222222222 = num;
                                            while (i3 < arrayList.size()) {
                                            }
                                            while (i4 < arrayList.size()) {
                                            }
                                            while (i5 < arrayList2.size()) {
                                            }
                                            rtVar = MediaController.e2;
                                            if (rtVar != null) {
                                            }
                                            rt rtVar2222222222222 = new rt(i21, arrayList, arrayList2, num2222222222222, hp6Var10222222222222, hp6Var3, hp6Var9222222222222);
                                            MediaController.e2 = rtVar2222222222222;
                                            gl.e3(rtVar2222222222222, 0L);
                                            return;
                                        }
                                    } else {
                                        i15 = columnIndex4;
                                        i16 = columnIndex3;
                                        i17 = columnIndex2;
                                        arrayList = arrayList6;
                                        hp6Var8 = hp6Var4;
                                    }
                                    try {
                                        if (hp6Var7.e.size() < 15) {
                                            rp6Var2.d();
                                        }
                                        hp6Var7.a(rp6Var2);
                                        hp6Var8.a(rp6Var2);
                                        sparseArray2 = sparseArray3;
                                        try {
                                            hp6 hp6Var14 = (hp6) sparseArray2.get(i28);
                                            if (hp6Var14 == null) {
                                                hp6Var14 = new hp6(i28, string4, rp6Var2);
                                                sparseArray2.put(i28, hp6Var14);
                                                if (num != null || str == null || string3 == null) {
                                                    hp6Var = hp6Var7;
                                                    hp6Var2 = hp6Var8;
                                                    str9 = str;
                                                } else {
                                                    hp6Var = hp6Var7;
                                                    str9 = str;
                                                    try {
                                                        if (string3.startsWith(str9)) {
                                                            hp6Var2 = hp6Var8;
                                                            try {
                                                                arrayList.add(0, hp6Var14);
                                                                num = Integer.valueOf(i28);
                                                            } catch (Throwable th24) {
                                                                th = th24;
                                                                z = true;
                                                                yc4.g(th, z);
                                                                if (cursor2 != null) {
                                                                }
                                                                hp6Var3 = hp6Var;
                                                                hp6Var4 = hp6Var2;
                                                                Context context42222222 = a.b;
                                                                i6 = Build.VERSION.SDK_INT;
                                                                if (i6 < 33) {
                                                                }
                                                                hp6 hp6Var92222222222222 = hp6Var5;
                                                                hp6 hp6Var102222222222222 = hp6Var4;
                                                                Integer num22222222222222 = num;
                                                                while (i3 < arrayList.size()) {
                                                                }
                                                                while (i4 < arrayList.size()) {
                                                                }
                                                                while (i5 < arrayList2.size()) {
                                                                }
                                                                rtVar = MediaController.e2;
                                                                if (rtVar != null) {
                                                                }
                                                                rt rtVar22222222222222 = new rt(i21, arrayList, arrayList2, num22222222222222, hp6Var102222222222222, hp6Var3, hp6Var92222222222222);
                                                                MediaController.e2 = rtVar22222222222222;
                                                                gl.e3(rtVar22222222222222, 0L);
                                                                return;
                                                            }
                                                        } else {
                                                            hp6Var2 = hp6Var8;
                                                        }
                                                    } catch (Throwable th25) {
                                                        th = th25;
                                                        hp6Var2 = hp6Var8;
                                                        z = true;
                                                        yc4.g(th, z);
                                                        if (cursor2 != null) {
                                                        }
                                                        hp6Var3 = hp6Var;
                                                        hp6Var4 = hp6Var2;
                                                        Context context422222222 = a.b;
                                                        i6 = Build.VERSION.SDK_INT;
                                                        if (i6 < 33) {
                                                        }
                                                        hp6 hp6Var922222222222222 = hp6Var5;
                                                        hp6 hp6Var1022222222222222 = hp6Var4;
                                                        Integer num222222222222222 = num;
                                                        while (i3 < arrayList.size()) {
                                                        }
                                                        while (i4 < arrayList.size()) {
                                                        }
                                                        while (i5 < arrayList2.size()) {
                                                        }
                                                        rtVar = MediaController.e2;
                                                        if (rtVar != null) {
                                                        }
                                                        rt rtVar222222222222222 = new rt(i21, arrayList, arrayList2, num222222222222222, hp6Var1022222222222222, hp6Var3, hp6Var922222222222222);
                                                        MediaController.e2 = rtVar222222222222222;
                                                        gl.e3(rtVar222222222222222, 0L);
                                                        return;
                                                    }
                                                }
                                                arrayList.add(hp6Var14);
                                            } else {
                                                hp6Var = hp6Var7;
                                                hp6Var2 = hp6Var8;
                                                str9 = str;
                                            }
                                            hp6Var14.a(rp6Var2);
                                            SparseArray sparseArray5 = sparseArray;
                                            hp6 hp6Var15 = (hp6) sparseArray5.get(i28);
                                            if (hp6Var15 == null) {
                                                hp6Var15 = new hp6(i28, string4, rp6Var2);
                                                sparseArray5.put(i28, hp6Var15);
                                                if (num3 != null || str9 == null || string3 == null || !string3.startsWith(str9)) {
                                                    arrayList2.add(hp6Var15);
                                                } else {
                                                    arrayList2.add(0, hp6Var15);
                                                    num3 = Integer.valueOf(i28);
                                                }
                                            }
                                            hp6Var15.a(rp6Var2);
                                            str = str9;
                                            sparseArray = sparseArray5;
                                            hp6Var3 = hp6Var;
                                            hp6Var4 = hp6Var2;
                                            columnIndex = i29;
                                            columnIndex18 = i30;
                                            query2 = cursor2;
                                            columnIndex5 = i31;
                                            columnIndex8 = i12;
                                            columnIndex6 = i14;
                                            columnIndex2 = i17;
                                            sparseArray3 = sparseArray2;
                                            arrayList6 = arrayList;
                                            columnIndex4 = i15;
                                            columnIndex3 = i16;
                                            arrayList3 = arrayList2;
                                            columnIndex7 = i13;
                                        } catch (Throwable th26) {
                                            th = th26;
                                            hp6Var = hp6Var7;
                                            hp6Var2 = hp6Var8;
                                            str9 = str;
                                        }
                                    } catch (Throwable th27) {
                                        th = th27;
                                        hp6Var = hp6Var7;
                                        sparseArray2 = sparseArray3;
                                        str9 = str;
                                    }
                                }
                            } catch (Throwable th28) {
                                th = th28;
                                cursor2 = query2;
                                arrayList = arrayList6;
                                sparseArray2 = sparseArray3;
                                str9 = str;
                                arrayList2 = arrayList3;
                            }
                        }
                        cursor2 = query2;
                        arrayList = arrayList6;
                        sparseArray2 = sparseArray3;
                        str9 = str;
                        arrayList2 = arrayList3;
                    } catch (Throwable th29) {
                        th = th29;
                        cursor2 = query2;
                        arrayList = arrayList6;
                        sparseArray2 = sparseArray3;
                        str9 = str;
                        arrayList2 = arrayList3;
                        z = true;
                        hp6Var = null;
                        hp6Var2 = null;
                        num = null;
                        yc4.g(th, z);
                        if (cursor2 != null) {
                        }
                        hp6Var3 = hp6Var;
                        hp6Var4 = hp6Var2;
                        Context context4222222222 = a.b;
                        i6 = Build.VERSION.SDK_INT;
                        if (i6 < 33) {
                        }
                        hp6 hp6Var9222222222222222 = hp6Var5;
                        hp6 hp6Var10222222222222222 = hp6Var4;
                        Integer num2222222222222222 = num;
                        while (i3 < arrayList.size()) {
                        }
                        while (i4 < arrayList.size()) {
                        }
                        while (i5 < arrayList2.size()) {
                        }
                        rtVar = MediaController.e2;
                        if (rtVar != null) {
                        }
                        rt rtVar2222222222222222 = new rt(i21, arrayList, arrayList2, num2222222222222222, hp6Var10222222222222222, hp6Var3, hp6Var9222222222222222);
                        MediaController.e2 = rtVar2222222222222222;
                        gl.e3(rtVar2222222222222222, 0L);
                        return;
                    }
                } else {
                    str2 = "height";
                    cursor2 = query2;
                    str3 = "width";
                    str4 = "orientation";
                    str5 = "_data";
                    str6 = "bucket_display_name";
                    str7 = "bucket_id";
                    str8 = "_id";
                    arrayList = arrayList6;
                    sparseArray2 = sparseArray3;
                    str9 = str;
                    arrayList2 = arrayList3;
                    hp6Var3 = null;
                    hp6Var4 = null;
                    num = null;
                }
                if (cursor2 != null) {
                }
                Context context42222222222 = a.b;
                i6 = Build.VERSION.SDK_INT;
                if (i6 < 33) {
                }
                hp6 hp6Var92222222222222222 = hp6Var5;
                hp6 hp6Var102222222222222222 = hp6Var4;
                Integer num22222222222222222 = num;
                while (i3 < arrayList.size()) {
                }
                while (i4 < arrayList.size()) {
                }
                while (i5 < arrayList2.size()) {
                }
                rtVar = MediaController.e2;
                if (rtVar != null) {
                }
                rt rtVar22222222222222222 = new rt(i21, arrayList, arrayList2, num22222222222222222, hp6Var102222222222222222, hp6Var3, hp6Var92222222222222222);
                MediaController.e2 = rtVar22222222222222222;
                gl.e3(rtVar22222222222222222, 0L);
                return;
            case 9:
                int i32 = this.b;
                int i33 = NotificationRepeat.a;
                dr7.l0.c(new qq7(dr7.n(i32), b));
                return;
            case 10:
                OpusDred.lambda$prefetch$5(this.b);
                return;
            case 11:
                OpusDred.lambda$prefetch$6(this.b);
                return;
            case 12:
                OpusDred.download(this.b);
                return;
            case 13:
                OpusDred.lambda$prefetch$3(this.b);
                return;
            case 14:
                PushListenerController.lambda$processRemoteMessage$3(this.b);
                return;
            case 15:
                PushListenerController.lambda$processRemoteMessage$4(this.b);
                return;
            case 16:
                long j = this.b - 864000;
                try {
                    P0 = gl.P0();
                } catch (Throwable th30) {
                    yc4.g(th30, true);
                }
                if (P0 != null) {
                    Utilities.clearDir(P0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = ce7.e1().edit();
                    edit.putInt("lastLogsCheckTime", kha.H);
                    edit.apply();
                    return;
                }
                return;
            case 17:
                ot6.d0(this.b).D(5);
                return;
            case 18:
                String n = dp1.n(this.b, "/");
                h3d.y(n, h3d.b.keySet());
                h3d.y(n, h3d.c.keySet());
                h3d.y(n, h3d.d.keySet());
                return;
            default:
                int i34 = this.b;
                h3d.y(i34 + "/", h3d.b.keySet());
                for (e3d e3dVar : h3d.a.values()) {
                    if (e3dVar.b == i34 && e3dVar.x.isEmpty() && (n3dVar = e3dVar.v) != null) {
                        n3dVar.n();
                        n3dVar.f = null;
                        n3dVar.h = 0;
                        n3dVar.j = 0;
                        n3dVar.k = false;
                    }
                }
                return;
        }
    }
}
