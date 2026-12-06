// default package

import android.app.Activity;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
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
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class jw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jw6(Object obj, Object obj2, boolean z, byte b) {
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
        wd wdVar = (wd) this.b;
        Activity activity = (Activity) this.d;
        RectF rectF = ProfileActivity.s7;
        try {
            File P0 = ul.P0();
            if (P0 == null) {
                ul.e3(new ed(wdVar, (byte) 0));
                return;
            }
            File file = new File(P0, "logs.zip");
            if (file.exists()) {
                file.delete();
            }
            ArrayList arrayList = new ArrayList();
            for (File file2 : P0.listFiles()) {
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
            ul.e3(new iw8((Object) wdVar, (Object) zArr, (Object) activity, (Object) file, (byte) 2));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private final void b() {
        op9 op9Var = (op9) this.b;
        ws9 ws9Var = (ws9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        ys9 ys9Var = ws9Var.w;
        Iterator it = ws9Var.I.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            zs9 m = ys9Var.m(pagetablecell);
            if (m == null) {
                boolean z3 = true;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sqb.h(pagetablecell));
                if (spannableStringBuilder.length() <= 0 || (mt9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                    z3 = false;
                }
                sqb.l(pagetablecell, z2);
                if (z) {
                    if (z3) {
                        mt9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder.length() > 0) {
                    mt9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                }
                sqb.d(pagetablecell, spannableStringBuilder);
            } else if (m.b != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m.a.getText());
                boolean z4 = spannableStringBuilder2.length() > 0 && (mt9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) != 0;
                sqb.l(m.b, z2);
                if (z) {
                    if (z4) {
                        mt9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder2.length() > 0) {
                    mt9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                }
                sqb.d(m.b, spannableStringBuilder2);
                m.b(m.b);
            }
        }
        ys9Var.invalidate();
        wo9 wo9Var = ws9Var.F;
        if (wo9Var != null && ws9Var.a != null) {
            wo9Var.a();
        }
        op9Var.P2();
    }

    private final void c() {
        zu9 zu9Var = (zu9) this.b;
        boolean z = this.c;
        gu9 gu9Var = (gu9) this.d;
        if (zu9Var.f) {
            zu9Var.F = z;
            Size size = z ? zu9Var.c : zu9Var.b;
            zu9Var.a = size;
            int i = z ? zu9Var.l : zu9Var.k;
            zu9Var.j = i;
            zu9Var.m = z ? zu9Var.o : zu9Var.n;
            jv9 jv9Var = zu9Var.N;
            if (jv9Var != null) {
                jv9Var.c = size;
                jv9Var.d = i;
                jv9Var.v();
                jv9Var.B = false;
                jv9Var.A = 0L;
            }
            zu9Var.Q = -1L;
            zu9Var.v0 = gu9Var;
            zu9Var.i.b("GL dual input selected: input=" + (z ? 1 : 0));
        }
    }

    private final void d() {
        int i;
        long cameraFlipElapsedMs;
        sg9 sg9Var = (sg9) this.b;
        mu9 mu9Var = (mu9) this.d;
        jw9 jw9Var = (jw9) sg9Var.b;
        int i2 = jw9Var.b0;
        if (i2 == 7 || i2 == 8 || i2 == 9 || i2 == 10) {
            return;
        }
        cw9 cw9Var = mu9Var.a;
        ew9 ew9Var = mu9Var.c;
        dw9 dw9Var = mu9Var.b;
        jw9Var.t = cw9Var;
        jw9Var.u = dw9Var;
        jw9Var.v = ew9Var;
        jw9Var.w = mu9Var.e;
        if (cw9Var == cw9.a) {
            if (jw9Var.f != null) {
                i = 3;
            }
            i = 1;
        } else {
            if (mu9Var.f) {
                i = 2;
            }
            i = 1;
        }
        jw9Var.c0 = i;
        jw9Var.n();
        uu9 uu9Var = jw9Var.m;
        StringBuilder sb = new StringBuilder("camera configured: facing=");
        sb.append(cw9Var);
        sb.append(", mode=");
        sb.append(dw9Var);
        sb.append(", recording=");
        sb.append(mu9Var.d);
        sb.append(", fps=");
        sb.append((int) ew9Var.a);
        sb.append(", maxZoom=");
        sb.append(jw9Var.w);
        sb.append(", flash=");
        int i3 = jw9Var.c0;
        sb.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? "null" : "SCREEN" : "TORCH" : "NONE");
        sb.append(", switch=");
        boolean z = this.c;
        sb.append(z);
        uu9Var.b(sb.toString());
        if (z || jw9Var.z) {
            jw9Var.z = false;
            r rVar = (r) jw9Var.d.b;
            rVar.r0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(cw9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            if4.b(sb2.toString());
            rVar.q();
            jw9Var.o();
        }
    }

    private final void e() {
        rsa rsaVar = (rsa) this.b;
        boolean z = this.c;
        od7 od7Var = (od7) this.d;
        tsa tsaVar = rsaVar.a;
        TL_account.inputSimBindDiagnosticEvent a = z ? rsaVar.a("logout") : null;
        if (!z) {
            tsaVar.a();
            od7Var.run();
            return;
        }
        tsaVar.g = true;
        tsaVar.c(a);
        et9 et9Var = new et9(tsaVar, new boolean[1], od7Var, (byte) 26);
        if (ConnectionsManager.getInstance(tsaVar.a).getCurrentTime() < tsaVar.f || !tsaVar.i(et9Var)) {
            et9Var.run();
        } else {
            Utilities.d.c(et9Var, 5000L);
        }
    }

    private final void f() {
        ((fkc) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void g() {
        ((gz4) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void h() {
        ((lg2) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void i() {
        ((TwoStepVerificationActivity) this.b).n0((byte[]) this.d, this.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:289:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04f5  */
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
                yw6 yw6Var = (yw6) obj2;
                fk7 fk7Var = (fk7) obj;
                try {
                    if (fk7Var.b != 0) {
                        SQLiteDatabase sQLiteDatabase = yw6Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT info FROM bot_keyboard_topics WHERE uid = " + fk7Var.a + " AND tid = " + fk7Var.b, new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = yw6Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        queryFinalized = sQLiteDatabase2.queryFinalized("SELECT info FROM bot_keyboard WHERE uid = " + fk7Var.a, new Object[0]);
                    }
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        message = null;
                    } else {
                        message = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (message != null || z) {
                        ul.e3(new lu6(yw6Var, message, fk7Var));
                        return;
                    }
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 1:
                ((yw6) obj2).E0((ArrayList) obj, z);
                return;
            case 2:
                qh7 qh7Var = (qh7) obj2;
                b58 b58Var = (b58) obj;
                if (z) {
                    qh7Var.z4 = Math.max(0, qh7Var.z4 - 1);
                    qh7Var.A4++;
                }
                if (b58Var != null) {
                    b58Var.run();
                    return;
                }
                return;
            case 3:
                gk7 gk7Var = (gk7) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                TLRPC.User user = userFull.user;
                long j = user != null ? user.id : userFull.id;
                if (z) {
                    try {
                        queryFinalized2 = gk7Var.b.queryFinalized("SELECT uid FROM user_settings WHERE uid = " + j, new Object[0]);
                    } catch (Exception e2) {
                        e = e2;
                        sQLitePreparedStatement = null;
                        sQLiteCursor = null;
                        try {
                            gk7Var.p(e, true);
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
                        gk7Var.p(e, true);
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
                SQLitePreparedStatement executeFast3 = gk7Var.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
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
                        executeFast = gk7Var.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                        try {
                            executeFast.bindInteger(1, userFull.folder_id);
                            executeFast.bindLong(2, j);
                            executeFast.step();
                            executeFast.dispose();
                            gk7Var.K.l(j);
                        } catch (Exception e4) {
                            e = e4;
                            sQLitePreparedStatement = executeFast;
                            sQLiteCursor = null;
                            gk7Var.p(e, true);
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
                        executeFast = gk7Var.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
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
                gk7 gk7Var2 = (gk7) obj2;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj;
                try {
                    SQLiteCursor queryFinalized3 = gk7Var2.b.queryFinalized("SELECT online, inviter, links FROM chat_settings_v2 WHERE uid = " + chatFull.id, new Object[0]);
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
                        SQLitePreparedStatement executeFast4 = gk7Var2.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                                SQLiteCursor queryFinalized4 = gk7Var2.b.queryFinalized("SELECT inbox_max, outbox_max FROM dialogs WHERE did = " + (-chatFull.id), new Object[0]);
                                try {
                                    if (!queryFinalized4.next() || queryFinalized4.intValue(0) >= chatFull.read_inbox_max_id) {
                                        sQLitePreparedStatement3 = null;
                                    } else {
                                        int intValue = queryFinalized4.intValue(1);
                                        sQLitePreparedStatement3 = gk7Var2.b.executeFast("UPDATE dialogs SET unread_count = ?, inbox_max = ?, outbox_max = ? WHERE did = ?");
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
                                                gk7Var2.p(e, true);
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
                                    gk7Var2.p(e, true);
                                    if (sQLiteCursor2 != null) {
                                    }
                                    if (sQLitePreparedStatement2 != null) {
                                    }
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
                                    executeFast2 = gk7Var2.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                                    try {
                                        executeFast2.bindInteger(1, chatFull.folder_id);
                                        executeFast2.bindLong(2, -chatFull.id);
                                        executeFast2.step();
                                        executeFast2.dispose();
                                        gk7Var2.K.l(-chatFull.id);
                                        sQLitePreparedStatement3 = null;
                                    } catch (Exception e8) {
                                        e = e8;
                                        sQLitePreparedStatement2 = executeFast2;
                                        sQLiteCursor2 = null;
                                        gk7Var2.p(e, true);
                                        if (sQLiteCursor2 != null) {
                                            sQLiteCursor2.dispose();
                                        }
                                        if (sQLitePreparedStatement2 != null) {
                                            sQLitePreparedStatement2.dispose();
                                            return;
                                        }
                                        return;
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
                                executeFast2 = gk7Var2.b.executeFast(str);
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
                gk7 gk7Var3 = (gk7) obj2;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj;
                try {
                    try {
                        sQLitePreparedStatement4 = gk7Var3.b.executeFast("UPDATE enc_chats SET seq_in = ?, seq_out = ?, use_count = ?, in_seq_no = ?, mtproto_seq = ? WHERE uid = ?");
                        sQLitePreparedStatement4.bindInteger(1, encryptedChat.seq_in);
                        sQLitePreparedStatement4.bindInteger(2, encryptedChat.seq_out);
                        sQLitePreparedStatement4.bindInteger(3, (encryptedChat.key_use_count_in << 16) | encryptedChat.key_use_count_out);
                        sQLitePreparedStatement4.bindInteger(4, encryptedChat.in_seq_no);
                        sQLitePreparedStatement4.bindInteger(5, encryptedChat.mtproto_seq);
                        sQLitePreparedStatement4.bindInteger(6, encryptedChat.id);
                        sQLitePreparedStatement4.step();
                        if (z && (i3 = encryptedChat.in_seq_no) != 0) {
                            long j2 = (int) (encryptedChat.id & 4294967295L);
                            SQLiteDatabase sQLiteDatabase3 = gk7Var3.b;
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
                    gk7Var3.p(e13, true);
                    if (sQLitePreparedStatement4 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement4.dispose();
                return;
            case 6:
                gk7 gk7Var4 = (gk7) obj2;
                gk7Var4.z1((wg7) obj, z);
                gk7Var4.i(false);
                ul.e3(new di7(gk7Var4, (byte) 21));
                return;
            case 7:
                v58 v58Var = (v58) obj2;
                em7 em7Var = (em7) obj;
                if (z) {
                    em7Var.x(true);
                } else {
                    em7Var.y();
                }
                v58Var.a(em7Var);
                return;
            case 8:
                fm6 fm6Var = (fm6) obj2;
                em7 em7Var2 = (em7) obj;
                if (z) {
                    em7Var2.x(true);
                } else {
                    em7Var2.y();
                }
                ((v58) fm6Var.b).a(em7Var2);
                return;
            case 9:
                ((r78) obj2).w1((String) obj, z);
                return;
            case 10:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                r78 r78Var = ((h78) obj2).e;
                if (!z) {
                    r78Var.Q1(true, false);
                    if (tL_error.text.equals("PASSWORD_HASH_INVALID")) {
                        r78Var.D1(true);
                        return;
                    } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        r78Var.P1(fg6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        r78Var.P1(fg6.M0(R.string.AppName, null), fg6.a0("FloodWaitTime", null, 2131750639, intValue2 < 60 ? fg6.G(intValue2, "Seconds", new Object[0]) : fg6.G(intValue2 / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                i4 = ((e) r78Var).currentAccount;
                uic.h(i4).t();
                r78Var.O0 = (byte) 0;
                r78Var.V1();
                ViewGroup[] viewGroupArr = r78Var.a0;
                if (viewGroupArr == null || viewGroupArr[0].getVisibility() != 0) {
                    return;
                }
                r78Var.Z[0].requestFocus();
                ul.G3(r78Var.Z[0]);
                return;
            case 11:
                k54 k54Var = (k54) obj2;
                x78 x78Var = (x78) obj;
                e S = LaunchActivity.S();
                if (k54Var.a) {
                    return;
                }
                if (S == null) {
                    k54Var.f();
                    return;
                } else {
                    if (!z) {
                        S.presentFragment(x78Var);
                        return;
                    }
                    eh0 eh0Var = new eh0();
                    eh0Var.a = true;
                    S.showAsSheet(x78Var, eh0Var);
                    return;
                }
            case 12:
                ((zf8) obj2).e0((TLObject) obj, z);
                return;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                View view = (View) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!z) {
                    view.setVisibility(8);
                }
                photoViewer.D2();
                return;
            case 14:
                PhotoViewer photoViewer2 = (PhotoViewer) obj2;
                String str2 = (String) obj;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (str2.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = z ? (byte) 1 : (byte) 0;
                    photoViewer2.w4 = str2;
                    return;
                }
                return;
            case 15:
                iq8 iq8Var = (iq8) obj2;
                mhc mhcVar = iq8Var.c;
                ArrayList arrayList = (ArrayList) obj;
                if (z) {
                    arrayList = iq8Var.e;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                if (mhcVar.canScrollVertically(1)) {
                    for (int i5 = 0; i5 < mhcVar.getChildCount(); i5++) {
                        if (!(mhcVar.getChildAt(i5) instanceof wn4)) {
                        }
                    }
                    return;
                }
                iq8Var.a(false);
                return;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                boolean[] zArr = (boolean[]) obj;
                RectF rectF = ProfileActivity.s7;
                if (!z || profileActivity.P4 != -1) {
                    profileActivity.p4();
                    vy8 vy8Var = profileActivity.d;
                    if (vy8Var != null) {
                        vy8Var.f();
                        return;
                    }
                    return;
                }
                wv8 wv8Var = profileActivity.a0;
                if (wv8Var != null) {
                    tv8 i6 = wv8.i(7, wv8Var.a);
                    if (i6 != null && i6.s) {
                        i6.s = false;
                        wv8Var.invalidate();
                    }
                    if (zArr[0]) {
                        wv8 wv8Var2 = profileActivity.a0;
                        wv8Var2.G = true;
                        wv8Var2.o(7, false);
                        profileActivity.a0.o(9, true);
                        wv8 wv8Var3 = profileActivity.a0;
                        if (wv8Var3.G) {
                            wv8Var3.G = false;
                            wv8Var3.d();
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
                np9 np9Var = (np9) obj;
                np9Var.f.r3(true);
                bq9.k((e) obj2, z, new yp9(np9Var, (byte) 2));
                return;
            case 20:
                c();
                return;
            case 21:
                d();
                return;
            case 22:
                gi5 gi5Var = (gi5) obj2;
                b4a b4aVar = (b4a) obj;
                if (z) {
                    qh7.s1(gi5Var.a).n0(true);
                    b4aVar.run();
                } else {
                    e S2 = LaunchActivity.S();
                    if (S2 == null) {
                        return;
                    } else {
                        S2.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(3)));
                    }
                }
                gi5Var.dismiss();
                return;
            case 23:
                sy5 sy5Var = (sy5) obj;
                ((Runnable) obj2).run();
                if (z) {
                    sy5Var.v();
                    return;
                }
                return;
            case 24:
                e();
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
                ((VideoCapturerDevice) obj2).lambda$init$4(z, (String) obj);
                return;
        }
    }

    public /* synthetic */ jw6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
