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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dy6(Object obj, Object obj2, boolean z, byte b) {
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
        ze zeVar = (ze) this.b;
        Activity activity = (Activity) this.d;
        RectF rectF = ProfileActivity.o7;
        try {
            File R0 = nm.R0();
            byte b = 0;
            if (R0 == null) {
                nm.h3(new ce(zeVar, b));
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
            nm.h3(new xx8((Object) zeVar, (Object) zArr, (Object) activity, (Object) file, (byte) 2));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private final void b() {
        ol9 ol9Var = (ol9) this.b;
        b25 b25Var = (b25) this.d;
        ol9Var.getClass();
        ArrayList arrayList = new ArrayList();
        dl9 dl9Var = ol9Var.d;
        int i = 0;
        if (this.c) {
            ArrayList arrayList2 = dl9Var.i;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                rpc rpcVar = (rpc) obj;
                y15 y15Var = new y15();
                int i2 = rpcVar.backdrop_id;
                y15Var.a = i2;
                y15Var.b = rpcVar.name;
                y15Var.f = rpcVar;
                Integer num = (Integer) dl9Var.p.get(Integer.valueOf(i2));
                y15Var.c = num == null ? -1 : num.intValue();
                arrayList.add(y15Var);
            }
        } else {
            ArrayList arrayList3 = dl9Var.j;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                xpc xpcVar = (xpc) obj2;
                TLRPC.Document document = xpcVar.document;
                if (document != null) {
                    y15 y15Var2 = new y15();
                    long j = document.id;
                    y15Var2.a = j;
                    y15Var2.b = xpcVar.name;
                    y15Var2.e = document;
                    Integer num2 = (Integer) dl9Var.q.get(Long.valueOf(j));
                    y15Var2.c = num2 == null ? -1 : num2.intValue();
                    arrayList.add(y15Var2);
                }
            }
        }
        b25Var.D0(arrayList);
    }

    private final void c() {
        mq9 mq9Var = (mq9) this.b;
        ut9 ut9Var = (ut9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        wt9 wt9Var = ut9Var.w;
        Iterator it = ut9Var.L.iterator();
        while (it.hasNext()) {
            qhc qhcVar = (qhc) it.next();
            xt9 m = wt9Var.m(qhcVar);
            if (m == null) {
                boolean z3 = true;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hee.h(qhcVar));
                if (spannableStringBuilder.length() <= 0 || (ju9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                    z3 = false;
                }
                hee.l(qhcVar, z2);
                if (z) {
                    if (z3) {
                        ju9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder.length() > 0) {
                    ju9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                }
                hee.d(qhcVar, spannableStringBuilder);
            } else if (m.b != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m.a.getText());
                boolean z4 = spannableStringBuilder2.length() > 0 && (ju9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) != 0;
                hee.l(m.b, z2);
                if (z) {
                    if (z4) {
                        ju9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder2.length() > 0) {
                    ju9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                }
                hee.d(m.b, spannableStringBuilder2);
                m.b(m.b);
            }
        }
        wt9Var.invalidate();
        up9 up9Var = ut9Var.I;
        if (up9Var != null && ut9Var.a != null) {
            up9Var.a();
        }
        mq9Var.R2();
    }

    private final void d() {
        ew9 ew9Var = (ew9) this.b;
        boolean z = this.c;
        ev9 ev9Var = (ev9) this.d;
        if (ew9Var.p) {
            if (!ew9Var.l0 && z != ew9Var.P && ew9Var.Y0 && ew9Var.O0 && ew9Var.M0 > 0 && ew9Var.P0 > 0) {
                ew9Var.O0 = false;
                ew9Var.d0 = SystemClock.elapsedRealtimeNanos();
                ew9Var.i0 = ew9Var.P;
            }
            ew9Var.P = z;
            Size size = z ? ew9Var.m : ew9Var.l;
            ew9Var.k = size;
            int i = z ? ew9Var.v : ew9Var.u;
            ew9Var.t = i;
            ew9Var.w = z ? ew9Var.y : ew9Var.x;
            nw9 nw9Var = ew9Var.X;
            if (nw9Var != null) {
                nw9Var.D(size, i);
            }
            ew9Var.t0 = -1L;
            ew9Var.a1 = ev9Var;
            ew9Var.s.b("GL dual input selected: input=" + (z ? 1 : 0));
        }
    }

    private final void e() {
        long cameraFlipElapsedMs;
        p77 p77Var = (p77) this.b;
        lv9 lv9Var = (lv9) this.d;
        ox9 ox9Var = (ox9) p77Var.b;
        if (ox9Var.r()) {
            return;
        }
        ix9 ix9Var = lv9Var.a;
        kx9 kx9Var = lv9Var.c;
        jx9 jx9Var = lv9Var.b;
        ox9Var.v = ix9Var;
        ox9Var.w = jx9Var;
        ox9Var.x = kx9Var;
        ox9Var.y = lv9Var.e;
        ox9Var.h0 = lv9Var.f;
        ox9Var.I();
        ox9Var.u();
        rv9 rv9Var = ox9Var.o;
        StringBuilder sb = new StringBuilder("camera configured: facing=");
        sb.append(ix9Var);
        sb.append(", mode=");
        sb.append(jx9Var);
        sb.append(", recording=");
        sb.append(lv9Var.d);
        sb.append(", fps=");
        sb.append((int) kx9Var.a);
        sb.append(", maxZoom=");
        sb.append(ox9Var.y);
        sb.append(", flash=");
        sb.append(g59.z(ox9Var.m0));
        sb.append(", switch=");
        boolean z = this.c;
        sb.append(z);
        rv9Var.b(sb.toString());
        if (z || ox9Var.D) {
            ox9Var.D = false;
            if (ox9Var.A && ox9Var.l0 == 3 && ox9Var.m0 != 1) {
                ox9Var.z = true;
                ox9Var.a();
            }
            ox9Var.A = false;
            s sVar = (s) ox9Var.d.a;
            sVar.t0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(ix9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            tg4.b(sb2.toString());
            sVar.B();
            ox9Var.v();
        }
    }

    private final void f() {
        eta etaVar = (eta) this.b;
        boolean z = this.c;
        d77 d77Var = (d77) this.d;
        gta gtaVar = etaVar.R;
        n7c j = z ? etaVar.j("logout") : null;
        if (!z) {
            gtaVar.b();
            d77Var.run();
            return;
        }
        gtaVar.g = true;
        gtaVar.d(j);
        xna xnaVar = new xna((Object) gtaVar, (Object) new boolean[1], (Object) d77Var, (byte) 8);
        if (ConnectionsManager.getInstance(gtaVar.a).getCurrentTime() < gtaVar.f || !gtaVar.k(xnaVar)) {
            xnaVar.run();
        } else {
            Utilities.d.c(xnaVar, 5000L);
        }
    }

    private final void g() {
        eta etaVar = (eta) this.b;
        String str = (String) this.d;
        etaVar.J = null;
        etaVar.d(str, this.c);
    }

    private final void h() {
        ((w7f) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void i() {
        ((a15) this.b).a(Boolean.valueOf(this.c), (String) this.d);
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
    /* JADX WARN: Type inference failed for: r1v27, types: [qzc] */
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
        TLRPC.Message message;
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
                sy6 sy6Var = (sy6) obj2;
                wl7 wl7Var = (wl7) obj;
                try {
                    if (wl7Var.b != 0) {
                        SQLiteDatabase sQLiteDatabase = sy6Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT info FROM bot_keyboard_topics WHERE uid = " + wl7Var.a + " AND tid = " + wl7Var.b, new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = sy6Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        queryFinalized = sQLiteDatabase2.queryFinalized("SELECT info FROM bot_keyboard WHERE uid = " + wl7Var.a, new Object[0]);
                    }
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        message = null;
                    } else {
                        message = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (message != null || z) {
                        nm.h3(new gw6(sy6Var, message, wl7Var));
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 1:
                ((sy6) obj2).F0((ArrayList) obj, z);
                return;
            case 2:
                gj7 gj7Var = (gj7) obj2;
                wu7 wu7Var = (wu7) obj;
                if (z) {
                    gj7Var.D4 = Math.max(0, gj7Var.D4 - 1);
                    gj7Var.E4++;
                }
                if (wu7Var != null) {
                    wu7Var.run();
                    return;
                }
                return;
            case 3:
                xl7 xl7Var = (xl7) obj2;
                vub vubVar = (vub) obj;
                try {
                    queryFinalized2 = xl7Var.b.queryFinalized("SELECT online, inviter, links FROM chat_settings_v2 WHERE uid = " + vubVar.id, new Object[0]);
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
                        vubVar.inviterId = queryFinalized2.longValue(1);
                        i2 = queryFinalized2.intValue(2);
                    } else {
                        i = -1;
                        i2 = 0;
                    }
                    queryFinalized2.dispose();
                    if (z && i == -1) {
                        return;
                    }
                    if (i >= 0 && (vubVar.flags & TLObject.FLAG_13) == 0) {
                        vubVar.online_count = i;
                    }
                    if (i2 >= 0) {
                        vubVar.invitesCount = i2;
                    }
                    SQLitePreparedStatement executeFast2 = xl7Var.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
                    try {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(vubVar.getObjectSize());
                        vubVar.serializeToStream(nativeByteBuffer);
                        executeFast2.bindLong(1, vubVar.id);
                        executeFast2.bindByteBuffer(2, nativeByteBuffer);
                        executeFast2.bindInteger(3, vubVar.pinned_msg_id);
                        executeFast2.bindInteger(4, vubVar.online_count);
                        executeFast2.bindLong(5, vubVar.inviterId);
                        executeFast2.bindInteger(6, vubVar.invitesCount);
                        executeFast2.bindInteger(7, vubVar.participants_count);
                        executeFast2.step();
                        executeFast2.dispose();
                        nativeByteBuffer.reuse();
                        if (vubVar instanceof wub) {
                            queryFinalized2 = xl7Var.b.queryFinalized("SELECT inbox_max, outbox_max FROM dialogs WHERE did = " + (-vubVar.id), new Object[0]);
                            if (!queryFinalized2.next() || queryFinalized2.intValue(0) >= vubVar.read_inbox_max_id) {
                                sQLitePreparedStatement2 = null;
                            } else {
                                int intValue = queryFinalized2.intValue(1);
                                sQLitePreparedStatement2 = xl7Var.b.executeFast("UPDATE dialogs SET unread_count = ?, inbox_max = ?, outbox_max = ? WHERE did = ?");
                                try {
                                    sQLitePreparedStatement2.bindInteger(1, vubVar.unread_count);
                                    sQLitePreparedStatement2.bindInteger(2, vubVar.read_inbox_max_id);
                                    sQLitePreparedStatement2.bindInteger(3, Math.max(intValue, vubVar.read_outbox_max_id));
                                    sQLitePreparedStatement2.bindLong(4, -vubVar.id);
                                    sQLitePreparedStatement2.step();
                                    sQLitePreparedStatement2.dispose();
                                } catch (Exception e3) {
                                    e = e3;
                                    sQLiteCursor = queryFinalized2;
                                    sQLitePreparedStatement = sQLitePreparedStatement2;
                                    try {
                                        xl7Var.p(e, true);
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
                            if ((vubVar.flags & 2048) != 0) {
                                executeFast = xl7Var.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                                try {
                                    executeFast.bindInteger(1, vubVar.folder_id);
                                    executeFast.bindLong(2, -vubVar.id);
                                    executeFast.step();
                                    executeFast.dispose();
                                    xl7Var.N.l(-vubVar.id);
                                    sQLitePreparedStatement2 = null;
                                } catch (Exception e4) {
                                    e = e4;
                                    sQLitePreparedStatement = executeFast;
                                    sQLiteCursor = null;
                                    xl7Var.p(e, true);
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
                            executeFast = xl7Var.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
                            executeFast.bindInteger(1, vubVar.ttl_period);
                            executeFast.bindLong(2, -vubVar.id);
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
                    xl7Var.p(e, true);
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
                xl7 xl7Var2 = (xl7) obj2;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj;
                try {
                    try {
                        sQLitePreparedStatement3 = xl7Var2.b.executeFast("UPDATE enc_chats SET seq_in = ?, seq_out = ?, use_count = ?, in_seq_no = ?, mtproto_seq = ? WHERE uid = ?");
                        sQLitePreparedStatement3.bindInteger(1, encryptedChat.seq_in);
                        sQLitePreparedStatement3.bindInteger(2, encryptedChat.seq_out);
                        sQLitePreparedStatement3.bindInteger(3, (encryptedChat.key_use_count_in << 16) | encryptedChat.key_use_count_out);
                        sQLitePreparedStatement3.bindInteger(4, encryptedChat.in_seq_no);
                        sQLitePreparedStatement3.bindInteger(5, encryptedChat.mtproto_seq);
                        sQLitePreparedStatement3.bindInteger(6, encryptedChat.id);
                        sQLitePreparedStatement3.step();
                        if (z && (i3 = encryptedChat.in_seq_no) != 0) {
                            long j = (int) (encryptedChat.id & 4294967295L);
                            SQLiteDatabase sQLiteDatabase3 = xl7Var2.b;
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
                    xl7Var2.p(e8, true);
                    if (sQLitePreparedStatement3 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement3.dispose();
                return;
            case 5:
                xl7 xl7Var3 = (xl7) obj2;
                xl7Var3.C1((ni7) obj, z);
                xl7Var3.i(false);
                nm.h3(new lj7(xl7Var3, (byte) 22));
                return;
            case 6:
                xl7 xl7Var4 = (xl7) obj2;
                rzc rzcVar = (rzc) obj;
                ?? r1 = rzcVar.user;
                long j2 = r1 != 0 ? r1.id : rzcVar.id;
                try {
                    if (z) {
                        try {
                            r1 = xl7Var4.b.queryFinalized("SELECT uid FROM user_settings WHERE uid = " + j2, new Object[0]);
                            try {
                                boolean next = r1.next();
                                r1.dispose();
                                break;
                            } catch (Exception e9) {
                                e = e9;
                                xl7Var4.p(e, true);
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
                    r1 = xl7Var4.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
                } catch (Throwable th10) {
                    th = th10;
                }
                try {
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(rzcVar.getObjectSize());
                    rzcVar.serializeToStream(nativeByteBuffer2);
                    r1.bindLong(1, j2);
                    r1.bindByteBuffer(2, nativeByteBuffer2);
                    r1.bindInteger(3, rzcVar.pinned_msg_id);
                    r1.step();
                    r1.dispose();
                    nativeByteBuffer2.reuse();
                    r1 = r1;
                    if ((rzcVar.flags & 2048) != 0) {
                        SQLitePreparedStatement executeFast3 = xl7Var4.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                        executeFast3.bindInteger(1, rzcVar.folder_id);
                        executeFast3.bindLong(2, j2);
                        executeFast3.step();
                        executeFast3.dispose();
                        xl7Var4.N.l(j2);
                        r1 = executeFast3;
                    }
                    if ((rzcVar.flags & TLObject.FLAG_14) != 0) {
                        r1 = xl7Var4.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
                        r1.bindInteger(1, rzcVar.ttl_period);
                        r1.bindLong(2, j2);
                        r1.step();
                        r1.dispose();
                    }
                } catch (Exception e11) {
                    e = e11;
                    sQLitePreparedStatement3 = r1;
                    r1 = 0;
                    xl7Var4.p(e, true);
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
                a88 a88Var = (a88) obj2;
                wn7 wn7Var = (wn7) obj;
                if (z) {
                    wn7Var.y(true);
                } else {
                    wn7Var.z();
                }
                a88Var.a(wn7Var);
                return;
            case 8:
                h25 h25Var = (h25) obj2;
                wn7 wn7Var2 = (wn7) obj;
                if (z) {
                    wn7Var2.y(true);
                } else {
                    wn7Var2.z();
                }
                ((a88) h25Var.b).a(wn7Var2);
                return;
            case 9:
                ((u98) obj2).E1((String) obj, z);
                return;
            case 10:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                u98 u98Var = ((l98) obj2).e;
                if (!z) {
                    u98Var.Y1(true, false);
                    if (tL_error.text.equals("PASSWORD_HASH_INVALID")) {
                        u98Var.L1(true);
                        return;
                    } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        u98Var.X1(ki6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    } else {
                        int intValue2 = Utilities.A(tL_error.text).intValue();
                        u98Var.X1(ki6.M0(R.string.AppName, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? ki6.G(intValue2, "Seconds", new Object[0]) : ki6.G(intValue2 / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                i4 = ((e) u98Var).currentAccount;
                b6f.h(i4).t();
                u98Var.R0 = (byte) 0;
                u98Var.d2();
                ViewGroup[] viewGroupArr = u98Var.d0;
                if (viewGroupArr == null || viewGroupArr[0].getVisibility() != 0) {
                    return;
                }
                u98Var.c0[0].requestFocus();
                nm.J3(u98Var.c0[0]);
                return;
            case 11:
                h64 h64Var = (h64) obj2;
                aa8 aa8Var = (aa8) obj;
                e T = LaunchActivity.T();
                if (h64Var.b) {
                    return;
                }
                if (T == null) {
                    h64Var.f();
                    return;
                } else {
                    if (!z) {
                        T.presentFragment(aa8Var);
                        return;
                    }
                    ai0 ai0Var = new ai0();
                    ai0Var.a = true;
                    T.showAsSheet(aa8Var, ai0Var);
                    return;
                }
            case 12:
                ((sh8) obj2).m0((TLObject) obj, z);
                return;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                View view = (View) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (!z) {
                    view.setVisibility(8);
                }
                photoViewer.E2();
                return;
            case 14:
                PhotoViewer photoViewer2 = (PhotoViewer) obj2;
                String str = (String) obj;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (str.equals(photoViewer2.E4.U)) {
                    photoViewer2.y4 = z ? (byte) 1 : (byte) 0;
                    photoViewer2.z4 = str;
                    return;
                }
                return;
            case 15:
                zr8 zr8Var = (zr8) obj2;
                t4f t4fVar = zr8Var.c;
                ArrayList arrayList = (ArrayList) obj;
                if (z) {
                    arrayList = zr8Var.e;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                if (t4fVar.canScrollVertically(1)) {
                    for (int i5 = 0; i5 < t4fVar.getChildCount(); i5++) {
                        if (!(t4fVar.getChildAt(i5) instanceof kp4)) {
                        }
                    }
                    return;
                }
                zr8Var.a(false);
                return;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                boolean[] zArr = (boolean[]) obj;
                RectF rectF = ProfileActivity.o7;
                if (!z || profileActivity.X4 != -1) {
                    profileActivity.C4();
                    i09 i09Var = profileActivity.d;
                    if (i09Var != null) {
                        i09Var.f();
                        return;
                    }
                    return;
                }
                mx8 mx8Var = profileActivity.d0;
                if (mx8Var != null) {
                    jx8 i6 = mx8.i(7, mx8Var.a);
                    if (i6 != null && i6.s) {
                        i6.s = false;
                        mx8Var.invalidate();
                    }
                    if (zArr[0]) {
                        mx8 mx8Var2 = profileActivity.d0;
                        mx8Var2.J = true;
                        mx8Var2.o(7, false);
                        profileActivity.d0.o(9, true);
                        mx8 mx8Var3 = profileActivity.d0;
                        if (mx8Var3.J) {
                            mx8Var3.J = false;
                            mx8Var3.d();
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
                lq9 lq9Var = (lq9) obj;
                lq9Var.f.t3(true);
                zq9.k((e) obj2, z, new wq9(lq9Var, (byte) 2));
                return;
            case 21:
                d();
                return;
            case 22:
                e();
                return;
            case 23:
                lk5 lk5Var = (lk5) obj2;
                or9 or9Var = (or9) obj;
                if (z) {
                    gj7.w1(lk5Var.a).o0(true);
                    or9Var.run();
                } else {
                    e T2 = LaunchActivity.T();
                    if (T2 == null) {
                        return;
                    } else {
                        T2.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(3)));
                    }
                }
                lk5Var.dismiss();
                return;
            case 24:
                g16 g16Var = (g16) obj;
                ((Runnable) obj2).run();
                if (z) {
                    g16Var.v();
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
                ((jg2) obj2).a(Boolean.valueOf(z), (String) obj);
                return;
        }
    }

    public /* synthetic */ dy6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
