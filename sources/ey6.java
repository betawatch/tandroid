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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ey6(Object obj, Object obj2, boolean z, byte b) {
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
            bm.f3(new cy8((Object) deVar, (Object) zArr, (Object) activity, (Object) file, (byte) 3));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private final void b() {
        e eVar = (e) this.c;
        fr9 fr9Var = (fr9) this.d;
        fr9Var.f.r3(true);
        tr9.k(eVar, this.b, new qr9(fr9Var, (byte) 2));
    }

    private final void c() {
        sw9 sw9Var = (sw9) this.c;
        boolean z = this.b;
        aw9 aw9Var = (aw9) this.d;
        if (sw9Var.f) {
            sw9Var.F = z;
            Size size = z ? sw9Var.c : sw9Var.b;
            sw9Var.a = size;
            int i = z ? sw9Var.l : sw9Var.k;
            sw9Var.j = i;
            sw9Var.m = z ? sw9Var.o : sw9Var.n;
            cx9 cx9Var = sw9Var.N;
            if (cx9Var != null) {
                cx9Var.c = size;
                cx9Var.d = i;
                cx9Var.v();
                cx9Var.B = false;
                cx9Var.A = 0L;
            }
            sw9Var.Q = -1L;
            sw9Var.v0 = aw9Var;
            sw9Var.i.b("GL dual input selected: input=" + (z ? 1 : 0));
        }
    }

    private final void d() {
        int i;
        long cameraFlipElapsedMs;
        o89 o89Var = (o89) this.c;
        gw9 gw9Var = (gw9) this.d;
        cy9 cy9Var = (cy9) o89Var.b;
        int i2 = cy9Var.b0;
        if (i2 == 7 || i2 == 8 || i2 == 9 || i2 == 10) {
            return;
        }
        vx9 vx9Var = gw9Var.a;
        xx9 xx9Var = gw9Var.c;
        wx9 wx9Var = gw9Var.b;
        cy9Var.t = vx9Var;
        cy9Var.u = wx9Var;
        cy9Var.v = xx9Var;
        cy9Var.w = gw9Var.e;
        if (vx9Var == vx9.a) {
            if (cy9Var.f != null) {
                i = 3;
            }
            i = 1;
        } else {
            if (gw9Var.f) {
                i = 2;
            }
            i = 1;
        }
        cy9Var.c0 = i;
        cy9Var.n();
        nw9 nw9Var = cy9Var.m;
        StringBuilder sb = new StringBuilder("camera configured: facing=");
        sb.append(vx9Var);
        sb.append(", mode=");
        sb.append(wx9Var);
        sb.append(", recording=");
        sb.append(gw9Var.d);
        sb.append(", fps=");
        sb.append((int) xx9Var.a);
        sb.append(", maxZoom=");
        sb.append(cy9Var.w);
        sb.append(", flash=");
        int i3 = cy9Var.c0;
        sb.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? "null" : "SCREEN" : "TORCH" : "NONE");
        sb.append(", switch=");
        boolean z = this.b;
        sb.append(z);
        nw9Var.b(sb.toString());
        if (z || cy9Var.z) {
            cy9Var.z = false;
            r rVar = (r) cy9Var.d.b;
            rVar.r0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(vx9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            zf4.b(sb2.toString());
            rVar.q();
            cy9Var.o();
        }
    }

    private final void e() {
        ek5 ek5Var = (ek5) this.c;
        ty9 ty9Var = (ty9) this.d;
        if (this.b) {
            ij7.s1(ek5Var.a).n0(true);
            ty9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            } else {
                S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.q0(3)));
            }
        }
        ek5Var.dismiss();
    }

    private final void f() {
        pua puaVar = (pua) this.c;
        boolean z = this.b;
        xe7 xe7Var = (xe7) this.d;
        rua ruaVar = puaVar.a;
        TL_account.inputSimBindDiagnosticEvent a = z ? puaVar.a("logout") : null;
        if (!z) {
            ruaVar.a();
            xe7Var.run();
            return;
        }
        ruaVar.g = true;
        ruaVar.c(a);
        aq9 aq9Var = new aq9((Object) ruaVar, (Object) new boolean[1], (Object) xe7Var, (byte) 29);
        if (ConnectionsManager.getInstance(ruaVar.a).getCurrentTime() < ruaVar.f || !ruaVar.i(aq9Var)) {
            aq9Var.run();
        } else {
            Utilities.d.c(aq9Var, 5000L);
        }
    }

    private final void g() {
        ((jmc) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void h() {
        ((wz4) this.c).a(Boolean.valueOf(this.b), (String) this.d);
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
                ((my6) obj2).E0((ArrayList) obj, z);
                return;
            case 1:
                ij7 ij7Var = (ij7) obj2;
                p48 p48Var = (p48) obj;
                if (z) {
                    ij7Var.z4 = Math.max(0, ij7Var.z4 - 1);
                    ij7Var.A4++;
                }
                if (p48Var != null) {
                    p48Var.run();
                    return;
                }
                return;
            case 2:
                wl7 wl7Var = (wl7) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                TLRPC.User user = userFull.user;
                long j = user != null ? user.id : userFull.id;
                if (z) {
                    try {
                        queryFinalized = wl7Var.b.queryFinalized("SELECT uid FROM user_settings WHERE uid = " + j, new Object[0]);
                    } catch (Exception e) {
                        e = e;
                        sQLitePreparedStatement = null;
                        sQLiteCursor = null;
                        try {
                            wl7Var.p(e, true);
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
                        wl7Var.p(e, true);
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
                SQLitePreparedStatement executeFast3 = wl7Var.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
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
                        executeFast = wl7Var.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                        try {
                            executeFast.bindInteger(1, userFull.folder_id);
                            executeFast.bindLong(2, j);
                            executeFast.step();
                            executeFast.dispose();
                            wl7Var.K.l(j);
                        } catch (Exception e3) {
                            e = e3;
                            sQLitePreparedStatement = executeFast;
                            sQLiteCursor = null;
                            wl7Var.p(e, true);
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
                        executeFast = wl7Var.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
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
                wl7 wl7Var2 = (wl7) obj2;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj;
                try {
                    SQLiteCursor queryFinalized2 = wl7Var2.b.queryFinalized("SELECT online, inviter, links FROM chat_settings_v2 WHERE uid = " + chatFull.id, new Object[0]);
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
                        SQLitePreparedStatement executeFast4 = wl7Var2.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                                SQLiteCursor queryFinalized3 = wl7Var2.b.queryFinalized("SELECT inbox_max, outbox_max FROM dialogs WHERE did = " + (-chatFull.id), new Object[0]);
                                try {
                                    if (!queryFinalized3.next() || queryFinalized3.intValue(0) >= chatFull.read_inbox_max_id) {
                                        sQLitePreparedStatement3 = null;
                                    } else {
                                        int intValue = queryFinalized3.intValue(1);
                                        sQLitePreparedStatement3 = wl7Var2.b.executeFast("UPDATE dialogs SET unread_count = ?, inbox_max = ?, outbox_max = ? WHERE did = ?");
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
                                                wl7Var2.p(e, true);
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
                                    wl7Var2.p(e, true);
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
                                    executeFast2 = wl7Var2.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                                    try {
                                        executeFast2.bindInteger(1, chatFull.folder_id);
                                        executeFast2.bindLong(2, -chatFull.id);
                                        executeFast2.step();
                                        executeFast2.dispose();
                                        wl7Var2.K.l(-chatFull.id);
                                        sQLitePreparedStatement3 = null;
                                    } catch (Exception e7) {
                                        e = e7;
                                        sQLitePreparedStatement2 = executeFast2;
                                        sQLiteCursor2 = null;
                                        wl7Var2.p(e, true);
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
                                executeFast2 = wl7Var2.b.executeFast(str);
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
                wl7 wl7Var3 = (wl7) obj2;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj;
                try {
                    try {
                        sQLitePreparedStatement4 = wl7Var3.b.executeFast("UPDATE enc_chats SET seq_in = ?, seq_out = ?, use_count = ?, in_seq_no = ?, mtproto_seq = ? WHERE uid = ?");
                        sQLitePreparedStatement4.bindInteger(1, encryptedChat.seq_in);
                        sQLitePreparedStatement4.bindInteger(2, encryptedChat.seq_out);
                        sQLitePreparedStatement4.bindInteger(3, (encryptedChat.key_use_count_in << 16) | encryptedChat.key_use_count_out);
                        sQLitePreparedStatement4.bindInteger(4, encryptedChat.in_seq_no);
                        sQLitePreparedStatement4.bindInteger(5, encryptedChat.mtproto_seq);
                        sQLitePreparedStatement4.bindInteger(6, encryptedChat.id);
                        sQLitePreparedStatement4.step();
                        if (z && (i3 = encryptedChat.in_seq_no) != 0) {
                            long j2 = (int) (encryptedChat.id & 4294967295L);
                            SQLiteDatabase sQLiteDatabase = wl7Var3.b;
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
                    wl7Var3.p(e12, true);
                    if (sQLitePreparedStatement4 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement4.dispose();
                return;
            case 5:
                wl7 wl7Var4 = (wl7) obj2;
                wl7Var4.A1((ni7) obj, z);
                wl7Var4.i(false);
                bm.f3(new uj7(wl7Var4, (byte) 21));
                return;
            case 6:
                q78 q78Var = (q78) obj2;
                un7 un7Var = (un7) obj;
                if (z) {
                    un7Var.y(true);
                } else {
                    un7Var.z();
                }
                q78Var.a(un7Var);
                return;
            case 7:
                nm6 nm6Var = (nm6) obj2;
                un7 un7Var2 = (un7) obj;
                if (z) {
                    un7Var2.y(true);
                } else {
                    un7Var2.z();
                }
                ((q78) nm6Var.b).a(un7Var2);
                return;
            case 8:
                ((o98) obj2).x1((String) obj, z);
                return;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                o98 o98Var = ((e98) obj2).e;
                if (!z) {
                    o98Var.R1(true, false);
                    if (tL_error.text.equals("PASSWORD_HASH_INVALID")) {
                        o98Var.E1(true);
                        return;
                    } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        o98Var.Q1(fi6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        o98Var.Q1(fi6.M0(R.string.AppName, null), fi6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? fi6.G(intValue2, "Seconds", new Object[0]) : fi6.G(intValue2 / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                i4 = ((e) o98Var).currentAccount;
                wkc.h(i4).t();
                o98Var.O0 = (byte) 0;
                o98Var.W1();
                ViewGroup[] viewGroupArr = o98Var.a0;
                if (viewGroupArr == null || viewGroupArr[0].getVisibility() != 0) {
                    return;
                }
                o98Var.Z[0].requestFocus();
                bm.H3(o98Var.Z[0]);
                return;
            case 10:
                a64 a64Var = (a64) obj2;
                u98 u98Var = (u98) obj;
                e S = LaunchActivity.S();
                if (a64Var.a) {
                    return;
                }
                if (S == null) {
                    a64Var.f();
                    return;
                } else {
                    if (!z) {
                        S.presentFragment(u98Var);
                        return;
                    }
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    S.showAsSheet(u98Var, kh0Var);
                    return;
                }
            case 11:
                ((wh8) obj2).f0((TLObject) obj, z);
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
                ds8 ds8Var = (ds8) obj2;
                pjc pjcVar = ds8Var.c;
                ArrayList arrayList = (ArrayList) obj;
                if (z) {
                    arrayList = ds8Var.e;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                if (pjcVar.canScrollVertically(1)) {
                    for (int i6 = 0; i6 < pjcVar.getChildCount(); i6++) {
                        if (!(pjcVar.getChildAt(i6) instanceof oo4)) {
                        }
                    }
                    return;
                }
                ds8Var.a(false);
                return;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                boolean[] zArr = (boolean[]) obj;
                RectF rectF = ProfileActivity.s7;
                if (!z || profileActivity.P4 != -1) {
                    profileActivity.q4();
                    v09 v09Var = profileActivity.d;
                    if (v09Var != null) {
                        v09Var.f();
                        return;
                    }
                    return;
                }
                sx8 sx8Var = profileActivity.a0;
                if (sx8Var != null) {
                    px8 i7 = sx8.i(7, sx8Var.a);
                    if (i7 != null && i7.s) {
                        i7.s = false;
                        sx8Var.invalidate();
                    }
                    if (zArr[0]) {
                        sx8 sx8Var2 = profileActivity.a0;
                        sx8Var2.G = true;
                        sx8Var2.o(7, false);
                        profileActivity.a0.o(9, true);
                        sx8 sx8Var3 = profileActivity.a0;
                        if (sx8Var3.G) {
                            sx8Var3.G = false;
                            sx8Var3.d();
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
                em9 em9Var = (em9) obj2;
                w05 w05Var = (w05) obj;
                em9Var.getClass();
                ArrayList arrayList2 = new ArrayList();
                ul9 ul9Var = em9Var.d;
                if (z) {
                    ArrayList arrayList3 = ul9Var.h;
                    int size = arrayList3.size();
                    while (i5 < size) {
                        Object obj3 = arrayList3.get(i5);
                        i5++;
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj3;
                        s05 s05Var = new s05();
                        int i8 = stargiftattributebackdrop.backdrop_id;
                        s05Var.a = i8;
                        s05Var.b = stargiftattributebackdrop.name;
                        s05Var.e = stargiftattributebackdrop;
                        Integer num = (Integer) ul9Var.o.get(Integer.valueOf(i8));
                        s05Var.c = num == null ? -1 : num.intValue();
                        arrayList2.add(s05Var);
                    }
                } else {
                    ArrayList arrayList4 = ul9Var.i;
                    int size2 = arrayList4.size();
                    while (i5 < size2) {
                        Object obj4 = arrayList4.get(i5);
                        i5++;
                        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj4;
                        TLRPC.Document document = stargiftattributepattern.document;
                        if (document != null) {
                            s05 s05Var2 = new s05();
                            long j3 = document.id;
                            s05Var2.a = j3;
                            s05Var2.b = stargiftattributepattern.name;
                            s05Var2.d = document;
                            Integer num2 = (Integer) ul9Var.p.get(Long.valueOf(j3));
                            s05Var2.c = num2 == null ? -1 : num2.intValue();
                            arrayList2.add(s05Var2);
                        }
                    }
                }
                w05Var.D0(arrayList2);
                return;
            case 18:
                gr9 gr9Var = (gr9) obj2;
                pu9 pu9Var = (pu9) obj;
                boolean z2 = !z;
                ru9 ru9Var = pu9Var.w;
                Iterator it = pu9Var.I.iterator();
                while (it.hasNext()) {
                    TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
                    su9 m = ru9Var.m(pagetablecell);
                    if (m == null) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wsb.h(pagetablecell));
                        Object[] objArr = spannableStringBuilder.length() > 0 && (ev9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) != 0;
                        wsb.l(pagetablecell, z2);
                        if (z) {
                            if (objArr != false) {
                                ev9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                            }
                        } else if (spannableStringBuilder.length() > 0) {
                            ev9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                        wsb.d(pagetablecell, spannableStringBuilder);
                    } else if (m.b != null) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m.a.getText());
                        Object[] objArr2 = spannableStringBuilder2.length() > 0 && (ev9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) != 0;
                        wsb.l(m.b, z2);
                        if (z) {
                            if (objArr2 != false) {
                                ev9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                            }
                        } else if (spannableStringBuilder2.length() > 0) {
                            ev9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                        }
                        wsb.d(m.b, spannableStringBuilder2);
                        m.b(m.b);
                    }
                }
                ru9Var.invalidate();
                oq9 oq9Var = pu9Var.F;
                if (oq9Var != null && pu9Var.a != null) {
                    oq9Var.a();
                }
                gr9Var.P2();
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
                q06 q06Var = (q06) obj;
                ((Runnable) obj2).run();
                if (z) {
                    q06Var.v();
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

    public /* synthetic */ ey6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
