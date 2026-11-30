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
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bu6(Object obj, Object obj2, boolean z, byte b) {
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
        id idVar = (id) this.b;
        Activity activity = (Activity) this.d;
        RectF rectF = ProfileActivity.Z6;
        try {
            File P0 = hl.P0();
            byte b = 0;
            if (P0 == null) {
                hl.d3(new uc(idVar, b));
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
            hl.d3(new at8((Object) idVar, (Object) zArr, (Object) activity, (Object) file, (byte) 1));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private final void b() {
        em9 em9Var = (em9) this.b;
        np9 np9Var = (np9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        pp9 pp9Var = np9Var.w;
        Iterator it = np9Var.I.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            qp9 m = pp9Var.m(pagetablecell);
            if (m == null) {
                boolean z3 = true;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xmb.h(pagetablecell));
                if (spannableStringBuilder.length() <= 0 || (cq9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                    z3 = false;
                }
                xmb.l(pagetablecell, z2);
                if (z) {
                    if (z3) {
                        cq9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder.length() > 0) {
                    cq9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                }
                xmb.d(pagetablecell, spannableStringBuilder);
            } else if (m.b != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m.a.getText());
                boolean z4 = spannableStringBuilder2.length() > 0 && (cq9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) != 0;
                xmb.l(m.b, z2);
                if (z) {
                    if (z4) {
                        cq9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder2.length() > 0) {
                    cq9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                }
                xmb.d(m.b, spannableStringBuilder2);
                m.b(m.b);
            }
        }
        pp9Var.invalidate();
        ml9 ml9Var = np9Var.F;
        if (ml9Var != null && np9Var.a != null) {
            ml9Var.a();
        }
        em9Var.L2();
    }

    private final void c() {
        int i;
        long cameraFlipElapsedMs;
        du8 du8Var = (du8) this.b;
        cr9 cr9Var = (cr9) this.d;
        at9 at9Var = (at9) du8Var.b;
        int i2 = at9Var.b0;
        if (i2 == 7 || i2 == 8 || i2 == 9 || i2 == 10) {
            return;
        }
        ts9 ts9Var = cr9Var.a;
        vs9 vs9Var = cr9Var.c;
        us9 us9Var = cr9Var.b;
        at9Var.t = ts9Var;
        at9Var.u = us9Var;
        at9Var.v = vs9Var;
        at9Var.w = cr9Var.e;
        if (ts9Var == ts9.a) {
            if (at9Var.f != null) {
                i = 3;
            }
            i = 1;
        } else {
            if (cr9Var.f) {
                i = 2;
            }
            i = 1;
        }
        at9Var.c0 = i;
        at9Var.n();
        kr9 kr9Var = at9Var.m;
        StringBuilder sb = new StringBuilder("camera configured: facing=");
        sb.append(ts9Var);
        sb.append(", mode=");
        sb.append(us9Var);
        sb.append(", recording=");
        sb.append(cr9Var.d);
        sb.append(", fps=");
        sb.append((int) vs9Var.a);
        sb.append(", maxZoom=");
        sb.append(at9Var.w);
        sb.append(", flash=");
        int i3 = at9Var.c0;
        sb.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? "null" : "SCREEN" : "TORCH" : "NONE");
        sb.append(", switch=");
        boolean z = this.c;
        sb.append(z);
        kr9Var.b(sb.toString());
        if (z || at9Var.z) {
            at9Var.z = false;
            r rVar = (r) at9Var.d.b;
            rVar.r0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(ts9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            ed4.b(sb2.toString());
            rVar.q();
            at9Var.o();
        }
    }

    private final void d() {
        zf5 zf5Var = (zf5) this.b;
        fp9 fp9Var = (fp9) this.d;
        if (this.c) {
            ef7.s1(zf5Var.a).n0(true);
            fp9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            } else {
                S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.o0(3)));
            }
        }
        zf5Var.dismiss();
    }

    private final void e() {
        Runnable runnable = (Runnable) this.b;
        jw5 jw5Var = (jw5) this.d;
        runnable.run();
        if (this.c) {
            jw5Var.v();
        }
    }

    private final void f() {
        ((ax4) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void g() {
        ((af2) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void h() {
        ((TwoStepVerificationActivity) this.b).m0((byte[]) this.d, this.c);
    }

    private final void i() {
        ((VideoCapturerDevice) this.b).lambda$init$4(this.c, (String) this.d);
    }

    private final void j() {
        rnc rncVar = (rnc) this.b;
        ao3 ao3Var = (ao3) this.d;
        mnc mncVar = rncVar.r;
        if (mncVar != null) {
            mncVar.detachCurrent();
            rncVar.r.d(this.c);
        }
        if (ao3Var != null) {
            ao3Var.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:223:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:300:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x058c  */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ?? r6;
        SQLiteCursor sQLiteCursor;
        TLRPC.Message message;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteCursor sQLiteCursor3;
        SQLitePreparedStatement sQLitePreparedStatement2;
        int i;
        int i2;
        SQLitePreparedStatement sQLitePreparedStatement3;
        int i3;
        int i4;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        switch (this.a) {
            case 0:
                qu6 qu6Var = (qu6) this.b;
                th7 th7Var = (th7) this.d;
                boolean z = this.c;
                try {
                    if (th7Var.b != 0) {
                        SQLiteDatabase sQLiteDatabase = qu6Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        r6 = 0;
                        sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT info FROM bot_keyboard_topics WHERE uid = " + th7Var.a + " AND tid = " + th7Var.b, new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = qu6Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        r6 = 0;
                        sQLiteCursor = sQLiteDatabase2.queryFinalized("SELECT info FROM bot_keyboard WHERE uid = " + th7Var.a, new Object[0]);
                    }
                    if (!sQLiteCursor.next() || sQLiteCursor.isNull(r6) || (byteBufferValue = sQLiteCursor.byteBufferValue(r6)) == 0) {
                        message = null;
                    } else {
                        message = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r6), r6);
                        byteBufferValue.reuse();
                    }
                    sQLiteCursor.dispose();
                    if (message != null || z) {
                        hl.d3(new ds6(qu6Var, message, th7Var));
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 1:
                ((qu6) this.b).E0((ArrayList) this.d, this.c);
                return;
            case 2:
                uh7 uh7Var = (uh7) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                boolean z2 = this.c;
                TLRPC.User user = userFull.user;
                long j = user != null ? user.id : userFull.id;
                if (z2) {
                    try {
                        SQLiteCursor queryFinalized = uh7Var.b.queryFinalized("SELECT uid FROM user_settings WHERE uid = " + j, new Object[0]);
                        try {
                            boolean next = queryFinalized.next();
                            queryFinalized.dispose();
                            if (!next) {
                                return;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLiteCursor2 = queryFinalized;
                            sQLitePreparedStatement = null;
                            try {
                                uh7Var.p(e, true);
                                if (sQLitePreparedStatement != null) {
                                }
                                if (sQLiteCursor2 == null) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLiteCursor2 = queryFinalized;
                            sQLitePreparedStatement = null;
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor2 != null) {
                            }
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        sQLitePreparedStatement = null;
                        sQLiteCursor2 = null;
                        uh7Var.p(e, true);
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor2 == null) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        sQLitePreparedStatement = null;
                        sQLiteCursor2 = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor2 != null) {
                        }
                        throw th;
                    }
                }
                SQLitePreparedStatement executeFast = uh7Var.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(userFull.getObjectSize());
                    userFull.serializeToStream(nativeByteBuffer);
                    executeFast.bindLong(1, j);
                    executeFast.bindByteBuffer(2, nativeByteBuffer);
                    executeFast.bindInteger(3, userFull.pinned_msg_id);
                    executeFast.step();
                    executeFast.dispose();
                    nativeByteBuffer.reuse();
                    if ((userFull.flags & 2048) != 0) {
                        SQLitePreparedStatement executeFast2 = uh7Var.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                        try {
                            executeFast2.bindInteger(1, userFull.folder_id);
                            executeFast2.bindLong(2, j);
                            executeFast2.step();
                            executeFast2.dispose();
                            uh7Var.K.l(j);
                        } catch (Exception e4) {
                            e = e4;
                            sQLitePreparedStatement = executeFast2;
                            sQLiteCursor2 = null;
                            uh7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor2 == null) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            sQLitePreparedStatement = executeFast2;
                            sQLiteCursor2 = null;
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor2 != null) {
                            }
                            throw th;
                        }
                    }
                    if ((userFull.flags & TLObject.FLAG_14) != 0) {
                        SQLitePreparedStatement executeFast3 = uh7Var.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
                        try {
                            executeFast3.bindInteger(1, userFull.ttl_period);
                            executeFast3.bindLong(2, j);
                            executeFast3.step();
                            executeFast3.dispose();
                            return;
                        } catch (Exception e5) {
                            e = e5;
                            sQLitePreparedStatement = executeFast3;
                            sQLiteCursor2 = null;
                            uh7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLiteCursor2 == null) {
                                sQLiteCursor2.dispose();
                                return;
                            }
                            return;
                        } catch (Throwable th5) {
                            th = th5;
                            sQLitePreparedStatement = executeFast3;
                            sQLiteCursor2 = null;
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor2 != null) {
                            }
                            throw th;
                        }
                    }
                    return;
                } catch (Exception e6) {
                    e = e6;
                    sQLitePreparedStatement = executeFast;
                } catch (Throwable th6) {
                    th = th6;
                    sQLitePreparedStatement = executeFast;
                }
            case 3:
                uh7 uh7Var2 = (uh7) this.b;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                boolean z3 = this.c;
                try {
                    SQLiteCursor queryFinalized2 = uh7Var2.b.queryFinalized("SELECT online, inviter, links FROM chat_settings_v2 WHERE uid = " + chatFull.id, new Object[0]);
                    try {
                        if (queryFinalized2.next()) {
                            i = queryFinalized2.intValue(0);
                            chatFull.inviterId = queryFinalized2.longValue(1);
                            i2 = queryFinalized2.intValue(2);
                        } else {
                            i = -1;
                            i2 = 0;
                        }
                        queryFinalized2.dispose();
                        if (z3 && i == -1) {
                            return;
                        }
                        if (i >= 0 && (chatFull.flags & TLObject.FLAG_13) == 0) {
                            chatFull.online_count = i;
                        }
                        if (i2 >= 0) {
                            chatFull.invitesCount = i2;
                        }
                        SQLitePreparedStatement executeFast4 = uh7Var2.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                                queryFinalized2 = uh7Var2.b.queryFinalized("SELECT inbox_max, outbox_max FROM dialogs WHERE did = " + (-chatFull.id), new Object[0]);
                                if (!queryFinalized2.next() || queryFinalized2.intValue(0) >= chatFull.read_inbox_max_id) {
                                    sQLitePreparedStatement3 = null;
                                } else {
                                    int intValue = queryFinalized2.intValue(1);
                                    sQLitePreparedStatement3 = uh7Var2.b.executeFast("UPDATE dialogs SET unread_count = ?, inbox_max = ?, outbox_max = ? WHERE did = ?");
                                    try {
                                        sQLitePreparedStatement3.bindInteger(1, chatFull.unread_count);
                                        sQLitePreparedStatement3.bindInteger(2, chatFull.read_inbox_max_id);
                                        sQLitePreparedStatement3.bindInteger(3, Math.max(intValue, chatFull.read_outbox_max_id));
                                        sQLitePreparedStatement3.bindLong(4, -chatFull.id);
                                        sQLitePreparedStatement3.step();
                                        sQLitePreparedStatement3.dispose();
                                    } catch (Exception e7) {
                                        e = e7;
                                        sQLiteCursor3 = queryFinalized2;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        try {
                                            uh7Var2.p(e, true);
                                            if (sQLiteCursor3 != null) {
                                            }
                                            if (sQLitePreparedStatement2 == null) {
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            if (sQLiteCursor3 != null) {
                                                sQLiteCursor3.dispose();
                                            }
                                            if (sQLitePreparedStatement2 != null) {
                                                sQLitePreparedStatement2.dispose();
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        sQLiteCursor3 = queryFinalized2;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        if (sQLiteCursor3 != null) {
                                        }
                                        if (sQLitePreparedStatement2 != null) {
                                        }
                                        throw th;
                                    }
                                }
                                queryFinalized2.dispose();
                            } else {
                                sQLitePreparedStatement3 = null;
                            }
                            try {
                                if ((chatFull.flags & 2048) != 0) {
                                    SQLitePreparedStatement executeFast5 = uh7Var2.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                                    try {
                                        executeFast5.bindInteger(1, chatFull.folder_id);
                                        executeFast5.bindLong(2, -chatFull.id);
                                        executeFast5.step();
                                        executeFast5.dispose();
                                        uh7Var2.K.l(-chatFull.id);
                                        sQLitePreparedStatement3 = null;
                                    } catch (Exception e8) {
                                        e = e8;
                                        sQLitePreparedStatement2 = executeFast5;
                                        sQLiteCursor3 = null;
                                        uh7Var2.p(e, true);
                                        if (sQLiteCursor3 != null) {
                                        }
                                        if (sQLitePreparedStatement2 == null) {
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        sQLitePreparedStatement2 = executeFast5;
                                        sQLiteCursor3 = null;
                                        if (sQLiteCursor3 != null) {
                                        }
                                        if (sQLitePreparedStatement2 != null) {
                                        }
                                        throw th;
                                    }
                                }
                                SQLitePreparedStatement executeFast6 = uh7Var2.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
                                try {
                                    executeFast6.bindInteger(1, chatFull.ttl_period);
                                    executeFast6.bindLong(2, -chatFull.id);
                                    executeFast6.step();
                                    executeFast6.dispose();
                                    return;
                                } catch (Exception e9) {
                                    e = e9;
                                    sQLitePreparedStatement2 = executeFast6;
                                    sQLiteCursor3 = null;
                                    uh7Var2.p(e, true);
                                    if (sQLiteCursor3 != null) {
                                        sQLiteCursor3.dispose();
                                    }
                                    if (sQLitePreparedStatement2 == null) {
                                        sQLitePreparedStatement2.dispose();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th10) {
                                    th = th10;
                                    sQLitePreparedStatement2 = executeFast6;
                                    sQLiteCursor3 = null;
                                    if (sQLiteCursor3 != null) {
                                    }
                                    if (sQLitePreparedStatement2 != null) {
                                    }
                                    throw th;
                                }
                            } catch (Exception e10) {
                                e = e10;
                                sQLitePreparedStatement2 = sQLitePreparedStatement3;
                            } catch (Throwable th11) {
                                th = th11;
                                sQLitePreparedStatement2 = sQLitePreparedStatement3;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            sQLitePreparedStatement2 = executeFast4;
                        } catch (Throwable th12) {
                            th = th12;
                            sQLitePreparedStatement2 = executeFast4;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        sQLiteCursor3 = queryFinalized2;
                        sQLitePreparedStatement2 = null;
                        uh7Var2.p(e, true);
                        if (sQLiteCursor3 != null) {
                        }
                        if (sQLitePreparedStatement2 == null) {
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        sQLiteCursor3 = queryFinalized2;
                        sQLitePreparedStatement2 = null;
                        if (sQLiteCursor3 != null) {
                        }
                        if (sQLitePreparedStatement2 != null) {
                        }
                        throw th;
                    }
                } catch (Exception e13) {
                    e = e13;
                    sQLiteCursor3 = null;
                } catch (Throwable th14) {
                    th = th14;
                    sQLiteCursor3 = null;
                }
                break;
            case 4:
                uh7 uh7Var3 = (uh7) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.d;
                boolean z4 = this.c;
                try {
                    try {
                        sQLitePreparedStatement4 = uh7Var3.b.executeFast("UPDATE enc_chats SET seq_in = ?, seq_out = ?, use_count = ?, in_seq_no = ?, mtproto_seq = ? WHERE uid = ?");
                        sQLitePreparedStatement4.bindInteger(1, encryptedChat.seq_in);
                        sQLitePreparedStatement4.bindInteger(2, encryptedChat.seq_out);
                        sQLitePreparedStatement4.bindInteger(3, (encryptedChat.key_use_count_in << 16) | encryptedChat.key_use_count_out);
                        sQLitePreparedStatement4.bindInteger(4, encryptedChat.in_seq_no);
                        sQLitePreparedStatement4.bindInteger(5, encryptedChat.mtproto_seq);
                        sQLitePreparedStatement4.bindInteger(6, encryptedChat.id);
                        sQLitePreparedStatement4.step();
                        if (z4 && (i3 = encryptedChat.in_seq_no) != 0) {
                            long j2 = (int) (encryptedChat.id & 4294967295L);
                            SQLiteDatabase sQLiteDatabase3 = uh7Var3.b;
                            Locale locale3 = Locale.US;
                            sQLiteDatabase3.executeFast("DELETE FROM messages_v2 WHERE mid IN (SELECT m.mid FROM messages_v2 as m LEFT JOIN messages_seq as s ON m.mid = s.mid WHERE m.uid = " + j2 + " AND m.date = 0 AND m.mid < 0 AND s.seq_out <= " + i3 + ") AND uid = " + j2).stepThis().dispose();
                        }
                    } catch (Throwable th15) {
                        if (sQLitePreparedStatement4 != null) {
                            sQLitePreparedStatement4.dispose();
                        }
                        throw th15;
                    }
                } catch (Exception e14) {
                    uh7Var3.p(e14, true);
                    if (sQLitePreparedStatement4 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement4.dispose();
                return;
            case 5:
                uh7 uh7Var4 = (uh7) this.b;
                uh7Var4.y1((ke7) this.d, this.c);
                uh7Var4.i(false);
                hl.d3(new rf7(uh7Var4, (byte) 19));
                return;
            case 6:
                k28 k28Var = (k28) this.b;
                boolean z5 = this.c;
                sj7 sj7Var = (sj7) this.d;
                if (z5) {
                    sj7Var.v(true);
                } else {
                    sj7Var.w();
                }
                k28Var.a(sj7Var);
                return;
            case 7:
                xj6 xj6Var = (xj6) this.b;
                boolean z6 = this.c;
                sj7 sj7Var2 = (sj7) this.d;
                if (z6) {
                    sj7Var2.v(true);
                } else {
                    sj7Var2.w();
                }
                ((k28) xj6Var.b).a(sj7Var2);
                return;
            case 8:
                ((g48) this.b).v1((String) this.d, this.c);
                return;
            case 9:
                w38 w38Var = (w38) this.b;
                boolean z7 = this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                g48 g48Var = w38Var.e;
                if (!z7) {
                    g48Var.P1(true, false);
                    if (tL_error.text.equals("PASSWORD_HASH_INVALID")) {
                        g48Var.C1(true);
                        return;
                    } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        g48Var.O1(xd6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        g48Var.O1(xd6.M0(R.string.AppName, null), xd6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? xd6.G(intValue2, "Seconds", new Object[0]) : xd6.G(intValue2 / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                i4 = ((e) g48Var).currentAccount;
                wec.h(i4).t();
                g48Var.O0 = (byte) 0;
                g48Var.U1();
                ViewGroup[] viewGroupArr = g48Var.a0;
                if (viewGroupArr == null || viewGroupArr[0].getVisibility() != 0) {
                    return;
                }
                g48Var.Z[0].requestFocus();
                hl.F3(g48Var.Z[0]);
                return;
            case 10:
                o34 o34Var = (o34) this.b;
                boolean z8 = this.c;
                m48 m48Var = (m48) this.d;
                e S = LaunchActivity.S();
                if (o34Var.a) {
                    return;
                }
                if (S == null) {
                    o34Var.f();
                    return;
                } else {
                    if (!z8) {
                        S.presentFragment(m48Var);
                        return;
                    }
                    bg0 bg0Var = new bg0();
                    bg0Var.a = true;
                    S.showAsSheet(m48Var, bg0Var);
                    return;
                }
            case 11:
                ((qc8) this.b).d0((TLObject) this.d, this.c);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                boolean z9 = this.c;
                View view = (View) this.d;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!z9) {
                    view.setVisibility(8);
                }
                photoViewer.D2();
                return;
            case 13:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                String str = (String) this.d;
                boolean z10 = this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (str.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = z10 ? (byte) 1 : (byte) 0;
                    photoViewer2.w4 = str;
                    return;
                }
                return;
            case 14:
                xm8 xm8Var = (xm8) this.b;
                odc odcVar = xm8Var.c;
                boolean z11 = this.c;
                ArrayList arrayList = (ArrayList) this.d;
                if (z11) {
                    arrayList = xm8Var.e;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                if (odcVar.canScrollVertically(1)) {
                    for (int i5 = 0; i5 < odcVar.getChildCount(); i5++) {
                        if (!(odcVar.getChildAt(i5) instanceof ul4)) {
                        }
                    }
                    return;
                }
                xm8Var.a(false);
                return;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                boolean z12 = this.c;
                boolean[] zArr = (boolean[]) this.d;
                RectF rectF = ProfileActivity.Z6;
                if (!z12 || profileActivity.P4 != -1) {
                    profileActivity.e4();
                    lv8 lv8Var = profileActivity.d;
                    if (lv8Var != null) {
                        lv8Var.f();
                        return;
                    }
                    return;
                }
                ps8 ps8Var = profileActivity.a0;
                if (ps8Var != null) {
                    ms8 i6 = ps8.i(7, ps8Var.a);
                    if (i6 != null && i6.s) {
                        i6.s = false;
                        ps8Var.invalidate();
                    }
                    if (zArr[0]) {
                        ps8 ps8Var2 = profileActivity.a0;
                        ps8Var2.G = true;
                        ps8Var2.o(7, false);
                        profileActivity.a0.o(9, true);
                        ps8 ps8Var3 = profileActivity.a0;
                        if (ps8Var3.G) {
                            ps8Var3.G = false;
                            ps8Var3.d();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 16:
                a();
                return;
            case 17:
                b();
                return;
            case 18:
                e eVar = (e) this.b;
                dm9 dm9Var = (dm9) this.d;
                boolean z13 = this.c;
                dm9Var.f.n3(true);
                rm9.k(eVar, z13, new om9(dm9Var, (byte) 2));
                return;
            case 19:
                pr9 pr9Var = (pr9) this.b;
                boolean z14 = this.c;
                wq9 wq9Var = (wq9) this.d;
                if (pr9Var.f) {
                    pr9Var.F = z14;
                    Size size = z14 ? pr9Var.c : pr9Var.b;
                    pr9Var.a = size;
                    int i7 = z14 ? pr9Var.l : pr9Var.k;
                    pr9Var.j = i7;
                    pr9Var.m = z14 ? pr9Var.o : pr9Var.n;
                    zr9 zr9Var = pr9Var.N;
                    if (zr9Var != null) {
                        zr9Var.c = size;
                        zr9Var.d = i7;
                        zr9Var.v();
                        zr9Var.B = false;
                        zr9Var.A = 0L;
                    }
                    pr9Var.Q = -1L;
                    pr9Var.v0 = wq9Var;
                    pr9Var.i.b("GL dual input selected: input=" + (z14 ? 1 : 0));
                    return;
                }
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
                ((ggc) this.b).a(Boolean.valueOf(this.c), (String) this.d);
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
                ((VoIPService) this.b).lambda$startConferenceGroupCall$55((ArrayList) this.d, this.c);
                return;
        }
    }

    public /* synthetic */ bu6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
