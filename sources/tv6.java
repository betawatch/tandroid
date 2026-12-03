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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tv6(Object obj, Object obj2, boolean z, byte b) {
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
        qd qdVar = (qd) this.b;
        Activity activity = (Activity) this.d;
        RectF rectF = ProfileActivity.a7;
        try {
            File P0 = pl.P0();
            byte b = 0;
            if (P0 == null) {
                pl.e3(new cd(qdVar, b));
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
            pl.e3(new uu8((Object) qdVar, (Object) zArr, (Object) activity, (Object) file, (byte) 2));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private final void b() {
        xn9 xn9Var = (xn9) this.b;
        hr9 hr9Var = (hr9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        jr9 jr9Var = hr9Var.w;
        Iterator it = hr9Var.I.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            kr9 m = jr9Var.m(pagetablecell);
            if (m == null) {
                boolean z3 = true;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xob.h(pagetablecell));
                if (spannableStringBuilder.length() <= 0 || (wr9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                    z3 = false;
                }
                xob.l(pagetablecell, z2);
                if (z) {
                    if (z3) {
                        wr9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder.length() > 0) {
                    wr9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                }
                xob.d(pagetablecell, spannableStringBuilder);
            } else if (m.b != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m.a.getText());
                boolean z4 = spannableStringBuilder2.length() > 0 && (wr9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) != 0;
                xob.l(m.b, z2);
                if (z) {
                    if (z4) {
                        wr9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder2.length() > 0) {
                    wr9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                }
                xob.d(m.b, spannableStringBuilder2);
                m.b(m.b);
            }
        }
        jr9Var.invalidate();
        fn9 fn9Var = hr9Var.F;
        if (fn9Var != null && hr9Var.a != null) {
            fn9Var.a();
        }
        xn9Var.P2();
    }

    private final void c() {
        int i;
        long cameraFlipElapsedMs;
        yc9 yc9Var = (yc9) this.b;
        ws9 ws9Var = (ws9) this.d;
        tu9 tu9Var = (tu9) yc9Var.b;
        int i2 = tu9Var.b0;
        if (i2 == 7 || i2 == 8 || i2 == 9 || i2 == 10) {
            return;
        }
        mu9 mu9Var = ws9Var.a;
        ou9 ou9Var = ws9Var.c;
        nu9 nu9Var = ws9Var.b;
        tu9Var.t = mu9Var;
        tu9Var.u = nu9Var;
        tu9Var.v = ou9Var;
        tu9Var.w = ws9Var.e;
        if (mu9Var == mu9.a) {
            if (tu9Var.f != null) {
                i = 3;
            }
            i = 1;
        } else {
            if (ws9Var.f) {
                i = 2;
            }
            i = 1;
        }
        tu9Var.c0 = i;
        tu9Var.n();
        et9 et9Var = tu9Var.m;
        StringBuilder sb = new StringBuilder("camera configured: facing=");
        sb.append(mu9Var);
        sb.append(", mode=");
        sb.append(nu9Var);
        sb.append(", recording=");
        sb.append(ws9Var.d);
        sb.append(", fps=");
        sb.append((int) ou9Var.a);
        sb.append(", maxZoom=");
        sb.append(tu9Var.w);
        sb.append(", flash=");
        int i3 = tu9Var.c0;
        sb.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? "null" : "SCREEN" : "TORCH" : "NONE");
        sb.append(", switch=");
        boolean z = this.c;
        sb.append(z);
        et9Var.b(sb.toString());
        if (z || tu9Var.z) {
            tu9Var.z = false;
            r rVar = (r) tu9Var.d.b;
            rVar.r0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(mu9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            ve4.b(sb2.toString());
            rVar.q();
            tu9Var.o();
        }
    }

    private final void d() {
        sh5 sh5Var = (sh5) this.b;
        zo9 zo9Var = (zo9) this.d;
        if (this.c) {
            ah7.s1(sh5Var.a).n0(true);
            zo9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            } else {
                S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(3)));
            }
        }
        sh5Var.dismiss();
    }

    private final void e() {
        Runnable runnable = (Runnable) this.b;
        dy5 dy5Var = (dy5) this.d;
        runnable.run();
        if (this.c) {
            dy5Var.v();
        }
    }

    private final void f() {
        ((sy4) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void g() {
        ((hg2) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void h() {
        ((TwoStepVerificationActivity) this.b).n0((byte[]) this.d, this.c);
    }

    private final void i() {
        ((VideoCapturerDevice) this.b).lambda$init$4(this.c, (String) this.d);
    }

    private final void j() {
        tpc tpcVar = (tpc) this.b;
        op3 op3Var = (op3) this.d;
        ppc ppcVar = tpcVar.r;
        if (ppcVar != null) {
            ppcVar.detachCurrent();
            tpcVar.r.d(this.c);
        }
        if (op3Var != null) {
            op3Var.run();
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
                iw6 iw6Var = (iw6) this.b;
                oj7 oj7Var = (oj7) this.d;
                boolean z = this.c;
                try {
                    if (oj7Var.b != 0) {
                        SQLiteDatabase sQLiteDatabase = iw6Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        r6 = 0;
                        sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT info FROM bot_keyboard_topics WHERE uid = " + oj7Var.a + " AND tid = " + oj7Var.b, new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = iw6Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        r6 = 0;
                        sQLiteCursor = sQLiteDatabase2.queryFinalized("SELECT info FROM bot_keyboard WHERE uid = " + oj7Var.a, new Object[0]);
                    }
                    if (!sQLiteCursor.next() || sQLiteCursor.isNull(r6) || (byteBufferValue = sQLiteCursor.byteBufferValue(r6)) == 0) {
                        message = null;
                    } else {
                        message = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r6), r6);
                        byteBufferValue.reuse();
                    }
                    sQLiteCursor.dispose();
                    if (message != null || z) {
                        pl.e3(new vt6(iw6Var, message, oj7Var));
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 1:
                ((iw6) this.b).E0((ArrayList) this.d, this.c);
                return;
            case 2:
                pj7 pj7Var = (pj7) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                boolean z2 = this.c;
                TLRPC.User user = userFull.user;
                long j = user != null ? user.id : userFull.id;
                if (z2) {
                    try {
                        SQLiteCursor queryFinalized = pj7Var.b.queryFinalized("SELECT uid FROM user_settings WHERE uid = " + j, new Object[0]);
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
                                pj7Var.p(e, true);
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
                        pj7Var.p(e, true);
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
                SQLitePreparedStatement executeFast = pj7Var.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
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
                        SQLitePreparedStatement executeFast2 = pj7Var.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                        try {
                            executeFast2.bindInteger(1, userFull.folder_id);
                            executeFast2.bindLong(2, j);
                            executeFast2.step();
                            executeFast2.dispose();
                            pj7Var.K.l(j);
                        } catch (Exception e4) {
                            e = e4;
                            sQLitePreparedStatement = executeFast2;
                            sQLiteCursor2 = null;
                            pj7Var.p(e, true);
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
                        SQLitePreparedStatement executeFast3 = pj7Var.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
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
                            pj7Var.p(e, true);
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
                pj7 pj7Var2 = (pj7) this.b;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                boolean z3 = this.c;
                try {
                    SQLiteCursor queryFinalized2 = pj7Var2.b.queryFinalized("SELECT online, inviter, links FROM chat_settings_v2 WHERE uid = " + chatFull.id, new Object[0]);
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
                        SQLitePreparedStatement executeFast4 = pj7Var2.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                                queryFinalized2 = pj7Var2.b.queryFinalized("SELECT inbox_max, outbox_max FROM dialogs WHERE did = " + (-chatFull.id), new Object[0]);
                                if (!queryFinalized2.next() || queryFinalized2.intValue(0) >= chatFull.read_inbox_max_id) {
                                    sQLitePreparedStatement3 = null;
                                } else {
                                    int intValue = queryFinalized2.intValue(1);
                                    sQLitePreparedStatement3 = pj7Var2.b.executeFast("UPDATE dialogs SET unread_count = ?, inbox_max = ?, outbox_max = ? WHERE did = ?");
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
                                            pj7Var2.p(e, true);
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
                                    SQLitePreparedStatement executeFast5 = pj7Var2.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                                    try {
                                        executeFast5.bindInteger(1, chatFull.folder_id);
                                        executeFast5.bindLong(2, -chatFull.id);
                                        executeFast5.step();
                                        executeFast5.dispose();
                                        pj7Var2.K.l(-chatFull.id);
                                        sQLitePreparedStatement3 = null;
                                    } catch (Exception e8) {
                                        e = e8;
                                        sQLitePreparedStatement2 = executeFast5;
                                        sQLiteCursor3 = null;
                                        pj7Var2.p(e, true);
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
                                SQLitePreparedStatement executeFast6 = pj7Var2.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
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
                                    pj7Var2.p(e, true);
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
                        pj7Var2.p(e, true);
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
                pj7 pj7Var3 = (pj7) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.d;
                boolean z4 = this.c;
                try {
                    try {
                        sQLitePreparedStatement4 = pj7Var3.b.executeFast("UPDATE enc_chats SET seq_in = ?, seq_out = ?, use_count = ?, in_seq_no = ?, mtproto_seq = ? WHERE uid = ?");
                        sQLitePreparedStatement4.bindInteger(1, encryptedChat.seq_in);
                        sQLitePreparedStatement4.bindInteger(2, encryptedChat.seq_out);
                        sQLitePreparedStatement4.bindInteger(3, (encryptedChat.key_use_count_in << 16) | encryptedChat.key_use_count_out);
                        sQLitePreparedStatement4.bindInteger(4, encryptedChat.in_seq_no);
                        sQLitePreparedStatement4.bindInteger(5, encryptedChat.mtproto_seq);
                        sQLitePreparedStatement4.bindInteger(6, encryptedChat.id);
                        sQLitePreparedStatement4.step();
                        if (z4 && (i3 = encryptedChat.in_seq_no) != 0) {
                            long j2 = (int) (encryptedChat.id & 4294967295L);
                            SQLiteDatabase sQLiteDatabase3 = pj7Var3.b;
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
                    pj7Var3.p(e14, true);
                    if (sQLitePreparedStatement4 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement4.dispose();
                return;
            case 5:
                pj7 pj7Var4 = (pj7) this.b;
                pj7Var4.z1((gg7) this.d, this.c);
                pj7Var4.i(false);
                pl.e3(new mh7(pj7Var4, (byte) 21));
                return;
            case 6:
                e48 e48Var = (e48) this.b;
                boolean z5 = this.c;
                nl7 nl7Var = (nl7) this.d;
                if (z5) {
                    nl7Var.x(true);
                } else {
                    nl7Var.y();
                }
                e48Var.a(nl7Var);
                return;
            case 7:
                ql6 ql6Var = (ql6) this.b;
                boolean z6 = this.c;
                nl7 nl7Var2 = (nl7) this.d;
                if (z6) {
                    nl7Var2.x(true);
                } else {
                    nl7Var2.y();
                }
                ((e48) ql6Var.b).a(nl7Var2);
                return;
            case 8:
                ((b68) this.b).w1((String) this.d, this.c);
                return;
            case 9:
                q58 q58Var = (q58) this.b;
                boolean z7 = this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                b68 b68Var = q58Var.e;
                if (!z7) {
                    b68Var.Q1(true, false);
                    if (tL_error.text.equals("PASSWORD_HASH_INVALID")) {
                        b68Var.D1(true);
                        return;
                    } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        b68Var.P1(qf6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        b68Var.P1(qf6.M0(R.string.AppName, null), qf6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? qf6.G(intValue2, "Seconds", new Object[0]) : qf6.G(intValue2 / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                i4 = ((e) b68Var).currentAccount;
                ygc.h(i4).t();
                b68Var.O0 = (byte) 0;
                b68Var.V1();
                ViewGroup[] viewGroupArr = b68Var.a0;
                if (viewGroupArr == null || viewGroupArr[0].getVisibility() != 0) {
                    return;
                }
                b68Var.Z[0].requestFocus();
                pl.G3(b68Var.Z[0]);
                return;
            case 10:
                g54 g54Var = (g54) this.b;
                boolean z8 = this.c;
                h68 h68Var = (h68) this.d;
                e S = LaunchActivity.S();
                if (g54Var.a) {
                    return;
                }
                if (S == null) {
                    g54Var.f();
                    return;
                } else {
                    if (!z8) {
                        S.presentFragment(h68Var);
                        return;
                    }
                    zg0 zg0Var = new zg0();
                    zg0Var.a = true;
                    S.showAsSheet(h68Var, zg0Var);
                    return;
                }
            case 11:
                ((ke8) this.b).e0((TLObject) this.d, this.c);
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
                so8 so8Var = (so8) this.b;
                qfc qfcVar = so8Var.c;
                boolean z11 = this.c;
                ArrayList arrayList = (ArrayList) this.d;
                if (z11) {
                    arrayList = so8Var.e;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                if (qfcVar.canScrollVertically(1)) {
                    for (int i5 = 0; i5 < qfcVar.getChildCount(); i5++) {
                        if (!(qfcVar.getChildAt(i5) instanceof mn4)) {
                        }
                    }
                    return;
                }
                so8Var.a(false);
                return;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                boolean z12 = this.c;
                boolean[] zArr = (boolean[]) this.d;
                RectF rectF = ProfileActivity.a7;
                if (!z12 || profileActivity.P4 != -1) {
                    profileActivity.f4();
                    gx8 gx8Var = profileActivity.d;
                    if (gx8Var != null) {
                        gx8Var.f();
                        return;
                    }
                    return;
                }
                ku8 ku8Var = profileActivity.a0;
                if (ku8Var != null) {
                    hu8 i6 = ku8.i(7, ku8Var.a);
                    if (i6 != null && i6.s) {
                        i6.s = false;
                        ku8Var.invalidate();
                    }
                    if (zArr[0]) {
                        ku8 ku8Var2 = profileActivity.a0;
                        ku8Var2.G = true;
                        ku8Var2.o(7, false);
                        profileActivity.a0.o(9, true);
                        ku8 ku8Var3 = profileActivity.a0;
                        if (ku8Var3.G) {
                            ku8Var3.G = false;
                            ku8Var3.d();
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
                wn9 wn9Var = (wn9) this.d;
                boolean z13 = this.c;
                wn9Var.f.r3(true);
                ko9.k(eVar, z13, new ho9(wn9Var, (byte) 2));
                return;
            case 19:
                jt9 jt9Var = (jt9) this.b;
                boolean z14 = this.c;
                qs9 qs9Var = (qs9) this.d;
                if (jt9Var.f) {
                    jt9Var.F = z14;
                    Size size = z14 ? jt9Var.c : jt9Var.b;
                    jt9Var.a = size;
                    int i7 = z14 ? jt9Var.l : jt9Var.k;
                    jt9Var.j = i7;
                    jt9Var.m = z14 ? jt9Var.o : jt9Var.n;
                    tt9 tt9Var = jt9Var.N;
                    if (tt9Var != null) {
                        tt9Var.c = size;
                        tt9Var.d = i7;
                        tt9Var.v();
                        tt9Var.B = false;
                        tt9Var.A = 0L;
                    }
                    jt9Var.Q = -1L;
                    jt9Var.v0 = qs9Var;
                    jt9Var.i.b("GL dual input selected: input=" + (z14 ? 1 : 0));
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
                ((jic) this.b).a(Boolean.valueOf(this.c), (String) this.d);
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

    public /* synthetic */ tv6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
