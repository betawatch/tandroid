// default package

import android.app.Activity;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pv6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r12 != null) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0121 A[Catch: Exception -> 0x012a, TryCatch #2 {Exception -> 0x012a, blocks: (B:3:0x000e, B:5:0x0015, B:8:0x001e, B:10:0x002b, B:11:0x002e, B:13:0x003b, B:15:0x0043, B:17:0x0054, B:19:0x005a, B:21:0x0062, B:23:0x006a, B:58:0x010b, B:60:0x0110, B:61:0x0113, B:66:0x0121, B:68:0x0126, B:69:0x0129), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0126 A[Catch: Exception -> 0x012a, TryCatch #2 {Exception -> 0x012a, blocks: (B:3:0x000e, B:5:0x0015, B:8:0x001e, B:10:0x002b, B:11:0x002e, B:13:0x003b, B:15:0x0043, B:17:0x0054, B:19:0x005a, B:21:0x0062, B:23:0x006a, B:58:0x010b, B:60:0x0110, B:61:0x0113, B:66:0x0121, B:68:0x0126, B:69:0x0129), top: B:2:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        BufferedInputStream bufferedInputStream;
        ZipOutputStream zipOutputStream;
        bf bfVar = (bf) this.b;
        Activity activity = (Activity) this.d;
        RectF rectF = ProfileActivity.o7;
        try {
            File R0 = pm.R0();
            byte b = 0;
            if (R0 == null) {
                pm.h3(new ee(bfVar, b));
                return;
            }
            File file = new File(R0, "logs.zip");
            if (file.exists()) {
                file.delete();
            }
            ArrayList arrayList = new ArrayList();
            for (File file2 : R0.listFiles()) {
                arrayList.add(file2);
            }
            File file3 = new File(a.h(), "malformed_database/");
            if (file3.exists() && file3.isDirectory()) {
                for (File file4 : file3.listFiles()) {
                    arrayList.add(file4);
                }
            }
            boolean z = true;
            boolean[] zArr = new boolean[1];
            long currentTimeMillis = System.currentTimeMillis();
            try {
                zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
                try {
                    byte[] bArr = new byte[65536];
                    int i = 0;
                    while (i < arrayList.size()) {
                        File file5 = (File) arrayList.get(i);
                        boolean z2 = z;
                        if ((file5.getName().contains("cache4") || ((!this.c && !file5.getName().contains("_mtproto")) || currentTimeMillis - file5.lastModified() <= 86400000)) && file5.exists() && !file5.isDirectory()) {
                            bufferedInputStream = new BufferedInputStream(new FileInputStream(file5), 65536);
                            try {
                                try {
                                    zipOutputStream.putNextEntry(new ZipEntry(file5.getName()));
                                    while (true) {
                                        int read = bufferedInputStream.read(bArr, 0, 65536);
                                        if (read == -1) {
                                            break;
                                        } else {
                                            zipOutputStream.write(bArr, 0, read);
                                        }
                                    }
                                    bufferedInputStream.close();
                                } catch (Exception e) {
                                    e = e;
                                    e.printStackTrace();
                                    if (bufferedInputStream != null) {
                                        bufferedInputStream.close();
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                if (bufferedInputStream != null) {
                                    bufferedInputStream.close();
                                }
                                if (zipOutputStream != null) {
                                    zipOutputStream.close();
                                }
                                throw th;
                            }
                        }
                        i++;
                        z = z2;
                    }
                    zArr[0] = z;
                } catch (Exception e2) {
                    e = e2;
                    bufferedInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = null;
                    if (bufferedInputStream != null) {
                    }
                    if (zipOutputStream != null) {
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                bufferedInputStream = null;
                zipOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = null;
                zipOutputStream = null;
            }
            zipOutputStream.close();
            pm.h3(new pu8((Object) bfVar, (Object) zArr, (Object) activity, (Object) file, (byte) 2));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        boolean z;
        uh9 uh9Var = (uh9) this.b;
        nz4 nz4Var = (nz4) this.d;
        uh9Var.getClass();
        ArrayList arrayList = new ArrayList();
        kh9 kh9Var = uh9Var.d;
        boolean n = kh9Var.n();
        HashMap hashMap = kh9Var.r;
        HashMap hashMap2 = kh9Var.q;
        boolean z2 = this.c;
        int i = 0;
        if (n) {
            if (!(z2 ? hashMap2 : hashMap).isEmpty()) {
                z = true;
                if (z2) {
                    ArrayList arrayList2 = kh9Var.j;
                    int size = arrayList2.size();
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        zwc zwcVar = (zwc) obj;
                        TLRPC.Document document = zwcVar.document;
                        if (document != null) {
                            Integer num = (Integer) hashMap.get(Long.valueOf(document.id));
                            if (!z || num != null || kh9Var.o.contains(Long.valueOf(zwcVar.document.id))) {
                                kz4 kz4Var = new kz4();
                                TLRPC.Document document2 = zwcVar.document;
                                kz4Var.a = document2.id;
                                kz4Var.b = zwcVar.name;
                                kz4Var.e = document2;
                                kz4Var.c = num == null ? -1 : num.intValue();
                                arrayList.add(kz4Var);
                            }
                        }
                    }
                } else {
                    ArrayList arrayList3 = kh9Var.i;
                    int size2 = arrayList3.size();
                    while (i < size2) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        twc twcVar = (twc) obj2;
                        Integer num2 = (Integer) hashMap2.get(Integer.valueOf(twcVar.backdrop_id));
                        if (!z || num2 != null || kh9Var.n.contains(Integer.valueOf(twcVar.backdrop_id))) {
                            kz4 kz4Var2 = new kz4();
                            kz4Var2.a = twcVar.backdrop_id;
                            kz4Var2.b = twcVar.name;
                            kz4Var2.f = twcVar;
                            kz4Var2.c = num2 == null ? -1 : num2.intValue();
                            arrayList.add(kz4Var2);
                        }
                    }
                }
                nz4Var.C0(arrayList);
            }
        }
        z = false;
        if (z2) {
        }
        nz4Var.C0(arrayList);
    }

    private final void c() {
        om9 om9Var = (om9) this.b;
        tp9 tp9Var = (tp9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        vp9 vp9Var = tp9Var.w;
        Iterator it = tp9Var.L.iterator();
        while (it.hasNext()) {
            kmc kmcVar = (kmc) it.next();
            wp9 m = vp9Var.m(kmcVar);
            if (m == null) {
                boolean z3 = true;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gqe.h(kmcVar));
                if (spannableStringBuilder.length() <= 0 || (eq9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                    z3 = false;
                }
                gqe.l(kmcVar, z2);
                if (z) {
                    if (z3) {
                        eq9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder.length() > 0) {
                    eq9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                }
                gqe.d(kmcVar, spannableStringBuilder);
            } else if (m.b != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m.a.getText());
                boolean z4 = spannableStringBuilder2.length() > 0 && (eq9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) != 0;
                gqe.l(m.b, z2);
                if (z) {
                    if (z4) {
                        eq9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder2.length() > 0) {
                    eq9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                }
                gqe.d(m.b, spannableStringBuilder2);
                m.b(m.b);
            }
        }
        vp9Var.invalidate();
        wl9 wl9Var = tp9Var.I;
        if (wl9Var != null && tp9Var.a != null) {
            wl9Var.a();
        }
        om9Var.R2();
    }

    private final void d() {
        zr9 zr9Var = (zr9) this.b;
        boolean z = this.c;
        zq9 zq9Var = (zq9) this.d;
        if (zr9Var.p) {
            if (!zr9Var.l0 && z != zr9Var.P && zr9Var.Y0 && zr9Var.O0 && zr9Var.M0 > 0 && zr9Var.P0 > 0) {
                zr9Var.O0 = false;
                zr9Var.d0 = SystemClock.elapsedRealtimeNanos();
                zr9Var.i0 = zr9Var.P;
            }
            zr9Var.P = z;
            Size size = z ? zr9Var.m : zr9Var.l;
            zr9Var.k = size;
            int i = z ? zr9Var.v : zr9Var.u;
            zr9Var.t = i;
            zr9Var.w = z ? zr9Var.y : zr9Var.x;
            is9 is9Var = zr9Var.X;
            if (is9Var != null) {
                is9Var.D(size, i);
            }
            zr9Var.t0 = -1L;
            zr9Var.a1 = zq9Var;
            zr9Var.s.b("GL dual input selected: input=" + (z ? 1 : 0));
        }
    }

    private final void e() {
        long cameraFlipElapsedMs;
        g88 g88Var = (g88) this.b;
        gr9 gr9Var = (gr9) this.d;
        kt9 kt9Var = (kt9) g88Var.b;
        if (kt9Var.r()) {
            return;
        }
        et9 et9Var = gr9Var.a;
        gt9 gt9Var = gr9Var.c;
        ft9 ft9Var = gr9Var.b;
        kt9Var.v = et9Var;
        kt9Var.w = ft9Var;
        kt9Var.x = gt9Var;
        kt9Var.y = gr9Var.e;
        kt9Var.h0 = gr9Var.f;
        kt9Var.I();
        kt9Var.u();
        mr9 mr9Var = kt9Var.o;
        StringBuilder sb = new StringBuilder("camera configured: facing=");
        sb.append(et9Var);
        sb.append(", mode=");
        sb.append(ft9Var);
        sb.append(", recording=");
        sb.append(gr9Var.d);
        sb.append(", fps=");
        sb.append((int) gt9Var.a);
        sb.append(", maxZoom=");
        sb.append(kt9Var.y);
        sb.append(", flash=");
        sb.append(dd8.z(kt9Var.m0));
        sb.append(", switch=");
        boolean z = this.c;
        sb.append(z);
        mr9Var.b(sb.toString());
        if (z || kt9Var.D) {
            kt9Var.D = false;
            if (kt9Var.A && kt9Var.l0 == 3 && kt9Var.m0 != 1) {
                kt9Var.z = true;
                kt9Var.a();
            }
            kt9Var.A = false;
            s sVar = (s) kt9Var.d.b;
            sVar.u0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(et9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            qe4.b(sb2.toString());
            sVar.B();
            kt9Var.v();
        }
    }

    private final void f() {
        hoa hoaVar = (hoa) this.b;
        boolean z = this.c;
        a27 a27Var = (a27) this.d;
        joa joaVar = hoaVar.R;
        g6c j = z ? hoaVar.j("logout") : null;
        if (!z) {
            joaVar.b();
            a27Var.run();
            return;
        }
        joaVar.g = true;
        joaVar.d(j);
        lea leaVar = new lea((Object) joaVar, (Object) new boolean[1], (Object) a27Var, (byte) 10);
        if (ConnectionsManager.getInstance(joaVar.a).getCurrentTime() < joaVar.e || !joaVar.k(leaVar)) {
            leaVar.run();
        } else {
            Utilities.d.c(leaVar, 5000L);
        }
    }

    private final void g() {
        hoa hoaVar = (hoa) this.b;
        String str = (String) this.d;
        hoaVar.J = null;
        hoaVar.d(str, this.c);
    }

    private final void h() {
        ((rjf) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void i() {
        ((ly4) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:189:0x0242, code lost:
    
        if (r0 == false) goto L298;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:265:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04e4  */
    /* JADX WARN: Type inference failed for: r1v27, types: [s8d] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r1v31, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v37, types: [org.telegram.SQLite.SQLitePreparedStatement] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43, types: [org.telegram.SQLite.SQLitePreparedStatement] */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r1v79 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor queryFinalized;
        fac facVar;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteCursor queryFinalized2;
        int i;
        int i2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        SQLitePreparedStatement executeFast;
        int i3;
        int i4;
        byte b = this.a;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        Object obj = this.d;
        boolean z = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                cw6 cw6Var = (cw6) obj2;
                vi7 vi7Var = (vi7) obj;
                try {
                    if (vi7Var.b != 0) {
                        SQLiteDatabase sQLiteDatabase = cw6Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT info FROM bot_keyboard_topics WHERE uid = " + vi7Var.a + " AND tid = " + vi7Var.b, new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = cw6Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        queryFinalized = sQLiteDatabase2.queryFinalized("SELECT info FROM bot_keyboard WHERE uid = " + vi7Var.a, new Object[0]);
                    }
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        facVar = null;
                    } else {
                        facVar = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (facVar != null || z) {
                        pm.h3(new qt6(cw6Var, facVar, vi7Var));
                        return;
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 1:
                ((cw6) obj2).F0((ArrayList) obj, z);
                return;
            case 2:
                gg7 gg7Var = (gg7) obj2;
                y78 y78Var = (y78) obj;
                if (z) {
                    gg7Var.D4 = Math.max(0, gg7Var.D4 - 1);
                    gg7Var.E4++;
                }
                if (y78Var != null) {
                    y78Var.run();
                    return;
                }
                return;
            case 3:
                wi7 wi7Var = (wi7) obj2;
                lqb lqbVar = (lqb) obj;
                try {
                    queryFinalized2 = wi7Var.b.queryFinalized("SELECT online, inviter, links FROM chat_settings_v2 WHERE uid = " + lqbVar.id, new Object[0]);
                } catch (Exception e2) {
                    e = e2;
                    sQLiteCursor = null;
                } catch (Throwable th) {
                    th = th;
                    sQLiteCursor = null;
                }
                try {
                    if (queryFinalized2.next()) {
                        i = queryFinalized2.intValue(0);
                        lqbVar.inviterId = queryFinalized2.longValue(1);
                        i2 = queryFinalized2.intValue(2);
                    } else {
                        i = -1;
                        i2 = 0;
                    }
                    queryFinalized2.dispose();
                    if (z && i == -1) {
                        return;
                    }
                    if (i >= 0 && (lqbVar.flags & TLObject.FLAG_13) == 0) {
                        lqbVar.online_count = i;
                    }
                    if (i2 >= 0) {
                        lqbVar.invitesCount = i2;
                    }
                    SQLitePreparedStatement executeFast2 = wi7Var.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
                    try {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(lqbVar.getObjectSize());
                        lqbVar.serializeToStream(nativeByteBuffer);
                        executeFast2.bindLong(1, lqbVar.id);
                        executeFast2.bindByteBuffer(2, nativeByteBuffer);
                        executeFast2.bindInteger(3, lqbVar.pinned_msg_id);
                        executeFast2.bindInteger(4, lqbVar.online_count);
                        executeFast2.bindLong(5, lqbVar.inviterId);
                        executeFast2.bindInteger(6, lqbVar.invitesCount);
                        executeFast2.bindInteger(7, lqbVar.participants_count);
                        executeFast2.step();
                        executeFast2.dispose();
                        nativeByteBuffer.reuse();
                        if (lqbVar instanceof mqb) {
                            queryFinalized2 = wi7Var.b.queryFinalized("SELECT inbox_max, outbox_max FROM dialogs WHERE did = " + (-lqbVar.id), new Object[0]);
                            if (!queryFinalized2.next() || queryFinalized2.intValue(0) >= lqbVar.read_inbox_max_id) {
                                sQLitePreparedStatement2 = null;
                            } else {
                                int intValue = queryFinalized2.intValue(1);
                                sQLitePreparedStatement2 = wi7Var.b.executeFast("UPDATE dialogs SET unread_count = ?, inbox_max = ?, outbox_max = ? WHERE did = ?");
                                try {
                                    sQLitePreparedStatement2.bindInteger(1, lqbVar.unread_count);
                                    sQLitePreparedStatement2.bindInteger(2, lqbVar.read_inbox_max_id);
                                    sQLitePreparedStatement2.bindInteger(3, Math.max(intValue, lqbVar.read_outbox_max_id));
                                    sQLitePreparedStatement2.bindLong(4, -lqbVar.id);
                                    sQLitePreparedStatement2.step();
                                    sQLitePreparedStatement2.dispose();
                                } catch (Exception e3) {
                                    e = e3;
                                    sQLiteCursor = queryFinalized2;
                                    sQLitePreparedStatement = sQLitePreparedStatement2;
                                    try {
                                        wi7Var.p(e, true);
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        if (sQLitePreparedStatement != null) {
                                            sQLitePreparedStatement.dispose();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    sQLiteCursor = queryFinalized2;
                                    sQLitePreparedStatement = sQLitePreparedStatement2;
                                    if (sQLiteCursor != null) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    throw th;
                                }
                            }
                            queryFinalized2.dispose();
                        } else {
                            sQLitePreparedStatement2 = null;
                        }
                        try {
                            if ((lqbVar.flags & 2048) != 0) {
                                executeFast = wi7Var.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                                try {
                                    executeFast.bindInteger(1, lqbVar.folder_id);
                                    executeFast.bindLong(2, -lqbVar.id);
                                    executeFast.step();
                                    executeFast.dispose();
                                    wi7Var.N.l(-lqbVar.id);
                                    sQLitePreparedStatement2 = null;
                                } catch (Exception e4) {
                                    e = e4;
                                    sQLitePreparedStatement = executeFast;
                                    sQLiteCursor = null;
                                    wi7Var.p(e, true);
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th4) {
                                    th = th4;
                                    sQLitePreparedStatement = executeFast;
                                    sQLiteCursor = null;
                                    if (sQLiteCursor != null) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    throw th;
                                }
                            }
                            executeFast = wi7Var.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
                            executeFast.bindInteger(1, lqbVar.ttl_period);
                            executeFast.bindLong(2, -lqbVar.id);
                            executeFast.step();
                            executeFast.dispose();
                            return;
                        } catch (Exception e5) {
                            e = e5;
                            sQLitePreparedStatement = sQLitePreparedStatement2;
                        } catch (Throwable th5) {
                            th = th5;
                            sQLitePreparedStatement = sQLitePreparedStatement2;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        sQLitePreparedStatement = executeFast2;
                    } catch (Throwable th6) {
                        th = th6;
                        sQLitePreparedStatement = executeFast2;
                    }
                } catch (Exception e7) {
                    e = e7;
                    sQLiteCursor = queryFinalized2;
                    sQLitePreparedStatement = null;
                    wi7Var.p(e, true);
                    if (sQLiteCursor != null) {
                    }
                    if (sQLitePreparedStatement != null) {
                    }
                } catch (Throwable th7) {
                    th = th7;
                    sQLiteCursor = queryFinalized2;
                    sQLitePreparedStatement = null;
                    if (sQLiteCursor != null) {
                    }
                    if (sQLitePreparedStatement != null) {
                    }
                    throw th;
                }
                break;
            case 4:
                wi7 wi7Var2 = (wi7) obj2;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj;
                try {
                    try {
                        sQLitePreparedStatement3 = wi7Var2.b.executeFast("UPDATE enc_chats SET seq_in = ?, seq_out = ?, use_count = ?, in_seq_no = ?, mtproto_seq = ? WHERE uid = ?");
                        sQLitePreparedStatement3.bindInteger(1, encryptedChat.seq_in);
                        sQLitePreparedStatement3.bindInteger(2, encryptedChat.seq_out);
                        sQLitePreparedStatement3.bindInteger(3, (encryptedChat.key_use_count_in << 16) | encryptedChat.key_use_count_out);
                        sQLitePreparedStatement3.bindInteger(4, encryptedChat.in_seq_no);
                        sQLitePreparedStatement3.bindInteger(5, encryptedChat.mtproto_seq);
                        sQLitePreparedStatement3.bindInteger(6, encryptedChat.id);
                        sQLitePreparedStatement3.step();
                        if (z && (i3 = encryptedChat.in_seq_no) != 0) {
                            long j = (int) (encryptedChat.id & 4294967295L);
                            SQLiteDatabase sQLiteDatabase3 = wi7Var2.b;
                            Locale locale3 = Locale.US;
                            sQLiteDatabase3.executeFast("DELETE FROM messages_v2 WHERE mid IN (SELECT m.mid FROM messages_v2 as m LEFT JOIN messages_seq as s ON m.mid = s.mid WHERE m.uid = " + j + " AND m.date = 0 AND m.mid < 0 AND s.seq_out <= " + i3 + ") AND uid = " + j).stepThis().dispose();
                        }
                    } catch (Throwable th8) {
                        if (sQLitePreparedStatement3 != null) {
                            sQLitePreparedStatement3.dispose();
                        }
                        throw th8;
                    }
                } catch (Exception e8) {
                    wi7Var2.p(e8, true);
                    if (sQLitePreparedStatement3 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement3.dispose();
                return;
            case 5:
                wi7 wi7Var3 = (wi7) obj2;
                wi7Var3.D1((mf7) obj, z);
                wi7Var3.i(false);
                pm.h3(new sg7(wi7Var3, (byte) 22));
                return;
            case 6:
                wi7 wi7Var4 = (wi7) obj2;
                t8d t8dVar = (t8d) obj;
                ?? r1 = t8dVar.user;
                long j2 = r1 != 0 ? r1.id : t8dVar.id;
                try {
                    if (z) {
                        try {
                            r1 = wi7Var4.b.queryFinalized("SELECT uid FROM user_settings WHERE uid = " + j2, new Object[0]);
                            try {
                                boolean next = r1.next();
                                r1.dispose();
                                break;
                            } catch (Exception e9) {
                                e = e9;
                                wi7Var4.p(e, true);
                                if (sQLitePreparedStatement3 != null) {
                                    sQLitePreparedStatement3.dispose();
                                }
                                if (r1 != 0) {
                                    r1.dispose();
                                }
                                return;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            r1 = 0;
                        } catch (Throwable th9) {
                            th = th9;
                            r1 = 0;
                            if (sQLitePreparedStatement3 != null) {
                            }
                            if (r1 != 0) {
                            }
                            throw th;
                        }
                    }
                    r1 = wi7Var4.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
                } catch (Throwable th10) {
                    th = th10;
                }
                try {
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(t8dVar.getObjectSize());
                    t8dVar.serializeToStream(nativeByteBuffer2);
                    r1.bindLong(1, j2);
                    r1.bindByteBuffer(2, nativeByteBuffer2);
                    r1.bindInteger(3, t8dVar.pinned_msg_id);
                    r1.step();
                    r1.dispose();
                    nativeByteBuffer2.reuse();
                    r1 = r1;
                    if ((t8dVar.flags & 2048) != 0) {
                        SQLitePreparedStatement executeFast3 = wi7Var4.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                        executeFast3.bindInteger(1, t8dVar.folder_id);
                        executeFast3.bindLong(2, j2);
                        executeFast3.step();
                        executeFast3.dispose();
                        wi7Var4.N.l(j2);
                        r1 = executeFast3;
                    }
                    if ((t8dVar.flags & TLObject.FLAG_14) != 0) {
                        r1 = wi7Var4.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
                        r1.bindInteger(1, t8dVar.ttl_period);
                        r1.bindLong(2, j2);
                        r1.step();
                        r1.dispose();
                    }
                } catch (Exception e11) {
                    e = e11;
                    sQLitePreparedStatement3 = r1;
                    r1 = 0;
                    wi7Var4.p(e, true);
                    if (sQLitePreparedStatement3 != null) {
                    }
                    if (r1 != 0) {
                    }
                    return;
                } catch (Throwable th11) {
                    th = th11;
                    sQLitePreparedStatement3 = r1;
                    r1 = 0;
                    if (sQLitePreparedStatement3 != null) {
                        sQLitePreparedStatement3.dispose();
                    }
                    if (r1 != 0) {
                        r1.dispose();
                    }
                    throw th;
                }
                return;
            case 7:
                g58 g58Var = (g58) obj2;
                vk7 vk7Var = (vk7) obj;
                if (z) {
                    vk7Var.y(true);
                } else {
                    vk7Var.z();
                }
                g58Var.a(vk7Var);
                return;
            case 8:
                ez4 ez4Var = (ez4) obj2;
                vk7 vk7Var2 = (vk7) obj;
                if (z) {
                    vk7Var2.y(true);
                } else {
                    vk7Var2.z();
                }
                ((g58) ez4Var.b).a(vk7Var2);
                return;
            case 9:
                ((x68) obj2).E1((String) obj, z);
                return;
            case 10:
                jxb jxbVar = (jxb) obj;
                x68 x68Var = ((o68) obj2).e;
                if (!z) {
                    x68Var.Y1(true, false);
                    if (jxbVar.text.equals("PASSWORD_HASH_INVALID")) {
                        x68Var.L1(true);
                        return;
                    } else if (!jxbVar.text.startsWith("FLOOD_WAIT")) {
                        x68Var.X1(rf6.M0(R.string.AppName, null), jxbVar.text);
                        return;
                    } else {
                        int intValue2 = Utilities.A(jxbVar.text).intValue();
                        x68Var.X1(rf6.M0(R.string.AppName, null), rf6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? rf6.G(intValue2, "Seconds", new Object[0]) : rf6.G(intValue2 / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                i4 = ((e) x68Var).currentAccount;
                zhf.h(i4).t();
                x68Var.R0 = (byte) 0;
                x68Var.d2();
                ViewGroup[] viewGroupArr = x68Var.d0;
                if (viewGroupArr == null || viewGroupArr[0].getVisibility() != 0) {
                    return;
                }
                x68Var.c0[0].requestFocus();
                pm.J3(x68Var.c0[0]);
                return;
            case 11:
                k44 k44Var = (k44) obj2;
                d78 d78Var = (d78) obj;
                e T = LaunchActivity.T();
                if (k44Var.b) {
                    return;
                }
                if (T == null) {
                    k44Var.f();
                    return;
                } else {
                    if (!z) {
                        T.presentFragment(d78Var);
                        return;
                    }
                    uh0 uh0Var = new uh0();
                    uh0Var.a = true;
                    T.showAsSheet(d78Var, uh0Var);
                    return;
                }
            case 12:
                ((pe8) obj2).l0((TLObject) obj, z);
                return;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                View view = (View) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (!z) {
                    view.setVisibility(8);
                }
                photoViewer.E2();
                return;
            case 14:
                PhotoViewer photoViewer2 = (PhotoViewer) obj2;
                String str = (String) obj;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                if (str.equals(photoViewer2.E4.U)) {
                    photoViewer2.y4 = z ? (byte) 1 : (byte) 0;
                    photoViewer2.z4 = str;
                    return;
                }
                return;
            case 15:
                uo8 uo8Var = (uo8) obj2;
                pgf pgfVar = uo8Var.c;
                ArrayList arrayList = (ArrayList) obj;
                if (z) {
                    arrayList = uo8Var.e;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                if (pgfVar.canScrollVertically(1)) {
                    for (int i5 = 0; i5 < pgfVar.getChildCount(); i5++) {
                        if (!(pgfVar.getChildAt(i5) instanceof zm4)) {
                        }
                    }
                    return;
                }
                uo8Var.a(false);
                return;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                boolean[] zArr = (boolean[]) obj;
                RectF rectF = ProfileActivity.o7;
                if (!z || profileActivity.X4 != -1) {
                    profileActivity.C4();
                    ww8 ww8Var = profileActivity.d;
                    if (ww8Var != null) {
                        ww8Var.f();
                        return;
                    }
                    return;
                }
                du8 du8Var = profileActivity.d0;
                if (du8Var != null) {
                    au8 i6 = du8.i(7, du8Var.a);
                    if (i6 != null && i6.s) {
                        i6.s = false;
                        du8Var.invalidate();
                    }
                    if (zArr[0]) {
                        du8 du8Var2 = profileActivity.d0;
                        du8Var2.J = true;
                        du8Var2.o(7, false);
                        profileActivity.d0.o(9, true);
                        du8 du8Var3 = profileActivity.d0;
                        if (du8Var3.J) {
                            du8Var3.J = false;
                            du8Var3.d();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                a();
                return;
            case 18:
                b();
                return;
            case 19:
                c();
                return;
            case 20:
                nm9 nm9Var = (nm9) obj;
                nm9Var.f.t3(true);
                bn9.k((e) obj2, z, new ym9(nm9Var, (byte) 2));
                return;
            case 21:
                d();
                return;
            case 22:
                e();
                return;
            case 23:
                lh5 lh5Var = (lh5) obj2;
                cj9 cj9Var = (cj9) obj;
                if (z) {
                    gg7.w1(lh5Var.a).o0(true);
                    cj9Var.run();
                } else {
                    e T2 = LaunchActivity.T();
                    if (T2 == null) {
                        return;
                    } else {
                        T2.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.w0(3)));
                    }
                }
                lh5Var.dismiss();
                return;
            case 24:
                wx5 wx5Var = (wx5) obj;
                ((Runnable) obj2).run();
                if (z) {
                    wx5Var.v();
                    return;
                }
                return;
            case 25:
                f();
                return;
            case 26:
                g();
                return;
            case 27:
                h();
                return;
            case 28:
                i();
                return;
            default:
                ((ye2) obj2).a(Boolean.valueOf(z), (String) obj);
                return;
        }
    }

    public /* synthetic */ pv6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
