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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rv6(Object obj, Object obj2, boolean z, byte b) {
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
        pd pdVar = (pd) this.b;
        Activity activity = (Activity) this.d;
        RectF rectF = ProfileActivity.Z6;
        try {
            File P0 = ol.P0();
            byte b = 0;
            if (P0 == null) {
                ol.d3(new bd(pdVar, b));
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
            ol.d3(new uu8((Object) pdVar, (Object) zArr, (Object) activity, (Object) file, (byte) 1));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private final void b() {
        xn9 xn9Var = (xn9) this.b;
        gr9 gr9Var = (gr9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        ir9 ir9Var = gr9Var.w;
        Iterator it = gr9Var.I.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            jr9 m = ir9Var.m(pagetablecell);
            if (m == null) {
                boolean z3 = true;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wob.h(pagetablecell));
                if (spannableStringBuilder.length() <= 0 || (vr9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                    z3 = false;
                }
                wob.l(pagetablecell, z2);
                if (z) {
                    if (z3) {
                        vr9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder.length() > 0) {
                    vr9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                }
                wob.d(pagetablecell, spannableStringBuilder);
            } else if (m.b != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m.a.getText());
                boolean z4 = spannableStringBuilder2.length() > 0 && (vr9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) != 0;
                wob.l(m.b, z2);
                if (z) {
                    if (z4) {
                        vr9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder2.length() > 0) {
                    vr9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                }
                wob.d(m.b, spannableStringBuilder2);
                m.b(m.b);
            }
        }
        ir9Var.invalidate();
        fn9 fn9Var = gr9Var.F;
        if (fn9Var != null && gr9Var.a != null) {
            fn9Var.a();
        }
        xn9Var.P2();
    }

    private final void c() {
        int i;
        long cameraFlipElapsedMs;
        xc9 xc9Var = (xc9) this.b;
        vs9 vs9Var = (vs9) this.d;
        su9 su9Var = (su9) xc9Var.b;
        int i2 = su9Var.b0;
        if (i2 == 7 || i2 == 8 || i2 == 9 || i2 == 10) {
            return;
        }
        lu9 lu9Var = vs9Var.a;
        nu9 nu9Var = vs9Var.c;
        mu9 mu9Var = vs9Var.b;
        su9Var.t = lu9Var;
        su9Var.u = mu9Var;
        su9Var.v = nu9Var;
        su9Var.w = vs9Var.e;
        if (lu9Var == lu9.a) {
            if (su9Var.f != null) {
                i = 3;
            }
            i = 1;
        } else {
            if (vs9Var.f) {
                i = 2;
            }
            i = 1;
        }
        su9Var.c0 = i;
        su9Var.n();
        dt9 dt9Var = su9Var.m;
        StringBuilder sb = new StringBuilder("camera configured: facing=");
        sb.append(lu9Var);
        sb.append(", mode=");
        sb.append(mu9Var);
        sb.append(", recording=");
        sb.append(vs9Var.d);
        sb.append(", fps=");
        sb.append((int) nu9Var.a);
        sb.append(", maxZoom=");
        sb.append(su9Var.w);
        sb.append(", flash=");
        int i3 = su9Var.c0;
        sb.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? "null" : "SCREEN" : "TORCH" : "NONE");
        sb.append(", switch=");
        boolean z = this.c;
        sb.append(z);
        dt9Var.b(sb.toString());
        if (z || su9Var.z) {
            su9Var.z = false;
            r rVar = (r) su9Var.d.b;
            rVar.r0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(lu9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            ue4.b(sb2.toString());
            rVar.q();
            su9Var.o();
        }
    }

    private final void d() {
        qh5 qh5Var = (qh5) this.b;
        zo9 zo9Var = (zo9) this.d;
        if (this.c) {
            yg7.s1(qh5Var.a).n0(true);
            zo9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            } else {
                S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(3)));
            }
        }
        qh5Var.dismiss();
    }

    private final void e() {
        Runnable runnable = (Runnable) this.b;
        by5 by5Var = (by5) this.d;
        runnable.run();
        if (this.c) {
            by5Var.v();
        }
    }

    private final void f() {
        ((qy4) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void g() {
        ((gg2) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void h() {
        ((TwoStepVerificationActivity) this.b).n0((byte[]) this.d, this.c);
    }

    private final void i() {
        ((VideoCapturerDevice) this.b).lambda$init$4(this.c, (String) this.d);
    }

    private final void j() {
        spc spcVar = (spc) this.b;
        np3 np3Var = (np3) this.d;
        opc opcVar = spcVar.r;
        if (opcVar != null) {
            opcVar.detachCurrent();
            spcVar.r.d(this.c);
        }
        if (np3Var != null) {
            np3Var.run();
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
                gw6 gw6Var = (gw6) this.b;
                nj7 nj7Var = (nj7) this.d;
                boolean z = this.c;
                try {
                    if (nj7Var.b != 0) {
                        SQLiteDatabase sQLiteDatabase = gw6Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        r6 = 0;
                        sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT info FROM bot_keyboard_topics WHERE uid = " + nj7Var.a + " AND tid = " + nj7Var.b, new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = gw6Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        r6 = 0;
                        sQLiteCursor = sQLiteDatabase2.queryFinalized("SELECT info FROM bot_keyboard WHERE uid = " + nj7Var.a, new Object[0]);
                    }
                    if (!sQLiteCursor.next() || sQLiteCursor.isNull(r6) || (byteBufferValue = sQLiteCursor.byteBufferValue(r6)) == 0) {
                        message = null;
                    } else {
                        message = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r6), r6);
                        byteBufferValue.reuse();
                    }
                    sQLiteCursor.dispose();
                    if (message != null || z) {
                        ol.d3(new tt6(gw6Var, message, nj7Var));
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 1:
                ((gw6) this.b).E0((ArrayList) this.d, this.c);
                return;
            case 2:
                oj7 oj7Var = (oj7) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                boolean z2 = this.c;
                TLRPC.User user = userFull.user;
                long j = user != null ? user.id : userFull.id;
                if (z2) {
                    try {
                        SQLiteCursor queryFinalized = oj7Var.b.queryFinalized("SELECT uid FROM user_settings WHERE uid = " + j, new Object[0]);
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
                                oj7Var.p(e, true);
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
                        oj7Var.p(e, true);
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
                SQLitePreparedStatement executeFast = oj7Var.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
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
                        SQLitePreparedStatement executeFast2 = oj7Var.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                        try {
                            executeFast2.bindInteger(1, userFull.folder_id);
                            executeFast2.bindLong(2, j);
                            executeFast2.step();
                            executeFast2.dispose();
                            oj7Var.K.l(j);
                        } catch (Exception e4) {
                            e = e4;
                            sQLitePreparedStatement = executeFast2;
                            sQLiteCursor2 = null;
                            oj7Var.p(e, true);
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
                        SQLitePreparedStatement executeFast3 = oj7Var.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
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
                            oj7Var.p(e, true);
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
                oj7 oj7Var2 = (oj7) this.b;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                boolean z3 = this.c;
                try {
                    SQLiteCursor queryFinalized2 = oj7Var2.b.queryFinalized("SELECT online, inviter, links FROM chat_settings_v2 WHERE uid = " + chatFull.id, new Object[0]);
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
                        SQLitePreparedStatement executeFast4 = oj7Var2.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                                queryFinalized2 = oj7Var2.b.queryFinalized("SELECT inbox_max, outbox_max FROM dialogs WHERE did = " + (-chatFull.id), new Object[0]);
                                if (!queryFinalized2.next() || queryFinalized2.intValue(0) >= chatFull.read_inbox_max_id) {
                                    sQLitePreparedStatement3 = null;
                                } else {
                                    int intValue = queryFinalized2.intValue(1);
                                    sQLitePreparedStatement3 = oj7Var2.b.executeFast("UPDATE dialogs SET unread_count = ?, inbox_max = ?, outbox_max = ? WHERE did = ?");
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
                                            oj7Var2.p(e, true);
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
                                    SQLitePreparedStatement executeFast5 = oj7Var2.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                                    try {
                                        executeFast5.bindInteger(1, chatFull.folder_id);
                                        executeFast5.bindLong(2, -chatFull.id);
                                        executeFast5.step();
                                        executeFast5.dispose();
                                        oj7Var2.K.l(-chatFull.id);
                                        sQLitePreparedStatement3 = null;
                                    } catch (Exception e8) {
                                        e = e8;
                                        sQLitePreparedStatement2 = executeFast5;
                                        sQLiteCursor3 = null;
                                        oj7Var2.p(e, true);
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
                                SQLitePreparedStatement executeFast6 = oj7Var2.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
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
                                    oj7Var2.p(e, true);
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
                        oj7Var2.p(e, true);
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
                oj7 oj7Var3 = (oj7) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.d;
                boolean z4 = this.c;
                try {
                    try {
                        sQLitePreparedStatement4 = oj7Var3.b.executeFast("UPDATE enc_chats SET seq_in = ?, seq_out = ?, use_count = ?, in_seq_no = ?, mtproto_seq = ? WHERE uid = ?");
                        sQLitePreparedStatement4.bindInteger(1, encryptedChat.seq_in);
                        sQLitePreparedStatement4.bindInteger(2, encryptedChat.seq_out);
                        sQLitePreparedStatement4.bindInteger(3, (encryptedChat.key_use_count_in << 16) | encryptedChat.key_use_count_out);
                        sQLitePreparedStatement4.bindInteger(4, encryptedChat.in_seq_no);
                        sQLitePreparedStatement4.bindInteger(5, encryptedChat.mtproto_seq);
                        sQLitePreparedStatement4.bindInteger(6, encryptedChat.id);
                        sQLitePreparedStatement4.step();
                        if (z4 && (i3 = encryptedChat.in_seq_no) != 0) {
                            long j2 = (int) (encryptedChat.id & 4294967295L);
                            SQLiteDatabase sQLiteDatabase3 = oj7Var3.b;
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
                    oj7Var3.p(e14, true);
                    if (sQLitePreparedStatement4 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement4.dispose();
                return;
            case 5:
                oj7 oj7Var4 = (oj7) this.b;
                oj7Var4.y1((eg7) this.d, this.c);
                oj7Var4.i(false);
                ol.d3(new kh7(oj7Var4, (byte) 20));
                return;
            case 6:
                d48 d48Var = (d48) this.b;
                boolean z5 = this.c;
                ml7 ml7Var = (ml7) this.d;
                if (z5) {
                    ml7Var.x(true);
                } else {
                    ml7Var.y();
                }
                d48Var.a(ml7Var);
                return;
            case 7:
                ol6 ol6Var = (ol6) this.b;
                boolean z6 = this.c;
                ml7 ml7Var2 = (ml7) this.d;
                if (z6) {
                    ml7Var2.x(true);
                } else {
                    ml7Var2.y();
                }
                ((d48) ol6Var.b).a(ml7Var2);
                return;
            case 8:
                ((a68) this.b).w1((String) this.d, this.c);
                return;
            case 9:
                p58 p58Var = (p58) this.b;
                boolean z7 = this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                a68 a68Var = p58Var.e;
                if (!z7) {
                    a68Var.Q1(true, false);
                    if (tL_error.text.equals("PASSWORD_HASH_INVALID")) {
                        a68Var.D1(true);
                        return;
                    } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        a68Var.P1(of6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        a68Var.P1(of6.M0(R.string.AppName, null), of6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? of6.G(intValue2, "Seconds", new Object[0]) : of6.G(intValue2 / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                i4 = ((e) a68Var).currentAccount;
                xgc.h(i4).t();
                a68Var.O0 = (byte) 0;
                a68Var.V1();
                ViewGroup[] viewGroupArr = a68Var.a0;
                if (viewGroupArr == null || viewGroupArr[0].getVisibility() != 0) {
                    return;
                }
                a68Var.Z[0].requestFocus();
                ol.F3(a68Var.Z[0]);
                return;
            case 10:
                f54 f54Var = (f54) this.b;
                boolean z8 = this.c;
                g68 g68Var = (g68) this.d;
                e S = LaunchActivity.S();
                if (f54Var.a) {
                    return;
                }
                if (S == null) {
                    f54Var.f();
                    return;
                } else {
                    if (!z8) {
                        S.presentFragment(g68Var);
                        return;
                    }
                    yg0 yg0Var = new yg0();
                    yg0Var.a = true;
                    S.showAsSheet(g68Var, yg0Var);
                    return;
                }
            case 11:
                ((je8) this.b).e0((TLObject) this.d, this.c);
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
                ro8 ro8Var = (ro8) this.b;
                pfc pfcVar = ro8Var.c;
                boolean z11 = this.c;
                ArrayList arrayList = (ArrayList) this.d;
                if (z11) {
                    arrayList = ro8Var.e;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                if (pfcVar.canScrollVertically(1)) {
                    for (int i5 = 0; i5 < pfcVar.getChildCount(); i5++) {
                        if (!(pfcVar.getChildAt(i5) instanceof kn4)) {
                        }
                    }
                    return;
                }
                ro8Var.a(false);
                return;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                boolean z12 = this.c;
                boolean[] zArr = (boolean[]) this.d;
                RectF rectF = ProfileActivity.Z6;
                if (!z12 || profileActivity.P4 != -1) {
                    profileActivity.f4();
                    fx8 fx8Var = profileActivity.d;
                    if (fx8Var != null) {
                        fx8Var.f();
                        return;
                    }
                    return;
                }
                ju8 ju8Var = profileActivity.a0;
                if (ju8Var != null) {
                    gu8 i6 = ju8.i(7, ju8Var.a);
                    if (i6 != null && i6.s) {
                        i6.s = false;
                        ju8Var.invalidate();
                    }
                    if (zArr[0]) {
                        ju8 ju8Var2 = profileActivity.a0;
                        ju8Var2.G = true;
                        ju8Var2.o(7, false);
                        profileActivity.a0.o(9, true);
                        ju8 ju8Var3 = profileActivity.a0;
                        if (ju8Var3.G) {
                            ju8Var3.G = false;
                            ju8Var3.d();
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
                it9 it9Var = (it9) this.b;
                boolean z14 = this.c;
                ps9 ps9Var = (ps9) this.d;
                if (it9Var.f) {
                    it9Var.F = z14;
                    Size size = z14 ? it9Var.c : it9Var.b;
                    it9Var.a = size;
                    int i7 = z14 ? it9Var.l : it9Var.k;
                    it9Var.j = i7;
                    it9Var.m = z14 ? it9Var.o : it9Var.n;
                    st9 st9Var = it9Var.N;
                    if (st9Var != null) {
                        st9Var.c = size;
                        st9Var.d = i7;
                        st9Var.v();
                        st9Var.B = false;
                        st9Var.A = 0L;
                    }
                    it9Var.Q = -1L;
                    it9Var.v0 = ps9Var;
                    it9Var.i.b("GL dual input selected: input=" + (z14 ? 1 : 0));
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
                ((iic) this.b).a(Boolean.valueOf(this.c), (String) this.d);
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

    public /* synthetic */ rv6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
