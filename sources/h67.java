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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ h67(c77 c77Var, i57 i57Var, g47 g47Var, dr5 dr5Var) {
        this.a = (byte) 1;
        this.d = c77Var;
        this.b = i57Var;
        this.c = g47Var;
        this.e = dr5Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(52:0|1|2|3|(2:273|274)|5|7|8|9|(3:11|12|13)(1:269)|14|(1:266)(2:17|(38:19|(1:21)(1:263)|(1:262)(2:24|(34:26|(1:28)(1:258)|(1:257)(2:31|(30:33|(1:35)(1:254)|(1:253)(2:38|(25:40|41|(5:184|185|(2:187|(14:189|190|191|192|193|194|(1:240)(4:198|199|200|201)|202|(1:236)(5:206|207|208|209|210)|211|212|(5:216|217|218|219|220)|230|228))|247|228)(1:43)|44|45|46|(9:47|(7:49|50|(1:52)(1:61)|53|54|(2:56|57)(2:59|60)|58)(1:70)|62|63|64|65|66|67|68)|71|(1:182)(1:77)|78|(2:(2:107|(1:109))(1:82)|83)(2:(7:115|116|(1:118)(6:171|172|173|174|175|176)|119|(5:123|(2:125|(1:126))|130|(1:132)(1:169)|(3:134|135|(2:137|138)))|170|(0))(1:113)|114)|(1:85)|86|(1:88)|(1:90)|91|(1:93)|(1:95)|97|98|99|100|101|67|68))|(1:251)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(1:73)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:256)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:260)(1:261)|(0)(0)|(0)|257|(0)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:265)|(0)(0)|(0)|262|(0)(0)|(0)(0)|(0)|257|(0)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x059d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x059f, code lost:
    
        zf4.g(r0, true);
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
    /* JADX WARN: Type inference failed for: r7v18, types: [cp7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        ?? r10;
        pk7 pk7Var;
        o0c o0cVar;
        String str;
        String str2;
        boolean z;
        String str3;
        String[] strArr;
        SparseIntArray S0;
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
        eb7[] eb7VarArr;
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
        i9d d;
        pk7 pk7Var2 = (pk7) this.b;
        String str4 = (String) this.d;
        n0c n0cVar = (n0c) this.c;
        o0c o0cVar2 = (o0c) this.e;
        int i30 = p0c.a;
        try {
            strArr = new String[1];
            S0 = p0c.S0(new File(str4), null, strArr);
            if (n0cVar != null) {
                try {
                    p0c.D(S0, n0cVar.b);
                } catch (Throwable th) {
                    th = th;
                    str3 = null;
                    z = true;
                    pk7Var = pk7Var2;
                    o0cVar = o0cVar2;
                }
            }
            i = p0c.cm.get(p0c.a5, -1);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            a = wd1.a(560, 678);
            canvas = new Canvas(a);
            paint = new Paint();
            G0 = p0c.G0(S0, p0c.m8);
            G02 = p0c.G0(S0, p0c.p8);
            try {
                G03 = p0c.G0(S0, p0c.De);
                G04 = p0c.G0(S0, p0c.Ie);
                G05 = p0c.G0(S0, p0c.la);
                G06 = p0c.G0(S0, p0c.lb);
                S0.get(p0c.ob);
                int i31 = S0.get(p0c.ye);
                i2 = S0.get(p0c.ze);
                i3 = i31;
                i4 = S0.get(p0c.Ae);
                i5 = S0.get(p0c.Be);
                if (n0cVar != null) {
                    pk7Var = pk7Var2;
                    i6 = 0;
                    try {
                        i7 = (int) n0cVar.j;
                    } catch (Throwable th2) {
                        th = th2;
                        o0cVar = o0cVar2;
                        r10 = 0;
                        z = true;
                        str3 = r10;
                        zf4.g(th, z);
                        str2 = str3;
                        str = str2;
                        bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
                    }
                } else {
                    pk7Var = pk7Var2;
                    i6 = 0;
                    i7 = 0;
                }
            } catch (Throwable th3) {
                th = th3;
                pk7Var = pk7Var2;
            }
        } catch (Throwable th4) {
            th = th4;
            r10 = 0;
            pk7Var = pk7Var2;
            o0cVar = o0cVar2;
        }
        if (i7 != 0 || n0cVar == null) {
            i8 = i7;
        } else {
            i8 = i7;
            if (n0cVar.j != 0) {
                i3 = i6;
                i9 = n0cVar == null ? (int) n0cVar.k : i6;
                if (i9 == 0 || n0cVar == null) {
                    i10 = i9;
                } else {
                    i10 = i9;
                    if (n0cVar.k != 0) {
                        i11 = i6;
                        if (n0cVar != null) {
                            i12 = i11;
                            i13 = (int) n0cVar.l;
                        } else {
                            i12 = i11;
                            i13 = i6;
                        }
                        if (i13 == 0 || n0cVar == null) {
                            i14 = i13;
                        } else {
                            i14 = i13;
                            if (n0cVar.l != 0) {
                                i4 = i6;
                                i15 = n0cVar == null ? (int) n0cVar.m : i6;
                                if (i15 == 0 || n0cVar == null) {
                                    i16 = i15;
                                } else {
                                    i16 = i15;
                                    if (n0cVar.m != 0) {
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
                                            if (n0cVar != null) {
                                                if (!TextUtils.isEmpty(queryParameter)) {
                                                    i18 = i17;
                                                    strArr2 = strArr;
                                                    try {
                                                        int parseInt = Integer.parseInt(queryParameter.substring(i6, 6), 16) | (-16777216);
                                                        try {
                                                            n0cVar.j = parseInt;
                                                            if (queryParameter.length() < 13 || !bm.U1(queryParameter.charAt(6))) {
                                                                i24 = parseInt;
                                                                i20 = i12;
                                                            } else {
                                                                i20 = Integer.parseInt(queryParameter.substring(7, 13), 16) | (-16777216);
                                                                i24 = parseInt;
                                                                try {
                                                                    n0cVar.k = i20;
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    i19 = G03;
                                                                    i3 = i24;
                                                                    zf4.g(e, true);
                                                                    i21 = i20;
                                                                    i22 = i3;
                                                                    i23 = i4;
                                                                    int i32 = i18;
                                                                    mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                    p0c.A1(G02, mutate);
                                                                    mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                    p0c.A1(G02, mutate2);
                                                                    mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                    p0c.A1(G04, mutate3);
                                                                    int i33 = i19;
                                                                    mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                    p0c.A1(G04, mutate4);
                                                                    i25 = 2;
                                                                    eb7VarArr = new eb7[2];
                                                                    o0cVar = o0cVar2;
                                                                    i26 = 0;
                                                                    while (true) {
                                                                        int i34 = i25;
                                                                        if (i26 >= i25) {
                                                                        }
                                                                        th = th;
                                                                        r10 = 0;
                                                                        z = true;
                                                                        str3 = r10;
                                                                        zf4.g(th, z);
                                                                        str2 = str3;
                                                                        str = str2;
                                                                        bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
                                                                        p0c.A1(r27 == 0 ? G05 : G06, r10);
                                                                        i26 = r27 + 1;
                                                                        i25 = i34;
                                                                        eb7VarArr = r33;
                                                                    }
                                                                    eb7[] eb7VarArr2 = eb7VarArr;
                                                                    RectF rectF = new RectF();
                                                                    if (n0cVar != null) {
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
                                                                    eb7VarArr2[1].setBounds(xw7.q2, xw7.s3, bitmap.getWidth() - 20, xw7.e5);
                                                                    eb7VarArr2[1].o(0, 560, 522);
                                                                    eb7VarArr2[1].draw(canvas);
                                                                    eb7VarArr2[1].setBounds(xw7.q2, 430, bitmap.getWidth() - 20, 522);
                                                                    eb7VarArr2[1].o(430, 560, 522);
                                                                    eb7VarArr2[1].draw(canvas);
                                                                    eb7VarArr2[0].setBounds(20, xw7.t5, 399, 415);
                                                                    eb7VarArr2[0].o(xw7.t5, 560, 522);
                                                                    eb7VarArr2[0].draw(canvas);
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
                                                                    File file2 = new File(uf4.B(4), "-2147483648_" + hqa.p() + ".jpg");
                                                                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2));
                                                                    hqa.z();
                                                                    str = file2.getAbsolutePath();
                                                                    bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
                                                                }
                                                            }
                                                            if (queryParameter.length() < 20 || !bm.U1(queryParameter.charAt(13))) {
                                                                i19 = G03;
                                                                i12 = i20;
                                                            } else {
                                                                int parseInt2 = Integer.parseInt(queryParameter.substring(14, 20), 16) | (-16777216);
                                                                i19 = G03;
                                                                i12 = i20;
                                                                try {
                                                                    n0cVar.l = parseInt2;
                                                                    i4 = parseInt2;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    i4 = parseInt2;
                                                                    i20 = i12;
                                                                    i3 = i24;
                                                                    zf4.g(e, true);
                                                                    i21 = i20;
                                                                    i22 = i3;
                                                                    i23 = i4;
                                                                    int i322 = i18;
                                                                    mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                    p0c.A1(G02, mutate);
                                                                    mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                    p0c.A1(G02, mutate2);
                                                                    mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                    p0c.A1(G04, mutate3);
                                                                    int i332 = i19;
                                                                    mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                    p0c.A1(G04, mutate4);
                                                                    i25 = 2;
                                                                    eb7VarArr = new eb7[2];
                                                                    o0cVar = o0cVar2;
                                                                    i26 = 0;
                                                                    while (true) {
                                                                        int i342 = i25;
                                                                        if (i26 >= i25) {
                                                                        }
                                                                        th = th;
                                                                        r10 = 0;
                                                                        z = true;
                                                                        str3 = r10;
                                                                        zf4.g(th, z);
                                                                        str2 = str3;
                                                                        str = str2;
                                                                        bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
                                                                        p0c.A1(r27 == 0 ? G05 : G06, r10);
                                                                        i26 = r27 + 1;
                                                                        i25 = i342;
                                                                        eb7VarArr = r33;
                                                                    }
                                                                    eb7[] eb7VarArr22 = eb7VarArr;
                                                                    RectF rectF2 = new RectF();
                                                                    if (n0cVar != null) {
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
                                                                    eb7VarArr22[1].setBounds(xw7.q2, xw7.s3, bitmap.getWidth() - 20, xw7.e5);
                                                                    eb7VarArr22[1].o(0, 560, 522);
                                                                    eb7VarArr22[1].draw(canvas);
                                                                    eb7VarArr22[1].setBounds(xw7.q2, 430, bitmap.getWidth() - 20, 522);
                                                                    eb7VarArr22[1].o(430, 560, 522);
                                                                    eb7VarArr22[1].draw(canvas);
                                                                    eb7VarArr22[0].setBounds(20, xw7.t5, 399, 415);
                                                                    eb7VarArr22[0].o(xw7.t5, 560, 522);
                                                                    eb7VarArr22[0].draw(canvas);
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
                                                                    File file22 = new File(uf4.B(4), "-2147483648_" + hqa.p() + ".jpg");
                                                                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22));
                                                                    hqa.z();
                                                                    str = file22.getAbsolutePath();
                                                                    bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
                                                                }
                                                            }
                                                            try {
                                                                if (queryParameter.length() == 27 && bm.U1(queryParameter.charAt(20))) {
                                                                    int parseInt3 = Integer.parseInt(queryParameter.substring(21), 16) | (-16777216);
                                                                    try {
                                                                        n0cVar.m = parseInt3;
                                                                        i18 = parseInt3;
                                                                    } catch (Exception e4) {
                                                                        e = e4;
                                                                        i18 = parseInt3;
                                                                        i20 = i12;
                                                                        i3 = i24;
                                                                        zf4.g(e, true);
                                                                        i21 = i20;
                                                                        i22 = i3;
                                                                        i23 = i4;
                                                                        int i3222 = i18;
                                                                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                        p0c.A1(G02, mutate);
                                                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                        p0c.A1(G02, mutate2);
                                                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                        p0c.A1(G04, mutate3);
                                                                        int i3322 = i19;
                                                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                        p0c.A1(G04, mutate4);
                                                                        i25 = 2;
                                                                        eb7VarArr = new eb7[2];
                                                                        o0cVar = o0cVar2;
                                                                        i26 = 0;
                                                                        while (true) {
                                                                            int i3422 = i25;
                                                                            if (i26 >= i25) {
                                                                            }
                                                                            th = th;
                                                                            r10 = 0;
                                                                            z = true;
                                                                            str3 = r10;
                                                                            zf4.g(th, z);
                                                                            str2 = str3;
                                                                            str = str2;
                                                                            bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
                                                                            p0c.A1(r27 == 0 ? G05 : G06, r10);
                                                                            i26 = r27 + 1;
                                                                            i25 = i3422;
                                                                            eb7VarArr = r33;
                                                                        }
                                                                        eb7[] eb7VarArr222 = eb7VarArr;
                                                                        RectF rectF22 = new RectF();
                                                                        if (n0cVar != null) {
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
                                                                        eb7VarArr222[1].setBounds(xw7.q2, xw7.s3, bitmap.getWidth() - 20, xw7.e5);
                                                                        eb7VarArr222[1].o(0, 560, 522);
                                                                        eb7VarArr222[1].draw(canvas);
                                                                        eb7VarArr222[1].setBounds(xw7.q2, 430, bitmap.getWidth() - 20, 522);
                                                                        eb7VarArr222[1].o(430, 560, 522);
                                                                        eb7VarArr222[1].draw(canvas);
                                                                        eb7VarArr222[0].setBounds(20, xw7.t5, 399, 415);
                                                                        eb7VarArr222[0].o(xw7.t5, 560, 522);
                                                                        eb7VarArr222[0].draw(canvas);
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
                                                                        File file222 = new File(uf4.B(4), "-2147483648_" + hqa.p() + ".jpg");
                                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222));
                                                                        hqa.z();
                                                                        str = file222.getAbsolutePath();
                                                                        bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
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
                                                        zf4.g(e, true);
                                                        i21 = i20;
                                                        i22 = i3;
                                                        i23 = i4;
                                                        int i32222 = i18;
                                                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                        p0c.A1(G02, mutate);
                                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                        p0c.A1(G02, mutate2);
                                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                        p0c.A1(G04, mutate3);
                                                        int i33222 = i19;
                                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                        p0c.A1(G04, mutate4);
                                                        i25 = 2;
                                                        eb7VarArr = new eb7[2];
                                                        o0cVar = o0cVar2;
                                                        i26 = 0;
                                                        while (true) {
                                                            int i34222 = i25;
                                                            if (i26 >= i25) {
                                                            }
                                                            th = th;
                                                            r10 = 0;
                                                            z = true;
                                                            str3 = r10;
                                                            zf4.g(th, z);
                                                            str2 = str3;
                                                            str = str2;
                                                            bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
                                                            p0c.A1(r27 == 0 ? G05 : G06, r10);
                                                            i26 = r27 + 1;
                                                            i25 = i34222;
                                                            eb7VarArr = r33;
                                                        }
                                                        eb7[] eb7VarArr2222 = eb7VarArr;
                                                        RectF rectF222 = new RectF();
                                                        if (n0cVar != null) {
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
                                                        eb7VarArr2222[1].setBounds(xw7.q2, xw7.s3, bitmap.getWidth() - 20, xw7.e5);
                                                        eb7VarArr2222[1].o(0, 560, 522);
                                                        eb7VarArr2222[1].draw(canvas);
                                                        eb7VarArr2222[1].setBounds(xw7.q2, 430, bitmap.getWidth() - 20, 522);
                                                        eb7VarArr2222[1].o(430, 560, 522);
                                                        eb7VarArr2222[1].draw(canvas);
                                                        eb7VarArr2222[0].setBounds(20, xw7.t5, 399, 415);
                                                        eb7VarArr2222[0].o(xw7.t5, 560, 522);
                                                        eb7VarArr2222[0].draw(canvas);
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
                                                        File file2222 = new File(uf4.B(4), "-2147483648_" + hqa.p() + ".jpg");
                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222));
                                                        hqa.z();
                                                        str = file2222.getAbsolutePath();
                                                        bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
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
                                        p0c.A1(G02, mutate);
                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                        p0c.A1(G02, mutate2);
                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                        p0c.A1(G04, mutate3);
                                        int i332222 = i19;
                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                        p0c.A1(G04, mutate4);
                                        i25 = 2;
                                        eb7VarArr = new eb7[2];
                                        o0cVar = o0cVar2;
                                        i26 = 0;
                                        while (true) {
                                            int i342222 = i25;
                                            if (i26 >= i25) {
                                                break;
                                            }
                                            try {
                                                eb7[] eb7VarArr3 = eb7VarArr;
                                                int i35 = i26;
                                                c0c c0cVar = new c0c(i26 == 1, S0, (byte) 0);
                                                eb7VarArr3[i35] = c0cVar;
                                                p0c.A1(i35 == 0 ? G05 : G06, c0cVar);
                                                i26 = i35 + 1;
                                                i25 = i342222;
                                                eb7VarArr = eb7VarArr3;
                                            } catch (Throwable th5) {
                                                th = th5;
                                            }
                                            th = th5;
                                            r10 = 0;
                                            z = true;
                                            str3 = r10;
                                            zf4.g(th, z);
                                            str2 = str3;
                                            str = str2;
                                            bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
                                        }
                                        eb7[] eb7VarArr22222 = eb7VarArr;
                                        RectF rectF2222 = new RectF();
                                        r10 = (n0cVar != null || TextUtils.isEmpty(n0cVar.o) || (d = w9d.d(n0cVar.o)) == null) ? 0 : d.a;
                                        if (i22 != 0) {
                                            if (i21 == 0 && r10 == 0) {
                                                colorDrawable = new ColorDrawable(i22);
                                            } else {
                                                S0.get(p0c.Ce, -1);
                                                ?? cp7Var = new cp7(false, i22, i21, i23, i322222);
                                                colorDrawable = cp7Var;
                                                if (r10 != 0) {
                                                    cp7Var.v((int) (n0cVar.p * 100.0f), r10);
                                                    cp7Var.w(cp7Var.f());
                                                    colorDrawable = cp7Var;
                                                }
                                            }
                                            colorDrawable.setBounds(0, xw7.E1, a.getWidth(), a.getHeight() - xw7.E1);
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
                                                                        zf4.g(th, true);
                                                                        if (fileInputStream != null) {
                                                                            try {
                                                                                fileInputStream.close();
                                                                            } catch (Exception e8) {
                                                                                zf4.g(e8, true);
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
                                                                        eb7VarArr22222[1].setBounds(xw7.q2, xw7.s3, bitmap.getWidth() - 20, xw7.e5);
                                                                        eb7VarArr22222[1].o(0, 560, 522);
                                                                        eb7VarArr22222[1].draw(canvas);
                                                                        eb7VarArr22222[1].setBounds(xw7.q2, 430, bitmap.getWidth() - 20, 522);
                                                                        eb7VarArr22222[1].o(430, 560, 522);
                                                                        eb7VarArr22222[1].draw(canvas);
                                                                        eb7VarArr22222[0].setBounds(20, xw7.t5, 399, 415);
                                                                        eb7VarArr22222[0].o(xw7.t5, 560, 522);
                                                                        eb7VarArr22222[0].draw(canvas);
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
                                                                        File file22222 = new File(uf4.B(4), "-2147483648_" + hqa.p() + ".jpg");
                                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222));
                                                                        hqa.z();
                                                                        str = file22222.getAbsolutePath();
                                                                    } finally {
                                                                    }
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                }
                                                                bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
                                                            }
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                            i27 = 120;
                                                            bitmap = a;
                                                            z = true;
                                                            zf4.g(th, true);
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
                                                            eb7VarArr22222[1].setBounds(xw7.q2, xw7.s3, bitmap.getWidth() - 20, xw7.e5);
                                                            eb7VarArr22222[1].o(0, 560, 522);
                                                            eb7VarArr22222[1].draw(canvas);
                                                            eb7VarArr22222[1].setBounds(xw7.q2, 430, bitmap.getWidth() - 20, 522);
                                                            eb7VarArr22222[1].o(430, 560, 522);
                                                            eb7VarArr22222[1].draw(canvas);
                                                            eb7VarArr22222[0].setBounds(20, xw7.t5, 399, 415);
                                                            eb7VarArr22222[0].o(xw7.t5, 560, 522);
                                                            eb7VarArr22222[0].draw(canvas);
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
                                                            File file222222 = new File(uf4.B(4), "-2147483648_" + hqa.p() + ".jpg");
                                                            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222222));
                                                            hqa.z();
                                                            str = file222222.getAbsolutePath();
                                                            bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
                                                        }
                                                    } else {
                                                        File d2 = o9d.d(strArr2[0]);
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
                                                                    zf4.g(e9, true);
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
                                            cp7 P = p0c.P(bitmap.getWidth(), bitmap.getHeight() - 120);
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
                                        eb7VarArr22222[1].setBounds(xw7.q2, xw7.s3, bitmap.getWidth() - 20, xw7.e5);
                                        eb7VarArr22222[1].o(0, 560, 522);
                                        eb7VarArr22222[1].draw(canvas);
                                        eb7VarArr22222[1].setBounds(xw7.q2, 430, bitmap.getWidth() - 20, 522);
                                        eb7VarArr22222[1].o(430, 560, 522);
                                        eb7VarArr22222[1].draw(canvas);
                                        eb7VarArr22222[0].setBounds(20, xw7.t5, 399, 415);
                                        eb7VarArr22222[0].o(xw7.t5, 560, 522);
                                        eb7VarArr22222[0].draw(canvas);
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
                                        File file2222222 = new File(uf4.B(4), "-2147483648_" + hqa.p() + ".jpg");
                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222222));
                                        hqa.z();
                                        str = file2222222.getAbsolutePath();
                                        bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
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
                                p0c.A1(G02, mutate);
                                mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                p0c.A1(G02, mutate2);
                                mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                p0c.A1(G04, mutate3);
                                int i3322222 = i19;
                                mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                p0c.A1(G04, mutate4);
                                i25 = 2;
                                eb7VarArr = new eb7[2];
                                o0cVar = o0cVar2;
                                i26 = 0;
                                while (true) {
                                    int i3422222 = i25;
                                    if (i26 >= i25) {
                                    }
                                    th = th5;
                                    r10 = 0;
                                    z = true;
                                    str3 = r10;
                                    zf4.g(th, z);
                                    str2 = str3;
                                    str = str2;
                                    bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
                                    p0c.A1(i35 == 0 ? G05 : G06, c0cVar);
                                    i26 = i35 + 1;
                                    i25 = i3422222;
                                    eb7VarArr = eb7VarArr3;
                                }
                                eb7[] eb7VarArr222222 = eb7VarArr;
                                RectF rectF22222 = new RectF();
                                if (n0cVar != null) {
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
                                eb7VarArr222222[1].setBounds(xw7.q2, xw7.s3, bitmap.getWidth() - 20, xw7.e5);
                                eb7VarArr222222[1].o(0, 560, 522);
                                eb7VarArr222222[1].draw(canvas);
                                eb7VarArr222222[1].setBounds(xw7.q2, 430, bitmap.getWidth() - 20, 522);
                                eb7VarArr222222[1].o(430, 560, 522);
                                eb7VarArr222222[1].draw(canvas);
                                eb7VarArr222222[0].setBounds(20, xw7.t5, 399, 415);
                                eb7VarArr222222[0].o(xw7.t5, 560, 522);
                                eb7VarArr222222[0].draw(canvas);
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
                                File file22222222 = new File(uf4.B(4), "-2147483648_" + hqa.p() + ".jpg");
                                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222222));
                                hqa.z();
                                str = file22222222.getAbsolutePath();
                                bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
                            }
                        }
                        if (i14 != 0) {
                            i4 = i14;
                        }
                        if (n0cVar == null) {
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
                        p0c.A1(G02, mutate);
                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                        p0c.A1(G02, mutate2);
                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                        p0c.A1(G04, mutate3);
                        int i33222222 = i19;
                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                        p0c.A1(G04, mutate4);
                        i25 = 2;
                        eb7VarArr = new eb7[2];
                        o0cVar = o0cVar2;
                        i26 = 0;
                        while (true) {
                            int i34222222 = i25;
                            if (i26 >= i25) {
                            }
                            th = th5;
                            r10 = 0;
                            z = true;
                            str3 = r10;
                            zf4.g(th, z);
                            str2 = str3;
                            str = str2;
                            bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
                            p0c.A1(i35 == 0 ? G05 : G06, c0cVar);
                            i26 = i35 + 1;
                            i25 = i34222222;
                            eb7VarArr = eb7VarArr3;
                        }
                        eb7[] eb7VarArr2222222 = eb7VarArr;
                        RectF rectF222222 = new RectF();
                        if (n0cVar != null) {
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
                        eb7VarArr2222222[1].setBounds(xw7.q2, xw7.s3, bitmap.getWidth() - 20, xw7.e5);
                        eb7VarArr2222222[1].o(0, 560, 522);
                        eb7VarArr2222222[1].draw(canvas);
                        eb7VarArr2222222[1].setBounds(xw7.q2, 430, bitmap.getWidth() - 20, 522);
                        eb7VarArr2222222[1].o(430, 560, 522);
                        eb7VarArr2222222[1].draw(canvas);
                        eb7VarArr2222222[0].setBounds(20, xw7.t5, 399, 415);
                        eb7VarArr2222222[0].o(xw7.t5, 560, 522);
                        eb7VarArr2222222[0].draw(canvas);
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
                        File file222222222 = new File(uf4.B(4), "-2147483648_" + hqa.p() + ".jpg");
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222222222));
                        hqa.z();
                        str = file222222222.getAbsolutePath();
                        bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
                    }
                }
                i11 = i10 == 0 ? i10 : i2;
                if (n0cVar != null) {
                }
                if (i13 == 0) {
                }
                i14 = i13;
                if (i14 != 0) {
                }
                if (n0cVar == null) {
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
                p0c.A1(G02, mutate);
                mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                p0c.A1(G02, mutate2);
                mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                p0c.A1(G04, mutate3);
                int i332222222 = i19;
                mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                p0c.A1(G04, mutate4);
                i25 = 2;
                eb7VarArr = new eb7[2];
                o0cVar = o0cVar2;
                i26 = 0;
                while (true) {
                    int i342222222 = i25;
                    if (i26 >= i25) {
                    }
                    th = th5;
                    r10 = 0;
                    z = true;
                    str3 = r10;
                    zf4.g(th, z);
                    str2 = str3;
                    str = str2;
                    bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
                    p0c.A1(i35 == 0 ? G05 : G06, c0cVar);
                    i26 = i35 + 1;
                    i25 = i342222222;
                    eb7VarArr = eb7VarArr3;
                }
                eb7[] eb7VarArr22222222 = eb7VarArr;
                RectF rectF2222222 = new RectF();
                if (n0cVar != null) {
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
                eb7VarArr22222222[1].setBounds(xw7.q2, xw7.s3, bitmap.getWidth() - 20, xw7.e5);
                eb7VarArr22222222[1].o(0, 560, 522);
                eb7VarArr22222222[1].draw(canvas);
                eb7VarArr22222222[1].setBounds(xw7.q2, 430, bitmap.getWidth() - 20, 522);
                eb7VarArr22222222[1].o(430, 560, 522);
                eb7VarArr22222222[1].draw(canvas);
                eb7VarArr22222222[0].setBounds(20, xw7.t5, 399, 415);
                eb7VarArr22222222[0].o(xw7.t5, 560, 522);
                eb7VarArr22222222[0].draw(canvas);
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
                File file2222222222 = new File(uf4.B(4), "-2147483648_" + hqa.p() + ".jpg");
                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222222222));
                hqa.z();
                str = file2222222222.getAbsolutePath();
                bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
            }
        }
        if (i8 != 0) {
            i3 = i8;
        }
        if (n0cVar == null) {
        }
        if (i9 == 0) {
        }
        i10 = i9;
        if (i10 == 0) {
        }
        if (n0cVar != null) {
        }
        if (i13 == 0) {
        }
        i14 = i13;
        if (i14 != 0) {
        }
        if (n0cVar == null) {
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
        p0c.A1(G02, mutate);
        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
        p0c.A1(G02, mutate2);
        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
        p0c.A1(G04, mutate3);
        int i3322222222 = i19;
        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
        p0c.A1(G04, mutate4);
        i25 = 2;
        eb7VarArr = new eb7[2];
        o0cVar = o0cVar2;
        i26 = 0;
        while (true) {
            int i3422222222 = i25;
            if (i26 >= i25) {
            }
            th = th5;
            r10 = 0;
            z = true;
            str3 = r10;
            zf4.g(th, z);
            str2 = str3;
            str = str2;
            bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
            p0c.A1(i35 == 0 ? G05 : G06, c0cVar);
            i26 = i35 + 1;
            i25 = i3422222222;
            eb7VarArr = eb7VarArr3;
        }
        eb7[] eb7VarArr222222222 = eb7VarArr;
        RectF rectF22222222 = new RectF();
        if (n0cVar != null) {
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
        eb7VarArr222222222[1].setBounds(xw7.q2, xw7.s3, bitmap.getWidth() - 20, xw7.e5);
        eb7VarArr222222222[1].o(0, 560, 522);
        eb7VarArr222222222[1].draw(canvas);
        eb7VarArr222222222[1].setBounds(xw7.q2, 430, bitmap.getWidth() - 20, 522);
        eb7VarArr222222222[1].o(430, 560, 522);
        eb7VarArr222222222[1].draw(canvas);
        eb7VarArr222222222[0].setBounds(20, xw7.t5, 399, 415);
        eb7VarArr222222222[0].o(xw7.t5, 560, 522);
        eb7VarArr222222222[0].draw(canvas);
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
        File file22222222222 = new File(uf4.B(4), "-2147483648_" + hqa.p() + ".jpg");
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222222222));
        hqa.z();
        str = file22222222222.getAbsolutePath();
        bm.g3(new n25((Object) pk7Var, (Object) str, (Object) str4, (Object) n0cVar, (Object) o0cVar, (byte) 24));
    }

    private final void b() {
        SQLitePreparedStatement executeFast;
        en7 en7Var = (en7) this.b;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.c;
        String str2 = (String) this.e;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = en7Var.b;
                if (document != null) {
                    executeFast = sQLiteDatabase.executeFast("UPDATE web_recent_v3 SET document = ? WHERE image_url = ?");
                    executeFast.requery();
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(document.getObjectSize());
                    document.serializeToStream(nativeByteBuffer);
                    executeFast.bindByteBuffer(1, nativeByteBuffer);
                    executeFast.bindString(2, str);
                    executeFast.step();
                    executeFast.dispose();
                    nativeByteBuffer.reuse();
                } else {
                    executeFast = sQLiteDatabase.executeFast("UPDATE web_recent_v3 SET local_url = ? WHERE image_url = ?");
                    executeFast.requery();
                    executeFast.bindString(1, str2);
                    executeFast.bindString(2, str);
                    executeFast.step();
                    executeFast.dispose();
                }
                executeFast.dispose();
            } catch (Exception e) {
                en7Var.p(e, true);
                if (0 != 0) {
                    sQLitePreparedStatement.dispose();
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                sQLitePreparedStatement.dispose();
            }
            throw th;
        }
    }

    private final void c() {
        fz7 fz7Var = (fz7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.c;
        ArrayList arrayList3 = (ArrayList) this.e;
        m6a m6aVar = fz7Var.h;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = fz7Var.n;
        if (notificationsCustomSettingsActivity.f) {
            fz7Var.f = null;
            fz7Var.d = arrayList;
            fz7Var.e = arrayList2;
            m6aVar.f(arrayList3, null);
            if (notificationsCustomSettingsActivity.f && !m6aVar.e()) {
                notificationsCustomSettingsActivity.c.c();
            }
            fz7Var.f();
        }
    }

    private final void d() {
        String str;
        TLRPC.Chat M0;
        String M02;
        String a0;
        b41 I;
        b41 b41Var;
        id8 id8Var;
        id8 id8Var2;
        p pVar = (p) this.b;
        tr5 tr5Var = (tr5) this.d;
        Activity activity = (Activity) this.c;
        TLRPC.Message message = (TLRPC.Message) this.e;
        byte b = 1;
        pVar.b1 = true;
        pVar.g1 = 1;
        pVar.C0(tr5Var, activity);
        TLRPC.InputInvoice inputInvoice = pVar.c1;
        boolean z = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
        boolean z2 = z && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
        boolean z3 = z && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
        if (!z && (id8Var2 = pVar.a1) != null) {
            id8Var2.c(pVar.g1);
        }
        pVar.i0();
        if (z && (id8Var = pVar.a1) != null) {
            id8Var.c(pVar.g1);
        }
        long f0 = pVar.f0();
        if (f0 > 0) {
            str = moc.l(pVar.getMessagesController().Z1(Long.valueOf(f0)));
        } else {
            str = "";
            if (f0 < 0 && (M0 = pVar.getMessagesController().M0(Long.valueOf(-f0))) != null) {
                str = M0.title;
            }
        }
        long e0 = pVar.e0();
        int i = z ? (z2 || z3) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
        if (z) {
            M02 = wi6.M0(z3 ? 2131744573 : z2 ? 2131744581 : 2131744640, null);
        } else {
            M02 = null;
        }
        if (!z) {
            a0 = wi6.a0(null, null, 2131746994, pVar.S0[0], pVar.r0);
        } else if (z3) {
            a0 = wi6.H(',', "StarsGiveawaySentPopupInfo", (int) e0);
        } else {
            a0 = wi6.K(z2 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) e0, ',', str);
        }
        SpannableStringBuilder W2 = bm.W2(a0);
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        j41 b0 = j41.b0(T);
        if (f0 == 0 || M02 == null || z3) {
            String str2 = M02;
            I = str2 != null ? b0.I(i, str2, W2) : b0.Q(i, 36, W2);
        } else {
            I = b0.L(i, M02, W2, wi6.M0(2131743026, null), new d77(b, f0));
        }
        I.s = false;
        I.j = 5000;
        if (message != null) {
            b41Var = I;
            u93 u93Var = new u93(pVar, b41Var, z2, message, (byte) 3);
            f31 f31Var = b41Var.e;
            if (f31Var != null) {
                f31Var.setOnClickListener(u93Var);
            }
        } else {
            b41Var = I;
        }
        b41Var.k(z3);
    }

    private final void e() {
        ((p) this.b).l0((TLObject) this.d, (TLRPC.TL_error) this.c, (TLMethod_account_getTmpPassword) this.e);
    }

    private final void f() {
        byte b;
        hkb hkbVar;
        File file;
        ArrayList arrayList;
        TL_stories.StoryItem storyItem;
        TLRPC.Photo photo;
        pob pobVar;
        qg8 qg8Var = (qg8) this.b;
        Activity activity = (Activity) this.d;
        qob qobVar = (qob) this.c;
        tg8 tg8Var = (tg8) this.e;
        xnb D = xnb.D(activity, qg8Var.x.d2);
        k40 k40Var = qg8Var.x.n2;
        long j = (k40Var == null || (pobVar = (pob) k40Var.c) == null) ? 0L : pobVar.currentPosition;
        du3 du3Var = pk7.u1(qg8Var.x.d2).Q1().w;
        TL_stories.StoryItem storyItem2 = qg8Var.x.p1.a;
        long j2 = storyItem2.dialogId;
        ArrayList arrayList2 = du3Var.b;
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            b = 1;
            if (i >= size) {
                hkbVar = null;
                break;
            }
            Object obj = arrayList2.get(i);
            i++;
            hkbVar = (hkb) obj;
            if (hkbVar.g && storyItem2.id == hkbVar.f && j2 == hkbVar.e) {
                TLRPC.MessageMedia messageMedia = storyItem2.media;
                TLRPC.Document document = messageMedia.document;
                arrayList = arrayList2;
                storyItem = storyItem2;
                if ((document == null || document.id == hkbVar.H) && ((photo = messageMedia.photo) == null || photo.id == hkbVar.I)) {
                    break;
                }
            } else {
                arrayList = arrayList2;
                storyItem = storyItem2;
            }
            storyItem2 = storyItem;
            arrayList2 = arrayList;
        }
        hkbVar.h = true;
        if (hkbVar == null || hkbVar.u || (file = hkbVar.L) == null || !file.exists()) {
            hkbVar = hkb.n(qg8Var.x.p1.f(), qg8Var.x.p1.a);
            hkbVar.e = qg8Var.x.c1;
        }
        hkb g = hkbVar.g();
        if (qg8Var.x.u0()) {
            vg8 vg8Var = qg8Var.x;
            g.J0 = vg8Var.c1;
            g.L0 = pk7.q5(vg8Var.p1.a.media);
            rhb rhbVar = qobVar.O0;
            if (rhbVar instanceof lhb) {
                g.K0 = ((lhb) rhbVar).E;
            }
        }
        D.S(tnb.d(qobVar), g, j);
        D.R = new hg8(qg8Var, (byte) 2);
        D.S = new ig8(qg8Var, tg8Var, b);
    }

    private final void g() {
        qg8 qg8Var = (qg8) this.b;
        TLObject tLObject = (TLObject) this.d;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        cqc cqcVar = (cqc) this.e;
        vg8 vg8Var = qg8Var.x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            pk7.u1(vg8Var.d2).m4(tL_stories_stories.users, false);
            pk7.u1(vg8Var.d2).f4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    cqcVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        cqcVar.a(null);
    }

    private final void h() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        xv6 xv6Var = (xv6) this.d;
        String str = (String) this.c;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        if (xv6Var.g != null) {
            try {
                new File(xv6Var.g).delete();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        xv6Var.d = -1L;
        xv6Var.g = str;
        xv6Var.e = null;
        xv6Var.f = null;
        photoViewer.p5.b.setLoading(false);
        qn8 qn8Var = photoViewer.d;
        if (qn8Var != null) {
            qn8Var.X(photoViewer.O4);
        }
        wl8 wl8Var = photoViewer.h1;
        if (wl8Var != null) {
            wl8Var.setImage(bitmap);
        }
        photoViewer.p2(0);
        CheckBox checkBox = photoViewer.O0;
        if (checkBox.y) {
            return;
        }
        checkBox.callOnClick();
    }

    private final void i() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        xv6 xv6Var = (xv6) this.d;
        xv6 xv6Var2 = (xv6) this.c;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        Bitmap decodeFile = BitmapFactory.decodeFile(xv6Var.I);
        if (decodeFile == null) {
            bm.g3(new gk8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(xv6Var2.I, iArr, 0L);
        int max = Math.max(iArr[1], xv6Var2.F);
        int max2 = Math.max(iArr[2], xv6Var2.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(bm.M(26.0f), bm.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            bm.g3(new h67(photoViewer, xv6Var2, str, createBitmap2, (byte) 19));
        } catch (Exception e) {
            zf4.g(e, true);
            bm.g3(new gk8(photoViewer, (byte) 5));
        }
    }

    private final void j() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.d;
        boolean[] zArr = (boolean[]) this.c;
        bl8 bl8Var = (bl8) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        ImageView imageView = photoViewer.x3;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
            photoViewer.x3.setVisibility(0);
            SurfaceView surfaceView = photoViewer.D2;
            if (surfaceView != null) {
                surfaceView.setVisibility(4);
            }
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            bl8Var.run();
        }
    }

    private final void k() {
        pl8 pl8Var = (pl8) this.b;
        TLObject tLObject = (TLObject) this.d;
        znc zncVar = (znc) this.c;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = pl8Var.b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.U;
            ArrayList arrayList = photoViewer.e7;
            pk7.u1(i).m4(tL_photos_photo.users, false);
            TLRPC.User Z1 = pk7.u1(photoViewer.U).Z1(Long.valueOf(zncVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (Z1 != null) {
                    Z1.photo.photo_id = tL_photos_photo.photo.id;
                    zncVar.v(Z1);
                    zncVar.u(true);
                }
            }
        }
    }

    private final void l() {
        ((vt8) this.b).c0((TLRPC.TL_error) this.d, (TLObject) this.c, (TLMethod_channels_updatePaidMessagesPrice) this.e);
    }

    private final void m() {
        cx8 cx8Var = (cx8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.d;
        hkb hkbVar = (hkb) this.c;
        boolean[] zArr = (boolean[]) this.e;
        an0 an0Var = cx8Var.H;
        Bitmap bitmap = cx8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            cx8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        cx8Var.a = bitmap2;
        if (hkbVar != null && !hkbVar.c && hkbVar.K && bitmap2 != null) {
            hkbVar.k0 = bitmap2.getWidth();
            hkbVar.l0 = cx8Var.a.getHeight();
            hkbVar.z();
        }
        if (zArr[0] && hkbVar != null && an0Var != null && cx8Var.a != null) {
            an0Var.e();
            an0Var.f(hkbVar.b(0.2f, cx8Var.a), false);
            gmb gmbVar = cx8Var.w;
            if (gmbVar != null) {
                gmbVar.run();
            }
        }
        cx8Var.r();
        cx8Var.invalidate();
    }

    private final void n() {
        ((PrivacyControlActivity) this.b).E0((TLRPC.TL_error) this.d, (TLObject) this.c, (boolean[]) this.e);
    }

    private final void o() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        de deVar = (de) this.d;
        TLObject tLObject = (TLObject) this.c;
        TLMethod_account_setAccountTTL tLMethod_account_setAccountTTL = (TLMethod_account_setAccountTTL) this.e;
        privacySettingsActivity.getClass();
        try {
            deVar.dismiss();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            privacySettingsActivity.R = true;
            privacySettingsActivity.getContactsController().I = tLMethod_account_setAccountTTL.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    private final void p() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.e;
        RectF rectF = ProfileActivity.g7;
        profileActivity.O2(tL_error, tLObject, str);
    }

    private final void q() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        RectF rectF = ProfileActivity.g7;
        if (tLObject instanceof TL_fragment.TL_collectibleInfo) {
            hv4.a(profileActivity.getParentActivity(), 0, tL_username.username, profileActivity.e1 != 0 ? profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1)) : profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), (TL_fragment.TL_collectibleInfo) tLObject, profileActivity.A0);
        } else {
            j41.e0(tL_error);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0107, code lost:
    
        if (r11.length < 16) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02b3  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList arrayList;
        uz6 uz6Var;
        kp6 kp6Var;
        uz6 uz6Var2;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        boolean z;
        SQLitePreparedStatement executeFast;
        int length;
        NativeByteBuffer nativeByteBuffer;
        TLRPC.User user;
        byte b = 5;
        byte b2 = 7;
        switch (this.a) {
            case 0:
                i57 i57Var = (i57) this.b;
                x67 x67Var = (x67) this.d;
                g47 g47Var = (g47) this.c;
                List list = (List) this.e;
                if (i57Var.i()) {
                    return;
                }
                i57Var.t();
                x67Var.b(i57Var.t, g47Var, list);
                return;
            case 1:
                c77 c77Var = (c77) this.d;
                i57 i57Var2 = (i57) this.b;
                g47 g47Var2 = (g47) this.c;
                dr5 dr5Var = (dr5) this.e;
                if (i57Var2.i()) {
                    c77Var.c.remove(g47Var2);
                    hdf.a(dr5Var);
                    return;
                }
                cf6 l = i57Var2.l(g47Var2);
                xcd xcdVar = new xcd();
                xcdVar.d = c77Var;
                xcdVar.a = g47Var2;
                xcdVar.b = i57Var2;
                xcdVar.c = dr5Var;
                l.b(new dx4((Object) l, (Object) xcdVar, (byte) 0), new wg2(c77Var, b));
                return;
            case 2:
                i57 i57Var3 = (i57) this.b;
                mma mmaVar = (mma) this.d;
                cw2 cw2Var = (cw2) this.c;
                cf6 cf6Var = (cf6) this.e;
                if (i57Var3.i()) {
                    mmaVar.l(null);
                    return;
                }
                try {
                    cw2Var.accept(cf6Var);
                    mmaVar.l(null);
                    return;
                } catch (Throwable th) {
                    mmaVar.m(th);
                    return;
                }
            case 3:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                l61 l61Var = (l61) this.d;
                z71 z71Var = (z71) this.c;
                Runnable runnable = (Runnable) this.e;
                if (tL_error != null) {
                    j41.Y().g0(tL_error, false);
                    return;
                }
                l61Var.setLoading(false);
                z71Var.dismiss();
                xu2.u(null, 2131746637, j41.Y(), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 4:
                me7 me7Var = (me7) this.b;
                xl1 xl1Var = (xl1) this.d;
                String str = (String) this.c;
                odb odbVar = (odb) this.e;
                pe7 pe7Var = me7Var.w.d;
                if (xl1Var != null) {
                    pe7Var.w.o(str, xl1Var);
                    if (!odbVar.b && (i = odbVar.a) >= 0) {
                        View m = pe7Var.h.m(i);
                        if (m instanceof zcb) {
                            me7Var.r.e = xl1Var;
                            zcb zcbVar = (zcb) m;
                            zcbVar.b.u0.d(false, false);
                            zcbVar.g(false);
                        }
                    }
                }
                me7Var.f();
                return;
            case 5:
                pk7 pk7Var = (pk7) this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                kp6 kp6Var2 = (kp6) this.e;
                if (!arrayList2.isEmpty()) {
                    bm.g3(new ki7((Object) pk7Var, (Object) arrayList2, (Object) updates_difference, (byte) 1));
                }
                pk7Var.getMessagesStorage().n1(updates_difference.new_messages, true, false, false, pk7Var.getDownloadController().l(), false, 0, 0L);
                for (int i2 = 0; i2 < kp6Var2.m(); i2++) {
                    long j = kp6Var2.j(i2);
                    ArrayList arrayList3 = (ArrayList) kp6Var2.n(i2);
                    pk7Var.getMediaDataController().a1(arrayList3, j, 0, 0L, new if7(pk7Var, j, arrayList3, (byte) 4), 0, null);
                }
                return;
            case 6:
                pk7 pk7Var2 = (pk7) this.b;
                TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) this.d;
                kp6 kp6Var3 = (kp6) this.c;
                kp6 kp6Var4 = (kp6) this.e;
                SparseBooleanArray sparseBooleanArray = pk7Var2.X1;
                SparseBooleanArray sparseBooleanArray2 = pk7Var2.W1;
                kp6 kp6Var5 = pk7Var2.V;
                SparseArray sparseArray = pk7Var2.X;
                kp6 kp6Var6 = pk7Var2.U;
                kp6 kp6Var7 = pk7Var2.T;
                ArrayList arrayList4 = pk7Var2.y;
                pk7Var2.g2 = false;
                pk7Var2.n(messages_dialogs.dialogs);
                uz6 mediaDataController = pk7Var2.getMediaDataController();
                mediaDataController.H(false);
                mediaDataController.N0();
                pk7Var2.m4(messages_dialogs.users, false);
                pk7Var2.f4(messages_dialogs.chats, false);
                int i3 = 0;
                while (i3 < arrayList4.size()) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                    kp6 kp6Var8 = kp6Var3;
                    if (qi3.B(dialog.id)) {
                        uz6Var = mediaDataController;
                        kp6Var = kp6Var7;
                    } else {
                        kp6Var7.l(dialog.id);
                        ArrayList arrayList5 = (ArrayList) kp6Var6.f(dialog.id);
                        kp6Var = kp6Var7;
                        kp6Var6.l(dialog.id);
                        if (arrayList5 != null) {
                            int i4 = 0;
                            while (i4 < arrayList5.size()) {
                                fc7 fc7Var = (fc7) arrayList5.get(i4);
                                if (fc7Var != null) {
                                    uz6Var2 = mediaDataController;
                                    if (fc7Var.k.peer_id.channel_id == 0) {
                                        sparseArray.remove(fc7Var.i1());
                                    }
                                    long j2 = fc7Var.k.random_id;
                                    if (j2 != 0) {
                                        kp6Var5.l(j2);
                                    }
                                } else {
                                    uz6Var2 = mediaDataController;
                                }
                                i4++;
                                mediaDataController = uz6Var2;
                            }
                        }
                        uz6Var = mediaDataController;
                    }
                    i3++;
                    mediaDataController = uz6Var;
                    kp6Var3 = kp6Var8;
                    kp6Var7 = kp6Var;
                }
                uz6 uz6Var3 = mediaDataController;
                kp6 kp6Var9 = kp6Var7;
                int i5 = 0;
                while (true) {
                    kp6 kp6Var10 = kp6Var3;
                    if (i5 >= kp6Var10.m()) {
                        kp6 kp6Var11 = kp6Var9;
                        arrayList4.clear();
                        int m2 = kp6Var11.m();
                        for (int i6 = 0; i6 < m2; i6++) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) kp6Var11.n(i6);
                            if (pk7Var2.w0.h(dialog2.id) < 0) {
                                arrayList4.add(dialog2);
                            }
                        }
                        pk7Var2.k5(null);
                        sparseBooleanArray2.put(0, true);
                        sparseBooleanArray.put(0, false);
                        sparseBooleanArray2.put(1, true);
                        sparseBooleanArray.put(1, false);
                        int m3 = pk7Var2.getUserConfig().m(0);
                        long[] g = pk7Var2.getUserConfig().g(0);
                        if (m3 < 400) {
                            long j3 = g[0];
                            if (j3 != -1 && j3 != 2147483647L) {
                                pk7Var2.f3(0, 0, 100, false, null);
                            }
                        }
                        pk7Var2.getNotificationCenter().k(3, new Object[0]);
                        return;
                    }
                    kp6Var3 = kp6Var10;
                    long j4 = kp6Var3.j(i5);
                    TLRPC.Dialog dialog3 = (TLRPC.Dialog) kp6Var3.n(i5);
                    uz6Var3.D1(dialog3.id, 0L, dialog3.draft);
                    TLRPC.DraftMessage draftMessage = dialog3.draft;
                    if (draftMessage instanceof TLRPC.TL_draftMessage) {
                        uz6Var3.W1(dialog3.id, 0L, draftMessage, null, false);
                    }
                    kp6 kp6Var12 = kp6Var9;
                    kp6Var12.k(j4, dialog3);
                    int i7 = i5;
                    ArrayList arrayList6 = (ArrayList) kp6Var4.f(dialog3.id);
                    kp6Var6.k(j4, arrayList6);
                    if (arrayList6 != null) {
                        int i8 = 0;
                        while (i8 < arrayList6.size()) {
                            fc7 fc7Var2 = (fc7) arrayList6.get(i8);
                            kp6 kp6Var13 = kp6Var4;
                            if (fc7Var2 != null) {
                                arrayList = arrayList6;
                                if (fc7Var2.k.peer_id.channel_id == 0) {
                                    sparseArray.put(fc7Var2.i1(), fc7Var2);
                                    pk7Var2.O = Math.min(pk7Var2.O, fc7Var2.k.date);
                                    long j5 = fc7Var2.k.random_id;
                                    if (j5 != 0) {
                                        kp6Var5.k(j5, fc7Var2);
                                    }
                                }
                            } else {
                                arrayList = arrayList6;
                            }
                            i8++;
                            kp6Var4 = kp6Var13;
                            arrayList6 = arrayList;
                        }
                    }
                    pk7Var2.l4.d(j4);
                    i5 = i7 + 1;
                    kp6Var9 = kp6Var12;
                    kp6Var4 = kp6Var4;
                }
                break;
            case 7:
                a();
                return;
            case 8:
                en7 en7Var = (en7) this.b;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.d;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.c;
                SparseIntArray sparseIntArray = (SparseIntArray) this.e;
                en7Var.getClass();
                try {
                    if (!en7.t0(longSparseIntArray)) {
                        SQLitePreparedStatement executeFast2 = en7Var.b.executeFast("DELETE FROM unread_push_messages WHERE uid = ? AND mid <= ?");
                        for (int i9 = 0; i9 < longSparseIntArray.size(); i9++) {
                            try {
                                long keyAt = longSparseIntArray.keyAt(i9);
                                int i10 = longSparseIntArray.get(keyAt);
                                en7Var.b.executeFast(String.format(Locale.US, "UPDATE messages_v2" + en7Var.T + " SET read_state = read_state | 1 WHERE uid = %d AND mid > 0 AND mid <= %d AND read_state IN(0,2) AND out = 0", Long.valueOf(keyAt), Integer.valueOf(i10))).stepThis().dispose();
                                executeFast2.requery();
                                executeFast2.bindLong(1, keyAt);
                                executeFast2.bindInteger(2, i10);
                                executeFast2.step();
                            } catch (Exception e) {
                                e = e;
                                sQLitePreparedStatement = executeFast2;
                                try {
                                    en7Var.p(e, true);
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
                                sQLitePreparedStatement = executeFast2;
                                if (sQLitePreparedStatement != null) {
                                }
                                throw th;
                            }
                        }
                        executeFast2.dispose();
                    }
                    if (!en7.t0(longSparseIntArray2)) {
                        for (int i11 = 0; i11 < longSparseIntArray2.size(); i11++) {
                            long keyAt2 = longSparseIntArray2.keyAt(i11);
                            int i12 = longSparseIntArray2.get(keyAt2);
                            SQLiteDatabase sQLiteDatabase = en7Var.b;
                            Locale locale = Locale.US;
                            sQLiteDatabase.executeFast("UPDATE messages_v2 SET read_state = read_state | 1 WHERE uid = " + keyAt2 + " AND mid > 0 AND mid <= " + i12 + " AND read_state IN(0,2) AND out = 1").stepThis().dispose();
                        }
                    }
                    if (sparseIntArray != null) {
                        if (sparseIntArray.size() == 0) {
                            return;
                        }
                        for (int i13 = 0; i13 < sparseIntArray.size(); i13++) {
                            long E = qi3.E(sparseIntArray.keyAt(i13));
                            int valueAt = sparseIntArray.valueAt(i13);
                            SQLitePreparedStatement executeFast3 = en7Var.b.executeFast("UPDATE messages_v2 SET read_state = read_state | 1 WHERE uid = ? AND date <= ? AND read_state IN(0,2) AND out = 1");
                            try {
                                executeFast3.requery();
                                executeFast3.bindLong(1, E);
                                executeFast3.bindInteger(2, valueAt);
                                executeFast3.step();
                                executeFast3.dispose();
                            } catch (Exception e2) {
                                e = e2;
                                sQLitePreparedStatement = executeFast3;
                                en7Var.p(e, true);
                                if (sQLitePreparedStatement == null) {
                                    sQLitePreparedStatement.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th4) {
                                th = th4;
                                sQLitePreparedStatement = executeFast3;
                                if (sQLitePreparedStatement != null) {
                                }
                                throw th;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                    sQLitePreparedStatement = null;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = null;
                }
            case 9:
                en7 en7Var2 = (en7) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.d;
                TLRPC.User user2 = (TLRPC.User) this.c;
                TLRPC.TL_dialog tL_dialog = (TLRPC.TL_dialog) this.e;
                try {
                    try {
                        byte[] bArr = encryptedChat.key_hash;
                        if (bArr != null) {
                            try {
                                break;
                            } catch (Exception e4) {
                                e = e4;
                                z = true;
                                sQLitePreparedStatement2 = null;
                                en7Var2.p(e, z);
                                if (sQLitePreparedStatement2 != null) {
                                }
                            }
                        }
                        byte[] bArr2 = encryptedChat.auth_key;
                        if (bArr2 != null) {
                            Typeface typeface = bm.a;
                            byte[] bArr3 = new byte[16];
                            System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                            encryptedChat.key_hash = bArr3;
                        }
                        executeFast = en7Var2.b.executeFast("REPLACE INTO enc_chats VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    } catch (Throwable th6) {
                        th = th6;
                        sQLitePreparedStatement2 = null;
                    }
                    try {
                        try {
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(encryptedChat.getObjectSize());
                            byte[] bArr4 = encryptedChat.a_or_b;
                            if (bArr4 != null) {
                                try {
                                    length = bArr4.length;
                                } catch (Exception e5) {
                                    e = e5;
                                    z = true;
                                    sQLitePreparedStatement2 = executeFast;
                                    en7Var2.p(e, z);
                                    if (sQLitePreparedStatement2 != null) {
                                    }
                                }
                            } else {
                                length = 1;
                            }
                            NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(length);
                            byte[] bArr5 = encryptedChat.auth_key;
                            NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(bArr5 != null ? bArr5.length : 1);
                            byte[] bArr6 = encryptedChat.future_auth_key;
                            NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(bArr6 != null ? bArr6.length : 1);
                            byte[] bArr7 = encryptedChat.key_hash;
                            NativeByteBuffer nativeByteBuffer6 = new NativeByteBuffer(bArr7 != null ? bArr7.length : 1);
                            encryptedChat.serializeToStream(nativeByteBuffer2);
                            executeFast.bindInteger(1, encryptedChat.id);
                            executeFast.bindLong(2, user2.id);
                            executeFast.bindString(3, en7.L(user2));
                            executeFast.bindByteBuffer(4, nativeByteBuffer2);
                            byte[] bArr8 = encryptedChat.a_or_b;
                            if (bArr8 != null) {
                                nativeByteBuffer3.writeBytes(bArr8);
                            }
                            byte[] bArr9 = encryptedChat.auth_key;
                            if (bArr9 != null) {
                                nativeByteBuffer4.writeBytes(bArr9);
                            }
                            byte[] bArr10 = encryptedChat.future_auth_key;
                            if (bArr10 != null) {
                                nativeByteBuffer = nativeByteBuffer5;
                                nativeByteBuffer.writeBytes(bArr10);
                            } else {
                                nativeByteBuffer = nativeByteBuffer5;
                            }
                            byte[] bArr11 = encryptedChat.key_hash;
                            if (bArr11 != null) {
                                nativeByteBuffer6.writeBytes(bArr11);
                            }
                            executeFast.bindByteBuffer(5, nativeByteBuffer3);
                            executeFast.bindByteBuffer(6, nativeByteBuffer4);
                            executeFast.bindInteger(7, encryptedChat.ttl);
                            executeFast.bindInteger(8, encryptedChat.layer);
                            executeFast.bindInteger(9, encryptedChat.seq_in);
                            executeFast.bindInteger(10, encryptedChat.seq_out);
                            executeFast.bindInteger(11, (encryptedChat.key_use_count_in << 16) | encryptedChat.key_use_count_out);
                            executeFast.bindLong(12, encryptedChat.exchange_id);
                            executeFast.bindInteger(13, encryptedChat.key_create_date);
                            executeFast.bindLong(14, encryptedChat.future_key_fingerprint);
                            executeFast.bindByteBuffer(15, nativeByteBuffer);
                            executeFast.bindByteBuffer(16, nativeByteBuffer6);
                            executeFast.bindInteger(17, encryptedChat.in_seq_no);
                            executeFast.bindLong(18, encryptedChat.admin_id);
                            executeFast.bindInteger(19, encryptedChat.mtproto_seq);
                            executeFast.step();
                            executeFast.dispose();
                            nativeByteBuffer2.reuse();
                            nativeByteBuffer3.reuse();
                            nativeByteBuffer4.reuse();
                            nativeByteBuffer.reuse();
                            nativeByteBuffer6.reuse();
                            sQLitePreparedStatement2 = en7Var2.b.executeFast("REPLACE INTO dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                            try {
                                try {
                                    sQLitePreparedStatement2.bindLong(1, tL_dialog.id);
                                    sQLitePreparedStatement2.bindInteger(2, tL_dialog.last_message_date);
                                    sQLitePreparedStatement2.bindInteger(3, tL_dialog.unread_count);
                                    sQLitePreparedStatement2.bindInteger(4, tL_dialog.top_message);
                                    sQLitePreparedStatement2.bindInteger(5, tL_dialog.read_inbox_max_id);
                                    sQLitePreparedStatement2.bindInteger(6, tL_dialog.read_outbox_max_id);
                                    sQLitePreparedStatement2.bindInteger(7, 0);
                                    sQLitePreparedStatement2.bindInteger(8, tL_dialog.unread_mentions_count);
                                    sQLitePreparedStatement2.bindInteger(9, tL_dialog.pts);
                                    sQLitePreparedStatement2.bindInteger(10, 0);
                                    sQLitePreparedStatement2.bindInteger(11, tL_dialog.pinnedNum);
                                    sQLitePreparedStatement2.bindInteger(12, tL_dialog.flags);
                                    sQLitePreparedStatement2.bindInteger(13, tL_dialog.folder_id);
                                    sQLitePreparedStatement2.bindNull(14);
                                    sQLitePreparedStatement2.bindInteger(15, tL_dialog.unread_reactions_count);
                                    sQLitePreparedStatement2.bindInteger(16, 0);
                                    sQLitePreparedStatement2.bindInteger(17, tL_dialog.ttl_period);
                                    sQLitePreparedStatement2.bindInteger(18, tL_dialog.unread_poll_votes_count);
                                    sQLitePreparedStatement2.step();
                                    sQLitePreparedStatement2.dispose();
                                    return;
                                } catch (Exception e6) {
                                    e = e6;
                                    z = true;
                                    en7Var2.p(e, z);
                                    if (sQLitePreparedStatement2 != null) {
                                        sQLitePreparedStatement2.dispose();
                                        return;
                                    }
                                    return;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            sQLitePreparedStatement2 = executeFast;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        sQLitePreparedStatement2 = executeFast;
                        if (sQLitePreparedStatement2 != null) {
                        }
                        throw th;
                    }
                } catch (Exception e8) {
                    e = e8;
                    sQLitePreparedStatement2 = null;
                }
            case 10:
                b();
                return;
            case 11:
                ((NativeInstance) this.b).lambda$onAudioLevelsUpdated$1((int[]) this.d, (float[]) this.c, (boolean[]) this.e);
                return;
            case 12:
                hv7 hv7Var = (hv7) this.b;
                au1 au1Var = (au1) this.d;
                TLObject tLObject = (TLObject) this.c;
                db5 db5Var = (db5) this.e;
                au1Var.c(false);
                if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                    hv7Var.a().m4(tL_contacts_resolvedPeer.users, false);
                    hv7Var.a().f4(tL_contacts_resolvedPeer.chats, false);
                    long n = qi3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user = hv7Var.a().Z1(Long.valueOf(n));
                        db5Var.a(user);
                        return;
                    }
                }
                user = null;
                db5Var.a(user);
                return;
            case 13:
                c();
                return;
            case 14:
                OpusDred.lambda$whenReadyForGroupCall$0((boolean[]) this.b, (Runnable[]) this.d, (Runnable[]) this.c, (Runnable) this.e);
                return;
            case 15:
                d();
                return;
            case 16:
                e();
                return;
            case 17:
                f();
                return;
            case 18:
                g();
                return;
            case 19:
                h();
                return;
            case 20:
                i();
                return;
            case 21:
                j();
                return;
            case 22:
                k();
                return;
            case 23:
                l();
                return;
            case 24:
                m();
                return;
            case 25:
                n();
                return;
            case 26:
                o();
                return;
            case 27:
                p();
                return;
            case 28:
                q();
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                String[] strArr = (String[]) this.d;
                String str2 = (String) this.c;
                String str3 = (String) this.e;
                RectF rectF = ProfileActivity.g7;
                if (bm.G1(profileActivity.getParentActivity())) {
                    qgc.N0(profileActivity.getParentActivity(), profileActivity, strArr[0], str2, str3, new w22(profileActivity, b2), null);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ h67(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
