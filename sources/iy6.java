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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ iy6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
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
        de deVar = (de) this.c;
        Activity activity = (Activity) this.d;
        RectF rectF = ProfileActivity.s7;
        try {
            File Q0 = bm.Q0();
            byte b = 0;
            if (Q0 == null) {
                bm.f3(new fd(deVar, b));
                return;
            }
            File file = new File(Q0, "logs.zip");
            if (file.exists()) {
                file.delete();
            }
            ArrayList arrayList = new ArrayList();
            for (File file2 : Q0.listFiles()) {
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
                        if ((file5.getName().contains("cache4") || ((!this.b && !file5.getName().contains("_mtproto")) || currentTimeMillis - file5.lastModified() <= 86400000)) && file5.exists() && !file5.isDirectory()) {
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
            bm.f3(new gy8((Object) deVar, (Object) zArr, (Object) activity, (Object) file, (byte) 3));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private final void b() {
        e eVar = (e) this.c;
        jr9 jr9Var = (jr9) this.d;
        jr9Var.f.r3(true);
        xr9.k(eVar, this.b, new ur9(jr9Var, (byte) 2));
    }

    private final void c() {
        ww9 ww9Var = (ww9) this.c;
        boolean z = this.b;
        ew9 ew9Var = (ew9) this.d;
        if (ww9Var.f) {
            ww9Var.F = z;
            Size size = z ? ww9Var.c : ww9Var.b;
            ww9Var.a = size;
            int i = z ? ww9Var.l : ww9Var.k;
            ww9Var.j = i;
            ww9Var.m = z ? ww9Var.o : ww9Var.n;
            gx9 gx9Var = ww9Var.N;
            if (gx9Var != null) {
                gx9Var.c = size;
                gx9Var.d = i;
                gx9Var.v();
                gx9Var.B = false;
                gx9Var.A = 0L;
            }
            ww9Var.Q = -1L;
            ww9Var.v0 = ew9Var;
            ww9Var.i.b("GL dual input selected: input=" + (z ? 1 : 0));
        }
    }

    private final void d() {
        int i;
        long cameraFlipElapsedMs;
        s89 s89Var = (s89) this.c;
        kw9 kw9Var = (kw9) this.d;
        gy9 gy9Var = (gy9) s89Var.b;
        int i2 = gy9Var.b0;
        if (i2 == 7 || i2 == 8 || i2 == 9 || i2 == 10) {
            return;
        }
        zx9 zx9Var = kw9Var.a;
        by9 by9Var = kw9Var.c;
        ay9 ay9Var = kw9Var.b;
        gy9Var.t = zx9Var;
        gy9Var.u = ay9Var;
        gy9Var.v = by9Var;
        gy9Var.w = kw9Var.e;
        if (zx9Var == zx9.a) {
            if (gy9Var.f != null) {
                i = 3;
            }
            i = 1;
        } else {
            if (kw9Var.f) {
                i = 2;
            }
            i = 1;
        }
        gy9Var.c0 = i;
        gy9Var.n();
        rw9 rw9Var = gy9Var.m;
        StringBuilder sb = new StringBuilder("camera configured: facing=");
        sb.append(zx9Var);
        sb.append(", mode=");
        sb.append(ay9Var);
        sb.append(", recording=");
        sb.append(kw9Var.d);
        sb.append(", fps=");
        sb.append((int) by9Var.a);
        sb.append(", maxZoom=");
        sb.append(gy9Var.w);
        sb.append(", flash=");
        int i3 = gy9Var.c0;
        sb.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? "null" : "SCREEN" : "TORCH" : "NONE");
        sb.append(", switch=");
        boolean z = this.b;
        sb.append(z);
        rw9Var.b(sb.toString());
        if (z || gy9Var.z) {
            gy9Var.z = false;
            r rVar = (r) gy9Var.d.b;
            rVar.r0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(zx9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            cg4.b(sb2.toString());
            rVar.q();
            gy9Var.o();
        }
    }

    private final void e() {
        hk5 hk5Var = (hk5) this.c;
        uy9 uy9Var = (uy9) this.d;
        if (this.b) {
            mj7.s1(hk5Var.a).n0(true);
            uy9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            } else {
                S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.q0(3)));
            }
        }
        hk5Var.dismiss();
    }

    private final void f() {
        tua tuaVar = (tua) this.c;
        boolean z = this.b;
        bf7 bf7Var = (bf7) this.d;
        vua vuaVar = tuaVar.a;
        TL_account.inputSimBindDiagnosticEvent a = z ? tuaVar.a("logout") : null;
        if (!z) {
            vuaVar.a();
            bf7Var.run();
            return;
        }
        vuaVar.g = true;
        vuaVar.c(a);
        fq9 fq9Var = new fq9((Object) vuaVar, (Object) new boolean[1], (Object) bf7Var, (byte) 29);
        if (ConnectionsManager.getInstance(vuaVar.a).getCurrentTime() < vuaVar.f || !vuaVar.i(fq9Var)) {
            fq9Var.run();
        } else {
            Utilities.d.c(fq9Var, 5000L);
        }
    }

    private final void g() {
        ((smc) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void h() {
        ((zz4) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void i() {
        ((xg2) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void j() {
        ((TwoStepVerificationActivity) this.c).o0((byte[]) this.d, this.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:287:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:358:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0615  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor queryFinalized;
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
        int i5 = 0;
        Object obj = this.d;
        boolean z = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((qy6) obj2).E0((ArrayList) obj, z);
                return;
            case 1:
                mj7 mj7Var = (mj7) obj2;
                h28 h28Var = (h28) obj;
                if (z) {
                    mj7Var.z4 = Math.max(0, mj7Var.z4 - 1);
                    mj7Var.A4++;
                }
                if (h28Var != null) {
                    h28Var.run();
                    return;
                }
                return;
            case 2:
                am7 am7Var = (am7) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                TLRPC.User user = userFull.user;
                long j = user != null ? user.id : userFull.id;
                if (z) {
                    try {
                        queryFinalized = am7Var.b.queryFinalized("SELECT uid FROM user_settings WHERE uid = " + j, new Object[0]);
                    } catch (Exception e) {
                        e = e;
                        sQLitePreparedStatement = null;
                        sQLiteCursor = null;
                        try {
                            am7Var.p(e, true);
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
                        boolean next = queryFinalized.next();
                        queryFinalized.dispose();
                        if (!next) {
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor = queryFinalized;
                        sQLitePreparedStatement = null;
                        am7Var.p(e, true);
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor = queryFinalized;
                        sQLitePreparedStatement = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                }
                SQLitePreparedStatement executeFast3 = am7Var.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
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
                        executeFast = am7Var.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                        try {
                            executeFast.bindInteger(1, userFull.folder_id);
                            executeFast.bindLong(2, j);
                            executeFast.step();
                            executeFast.dispose();
                            am7Var.K.l(j);
                        } catch (Exception e3) {
                            e = e3;
                            sQLitePreparedStatement = executeFast;
                            sQLiteCursor = null;
                            am7Var.p(e, true);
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
                        executeFast = am7Var.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
                        executeFast.bindInteger(1, userFull.ttl_period);
                        executeFast.bindLong(2, j);
                        executeFast.step();
                        executeFast.dispose();
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    e = e4;
                    sQLitePreparedStatement = executeFast3;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = executeFast3;
                }
            case 3:
                am7 am7Var2 = (am7) obj2;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj;
                try {
                    SQLiteCursor queryFinalized2 = am7Var2.b.queryFinalized("SELECT online, inviter, links FROM chat_settings_v2 WHERE uid = " + chatFull.id, new Object[0]);
                    try {
                        if (queryFinalized2.next()) {
                            i = queryFinalized2.intValue(0);
                            str = "UPDATE dialogs SET ttl_period = ? WHERE did = ?";
                            chatFull.inviterId = queryFinalized2.longValue(1);
                            i2 = queryFinalized2.intValue(2);
                        } else {
                            str = "UPDATE dialogs SET ttl_period = ? WHERE did = ?";
                            i = -1;
                            i2 = 0;
                        }
                        queryFinalized2.dispose();
                        if (z && i == -1) {
                            return;
                        }
                        if (i >= 0 && (chatFull.flags & TLObject.FLAG_13) == 0) {
                            chatFull.online_count = i;
                        }
                        if (i2 >= 0) {
                            chatFull.invitesCount = i2;
                        }
                        SQLitePreparedStatement executeFast4 = am7Var2.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                                SQLiteCursor queryFinalized3 = am7Var2.b.queryFinalized("SELECT inbox_max, outbox_max FROM dialogs WHERE did = " + (-chatFull.id), new Object[0]);
                                try {
                                    if (!queryFinalized3.next() || queryFinalized3.intValue(0) >= chatFull.read_inbox_max_id) {
                                        sQLitePreparedStatement3 = null;
                                    } else {
                                        int intValue = queryFinalized3.intValue(1);
                                        sQLitePreparedStatement3 = am7Var2.b.executeFast("UPDATE dialogs SET unread_count = ?, inbox_max = ?, outbox_max = ? WHERE did = ?");
                                        try {
                                            sQLitePreparedStatement3.bindInteger(1, chatFull.unread_count);
                                            sQLitePreparedStatement3.bindInteger(2, chatFull.read_inbox_max_id);
                                            sQLitePreparedStatement3.bindInteger(3, Math.max(intValue, chatFull.read_outbox_max_id));
                                            sQLitePreparedStatement3.bindLong(4, -chatFull.id);
                                            sQLitePreparedStatement3.step();
                                            sQLitePreparedStatement3.dispose();
                                        } catch (Exception e5) {
                                            e = e5;
                                            sQLiteCursor2 = queryFinalized3;
                                            sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                            try {
                                                am7Var2.p(e, true);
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
                                            sQLiteCursor2 = queryFinalized3;
                                            sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                            if (sQLiteCursor2 != null) {
                                            }
                                            if (sQLitePreparedStatement2 != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    queryFinalized3.dispose();
                                } catch (Exception e6) {
                                    e = e6;
                                    sQLiteCursor2 = queryFinalized3;
                                    sQLitePreparedStatement2 = null;
                                    am7Var2.p(e, true);
                                    if (sQLiteCursor2 != null) {
                                    }
                                    if (sQLitePreparedStatement2 != null) {
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    sQLiteCursor2 = queryFinalized3;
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
                                    executeFast2 = am7Var2.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                                    try {
                                        executeFast2.bindInteger(1, chatFull.folder_id);
                                        executeFast2.bindLong(2, -chatFull.id);
                                        executeFast2.step();
                                        executeFast2.dispose();
                                        am7Var2.K.l(-chatFull.id);
                                        sQLitePreparedStatement3 = null;
                                    } catch (Exception e7) {
                                        e = e7;
                                        sQLitePreparedStatement2 = executeFast2;
                                        sQLiteCursor2 = null;
                                        am7Var2.p(e, true);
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
                                executeFast2 = am7Var2.b.executeFast(str);
                                executeFast2.bindInteger(1, chatFull.ttl_period);
                                executeFast2.bindLong(2, -chatFull.id);
                                executeFast2.step();
                                executeFast2.dispose();
                                return;
                            } catch (Exception e8) {
                                e = e8;
                                sQLitePreparedStatement2 = sQLitePreparedStatement3;
                            } catch (Throwable th10) {
                                th = th10;
                                sQLitePreparedStatement2 = sQLitePreparedStatement3;
                            }
                        } catch (Exception e9) {
                            e = e9;
                            sQLitePreparedStatement2 = executeFast4;
                        } catch (Throwable th11) {
                            th = th11;
                            sQLitePreparedStatement2 = executeFast4;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        sQLiteCursor2 = queryFinalized2;
                    } catch (Throwable th12) {
                        th = th12;
                        sQLiteCursor2 = queryFinalized2;
                    }
                } catch (Exception e11) {
                    e = e11;
                    sQLiteCursor2 = null;
                } catch (Throwable th13) {
                    th = th13;
                    sQLiteCursor2 = null;
                }
                break;
            case 4:
                am7 am7Var3 = (am7) obj2;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj;
                try {
                    try {
                        sQLitePreparedStatement4 = am7Var3.b.executeFast("UPDATE enc_chats SET seq_in = ?, seq_out = ?, use_count = ?, in_seq_no = ?, mtproto_seq = ? WHERE uid = ?");
                        sQLitePreparedStatement4.bindInteger(1, encryptedChat.seq_in);
                        sQLitePreparedStatement4.bindInteger(2, encryptedChat.seq_out);
                        sQLitePreparedStatement4.bindInteger(3, (encryptedChat.key_use_count_in << 16) | encryptedChat.key_use_count_out);
                        sQLitePreparedStatement4.bindInteger(4, encryptedChat.in_seq_no);
                        sQLitePreparedStatement4.bindInteger(5, encryptedChat.mtproto_seq);
                        sQLitePreparedStatement4.bindInteger(6, encryptedChat.id);
                        sQLitePreparedStatement4.step();
                        if (z && (i3 = encryptedChat.in_seq_no) != 0) {
                            long j2 = (int) (encryptedChat.id & 4294967295L);
                            SQLiteDatabase sQLiteDatabase = am7Var3.b;
                            Locale locale = Locale.US;
                            sQLiteDatabase.executeFast("DELETE FROM messages_v2 WHERE mid IN (SELECT m.mid FROM messages_v2 as m LEFT JOIN messages_seq as s ON m.mid = s.mid WHERE m.uid = " + j2 + " AND m.date = 0 AND m.mid < 0 AND s.seq_out <= " + i3 + ") AND uid = " + j2).stepThis().dispose();
                        }
                    } catch (Throwable th14) {
                        if (sQLitePreparedStatement4 != null) {
                            sQLitePreparedStatement4.dispose();
                        }
                        throw th14;
                    }
                } catch (Exception e12) {
                    am7Var3.p(e12, true);
                    if (sQLitePreparedStatement4 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement4.dispose();
                return;
            case 5:
                am7 am7Var4 = (am7) obj2;
                am7Var4.B1((ri7) obj, z);
                am7Var4.i(false);
                bm.f3(new yj7(am7Var4, (byte) 22));
                return;
            case 6:
                u78 u78Var = (u78) obj2;
                yn7 yn7Var = (yn7) obj;
                if (z) {
                    yn7Var.y(true);
                } else {
                    yn7Var.z();
                }
                u78Var.a(yn7Var);
                return;
            case 7:
                qm6 qm6Var = (qm6) obj2;
                yn7 yn7Var2 = (yn7) obj;
                if (z) {
                    yn7Var2.y(true);
                } else {
                    yn7Var2.z();
                }
                ((u78) qm6Var.b).a(yn7Var2);
                return;
            case 8:
                ((s98) obj2).x1((String) obj, z);
                return;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                s98 s98Var = ((i98) obj2).e;
                if (!z) {
                    s98Var.R1(true, false);
                    if (tL_error.text.equals("PASSWORD_HASH_INVALID")) {
                        s98Var.E1(true);
                        return;
                    } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        s98Var.Q1(ii6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        s98Var.Q1(ii6.M0(R.string.AppName, null), ii6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? ii6.G(intValue2, "Seconds", new Object[0]) : ii6.G(intValue2 / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                i4 = ((e) s98Var).currentAccount;
                glc.h(i4).t();
                s98Var.O0 = (byte) 0;
                s98Var.W1();
                ViewGroup[] viewGroupArr = s98Var.a0;
                if (viewGroupArr == null || viewGroupArr[0].getVisibility() != 0) {
                    return;
                }
                s98Var.Z[0].requestFocus();
                bm.H3(s98Var.Z[0]);
                return;
            case 10:
                d64 d64Var = (d64) obj2;
                y98 y98Var = (y98) obj;
                e S = LaunchActivity.S();
                if (d64Var.a) {
                    return;
                }
                if (S == null) {
                    d64Var.f();
                    return;
                } else {
                    if (!z) {
                        S.presentFragment(y98Var);
                        return;
                    }
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    S.showAsSheet(y98Var, kh0Var);
                    return;
                }
            case 11:
                ((ai8) obj2).f0((TLObject) obj, z);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                View view = (View) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (!z) {
                    view.setVisibility(8);
                }
                photoViewer.D2();
                return;
            case 13:
                PhotoViewer photoViewer2 = (PhotoViewer) obj2;
                String str2 = (String) obj;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (str2.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = z ? (byte) 1 : (byte) 0;
                    photoViewer2.w4 = str2;
                    return;
                }
                return;
            case 14:
                hs8 hs8Var = (hs8) obj2;
                yjc yjcVar = hs8Var.c;
                ArrayList arrayList = (ArrayList) obj;
                if (z) {
                    arrayList = hs8Var.e;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                if (yjcVar.canScrollVertically(1)) {
                    for (int i6 = 0; i6 < yjcVar.getChildCount(); i6++) {
                        if (!(yjcVar.getChildAt(i6) instanceof ro4)) {
                        }
                    }
                    return;
                }
                hs8Var.a(false);
                return;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                boolean[] zArr = (boolean[]) obj;
                RectF rectF = ProfileActivity.s7;
                if (!z || profileActivity.P4 != -1) {
                    profileActivity.q4();
                    z09 z09Var = profileActivity.d;
                    if (z09Var != null) {
                        z09Var.f();
                        return;
                    }
                    return;
                }
                wx8 wx8Var = profileActivity.a0;
                if (wx8Var != null) {
                    tx8 i7 = wx8.i(7, wx8Var.a);
                    if (i7 != null && i7.s) {
                        i7.s = false;
                        wx8Var.invalidate();
                    }
                    if (zArr[0]) {
                        wx8 wx8Var2 = profileActivity.a0;
                        wx8Var2.G = true;
                        wx8Var2.o(7, false);
                        profileActivity.a0.o(9, true);
                        wx8 wx8Var3 = profileActivity.a0;
                        if (wx8Var3.G) {
                            wx8Var3.G = false;
                            wx8Var3.d();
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
                im9 im9Var = (im9) obj2;
                z05 z05Var = (z05) obj;
                im9Var.getClass();
                ArrayList arrayList2 = new ArrayList();
                yl9 yl9Var = im9Var.d;
                if (z) {
                    ArrayList arrayList3 = yl9Var.h;
                    int size = arrayList3.size();
                    while (i5 < size) {
                        Object obj3 = arrayList3.get(i5);
                        i5++;
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj3;
                        v05 v05Var = new v05();
                        int i8 = stargiftattributebackdrop.backdrop_id;
                        v05Var.a = i8;
                        v05Var.b = stargiftattributebackdrop.name;
                        v05Var.e = stargiftattributebackdrop;
                        Integer num = (Integer) yl9Var.o.get(Integer.valueOf(i8));
                        v05Var.c = num == null ? -1 : num.intValue();
                        arrayList2.add(v05Var);
                    }
                } else {
                    ArrayList arrayList4 = yl9Var.i;
                    int size2 = arrayList4.size();
                    while (i5 < size2) {
                        Object obj4 = arrayList4.get(i5);
                        i5++;
                        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj4;
                        TLRPC.Document document = stargiftattributepattern.document;
                        if (document != null) {
                            v05 v05Var2 = new v05();
                            long j3 = document.id;
                            v05Var2.a = j3;
                            v05Var2.b = stargiftattributepattern.name;
                            v05Var2.d = document;
                            Integer num2 = (Integer) yl9Var.p.get(Long.valueOf(j3));
                            v05Var2.c = num2 == null ? -1 : num2.intValue();
                            arrayList2.add(v05Var2);
                        }
                    }
                }
                z05Var.D0(arrayList2);
                return;
            case 18:
                kr9 kr9Var = (kr9) obj2;
                tu9 tu9Var = (tu9) obj;
                boolean z2 = !z;
                vu9 vu9Var = tu9Var.w;
                Iterator it = tu9Var.I.iterator();
                while (it.hasNext()) {
                    TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
                    wu9 m = vu9Var.m(pagetablecell);
                    if (m == null) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gtb.h(pagetablecell));
                        Object[] objArr = spannableStringBuilder.length() > 0 && (iv9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) != 0;
                        gtb.l(pagetablecell, z2);
                        if (z) {
                            if (objArr != false) {
                                iv9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                            }
                        } else if (spannableStringBuilder.length() > 0) {
                            iv9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                        gtb.d(pagetablecell, spannableStringBuilder);
                    } else if (m.b != null) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m.a.getText());
                        Object[] objArr2 = spannableStringBuilder2.length() > 0 && (iv9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) != 0;
                        gtb.l(m.b, z2);
                        if (z) {
                            if (objArr2 != false) {
                                iv9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                            }
                        } else if (spannableStringBuilder2.length() > 0) {
                            iv9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                        }
                        gtb.d(m.b, spannableStringBuilder2);
                        m.b(m.b);
                    }
                }
                vu9Var.invalidate();
                sq9 sq9Var = tu9Var.F;
                if (sq9Var != null && tu9Var.a != null) {
                    sq9Var.a();
                }
                kr9Var.P2();
                return;
            case 19:
                b();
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
                t06 t06Var = (t06) obj;
                ((Runnable) obj2).run();
                if (z) {
                    t06Var.v();
                    return;
                }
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
                ((VideoCapturerDevice) obj2).lambda$init$4(z, (String) obj);
                return;
        }
    }

    public /* synthetic */ iy6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
