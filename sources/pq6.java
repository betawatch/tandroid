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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pq6(Object obj, Object obj2, boolean z, byte b) {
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
            pm.h3(new mr8((Object) bfVar, (Object) zArr, (Object) activity, (Object) file, (byte) 2));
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
        zd9 zd9Var = (zd9) this.b;
        sx4 sx4Var = (sx4) this.d;
        zd9Var.getClass();
        ArrayList arrayList = new ArrayList();
        pd9 pd9Var = zd9Var.d;
        boolean n = pd9Var.n();
        HashMap hashMap = pd9Var.r;
        HashMap hashMap2 = pd9Var.q;
        boolean z2 = this.c;
        int i = 0;
        if (n) {
            if (!(z2 ? hashMap2 : hashMap).isEmpty()) {
                z = true;
                if (z2) {
                    ArrayList arrayList2 = pd9Var.j;
                    int size = arrayList2.size();
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        wwc wwcVar = (wwc) obj;
                        dsb dsbVar = wwcVar.document;
                        if (dsbVar != null) {
                            Integer num = (Integer) hashMap.get(Long.valueOf(dsbVar.id));
                            if (!z || num != null || pd9Var.o.contains(Long.valueOf(wwcVar.document.id))) {
                                px4 px4Var = new px4();
                                dsb dsbVar2 = wwcVar.document;
                                px4Var.a = dsbVar2.id;
                                px4Var.b = wwcVar.name;
                                px4Var.e = dsbVar2;
                                px4Var.c = num == null ? -1 : num.intValue();
                                arrayList.add(px4Var);
                            }
                        }
                    }
                } else {
                    ArrayList arrayList3 = pd9Var.i;
                    int size2 = arrayList3.size();
                    while (i < size2) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        qwc qwcVar = (qwc) obj2;
                        Integer num2 = (Integer) hashMap2.get(Integer.valueOf(qwcVar.backdrop_id));
                        if (!z || num2 != null || pd9Var.n.contains(Integer.valueOf(qwcVar.backdrop_id))) {
                            px4 px4Var2 = new px4();
                            px4Var2.a = qwcVar.backdrop_id;
                            px4Var2.b = qwcVar.name;
                            px4Var2.f = qwcVar;
                            px4Var2.c = num2 == null ? -1 : num2.intValue();
                            arrayList.add(px4Var2);
                        }
                    }
                }
                sx4Var.D0(arrayList);
            }
        }
        z = false;
        if (z2) {
        }
        sx4Var.D0(arrayList);
    }

    private final void c() {
        ni9 ni9Var = (ni9) this.b;
        nl9 nl9Var = (nl9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        pl9 pl9Var = nl9Var.w;
        Iterator it = nl9Var.L.iterator();
        while (it.hasNext()) {
            dlc dlcVar = (dlc) it.next();
            ql9 m = pl9Var.m(dlcVar);
            if (m == null) {
                boolean z3 = true;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(lqe.h(dlcVar));
                if (spannableStringBuilder.length() <= 0 || (gqg.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                    z3 = false;
                }
                if (dlcVar != null) {
                    dlcVar.header = z2;
                }
                if (z) {
                    if (z3) {
                        gqg.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder.length() > 0) {
                    gqg.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                }
                lqe.d(dlcVar, spannableStringBuilder);
            } else if (m.b != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m.a.getText());
                boolean z4 = spannableStringBuilder2.length() > 0 && (gqg.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) != 0;
                dlc dlcVar2 = m.b;
                if (dlcVar2 != null) {
                    dlcVar2.header = z2;
                }
                if (z) {
                    if (z4) {
                        gqg.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder2.length() > 0) {
                    gqg.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                }
                lqe.d(m.b, spannableStringBuilder2);
                m.b(m.b);
            }
        }
        pl9Var.invalidate();
        yh9 yh9Var = nl9Var.I;
        if (yh9Var != null && nl9Var.a != null) {
            yh9Var.a();
        }
        ni9Var.R2();
    }

    private final void d() {
        rn9 rn9Var = (rn9) this.b;
        boolean z = this.c;
        sm9 sm9Var = (sm9) this.d;
        if (rn9Var.p) {
            if (!rn9Var.l0 && z != rn9Var.P && rn9Var.Y0 && rn9Var.O0 && rn9Var.M0 > 0 && rn9Var.P0 > 0) {
                rn9Var.O0 = false;
                rn9Var.d0 = SystemClock.elapsedRealtimeNanos();
                rn9Var.i0 = rn9Var.P;
            }
            rn9Var.P = z;
            Size size = z ? rn9Var.m : rn9Var.l;
            rn9Var.k = size;
            int i = z ? rn9Var.v : rn9Var.u;
            rn9Var.t = i;
            rn9Var.w = z ? rn9Var.y : rn9Var.x;
            ao9 ao9Var = rn9Var.X;
            if (ao9Var != null) {
                ao9Var.D(size, i);
            }
            rn9Var.t0 = -1L;
            rn9Var.a1 = sm9Var;
            rn9Var.s.b("GL dual input selected: input=" + (z ? 1 : 0));
        }
    }

    private final void e() {
        long cameraFlipElapsedMs;
        dk8 dk8Var = (dk8) this.b;
        zm9 zm9Var = (zm9) this.d;
        bp9 bp9Var = (bp9) dk8Var.b;
        if (bp9Var.r()) {
            return;
        }
        vo9 vo9Var = zm9Var.a;
        xo9 xo9Var = zm9Var.c;
        wo9 wo9Var = zm9Var.b;
        bp9Var.v = vo9Var;
        bp9Var.w = wo9Var;
        bp9Var.x = xo9Var;
        bp9Var.y = zm9Var.e;
        bp9Var.h0 = zm9Var.f;
        bp9Var.I();
        bp9Var.u();
        fn9 fn9Var = bp9Var.o;
        StringBuilder sb = new StringBuilder("camera configured: facing=");
        sb.append(vo9Var);
        sb.append(", mode=");
        sb.append(wo9Var);
        sb.append(", recording=");
        sb.append(zm9Var.d);
        sb.append(", fps=");
        sb.append((int) xo9Var.a);
        sb.append(", maxZoom=");
        sb.append(bp9Var.y);
        sb.append(", flash=");
        sb.append(s98.y(bp9Var.m0));
        sb.append(", switch=");
        boolean z = this.c;
        sb.append(z);
        fn9Var.b(sb.toString());
        if (z || bp9Var.D) {
            bp9Var.D = false;
            if (bp9Var.A && bp9Var.l0 == 3 && bp9Var.m0 != 1) {
                bp9Var.z = true;
                bp9Var.a();
            }
            bp9Var.A = false;
            s sVar = (s) bp9Var.d.b;
            sVar.u0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(vo9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            xc4.b(sb2.toString());
            sVar.B();
            bp9Var.v();
        }
    }

    private final void f() {
        lja ljaVar = (lja) this.b;
        boolean z = this.c;
        tz6 tz6Var = (tz6) this.d;
        nja njaVar = ljaVar.R;
        q4c j = z ? ljaVar.j("logout") : null;
        if (!z) {
            njaVar.b();
            tz6Var.run();
            return;
        }
        njaVar.g = true;
        njaVar.d(j);
        y9a y9aVar = new y9a((Object) njaVar, (Object) new boolean[1], (Object) tz6Var, (byte) 10);
        if (ConnectionsManager.getInstance(njaVar.a).getCurrentTime() < njaVar.e || !njaVar.k(y9aVar)) {
            y9aVar.run();
        } else {
            Utilities.d.c(y9aVar, 5000L);
        }
    }

    private final void g() {
        lja ljaVar = (lja) this.b;
        String str = (String) this.d;
        ljaVar.J = null;
        ljaVar.d(str, this.c);
    }

    private final void h() {
        ((qjf) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void i() {
        ((rw4) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:189:0x0244, code lost:
    
        if (r0 == false) goto L296;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:266:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04e6  */
    /* JADX WARN: Type inference failed for: r1v27, types: [w8d] */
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
        a9c a9cVar;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor;
        SQLitePreparedStatement sQLitePreparedStatement;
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
                ((ut6) obj2).F0((ArrayList) obj, z);
                return;
            case 1:
                ut6 ut6Var = (ut6) obj2;
                gg7 gg7Var = (gg7) obj;
                try {
                    if (gg7Var.b != 0) {
                        SQLiteDatabase sQLiteDatabase = ut6Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT info FROM bot_keyboard_topics WHERE uid = " + gg7Var.a + " AND tid = " + gg7Var.b, new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = ut6Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        queryFinalized = sQLiteDatabase2.queryFinalized("SELECT info FROM bot_keyboard WHERE uid = " + gg7Var.a, new Object[0]);
                    }
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        a9cVar = null;
                    } else {
                        a9cVar = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (a9cVar != null || z) {
                        pm.h3(new ir6(ut6Var, a9cVar, gg7Var));
                        return;
                    }
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 2:
                rd7 rd7Var = (rd7) obj2;
                j58 j58Var = (j58) obj;
                if (z) {
                    rd7Var.D4 = Math.max(0, rd7Var.D4 - 1);
                    rd7Var.E4++;
                }
                if (j58Var != null) {
                    j58Var.run();
                    return;
                }
                return;
            case 3:
                hg7 hg7Var = (hg7) obj2;
                nlb nlbVar = (nlb) obj;
                try {
                    SQLiteCursor queryFinalized2 = hg7Var.b.queryFinalized("SELECT online, inviter, links FROM chat_settings_v2 WHERE uid = " + nlbVar.id, new Object[0]);
                    try {
                        if (queryFinalized2.next()) {
                            i = queryFinalized2.intValue(0);
                            nlbVar.inviterId = queryFinalized2.longValue(1);
                            i2 = queryFinalized2.intValue(2);
                        } else {
                            i = -1;
                            i2 = 0;
                        }
                        queryFinalized2.dispose();
                        if (z && i == -1) {
                            return;
                        }
                        if (i >= 0 && (nlbVar.flags & TLObject.FLAG_13) == 0) {
                            nlbVar.online_count = i;
                        }
                        if (i2 >= 0) {
                            nlbVar.invitesCount = i2;
                        }
                        SQLitePreparedStatement executeFast2 = hg7Var.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
                        try {
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(nlbVar.getObjectSize());
                            nlbVar.serializeToStream(nativeByteBuffer);
                            executeFast2.bindLong(1, nlbVar.id);
                            executeFast2.bindByteBuffer(2, nativeByteBuffer);
                            executeFast2.bindInteger(3, nlbVar.pinned_msg_id);
                            executeFast2.bindInteger(4, nlbVar.online_count);
                            executeFast2.bindLong(5, nlbVar.inviterId);
                            executeFast2.bindInteger(6, nlbVar.invitesCount);
                            executeFast2.bindInteger(7, nlbVar.participants_count);
                            executeFast2.step();
                            executeFast2.dispose();
                            nativeByteBuffer.reuse();
                            if (nlbVar instanceof olb) {
                                queryFinalized2 = hg7Var.b.queryFinalized("SELECT inbox_max, outbox_max FROM dialogs WHERE did = " + (-nlbVar.id), new Object[0]);
                                if (!queryFinalized2.next() || queryFinalized2.intValue(0) >= nlbVar.read_inbox_max_id) {
                                    sQLitePreparedStatement2 = null;
                                } else {
                                    int intValue = queryFinalized2.intValue(1);
                                    sQLitePreparedStatement2 = hg7Var.b.executeFast("UPDATE dialogs SET unread_count = ?, inbox_max = ?, outbox_max = ? WHERE did = ?");
                                    try {
                                        sQLitePreparedStatement2.bindInteger(1, nlbVar.unread_count);
                                        sQLitePreparedStatement2.bindInteger(2, nlbVar.read_inbox_max_id);
                                        sQLitePreparedStatement2.bindInteger(3, Math.max(intValue, nlbVar.read_outbox_max_id));
                                        sQLitePreparedStatement2.bindLong(4, -nlbVar.id);
                                        sQLitePreparedStatement2.step();
                                        sQLitePreparedStatement2.dispose();
                                    } catch (Exception e2) {
                                        e = e2;
                                        sQLiteCursor = queryFinalized2;
                                        sQLitePreparedStatement = sQLitePreparedStatement2;
                                        try {
                                            hg7Var.p(e, true);
                                            if (sQLiteCursor != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                            }
                                            if (sQLitePreparedStatement != null) {
                                                sQLitePreparedStatement.dispose();
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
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
                                if ((nlbVar.flags & 2048) != 0) {
                                    executeFast = hg7Var.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                                    try {
                                        executeFast.bindInteger(1, nlbVar.folder_id);
                                        executeFast.bindLong(2, -nlbVar.id);
                                        executeFast.step();
                                        executeFast.dispose();
                                        hg7Var.N.l(-nlbVar.id);
                                        sQLitePreparedStatement2 = null;
                                    } catch (Exception e3) {
                                        e = e3;
                                        sQLitePreparedStatement = executeFast;
                                        sQLiteCursor = null;
                                        hg7Var.p(e, true);
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        sQLitePreparedStatement = executeFast;
                                        sQLiteCursor = null;
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        throw th;
                                    }
                                }
                                executeFast = hg7Var.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
                                executeFast.bindInteger(1, nlbVar.ttl_period);
                                executeFast.bindLong(2, -nlbVar.id);
                                executeFast.step();
                                executeFast.dispose();
                                return;
                            } catch (Exception e4) {
                                e = e4;
                                sQLitePreparedStatement = sQLitePreparedStatement2;
                            } catch (Throwable th4) {
                                th = th4;
                                sQLitePreparedStatement = sQLitePreparedStatement2;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            sQLitePreparedStatement = executeFast2;
                        } catch (Throwable th5) {
                            th = th5;
                            sQLitePreparedStatement = executeFast2;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        sQLiteCursor = queryFinalized2;
                        sQLitePreparedStatement = null;
                        hg7Var.p(e, true);
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th6) {
                        th = th6;
                        sQLiteCursor = queryFinalized2;
                        sQLitePreparedStatement = null;
                        if (sQLiteCursor != null) {
                        }
                        if (sQLitePreparedStatement != null) {
                        }
                        throw th;
                    }
                } catch (Exception e7) {
                    e = e7;
                    sQLiteCursor = null;
                } catch (Throwable th7) {
                    th = th7;
                    sQLiteCursor = null;
                }
                break;
            case 4:
                hg7 hg7Var2 = (hg7) obj2;
                eub eubVar = (eub) obj;
                try {
                    try {
                        sQLitePreparedStatement3 = hg7Var2.b.executeFast("UPDATE enc_chats SET seq_in = ?, seq_out = ?, use_count = ?, in_seq_no = ?, mtproto_seq = ? WHERE uid = ?");
                        sQLitePreparedStatement3.bindInteger(1, eubVar.seq_in);
                        sQLitePreparedStatement3.bindInteger(2, eubVar.seq_out);
                        sQLitePreparedStatement3.bindInteger(3, (eubVar.key_use_count_in << 16) | eubVar.key_use_count_out);
                        sQLitePreparedStatement3.bindInteger(4, eubVar.in_seq_no);
                        sQLitePreparedStatement3.bindInteger(5, eubVar.mtproto_seq);
                        sQLitePreparedStatement3.bindInteger(6, eubVar.id);
                        sQLitePreparedStatement3.step();
                        if (z && (i3 = eubVar.in_seq_no) != 0) {
                            long j = (int) (eubVar.id & 4294967295L);
                            SQLiteDatabase sQLiteDatabase3 = hg7Var2.b;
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
                    hg7Var2.p(e8, true);
                    if (sQLitePreparedStatement3 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement3.dispose();
                return;
            case 5:
                hg7 hg7Var3 = (hg7) obj2;
                hg7Var3.D1((xc7) obj, z);
                hg7Var3.i(false);
                pm.h3(new de7(hg7Var3, (byte) 22));
                return;
            case 6:
                hg7 hg7Var4 = (hg7) obj2;
                x8d x8dVar = (x8d) obj;
                ?? r1 = x8dVar.user;
                long j2 = r1 != 0 ? r1.id : x8dVar.id;
                try {
                    if (z) {
                        try {
                            r1 = hg7Var4.b.queryFinalized("SELECT uid FROM user_settings WHERE uid = " + j2, new Object[0]);
                            try {
                                boolean next = r1.next();
                                r1.dispose();
                                break;
                            } catch (Exception e9) {
                                e = e9;
                                hg7Var4.p(e, true);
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
                    r1 = hg7Var4.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
                } catch (Throwable th10) {
                    th = th10;
                }
                try {
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(x8dVar.getObjectSize());
                    x8dVar.serializeToStream(nativeByteBuffer2);
                    r1.bindLong(1, j2);
                    r1.bindByteBuffer(2, nativeByteBuffer2);
                    r1.bindInteger(3, x8dVar.pinned_msg_id);
                    r1.step();
                    r1.dispose();
                    nativeByteBuffer2.reuse();
                    r1 = r1;
                    if ((x8dVar.flags & 2048) != 0) {
                        SQLitePreparedStatement executeFast3 = hg7Var4.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                        executeFast3.bindInteger(1, x8dVar.folder_id);
                        executeFast3.bindLong(2, j2);
                        executeFast3.step();
                        executeFast3.dispose();
                        hg7Var4.N.l(j2);
                        r1 = executeFast3;
                    }
                    if ((x8dVar.flags & TLObject.FLAG_14) != 0) {
                        r1 = hg7Var4.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
                        r1.bindInteger(1, x8dVar.ttl_period);
                        r1.bindLong(2, j2);
                        r1.step();
                        r1.dispose();
                    }
                } catch (Exception e11) {
                    e = e11;
                    sQLitePreparedStatement3 = r1;
                    r1 = 0;
                    hg7Var4.p(e, true);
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
                q28 q28Var = (q28) obj2;
                gi7 gi7Var = (gi7) obj;
                if (z) {
                    gi7Var.y(true);
                } else {
                    gi7Var.z();
                }
                q28Var.a(gi7Var);
                return;
            case 8:
                jx4 jx4Var = (jx4) obj2;
                gi7 gi7Var2 = (gi7) obj;
                if (z) {
                    gi7Var2.y(true);
                } else {
                    gi7Var2.z();
                }
                ((q28) jx4Var.b).a(gi7Var2);
                return;
            case 9:
                ((i48) obj2).E1((String) obj, z);
                return;
            case 10:
                bvb bvbVar = (bvb) obj;
                i48 i48Var = ((z38) obj2).e;
                if (!z) {
                    i48Var.Y1(true, false);
                    if (bvbVar.text.equals("PASSWORD_HASH_INVALID")) {
                        i48Var.L1(true);
                        return;
                    } else if (!bvbVar.text.startsWith("FLOOD_WAIT")) {
                        i48Var.X1(md6.M0(R.string.AppName, null), bvbVar.text);
                        return;
                    } else {
                        int intValue2 = Utilities.A(bvbVar.text).intValue();
                        i48Var.X1(md6.M0(R.string.AppName, null), md6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? md6.G(intValue2, "Seconds", new Object[0]) : md6.G(intValue2 / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                i4 = ((e) i48Var).currentAccount;
                yhf.h(i4).t();
                i48Var.R0 = (byte) 0;
                i48Var.d2();
                ViewGroup[] viewGroupArr = i48Var.d0;
                if (viewGroupArr == null || viewGroupArr[0].getVisibility() != 0) {
                    return;
                }
                i48Var.c0[0].requestFocus();
                pm.J3(i48Var.c0[0]);
                return;
            case 11:
                s24 s24Var = (s24) obj2;
                o48 o48Var = (o48) obj;
                e T = LaunchActivity.T();
                if (s24Var.b) {
                    return;
                }
                if (T == null) {
                    s24Var.f();
                    return;
                } else {
                    if (!z) {
                        T.presentFragment(o48Var);
                        return;
                    }
                    th0 th0Var = new th0();
                    th0Var.a = true;
                    T.showAsSheet(o48Var, th0Var);
                    return;
                }
            case 12:
                ((wb8) obj2).k0((TLObject) obj, z);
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
                ul8 ul8Var = (ul8) obj2;
                ogf ogfVar = ul8Var.c;
                ArrayList arrayList = (ArrayList) obj;
                if (z) {
                    arrayList = ul8Var.e;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                if (ogfVar.canScrollVertically(1)) {
                    for (int i5 = 0; i5 < ogfVar.getChildCount(); i5++) {
                        if (!(ogfVar.getChildAt(i5) instanceof fl4)) {
                        }
                    }
                    return;
                }
                ul8Var.a(false);
                return;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                boolean[] zArr = (boolean[]) obj;
                RectF rectF = ProfileActivity.o7;
                if (!z || profileActivity.X4 != -1) {
                    profileActivity.C4();
                    qt8 qt8Var = profileActivity.d;
                    if (qt8Var != null) {
                        qt8Var.f();
                        return;
                    }
                    return;
                }
                ar8 ar8Var = profileActivity.d0;
                if (ar8Var != null) {
                    xq8 i6 = ar8.i(7, ar8Var.a);
                    if (i6 != null && i6.s) {
                        i6.s = false;
                        ar8Var.invalidate();
                    }
                    if (zArr[0]) {
                        ar8 ar8Var2 = profileActivity.d0;
                        ar8Var2.J = true;
                        ar8Var2.o(7, false);
                        profileActivity.d0.o(9, true);
                        ar8 ar8Var3 = profileActivity.d0;
                        if (ar8Var3.J) {
                            ar8Var3.J = false;
                            ar8Var3.d();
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
                u76 u76Var = (u76) obj;
                ((ni9) u76Var.f).t3(true);
                k8i.k((e) obj2, z, new wi9(u76Var, (byte) 2));
                return;
            case 21:
                d();
                return;
            case 22:
                e();
                return;
            case 23:
                pf5 pf5Var = (pf5) obj2;
                hf9 hf9Var = (hf9) obj;
                if (z) {
                    rd7.w1(pf5Var.a).o0(true);
                    hf9Var.run();
                } else {
                    e T2 = LaunchActivity.T();
                    if (T2 == null) {
                        return;
                    } else {
                        T2.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(3)));
                    }
                }
                pf5Var.dismiss();
                return;
            case 24:
                uv5 uv5Var = (uv5) obj;
                ((Runnable) obj2).run();
                if (z) {
                    uv5Var.v();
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
                ((de2) obj2).a(Boolean.valueOf(z), (String) obj);
                return;
        }
    }

    public /* synthetic */ pq6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
