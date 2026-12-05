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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class dw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dw6(Object obj, Object obj2, boolean z, byte b) {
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
            pl.e3(new bw8((Object) qdVar, (Object) zArr, (Object) activity, (Object) file, (byte) 2));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private final void b() {
        dp9 dp9Var = (dp9) this.b;
        ls9 ls9Var = (ls9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        ns9 ns9Var = ls9Var.w;
        Iterator it = ls9Var.I.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            os9 m = ns9Var.m(pagetablecell);
            if (m == null) {
                boolean z3 = true;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kqb.h(pagetablecell));
                if (spannableStringBuilder.length() <= 0 || (bt9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                    z3 = false;
                }
                kqb.l(pagetablecell, z2);
                if (z) {
                    if (z3) {
                        bt9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder.length() > 0) {
                    bt9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                }
                kqb.d(pagetablecell, spannableStringBuilder);
            } else if (m.b != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m.a.getText());
                boolean z4 = spannableStringBuilder2.length() > 0 && (bt9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) != 0;
                kqb.l(m.b, z2);
                if (z) {
                    if (z4) {
                        bt9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder2.length() > 0) {
                    bt9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                }
                kqb.d(m.b, spannableStringBuilder2);
                m.b(m.b);
            }
        }
        ns9Var.invalidate();
        lo9 lo9Var = ls9Var.F;
        if (lo9Var != null && ls9Var.a != null) {
            lo9Var.a();
        }
        dp9Var.O2();
    }

    private final void c() {
        ou9 ou9Var = (ou9) this.b;
        boolean z = this.c;
        vt9 vt9Var = (vt9) this.d;
        if (ou9Var.f) {
            ou9Var.F = z;
            Size size = z ? ou9Var.c : ou9Var.b;
            ou9Var.a = size;
            int i = z ? ou9Var.l : ou9Var.k;
            ou9Var.j = i;
            ou9Var.m = z ? ou9Var.o : ou9Var.n;
            yu9 yu9Var = ou9Var.N;
            if (yu9Var != null) {
                yu9Var.c = size;
                yu9Var.d = i;
                yu9Var.v();
                yu9Var.B = false;
                yu9Var.A = 0L;
            }
            ou9Var.Q = -1L;
            ou9Var.v0 = vt9Var;
            ou9Var.i.b("GL dual input selected: input=" + (z ? 1 : 0));
        }
    }

    private final void d() {
        int i;
        long cameraFlipElapsedMs;
        mc9 mc9Var = (mc9) this.b;
        bu9 bu9Var = (bu9) this.d;
        yv9 yv9Var = (yv9) mc9Var.b;
        int i2 = yv9Var.b0;
        if (i2 == 7 || i2 == 8 || i2 == 9 || i2 == 10) {
            return;
        }
        rv9 rv9Var = bu9Var.a;
        tv9 tv9Var = bu9Var.c;
        sv9 sv9Var = bu9Var.b;
        yv9Var.t = rv9Var;
        yv9Var.u = sv9Var;
        yv9Var.v = tv9Var;
        yv9Var.w = bu9Var.e;
        if (rv9Var == rv9.a) {
            if (yv9Var.f != null) {
                i = 3;
            }
            i = 1;
        } else {
            if (bu9Var.f) {
                i = 2;
            }
            i = 1;
        }
        yv9Var.c0 = i;
        yv9Var.n();
        ju9 ju9Var = yv9Var.m;
        StringBuilder sb = new StringBuilder("camera configured: facing=");
        sb.append(rv9Var);
        sb.append(", mode=");
        sb.append(sv9Var);
        sb.append(", recording=");
        sb.append(bu9Var.d);
        sb.append(", fps=");
        sb.append((int) tv9Var.a);
        sb.append(", maxZoom=");
        sb.append(yv9Var.w);
        sb.append(", flash=");
        int i3 = yv9Var.c0;
        sb.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? "null" : "SCREEN" : "TORCH" : "NONE");
        sb.append(", switch=");
        boolean z = this.c;
        sb.append(z);
        ju9Var.b(sb.toString());
        if (z || yv9Var.z) {
            yv9Var.z = false;
            r rVar = (r) yv9Var.d.b;
            rVar.r0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(rv9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            ef4.b(sb2.toString());
            rVar.q();
            yv9Var.o();
        }
    }

    private final void e() {
        esa esaVar = (esa) this.b;
        boolean z = this.c;
        fd7 fd7Var = (fd7) this.d;
        gsa gsaVar = esaVar.a;
        TL_account.inputSimBindDiagnosticEvent a = z ? esaVar.a("logout") : null;
        if (!z) {
            gsaVar.a();
            fd7Var.run();
            return;
        }
        gsaVar.g = true;
        gsaVar.c(a);
        ts9 ts9Var = new ts9(gsaVar, new boolean[1], fd7Var, (byte) 26);
        if (ConnectionsManager.getInstance(gsaVar.a).getCurrentTime() < gsaVar.f || !gsaVar.i(ts9Var)) {
            ts9Var.run();
        } else {
            Utilities.d.c(ts9Var, 5000L);
        }
    }

    private final void f() {
        ((gg2) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void g() {
        ((TwoStepVerificationActivity) this.b).n0((byte[]) this.d, this.c);
    }

    private final void h() {
        ((VideoCapturerDevice) this.b).lambda$init$4(this.c, (String) this.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:221:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:225:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:296:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0517  */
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
                sw6 sw6Var = (sw6) obj2;
                zj7 zj7Var = (zj7) obj;
                try {
                    if (zj7Var.b != 0) {
                        SQLiteDatabase sQLiteDatabase = sw6Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT info FROM bot_keyboard_topics WHERE uid = " + zj7Var.a + " AND tid = " + zj7Var.b, new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = sw6Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        queryFinalized = sQLiteDatabase2.queryFinalized("SELECT info FROM bot_keyboard WHERE uid = " + zj7Var.a, new Object[0]);
                    }
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        message = null;
                    } else {
                        message = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (message != null || z) {
                        pl.e3(new fu6(sw6Var, message, zj7Var));
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 1:
                ((sw6) obj2).E0((ArrayList) obj, z);
                return;
            case 2:
                ak7 ak7Var = (ak7) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                TLRPC.User user = userFull.user;
                long j = user != null ? user.id : userFull.id;
                if (z) {
                    try {
                        queryFinalized2 = ak7Var.b.queryFinalized("SELECT uid FROM user_settings WHERE uid = " + j, new Object[0]);
                    } catch (Exception e2) {
                        e = e2;
                        sQLitePreparedStatement = null;
                        sQLiteCursor = null;
                        try {
                            ak7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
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
                        ak7Var.p(e, true);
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
                SQLitePreparedStatement executeFast3 = ak7Var.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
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
                        executeFast = ak7Var.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                        try {
                            executeFast.bindInteger(1, userFull.folder_id);
                            executeFast.bindLong(2, j);
                            executeFast.step();
                            executeFast.dispose();
                            ak7Var.K.l(j);
                        } catch (Exception e4) {
                            e = e4;
                            sQLitePreparedStatement = executeFast;
                            sQLiteCursor = null;
                            ak7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                                return;
                            }
                            return;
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
                        executeFast = ak7Var.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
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
            case 3:
                ak7 ak7Var2 = (ak7) obj2;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj;
                try {
                    SQLiteCursor queryFinalized3 = ak7Var2.b.queryFinalized("SELECT online, inviter, links FROM chat_settings_v2 WHERE uid = " + chatFull.id, new Object[0]);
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
                        SQLitePreparedStatement executeFast4 = ak7Var2.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                                SQLiteCursor queryFinalized4 = ak7Var2.b.queryFinalized("SELECT inbox_max, outbox_max FROM dialogs WHERE did = " + (-chatFull.id), new Object[0]);
                                try {
                                    if (!queryFinalized4.next() || queryFinalized4.intValue(0) >= chatFull.read_inbox_max_id) {
                                        sQLitePreparedStatement3 = null;
                                    } else {
                                        int intValue = queryFinalized4.intValue(1);
                                        sQLitePreparedStatement3 = ak7Var2.b.executeFast("UPDATE dialogs SET unread_count = ?, inbox_max = ?, outbox_max = ? WHERE did = ?");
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
                                                ak7Var2.p(e, true);
                                                if (sQLiteCursor2 != null) {
                                                    sQLiteCursor2.dispose();
                                                }
                                                if (sQLitePreparedStatement2 != null) {
                                                    sQLitePreparedStatement2.dispose();
                                                    return;
                                                }
                                                return;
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
                                    ak7Var2.p(e, true);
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
                                    executeFast2 = ak7Var2.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                                    try {
                                        executeFast2.bindInteger(1, chatFull.folder_id);
                                        executeFast2.bindLong(2, -chatFull.id);
                                        executeFast2.step();
                                        executeFast2.dispose();
                                        ak7Var2.K.l(-chatFull.id);
                                        sQLitePreparedStatement3 = null;
                                    } catch (Exception e8) {
                                        e = e8;
                                        sQLitePreparedStatement2 = executeFast2;
                                        sQLiteCursor2 = null;
                                        ak7Var2.p(e, true);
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
                                executeFast2 = ak7Var2.b.executeFast(str);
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
            case 4:
                ak7 ak7Var3 = (ak7) obj2;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj;
                try {
                    try {
                        sQLitePreparedStatement4 = ak7Var3.b.executeFast("UPDATE enc_chats SET seq_in = ?, seq_out = ?, use_count = ?, in_seq_no = ?, mtproto_seq = ? WHERE uid = ?");
                        sQLitePreparedStatement4.bindInteger(1, encryptedChat.seq_in);
                        sQLitePreparedStatement4.bindInteger(2, encryptedChat.seq_out);
                        sQLitePreparedStatement4.bindInteger(3, (encryptedChat.key_use_count_in << 16) | encryptedChat.key_use_count_out);
                        sQLitePreparedStatement4.bindInteger(4, encryptedChat.in_seq_no);
                        sQLitePreparedStatement4.bindInteger(5, encryptedChat.mtproto_seq);
                        sQLitePreparedStatement4.bindInteger(6, encryptedChat.id);
                        sQLitePreparedStatement4.step();
                        if (z && (i3 = encryptedChat.in_seq_no) != 0) {
                            long j2 = (int) (encryptedChat.id & 4294967295L);
                            SQLiteDatabase sQLiteDatabase3 = ak7Var3.b;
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
                    ak7Var3.p(e13, true);
                    if (sQLitePreparedStatement4 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement4.dispose();
                return;
            case 5:
                ak7 ak7Var4 = (ak7) obj2;
                ak7Var4.z1((qg7) obj, z);
                ak7Var4.i(false);
                pl.e3(new xh7(ak7Var4, (byte) 21));
                return;
            case 6:
                n58 n58Var = (n58) obj2;
                yl7 yl7Var = (yl7) obj;
                if (z) {
                    yl7Var.x(true);
                } else {
                    yl7Var.y();
                }
                n58Var.a(yl7Var);
                return;
            case 7:
                am6 am6Var = (am6) obj2;
                yl7 yl7Var2 = (yl7) obj;
                if (z) {
                    yl7Var2.x(true);
                } else {
                    yl7Var2.y();
                }
                ((n58) am6Var.b).a(yl7Var2);
                return;
            case 8:
                ((k78) obj2).w1((String) obj, z);
                return;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                k78 k78Var = ((a78) obj2).e;
                if (!z) {
                    k78Var.Q1(true, false);
                    if (tL_error.text.equals("PASSWORD_HASH_INVALID")) {
                        k78Var.D1(true);
                        return;
                    } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        k78Var.P1(ag6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        k78Var.P1(ag6.M0(R.string.AppName, null), ag6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? ag6.G(intValue2, "Seconds", new Object[0]) : ag6.G(intValue2 / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                i4 = ((e) k78Var).currentAccount;
                nic.h(i4).t();
                k78Var.O0 = (byte) 0;
                k78Var.V1();
                ViewGroup[] viewGroupArr = k78Var.a0;
                if (viewGroupArr == null || viewGroupArr[0].getVisibility() != 0) {
                    return;
                }
                k78Var.Z[0].requestFocus();
                pl.G3(k78Var.Z[0]);
                return;
            case 10:
                g54 g54Var = (g54) obj2;
                q78 q78Var = (q78) obj;
                e S = LaunchActivity.S();
                if (g54Var.a) {
                    return;
                }
                if (S == null) {
                    g54Var.f();
                    return;
                } else {
                    if (!z) {
                        S.presentFragment(q78Var);
                        return;
                    }
                    zg0 zg0Var = new zg0();
                    zg0Var.a = true;
                    S.showAsSheet(q78Var, zg0Var);
                    return;
                }
            case 11:
                ((sf8) obj2).e0((TLObject) obj, z);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                View view = (View) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!z) {
                    view.setVisibility(8);
                }
                photoViewer.D2();
                return;
            case 13:
                PhotoViewer photoViewer2 = (PhotoViewer) obj2;
                String str2 = (String) obj;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (str2.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = z ? (byte) 1 : (byte) 0;
                    photoViewer2.w4 = str2;
                    return;
                }
                return;
            case 14:
                bq8 bq8Var = (bq8) obj2;
                fhc fhcVar = bq8Var.c;
                ArrayList arrayList = (ArrayList) obj;
                if (z) {
                    arrayList = bq8Var.e;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                if (fhcVar.canScrollVertically(1)) {
                    for (int i5 = 0; i5 < fhcVar.getChildCount(); i5++) {
                        if (!(fhcVar.getChildAt(i5) instanceof vn4)) {
                        }
                    }
                    return;
                }
                bq8Var.a(false);
                return;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                boolean[] zArr = (boolean[]) obj;
                RectF rectF = ProfileActivity.a7;
                if (!z || profileActivity.P4 != -1) {
                    profileActivity.f4();
                    my8 my8Var = profileActivity.d;
                    if (my8Var != null) {
                        my8Var.f();
                        return;
                    }
                    return;
                }
                rv8 rv8Var = profileActivity.a0;
                if (rv8Var != null) {
                    ov8 i6 = rv8.i(7, rv8Var.a);
                    if (i6 != null && i6.s) {
                        i6.s = false;
                        rv8Var.invalidate();
                    }
                    if (zArr[0]) {
                        rv8 rv8Var2 = profileActivity.a0;
                        rv8Var2.G = true;
                        rv8Var2.o(7, false);
                        profileActivity.a0.o(9, true);
                        rv8 rv8Var3 = profileActivity.a0;
                        if (rv8Var3.G) {
                            rv8Var3.G = false;
                            rv8Var3.d();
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
                cp9 cp9Var = (cp9) obj;
                cp9Var.f.q3(true);
                qp9.k((e) obj2, z, new np9(cp9Var, (byte) 2));
                return;
            case 19:
                c();
                return;
            case 20:
                d();
                return;
            case 21:
                ai5 ai5Var = (ai5) obj2;
                r3a r3aVar = (r3a) obj;
                if (z) {
                    kh7.s1(ai5Var.a).n0(true);
                    r3aVar.run();
                } else {
                    e S2 = LaunchActivity.S();
                    if (S2 == null) {
                        return;
                    } else {
                        S2.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(3)));
                    }
                }
                ai5Var.dismiss();
                return;
            case 22:
                ny5 ny5Var = (ny5) obj;
                ((Runnable) obj2).run();
                if (z) {
                    ny5Var.v();
                    return;
                }
                return;
            case 23:
                e();
                return;
            case 24:
                ((yjc) obj2).a(Boolean.valueOf(z), (String) obj);
                return;
            case 25:
                ((az4) obj2).a(Boolean.valueOf(z), (String) obj);
                return;
            case 26:
                f();
                return;
            case 27:
                g();
                return;
            case 28:
                h();
                return;
            default:
                irc ircVar = (irc) obj2;
                op3 op3Var = (op3) obj;
                erc ercVar = ircVar.r;
                if (ercVar != null) {
                    ercVar.detachCurrent();
                    ircVar.r.d(z);
                }
                if (op3Var != null) {
                    op3Var.run();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ dw6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
