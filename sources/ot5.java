// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaMetadataRetriever;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.secretmedia.EncryptedFileInputStream;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ot5 implements Runnable {
    public Thread a;
    public final Object b = new Object();
    public final nt5 c;
    public boolean d;
    public final /* synthetic */ zt5 e;

    public ot5(zt5 zt5Var, nt5 nt5Var) {
        this.e = zt5Var;
        this.c = nt5Var;
    }

    public static Bitmap a(Bitmap bitmap, m4d m4dVar) {
        int i;
        if (!m4dVar.pattern || m4dVar.settings == null) {
            n4d n4dVar = m4dVar.settings;
            return (n4dVar == null || !n4dVar.blur) ? bitmap : Utilities.e(bitmap);
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        n4d n4dVar2 = m4dVar.settings;
        boolean z = true;
        if (n4dVar2.second_background_color == 0) {
            i = nm.X0(n4dVar2.background_color, false);
            canvas.drawColor(so2.p(m4dVar.settings.background_color, ex7.d4));
        } else {
            int i2 = n4dVar2.third_background_color;
            int i3 = n4dVar2.background_color;
            if (i2 == 0) {
                int p = so2.p(i3, ex7.d4);
                int p2 = so2.p(m4dVar.settings.second_background_color, ex7.d4);
                int y0 = nm.y0(p, p2);
                GradientDrawable gradientDrawable = new GradientDrawable(wf0.c(m4dVar.settings.rotation), new int[]{p, p2});
                gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                gradientDrawable.draw(canvas);
                i = y0;
            } else {
                int p3 = so2.p(i3, ex7.d4);
                int p4 = so2.p(m4dVar.settings.second_background_color, ex7.d4);
                int p5 = so2.p(m4dVar.settings.third_background_color, ex7.d4);
                int i4 = m4dVar.settings.fourth_background_color;
                int p6 = i4 == 0 ? 0 : so2.p(i4, ex7.d4);
                i = bp7.j(p3, p4, p5, p6) ? -1 : -16777216;
                bp7 bp7Var = new bp7();
                bp7Var.q(true, p3, p4, p5, p6);
                bp7Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                bp7Var.v(m4dVar.settings.intensity, bitmap);
                bp7Var.draw(canvas);
                z = false;
            }
        }
        if (z) {
            Paint paint = new Paint(2);
            paint.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            paint.setAlpha((int) ((m4dVar.settings.intensity / 100.0f) * 255.0f));
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        }
        return createBitmap;
    }

    public final void b(ic9 ic9Var, int i, int i2, boolean z, boolean z2) {
        Bitmap.Config config;
        Bitmap createBitmap;
        Canvas canvas;
        BitmapDrawable bitmapDrawable;
        if (z && z2) {
            float f = i * 1.2f;
            float f2 = i2 * 1.2f;
            config = Bitmap.Config.ARGB_8888;
            createBitmap = Bitmap.createBitmap((int) f, (int) f2, config);
            canvas = new Canvas(createBitmap);
            canvas.scale(2.0f, 2.0f, f / 2.0f, f2 / 2.0f);
        } else {
            config = Bitmap.Config.ARGB_8888;
            createBitmap = Bitmap.createBitmap(i, i2, config);
            canvas = new Canvas(createBitmap);
        }
        ic9Var.b();
        Bitmap createBitmap2 = Bitmap.createBitmap(ic9Var.b, ic9Var.c, config);
        ic9Var.E0 = z ? ic9Var.e[0] - 1 : 0;
        ic9Var.a(createBitmap2);
        ic9Var.c();
        canvas.save();
        if (!z || !z2) {
            canvas.scale(createBitmap2.getWidth() / i, createBitmap2.getHeight() / i2, i / 2.0f, i2 / 2.0f);
        }
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        if (z && z2) {
            canvas.drawBitmap(createBitmap2, (createBitmap.getWidth() - createBitmap2.getWidth()) / 2.0f, (createBitmap.getHeight() - createBitmap2.getHeight()) / 2.0f, paint);
            bitmapDrawable = new gu5(createBitmap);
        } else {
            canvas.drawBitmap(createBitmap2, 0.0f, 0.0f, paint);
            bitmapDrawable = new BitmapDrawable(createBitmap);
        }
        ic9Var.y(false);
        createBitmap2.recycle();
        c(bitmapDrawable);
    }

    public final void c(BitmapDrawable bitmapDrawable) {
        nm.h3(new va5(this, bitmapDrawable, (byte) 20));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:436|(2:438|(9:443|444|(1:679)(6:(2:448|(6:450|451|452|453|454|455)(1:677))(1:678)|(3:(14:(1:460)(1:(1:669)(2:670|671))|461|462|(6:464|(1:466)|469|470|471|472)|639|640|641|(3:649|650|(7:652|653|654|646|470|471|472))|643|(1:645)(1:(1:648))|646|470|471|472)(1:672)|(1:633)(13:476|477|478|479|480|(4:482|483|484|(7:486|(1:488)|489|490|(6:492|493|494|(1:610)(1:498)|499|500)(3:612|(1:614)|615)|(1:502)(1:609)|503))(1:626)|623|(0)|489|490|(0)(0)|(0)(0)|503)|619)(1:673)|504|(1:(1:511))(2:547|(3:549|(2:555|(4:565|(2:567|(1:563))|564|(0))(4:559|(2:561|(0))|564|(0)))|(5:(6:570|(1:572)(1:604)|573|(1:575)(1:603)|(2:598|599)|577)(1:605)|578|(3:584|585|586)|(1:596)|513)))|512|513)|456|(0)(0)|504|(0)(0)|512|513))|680|444|(0)|679|456|(0)(0)|504|(0)(0)|512|513) */
    /* JADX WARN: Can't wrap try/catch for region: R(14:921|(2:923|(12:925|926|927|(1:929)(1:951)|930|931|932|933|(2:939|(1:941))|(1:943)(1:946)|944|945))|954|926|927|(0)(0)|930|931|932|933|(4:935|937|939|(0))|(0)(0)|944|945) */
    /* JADX WARN: Can't wrap try/catch for region: R(17:(6:72|73|74|75|(1:77)(1:123)|78)|(3:80|81|(9:83|84|85|(1:117)|(3:102|(1:116)(4:105|(1:109)|110|(1:114))|115)(1:91)|92|(1:101)(1:96)|(1:98)(1:100)|99))|122|84|85|(0)|117|(0)|102|(0)|116|115|92|(1:94)|101|(0)(0)|99) */
    /* JADX WARN: Can't wrap try/catch for region: R(24:343|(1:920)(1:350)|351|(2:353|(1:918)(1:357))(1:919)|358|(15:360|(3:362|(1:364)(1:905)|365)(2:906|(3:908|(1:910)(1:912)|911)(2:913|(2:915|916)))|366|367|368|(18:370|371|372|(6:857|858|859|860|861|862)(1:374)|375|376|377|378|379|(1:381)(2:839|(1:841)(2:842|(1:844)(2:845|(1:847)(1:848))))|382|383|384|385|(1:387)(2:830|(1:832))|388|(1:829)(9:392|394|(2:792|(12:794|(4:796|797|798|(9:800|(1:802)|803|804|805|(1:814)(1:809)|810|811|(1:813)))(1:819)|816|(0)|803|804|805|(1:807)|814|810|811|(0))(3:820|(1:822)(1:824)|823))(2:(4:782|783|784|785)(1:398)|399)|400|(1:781)(1:404)|405|(1:407)|408|(1:780)(3:414|(2:415|(1:418)(1:417))|419))|420)(3:873|(11:875|876|877|(1:879)(1:899)|880|881|882|(1:884)|885|(3:887|(2:888|(1:891)(1:890))|892)(1:895)|893)(1:901)|894)|421|422|423|(3:692|693|887)(5:425|426|427|428|a16)|514|(3:517|(1:519)(1:521)|520)|(2:527|(1:529))|530|(3:(1:543)(1:546)|544|545)(3:(1:535)(1:538)|536|537))|917|916|366|367|368|(0)(0)|421|422|423|(0)(0)|514|(3:517|(0)(0)|520)|(4:523|525|527|(0))|530|(1:532)|(0)(0)|544|545) */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0205, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0206, code lost:
    
        ug4.f(r0);
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x0ad0, code lost:
    
        if (r7.contains("exif") == false) goto L664;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x0c96, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:903:0x0867, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:904:0x0868, code lost:
    
        r35 = r3;
        r22 = r6;
        r23 = r7;
        r21 = 2;
        r32 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:948:0x0d7b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:949:0x0d7f, code lost:
    
        ug4.f(r0);
        r0 = r3;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:952:0x0d7d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:953:0x0d7e, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 24, insn: 0x079e: MOVE (r8 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r24 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:1951), block:B:828:0x079e */
    /* JADX WARN: Removed duplicated region for block: B:100:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0236 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0a0f  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0aa1  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0b6a A[Catch: all -> 0x0bae, TryCatch #7 {all -> 0x0bae, blocks: (B:484:0x0b61, B:488:0x0b6a, B:489:0x0b6f, B:492:0x0b78), top: B:483:0x0b61 }] */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0b78 A[Catch: all -> 0x0bae, TRY_LEAVE, TryCatch #7 {all -> 0x0bae, blocks: (B:484:0x0b61, B:488:0x0b6a, B:489:0x0b6f, B:492:0x0b78), top: B:483:0x0b61 }] */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0ba4 A[Catch: all -> 0x0ba9, TRY_LEAVE, TryCatch #4 {all -> 0x0ba9, blocks: (B:494:0x0b7d, B:496:0x0b83, B:500:0x0b8f, B:502:0x0ba4, B:614:0x0b98), top: B:490:0x0b76 }] */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0bcd  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x0cb7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0cc2  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0cc4  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0cd9  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0cf7  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x0d03  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0d21  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0d28  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0be4 A[Catch: all -> 0x0c96, TryCatch #39 {all -> 0x0c96, blocks: (B:507:0x0bcf, B:509:0x0bd9, B:511:0x0bdf, B:547:0x0be4, B:549:0x0bea, B:553:0x0bfe, B:559:0x0c0c, B:561:0x0c12, B:563:0x0c2f, B:565:0x0c1c, B:567:0x0c22, B:570:0x0c37, B:572:0x0c44, B:573:0x0c4d), top: B:504:0x0bcb }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0c2f A[Catch: all -> 0x0c96, TryCatch #39 {all -> 0x0c96, blocks: (B:507:0x0bcf, B:509:0x0bd9, B:511:0x0bdf, B:547:0x0be4, B:549:0x0bea, B:553:0x0bfe, B:559:0x0c0c, B:561:0x0c12, B:563:0x0c2f, B:565:0x0c1c, B:567:0x0c22, B:570:0x0c37, B:572:0x0c44, B:573:0x0c4d), top: B:504:0x0bcb }] */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0bab  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0b95  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x0bc6  */
    /* JADX WARN: Removed duplicated region for block: B:692:0x0882 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:802:0x0706 A[Catch: all -> 0x0735, TryCatch #14 {all -> 0x0735, blocks: (B:798:0x06fd, B:802:0x0706, B:803:0x070b), top: B:797:0x06fd }] */
    /* JADX WARN: Removed duplicated region for block: B:813:0x0731 A[Catch: all -> 0x079d, TryCatch #47 {all -> 0x079d, blocks: (B:400:0x0756, B:404:0x0764, B:408:0x077b, B:415:0x078b, B:419:0x0794, B:780:0x0799, B:781:0x076d, B:805:0x0718, B:807:0x071e, B:811:0x072a, B:813:0x0731, B:822:0x0740, B:823:0x074f, B:824:0x074a), top: B:394:0x06a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:873:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0223 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0228 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:929:0x0d68  */
    /* JADX WARN: Removed duplicated region for block: B:935:0x0d86  */
    /* JADX WARN: Removed duplicated region for block: B:941:0x0da4  */
    /* JADX WARN: Removed duplicated region for block: B:943:0x0dac  */
    /* JADX WARN: Removed duplicated region for block: B:946:0x0db1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:951:0x0d6b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0274  */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v55 */
    /* JADX WARN: Type inference failed for: r14v56 */
    /* JADX WARN: Type inference failed for: r14v57 */
    /* JADX WARN: Type inference failed for: r2v113 */
    /* JADX WARN: Type inference failed for: r2v114 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r41v0, types: [ot5] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v19, types: [int] */
    /* JADX WARN: Type inference failed for: r5v74 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r9v27, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v31, types: [int] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v52 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        poe poeVar;
        boolean z;
        boolean z2;
        Bitmap bitmap;
        Object obj;
        byte[] bArr;
        o8a o8aVar;
        boolean z3;
        boolean z4;
        String str;
        Long l;
        boolean z5;
        boolean z6;
        boolean z7;
        String str2;
        Long l2;
        boolean z8;
        float f;
        float f2;
        float f3;
        boolean z9;
        boolean z10;
        Bitmap bitmap2;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        ?? r9;
        boolean z19;
        boolean z20;
        ?? r14;
        boolean z21;
        int i;
        ?? r5;
        boolean z22;
        float f4;
        boolean z23;
        Bitmap createScaledBitmap;
        String str3;
        Object obj2;
        Bitmap bitmap3;
        boolean z24;
        Bitmap createScaledBitmap2;
        Bitmap bitmap4;
        o8a o8aVar2;
        Bitmap bitmap5;
        o8a o8aVar3;
        boolean z25;
        int i2;
        FileInputStream fileInputStream;
        Pair O0;
        ?? intValue;
        int intValue2;
        Bitmap bitmap6;
        Rect rect;
        o8a o8aVar4;
        String str4;
        int i3;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        boolean z30;
        boolean z31;
        boolean z32;
        boolean z33;
        boolean z34;
        boolean z35;
        boolean z36;
        boolean z37;
        boolean z38;
        int i4;
        boolean z39;
        Long l3;
        String str5;
        byte[] bArr2;
        boolean z40;
        boolean z41;
        boolean z42;
        boolean z43;
        boolean z44;
        Bitmap bitmap7;
        MediaMetadataRetriever mediaMetadataRetriever;
        cm0 cm0Var;
        long j;
        int i5;
        boolean z45;
        rn rnVar;
        int i6;
        int i7;
        boolean z46;
        String str6;
        int i8;
        boolean z47;
        int i9;
        int i10;
        int i11;
        boolean z48;
        boolean z49;
        boolean z50;
        boolean z51;
        boolean z52;
        int i12;
        String str7;
        ?? r2;
        Throwable th;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        boolean z53;
        cm0 cm0Var2;
        cm0 cm0Var3;
        int i13;
        int i14;
        ic9 ic9Var;
        ic9 ic9Var2;
        byte[] bArr3;
        boolean z54;
        int i15;
        boolean z55;
        boolean z56;
        boolean z57;
        boolean z58;
        int i16;
        int i17;
        String str8;
        int i18;
        int i19;
        synchronized (this.b) {
            this.a = Thread.currentThread();
            Thread.interrupted();
            if (this.d) {
                return;
            }
            nt5 nt5Var = this.c;
            au5 au5Var = nt5Var.i;
            TLRPC.PhotoSize photoSize = au5Var.k;
            if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                Bitmap B = zt5.B("b", ((TLRPC.TL_photoStrippedSize) photoSize).bytes);
                c(B != null ? new BitmapDrawable(B) : null);
                return;
            }
            byte b = nt5Var.l;
            if (b == 5) {
                try {
                    nt5 nt5Var2 = this.c;
                    poeVar = new poe(nt5Var2.p, (at3) nt5Var2.i.i);
                } catch (Throwable th2) {
                    ug4.f(th2);
                    poeVar = null;
                }
                c(poeVar);
                return;
            }
            boolean z59 = false;
            if (b == 3 || b == 4) {
                Point point = nm.q;
                int i20 = point.x;
                int i21 = point.y;
                String str9 = nt5Var.f;
                if (str9 != null) {
                    String[] split = str9.split("_");
                    if (split.length >= 2) {
                        z = false;
                        float parseFloat = Float.parseFloat(split[0]);
                        z2 = true;
                        float parseFloat2 = Float.parseFloat(split[1]);
                        float f5 = nm.p;
                        int i22 = (int) (parseFloat2 * f5);
                        i20 = (int) (parseFloat * f5);
                        i21 = i22;
                        nt5 nt5Var3 = this.c;
                        rqb rqbVar = uqb.l(nt5Var3.p, i20, i21, nt5Var3.l != 4 ? z2 : z);
                        bitmap = rqbVar.d();
                        rqb rqbVar2 = rqbVar;
                        if (bitmap != null && !TextUtils.isEmpty(this.c.f) && this.c.f.contains("wallpaper")) {
                            obj = this.c.j;
                            if (obj instanceof m4d) {
                                bitmap = a(bitmap, (m4d) obj);
                            }
                        }
                        c(swf.a(bitmap, rqbVar2 != null ? rqbVar2.e() : null));
                        return;
                    }
                }
                z = false;
                z2 = true;
                nt5 nt5Var32 = this.c;
                rqb rqbVar3 = uqb.l(nt5Var32.p, i20, i21, nt5Var32.l != 4 ? z2 : z);
                bitmap = rqbVar3.d();
                rqb rqbVar22 = rqbVar3;
                if (bitmap != null) {
                    obj = this.c.j;
                    if (obj instanceof m4d) {
                    }
                }
                c(swf.a(bitmap, rqbVar22 != null ? rqbVar22.e() : null));
                return;
            }
            if (b == 1) {
                int min = Math.min(512, nm.M(170.6f));
                int min2 = Math.min(512, nm.M(170.6f));
                String str10 = this.c.f;
                if (str10 != null) {
                    String[] split2 = str10.split("_");
                    if (split2.length >= 2) {
                        float parseFloat3 = Float.parseFloat(split2[0]);
                        float parseFloat4 = Float.parseFloat(split2[1]);
                        int i23 = (int) (nm.p * parseFloat3);
                        int min3 = Math.min(512, i23);
                        int i24 = (int) (parseFloat4 * nm.p);
                        int min4 = Math.min(512, i24);
                        if (parseFloat3 > 90.0f || parseFloat4 > 90.0f || this.c.f.contains("nolimit")) {
                            min2 = min4;
                            z55 = false;
                            i19 = min3;
                        } else {
                            int min5 = Math.min(i23, ex7.p2);
                            min2 = Math.min(i24, ex7.p2);
                            z55 = true;
                            i19 = min5;
                        }
                        boolean z60 = (split2.length >= 3 && "pcache".equals(split2[2])) || this.c.f.contains("pcache") || !(this.c.f.contains("nolimit") || apa.o() == 2);
                        z51 = this.c.f.contains("lastframe");
                        i15 = 4;
                        z57 = this.c.f.contains("lastreactframe");
                        if (z57) {
                            z51 = true;
                        }
                        if (this.c.f.contains("firstframe")) {
                            z56 = true;
                            i16 = i19;
                            z58 = z60;
                        } else {
                            z56 = false;
                            i16 = i19;
                            z58 = z60;
                        }
                    } else {
                        i15 = 4;
                        z55 = false;
                        z56 = false;
                        z57 = false;
                        z58 = false;
                        z51 = false;
                        i16 = min;
                    }
                    if (split2.length >= 3) {
                        i17 = 3;
                        if ("nr".equals(split2[2])) {
                            i11 = 2;
                        } else if ("nrs".equals(split2[2])) {
                            i11 = 3;
                        } else if ("dice".equals(split2[2])) {
                            str8 = split2[3];
                            i11 = 2;
                            if (split2.length >= 5) {
                                if (!"c1".equals(split2[i15])) {
                                    if ("c2".equals(split2[i15])) {
                                        i10 = i16;
                                        z52 = z55;
                                        i12 = i17;
                                    } else if ("c3".equals(split2[i15])) {
                                        i10 = i16;
                                        z52 = z55;
                                        i12 = i15;
                                    } else if ("c4".equals(split2[i15])) {
                                        i10 = i16;
                                        z52 = z55;
                                        i12 = 5;
                                    } else {
                                        i18 = "c5".equals(split2[i15]) ? 6 : 12;
                                    }
                                    i9 = min2;
                                    str7 = str8;
                                    z49 = z57;
                                    r2 = i16;
                                    z48 = z56;
                                    z50 = z58;
                                }
                                z52 = z55;
                                i12 = i18;
                                i9 = min2;
                                i10 = i16;
                                str7 = str8;
                                z49 = z57;
                                r2 = i16;
                                z48 = z56;
                                z50 = z58;
                            }
                            i10 = i16;
                            z52 = z55;
                            i12 = 0;
                            i9 = min2;
                            str7 = str8;
                            z49 = z57;
                            r2 = i16;
                            z48 = z56;
                            z50 = z58;
                        }
                        str8 = null;
                        if (split2.length >= 5) {
                        }
                        i10 = i16;
                        z52 = z55;
                        i12 = 0;
                        i9 = min2;
                        str7 = str8;
                        z49 = z57;
                        r2 = i16;
                        z48 = z56;
                        z50 = z58;
                    } else {
                        i17 = 3;
                    }
                    i11 = 1;
                    str8 = null;
                    if (split2.length >= 5) {
                    }
                    i10 = i16;
                    z52 = z55;
                    i12 = 0;
                    i9 = min2;
                    str7 = str8;
                    z49 = z57;
                    r2 = i16;
                    z48 = z56;
                    z50 = z58;
                } else {
                    i9 = min2;
                    i10 = min;
                    i11 = 1;
                    z48 = false;
                    z49 = false;
                    z50 = false;
                    z51 = false;
                    z52 = false;
                    i12 = 0;
                    str7 = null;
                    r2 = min;
                }
                try {
                    if (str7 != null) {
                        ic9Var2 = "🎰".equals(str7) ? new ixa(str7, i10, i9) : new hc9(str7, i10, i9);
                        i13 = i9;
                        i14 = i10;
                    } else {
                        try {
                            randomAccessFile2 = new RandomAccessFile(this.c.p, "r");
                            try {
                                bArr3 = this.c.m == 1 ? zt5.L : zt5.K;
                                randomAccessFile2.readFully(bArr3, 0, 2);
                            } catch (Exception e) {
                                e = e;
                                ug4.g(e, false);
                                if (randomAccessFile2 != null) {
                                    try {
                                        randomAccessFile2.close();
                                    } catch (Exception e2) {
                                        ug4.f(e2);
                                    }
                                }
                                z53 = false;
                                if (!z51) {
                                }
                                z50 = false;
                                if (z50) {
                                }
                                cm0Var2 = new cm0();
                                if (z51) {
                                }
                                cm0Var2.c = true;
                                cm0Var3 = cm0Var2;
                                au5 au5Var2 = this.c.i;
                                if (au5Var2 == null) {
                                }
                                if (z53) {
                                }
                                ic9Var2 = ic9Var;
                                if (z51) {
                                }
                                b(ic9Var2, i13, i14, z51, z49);
                            }
                        } catch (Exception e3) {
                            e = e3;
                            randomAccessFile2 = null;
                        } catch (Throwable th3) {
                            th = th3;
                            randomAccessFile = null;
                            if (randomAccessFile == null) {
                                throw th;
                            }
                            try {
                                randomAccessFile.close();
                                throw th;
                            } catch (Exception e4) {
                                ug4.f(e4);
                                throw th;
                            }
                        }
                        if (bArr3[0] == 31) {
                            if (bArr3[1] == -117) {
                                z54 = true;
                                randomAccessFile2.close();
                                z53 = z54;
                                if (!z51 || z48) {
                                    z50 = false;
                                }
                                if (!z50 || z51 || z48) {
                                    cm0Var2 = new cm0();
                                    if (!z51 || z48) {
                                        cm0Var2.c = true;
                                    } else {
                                        String str11 = this.c.f;
                                        if (str11 != null && str11.contains("compress")) {
                                            cm0Var2.a = (byte) 60;
                                        }
                                        String str12 = this.c.f;
                                        if (str12 != null && str12.contains("flbk")) {
                                            cm0Var2.b = true;
                                        }
                                    }
                                    cm0Var3 = cm0Var2;
                                } else {
                                    cm0Var3 = null;
                                }
                                au5 au5Var22 = this.c.i;
                                boolean z61 = au5Var22 == null && dc7.P4(au5Var22.i);
                                if (z53) {
                                    File file = this.c.p;
                                    i13 = i9;
                                    i14 = i10;
                                    ic9Var = new ic9(file, zt5.k(file), i14, i13, cm0Var3, z52, i12, z61);
                                } else {
                                    i13 = i9;
                                    i14 = i10;
                                    ic9Var = new ic9(this.c.p, null, i14, i13, cm0Var3, z52, i12, z61);
                                }
                                ic9Var2 = ic9Var;
                            }
                        }
                        z54 = false;
                        randomAccessFile2.close();
                        z53 = z54;
                        if (!z51) {
                        }
                        z50 = false;
                        if (z50) {
                        }
                        cm0Var2 = new cm0();
                        if (z51) {
                        }
                        cm0Var2.c = true;
                        cm0Var3 = cm0Var2;
                        au5 au5Var222 = this.c.i;
                        if (au5Var222 == null) {
                        }
                        if (z53) {
                        }
                        ic9Var2 = ic9Var;
                    }
                    if (!z51 || z48) {
                        b(ic9Var2, i13, i14, z51, z49);
                    } else {
                        ic9Var2.G(i11);
                        c(ic9Var2);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    randomAccessFile = r2;
                }
            } else {
                int i25 = 4;
                if (b != 2) {
                    File file2 = nt5Var.p;
                    boolean z62 = (nt5Var.h == null && (nt5Var.r == null || file2 == null || !file2.getAbsolutePath().endsWith(".enc"))) ? false : true;
                    nt5 nt5Var4 = this.c;
                    n8a n8aVar = nt5Var4.h;
                    if (n8aVar != null) {
                        o8a o8aVar5 = n8aVar.a;
                        jpc jpcVar = n8aVar.b;
                        if (jpcVar == null || (bArr2 = jpcVar.file_hash) == null) {
                            bArr = n8aVar.f;
                            o8aVar = o8aVar5;
                        } else {
                            bArr = bArr2;
                            o8aVar = o8aVar5;
                        }
                    } else {
                        bArr = null;
                        o8aVar = null;
                    }
                    String str13 = nt5Var4.i.g;
                    if (str13 != null) {
                        if (str13.startsWith("thumb://")) {
                            int indexOf = str13.indexOf(":", 8);
                            if (indexOf >= 0) {
                                l = Long.valueOf(Long.parseLong(str13.substring(8, indexOf)));
                                str5 = str13.substring(indexOf + 1);
                            } else {
                                str5 = null;
                                l = null;
                            }
                            str = str5;
                            z6 = false;
                            z5 = false;
                        } else if (str13.startsWith("vthumb://")) {
                            int indexOf2 = str13.indexOf(":", 9);
                            if (indexOf2 >= 0) {
                                l3 = Long.valueOf(Long.parseLong(str13.substring(9, indexOf2)));
                                z39 = true;
                            } else {
                                z39 = false;
                                l3 = null;
                            }
                            l = l3;
                            z6 = z39;
                            z5 = false;
                            str = null;
                        } else if (!str13.startsWith("http")) {
                            z4 = false;
                            z3 = false;
                            str = null;
                            l = null;
                            z6 = z4;
                            z5 = z3;
                        }
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inSampleSize = 1;
                        boolean z63 = this.e.z;
                        str4 = this.c.f;
                        if (str4 == null) {
                            f = 0.0f;
                            try {
                                String[] split3 = str4.split("_");
                                if (split3.length >= 2) {
                                    try {
                                        f2 = Float.parseFloat(split3[0]) * nm.p;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        z29 = z62;
                                        str2 = str;
                                        l2 = l;
                                        z30 = 2;
                                        z11 = false;
                                        f2 = 0.0f;
                                        f3 = 0.0f;
                                        z31 = z63;
                                    }
                                    try {
                                        f3 = Float.parseFloat(split3[1]) * nm.p;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        z29 = z62;
                                        str2 = str;
                                        l2 = l;
                                        z30 = 2;
                                        z11 = false;
                                        f3 = 0.0f;
                                        z31 = z63;
                                        bitmap2 = null;
                                        z18 = z31;
                                        z17 = z30;
                                        z16 = z29;
                                        r9 = 1;
                                        ug4.g(th, !(th instanceof FileNotFoundException));
                                        r14 = z18;
                                        z20 = z17;
                                        z19 = z16;
                                        float f6 = f3;
                                        if (this.c.m != r9) {
                                        }
                                        Thread.interrupted();
                                        if (z21.a) {
                                        }
                                        if (bitmap2 != null) {
                                        }
                                        str3 = this.c.f;
                                        if (str3 == null) {
                                        }
                                        c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                        return;
                                    }
                                } else {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                }
                                try {
                                    boolean z64 = 2;
                                    try {
                                        z11 = this.c.f.contains("b2r") ? 4 : this.c.f.contains("b2") ? 3 : this.c.f.contains("b1") ? 2 : this.c.f.contains("b");
                                        try {
                                            z59 = this.c.f.contains("i");
                                            try {
                                                if (this.c.f.contains("f")) {
                                                    z63 = true;
                                                } else {
                                                    z63 = z63;
                                                    if (this.c.f.contains("F")) {
                                                        z63 = false;
                                                    }
                                                }
                                                if (f2 == 0.0f || f3 == 0.0f) {
                                                    z32 = z62;
                                                    str2 = str;
                                                    l2 = l;
                                                    z33 = z11;
                                                } else {
                                                    options.inJustDecodeBounds = true;
                                                    try {
                                                        try {
                                                            if (l == null || str != null) {
                                                                str2 = str;
                                                                l2 = l;
                                                                if (o8aVar != null) {
                                                                    RandomAccessFile randomAccessFile3 = new RandomAccessFile(file2, "r");
                                                                    int length = (int) randomAccessFile3.length();
                                                                    ThreadLocal threadLocal = zt5.I;
                                                                    byte[] bArr4 = (byte[]) threadLocal.get();
                                                                    if (bArr4 != null) {
                                                                        z36 = z62;
                                                                        try {
                                                                            z35 = z36;
                                                                            if (bArr4.length >= length) {
                                                                                z36 = z36;
                                                                                if (bArr4 == null) {
                                                                                    bArr4 = new byte[length];
                                                                                    threadLocal.set(bArr4);
                                                                                }
                                                                                randomAccessFile3.readFully(bArr4, 0, length);
                                                                                randomAccessFile3.close();
                                                                                EncryptedFileInputStream.decryptBytesWithKeyFile(bArr4, 0, length, o8aVar);
                                                                                z33 = z11;
                                                                                z37 = (bArr == null && Arrays.equals(Utilities.o((long) length, bArr4, 0), bArr)) ? false : true;
                                                                                int i26 = bArr4[0] & 255;
                                                                                int i27 = length - i26;
                                                                                z38 = z36;
                                                                                if (!z37) {
                                                                                    BitmapFactory.decodeByteArray(bArr4, i26, i27, options);
                                                                                    z38 = z36;
                                                                                }
                                                                            }
                                                                        } catch (Throwable th7) {
                                                                            th = th7;
                                                                            z31 = z63;
                                                                            z30 = z64;
                                                                            z29 = z36;
                                                                            bitmap2 = null;
                                                                            z18 = z31;
                                                                            z17 = z30;
                                                                            z16 = z29;
                                                                            r9 = 1;
                                                                            ug4.g(th, !(th instanceof FileNotFoundException));
                                                                            r14 = z18;
                                                                            z20 = z17;
                                                                            z19 = z16;
                                                                            float f62 = f3;
                                                                            if (this.c.m != r9) {
                                                                            }
                                                                            Thread.interrupted();
                                                                            if (z21.a) {
                                                                            }
                                                                            if (bitmap2 != null) {
                                                                            }
                                                                            str3 = this.c.f;
                                                                            if (str3 == null) {
                                                                            }
                                                                            c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                                                            return;
                                                                        }
                                                                    } else {
                                                                        z35 = z62;
                                                                    }
                                                                    bArr4 = null;
                                                                    z36 = z35;
                                                                    if (bArr4 == null) {
                                                                    }
                                                                    randomAccessFile3.readFully(bArr4, 0, length);
                                                                    randomAccessFile3.close();
                                                                    EncryptedFileInputStream.decryptBytesWithKeyFile(bArr4, 0, length, o8aVar);
                                                                    z33 = z11;
                                                                    if (bArr == null) {
                                                                    }
                                                                    int i262 = bArr4[0] & 255;
                                                                    int i272 = length - i262;
                                                                    z38 = z36;
                                                                    if (!z37) {
                                                                    }
                                                                } else {
                                                                    boolean z65 = z62;
                                                                    z33 = z11;
                                                                    FileInputStream encryptedFileInputStream = z65 ? new EncryptedFileInputStream(file2, this.c.r) : new FileInputStream(file2);
                                                                    BitmapFactory.decodeStream(encryptedFileInputStream, null, options);
                                                                    encryptedFileInputStream.close();
                                                                    z38 = z65;
                                                                }
                                                            } else {
                                                                if (z6) {
                                                                    try {
                                                                        str2 = str;
                                                                        l2 = l;
                                                                        MediaStore.Video.Thumbnails.getThumbnail(a.b.getContentResolver(), l2.longValue(), 1, options);
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                        str2 = str;
                                                                        l2 = l;
                                                                        z29 = z62;
                                                                        z31 = z63;
                                                                        z30 = z64;
                                                                        bitmap2 = null;
                                                                        z18 = z31;
                                                                        z17 = z30;
                                                                        z16 = z29;
                                                                        r9 = 1;
                                                                        ug4.g(th, !(th instanceof FileNotFoundException));
                                                                        r14 = z18;
                                                                        z20 = z17;
                                                                        z19 = z16;
                                                                        float f622 = f3;
                                                                        if (this.c.m != r9) {
                                                                        }
                                                                        Thread.interrupted();
                                                                        if (z21.a) {
                                                                        }
                                                                        if (bitmap2 != null) {
                                                                        }
                                                                        str3 = this.c.f;
                                                                        if (str3 == null) {
                                                                        }
                                                                        c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                                                        return;
                                                                    }
                                                                } else {
                                                                    str2 = str;
                                                                    l2 = l;
                                                                    MediaStore.Images.Thumbnails.getThumbnail(a.b.getContentResolver(), l2.longValue(), 1, options);
                                                                }
                                                                z38 = z62;
                                                                z33 = z11;
                                                            }
                                                            float f7 = options.outWidth;
                                                            float f8 = options.outHeight;
                                                            float min6 = (f2 < f3 || f7 <= f8) ? Math.min(f7 / f2, f8 / f3) : Math.max(f7 / f2, f8 / f3);
                                                            if (min6 < 1.2f) {
                                                                min6 = 1.0f;
                                                            }
                                                            options.inJustDecodeBounds = false;
                                                            if (min6 <= 1.0f || (f7 <= f2 && f8 <= f3)) {
                                                                options.inSampleSize = (int) min6;
                                                                z32 = z38;
                                                            } else {
                                                                int i28 = 1;
                                                                while (true) {
                                                                    i4 = i28 << 1;
                                                                    if ((i28 << 2) >= min6) {
                                                                        break;
                                                                    } else {
                                                                        i28 = i4;
                                                                    }
                                                                }
                                                                options.inSampleSize = i4;
                                                                z32 = z38;
                                                            }
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                        }
                                                    } catch (Throwable th10) {
                                                        th = th10;
                                                        z11 = z34;
                                                        z31 = z63;
                                                        z30 = z64;
                                                    }
                                                }
                                                z11 = z33;
                                                bitmap2 = null;
                                                z28 = z63;
                                                z27 = z64;
                                                z26 = z32;
                                            } catch (Throwable th11) {
                                                th = th11;
                                                z29 = z62;
                                                str2 = str;
                                                l2 = l;
                                                z31 = z63;
                                                z30 = z64;
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                            z14 = z62;
                                            str2 = str;
                                            l2 = l;
                                            bitmap2 = null;
                                            z15 = z64;
                                            z59 = false;
                                            z18 = z63;
                                            z17 = z15;
                                            z16 = z14;
                                            r9 = 1;
                                            ug4.g(th, !(th instanceof FileNotFoundException));
                                            r14 = z18;
                                            z20 = z17;
                                            z19 = z16;
                                            float f6222 = f3;
                                            if (this.c.m != r9) {
                                            }
                                            Thread.interrupted();
                                            if (z21.a) {
                                            }
                                            if (bitmap2 != null) {
                                            }
                                            str3 = this.c.f;
                                            if (str3 == null) {
                                            }
                                            c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                            return;
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                        z12 = z62;
                                        str2 = str;
                                        l2 = l;
                                        z13 = z64;
                                        bitmap2 = null;
                                        z10 = z13;
                                        z9 = z12;
                                        z11 = false;
                                        z15 = z10;
                                        z14 = z9;
                                        z59 = false;
                                        z18 = z63;
                                        z17 = z15;
                                        z16 = z14;
                                        r9 = 1;
                                        ug4.g(th, !(th instanceof FileNotFoundException));
                                        r14 = z18;
                                        z20 = z17;
                                        z19 = z16;
                                        float f62222 = f3;
                                        if (this.c.m != r9) {
                                        }
                                        Thread.interrupted();
                                        if (z21.a) {
                                        }
                                        if (bitmap2 != null) {
                                        }
                                        str3 = this.c.f;
                                        if (str3 == null) {
                                        }
                                        c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                        return;
                                    }
                                } catch (Throwable th14) {
                                    th = th14;
                                    z12 = z62;
                                    str2 = str;
                                    l2 = l;
                                    z13 = 2;
                                }
                            } catch (Throwable th15) {
                                th = th15;
                                z7 = z62;
                                str2 = str;
                                l2 = l;
                                z8 = 2;
                                f2 = f;
                                f3 = f2;
                                z13 = z8;
                                z12 = z7;
                                bitmap2 = null;
                                z10 = z13;
                                z9 = z12;
                                z11 = false;
                                z15 = z10;
                                z14 = z9;
                                z59 = false;
                                z18 = z63;
                                z17 = z15;
                                z16 = z14;
                                r9 = 1;
                                ug4.g(th, !(th instanceof FileNotFoundException));
                                r14 = z18;
                                z20 = z17;
                                z19 = z16;
                                float f622222 = f3;
                                if (this.c.m != r9) {
                                }
                                Thread.interrupted();
                                if (z21.a) {
                                }
                                if (bitmap2 != null) {
                                }
                                str3 = this.c.f;
                                if (str3 == null) {
                                }
                                c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                return;
                            }
                        } else {
                            z7 = z62;
                            str2 = str;
                            l2 = l;
                            z8 = 2;
                            f = 0.0f;
                            if (str2 != null) {
                                try {
                                    options.inJustDecodeBounds = true;
                                    options.inPreferredConfig = z63 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
                                    FileInputStream fileInputStream2 = new FileInputStream(file2);
                                    bitmap2 = BitmapFactory.decodeStream(fileInputStream2, null, options);
                                    try {
                                        fileInputStream2.close();
                                        int i29 = options.outWidth;
                                        int i30 = options.outHeight;
                                        options.inJustDecodeBounds = false;
                                        float min7 = (Math.min(i30, i29) / Math.max(66, Math.min(nm.f1().x, nm.f1().y))) * 6.0f;
                                        if (min7 < 1.0f) {
                                            min7 = 1.0f;
                                        }
                                        if (min7 > 1.0f) {
                                            int i31 = 1;
                                            while (true) {
                                                i3 = i31 << 1;
                                                if ((i31 << 2) > min7) {
                                                    break;
                                                } else {
                                                    i31 = i3;
                                                }
                                            }
                                            options.inSampleSize = i3;
                                        } else {
                                            options.inSampleSize = (int) min7;
                                        }
                                        f2 = 0.0f;
                                        f3 = 0.0f;
                                    } catch (Throwable th16) {
                                        th = th16;
                                        f2 = 0.0f;
                                        f3 = 0.0f;
                                        z10 = z8;
                                        z9 = z7;
                                        z11 = false;
                                        z15 = z10;
                                        z14 = z9;
                                        z59 = false;
                                        z18 = z63;
                                        z17 = z15;
                                        z16 = z14;
                                        r9 = 1;
                                        ug4.g(th, !(th instanceof FileNotFoundException));
                                        r14 = z18;
                                        z20 = z17;
                                        z19 = z16;
                                        float f6222222 = f3;
                                        if (this.c.m != r9) {
                                        }
                                        Thread.interrupted();
                                        if (z21.a) {
                                        }
                                        if (bitmap2 != null) {
                                        }
                                        str3 = this.c.f;
                                        if (str3 == null) {
                                        }
                                        c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                        return;
                                    }
                                } catch (Throwable th17) {
                                    th = th17;
                                    f2 = f;
                                    f3 = f2;
                                    z13 = z8;
                                    z12 = z7;
                                    bitmap2 = null;
                                    z10 = z13;
                                    z9 = z12;
                                    z11 = false;
                                    z15 = z10;
                                    z14 = z9;
                                    z59 = false;
                                    z18 = z63;
                                    z17 = z15;
                                    z16 = z14;
                                    r9 = 1;
                                    ug4.g(th, !(th instanceof FileNotFoundException));
                                    r14 = z18;
                                    z20 = z17;
                                    z19 = z16;
                                    float f62222222 = f3;
                                    if (this.c.m != r9) {
                                    }
                                    Thread.interrupted();
                                    if (z21.a) {
                                    }
                                    if (bitmap2 != null) {
                                    }
                                    str3 = this.c.f;
                                    if (str3 == null) {
                                    }
                                    c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                    return;
                                }
                            } else {
                                f2 = 0.0f;
                                f3 = 0.0f;
                                bitmap2 = null;
                            }
                            z11 = false;
                            z59 = false;
                            z28 = z63;
                            z27 = z8;
                            z26 = z7;
                        }
                        r9 = 1;
                        r14 = z28;
                        z20 = z27;
                        z19 = z26;
                        float f622222222 = f3;
                        if (this.c.m != r9) {
                            try {
                                SystemClock.elapsedRealtime();
                            } catch (Throwable th18) {
                                th = th18;
                                z21 = false;
                            }
                            synchronized (this.b) {
                                if (this.d) {
                                    return;
                                }
                                if (o8aVar != null) {
                                    RandomAccessFile randomAccessFile4 = new RandomAccessFile(file2, "r");
                                    int length2 = (int) randomAccessFile4.length();
                                    ThreadLocal threadLocal2 = zt5.J;
                                    byte[] bArr5 = (byte[]) threadLocal2.get();
                                    if (bArr5 == null || bArr5.length < length2) {
                                        bArr5 = null;
                                    }
                                    if (bArr5 == null) {
                                        bArr5 = new byte[length2];
                                        threadLocal2.set(bArr5);
                                    }
                                    randomAccessFile4.readFully(bArr5, 0, length2);
                                    randomAccessFile4.close();
                                    EncryptedFileInputStream.decryptBytesWithKeyFile(bArr5, 0, length2, o8aVar);
                                    z22 = z11;
                                    f4 = 20.0f;
                                    boolean z66 = bArr == null || !Arrays.equals(Utilities.o((long) length2, bArr5, 0), bArr);
                                    int i32 = bArr5[0] & 255;
                                    int i33 = length2 - i32;
                                    if (!z66) {
                                        bitmap2 = BitmapFactory.decodeByteArray(bArr5, i32, i33, options);
                                    }
                                } else {
                                    z22 = z11;
                                    f4 = 20.0f;
                                    FileInputStream encryptedFileInputStream2 = z19 ? new EncryptedFileInputStream(file2, this.c.r) : new FileInputStream(file2);
                                    bitmap2 = BitmapFactory.decodeStream(encryptedFileInputStream2, null, options);
                                    encryptedFileInputStream2.close();
                                }
                                if (bitmap2 == null) {
                                    if (file2.length() == 0 || this.c.f == null) {
                                        file2.delete();
                                    }
                                    z21 = false;
                                } else {
                                    if (this.c.f != null) {
                                        float width = bitmap2.getWidth();
                                        float height = bitmap2.getHeight();
                                        if (f2 != f && width != f2 && width > f2 + f4 && bitmap2 != (createScaledBitmap = Bitmap.createScaledBitmap(bitmap2, (int) f2, (int) (height / (width / f2)), true))) {
                                            bitmap2.recycle();
                                            bitmap2 = createScaledBitmap;
                                        }
                                    }
                                    if (z59) {
                                        z21 = Utilities.needInvert(bitmap2) != 0;
                                    } else {
                                        z21 = false;
                                    }
                                    ?? r8 = z22;
                                    try {
                                        if (r8 == 1) {
                                            if (bitmap2.getConfig() == Bitmap.Config.ARGB_8888) {
                                                Utilities.blurBitmap(bitmap2, 3);
                                            }
                                        } else if (r8 != z20) {
                                            if (r8 != 3) {
                                                z23 = 4;
                                                if (r8 == 4) {
                                                }
                                            } else {
                                                z23 = 4;
                                            }
                                            if (bitmap2.getConfig() == Bitmap.Config.ARGB_8888) {
                                                if (r8 == z23) {
                                                    Bitmap createBitmap = Bitmap.createBitmap(bitmap2.getWidth(), bitmap2.getHeight(), bitmap2.getConfig());
                                                    Canvas canvas = new Canvas(createBitmap);
                                                    canvas.save();
                                                    canvas.scale(1.2f, 1.2f, bitmap2.getWidth() / 2.0f, bitmap2.getHeight() / 2.0f);
                                                    float f9 = f;
                                                    canvas.drawBitmap(bitmap2, f9, f9, (Paint) null);
                                                    canvas.restore();
                                                    Path path = new Path();
                                                    path.addCircle(bitmap2.getWidth() / 2.0f, bitmap2.getHeight() / 2.0f, Math.min(bitmap2.getWidth(), bitmap2.getHeight()) / 2.0f, Path.Direction.CW);
                                                    canvas.clipPath(path);
                                                    canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                                                    bitmap2.recycle();
                                                    bitmap2 = createBitmap;
                                                }
                                                Utilities.blurBitmap(bitmap2, 7);
                                                Utilities.blurBitmap(bitmap2, 7);
                                                Utilities.blurBitmap(bitmap2, 7);
                                            }
                                        } else if (bitmap2.getConfig() == Bitmap.Config.ARGB_8888) {
                                            Utilities.blurBitmap(bitmap2, 1);
                                        }
                                    } catch (Throwable th19) {
                                        th = th19;
                                        ug4.g(th, !(th instanceof FileNotFoundException));
                                        i = 0;
                                        r5 = 0;
                                        Thread.interrupted();
                                        if (z21.a) {
                                        }
                                        if (bitmap2 != null) {
                                        }
                                        str3 = this.c.f;
                                        if (str3 == null) {
                                        }
                                        c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                        return;
                                    }
                                }
                                i = 0;
                                r5 = 0;
                            }
                        } else {
                            try {
                                SystemClock.elapsedRealtime();
                                try {
                                } catch (Throwable th20) {
                                    th = th20;
                                    bitmap2 = r9;
                                }
                            } catch (Throwable th21) {
                                th = th21;
                            }
                            synchronized (this.b) {
                                try {
                                    if (this.d) {
                                        return;
                                    }
                                    if (r14 == 0) {
                                        nt5 nt5Var5 = this.c;
                                        if (nt5Var5.f != null && !z11 && nt5Var5.i.g == null) {
                                            options.inPreferredConfig = Bitmap.Config.RGB_565;
                                            options.inDither = false;
                                            if (l2 == null && str2 == null) {
                                                if (!z6) {
                                                    bitmap2 = MediaStore.Images.Thumbnails.getThumbnail(a.b.getContentResolver(), l2.longValue(), 1, options);
                                                } else if (l2.longValue() == 0) {
                                                    try {
                                                        rn rnVar2 = new rn(file2, true, 0L, 0, null, null, null, 0L, 0, true);
                                                        bitmap3 = rnVar2.q(0L, true);
                                                        rnVar2.u();
                                                    } catch (Throwable th22) {
                                                        th = th22;
                                                        file2 = file2;
                                                        z21 = false;
                                                        o8aVar = null;
                                                        i25 = 0;
                                                        ug4.g(th, !(th instanceof FileNotFoundException));
                                                        i = i25;
                                                        r5 = o8aVar;
                                                        Thread.interrupted();
                                                        if (z21.a) {
                                                        }
                                                        if (bitmap2 != null) {
                                                        }
                                                        str3 = this.c.f;
                                                        if (str3 == null) {
                                                        }
                                                        c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                                        return;
                                                    }
                                                } else {
                                                    bitmap2 = MediaStore.Video.Thumbnails.getThumbnail(a.b.getContentResolver(), l2.longValue(), 1, options);
                                                }
                                                if (bitmap2 == null) {
                                                    if (bitmap2 == null) {
                                                        if (o8aVar != null) {
                                                            fileInputStream = new EncryptedFileInputStream(file2, o8aVar);
                                                        } else if (z19) {
                                                            fileInputStream = new EncryptedFileInputStream(file2, this.c.r);
                                                        } else {
                                                            try {
                                                                fileInputStream = new FileInputStream(file2);
                                                            } catch (Throwable th23) {
                                                                th = th23;
                                                                bitmap2 = bitmap2;
                                                                z21 = false;
                                                                o8aVar = null;
                                                                i25 = 0;
                                                                ug4.g(th, !(th instanceof FileNotFoundException));
                                                                i = i25;
                                                                r5 = o8aVar;
                                                                Thread.interrupted();
                                                                if (z21.a) {
                                                                }
                                                                if (bitmap2 != null) {
                                                                }
                                                                str3 = this.c.f;
                                                                if (str3 == null) {
                                                                }
                                                                c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                                                return;
                                                            }
                                                        }
                                                        nt5 nt5Var6 = this.c;
                                                        ?? r92 = nt5Var6.i.i instanceof TLRPC.TL_document;
                                                        try {
                                                        } catch (Throwable th24) {
                                                            th = th24;
                                                            o8aVar = r92;
                                                            bitmap2 = r14;
                                                        }
                                                        try {
                                                            try {
                                                                if (r92 == 0) {
                                                                    String str14 = nt5Var6.f;
                                                                    if (str14 != null) {
                                                                    }
                                                                    r14 = bitmap2;
                                                                    rect = null;
                                                                    r92 = 0;
                                                                    i25 = 0;
                                                                    bitmap4 = BitmapFactory.decodeStream(fileInputStream, rect, options);
                                                                    fileInputStream.close();
                                                                    o8aVar2 = r92;
                                                                }
                                                                if (o8aVar == null) {
                                                                    try {
                                                                        if (this.c.r == null) {
                                                                            bitmap6 = bitmap2;
                                                                            i25 = intValue2;
                                                                            fileInputStream.getChannel().position(0L);
                                                                            rect = null;
                                                                            r92 = intValue;
                                                                            r14 = bitmap6;
                                                                            bitmap4 = BitmapFactory.decodeStream(fileInputStream, rect, options);
                                                                            fileInputStream.close();
                                                                            o8aVar2 = r92;
                                                                        }
                                                                    } catch (Throwable th25) {
                                                                        th = th25;
                                                                        i25 = intValue2;
                                                                        o8aVar4 = intValue;
                                                                        o8aVar = o8aVar4;
                                                                        z21 = false;
                                                                        ug4.g(th, !(th instanceof FileNotFoundException));
                                                                        i = i25;
                                                                        r5 = o8aVar;
                                                                        Thread.interrupted();
                                                                        if (z21.a) {
                                                                        }
                                                                        if (bitmap2 != null) {
                                                                        }
                                                                        str3 = this.c.f;
                                                                        if (str3 == null) {
                                                                        }
                                                                        c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                                                        return;
                                                                    }
                                                                }
                                                                fileInputStream.close();
                                                                o8aVar2 = r92;
                                                            } catch (Throwable th26) {
                                                                th = th26;
                                                                bitmap2 = bitmap4;
                                                                o8aVar4 = r92;
                                                                o8aVar = o8aVar4;
                                                                z21 = false;
                                                                ug4.g(th, !(th instanceof FileNotFoundException));
                                                                i = i25;
                                                                r5 = o8aVar;
                                                                Thread.interrupted();
                                                                if (z21.a) {
                                                                }
                                                                if (bitmap2 != null) {
                                                                }
                                                                str3 = this.c.f;
                                                                if (str3 == null) {
                                                                }
                                                                c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                                                return;
                                                            }
                                                            intValue2 = ((Integer) O0.second).intValue();
                                                            Bitmap bitmap8 = bitmap2;
                                                            i25 = intValue2;
                                                            fileInputStream.close();
                                                            bitmap6 = bitmap8;
                                                            if (o8aVar != null) {
                                                                fileInputStream = new EncryptedFileInputStream(file2, o8aVar);
                                                                bitmap6 = bitmap8;
                                                            } else if (z19) {
                                                                fileInputStream = new EncryptedFileInputStream(file2, this.c.r);
                                                                bitmap6 = bitmap8;
                                                            }
                                                            rect = null;
                                                            r92 = intValue;
                                                            r14 = bitmap6;
                                                            bitmap4 = BitmapFactory.decodeStream(fileInputStream, rect, options);
                                                        } catch (Throwable th27) {
                                                            th = th27;
                                                            o8aVar = intValue;
                                                            bitmap2 = bitmap2;
                                                            z21 = false;
                                                            i25 = 0;
                                                            ug4.g(th, !(th instanceof FileNotFoundException));
                                                            i = i25;
                                                            r5 = o8aVar;
                                                            Thread.interrupted();
                                                            if (z21.a) {
                                                            }
                                                            if (bitmap2 != null) {
                                                            }
                                                            str3 = this.c.f;
                                                            if (str3 == null) {
                                                            }
                                                            c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                                            return;
                                                        }
                                                        O0 = nm.O0(fileInputStream);
                                                        intValue = ((Integer) O0.first).intValue();
                                                    } else {
                                                        bitmap4 = bitmap2;
                                                        o8aVar2 = null;
                                                        i25 = 0;
                                                    }
                                                    if (bitmap4 != null || (o8aVar == null && !z19)) {
                                                        bitmap5 = bitmap4;
                                                        z24 = z11;
                                                        o8aVar3 = o8aVar2;
                                                    } else {
                                                        try {
                                                            RandomAccessFile randomAccessFile5 = new RandomAccessFile(file2, "r");
                                                            bitmap5 = bitmap4;
                                                            try {
                                                                int length3 = (int) randomAccessFile5.length();
                                                                ThreadLocal threadLocal3 = zt5.I;
                                                                byte[] bArr6 = (byte[]) threadLocal3.get();
                                                                try {
                                                                    if (bArr6 != null) {
                                                                        z24 = z11;
                                                                        try {
                                                                            if (bArr6.length >= length3) {
                                                                                if (bArr6 == null) {
                                                                                    bArr6 = new byte[length3];
                                                                                    threadLocal3.set(bArr6);
                                                                                }
                                                                                randomAccessFile5.readFully(bArr6, 0, length3);
                                                                                randomAccessFile5.close();
                                                                                if (o8aVar == null) {
                                                                                    EncryptedFileInputStream.decryptBytesWithKeyFile(bArr6, 0, length3, o8aVar);
                                                                                    o8aVar = o8aVar2;
                                                                                    z25 = bArr == null || !Arrays.equals(Utilities.o((long) length3, bArr6, 0), bArr);
                                                                                    i2 = bArr6[0] & 255;
                                                                                    length3 -= i2;
                                                                                } else {
                                                                                    o8aVar = o8aVar2;
                                                                                    if (z19) {
                                                                                        EncryptedFileInputStream.decryptBytesWithKeyFile(bArr6, 0, length3, this.c.r);
                                                                                    }
                                                                                    z25 = false;
                                                                                    i2 = 0;
                                                                                }
                                                                                bitmap2 = z25 ? BitmapFactory.decodeByteArray(bArr6, i2, length3, options) : bitmap5;
                                                                                o8aVar = o8aVar;
                                                                            }
                                                                        } catch (Throwable th28) {
                                                                            th = th28;
                                                                            o8aVar = o8aVar2;
                                                                            try {
                                                                                ug4.f(th);
                                                                                o8aVar3 = o8aVar;
                                                                                bitmap2 = bitmap5;
                                                                                o8aVar = o8aVar3;
                                                                                if (bitmap2 != null) {
                                                                                }
                                                                                z21 = false;
                                                                            } catch (Throwable th29) {
                                                                                th = th29;
                                                                                bitmap2 = bitmap5;
                                                                                z21 = false;
                                                                                ug4.g(th, !(th instanceof FileNotFoundException));
                                                                                i = i25;
                                                                                r5 = o8aVar;
                                                                                Thread.interrupted();
                                                                                if (z21.a) {
                                                                                }
                                                                                if (bitmap2 != null) {
                                                                                }
                                                                                str3 = this.c.f;
                                                                                if (str3 == null) {
                                                                                }
                                                                                c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                                                                return;
                                                                            }
                                                                            i = i25;
                                                                            r5 = o8aVar;
                                                                            Thread.interrupted();
                                                                            if (z21.a) {
                                                                            }
                                                                            if (bitmap2 != null) {
                                                                            }
                                                                            str3 = this.c.f;
                                                                            if (str3 == null) {
                                                                            }
                                                                            c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                                                            return;
                                                                        }
                                                                    } else {
                                                                        z24 = z11;
                                                                    }
                                                                    if (o8aVar == null) {
                                                                    }
                                                                    bitmap2 = z25 ? BitmapFactory.decodeByteArray(bArr6, i2, length3, options) : bitmap5;
                                                                    o8aVar = o8aVar;
                                                                } catch (Throwable th30) {
                                                                    th = th30;
                                                                    ug4.f(th);
                                                                    o8aVar3 = o8aVar;
                                                                    bitmap2 = bitmap5;
                                                                    o8aVar = o8aVar3;
                                                                    if (bitmap2 != null) {
                                                                    }
                                                                    z21 = false;
                                                                    i = i25;
                                                                    r5 = o8aVar;
                                                                    Thread.interrupted();
                                                                    if (z21.a) {
                                                                    }
                                                                    if (bitmap2 != null) {
                                                                    }
                                                                    str3 = this.c.f;
                                                                    if (str3 == null) {
                                                                    }
                                                                    c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                                                    return;
                                                                }
                                                                bArr6 = null;
                                                                if (bArr6 == null) {
                                                                }
                                                                randomAccessFile5.readFully(bArr6, 0, length3);
                                                                randomAccessFile5.close();
                                                            } catch (Throwable th31) {
                                                                th = th31;
                                                                z24 = z11;
                                                                o8aVar = o8aVar2;
                                                                ug4.f(th);
                                                                o8aVar3 = o8aVar;
                                                                bitmap2 = bitmap5;
                                                                o8aVar = o8aVar3;
                                                                if (bitmap2 != null) {
                                                                }
                                                                z21 = false;
                                                                i = i25;
                                                                r5 = o8aVar;
                                                                Thread.interrupted();
                                                                if (z21.a) {
                                                                }
                                                                if (bitmap2 != null) {
                                                                }
                                                                str3 = this.c.f;
                                                                if (str3 == null) {
                                                                }
                                                                c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                                                return;
                                                            }
                                                        } catch (Throwable th32) {
                                                            th = th32;
                                                            bitmap5 = bitmap4;
                                                        }
                                                    }
                                                    bitmap2 = bitmap5;
                                                    o8aVar = o8aVar3;
                                                } else {
                                                    z24 = z11;
                                                    o8aVar = null;
                                                    i25 = 0;
                                                }
                                                if (bitmap2 != null) {
                                                    if (z5 && (file2.length() == 0 || this.c.f == null)) {
                                                        file2.delete();
                                                    }
                                                } else if (this.c.f != null) {
                                                    float width2 = bitmap2.getWidth();
                                                    float height2 = bitmap2.getHeight();
                                                    if (f2 != 0.0f && width2 != f2 && width2 > f2 + 20.0f) {
                                                        if (width2 <= height2 || f2 <= f622222222) {
                                                            float f10 = height2 / f622222222;
                                                            if (f10 > 1.0f) {
                                                                createScaledBitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width2 / f10), (int) f622222222, true);
                                                                if (bitmap2 != createScaledBitmap2) {
                                                                    bitmap2.recycle();
                                                                    bitmap2 = createScaledBitmap2;
                                                                }
                                                            }
                                                            createScaledBitmap2 = bitmap2;
                                                            if (bitmap2 != createScaledBitmap2) {
                                                            }
                                                        } else {
                                                            float f11 = width2 / f2;
                                                            if (f11 > 1.0f) {
                                                                createScaledBitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) f2, (int) (height2 / f11), true);
                                                                if (bitmap2 != createScaledBitmap2) {
                                                                }
                                                            }
                                                            createScaledBitmap2 = bitmap2;
                                                            if (bitmap2 != createScaledBitmap2) {
                                                            }
                                                        }
                                                    }
                                                    if (bitmap2 != null) {
                                                        if (z59) {
                                                            Bitmap createScaledBitmap3 = bitmap2.getWidth() * bitmap2.getHeight() > 22500 ? Bitmap.createScaledBitmap(bitmap2, 100, 100, false) : bitmap2;
                                                            boolean z67 = Utilities.needInvert(createScaledBitmap3) != 0;
                                                            if (createScaledBitmap3 != bitmap2) {
                                                                try {
                                                                    createScaledBitmap3.recycle();
                                                                } catch (Throwable th33) {
                                                                    th = th33;
                                                                    z21 = z67;
                                                                    ug4.g(th, !(th instanceof FileNotFoundException));
                                                                    i = i25;
                                                                    r5 = o8aVar;
                                                                    Thread.interrupted();
                                                                    if (z21.a) {
                                                                    }
                                                                    if (bitmap2 != null) {
                                                                    }
                                                                    str3 = this.c.f;
                                                                    if (str3 == null) {
                                                                    }
                                                                    c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                                                    return;
                                                                }
                                                            }
                                                            z21 = z67;
                                                        } else {
                                                            z21 = false;
                                                        }
                                                        if (z24 && (height2 > 100.0f || width2 > 100.0f)) {
                                                            try {
                                                                height2 = 80.0f;
                                                                bitmap2 = Bitmap.createScaledBitmap(bitmap2, 80, 80, false);
                                                                width2 = 80.0f;
                                                            } catch (Throwable th34) {
                                                                th = th34;
                                                                ug4.g(th, !(th instanceof FileNotFoundException));
                                                                i = i25;
                                                                r5 = o8aVar;
                                                                Thread.interrupted();
                                                                if (z21.a) {
                                                                }
                                                                if (bitmap2 != null) {
                                                                }
                                                                str3 = this.c.f;
                                                                if (str3 == null) {
                                                                }
                                                                c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                                                                return;
                                                            }
                                                        }
                                                        if (z24 && height2 < 100.0f && width2 < 100.0f && bitmap2.getConfig() == Bitmap.Config.ARGB_8888) {
                                                            Utilities.blurBitmap(bitmap2, 3);
                                                        }
                                                        i = i25;
                                                        r5 = o8aVar;
                                                    }
                                                }
                                                z21 = false;
                                                i = i25;
                                                r5 = o8aVar;
                                            } else {
                                                bitmap3 = bitmap2;
                                            }
                                            bitmap2 = bitmap3;
                                            if (bitmap2 == null) {
                                            }
                                            if (bitmap2 != null) {
                                            }
                                            z21 = false;
                                            i = i25;
                                            r5 = o8aVar;
                                        }
                                    }
                                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                    options.inDither = false;
                                    if (l2 == null) {
                                    }
                                    bitmap3 = bitmap2;
                                    bitmap2 = bitmap3;
                                    if (bitmap2 == null) {
                                    }
                                    if (bitmap2 != null) {
                                    }
                                    z21 = false;
                                    i = i25;
                                    r5 = o8aVar;
                                } catch (Throwable th35) {
                                    th = th35;
                                    while (true) {
                                        try {
                                            throw th;
                                        } catch (Throwable th36) {
                                            th = th36;
                                        }
                                    }
                                }
                            }
                        }
                        Thread.interrupted();
                        if (z21.a && z19) {
                            StringBuilder sb = new StringBuilder("Image Loader image is empty = ");
                            sb.append(bitmap2 != null);
                            sb.append(" ");
                            sb.append(file2);
                            ug4.d(sb.toString());
                        }
                        if (bitmap2 != null && !TextUtils.isEmpty(this.c.f) && this.c.f.contains("wallpaper")) {
                            obj2 = this.c.j;
                            if (obj2 instanceof m4d) {
                                bitmap2 = a(bitmap2, (m4d) obj2);
                            }
                        }
                        str3 = this.c.f;
                        if ((str3 == null && str3.contains("ignoreOrientation")) || (!z21 && r5 == 0 && i == 0)) {
                            c(bitmap2 != null ? new BitmapDrawable(bitmap2) : null);
                            return;
                        } else {
                            c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                            return;
                        }
                    }
                    z3 = true;
                    z4 = false;
                    str = null;
                    l = null;
                    z6 = z4;
                    z5 = z3;
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inSampleSize = 1;
                    boolean z632 = this.e.z;
                    str4 = this.c.f;
                    if (str4 == null) {
                    }
                    r9 = 1;
                    r14 = z28;
                    z20 = z27;
                    z19 = z26;
                    float f6222222222 = f3;
                    if (this.c.m != r9) {
                    }
                    Thread.interrupted();
                    if (z21.a) {
                        StringBuilder sb2 = new StringBuilder("Image Loader image is empty = ");
                        sb2.append(bitmap2 != null);
                        sb2.append(" ");
                        sb2.append(file2);
                        ug4.d(sb2.toString());
                    }
                    if (bitmap2 != null) {
                        obj2 = this.c.j;
                        if (obj2 instanceof m4d) {
                        }
                    }
                    str3 = this.c.f;
                    if (str3 == null) {
                    }
                    c(bitmap2 != null ? new hb4(bitmap2, r5, i) : null);
                    return;
                }
                long j2 = au5Var.j;
                String str15 = nt5Var.f;
                if (str15 != null) {
                    String[] split4 = str15.split("_");
                    if (split4.length >= 2) {
                        float parseFloat5 = Float.parseFloat(split4[0]);
                        float parseFloat6 = Float.parseFloat(split4[1]);
                        if (parseFloat5 <= 90.0f && parseFloat6 <= 90.0f && !this.c.f.contains("nolimit")) {
                            z40 = true;
                            i8 = 0;
                            z47 = false;
                            boolean z68 = false;
                            boolean z69 = false;
                            boolean z70 = false;
                            while (i8 < split4.length) {
                                boolean z71 = z68;
                                if ("pcache".equals(split4[i8])) {
                                    z71 = true;
                                }
                                if ("firstframe".equals(split4[i8])) {
                                    z47 = true;
                                }
                                boolean z72 = z70;
                                if ("nostream".equals(split4[i8])) {
                                    z72 = true;
                                }
                                if ("pframe".equals(split4[i8])) {
                                    z69 = true;
                                }
                                i8++;
                                z68 = z71;
                                z69 = z69;
                                z70 = z72;
                            }
                            if (z47) {
                                z70 = true;
                            }
                            z44 = z47;
                            z41 = z68;
                            z42 = z69;
                            z43 = z70;
                        }
                    }
                    z40 = false;
                    i8 = 0;
                    z47 = false;
                    boolean z682 = false;
                    boolean z692 = false;
                    boolean z702 = false;
                    while (i8 < split4.length) {
                    }
                    if (z47) {
                    }
                    z44 = z47;
                    z41 = z682;
                    z42 = z692;
                    z43 = z702;
                } else {
                    z40 = false;
                    z41 = false;
                    z42 = false;
                    z43 = false;
                    z44 = false;
                }
                if (z42) {
                    try {
                        mediaMetadataRetriever = new MediaMetadataRetriever();
                        mediaMetadataRetriever.setDataSource(this.c.p.getAbsolutePath());
                        bitmap7 = mediaMetadataRetriever.getFrameAtTime(2L);
                    } catch (Exception e5) {
                        e = e5;
                        bitmap7 = null;
                    }
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception e6) {
                        e = e6;
                        e.printStackTrace();
                        Thread.interrupted();
                        if (bitmap7 != null) {
                        }
                    }
                    Thread.interrupted();
                    if (bitmap7 != null) {
                        c(null);
                        return;
                    } else {
                        c(new BitmapDrawable(bitmap7));
                        return;
                    }
                }
                if (!z41 || z44) {
                    cm0Var = null;
                } else {
                    cm0 cm0Var4 = new cm0();
                    String str16 = this.c.f;
                    if (str16 != null && str16.contains("compress")) {
                        cm0Var4.a = (byte) 60;
                    }
                    cm0Var = cm0Var4;
                }
                if (zt5.E(this.c.f) || "g".equals(this.c.f) || "gl".equals(this.c.f)) {
                    TLRPC.Document document = this.c.i.i;
                    if (!(document instanceof TLRPC.TL_documentEncrypted) && !z41) {
                        TLRPC.Document document2 = nu8.B(document) ? this.c.i.i : null;
                        nt5 nt5Var7 = this.c;
                        if (document2 != null) {
                            j = nt5Var7.k;
                            i5 = 1;
                        } else {
                            j = nt5Var7.i.r;
                            i5 = 0;
                        }
                        int i34 = nt5Var7.n;
                        int i35 = i34 > 1 ? i34 : i5;
                        nt5 nt5Var8 = this.c;
                        rn rnVar3 = new rn(nt5Var8.p, z44, z43 ? 0L : j, nt5Var8.a ? 1 : 0, z43 ? null : document2, (document2 != null || z43) ? null : nt5Var8.i, nt5Var8.j, j2, nt5Var8.o, false, 0, 0, cm0Var, i35, !"gl".equals(nt5Var8.f));
                        z45 = z44;
                        boolean z73 = (document2 != null && "video/webm".equals(document2.mime_type)) || dc7.b5(document2) || zt5.E(this.c.f);
                        rnVar3.r0 = z73;
                        if (z73) {
                            rnVar3.b = false;
                            rnVar3.x0 = true;
                        }
                        rnVar = rnVar3;
                        if (!z45) {
                            rnVar.A(z40);
                            Thread.interrupted();
                            c(rnVar);
                            return;
                        }
                        Bitmap q = rnVar.q(0L, false);
                        Thread.interrupted();
                        rnVar.u();
                        if (q == null) {
                            c(null);
                            return;
                        } else {
                            c(new BitmapDrawable(q));
                            return;
                        }
                    }
                }
                z45 = z44;
                String str17 = this.c.f;
                if (str17 != null) {
                    String[] split5 = str17.split("_");
                    if (split5.length >= 2) {
                        float parseFloat7 = Float.parseFloat(split5[0]);
                        float parseFloat8 = Float.parseFloat(split5[1]);
                        float f12 = nm.p;
                        i7 = (int) (parseFloat8 * f12);
                        i6 = (int) (parseFloat7 * f12);
                        boolean z74 = !z45 || ((str6 = this.c.f) != null && ("d".equals(str6) || this.c.f.contains("_d")));
                        int i36 = (!z43 ? null : this.c.i.i) == null ? 1 : 0;
                        int i37 = this.c.n;
                        int i38 = i37 <= 1 ? i37 : i36;
                        nt5 nt5Var9 = this.c;
                        rnVar = new rn(nt5Var9.p, z74, 0L, nt5Var9.a ? 1 : 0, !z43 ? null : nt5Var9.i.i, null, null, j2, nt5Var9.o, false, i6, i7, cm0Var, i38, true);
                        TLRPC.Document document3 = this.c.i.i;
                        z46 = (document3 == null && "video/webm".equals(document3.mime_type)) || dc7.b5(this.c.i.i) || zt5.E(this.c.f);
                        rnVar.r0 = z46;
                        if (z46) {
                            rnVar.b = false;
                            rnVar.x0 = true;
                        }
                        if (!z45) {
                        }
                    }
                }
                i6 = 0;
                i7 = 0;
                if (z45) {
                }
                if ((!z43 ? null : this.c.i.i) == null) {
                }
                int i372 = this.c.n;
                if (i372 <= 1) {
                }
                nt5 nt5Var92 = this.c;
                rnVar = new rn(nt5Var92.p, z74, 0L, nt5Var92.a ? 1 : 0, !z43 ? null : nt5Var92.i.i, null, null, j2, nt5Var92.o, false, i6, i7, cm0Var, i38, true);
                TLRPC.Document document32 = this.c.i.i;
                if (document32 == null) {
                }
                rnVar.r0 = z46;
                if (z46) {
                }
                if (!z45) {
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            d();
            synchronized (this.b) {
                this.a = null;
            }
            Thread.interrupted();
        } catch (Throwable th) {
            synchronized (this.b) {
                this.a = null;
                Thread.interrupted();
                throw th;
            }
        }
    }
}
