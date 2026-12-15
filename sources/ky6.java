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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ky6(Object obj, Object obj2, boolean z, byte b) {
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
            bm.f3(new iy8((Object) deVar, (Object) zArr, (Object) activity, (Object) file, (byte) 3));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private final void b() {
        e eVar = (e) this.c;
        lr9 lr9Var = (lr9) this.d;
        lr9Var.f.r3(true);
        zr9.k(eVar, this.b, new wr9(lr9Var, (byte) 2));
    }

    private final void c() {
        yw9 yw9Var = (yw9) this.c;
        boolean z = this.b;
        gw9 gw9Var = (gw9) this.d;
        if (yw9Var.f) {
            yw9Var.F = z;
            Size size = z ? yw9Var.c : yw9Var.b;
            yw9Var.a = size;
            int i = z ? yw9Var.l : yw9Var.k;
            yw9Var.j = i;
            yw9Var.m = z ? yw9Var.o : yw9Var.n;
            ix9 ix9Var = yw9Var.N;
            if (ix9Var != null) {
                ix9Var.c = size;
                ix9Var.d = i;
                ix9Var.v();
                ix9Var.B = false;
                ix9Var.A = 0L;
            }
            yw9Var.Q = -1L;
            yw9Var.v0 = gw9Var;
            yw9Var.i.b("GL dual input selected: input=" + (z ? 1 : 0));
        }
    }

    private final void d() {
        int i;
        long cameraFlipElapsedMs;
        u89 u89Var = (u89) this.c;
        mw9 mw9Var = (mw9) this.d;
        iy9 iy9Var = (iy9) u89Var.b;
        int i2 = iy9Var.b0;
        if (i2 == 7 || i2 == 8 || i2 == 9 || i2 == 10) {
            return;
        }
        by9 by9Var = mw9Var.a;
        dy9 dy9Var = mw9Var.c;
        cy9 cy9Var = mw9Var.b;
        iy9Var.t = by9Var;
        iy9Var.u = cy9Var;
        iy9Var.v = dy9Var;
        iy9Var.w = mw9Var.e;
        if (by9Var == by9.a) {
            if (iy9Var.f != null) {
                i = 3;
            }
            i = 1;
        } else {
            if (mw9Var.f) {
                i = 2;
            }
            i = 1;
        }
        iy9Var.c0 = i;
        iy9Var.n();
        tw9 tw9Var = iy9Var.m;
        StringBuilder sb = new StringBuilder("camera configured: facing=");
        sb.append(by9Var);
        sb.append(", mode=");
        sb.append(cy9Var);
        sb.append(", recording=");
        sb.append(mw9Var.d);
        sb.append(", fps=");
        sb.append((int) dy9Var.a);
        sb.append(", maxZoom=");
        sb.append(iy9Var.w);
        sb.append(", flash=");
        int i3 = iy9Var.c0;
        sb.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? "null" : "SCREEN" : "TORCH" : "NONE");
        sb.append(", switch=");
        boolean z = this.b;
        sb.append(z);
        tw9Var.b(sb.toString());
        if (z || iy9Var.z) {
            iy9Var.z = false;
            r rVar = (r) iy9Var.d.b;
            rVar.r0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(by9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            cg4.b(sb2.toString());
            rVar.q();
            iy9Var.o();
        }
    }

    private final void e() {
        jk5 jk5Var = (jk5) this.c;
        wy9 wy9Var = (wy9) this.d;
        if (this.b) {
            oj7.s1(jk5Var.a).n0(true);
            wy9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            } else {
                S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.q0(3)));
            }
        }
        jk5Var.dismiss();
    }

    private final void f() {
        vua vuaVar = (vua) this.c;
        boolean z = this.b;
        df7 df7Var = (df7) this.d;
        xua xuaVar = vuaVar.a;
        TL_account.inputSimBindDiagnosticEvent a = z ? vuaVar.a("logout") : null;
        if (!z) {
            xuaVar.a();
            df7Var.run();
            return;
        }
        xuaVar.g = true;
        xuaVar.c(a);
        hq9 hq9Var = new hq9((Object) xuaVar, (Object) new boolean[1], (Object) df7Var, (byte) 29);
        if (ConnectionsManager.getInstance(xuaVar.a).getCurrentTime() < xuaVar.f || !xuaVar.i(hq9Var)) {
            hq9Var.run();
        } else {
            Utilities.d.c(hq9Var, 5000L);
        }
    }

    private final void g() {
        ((vmc) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void h() {
        ((b05) this.c).a(Boolean.valueOf(this.b), (String) this.d);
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
                ((sy6) obj2).E0((ArrayList) obj, z);
                return;
            case 1:
                oj7 oj7Var = (oj7) obj2;
                k28 k28Var = (k28) obj;
                if (z) {
                    oj7Var.z4 = Math.max(0, oj7Var.z4 - 1);
                    oj7Var.A4++;
                }
                if (k28Var != null) {
                    k28Var.run();
                    return;
                }
                return;
            case 2:
                cm7 cm7Var = (cm7) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                TLRPC.User user = userFull.user;
                long j = user != null ? user.id : userFull.id;
                if (z) {
                    try {
                        queryFinalized = cm7Var.b.queryFinalized("SELECT uid FROM user_settings WHERE uid = " + j, new Object[0]);
                    } catch (Exception e) {
                        e = e;
                        sQLitePreparedStatement = null;
                        sQLiteCursor = null;
                        try {
                            cm7Var.p(e, true);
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
                        cm7Var.p(e, true);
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
                SQLitePreparedStatement executeFast3 = cm7Var.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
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
                        executeFast = cm7Var.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                        try {
                            executeFast.bindInteger(1, userFull.folder_id);
                            executeFast.bindLong(2, j);
                            executeFast.step();
                            executeFast.dispose();
                            cm7Var.K.l(j);
                        } catch (Exception e3) {
                            e = e3;
                            sQLitePreparedStatement = executeFast;
                            sQLiteCursor = null;
                            cm7Var.p(e, true);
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
                        executeFast = cm7Var.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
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
                cm7 cm7Var2 = (cm7) obj2;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj;
                try {
                    SQLiteCursor queryFinalized2 = cm7Var2.b.queryFinalized("SELECT online, inviter, links FROM chat_settings_v2 WHERE uid = " + chatFull.id, new Object[0]);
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
                        SQLitePreparedStatement executeFast4 = cm7Var2.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                                SQLiteCursor queryFinalized3 = cm7Var2.b.queryFinalized("SELECT inbox_max, outbox_max FROM dialogs WHERE did = " + (-chatFull.id), new Object[0]);
                                try {
                                    if (!queryFinalized3.next() || queryFinalized3.intValue(0) >= chatFull.read_inbox_max_id) {
                                        sQLitePreparedStatement3 = null;
                                    } else {
                                        int intValue = queryFinalized3.intValue(1);
                                        sQLitePreparedStatement3 = cm7Var2.b.executeFast("UPDATE dialogs SET unread_count = ?, inbox_max = ?, outbox_max = ? WHERE did = ?");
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
                                                cm7Var2.p(e, true);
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
                                    cm7Var2.p(e, true);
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
                                    executeFast2 = cm7Var2.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                                    try {
                                        executeFast2.bindInteger(1, chatFull.folder_id);
                                        executeFast2.bindLong(2, -chatFull.id);
                                        executeFast2.step();
                                        executeFast2.dispose();
                                        cm7Var2.K.l(-chatFull.id);
                                        sQLitePreparedStatement3 = null;
                                    } catch (Exception e7) {
                                        e = e7;
                                        sQLitePreparedStatement2 = executeFast2;
                                        sQLiteCursor2 = null;
                                        cm7Var2.p(e, true);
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
                                executeFast2 = cm7Var2.b.executeFast(str);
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
                cm7 cm7Var3 = (cm7) obj2;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj;
                try {
                    try {
                        sQLitePreparedStatement4 = cm7Var3.b.executeFast("UPDATE enc_chats SET seq_in = ?, seq_out = ?, use_count = ?, in_seq_no = ?, mtproto_seq = ? WHERE uid = ?");
                        sQLitePreparedStatement4.bindInteger(1, encryptedChat.seq_in);
                        sQLitePreparedStatement4.bindInteger(2, encryptedChat.seq_out);
                        sQLitePreparedStatement4.bindInteger(3, (encryptedChat.key_use_count_in << 16) | encryptedChat.key_use_count_out);
                        sQLitePreparedStatement4.bindInteger(4, encryptedChat.in_seq_no);
                        sQLitePreparedStatement4.bindInteger(5, encryptedChat.mtproto_seq);
                        sQLitePreparedStatement4.bindInteger(6, encryptedChat.id);
                        sQLitePreparedStatement4.step();
                        if (z && (i3 = encryptedChat.in_seq_no) != 0) {
                            long j2 = (int) (encryptedChat.id & 4294967295L);
                            SQLiteDatabase sQLiteDatabase = cm7Var3.b;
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
                    cm7Var3.p(e12, true);
                    if (sQLitePreparedStatement4 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement4.dispose();
                return;
            case 5:
                cm7 cm7Var4 = (cm7) obj2;
                cm7Var4.B1((ti7) obj, z);
                cm7Var4.i(false);
                bm.f3(new ak7(cm7Var4, (byte) 22));
                return;
            case 6:
                w78 w78Var = (w78) obj2;
                ao7 ao7Var = (ao7) obj;
                if (z) {
                    ao7Var.y(true);
                } else {
                    ao7Var.z();
                }
                w78Var.a(ao7Var);
                return;
            case 7:
                sm6 sm6Var = (sm6) obj2;
                ao7 ao7Var2 = (ao7) obj;
                if (z) {
                    ao7Var2.y(true);
                } else {
                    ao7Var2.z();
                }
                ((w78) sm6Var.b).a(ao7Var2);
                return;
            case 8:
                ((u98) obj2).x1((String) obj, z);
                return;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                u98 u98Var = ((k98) obj2).e;
                if (!z) {
                    u98Var.R1(true, false);
                    if (tL_error.text.equals("PASSWORD_HASH_INVALID")) {
                        u98Var.E1(true);
                        return;
                    } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        u98Var.Q1(ki6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        u98Var.Q1(ki6.M0(R.string.AppName, null), ki6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? ki6.G(intValue2, "Seconds", new Object[0]) : ki6.G(intValue2 / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                i4 = ((e) u98Var).currentAccount;
                ilc.h(i4).t();
                u98Var.O0 = (byte) 0;
                u98Var.W1();
                ViewGroup[] viewGroupArr = u98Var.a0;
                if (viewGroupArr == null || viewGroupArr[0].getVisibility() != 0) {
                    return;
                }
                u98Var.Z[0].requestFocus();
                bm.H3(u98Var.Z[0]);
                return;
            case 10:
                d64 d64Var = (d64) obj2;
                aa8 aa8Var = (aa8) obj;
                e S = LaunchActivity.S();
                if (d64Var.a) {
                    return;
                }
                if (S == null) {
                    d64Var.f();
                    return;
                } else {
                    if (!z) {
                        S.presentFragment(aa8Var);
                        return;
                    }
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    S.showAsSheet(aa8Var, kh0Var);
                    return;
                }
            case 11:
                ((ci8) obj2).f0((TLObject) obj, z);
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
                js8 js8Var = (js8) obj2;
                akc akcVar = js8Var.c;
                ArrayList arrayList = (ArrayList) obj;
                if (z) {
                    arrayList = js8Var.e;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                if (akcVar.canScrollVertically(1)) {
                    for (int i6 = 0; i6 < akcVar.getChildCount(); i6++) {
                        if (!(akcVar.getChildAt(i6) instanceof ro4)) {
                        }
                    }
                    return;
                }
                js8Var.a(false);
                return;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                boolean[] zArr = (boolean[]) obj;
                RectF rectF = ProfileActivity.s7;
                if (!z || profileActivity.P4 != -1) {
                    profileActivity.q4();
                    b19 b19Var = profileActivity.d;
                    if (b19Var != null) {
                        b19Var.f();
                        return;
                    }
                    return;
                }
                yx8 yx8Var = profileActivity.a0;
                if (yx8Var != null) {
                    vx8 i7 = yx8.i(7, yx8Var.a);
                    if (i7 != null && i7.s) {
                        i7.s = false;
                        yx8Var.invalidate();
                    }
                    if (zArr[0]) {
                        yx8 yx8Var2 = profileActivity.a0;
                        yx8Var2.G = true;
                        yx8Var2.o(7, false);
                        profileActivity.a0.o(9, true);
                        yx8 yx8Var3 = profileActivity.a0;
                        if (yx8Var3.G) {
                            yx8Var3.G = false;
                            yx8Var3.d();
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
                km9 km9Var = (km9) obj2;
                b15 b15Var = (b15) obj;
                km9Var.getClass();
                ArrayList arrayList2 = new ArrayList();
                am9 am9Var = km9Var.d;
                if (z) {
                    ArrayList arrayList3 = am9Var.h;
                    int size = arrayList3.size();
                    while (i5 < size) {
                        Object obj3 = arrayList3.get(i5);
                        i5++;
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj3;
                        x05 x05Var = new x05();
                        int i8 = stargiftattributebackdrop.backdrop_id;
                        x05Var.a = i8;
                        x05Var.b = stargiftattributebackdrop.name;
                        x05Var.e = stargiftattributebackdrop;
                        Integer num = (Integer) am9Var.o.get(Integer.valueOf(i8));
                        x05Var.c = num == null ? -1 : num.intValue();
                        arrayList2.add(x05Var);
                    }
                } else {
                    ArrayList arrayList4 = am9Var.i;
                    int size2 = arrayList4.size();
                    while (i5 < size2) {
                        Object obj4 = arrayList4.get(i5);
                        i5++;
                        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj4;
                        TLRPC.Document document = stargiftattributepattern.document;
                        if (document != null) {
                            x05 x05Var2 = new x05();
                            long j3 = document.id;
                            x05Var2.a = j3;
                            x05Var2.b = stargiftattributepattern.name;
                            x05Var2.d = document;
                            Integer num2 = (Integer) am9Var.p.get(Long.valueOf(j3));
                            x05Var2.c = num2 == null ? -1 : num2.intValue();
                            arrayList2.add(x05Var2);
                        }
                    }
                }
                b15Var.D0(arrayList2);
                return;
            case 18:
                mr9 mr9Var = (mr9) obj2;
                wu9 wu9Var = (wu9) obj;
                boolean z2 = !z;
                yu9 yu9Var = wu9Var.w;
                Iterator it = wu9Var.I.iterator();
                while (it.hasNext()) {
                    TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
                    zu9 m = yu9Var.m(pagetablecell);
                    if (m == null) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jtb.h(pagetablecell));
                        Object[] objArr = spannableStringBuilder.length() > 0 && (lv9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) != 0;
                        jtb.l(pagetablecell, z2);
                        if (z) {
                            if (objArr != false) {
                                lv9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                            }
                        } else if (spannableStringBuilder.length() > 0) {
                            lv9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                        jtb.d(pagetablecell, spannableStringBuilder);
                    } else if (m.b != null) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m.a.getText());
                        Object[] objArr2 = spannableStringBuilder2.length() > 0 && (lv9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) != 0;
                        jtb.l(m.b, z2);
                        if (z) {
                            if (objArr2 != false) {
                                lv9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                            }
                        } else if (spannableStringBuilder2.length() > 0) {
                            lv9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                        }
                        jtb.d(m.b, spannableStringBuilder2);
                        m.b(m.b);
                    }
                }
                yu9Var.invalidate();
                uq9 uq9Var = wu9Var.F;
                if (uq9Var != null && wu9Var.a != null) {
                    uq9Var.a();
                }
                mr9Var.P2();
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
                v06 v06Var = (v06) obj;
                ((Runnable) obj2).run();
                if (z) {
                    v06Var.v();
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

    public /* synthetic */ ky6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
