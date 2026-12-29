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
import java.util.HashMap;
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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kz6(Object obj, Object obj2, boolean z, byte b) {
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
            nm.h3(new pz8((Object) zeVar, (Object) zArr, (Object) activity, (Object) file, (byte) 3));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        boolean z;
        hn9 hn9Var = (hn9) this.b;
        c25 c25Var = (c25) this.d;
        hn9Var.getClass();
        ArrayList arrayList = new ArrayList();
        xm9 xm9Var = hn9Var.d;
        boolean n = xm9Var.n();
        HashMap hashMap = xm9Var.r;
        HashMap hashMap2 = xm9Var.q;
        boolean z2 = this.c;
        int i = 0;
        if (n) {
            if (!(z2 ? hashMap2 : hashMap).isEmpty()) {
                z = true;
                if (z2) {
                    ArrayList arrayList2 = xm9Var.j;
                    int size = arrayList2.size();
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        psc pscVar = (psc) obj;
                        TLRPC.Document document = pscVar.document;
                        if (document != null) {
                            Integer num = (Integer) hashMap.get(Long.valueOf(document.id));
                            if (!z || num != null || xm9Var.o.contains(Long.valueOf(pscVar.document.id))) {
                                z15 z15Var = new z15();
                                TLRPC.Document document2 = pscVar.document;
                                z15Var.a = document2.id;
                                z15Var.b = pscVar.name;
                                z15Var.e = document2;
                                z15Var.c = num == null ? -1 : num.intValue();
                                arrayList.add(z15Var);
                            }
                        }
                    }
                } else {
                    ArrayList arrayList3 = xm9Var.i;
                    int size2 = arrayList3.size();
                    while (i < size2) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        jsc jscVar = (jsc) obj2;
                        Integer num2 = (Integer) hashMap2.get(Integer.valueOf(jscVar.backdrop_id));
                        if (!z || num2 != null || xm9Var.n.contains(Integer.valueOf(jscVar.backdrop_id))) {
                            z15 z15Var2 = new z15();
                            z15Var2.a = jscVar.backdrop_id;
                            z15Var2.b = jscVar.name;
                            z15Var2.f = jscVar;
                            z15Var2.c = num2 == null ? -1 : num2.intValue();
                            arrayList.add(z15Var2);
                        }
                    }
                }
                c25Var.D0(arrayList);
            }
        }
        z = false;
        if (z2) {
        }
        c25Var.D0(arrayList);
    }

    private final void c() {
        fs9 fs9Var = (fs9) this.b;
        ov9 ov9Var = (ov9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        qv9 qv9Var = ov9Var.w;
        Iterator it = ov9Var.L.iterator();
        while (it.hasNext()) {
            ikc ikcVar = (ikc) it.next();
            rv9 m = qv9Var.m(ikcVar);
            if (m == null) {
                boolean z3 = true;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(dhe.h(ikcVar));
                if (spannableStringBuilder.length() <= 0 || (dw9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                    z3 = false;
                }
                dhe.l(ikcVar, z2);
                if (z) {
                    if (z3) {
                        dw9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder.length() > 0) {
                    dw9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                }
                dhe.d(ikcVar, spannableStringBuilder);
            } else if (m.b != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m.a.getText());
                boolean z4 = spannableStringBuilder2.length() > 0 && (dw9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) != 0;
                dhe.l(m.b, z2);
                if (z) {
                    if (z4) {
                        dw9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder2.length() > 0) {
                    dw9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                }
                dhe.d(m.b, spannableStringBuilder2);
                m.b(m.b);
            }
        }
        qv9Var.invalidate();
        nr9 nr9Var = ov9Var.I;
        if (nr9Var != null && ov9Var.a != null) {
            nr9Var.a();
        }
        fs9Var.R2();
    }

    private final void d() {
        yx9 yx9Var = (yx9) this.b;
        boolean z = this.c;
        yw9 yw9Var = (yw9) this.d;
        if (yx9Var.p) {
            if (!yx9Var.l0 && z != yx9Var.P && yx9Var.Y0 && yx9Var.O0 && yx9Var.M0 > 0 && yx9Var.P0 > 0) {
                yx9Var.O0 = false;
                yx9Var.d0 = SystemClock.elapsedRealtimeNanos();
                yx9Var.i0 = yx9Var.P;
            }
            yx9Var.P = z;
            Size size = z ? yx9Var.m : yx9Var.l;
            yx9Var.k = size;
            int i = z ? yx9Var.v : yx9Var.u;
            yx9Var.t = i;
            yx9Var.w = z ? yx9Var.y : yx9Var.x;
            hy9 hy9Var = yx9Var.X;
            if (hy9Var != null) {
                hy9Var.D(size, i);
            }
            yx9Var.t0 = -1L;
            yx9Var.a1 = yw9Var;
            yx9Var.s.b("GL dual input selected: input=" + (z ? 1 : 0));
        }
    }

    private final void e() {
        long cameraFlipElapsedMs;
        v87 v87Var = (v87) this.b;
        fx9 fx9Var = (fx9) this.d;
        iz9 iz9Var = (iz9) v87Var.b;
        if (iz9Var.r()) {
            return;
        }
        cz9 cz9Var = fx9Var.a;
        ez9 ez9Var = fx9Var.c;
        dz9 dz9Var = fx9Var.b;
        iz9Var.v = cz9Var;
        iz9Var.w = dz9Var;
        iz9Var.x = ez9Var;
        iz9Var.y = fx9Var.e;
        iz9Var.h0 = fx9Var.f;
        iz9Var.I();
        iz9Var.u();
        lx9 lx9Var = iz9Var.o;
        StringBuilder sb = new StringBuilder("camera configured: facing=");
        sb.append(cz9Var);
        sb.append(", mode=");
        sb.append(dz9Var);
        sb.append(", recording=");
        sb.append(fx9Var.d);
        sb.append(", fps=");
        sb.append((int) ez9Var.a);
        sb.append(", maxZoom=");
        sb.append(iz9Var.y);
        sb.append(", flash=");
        sb.append(y69.z(iz9Var.m0));
        sb.append(", switch=");
        boolean z = this.c;
        sb.append(z);
        lx9Var.b(sb.toString());
        if (z || iz9Var.D) {
            iz9Var.D = false;
            if (iz9Var.A && iz9Var.l0 == 3 && iz9Var.m0 != 1) {
                iz9Var.z = true;
                iz9Var.a();
            }
            iz9Var.A = false;
            s sVar = (s) iz9Var.d.a;
            sVar.u0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(cz9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            ug4.b(sb2.toString());
            sVar.B();
            iz9Var.v();
        }
    }

    private final void f() {
        yua yuaVar = (yua) this.b;
        boolean z = this.c;
        y57 y57Var = (y57) this.d;
        ava avaVar = yuaVar.R;
        eac j = z ? yuaVar.j("logout") : null;
        if (!z) {
            avaVar.b();
            y57Var.run();
            return;
        }
        avaVar.g = true;
        avaVar.d(j);
        uka ukaVar = new uka((Object) avaVar, (Object) new boolean[1], (Object) y57Var, (byte) 10);
        if (ConnectionsManager.getInstance(avaVar.a).getCurrentTime() < avaVar.f || !avaVar.k(ukaVar)) {
            ukaVar.run();
        } else {
            Utilities.d.c(ukaVar, 5000L);
        }
    }

    private final void g() {
        yua yuaVar = (yua) this.b;
        String str = (String) this.d;
        yuaVar.J = null;
        yuaVar.d(str, this.c);
    }

    private final void h() {
        ((nbf) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void i() {
        ((b15) this.b).a(Boolean.valueOf(this.c), (String) this.d);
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
    /* JADX WARN: Type inference failed for: r1v27, types: [k2d] */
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
                zz6 zz6Var = (zz6) obj2;
                bn7 bn7Var = (bn7) obj;
                try {
                    if (bn7Var.b != 0) {
                        SQLiteDatabase sQLiteDatabase = zz6Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT info FROM bot_keyboard_topics WHERE uid = " + bn7Var.a + " AND tid = " + bn7Var.b, new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = zz6Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        queryFinalized = sQLiteDatabase2.queryFinalized("SELECT info FROM bot_keyboard WHERE uid = " + bn7Var.a, new Object[0]);
                    }
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        message = null;
                    } else {
                        message = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (message != null || z) {
                        nm.h3(new mx6(zz6Var, message, bn7Var));
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 1:
                ((zz6) obj2).F0((ArrayList) obj, z);
                return;
            case 2:
                mk7 mk7Var = (mk7) obj2;
                oc8 oc8Var = (oc8) obj;
                if (z) {
                    mk7Var.D4 = Math.max(0, mk7Var.D4 - 1);
                    mk7Var.E4++;
                }
                if (oc8Var != null) {
                    oc8Var.run();
                    return;
                }
                return;
            case 3:
                cn7 cn7Var = (cn7) obj2;
                dxb dxbVar = (dxb) obj;
                try {
                    queryFinalized2 = cn7Var.b.queryFinalized("SELECT online, inviter, links FROM chat_settings_v2 WHERE uid = " + dxbVar.id, new Object[0]);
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
                        dxbVar.inviterId = queryFinalized2.longValue(1);
                        i2 = queryFinalized2.intValue(2);
                    } else {
                        i = -1;
                        i2 = 0;
                    }
                    queryFinalized2.dispose();
                    if (z && i == -1) {
                        return;
                    }
                    if (i >= 0 && (dxbVar.flags & TLObject.FLAG_13) == 0) {
                        dxbVar.online_count = i;
                    }
                    if (i2 >= 0) {
                        dxbVar.invitesCount = i2;
                    }
                    SQLitePreparedStatement executeFast2 = cn7Var.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
                    try {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(dxbVar.getObjectSize());
                        dxbVar.serializeToStream(nativeByteBuffer);
                        executeFast2.bindLong(1, dxbVar.id);
                        executeFast2.bindByteBuffer(2, nativeByteBuffer);
                        executeFast2.bindInteger(3, dxbVar.pinned_msg_id);
                        executeFast2.bindInteger(4, dxbVar.online_count);
                        executeFast2.bindLong(5, dxbVar.inviterId);
                        executeFast2.bindInteger(6, dxbVar.invitesCount);
                        executeFast2.bindInteger(7, dxbVar.participants_count);
                        executeFast2.step();
                        executeFast2.dispose();
                        nativeByteBuffer.reuse();
                        if (dxbVar instanceof exb) {
                            queryFinalized2 = cn7Var.b.queryFinalized("SELECT inbox_max, outbox_max FROM dialogs WHERE did = " + (-dxbVar.id), new Object[0]);
                            if (!queryFinalized2.next() || queryFinalized2.intValue(0) >= dxbVar.read_inbox_max_id) {
                                sQLitePreparedStatement2 = null;
                            } else {
                                int intValue = queryFinalized2.intValue(1);
                                sQLitePreparedStatement2 = cn7Var.b.executeFast("UPDATE dialogs SET unread_count = ?, inbox_max = ?, outbox_max = ? WHERE did = ?");
                                try {
                                    sQLitePreparedStatement2.bindInteger(1, dxbVar.unread_count);
                                    sQLitePreparedStatement2.bindInteger(2, dxbVar.read_inbox_max_id);
                                    sQLitePreparedStatement2.bindInteger(3, Math.max(intValue, dxbVar.read_outbox_max_id));
                                    sQLitePreparedStatement2.bindLong(4, -dxbVar.id);
                                    sQLitePreparedStatement2.step();
                                    sQLitePreparedStatement2.dispose();
                                } catch (Exception e3) {
                                    e = e3;
                                    sQLiteCursor = queryFinalized2;
                                    sQLitePreparedStatement = sQLitePreparedStatement2;
                                    try {
                                        cn7Var.p(e, true);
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
                            if ((dxbVar.flags & 2048) != 0) {
                                executeFast = cn7Var.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                                try {
                                    executeFast.bindInteger(1, dxbVar.folder_id);
                                    executeFast.bindLong(2, -dxbVar.id);
                                    executeFast.step();
                                    executeFast.dispose();
                                    cn7Var.N.l(-dxbVar.id);
                                    sQLitePreparedStatement2 = null;
                                } catch (Exception e4) {
                                    e = e4;
                                    sQLitePreparedStatement = executeFast;
                                    sQLiteCursor = null;
                                    cn7Var.p(e, true);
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
                            executeFast = cn7Var.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
                            executeFast.bindInteger(1, dxbVar.ttl_period);
                            executeFast.bindLong(2, -dxbVar.id);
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
                    cn7Var.p(e, true);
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
                cn7 cn7Var2 = (cn7) obj2;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj;
                try {
                    try {
                        sQLitePreparedStatement3 = cn7Var2.b.executeFast("UPDATE enc_chats SET seq_in = ?, seq_out = ?, use_count = ?, in_seq_no = ?, mtproto_seq = ? WHERE uid = ?");
                        sQLitePreparedStatement3.bindInteger(1, encryptedChat.seq_in);
                        sQLitePreparedStatement3.bindInteger(2, encryptedChat.seq_out);
                        sQLitePreparedStatement3.bindInteger(3, (encryptedChat.key_use_count_in << 16) | encryptedChat.key_use_count_out);
                        sQLitePreparedStatement3.bindInteger(4, encryptedChat.in_seq_no);
                        sQLitePreparedStatement3.bindInteger(5, encryptedChat.mtproto_seq);
                        sQLitePreparedStatement3.bindInteger(6, encryptedChat.id);
                        sQLitePreparedStatement3.step();
                        if (z && (i3 = encryptedChat.in_seq_no) != 0) {
                            long j = (int) (encryptedChat.id & 4294967295L);
                            SQLiteDatabase sQLiteDatabase3 = cn7Var2.b;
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
                    cn7Var2.p(e8, true);
                    if (sQLitePreparedStatement3 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement3.dispose();
                return;
            case 5:
                cn7 cn7Var3 = (cn7) obj2;
                cn7Var3.D1((sj7) obj, z);
                cn7Var3.i(false);
                nm.h3(new rk7(cn7Var3, (byte) 22));
                return;
            case 6:
                cn7 cn7Var4 = (cn7) obj2;
                l2d l2dVar = (l2d) obj;
                ?? r1 = l2dVar.user;
                long j2 = r1 != 0 ? r1.id : l2dVar.id;
                try {
                    if (z) {
                        try {
                            r1 = cn7Var4.b.queryFinalized("SELECT uid FROM user_settings WHERE uid = " + j2, new Object[0]);
                            try {
                                boolean next = r1.next();
                                r1.dispose();
                                break;
                            } catch (Exception e9) {
                                e = e9;
                                cn7Var4.p(e, true);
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
                    r1 = cn7Var4.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
                } catch (Throwable th10) {
                    th = th10;
                }
                try {
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(l2dVar.getObjectSize());
                    l2dVar.serializeToStream(nativeByteBuffer2);
                    r1.bindLong(1, j2);
                    r1.bindByteBuffer(2, nativeByteBuffer2);
                    r1.bindInteger(3, l2dVar.pinned_msg_id);
                    r1.step();
                    r1.dispose();
                    nativeByteBuffer2.reuse();
                    r1 = r1;
                    if ((l2dVar.flags & 2048) != 0) {
                        SQLitePreparedStatement executeFast3 = cn7Var4.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                        executeFast3.bindInteger(1, l2dVar.folder_id);
                        executeFast3.bindLong(2, j2);
                        executeFast3.step();
                        executeFast3.dispose();
                        cn7Var4.N.l(j2);
                        r1 = executeFast3;
                    }
                    if ((l2dVar.flags & TLObject.FLAG_14) != 0) {
                        r1 = cn7Var4.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
                        r1.bindInteger(1, l2dVar.ttl_period);
                        r1.bindLong(2, j2);
                        r1.step();
                        r1.dispose();
                    }
                } catch (Exception e11) {
                    e = e11;
                    sQLitePreparedStatement3 = r1;
                    r1 = 0;
                    cn7Var4.p(e, true);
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
                r98 r98Var = (r98) obj2;
                bp7 bp7Var = (bp7) obj;
                if (z) {
                    bp7Var.y(true);
                } else {
                    bp7Var.z();
                }
                r98Var.a(bp7Var);
                return;
            case 8:
                i25 i25Var = (i25) obj2;
                bp7 bp7Var2 = (bp7) obj;
                if (z) {
                    bp7Var2.y(true);
                } else {
                    bp7Var2.z();
                }
                ((r98) i25Var.b).a(bp7Var2);
                return;
            case 9:
                ((mb8) obj2).E1((String) obj, z);
                return;
            case 10:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                mb8 mb8Var = ((db8) obj2).e;
                if (!z) {
                    mb8Var.Y1(true, false);
                    if (tL_error.text.equals("PASSWORD_HASH_INVALID")) {
                        mb8Var.L1(true);
                        return;
                    } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        mb8Var.X1(fj6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    } else {
                        int intValue2 = Utilities.A(tL_error.text).intValue();
                        mb8Var.X1(fj6.M0(R.string.AppName, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? fj6.G(intValue2, "Seconds", new Object[0]) : fj6.G(intValue2 / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                i4 = ((e) mb8Var).currentAccount;
                t9f.h(i4).t();
                mb8Var.R0 = (byte) 0;
                mb8Var.d2();
                ViewGroup[] viewGroupArr = mb8Var.d0;
                if (viewGroupArr == null || viewGroupArr[0].getVisibility() != 0) {
                    return;
                }
                mb8Var.c0[0].requestFocus();
                nm.J3(mb8Var.c0[0]);
                return;
            case 11:
                i64 i64Var = (i64) obj2;
                sb8 sb8Var = (sb8) obj;
                e T = LaunchActivity.T();
                if (i64Var.b) {
                    return;
                }
                if (T == null) {
                    i64Var.f();
                    return;
                } else {
                    if (!z) {
                        T.presentFragment(sb8Var);
                        return;
                    }
                    ai0 ai0Var = new ai0();
                    ai0Var.a = true;
                    T.showAsSheet(sb8Var, ai0Var);
                    return;
                }
            case 12:
                ((kj8) obj2).m0((TLObject) obj, z);
                return;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                View view = (View) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (!z) {
                    view.setVisibility(8);
                }
                photoViewer.E2();
                return;
            case 14:
                PhotoViewer photoViewer2 = (PhotoViewer) obj2;
                String str = (String) obj;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                if (str.equals(photoViewer2.E4.U)) {
                    photoViewer2.y4 = z ? (byte) 1 : (byte) 0;
                    photoViewer2.z4 = str;
                    return;
                }
                return;
            case 15:
                rt8 rt8Var = (rt8) obj2;
                l8f l8fVar = rt8Var.c;
                ArrayList arrayList = (ArrayList) obj;
                if (z) {
                    arrayList = rt8Var.e;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                if (l8fVar.canScrollVertically(1)) {
                    for (int i5 = 0; i5 < l8fVar.getChildCount(); i5++) {
                        if (!(l8fVar.getChildAt(i5) instanceof lp4)) {
                        }
                    }
                    return;
                }
                rt8Var.a(false);
                return;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                boolean[] zArr = (boolean[]) obj;
                RectF rectF = ProfileActivity.o7;
                if (!z || profileActivity.X4 != -1) {
                    profileActivity.C4();
                    z19 z19Var = profileActivity.d;
                    if (z19Var != null) {
                        z19Var.f();
                        return;
                    }
                    return;
                }
                dz8 dz8Var = profileActivity.d0;
                if (dz8Var != null) {
                    az8 i6 = dz8.i(7, dz8Var.a);
                    if (i6 != null && i6.s) {
                        i6.s = false;
                        dz8Var.invalidate();
                    }
                    if (zArr[0]) {
                        dz8 dz8Var2 = profileActivity.d0;
                        dz8Var2.J = true;
                        dz8Var2.o(7, false);
                        profileActivity.d0.o(9, true);
                        dz8 dz8Var3 = profileActivity.d0;
                        if (dz8Var3.J) {
                            dz8Var3.J = false;
                            dz8Var3.d();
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
                es9 es9Var = (es9) obj;
                es9Var.f.t3(true);
                ss9.k((e) obj2, z, new ps9(es9Var, (byte) 2));
                return;
            case 21:
                d();
                return;
            case 22:
                e();
                return;
            case 23:
                nk5 nk5Var = (nk5) obj2;
                po9 po9Var = (po9) obj;
                if (z) {
                    mk7.w1(nk5Var.a).o0(true);
                    po9Var.run();
                } else {
                    e T2 = LaunchActivity.T();
                    if (T2 == null) {
                        return;
                    } else {
                        T2.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(3)));
                    }
                }
                nk5Var.dismiss();
                return;
            case 24:
                h16 h16Var = (h16) obj;
                ((Runnable) obj2).run();
                if (z) {
                    h16Var.v();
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
                ((kg2) obj2).a(Boolean.valueOf(z), (String) obj);
                return;
        }
    }

    public /* synthetic */ kz6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
