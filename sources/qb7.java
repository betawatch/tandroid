// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qb7(n58 n58Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = n58Var;
        this.d = arrayList;
        this.e = arrayList2;
        this.c = arrayList3;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(52:0|1|2|3|(2:273|274)|5|7|8|9|(3:11|12|13)(1:269)|14|(1:266)(2:17|(38:19|(1:21)(1:263)|(1:262)(2:24|(34:26|(1:28)(1:258)|(1:257)(2:31|(30:33|(1:35)(1:254)|(1:253)(2:38|(25:40|41|(5:184|185|(2:187|(14:189|190|191|192|193|194|(1:240)(4:198|199|200|201)|202|(1:236)(5:206|207|208|209|210)|211|212|(5:216|217|218|219|220)|230|228))|247|228)(1:43)|44|45|46|(9:47|(7:49|50|(1:52)(1:61)|53|54|(2:56|57)(2:59|60)|58)(1:70)|62|63|64|65|66|67|68)|71|(1:182)(1:77)|78|(2:(2:107|(1:109))(1:82)|83)(2:(7:115|116|(1:118)(6:171|172|173|174|175|176)|119|(5:123|(2:125|(1:126))|130|(1:132)(1:169)|(3:134|135|(2:137|138)))|170|(0))(1:113)|114)|(1:85)|86|(1:88)|(1:90)|91|(1:93)|(1:95)|97|98|99|100|101|67|68))|(1:251)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(1:73)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:256)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:260)(1:261)|(0)(0)|(0)|257|(0)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:265)|(0)(0)|(0)|262|(0)(0)|(0)(0)|(0)|257|(0)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x059d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x059f, code lost:
    
        mk4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0406 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c3 A[Catch: all -> 0x05b8, TryCatch #15 {all -> 0x05b8, blocks: (B:13:0x00a0, B:17:0x00b0, B:21:0x00c3, B:24:0x00cd, B:28:0x00e3, B:31:0x00f1, B:35:0x0104, B:38:0x010e, B:41:0x0120, B:185:0x0128, B:187:0x0136, B:191:0x0143, B:194:0x0152, B:196:0x015c, B:198:0x0167, B:201:0x0177, B:202:0x017e, B:204:0x0186, B:206:0x0192, B:209:0x01a4, B:212:0x01b5, B:214:0x01bd, B:216:0x01c9, B:219:0x01d8, B:227:0x0202, B:45:0x021a), top: B:12:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e3 A[Catch: all -> 0x05b8, TryCatch #15 {all -> 0x05b8, blocks: (B:13:0x00a0, B:17:0x00b0, B:21:0x00c3, B:24:0x00cd, B:28:0x00e3, B:31:0x00f1, B:35:0x0104, B:38:0x010e, B:41:0x0120, B:185:0x0128, B:187:0x0136, B:191:0x0143, B:194:0x0152, B:196:0x015c, B:198:0x0167, B:201:0x0177, B:202:0x017e, B:204:0x0186, B:206:0x0192, B:209:0x01a4, B:212:0x01b5, B:214:0x01bd, B:216:0x01c9, B:219:0x01d8, B:227:0x0202, B:45:0x021a), top: B:12:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0104 A[Catch: all -> 0x05b8, TryCatch #15 {all -> 0x05b8, blocks: (B:13:0x00a0, B:17:0x00b0, B:21:0x00c3, B:24:0x00cd, B:28:0x00e3, B:31:0x00f1, B:35:0x0104, B:38:0x010e, B:41:0x0120, B:185:0x0128, B:187:0x0136, B:191:0x0143, B:194:0x0152, B:196:0x015c, B:198:0x0167, B:201:0x0177, B:202:0x017e, B:204:0x0186, B:206:0x0192, B:209:0x01a4, B:212:0x01b5, B:214:0x01bd, B:216:0x01c9, B:219:0x01d8, B:227:0x0202, B:45:0x021a), top: B:12:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0276 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x029a A[EDGE_INSN: B:70:0x029a->B:71:0x029a BREAK  A[LOOP:0: B:47:0x0272->B:58:0x0290], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02a3 A[Catch: all -> 0x05b5, TryCatch #14 {all -> 0x05b5, blocks: (B:50:0x0276, B:54:0x0284, B:58:0x0290, B:71:0x029a, B:73:0x02a3, B:75:0x02ab, B:77:0x02b3, B:82:0x02bf, B:83:0x02e8, B:85:0x0415, B:86:0x0436, B:88:0x044d, B:90:0x046b, B:91:0x0490, B:93:0x0510, B:95:0x0533, B:107:0x02c5, B:109:0x02d8, B:111:0x0301, B:138:0x03e7, B:142:0x03ed, B:153:0x040f, B:150:0x0406), top: B:49:0x0276, inners: #5, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0415 A[Catch: all -> 0x05b5, TryCatch #14 {all -> 0x05b5, blocks: (B:50:0x0276, B:54:0x0284, B:58:0x0290, B:71:0x029a, B:73:0x02a3, B:75:0x02ab, B:77:0x02b3, B:82:0x02bf, B:83:0x02e8, B:85:0x0415, B:86:0x0436, B:88:0x044d, B:90:0x046b, B:91:0x0490, B:93:0x0510, B:95:0x0533, B:107:0x02c5, B:109:0x02d8, B:111:0x0301, B:138:0x03e7, B:142:0x03ed, B:153:0x040f, B:150:0x0406), top: B:49:0x0276, inners: #5, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x044d A[Catch: all -> 0x05b5, TryCatch #14 {all -> 0x05b5, blocks: (B:50:0x0276, B:54:0x0284, B:58:0x0290, B:71:0x029a, B:73:0x02a3, B:75:0x02ab, B:77:0x02b3, B:82:0x02bf, B:83:0x02e8, B:85:0x0415, B:86:0x0436, B:88:0x044d, B:90:0x046b, B:91:0x0490, B:93:0x0510, B:95:0x0533, B:107:0x02c5, B:109:0x02d8, B:111:0x0301, B:138:0x03e7, B:142:0x03ed, B:153:0x040f, B:150:0x0406), top: B:49:0x0276, inners: #5, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x046b A[Catch: all -> 0x05b5, TryCatch #14 {all -> 0x05b5, blocks: (B:50:0x0276, B:54:0x0284, B:58:0x0290, B:71:0x029a, B:73:0x02a3, B:75:0x02ab, B:77:0x02b3, B:82:0x02bf, B:83:0x02e8, B:85:0x0415, B:86:0x0436, B:88:0x044d, B:90:0x046b, B:91:0x0490, B:93:0x0510, B:95:0x0533, B:107:0x02c5, B:109:0x02d8, B:111:0x0301, B:138:0x03e7, B:142:0x03ed, B:153:0x040f, B:150:0x0406), top: B:49:0x0276, inners: #5, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0510 A[Catch: all -> 0x05b5, TryCatch #14 {all -> 0x05b5, blocks: (B:50:0x0276, B:54:0x0284, B:58:0x0290, B:71:0x029a, B:73:0x02a3, B:75:0x02ab, B:77:0x02b3, B:82:0x02bf, B:83:0x02e8, B:85:0x0415, B:86:0x0436, B:88:0x044d, B:90:0x046b, B:91:0x0490, B:93:0x0510, B:95:0x0533, B:107:0x02c5, B:109:0x02d8, B:111:0x0301, B:138:0x03e7, B:142:0x03ed, B:153:0x040f, B:150:0x0406), top: B:49:0x0276, inners: #5, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0533 A[Catch: all -> 0x05b5, TRY_LEAVE, TryCatch #14 {all -> 0x05b5, blocks: (B:50:0x0276, B:54:0x0284, B:58:0x0290, B:71:0x029a, B:73:0x02a3, B:75:0x02ab, B:77:0x02b3, B:82:0x02bf, B:83:0x02e8, B:85:0x0415, B:86:0x0436, B:88:0x044d, B:90:0x046b, B:91:0x0490, B:93:0x0510, B:95:0x0533, B:107:0x02c5, B:109:0x02d8, B:111:0x0301, B:138:0x03e7, B:142:0x03ed, B:153:0x040f, B:150:0x0406), top: B:49:0x0276, inners: #5, #22 }] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.nio.channels.FileChannel] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r10v47 */
    /* JADX WARN: Type inference failed for: r10v50 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r7v18, types: [zu7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        ?? r10;
        kq7 kq7Var;
        nrd nrdVar;
        String str;
        String str2;
        boolean z;
        String str3;
        String[] strArr;
        SparseIntArray T0;
        int i;
        Bitmap a;
        Canvas canvas;
        Paint paint;
        int G0;
        int G02;
        int G03;
        int G04;
        int G05;
        int G06;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        String[] strArr2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        String queryParameter;
        int i24;
        Drawable mutate;
        Drawable mutate2;
        Drawable mutate3;
        Drawable mutate4;
        int i25;
        vg7[] vg7VarArr;
        int i26;
        int i27;
        Bitmap bitmap;
        FileInputStream fileInputStream;
        File file;
        boolean z2;
        int i28;
        Bitmap decodeStream;
        int i29;
        ColorDrawable colorDrawable;
        f2f d;
        kq7 kq7Var2 = (kq7) this.b;
        String str4 = (String) this.c;
        mrd mrdVar = (mrd) this.d;
        nrd nrdVar2 = (nrd) this.e;
        int i30 = ord.a;
        try {
            strArr = new String[1];
            T0 = ord.T0(new File(str4), null, strArr);
            if (mrdVar != null) {
                try {
                    ord.D(T0, mrdVar.b);
                } catch (Throwable th) {
                    th = th;
                    str3 = null;
                    z = true;
                    kq7Var = kq7Var2;
                    nrdVar = nrdVar2;
                }
            }
            i = ord.cm.get(ord.a5, -1);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            a = y33.a(560, 678);
            canvas = new Canvas(a);
            paint = new Paint();
            G0 = ord.G0(T0, ord.m8);
            G02 = ord.G0(T0, ord.p8);
            try {
                G03 = ord.G0(T0, ord.De);
                G04 = ord.G0(T0, ord.Ie);
                G05 = ord.G0(T0, ord.la);
                G06 = ord.G0(T0, ord.lb);
                T0.get(ord.ob);
                int i31 = T0.get(ord.ye);
                i2 = T0.get(ord.ze);
                i3 = i31;
                i4 = T0.get(ord.Ae);
                i5 = T0.get(ord.Be);
                if (mrdVar != null) {
                    kq7Var = kq7Var2;
                    i6 = 0;
                    try {
                        i7 = (int) mrdVar.j;
                    } catch (Throwable th2) {
                        th = th2;
                        nrdVar = nrdVar2;
                        r10 = 0;
                        z = true;
                        str3 = r10;
                        mk4.g(th, z);
                        str2 = str3;
                        str = str2;
                        an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                    }
                } else {
                    kq7Var = kq7Var2;
                    i6 = 0;
                    i7 = 0;
                }
            } catch (Throwable th3) {
                th = th3;
                kq7Var = kq7Var2;
            }
        } catch (Throwable th4) {
            th = th4;
            r10 = 0;
            kq7Var = kq7Var2;
            nrdVar = nrdVar2;
        }
        if (i7 != 0 || mrdVar == null) {
            i8 = i7;
        } else {
            i8 = i7;
            if (mrdVar.j != 0) {
                i3 = i6;
                i9 = mrdVar == null ? (int) mrdVar.k : i6;
                if (i9 == 0 || mrdVar == null) {
                    i10 = i9;
                } else {
                    i10 = i9;
                    if (mrdVar.k != 0) {
                        i11 = i6;
                        if (mrdVar != null) {
                            i12 = i11;
                            i13 = (int) mrdVar.l;
                        } else {
                            i12 = i11;
                            i13 = i6;
                        }
                        if (i13 == 0 || mrdVar == null) {
                            i14 = i13;
                        } else {
                            i14 = i13;
                            if (mrdVar.l != 0) {
                                i4 = i6;
                                i15 = mrdVar == null ? (int) mrdVar.m : i6;
                                if (i15 == 0 || mrdVar == null) {
                                    i16 = i15;
                                } else {
                                    i16 = i15;
                                    if (mrdVar.m != 0) {
                                        i17 = i6;
                                        if (TextUtils.isEmpty(strArr[i6])) {
                                            i18 = i17;
                                            strArr2 = strArr;
                                            i19 = G03;
                                            i22 = i3;
                                            i23 = i4;
                                            i21 = i12;
                                        } else {
                                            try {
                                                queryParameter = Uri.parse(strArr[i6]).getQueryParameter("bg_color");
                                            } catch (Exception e) {
                                                e = e;
                                                i18 = i17;
                                                strArr2 = strArr;
                                            }
                                            if (mrdVar != null) {
                                                if (!TextUtils.isEmpty(queryParameter)) {
                                                    i18 = i17;
                                                    strArr2 = strArr;
                                                    try {
                                                        int parseInt = Integer.parseInt(queryParameter.substring(i6, 6), 16) | (-16777216);
                                                        try {
                                                            mrdVar.j = parseInt;
                                                            if (queryParameter.length() < 13 || !an.U1(queryParameter.charAt(6))) {
                                                                i24 = parseInt;
                                                                i20 = i12;
                                                            } else {
                                                                i20 = Integer.parseInt(queryParameter.substring(7, 13), 16) | (-16777216);
                                                                i24 = parseInt;
                                                                try {
                                                                    mrdVar.k = i20;
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    i19 = G03;
                                                                    i3 = i24;
                                                                    mk4.g(e, true);
                                                                    i21 = i20;
                                                                    i22 = i3;
                                                                    i23 = i4;
                                                                    int i32 = i18;
                                                                    mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                    ord.B1(G02, mutate);
                                                                    mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                    ord.B1(G02, mutate2);
                                                                    mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                    ord.B1(G04, mutate3);
                                                                    int i33 = i19;
                                                                    mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                    ord.B1(G04, mutate4);
                                                                    i25 = 2;
                                                                    vg7VarArr = new vg7[2];
                                                                    nrdVar = nrdVar2;
                                                                    i26 = 0;
                                                                    while (true) {
                                                                        int i34 = i25;
                                                                        if (i26 >= i25) {
                                                                        }
                                                                        th = th;
                                                                        r10 = 0;
                                                                        z = true;
                                                                        str3 = r10;
                                                                        mk4.g(th, z);
                                                                        str2 = str3;
                                                                        str = str2;
                                                                        an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                                                                        ord.B1(r27 == 0 ? G05 : G06, r10);
                                                                        i26 = r27 + 1;
                                                                        i25 = i34;
                                                                        vg7VarArr = r33;
                                                                    }
                                                                    vg7[] vg7VarArr2 = vg7VarArr;
                                                                    RectF rectF = new RectF();
                                                                    if (mrdVar != null) {
                                                                    }
                                                                    if (i22 != 0) {
                                                                    }
                                                                    if (!z2) {
                                                                    }
                                                                    paint.setColor(G0);
                                                                    canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                                    if (mutate != null) {
                                                                    }
                                                                    if (mutate2 != null) {
                                                                    }
                                                                    vg7VarArr2[1].setBounds(e38.q2, e38.s3, bitmap.getWidth() - 20, e38.e5);
                                                                    vg7VarArr2[1].o(0, 560, 522);
                                                                    vg7VarArr2[1].draw(canvas);
                                                                    vg7VarArr2[1].setBounds(e38.q2, 430, bitmap.getWidth() - 20, 522);
                                                                    vg7VarArr2[1].o(430, 560, 522);
                                                                    vg7VarArr2[1].draw(canvas);
                                                                    vg7VarArr2[0].setBounds(20, e38.t5, 399, 415);
                                                                    vg7VarArr2[0].o(e38.t5, 560, 522);
                                                                    vg7VarArr2[0].draw(canvas);
                                                                    paint.setColor(i33);
                                                                    canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                                                                    if (mutate3 != null) {
                                                                    }
                                                                    if (mutate4 != null) {
                                                                    }
                                                                    r10 = 0;
                                                                    r10 = 0;
                                                                    str2 = null;
                                                                    canvas.setBitmap(null);
                                                                    File file2 = new File(hk4.B(4), "-2147483648_" + pxa.p() + ".jpg");
                                                                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2));
                                                                    pxa.z();
                                                                    str = file2.getAbsolutePath();
                                                                    an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                                                                }
                                                            }
                                                            if (queryParameter.length() < 20 || !an.U1(queryParameter.charAt(13))) {
                                                                i19 = G03;
                                                                i12 = i20;
                                                            } else {
                                                                int parseInt2 = Integer.parseInt(queryParameter.substring(14, 20), 16) | (-16777216);
                                                                i19 = G03;
                                                                i12 = i20;
                                                                try {
                                                                    mrdVar.l = parseInt2;
                                                                    i4 = parseInt2;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    i4 = parseInt2;
                                                                    i20 = i12;
                                                                    i3 = i24;
                                                                    mk4.g(e, true);
                                                                    i21 = i20;
                                                                    i22 = i3;
                                                                    i23 = i4;
                                                                    int i322 = i18;
                                                                    mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                    ord.B1(G02, mutate);
                                                                    mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                    ord.B1(G02, mutate2);
                                                                    mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                    ord.B1(G04, mutate3);
                                                                    int i332 = i19;
                                                                    mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                    ord.B1(G04, mutate4);
                                                                    i25 = 2;
                                                                    vg7VarArr = new vg7[2];
                                                                    nrdVar = nrdVar2;
                                                                    i26 = 0;
                                                                    while (true) {
                                                                        int i342 = i25;
                                                                        if (i26 >= i25) {
                                                                        }
                                                                        th = th;
                                                                        r10 = 0;
                                                                        z = true;
                                                                        str3 = r10;
                                                                        mk4.g(th, z);
                                                                        str2 = str3;
                                                                        str = str2;
                                                                        an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                                                                        ord.B1(r27 == 0 ? G05 : G06, r10);
                                                                        i26 = r27 + 1;
                                                                        i25 = i342;
                                                                        vg7VarArr = r33;
                                                                    }
                                                                    vg7[] vg7VarArr22 = vg7VarArr;
                                                                    RectF rectF2 = new RectF();
                                                                    if (mrdVar != null) {
                                                                    }
                                                                    if (i22 != 0) {
                                                                    }
                                                                    if (!z2) {
                                                                    }
                                                                    paint.setColor(G0);
                                                                    canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                                    if (mutate != null) {
                                                                    }
                                                                    if (mutate2 != null) {
                                                                    }
                                                                    vg7VarArr22[1].setBounds(e38.q2, e38.s3, bitmap.getWidth() - 20, e38.e5);
                                                                    vg7VarArr22[1].o(0, 560, 522);
                                                                    vg7VarArr22[1].draw(canvas);
                                                                    vg7VarArr22[1].setBounds(e38.q2, 430, bitmap.getWidth() - 20, 522);
                                                                    vg7VarArr22[1].o(430, 560, 522);
                                                                    vg7VarArr22[1].draw(canvas);
                                                                    vg7VarArr22[0].setBounds(20, e38.t5, 399, 415);
                                                                    vg7VarArr22[0].o(e38.t5, 560, 522);
                                                                    vg7VarArr22[0].draw(canvas);
                                                                    paint.setColor(i332);
                                                                    canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                                                                    if (mutate3 != null) {
                                                                    }
                                                                    if (mutate4 != null) {
                                                                    }
                                                                    r10 = 0;
                                                                    r10 = 0;
                                                                    str2 = null;
                                                                    canvas.setBitmap(null);
                                                                    File file22 = new File(hk4.B(4), "-2147483648_" + pxa.p() + ".jpg");
                                                                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22));
                                                                    pxa.z();
                                                                    str = file22.getAbsolutePath();
                                                                    an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                                                                }
                                                            }
                                                            try {
                                                                if (queryParameter.length() == 27 && an.U1(queryParameter.charAt(20))) {
                                                                    int parseInt3 = Integer.parseInt(queryParameter.substring(21), 16) | (-16777216);
                                                                    try {
                                                                        mrdVar.m = parseInt3;
                                                                        i18 = parseInt3;
                                                                    } catch (Exception e4) {
                                                                        e = e4;
                                                                        i18 = parseInt3;
                                                                        i20 = i12;
                                                                        i3 = i24;
                                                                        mk4.g(e, true);
                                                                        i21 = i20;
                                                                        i22 = i3;
                                                                        i23 = i4;
                                                                        int i3222 = i18;
                                                                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                        ord.B1(G02, mutate);
                                                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                        ord.B1(G02, mutate2);
                                                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                        ord.B1(G04, mutate3);
                                                                        int i3322 = i19;
                                                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                        ord.B1(G04, mutate4);
                                                                        i25 = 2;
                                                                        vg7VarArr = new vg7[2];
                                                                        nrdVar = nrdVar2;
                                                                        i26 = 0;
                                                                        while (true) {
                                                                            int i3422 = i25;
                                                                            if (i26 >= i25) {
                                                                            }
                                                                            th = th;
                                                                            r10 = 0;
                                                                            z = true;
                                                                            str3 = r10;
                                                                            mk4.g(th, z);
                                                                            str2 = str3;
                                                                            str = str2;
                                                                            an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                                                                            ord.B1(r27 == 0 ? G05 : G06, r10);
                                                                            i26 = r27 + 1;
                                                                            i25 = i3422;
                                                                            vg7VarArr = r33;
                                                                        }
                                                                        vg7[] vg7VarArr222 = vg7VarArr;
                                                                        RectF rectF22 = new RectF();
                                                                        if (mrdVar != null) {
                                                                        }
                                                                        if (i22 != 0) {
                                                                        }
                                                                        if (!z2) {
                                                                        }
                                                                        paint.setColor(G0);
                                                                        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                                        if (mutate != null) {
                                                                        }
                                                                        if (mutate2 != null) {
                                                                        }
                                                                        vg7VarArr222[1].setBounds(e38.q2, e38.s3, bitmap.getWidth() - 20, e38.e5);
                                                                        vg7VarArr222[1].o(0, 560, 522);
                                                                        vg7VarArr222[1].draw(canvas);
                                                                        vg7VarArr222[1].setBounds(e38.q2, 430, bitmap.getWidth() - 20, 522);
                                                                        vg7VarArr222[1].o(430, 560, 522);
                                                                        vg7VarArr222[1].draw(canvas);
                                                                        vg7VarArr222[0].setBounds(20, e38.t5, 399, 415);
                                                                        vg7VarArr222[0].o(e38.t5, 560, 522);
                                                                        vg7VarArr222[0].draw(canvas);
                                                                        paint.setColor(i3322);
                                                                        canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                                                                        if (mutate3 != null) {
                                                                        }
                                                                        if (mutate4 != null) {
                                                                        }
                                                                        r10 = 0;
                                                                        r10 = 0;
                                                                        str2 = null;
                                                                        canvas.setBitmap(null);
                                                                        File file222 = new File(hk4.B(4), "-2147483648_" + pxa.p() + ".jpg");
                                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222));
                                                                        pxa.z();
                                                                        str = file222.getAbsolutePath();
                                                                        an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                                                                    }
                                                                }
                                                                i20 = i12;
                                                                i3 = i24;
                                                            } catch (Exception e5) {
                                                                e = e5;
                                                            }
                                                        } catch (Exception e6) {
                                                            e = e6;
                                                            i24 = parseInt;
                                                            i19 = G03;
                                                        }
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        i19 = G03;
                                                        i20 = i12;
                                                        mk4.g(e, true);
                                                        i21 = i20;
                                                        i22 = i3;
                                                        i23 = i4;
                                                        int i32222 = i18;
                                                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                        ord.B1(G02, mutate);
                                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                        ord.B1(G02, mutate2);
                                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                        ord.B1(G04, mutate3);
                                                        int i33222 = i19;
                                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                        ord.B1(G04, mutate4);
                                                        i25 = 2;
                                                        vg7VarArr = new vg7[2];
                                                        nrdVar = nrdVar2;
                                                        i26 = 0;
                                                        while (true) {
                                                            int i34222 = i25;
                                                            if (i26 >= i25) {
                                                            }
                                                            th = th;
                                                            r10 = 0;
                                                            z = true;
                                                            str3 = r10;
                                                            mk4.g(th, z);
                                                            str2 = str3;
                                                            str = str2;
                                                            an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                                                            ord.B1(r27 == 0 ? G05 : G06, r10);
                                                            i26 = r27 + 1;
                                                            i25 = i34222;
                                                            vg7VarArr = r33;
                                                        }
                                                        vg7[] vg7VarArr2222 = vg7VarArr;
                                                        RectF rectF222 = new RectF();
                                                        if (mrdVar != null) {
                                                        }
                                                        if (i22 != 0) {
                                                        }
                                                        if (!z2) {
                                                        }
                                                        paint.setColor(G0);
                                                        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                        if (mutate != null) {
                                                        }
                                                        if (mutate2 != null) {
                                                        }
                                                        vg7VarArr2222[1].setBounds(e38.q2, e38.s3, bitmap.getWidth() - 20, e38.e5);
                                                        vg7VarArr2222[1].o(0, 560, 522);
                                                        vg7VarArr2222[1].draw(canvas);
                                                        vg7VarArr2222[1].setBounds(e38.q2, 430, bitmap.getWidth() - 20, 522);
                                                        vg7VarArr2222[1].o(430, 560, 522);
                                                        vg7VarArr2222[1].draw(canvas);
                                                        vg7VarArr2222[0].setBounds(20, e38.t5, 399, 415);
                                                        vg7VarArr2222[0].o(e38.t5, 560, 522);
                                                        vg7VarArr2222[0].draw(canvas);
                                                        paint.setColor(i33222);
                                                        canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                                                        if (mutate3 != null) {
                                                        }
                                                        if (mutate4 != null) {
                                                        }
                                                        r10 = 0;
                                                        r10 = 0;
                                                        str2 = null;
                                                        canvas.setBitmap(null);
                                                        File file2222 = new File(hk4.B(4), "-2147483648_" + pxa.p() + ".jpg");
                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222));
                                                        pxa.z();
                                                        str = file2222.getAbsolutePath();
                                                        an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                                                    }
                                                    i21 = i20;
                                                    i22 = i3;
                                                    i23 = i4;
                                                }
                                            }
                                            i18 = i17;
                                            strArr2 = strArr;
                                            i19 = G03;
                                            i20 = i12;
                                            i21 = i20;
                                            i22 = i3;
                                            i23 = i4;
                                        }
                                        int i322222 = i18;
                                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                        ord.B1(G02, mutate);
                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                        ord.B1(G02, mutate2);
                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                        ord.B1(G04, mutate3);
                                        int i332222 = i19;
                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                        ord.B1(G04, mutate4);
                                        i25 = 2;
                                        vg7VarArr = new vg7[2];
                                        nrdVar = nrdVar2;
                                        i26 = 0;
                                        while (true) {
                                            int i342222 = i25;
                                            if (i26 >= i25) {
                                                break;
                                            }
                                            try {
                                                vg7[] vg7VarArr3 = vg7VarArr;
                                                int i35 = i26;
                                                crd crdVar = new crd(i26 == 1, T0, (byte) 0);
                                                vg7VarArr3[i35] = crdVar;
                                                ord.B1(i35 == 0 ? G05 : G06, crdVar);
                                                i26 = i35 + 1;
                                                i25 = i342222;
                                                vg7VarArr = vg7VarArr3;
                                            } catch (Throwable th5) {
                                                th = th5;
                                            }
                                            th = th5;
                                            r10 = 0;
                                            z = true;
                                            str3 = r10;
                                            mk4.g(th, z);
                                            str2 = str3;
                                            str = str2;
                                            an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                                        }
                                        vg7[] vg7VarArr22222 = vg7VarArr;
                                        RectF rectF2222 = new RectF();
                                        r10 = (mrdVar != null || TextUtils.isEmpty(mrdVar.o) || (d = t2f.d(mrdVar.o)) == null) ? 0 : d.a;
                                        if (i22 != 0) {
                                            if (i21 == 0 && r10 == 0) {
                                                colorDrawable = new ColorDrawable(i22);
                                            } else {
                                                T0.get(ord.Ce, -1);
                                                ?? zu7Var = new zu7(false, i22, i21, i23, i322222);
                                                colorDrawable = zu7Var;
                                                if (r10 != 0) {
                                                    zu7Var.v((int) (mrdVar.p * 100.0f), r10);
                                                    zu7Var.w(zu7Var.f());
                                                    colorDrawable = zu7Var;
                                                }
                                            }
                                            colorDrawable.setBounds(0, e38.E1, a.getWidth(), a.getHeight() - e38.E1);
                                            colorDrawable.draw(canvas);
                                            i27 = 120;
                                            bitmap = a;
                                            z2 = true;
                                        } else {
                                            if (i >= 0 || !TextUtils.isEmpty(strArr2[0])) {
                                                try {
                                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                                    options.inJustDecodeBounds = true;
                                                    if (TextUtils.isEmpty(strArr2[0])) {
                                                        fileInputStream = new FileInputStream(str4);
                                                        try {
                                                            r10 = fileInputStream.getChannel();
                                                            i27 = 120;
                                                            bitmap = a;
                                                            try {
                                                                r10.position(i);
                                                                BitmapFactory.decodeStream(fileInputStream, null, options);
                                                                file = null;
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                z = true;
                                                                try {
                                                                    try {
                                                                        mk4.g(th, true);
                                                                        if (fileInputStream != null) {
                                                                            try {
                                                                                fileInputStream.close();
                                                                            } catch (Exception e8) {
                                                                                mk4.g(e8, true);
                                                                            } catch (Throwable th7) {
                                                                                th = th7;
                                                                                str3 = null;
                                                                            }
                                                                        }
                                                                        z2 = false;
                                                                        if (!z2) {
                                                                        }
                                                                        paint.setColor(G0);
                                                                        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                                        if (mutate != null) {
                                                                        }
                                                                        if (mutate2 != null) {
                                                                        }
                                                                        vg7VarArr22222[1].setBounds(e38.q2, e38.s3, bitmap.getWidth() - 20, e38.e5);
                                                                        vg7VarArr22222[1].o(0, 560, 522);
                                                                        vg7VarArr22222[1].draw(canvas);
                                                                        vg7VarArr22222[1].setBounds(e38.q2, 430, bitmap.getWidth() - 20, 522);
                                                                        vg7VarArr22222[1].o(430, 560, 522);
                                                                        vg7VarArr22222[1].draw(canvas);
                                                                        vg7VarArr22222[0].setBounds(20, e38.t5, 399, 415);
                                                                        vg7VarArr22222[0].o(e38.t5, 560, 522);
                                                                        vg7VarArr22222[0].draw(canvas);
                                                                        paint.setColor(i332222);
                                                                        canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                                                                        if (mutate3 != null) {
                                                                        }
                                                                        if (mutate4 != null) {
                                                                        }
                                                                        r10 = 0;
                                                                        r10 = 0;
                                                                        str2 = null;
                                                                        canvas.setBitmap(null);
                                                                        File file22222 = new File(hk4.B(4), "-2147483648_" + pxa.p() + ".jpg");
                                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222));
                                                                        pxa.z();
                                                                        str = file22222.getAbsolutePath();
                                                                    } finally {
                                                                    }
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                }
                                                                an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                                                            }
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                            i27 = 120;
                                                            bitmap = a;
                                                            z = true;
                                                            mk4.g(th, true);
                                                            if (fileInputStream != null) {
                                                            }
                                                            z2 = false;
                                                            if (!z2) {
                                                            }
                                                            paint.setColor(G0);
                                                            canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                            if (mutate != null) {
                                                            }
                                                            if (mutate2 != null) {
                                                            }
                                                            vg7VarArr22222[1].setBounds(e38.q2, e38.s3, bitmap.getWidth() - 20, e38.e5);
                                                            vg7VarArr22222[1].o(0, 560, 522);
                                                            vg7VarArr22222[1].draw(canvas);
                                                            vg7VarArr22222[1].setBounds(e38.q2, 430, bitmap.getWidth() - 20, 522);
                                                            vg7VarArr22222[1].o(430, 560, 522);
                                                            vg7VarArr22222[1].draw(canvas);
                                                            vg7VarArr22222[0].setBounds(20, e38.t5, 399, 415);
                                                            vg7VarArr22222[0].o(e38.t5, 560, 522);
                                                            vg7VarArr22222[0].draw(canvas);
                                                            paint.setColor(i332222);
                                                            canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                                                            if (mutate3 != null) {
                                                            }
                                                            if (mutate4 != null) {
                                                            }
                                                            r10 = 0;
                                                            r10 = 0;
                                                            str2 = null;
                                                            canvas.setBitmap(null);
                                                            File file222222 = new File(hk4.B(4), "-2147483648_" + pxa.p() + ".jpg");
                                                            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222222));
                                                            pxa.z();
                                                            str = file222222.getAbsolutePath();
                                                            an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                                                        }
                                                    } else {
                                                        File d2 = l2f.d(strArr2[0]);
                                                        BitmapFactory.decodeFile(d2.getAbsolutePath(), options);
                                                        file = d2;
                                                        i27 = 120;
                                                        bitmap = a;
                                                        fileInputStream = null;
                                                    }
                                                    int i36 = options.outWidth;
                                                    if (i36 > 0 && (i28 = options.outHeight) > 0) {
                                                        float min = Math.min(i36 / 560.0f, i28 / 560.0f);
                                                        options.inSampleSize = 1;
                                                        if (min > 1.0f) {
                                                            do {
                                                                i29 = options.inSampleSize << 1;
                                                                options.inSampleSize = i29;
                                                            } while (i29 < min);
                                                        }
                                                        options.inJustDecodeBounds = false;
                                                        if (file != null) {
                                                            decodeStream = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                                                        } else {
                                                            fileInputStream.getChannel().position(i);
                                                            decodeStream = BitmapFactory.decodeStream(fileInputStream, null, options);
                                                        }
                                                        if (decodeStream != null) {
                                                            Paint paint2 = new Paint();
                                                            paint2.setFilterBitmap(true);
                                                            float min2 = Math.min(decodeStream.getWidth() / 560.0f, decodeStream.getHeight() / 560.0f);
                                                            rectF2222.set(0.0f, 0.0f, decodeStream.getWidth() / min2, decodeStream.getHeight() / min2);
                                                            rectF2222.offset((bitmap.getWidth() - rectF2222.width()) / 2.0f, (bitmap.getHeight() - rectF2222.height()) / 2.0f);
                                                            r10 = 0;
                                                            canvas.drawBitmap(decodeStream, (Rect) null, rectF2222, paint2);
                                                            z2 = true;
                                                            if (fileInputStream != null) {
                                                                try {
                                                                    fileInputStream.close();
                                                                } catch (Exception e9) {
                                                                    mk4.g(e9, true);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    z2 = false;
                                                    if (fileInputStream != null) {
                                                    }
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    i27 = 120;
                                                    bitmap = a;
                                                    fileInputStream = null;
                                                }
                                            } else {
                                                i27 = 120;
                                                bitmap = a;
                                            }
                                            z2 = false;
                                        }
                                        if (!z2) {
                                            zu7 P = ord.P(bitmap.getWidth(), bitmap.getHeight() - 120);
                                            P.setBounds(0, i27, bitmap.getWidth(), bitmap.getHeight() - 120);
                                            P.draw(canvas);
                                        }
                                        paint.setColor(G0);
                                        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                        if (mutate != null) {
                                            int intrinsicHeight = (120 - mutate.getIntrinsicHeight()) / 2;
                                            mutate.setBounds(13, intrinsicHeight, mutate.getIntrinsicWidth() + 13, mutate.getIntrinsicHeight() + intrinsicHeight);
                                            mutate.draw(canvas);
                                        }
                                        if (mutate2 != null) {
                                            int width = (bitmap.getWidth() - mutate2.getIntrinsicWidth()) - 10;
                                            int intrinsicHeight2 = (120 - mutate2.getIntrinsicHeight()) / 2;
                                            mutate2.setBounds(width, intrinsicHeight2, mutate2.getIntrinsicWidth() + width, mutate2.getIntrinsicHeight() + intrinsicHeight2);
                                            mutate2.draw(canvas);
                                        }
                                        vg7VarArr22222[1].setBounds(e38.q2, e38.s3, bitmap.getWidth() - 20, e38.e5);
                                        vg7VarArr22222[1].o(0, 560, 522);
                                        vg7VarArr22222[1].draw(canvas);
                                        vg7VarArr22222[1].setBounds(e38.q2, 430, bitmap.getWidth() - 20, 522);
                                        vg7VarArr22222[1].o(430, 560, 522);
                                        vg7VarArr22222[1].draw(canvas);
                                        vg7VarArr22222[0].setBounds(20, e38.t5, 399, 415);
                                        vg7VarArr22222[0].o(e38.t5, 560, 522);
                                        vg7VarArr22222[0].draw(canvas);
                                        paint.setColor(i332222);
                                        canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                                        if (mutate3 != null) {
                                            int height = (bitmap.getHeight() - 120) + ((120 - mutate3.getIntrinsicHeight()) / 2);
                                            mutate3.setBounds(22, height, mutate3.getIntrinsicWidth() + 22, mutate3.getIntrinsicHeight() + height);
                                            mutate3.draw(canvas);
                                        }
                                        if (mutate4 != null) {
                                            int width2 = (bitmap.getWidth() - mutate4.getIntrinsicWidth()) - 22;
                                            int height2 = (bitmap.getHeight() - 120) + ((120 - mutate4.getIntrinsicHeight()) / 2);
                                            mutate4.setBounds(width2, height2, mutate4.getIntrinsicWidth() + width2, mutate4.getIntrinsicHeight() + height2);
                                            mutate4.draw(canvas);
                                        }
                                        r10 = 0;
                                        r10 = 0;
                                        str2 = null;
                                        canvas.setBitmap(null);
                                        File file2222222 = new File(hk4.B(4), "-2147483648_" + pxa.p() + ".jpg");
                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222222));
                                        pxa.z();
                                        str = file2222222.getAbsolutePath();
                                        an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                                    }
                                }
                                if (i16 != 0) {
                                    i5 = i16;
                                }
                                i17 = i5;
                                if (TextUtils.isEmpty(strArr[i6])) {
                                }
                                int i3222222 = i18;
                                mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                ord.B1(G02, mutate);
                                mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                ord.B1(G02, mutate2);
                                mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                ord.B1(G04, mutate3);
                                int i3322222 = i19;
                                mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                ord.B1(G04, mutate4);
                                i25 = 2;
                                vg7VarArr = new vg7[2];
                                nrdVar = nrdVar2;
                                i26 = 0;
                                while (true) {
                                    int i3422222 = i25;
                                    if (i26 >= i25) {
                                    }
                                    th = th5;
                                    r10 = 0;
                                    z = true;
                                    str3 = r10;
                                    mk4.g(th, z);
                                    str2 = str3;
                                    str = str2;
                                    an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                                    ord.B1(i35 == 0 ? G05 : G06, crdVar);
                                    i26 = i35 + 1;
                                    i25 = i3422222;
                                    vg7VarArr = vg7VarArr3;
                                }
                                vg7[] vg7VarArr222222 = vg7VarArr;
                                RectF rectF22222 = new RectF();
                                if (mrdVar != null) {
                                }
                                if (i22 != 0) {
                                }
                                if (!z2) {
                                }
                                paint.setColor(G0);
                                canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                if (mutate != null) {
                                }
                                if (mutate2 != null) {
                                }
                                vg7VarArr222222[1].setBounds(e38.q2, e38.s3, bitmap.getWidth() - 20, e38.e5);
                                vg7VarArr222222[1].o(0, 560, 522);
                                vg7VarArr222222[1].draw(canvas);
                                vg7VarArr222222[1].setBounds(e38.q2, 430, bitmap.getWidth() - 20, 522);
                                vg7VarArr222222[1].o(430, 560, 522);
                                vg7VarArr222222[1].draw(canvas);
                                vg7VarArr222222[0].setBounds(20, e38.t5, 399, 415);
                                vg7VarArr222222[0].o(e38.t5, 560, 522);
                                vg7VarArr222222[0].draw(canvas);
                                paint.setColor(i3322222);
                                canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                                if (mutate3 != null) {
                                }
                                if (mutate4 != null) {
                                }
                                r10 = 0;
                                r10 = 0;
                                str2 = null;
                                canvas.setBitmap(null);
                                File file22222222 = new File(hk4.B(4), "-2147483648_" + pxa.p() + ".jpg");
                                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222222));
                                pxa.z();
                                str = file22222222.getAbsolutePath();
                                an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                            }
                        }
                        if (i14 != 0) {
                            i4 = i14;
                        }
                        if (mrdVar == null) {
                        }
                        if (i15 == 0) {
                        }
                        i16 = i15;
                        if (i16 != 0) {
                        }
                        i17 = i5;
                        if (TextUtils.isEmpty(strArr[i6])) {
                        }
                        int i32222222 = i18;
                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                        ord.B1(G02, mutate);
                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                        ord.B1(G02, mutate2);
                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                        ord.B1(G04, mutate3);
                        int i33222222 = i19;
                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                        ord.B1(G04, mutate4);
                        i25 = 2;
                        vg7VarArr = new vg7[2];
                        nrdVar = nrdVar2;
                        i26 = 0;
                        while (true) {
                            int i34222222 = i25;
                            if (i26 >= i25) {
                            }
                            th = th5;
                            r10 = 0;
                            z = true;
                            str3 = r10;
                            mk4.g(th, z);
                            str2 = str3;
                            str = str2;
                            an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                            ord.B1(i35 == 0 ? G05 : G06, crdVar);
                            i26 = i35 + 1;
                            i25 = i34222222;
                            vg7VarArr = vg7VarArr3;
                        }
                        vg7[] vg7VarArr2222222 = vg7VarArr;
                        RectF rectF222222 = new RectF();
                        if (mrdVar != null) {
                        }
                        if (i22 != 0) {
                        }
                        if (!z2) {
                        }
                        paint.setColor(G0);
                        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                        if (mutate != null) {
                        }
                        if (mutate2 != null) {
                        }
                        vg7VarArr2222222[1].setBounds(e38.q2, e38.s3, bitmap.getWidth() - 20, e38.e5);
                        vg7VarArr2222222[1].o(0, 560, 522);
                        vg7VarArr2222222[1].draw(canvas);
                        vg7VarArr2222222[1].setBounds(e38.q2, 430, bitmap.getWidth() - 20, 522);
                        vg7VarArr2222222[1].o(430, 560, 522);
                        vg7VarArr2222222[1].draw(canvas);
                        vg7VarArr2222222[0].setBounds(20, e38.t5, 399, 415);
                        vg7VarArr2222222[0].o(e38.t5, 560, 522);
                        vg7VarArr2222222[0].draw(canvas);
                        paint.setColor(i33222222);
                        canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                        if (mutate3 != null) {
                        }
                        if (mutate4 != null) {
                        }
                        r10 = 0;
                        r10 = 0;
                        str2 = null;
                        canvas.setBitmap(null);
                        File file222222222 = new File(hk4.B(4), "-2147483648_" + pxa.p() + ".jpg");
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222222222));
                        pxa.z();
                        str = file222222222.getAbsolutePath();
                        an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                    }
                }
                i11 = i10 == 0 ? i10 : i2;
                if (mrdVar != null) {
                }
                if (i13 == 0) {
                }
                i14 = i13;
                if (i14 != 0) {
                }
                if (mrdVar == null) {
                }
                if (i15 == 0) {
                }
                i16 = i15;
                if (i16 != 0) {
                }
                i17 = i5;
                if (TextUtils.isEmpty(strArr[i6])) {
                }
                int i322222222 = i18;
                mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                ord.B1(G02, mutate);
                mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                ord.B1(G02, mutate2);
                mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                ord.B1(G04, mutate3);
                int i332222222 = i19;
                mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                ord.B1(G04, mutate4);
                i25 = 2;
                vg7VarArr = new vg7[2];
                nrdVar = nrdVar2;
                i26 = 0;
                while (true) {
                    int i342222222 = i25;
                    if (i26 >= i25) {
                    }
                    th = th5;
                    r10 = 0;
                    z = true;
                    str3 = r10;
                    mk4.g(th, z);
                    str2 = str3;
                    str = str2;
                    an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
                    ord.B1(i35 == 0 ? G05 : G06, crdVar);
                    i26 = i35 + 1;
                    i25 = i342222222;
                    vg7VarArr = vg7VarArr3;
                }
                vg7[] vg7VarArr22222222 = vg7VarArr;
                RectF rectF2222222 = new RectF();
                if (mrdVar != null) {
                }
                if (i22 != 0) {
                }
                if (!z2) {
                }
                paint.setColor(G0);
                canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                if (mutate != null) {
                }
                if (mutate2 != null) {
                }
                vg7VarArr22222222[1].setBounds(e38.q2, e38.s3, bitmap.getWidth() - 20, e38.e5);
                vg7VarArr22222222[1].o(0, 560, 522);
                vg7VarArr22222222[1].draw(canvas);
                vg7VarArr22222222[1].setBounds(e38.q2, 430, bitmap.getWidth() - 20, 522);
                vg7VarArr22222222[1].o(430, 560, 522);
                vg7VarArr22222222[1].draw(canvas);
                vg7VarArr22222222[0].setBounds(20, e38.t5, 399, 415);
                vg7VarArr22222222[0].o(e38.t5, 560, 522);
                vg7VarArr22222222[0].draw(canvas);
                paint.setColor(i332222222);
                canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                if (mutate3 != null) {
                }
                if (mutate4 != null) {
                }
                r10 = 0;
                r10 = 0;
                str2 = null;
                canvas.setBitmap(null);
                File file2222222222 = new File(hk4.B(4), "-2147483648_" + pxa.p() + ".jpg");
                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222222222));
                pxa.z();
                str = file2222222222.getAbsolutePath();
                an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
            }
        }
        if (i8 != 0) {
            i3 = i8;
        }
        if (mrdVar == null) {
        }
        if (i9 == 0) {
        }
        i10 = i9;
        if (i10 == 0) {
        }
        if (mrdVar != null) {
        }
        if (i13 == 0) {
        }
        i14 = i13;
        if (i14 != 0) {
        }
        if (mrdVar == null) {
        }
        if (i15 == 0) {
        }
        i16 = i15;
        if (i16 != 0) {
        }
        i17 = i5;
        if (TextUtils.isEmpty(strArr[i6])) {
        }
        int i3222222222 = i18;
        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
        ord.B1(G02, mutate);
        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
        ord.B1(G02, mutate2);
        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
        ord.B1(G04, mutate3);
        int i3322222222 = i19;
        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
        ord.B1(G04, mutate4);
        i25 = 2;
        vg7VarArr = new vg7[2];
        nrdVar = nrdVar2;
        i26 = 0;
        while (true) {
            int i3422222222 = i25;
            if (i26 >= i25) {
            }
            th = th5;
            r10 = 0;
            z = true;
            str3 = r10;
            mk4.g(th, z);
            str2 = str3;
            str = str2;
            an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
            ord.B1(i35 == 0 ? G05 : G06, crdVar);
            i26 = i35 + 1;
            i25 = i3422222222;
            vg7VarArr = vg7VarArr3;
        }
        vg7[] vg7VarArr222222222 = vg7VarArr;
        RectF rectF22222222 = new RectF();
        if (mrdVar != null) {
        }
        if (i22 != 0) {
        }
        if (!z2) {
        }
        paint.setColor(G0);
        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
        if (mutate != null) {
        }
        if (mutate2 != null) {
        }
        vg7VarArr222222222[1].setBounds(e38.q2, e38.s3, bitmap.getWidth() - 20, e38.e5);
        vg7VarArr222222222[1].o(0, 560, 522);
        vg7VarArr222222222[1].draw(canvas);
        vg7VarArr222222222[1].setBounds(e38.q2, 430, bitmap.getWidth() - 20, 522);
        vg7VarArr222222222[1].o(430, 560, 522);
        vg7VarArr222222222[1].draw(canvas);
        vg7VarArr222222222[0].setBounds(20, e38.t5, 399, 415);
        vg7VarArr222222222[0].o(e38.t5, 560, 522);
        vg7VarArr222222222[0].draw(canvas);
        paint.setColor(i3322222222);
        canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
        if (mutate3 != null) {
        }
        if (mutate4 != null) {
        }
        r10 = 0;
        r10 = 0;
        str2 = null;
        canvas.setBitmap(null);
        File file22222222222 = new File(hk4.B(4), "-2147483648_" + pxa.p() + ".jpg");
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222222222));
        pxa.z();
        str = file22222222222.getAbsolutePath();
        an.h3(new j75((Object) kq7Var, (Object) str, (Object) str4, (Object) mrdVar, (Object) nrdVar, (byte) 24));
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x001b, code lost:
    
        if (r6.length < 16) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        SQLitePreparedStatement sQLitePreparedStatement;
        int length;
        SQLitePreparedStatement executeFast;
        at7 at7Var = (at7) this.b;
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        TLRPC.TL_dialog tL_dialog = (TLRPC.TL_dialog) this.e;
        boolean z = true;
        try {
            try {
                byte[] bArr = encryptedChat.key_hash;
                if (bArr != null) {
                    try {
                    } catch (Exception e) {
                        e = e;
                        sQLitePreparedStatement = null;
                        try {
                            at7Var.p(e, z);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            throw th;
                        }
                    }
                }
                byte[] bArr2 = encryptedChat.auth_key;
                if (bArr2 != null) {
                    Typeface typeface = an.a;
                    byte[] bArr3 = new byte[16];
                    System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                    encryptedChat.key_hash = bArr3;
                }
                SQLitePreparedStatement executeFast2 = at7Var.b.executeFast("REPLACE INTO enc_chats VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                try {
                    try {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(encryptedChat.getObjectSize());
                        byte[] bArr4 = encryptedChat.a_or_b;
                        if (bArr4 != null) {
                            try {
                                length = bArr4.length;
                            } catch (Exception e2) {
                                e = e2;
                                sQLitePreparedStatement = executeFast2;
                                at7Var.p(e, z);
                                if (sQLitePreparedStatement != null) {
                                }
                            }
                        } else {
                            length = 1;
                        }
                        NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(length);
                        byte[] bArr5 = encryptedChat.auth_key;
                        NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(bArr5 != null ? bArr5.length : 1);
                        byte[] bArr6 = encryptedChat.future_auth_key;
                        NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(bArr6 != null ? bArr6.length : 1);
                        byte[] bArr7 = encryptedChat.key_hash;
                        NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(bArr7 != null ? bArr7.length : 1);
                        encryptedChat.serializeToStream(nativeByteBuffer);
                        executeFast2.bindInteger(1, encryptedChat.id);
                        executeFast2.bindLong(2, user.id);
                        executeFast2.bindString(3, at7.M(user));
                        executeFast2.bindByteBuffer(4, nativeByteBuffer);
                        byte[] bArr8 = encryptedChat.a_or_b;
                        if (bArr8 != null) {
                            nativeByteBuffer2.writeBytes(bArr8);
                        }
                        byte[] bArr9 = encryptedChat.auth_key;
                        if (bArr9 != null) {
                            nativeByteBuffer3.writeBytes(bArr9);
                        }
                        byte[] bArr10 = encryptedChat.future_auth_key;
                        if (bArr10 != null) {
                            nativeByteBuffer4.writeBytes(bArr10);
                        }
                        byte[] bArr11 = encryptedChat.key_hash;
                        if (bArr11 != null) {
                            nativeByteBuffer5.writeBytes(bArr11);
                        }
                        executeFast2.bindByteBuffer(5, nativeByteBuffer2);
                        executeFast2.bindByteBuffer(6, nativeByteBuffer3);
                        executeFast2.bindInteger(7, encryptedChat.ttl);
                        executeFast2.bindInteger(8, encryptedChat.layer);
                        executeFast2.bindInteger(9, encryptedChat.seq_in);
                        executeFast2.bindInteger(10, encryptedChat.seq_out);
                        executeFast2.bindInteger(11, (encryptedChat.key_use_count_in << 16) | encryptedChat.key_use_count_out);
                        executeFast2.bindLong(12, encryptedChat.exchange_id);
                        executeFast2.bindInteger(13, encryptedChat.key_create_date);
                        executeFast2.bindLong(14, encryptedChat.future_key_fingerprint);
                        executeFast2.bindByteBuffer(15, nativeByteBuffer4);
                        executeFast2.bindByteBuffer(16, nativeByteBuffer5);
                        executeFast2.bindInteger(17, encryptedChat.in_seq_no);
                        executeFast2.bindLong(18, encryptedChat.admin_id);
                        executeFast2.bindInteger(19, encryptedChat.mtproto_seq);
                        executeFast2.step();
                        executeFast2.dispose();
                        nativeByteBuffer.reuse();
                        nativeByteBuffer2.reuse();
                        nativeByteBuffer3.reuse();
                        nativeByteBuffer4.reuse();
                        nativeByteBuffer5.reuse();
                        executeFast = at7Var.b.executeFast("REPLACE INTO dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    } catch (Throwable th2) {
                        th = th2;
                        sQLitePreparedStatement = executeFast2;
                    }
                } catch (Exception e3) {
                    e = e3;
                    sQLitePreparedStatement = executeFast2;
                }
            } catch (Exception e4) {
                e = e4;
                z = true;
            }
        } catch (Throwable th3) {
            th = th3;
            sQLitePreparedStatement = null;
        }
        try {
            executeFast.bindLong(1, tL_dialog.id);
            executeFast.bindInteger(2, tL_dialog.last_message_date);
            executeFast.bindInteger(3, tL_dialog.unread_count);
            executeFast.bindInteger(4, tL_dialog.top_message);
            executeFast.bindInteger(5, tL_dialog.read_inbox_max_id);
            executeFast.bindInteger(6, tL_dialog.read_outbox_max_id);
            executeFast.bindInteger(7, 0);
            executeFast.bindInteger(8, tL_dialog.unread_mentions_count);
            executeFast.bindInteger(9, tL_dialog.pts);
            executeFast.bindInteger(10, 0);
            executeFast.bindInteger(11, tL_dialog.pinnedNum);
            executeFast.bindInteger(12, tL_dialog.flags);
            executeFast.bindInteger(13, tL_dialog.folder_id);
            executeFast.bindNull(14);
            executeFast.bindInteger(15, tL_dialog.unread_reactions_count);
            executeFast.bindInteger(16, 0);
            executeFast.bindInteger(17, tL_dialog.ttl_period);
            executeFast.bindInteger(18, tL_dialog.unread_poll_votes_count);
            executeFast.step();
            executeFast.dispose();
        } catch (Exception e5) {
            e = e5;
            sQLitePreparedStatement = executeFast;
            z = true;
            at7Var.p(e, z);
            if (sQLitePreparedStatement != null) {
            }
        } catch (Throwable th4) {
            th = th4;
            sQLitePreparedStatement = executeFast;
            if (sQLitePreparedStatement != null) {
            }
            throw th;
        }
    }

    private final void c() {
        an8 an8Var = (an8) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        qhe qheVar = (qhe) this.e;
        fn8 fn8Var = an8Var.x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            kq7.w1(fn8Var.g2).q4(tL_stories_stories.users, false);
            kq7.w1(fn8Var.g2).j4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    qheVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        qheVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        t17 t17Var = (t17) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        if (t17Var.g != null) {
            try {
                new File(t17Var.g).delete();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        t17Var.d = -1L;
        t17Var.g = str;
        t17Var.e = null;
        t17Var.f = null;
        photoViewer.s5.b.setLoading(false);
        yt8 yt8Var = photoViewer.d;
        if (yt8Var != null) {
            yt8Var.X(photoViewer.R4);
        }
        fs8 fs8Var = photoViewer.k1;
        if (fs8Var != null) {
            fs8Var.setImage(bitmap);
        }
        photoViewer.p2(0);
        CheckBox checkBox = photoViewer.R0;
        if (checkBox.y) {
            return;
        }
        checkBox.callOnClick();
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        t17 t17Var = (t17) this.c;
        t17 t17Var2 = (t17) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        Bitmap decodeFile = BitmapFactory.decodeFile(t17Var.I);
        if (decodeFile == null) {
            an.h3(new qq8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(t17Var2.I, iArr, 0L);
        int max = Math.max(iArr[1], t17Var2.F);
        int max2 = Math.max(iArr[2], t17Var2.G);
        if ((iArr[8] / 90) % 2 == 1) {
            max2 = max;
            max = max2;
        }
        float f = max;
        float f2 = max2;
        float max3 = Math.max(decodeFile.getWidth() / f, decodeFile.getHeight() / f2);
        int i = (int) (f * max3);
        int i2 = (int) (f2 * max3);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, config);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        canvas.translate(createBitmap.getWidth() / 2, createBitmap.getHeight() / 2);
        float max4 = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
        canvas.scale(max4, max4);
        canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2, (-decodeFile.getHeight()) / 2, paint);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
            createBitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            fileOutputStream.close();
            Bitmap createBitmap2 = Bitmap.createBitmap(an.M(26.0f), an.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            an.h3(new qb7(photoViewer, t17Var2, str, createBitmap2, (byte) 20));
        } catch (Exception e) {
            mk4.g(e, true);
            an.h3(new qq8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        kr8 kr8Var = (kr8) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        ImageView imageView = photoViewer.A3;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
            photoViewer.A3.setVisibility(0);
            SurfaceView surfaceView = photoViewer.G2;
            if (surfaceView != null) {
                surfaceView.setVisibility(4);
            }
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            kr8Var.run();
        }
    }

    private final void g() {
        yr8 yr8Var = (yr8) this.b;
        TLObject tLObject = (TLObject) this.c;
        mfe mfeVar = (mfe) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = yr8Var.b;
        if (tLObject instanceof lpc) {
            lpc lpcVar = (lpc) tLObject;
            int i = photoViewer.X;
            ArrayList arrayList = photoViewer.h7;
            kq7.w1(i).q4(lpcVar.users, false);
            TLRPC.User b2 = kq7.w1(photoViewer.X).b2(Long.valueOf(mfeVar.n));
            if (lpcVar.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, lpcVar.photo);
                }
                if (b2 != null) {
                    b2.photo.photo_id = lpcVar.photo.id;
                    mfeVar.v(b2);
                    mfeVar.u(true);
                }
            }
        }
    }

    private final void h() {
        n39 n39Var = (n39) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        urb urbVar = (urb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        po0 po0Var = n39Var.K;
        Bitmap bitmap = n39Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            n39Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        n39Var.a = bitmap2;
        if (urbVar != null && !urbVar.c && urbVar.K && bitmap2 != null) {
            urbVar.k0 = bitmap2.getWidth();
            urbVar.l0 = n39Var.a.getHeight();
            urbVar.z();
        }
        if (zArr[0] && urbVar != null && po0Var != null && n39Var.a != null) {
            po0Var.e();
            po0Var.f(urbVar.b(0.2f, n39Var.a), false);
            utb utbVar = n39Var.w;
            if (utbVar != null) {
                utbVar.run();
            }
        }
        n39Var.r();
        n39Var.invalidate();
    }

    private final void i() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        df dfVar = (df) this.c;
        TLObject tLObject = (TLObject) this.d;
        fuc fucVar = (fuc) this.e;
        privacySettingsActivity.getClass();
        try {
            dfVar.dismiss();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            privacySettingsActivity.U = true;
            privacySettingsActivity.getContactsController().L = fucVar.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    private final void j() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        RectF rectF = ProfileActivity.o7;
        profileActivity.X2(tL_error, tLObject, str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:202:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:250:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x08c4  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x08cf  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x08e4  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x08fa  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0944  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0959  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0a31  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0a34  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x096f  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x090b  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0917  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0930  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x092b  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0913  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x08fd  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x08d2  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x08c7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        Bundle bundle;
        t06 t06Var;
        Bundle bundle2;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        Bundle bundle3;
        CharSequence charSequence;
        char c;
        CharSequence charSequence2;
        int i;
        fv6 fv6Var;
        ArrayList arrayList3;
        int i2;
        q57 q57Var;
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z3;
        int i3;
        SQLitePreparedStatement sQLitePreparedStatement2;
        boolean z4;
        TLRPC.User user;
        TLRPC.Chat O0;
        String str;
        String M0;
        int i4;
        String str2;
        String a0;
        q51 I;
        sj8 sj8Var;
        sj8 sj8Var2;
        urb urbVar;
        File file;
        ArrayList arrayList4;
        TL_stories.StoryItem storyItem;
        int i5;
        dwb dwbVar;
        byte b = 4;
        String str3 = "";
        long j = 0;
        int i6 = 0;
        switch (this.a) {
            case 0:
                Bitmap bitmap2 = null;
                s90 s90Var = (s90) this.b;
                AtomicInteger atomicInteger = (AtomicInteger) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                if (atomicInteger.incrementAndGet() == arrayList5.size()) {
                    ArrayList arrayList7 = new ArrayList();
                    int i7 = 0;
                    while (i7 < arrayList6.size()) {
                        xk6 xk6Var = (xk6) arrayList6.get(i7);
                        if (xk6Var != null) {
                            try {
                                bitmap = (Bitmap) kvg.a(xk6Var);
                            } catch (CancellationException | ExecutionException e) {
                                rmf.c("MediaSessionLegacyStub", "Failed to get bitmap", e);
                            }
                            l67 l67Var = (l67) arrayList5.get(i7);
                            int i8 = kf6.a;
                            String str4 = !l67Var.a.equals("") ? bitmap2 : l67Var.a;
                            t67 t67Var = l67Var.d;
                            Bitmap bitmap3 = bitmap == null ? bitmap : bitmap2;
                            bundle = t67Var.K;
                            CharSequence charSequence3 = t67Var.a;
                            CharSequence charSequence4 = t67Var.g;
                            CharSequence charSequence5 = t67Var.f;
                            t06Var = t67Var.L;
                            Integer num = t67Var.J;
                            Integer num2 = t67Var.q;
                            if (bundle != null) {
                                bundle = new Bundle(bundle);
                            }
                            bundle2 = bundle;
                            z = num2 == null && num2.intValue() != -1;
                            z2 = num == null;
                            if (!z || z2) {
                                Bundle bundle4 = bundle2 != null ? new Bundle() : bundle2;
                                if (z) {
                                    arrayList = arrayList5;
                                    arrayList2 = arrayList6;
                                } else {
                                    num2.getClass();
                                    int intValue = num2.intValue();
                                    arrayList = arrayList5;
                                    arrayList2 = arrayList6;
                                    bundle4.putLong("android.media.extra.BT_FOLDER_TYPE", kf6.a(intValue));
                                }
                                if (z2) {
                                    num.getClass();
                                    bundle4.putLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num.intValue());
                                }
                                bundle3 = bundle4;
                            } else {
                                bundle3 = bundle2;
                                arrayList = arrayList5;
                                arrayList2 = arrayList6;
                            }
                            if (!t06Var.isEmpty()) {
                                if (bundle3 == null) {
                                    bundle3 = new Bundle();
                                }
                                bundle3.putStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST", new ArrayList<>(t06Var));
                            }
                            charSequence = t67Var.e;
                            if (charSequence == null) {
                                if (bundle3 == null) {
                                    bundle3 = new Bundle();
                                }
                                bundle3.putCharSequence("androidx.media3.mediadescriptioncompat.title", charSequence3);
                            } else {
                                CharSequence[] charSequenceArr = new CharSequence[3];
                                int i9 = 0;
                                int i10 = 0;
                                for (int i11 = 3; i9 < i11; i11 = 3) {
                                    String[] strArr = u67.d;
                                    if (i10 < strArr.length) {
                                        int i12 = i10 + 1;
                                        String str5 = strArr[i10];
                                        str5.getClass();
                                        switch (str5.hashCode()) {
                                            case -1853648227:
                                                if (str5.equals("android.media.metadata.ARTIST")) {
                                                    c = 0;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case -1850878751:
                                                if (str5.equals("android.media.metadata.AUTHOR")) {
                                                    c = 1;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case -1224124471:
                                                if (str5.equals("android.media.metadata.WRITER")) {
                                                    c = 2;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case 194702059:
                                                if (str5.equals("android.media.metadata.DISPLAY_SUBTITLE")) {
                                                    c = 3;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case 1058837545:
                                                if (str5.equals("android.media.metadata.DISPLAY_DESCRIPTION")) {
                                                    c = 4;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case 1684534006:
                                                if (str5.equals("android.media.metadata.COMPOSER")) {
                                                    c = 5;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case 1879671865:
                                                if (str5.equals("android.media.metadata.ALBUM")) {
                                                    c = 6;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case 1897146402:
                                                if (str5.equals("android.media.metadata.TITLE")) {
                                                    c = 7;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case 1965214221:
                                                if (str5.equals("android.media.metadata.ALBUM_ARTIST")) {
                                                    c = '\b';
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            default:
                                                c = 65535;
                                                break;
                                        }
                                        switch (c) {
                                            case 0:
                                                charSequence2 = t67Var.b;
                                                break;
                                            case 1:
                                            default:
                                                charSequence2 = null;
                                                break;
                                            case 2:
                                                charSequence2 = t67Var.A;
                                                break;
                                            case 3:
                                                charSequence2 = charSequence5;
                                                break;
                                            case 4:
                                                charSequence2 = charSequence4;
                                                break;
                                            case 5:
                                                charSequence2 = t67Var.B;
                                                break;
                                            case 6:
                                                charSequence2 = t67Var.c;
                                                break;
                                            case 7:
                                                charSequence2 = charSequence3;
                                                break;
                                            case '\b':
                                                charSequence2 = t67Var.d;
                                                break;
                                        }
                                        if (!TextUtils.isEmpty(charSequence2)) {
                                            charSequenceArr[i9] = charSequence2;
                                            i9++;
                                        }
                                        i10 = i12;
                                    } else {
                                        charSequence = charSequenceArr[0];
                                        charSequence5 = charSequenceArr[1];
                                        charSequence4 = charSequenceArr[2];
                                    }
                                }
                                charSequence = charSequenceArr[0];
                                charSequence5 = charSequenceArr[1];
                                charSequence4 = charSequenceArr[2];
                            }
                            arrayList7.add(new qa7(new t57(str4, charSequence, charSequence5, charSequence4, bitmap3, t67Var.n, bundle3, l67Var.f.a), i7 != -1 ? -1L : i7));
                            i7++;
                            arrayList6 = arrayList2;
                            arrayList5 = arrayList;
                            bitmap2 = null;
                        }
                        bitmap = bitmap2;
                        l67 l67Var2 = (l67) arrayList5.get(i7);
                        int i82 = kf6.a;
                        if (!l67Var2.a.equals("")) {
                        }
                        t67 t67Var2 = l67Var2.d;
                        if (bitmap == null) {
                        }
                        bundle = t67Var2.K;
                        CharSequence charSequence32 = t67Var2.a;
                        CharSequence charSequence42 = t67Var2.g;
                        CharSequence charSequence52 = t67Var2.f;
                        t06Var = t67Var2.L;
                        Integer num3 = t67Var2.J;
                        Integer num22 = t67Var2.q;
                        if (bundle != null) {
                        }
                        bundle2 = bundle;
                        if (num22 == null) {
                        }
                        if (num3 == null) {
                        }
                        if (z) {
                        }
                        if (bundle2 != null) {
                        }
                        if (z) {
                        }
                        if (z2) {
                        }
                        bundle3 = bundle4;
                        if (!t06Var.isEmpty()) {
                        }
                        charSequence = t67Var2.e;
                        if (charSequence == null) {
                        }
                        arrayList7.add(new qa7(new t57(str4, charSequence, charSequence52, charSequence42, bitmap3, t67Var2.n, bundle3, l67Var2.f.a), i7 != -1 ? -1L : i7));
                        i7++;
                        arrayList6 = arrayList2;
                        arrayList5 = arrayList;
                        bitmap2 = null;
                    }
                    ((sb7) s90Var.e).p.J(arrayList7);
                    return;
                }
                return;
            case 1:
                ab7 ab7Var = (ab7) this.b;
                pc7 pc7Var = (pc7) this.c;
                z97 z97Var = (z97) this.d;
                List list = (List) this.e;
                if (ab7Var.i()) {
                    return;
                }
                ab7Var.t();
                pc7Var.a(ab7Var.t, z97Var, list);
                return;
            case 2:
                uc7 uc7Var = (uc7) this.b;
                ab7 ab7Var2 = (ab7) this.c;
                z97 z97Var2 = (z97) this.d;
                iw5 iw5Var = (iw5) this.e;
                if (ab7Var2.i()) {
                    uc7Var.c.remove(z97Var2);
                    t6h.a(iw5Var);
                    return;
                } else {
                    xk6 l = ab7Var2.l(z97Var2);
                    l.b(new z15((Object) l, (Object) new ira(uc7Var, z97Var2, ab7Var2, iw5Var, (byte) 9), (byte) 0), new ui2(uc7Var, b));
                    return;
                }
            case 3:
                ab7 ab7Var3 = (ab7) this.b;
                wta wtaVar = (wta) this.c;
                fy2 fy2Var = (fy2) this.d;
                xk6 xk6Var2 = (xk6) this.e;
                if (ab7Var3.i()) {
                    wtaVar.l(null);
                    return;
                }
                try {
                    fy2Var.accept(xk6Var2);
                    wtaVar.l(null);
                    return;
                } catch (Throwable th) {
                    wtaVar.m(th);
                    return;
                }
            case 4:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                z71 z71Var = (z71) this.c;
                n91 n91Var = (n91) this.d;
                Runnable runnable = (Runnable) this.e;
                if (tL_error != null) {
                    x51.Y().g0(tL_error, false);
                    return;
                }
                z71Var.setLoading(false);
                n91Var.dismiss();
                sw2.v(null, 2131746609, x51.Y(), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 5:
                dk7 dk7Var = (dk7) this.b;
                on1 on1Var = (on1) this.c;
                String str6 = (String) this.d;
                jz jzVar = (jz) this.e;
                gk7 gk7Var = dk7Var.w.d;
                if (on1Var != null) {
                    gk7Var.w.p(str6, on1Var);
                    if (!jzVar.b && (i = jzVar.a) >= 0) {
                        View m = gk7Var.h.m(i);
                        if (m instanceof pkb) {
                            dk7Var.r.e = on1Var;
                            pkb pkbVar = (pkb) m;
                            pkbVar.b.x0.d(false, false);
                            pkbVar.g(false);
                        }
                    }
                }
                dk7Var.f();
                return;
            case 6:
                kq7 kq7Var = (kq7) this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                eqc eqcVar = (eqc) this.c;
                fv6 fv6Var2 = (fv6) this.e;
                if (!arrayList8.isEmpty()) {
                    an.h3(new rn7(kq7Var, arrayList8, eqcVar, (byte) 1));
                }
                kq7Var.getMessagesStorage().o1(eqcVar.new_messages, true, false, false, kq7Var.getDownloadController().l(), false, 0, 0L);
                for (int i13 = 0; i13 < fv6Var2.m(); i13++) {
                    long j2 = fv6Var2.j(i13);
                    ArrayList arrayList9 = (ArrayList) fv6Var2.n(i13);
                    kq7Var.getMediaDataController().a1(arrayList9, j2, 0, 0L, new xk7(kq7Var, j2, arrayList9, (byte) 2), 0, null);
                }
                return;
            case 7:
                kq7 kq7Var2 = (kq7) this.b;
                TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) this.c;
                fv6 fv6Var3 = (fv6) this.d;
                fv6 fv6Var4 = (fv6) this.e;
                SparseBooleanArray sparseBooleanArray = kq7Var2.a2;
                SparseBooleanArray sparseBooleanArray2 = kq7Var2.Z1;
                fv6 fv6Var5 = kq7Var2.Y;
                SparseArray sparseArray = kq7Var2.a0;
                fv6 fv6Var6 = kq7Var2.X;
                fv6 fv6Var7 = kq7Var2.W;
                ArrayList arrayList10 = kq7Var2.y;
                kq7Var2.j2 = false;
                kq7Var2.n(messages_dialogs.dialogs);
                q57 mediaDataController = kq7Var2.getMediaDataController();
                mediaDataController.H(false);
                mediaDataController.N0();
                kq7Var2.q4(messages_dialogs.users, false);
                kq7Var2.j4(messages_dialogs.chats, false);
                int i14 = 0;
                while (i14 < arrayList10.size()) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList10.get(i14);
                    if (!dm3.B(dialog.id)) {
                        fv6Var7.l(dialog.id);
                        ArrayList arrayList11 = (ArrayList) fv6Var6.f(dialog.id);
                        fv6Var6.l(dialog.id);
                        if (arrayList11 != null) {
                            int i15 = 0;
                            while (i15 < arrayList11.size()) {
                                ArrayList arrayList12 = arrayList11;
                                vh7 vh7Var = (vh7) arrayList12.get(i15);
                                if (vh7Var != null) {
                                    i2 = i15;
                                    q57Var = mediaDataController;
                                    if (vh7Var.k.peer_id.channel_id == 0) {
                                        sparseArray.remove(vh7Var.i1());
                                    }
                                    long j3 = vh7Var.k.random_id;
                                    if (j3 != 0) {
                                        fv6Var5.l(j3);
                                    }
                                } else {
                                    i2 = i15;
                                    q57Var = mediaDataController;
                                }
                                i15 = i2 + 1;
                                arrayList11 = arrayList12;
                                mediaDataController = q57Var;
                            }
                        }
                    }
                    i14++;
                    mediaDataController = mediaDataController;
                }
                q57 q57Var2 = mediaDataController;
                int i16 = 0;
                while (i16 < fv6Var3.m()) {
                    long j4 = fv6Var3.j(i16);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) fv6Var3.n(i16);
                    int i17 = i16;
                    q57Var2.D1(dialog2.id, 0L, dialog2.draft);
                    TLRPC.DraftMessage draftMessage = dialog2.draft;
                    if (draftMessage instanceof TLRPC.TL_draftMessage) {
                        q57Var2.W1(dialog2.id, 0L, draftMessage, null, false);
                    }
                    fv6Var7.k(j4, dialog2);
                    ArrayList arrayList13 = (ArrayList) fv6Var4.f(dialog2.id);
                    fv6Var6.k(j4, arrayList13);
                    if (arrayList13 != null) {
                        int i18 = 0;
                        while (i18 < arrayList13.size()) {
                            vh7 vh7Var2 = (vh7) arrayList13.get(i18);
                            if (vh7Var2 != null) {
                                fv6Var = fv6Var4;
                                arrayList3 = arrayList13;
                                if (vh7Var2.k.peer_id.channel_id == 0) {
                                    sparseArray.put(vh7Var2.i1(), vh7Var2);
                                    kq7Var2.R = Math.min(kq7Var2.R, vh7Var2.k.date);
                                    long j5 = vh7Var2.k.random_id;
                                    if (j5 != 0) {
                                        fv6Var5.k(j5, vh7Var2);
                                    }
                                }
                            } else {
                                fv6Var = fv6Var4;
                                arrayList3 = arrayList13;
                            }
                            i18++;
                            fv6Var4 = fv6Var;
                            arrayList13 = arrayList3;
                        }
                    }
                    kq7Var2.o4.d(j4);
                    i16 = i17 + 1;
                    fv6Var4 = fv6Var4;
                }
                arrayList10.clear();
                int m2 = fv6Var7.m();
                for (int i19 = 0; i19 < m2; i19++) {
                    TLRPC.Dialog dialog3 = (TLRPC.Dialog) fv6Var7.n(i19);
                    if (kq7Var2.z0.h(dialog3.id) < 0) {
                        arrayList10.add(dialog3);
                    }
                }
                kq7Var2.o5(null);
                sparseBooleanArray2.put(0, true);
                sparseBooleanArray.put(0, false);
                sparseBooleanArray2.put(1, true);
                sparseBooleanArray.put(1, false);
                int m3 = kq7Var2.getUserConfig().m(0);
                long[] g = kq7Var2.getUserConfig().g(0);
                if (m3 < 400) {
                    long j6 = g[0];
                    if (j6 != -1 && j6 != 2147483647L) {
                        kq7Var2.i3(0, 0, 100, false, null);
                    }
                }
                kq7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                a();
                return;
            case 9:
                at7 at7Var = (at7) this.b;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
                SparseIntArray sparseIntArray = (SparseIntArray) this.e;
                at7Var.getClass();
                try {
                    if (at7.u0(longSparseIntArray)) {
                        i3 = 0;
                    } else {
                        SQLitePreparedStatement executeFast = at7Var.b.executeFast("DELETE FROM unread_push_messages WHERE uid = ? AND mid <= ?");
                        int i20 = 0;
                        while (i20 < longSparseIntArray.size()) {
                            try {
                                long keyAt = longSparseIntArray.keyAt(i20);
                                int i21 = longSparseIntArray.get(keyAt);
                                SQLiteDatabase sQLiteDatabase = at7Var.b;
                                Locale locale = Locale.US;
                                String str7 = "UPDATE messages_v2" + at7Var.W + " SET read_state = read_state | 1 WHERE uid = %d AND mid > 0 AND mid <= %d AND read_state IN(0,2) AND out = 0";
                                Long valueOf = Long.valueOf(keyAt);
                                Integer valueOf2 = Integer.valueOf(i21);
                                int i22 = i6;
                                Object[] objArr = new Object[2];
                                objArr[i22] = valueOf;
                                objArr[1] = valueOf2;
                                sQLiteDatabase.executeFast(String.format(locale, str7, objArr)).stepThis().dispose();
                                executeFast.requery();
                                executeFast.bindLong(1, keyAt);
                                executeFast.bindInteger(2, i21);
                                executeFast.step();
                                i20++;
                                i6 = i22;
                            } catch (Exception e2) {
                                e = e2;
                                sQLitePreparedStatement = executeFast;
                                z3 = true;
                                try {
                                    at7Var.p(e, z3);
                                    if (sQLitePreparedStatement == null) {
                                        sQLitePreparedStatement.dispose();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                sQLitePreparedStatement = executeFast;
                                if (sQLitePreparedStatement != null) {
                                }
                                throw th;
                            }
                        }
                        i3 = i6;
                        executeFast.dispose();
                    }
                    if (!at7.u0(longSparseIntArray2)) {
                        for (int i23 = i3; i23 < longSparseIntArray2.size(); i23++) {
                            long keyAt2 = longSparseIntArray2.keyAt(i23);
                            int i24 = longSparseIntArray2.get(keyAt2);
                            SQLiteDatabase sQLiteDatabase2 = at7Var.b;
                            Locale locale2 = Locale.US;
                            sQLiteDatabase2.executeFast("UPDATE messages_v2 SET read_state = read_state | 1 WHERE uid = " + keyAt2 + " AND mid > 0 AND mid <= " + i24 + " AND read_state IN(0,2) AND out = 1").stepThis().dispose();
                        }
                    }
                    if (sparseIntArray != null) {
                        if ((sparseIntArray.size() == 0 ? 1 : i3) == 0) {
                            for (int i25 = i3; i25 < sparseIntArray.size(); i25++) {
                                long E = dm3.E(sparseIntArray.keyAt(i25));
                                int valueAt = sparseIntArray.valueAt(i25);
                                SQLitePreparedStatement executeFast2 = at7Var.b.executeFast("UPDATE messages_v2 SET read_state = read_state | 1 WHERE uid = ? AND date <= ? AND read_state IN(0,2) AND out = 1");
                                try {
                                    executeFast2.requery();
                                    executeFast2.bindLong(1, E);
                                    executeFast2.bindInteger(2, valueAt);
                                    executeFast2.step();
                                    executeFast2.dispose();
                                } catch (Exception e3) {
                                    e = e3;
                                    sQLitePreparedStatement = executeFast2;
                                    z3 = true;
                                    at7Var.p(e, z3);
                                    if (sQLitePreparedStatement == null) {
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    sQLitePreparedStatement = executeFast2;
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    throw th;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    e = e4;
                    z3 = true;
                    sQLitePreparedStatement = null;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = null;
                }
            case 10:
                b();
                return;
            case 11:
                at7 at7Var2 = (at7) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                String str8 = (String) this.d;
                String str9 = (String) this.e;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = at7Var2.b;
                        try {
                            if (document != null) {
                                sQLitePreparedStatement2 = sQLiteDatabase3.executeFast("UPDATE web_recent_v3 SET document = ? WHERE image_url = ?");
                                sQLitePreparedStatement2.requery();
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(document.getObjectSize());
                                document.serializeToStream(nativeByteBuffer);
                                sQLitePreparedStatement2.bindByteBuffer(1, nativeByteBuffer);
                                sQLitePreparedStatement2.bindString(2, str8);
                                sQLitePreparedStatement2.step();
                                sQLitePreparedStatement2.dispose();
                                nativeByteBuffer.reuse();
                            } else {
                                sQLitePreparedStatement2 = sQLiteDatabase3.executeFast("UPDATE web_recent_v3 SET local_url = ? WHERE image_url = ?");
                                sQLitePreparedStatement2.requery();
                                sQLitePreparedStatement2.bindString(1, str9);
                                sQLitePreparedStatement2.bindString(2, str8);
                                sQLitePreparedStatement2.step();
                                sQLitePreparedStatement2.dispose();
                            }
                        } catch (Exception e5) {
                            e = e5;
                            z4 = true;
                            at7Var2.p(e, z4);
                            if (sQLitePreparedStatement2 == null) {
                                return;
                            }
                            sQLitePreparedStatement2.dispose();
                            return;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    z4 = true;
                    sQLitePreparedStatement2 = null;
                } catch (Throwable th7) {
                    th = th7;
                    sQLitePreparedStatement2 = null;
                    if (sQLitePreparedStatement2 != null) {
                    }
                    throw th;
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 12:
                ((NativeInstance) this.b).lambda$onAudioLevelsUpdated$1((int[]) this.c, (float[]) this.d, (boolean[]) this.e);
                return;
            case 13:
                m18 m18Var = (m18) this.b;
                qv1 qv1Var = (qv1) this.c;
                TLObject tLObject = (TLObject) this.d;
                lg5 lg5Var = (lg5) this.e;
                qv1Var.c(false);
                if (tLObject instanceof ijc) {
                    ijc ijcVar = (ijc) tLObject;
                    m18Var.a().q4(ijcVar.users, false);
                    m18Var.a().j4(ijcVar.chats, false);
                    long n = dm3.n(ijcVar.peer);
                    if (n >= 0) {
                        user = m18Var.a().b2(Long.valueOf(n));
                        lg5Var.a(user);
                        return;
                    }
                }
                user = null;
                lg5Var.a(user);
                return;
            case 14:
                n58 n58Var = (n58) this.b;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                ArrayList arrayList16 = (ArrayList) this.c;
                oda odaVar = n58Var.h;
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = n58Var.n;
                if (notificationsCustomSettingsActivity.f) {
                    n58Var.f = null;
                    n58Var.d = arrayList14;
                    n58Var.e = arrayList15;
                    odaVar.f(arrayList16, null);
                    if (notificationsCustomSettingsActivity.f && !odaVar.e()) {
                        notificationsCustomSettingsActivity.c.c();
                    }
                    n58Var.f();
                    return;
                }
                return;
            case 15:
                OpusDred.lambda$whenReadyForGroupCall$0((boolean[]) this.b, (Runnable[]) this.c, (Runnable[]) this.d, (Runnable) this.e);
                return;
            case 16:
                p pVar = (p) this.b;
                yw5 yw5Var = (yw5) this.c;
                Activity activity = (Activity) this.d;
                TLRPC.Message message = (TLRPC.Message) this.e;
                pVar.e1 = true;
                pVar.j1 = 1;
                pVar.J0(yw5Var, activity);
                TLRPC.InputInvoice inputInvoice = pVar.f1;
                boolean z5 = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                boolean z6 = z5 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
                boolean z7 = z5 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
                if (!z5 && (sj8Var2 = pVar.d1) != null) {
                    sj8Var2.c(pVar.j1);
                }
                pVar.q0();
                if (z5 && (sj8Var = pVar.d1) != null) {
                    sj8Var.c(pVar.j1);
                }
                long n0 = pVar.n0();
                if (n0 > 0) {
                    str3 = zfe.l(pVar.getMessagesController().b2(Long.valueOf(n0)));
                } else if (n0 < 0 && (O0 = pVar.getMessagesController().O0(Long.valueOf(-n0))) != null) {
                    str3 = O0.title;
                }
                long m0 = pVar.m0();
                int i26 = z5 ? (z6 || z7) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                if (z5) {
                    if (z7) {
                        i4 = 2131744545;
                        str = null;
                    } else {
                        str = null;
                        if (z6) {
                            i4 = 2131744553;
                        } else {
                            M0 = qo6.M0(2131744612, null);
                        }
                    }
                    M0 = qo6.M0(i4, str);
                } else {
                    M0 = null;
                }
                if (z5) {
                    a0 = z7 ? qo6.H(',', "StarsGiveawaySentPopupInfo", (int) m0) : qo6.K(z6 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) m0, ',', str3);
                    str2 = null;
                } else {
                    str2 = null;
                    a0 = qo6.a0(null, null, 2131746966, pVar.V0[0], pVar.u0);
                }
                SpannableStringBuilder X2 = an.X2(a0);
                e T = LaunchActivity.T();
                if (T != null) {
                    x51 b0 = x51.b0(T);
                    if (n0 == 0 || M0 == null || z7) {
                        String str10 = M0;
                        I = str10 != null ? b0.I(i26, str10, X2) : b0.Q(i26, 36, X2);
                    } else {
                        I = b0.L(i26, M0, X2, qo6.M0(2131742998, str2), new vc7((byte) 1, n0));
                    }
                    I.s = false;
                    I.j = 5000;
                    if (message != null) {
                        bc3 bc3Var = new bc3(pVar, I, z6, message, (byte) 3);
                        u41 u41Var = I.e;
                        if (u41Var != null) {
                            u41Var.setOnClickListener(bc3Var);
                        }
                    }
                    I.k(z7);
                    return;
                }
                return;
            case 17:
                ((p) this.b).t0((TLObject) this.c, (TLRPC.TL_error) this.d, (zsc) this.e);
                return;
            case 18:
                an8 an8Var = (an8) this.b;
                Activity activity2 = (Activity) this.c;
                ewb ewbVar = (ewb) this.d;
                dn8 dn8Var = (dn8) this.e;
                lvb D = lvb.D(activity2, an8Var.x.g2);
                s50 s50Var = an8Var.x.q2;
                if (s50Var != null && (dwbVar = (dwb) s50Var.c) != null) {
                    j = dwbVar.currentPosition;
                }
                rx3 rx3Var = kq7.w1(an8Var.x.g2).S1().w;
                TL_stories.StoryItem storyItem2 = an8Var.x.s1.a;
                long j7 = storyItem2.dialogId;
                ArrayList arrayList17 = rx3Var.b;
                int size = arrayList17.size();
                while (i6 < size) {
                    Object obj = arrayList17.get(i6);
                    int i27 = i6 + 1;
                    urb urbVar2 = (urb) obj;
                    if (urbVar2.g && storyItem2.id == urbVar2.f && j7 == urbVar2.e) {
                        TLRPC.MessageMedia messageMedia = storyItem2.media;
                        TLRPC.Document document2 = messageMedia.document;
                        if (document2 != null) {
                            i5 = i27;
                            long j8 = document2.id;
                            arrayList4 = arrayList17;
                            storyItem = storyItem2;
                            if (j8 != urbVar2.H) {
                                continue;
                            }
                        } else {
                            arrayList4 = arrayList17;
                            storyItem = storyItem2;
                            i5 = i27;
                        }
                        TLRPC.Photo photo = messageMedia.photo;
                        if (photo == null || photo.id == urbVar2.I) {
                            urbVar2.h = true;
                            urbVar = urbVar2;
                            if (urbVar != null || urbVar.u || (file = urbVar.L) == null || !file.exists()) {
                                urbVar = urb.n(an8Var.x.s1.f(), an8Var.x.s1.a);
                                urbVar.e = an8Var.x.f1;
                            }
                            urb g2 = urbVar.g();
                            if (an8Var.x.u0()) {
                                fn8 fn8Var = an8Var.x;
                                g2.J0 = fn8Var.f1;
                                g2.L0 = kq7.u5(fn8Var.s1.a.media);
                                fpb fpbVar = ewbVar.R0;
                                if (fpbVar instanceof zob) {
                                    g2.K0 = ((zob) fpbVar).E;
                                }
                            }
                            D.S(hvb.d(ewbVar), g2, j);
                            D.U = new rm8(an8Var, (byte) 2);
                            D.V = new sm8(an8Var, dn8Var, (byte) 1);
                            return;
                        }
                    } else {
                        arrayList4 = arrayList17;
                        storyItem = storyItem2;
                        i5 = i27;
                    }
                    i6 = i5;
                    storyItem2 = storyItem;
                    arrayList17 = arrayList4;
                }
                urbVar = null;
                if (urbVar != null) {
                }
                urbVar = urb.n(an8Var.x.s1.f(), an8Var.x.s1.a);
                urbVar.e = an8Var.x.f1;
                urb g22 = urbVar.g();
                if (an8Var.x.u0()) {
                }
                D.S(hvb.d(ewbVar), g22, j);
                D.U = new rm8(an8Var, (byte) 2);
                D.V = new sm8(an8Var, dn8Var, (byte) 1);
                return;
            case 19:
                c();
                return;
            case 20:
                d();
                return;
            case 21:
                e();
                return;
            case 22:
                f();
                return;
            case 23:
                g();
                return;
            case 24:
                ((g09) this.b).k0((TLRPC.TL_error) this.c, (TLObject) this.d, (a0d) this.e);
                return;
            case 25:
                h();
                return;
            case 26:
                ((PrivacyControlActivity) this.b).L0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
                return;
            case 27:
                i();
                return;
            case 28:
                j();
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                cgc cgcVar = (cgc) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                RectF rectF = ProfileActivity.o7;
                if (tLObject2 instanceof TL_fragment.TL_collectibleInfo) {
                    b05.a(profileActivity.getParentActivity(), 0, cgcVar.username, profileActivity.h1 != 0 ? profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)) : profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1)), (TL_fragment.TL_collectibleInfo) tLObject2, profileActivity.D0);
                    return;
                } else {
                    x51.e0(tL_error2);
                    return;
                }
        }
    }

    public /* synthetic */ qb7(kq7 kq7Var, ArrayList arrayList, eqc eqcVar, fv6 fv6Var) {
        this.a = (byte) 6;
        this.b = kq7Var;
        this.d = arrayList;
        this.c = eqcVar;
        this.e = fv6Var;
    }

    public /* synthetic */ qb7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
