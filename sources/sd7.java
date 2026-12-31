// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.widget.TextView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sd7(hba hbaVar, y8e y8eVar, z77 z77Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = hbaVar;
        this.d = y8eVar;
        this.f = z77Var;
        this.e = eVar;
        this.b = z;
    }

    private final void a() {
        TLRPC.FileLocation fileLocation;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        vk3 vk3Var = (vk3) this.c;
        jxb jxbVar = (jxb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        jl3 jl3Var = vk3Var.a;
        int i8 = 0;
        if (jxbVar == null) {
            s8d b2 = jl3Var.getMessagesController().b2(Long.valueOf(jl3Var.getUserConfig().e()));
            if (b2 == null) {
                b2 = jl3Var.getUserConfig().f();
                if (b2 == null) {
                    return;
                } else {
                    jl3Var.getMessagesController().n4(b2, false, false);
                }
            } else {
                jl3Var.getUserConfig().v(b2);
            }
            jsd jsdVar = (jsd) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = jsdVar.photo.sizes;
            TLRPC.PhotoSize y = le4.y(arrayList, ws7.f2, false, null, false);
            TLRPC.PhotoSize y2 = le4.y(arrayList, 800, false, null, false);
            dbd z = jsdVar.photo.video_sizes.isEmpty() ? null : le4.z(1000, jsdVar.photo.video_sizes);
            r9d r9dVar = new r9d();
            b2.photo = r9dVar;
            r9dVar.photo_id = jsdVar.photo.id;
            if (y != null) {
                r9dVar.photo_small = y.location;
            }
            if (y2 != null) {
                r9dVar.photo_big = y2.location;
            }
            if (y != null && jl3Var.l4 != null) {
                i5 = ((e) jl3Var).currentAccount;
                le4.I(i5);
                File M = le4.M(y, null, true, true);
                i6 = ((e) jl3Var).currentAccount;
                le4.I(i6);
                le4.M(jl3Var.l4, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(jl3Var.l4.volume_id);
                sb.append("_");
                String l = loa.l(sb, jl3Var.l4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                String l2 = loa.l(sb2, y.location.local_id, "@50_50");
                sq5 z2 = sq5.z();
                i7 = ((e) jl3Var).currentAccount;
                z2.P(l, l2, tq5.m(i7, 1, b2));
            }
            if (z != null && str != null) {
                i4 = ((e) jl3Var).currentAccount;
                le4.I(i4);
                new File(str).renameTo(le4.M(z, "mp4", true, true));
            } else if (y2 != null && jl3Var.m4 != null) {
                i2 = ((e) jl3Var).currentAccount;
                le4.I(i2);
                File M2 = le4.M(y2, null, true, true);
                i3 = ((e) jl3Var).currentAccount;
                le4.I(i3);
                le4.M(jl3Var.m4, null, true, true).renameTo(M2);
            }
            jl3Var.getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            i8 = 0;
            jl3Var.getMessagesStorage().s1(arrayList2, null, false, true);
            t8d c2 = jl3Var.getMessagesController().c2(jl3Var.getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = jsdVar.photo;
                jl3Var.getMessagesStorage().r2(c2, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        jl3Var.l4 = fileLocation;
        jl3Var.m4 = fileLocation;
        ws7 notificationCenter = jl3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i8] = Integer.valueOf(gg7.A5);
        notificationCenter.k(2, objArr);
        jl3Var.getNotificationCenter().k(ws7.l0, new Object[i8]);
        jl3Var.getUserConfig().u(true);
        i = ((e) jl3Var).currentAccount;
        gg7.w1(i).A4(0L, "USERPIC_SETUP");
        jl3Var.A5();
        c41 c41Var = jl3Var.n4;
        if (c41Var != null) {
            t31 t31Var = (t31) c41Var.e;
            t31Var.d.c(rf6.M0(this.b ? 2131742102 : 2131742104, null), true, true);
            t31Var.setProgress(1.0f);
            x21 button = t31Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            qp8.u(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), t43.h, 360L);
            c41 c41Var2 = jl3Var.n4;
            c41Var2.j = 5000;
            c41Var2.i(false);
            jl3Var.n4.i(true);
        }
    }

    private final void b() {
        oj3 oj3Var = (oj3) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        ((ArrayList) oj3Var.b).remove(str2);
        w34 w34Var = (w34) oj3Var.c;
        e34 e34Var = w34Var.n0;
        HashMap hashMap = w34Var.p0;
        boolean z = e34Var.w;
        boolean z2 = this.b;
        if (z && e34Var.x.equals(str)) {
            w34Var.n0.E(str, "", false, true, z2, str2, tLObject);
            return;
        }
        if (z2 && (!(tLObject instanceof kld) || ((kld) tLObject).results.isEmpty())) {
            oj3Var.s(str, false);
        } else {
            if (!(tLObject instanceof kld) || hashMap.containsKey(str2)) {
                return;
            }
            hashMap.put(str2, (kld) tLObject);
        }
    }

    private final void c() {
        boolean isEmpty;
        int i;
        int i2;
        ia4 ia4Var = (ia4) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        boolean z = this.b;
        bf bfVar = (bf) this.f;
        if (tLObject instanceof g8d) {
            Utilities.d.b(new ly3(ia4Var, tLObject, (byte) 13));
            e T = LaunchActivity.T();
            if (T != null && ((isEmpty = TextUtils.isEmpty(tL_textWithEntities.text)) || !z)) {
                j41 b0 = j41.b0(T);
                if (isEmpty) {
                    i = R.raw.ic_delete;
                    i2 = 2131750776;
                } else {
                    i = R.raw.contact_check;
                    i2 = 2131750774;
                }
                os2.v(null, i2, b0, i, 36);
            }
        }
        bfVar.dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0219 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0149 A[Catch: all -> 0x0232, Exception -> 0x0234, TRY_LEAVE, TryCatch #12 {Exception -> 0x0234, all -> 0x0232, blocks: (B:60:0x00df, B:62:0x00e5, B:64:0x00f6, B:71:0x0144, B:73:0x0149, B:114:0x01f7, B:86:0x0219, B:125:0x0227, B:127:0x022e), top: B:59:0x00df }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void d() {
        boolean z;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        boolean z2;
        fhc fhcVar;
        int i;
        int i2;
        sd7 sd7Var = this;
        wi7 wi7Var = (wi7) sd7Var.c;
        bm6 bm6Var = (bm6) sd7Var.d;
        bm6 bm6Var2 = (bm6) sd7Var.e;
        bm6 bm6Var3 = (bm6) sd7Var.f;
        boolean z3 = true;
        try {
            wi7Var.b.beginTransaction();
            try {
                int i3 = 2;
                if (!wi7.u0(bm6Var)) {
                    try {
                        SQLitePreparedStatement executeFast2 = wi7Var.b.executeFast("UPDATE messages_v2 SET media = max((SELECT media FROM messages_v2 WHERE mid = ? AND uid = ?), ?) WHERE mid = ? AND uid = ?");
                        int i4 = 0;
                        while (i4 < bm6Var.m()) {
                            try {
                                long j = bm6Var.j(i4);
                                SparseIntArray sparseIntArray = (SparseIntArray) bm6Var.n(i4);
                                int size = sparseIntArray.size();
                                int i5 = 0;
                                while (i5 < size) {
                                    int valueAt = sparseIntArray.valueAt(i5);
                                    int keyAt = sparseIntArray.keyAt(i5);
                                    executeFast2.requery();
                                    executeFast2.bindInteger(1, keyAt);
                                    executeFast2.bindLong(i3, j);
                                    executeFast2.bindInteger(3, valueAt);
                                    executeFast2.bindInteger(4, keyAt);
                                    executeFast2.bindLong(5, j);
                                    executeFast2.step();
                                    i5++;
                                    i3 = 2;
                                }
                                i4++;
                                i3 = 2;
                            } catch (Exception e) {
                                e = e;
                                z = true;
                                sQLitePreparedStatement = executeFast2;
                                try {
                                    wi7Var.p(e, z3);
                                    if (z) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    z3 = z;
                                    if (z3 && (sQLiteDatabase = wi7Var.b) != null) {
                                        sQLiteDatabase.commitTransaction();
                                    }
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                sQLitePreparedStatement = executeFast2;
                                if (z3) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                throw th;
                            }
                        }
                        executeFast2.dispose();
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        sQLitePreparedStatement = null;
                        wi7Var.p(e, z3);
                        if (z && (sQLiteDatabase2 = wi7Var.b) != null) {
                            sQLiteDatabase2.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLitePreparedStatement = null;
                        if (z3) {
                            sQLiteDatabase.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                        }
                        throw th;
                    }
                }
                if (!wi7.u0(bm6Var2)) {
                    executeFast = wi7Var.b.executeFast("UPDATE messages_v2 SET forwards = max((SELECT forwards FROM messages_v2 WHERE mid = ? AND uid = ?), ?) WHERE mid = ? AND uid = ?");
                    for (int i6 = 0; i6 < bm6Var2.m(); i6++) {
                        try {
                            long j2 = bm6Var2.j(i6);
                            SparseIntArray sparseIntArray2 = (SparseIntArray) bm6Var2.n(i6);
                            int size2 = sparseIntArray2.size();
                            for (int i7 = 0; i7 < size2; i7++) {
                                int valueAt2 = sparseIntArray2.valueAt(i7);
                                int keyAt2 = sparseIntArray2.keyAt(i7);
                                executeFast.requery();
                                executeFast.bindInteger(1, keyAt2);
                                executeFast.bindLong(2, j2);
                                executeFast.bindInteger(3, valueAt2);
                                executeFast.bindInteger(4, keyAt2);
                                executeFast.bindLong(5, j2);
                                executeFast.step();
                            }
                        } catch (Exception e3) {
                            e = e3;
                            sQLitePreparedStatement = executeFast;
                            z = z3;
                            wi7Var.p(e, z3);
                            if (z) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            sQLitePreparedStatement = executeFast;
                            if (z3) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    executeFast.dispose();
                }
                if (!wi7.u0(bm6Var3)) {
                    executeFast = wi7Var.b.executeFast("UPDATE messages_v2 SET replies_data = ? WHERE mid = ? AND uid = ?");
                    int i8 = 0;
                    while (i8 < bm6Var3.m()) {
                        try {
                            long j3 = bm6Var3.j(i8);
                            SparseArray sparseArray = (SparseArray) bm6Var3.n(i8);
                            int size3 = sparseArray.size();
                            int i9 = 0;
                            while (i9 < size3) {
                                int keyAt3 = sparseArray.keyAt(i9);
                                SQLiteDatabase sQLiteDatabase3 = wi7Var.b;
                                Locale locale = Locale.US;
                                SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT replies_data FROM messages_v2 WHERE mid = " + keyAt3 + " AND uid = " + j3, new Object[0]);
                                boolean next = queryFinalized.next();
                                if (next) {
                                    NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                                    if (byteBufferValue != null) {
                                        z2 = z3;
                                        try {
                                            fhcVar = fhc.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                                            byteBufferValue.reuse();
                                            queryFinalized.dispose();
                                            if (!next) {
                                                fhc fhcVar2 = (fhc) sparseArray.get(sparseArray.keyAt(i9));
                                                boolean z4 = sd7Var.b;
                                                if (z4 || fhcVar == null || (i2 = fhcVar.replies_pts) == 0 || fhcVar2.replies_pts > i2 || fhcVar2.read_max_id > fhcVar.read_max_id || fhcVar2.max_id > fhcVar.max_id) {
                                                    if (z4) {
                                                        if (fhcVar == null) {
                                                            fhcVar = new ghc();
                                                            fhcVar.flags |= 2;
                                                        }
                                                        fhcVar.replies += fhcVar2.replies;
                                                        int size4 = fhcVar2.recent_repliers.size();
                                                        for (int i10 = 0; i10 < size4; i10++) {
                                                            long G1 = z77.G1(fhcVar2.recent_repliers.get(i10));
                                                            int size5 = fhcVar.recent_repliers.size();
                                                            int i11 = 0;
                                                            while (i11 < size5) {
                                                                int i12 = size5;
                                                                if (G1 == z77.G1(fhcVar.recent_repliers.get(i11))) {
                                                                    fhcVar.recent_repliers.remove(i11);
                                                                    i11--;
                                                                    size5 = i12 - 1;
                                                                } else {
                                                                    size5 = i12;
                                                                }
                                                                i11++;
                                                            }
                                                        }
                                                        fhcVar.recent_repliers.addAll(0, fhcVar2.recent_repliers);
                                                        while (fhcVar.recent_repliers.size() > 3) {
                                                            fhcVar.recent_repliers.remove(0);
                                                        }
                                                        fhcVar2 = fhcVar;
                                                    }
                                                    if (fhcVar != null && (i = fhcVar.read_max_id) > fhcVar2.read_max_id) {
                                                        fhcVar2.read_max_id = i;
                                                    }
                                                    executeFast.requery();
                                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(fhcVar2.getObjectSize());
                                                    fhcVar2.serializeToStream(nativeByteBuffer);
                                                    executeFast.bindByteBuffer(z2 ? 1 : 0, nativeByteBuffer);
                                                    executeFast.bindInteger(2, keyAt3);
                                                    executeFast.bindLong(3, j3);
                                                    executeFast.step();
                                                    nativeByteBuffer.reuse();
                                                }
                                            }
                                            i9++;
                                            sd7Var = this;
                                            z3 = true;
                                        } catch (Exception e4) {
                                            e = e4;
                                            sQLitePreparedStatement = executeFast;
                                            z3 = z2;
                                            z = z3;
                                            wi7Var.p(e, z3);
                                            if (z) {
                                                sQLiteDatabase2.commitTransaction();
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            sQLitePreparedStatement = executeFast;
                                            z3 = z2;
                                            if (z3) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                }
                                z2 = z3;
                                fhcVar = null;
                                queryFinalized.dispose();
                                if (!next) {
                                }
                                i9++;
                                sd7Var = this;
                                z3 = true;
                            }
                            i8++;
                            sd7Var = this;
                            z3 = true;
                        } catch (Exception e5) {
                            e = e5;
                            sQLitePreparedStatement = executeFast;
                            z3 = true;
                            z = true;
                            wi7Var.p(e, z3);
                            if (z) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            sQLitePreparedStatement = executeFast;
                            z3 = true;
                        }
                    }
                    executeFast.dispose();
                }
                wi7Var.b.commitTransaction();
            } catch (Exception e6) {
                e = e6;
                z3 = true;
                sQLitePreparedStatement = null;
            } catch (Throwable th7) {
                th = th7;
                z3 = true;
            }
        } catch (Exception e7) {
            e = e7;
            z = false;
            z3 = true;
        } catch (Throwable th8) {
            th = th8;
            z3 = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void e() {
        File file;
        byte b;
        File file2;
        File file3;
        wa3 a;
        long j;
        File file4;
        File file5;
        long j2;
        long j3;
        kt9 kt9Var = (kt9) this.c;
        boolean z = this.b;
        ds9 ds9Var = (ds9) this.d;
        ht9 ht9Var = (ht9) this.e;
        File file6 = (File) this.f;
        kt9Var.getClass();
        long nanoTime = System.nanoTime();
        File file7 = null;
        try {
            try {
                try {
                    kt9Var.k();
                    long j4 = kt9Var.N;
                    if (z) {
                        try {
                            try {
                                synchronized (ds9Var) {
                                    try {
                                        ds9Var.y = true;
                                        try {
                                            ds9Var.g();
                                            ds9Var.y = false;
                                            try {
                                            } catch (Exception e) {
                                                e = e;
                                                file = file6;
                                                file2 = null;
                                                b = 1;
                                                file7 = file2;
                                                kt9Var.i.post(new ws9(kt9Var, e, b));
                                                if (file != null) {
                                                }
                                                if (file7 != null) {
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                file = file6;
                                                file2 = null;
                                                file7 = file2;
                                                if (file != null) {
                                                }
                                                if (file7 != null) {
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            ds9Var.y = false;
                                            throw th2;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        file = file6;
                                        b = 1;
                                        file2 = null;
                                        try {
                                            throw th;
                                        } catch (Exception e2) {
                                            e = e2;
                                            file7 = file2;
                                            kt9Var.i.post(new ws9(kt9Var, e, b));
                                            if (file != null) {
                                            }
                                            if (file7 != null) {
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            file7 = file2;
                                            if (file != null) {
                                                i8i.c(file);
                                            }
                                            if (file7 != null) {
                                                i8i.c(file7);
                                            }
                                            throw th;
                                        }
                                    }
                                }
                                try {
                                    kt9Var.k();
                                    kt9Var.p(ht9Var, 1);
                                    file3 = ds9Var.a;
                                } catch (Exception e3) {
                                    e = e3;
                                }
                                try {
                                    kt9Var.e(true);
                                    a = i8i.a(file6, kt9Var.c0, kt9Var.S, kt9Var.T, true, kt9Var.j(ds9Var));
                                } catch (Exception e4) {
                                    e = e4;
                                    file7 = file3;
                                    file = file6;
                                    b = 1;
                                    kt9Var.i.post(new ws9(kt9Var, e, b));
                                    if (file != null) {
                                    }
                                    if (file7 != null) {
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    file7 = file3;
                                    file = file6;
                                    if (file != null) {
                                    }
                                    if (file7 != null) {
                                    }
                                    throw th;
                                }
                                try {
                                    j4 = a.b;
                                    long j5 = a.a;
                                    i40 i40Var = kt9Var.n;
                                    if (i40Var != null) {
                                        file7 = file3;
                                        file = file6;
                                        j = j5;
                                        try {
                                            i40Var.d(j5 * 1000, kt9Var.T * 1000);
                                        } catch (Exception e5) {
                                            e = e5;
                                            b = 1;
                                            kt9Var.i.post(new ws9(kt9Var, e, b));
                                            if (file != null) {
                                                i8i.c(file);
                                            }
                                            if (file7 != null) {
                                                i8i.c(file7);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        file7 = file3;
                                        file = file6;
                                        j = j5;
                                    }
                                    kt9Var.o.b("resume trim remux completed: requested=" + kt9Var.S + ".." + kt9Var.T + ", actualStartMs=" + a.a + ", mode=" + ((String) a.c) + ", retainedDurationMs=" + j4 + ", outputSize=" + kt9Var.c0.a.length() + ", elapsedMs=" + kt9.i(nanoTime));
                                    file4 = file7;
                                    file5 = null;
                                    j2 = j;
                                    b = 1;
                                } catch (Exception e6) {
                                    e = e6;
                                    file7 = file3;
                                    file = file6;
                                } catch (Throwable th6) {
                                    th = th6;
                                    file7 = file3;
                                    file = file6;
                                    if (file != null) {
                                    }
                                    if (file7 != null) {
                                    }
                                    throw th;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            file = file6;
                            b = 1;
                            file2 = null;
                        } catch (Throwable th8) {
                            th = th8;
                            file = file6;
                            file2 = null;
                        }
                    } else {
                        file = file6;
                        b = 1;
                        file5 = null;
                        j2 = 0;
                        file4 = null;
                    }
                    j3 = j4;
                } catch (Exception e8) {
                    e = e8;
                    file = file6;
                    b = 1;
                }
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
        }
        try {
            kt9Var.k();
            kt9Var.d0 = file5;
            if (!z) {
                kt9Var.o.b("resume prepared without remux: retainedDurationMs=" + j3 + ", elapsedMs=" + kt9.i(nanoTime));
            }
            kt9Var.i.post(new qe7(kt9Var, z, j2, j3, (byte) 1));
            if (file != null) {
                i8i.c(file);
            }
            if (file4 != null) {
                i8i.c(file4);
            }
        } catch (Exception e9) {
            e = e9;
            file7 = file4;
            kt9Var.i.post(new ws9(kt9Var, e, b));
            if (file != null) {
            }
            if (file7 != null) {
            }
        } catch (Throwable th11) {
            th = th11;
            file7 = file4;
            if (file != null) {
            }
            if (file7 != null) {
            }
            throw th;
        }
    }

    private final void f() {
        hba hbaVar = (hba) this.c;
        fac facVar = (fac) this.d;
        TLMethod tLMethod = (TLMethod) this.e;
        waa waaVar = (waa) this.f;
        hbaVar.h0(facVar.id, this.b);
        if (tLMethod instanceof k7e) {
            toc tocVar = ((k7e) tLMethod).answer;
            v2c v2cVar = tocVar.input_media;
            if (v2cVar instanceof f3c) {
                tocVar.input_media = waaVar.t;
            } else if (v2cVar instanceof y2c) {
                tocVar.input_media = waaVar.t;
            }
        } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
            v2c v2cVar2 = tL_messages_sendMedia.media;
            if (v2cVar2 instanceof f3c) {
                tL_messages_sendMedia.media = waaVar.t;
            } else if (v2cVar2 instanceof y2c) {
                tL_messages_sendMedia.media = waaVar.t;
            }
        } else if (tLMethod instanceof y5e) {
            TLMethod tLMethod2 = waaVar.c;
            if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                v2c v2cVar3 = tL_messages_sendMedia2.media;
                if (v2cVar3 instanceof f3c) {
                    tL_messages_sendMedia2.media = waaVar.t;
                } else if (v2cVar3 instanceof y2c) {
                    tL_messages_sendMedia2.media = waaVar.t;
                }
            }
            y5e y5eVar = (y5e) tLMethod;
            v2c v2cVar4 = y5eVar.media;
            if (v2cVar4 instanceof f3c) {
                y5eVar.media = waaVar.t;
            } else if (v2cVar4 instanceof y2c) {
                y5eVar.media = waaVar.t;
            }
        } else if (tLMethod instanceof y8e) {
            y8e y8eVar = (y8e) tLMethod;
            v2c v2cVar5 = y8eVar.media;
            if (v2cVar5 instanceof f3c) {
                y8eVar.media = waaVar.t;
            } else if (v2cVar5 instanceof y2c) {
                y8eVar.media = waaVar.t;
            }
        }
        waaVar.p = true;
        hbaVar.L(waaVar, -1);
    }

    private final void g() {
        fac facVar;
        hba hbaVar = (hba) this.c;
        y8e y8eVar = (y8e) this.d;
        z77 z77Var = (z77) this.f;
        int sendRequest = hbaVar.getConnectionsManager().sendRequest(y8eVar, new pg2((Object) hbaVar, this.b, (Object) z77Var, (Object) y8eVar, this.e, (byte) 4));
        if (z77Var == null || (facVar = z77Var.k) == null) {
            return;
        }
        facVar.reqId = sendRequest;
    }

    private final void h() {
        hoa hoaVar = (hoa) this.c;
        TLObject tLObject = (TLObject) this.e;
        jxb jxbVar = (jxb) this.d;
        coa coaVar = (coa) this.f;
        hoaVar.H = false;
        boolean z = this.b;
        if (z) {
            hoaVar.b = false;
        }
        if (tLObject instanceof g8d) {
            hoaVar.b((g8d) tLObject, "get");
            return;
        }
        StringBuilder sb = new StringBuilder("getSimBindState error ");
        sb.append(jxbVar != null ? jxbVar.text : null);
        hoaVar.v(sb.toString());
        if (z) {
            coaVar.run();
        }
    }

    private final void i() {
        double d;
        double d2;
        e eVar = (e) this.e;
        dpd dpdVar = (dpd) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        wu1 wu1Var = (wu1) this.f;
        File w = bbb.w(eVar.getCurrentAccount(), "webp");
        int o = oia.o();
        float f = o != 0 ? o != 2 ? 2560 : 3840 : 1280;
        double d3 = (f * 512.0f) / 512.0f;
        if (((float) Math.floor(d3)) > f) {
            f = (float) Math.floor(d3);
        }
        float f2 = f;
        Bitmap createBitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
        try {
            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
        } catch (Throwable th) {
            qe4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        ds6 ds6Var = new ds6(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(ds6Var);
        zlf zlfVar = new zlf();
        zlfVar.a = (byte) 0;
        zlfVar.C = dpdVar;
        le4.I(zhf.w0);
        zlfVar.j = le4.M(document, null, true, true).getAbsolutePath();
        zlfVar.c = 0.0f;
        zlfVar.d = 0.0f;
        zlfVar.f = 1.0f;
        zlfVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        zlfVar.q = floor;
        zlfVar.r = floor;
        zlfVar.v = 2.0f;
        zlfVar.B = document;
        if (z77.W2(document, true) || z77.c5(document)) {
            zlfVar.b = (byte) (zlfVar.b | (z77.W2(document, true) ? (byte) 1 : (byte) 4));
        }
        ArrayList arrayList2 = new ArrayList();
        ds6Var.p = arrayList2;
        arrayList2.add(zlfVar);
        ds6Var.t = 3000L;
        if (z77.W2(document, true)) {
            le4.I(zhf.w0);
            File M = le4.M(document, null, true, true);
            if (M != null) {
                try {
                    RLottieNative a = RLottieNative.a(M.getAbsolutePath(), null, null, null, 0, null);
                    if (a != null) {
                        int[] iArr = a.a;
                        int i = iArr[0];
                        int i2 = iArr[1];
                        a.d();
                        d = 1000.0d;
                        d2 = i / i2;
                    } else {
                        d = 1000.0d;
                        d2 = 0.0d;
                    }
                    ds6Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        } else if (z77.c5(document)) {
            ds6Var.t = (long) (z77.K0(document) * 1000.0d);
        }
        PhotoViewer.q0().U1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.q0().p1(arrayList, 0, 11, false, new c7b(), wu1Var);
        PhotoViewer q0 = PhotoViewer.q0();
        boolean z = this.b;
        q0.U(document, z ? document : null, true, null);
        zw2 e2 = zw2.e();
        if (!z) {
            dpdVar = null;
        }
        e2.T = dpdVar;
    }

    private final void j() {
        neb nebVar = (neb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        bbb bbbVar = (bbb) this.f;
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, this.b ? 95 : 99, new FileOutputStream(file));
        } catch (Exception e) {
            qe4.g(e, true);
        }
        pm.h3(new w7b((Object) nebVar, (Object) bbbVar, (Object) file, (byte) 7));
    }

    private final void k() {
        ((nef) this.c).B0((TLMethod) this.d, this.b, (String) this.e, (med) this.f);
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x0395 A[Catch: Exception -> 0x0399, all -> 0x064b, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x064b, blocks: (B:147:0x035a, B:156:0x036b, B:157:0x038a, B:160:0x0395, B:161:0x03a0, B:166:0x03ce, B:172:0x0534, B:173:0x03ea, B:219:0x052c, B:221:0x0531, B:275:0x040e, B:278:0x054c, B:285:0x055e, B:292:0x0572, B:294:0x0576, B:307:0x057d, B:311:0x05c9, B:312:0x05cc, B:314:0x05d6, B:315:0x05e1, B:317:0x05e7, B:320:0x05fa, B:322:0x0600, B:324:0x0612, B:326:0x0632, B:335:0x0386, B:339:0x0647, B:340:0x064a), top: B:137:0x0327 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:259:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x05c9 A[Catch: all -> 0x064b, Exception -> 0x064f, TRY_ENTER, TryCatch #0 {Exception -> 0x064f, blocks: (B:157:0x038a, B:161:0x03a0, B:166:0x03ce, B:172:0x0534, B:173:0x03ea, B:219:0x052c, B:221:0x0531, B:275:0x040e, B:278:0x054c, B:285:0x055e, B:292:0x0572, B:294:0x0576, B:307:0x057d, B:311:0x05c9, B:312:0x05cc, B:314:0x05d6, B:315:0x05e1, B:317:0x05e7, B:320:0x05fa, B:322:0x0600, B:324:0x0612, B:326:0x0632, B:339:0x0647, B:340:0x064a), top: B:138:0x0327 }] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x05d6 A[Catch: all -> 0x064b, Exception -> 0x064f, TryCatch #0 {Exception -> 0x064f, blocks: (B:157:0x038a, B:161:0x03a0, B:166:0x03ce, B:172:0x0534, B:173:0x03ea, B:219:0x052c, B:221:0x0531, B:275:0x040e, B:278:0x054c, B:285:0x055e, B:292:0x0572, B:294:0x0576, B:307:0x057d, B:311:0x05c9, B:312:0x05cc, B:314:0x05d6, B:315:0x05e1, B:317:0x05e7, B:320:0x05fa, B:322:0x0600, B:324:0x0612, B:326:0x0632, B:339:0x0647, B:340:0x064a), top: B:138:0x0327 }] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0632 A[Catch: all -> 0x064b, Exception -> 0x064f, TRY_LEAVE, TryCatch #0 {Exception -> 0x064f, blocks: (B:157:0x038a, B:161:0x03a0, B:166:0x03ce, B:172:0x0534, B:173:0x03ea, B:219:0x052c, B:221:0x0531, B:275:0x040e, B:278:0x054c, B:285:0x055e, B:292:0x0572, B:294:0x0576, B:307:0x057d, B:311:0x05c9, B:312:0x05cc, B:314:0x05d6, B:315:0x05e1, B:317:0x05e7, B:320:0x05fa, B:322:0x0600, B:324:0x0612, B:326:0x0632, B:339:0x0647, B:340:0x064a), top: B:138:0x0327 }] */
    /* JADX WARN: Removed duplicated region for block: B:329:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:330:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0386 A[Catch: Exception -> 0x0399, all -> 0x064b, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x064b, blocks: (B:147:0x035a, B:156:0x036b, B:157:0x038a, B:160:0x0395, B:161:0x03a0, B:166:0x03ce, B:172:0x0534, B:173:0x03ea, B:219:0x052c, B:221:0x0531, B:275:0x040e, B:278:0x054c, B:285:0x055e, B:292:0x0572, B:294:0x0576, B:307:0x057d, B:311:0x05c9, B:312:0x05cc, B:314:0x05d6, B:315:0x05e1, B:317:0x05e7, B:320:0x05fa, B:322:0x0600, B:324:0x0612, B:326:0x0632, B:335:0x0386, B:339:0x0647, B:340:0x064a), top: B:137:0x0327 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        SQLiteDatabase sQLiteDatabase;
        SQLiteCursor sQLiteCursor;
        boolean z;
        long j;
        int i;
        NativeByteBuffer nativeByteBuffer;
        SQLiteDatabase sQLiteDatabase2;
        int i2;
        boolean z2;
        ArrayList arrayList;
        SQLiteDatabase sQLiteDatabase3;
        int i3;
        int i4;
        boolean z3;
        SQLitePreparedStatement executeFast;
        long j2;
        int i5;
        int i6;
        NativeByteBuffer nativeByteBuffer2;
        int i7;
        NativeByteBuffer nativeByteBuffer3;
        int i8;
        SQLiteDatabase sQLiteDatabase4;
        int i9;
        byte b = 3;
        Object obj = null;
        int i10 = 0;
        switch (this.a) {
            case 0:
                sk.c0(((gg7) this.c).currentAccount, (jxb) this.d, (e) this.e, (h2e) this.f, Boolean.valueOf(this.b));
                return;
            case 1:
                wi7 wi7Var = (wi7) this.c;
                fac facVar = (fac) this.d;
                boolean z4 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                try {
                    try {
                        try {
                            try {
                                try {
                                    sQLiteDatabase4 = wi7Var.b;
                                    Locale locale = Locale.US;
                                    i9 = facVar.id;
                                    j = 0;
                                } catch (Exception e) {
                                    e = e;
                                    sQLitePreparedStatement = null;
                                    z = true;
                                    sQLitePreparedStatement2 = null;
                                    try {
                                        wi7Var.p(e, z);
                                        sQLiteDatabase2 = wi7Var.b;
                                        if (sQLiteDatabase2 != null) {
                                            sQLiteDatabase2.commitTransaction();
                                        }
                                        if (sQLitePreparedStatement != null) {
                                            sQLitePreparedStatement.dispose();
                                        }
                                        if (sQLitePreparedStatement2 == null) {
                                            sQLitePreparedStatement2.dispose();
                                            return;
                                        }
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        sQLiteDatabase = wi7Var.b;
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.commitTransaction();
                                        }
                                        if (sQLitePreparedStatement != null) {
                                            sQLitePreparedStatement.dispose();
                                        }
                                        if (sQLitePreparedStatement2 != null) {
                                            sQLitePreparedStatement2.dispose();
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Exception e2) {
                                e = e2;
                                j = 0;
                            }
                            try {
                                sQLiteCursor = sQLiteDatabase4.queryFinalized("SELECT uid, read_state, custom_params FROM messages_v2 WHERE mid = " + i9 + " AND uid = " + z77.E0(facVar) + " LIMIT 1", new Object[0]);
                                try {
                                    try {
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        throw th;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    i = 0;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                i = 0;
                                sQLiteCursor = null;
                                wi7Var.p(e, true);
                                if (sQLiteCursor != null) {
                                }
                                nativeByteBuffer = null;
                                wi7Var.b.beginTransaction();
                                if (facVar.dialog_id == j) {
                                }
                                wi7.M(facVar);
                                z77.G5(facVar);
                                wi7Var.B0(facVar.id, facVar);
                                NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(facVar.getObjectSize());
                                facVar.serializeToStream(nativeByteBuffer4);
                                long e5 = wi7Var.getUserConfig().e();
                                i2 = 0;
                                long j3 = j;
                                ArrayList arrayList4 = null;
                                for (int i11 = 2; i2 < i11; i11 = 2) {
                                }
                                z2 = z4;
                                if (cw6.u(facVar)) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                nativeByteBuffer4.reuse();
                                wi7Var.b.commitTransaction();
                                if (z2) {
                                }
                                if (arrayList != null) {
                                }
                                sQLiteDatabase3 = wi7Var.b;
                                if (sQLiteDatabase3 == null) {
                                }
                                sQLiteDatabase3.commitTransaction();
                                return;
                            }
                            if (!sQLiteCursor.next()) {
                                sQLiteCursor.dispose();
                                sQLiteCursor.dispose();
                                sQLiteDatabase3 = wi7Var.b;
                                if (sQLiteDatabase3 == null) {
                                    return;
                                }
                                sQLiteDatabase3.commitTransaction();
                                return;
                            }
                            i = sQLiteCursor.intValue(1);
                            try {
                                nativeByteBuffer = sQLiteCursor.byteBufferValue(2);
                                sQLiteCursor.dispose();
                            } catch (Exception e6) {
                                e = e6;
                                wi7Var.p(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                nativeByteBuffer = null;
                                wi7Var.b.beginTransaction();
                                if (facVar.dialog_id == j) {
                                }
                                wi7.M(facVar);
                                z77.G5(facVar);
                                wi7Var.B0(facVar.id, facVar);
                                NativeByteBuffer nativeByteBuffer42 = new NativeByteBuffer(facVar.getObjectSize());
                                facVar.serializeToStream(nativeByteBuffer42);
                                long e52 = wi7Var.getUserConfig().e();
                                i2 = 0;
                                long j32 = j;
                                ArrayList arrayList42 = null;
                                while (i2 < i11) {
                                }
                                z2 = z4;
                                if (cw6.u(facVar)) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                nativeByteBuffer42.reuse();
                                wi7Var.b.commitTransaction();
                                if (z2) {
                                }
                                if (arrayList != null) {
                                }
                                sQLiteDatabase3 = wi7Var.b;
                                if (sQLiteDatabase3 == null) {
                                }
                                sQLiteDatabase3.commitTransaction();
                                return;
                            }
                            wi7Var.b.beginTransaction();
                            if (facVar.dialog_id == j) {
                                z77.E0(facVar);
                            }
                            wi7.M(facVar);
                            z77.G5(facVar);
                            wi7Var.B0(facVar.id, facVar);
                            NativeByteBuffer nativeByteBuffer422 = new NativeByteBuffer(facVar.getObjectSize());
                            facVar.serializeToStream(nativeByteBuffer422);
                            long e522 = wi7Var.getUserConfig().e();
                            i2 = 0;
                            long j322 = j;
                            ArrayList arrayList422 = null;
                            while (i2 < i11) {
                                int i12 = i2 == r6 ? r6 : i10;
                                int i13 = i2;
                                long h2 = z77.h2(wi7Var.currentAccount, facVar, wi7Var.b0(facVar.dialog_id));
                                long j4 = facVar.dialog_id;
                                if (i12 == 0) {
                                    z3 = z4;
                                    executeFast = wi7Var.b.executeFast("REPLACE INTO messages_v2 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?, ?)");
                                } else if (h2 == j322) {
                                    z3 = z4;
                                    j2 = e522;
                                    i2 = i13 + 1;
                                    z4 = z3;
                                    e522 = j2;
                                    r6 = 1;
                                    i10 = 0;
                                } else {
                                    z3 = z4;
                                    executeFast = wi7Var.b.executeFast("REPLACE INTO messages_topics VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?)");
                                    if (j4 == e522) {
                                        try {
                                            if (z77.Y1(e522, facVar) != j322) {
                                                if (arrayList422 == null) {
                                                    arrayList422 = new ArrayList();
                                                }
                                                arrayList422.add(facVar);
                                            }
                                        } catch (Exception e7) {
                                            e = e7;
                                            sQLitePreparedStatement = executeFast;
                                            z = true;
                                            sQLitePreparedStatement2 = null;
                                            wi7Var.p(e, z);
                                            sQLiteDatabase2 = wi7Var.b;
                                            if (sQLiteDatabase2 != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                            if (sQLitePreparedStatement2 == null) {
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            sQLitePreparedStatement = executeFast;
                                            sQLitePreparedStatement2 = null;
                                            sQLiteDatabase = wi7Var.b;
                                            if (sQLiteDatabase != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                            if (sQLitePreparedStatement2 != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                }
                                executeFast.requery();
                                j2 = e522;
                                executeFast.bindInteger(1, facVar.id);
                                executeFast.bindLong(2, j4);
                                if (i12 != 0) {
                                    executeFast.bindLong(3, h2);
                                    i5 = 4;
                                } else {
                                    i5 = 3;
                                }
                                executeFast.bindInteger(i5, i);
                                executeFast.bindInteger(i5 + 1, facVar.send_state);
                                executeFast.bindInteger(i5 + 2, facVar.date);
                                int i14 = i5 + 4;
                                executeFast.bindByteBuffer(i5 + 3, nativeByteBuffer422);
                                int i15 = i5 + 5;
                                executeFast.bindInteger(i14, (facVar.out || facVar.from_scheduled) ? 1 : 0);
                                int i16 = i5 + 6;
                                executeFast.bindInteger(i15, facVar.ttl);
                                int i17 = i5 + 7;
                                if ((facVar.flags & 1024) != 0) {
                                    executeFast.bindInteger(i16, facVar.views);
                                } else {
                                    executeFast.bindInteger(i16, wi7.f0(facVar));
                                }
                                if (facVar.replyStory != null) {
                                    nativeByteBuffer2 = new NativeByteBuffer(facVar.replyStory.getObjectSize());
                                    facVar.replyStory.serializeToStream(nativeByteBuffer2);
                                    i6 = i17 + 1;
                                    executeFast.bindByteBuffer(i17, nativeByteBuffer2);
                                } else {
                                    i6 = i17 + 1;
                                    executeFast.bindNull(i17);
                                    nativeByteBuffer2 = null;
                                }
                                int i18 = facVar.stickerVerified;
                                executeFast.bindInteger(i6, i18 == 0 ? 1 : i18 == 2 ? 2 : 0);
                                executeFast.bindInteger(i6 + 1, facVar.mentioned ? 1 : 0);
                                int i19 = i6 + 3;
                                executeFast.bindInteger(i6 + 2, facVar.forwards);
                                if (facVar.replies != null) {
                                    nativeByteBuffer3 = new NativeByteBuffer(facVar.replies.getObjectSize());
                                    facVar.replies.serializeToStream(nativeByteBuffer3);
                                    i7 = i6 + 4;
                                    executeFast.bindByteBuffer(i19, nativeByteBuffer3);
                                } else {
                                    i7 = i6 + 4;
                                    executeFast.bindNull(i19);
                                    nativeByteBuffer3 = null;
                                }
                                ihc ihcVar = facVar.reply_to;
                                int i20 = i7 + 1;
                                if (ihcVar != null) {
                                    int i21 = ihcVar.reply_to_top_id;
                                    if (i21 == 0) {
                                        i21 = ihcVar.reply_to_msg_id;
                                    }
                                    executeFast.bindInteger(i7, i21);
                                } else {
                                    executeFast.bindInteger(i7, 0);
                                }
                                int i22 = i20 + 1;
                                bnc bncVar = facVar.peer_id;
                                executeFast.bindLong(i20, bncVar != null ? bncVar.channel_id : j322);
                                int i23 = i20 + 2;
                                if (nativeByteBuffer != null) {
                                    executeFast.bindByteBuffer(i22, nativeByteBuffer);
                                } else {
                                    executeFast.bindNull(i22);
                                }
                                if (i12 == 0) {
                                    if ((facVar.flags & 131072) != 0) {
                                        i8 = i23 + 1;
                                        executeFast.bindLong(i23, facVar.grouped_id);
                                    } else {
                                        i8 = i23 + 1;
                                        executeFast.bindNull(i23);
                                    }
                                    i23 = i8;
                                }
                                ihc ihcVar2 = facVar.reply_to;
                                if (ihcVar2 != null) {
                                    executeFast.bindInteger(i23, ihcVar2.story_id);
                                } else {
                                    executeFast.bindInteger(i23, 0);
                                }
                                executeFast.step();
                                executeFast.dispose();
                                if (nativeByteBuffer3 != null) {
                                    nativeByteBuffer3.reuse();
                                }
                                if (nativeByteBuffer2 != null) {
                                    nativeByteBuffer2.reuse();
                                }
                                i2 = i13 + 1;
                                z4 = z3;
                                e522 = j2;
                                r6 = 1;
                                i10 = 0;
                            }
                            z2 = z4;
                            if (cw6.u(facVar)) {
                                int i24 = 0;
                                int i25 = 2;
                                while (i24 < i25) {
                                    boolean z5 = i24 == 1;
                                    long h22 = z77.h2(wi7Var.currentAccount, facVar, wi7Var.b0(facVar.dialog_id));
                                    if (z5 && h22 == j322) {
                                        i3 = 2;
                                    } else {
                                        SQLiteDatabase sQLiteDatabase5 = wi7Var.b;
                                        SQLitePreparedStatement executeFast2 = i24 == 0 ? sQLiteDatabase5.executeFast("REPLACE INTO media_v4 VALUES(?, ?, ?, ?, ?)") : sQLiteDatabase5.executeFast("REPLACE INTO media_topics VALUES(?, ?, ?, ?, ?, ?)");
                                        try {
                                            executeFast2.requery();
                                            executeFast2.bindInteger(1, facVar.id);
                                            i3 = 2;
                                            executeFast2.bindLong(2, facVar.dialog_id);
                                            if (i24 != 0) {
                                                executeFast2.bindLong(3, h22);
                                                i4 = 4;
                                            } else {
                                                i4 = 3;
                                            }
                                            executeFast2.bindInteger(i4, facVar.date);
                                            executeFast2.bindInteger(i4 + 1, cw6.i0(facVar));
                                            executeFast2.bindByteBuffer(i4 + 2, nativeByteBuffer422);
                                            executeFast2.step();
                                            executeFast2.dispose();
                                        } catch (Exception e8) {
                                            e = e8;
                                            sQLitePreparedStatement2 = executeFast2;
                                            sQLitePreparedStatement = null;
                                            z = true;
                                            wi7Var.p(e, z);
                                            sQLiteDatabase2 = wi7Var.b;
                                            if (sQLiteDatabase2 != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                            if (sQLitePreparedStatement2 == null) {
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            sQLitePreparedStatement2 = executeFast2;
                                            sQLitePreparedStatement = null;
                                            sQLiteDatabase = wi7Var.b;
                                            if (sQLiteDatabase != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                            if (sQLitePreparedStatement2 != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    i24++;
                                    i25 = i3;
                                }
                            }
                            if (nativeByteBuffer != null) {
                                nativeByteBuffer.reuse();
                            }
                            nativeByteBuffer422.reuse();
                            wi7Var.b.commitTransaction();
                            if (z2) {
                                HashMap hashMap = new HashMap();
                                HashMap hashMap2 = new HashMap();
                                for (int i26 = 0; i26 < arrayList2.size(); i26++) {
                                    s8d s8dVar = (s8d) arrayList2.get(i26);
                                    hashMap.put(Long.valueOf(s8dVar.id), s8dVar);
                                }
                                for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                    iqb iqbVar = (iqb) arrayList3.get(i27);
                                    hashMap2.put(Long.valueOf(iqbVar.id), iqbVar);
                                }
                                arrayList = arrayList422;
                                z77 z77Var = new z77(wi7Var.currentAccount, facVar, (AbstractMap) hashMap, (AbstractMap) hashMap2, true, true);
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(z77Var);
                                pm.h3(new xc7(wi7Var, z77Var, arrayList5, (byte) 11));
                            } else {
                                arrayList = arrayList422;
                            }
                            if (arrayList != null) {
                                pm.h3(new w51(wi7Var, arrayList, (byte) 15));
                            }
                            sQLiteDatabase3 = wi7Var.b;
                            if (sQLiteDatabase3 == null) {
                                return;
                            }
                            sQLiteDatabase3.commitTransaction();
                            return;
                        } catch (Exception e9) {
                            e = e9;
                            z = true;
                            sQLitePreparedStatement = null;
                            sQLitePreparedStatement2 = null;
                            wi7Var.p(e, z);
                            sQLiteDatabase2 = wi7Var.b;
                            if (sQLiteDatabase2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLitePreparedStatement2 == null) {
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        sQLiteCursor = null;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    sQLitePreparedStatement = null;
                }
                break;
            case 2:
                yj0 yj0Var = (yj0) this.c;
                String str = (String) this.d;
                Bitmap bitmap = (Bitmap) this.e;
                boolean z6 = this.b;
                Bitmap bitmap2 = (Bitmap) this.f;
                if (TextUtils.equals((String) yj0Var.a, str)) {
                    yj0Var.f = null;
                    Bitmap bitmap3 = (Bitmap) yj0Var.c;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    yj0Var.c = bitmap;
                    ((Runnable) yj0Var.e).run();
                } else {
                    bitmap.recycle();
                }
                if (z6) {
                    bitmap2.recycle();
                    return;
                }
                return;
            case 3:
                eqd eqdVar = (eqd) this.c;
                boolean z7 = this.b;
                String str2 = (String) this.d;
                agc agcVar = (agc) this.f;
                e eVar = (e) this.e;
                if (eqdVar instanceof fqd) {
                    x3h.d(z7, str2, (fqd) eqdVar, agcVar, eVar.getParentActivity(), eVar.getResourceProvider());
                    return;
                } else {
                    if (eqdVar instanceof gqd) {
                        x3h.e(z7, str2, (gqd) eqdVar, agcVar, eVar.getParentActivity(), eVar.getResourceProvider());
                        return;
                    }
                    return;
                }
            case 4:
                x51 x51Var = (x51) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                boolean z8 = this.b;
                ArrayList arrayList9 = x51Var.b;
                arrayList9.clear();
                arrayList9.addAll(arrayList6);
                int i28 = x51Var.a;
                gg7.w1(i28).o4(arrayList7, true);
                gg7.w1(i28).h4(arrayList8, true);
                ws7.f(i28).k(ws7.H1, new Object[0]);
                x51Var.c = false;
                x51Var.e(false, z8);
                return;
            case 5:
                ((CameraController) this.c).lambda$recordVideo$12((CameraController.ICameraView) this.d, (File) this.e, this.b, (Runnable) this.f);
                return;
            case 6:
                gk1 gk1Var = (gk1) this.c;
                jxb jxbVar = (jxb) this.d;
                TLObject tLObject = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z9 = this.b;
                if (jxbVar == null) {
                    led ledVar = (led) tLObject;
                    twoStepVerificationActivity.H = ledVar;
                    TwoStepVerificationActivity.m0(ledVar);
                    gk1Var.G(z9, twoStepVerificationActivity.l0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 7:
                wu1 wu1Var = (wu1) this.c;
                tq1 tq1Var = (tq1) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                bn1 bn1Var = (bn1) this.f;
                boolean z10 = this.b;
                tq1Var.c(false);
                if (tLObject2 instanceof hid) {
                    hid hidVar = (hid) tLObject2;
                    wu1Var.getMessagesController().o4(hidVar.users, false);
                    wu1Var.getMessagesController().h4(hidVar.chats, false);
                    long n = nth.n(hidVar.peer);
                    if (n >= 0) {
                        obj = wu1Var.getMessagesController().b2(Long.valueOf(n));
                    } else if (n < 0) {
                        obj = wu1Var.getMessagesController().O0(Long.valueOf(-n));
                    }
                }
                bn1Var.a(obj, Boolean.valueOf(z10));
                return;
            case 8:
                a();
                return;
            case 9:
                boolean[] zArr = (boolean[]) this.c;
                ho3 ho3Var = (ho3) this.d;
                String str3 = (String) this.e;
                int[] iArr = (int[]) this.f;
                boolean z11 = this.b;
                io3[] io3VarArr = DictationAsr.a;
                if (zArr[0]) {
                    return;
                }
                ho3Var.a(str3, iArr, z11);
                return;
            case 10:
                xv3 xv3Var = (xv3) this.c;
                boolean z12 = this.b;
                yc ycVar = (yc) this.d;
                String str4 = (String) this.e;
                TextView textView = (TextView) this.f;
                ClipboardManager clipboardManager = (ClipboardManager) xv3Var.getContext().getSystemService("clipboard");
                r6 = (z12 && (TextUtils.isEmpty(ycVar.getText()) || TextUtils.equals(ycVar.getText().toString(), str4)) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? 1 : 0;
                qp8.u(textView.animate().alpha(r6 != 0 ? 1.0f : 0.0f).scaleX(r6 != 0 ? 1.0f : 0.7f).scaleY(r6 == 0 ? 0.7f : 1.0f), t43.h, 300L);
                return;
            case 11:
                my3 my3Var = (my3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                boolean z13 = this.b;
                sae saeVar = (sae) this.e;
                String str5 = (String) this.f;
                oy3 oy3Var = my3Var.s;
                ArrayList arrayList10 = oy3Var.n;
                if (my3Var.r) {
                    if (!(tLObject3 instanceof kld)) {
                        fz3 fz3Var = oy3Var.r;
                        int i29 = fz3.B1;
                        my3Var.d = ConnectionsManager.getInstance(fz3Var.a).sendRequest(saeVar, new vj1(my3Var, str5, z13, b));
                        return;
                    }
                    kld kldVar = (kld) tLObject3;
                    my3Var.h = kldVar.next_offset;
                    if (z13) {
                        arrayList10.clear();
                    }
                    arrayList10.size();
                    arrayList10.addAll(kldVar.results);
                    my3Var.f();
                    oy3Var.d.c(false);
                    my3Var.r = false;
                    return;
                }
                return;
            case 12:
                b();
                return;
            case 13:
                c();
                return;
            case 14:
                d();
                return;
            case 15:
                ((m) this.c).F0(this.b, (String) this.d, (String) this.e, (fzd) this.f);
                return;
            case 16:
                ((m) this.c).E0((jxb) this.d, this.b, (TLObject) this.e, (String) this.f);
                return;
            case 17:
                bn9.f((e) this.e, (Context) this.c, (wue) this.d, (lm9) this.f, this.b);
                return;
            case 18:
                e();
                return;
            case 19:
                f();
                return;
            case 20:
                g();
                return;
            case 21:
                h();
                return;
            case 22:
                i();
                return;
            case 23:
                j();
                return;
            case 24:
                k();
                return;
            default:
                tff tffVar = (tff) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                boolean z14 = this.b;
                yjf yjfVar = (yjf) this.f;
                ArrayList arrayList12 = tffVar.b;
                HashSet hashSet = new HashSet();
                ArrayList arrayList13 = new ArrayList();
                for (int i30 = 0; i30 < zArr2.length; i30++) {
                    if (zArr2[i30]) {
                        sff sffVar = (sff) arrayList11.get(i30);
                        arrayList13.add(sffVar);
                        hashSet.add(Long.valueOf(sffVar.b));
                    }
                }
                if (!z14) {
                    int i31 = 0;
                    while (i31 < arrayList12.size()) {
                        if (hashSet.contains(Long.valueOf(((sff) arrayList12.get(i31)).b))) {
                            arrayList12.remove(i31);
                            i31--;
                        }
                        i31++;
                    }
                    if (!hashSet.isEmpty()) {
                        tffVar.d();
                        ws7.f(tffVar.a).k(203, new Object[0]);
                        tffVar.e();
                    }
                }
                yjfVar.a(arrayList13);
                return;
        }
    }

    public /* synthetic */ sd7(hoa hoaVar, boolean z, TLObject tLObject, jxb jxbVar, coa coaVar) {
        this.a = (byte) 21;
        this.c = hoaVar;
        this.b = z;
        this.e = tLObject;
        this.d = jxbVar;
        this.f = coaVar;
    }

    public /* synthetic */ sd7(eqd eqdVar, boolean z, String str, long j, agc agcVar, e eVar) {
        this.a = (byte) 3;
        this.c = eqdVar;
        this.b = z;
        this.d = str;
        this.f = agcVar;
        this.e = eVar;
    }

    public /* synthetic */ sd7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public /* synthetic */ sd7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public /* synthetic */ sd7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ sd7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ sd7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
