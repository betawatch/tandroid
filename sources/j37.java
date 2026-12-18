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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ j37(ep7 ep7Var, String str, h6c h6cVar, i6c i6cVar) {
        this.a = (byte) 10;
        this.c = ep7Var;
        this.b = str;
        this.d = h6cVar;
        this.e = i6cVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(52:0|1|2|3|(2:273|274)|5|7|8|9|(3:11|12|13)(1:269)|14|(1:266)(2:17|(38:19|(1:21)(1:263)|(1:262)(2:24|(34:26|(1:28)(1:258)|(1:257)(2:31|(30:33|(1:35)(1:254)|(1:253)(2:38|(25:40|41|(5:184|185|(2:187|(14:189|190|191|192|193|194|(1:240)(4:198|199|200|201)|202|(1:236)(5:206|207|208|209|210)|211|212|(5:216|217|218|219|220)|230|228))|247|228)(1:43)|44|45|46|(9:47|(7:49|50|(1:52)(1:61)|53|54|(2:56|57)(2:59|60)|58)(1:70)|62|63|64|65|66|67|68)|71|(1:182)(1:77)|78|(2:(2:107|(1:109))(1:82)|83)(2:(7:115|116|(1:118)(6:171|172|173|174|175|176)|119|(5:123|(2:125|(1:126))|130|(1:132)(1:169)|(3:134|135|(2:137|138)))|170|(0))(1:113)|114)|(1:85)|86|(1:88)|(1:90)|91|(1:93)|(1:95)|97|98|99|100|101|67|68))|(1:251)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(1:73)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:256)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:260)(1:261)|(0)(0)|(0)|257|(0)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:265)|(0)(0)|(0)|262|(0)(0)|(0)(0)|(0)|257|(0)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x059d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x059f, code lost:
    
        pj4.g(r0, true);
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
    /* JADX WARN: Type inference failed for: r7v18, types: [rt7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        ?? r10;
        ep7 ep7Var;
        i6c i6cVar;
        String str;
        String str2;
        boolean z;
        String str3;
        String[] strArr;
        SparseIntArray R0;
        int i;
        Bitmap a;
        Canvas canvas;
        Paint paint;
        int F0;
        int F02;
        int F03;
        int F04;
        int F05;
        int F06;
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
        sf7[] sf7VarArr;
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
        jgd d;
        ep7 ep7Var2 = (ep7) this.c;
        String str4 = (String) this.b;
        h6c h6cVar = (h6c) this.d;
        i6c i6cVar2 = (i6c) this.e;
        int i30 = j6c.a;
        try {
            strArr = new String[1];
            R0 = j6c.R0(new File(str4), null, strArr);
            if (h6cVar != null) {
                try {
                    j6c.D(R0, h6cVar.b);
                } catch (Throwable th) {
                    th = th;
                    str3 = null;
                    z = true;
                    ep7Var = ep7Var2;
                    i6cVar = i6cVar2;
                }
            }
            i = j6c.cm.get(j6c.a5, -1);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            a = qe1.a(560, 678);
            canvas = new Canvas(a);
            paint = new Paint();
            F0 = j6c.F0(R0, j6c.m8);
            F02 = j6c.F0(R0, j6c.p8);
            try {
                F03 = j6c.F0(R0, j6c.De);
                F04 = j6c.F0(R0, j6c.Ie);
                F05 = j6c.F0(R0, j6c.la);
                F06 = j6c.F0(R0, j6c.lb);
                R0.get(j6c.ob);
                int i31 = R0.get(j6c.ye);
                i2 = R0.get(j6c.ze);
                i3 = i31;
                i4 = R0.get(j6c.Ae);
                i5 = R0.get(j6c.Be);
                if (h6cVar != null) {
                    ep7Var = ep7Var2;
                    i6 = 0;
                    try {
                        i7 = (int) h6cVar.j;
                    } catch (Throwable th2) {
                        th = th2;
                        i6cVar = i6cVar2;
                        r10 = 0;
                        z = true;
                        str3 = r10;
                        pj4.g(th, z);
                        str2 = str3;
                        str = str2;
                        cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
                    }
                } else {
                    ep7Var = ep7Var2;
                    i6 = 0;
                    i7 = 0;
                }
            } catch (Throwable th3) {
                th = th3;
                ep7Var = ep7Var2;
            }
        } catch (Throwable th4) {
            th = th4;
            r10 = 0;
            ep7Var = ep7Var2;
            i6cVar = i6cVar2;
        }
        if (i7 != 0 || h6cVar == null) {
            i8 = i7;
        } else {
            i8 = i7;
            if (h6cVar.j != 0) {
                i3 = i6;
                i9 = h6cVar == null ? (int) h6cVar.k : i6;
                if (i9 == 0 || h6cVar == null) {
                    i10 = i9;
                } else {
                    i10 = i9;
                    if (h6cVar.k != 0) {
                        i11 = i6;
                        if (h6cVar != null) {
                            i12 = i11;
                            i13 = (int) h6cVar.l;
                        } else {
                            i12 = i11;
                            i13 = i6;
                        }
                        if (i13 == 0 || h6cVar == null) {
                            i14 = i13;
                        } else {
                            i14 = i13;
                            if (h6cVar.l != 0) {
                                i4 = i6;
                                i15 = h6cVar == null ? (int) h6cVar.m : i6;
                                if (i15 == 0 || h6cVar == null) {
                                    i16 = i15;
                                } else {
                                    i16 = i15;
                                    if (h6cVar.m != 0) {
                                        i17 = i6;
                                        if (TextUtils.isEmpty(strArr[i6])) {
                                            i18 = i17;
                                            strArr2 = strArr;
                                            i19 = F03;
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
                                            if (h6cVar != null) {
                                                if (!TextUtils.isEmpty(queryParameter)) {
                                                    i18 = i17;
                                                    strArr2 = strArr;
                                                    try {
                                                        int parseInt = Integer.parseInt(queryParameter.substring(i6, 6), 16) | (-16777216);
                                                        try {
                                                            h6cVar.j = parseInt;
                                                            if (queryParameter.length() < 13 || !cm.T1(queryParameter.charAt(6))) {
                                                                i24 = parseInt;
                                                                i20 = i12;
                                                            } else {
                                                                i20 = Integer.parseInt(queryParameter.substring(7, 13), 16) | (-16777216);
                                                                i24 = parseInt;
                                                                try {
                                                                    h6cVar.k = i20;
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    i19 = F03;
                                                                    i3 = i24;
                                                                    pj4.g(e, true);
                                                                    i21 = i20;
                                                                    i22 = i3;
                                                                    i23 = i4;
                                                                    int i32 = i18;
                                                                    mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                    j6c.A1(F02, mutate);
                                                                    mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                    j6c.A1(F02, mutate2);
                                                                    mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                    j6c.A1(F04, mutate3);
                                                                    int i33 = i19;
                                                                    mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                    j6c.A1(F04, mutate4);
                                                                    i25 = 2;
                                                                    sf7VarArr = new sf7[2];
                                                                    i6cVar = i6cVar2;
                                                                    i26 = 0;
                                                                    while (true) {
                                                                        int i34 = i25;
                                                                        if (i26 >= i25) {
                                                                        }
                                                                        th = th;
                                                                        r10 = 0;
                                                                        z = true;
                                                                        str3 = r10;
                                                                        pj4.g(th, z);
                                                                        str2 = str3;
                                                                        str = str2;
                                                                        cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
                                                                        j6c.A1(r27 == 0 ? F05 : F06, r10);
                                                                        i26 = r27 + 1;
                                                                        i25 = i34;
                                                                        sf7VarArr = r33;
                                                                    }
                                                                    sf7[] sf7VarArr2 = sf7VarArr;
                                                                    RectF rectF = new RectF();
                                                                    if (h6cVar != null) {
                                                                    }
                                                                    if (i22 != 0) {
                                                                    }
                                                                    if (!z2) {
                                                                    }
                                                                    paint.setColor(F0);
                                                                    canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                                    if (mutate != null) {
                                                                    }
                                                                    if (mutate2 != null) {
                                                                    }
                                                                    sf7VarArr2[1].setBounds(v18.q2, v18.s3, bitmap.getWidth() - 20, v18.e5);
                                                                    sf7VarArr2[1].p(0, 560, 522);
                                                                    sf7VarArr2[1].draw(canvas);
                                                                    sf7VarArr2[1].setBounds(v18.q2, 430, bitmap.getWidth() - 20, 522);
                                                                    sf7VarArr2[1].p(430, 560, 522);
                                                                    sf7VarArr2[1].draw(canvas);
                                                                    sf7VarArr2[0].setBounds(20, v18.t5, 399, 415);
                                                                    sf7VarArr2[0].p(v18.t5, 560, 522);
                                                                    sf7VarArr2[0].draw(canvas);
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
                                                                    File file2 = new File(kj4.A(4), "-2147483648_" + hwa.p() + ".jpg");
                                                                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2));
                                                                    hwa.x();
                                                                    str = file2.getAbsolutePath();
                                                                    cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
                                                                }
                                                            }
                                                            if (queryParameter.length() < 20 || !cm.T1(queryParameter.charAt(13))) {
                                                                i19 = F03;
                                                                i12 = i20;
                                                            } else {
                                                                int parseInt2 = Integer.parseInt(queryParameter.substring(14, 20), 16) | (-16777216);
                                                                i19 = F03;
                                                                i12 = i20;
                                                                try {
                                                                    h6cVar.l = parseInt2;
                                                                    i4 = parseInt2;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    i4 = parseInt2;
                                                                    i20 = i12;
                                                                    i3 = i24;
                                                                    pj4.g(e, true);
                                                                    i21 = i20;
                                                                    i22 = i3;
                                                                    i23 = i4;
                                                                    int i322 = i18;
                                                                    mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                    j6c.A1(F02, mutate);
                                                                    mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                    j6c.A1(F02, mutate2);
                                                                    mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                    j6c.A1(F04, mutate3);
                                                                    int i332 = i19;
                                                                    mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                    j6c.A1(F04, mutate4);
                                                                    i25 = 2;
                                                                    sf7VarArr = new sf7[2];
                                                                    i6cVar = i6cVar2;
                                                                    i26 = 0;
                                                                    while (true) {
                                                                        int i342 = i25;
                                                                        if (i26 >= i25) {
                                                                        }
                                                                        th = th;
                                                                        r10 = 0;
                                                                        z = true;
                                                                        str3 = r10;
                                                                        pj4.g(th, z);
                                                                        str2 = str3;
                                                                        str = str2;
                                                                        cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
                                                                        j6c.A1(r27 == 0 ? F05 : F06, r10);
                                                                        i26 = r27 + 1;
                                                                        i25 = i342;
                                                                        sf7VarArr = r33;
                                                                    }
                                                                    sf7[] sf7VarArr22 = sf7VarArr;
                                                                    RectF rectF2 = new RectF();
                                                                    if (h6cVar != null) {
                                                                    }
                                                                    if (i22 != 0) {
                                                                    }
                                                                    if (!z2) {
                                                                    }
                                                                    paint.setColor(F0);
                                                                    canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                                    if (mutate != null) {
                                                                    }
                                                                    if (mutate2 != null) {
                                                                    }
                                                                    sf7VarArr22[1].setBounds(v18.q2, v18.s3, bitmap.getWidth() - 20, v18.e5);
                                                                    sf7VarArr22[1].p(0, 560, 522);
                                                                    sf7VarArr22[1].draw(canvas);
                                                                    sf7VarArr22[1].setBounds(v18.q2, 430, bitmap.getWidth() - 20, 522);
                                                                    sf7VarArr22[1].p(430, 560, 522);
                                                                    sf7VarArr22[1].draw(canvas);
                                                                    sf7VarArr22[0].setBounds(20, v18.t5, 399, 415);
                                                                    sf7VarArr22[0].p(v18.t5, 560, 522);
                                                                    sf7VarArr22[0].draw(canvas);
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
                                                                    File file22 = new File(kj4.A(4), "-2147483648_" + hwa.p() + ".jpg");
                                                                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22));
                                                                    hwa.x();
                                                                    str = file22.getAbsolutePath();
                                                                    cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
                                                                }
                                                            }
                                                            try {
                                                                if (queryParameter.length() == 27 && cm.T1(queryParameter.charAt(20))) {
                                                                    int parseInt3 = Integer.parseInt(queryParameter.substring(21), 16) | (-16777216);
                                                                    try {
                                                                        h6cVar.m = parseInt3;
                                                                        i18 = parseInt3;
                                                                    } catch (Exception e4) {
                                                                        e = e4;
                                                                        i18 = parseInt3;
                                                                        i20 = i12;
                                                                        i3 = i24;
                                                                        pj4.g(e, true);
                                                                        i21 = i20;
                                                                        i22 = i3;
                                                                        i23 = i4;
                                                                        int i3222 = i18;
                                                                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                        j6c.A1(F02, mutate);
                                                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                        j6c.A1(F02, mutate2);
                                                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                        j6c.A1(F04, mutate3);
                                                                        int i3322 = i19;
                                                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                        j6c.A1(F04, mutate4);
                                                                        i25 = 2;
                                                                        sf7VarArr = new sf7[2];
                                                                        i6cVar = i6cVar2;
                                                                        i26 = 0;
                                                                        while (true) {
                                                                            int i3422 = i25;
                                                                            if (i26 >= i25) {
                                                                            }
                                                                            th = th;
                                                                            r10 = 0;
                                                                            z = true;
                                                                            str3 = r10;
                                                                            pj4.g(th, z);
                                                                            str2 = str3;
                                                                            str = str2;
                                                                            cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
                                                                            j6c.A1(r27 == 0 ? F05 : F06, r10);
                                                                            i26 = r27 + 1;
                                                                            i25 = i3422;
                                                                            sf7VarArr = r33;
                                                                        }
                                                                        sf7[] sf7VarArr222 = sf7VarArr;
                                                                        RectF rectF22 = new RectF();
                                                                        if (h6cVar != null) {
                                                                        }
                                                                        if (i22 != 0) {
                                                                        }
                                                                        if (!z2) {
                                                                        }
                                                                        paint.setColor(F0);
                                                                        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                                        if (mutate != null) {
                                                                        }
                                                                        if (mutate2 != null) {
                                                                        }
                                                                        sf7VarArr222[1].setBounds(v18.q2, v18.s3, bitmap.getWidth() - 20, v18.e5);
                                                                        sf7VarArr222[1].p(0, 560, 522);
                                                                        sf7VarArr222[1].draw(canvas);
                                                                        sf7VarArr222[1].setBounds(v18.q2, 430, bitmap.getWidth() - 20, 522);
                                                                        sf7VarArr222[1].p(430, 560, 522);
                                                                        sf7VarArr222[1].draw(canvas);
                                                                        sf7VarArr222[0].setBounds(20, v18.t5, 399, 415);
                                                                        sf7VarArr222[0].p(v18.t5, 560, 522);
                                                                        sf7VarArr222[0].draw(canvas);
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
                                                                        File file222 = new File(kj4.A(4), "-2147483648_" + hwa.p() + ".jpg");
                                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222));
                                                                        hwa.x();
                                                                        str = file222.getAbsolutePath();
                                                                        cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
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
                                                            i19 = F03;
                                                        }
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        i19 = F03;
                                                        i20 = i12;
                                                        pj4.g(e, true);
                                                        i21 = i20;
                                                        i22 = i3;
                                                        i23 = i4;
                                                        int i32222 = i18;
                                                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                        j6c.A1(F02, mutate);
                                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                        j6c.A1(F02, mutate2);
                                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                        j6c.A1(F04, mutate3);
                                                        int i33222 = i19;
                                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                        j6c.A1(F04, mutate4);
                                                        i25 = 2;
                                                        sf7VarArr = new sf7[2];
                                                        i6cVar = i6cVar2;
                                                        i26 = 0;
                                                        while (true) {
                                                            int i34222 = i25;
                                                            if (i26 >= i25) {
                                                            }
                                                            th = th;
                                                            r10 = 0;
                                                            z = true;
                                                            str3 = r10;
                                                            pj4.g(th, z);
                                                            str2 = str3;
                                                            str = str2;
                                                            cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
                                                            j6c.A1(r27 == 0 ? F05 : F06, r10);
                                                            i26 = r27 + 1;
                                                            i25 = i34222;
                                                            sf7VarArr = r33;
                                                        }
                                                        sf7[] sf7VarArr2222 = sf7VarArr;
                                                        RectF rectF222 = new RectF();
                                                        if (h6cVar != null) {
                                                        }
                                                        if (i22 != 0) {
                                                        }
                                                        if (!z2) {
                                                        }
                                                        paint.setColor(F0);
                                                        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                        if (mutate != null) {
                                                        }
                                                        if (mutate2 != null) {
                                                        }
                                                        sf7VarArr2222[1].setBounds(v18.q2, v18.s3, bitmap.getWidth() - 20, v18.e5);
                                                        sf7VarArr2222[1].p(0, 560, 522);
                                                        sf7VarArr2222[1].draw(canvas);
                                                        sf7VarArr2222[1].setBounds(v18.q2, 430, bitmap.getWidth() - 20, 522);
                                                        sf7VarArr2222[1].p(430, 560, 522);
                                                        sf7VarArr2222[1].draw(canvas);
                                                        sf7VarArr2222[0].setBounds(20, v18.t5, 399, 415);
                                                        sf7VarArr2222[0].p(v18.t5, 560, 522);
                                                        sf7VarArr2222[0].draw(canvas);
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
                                                        File file2222 = new File(kj4.A(4), "-2147483648_" + hwa.p() + ".jpg");
                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222));
                                                        hwa.x();
                                                        str = file2222.getAbsolutePath();
                                                        cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
                                                    }
                                                    i21 = i20;
                                                    i22 = i3;
                                                    i23 = i4;
                                                }
                                            }
                                            i18 = i17;
                                            strArr2 = strArr;
                                            i19 = F03;
                                            i20 = i12;
                                            i21 = i20;
                                            i22 = i3;
                                            i23 = i4;
                                        }
                                        int i322222 = i18;
                                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                        j6c.A1(F02, mutate);
                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                        j6c.A1(F02, mutate2);
                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                        j6c.A1(F04, mutate3);
                                        int i332222 = i19;
                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                        j6c.A1(F04, mutate4);
                                        i25 = 2;
                                        sf7VarArr = new sf7[2];
                                        i6cVar = i6cVar2;
                                        i26 = 0;
                                        while (true) {
                                            int i342222 = i25;
                                            if (i26 >= i25) {
                                                break;
                                            }
                                            try {
                                                sf7[] sf7VarArr3 = sf7VarArr;
                                                int i35 = i26;
                                                x5c x5cVar = new x5c(i26 == 1, R0, (byte) 0);
                                                sf7VarArr3[i35] = x5cVar;
                                                j6c.A1(i35 == 0 ? F05 : F06, x5cVar);
                                                i26 = i35 + 1;
                                                i25 = i342222;
                                                sf7VarArr = sf7VarArr3;
                                            } catch (Throwable th5) {
                                                th = th5;
                                            }
                                            th = th5;
                                            r10 = 0;
                                            z = true;
                                            str3 = r10;
                                            pj4.g(th, z);
                                            str2 = str3;
                                            str = str2;
                                            cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
                                        }
                                        sf7[] sf7VarArr22222 = sf7VarArr;
                                        RectF rectF2222 = new RectF();
                                        r10 = (h6cVar != null || TextUtils.isEmpty(h6cVar.o) || (d = xgd.d(h6cVar.o)) == null) ? 0 : d.a;
                                        if (i22 != 0) {
                                            if (i21 == 0 && r10 == 0) {
                                                colorDrawable = new ColorDrawable(i22);
                                            } else {
                                                R0.get(j6c.Ce, -1);
                                                ?? rt7Var = new rt7(false, i22, i21, i23, i322222);
                                                colorDrawable = rt7Var;
                                                if (r10 != 0) {
                                                    rt7Var.v((int) (h6cVar.p * 100.0f), r10);
                                                    rt7Var.w(rt7Var.f());
                                                    colorDrawable = rt7Var;
                                                }
                                            }
                                            colorDrawable.setBounds(0, v18.E1, a.getWidth(), a.getHeight() - v18.E1);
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
                                                                        pj4.g(th, true);
                                                                        if (fileInputStream != null) {
                                                                            try {
                                                                                fileInputStream.close();
                                                                            } catch (Exception e8) {
                                                                                pj4.g(e8, true);
                                                                            } catch (Throwable th7) {
                                                                                th = th7;
                                                                                str3 = null;
                                                                            }
                                                                        }
                                                                        z2 = false;
                                                                        if (!z2) {
                                                                        }
                                                                        paint.setColor(F0);
                                                                        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                                        if (mutate != null) {
                                                                        }
                                                                        if (mutate2 != null) {
                                                                        }
                                                                        sf7VarArr22222[1].setBounds(v18.q2, v18.s3, bitmap.getWidth() - 20, v18.e5);
                                                                        sf7VarArr22222[1].p(0, 560, 522);
                                                                        sf7VarArr22222[1].draw(canvas);
                                                                        sf7VarArr22222[1].setBounds(v18.q2, 430, bitmap.getWidth() - 20, 522);
                                                                        sf7VarArr22222[1].p(430, 560, 522);
                                                                        sf7VarArr22222[1].draw(canvas);
                                                                        sf7VarArr22222[0].setBounds(20, v18.t5, 399, 415);
                                                                        sf7VarArr22222[0].p(v18.t5, 560, 522);
                                                                        sf7VarArr22222[0].draw(canvas);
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
                                                                        File file22222 = new File(kj4.A(4), "-2147483648_" + hwa.p() + ".jpg");
                                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222));
                                                                        hwa.x();
                                                                        str = file22222.getAbsolutePath();
                                                                    } finally {
                                                                    }
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                }
                                                                cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
                                                            }
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                            i27 = 120;
                                                            bitmap = a;
                                                            z = true;
                                                            pj4.g(th, true);
                                                            if (fileInputStream != null) {
                                                            }
                                                            z2 = false;
                                                            if (!z2) {
                                                            }
                                                            paint.setColor(F0);
                                                            canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                            if (mutate != null) {
                                                            }
                                                            if (mutate2 != null) {
                                                            }
                                                            sf7VarArr22222[1].setBounds(v18.q2, v18.s3, bitmap.getWidth() - 20, v18.e5);
                                                            sf7VarArr22222[1].p(0, 560, 522);
                                                            sf7VarArr22222[1].draw(canvas);
                                                            sf7VarArr22222[1].setBounds(v18.q2, 430, bitmap.getWidth() - 20, 522);
                                                            sf7VarArr22222[1].p(430, 560, 522);
                                                            sf7VarArr22222[1].draw(canvas);
                                                            sf7VarArr22222[0].setBounds(20, v18.t5, 399, 415);
                                                            sf7VarArr22222[0].p(v18.t5, 560, 522);
                                                            sf7VarArr22222[0].draw(canvas);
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
                                                            File file222222 = new File(kj4.A(4), "-2147483648_" + hwa.p() + ".jpg");
                                                            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222222));
                                                            hwa.x();
                                                            str = file222222.getAbsolutePath();
                                                            cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
                                                        }
                                                    } else {
                                                        File d2 = pgd.d(strArr2[0]);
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
                                                                    pj4.g(e9, true);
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
                                            rt7 O = j6c.O(bitmap.getWidth(), bitmap.getHeight() - 120);
                                            O.setBounds(0, i27, bitmap.getWidth(), bitmap.getHeight() - 120);
                                            O.draw(canvas);
                                        }
                                        paint.setColor(F0);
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
                                        sf7VarArr22222[1].setBounds(v18.q2, v18.s3, bitmap.getWidth() - 20, v18.e5);
                                        sf7VarArr22222[1].p(0, 560, 522);
                                        sf7VarArr22222[1].draw(canvas);
                                        sf7VarArr22222[1].setBounds(v18.q2, 430, bitmap.getWidth() - 20, 522);
                                        sf7VarArr22222[1].p(430, 560, 522);
                                        sf7VarArr22222[1].draw(canvas);
                                        sf7VarArr22222[0].setBounds(20, v18.t5, 399, 415);
                                        sf7VarArr22222[0].p(v18.t5, 560, 522);
                                        sf7VarArr22222[0].draw(canvas);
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
                                        File file2222222 = new File(kj4.A(4), "-2147483648_" + hwa.p() + ".jpg");
                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222222));
                                        hwa.x();
                                        str = file2222222.getAbsolutePath();
                                        cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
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
                                j6c.A1(F02, mutate);
                                mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                j6c.A1(F02, mutate2);
                                mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                j6c.A1(F04, mutate3);
                                int i3322222 = i19;
                                mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                j6c.A1(F04, mutate4);
                                i25 = 2;
                                sf7VarArr = new sf7[2];
                                i6cVar = i6cVar2;
                                i26 = 0;
                                while (true) {
                                    int i3422222 = i25;
                                    if (i26 >= i25) {
                                    }
                                    th = th5;
                                    r10 = 0;
                                    z = true;
                                    str3 = r10;
                                    pj4.g(th, z);
                                    str2 = str3;
                                    str = str2;
                                    cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
                                    j6c.A1(i35 == 0 ? F05 : F06, x5cVar);
                                    i26 = i35 + 1;
                                    i25 = i3422222;
                                    sf7VarArr = sf7VarArr3;
                                }
                                sf7[] sf7VarArr222222 = sf7VarArr;
                                RectF rectF22222 = new RectF();
                                if (h6cVar != null) {
                                }
                                if (i22 != 0) {
                                }
                                if (!z2) {
                                }
                                paint.setColor(F0);
                                canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                if (mutate != null) {
                                }
                                if (mutate2 != null) {
                                }
                                sf7VarArr222222[1].setBounds(v18.q2, v18.s3, bitmap.getWidth() - 20, v18.e5);
                                sf7VarArr222222[1].p(0, 560, 522);
                                sf7VarArr222222[1].draw(canvas);
                                sf7VarArr222222[1].setBounds(v18.q2, 430, bitmap.getWidth() - 20, 522);
                                sf7VarArr222222[1].p(430, 560, 522);
                                sf7VarArr222222[1].draw(canvas);
                                sf7VarArr222222[0].setBounds(20, v18.t5, 399, 415);
                                sf7VarArr222222[0].p(v18.t5, 560, 522);
                                sf7VarArr222222[0].draw(canvas);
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
                                File file22222222 = new File(kj4.A(4), "-2147483648_" + hwa.p() + ".jpg");
                                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222222));
                                hwa.x();
                                str = file22222222.getAbsolutePath();
                                cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
                            }
                        }
                        if (i14 != 0) {
                            i4 = i14;
                        }
                        if (h6cVar == null) {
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
                        j6c.A1(F02, mutate);
                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                        j6c.A1(F02, mutate2);
                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                        j6c.A1(F04, mutate3);
                        int i33222222 = i19;
                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                        j6c.A1(F04, mutate4);
                        i25 = 2;
                        sf7VarArr = new sf7[2];
                        i6cVar = i6cVar2;
                        i26 = 0;
                        while (true) {
                            int i34222222 = i25;
                            if (i26 >= i25) {
                            }
                            th = th5;
                            r10 = 0;
                            z = true;
                            str3 = r10;
                            pj4.g(th, z);
                            str2 = str3;
                            str = str2;
                            cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
                            j6c.A1(i35 == 0 ? F05 : F06, x5cVar);
                            i26 = i35 + 1;
                            i25 = i34222222;
                            sf7VarArr = sf7VarArr3;
                        }
                        sf7[] sf7VarArr2222222 = sf7VarArr;
                        RectF rectF222222 = new RectF();
                        if (h6cVar != null) {
                        }
                        if (i22 != 0) {
                        }
                        if (!z2) {
                        }
                        paint.setColor(F0);
                        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                        if (mutate != null) {
                        }
                        if (mutate2 != null) {
                        }
                        sf7VarArr2222222[1].setBounds(v18.q2, v18.s3, bitmap.getWidth() - 20, v18.e5);
                        sf7VarArr2222222[1].p(0, 560, 522);
                        sf7VarArr2222222[1].draw(canvas);
                        sf7VarArr2222222[1].setBounds(v18.q2, 430, bitmap.getWidth() - 20, 522);
                        sf7VarArr2222222[1].p(430, 560, 522);
                        sf7VarArr2222222[1].draw(canvas);
                        sf7VarArr2222222[0].setBounds(20, v18.t5, 399, 415);
                        sf7VarArr2222222[0].p(v18.t5, 560, 522);
                        sf7VarArr2222222[0].draw(canvas);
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
                        File file222222222 = new File(kj4.A(4), "-2147483648_" + hwa.p() + ".jpg");
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222222222));
                        hwa.x();
                        str = file222222222.getAbsolutePath();
                        cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
                    }
                }
                i11 = i10 == 0 ? i10 : i2;
                if (h6cVar != null) {
                }
                if (i13 == 0) {
                }
                i14 = i13;
                if (i14 != 0) {
                }
                if (h6cVar == null) {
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
                j6c.A1(F02, mutate);
                mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                j6c.A1(F02, mutate2);
                mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                j6c.A1(F04, mutate3);
                int i332222222 = i19;
                mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                j6c.A1(F04, mutate4);
                i25 = 2;
                sf7VarArr = new sf7[2];
                i6cVar = i6cVar2;
                i26 = 0;
                while (true) {
                    int i342222222 = i25;
                    if (i26 >= i25) {
                    }
                    th = th5;
                    r10 = 0;
                    z = true;
                    str3 = r10;
                    pj4.g(th, z);
                    str2 = str3;
                    str = str2;
                    cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
                    j6c.A1(i35 == 0 ? F05 : F06, x5cVar);
                    i26 = i35 + 1;
                    i25 = i342222222;
                    sf7VarArr = sf7VarArr3;
                }
                sf7[] sf7VarArr22222222 = sf7VarArr;
                RectF rectF2222222 = new RectF();
                if (h6cVar != null) {
                }
                if (i22 != 0) {
                }
                if (!z2) {
                }
                paint.setColor(F0);
                canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                if (mutate != null) {
                }
                if (mutate2 != null) {
                }
                sf7VarArr22222222[1].setBounds(v18.q2, v18.s3, bitmap.getWidth() - 20, v18.e5);
                sf7VarArr22222222[1].p(0, 560, 522);
                sf7VarArr22222222[1].draw(canvas);
                sf7VarArr22222222[1].setBounds(v18.q2, 430, bitmap.getWidth() - 20, 522);
                sf7VarArr22222222[1].p(430, 560, 522);
                sf7VarArr22222222[1].draw(canvas);
                sf7VarArr22222222[0].setBounds(20, v18.t5, 399, 415);
                sf7VarArr22222222[0].p(v18.t5, 560, 522);
                sf7VarArr22222222[0].draw(canvas);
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
                File file2222222222 = new File(kj4.A(4), "-2147483648_" + hwa.p() + ".jpg");
                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222222222));
                hwa.x();
                str = file2222222222.getAbsolutePath();
                cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
            }
        }
        if (i8 != 0) {
            i3 = i8;
        }
        if (h6cVar == null) {
        }
        if (i9 == 0) {
        }
        i10 = i9;
        if (i10 == 0) {
        }
        if (h6cVar != null) {
        }
        if (i13 == 0) {
        }
        i14 = i13;
        if (i14 != 0) {
        }
        if (h6cVar == null) {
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
        j6c.A1(F02, mutate);
        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
        j6c.A1(F02, mutate2);
        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
        j6c.A1(F04, mutate3);
        int i3322222222 = i19;
        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
        j6c.A1(F04, mutate4);
        i25 = 2;
        sf7VarArr = new sf7[2];
        i6cVar = i6cVar2;
        i26 = 0;
        while (true) {
            int i3422222222 = i25;
            if (i26 >= i25) {
            }
            th = th5;
            r10 = 0;
            z = true;
            str3 = r10;
            pj4.g(th, z);
            str2 = str3;
            str = str2;
            cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
            j6c.A1(i35 == 0 ? F05 : F06, x5cVar);
            i26 = i35 + 1;
            i25 = i3422222222;
            sf7VarArr = sf7VarArr3;
        }
        sf7[] sf7VarArr222222222 = sf7VarArr;
        RectF rectF22222222 = new RectF();
        if (h6cVar != null) {
        }
        if (i22 != 0) {
        }
        if (!z2) {
        }
        paint.setColor(F0);
        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
        if (mutate != null) {
        }
        if (mutate2 != null) {
        }
        sf7VarArr222222222[1].setBounds(v18.q2, v18.s3, bitmap.getWidth() - 20, v18.e5);
        sf7VarArr222222222[1].p(0, 560, 522);
        sf7VarArr222222222[1].draw(canvas);
        sf7VarArr222222222[1].setBounds(v18.q2, 430, bitmap.getWidth() - 20, 522);
        sf7VarArr222222222[1].p(430, 560, 522);
        sf7VarArr222222222[1].draw(canvas);
        sf7VarArr222222222[0].setBounds(20, v18.t5, 399, 415);
        sf7VarArr222222222[0].p(v18.t5, 560, 522);
        sf7VarArr222222222[0].draw(canvas);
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
        File file22222222222 = new File(kj4.A(4), "-2147483648_" + hwa.p() + ".jpg");
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222222222));
        hwa.x();
        str = file22222222222.getAbsolutePath();
        cm.f3(new q65((Object) ep7Var, (Object) str, (Object) str4, (Object) h6cVar, (Object) i6cVar, (byte) 21));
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
        sr7 sr7Var = (sr7) this.b;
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
                            sr7Var.p(e, z);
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
                    Typeface typeface = cm.a;
                    byte[] bArr3 = new byte[16];
                    System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                    encryptedChat.key_hash = bArr3;
                }
                SQLitePreparedStatement executeFast2 = sr7Var.b.executeFast("REPLACE INTO enc_chats VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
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
                                sr7Var.p(e, z);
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
                        executeFast2.bindString(3, sr7.L(user));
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
                        executeFast = sr7Var.b.executeFast("REPLACE INTO dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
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
            sr7Var.p(e, z);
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
        byte b;
        aqb aqbVar;
        File file;
        ArrayList arrayList;
        TL_stories.StoryItem storyItem;
        TLRPC.Photo photo;
        jub jubVar;
        sl8 sl8Var = (sl8) this.b;
        Activity activity = (Activity) this.c;
        kub kubVar = (kub) this.d;
        vl8 vl8Var = (vl8) this.e;
        qtb D = qtb.D(activity, sl8Var.x.g2);
        u40 u40Var = sl8Var.x.q2;
        long j = (u40Var == null || (jubVar = (jub) u40Var.c) == null) ? 0L : jubVar.currentPosition;
        qw3 qw3Var = ep7.s1(sl8Var.x.g2).O1().w;
        TL_stories.StoryItem storyItem2 = sl8Var.x.s1.a;
        long j2 = storyItem2.dialogId;
        ArrayList arrayList2 = qw3Var.b;
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            b = 1;
            if (i >= size) {
                aqbVar = null;
                break;
            }
            Object obj = arrayList2.get(i);
            i++;
            aqbVar = (aqb) obj;
            if (aqbVar.g && storyItem2.id == aqbVar.f && j2 == aqbVar.e) {
                TLRPC.MessageMedia messageMedia = storyItem2.media;
                TLRPC.Document document = messageMedia.document;
                arrayList = arrayList2;
                storyItem = storyItem2;
                if ((document == null || document.id == aqbVar.H) && ((photo = messageMedia.photo) == null || photo.id == aqbVar.I)) {
                    break;
                }
            } else {
                arrayList = arrayList2;
                storyItem = storyItem2;
            }
            storyItem2 = storyItem;
            arrayList2 = arrayList;
        }
        aqbVar.h = true;
        if (aqbVar == null || aqbVar.u || (file = aqbVar.L) == null || !file.exists()) {
            aqbVar = aqb.n(sl8Var.x.s1.f(), sl8Var.x.s1.a);
            aqbVar.e = sl8Var.x.f1;
        }
        aqb g = aqbVar.g();
        if (sl8Var.x.u0()) {
            xl8 xl8Var = sl8Var.x;
            g.J0 = xl8Var.f1;
            g.L0 = ep7.o5(xl8Var.s1.a.media);
            onb onbVar = kubVar.R0;
            if (onbVar instanceof inb) {
                g.K0 = ((inb) onbVar).E;
            }
        }
        D.S(mtb.d(kubVar), g, j);
        D.U = new jl8(sl8Var, (byte) 2);
        D.V = new kl8(sl8Var, vl8Var, b);
    }

    private final void d() {
        sl8 sl8Var = (sl8) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        yvc yvcVar = (yvc) this.e;
        xl8 xl8Var = sl8Var.x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            ep7.s1(xl8Var.g2).k4(tL_stories_stories.users, false);
            ep7.s1(xl8Var.g2).d4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    yvcVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        yvcVar.a(null);
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        p07 p07Var = (p07) this.d;
        String str = (String) this.b;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        if (p07Var.g != null) {
            try {
                new File(p07Var.g).delete();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        p07Var.d = -1L;
        p07Var.g = str;
        p07Var.e = null;
        p07Var.f = null;
        photoViewer.s5.b.setLoading(false);
        ps8 ps8Var = photoViewer.d;
        if (ps8Var != null) {
            ps8Var.X(photoViewer.R4);
        }
        wq8 wq8Var = photoViewer.k1;
        if (wq8Var != null) {
            wq8Var.setImage(bitmap);
        }
        photoViewer.o2(0);
        CheckBox checkBox = photoViewer.R0;
        if (checkBox.y) {
            return;
        }
        checkBox.callOnClick();
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        p07 p07Var = (p07) this.d;
        p07 p07Var2 = (p07) this.e;
        String str = (String) this.b;
        Drawable[] drawableArr = PhotoViewer.i9;
        Bitmap decodeFile = BitmapFactory.decodeFile(p07Var.I);
        if (decodeFile == null) {
            cm.f3(new hp8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(p07Var2.I, iArr, 0L);
        int max = Math.max(iArr[1], p07Var2.F);
        int max2 = Math.max(iArr[2], p07Var2.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(cm.M(26.0f), cm.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            cm.f3(new j37((Object) photoViewer, (Object) p07Var2, (Object) createBitmap2, str, (byte) 22));
        } catch (Exception e) {
            pj4.g(e, true);
            cm.f3(new hp8(photoViewer, (byte) 5));
        }
    }

    private final void g() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        bq8 bq8Var = (bq8) this.e;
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
            bq8Var.run();
        }
    }

    private final void h() {
        pq8 pq8Var = (pq8) this.b;
        TLObject tLObject = (TLObject) this.c;
        ztc ztcVar = (ztc) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = pq8Var.b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.X;
            ArrayList arrayList = photoViewer.h7;
            ep7.s1(i).k4(tL_photos_photo.users, false);
            TLRPC.User X1 = ep7.s1(photoViewer.X).X1(Long.valueOf(ztcVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (X1 != null) {
                    X1.photo.photo_id = tL_photos_photo.photo.id;
                    ztcVar.v(X1);
                    ztcVar.u(true);
                }
            }
        }
    }

    private final void i() {
        f29 f29Var = (f29) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        aqb aqbVar = (aqb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        tn0 tn0Var = f29Var.K;
        Bitmap bitmap = f29Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            f29Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        f29Var.a = bitmap2;
        if (aqbVar != null && !aqbVar.c && aqbVar.K && bitmap2 != null) {
            aqbVar.k0 = bitmap2.getWidth();
            aqbVar.l0 = f29Var.a.getHeight();
            aqbVar.z();
        }
        if (zArr[0] && aqbVar != null && tn0Var != null && f29Var.a != null) {
            tn0Var.e();
            tn0Var.f(aqbVar.b(0.2f, f29Var.a), false);
            zrb zrbVar = f29Var.w;
            if (zrbVar != null) {
                zrbVar.run();
            }
        }
        f29Var.r();
        f29Var.invalidate();
    }

    private final void j() {
        ((PrivacyControlActivity) this.b).L0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0777  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x07f7  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x080c  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0822  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x07ca  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x07e3  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x07c6  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x077a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        Bundle bundle;
        uz5 uz5Var;
        Bundle bundle2;
        boolean z;
        boolean z2;
        Integer num;
        ArrayList arrayList;
        Bundle bundle3;
        CharSequence charSequence;
        Bundle bundle4;
        Bundle bundle5;
        char c;
        CharSequence charSequence2;
        int i;
        ep7 ep7Var;
        int i2;
        cu6 cu6Var;
        SparseBooleanArray sparseBooleanArray;
        SparseArray sparseArray;
        SQLitePreparedStatement sQLitePreparedStatement;
        int i3;
        TLRPC.Chat M0;
        String a0;
        w41 I;
        ki8 ki8Var;
        ki8 ki8Var2;
        byte b = 4;
        String str = "";
        char c2 = 2;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r11 = null;
        TLRPC.User user = null;
        sQLitePreparedStatement2 = null;
        byte b2 = 1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                String str2 = (String) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                sga sgaVar = (sga) this.e;
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                String lowerCase = str2.toLowerCase();
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    if (((TLRPC.TL_messages_stickerSet) arrayList2.get(i5)).keywords != null) {
                        ArrayList<TLRPC.TL_stickerKeyword> arrayList6 = ((TLRPC.TL_messages_stickerSet) arrayList2.get(i5)).keywords;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            for (int i7 = 0; i7 < arrayList6.get(i6).keyword.size(); i7++) {
                                String str3 = arrayList6.get(i6).keyword.get(i7);
                                if (lowerCase.equals(str3)) {
                                    arrayList4.add(Long.valueOf(arrayList6.get(i6).document_id));
                                } else if (lowerCase.contains(str3) || str3.contains(lowerCase)) {
                                    arrayList5.add(Long.valueOf(arrayList6.get(i6).document_id));
                                }
                            }
                        }
                    }
                }
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    if ((arrayList3.get(i8) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList3.get(i8)).keywords != null) {
                        ArrayList<TLRPC.TL_stickerKeyword> arrayList7 = ((TLRPC.TL_stickerSetFullCovered) arrayList3.get(i8)).keywords;
                        for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                            for (int i10 = 0; i10 < arrayList7.get(i9).keyword.size(); i10++) {
                                String str4 = arrayList7.get(i9).keyword.get(i10);
                                if (lowerCase.equals(str4)) {
                                    arrayList4.add(Long.valueOf(arrayList7.get(i9).document_id));
                                } else if (lowerCase.contains(str4) || str4.contains(lowerCase)) {
                                    arrayList5.add(Long.valueOf(arrayList7.get(i9).document_id));
                                }
                            }
                        }
                    }
                }
                arrayList4.addAll(arrayList5);
                sgaVar.a(arrayList4);
                return;
            case 1:
                w97 w97Var = (w97) this.b;
                nt9 nt9Var = (nt9) this.c;
                try {
                    nt9Var.m(w97Var.b((v87) this.d, (vw6) this.e));
                    return;
                } catch (RuntimeException e) {
                    nt9Var.l(e);
                    return;
                }
            case 2:
                Bitmap bitmap2 = null;
                u80 u80Var = (u80) this.b;
                AtomicInteger atomicInteger = (AtomicInteger) this.e;
                ArrayList arrayList8 = (ArrayList) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                if (atomicInteger.incrementAndGet() == arrayList8.size()) {
                    ArrayList arrayList10 = new ArrayList();
                    int i11 = 0;
                    while (i11 < arrayList9.size()) {
                        uj6 uj6Var = (uj6) arrayList9.get(i11);
                        if (uj6Var != null) {
                            try {
                                bitmap = (Bitmap) l9f.a(uj6Var);
                            } catch (CancellationException | ExecutionException e2) {
                                v0e.c("MediaSessionLegacyStub", "Failed to get bitmap", e2);
                            }
                            g57 g57Var = (g57) arrayList8.get(i11);
                            int i12 = je6.a;
                            String str5 = !g57Var.a.equals("") ? bitmap2 : g57Var.a;
                            o57 o57Var = g57Var.d;
                            Bitmap bitmap3 = bitmap == null ? bitmap : bitmap2;
                            bundle = o57Var.K;
                            CharSequence charSequence3 = o57Var.a;
                            CharSequence charSequence4 = o57Var.g;
                            CharSequence charSequence5 = o57Var.f;
                            uz5Var = o57Var.L;
                            Integer num2 = o57Var.J;
                            Integer num3 = o57Var.q;
                            char c3 = c2;
                            if (bundle != null) {
                                bundle = new Bundle(bundle);
                            }
                            bundle2 = bundle;
                            z = num3 == null && num3.intValue() != -1;
                            z2 = num2 == null;
                            if (!z || z2) {
                                Bundle bundle6 = bundle2 != null ? new Bundle() : bundle2;
                                if (z) {
                                    num = num2;
                                    arrayList = arrayList8;
                                } else {
                                    num3.getClass();
                                    int intValue = num3.intValue();
                                    num = num2;
                                    arrayList = arrayList8;
                                    bundle6.putLong("android.media.extra.BT_FOLDER_TYPE", je6.a(intValue));
                                }
                                if (z2) {
                                    num.getClass();
                                    bundle6.putLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num.intValue());
                                }
                                bundle3 = bundle6;
                            } else {
                                bundle3 = bundle2;
                                arrayList = arrayList8;
                            }
                            if (!uz5Var.isEmpty()) {
                                if (bundle3 == null) {
                                    bundle3 = new Bundle();
                                }
                                bundle3.putStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST", new ArrayList<>(uz5Var));
                            }
                            charSequence = o57Var.e;
                            if (charSequence == null) {
                                if (bundle3 == null) {
                                    bundle3 = new Bundle();
                                }
                                bundle3.putCharSequence("androidx.media3.mediadescriptioncompat.title", charSequence3);
                                bundle5 = bundle3;
                            } else {
                                int i13 = 3;
                                CharSequence[] charSequenceArr = new CharSequence[3];
                                int i14 = 0;
                                int i15 = 0;
                                while (true) {
                                    if (i14 < i13) {
                                        String[] strArr = p57.d;
                                        bundle4 = bundle3;
                                        if (i15 < strArr.length) {
                                            int i16 = i15 + 1;
                                            String str6 = strArr[i15];
                                            str6.getClass();
                                            switch (str6.hashCode()) {
                                                case -1853648227:
                                                    if (str6.equals("android.media.metadata.ARTIST")) {
                                                        c = 0;
                                                        break;
                                                    }
                                                    c = 65535;
                                                    break;
                                                case -1850878751:
                                                    if (str6.equals("android.media.metadata.AUTHOR")) {
                                                        c = 1;
                                                        break;
                                                    }
                                                    c = 65535;
                                                    break;
                                                case -1224124471:
                                                    if (str6.equals("android.media.metadata.WRITER")) {
                                                        c = c3;
                                                        break;
                                                    }
                                                    c = 65535;
                                                    break;
                                                case 194702059:
                                                    if (str6.equals("android.media.metadata.DISPLAY_SUBTITLE")) {
                                                        c = 3;
                                                        break;
                                                    }
                                                    c = 65535;
                                                    break;
                                                case 1058837545:
                                                    if (str6.equals("android.media.metadata.DISPLAY_DESCRIPTION")) {
                                                        c = 4;
                                                        break;
                                                    }
                                                    c = 65535;
                                                    break;
                                                case 1684534006:
                                                    if (str6.equals("android.media.metadata.COMPOSER")) {
                                                        c = 5;
                                                        break;
                                                    }
                                                    c = 65535;
                                                    break;
                                                case 1879671865:
                                                    if (str6.equals("android.media.metadata.ALBUM")) {
                                                        c = 6;
                                                        break;
                                                    }
                                                    c = 65535;
                                                    break;
                                                case 1897146402:
                                                    if (str6.equals("android.media.metadata.TITLE")) {
                                                        c = 7;
                                                        break;
                                                    }
                                                    c = 65535;
                                                    break;
                                                case 1965214221:
                                                    if (str6.equals("android.media.metadata.ALBUM_ARTIST")) {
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
                                                    charSequence2 = o57Var.b;
                                                    break;
                                                case 1:
                                                default:
                                                    charSequence2 = null;
                                                    break;
                                                case 2:
                                                    charSequence2 = o57Var.A;
                                                    break;
                                                case 3:
                                                    charSequence2 = charSequence5;
                                                    break;
                                                case 4:
                                                    charSequence2 = charSequence4;
                                                    break;
                                                case 5:
                                                    charSequence2 = o57Var.B;
                                                    break;
                                                case 6:
                                                    charSequence2 = o57Var.c;
                                                    break;
                                                case 7:
                                                    charSequence2 = charSequence3;
                                                    break;
                                                case '\b':
                                                    charSequence2 = o57Var.d;
                                                    break;
                                            }
                                            if (!TextUtils.isEmpty(charSequence2)) {
                                                charSequenceArr[i14] = charSequence2;
                                                i14++;
                                            }
                                            i15 = i16;
                                            bundle3 = bundle4;
                                            i13 = 3;
                                        }
                                    } else {
                                        bundle4 = bundle3;
                                    }
                                }
                                charSequence = charSequenceArr[0];
                                charSequence5 = charSequenceArr[1];
                                charSequence4 = charSequenceArr[c3];
                                bundle5 = bundle4;
                            }
                            arrayList10.add(new m97(new o47(str5, charSequence, charSequence5, charSequence4, bitmap3, o57Var.n, bundle5, g57Var.f.a), i11 != -1 ? -1L : i11));
                            i11++;
                            arrayList8 = arrayList;
                            c2 = c3;
                            bitmap2 = null;
                        }
                        bitmap = bitmap2;
                        g57 g57Var2 = (g57) arrayList8.get(i11);
                        int i122 = je6.a;
                        if (!g57Var2.a.equals("")) {
                        }
                        o57 o57Var2 = g57Var2.d;
                        if (bitmap == null) {
                        }
                        bundle = o57Var2.K;
                        CharSequence charSequence32 = o57Var2.a;
                        CharSequence charSequence42 = o57Var2.g;
                        CharSequence charSequence52 = o57Var2.f;
                        uz5Var = o57Var2.L;
                        Integer num22 = o57Var2.J;
                        Integer num32 = o57Var2.q;
                        char c32 = c2;
                        if (bundle != null) {
                        }
                        bundle2 = bundle;
                        if (num32 == null) {
                        }
                        if (num22 == null) {
                        }
                        if (z) {
                        }
                        if (bundle2 != null) {
                        }
                        if (z) {
                        }
                        if (z2) {
                        }
                        bundle3 = bundle6;
                        if (!uz5Var.isEmpty()) {
                        }
                        charSequence = o57Var2.e;
                        if (charSequence == null) {
                        }
                        arrayList10.add(new m97(new o47(str5, charSequence, charSequence52, charSequence42, bitmap3, o57Var2.n, bundle5, g57Var2.f.a), i11 != -1 ? -1L : i11));
                        i11++;
                        arrayList8 = arrayList;
                        c2 = c32;
                        bitmap2 = null;
                    }
                    ((na7) u80Var.e).p.X(arrayList10);
                    return;
                }
                return;
            case 3:
                w97 w97Var2 = (w97) this.b;
                kb7 kb7Var = (kb7) this.c;
                v87 v87Var = (v87) this.d;
                List list = (List) this.e;
                if (w97Var2.i()) {
                    return;
                }
                w97Var2.t();
                kb7Var.a(w97Var2.t, v87Var, list);
                return;
            case 4:
                pb7 pb7Var = (pb7) this.b;
                w97 w97Var3 = (w97) this.c;
                v87 v87Var2 = (v87) this.d;
                kv5 kv5Var = (kv5) this.e;
                if (w97Var3.i()) {
                    pb7Var.c.remove(v87Var2);
                    tkf.a(kv5Var);
                    return;
                } else {
                    uj6 l = w97Var3.l(v87Var2);
                    l.b(new a15((Object) l, (Object) new zjd(pb7Var, v87Var2, w97Var3, kv5Var, false, (byte) 8), (byte) 0), new zh2(pb7Var, b));
                    return;
                }
            case 5:
                w97 w97Var4 = (w97) this.b;
                msa msaVar = (msa) this.c;
                kx2 kx2Var = (kx2) this.d;
                uj6 uj6Var2 = (uj6) this.e;
                if (w97Var4.i()) {
                    msaVar.l(null);
                    return;
                }
                try {
                    kx2Var.accept(uj6Var2);
                    msaVar.l(null);
                    return;
                } catch (Throwable th) {
                    msaVar.m(th);
                    return;
                }
            case 6:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                f71 f71Var = (f71) this.c;
                t81 t81Var = (t81) this.d;
                Runnable runnable = (Runnable) this.e;
                if (tL_error != null) {
                    d51.Y().g0(tL_error, false);
                    return;
                }
                f71Var.setLoading(false);
                t81Var.dismiss();
                xv2.v(null, 2131746651, d51.Y(), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 7:
                bj7 bj7Var = (bj7) this.c;
                wm1 wm1Var = (wm1) this.d;
                String str7 = (String) this.b;
                ly lyVar = (ly) this.e;
                ej7 ej7Var = bj7Var.w.d;
                if (wm1Var != null) {
                    ej7Var.w.p(str7, wm1Var);
                    if (!lyVar.b && (i = lyVar.a) >= 0) {
                        View m = ej7Var.h.m(i);
                        if (m instanceof yib) {
                            bj7Var.r.e = wm1Var;
                            yib yibVar = (yib) m;
                            yibVar.b.x0.d(false, false);
                            yibVar.g(false);
                        }
                    }
                }
                bj7Var.f();
                return;
            case 8:
                ep7 ep7Var2 = (ep7) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.d;
                cu6 cu6Var2 = (cu6) this.e;
                if (!arrayList11.isEmpty()) {
                    cm.f3(new qs6((Object) ep7Var2, (Object) arrayList11, (Object) updates_difference, (byte) 29));
                }
                ep7Var2.getMessagesStorage().n1(updates_difference.new_messages, true, false, false, ep7Var2.getDownloadController().l(), false, 0, 0L);
                for (int i17 = 0; i17 < cu6Var2.m(); i17++) {
                    long j = cu6Var2.j(i17);
                    ArrayList arrayList12 = (ArrayList) cu6Var2.n(i17);
                    ep7Var2.getMediaDataController().Z0(arrayList12, j, 0, 0L, new xj7(ep7Var2, j, arrayList12, (byte) 4), 0, null);
                }
                return;
            case 9:
                ep7 ep7Var3 = (ep7) this.b;
                TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) this.c;
                cu6 cu6Var3 = (cu6) this.d;
                cu6 cu6Var4 = (cu6) this.e;
                SparseBooleanArray sparseBooleanArray2 = ep7Var3.a2;
                SparseBooleanArray sparseBooleanArray3 = ep7Var3.Z1;
                cu6 cu6Var5 = ep7Var3.Y;
                SparseArray sparseArray2 = ep7Var3.a0;
                cu6 cu6Var6 = ep7Var3.X;
                cu6 cu6Var7 = ep7Var3.W;
                ArrayList arrayList13 = ep7Var3.y;
                ep7Var3.j2 = false;
                ep7Var3.n(messages_dialogs.dialogs);
                l47 mediaDataController = ep7Var3.getMediaDataController();
                mediaDataController.G(false);
                mediaDataController.M0();
                ep7Var3.k4(messages_dialogs.users, false);
                ep7Var3.d4(messages_dialogs.chats, false);
                int i18 = 0;
                while (i18 < arrayList13.size()) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList13.get(i18);
                    l47 l47Var = mediaDataController;
                    if (gl3.B(dialog.id)) {
                        sparseBooleanArray = sparseBooleanArray3;
                    } else {
                        cu6Var7.l(dialog.id);
                        ArrayList arrayList14 = (ArrayList) cu6Var6.f(dialog.id);
                        sparseBooleanArray = sparseBooleanArray3;
                        cu6Var6.l(dialog.id);
                        if (arrayList14 != null) {
                            int i19 = 0;
                            while (i19 < arrayList14.size()) {
                                ug7 ug7Var = (ug7) arrayList14.get(i19);
                                if (ug7Var != null) {
                                    SparseArray sparseArray3 = sparseArray2;
                                    if (ug7Var.k.peer_id.channel_id == 0) {
                                        sparseArray = sparseArray3;
                                        sparseArray.remove(ug7Var.f1());
                                    } else {
                                        sparseArray = sparseArray3;
                                    }
                                    long j2 = ug7Var.k.random_id;
                                    if (j2 != 0) {
                                        cu6Var5.l(j2);
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                }
                                i19++;
                                sparseArray2 = sparseArray;
                            }
                        }
                    }
                    i18++;
                    sparseBooleanArray3 = sparseBooleanArray;
                    sparseArray2 = sparseArray2;
                    mediaDataController = l47Var;
                }
                l47 l47Var2 = mediaDataController;
                SparseBooleanArray sparseBooleanArray4 = sparseBooleanArray3;
                SparseArray sparseArray4 = sparseArray2;
                int i20 = 0;
                while (i20 < cu6Var3.m()) {
                    long j3 = cu6Var3.j(i20);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) cu6Var3.n(i20);
                    SparseBooleanArray sparseBooleanArray5 = sparseBooleanArray4;
                    int i21 = i20;
                    l47Var2.C1(dialog2.id, 0L, dialog2.draft);
                    TLRPC.DraftMessage draftMessage = dialog2.draft;
                    if (draftMessage instanceof TLRPC.TL_draftMessage) {
                        l47Var2.V1(dialog2.id, 0L, draftMessage, null, false);
                    }
                    cu6Var7.k(j3, dialog2);
                    ArrayList arrayList15 = (ArrayList) cu6Var4.f(dialog2.id);
                    cu6Var6.k(j3, arrayList15);
                    if (arrayList15 != null) {
                        int i22 = 0;
                        while (i22 < arrayList15.size()) {
                            ug7 ug7Var2 = (ug7) arrayList15.get(i22);
                            if (ug7Var2 != null) {
                                i2 = i22;
                                cu6Var = cu6Var3;
                                if (ug7Var2.k.peer_id.channel_id == 0) {
                                    sparseArray4.put(ug7Var2.f1(), ug7Var2);
                                    ep7Var3.R = Math.min(ep7Var3.R, ug7Var2.k.date);
                                    long j4 = ug7Var2.k.random_id;
                                    if (j4 != 0) {
                                        cu6Var5.k(j4, ug7Var2);
                                    }
                                }
                            } else {
                                i2 = i22;
                                cu6Var = cu6Var3;
                            }
                            i22 = i2 + 1;
                            cu6Var3 = cu6Var;
                        }
                    }
                    ep7Var3.o4.d(j3);
                    i20 = i21 + 1;
                    sparseBooleanArray4 = sparseBooleanArray5;
                    cu6Var3 = cu6Var3;
                }
                SparseBooleanArray sparseBooleanArray6 = sparseBooleanArray4;
                arrayList13.clear();
                int m2 = cu6Var7.m();
                for (int i23 = 0; i23 < m2; i23++) {
                    TLRPC.Dialog dialog3 = (TLRPC.Dialog) cu6Var7.n(i23);
                    if (ep7Var3.z0.h(dialog3.id) < 0) {
                        arrayList13.add(dialog3);
                    }
                }
                ep7Var3.i5(null);
                sparseBooleanArray6.put(0, true);
                sparseBooleanArray2.put(0, false);
                sparseBooleanArray6.put(1, true);
                sparseBooleanArray2.put(1, false);
                int m3 = ep7Var3.getUserConfig().m(0);
                long[] g = ep7Var3.getUserConfig().g(0);
                if (m3 < 400) {
                    long j5 = g[0];
                    if (j5 != -1 && j5 != 2147483647L) {
                        ep7Var = ep7Var3;
                        ep7Var.d3(0, 0, 100, false, null);
                        ep7Var.getNotificationCenter().k(3, new Object[0]);
                        return;
                    }
                }
                ep7Var = ep7Var3;
                ep7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 10:
                a();
                return;
            case 11:
                sr7 sr7Var = (sr7) this.b;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
                SparseIntArray sparseIntArray = (SparseIntArray) this.e;
                sr7Var.getClass();
                try {
                    if (sr7.t0(longSparseIntArray)) {
                        i3 = 0;
                    } else {
                        SQLitePreparedStatement executeFast = sr7Var.b.executeFast("DELETE FROM unread_push_messages WHERE uid = ? AND mid <= ?");
                        int i24 = 0;
                        while (i24 < longSparseIntArray.size()) {
                            try {
                                long keyAt = longSparseIntArray.keyAt(i24);
                                int i25 = longSparseIntArray.get(keyAt);
                                SQLiteDatabase sQLiteDatabase = sr7Var.b;
                                Locale locale = Locale.US;
                                String str8 = "UPDATE messages_v2" + sr7Var.W + " SET read_state = read_state | 1 WHERE uid = %d AND mid > 0 AND mid <= %d AND read_state IN(0,2) AND out = 0";
                                Long valueOf = Long.valueOf(keyAt);
                                Integer valueOf2 = Integer.valueOf(i25);
                                int i26 = i4;
                                Object[] objArr = new Object[2];
                                objArr[i26] = valueOf;
                                objArr[1] = valueOf2;
                                sQLiteDatabase.executeFast(String.format(locale, str8, objArr)).stepThis().dispose();
                                executeFast.requery();
                                executeFast.bindLong(1, keyAt);
                                executeFast.bindInteger(2, i25);
                                executeFast.step();
                                i24++;
                                i4 = i26;
                            } catch (Exception e3) {
                                e = e3;
                                sQLitePreparedStatement = executeFast;
                                try {
                                    sr7Var.p(e, true);
                                    if (sQLitePreparedStatement == null) {
                                    }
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
                        i3 = i4;
                        executeFast.dispose();
                    }
                    if (!sr7.t0(longSparseIntArray2)) {
                        for (int i27 = i3; i27 < longSparseIntArray2.size(); i27++) {
                            long keyAt2 = longSparseIntArray2.keyAt(i27);
                            int i28 = longSparseIntArray2.get(keyAt2);
                            SQLiteDatabase sQLiteDatabase2 = sr7Var.b;
                            Locale locale2 = Locale.US;
                            sQLiteDatabase2.executeFast("UPDATE messages_v2 SET read_state = read_state | 1 WHERE uid = " + keyAt2 + " AND mid > 0 AND mid <= " + i28 + " AND read_state IN(0,2) AND out = 1").stepThis().dispose();
                        }
                    }
                    if (sparseIntArray != null) {
                        if ((sparseIntArray.size() == 0 ? 1 : i3) == 0) {
                            for (int i29 = i3; i29 < sparseIntArray.size(); i29++) {
                                long E = gl3.E(sparseIntArray.keyAt(i29));
                                int valueAt = sparseIntArray.valueAt(i29);
                                SQLitePreparedStatement executeFast2 = sr7Var.b.executeFast("UPDATE messages_v2 SET read_state = read_state | 1 WHERE uid = ? AND date <= ? AND read_state IN(0,2) AND out = 1");
                                try {
                                    executeFast2.requery();
                                    executeFast2.bindLong(1, E);
                                    executeFast2.bindInteger(2, valueAt);
                                    executeFast2.step();
                                    executeFast2.dispose();
                                } catch (Exception e4) {
                                    e = e4;
                                    sQLitePreparedStatement = executeFast2;
                                    sr7Var.p(e, true);
                                    if (sQLitePreparedStatement == null) {
                                        sQLitePreparedStatement.dispose();
                                        return;
                                    }
                                    return;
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
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = null;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = null;
                }
            case 12:
                b();
                return;
            case 13:
                sr7 sr7Var2 = (sr7) this.c;
                TLRPC.Document document = (TLRPC.Document) this.d;
                String str9 = (String) this.b;
                String str10 = (String) this.e;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = sr7Var2.b;
                        if (document != null) {
                            sQLitePreparedStatement2 = sQLiteDatabase3.executeFast("UPDATE web_recent_v3 SET document = ? WHERE image_url = ?");
                            sQLitePreparedStatement2.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(document.getObjectSize());
                            document.serializeToStream(nativeByteBuffer);
                            sQLitePreparedStatement2.bindByteBuffer(1, nativeByteBuffer);
                            sQLitePreparedStatement2.bindString(2, str9);
                            sQLitePreparedStatement2.step();
                            sQLitePreparedStatement2.dispose();
                            nativeByteBuffer.reuse();
                        } else {
                            sQLitePreparedStatement2 = sQLiteDatabase3.executeFast("UPDATE web_recent_v3 SET local_url = ? WHERE image_url = ?");
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindString(1, str10);
                            sQLitePreparedStatement2.bindString(2, str9);
                            sQLitePreparedStatement2.step();
                            sQLitePreparedStatement2.dispose();
                        }
                    } catch (Throwable th6) {
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th6;
                    }
                } catch (Exception e6) {
                    sr7Var2.p(e6, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 14:
                ((NativeInstance) this.b).lambda$onAudioLevelsUpdated$1((int[]) this.c, (float[]) this.d, (boolean[]) this.e);
                return;
            case 15:
                e08 e08Var = (e08) this.b;
                zu1 zu1Var = (zu1) this.c;
                TLObject tLObject = (TLObject) this.d;
                kf5 kf5Var = (kf5) this.e;
                zu1Var.c(false);
                if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                    e08Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    e08Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = gl3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user = e08Var.a().X1(Long.valueOf(n));
                    }
                }
                kf5Var.a(user);
                return;
            case 16:
                d48 d48Var = (d48) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                ArrayList arrayList18 = (ArrayList) this.e;
                ica icaVar = d48Var.h;
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = d48Var.n;
                if (notificationsCustomSettingsActivity.f) {
                    d48Var.f = null;
                    d48Var.d = arrayList16;
                    d48Var.e = arrayList17;
                    icaVar.f(arrayList18, null);
                    if (notificationsCustomSettingsActivity.f && !icaVar.e()) {
                        notificationsCustomSettingsActivity.c.c();
                    }
                    d48Var.f();
                    return;
                }
                return;
            case 17:
                OpusDred.lambda$whenReadyForGroupCall$0((boolean[]) this.b, (Runnable[]) this.c, (Runnable[]) this.d, (Runnable) this.e);
                return;
            case 18:
                p pVar = (p) this.b;
                aw5 aw5Var = (aw5) this.c;
                Activity activity = (Activity) this.d;
                TLRPC.Message message = (TLRPC.Message) this.e;
                pVar.e1 = true;
                pVar.j1 = 1;
                pVar.J0(aw5Var, activity);
                TLRPC.InputInvoice inputInvoice = pVar.f1;
                boolean z3 = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                boolean z4 = z3 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
                boolean z5 = z3 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
                if (!z3 && (ki8Var2 = pVar.d1) != null) {
                    ki8Var2.c(pVar.j1);
                }
                pVar.p0();
                if (z3 && (ki8Var = pVar.d1) != null) {
                    ki8Var.c(pVar.j1);
                }
                long m0 = pVar.m0();
                if (m0 > 0) {
                    str = muc.l(pVar.getMessagesController().X1(Long.valueOf(m0)));
                } else if (m0 < 0 && (M0 = pVar.getMessagesController().M0(Long.valueOf(-m0))) != null) {
                    str = M0.title;
                }
                long l0 = pVar.l0();
                int i30 = z3 ? (z4 || z5) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                String M02 = z3 ? on6.M0(z5 ? 2131744616 : z4 ? 2131744624 : 2131744683, null) : null;
                if (!z3) {
                    a0 = on6.a0(null, null, 2131747007, pVar.V0[0], pVar.u0);
                } else if (z5) {
                    a0 = on6.H(',', "StarsGiveawaySentPopupInfo", (int) l0);
                } else {
                    a0 = on6.K(z4 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) l0, ',', str);
                }
                SpannableStringBuilder V2 = cm.V2(a0);
                e S = LaunchActivity.S();
                if (S != null) {
                    d51 b0 = d51.b0(S);
                    if (m0 == 0 || M02 == null || z5) {
                        String str11 = M02;
                        I = str11 != null ? b0.I(i30, str11, V2) : b0.Q(i30, 36, V2);
                    } else {
                        I = b0.L(i30, M02, V2, on6.M0(2131743071, null), new qb7(b2, m0));
                    }
                    I.s = false;
                    I.j = 5000;
                    if (message != null) {
                        fb3 fb3Var = new fb3(pVar, I, z4, message, (byte) 3);
                        a41 a41Var = I.e;
                        if (a41Var != null) {
                            a41Var.setOnClickListener(fb3Var);
                        }
                    }
                    I.k(z5);
                    return;
                }
                return;
            case 19:
                ((p) this.b).s0((TLObject) this.c, (TLRPC.TL_error) this.d, (TL_account.getTmpPassword) this.e);
                return;
            case 20:
                c();
                return;
            case 21:
                d();
                return;
            case 22:
                e();
                return;
            case 23:
                f();
                return;
            case 24:
                g();
                return;
            case 25:
                h();
                return;
            case 26:
                ((wy8) this.b).j0((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_stars.updatePaidMessagesPrice) this.e);
                return;
            case 27:
                i();
                return;
            case 28:
                j();
                return;
            default:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                ee eeVar = (ee) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.e;
                privacySettingsActivity.getClass();
                try {
                    eeVar.dismiss();
                } catch (Exception e7) {
                    pj4.g(e7, true);
                }
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    privacySettingsActivity.U = true;
                    privacySettingsActivity.getContactsController().L = setaccountttl.ttl.days;
                    privacySettingsActivity.a.f();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ j37(u80 u80Var, AtomicInteger atomicInteger, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 2;
        this.b = u80Var;
        this.e = atomicInteger;
        this.c = arrayList;
        this.d = arrayList2;
    }

    public /* synthetic */ j37(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ j37(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = str;
        this.e = obj3;
    }

    public /* synthetic */ j37(PhotoViewer photoViewer, p07 p07Var, p07 p07Var2, String str) {
        this.a = (byte) 23;
        this.c = photoViewer;
        this.d = p07Var;
        this.e = p07Var2;
        this.b = str;
    }
}
