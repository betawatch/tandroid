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
import org.telegram.tlgen.TLMethod_account_getTmpPassword;
import org.telegram.tlgen.TLMethod_account_setAccountTTL;
import org.telegram.tlgen.TLMethod_channels_updatePaidMessagesPrice;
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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jb7(e58 e58Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = e58Var;
        this.d = arrayList;
        this.e = arrayList2;
        this.c = arrayList3;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(52:0|1|2|3|(2:273|274)|5|7|8|9|(3:11|12|13)(1:269)|14|(1:266)(2:17|(38:19|(1:21)(1:263)|(1:262)(2:24|(34:26|(1:28)(1:258)|(1:257)(2:31|(30:33|(1:35)(1:254)|(1:253)(2:38|(25:40|41|(5:184|185|(2:187|(14:189|190|191|192|193|194|(1:240)(4:198|199|200|201)|202|(1:236)(5:206|207|208|209|210)|211|212|(5:216|217|218|219|220)|230|228))|247|228)(1:43)|44|45|46|(9:47|(7:49|50|(1:52)(1:61)|53|54|(2:56|57)(2:59|60)|58)(1:70)|62|63|64|65|66|67|68)|71|(1:182)(1:77)|78|(2:(2:107|(1:109))(1:82)|83)(2:(7:115|116|(1:118)(6:171|172|173|174|175|176)|119|(5:123|(2:125|(1:126))|130|(1:132)(1:169)|(3:134|135|(2:137|138)))|170|(0))(1:113)|114)|(1:85)|86|(1:88)|(1:90)|91|(1:93)|(1:95)|97|98|99|100|101|67|68))|(1:251)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(1:73)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:256)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:260)(1:261)|(0)(0)|(0)|257|(0)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:265)|(0)(0)|(0)|262|(0)(0)|(0)(0)|(0)|257|(0)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x059d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x059f, code lost:
    
        rk4.g(r0, true);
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
    /* JADX WARN: Type inference failed for: r7v18, types: [pu7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        ?? r10;
        cq7 cq7Var;
        c7c c7cVar;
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
        qg7[] qg7VarArr;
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
        ohd d;
        cq7 cq7Var2 = (cq7) this.b;
        String str4 = (String) this.c;
        b7c b7cVar = (b7c) this.d;
        c7c c7cVar2 = (c7c) this.e;
        int i30 = d7c.a;
        try {
            strArr = new String[1];
            T0 = d7c.T0(new File(str4), null, strArr);
            if (b7cVar != null) {
                try {
                    d7c.D(T0, b7cVar.b);
                } catch (Throwable th) {
                    th = th;
                    str3 = null;
                    z = true;
                    cq7Var = cq7Var2;
                    c7cVar = c7cVar2;
                }
            }
            i = d7c.cm.get(d7c.a5, -1);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            a = of1.a(560, 678);
            canvas = new Canvas(a);
            paint = new Paint();
            G0 = d7c.G0(T0, d7c.m8);
            G02 = d7c.G0(T0, d7c.p8);
            try {
                G03 = d7c.G0(T0, d7c.De);
                G04 = d7c.G0(T0, d7c.Ie);
                G05 = d7c.G0(T0, d7c.la);
                G06 = d7c.G0(T0, d7c.lb);
                T0.get(d7c.ob);
                int i31 = T0.get(d7c.ye);
                i2 = T0.get(d7c.ze);
                i3 = i31;
                i4 = T0.get(d7c.Ae);
                i5 = T0.get(d7c.Be);
                if (b7cVar != null) {
                    cq7Var = cq7Var2;
                    i6 = 0;
                    try {
                        i7 = (int) b7cVar.j;
                    } catch (Throwable th2) {
                        th = th2;
                        c7cVar = c7cVar2;
                        r10 = 0;
                        z = true;
                        str3 = r10;
                        rk4.g(th, z);
                        str2 = str3;
                        str = str2;
                        cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
                    }
                } else {
                    cq7Var = cq7Var2;
                    i6 = 0;
                    i7 = 0;
                }
            } catch (Throwable th3) {
                th = th3;
                cq7Var = cq7Var2;
            }
        } catch (Throwable th4) {
            th = th4;
            r10 = 0;
            cq7Var = cq7Var2;
            c7cVar = c7cVar2;
        }
        if (i7 != 0 || b7cVar == null) {
            i8 = i7;
        } else {
            i8 = i7;
            if (b7cVar.j != 0) {
                i3 = i6;
                i9 = b7cVar == null ? (int) b7cVar.k : i6;
                if (i9 == 0 || b7cVar == null) {
                    i10 = i9;
                } else {
                    i10 = i9;
                    if (b7cVar.k != 0) {
                        i11 = i6;
                        if (b7cVar != null) {
                            i12 = i11;
                            i13 = (int) b7cVar.l;
                        } else {
                            i12 = i11;
                            i13 = i6;
                        }
                        if (i13 == 0 || b7cVar == null) {
                            i14 = i13;
                        } else {
                            i14 = i13;
                            if (b7cVar.l != 0) {
                                i4 = i6;
                                i15 = b7cVar == null ? (int) b7cVar.m : i6;
                                if (i15 == 0 || b7cVar == null) {
                                    i16 = i15;
                                } else {
                                    i16 = i15;
                                    if (b7cVar.m != 0) {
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
                                            if (b7cVar != null) {
                                                if (!TextUtils.isEmpty(queryParameter)) {
                                                    i18 = i17;
                                                    strArr2 = strArr;
                                                    try {
                                                        int parseInt = Integer.parseInt(queryParameter.substring(i6, 6), 16) | (-16777216);
                                                        try {
                                                            b7cVar.j = parseInt;
                                                            if (queryParameter.length() < 13 || !cn.U1(queryParameter.charAt(6))) {
                                                                i24 = parseInt;
                                                                i20 = i12;
                                                            } else {
                                                                i20 = Integer.parseInt(queryParameter.substring(7, 13), 16) | (-16777216);
                                                                i24 = parseInt;
                                                                try {
                                                                    b7cVar.k = i20;
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    i19 = G03;
                                                                    i3 = i24;
                                                                    rk4.g(e, true);
                                                                    i21 = i20;
                                                                    i22 = i3;
                                                                    i23 = i4;
                                                                    int i32 = i18;
                                                                    mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                    d7c.B1(G02, mutate);
                                                                    mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                    d7c.B1(G02, mutate2);
                                                                    mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                    d7c.B1(G04, mutate3);
                                                                    int i33 = i19;
                                                                    mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                    d7c.B1(G04, mutate4);
                                                                    i25 = 2;
                                                                    qg7VarArr = new qg7[2];
                                                                    c7cVar = c7cVar2;
                                                                    i26 = 0;
                                                                    while (true) {
                                                                        int i34 = i25;
                                                                        if (i26 >= i25) {
                                                                        }
                                                                        th = th;
                                                                        r10 = 0;
                                                                        z = true;
                                                                        str3 = r10;
                                                                        rk4.g(th, z);
                                                                        str2 = str3;
                                                                        str = str2;
                                                                        cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
                                                                        d7c.B1(r27 == 0 ? G05 : G06, r10);
                                                                        i26 = r27 + 1;
                                                                        i25 = i34;
                                                                        qg7VarArr = r33;
                                                                    }
                                                                    qg7[] qg7VarArr2 = qg7VarArr;
                                                                    RectF rectF = new RectF();
                                                                    if (b7cVar != null) {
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
                                                                    qg7VarArr2[1].setBounds(v28.q2, v28.s3, bitmap.getWidth() - 20, v28.e5);
                                                                    qg7VarArr2[1].o(0, 560, 522);
                                                                    qg7VarArr2[1].draw(canvas);
                                                                    qg7VarArr2[1].setBounds(v28.q2, 430, bitmap.getWidth() - 20, 522);
                                                                    qg7VarArr2[1].o(430, 560, 522);
                                                                    qg7VarArr2[1].draw(canvas);
                                                                    qg7VarArr2[0].setBounds(20, v28.t5, 399, 415);
                                                                    qg7VarArr2[0].o(v28.t5, 560, 522);
                                                                    qg7VarArr2[0].draw(canvas);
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
                                                                    File file2 = new File(mk4.B(4), "-2147483648_" + xwa.p() + ".jpg");
                                                                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2));
                                                                    xwa.z();
                                                                    str = file2.getAbsolutePath();
                                                                    cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
                                                                }
                                                            }
                                                            if (queryParameter.length() < 20 || !cn.U1(queryParameter.charAt(13))) {
                                                                i19 = G03;
                                                                i12 = i20;
                                                            } else {
                                                                int parseInt2 = Integer.parseInt(queryParameter.substring(14, 20), 16) | (-16777216);
                                                                i19 = G03;
                                                                i12 = i20;
                                                                try {
                                                                    b7cVar.l = parseInt2;
                                                                    i4 = parseInt2;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    i4 = parseInt2;
                                                                    i20 = i12;
                                                                    i3 = i24;
                                                                    rk4.g(e, true);
                                                                    i21 = i20;
                                                                    i22 = i3;
                                                                    i23 = i4;
                                                                    int i322 = i18;
                                                                    mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                    d7c.B1(G02, mutate);
                                                                    mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                    d7c.B1(G02, mutate2);
                                                                    mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                    d7c.B1(G04, mutate3);
                                                                    int i332 = i19;
                                                                    mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                    d7c.B1(G04, mutate4);
                                                                    i25 = 2;
                                                                    qg7VarArr = new qg7[2];
                                                                    c7cVar = c7cVar2;
                                                                    i26 = 0;
                                                                    while (true) {
                                                                        int i342 = i25;
                                                                        if (i26 >= i25) {
                                                                        }
                                                                        th = th;
                                                                        r10 = 0;
                                                                        z = true;
                                                                        str3 = r10;
                                                                        rk4.g(th, z);
                                                                        str2 = str3;
                                                                        str = str2;
                                                                        cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
                                                                        d7c.B1(r27 == 0 ? G05 : G06, r10);
                                                                        i26 = r27 + 1;
                                                                        i25 = i342;
                                                                        qg7VarArr = r33;
                                                                    }
                                                                    qg7[] qg7VarArr22 = qg7VarArr;
                                                                    RectF rectF2 = new RectF();
                                                                    if (b7cVar != null) {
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
                                                                    qg7VarArr22[1].setBounds(v28.q2, v28.s3, bitmap.getWidth() - 20, v28.e5);
                                                                    qg7VarArr22[1].o(0, 560, 522);
                                                                    qg7VarArr22[1].draw(canvas);
                                                                    qg7VarArr22[1].setBounds(v28.q2, 430, bitmap.getWidth() - 20, 522);
                                                                    qg7VarArr22[1].o(430, 560, 522);
                                                                    qg7VarArr22[1].draw(canvas);
                                                                    qg7VarArr22[0].setBounds(20, v28.t5, 399, 415);
                                                                    qg7VarArr22[0].o(v28.t5, 560, 522);
                                                                    qg7VarArr22[0].draw(canvas);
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
                                                                    File file22 = new File(mk4.B(4), "-2147483648_" + xwa.p() + ".jpg");
                                                                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22));
                                                                    xwa.z();
                                                                    str = file22.getAbsolutePath();
                                                                    cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
                                                                }
                                                            }
                                                            try {
                                                                if (queryParameter.length() == 27 && cn.U1(queryParameter.charAt(20))) {
                                                                    int parseInt3 = Integer.parseInt(queryParameter.substring(21), 16) | (-16777216);
                                                                    try {
                                                                        b7cVar.m = parseInt3;
                                                                        i18 = parseInt3;
                                                                    } catch (Exception e4) {
                                                                        e = e4;
                                                                        i18 = parseInt3;
                                                                        i20 = i12;
                                                                        i3 = i24;
                                                                        rk4.g(e, true);
                                                                        i21 = i20;
                                                                        i22 = i3;
                                                                        i23 = i4;
                                                                        int i3222 = i18;
                                                                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                        d7c.B1(G02, mutate);
                                                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                        d7c.B1(G02, mutate2);
                                                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                        d7c.B1(G04, mutate3);
                                                                        int i3322 = i19;
                                                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                        d7c.B1(G04, mutate4);
                                                                        i25 = 2;
                                                                        qg7VarArr = new qg7[2];
                                                                        c7cVar = c7cVar2;
                                                                        i26 = 0;
                                                                        while (true) {
                                                                            int i3422 = i25;
                                                                            if (i26 >= i25) {
                                                                            }
                                                                            th = th;
                                                                            r10 = 0;
                                                                            z = true;
                                                                            str3 = r10;
                                                                            rk4.g(th, z);
                                                                            str2 = str3;
                                                                            str = str2;
                                                                            cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
                                                                            d7c.B1(r27 == 0 ? G05 : G06, r10);
                                                                            i26 = r27 + 1;
                                                                            i25 = i3422;
                                                                            qg7VarArr = r33;
                                                                        }
                                                                        qg7[] qg7VarArr222 = qg7VarArr;
                                                                        RectF rectF22 = new RectF();
                                                                        if (b7cVar != null) {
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
                                                                        qg7VarArr222[1].setBounds(v28.q2, v28.s3, bitmap.getWidth() - 20, v28.e5);
                                                                        qg7VarArr222[1].o(0, 560, 522);
                                                                        qg7VarArr222[1].draw(canvas);
                                                                        qg7VarArr222[1].setBounds(v28.q2, 430, bitmap.getWidth() - 20, 522);
                                                                        qg7VarArr222[1].o(430, 560, 522);
                                                                        qg7VarArr222[1].draw(canvas);
                                                                        qg7VarArr222[0].setBounds(20, v28.t5, 399, 415);
                                                                        qg7VarArr222[0].o(v28.t5, 560, 522);
                                                                        qg7VarArr222[0].draw(canvas);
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
                                                                        File file222 = new File(mk4.B(4), "-2147483648_" + xwa.p() + ".jpg");
                                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222));
                                                                        xwa.z();
                                                                        str = file222.getAbsolutePath();
                                                                        cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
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
                                                        rk4.g(e, true);
                                                        i21 = i20;
                                                        i22 = i3;
                                                        i23 = i4;
                                                        int i32222 = i18;
                                                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                        d7c.B1(G02, mutate);
                                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                        d7c.B1(G02, mutate2);
                                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                        d7c.B1(G04, mutate3);
                                                        int i33222 = i19;
                                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                        d7c.B1(G04, mutate4);
                                                        i25 = 2;
                                                        qg7VarArr = new qg7[2];
                                                        c7cVar = c7cVar2;
                                                        i26 = 0;
                                                        while (true) {
                                                            int i34222 = i25;
                                                            if (i26 >= i25) {
                                                            }
                                                            th = th;
                                                            r10 = 0;
                                                            z = true;
                                                            str3 = r10;
                                                            rk4.g(th, z);
                                                            str2 = str3;
                                                            str = str2;
                                                            cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
                                                            d7c.B1(r27 == 0 ? G05 : G06, r10);
                                                            i26 = r27 + 1;
                                                            i25 = i34222;
                                                            qg7VarArr = r33;
                                                        }
                                                        qg7[] qg7VarArr2222 = qg7VarArr;
                                                        RectF rectF222 = new RectF();
                                                        if (b7cVar != null) {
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
                                                        qg7VarArr2222[1].setBounds(v28.q2, v28.s3, bitmap.getWidth() - 20, v28.e5);
                                                        qg7VarArr2222[1].o(0, 560, 522);
                                                        qg7VarArr2222[1].draw(canvas);
                                                        qg7VarArr2222[1].setBounds(v28.q2, 430, bitmap.getWidth() - 20, 522);
                                                        qg7VarArr2222[1].o(430, 560, 522);
                                                        qg7VarArr2222[1].draw(canvas);
                                                        qg7VarArr2222[0].setBounds(20, v28.t5, 399, 415);
                                                        qg7VarArr2222[0].o(v28.t5, 560, 522);
                                                        qg7VarArr2222[0].draw(canvas);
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
                                                        File file2222 = new File(mk4.B(4), "-2147483648_" + xwa.p() + ".jpg");
                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222));
                                                        xwa.z();
                                                        str = file2222.getAbsolutePath();
                                                        cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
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
                                        d7c.B1(G02, mutate);
                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                        d7c.B1(G02, mutate2);
                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                        d7c.B1(G04, mutate3);
                                        int i332222 = i19;
                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                        d7c.B1(G04, mutate4);
                                        i25 = 2;
                                        qg7VarArr = new qg7[2];
                                        c7cVar = c7cVar2;
                                        i26 = 0;
                                        while (true) {
                                            int i342222 = i25;
                                            if (i26 >= i25) {
                                                break;
                                            }
                                            try {
                                                qg7[] qg7VarArr3 = qg7VarArr;
                                                int i35 = i26;
                                                r6c r6cVar = new r6c(i26 == 1, T0, (byte) 0);
                                                qg7VarArr3[i35] = r6cVar;
                                                d7c.B1(i35 == 0 ? G05 : G06, r6cVar);
                                                i26 = i35 + 1;
                                                i25 = i342222;
                                                qg7VarArr = qg7VarArr3;
                                            } catch (Throwable th5) {
                                                th = th5;
                                            }
                                            th = th5;
                                            r10 = 0;
                                            z = true;
                                            str3 = r10;
                                            rk4.g(th, z);
                                            str2 = str3;
                                            str = str2;
                                            cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
                                        }
                                        qg7[] qg7VarArr22222 = qg7VarArr;
                                        RectF rectF2222 = new RectF();
                                        r10 = (b7cVar != null || TextUtils.isEmpty(b7cVar.o) || (d = did.d(b7cVar.o)) == null) ? 0 : d.a;
                                        if (i22 != 0) {
                                            if (i21 == 0 && r10 == 0) {
                                                colorDrawable = new ColorDrawable(i22);
                                            } else {
                                                T0.get(d7c.Ce, -1);
                                                ?? pu7Var = new pu7(false, i22, i21, i23, i322222);
                                                colorDrawable = pu7Var;
                                                if (r10 != 0) {
                                                    pu7Var.v((int) (b7cVar.p * 100.0f), r10);
                                                    pu7Var.w(pu7Var.f());
                                                    colorDrawable = pu7Var;
                                                }
                                            }
                                            colorDrawable.setBounds(0, v28.E1, a.getWidth(), a.getHeight() - v28.E1);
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
                                                                        rk4.g(th, true);
                                                                        if (fileInputStream != null) {
                                                                            try {
                                                                                fileInputStream.close();
                                                                            } catch (Exception e8) {
                                                                                rk4.g(e8, true);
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
                                                                        qg7VarArr22222[1].setBounds(v28.q2, v28.s3, bitmap.getWidth() - 20, v28.e5);
                                                                        qg7VarArr22222[1].o(0, 560, 522);
                                                                        qg7VarArr22222[1].draw(canvas);
                                                                        qg7VarArr22222[1].setBounds(v28.q2, 430, bitmap.getWidth() - 20, 522);
                                                                        qg7VarArr22222[1].o(430, 560, 522);
                                                                        qg7VarArr22222[1].draw(canvas);
                                                                        qg7VarArr22222[0].setBounds(20, v28.t5, 399, 415);
                                                                        qg7VarArr22222[0].o(v28.t5, 560, 522);
                                                                        qg7VarArr22222[0].draw(canvas);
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
                                                                        File file22222 = new File(mk4.B(4), "-2147483648_" + xwa.p() + ".jpg");
                                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222));
                                                                        xwa.z();
                                                                        str = file22222.getAbsolutePath();
                                                                    } finally {
                                                                    }
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                }
                                                                cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
                                                            }
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                            i27 = 120;
                                                            bitmap = a;
                                                            z = true;
                                                            rk4.g(th, true);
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
                                                            qg7VarArr22222[1].setBounds(v28.q2, v28.s3, bitmap.getWidth() - 20, v28.e5);
                                                            qg7VarArr22222[1].o(0, 560, 522);
                                                            qg7VarArr22222[1].draw(canvas);
                                                            qg7VarArr22222[1].setBounds(v28.q2, 430, bitmap.getWidth() - 20, 522);
                                                            qg7VarArr22222[1].o(430, 560, 522);
                                                            qg7VarArr22222[1].draw(canvas);
                                                            qg7VarArr22222[0].setBounds(20, v28.t5, 399, 415);
                                                            qg7VarArr22222[0].o(v28.t5, 560, 522);
                                                            qg7VarArr22222[0].draw(canvas);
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
                                                            File file222222 = new File(mk4.B(4), "-2147483648_" + xwa.p() + ".jpg");
                                                            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222222));
                                                            xwa.z();
                                                            str = file222222.getAbsolutePath();
                                                            cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
                                                        }
                                                    } else {
                                                        File d2 = uhd.d(strArr2[0]);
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
                                                                    rk4.g(e9, true);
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
                                            pu7 P = d7c.P(bitmap.getWidth(), bitmap.getHeight() - 120);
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
                                        qg7VarArr22222[1].setBounds(v28.q2, v28.s3, bitmap.getWidth() - 20, v28.e5);
                                        qg7VarArr22222[1].o(0, 560, 522);
                                        qg7VarArr22222[1].draw(canvas);
                                        qg7VarArr22222[1].setBounds(v28.q2, 430, bitmap.getWidth() - 20, 522);
                                        qg7VarArr22222[1].o(430, 560, 522);
                                        qg7VarArr22222[1].draw(canvas);
                                        qg7VarArr22222[0].setBounds(20, v28.t5, 399, 415);
                                        qg7VarArr22222[0].o(v28.t5, 560, 522);
                                        qg7VarArr22222[0].draw(canvas);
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
                                        File file2222222 = new File(mk4.B(4), "-2147483648_" + xwa.p() + ".jpg");
                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222222));
                                        xwa.z();
                                        str = file2222222.getAbsolutePath();
                                        cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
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
                                d7c.B1(G02, mutate);
                                mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                d7c.B1(G02, mutate2);
                                mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                d7c.B1(G04, mutate3);
                                int i3322222 = i19;
                                mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                d7c.B1(G04, mutate4);
                                i25 = 2;
                                qg7VarArr = new qg7[2];
                                c7cVar = c7cVar2;
                                i26 = 0;
                                while (true) {
                                    int i3422222 = i25;
                                    if (i26 >= i25) {
                                    }
                                    th = th5;
                                    r10 = 0;
                                    z = true;
                                    str3 = r10;
                                    rk4.g(th, z);
                                    str2 = str3;
                                    str = str2;
                                    cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
                                    d7c.B1(i35 == 0 ? G05 : G06, r6cVar);
                                    i26 = i35 + 1;
                                    i25 = i3422222;
                                    qg7VarArr = qg7VarArr3;
                                }
                                qg7[] qg7VarArr222222 = qg7VarArr;
                                RectF rectF22222 = new RectF();
                                if (b7cVar != null) {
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
                                qg7VarArr222222[1].setBounds(v28.q2, v28.s3, bitmap.getWidth() - 20, v28.e5);
                                qg7VarArr222222[1].o(0, 560, 522);
                                qg7VarArr222222[1].draw(canvas);
                                qg7VarArr222222[1].setBounds(v28.q2, 430, bitmap.getWidth() - 20, 522);
                                qg7VarArr222222[1].o(430, 560, 522);
                                qg7VarArr222222[1].draw(canvas);
                                qg7VarArr222222[0].setBounds(20, v28.t5, 399, 415);
                                qg7VarArr222222[0].o(v28.t5, 560, 522);
                                qg7VarArr222222[0].draw(canvas);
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
                                File file22222222 = new File(mk4.B(4), "-2147483648_" + xwa.p() + ".jpg");
                                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222222));
                                xwa.z();
                                str = file22222222.getAbsolutePath();
                                cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
                            }
                        }
                        if (i14 != 0) {
                            i4 = i14;
                        }
                        if (b7cVar == null) {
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
                        d7c.B1(G02, mutate);
                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                        d7c.B1(G02, mutate2);
                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                        d7c.B1(G04, mutate3);
                        int i33222222 = i19;
                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                        d7c.B1(G04, mutate4);
                        i25 = 2;
                        qg7VarArr = new qg7[2];
                        c7cVar = c7cVar2;
                        i26 = 0;
                        while (true) {
                            int i34222222 = i25;
                            if (i26 >= i25) {
                            }
                            th = th5;
                            r10 = 0;
                            z = true;
                            str3 = r10;
                            rk4.g(th, z);
                            str2 = str3;
                            str = str2;
                            cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
                            d7c.B1(i35 == 0 ? G05 : G06, r6cVar);
                            i26 = i35 + 1;
                            i25 = i34222222;
                            qg7VarArr = qg7VarArr3;
                        }
                        qg7[] qg7VarArr2222222 = qg7VarArr;
                        RectF rectF222222 = new RectF();
                        if (b7cVar != null) {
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
                        qg7VarArr2222222[1].setBounds(v28.q2, v28.s3, bitmap.getWidth() - 20, v28.e5);
                        qg7VarArr2222222[1].o(0, 560, 522);
                        qg7VarArr2222222[1].draw(canvas);
                        qg7VarArr2222222[1].setBounds(v28.q2, 430, bitmap.getWidth() - 20, 522);
                        qg7VarArr2222222[1].o(430, 560, 522);
                        qg7VarArr2222222[1].draw(canvas);
                        qg7VarArr2222222[0].setBounds(20, v28.t5, 399, 415);
                        qg7VarArr2222222[0].o(v28.t5, 560, 522);
                        qg7VarArr2222222[0].draw(canvas);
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
                        File file222222222 = new File(mk4.B(4), "-2147483648_" + xwa.p() + ".jpg");
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222222222));
                        xwa.z();
                        str = file222222222.getAbsolutePath();
                        cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
                    }
                }
                i11 = i10 == 0 ? i10 : i2;
                if (b7cVar != null) {
                }
                if (i13 == 0) {
                }
                i14 = i13;
                if (i14 != 0) {
                }
                if (b7cVar == null) {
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
                d7c.B1(G02, mutate);
                mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                d7c.B1(G02, mutate2);
                mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                d7c.B1(G04, mutate3);
                int i332222222 = i19;
                mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                d7c.B1(G04, mutate4);
                i25 = 2;
                qg7VarArr = new qg7[2];
                c7cVar = c7cVar2;
                i26 = 0;
                while (true) {
                    int i342222222 = i25;
                    if (i26 >= i25) {
                    }
                    th = th5;
                    r10 = 0;
                    z = true;
                    str3 = r10;
                    rk4.g(th, z);
                    str2 = str3;
                    str = str2;
                    cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
                    d7c.B1(i35 == 0 ? G05 : G06, r6cVar);
                    i26 = i35 + 1;
                    i25 = i342222222;
                    qg7VarArr = qg7VarArr3;
                }
                qg7[] qg7VarArr22222222 = qg7VarArr;
                RectF rectF2222222 = new RectF();
                if (b7cVar != null) {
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
                qg7VarArr22222222[1].setBounds(v28.q2, v28.s3, bitmap.getWidth() - 20, v28.e5);
                qg7VarArr22222222[1].o(0, 560, 522);
                qg7VarArr22222222[1].draw(canvas);
                qg7VarArr22222222[1].setBounds(v28.q2, 430, bitmap.getWidth() - 20, 522);
                qg7VarArr22222222[1].o(430, 560, 522);
                qg7VarArr22222222[1].draw(canvas);
                qg7VarArr22222222[0].setBounds(20, v28.t5, 399, 415);
                qg7VarArr22222222[0].o(v28.t5, 560, 522);
                qg7VarArr22222222[0].draw(canvas);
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
                File file2222222222 = new File(mk4.B(4), "-2147483648_" + xwa.p() + ".jpg");
                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222222222));
                xwa.z();
                str = file2222222222.getAbsolutePath();
                cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
            }
        }
        if (i8 != 0) {
            i3 = i8;
        }
        if (b7cVar == null) {
        }
        if (i9 == 0) {
        }
        i10 = i9;
        if (i10 == 0) {
        }
        if (b7cVar != null) {
        }
        if (i13 == 0) {
        }
        i14 = i13;
        if (i14 != 0) {
        }
        if (b7cVar == null) {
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
        d7c.B1(G02, mutate);
        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
        d7c.B1(G02, mutate2);
        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
        d7c.B1(G04, mutate3);
        int i3322222222 = i19;
        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
        d7c.B1(G04, mutate4);
        i25 = 2;
        qg7VarArr = new qg7[2];
        c7cVar = c7cVar2;
        i26 = 0;
        while (true) {
            int i3422222222 = i25;
            if (i26 >= i25) {
            }
            th = th5;
            r10 = 0;
            z = true;
            str3 = r10;
            rk4.g(th, z);
            str2 = str3;
            str = str2;
            cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
            d7c.B1(i35 == 0 ? G05 : G06, r6cVar);
            i26 = i35 + 1;
            i25 = i3422222222;
            qg7VarArr = qg7VarArr3;
        }
        qg7[] qg7VarArr222222222 = qg7VarArr;
        RectF rectF22222222 = new RectF();
        if (b7cVar != null) {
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
        qg7VarArr222222222[1].setBounds(v28.q2, v28.s3, bitmap.getWidth() - 20, v28.e5);
        qg7VarArr222222222[1].o(0, 560, 522);
        qg7VarArr222222222[1].draw(canvas);
        qg7VarArr222222222[1].setBounds(v28.q2, 430, bitmap.getWidth() - 20, 522);
        qg7VarArr222222222[1].o(430, 560, 522);
        qg7VarArr222222222[1].draw(canvas);
        qg7VarArr222222222[0].setBounds(20, v28.t5, 399, 415);
        qg7VarArr222222222[0].o(v28.t5, 560, 522);
        qg7VarArr222222222[0].draw(canvas);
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
        File file22222222222 = new File(mk4.B(4), "-2147483648_" + xwa.p() + ".jpg");
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222222222));
        xwa.z();
        str = file22222222222.getAbsolutePath();
        cn.g3(new m75((Object) cq7Var, (Object) str, (Object) str4, (Object) b7cVar, (Object) c7cVar, (byte) 24));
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
        qs7 qs7Var = (qs7) this.b;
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
                            qs7Var.p(e, z);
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
                    Typeface typeface = cn.a;
                    byte[] bArr3 = new byte[16];
                    System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                    encryptedChat.key_hash = bArr3;
                }
                SQLitePreparedStatement executeFast2 = qs7Var.b.executeFast("REPLACE INTO enc_chats VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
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
                                qs7Var.p(e, z);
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
                        executeFast2.bindString(3, qs7.L(user));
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
                        executeFast = qs7Var.b.executeFast("REPLACE INTO dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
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
            qs7Var.p(e, z);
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
        em8 em8Var = (em8) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        cxc cxcVar = (cxc) this.e;
        jm8 jm8Var = em8Var.x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            cq7.w1(jm8Var.g2).p4(tL_stories_stories.users, false);
            cq7.w1(jm8Var.g2).i4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    cxcVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        cxcVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        l17 l17Var = (l17) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        if (l17Var.g != null) {
            try {
                new File(l17Var.g).delete();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        l17Var.d = -1L;
        l17Var.g = str;
        l17Var.e = null;
        l17Var.f = null;
        photoViewer.s5.b.setLoading(false);
        ct8 ct8Var = photoViewer.d;
        if (ct8Var != null) {
            ct8Var.X(photoViewer.R4);
        }
        kr8 kr8Var = photoViewer.k1;
        if (kr8Var != null) {
            kr8Var.setImage(bitmap);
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
        l17 l17Var = (l17) this.c;
        l17 l17Var2 = (l17) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        Bitmap decodeFile = BitmapFactory.decodeFile(l17Var.I);
        if (decodeFile == null) {
            cn.g3(new vp8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(l17Var2.I, iArr, 0L);
        int max = Math.max(iArr[1], l17Var2.F);
        int max2 = Math.max(iArr[2], l17Var2.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(cn.M(26.0f), cn.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            cn.g3(new jb7(photoViewer, l17Var2, str, createBitmap2, (byte) 20));
        } catch (Exception e) {
            rk4.g(e, true);
            cn.g3(new vp8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        pq8 pq8Var = (pq8) this.e;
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
            pq8Var.run();
        }
    }

    private final void g() {
        dr8 dr8Var = (dr8) this.b;
        TLObject tLObject = (TLObject) this.c;
        yuc yucVar = (yuc) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = dr8Var.b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.X;
            ArrayList arrayList = photoViewer.h7;
            cq7.w1(i).p4(tL_photos_photo.users, false);
            TLRPC.User b2 = cq7.w1(photoViewer.X).b2(Long.valueOf(yucVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (b2 != null) {
                    b2.photo.photo_id = tL_photos_photo.photo.id;
                    yucVar.v(b2);
                    yucVar.u(true);
                }
            }
        }
    }

    private final void h() {
        s29 s29Var = (s29) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        crb crbVar = (crb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        so0 so0Var = s29Var.K;
        Bitmap bitmap = s29Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            s29Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        s29Var.a = bitmap2;
        if (crbVar != null && !crbVar.c && crbVar.K && bitmap2 != null) {
            crbVar.k0 = bitmap2.getWidth();
            crbVar.l0 = s29Var.a.getHeight();
            crbVar.z();
        }
        if (zArr[0] && crbVar != null && so0Var != null && s29Var.a != null) {
            so0Var.e();
            so0Var.f(crbVar.b(0.2f, s29Var.a), false);
            dtb dtbVar = s29Var.w;
            if (dtbVar != null) {
                dtbVar.run();
            }
        }
        s29Var.r();
        s29Var.invalidate();
    }

    private final void i() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        ef efVar = (ef) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLMethod_account_setAccountTTL tLMethod_account_setAccountTTL = (TLMethod_account_setAccountTTL) this.e;
        privacySettingsActivity.getClass();
        try {
            efVar.dismiss();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            privacySettingsActivity.U = true;
            privacySettingsActivity.getContactsController().L = tLMethod_account_setAccountTTL.ttl.days;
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
    /* JADX WARN: Removed duplicated region for block: B:409:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x08c9  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x08f4  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x093e  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0953  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0a2b  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0a2e  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0969  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0905  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0911  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x092a  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0925  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x090d  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x08f7  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x08c1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        Bundle bundle;
        x06 x06Var;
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
        jv6 jv6Var;
        ArrayList arrayList3;
        int i2;
        i57 i57Var;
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
        u51 I;
        vi8 vi8Var;
        vi8 vi8Var2;
        crb crbVar;
        File file;
        ArrayList arrayList4;
        TL_stories.StoryItem storyItem;
        int i5;
        mvb mvbVar;
        byte b = 4;
        String str3 = "";
        long j = 0;
        int i6 = 0;
        switch (this.a) {
            case 0:
                Bitmap bitmap2 = null;
                u90 u90Var = (u90) this.b;
                AtomicInteger atomicInteger = (AtomicInteger) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                if (atomicInteger.incrementAndGet() == arrayList5.size()) {
                    ArrayList arrayList7 = new ArrayList();
                    int i7 = 0;
                    while (i7 < arrayList6.size()) {
                        bl6 bl6Var = (bl6) arrayList6.get(i7);
                        if (bl6Var != null) {
                            try {
                                bitmap = (Bitmap) vaf.a(bl6Var);
                            } catch (CancellationException | ExecutionException e) {
                                b2e.c("MediaSessionLegacyStub", "Failed to get bitmap", e);
                            }
                            d67 d67Var = (d67) arrayList5.get(i7);
                            int i8 = pf6.a;
                            String str4 = !d67Var.a.equals("") ? bitmap2 : d67Var.a;
                            l67 l67Var = d67Var.d;
                            Bitmap bitmap3 = bitmap == null ? bitmap : bitmap2;
                            bundle = l67Var.K;
                            CharSequence charSequence3 = l67Var.a;
                            CharSequence charSequence4 = l67Var.g;
                            CharSequence charSequence5 = l67Var.f;
                            x06Var = l67Var.L;
                            Integer num = l67Var.J;
                            Integer num2 = l67Var.q;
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
                                    bundle4.putLong("android.media.extra.BT_FOLDER_TYPE", pf6.a(intValue));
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
                            if (!x06Var.isEmpty()) {
                                if (bundle3 == null) {
                                    bundle3 = new Bundle();
                                }
                                bundle3.putStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST", new ArrayList<>(x06Var));
                            }
                            charSequence = l67Var.e;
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
                                    String[] strArr = m67.d;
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
                                                charSequence2 = l67Var.b;
                                                break;
                                            case 1:
                                            default:
                                                charSequence2 = null;
                                                break;
                                            case 2:
                                                charSequence2 = l67Var.A;
                                                break;
                                            case 3:
                                                charSequence2 = charSequence5;
                                                break;
                                            case 4:
                                                charSequence2 = charSequence4;
                                                break;
                                            case 5:
                                                charSequence2 = l67Var.B;
                                                break;
                                            case 6:
                                                charSequence2 = l67Var.c;
                                                break;
                                            case 7:
                                                charSequence2 = charSequence3;
                                                break;
                                            case '\b':
                                                charSequence2 = l67Var.d;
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
                            arrayList7.add(new ja7(new l57(str4, charSequence, charSequence5, charSequence4, bitmap3, l67Var.n, bundle3, d67Var.f.a), i7 != -1 ? -1L : i7));
                            i7++;
                            arrayList6 = arrayList2;
                            arrayList5 = arrayList;
                            bitmap2 = null;
                        }
                        bitmap = bitmap2;
                        d67 d67Var2 = (d67) arrayList5.get(i7);
                        int i82 = pf6.a;
                        if (!d67Var2.a.equals("")) {
                        }
                        l67 l67Var2 = d67Var2.d;
                        if (bitmap == null) {
                        }
                        bundle = l67Var2.K;
                        CharSequence charSequence32 = l67Var2.a;
                        CharSequence charSequence42 = l67Var2.g;
                        CharSequence charSequence52 = l67Var2.f;
                        x06Var = l67Var2.L;
                        Integer num3 = l67Var2.J;
                        Integer num22 = l67Var2.q;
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
                        if (!x06Var.isEmpty()) {
                        }
                        charSequence = l67Var2.e;
                        if (charSequence == null) {
                        }
                        arrayList7.add(new ja7(new l57(str4, charSequence, charSequence52, charSequence42, bitmap3, l67Var2.n, bundle3, d67Var2.f.a), i7 != -1 ? -1L : i7));
                        i7++;
                        arrayList6 = arrayList2;
                        arrayList5 = arrayList;
                        bitmap2 = null;
                    }
                    ((lb7) u90Var.e).p.Q(arrayList7);
                    return;
                }
                return;
            case 1:
                ta7 ta7Var = (ta7) this.b;
                ic7 ic7Var = (ic7) this.c;
                s97 s97Var = (s97) this.d;
                List list = (List) this.e;
                if (ta7Var.i()) {
                    return;
                }
                ta7Var.t();
                ic7Var.a(ta7Var.t, s97Var, list);
                return;
            case 2:
                nc7 nc7Var = (nc7) this.b;
                ta7 ta7Var2 = (ta7) this.c;
                s97 s97Var2 = (s97) this.d;
                nw5 nw5Var = (nw5) this.e;
                if (ta7Var2.i()) {
                    nc7Var.c.remove(s97Var2);
                    zlf.a(nw5Var);
                    return;
                } else {
                    bl6 l = ta7Var2.l(s97Var2);
                    l.b(new d25((Object) l, (Object) new fld(nc7Var, s97Var2, ta7Var2, nw5Var, false, (byte) 8), (byte) 0), new bj2(nc7Var, b));
                    return;
                }
            case 3:
                ta7 ta7Var3 = (ta7) this.b;
                dta dtaVar = (dta) this.c;
                ly2 ly2Var = (ly2) this.d;
                bl6 bl6Var2 = (bl6) this.e;
                if (ta7Var3.i()) {
                    dtaVar.l(null);
                    return;
                }
                try {
                    ly2Var.accept(bl6Var2);
                    dtaVar.l(null);
                    return;
                } catch (Throwable th) {
                    dtaVar.m(th);
                    return;
                }
            case 4:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                d81 d81Var = (d81) this.c;
                r91 r91Var = (r91) this.d;
                Runnable runnable = (Runnable) this.e;
                if (tL_error != null) {
                    b61.Y().g0(tL_error, false);
                    return;
                }
                d81Var.setLoading(false);
                r91Var.dismiss();
                yw2.v(null, 2131746609, b61.Y(), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 5:
                yj7 yj7Var = (yj7) this.b;
                sn1 sn1Var = (sn1) this.c;
                String str6 = (String) this.d;
                lz lzVar = (lz) this.e;
                bk7 bk7Var = yj7Var.w.d;
                if (sn1Var != null) {
                    bk7Var.w.p(str6, sn1Var);
                    if (!lzVar.b && (i = lzVar.a) >= 0) {
                        View m = bk7Var.h.m(i);
                        if (m instanceof xjb) {
                            yj7Var.r.e = sn1Var;
                            xjb xjbVar = (xjb) m;
                            xjbVar.b.x0.d(false, false);
                            xjbVar.g(false);
                        }
                    }
                }
                yj7Var.f();
                return;
            case 6:
                cq7 cq7Var = (cq7) this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                jv6 jv6Var2 = (jv6) this.e;
                if (!arrayList8.isEmpty()) {
                    cn.g3(new gn7(cq7Var, arrayList8, updates_difference, (byte) 2));
                }
                cq7Var.getMessagesStorage().n1(updates_difference.new_messages, true, false, false, cq7Var.getDownloadController().l(), false, 0, 0L);
                for (int i13 = 0; i13 < jv6Var2.m(); i13++) {
                    long j2 = jv6Var2.j(i13);
                    ArrayList arrayList9 = (ArrayList) jv6Var2.n(i13);
                    cq7Var.getMediaDataController().a1(arrayList9, j2, 0, 0L, new tk7(cq7Var, j2, arrayList9, (byte) 4), 0, null);
                }
                return;
            case 7:
                cq7 cq7Var2 = (cq7) this.b;
                TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) this.c;
                jv6 jv6Var3 = (jv6) this.d;
                jv6 jv6Var4 = (jv6) this.e;
                SparseBooleanArray sparseBooleanArray = cq7Var2.a2;
                SparseBooleanArray sparseBooleanArray2 = cq7Var2.Z1;
                jv6 jv6Var5 = cq7Var2.Y;
                SparseArray sparseArray = cq7Var2.a0;
                jv6 jv6Var6 = cq7Var2.X;
                jv6 jv6Var7 = cq7Var2.W;
                ArrayList arrayList10 = cq7Var2.y;
                cq7Var2.j2 = false;
                cq7Var2.n(messages_dialogs.dialogs);
                i57 mediaDataController = cq7Var2.getMediaDataController();
                mediaDataController.H(false);
                mediaDataController.N0();
                cq7Var2.p4(messages_dialogs.users, false);
                cq7Var2.i4(messages_dialogs.chats, false);
                int i14 = 0;
                while (i14 < arrayList10.size()) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList10.get(i14);
                    if (!im3.B(dialog.id)) {
                        jv6Var7.l(dialog.id);
                        ArrayList arrayList11 = (ArrayList) jv6Var6.f(dialog.id);
                        jv6Var6.l(dialog.id);
                        if (arrayList11 != null) {
                            int i15 = 0;
                            while (i15 < arrayList11.size()) {
                                ArrayList arrayList12 = arrayList11;
                                qh7 qh7Var = (qh7) arrayList12.get(i15);
                                if (qh7Var != null) {
                                    i2 = i15;
                                    i57Var = mediaDataController;
                                    if (qh7Var.k.peer_id.channel_id == 0) {
                                        sparseArray.remove(qh7Var.i1());
                                    }
                                    long j3 = qh7Var.k.random_id;
                                    if (j3 != 0) {
                                        jv6Var5.l(j3);
                                    }
                                } else {
                                    i2 = i15;
                                    i57Var = mediaDataController;
                                }
                                i15 = i2 + 1;
                                arrayList11 = arrayList12;
                                mediaDataController = i57Var;
                            }
                        }
                    }
                    i14++;
                    mediaDataController = mediaDataController;
                }
                i57 i57Var2 = mediaDataController;
                int i16 = 0;
                while (i16 < jv6Var3.m()) {
                    long j4 = jv6Var3.j(i16);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) jv6Var3.n(i16);
                    int i17 = i16;
                    i57Var2.D1(dialog2.id, 0L, dialog2.draft);
                    TLRPC.DraftMessage draftMessage = dialog2.draft;
                    if (draftMessage instanceof TLRPC.TL_draftMessage) {
                        i57Var2.W1(dialog2.id, 0L, draftMessage, null, false);
                    }
                    jv6Var7.k(j4, dialog2);
                    ArrayList arrayList13 = (ArrayList) jv6Var4.f(dialog2.id);
                    jv6Var6.k(j4, arrayList13);
                    if (arrayList13 != null) {
                        int i18 = 0;
                        while (i18 < arrayList13.size()) {
                            qh7 qh7Var2 = (qh7) arrayList13.get(i18);
                            if (qh7Var2 != null) {
                                jv6Var = jv6Var4;
                                arrayList3 = arrayList13;
                                if (qh7Var2.k.peer_id.channel_id == 0) {
                                    sparseArray.put(qh7Var2.i1(), qh7Var2);
                                    cq7Var2.R = Math.min(cq7Var2.R, qh7Var2.k.date);
                                    long j5 = qh7Var2.k.random_id;
                                    if (j5 != 0) {
                                        jv6Var5.k(j5, qh7Var2);
                                    }
                                }
                            } else {
                                jv6Var = jv6Var4;
                                arrayList3 = arrayList13;
                            }
                            i18++;
                            jv6Var4 = jv6Var;
                            arrayList13 = arrayList3;
                        }
                    }
                    cq7Var2.o4.d(j4);
                    i16 = i17 + 1;
                    jv6Var4 = jv6Var4;
                }
                arrayList10.clear();
                int m2 = jv6Var7.m();
                for (int i19 = 0; i19 < m2; i19++) {
                    TLRPC.Dialog dialog3 = (TLRPC.Dialog) jv6Var7.n(i19);
                    if (cq7Var2.z0.h(dialog3.id) < 0) {
                        arrayList10.add(dialog3);
                    }
                }
                cq7Var2.n5(null);
                sparseBooleanArray2.put(0, true);
                sparseBooleanArray.put(0, false);
                sparseBooleanArray2.put(1, true);
                sparseBooleanArray.put(1, false);
                int m3 = cq7Var2.getUserConfig().m(0);
                long[] g = cq7Var2.getUserConfig().g(0);
                if (m3 < 400) {
                    long j6 = g[0];
                    if (j6 != -1 && j6 != 2147483647L) {
                        cq7Var2.i3(0, 0, 100, false, null);
                    }
                }
                cq7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                a();
                return;
            case 9:
                qs7 qs7Var = (qs7) this.b;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
                SparseIntArray sparseIntArray = (SparseIntArray) this.e;
                qs7Var.getClass();
                try {
                    if (qs7.t0(longSparseIntArray)) {
                        i3 = 0;
                    } else {
                        SQLitePreparedStatement executeFast = qs7Var.b.executeFast("DELETE FROM unread_push_messages WHERE uid = ? AND mid <= ?");
                        int i20 = 0;
                        while (i20 < longSparseIntArray.size()) {
                            try {
                                long keyAt = longSparseIntArray.keyAt(i20);
                                int i21 = longSparseIntArray.get(keyAt);
                                SQLiteDatabase sQLiteDatabase = qs7Var.b;
                                Locale locale = Locale.US;
                                String str7 = "UPDATE messages_v2" + qs7Var.W + " SET read_state = read_state | 1 WHERE uid = %d AND mid > 0 AND mid <= %d AND read_state IN(0,2) AND out = 0";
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
                                    qs7Var.p(e, z3);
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
                    if (!qs7.t0(longSparseIntArray2)) {
                        for (int i23 = i3; i23 < longSparseIntArray2.size(); i23++) {
                            long keyAt2 = longSparseIntArray2.keyAt(i23);
                            int i24 = longSparseIntArray2.get(keyAt2);
                            SQLiteDatabase sQLiteDatabase2 = qs7Var.b;
                            Locale locale2 = Locale.US;
                            sQLiteDatabase2.executeFast("UPDATE messages_v2 SET read_state = read_state | 1 WHERE uid = " + keyAt2 + " AND mid > 0 AND mid <= " + i24 + " AND read_state IN(0,2) AND out = 1").stepThis().dispose();
                        }
                    }
                    if (sparseIntArray != null) {
                        if ((sparseIntArray.size() == 0 ? 1 : i3) == 0) {
                            for (int i25 = i3; i25 < sparseIntArray.size(); i25++) {
                                long E = im3.E(sparseIntArray.keyAt(i25));
                                int valueAt = sparseIntArray.valueAt(i25);
                                SQLitePreparedStatement executeFast2 = qs7Var.b.executeFast("UPDATE messages_v2 SET read_state = read_state | 1 WHERE uid = ? AND date <= ? AND read_state IN(0,2) AND out = 1");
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
                                    qs7Var.p(e, z3);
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
                qs7 qs7Var2 = (qs7) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                String str8 = (String) this.d;
                String str9 = (String) this.e;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = qs7Var2.b;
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
                            qs7Var2.p(e, z4);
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
                d18 d18Var = (d18) this.b;
                vv1 vv1Var = (vv1) this.c;
                TLObject tLObject = (TLObject) this.d;
                pg5 pg5Var = (pg5) this.e;
                vv1Var.c(false);
                if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                    d18Var.a().p4(tL_contacts_resolvedPeer.users, false);
                    d18Var.a().i4(tL_contacts_resolvedPeer.chats, false);
                    long n = im3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user = d18Var.a().b2(Long.valueOf(n));
                        pg5Var.a(user);
                        return;
                    }
                }
                user = null;
                pg5Var.a(user);
                return;
            case 14:
                e58 e58Var = (e58) this.b;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                ArrayList arrayList16 = (ArrayList) this.c;
                wca wcaVar = e58Var.h;
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = e58Var.n;
                if (notificationsCustomSettingsActivity.f) {
                    e58Var.f = null;
                    e58Var.d = arrayList14;
                    e58Var.e = arrayList15;
                    wcaVar.f(arrayList16, null);
                    if (notificationsCustomSettingsActivity.f && !wcaVar.e()) {
                        notificationsCustomSettingsActivity.c.c();
                    }
                    e58Var.f();
                    return;
                }
                return;
            case 15:
                OpusDred.lambda$whenReadyForGroupCall$0((boolean[]) this.b, (Runnable[]) this.c, (Runnable[]) this.d, (Runnable) this.e);
                return;
            case 16:
                p pVar = (p) this.b;
                dx5 dx5Var = (dx5) this.c;
                Activity activity = (Activity) this.d;
                TLRPC.Message message = (TLRPC.Message) this.e;
                pVar.e1 = true;
                pVar.j1 = 1;
                pVar.J0(dx5Var, activity);
                TLRPC.InputInvoice inputInvoice = pVar.f1;
                boolean z5 = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                boolean z6 = z5 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
                boolean z7 = z5 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
                if (!z5 && (vi8Var2 = pVar.d1) != null) {
                    vi8Var2.c(pVar.j1);
                }
                pVar.p0();
                if (z5 && (vi8Var = pVar.d1) != null) {
                    vi8Var.c(pVar.j1);
                }
                long m0 = pVar.m0();
                if (m0 > 0) {
                    str3 = lvc.l(pVar.getMessagesController().b2(Long.valueOf(m0)));
                } else if (m0 < 0 && (O0 = pVar.getMessagesController().O0(Long.valueOf(-m0))) != null) {
                    str3 = O0.title;
                }
                long l0 = pVar.l0();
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
                            M0 = uo6.M0(2131744612, null);
                        }
                    }
                    M0 = uo6.M0(i4, str);
                } else {
                    M0 = null;
                }
                if (z5) {
                    a0 = z7 ? uo6.H(',', "StarsGiveawaySentPopupInfo", (int) l0) : uo6.K(z6 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) l0, ',', str3);
                    str2 = null;
                } else {
                    str2 = null;
                    a0 = uo6.a0(null, null, 2131746966, pVar.V0[0], pVar.u0);
                }
                SpannableStringBuilder W2 = cn.W2(a0);
                e T = LaunchActivity.T();
                if (T != null) {
                    b61 b0 = b61.b0(T);
                    if (m0 == 0 || M0 == null || z7) {
                        String str10 = M0;
                        I = str10 != null ? b0.I(i26, str10, W2) : b0.Q(i26, 36, W2);
                    } else {
                        I = b0.L(i26, M0, W2, uo6.M0(2131742998, str2), new oc7((byte) 1, m0));
                    }
                    I.s = false;
                    I.j = 5000;
                    if (message != null) {
                        hc3 hc3Var = new hc3(pVar, I, z6, message, (byte) 3);
                        y41 y41Var = I.e;
                        if (y41Var != null) {
                            y41Var.setOnClickListener(hc3Var);
                        }
                    }
                    I.k(z7);
                    return;
                }
                return;
            case 17:
                ((p) this.b).s0((TLObject) this.c, (TLRPC.TL_error) this.d, (TLMethod_account_getTmpPassword) this.e);
                return;
            case 18:
                em8 em8Var = (em8) this.b;
                Activity activity2 = (Activity) this.c;
                nvb nvbVar = (nvb) this.d;
                hm8 hm8Var = (hm8) this.e;
                uub D = uub.D(activity2, em8Var.x.g2);
                u50 u50Var = em8Var.x.q2;
                if (u50Var != null && (mvbVar = (mvb) u50Var.c) != null) {
                    j = mvbVar.currentPosition;
                }
                vx3 vx3Var = cq7.w1(em8Var.x.g2).S1().w;
                TL_stories.StoryItem storyItem2 = em8Var.x.s1.a;
                long j7 = storyItem2.dialogId;
                ArrayList arrayList17 = vx3Var.b;
                int size = arrayList17.size();
                while (i6 < size) {
                    Object obj = arrayList17.get(i6);
                    int i27 = i6 + 1;
                    crb crbVar2 = (crb) obj;
                    if (crbVar2.g && storyItem2.id == crbVar2.f && j7 == crbVar2.e) {
                        TLRPC.MessageMedia messageMedia = storyItem2.media;
                        TLRPC.Document document2 = messageMedia.document;
                        if (document2 != null) {
                            i5 = i27;
                            long j8 = document2.id;
                            arrayList4 = arrayList17;
                            storyItem = storyItem2;
                            if (j8 != crbVar2.H) {
                                continue;
                            }
                        } else {
                            arrayList4 = arrayList17;
                            storyItem = storyItem2;
                            i5 = i27;
                        }
                        TLRPC.Photo photo = messageMedia.photo;
                        if (photo == null || photo.id == crbVar2.I) {
                            crbVar2.h = true;
                            crbVar = crbVar2;
                            if (crbVar != null || crbVar.u || (file = crbVar.L) == null || !file.exists()) {
                                crbVar = crb.n(em8Var.x.s1.f(), em8Var.x.s1.a);
                                crbVar.e = em8Var.x.f1;
                            }
                            crb g2 = crbVar.g();
                            if (em8Var.x.u0()) {
                                jm8 jm8Var = em8Var.x;
                                g2.J0 = jm8Var.f1;
                                g2.L0 = cq7.t5(jm8Var.s1.a.media);
                                nob nobVar = nvbVar.R0;
                                if (nobVar instanceof hob) {
                                    g2.K0 = ((hob) nobVar).E;
                                }
                            }
                            D.S(pub.d(nvbVar), g2, j);
                            D.U = new vl8(em8Var, (byte) 2);
                            D.V = new wl8(em8Var, hm8Var, (byte) 1);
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
                crbVar = null;
                if (crbVar != null) {
                }
                crbVar = crb.n(em8Var.x.s1.f(), em8Var.x.s1.a);
                crbVar.e = em8Var.x.f1;
                crb g22 = crbVar.g();
                if (em8Var.x.u0()) {
                }
                D.S(pub.d(nvbVar), g22, j);
                D.U = new vl8(em8Var, (byte) 2);
                D.V = new wl8(em8Var, hm8Var, (byte) 1);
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
                ((kz8) this.b).j0((TLRPC.TL_error) this.c, (TLObject) this.d, (TLMethod_channels_updatePaidMessagesPrice) this.e);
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
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                RectF rectF = ProfileActivity.o7;
                if (tLObject2 instanceof TL_fragment.TL_collectibleInfo) {
                    f05.a(profileActivity.getParentActivity(), 0, tL_username.username, profileActivity.h1 != 0 ? profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)) : profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1)), (TL_fragment.TL_collectibleInfo) tLObject2, profileActivity.D0);
                    return;
                } else {
                    b61.e0(tL_error2);
                    return;
                }
        }
    }

    public /* synthetic */ jb7(cq7 cq7Var, ArrayList arrayList, TLRPC.updates_Difference updates_difference, jv6 jv6Var) {
        this.a = (byte) 6;
        this.b = cq7Var;
        this.d = arrayList;
        this.c = updates_difference;
        this.e = jv6Var;
    }

    public /* synthetic */ jb7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
