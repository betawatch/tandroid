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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class az6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ az6(a17 a17Var, gz6 gz6Var, ey6 ey6Var, rl5 rl5Var) {
        this.a = (byte) 3;
        this.c = a17Var;
        this.b = gz6Var;
        this.d = ey6Var;
        this.e = rl5Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(52:0|1|2|3|(2:273|274)|5|7|8|9|(3:11|12|13)(1:269)|14|(1:266)(2:17|(38:19|(1:21)(1:263)|(1:262)(2:24|(34:26|(1:28)(1:258)|(1:257)(2:31|(30:33|(1:35)(1:254)|(1:253)(2:38|(25:40|41|(5:184|185|(2:187|(14:189|190|191|192|193|194|(1:240)(4:198|199|200|201)|202|(1:236)(5:206|207|208|209|210)|211|212|(5:216|217|218|219|220)|230|228))|247|228)(1:43)|44|45|46|(9:47|(7:49|50|(1:52)(1:61)|53|54|(2:56|57)(2:59|60)|58)(1:70)|62|63|64|65|66|67|68)|71|(1:182)(1:77)|78|(2:(2:107|(1:109))(1:82)|83)(2:(7:115|116|(1:118)(6:171|172|173|174|175|176)|119|(5:123|(2:125|(1:126))|130|(1:132)(1:169)|(3:134|135|(2:137|138)))|170|(0))(1:113)|114)|(1:85)|86|(1:88)|(1:90)|91|(1:93)|(1:95)|97|98|99|100|101|67|68))|(1:251)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(1:73)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:256)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:260)(1:261)|(0)(0)|(0)|257|(0)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:265)|(0)(0)|(0)|262|(0)(0)|(0)(0)|(0)|257|(0)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x059d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x059f, code lost:
    
        xc4.g(r0, true);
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
    /* JADX WARN: Type inference failed for: r7v18, types: [gi7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        ?? r10;
        rd7 rd7Var;
        dve dveVar;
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
        q47[] q47VarArr;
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
        b4g d;
        rd7 rd7Var2 = (rd7) this.b;
        String str4 = (String) this.c;
        cve cveVar = (cve) this.d;
        dve dveVar2 = (dve) this.e;
        int i30 = eve.a;
        try {
            strArr = new String[1];
            T0 = eve.T0(new File(str4), null, strArr);
            if (cveVar != null) {
                try {
                    eve.D(T0, cveVar.b);
                } catch (Throwable th) {
                    th = th;
                    str3 = null;
                    z = true;
                    rd7Var = rd7Var2;
                    dveVar = dveVar2;
                }
            }
            i = eve.cm.get(eve.a5, -1);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            a = py2.a(560, 678);
            canvas = new Canvas(a);
            paint = new Paint();
            G0 = eve.G0(T0, eve.m8);
            G02 = eve.G0(T0, eve.p8);
            try {
                G03 = eve.G0(T0, eve.De);
                G04 = eve.G0(T0, eve.Ie);
                G05 = eve.G0(T0, eve.la);
                G06 = eve.G0(T0, eve.lb);
                T0.get(eve.ob);
                int i31 = T0.get(eve.ye);
                i2 = T0.get(eve.ze);
                i3 = i31;
                i4 = T0.get(eve.Ae);
                i5 = T0.get(eve.Be);
                if (cveVar != null) {
                    rd7Var = rd7Var2;
                    i6 = 0;
                    try {
                        i7 = (int) cveVar.j;
                    } catch (Throwable th2) {
                        th = th2;
                        dveVar = dveVar2;
                        r10 = 0;
                        z = true;
                        str3 = r10;
                        xc4.g(th, z);
                        str2 = str3;
                        str = str2;
                        pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
                    }
                } else {
                    rd7Var = rd7Var2;
                    i6 = 0;
                    i7 = 0;
                }
            } catch (Throwable th3) {
                th = th3;
                rd7Var = rd7Var2;
            }
        } catch (Throwable th4) {
            th = th4;
            r10 = 0;
            rd7Var = rd7Var2;
            dveVar = dveVar2;
        }
        if (i7 != 0 || cveVar == null) {
            i8 = i7;
        } else {
            i8 = i7;
            if (cveVar.j != 0) {
                i3 = i6;
                i9 = cveVar == null ? (int) cveVar.k : i6;
                if (i9 == 0 || cveVar == null) {
                    i10 = i9;
                } else {
                    i10 = i9;
                    if (cveVar.k != 0) {
                        i11 = i6;
                        if (cveVar != null) {
                            i12 = i11;
                            i13 = (int) cveVar.l;
                        } else {
                            i12 = i11;
                            i13 = i6;
                        }
                        if (i13 == 0 || cveVar == null) {
                            i14 = i13;
                        } else {
                            i14 = i13;
                            if (cveVar.l != 0) {
                                i4 = i6;
                                i15 = cveVar == null ? (int) cveVar.m : i6;
                                if (i15 == 0 || cveVar == null) {
                                    i16 = i15;
                                } else {
                                    i16 = i15;
                                    if (cveVar.m != 0) {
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
                                            if (cveVar != null) {
                                                if (!TextUtils.isEmpty(queryParameter)) {
                                                    i18 = i17;
                                                    strArr2 = strArr;
                                                    try {
                                                        int parseInt = Integer.parseInt(queryParameter.substring(i6, 6), 16) | (-16777216);
                                                        try {
                                                            cveVar.j = parseInt;
                                                            if (queryParameter.length() < 13 || !pm.U1(queryParameter.charAt(6))) {
                                                                i24 = parseInt;
                                                                i20 = i12;
                                                            } else {
                                                                i20 = Integer.parseInt(queryParameter.substring(7, 13), 16) | (-16777216);
                                                                i24 = parseInt;
                                                                try {
                                                                    cveVar.k = i20;
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    i19 = G03;
                                                                    i3 = i24;
                                                                    xc4.g(e, true);
                                                                    i21 = i20;
                                                                    i22 = i3;
                                                                    i23 = i4;
                                                                    int i32 = i18;
                                                                    mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                    eve.B1(G02, mutate);
                                                                    mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                    eve.B1(G02, mutate2);
                                                                    mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                    eve.B1(G04, mutate3);
                                                                    int i33 = i19;
                                                                    mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                    eve.B1(G04, mutate4);
                                                                    i25 = 2;
                                                                    q47VarArr = new q47[2];
                                                                    dveVar = dveVar2;
                                                                    i26 = 0;
                                                                    while (true) {
                                                                        int i34 = i25;
                                                                        if (i26 >= i25) {
                                                                        }
                                                                        th = th;
                                                                        r10 = 0;
                                                                        z = true;
                                                                        str3 = r10;
                                                                        xc4.g(th, z);
                                                                        str2 = str3;
                                                                        str = str2;
                                                                        pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
                                                                        eve.B1(r27 == 0 ? G05 : G06, r10);
                                                                        i26 = r27 + 1;
                                                                        i25 = i34;
                                                                        q47VarArr = r33;
                                                                    }
                                                                    q47[] q47VarArr2 = q47VarArr;
                                                                    RectF rectF = new RectF();
                                                                    if (cveVar != null) {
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
                                                                    q47VarArr2[1].setBounds(jq7.q2, jq7.s3, bitmap.getWidth() - 20, jq7.e5);
                                                                    q47VarArr2[1].o(0, 560, 522);
                                                                    q47VarArr2[1].draw(canvas);
                                                                    q47VarArr2[1].setBounds(jq7.q2, 430, bitmap.getWidth() - 20, 522);
                                                                    q47VarArr2[1].o(430, 560, 522);
                                                                    q47VarArr2[1].draw(canvas);
                                                                    q47VarArr2[0].setBounds(20, jq7.t5, 399, 415);
                                                                    q47VarArr2[0].o(jq7.t5, 560, 522);
                                                                    q47VarArr2[0].draw(canvas);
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
                                                                    File file2 = new File(sc4.B(4), "-2147483648_" + yda.p() + ".jpg");
                                                                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2));
                                                                    yda.z();
                                                                    str = file2.getAbsolutePath();
                                                                    pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
                                                                }
                                                            }
                                                            if (queryParameter.length() < 20 || !pm.U1(queryParameter.charAt(13))) {
                                                                i19 = G03;
                                                                i12 = i20;
                                                            } else {
                                                                int parseInt2 = Integer.parseInt(queryParameter.substring(14, 20), 16) | (-16777216);
                                                                i19 = G03;
                                                                i12 = i20;
                                                                try {
                                                                    cveVar.l = parseInt2;
                                                                    i4 = parseInt2;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    i4 = parseInt2;
                                                                    i20 = i12;
                                                                    i3 = i24;
                                                                    xc4.g(e, true);
                                                                    i21 = i20;
                                                                    i22 = i3;
                                                                    i23 = i4;
                                                                    int i322 = i18;
                                                                    mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                    eve.B1(G02, mutate);
                                                                    mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                    eve.B1(G02, mutate2);
                                                                    mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                    eve.B1(G04, mutate3);
                                                                    int i332 = i19;
                                                                    mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                    eve.B1(G04, mutate4);
                                                                    i25 = 2;
                                                                    q47VarArr = new q47[2];
                                                                    dveVar = dveVar2;
                                                                    i26 = 0;
                                                                    while (true) {
                                                                        int i342 = i25;
                                                                        if (i26 >= i25) {
                                                                        }
                                                                        th = th;
                                                                        r10 = 0;
                                                                        z = true;
                                                                        str3 = r10;
                                                                        xc4.g(th, z);
                                                                        str2 = str3;
                                                                        str = str2;
                                                                        pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
                                                                        eve.B1(r27 == 0 ? G05 : G06, r10);
                                                                        i26 = r27 + 1;
                                                                        i25 = i342;
                                                                        q47VarArr = r33;
                                                                    }
                                                                    q47[] q47VarArr22 = q47VarArr;
                                                                    RectF rectF2 = new RectF();
                                                                    if (cveVar != null) {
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
                                                                    q47VarArr22[1].setBounds(jq7.q2, jq7.s3, bitmap.getWidth() - 20, jq7.e5);
                                                                    q47VarArr22[1].o(0, 560, 522);
                                                                    q47VarArr22[1].draw(canvas);
                                                                    q47VarArr22[1].setBounds(jq7.q2, 430, bitmap.getWidth() - 20, 522);
                                                                    q47VarArr22[1].o(430, 560, 522);
                                                                    q47VarArr22[1].draw(canvas);
                                                                    q47VarArr22[0].setBounds(20, jq7.t5, 399, 415);
                                                                    q47VarArr22[0].o(jq7.t5, 560, 522);
                                                                    q47VarArr22[0].draw(canvas);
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
                                                                    File file22 = new File(sc4.B(4), "-2147483648_" + yda.p() + ".jpg");
                                                                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22));
                                                                    yda.z();
                                                                    str = file22.getAbsolutePath();
                                                                    pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
                                                                }
                                                            }
                                                            try {
                                                                if (queryParameter.length() == 27 && pm.U1(queryParameter.charAt(20))) {
                                                                    int parseInt3 = Integer.parseInt(queryParameter.substring(21), 16) | (-16777216);
                                                                    try {
                                                                        cveVar.m = parseInt3;
                                                                        i18 = parseInt3;
                                                                    } catch (Exception e4) {
                                                                        e = e4;
                                                                        i18 = parseInt3;
                                                                        i20 = i12;
                                                                        i3 = i24;
                                                                        xc4.g(e, true);
                                                                        i21 = i20;
                                                                        i22 = i3;
                                                                        i23 = i4;
                                                                        int i3222 = i18;
                                                                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                        eve.B1(G02, mutate);
                                                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                        eve.B1(G02, mutate2);
                                                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                        eve.B1(G04, mutate3);
                                                                        int i3322 = i19;
                                                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                        eve.B1(G04, mutate4);
                                                                        i25 = 2;
                                                                        q47VarArr = new q47[2];
                                                                        dveVar = dveVar2;
                                                                        i26 = 0;
                                                                        while (true) {
                                                                            int i3422 = i25;
                                                                            if (i26 >= i25) {
                                                                            }
                                                                            th = th;
                                                                            r10 = 0;
                                                                            z = true;
                                                                            str3 = r10;
                                                                            xc4.g(th, z);
                                                                            str2 = str3;
                                                                            str = str2;
                                                                            pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
                                                                            eve.B1(r27 == 0 ? G05 : G06, r10);
                                                                            i26 = r27 + 1;
                                                                            i25 = i3422;
                                                                            q47VarArr = r33;
                                                                        }
                                                                        q47[] q47VarArr222 = q47VarArr;
                                                                        RectF rectF22 = new RectF();
                                                                        if (cveVar != null) {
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
                                                                        q47VarArr222[1].setBounds(jq7.q2, jq7.s3, bitmap.getWidth() - 20, jq7.e5);
                                                                        q47VarArr222[1].o(0, 560, 522);
                                                                        q47VarArr222[1].draw(canvas);
                                                                        q47VarArr222[1].setBounds(jq7.q2, 430, bitmap.getWidth() - 20, 522);
                                                                        q47VarArr222[1].o(430, 560, 522);
                                                                        q47VarArr222[1].draw(canvas);
                                                                        q47VarArr222[0].setBounds(20, jq7.t5, 399, 415);
                                                                        q47VarArr222[0].o(jq7.t5, 560, 522);
                                                                        q47VarArr222[0].draw(canvas);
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
                                                                        File file222 = new File(sc4.B(4), "-2147483648_" + yda.p() + ".jpg");
                                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222));
                                                                        yda.z();
                                                                        str = file222.getAbsolutePath();
                                                                        pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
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
                                                        xc4.g(e, true);
                                                        i21 = i20;
                                                        i22 = i3;
                                                        i23 = i4;
                                                        int i32222 = i18;
                                                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                        eve.B1(G02, mutate);
                                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                        eve.B1(G02, mutate2);
                                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                        eve.B1(G04, mutate3);
                                                        int i33222 = i19;
                                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                        eve.B1(G04, mutate4);
                                                        i25 = 2;
                                                        q47VarArr = new q47[2];
                                                        dveVar = dveVar2;
                                                        i26 = 0;
                                                        while (true) {
                                                            int i34222 = i25;
                                                            if (i26 >= i25) {
                                                            }
                                                            th = th;
                                                            r10 = 0;
                                                            z = true;
                                                            str3 = r10;
                                                            xc4.g(th, z);
                                                            str2 = str3;
                                                            str = str2;
                                                            pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
                                                            eve.B1(r27 == 0 ? G05 : G06, r10);
                                                            i26 = r27 + 1;
                                                            i25 = i34222;
                                                            q47VarArr = r33;
                                                        }
                                                        q47[] q47VarArr2222 = q47VarArr;
                                                        RectF rectF222 = new RectF();
                                                        if (cveVar != null) {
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
                                                        q47VarArr2222[1].setBounds(jq7.q2, jq7.s3, bitmap.getWidth() - 20, jq7.e5);
                                                        q47VarArr2222[1].o(0, 560, 522);
                                                        q47VarArr2222[1].draw(canvas);
                                                        q47VarArr2222[1].setBounds(jq7.q2, 430, bitmap.getWidth() - 20, 522);
                                                        q47VarArr2222[1].o(430, 560, 522);
                                                        q47VarArr2222[1].draw(canvas);
                                                        q47VarArr2222[0].setBounds(20, jq7.t5, 399, 415);
                                                        q47VarArr2222[0].o(jq7.t5, 560, 522);
                                                        q47VarArr2222[0].draw(canvas);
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
                                                        File file2222 = new File(sc4.B(4), "-2147483648_" + yda.p() + ".jpg");
                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222));
                                                        yda.z();
                                                        str = file2222.getAbsolutePath();
                                                        pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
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
                                        eve.B1(G02, mutate);
                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                        eve.B1(G02, mutate2);
                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                        eve.B1(G04, mutate3);
                                        int i332222 = i19;
                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                        eve.B1(G04, mutate4);
                                        i25 = 2;
                                        q47VarArr = new q47[2];
                                        dveVar = dveVar2;
                                        i26 = 0;
                                        while (true) {
                                            int i342222 = i25;
                                            if (i26 >= i25) {
                                                break;
                                            }
                                            try {
                                                q47[] q47VarArr3 = q47VarArr;
                                                int i35 = i26;
                                                sue sueVar = new sue(i26 == 1, T0, (byte) 0);
                                                q47VarArr3[i35] = sueVar;
                                                eve.B1(i35 == 0 ? G05 : G06, sueVar);
                                                i26 = i35 + 1;
                                                i25 = i342222;
                                                q47VarArr = q47VarArr3;
                                            } catch (Throwable th5) {
                                                th = th5;
                                            }
                                            th = th5;
                                            r10 = 0;
                                            z = true;
                                            str3 = r10;
                                            xc4.g(th, z);
                                            str2 = str3;
                                            str = str2;
                                            pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
                                        }
                                        q47[] q47VarArr22222 = q47VarArr;
                                        RectF rectF2222 = new RectF();
                                        r10 = (cveVar != null || TextUtils.isEmpty(cveVar.o) || (d = q4g.d(cveVar.o)) == null) ? 0 : d.a;
                                        if (i22 != 0) {
                                            if (i21 == 0 && r10 == 0) {
                                                colorDrawable = new ColorDrawable(i22);
                                            } else {
                                                T0.get(eve.Ce, -1);
                                                ?? gi7Var = new gi7(false, i22, i21, i23, i322222);
                                                colorDrawable = gi7Var;
                                                if (r10 != 0) {
                                                    gi7Var.v((int) (cveVar.p * 100.0f), r10);
                                                    gi7Var.w(gi7Var.f());
                                                    colorDrawable = gi7Var;
                                                }
                                            }
                                            colorDrawable.setBounds(0, jq7.E1, a.getWidth(), a.getHeight() - jq7.E1);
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
                                                                        xc4.g(th, true);
                                                                        if (fileInputStream != null) {
                                                                            try {
                                                                                fileInputStream.close();
                                                                            } catch (Exception e8) {
                                                                                xc4.g(e8, true);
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
                                                                        q47VarArr22222[1].setBounds(jq7.q2, jq7.s3, bitmap.getWidth() - 20, jq7.e5);
                                                                        q47VarArr22222[1].o(0, 560, 522);
                                                                        q47VarArr22222[1].draw(canvas);
                                                                        q47VarArr22222[1].setBounds(jq7.q2, 430, bitmap.getWidth() - 20, 522);
                                                                        q47VarArr22222[1].o(430, 560, 522);
                                                                        q47VarArr22222[1].draw(canvas);
                                                                        q47VarArr22222[0].setBounds(20, jq7.t5, 399, 415);
                                                                        q47VarArr22222[0].o(jq7.t5, 560, 522);
                                                                        q47VarArr22222[0].draw(canvas);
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
                                                                        File file22222 = new File(sc4.B(4), "-2147483648_" + yda.p() + ".jpg");
                                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222));
                                                                        yda.z();
                                                                        str = file22222.getAbsolutePath();
                                                                    } finally {
                                                                    }
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                }
                                                                pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
                                                            }
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                            i27 = 120;
                                                            bitmap = a;
                                                            z = true;
                                                            xc4.g(th, true);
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
                                                            q47VarArr22222[1].setBounds(jq7.q2, jq7.s3, bitmap.getWidth() - 20, jq7.e5);
                                                            q47VarArr22222[1].o(0, 560, 522);
                                                            q47VarArr22222[1].draw(canvas);
                                                            q47VarArr22222[1].setBounds(jq7.q2, 430, bitmap.getWidth() - 20, 522);
                                                            q47VarArr22222[1].o(430, 560, 522);
                                                            q47VarArr22222[1].draw(canvas);
                                                            q47VarArr22222[0].setBounds(20, jq7.t5, 399, 415);
                                                            q47VarArr22222[0].o(jq7.t5, 560, 522);
                                                            q47VarArr22222[0].draw(canvas);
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
                                                            File file222222 = new File(sc4.B(4), "-2147483648_" + yda.p() + ".jpg");
                                                            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222222));
                                                            yda.z();
                                                            str = file222222.getAbsolutePath();
                                                            pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
                                                        }
                                                    } else {
                                                        File d2 = h4g.d(strArr2[0]);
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
                                                                    xc4.g(e9, true);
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
                                            gi7 P = eve.P(bitmap.getWidth(), bitmap.getHeight() - 120);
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
                                        q47VarArr22222[1].setBounds(jq7.q2, jq7.s3, bitmap.getWidth() - 20, jq7.e5);
                                        q47VarArr22222[1].o(0, 560, 522);
                                        q47VarArr22222[1].draw(canvas);
                                        q47VarArr22222[1].setBounds(jq7.q2, 430, bitmap.getWidth() - 20, 522);
                                        q47VarArr22222[1].o(430, 560, 522);
                                        q47VarArr22222[1].draw(canvas);
                                        q47VarArr22222[0].setBounds(20, jq7.t5, 399, 415);
                                        q47VarArr22222[0].o(jq7.t5, 560, 522);
                                        q47VarArr22222[0].draw(canvas);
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
                                        File file2222222 = new File(sc4.B(4), "-2147483648_" + yda.p() + ".jpg");
                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222222));
                                        yda.z();
                                        str = file2222222.getAbsolutePath();
                                        pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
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
                                eve.B1(G02, mutate);
                                mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                eve.B1(G02, mutate2);
                                mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                eve.B1(G04, mutate3);
                                int i3322222 = i19;
                                mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                eve.B1(G04, mutate4);
                                i25 = 2;
                                q47VarArr = new q47[2];
                                dveVar = dveVar2;
                                i26 = 0;
                                while (true) {
                                    int i3422222 = i25;
                                    if (i26 >= i25) {
                                    }
                                    th = th5;
                                    r10 = 0;
                                    z = true;
                                    str3 = r10;
                                    xc4.g(th, z);
                                    str2 = str3;
                                    str = str2;
                                    pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
                                    eve.B1(i35 == 0 ? G05 : G06, sueVar);
                                    i26 = i35 + 1;
                                    i25 = i3422222;
                                    q47VarArr = q47VarArr3;
                                }
                                q47[] q47VarArr222222 = q47VarArr;
                                RectF rectF22222 = new RectF();
                                if (cveVar != null) {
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
                                q47VarArr222222[1].setBounds(jq7.q2, jq7.s3, bitmap.getWidth() - 20, jq7.e5);
                                q47VarArr222222[1].o(0, 560, 522);
                                q47VarArr222222[1].draw(canvas);
                                q47VarArr222222[1].setBounds(jq7.q2, 430, bitmap.getWidth() - 20, 522);
                                q47VarArr222222[1].o(430, 560, 522);
                                q47VarArr222222[1].draw(canvas);
                                q47VarArr222222[0].setBounds(20, jq7.t5, 399, 415);
                                q47VarArr222222[0].o(jq7.t5, 560, 522);
                                q47VarArr222222[0].draw(canvas);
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
                                File file22222222 = new File(sc4.B(4), "-2147483648_" + yda.p() + ".jpg");
                                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222222));
                                yda.z();
                                str = file22222222.getAbsolutePath();
                                pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
                            }
                        }
                        if (i14 != 0) {
                            i4 = i14;
                        }
                        if (cveVar == null) {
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
                        eve.B1(G02, mutate);
                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                        eve.B1(G02, mutate2);
                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                        eve.B1(G04, mutate3);
                        int i33222222 = i19;
                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                        eve.B1(G04, mutate4);
                        i25 = 2;
                        q47VarArr = new q47[2];
                        dveVar = dveVar2;
                        i26 = 0;
                        while (true) {
                            int i34222222 = i25;
                            if (i26 >= i25) {
                            }
                            th = th5;
                            r10 = 0;
                            z = true;
                            str3 = r10;
                            xc4.g(th, z);
                            str2 = str3;
                            str = str2;
                            pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
                            eve.B1(i35 == 0 ? G05 : G06, sueVar);
                            i26 = i35 + 1;
                            i25 = i34222222;
                            q47VarArr = q47VarArr3;
                        }
                        q47[] q47VarArr2222222 = q47VarArr;
                        RectF rectF222222 = new RectF();
                        if (cveVar != null) {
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
                        q47VarArr2222222[1].setBounds(jq7.q2, jq7.s3, bitmap.getWidth() - 20, jq7.e5);
                        q47VarArr2222222[1].o(0, 560, 522);
                        q47VarArr2222222[1].draw(canvas);
                        q47VarArr2222222[1].setBounds(jq7.q2, 430, bitmap.getWidth() - 20, 522);
                        q47VarArr2222222[1].o(430, 560, 522);
                        q47VarArr2222222[1].draw(canvas);
                        q47VarArr2222222[0].setBounds(20, jq7.t5, 399, 415);
                        q47VarArr2222222[0].o(jq7.t5, 560, 522);
                        q47VarArr2222222[0].draw(canvas);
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
                        File file222222222 = new File(sc4.B(4), "-2147483648_" + yda.p() + ".jpg");
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222222222));
                        yda.z();
                        str = file222222222.getAbsolutePath();
                        pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
                    }
                }
                i11 = i10 == 0 ? i10 : i2;
                if (cveVar != null) {
                }
                if (i13 == 0) {
                }
                i14 = i13;
                if (i14 != 0) {
                }
                if (cveVar == null) {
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
                eve.B1(G02, mutate);
                mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                eve.B1(G02, mutate2);
                mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                eve.B1(G04, mutate3);
                int i332222222 = i19;
                mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                eve.B1(G04, mutate4);
                i25 = 2;
                q47VarArr = new q47[2];
                dveVar = dveVar2;
                i26 = 0;
                while (true) {
                    int i342222222 = i25;
                    if (i26 >= i25) {
                    }
                    th = th5;
                    r10 = 0;
                    z = true;
                    str3 = r10;
                    xc4.g(th, z);
                    str2 = str3;
                    str = str2;
                    pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
                    eve.B1(i35 == 0 ? G05 : G06, sueVar);
                    i26 = i35 + 1;
                    i25 = i342222222;
                    q47VarArr = q47VarArr3;
                }
                q47[] q47VarArr22222222 = q47VarArr;
                RectF rectF2222222 = new RectF();
                if (cveVar != null) {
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
                q47VarArr22222222[1].setBounds(jq7.q2, jq7.s3, bitmap.getWidth() - 20, jq7.e5);
                q47VarArr22222222[1].o(0, 560, 522);
                q47VarArr22222222[1].draw(canvas);
                q47VarArr22222222[1].setBounds(jq7.q2, 430, bitmap.getWidth() - 20, 522);
                q47VarArr22222222[1].o(430, 560, 522);
                q47VarArr22222222[1].draw(canvas);
                q47VarArr22222222[0].setBounds(20, jq7.t5, 399, 415);
                q47VarArr22222222[0].o(jq7.t5, 560, 522);
                q47VarArr22222222[0].draw(canvas);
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
                File file2222222222 = new File(sc4.B(4), "-2147483648_" + yda.p() + ".jpg");
                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222222222));
                yda.z();
                str = file2222222222.getAbsolutePath();
                pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
            }
        }
        if (i8 != 0) {
            i3 = i8;
        }
        if (cveVar == null) {
        }
        if (i9 == 0) {
        }
        i10 = i9;
        if (i10 == 0) {
        }
        if (cveVar != null) {
        }
        if (i13 == 0) {
        }
        i14 = i13;
        if (i14 != 0) {
        }
        if (cveVar == null) {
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
        eve.B1(G02, mutate);
        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
        eve.B1(G02, mutate2);
        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
        eve.B1(G04, mutate3);
        int i3322222222 = i19;
        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
        eve.B1(G04, mutate4);
        i25 = 2;
        q47VarArr = new q47[2];
        dveVar = dveVar2;
        i26 = 0;
        while (true) {
            int i3422222222 = i25;
            if (i26 >= i25) {
            }
            th = th5;
            r10 = 0;
            z = true;
            str3 = r10;
            xc4.g(th, z);
            str2 = str3;
            str = str2;
            pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
            eve.B1(i35 == 0 ? G05 : G06, sueVar);
            i26 = i35 + 1;
            i25 = i3422222222;
            q47VarArr = q47VarArr3;
        }
        q47[] q47VarArr222222222 = q47VarArr;
        RectF rectF22222222 = new RectF();
        if (cveVar != null) {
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
        q47VarArr222222222[1].setBounds(jq7.q2, jq7.s3, bitmap.getWidth() - 20, jq7.e5);
        q47VarArr222222222[1].o(0, 560, 522);
        q47VarArr222222222[1].draw(canvas);
        q47VarArr222222222[1].setBounds(jq7.q2, 430, bitmap.getWidth() - 20, 522);
        q47VarArr222222222[1].o(430, 560, 522);
        q47VarArr222222222[1].draw(canvas);
        q47VarArr222222222[0].setBounds(20, jq7.t5, 399, 415);
        q47VarArr222222222[0].o(jq7.t5, 560, 522);
        q47VarArr222222222[0].draw(canvas);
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
        File file22222222222 = new File(sc4.B(4), "-2147483648_" + yda.p() + ".jpg");
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222222222));
        yda.z();
        str = file22222222222.getAbsolutePath();
        pm.h3(new xy4((Object) rd7Var, (Object) str, (Object) str4, (Object) cveVar, (Object) dveVar, (byte) 24));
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
        hg7 hg7Var = (hg7) this.b;
        eub eubVar = (eub) this.c;
        w8d w8dVar = (w8d) this.d;
        yrb yrbVar = (yrb) this.e;
        boolean z = true;
        try {
            try {
                byte[] bArr = eubVar.key_hash;
                if (bArr != null) {
                    try {
                    } catch (Exception e) {
                        e = e;
                        sQLitePreparedStatement = null;
                        try {
                            hg7Var.p(e, z);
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
                byte[] bArr2 = eubVar.auth_key;
                if (bArr2 != null) {
                    Typeface typeface = pm.a;
                    byte[] bArr3 = new byte[16];
                    System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                    eubVar.key_hash = bArr3;
                }
                SQLitePreparedStatement executeFast2 = hg7Var.b.executeFast("REPLACE INTO enc_chats VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                try {
                    try {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(eubVar.getObjectSize());
                        byte[] bArr4 = eubVar.a_or_b;
                        if (bArr4 != null) {
                            try {
                                length = bArr4.length;
                            } catch (Exception e2) {
                                e = e2;
                                sQLitePreparedStatement = executeFast2;
                                hg7Var.p(e, z);
                                if (sQLitePreparedStatement != null) {
                                }
                            }
                        } else {
                            length = 1;
                        }
                        NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(length);
                        byte[] bArr5 = eubVar.auth_key;
                        NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(bArr5 != null ? bArr5.length : 1);
                        byte[] bArr6 = eubVar.future_auth_key;
                        NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(bArr6 != null ? bArr6.length : 1);
                        byte[] bArr7 = eubVar.key_hash;
                        NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(bArr7 != null ? bArr7.length : 1);
                        eubVar.serializeToStream(nativeByteBuffer);
                        executeFast2.bindInteger(1, eubVar.id);
                        executeFast2.bindLong(2, w8dVar.id);
                        executeFast2.bindString(3, hg7.N(w8dVar));
                        executeFast2.bindByteBuffer(4, nativeByteBuffer);
                        byte[] bArr8 = eubVar.a_or_b;
                        if (bArr8 != null) {
                            nativeByteBuffer2.writeBytes(bArr8);
                        }
                        byte[] bArr9 = eubVar.auth_key;
                        if (bArr9 != null) {
                            nativeByteBuffer3.writeBytes(bArr9);
                        }
                        byte[] bArr10 = eubVar.future_auth_key;
                        if (bArr10 != null) {
                            nativeByteBuffer4.writeBytes(bArr10);
                        }
                        byte[] bArr11 = eubVar.key_hash;
                        if (bArr11 != null) {
                            nativeByteBuffer5.writeBytes(bArr11);
                        }
                        executeFast2.bindByteBuffer(5, nativeByteBuffer2);
                        executeFast2.bindByteBuffer(6, nativeByteBuffer3);
                        executeFast2.bindInteger(7, eubVar.ttl);
                        executeFast2.bindInteger(8, eubVar.layer);
                        executeFast2.bindInteger(9, eubVar.seq_in);
                        executeFast2.bindInteger(10, eubVar.seq_out);
                        executeFast2.bindInteger(11, (eubVar.key_use_count_in << 16) | eubVar.key_use_count_out);
                        executeFast2.bindLong(12, eubVar.exchange_id);
                        executeFast2.bindInteger(13, eubVar.key_create_date);
                        executeFast2.bindLong(14, eubVar.future_key_fingerprint);
                        executeFast2.bindByteBuffer(15, nativeByteBuffer4);
                        executeFast2.bindByteBuffer(16, nativeByteBuffer5);
                        executeFast2.bindInteger(17, eubVar.in_seq_no);
                        executeFast2.bindLong(18, eubVar.admin_id);
                        executeFast2.bindInteger(19, eubVar.mtproto_seq);
                        executeFast2.step();
                        executeFast2.dispose();
                        nativeByteBuffer.reuse();
                        nativeByteBuffer2.reuse();
                        nativeByteBuffer3.reuse();
                        nativeByteBuffer4.reuse();
                        nativeByteBuffer5.reuse();
                        executeFast = hg7Var.b.executeFast("REPLACE INTO dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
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
            executeFast.bindLong(1, yrbVar.id);
            executeFast.bindInteger(2, yrbVar.last_message_date);
            executeFast.bindInteger(3, yrbVar.unread_count);
            executeFast.bindInteger(4, yrbVar.top_message);
            executeFast.bindInteger(5, yrbVar.read_inbox_max_id);
            executeFast.bindInteger(6, yrbVar.read_outbox_max_id);
            executeFast.bindInteger(7, 0);
            executeFast.bindInteger(8, yrbVar.unread_mentions_count);
            executeFast.bindInteger(9, yrbVar.pts);
            executeFast.bindInteger(10, 0);
            executeFast.bindInteger(11, yrbVar.pinnedNum);
            executeFast.bindInteger(12, yrbVar.flags);
            executeFast.bindInteger(13, yrbVar.folder_id);
            executeFast.bindNull(14);
            executeFast.bindInteger(15, yrbVar.unread_reactions_count);
            executeFast.bindInteger(16, 0);
            executeFast.bindInteger(17, yrbVar.ttl_period);
            executeFast.bindInteger(18, yrbVar.unread_poll_votes_count);
            executeFast.step();
            executeFast.dispose();
        } catch (Exception e5) {
            e = e5;
            sQLitePreparedStatement = executeFast;
            z = true;
            hg7Var.p(e, z);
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
        a98 a98Var = (a98) this.b;
        TLObject tLObject = (TLObject) this.c;
        i0d i0dVar = (i0d) this.d;
        xjf xjfVar = (xjf) this.e;
        f98 f98Var = a98Var.x;
        if (tLObject instanceof ntd) {
            ntd ntdVar = (ntd) tLObject;
            rd7.w1(f98Var.g2).o4(ntdVar.users, false);
            rd7.w1(f98Var.g2).h4(ntdVar.chats, false);
            for (int i = 0; i < ntdVar.stories.size(); i++) {
                if (ntdVar.stories.get(i).id == i0dVar.id) {
                    xjfVar.a(kdi.a(ntdVar.stories.get(i)).document);
                    return;
                }
            }
        }
        xjfVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        vp6 vp6Var = (vp6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.m9;
        if (vp6Var.g != null) {
            try {
                new File(vp6Var.g).delete();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        vp6Var.d = -1L;
        vp6Var.g = str;
        vp6Var.e = null;
        vp6Var.f = null;
        photoViewer.s5.b.setLoading(false);
        qf8 qf8Var = photoViewer.d;
        if (qf8Var != null) {
            qf8Var.X(photoViewer.R4);
        }
        ae8 ae8Var = photoViewer.k1;
        if (ae8Var != null) {
            ae8Var.setImage(bitmap);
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
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        fd8 fd8Var = (fd8) this.e;
        Drawable[] drawableArr = PhotoViewer.m9;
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
            fd8Var.run();
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        vp6 vp6Var = (vp6) this.c;
        vp6 vp6Var2 = (vp6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.m9;
        Bitmap decodeFile = BitmapFactory.decodeFile(vp6Var.I);
        if (decodeFile == null) {
            pm.h3(new lc8(photoViewer, (byte) 13));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(vp6Var2.I, iArr, 0L);
        int max = Math.max(iArr[1], vp6Var2.F);
        int max2 = Math.max(iArr[2], vp6Var2.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(pm.M(26.0f), pm.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            pm.h3(new az6(photoViewer, vp6Var2, str, createBitmap2, (byte) 21));
        } catch (Exception e) {
            xc4.g(e, true);
            pm.h3(new lc8(photoViewer, (byte) 14));
        }
    }

    private final void g() {
        td8 td8Var = (td8) this.b;
        TLObject tLObject = (TLObject) this.c;
        yhf yhfVar = (yhf) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = td8Var.b;
        if (tLObject instanceof psd) {
            psd psdVar = (psd) tLObject;
            int i = photoViewer.X;
            ArrayList arrayList = photoViewer.h7;
            rd7.w1(i).o4(psdVar.users, false);
            w8d b2 = rd7.w1(photoViewer.X).b2(Long.valueOf(yhfVar.n));
            if (psdVar.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, psdVar.photo);
                }
                if (b2 != null) {
                    b2.photo.photo_id = psdVar.photo.id;
                    yhfVar.v(b2);
                    yhfVar.u(true);
                }
            }
        }
    }

    private final void h() {
        ((ql8) this.b).i0((bvb) this.c, (TLObject) this.d, (f4e) this.e);
    }

    private final void i() {
        ro8 ro8Var = (ro8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        s5b s5bVar = (s5b) this.d;
        boolean[] zArr = (boolean[]) this.e;
        kn0 kn0Var = ro8Var.K;
        Bitmap bitmap = ro8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            ro8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        ro8Var.a = bitmap2;
        if (s5bVar != null && !s5bVar.c && s5bVar.K && bitmap2 != null) {
            s5bVar.k0 = bitmap2.getWidth();
            s5bVar.l0 = ro8Var.a.getHeight();
            s5bVar.z();
        }
        if (zArr[0] && s5bVar != null && kn0Var != null && ro8Var.a != null) {
            kn0Var.e();
            kn0Var.f(s5bVar.b(0.2f, ro8Var.a), false);
            n7b n7bVar = ro8Var.w;
            if (n7bVar != null) {
                n7bVar.run();
            }
        }
        ro8Var.r();
        ro8Var.invalidate();
    }

    private final void j() {
        ((PrivacyControlActivity) this.b).L0((bvb) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    private final void k() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        bf bfVar = (bf) this.c;
        TLObject tLObject = (TLObject) this.d;
        myd mydVar = (myd) this.e;
        privacySettingsActivity.getClass();
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        if (dja.b(xfb.b, tLObject)) {
            privacySettingsActivity.U = true;
            privacySettingsActivity.getContactsController().L = mydVar.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x089e  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x08d4  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x091e  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0a0b  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0a0e  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0949  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x08f1  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x090a  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0905  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x08d7  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x08a1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        Bundle bundle;
        xp5 xp5Var;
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
        xj6 xj6Var;
        ArrayList arrayList3;
        int i2;
        ut6 ut6Var;
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z3;
        int i3;
        SQLitePreparedStatement sQLitePreparedStatement2;
        boolean z4;
        w8d w8dVar;
        jlb O0;
        String str;
        String M0;
        int i4;
        String str2;
        String a0;
        w31 I;
        b68 b68Var;
        b68 b68Var2;
        s5b s5bVar;
        File file;
        int i5;
        u9b u9bVar;
        byte b = 4;
        String str3 = "";
        long j = 0;
        int i6 = 0;
        switch (this.a) {
            case 0:
                gz6 gz6Var = (gz6) this.b;
                ee9 ee9Var = (ee9) this.c;
                try {
                    ee9Var.m(gz6Var.b((ey6) this.d, (l36) this.e));
                    return;
                } catch (RuntimeException e) {
                    ee9Var.l(e);
                    return;
                }
            case 1:
                Bitmap bitmap2 = null;
                w80 w80Var = (w80) this.b;
                AtomicInteger atomicInteger = (AtomicInteger) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (atomicInteger.incrementAndGet() == arrayList4.size()) {
                    ArrayList arrayList6 = new ArrayList();
                    int i7 = 0;
                    while (i7 < arrayList5.size()) {
                        f96 f96Var = (f96) arrayList5.get(i7);
                        if (f96Var != null) {
                            try {
                                bitmap = (Bitmap) fyh.a(f96Var);
                            } catch (CancellationException | ExecutionException e2) {
                                dog.c("MediaSessionLegacyStub", "Failed to get bitmap", e2);
                            }
                            pu6 pu6Var = (pu6) arrayList4.get(i7);
                            int i8 = w36.a;
                            String str4 = !pu6Var.a.equals("") ? bitmap2 : pu6Var.a;
                            xu6 xu6Var = pu6Var.d;
                            Bitmap bitmap3 = bitmap == null ? bitmap : bitmap2;
                            bundle = xu6Var.K;
                            CharSequence charSequence3 = xu6Var.a;
                            CharSequence charSequence4 = xu6Var.g;
                            CharSequence charSequence5 = xu6Var.f;
                            xp5Var = xu6Var.L;
                            Integer num = xu6Var.J;
                            Integer num2 = xu6Var.q;
                            if (bundle != null) {
                                bundle = new Bundle(bundle);
                            }
                            bundle2 = bundle;
                            z = num2 == null && num2.intValue() != -1;
                            z2 = num == null;
                            if (!z || z2) {
                                Bundle bundle4 = bundle2 != null ? new Bundle() : bundle2;
                                if (z) {
                                    arrayList = arrayList4;
                                    arrayList2 = arrayList5;
                                } else {
                                    num2.getClass();
                                    int intValue = num2.intValue();
                                    arrayList = arrayList4;
                                    arrayList2 = arrayList5;
                                    bundle4.putLong("android.media.extra.BT_FOLDER_TYPE", w36.a(intValue));
                                }
                                if (z2) {
                                    num.getClass();
                                    bundle4.putLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num.intValue());
                                }
                                bundle3 = bundle4;
                            } else {
                                bundle3 = bundle2;
                                arrayList = arrayList4;
                                arrayList2 = arrayList5;
                            }
                            if (!xp5Var.isEmpty()) {
                                if (bundle3 == null) {
                                    bundle3 = new Bundle();
                                }
                                bundle3.putStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST", new ArrayList<>(xp5Var));
                            }
                            charSequence = xu6Var.e;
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
                                    String[] strArr = zu6.d;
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
                                                charSequence2 = xu6Var.b;
                                                break;
                                            case 1:
                                            default:
                                                charSequence2 = null;
                                                break;
                                            case 2:
                                                charSequence2 = xu6Var.A;
                                                break;
                                            case 3:
                                                charSequence2 = charSequence5;
                                                break;
                                            case 4:
                                                charSequence2 = charSequence4;
                                                break;
                                            case 5:
                                                charSequence2 = xu6Var.B;
                                                break;
                                            case 6:
                                                charSequence2 = xu6Var.c;
                                                break;
                                            case 7:
                                                charSequence2 = charSequence3;
                                                break;
                                            case '\b':
                                                charSequence2 = xu6Var.d;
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
                            arrayList6.add(new vy6(new xt6(str4, charSequence, charSequence5, charSequence4, bitmap3, xu6Var.n, bundle3, pu6Var.f.a), i7 != -1 ? -1L : i7));
                            i7++;
                            arrayList5 = arrayList2;
                            arrayList4 = arrayList;
                            bitmap2 = null;
                        }
                        bitmap = bitmap2;
                        pu6 pu6Var2 = (pu6) arrayList4.get(i7);
                        int i82 = w36.a;
                        if (!pu6Var2.a.equals("")) {
                        }
                        xu6 xu6Var2 = pu6Var2.d;
                        if (bitmap == null) {
                        }
                        bundle = xu6Var2.K;
                        CharSequence charSequence32 = xu6Var2.a;
                        CharSequence charSequence42 = xu6Var2.g;
                        CharSequence charSequence52 = xu6Var2.f;
                        xp5Var = xu6Var2.L;
                        Integer num3 = xu6Var2.J;
                        Integer num22 = xu6Var2.q;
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
                        if (!xp5Var.isEmpty()) {
                        }
                        charSequence = xu6Var2.e;
                        if (charSequence == null) {
                        }
                        arrayList6.add(new vy6(new xt6(str4, charSequence, charSequence52, charSequence42, bitmap3, xu6Var2.n, bundle3, pu6Var2.f.a), i7 != -1 ? -1L : i7));
                        i7++;
                        arrayList5 = arrayList2;
                        arrayList4 = arrayList;
                        bitmap2 = null;
                    }
                    ((yz6) w80Var.e).p.U(arrayList6);
                    return;
                }
                return;
            case 2:
                gz6 gz6Var2 = (gz6) this.b;
                v07 v07Var = (v07) this.c;
                ey6 ey6Var = (ey6) this.d;
                List list = (List) this.e;
                if (gz6Var2.i()) {
                    return;
                }
                gz6Var2.t();
                v07Var.a(gz6Var2.t, ey6Var, list);
                return;
            case 3:
                a17 a17Var = (a17) this.c;
                gz6 gz6Var3 = (gz6) this.b;
                ey6 ey6Var2 = (ey6) this.d;
                rl5 rl5Var = (rl5) this.e;
                if (gz6Var3.i()) {
                    a17Var.c.remove(ey6Var2);
                    oai.a(rl5Var);
                    return;
                } else {
                    f96 l = gz6Var3.l(ey6Var2);
                    l.b(new qt4((Object) l, (Object) new f8a(a17Var, ey6Var2, gz6Var3, rl5Var), (byte) 0), new ce2(a17Var, b));
                    return;
                }
            case 4:
                gz6 gz6Var4 = (gz6) this.b;
                kaa kaaVar = (kaa) this.c;
                ct2 ct2Var = (ct2) this.d;
                f96 f96Var2 = (f96) this.e;
                if (gz6Var4.i()) {
                    kaaVar.m(null);
                    return;
                }
                try {
                    ct2Var.accept(f96Var2);
                    kaaVar.m(null);
                    return;
                } catch (Throwable th) {
                    kaaVar.n(th);
                    return;
                }
            case 5:
                bvb bvbVar = (bvb) this.b;
                e61 e61Var = (e61) this.c;
                r71 r71Var = (r71) this.d;
                Runnable runnable = (Runnable) this.e;
                if (bvbVar != null) {
                    d41.Y().f0(bvbVar, false);
                    return;
                }
                e61Var.setLoading(false);
                r71Var.dismiss();
                sr2.u(null, 2131746576, d41.Y(), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 6:
                m77 m77Var = (m77) this.b;
                el1 el1Var = (el1) this.c;
                String str6 = (String) this.d;
                py pyVar = (py) this.e;
                o77 o77Var = (o77) m77Var.w.e;
                if (el1Var != null) {
                    o77Var.w.q(str6, el1Var);
                    if (!pyVar.b && (i = pyVar.a) >= 0) {
                        View m = o77Var.h.m(i);
                        if (m instanceof gza) {
                            m77Var.r.e = el1Var;
                            gza gzaVar = (gza) m;
                            gzaVar.b.x0.d(false, false);
                            gzaVar.g(false);
                        }
                    }
                }
                m77Var.f();
                return;
            case 7:
                rd7 rd7Var = (rd7) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ztd ztdVar = (ztd) this.d;
                xj6 xj6Var2 = (xj6) this.e;
                if (!arrayList7.isEmpty()) {
                    pm.h3(new ka7(rd7Var, arrayList7, ztdVar, (byte) 2));
                }
                rd7Var.getMessagesStorage().p1(ztdVar.new_messages, true, false, false, rd7Var.getDownloadController().l(), false, 0, 0L);
                for (int i13 = 0; i13 < xj6Var2.m(); i13++) {
                    long j2 = xj6Var2.j(i13);
                    ArrayList arrayList8 = (ArrayList) xj6Var2.n(i13);
                    rd7Var.getMediaDataController().a1(arrayList8, j2, 0, 0L, new m87(rd7Var, j2, arrayList8, (byte) 2), 0, null);
                }
                return;
            case 8:
                rd7 rd7Var2 = (rd7) this.b;
                jmd jmdVar = (jmd) this.c;
                xj6 xj6Var3 = (xj6) this.d;
                xj6 xj6Var4 = (xj6) this.e;
                SparseBooleanArray sparseBooleanArray = rd7Var2.a2;
                SparseBooleanArray sparseBooleanArray2 = rd7Var2.Z1;
                xj6 xj6Var5 = rd7Var2.Y;
                SparseArray sparseArray = rd7Var2.a0;
                xj6 xj6Var6 = rd7Var2.X;
                xj6 xj6Var7 = rd7Var2.W;
                ArrayList arrayList9 = rd7Var2.y;
                rd7Var2.j2 = false;
                rd7Var2.n(jmdVar.dialogs);
                ut6 mediaDataController = rd7Var2.getMediaDataController();
                mediaDataController.H(false);
                mediaDataController.N0();
                rd7Var2.o4(jmdVar.users, false);
                rd7Var2.h4(jmdVar.chats, false);
                int i14 = 0;
                while (i14 < arrayList9.size()) {
                    krb krbVar = (krb) arrayList9.get(i14);
                    if (!pth.B(krbVar.id)) {
                        xj6Var7.l(krbVar.id);
                        ArrayList arrayList10 = (ArrayList) xj6Var6.f(krbVar.id);
                        xj6Var6.l(krbVar.id);
                        if (arrayList10 != null) {
                            int i15 = 0;
                            while (i15 < arrayList10.size()) {
                                ArrayList arrayList11 = arrayList10;
                                n57 n57Var = (n57) arrayList11.get(i15);
                                if (n57Var != null) {
                                    i2 = i15;
                                    ut6Var = mediaDataController;
                                    if (n57Var.k.peer_id.channel_id == 0) {
                                        sparseArray.remove(n57Var.j1());
                                    }
                                    long j3 = n57Var.k.random_id;
                                    if (j3 != 0) {
                                        xj6Var5.l(j3);
                                    }
                                } else {
                                    i2 = i15;
                                    ut6Var = mediaDataController;
                                }
                                i15 = i2 + 1;
                                arrayList10 = arrayList11;
                                mediaDataController = ut6Var;
                            }
                        }
                    }
                    i14++;
                    mediaDataController = mediaDataController;
                }
                ut6 ut6Var2 = mediaDataController;
                int i16 = 0;
                while (i16 < xj6Var3.m()) {
                    long j4 = xj6Var3.j(i16);
                    krb krbVar2 = (krb) xj6Var3.n(i16);
                    int i17 = i16;
                    ut6Var2.D1(krbVar2.id, 0L, krbVar2.draft);
                    ysb ysbVar = krbVar2.draft;
                    if (ysbVar instanceof zsb) {
                        ut6Var2.V1(krbVar2.id, 0L, ysbVar, null, false);
                    }
                    xj6Var7.k(j4, krbVar2);
                    ArrayList arrayList12 = (ArrayList) xj6Var4.f(krbVar2.id);
                    xj6Var6.k(j4, arrayList12);
                    if (arrayList12 != null) {
                        int i18 = 0;
                        while (i18 < arrayList12.size()) {
                            n57 n57Var2 = (n57) arrayList12.get(i18);
                            if (n57Var2 != null) {
                                xj6Var = xj6Var4;
                                arrayList3 = arrayList12;
                                if (n57Var2.k.peer_id.channel_id == 0) {
                                    sparseArray.put(n57Var2.j1(), n57Var2);
                                    rd7Var2.R = Math.min(rd7Var2.R, n57Var2.k.date);
                                    long j5 = n57Var2.k.random_id;
                                    if (j5 != 0) {
                                        xj6Var5.k(j5, n57Var2);
                                    }
                                }
                            } else {
                                xj6Var = xj6Var4;
                                arrayList3 = arrayList12;
                            }
                            i18++;
                            xj6Var4 = xj6Var;
                            arrayList12 = arrayList3;
                        }
                    }
                    rd7Var2.o4.f(j4);
                    i16 = i17 + 1;
                    xj6Var4 = xj6Var4;
                }
                arrayList9.clear();
                int m2 = xj6Var7.m();
                for (int i19 = 0; i19 < m2; i19++) {
                    krb krbVar3 = (krb) xj6Var7.n(i19);
                    if (rd7Var2.z0.h(krbVar3.id) < 0) {
                        arrayList9.add(krbVar3);
                    }
                }
                rd7Var2.m5(null);
                sparseBooleanArray2.put(0, true);
                sparseBooleanArray.put(0, false);
                sparseBooleanArray2.put(1, true);
                sparseBooleanArray.put(1, false);
                int m3 = rd7Var2.getUserConfig().m(0);
                long[] g = rd7Var2.getUserConfig().g(0);
                if (m3 < 400) {
                    long j6 = g[0];
                    if (j6 != -1 && j6 != 2147483647L) {
                        rd7Var2.g3(0, 0, 100, false, null);
                    }
                }
                rd7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
            case 9:
                a();
                return;
            case 10:
                hg7 hg7Var = (hg7) this.b;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
                SparseIntArray sparseIntArray = (SparseIntArray) this.e;
                hg7Var.getClass();
                try {
                    if (hg7.v0(longSparseIntArray)) {
                        i3 = 0;
                    } else {
                        SQLitePreparedStatement executeFast = hg7Var.b.executeFast("DELETE FROM unread_push_messages WHERE uid = ? AND mid <= ?");
                        int i20 = 0;
                        while (i20 < longSparseIntArray.size()) {
                            try {
                                long keyAt = longSparseIntArray.keyAt(i20);
                                int i21 = longSparseIntArray.get(keyAt);
                                SQLiteDatabase sQLiteDatabase = hg7Var.b;
                                Locale locale = Locale.US;
                                String str7 = "UPDATE messages_v2" + hg7Var.W + " SET read_state = read_state | 1 WHERE uid = %d AND mid > 0 AND mid <= %d AND read_state IN(0,2) AND out = 0";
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
                            } catch (Exception e3) {
                                e = e3;
                                sQLitePreparedStatement = executeFast;
                                z3 = true;
                                try {
                                    hg7Var.p(e, z3);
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
                    if (!hg7.v0(longSparseIntArray2)) {
                        for (int i23 = i3; i23 < longSparseIntArray2.size(); i23++) {
                            long keyAt2 = longSparseIntArray2.keyAt(i23);
                            int i24 = longSparseIntArray2.get(keyAt2);
                            SQLiteDatabase sQLiteDatabase2 = hg7Var.b;
                            Locale locale2 = Locale.US;
                            sQLiteDatabase2.executeFast("UPDATE messages_v2 SET read_state = read_state | 1 WHERE uid = " + keyAt2 + " AND mid > 0 AND mid <= " + i24 + " AND read_state IN(0,2) AND out = 1").stepThis().dispose();
                        }
                    }
                    if (sparseIntArray != null) {
                        if ((sparseIntArray.size() == 0 ? 1 : i3) == 0) {
                            for (int i25 = i3; i25 < sparseIntArray.size(); i25++) {
                                long E = pth.E(sparseIntArray.keyAt(i25));
                                int valueAt = sparseIntArray.valueAt(i25);
                                SQLitePreparedStatement executeFast2 = hg7Var.b.executeFast("UPDATE messages_v2 SET read_state = read_state | 1 WHERE uid = ? AND date <= ? AND read_state IN(0,2) AND out = 1");
                                try {
                                    executeFast2.requery();
                                    executeFast2.bindLong(1, E);
                                    executeFast2.bindInteger(2, valueAt);
                                    executeFast2.step();
                                    executeFast2.dispose();
                                } catch (Exception e4) {
                                    e = e4;
                                    sQLitePreparedStatement = executeFast2;
                                    z3 = true;
                                    hg7Var.p(e, z3);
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
                } catch (Exception e5) {
                    e = e5;
                    z3 = true;
                    sQLitePreparedStatement = null;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = null;
                }
            case 11:
                b();
                return;
            case 12:
                hg7 hg7Var2 = (hg7) this.b;
                dsb dsbVar = (dsb) this.c;
                String str8 = (String) this.d;
                String str9 = (String) this.e;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = hg7Var2.b;
                        try {
                            if (dsbVar != null) {
                                sQLitePreparedStatement2 = sQLiteDatabase3.executeFast("UPDATE web_recent_v3 SET document = ? WHERE image_url = ?");
                                sQLitePreparedStatement2.requery();
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(dsbVar.getObjectSize());
                                dsbVar.serializeToStream(nativeByteBuffer);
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
                        } catch (Exception e6) {
                            e = e6;
                            z4 = true;
                            hg7Var2.p(e, z4);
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
                } catch (Exception e7) {
                    e = e7;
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
            case 13:
                ((NativeInstance) this.b).lambda$onAudioLevelsUpdated$1((int[]) this.c, (float[]) this.d, (boolean[]) this.e);
                return;
            case 14:
                m7g m7gVar = (m7g) this.b;
                fv fvVar = (fv) this.c;
                TLObject tLObject = (TLObject) this.d;
                s75 s75Var = (s75) this.e;
                fvVar.c(false);
                if (tLObject instanceof mid) {
                    mid midVar = (mid) tLObject;
                    m7gVar.s().o4(midVar.users, false);
                    m7gVar.s().h4(midVar.chats, false);
                    long n = pth.n(midVar.peer);
                    if (n >= 0) {
                        w8dVar = m7gVar.s().b2(Long.valueOf(n));
                        s75Var.a(w8dVar);
                        return;
                    }
                }
                w8dVar = null;
                s75Var.a(w8dVar);
                return;
            case 15:
                ss7 ss7Var = (ss7) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                jv9 jv9Var = ss7Var.h;
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = ss7Var.n;
                if (notificationsCustomSettingsActivity.f) {
                    ss7Var.f = null;
                    ss7Var.d = arrayList13;
                    ss7Var.e = arrayList14;
                    jv9Var.f(arrayList15, null);
                    if (notificationsCustomSettingsActivity.f && !jv9Var.e()) {
                        notificationsCustomSettingsActivity.c.c();
                    }
                    ss7Var.f();
                    return;
                }
                return;
            case 16:
                OpusDred.lambda$whenReadyForGroupCall$0((boolean[]) this.b, (Runnable[]) this.c, (Runnable[]) this.d, (Runnable) this.e);
                return;
            case 17:
                ((m) this.b).t0((TLObject) this.c, (bvb) this.d, (gxd) this.e);
                return;
            case 18:
                m mVar = (m) this.b;
                hm5 hm5Var = (hm5) this.c;
                Activity activity = (Activity) this.d;
                a9c a9cVar = (a9c) this.e;
                mVar.e1 = true;
                mVar.j1 = 1;
                mVar.J0(hm5Var, activity);
                n0c n0cVar = mVar.f1;
                boolean z5 = n0cVar instanceof b1c;
                boolean z6 = z5 && (((b1c) n0cVar).purpose instanceof x5c);
                boolean z7 = z5 && (((b1c) n0cVar).purpose instanceof y5c);
                if (!z5 && (b68Var2 = mVar.d1) != null) {
                    b68Var2.c(mVar.j1);
                }
                mVar.p0();
                if (z5 && (b68Var = mVar.d1) != null) {
                    b68Var.c(mVar.j1);
                }
                long l0 = mVar.l0();
                if (l0 > 0) {
                    str3 = hif.l(mVar.getMessagesController().b2(Long.valueOf(l0)));
                } else if (l0 < 0 && (O0 = mVar.getMessagesController().O0(Long.valueOf(-l0))) != null) {
                    str3 = O0.title;
                }
                long k0 = mVar.k0();
                int i26 = z5 ? (z6 || z7) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                if (z5) {
                    if (z7) {
                        i4 = 2131744509;
                        str = null;
                    } else {
                        str = null;
                        if (z6) {
                            i4 = 2131744517;
                        } else {
                            M0 = md6.M0(2131744576, null);
                        }
                    }
                    M0 = md6.M0(i4, str);
                } else {
                    M0 = null;
                }
                if (z5) {
                    a0 = z7 ? md6.H(',', "StarsGiveawaySentPopupInfo", (int) k0) : md6.K(z6 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) k0, ',', str3);
                    str2 = null;
                } else {
                    str2 = null;
                    a0 = md6.a0(null, null, 2131746933, mVar.V0[0], mVar.u0);
                }
                SpannableStringBuilder X2 = pm.X2(a0);
                e T = LaunchActivity.T();
                if (T != null) {
                    d41 b0 = d41.b0(T);
                    if (l0 == 0 || M0 == null || z7) {
                        String str10 = M0;
                        I = str10 != null ? b0.I(i26, str10, X2) : b0.Q(i26, 36, X2);
                    } else {
                        I = b0.L(i26, M0, X2, md6.M0(2131742899, str2), new uc6((byte) 2, l0));
                    }
                    I.s = false;
                    I.j = 5000;
                    if (a9cVar != null) {
                        m63 m63Var = new m63(mVar, I, z6, a9cVar, (byte) 3);
                        c31 c31Var = I.e;
                        if (c31Var != null) {
                            c31Var.setOnClickListener(m63Var);
                        }
                    }
                    I.k(z7);
                    return;
                }
                return;
            case 19:
                a98 a98Var = (a98) this.b;
                Activity activity2 = (Activity) this.c;
                v9b v9bVar = (v9b) this.d;
                d98 d98Var = (d98) this.e;
                e9b D = e9b.D(activity2, a98Var.x.g2);
                x40 x40Var = a98Var.x.q2;
                if (x40Var != null && (u9bVar = (u9b) x40Var.c) != null) {
                    j = u9bVar.currentPosition;
                }
                rr3 rr3Var = rd7.w1(a98Var.x.g2).S1().w;
                i0d i0dVar = a98Var.x.s1.a;
                long j7 = i0dVar.dialogId;
                ArrayList arrayList16 = rr3Var.b;
                int size = arrayList16.size();
                while (i6 < size) {
                    Object obj = arrayList16.get(i6);
                    int i27 = i6 + 1;
                    s5b s5bVar2 = (s5b) obj;
                    if (s5bVar2.g && i0dVar.id == s5bVar2.f && j7 == s5bVar2.e) {
                        if (kdi.a(i0dVar).document != null) {
                            i5 = i27;
                            if (kdi.a(i0dVar).document.id != s5bVar2.H) {
                                continue;
                            }
                        } else {
                            i5 = i27;
                        }
                        if (kdi.a(i0dVar).photo == null || kdi.a(i0dVar).photo.id == s5bVar2.I) {
                            s5bVar2.h = true;
                            s5bVar = s5bVar2;
                            if (s5bVar != null || s5bVar.u || (file = s5bVar.L) == null || !file.exists()) {
                                s5bVar = s5b.n(a98Var.x.s1.f(), a98Var.x.s1.a);
                                s5bVar.e = a98Var.x.f1;
                            }
                            s5b g2 = s5bVar.g();
                            if (a98Var.x.u0()) {
                                f98 f98Var = a98Var.x;
                                g2.J0 = f98Var.f1;
                                g2.L0 = rd7.s5(kdi.a(f98Var.s1.a));
                                g3b g3bVar = v9bVar.R0;
                                if (g3bVar instanceof a3b) {
                                    g2.K0 = ((a3b) g3bVar).E;
                                }
                            }
                            D.S(a9b.d(v9bVar), g2, j);
                            D.U = new r88(a98Var, (byte) 2);
                            D.V = new s88(a98Var, d98Var, (byte) 1);
                            return;
                        }
                    } else {
                        i5 = i27;
                    }
                    i6 = i5;
                }
                s5bVar = null;
                if (s5bVar != null) {
                }
                s5bVar = s5b.n(a98Var.x.s1.f(), a98Var.x.s1.a);
                s5bVar.e = a98Var.x.f1;
                s5b g22 = s5bVar.g();
                if (a98Var.x.u0()) {
                }
                D.S(a9b.d(v9bVar), g22, j);
                D.U = new r88(a98Var, (byte) 2);
                D.V = new s88(a98Var, d98Var, (byte) 1);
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
                i();
                return;
            case 27:
                j();
                return;
            case 28:
                k();
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                wad wadVar = (wad) this.d;
                bvb bvbVar2 = (bvb) this.e;
                RectF rectF = ProfileActivity.o7;
                if (tLObject2 instanceof kjd) {
                    eng.a(profileActivity.getParentActivity(), 0, wadVar.username, profileActivity.h1 != 0 ? profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)) : profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1)), (kjd) tLObject2, profileActivity.D0);
                    return;
                } else {
                    d41.c0(bvbVar2);
                    return;
                }
        }
    }

    public /* synthetic */ az6(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
