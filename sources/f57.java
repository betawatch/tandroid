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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f57(Object obj, Object obj2, boolean z, byte b) {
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
        ef efVar = (ef) this.b;
        Activity activity = (Activity) this.d;
        RectF rectF = ProfileActivity.o7;
        try {
            File R0 = cn.R0();
            byte b = 0;
            if (R0 == null) {
                cn.g3(new ge(efVar, b));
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
            cn.g3(new q69((Object) efVar, (Object) zArr, (Object) activity, (Object) file, (byte) 2));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private final void b() {
        zu9 zu9Var = (zu9) this.b;
        j65 j65Var = (j65) this.d;
        zu9Var.getClass();
        ArrayList arrayList = new ArrayList();
        pu9 pu9Var = zu9Var.d;
        int i = 0;
        if (this.c) {
            ArrayList arrayList2 = pu9Var.i;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj;
                f65 f65Var = new f65();
                int i2 = stargiftattributebackdrop.backdrop_id;
                f65Var.a = i2;
                f65Var.b = stargiftattributebackdrop.name;
                f65Var.e = stargiftattributebackdrop;
                Integer num = (Integer) pu9Var.p.get(Integer.valueOf(i2));
                f65Var.c = num == null ? -1 : num.intValue();
                arrayList.add(f65Var);
            }
        } else {
            ArrayList arrayList3 = pu9Var.j;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj2;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null) {
                    f65 f65Var2 = new f65();
                    long j = document.id;
                    f65Var2.a = j;
                    f65Var2.b = stargiftattributepattern.name;
                    f65Var2.d = document;
                    Integer num2 = (Integer) pu9Var.q.get(Long.valueOf(j));
                    f65Var2.c = num2 == null ? -1 : num2.intValue();
                    arrayList.add(f65Var2);
                }
            }
        }
        j65Var.E0(arrayList);
    }

    private final void c() {
        b0a b0aVar = (b0a) this.b;
        j3a j3aVar = (j3a) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        l3a l3aVar = j3aVar.w;
        Iterator it = j3aVar.L.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            m3a m = l3aVar.m(pagetablecell);
            if (m == null) {
                boolean z3 = true;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l3c.h(pagetablecell));
                if (spannableStringBuilder.length() <= 0 || (y3a.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                    z3 = false;
                }
                l3c.l(pagetablecell, z2);
                if (z) {
                    if (z3) {
                        y3a.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder.length() > 0) {
                    y3a.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                }
                l3c.d(pagetablecell, spannableStringBuilder);
            } else if (m.b != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m.a.getText());
                boolean z4 = spannableStringBuilder2.length() > 0 && (y3a.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) != 0;
                l3c.l(m.b, z2);
                if (z) {
                    if (z4) {
                        y3a.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder2.length() > 0) {
                    y3a.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                }
                l3c.d(m.b, spannableStringBuilder2);
                m.b(m.b);
            }
        }
        l3aVar.invalidate();
        jz9 jz9Var = j3aVar.I;
        if (jz9Var != null && j3aVar.a != null) {
            jz9Var.a();
        }
        b0aVar.Q2();
    }

    private final void d() {
        v5a v5aVar = (v5a) this.b;
        boolean z = this.c;
        t4a t4aVar = (t4a) this.d;
        if (v5aVar.p) {
            if (!v5aVar.l0 && z != v5aVar.P && v5aVar.Y0 && v5aVar.O0 && v5aVar.M0 > 0 && v5aVar.P0 > 0) {
                v5aVar.O0 = false;
                v5aVar.d0 = SystemClock.elapsedRealtimeNanos();
                v5aVar.i0 = v5aVar.P;
            }
            v5aVar.P = z;
            Size size = z ? v5aVar.m : v5aVar.l;
            v5aVar.k = size;
            int i = z ? v5aVar.v : v5aVar.u;
            v5aVar.t = i;
            v5aVar.w = z ? v5aVar.y : v5aVar.x;
            e6a e6aVar = v5aVar.X;
            if (e6aVar != null) {
                e6aVar.D(size, i);
            }
            v5aVar.t0 = -1L;
            v5aVar.a1 = t4aVar;
            v5aVar.s.b("GL dual input selected: input=" + (z ? 1 : 0));
        }
    }

    private final void e() {
        long cameraFlipElapsedMs;
        zp8 zp8Var = (zp8) this.b;
        a5a a5aVar = (a5a) this.d;
        f7a f7aVar = (f7a) zp8Var.b;
        if (f7aVar.q()) {
            return;
        }
        y6a y6aVar = a5aVar.a;
        a7a a7aVar = a5aVar.c;
        z6a z6aVar = a5aVar.b;
        f7aVar.v = y6aVar;
        f7aVar.w = z6aVar;
        f7aVar.x = a7aVar;
        f7aVar.y = a5aVar.e;
        f7aVar.h0 = a5aVar.f;
        f7aVar.G();
        f7aVar.t();
        g5a g5aVar = f7aVar.o;
        StringBuilder sb = new StringBuilder("camera configured: facing=");
        sb.append(y6aVar);
        sb.append(", mode=");
        sb.append(z6aVar);
        sb.append(", recording=");
        sb.append(a5aVar.d);
        sb.append(", fps=");
        sb.append((int) a7aVar.a);
        sb.append(", maxZoom=");
        sb.append(f7aVar.y);
        sb.append(", flash=");
        sb.append(dg9.z(f7aVar.l0));
        sb.append(", switch=");
        boolean z = this.c;
        sb.append(z);
        g5aVar.b(sb.toString());
        if (z || f7aVar.D) {
            f7aVar.D = false;
            if (f7aVar.A && f7aVar.k0 == 3 && f7aVar.l0 != 1) {
                f7aVar.z = true;
                f7aVar.a();
            }
            f7aVar.A = false;
            s sVar = (s) f7aVar.d.b;
            sVar.t0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(y6aVar);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            tk4.b(sb2.toString());
            sVar.A();
            f7aVar.u();
        }
    }

    private final void f() {
        k4b k4bVar = (k4b) this.b;
        boolean z = this.c;
        fe7 fe7Var = (fe7) this.d;
        m4b m4bVar = k4bVar.R;
        TL_account.inputSimBindDiagnosticEvent j = z ? k4bVar.j("logout") : null;
        if (!z) {
            m4bVar.b();
            fe7Var.run();
            return;
        }
        m4bVar.g = true;
        m4bVar.d(j);
        sta staVar = new sta((Object) m4bVar, (Object) new boolean[1], (Object) fe7Var, (byte) 9);
        if (ConnectionsManager.getInstance(m4bVar.a).getCurrentTime() < m4bVar.f || !m4bVar.k(staVar)) {
            staVar.run();
        } else {
            Utilities.d.c(staVar, 5000L);
        }
    }

    private final void g() {
        k4b k4bVar = (k4b) this.b;
        String str = (String) this.d;
        k4bVar.J = null;
        k4bVar.d(str, this.c);
    }

    private final void h() {
        ((dyc) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void i() {
        ((g55) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:215:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:289:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04f9  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor queryFinalized;
        TLRPC.Message message;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor queryFinalized2;
        SQLiteCursor sQLiteCursor;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement executeFast;
        SQLiteCursor sQLiteCursor2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        String str;
        int i;
        int i2;
        SQLitePreparedStatement sQLitePreparedStatement3;
        SQLitePreparedStatement executeFast2;
        int i3;
        int i4;
        byte b = this.a;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        Object obj = this.d;
        boolean z = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                x57 x57Var = (x57) obj2;
                dt7 dt7Var = (dt7) obj;
                try {
                    if (dt7Var.b != 0) {
                        SQLiteDatabase sQLiteDatabase = x57Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT info FROM bot_keyboard_topics WHERE uid = " + dt7Var.a + " AND tid = " + dt7Var.b, new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = x57Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        queryFinalized = sQLiteDatabase2.queryFinalized("SELECT info FROM bot_keyboard WHERE uid = " + dt7Var.a, new Object[0]);
                    }
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        message = null;
                    } else {
                        message = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (message != null || z) {
                        cn.g3(new i37(x57Var, message, dt7Var));
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 1:
                ((x57) obj2).F0((ArrayList) obj, z);
                return;
            case 2:
                pq7 pq7Var = (pq7) obj2;
                bj8 bj8Var = (bj8) obj;
                if (z) {
                    pq7Var.D4 = Math.max(0, pq7Var.D4 - 1);
                    pq7Var.E4++;
                }
                if (bj8Var != null) {
                    bj8Var.run();
                    return;
                }
                return;
            case 3:
                et7 et7Var = (et7) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                TLRPC.User user = userFull.user;
                long j = user != null ? user.id : userFull.id;
                if (z) {
                    try {
                        queryFinalized2 = et7Var.b.queryFinalized("SELECT uid FROM user_settings WHERE uid = " + j, new Object[0]);
                    } catch (Exception e2) {
                        e = e2;
                        sQLitePreparedStatement = null;
                        sQLiteCursor = null;
                        try {
                            et7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLitePreparedStatement = null;
                        sQLiteCursor = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                    try {
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (!next) {
                            return;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor = queryFinalized2;
                        sQLitePreparedStatement = null;
                        et7Var.p(e, true);
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor = queryFinalized2;
                        sQLitePreparedStatement = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                }
                SQLitePreparedStatement executeFast3 = et7Var.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(userFull.getObjectSize());
                    userFull.serializeToStream(nativeByteBuffer);
                    executeFast3.bindLong(1, j);
                    executeFast3.bindByteBuffer(2, nativeByteBuffer);
                    executeFast3.bindInteger(3, userFull.pinned_msg_id);
                    executeFast3.step();
                    executeFast3.dispose();
                    nativeByteBuffer.reuse();
                    if ((userFull.flags & 2048) != 0) {
                        executeFast = et7Var.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                        try {
                            executeFast.bindInteger(1, userFull.folder_id);
                            executeFast.bindLong(2, j);
                            executeFast.step();
                            executeFast.dispose();
                            et7Var.N.l(j);
                        } catch (Exception e4) {
                            e = e4;
                            sQLitePreparedStatement = executeFast;
                            sQLiteCursor = null;
                            et7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            sQLitePreparedStatement = executeFast;
                            sQLiteCursor = null;
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            throw th;
                        }
                    }
                    if ((userFull.flags & TLObject.FLAG_14) != 0) {
                        executeFast = et7Var.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
                        executeFast.bindInteger(1, userFull.ttl_period);
                        executeFast.bindLong(2, j);
                        executeFast.step();
                        executeFast.dispose();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = executeFast3;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = executeFast3;
                }
            case 4:
                et7 et7Var2 = (et7) obj2;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj;
                try {
                    SQLiteCursor queryFinalized3 = et7Var2.b.queryFinalized("SELECT online, inviter, links FROM chat_settings_v2 WHERE uid = " + chatFull.id, new Object[0]);
                    try {
                        if (queryFinalized3.next()) {
                            i = queryFinalized3.intValue(0);
                            str = "UPDATE dialogs SET ttl_period = ? WHERE did = ?";
                            chatFull.inviterId = queryFinalized3.longValue(1);
                            i2 = queryFinalized3.intValue(2);
                        } else {
                            str = "UPDATE dialogs SET ttl_period = ? WHERE did = ?";
                            i = -1;
                            i2 = 0;
                        }
                        queryFinalized3.dispose();
                        if (z && i == -1) {
                            return;
                        }
                        if (i >= 0 && (chatFull.flags & TLObject.FLAG_13) == 0) {
                            chatFull.online_count = i;
                        }
                        if (i2 >= 0) {
                            chatFull.invitesCount = i2;
                        }
                        SQLitePreparedStatement executeFast4 = et7Var2.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
                        try {
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(chatFull.getObjectSize());
                            chatFull.serializeToStream(nativeByteBuffer2);
                            executeFast4.bindLong(1, chatFull.id);
                            executeFast4.bindByteBuffer(2, nativeByteBuffer2);
                            executeFast4.bindInteger(3, chatFull.pinned_msg_id);
                            executeFast4.bindInteger(4, chatFull.online_count);
                            executeFast4.bindLong(5, chatFull.inviterId);
                            executeFast4.bindInteger(6, chatFull.invitesCount);
                            executeFast4.bindInteger(7, chatFull.participants_count);
                            executeFast4.step();
                            executeFast4.dispose();
                            nativeByteBuffer2.reuse();
                            if (chatFull instanceof TLRPC.TL_channelFull) {
                                SQLiteCursor queryFinalized4 = et7Var2.b.queryFinalized("SELECT inbox_max, outbox_max FROM dialogs WHERE did = " + (-chatFull.id), new Object[0]);
                                try {
                                    if (!queryFinalized4.next() || queryFinalized4.intValue(0) >= chatFull.read_inbox_max_id) {
                                        sQLitePreparedStatement3 = null;
                                    } else {
                                        int intValue = queryFinalized4.intValue(1);
                                        sQLitePreparedStatement3 = et7Var2.b.executeFast("UPDATE dialogs SET unread_count = ?, inbox_max = ?, outbox_max = ? WHERE did = ?");
                                        try {
                                            sQLitePreparedStatement3.bindInteger(1, chatFull.unread_count);
                                            sQLitePreparedStatement3.bindInteger(2, chatFull.read_inbox_max_id);
                                            sQLitePreparedStatement3.bindInteger(3, Math.max(intValue, chatFull.read_outbox_max_id));
                                            sQLitePreparedStatement3.bindLong(4, -chatFull.id);
                                            sQLitePreparedStatement3.step();
                                            sQLitePreparedStatement3.dispose();
                                        } catch (Exception e6) {
                                            e = e6;
                                            sQLiteCursor2 = queryFinalized4;
                                            sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                            try {
                                                et7Var2.p(e, true);
                                                if (sQLiteCursor2 != null) {
                                                }
                                                if (sQLitePreparedStatement2 != null) {
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                if (sQLiteCursor2 != null) {
                                                    sQLiteCursor2.dispose();
                                                }
                                                if (sQLitePreparedStatement2 != null) {
                                                    sQLitePreparedStatement2.dispose();
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            sQLiteCursor2 = queryFinalized4;
                                            sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                            if (sQLiteCursor2 != null) {
                                            }
                                            if (sQLitePreparedStatement2 != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    queryFinalized4.dispose();
                                } catch (Exception e7) {
                                    e = e7;
                                    sQLiteCursor2 = queryFinalized4;
                                    sQLitePreparedStatement2 = null;
                                    et7Var2.p(e, true);
                                    if (sQLiteCursor2 != null) {
                                        sQLiteCursor2.dispose();
                                    }
                                    if (sQLitePreparedStatement2 != null) {
                                        sQLitePreparedStatement2.dispose();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th8) {
                                    th = th8;
                                    sQLiteCursor2 = queryFinalized4;
                                    sQLitePreparedStatement2 = null;
                                    if (sQLiteCursor2 != null) {
                                    }
                                    if (sQLitePreparedStatement2 != null) {
                                    }
                                    throw th;
                                }
                            } else {
                                sQLitePreparedStatement3 = null;
                            }
                            try {
                                if ((chatFull.flags & 2048) != 0) {
                                    executeFast2 = et7Var2.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                                    try {
                                        executeFast2.bindInteger(1, chatFull.folder_id);
                                        executeFast2.bindLong(2, -chatFull.id);
                                        executeFast2.step();
                                        executeFast2.dispose();
                                        et7Var2.N.l(-chatFull.id);
                                        sQLitePreparedStatement3 = null;
                                    } catch (Exception e8) {
                                        e = e8;
                                        sQLitePreparedStatement2 = executeFast2;
                                        sQLiteCursor2 = null;
                                        et7Var2.p(e, true);
                                        if (sQLiteCursor2 != null) {
                                        }
                                        if (sQLitePreparedStatement2 != null) {
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        sQLitePreparedStatement2 = executeFast2;
                                        sQLiteCursor2 = null;
                                        if (sQLiteCursor2 != null) {
                                        }
                                        if (sQLitePreparedStatement2 != null) {
                                        }
                                        throw th;
                                    }
                                }
                                executeFast2 = et7Var2.b.executeFast(str);
                                executeFast2.bindInteger(1, chatFull.ttl_period);
                                executeFast2.bindLong(2, -chatFull.id);
                                executeFast2.step();
                                executeFast2.dispose();
                                return;
                            } catch (Exception e9) {
                                e = e9;
                                sQLitePreparedStatement2 = sQLitePreparedStatement3;
                            } catch (Throwable th10) {
                                th = th10;
                                sQLitePreparedStatement2 = sQLitePreparedStatement3;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            sQLitePreparedStatement2 = executeFast4;
                        } catch (Throwable th11) {
                            th = th11;
                            sQLitePreparedStatement2 = executeFast4;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        sQLiteCursor2 = queryFinalized3;
                    } catch (Throwable th12) {
                        th = th12;
                        sQLiteCursor2 = queryFinalized3;
                    }
                } catch (Exception e12) {
                    e = e12;
                    sQLiteCursor2 = null;
                } catch (Throwable th13) {
                    th = th13;
                    sQLiteCursor2 = null;
                }
                break;
            case 5:
                et7 et7Var3 = (et7) obj2;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj;
                try {
                    try {
                        sQLitePreparedStatement4 = et7Var3.b.executeFast("UPDATE enc_chats SET seq_in = ?, seq_out = ?, use_count = ?, in_seq_no = ?, mtproto_seq = ? WHERE uid = ?");
                        sQLitePreparedStatement4.bindInteger(1, encryptedChat.seq_in);
                        sQLitePreparedStatement4.bindInteger(2, encryptedChat.seq_out);
                        sQLitePreparedStatement4.bindInteger(3, (encryptedChat.key_use_count_in << 16) | encryptedChat.key_use_count_out);
                        sQLitePreparedStatement4.bindInteger(4, encryptedChat.in_seq_no);
                        sQLitePreparedStatement4.bindInteger(5, encryptedChat.mtproto_seq);
                        sQLitePreparedStatement4.bindInteger(6, encryptedChat.id);
                        sQLitePreparedStatement4.step();
                        if (z && (i3 = encryptedChat.in_seq_no) != 0) {
                            long j2 = (int) (encryptedChat.id & 4294967295L);
                            SQLiteDatabase sQLiteDatabase3 = et7Var3.b;
                            Locale locale3 = Locale.US;
                            sQLiteDatabase3.executeFast("DELETE FROM messages_v2 WHERE mid IN (SELECT m.mid FROM messages_v2 as m LEFT JOIN messages_seq as s ON m.mid = s.mid WHERE m.uid = " + j2 + " AND m.date = 0 AND m.mid < 0 AND s.seq_out <= " + i3 + ") AND uid = " + j2).stepThis().dispose();
                        }
                    } catch (Throwable th14) {
                        if (sQLitePreparedStatement4 != null) {
                            sQLitePreparedStatement4.dispose();
                        }
                        throw th14;
                    }
                } catch (Exception e13) {
                    et7Var3.p(e13, true);
                    if (sQLitePreparedStatement4 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement4.dispose();
                return;
            case 6:
                et7 et7Var4 = (et7) obj2;
                et7Var4.B1((vp7) obj, z);
                et7Var4.i(false);
                cn.g3(new cr7(et7Var4, (byte) 22));
                return;
            case 7:
                ag8 ag8Var = (ag8) obj2;
                dv7 dv7Var = (dv7) obj;
                if (z) {
                    dv7Var.y(true);
                } else {
                    dv7Var.z();
                }
                ag8Var.a(dv7Var);
                return;
            case 8:
                os6 os6Var = (os6) obj2;
                dv7 dv7Var2 = (dv7) obj;
                if (z) {
                    dv7Var2.y(true);
                } else {
                    dv7Var2.z();
                }
                ((ag8) os6Var.b).a(dv7Var2);
                return;
            case 9:
                ((wh8) obj2).E1((String) obj, z);
                return;
            case 10:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                wh8 wh8Var = ((mh8) obj2).e;
                if (!z) {
                    wh8Var.Y1(true, false);
                    if (tL_error.text.equals("PASSWORD_HASH_INVALID")) {
                        wh8Var.L1(true);
                        return;
                    } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        wh8Var.X1(xo6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        wh8Var.X1(xo6.M0(R.string.AppName, null), xo6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? xo6.G(intValue2, "Seconds", new Object[0]) : xo6.G(intValue2 / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                i4 = ((e) wh8Var).currentAccount;
                hwc.h(i4).t();
                wh8Var.R0 = (byte) 0;
                wh8Var.d2();
                ViewGroup[] viewGroupArr = wh8Var.d0;
                if (viewGroupArr == null || viewGroupArr[0].getVisibility() != 0) {
                    return;
                }
                wh8Var.c0[0].requestFocus();
                cn.I3(wh8Var.c0[0]);
                return;
            case 11:
                da4 da4Var = (da4) obj2;
                di8 di8Var = (di8) obj;
                e T = LaunchActivity.T();
                if (da4Var.b) {
                    return;
                }
                if (T == null) {
                    da4Var.f();
                    return;
                } else {
                    if (!z) {
                        T.presentFragment(di8Var);
                        return;
                    }
                    wi0 wi0Var = new wi0();
                    wi0Var.a = true;
                    T.showAsSheet(di8Var, wi0Var);
                    return;
                }
            case 12:
                ((gq8) obj2).l0((TLObject) obj, z);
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
                String str2 = (String) obj;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (str2.equals(photoViewer2.E4.U)) {
                    photoViewer2.y4 = z ? (byte) 1 : (byte) 0;
                    photoViewer2.z4 = str2;
                    return;
                }
                return;
            case 15:
                n09 n09Var = (n09) obj2;
                yuc yucVar = n09Var.c;
                ArrayList arrayList = (ArrayList) obj;
                if (z) {
                    arrayList = n09Var.e;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                if (yucVar.canScrollVertically(1)) {
                    for (int i5 = 0; i5 < yucVar.getChildCount(); i5++) {
                        if (!(yucVar.getChildAt(i5) instanceof pt4)) {
                        }
                    }
                    return;
                }
                n09Var.a(false);
                return;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                boolean[] zArr = (boolean[]) obj;
                RectF rectF = ProfileActivity.o7;
                if (!z || profileActivity.X4 != -1) {
                    profileActivity.C4();
                    e99 e99Var = profileActivity.d;
                    if (e99Var != null) {
                        e99Var.f();
                        return;
                    }
                    return;
                }
                f69 f69Var = profileActivity.d0;
                if (f69Var != null) {
                    c69 i6 = f69.i(7, f69Var.a);
                    if (i6 != null && i6.s) {
                        i6.s = false;
                        f69Var.invalidate();
                    }
                    if (zArr[0]) {
                        f69 f69Var2 = profileActivity.d0;
                        f69Var2.J = true;
                        f69Var2.o(7, false);
                        profileActivity.d0.o(9, true);
                        f69 f69Var3 = profileActivity.d0;
                        if (f69Var3.J) {
                            f69Var3.J = false;
                            f69Var3.d();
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
                a0a a0aVar = (a0a) obj;
                a0aVar.f.s3(true);
                o0a.k((e) obj2, z, new l0a(a0aVar, (byte) 2));
                return;
            case 21:
                d();
                return;
            case 22:
                e();
                return;
            case 23:
                iq5 iq5Var = (iq5) obj2;
                hw9 hw9Var = (hw9) obj;
                if (z) {
                    pq7.v1(iq5Var.a).n0(true);
                    hw9Var.run();
                } else {
                    e T2 = LaunchActivity.T();
                    if (T2 == null) {
                        return;
                    } else {
                        T2.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(3)));
                    }
                }
                iq5Var.dismiss();
                return;
            case 24:
                g76 g76Var = (g76) obj;
                ((Runnable) obj2).run();
                if (z) {
                    g76Var.v();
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
                ((ej2) obj2).a(Boolean.valueOf(z), (String) obj);
                return;
        }
    }

    public /* synthetic */ f57(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
