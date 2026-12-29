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
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class f57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ f57(f77 f77Var, l57 l57Var, j47 j47Var, vq5 vq5Var) {
        this.a = (byte) 3;
        this.c = f77Var;
        this.b = l57Var;
        this.d = j47Var;
        this.e = vq5Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(52:0|1|2|3|(2:273|274)|5|7|8|9|(3:11|12|13)(1:269)|14|(1:266)(2:17|(38:19|(1:21)(1:263)|(1:262)(2:24|(34:26|(1:28)(1:258)|(1:257)(2:31|(30:33|(1:35)(1:254)|(1:253)(2:38|(25:40|41|(5:184|185|(2:187|(14:189|190|191|192|193|194|(1:240)(4:198|199|200|201)|202|(1:236)(5:206|207|208|209|210)|211|212|(5:216|217|218|219|220)|230|228))|247|228)(1:43)|44|45|46|(9:47|(7:49|50|(1:52)(1:61)|53|54|(2:56|57)(2:59|60)|58)(1:70)|62|63|64|65|66|67|68)|71|(1:182)(1:77)|78|(2:(2:107|(1:109))(1:82)|83)(2:(7:115|116|(1:118)(6:171|172|173|174|175|176)|119|(5:123|(2:125|(1:126))|130|(1:132)(1:169)|(3:134|135|(2:137|138)))|170|(0))(1:113)|114)|(1:85)|86|(1:88)|(1:90)|91|(1:93)|(1:95)|97|98|99|100|101|67|68))|(1:251)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(1:73)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:256)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:260)(1:261)|(0)(0)|(0)|257|(0)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:265)|(0)(0)|(0)|262|(0)(0)|(0)(0)|(0)|257|(0)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x059d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x059f, code lost:
    
        ug4.g(r0, true);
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
    /* JADX WARN: Type inference failed for: r7v18, types: [bp7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        ?? r10;
        mk7 mk7Var;
        xle xleVar;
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
        db7[] db7VarArr;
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
        kwf d;
        mk7 mk7Var2 = (mk7) this.b;
        String str4 = (String) this.c;
        wle wleVar = (wle) this.d;
        xle xleVar2 = (xle) this.e;
        int i30 = yle.a;
        try {
            strArr = new String[1];
            T0 = yle.T0(new File(str4), null, strArr);
            if (wleVar != null) {
                try {
                    yle.D(T0, wleVar.b);
                } catch (Throwable th) {
                    th = th;
                    str3 = null;
                    z = true;
                    mk7Var = mk7Var2;
                    xleVar = xleVar2;
                }
            }
            i = yle.cm.get(yle.a5, -1);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            a = e13.a(560, 678);
            canvas = new Canvas(a);
            paint = new Paint();
            G0 = yle.G0(T0, yle.m8);
            G02 = yle.G0(T0, yle.p8);
            try {
                G03 = yle.G0(T0, yle.De);
                G04 = yle.G0(T0, yle.Ie);
                G05 = yle.G0(T0, yle.la);
                G06 = yle.G0(T0, yle.lb);
                T0.get(yle.ob);
                int i31 = T0.get(yle.ye);
                i2 = T0.get(yle.ze);
                i3 = i31;
                i4 = T0.get(yle.Ae);
                i5 = T0.get(yle.Be);
                if (wleVar != null) {
                    mk7Var = mk7Var2;
                    i6 = 0;
                    try {
                        i7 = (int) wleVar.j;
                    } catch (Throwable th2) {
                        th = th2;
                        xleVar = xleVar2;
                        r10 = 0;
                        z = true;
                        str3 = r10;
                        ug4.g(th, z);
                        str2 = str3;
                        str = str2;
                        nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
                    }
                } else {
                    mk7Var = mk7Var2;
                    i6 = 0;
                    i7 = 0;
                }
            } catch (Throwable th3) {
                th = th3;
                mk7Var = mk7Var2;
            }
        } catch (Throwable th4) {
            th = th4;
            r10 = 0;
            mk7Var = mk7Var2;
            xleVar = xleVar2;
        }
        if (i7 != 0 || wleVar == null) {
            i8 = i7;
        } else {
            i8 = i7;
            if (wleVar.j != 0) {
                i3 = i6;
                i9 = wleVar == null ? (int) wleVar.k : i6;
                if (i9 == 0 || wleVar == null) {
                    i10 = i9;
                } else {
                    i10 = i9;
                    if (wleVar.k != 0) {
                        i11 = i6;
                        if (wleVar != null) {
                            i12 = i11;
                            i13 = (int) wleVar.l;
                        } else {
                            i12 = i11;
                            i13 = i6;
                        }
                        if (i13 == 0 || wleVar == null) {
                            i14 = i13;
                        } else {
                            i14 = i13;
                            if (wleVar.l != 0) {
                                i4 = i6;
                                i15 = wleVar == null ? (int) wleVar.m : i6;
                                if (i15 == 0 || wleVar == null) {
                                    i16 = i15;
                                } else {
                                    i16 = i15;
                                    if (wleVar.m != 0) {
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
                                            if (wleVar != null) {
                                                if (!TextUtils.isEmpty(queryParameter)) {
                                                    i18 = i17;
                                                    strArr2 = strArr;
                                                    try {
                                                        int parseInt = Integer.parseInt(queryParameter.substring(i6, 6), 16) | (-16777216);
                                                        try {
                                                            wleVar.j = parseInt;
                                                            if (queryParameter.length() < 13 || !nm.U1(queryParameter.charAt(6))) {
                                                                i24 = parseInt;
                                                                i20 = i12;
                                                            } else {
                                                                i20 = Integer.parseInt(queryParameter.substring(7, 13), 16) | (-16777216);
                                                                i24 = parseInt;
                                                                try {
                                                                    wleVar.k = i20;
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    i19 = G03;
                                                                    i3 = i24;
                                                                    ug4.g(e, true);
                                                                    i21 = i20;
                                                                    i22 = i3;
                                                                    i23 = i4;
                                                                    int i32 = i18;
                                                                    mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                    yle.B1(G02, mutate);
                                                                    mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                    yle.B1(G02, mutate2);
                                                                    mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                    yle.B1(G04, mutate3);
                                                                    int i33 = i19;
                                                                    mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                    yle.B1(G04, mutate4);
                                                                    i25 = 2;
                                                                    db7VarArr = new db7[2];
                                                                    xleVar = xleVar2;
                                                                    i26 = 0;
                                                                    while (true) {
                                                                        int i34 = i25;
                                                                        if (i26 >= i25) {
                                                                        }
                                                                        th = th;
                                                                        r10 = 0;
                                                                        z = true;
                                                                        str3 = r10;
                                                                        ug4.g(th, z);
                                                                        str2 = str3;
                                                                        str = str2;
                                                                        nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
                                                                        yle.B1(r27 == 0 ? G05 : G06, r10);
                                                                        i26 = r27 + 1;
                                                                        i25 = i34;
                                                                        db7VarArr = r33;
                                                                    }
                                                                    db7[] db7VarArr2 = db7VarArr;
                                                                    RectF rectF = new RectF();
                                                                    if (wleVar != null) {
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
                                                                    db7VarArr2[1].setBounds(ex7.q2, ex7.s3, bitmap.getWidth() - 20, ex7.e5);
                                                                    db7VarArr2[1].o(0, 560, 522);
                                                                    db7VarArr2[1].draw(canvas);
                                                                    db7VarArr2[1].setBounds(ex7.q2, 430, bitmap.getWidth() - 20, 522);
                                                                    db7VarArr2[1].o(430, 560, 522);
                                                                    db7VarArr2[1].draw(canvas);
                                                                    db7VarArr2[0].setBounds(20, ex7.t5, 399, 415);
                                                                    db7VarArr2[0].o(ex7.t5, 560, 522);
                                                                    db7VarArr2[0].draw(canvas);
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
                                                                    File file2 = new File(pg4.B(4), "-2147483648_" + apa.p() + ".jpg");
                                                                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2));
                                                                    apa.z();
                                                                    str = file2.getAbsolutePath();
                                                                    nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
                                                                }
                                                            }
                                                            if (queryParameter.length() < 20 || !nm.U1(queryParameter.charAt(13))) {
                                                                i19 = G03;
                                                                i12 = i20;
                                                            } else {
                                                                int parseInt2 = Integer.parseInt(queryParameter.substring(14, 20), 16) | (-16777216);
                                                                i19 = G03;
                                                                i12 = i20;
                                                                try {
                                                                    wleVar.l = parseInt2;
                                                                    i4 = parseInt2;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    i4 = parseInt2;
                                                                    i20 = i12;
                                                                    i3 = i24;
                                                                    ug4.g(e, true);
                                                                    i21 = i20;
                                                                    i22 = i3;
                                                                    i23 = i4;
                                                                    int i322 = i18;
                                                                    mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                    yle.B1(G02, mutate);
                                                                    mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                    yle.B1(G02, mutate2);
                                                                    mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                    yle.B1(G04, mutate3);
                                                                    int i332 = i19;
                                                                    mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                    yle.B1(G04, mutate4);
                                                                    i25 = 2;
                                                                    db7VarArr = new db7[2];
                                                                    xleVar = xleVar2;
                                                                    i26 = 0;
                                                                    while (true) {
                                                                        int i342 = i25;
                                                                        if (i26 >= i25) {
                                                                        }
                                                                        th = th;
                                                                        r10 = 0;
                                                                        z = true;
                                                                        str3 = r10;
                                                                        ug4.g(th, z);
                                                                        str2 = str3;
                                                                        str = str2;
                                                                        nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
                                                                        yle.B1(r27 == 0 ? G05 : G06, r10);
                                                                        i26 = r27 + 1;
                                                                        i25 = i342;
                                                                        db7VarArr = r33;
                                                                    }
                                                                    db7[] db7VarArr22 = db7VarArr;
                                                                    RectF rectF2 = new RectF();
                                                                    if (wleVar != null) {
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
                                                                    db7VarArr22[1].setBounds(ex7.q2, ex7.s3, bitmap.getWidth() - 20, ex7.e5);
                                                                    db7VarArr22[1].o(0, 560, 522);
                                                                    db7VarArr22[1].draw(canvas);
                                                                    db7VarArr22[1].setBounds(ex7.q2, 430, bitmap.getWidth() - 20, 522);
                                                                    db7VarArr22[1].o(430, 560, 522);
                                                                    db7VarArr22[1].draw(canvas);
                                                                    db7VarArr22[0].setBounds(20, ex7.t5, 399, 415);
                                                                    db7VarArr22[0].o(ex7.t5, 560, 522);
                                                                    db7VarArr22[0].draw(canvas);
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
                                                                    File file22 = new File(pg4.B(4), "-2147483648_" + apa.p() + ".jpg");
                                                                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22));
                                                                    apa.z();
                                                                    str = file22.getAbsolutePath();
                                                                    nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
                                                                }
                                                            }
                                                            try {
                                                                if (queryParameter.length() == 27 && nm.U1(queryParameter.charAt(20))) {
                                                                    int parseInt3 = Integer.parseInt(queryParameter.substring(21), 16) | (-16777216);
                                                                    try {
                                                                        wleVar.m = parseInt3;
                                                                        i18 = parseInt3;
                                                                    } catch (Exception e4) {
                                                                        e = e4;
                                                                        i18 = parseInt3;
                                                                        i20 = i12;
                                                                        i3 = i24;
                                                                        ug4.g(e, true);
                                                                        i21 = i20;
                                                                        i22 = i3;
                                                                        i23 = i4;
                                                                        int i3222 = i18;
                                                                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                        yle.B1(G02, mutate);
                                                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                        yle.B1(G02, mutate2);
                                                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                        yle.B1(G04, mutate3);
                                                                        int i3322 = i19;
                                                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                        yle.B1(G04, mutate4);
                                                                        i25 = 2;
                                                                        db7VarArr = new db7[2];
                                                                        xleVar = xleVar2;
                                                                        i26 = 0;
                                                                        while (true) {
                                                                            int i3422 = i25;
                                                                            if (i26 >= i25) {
                                                                            }
                                                                            th = th;
                                                                            r10 = 0;
                                                                            z = true;
                                                                            str3 = r10;
                                                                            ug4.g(th, z);
                                                                            str2 = str3;
                                                                            str = str2;
                                                                            nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
                                                                            yle.B1(r27 == 0 ? G05 : G06, r10);
                                                                            i26 = r27 + 1;
                                                                            i25 = i3422;
                                                                            db7VarArr = r33;
                                                                        }
                                                                        db7[] db7VarArr222 = db7VarArr;
                                                                        RectF rectF22 = new RectF();
                                                                        if (wleVar != null) {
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
                                                                        db7VarArr222[1].setBounds(ex7.q2, ex7.s3, bitmap.getWidth() - 20, ex7.e5);
                                                                        db7VarArr222[1].o(0, 560, 522);
                                                                        db7VarArr222[1].draw(canvas);
                                                                        db7VarArr222[1].setBounds(ex7.q2, 430, bitmap.getWidth() - 20, 522);
                                                                        db7VarArr222[1].o(430, 560, 522);
                                                                        db7VarArr222[1].draw(canvas);
                                                                        db7VarArr222[0].setBounds(20, ex7.t5, 399, 415);
                                                                        db7VarArr222[0].o(ex7.t5, 560, 522);
                                                                        db7VarArr222[0].draw(canvas);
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
                                                                        File file222 = new File(pg4.B(4), "-2147483648_" + apa.p() + ".jpg");
                                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222));
                                                                        apa.z();
                                                                        str = file222.getAbsolutePath();
                                                                        nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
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
                                                        ug4.g(e, true);
                                                        i21 = i20;
                                                        i22 = i3;
                                                        i23 = i4;
                                                        int i32222 = i18;
                                                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                        yle.B1(G02, mutate);
                                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                        yle.B1(G02, mutate2);
                                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                        yle.B1(G04, mutate3);
                                                        int i33222 = i19;
                                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                        yle.B1(G04, mutate4);
                                                        i25 = 2;
                                                        db7VarArr = new db7[2];
                                                        xleVar = xleVar2;
                                                        i26 = 0;
                                                        while (true) {
                                                            int i34222 = i25;
                                                            if (i26 >= i25) {
                                                            }
                                                            th = th;
                                                            r10 = 0;
                                                            z = true;
                                                            str3 = r10;
                                                            ug4.g(th, z);
                                                            str2 = str3;
                                                            str = str2;
                                                            nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
                                                            yle.B1(r27 == 0 ? G05 : G06, r10);
                                                            i26 = r27 + 1;
                                                            i25 = i34222;
                                                            db7VarArr = r33;
                                                        }
                                                        db7[] db7VarArr2222 = db7VarArr;
                                                        RectF rectF222 = new RectF();
                                                        if (wleVar != null) {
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
                                                        db7VarArr2222[1].setBounds(ex7.q2, ex7.s3, bitmap.getWidth() - 20, ex7.e5);
                                                        db7VarArr2222[1].o(0, 560, 522);
                                                        db7VarArr2222[1].draw(canvas);
                                                        db7VarArr2222[1].setBounds(ex7.q2, 430, bitmap.getWidth() - 20, 522);
                                                        db7VarArr2222[1].o(430, 560, 522);
                                                        db7VarArr2222[1].draw(canvas);
                                                        db7VarArr2222[0].setBounds(20, ex7.t5, 399, 415);
                                                        db7VarArr2222[0].o(ex7.t5, 560, 522);
                                                        db7VarArr2222[0].draw(canvas);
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
                                                        File file2222 = new File(pg4.B(4), "-2147483648_" + apa.p() + ".jpg");
                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222));
                                                        apa.z();
                                                        str = file2222.getAbsolutePath();
                                                        nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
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
                                        yle.B1(G02, mutate);
                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                        yle.B1(G02, mutate2);
                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                        yle.B1(G04, mutate3);
                                        int i332222 = i19;
                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                        yle.B1(G04, mutate4);
                                        i25 = 2;
                                        db7VarArr = new db7[2];
                                        xleVar = xleVar2;
                                        i26 = 0;
                                        while (true) {
                                            int i342222 = i25;
                                            if (i26 >= i25) {
                                                break;
                                            }
                                            try {
                                                db7[] db7VarArr3 = db7VarArr;
                                                int i35 = i26;
                                                mle mleVar = new mle(i26 == 1, T0, (byte) 0);
                                                db7VarArr3[i35] = mleVar;
                                                yle.B1(i35 == 0 ? G05 : G06, mleVar);
                                                i26 = i35 + 1;
                                                i25 = i342222;
                                                db7VarArr = db7VarArr3;
                                            } catch (Throwable th5) {
                                                th = th5;
                                            }
                                            th = th5;
                                            r10 = 0;
                                            z = true;
                                            str3 = r10;
                                            ug4.g(th, z);
                                            str2 = str3;
                                            str = str2;
                                            nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
                                        }
                                        db7[] db7VarArr22222 = db7VarArr;
                                        RectF rectF2222 = new RectF();
                                        r10 = (wleVar != null || TextUtils.isEmpty(wleVar.o) || (d = zwf.d(wleVar.o)) == null) ? 0 : d.a;
                                        if (i22 != 0) {
                                            if (i21 == 0 && r10 == 0) {
                                                colorDrawable = new ColorDrawable(i22);
                                            } else {
                                                T0.get(yle.Ce, -1);
                                                ?? bp7Var = new bp7(false, i22, i21, i23, i322222);
                                                colorDrawable = bp7Var;
                                                if (r10 != 0) {
                                                    bp7Var.v((int) (wleVar.p * 100.0f), r10);
                                                    bp7Var.w(bp7Var.f());
                                                    colorDrawable = bp7Var;
                                                }
                                            }
                                            colorDrawable.setBounds(0, ex7.E1, a.getWidth(), a.getHeight() - ex7.E1);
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
                                                                        ug4.g(th, true);
                                                                        if (fileInputStream != null) {
                                                                            try {
                                                                                fileInputStream.close();
                                                                            } catch (Exception e8) {
                                                                                ug4.g(e8, true);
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
                                                                        db7VarArr22222[1].setBounds(ex7.q2, ex7.s3, bitmap.getWidth() - 20, ex7.e5);
                                                                        db7VarArr22222[1].o(0, 560, 522);
                                                                        db7VarArr22222[1].draw(canvas);
                                                                        db7VarArr22222[1].setBounds(ex7.q2, 430, bitmap.getWidth() - 20, 522);
                                                                        db7VarArr22222[1].o(430, 560, 522);
                                                                        db7VarArr22222[1].draw(canvas);
                                                                        db7VarArr22222[0].setBounds(20, ex7.t5, 399, 415);
                                                                        db7VarArr22222[0].o(ex7.t5, 560, 522);
                                                                        db7VarArr22222[0].draw(canvas);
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
                                                                        File file22222 = new File(pg4.B(4), "-2147483648_" + apa.p() + ".jpg");
                                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222));
                                                                        apa.z();
                                                                        str = file22222.getAbsolutePath();
                                                                    } finally {
                                                                    }
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                }
                                                                nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
                                                            }
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                            i27 = 120;
                                                            bitmap = a;
                                                            z = true;
                                                            ug4.g(th, true);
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
                                                            db7VarArr22222[1].setBounds(ex7.q2, ex7.s3, bitmap.getWidth() - 20, ex7.e5);
                                                            db7VarArr22222[1].o(0, 560, 522);
                                                            db7VarArr22222[1].draw(canvas);
                                                            db7VarArr22222[1].setBounds(ex7.q2, 430, bitmap.getWidth() - 20, 522);
                                                            db7VarArr22222[1].o(430, 560, 522);
                                                            db7VarArr22222[1].draw(canvas);
                                                            db7VarArr22222[0].setBounds(20, ex7.t5, 399, 415);
                                                            db7VarArr22222[0].o(ex7.t5, 560, 522);
                                                            db7VarArr22222[0].draw(canvas);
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
                                                            File file222222 = new File(pg4.B(4), "-2147483648_" + apa.p() + ".jpg");
                                                            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222222));
                                                            apa.z();
                                                            str = file222222.getAbsolutePath();
                                                            nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
                                                        }
                                                    } else {
                                                        File d2 = qwf.d(strArr2[0]);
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
                                                                    ug4.g(e9, true);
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
                                            bp7 P = yle.P(bitmap.getWidth(), bitmap.getHeight() - 120);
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
                                        db7VarArr22222[1].setBounds(ex7.q2, ex7.s3, bitmap.getWidth() - 20, ex7.e5);
                                        db7VarArr22222[1].o(0, 560, 522);
                                        db7VarArr22222[1].draw(canvas);
                                        db7VarArr22222[1].setBounds(ex7.q2, 430, bitmap.getWidth() - 20, 522);
                                        db7VarArr22222[1].o(430, 560, 522);
                                        db7VarArr22222[1].draw(canvas);
                                        db7VarArr22222[0].setBounds(20, ex7.t5, 399, 415);
                                        db7VarArr22222[0].o(ex7.t5, 560, 522);
                                        db7VarArr22222[0].draw(canvas);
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
                                        File file2222222 = new File(pg4.B(4), "-2147483648_" + apa.p() + ".jpg");
                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222222));
                                        apa.z();
                                        str = file2222222.getAbsolutePath();
                                        nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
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
                                yle.B1(G02, mutate);
                                mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                yle.B1(G02, mutate2);
                                mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                yle.B1(G04, mutate3);
                                int i3322222 = i19;
                                mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                yle.B1(G04, mutate4);
                                i25 = 2;
                                db7VarArr = new db7[2];
                                xleVar = xleVar2;
                                i26 = 0;
                                while (true) {
                                    int i3422222 = i25;
                                    if (i26 >= i25) {
                                    }
                                    th = th5;
                                    r10 = 0;
                                    z = true;
                                    str3 = r10;
                                    ug4.g(th, z);
                                    str2 = str3;
                                    str = str2;
                                    nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
                                    yle.B1(i35 == 0 ? G05 : G06, mleVar);
                                    i26 = i35 + 1;
                                    i25 = i3422222;
                                    db7VarArr = db7VarArr3;
                                }
                                db7[] db7VarArr222222 = db7VarArr;
                                RectF rectF22222 = new RectF();
                                if (wleVar != null) {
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
                                db7VarArr222222[1].setBounds(ex7.q2, ex7.s3, bitmap.getWidth() - 20, ex7.e5);
                                db7VarArr222222[1].o(0, 560, 522);
                                db7VarArr222222[1].draw(canvas);
                                db7VarArr222222[1].setBounds(ex7.q2, 430, bitmap.getWidth() - 20, 522);
                                db7VarArr222222[1].o(430, 560, 522);
                                db7VarArr222222[1].draw(canvas);
                                db7VarArr222222[0].setBounds(20, ex7.t5, 399, 415);
                                db7VarArr222222[0].o(ex7.t5, 560, 522);
                                db7VarArr222222[0].draw(canvas);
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
                                File file22222222 = new File(pg4.B(4), "-2147483648_" + apa.p() + ".jpg");
                                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222222));
                                apa.z();
                                str = file22222222.getAbsolutePath();
                                nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
                            }
                        }
                        if (i14 != 0) {
                            i4 = i14;
                        }
                        if (wleVar == null) {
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
                        yle.B1(G02, mutate);
                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                        yle.B1(G02, mutate2);
                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                        yle.B1(G04, mutate3);
                        int i33222222 = i19;
                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                        yle.B1(G04, mutate4);
                        i25 = 2;
                        db7VarArr = new db7[2];
                        xleVar = xleVar2;
                        i26 = 0;
                        while (true) {
                            int i34222222 = i25;
                            if (i26 >= i25) {
                            }
                            th = th5;
                            r10 = 0;
                            z = true;
                            str3 = r10;
                            ug4.g(th, z);
                            str2 = str3;
                            str = str2;
                            nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
                            yle.B1(i35 == 0 ? G05 : G06, mleVar);
                            i26 = i35 + 1;
                            i25 = i34222222;
                            db7VarArr = db7VarArr3;
                        }
                        db7[] db7VarArr2222222 = db7VarArr;
                        RectF rectF222222 = new RectF();
                        if (wleVar != null) {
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
                        db7VarArr2222222[1].setBounds(ex7.q2, ex7.s3, bitmap.getWidth() - 20, ex7.e5);
                        db7VarArr2222222[1].o(0, 560, 522);
                        db7VarArr2222222[1].draw(canvas);
                        db7VarArr2222222[1].setBounds(ex7.q2, 430, bitmap.getWidth() - 20, 522);
                        db7VarArr2222222[1].o(430, 560, 522);
                        db7VarArr2222222[1].draw(canvas);
                        db7VarArr2222222[0].setBounds(20, ex7.t5, 399, 415);
                        db7VarArr2222222[0].o(ex7.t5, 560, 522);
                        db7VarArr2222222[0].draw(canvas);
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
                        File file222222222 = new File(pg4.B(4), "-2147483648_" + apa.p() + ".jpg");
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222222222));
                        apa.z();
                        str = file222222222.getAbsolutePath();
                        nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
                    }
                }
                i11 = i10 == 0 ? i10 : i2;
                if (wleVar != null) {
                }
                if (i13 == 0) {
                }
                i14 = i13;
                if (i14 != 0) {
                }
                if (wleVar == null) {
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
                yle.B1(G02, mutate);
                mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                yle.B1(G02, mutate2);
                mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                yle.B1(G04, mutate3);
                int i332222222 = i19;
                mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                yle.B1(G04, mutate4);
                i25 = 2;
                db7VarArr = new db7[2];
                xleVar = xleVar2;
                i26 = 0;
                while (true) {
                    int i342222222 = i25;
                    if (i26 >= i25) {
                    }
                    th = th5;
                    r10 = 0;
                    z = true;
                    str3 = r10;
                    ug4.g(th, z);
                    str2 = str3;
                    str = str2;
                    nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
                    yle.B1(i35 == 0 ? G05 : G06, mleVar);
                    i26 = i35 + 1;
                    i25 = i342222222;
                    db7VarArr = db7VarArr3;
                }
                db7[] db7VarArr22222222 = db7VarArr;
                RectF rectF2222222 = new RectF();
                if (wleVar != null) {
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
                db7VarArr22222222[1].setBounds(ex7.q2, ex7.s3, bitmap.getWidth() - 20, ex7.e5);
                db7VarArr22222222[1].o(0, 560, 522);
                db7VarArr22222222[1].draw(canvas);
                db7VarArr22222222[1].setBounds(ex7.q2, 430, bitmap.getWidth() - 20, 522);
                db7VarArr22222222[1].o(430, 560, 522);
                db7VarArr22222222[1].draw(canvas);
                db7VarArr22222222[0].setBounds(20, ex7.t5, 399, 415);
                db7VarArr22222222[0].o(ex7.t5, 560, 522);
                db7VarArr22222222[0].draw(canvas);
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
                File file2222222222 = new File(pg4.B(4), "-2147483648_" + apa.p() + ".jpg");
                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222222222));
                apa.z();
                str = file2222222222.getAbsolutePath();
                nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
            }
        }
        if (i8 != 0) {
            i3 = i8;
        }
        if (wleVar == null) {
        }
        if (i9 == 0) {
        }
        i10 = i9;
        if (i10 == 0) {
        }
        if (wleVar != null) {
        }
        if (i13 == 0) {
        }
        i14 = i13;
        if (i14 != 0) {
        }
        if (wleVar == null) {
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
        yle.B1(G02, mutate);
        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
        yle.B1(G02, mutate2);
        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
        yle.B1(G04, mutate3);
        int i3322222222 = i19;
        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
        yle.B1(G04, mutate4);
        i25 = 2;
        db7VarArr = new db7[2];
        xleVar = xleVar2;
        i26 = 0;
        while (true) {
            int i3422222222 = i25;
            if (i26 >= i25) {
            }
            th = th5;
            r10 = 0;
            z = true;
            str3 = r10;
            ug4.g(th, z);
            str2 = str3;
            str = str2;
            nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
            yle.B1(i35 == 0 ? G05 : G06, mleVar);
            i26 = i35 + 1;
            i25 = i3422222222;
            db7VarArr = db7VarArr3;
        }
        db7[] db7VarArr222222222 = db7VarArr;
        RectF rectF22222222 = new RectF();
        if (wleVar != null) {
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
        db7VarArr222222222[1].setBounds(ex7.q2, ex7.s3, bitmap.getWidth() - 20, ex7.e5);
        db7VarArr222222222[1].o(0, 560, 522);
        db7VarArr222222222[1].draw(canvas);
        db7VarArr222222222[1].setBounds(ex7.q2, 430, bitmap.getWidth() - 20, 522);
        db7VarArr222222222[1].o(430, 560, 522);
        db7VarArr222222222[1].draw(canvas);
        db7VarArr222222222[0].setBounds(20, ex7.t5, 399, 415);
        db7VarArr222222222[0].o(ex7.t5, 560, 522);
        db7VarArr222222222[0].draw(canvas);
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
        File file22222222222 = new File(pg4.B(4), "-2147483648_" + apa.p() + ".jpg");
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222222222));
        apa.z();
        str = file22222222222.getAbsolutePath();
        nm.h3(new j35((Object) mk7Var, (Object) str, (Object) str4, (Object) wleVar, (Object) xleVar, (byte) 24));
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
        cn7 cn7Var = (cn7) this.b;
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
        k2d k2dVar = (k2d) this.d;
        q0c q0cVar = (q0c) this.e;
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
                            cn7Var.p(e, z);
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
                    Typeface typeface = nm.a;
                    byte[] bArr3 = new byte[16];
                    System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                    encryptedChat.key_hash = bArr3;
                }
                SQLitePreparedStatement executeFast2 = cn7Var.b.executeFast("REPLACE INTO enc_chats VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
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
                                cn7Var.p(e, z);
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
                        executeFast2.bindLong(2, k2dVar.id);
                        executeFast2.bindString(3, cn7.N(k2dVar));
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
                        executeFast = cn7Var.b.executeFast("REPLACE INTO dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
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
            executeFast.bindLong(1, q0cVar.id);
            executeFast.bindInteger(2, q0cVar.last_message_date);
            executeFast.bindInteger(3, q0cVar.unread_count);
            executeFast.bindInteger(4, q0cVar.top_message);
            executeFast.bindInteger(5, q0cVar.read_inbox_max_id);
            executeFast.bindInteger(6, q0cVar.read_outbox_max_id);
            executeFast.bindInteger(7, 0);
            executeFast.bindInteger(8, q0cVar.unread_mentions_count);
            executeFast.bindInteger(9, q0cVar.pts);
            executeFast.bindInteger(10, 0);
            executeFast.bindInteger(11, q0cVar.pinnedNum);
            executeFast.bindInteger(12, q0cVar.flags);
            executeFast.bindInteger(13, q0cVar.folder_id);
            executeFast.bindNull(14);
            executeFast.bindInteger(15, q0cVar.unread_reactions_count);
            executeFast.bindInteger(16, 0);
            executeFast.bindInteger(17, q0cVar.ttl_period);
            executeFast.bindInteger(18, q0cVar.unread_poll_votes_count);
            executeFast.step();
            executeFast.dispose();
        } catch (Exception e5) {
            e = e5;
            sQLitePreparedStatement = executeFast;
            z = true;
            cn7Var.p(e, z);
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
        og8 og8Var = (og8) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        ubf ubfVar = (ubf) this.e;
        tg8 tg8Var = og8Var.x;
        if (tLObject instanceof okd) {
            okd okdVar = (okd) tLObject;
            mk7.w1(tg8Var.g2).o4(okdVar.users, false);
            mk7.w1(tg8Var.g2).h4(okdVar.chats, false);
            for (int i = 0; i < okdVar.stories.size(); i++) {
                if (okdVar.stories.get(i).id == storyItem.id) {
                    ubfVar.a(okdVar.stories.get(i).media.document);
                    return;
                }
            }
        }
        ubfVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        bw6 bw6Var = (bw6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.m9;
        if (bw6Var.g != null) {
            try {
                new File(bw6Var.g).delete();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        bw6Var.d = -1L;
        bw6Var.g = str;
        bw6Var.e = null;
        bw6Var.f = null;
        photoViewer.s5.b.setLoading(false);
        fn8 fn8Var = photoViewer.d;
        if (fn8Var != null) {
            fn8Var.X(photoViewer.R4);
        }
        ol8 ol8Var = photoViewer.k1;
        if (ol8Var != null) {
            ol8Var.setImage(bitmap);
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
        bw6 bw6Var = (bw6) this.c;
        bw6 bw6Var2 = (bw6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.m9;
        Bitmap decodeFile = BitmapFactory.decodeFile(bw6Var.I);
        if (decodeFile == null) {
            nm.h3(new zj8(photoViewer, (byte) 13));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(bw6Var2.I, iArr, 0L);
        int max = Math.max(iArr[1], bw6Var2.F);
        int max2 = Math.max(iArr[2], bw6Var2.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(nm.M(26.0f), nm.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            nm.h3(new f57(photoViewer, bw6Var2, str, createBitmap2, (byte) 21));
        } catch (Exception e) {
            ug4.g(e, true);
            nm.h3(new zj8(photoViewer, (byte) 14));
        }
    }

    private final void f() {
        hl8 hl8Var = (hl8) this.b;
        TLObject tLObject = (TLObject) this.c;
        t9f t9fVar = (t9f) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = hl8Var.b;
        if (tLObject instanceof pjd) {
            pjd pjdVar = (pjd) tLObject;
            int i = photoViewer.X;
            ArrayList arrayList = photoViewer.h7;
            mk7.w1(i).o4(pjdVar.users, false);
            k2d b2 = mk7.w1(photoViewer.X).b2(Long.valueOf(t9fVar.n));
            if (pjdVar.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, pjdVar.photo);
                }
                if (b2 != null) {
                    b2.photo.photo_id = pjdVar.photo.id;
                    t9fVar.v(b2);
                    t9fVar.u(true);
                }
            }
        }
    }

    private final void g() {
        ((nt8) this.b).k0((TLRPC.TL_error) this.c, (TLObject) this.d, (yud) this.e);
    }

    private final void h() {
        tw8 tw8Var = (tw8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        fib fibVar = (fib) this.d;
        boolean[] zArr = (boolean[]) this.e;
        tn0 tn0Var = tw8Var.K;
        Bitmap bitmap = tw8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            tw8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        tw8Var.a = bitmap2;
        if (fibVar != null && !fibVar.c && fibVar.K && bitmap2 != null) {
            fibVar.k0 = bitmap2.getWidth();
            fibVar.l0 = tw8Var.a.getHeight();
            fibVar.z();
        }
        if (zArr[0] && fibVar != null && tn0Var != null && tw8Var.a != null) {
            tn0Var.e();
            tn0Var.f(fibVar.b(0.2f, tw8Var.a), false);
            bkb bkbVar = tw8Var.w;
            if (bkbVar != null) {
                bkbVar.run();
            }
        }
        tw8Var.r();
        tw8Var.invalidate();
    }

    private final void i() {
        ((PrivacyControlActivity) this.b).L0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    private final void j() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        ze zeVar = (ze) this.c;
        TLObject tLObject = (TLObject) this.d;
        fpd fpdVar = (fpd) this.e;
        privacySettingsActivity.getClass();
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (mob.d(psb.b, tLObject)) {
            privacySettingsActivity.U = true;
            privacySettingsActivity.getContactsController().L = fpdVar.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0898  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x08a3  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0918  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x092d  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0a08  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0943  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x08df  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x08eb  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0904  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x08e7  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x08d1  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x08a6  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x089b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        Bundle bundle;
        fv5 fv5Var;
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
        sp6 sp6Var;
        int i2;
        mk7 mk7Var;
        SparseBooleanArray sparseBooleanArray;
        mk7 mk7Var2;
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z3;
        int i3;
        SQLitePreparedStatement sQLitePreparedStatement2;
        boolean z4;
        k2d k2dVar;
        bxb O0;
        String str;
        String M0;
        int i4;
        String str2;
        String a0;
        o41 I;
        gd8 gd8Var;
        gd8 gd8Var2;
        fib fibVar;
        File file;
        ArrayList arrayList3;
        TL_stories.StoryItem storyItem;
        int i5;
        kmb kmbVar;
        String str3 = "";
        byte b = 4;
        long j = 0;
        int i6 = 0;
        switch (this.a) {
            case 0:
                l57 l57Var = (l57) this.b;
                mn9 mn9Var = (mn9) this.c;
                try {
                    mn9Var.m(l57Var.b((j47) this.d, (b96) this.e));
                    return;
                } catch (RuntimeException e) {
                    mn9Var.l(e);
                    return;
                }
            case 1:
                Bitmap bitmap2 = null;
                c90 c90Var = (c90) this.b;
                AtomicInteger atomicInteger = (AtomicInteger) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (atomicInteger.incrementAndGet() == arrayList4.size()) {
                    ArrayList arrayList6 = new ArrayList();
                    int i7 = 0;
                    while (i7 < arrayList5.size()) {
                        we6 we6Var = (we6) arrayList5.get(i7);
                        if (we6Var != null) {
                            try {
                                bitmap = (Bitmap) uph.a(we6Var);
                            } catch (CancellationException | ExecutionException e2) {
                                tgg.c("MediaSessionLegacyStub", "Failed to get bitmap", e2);
                            }
                            u07 u07Var = (u07) arrayList4.get(i7);
                            int i8 = m96.a;
                            String str4 = !u07Var.a.equals("") ? bitmap2 : u07Var.a;
                            c17 c17Var = u07Var.d;
                            Bitmap bitmap3 = bitmap == null ? bitmap : bitmap2;
                            bundle = c17Var.K;
                            CharSequence charSequence3 = c17Var.a;
                            CharSequence charSequence4 = c17Var.g;
                            CharSequence charSequence5 = c17Var.f;
                            fv5Var = c17Var.L;
                            Integer num = c17Var.J;
                            Integer num2 = c17Var.q;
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
                                    bundle4.putLong("android.media.extra.BT_FOLDER_TYPE", m96.a(intValue));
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
                            if (!fv5Var.isEmpty()) {
                                if (bundle3 == null) {
                                    bundle3 = new Bundle();
                                }
                                bundle3.putStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST", new ArrayList<>(fv5Var));
                            }
                            charSequence = c17Var.e;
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
                                    String[] strArr = e17.d;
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
                                                charSequence2 = c17Var.b;
                                                break;
                                            case 1:
                                            default:
                                                charSequence2 = null;
                                                break;
                                            case 2:
                                                charSequence2 = c17Var.A;
                                                break;
                                            case 3:
                                                charSequence2 = charSequence5;
                                                break;
                                            case 4:
                                                charSequence2 = charSequence4;
                                                break;
                                            case 5:
                                                charSequence2 = c17Var.B;
                                                break;
                                            case 6:
                                                charSequence2 = c17Var.c;
                                                break;
                                            case 7:
                                                charSequence2 = charSequence3;
                                                break;
                                            case '\b':
                                                charSequence2 = c17Var.d;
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
                            arrayList6.add(new a57(new c07(str4, charSequence, charSequence5, charSequence4, bitmap3, c17Var.n, bundle3, u07Var.f.a), i7 != -1 ? -1L : i7));
                            i7++;
                            arrayList5 = arrayList2;
                            arrayList4 = arrayList;
                            bitmap2 = null;
                        }
                        bitmap = bitmap2;
                        u07 u07Var2 = (u07) arrayList4.get(i7);
                        int i82 = m96.a;
                        if (!u07Var2.a.equals("")) {
                        }
                        c17 c17Var2 = u07Var2.d;
                        if (bitmap == null) {
                        }
                        bundle = c17Var2.K;
                        CharSequence charSequence32 = c17Var2.a;
                        CharSequence charSequence42 = c17Var2.g;
                        CharSequence charSequence52 = c17Var2.f;
                        fv5Var = c17Var2.L;
                        Integer num3 = c17Var2.J;
                        Integer num22 = c17Var2.q;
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
                        if (!fv5Var.isEmpty()) {
                        }
                        charSequence = c17Var2.e;
                        if (charSequence == null) {
                        }
                        arrayList6.add(new a57(new c07(str4, charSequence, charSequence52, charSequence42, bitmap3, c17Var2.n, bundle3, u07Var2.f.a), i7 != -1 ? -1L : i7));
                        i7++;
                        arrayList5 = arrayList2;
                        arrayList4 = arrayList;
                        bitmap2 = null;
                    }
                    ((d67) c90Var.e).p.K(arrayList6);
                    return;
                }
                return;
            case 2:
                l57 l57Var2 = (l57) this.b;
                a77 a77Var = (a77) this.c;
                j47 j47Var = (j47) this.d;
                List list = (List) this.e;
                if (l57Var2.i()) {
                    return;
                }
                l57Var2.t();
                a77Var.a(l57Var2.t, j47Var, list);
                return;
            case 3:
                f77 f77Var = (f77) this.c;
                l57 l57Var3 = (l57) this.b;
                j47 j47Var2 = (j47) this.d;
                vq5 vq5Var = (vq5) this.e;
                if (l57Var3.i()) {
                    f77Var.c.remove(j47Var2);
                    z0i.a(vq5Var);
                    return;
                } else {
                    we6 l = l57Var3.l(j47Var2);
                    l.b(new ay4((Object) l, (Object) new zzf(f77Var, j47Var2, l57Var3, vq5Var, (byte) 9), (byte) 0), new jg2(f77Var, b));
                    return;
                }
            case 4:
                l57 l57Var4 = (l57) this.b;
                hla hlaVar = (hla) this.c;
                ov2 ov2Var = (ov2) this.d;
                we6 we6Var2 = (we6) this.e;
                if (l57Var4.i()) {
                    hlaVar.l(null);
                    return;
                }
                try {
                    ov2Var.accept(we6Var2);
                    hlaVar.l(null);
                    return;
                } catch (Throwable th) {
                    hlaVar.m(th);
                    return;
                }
            case 5:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                w61 w61Var = (w61) this.c;
                j81 j81Var = (j81) this.d;
                Runnable runnable = (Runnable) this.e;
                if (tL_error != null) {
                    v41.Y().g0(tL_error, false);
                    return;
                }
                w61Var.setLoading(false);
                j81Var.dismiss();
                eu2.v(null, 2131746576, v41.Y(), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 6:
                ge7 ge7Var = (ge7) this.b;
                em1 em1Var = (em1) this.c;
                String str6 = (String) this.d;
                uy uyVar = (uy) this.e;
                je7 je7Var = ge7Var.w.d;
                if (em1Var != null) {
                    je7Var.w.p(str6, em1Var);
                    if (!uyVar.b && (i = uyVar.a) >= 0) {
                        View m = je7Var.h.m(i);
                        if (m instanceof dbb) {
                            ge7Var.r.e = em1Var;
                            dbb dbbVar = (dbb) m;
                            dbbVar.b.x0.d(false, false);
                            dbbVar.g(false);
                        }
                    }
                }
                ge7Var.f();
                return;
            case 7:
                mk7 mk7Var3 = (mk7) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                zkd zkdVar = (zkd) this.d;
                sp6 sp6Var2 = (sp6) this.e;
                if (!arrayList7.isEmpty()) {
                    nm.h3(new kh7(mk7Var3, arrayList7, zkdVar, (byte) 2));
                }
                mk7Var3.getMessagesStorage().p1(zkdVar.new_messages, true, false, false, mk7Var3.getDownloadController().l(), false, 0, 0L);
                for (int i13 = 0; i13 < sp6Var2.m(); i13++) {
                    long j2 = sp6Var2.j(i13);
                    ArrayList arrayList8 = (ArrayList) sp6Var2.n(i13);
                    mk7Var3.getMediaDataController().a1(arrayList8, j2, 0, 0L, new cf7(mk7Var3, j2, arrayList8, (byte) 2), 0, null);
                }
                return;
            case 8:
                mk7 mk7Var4 = (mk7) this.b;
                ydd yddVar = (ydd) this.c;
                sp6 sp6Var3 = (sp6) this.d;
                sp6 sp6Var4 = (sp6) this.e;
                SparseBooleanArray sparseBooleanArray2 = mk7Var4.a2;
                SparseBooleanArray sparseBooleanArray3 = mk7Var4.Z1;
                sp6 sp6Var5 = mk7Var4.Y;
                SparseArray sparseArray = mk7Var4.a0;
                sp6 sp6Var6 = mk7Var4.X;
                sp6 sp6Var7 = mk7Var4.W;
                ArrayList arrayList9 = mk7Var4.y;
                mk7Var4.j2 = false;
                mk7Var4.n(yddVar.dialogs);
                zz6 mediaDataController = mk7Var4.getMediaDataController();
                mediaDataController.H(false);
                mediaDataController.N0();
                mk7Var4.o4(yddVar.users, false);
                mk7Var4.h4(yddVar.chats, false);
                int i14 = 0;
                while (i14 < arrayList9.size()) {
                    g0c g0cVar = (g0c) arrayList9.get(i14);
                    if (gj3.B(g0cVar.id)) {
                        sparseBooleanArray = sparseBooleanArray3;
                    } else {
                        sp6Var7.l(g0cVar.id);
                        ArrayList arrayList10 = (ArrayList) sp6Var6.f(g0cVar.id);
                        sparseBooleanArray = sparseBooleanArray3;
                        sp6Var6.l(g0cVar.id);
                        if (arrayList10 != null) {
                            int i15 = 0;
                            while (i15 < arrayList10.size()) {
                                dc7 dc7Var = (dc7) arrayList10.get(i15);
                                if (dc7Var != null) {
                                    mk7Var2 = mk7Var4;
                                    if (dc7Var.k.peer_id.channel_id == 0) {
                                        sparseArray.remove(dc7Var.j1());
                                    }
                                    long j3 = dc7Var.k.random_id;
                                    if (j3 != 0) {
                                        sp6Var5.l(j3);
                                    }
                                } else {
                                    mk7Var2 = mk7Var4;
                                }
                                i15++;
                                mk7Var4 = mk7Var2;
                            }
                        }
                    }
                    i14++;
                    sparseBooleanArray3 = sparseBooleanArray;
                    mk7Var4 = mk7Var4;
                }
                SparseBooleanArray sparseBooleanArray4 = sparseBooleanArray3;
                int i16 = 0;
                while (true) {
                    mk7 mk7Var5 = mk7Var4;
                    if (i16 >= sp6Var3.m()) {
                        arrayList9.clear();
                        int m2 = sp6Var7.m();
                        for (int i17 = 0; i17 < m2; i17++) {
                            g0c g0cVar2 = (g0c) sp6Var7.n(i17);
                            if (mk7Var5.z0.h(g0cVar2.id) < 0) {
                                arrayList9.add(g0cVar2);
                            }
                        }
                        mk7Var5.m5(null);
                        sparseBooleanArray4.put(0, true);
                        sparseBooleanArray2.put(0, false);
                        sparseBooleanArray4.put(1, true);
                        sparseBooleanArray2.put(1, false);
                        int m3 = mk7Var5.getUserConfig().m(0);
                        long[] g = mk7Var5.getUserConfig().g(0);
                        if (m3 < 400) {
                            long j4 = g[0];
                            if (j4 != -1 && j4 != 2147483647L) {
                                mk7Var5.g3(0, 0, 100, false, null);
                            }
                        }
                        mk7Var5.getNotificationCenter().k(3, new Object[0]);
                        return;
                    }
                    long j5 = sp6Var3.j(i16);
                    g0c g0cVar3 = (g0c) sp6Var3.n(i16);
                    zz6 zz6Var = mediaDataController;
                    zz6Var.D1(g0cVar3.id, 0L, g0cVar3.draft);
                    d1c d1cVar = g0cVar3.draft;
                    if (d1cVar instanceof e1c) {
                        zz6Var.V1(g0cVar3.id, 0L, d1cVar, null, false);
                    }
                    sp6Var7.k(j5, g0cVar3);
                    ArrayList arrayList11 = (ArrayList) sp6Var4.f(g0cVar3.id);
                    sp6Var6.k(j5, arrayList11);
                    if (arrayList11 != null) {
                        int i18 = 0;
                        while (i18 < arrayList11.size()) {
                            dc7 dc7Var2 = (dc7) arrayList11.get(i18);
                            if (dc7Var2 == null || dc7Var2.k.peer_id.channel_id != 0) {
                                sp6Var = sp6Var4;
                                i2 = i16;
                                mk7Var = mk7Var5;
                            } else {
                                sparseArray.put(dc7Var2.j1(), dc7Var2);
                                mk7Var = mk7Var5;
                                sp6Var = sp6Var4;
                                mk7Var.R = Math.min(mk7Var.R, dc7Var2.k.date);
                                i2 = i16;
                                long j6 = dc7Var2.k.random_id;
                                if (j6 != 0) {
                                    sp6Var5.k(j6, dc7Var2);
                                }
                            }
                            i18++;
                            i16 = i2;
                            mk7Var5 = mk7Var;
                            sp6Var4 = sp6Var;
                        }
                    }
                    mk7Var4 = mk7Var5;
                    mk7Var4.o4.f(j5);
                    i16++;
                    mediaDataController = zz6Var;
                    sp6Var4 = sp6Var4;
                }
                break;
            case 9:
                a();
                return;
            case 10:
                cn7 cn7Var = (cn7) this.b;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
                SparseIntArray sparseIntArray = (SparseIntArray) this.e;
                cn7Var.getClass();
                try {
                    if (cn7.v0(longSparseIntArray)) {
                        i3 = 0;
                    } else {
                        SQLitePreparedStatement executeFast = cn7Var.b.executeFast("DELETE FROM unread_push_messages WHERE uid = ? AND mid <= ?");
                        int i19 = 0;
                        while (i19 < longSparseIntArray.size()) {
                            try {
                                long keyAt = longSparseIntArray.keyAt(i19);
                                int i20 = longSparseIntArray.get(keyAt);
                                SQLiteDatabase sQLiteDatabase = cn7Var.b;
                                Locale locale = Locale.US;
                                String str7 = "UPDATE messages_v2" + cn7Var.W + " SET read_state = read_state | 1 WHERE uid = %d AND mid > 0 AND mid <= %d AND read_state IN(0,2) AND out = 0";
                                Long valueOf = Long.valueOf(keyAt);
                                Integer valueOf2 = Integer.valueOf(i20);
                                int i21 = i6;
                                Object[] objArr = new Object[2];
                                objArr[i21] = valueOf;
                                objArr[1] = valueOf2;
                                sQLiteDatabase.executeFast(String.format(locale, str7, objArr)).stepThis().dispose();
                                executeFast.requery();
                                executeFast.bindLong(1, keyAt);
                                executeFast.bindInteger(2, i20);
                                executeFast.step();
                                i19++;
                                i6 = i21;
                            } catch (Exception e3) {
                                e = e3;
                                sQLitePreparedStatement = executeFast;
                                z3 = true;
                                try {
                                    cn7Var.p(e, z3);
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
                        i3 = i6;
                        executeFast.dispose();
                    }
                    if (!cn7.v0(longSparseIntArray2)) {
                        for (int i22 = i3; i22 < longSparseIntArray2.size(); i22++) {
                            long keyAt2 = longSparseIntArray2.keyAt(i22);
                            int i23 = longSparseIntArray2.get(keyAt2);
                            SQLiteDatabase sQLiteDatabase2 = cn7Var.b;
                            Locale locale2 = Locale.US;
                            sQLiteDatabase2.executeFast("UPDATE messages_v2 SET read_state = read_state | 1 WHERE uid = " + keyAt2 + " AND mid > 0 AND mid <= " + i23 + " AND read_state IN(0,2) AND out = 1").stepThis().dispose();
                        }
                    }
                    if (sparseIntArray != null) {
                        if ((sparseIntArray.size() == 0 ? 1 : i3) == 0) {
                            for (int i24 = i3; i24 < sparseIntArray.size(); i24++) {
                                long E = gj3.E(sparseIntArray.keyAt(i24));
                                int valueAt = sparseIntArray.valueAt(i24);
                                SQLitePreparedStatement executeFast2 = cn7Var.b.executeFast("UPDATE messages_v2 SET read_state = read_state | 1 WHERE uid = ? AND date <= ? AND read_state IN(0,2) AND out = 1");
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
                                    cn7Var.p(e, z3);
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
                cn7 cn7Var2 = (cn7) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                String str8 = (String) this.d;
                String str9 = (String) this.e;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = cn7Var2.b;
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
                        } catch (Exception e6) {
                            e = e6;
                            z4 = true;
                            cn7Var2.p(e, z4);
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
                ov7 ov7Var = (ov7) this.b;
                ev evVar = (ev) this.c;
                TLObject tLObject = (TLObject) this.d;
                ic5 ic5Var = (ic5) this.e;
                evVar.c(false);
                if (tLObject instanceof fad) {
                    fad fadVar = (fad) tLObject;
                    ov7Var.d().o4(fadVar.users, false);
                    ov7Var.d().h4(fadVar.chats, false);
                    long n = gj3.n(fadVar.peer);
                    if (n >= 0) {
                        k2dVar = ov7Var.d().b2(Long.valueOf(n));
                        ic5Var.a(k2dVar);
                        return;
                    }
                }
                k2dVar = null;
                ic5Var.a(k2dVar);
                return;
            case 15:
                nz7 nz7Var = (nz7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                ArrayList arrayList14 = (ArrayList) this.e;
                q5a q5aVar = nz7Var.h;
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = nz7Var.n;
                if (notificationsCustomSettingsActivity.f) {
                    nz7Var.f = null;
                    nz7Var.d = arrayList12;
                    nz7Var.e = arrayList13;
                    q5aVar.f(arrayList14, null);
                    if (notificationsCustomSettingsActivity.f && !q5aVar.e()) {
                        notificationsCustomSettingsActivity.c.c();
                    }
                    nz7Var.f();
                    return;
                }
                return;
            case 16:
                OpusDred.lambda$whenReadyForGroupCall$0((boolean[]) this.b, (Runnable[]) this.c, (Runnable[]) this.d, (Runnable) this.e);
                return;
            case 17:
                m mVar = (m) this.b;
                lr5 lr5Var = (lr5) this.c;
                Activity activity = (Activity) this.d;
                TLRPC.Message message = (TLRPC.Message) this.e;
                mVar.e1 = true;
                mVar.j1 = 1;
                mVar.J0(lr5Var, activity);
                c7c c7cVar = mVar.f1;
                boolean z5 = c7cVar instanceof q7c;
                boolean z6 = z5 && (((q7c) c7cVar).purpose instanceof jbc);
                boolean z7 = z5 && (((q7c) c7cVar).purpose instanceof kbc);
                if (!z5 && (gd8Var2 = mVar.d1) != null) {
                    gd8Var2.d(mVar.j1);
                }
                mVar.q0();
                if (z5 && (gd8Var = mVar.d1) != null) {
                    gd8Var.d(mVar.j1);
                }
                long n0 = mVar.n0();
                if (n0 > 0) {
                    str3 = faf.l(mVar.getMessagesController().b2(Long.valueOf(n0)));
                } else if (n0 < 0 && (O0 = mVar.getMessagesController().O0(Long.valueOf(-n0))) != null) {
                    str3 = O0.title;
                }
                long m0 = mVar.m0();
                int i25 = z5 ? (z6 || z7) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                if (z5) {
                    if (z7) {
                        i4 = 2131744512;
                        str = null;
                    } else {
                        str = null;
                        if (z6) {
                            i4 = 2131744520;
                        } else {
                            M0 = fj6.M0(2131744579, null);
                        }
                    }
                    M0 = fj6.M0(i4, str);
                } else {
                    M0 = null;
                }
                if (z5) {
                    a0 = z7 ? fj6.H(',', "StarsGiveawaySentPopupInfo", (int) m0) : fj6.K(z6 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) m0, ',', str3);
                    str2 = null;
                } else {
                    str2 = null;
                    a0 = fj6.a0(null, null, 2131746933, mVar.V0[0], mVar.u0);
                }
                SpannableStringBuilder X2 = nm.X2(a0);
                e T = LaunchActivity.T();
                if (T != null) {
                    v41 b0 = v41.b0(T);
                    if (n0 == 0 || M0 == null || z7) {
                        String str10 = M0;
                        I = str10 != null ? b0.I(i25, str10, X2) : b0.Q(i25, 36, X2);
                    } else {
                        I = b0.L(i25, M0, X2, fj6.M0(2131742963, str2), new ni6((byte) 2, n0));
                    }
                    I.s = false;
                    I.j = 5000;
                    if (message != null) {
                        f93 f93Var = new f93(mVar, I, z6, message, (byte) 3);
                        t31 t31Var = I.e;
                        if (t31Var != null) {
                            t31Var.setOnClickListener(f93Var);
                        }
                    }
                    I.k(z7);
                    return;
                }
                return;
            case 18:
                ((m) this.b).t0((TLObject) this.c, (TLRPC.TL_error) this.d, (znd) this.e);
                return;
            case 19:
                og8 og8Var = (og8) this.b;
                Activity activity2 = (Activity) this.c;
                lmb lmbVar = (lmb) this.d;
                rg8 rg8Var = (rg8) this.e;
                rlb D = rlb.D(activity2, og8Var.x.g2);
                d50 d50Var = og8Var.x.q2;
                if (d50Var != null && (kmbVar = (kmb) d50Var.c) != null) {
                    j = kmbVar.currentPosition;
                }
                qu3 qu3Var = mk7.w1(og8Var.x.g2).S1().w;
                TL_stories.StoryItem storyItem2 = og8Var.x.s1.a;
                long j7 = storyItem2.dialogId;
                ArrayList arrayList15 = qu3Var.b;
                int size = arrayList15.size();
                while (i6 < size) {
                    Object obj = arrayList15.get(i6);
                    int i26 = i6 + 1;
                    fib fibVar2 = (fib) obj;
                    if (fibVar2.g && storyItem2.id == fibVar2.f && j7 == fibVar2.e) {
                        TLRPC.MessageMedia messageMedia = storyItem2.media;
                        TLRPC.Document document2 = messageMedia.document;
                        if (document2 != null) {
                            i5 = i26;
                            long j8 = document2.id;
                            arrayList3 = arrayList15;
                            storyItem = storyItem2;
                            if (j8 != fibVar2.H) {
                                continue;
                            }
                        } else {
                            arrayList3 = arrayList15;
                            storyItem = storyItem2;
                            i5 = i26;
                        }
                        TLRPC.Photo photo = messageMedia.photo;
                        if (photo == null || photo.id == fibVar2.I) {
                            fibVar2.h = true;
                            fibVar = fibVar2;
                            if (fibVar != null || fibVar.u || (file = fibVar.L) == null || !file.exists()) {
                                fibVar = fib.n(og8Var.x.s1.f(), og8Var.x.s1.a);
                                fibVar.e = og8Var.x.f1;
                            }
                            fib g2 = fibVar.g();
                            if (og8Var.x.u0()) {
                                tg8 tg8Var = og8Var.x;
                                g2.J0 = tg8Var.f1;
                                g2.L0 = mk7.s5(tg8Var.s1.a.media);
                                pfb pfbVar = lmbVar.R0;
                                if (pfbVar instanceof jfb) {
                                    g2.K0 = ((jfb) pfbVar).E;
                                }
                            }
                            D.S(nlb.d(lmbVar), g2, j);
                            D.U = new fg8(og8Var, (byte) 2);
                            D.V = new gg8(og8Var, rg8Var, (byte) 1);
                            return;
                        }
                    } else {
                        arrayList3 = arrayList15;
                        storyItem = storyItem2;
                        i5 = i26;
                    }
                    i6 = i5;
                    storyItem2 = storyItem;
                    arrayList15 = arrayList3;
                }
                fibVar = null;
                if (fibVar != null) {
                }
                fibVar = fib.n(og8Var.x.s1.f(), og8Var.x.s1.a);
                fibVar.e = og8Var.x.f1;
                fib g22 = fibVar.g();
                if (og8Var.x.u0()) {
                }
                D.S(nlb.d(lmbVar), g22, j);
                D.U = new fg8(og8Var, (byte) 2);
                D.V = new gg8(og8Var, rg8Var, (byte) 1);
                return;
            case 20:
                c();
                return;
            case 21:
                d();
                return;
            case 22:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Bitmap bitmap4 = (Bitmap) this.c;
                boolean[] zArr = (boolean[]) this.d;
                tk8 tk8Var = (tk8) this.e;
                Drawable[] drawableArr = PhotoViewer.m9;
                ImageView imageView = photoViewer.A3;
                if (imageView != null) {
                    imageView.setImageBitmap(bitmap4);
                    photoViewer.A3.setVisibility(0);
                    SurfaceView surfaceView = photoViewer.G2;
                    if (surfaceView != null) {
                        surfaceView.setVisibility(4);
                    }
                    if (zArr[0]) {
                        return;
                    }
                    zArr[0] = true;
                    tk8Var.run();
                    return;
                }
                return;
            case 23:
                e();
                return;
            case 24:
                f();
                return;
            case 25:
                g();
                return;
            case 26:
                h();
                return;
            case 27:
                i();
                return;
            case 28:
                j();
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str11 = (String) this.e;
                RectF rectF = ProfileActivity.o7;
                profileActivity.X2(tL_error2, tLObject2, str11);
                return;
        }
    }

    public /* synthetic */ f57(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
