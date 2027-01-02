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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fb7(u6a u6aVar, d9e d9eVar, n57 n57Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = u6aVar;
        this.d = d9eVar;
        this.f = n57Var;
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
        pj3 pj3Var = (pj3) this.c;
        bvb bvbVar = (bvb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        dk3 dk3Var = pj3Var.a;
        int i8 = 0;
        if (bvbVar == null) {
            w8d b2 = dk3Var.getMessagesController().b2(Long.valueOf(dk3Var.getUserConfig().e()));
            if (b2 == null) {
                b2 = dk3Var.getUserConfig().f();
                if (b2 == null) {
                    return;
                } else {
                    dk3Var.getMessagesController().n4(b2, false, false);
                }
            } else {
                dk3Var.getUserConfig().v(b2);
            }
            psd psdVar = (psd) tLObject;
            ArrayList<qnc> arrayList = psdVar.photo.sizes;
            qnc y = sc4.y(arrayList, jq7.f2, false, null, false);
            qnc y2 = sc4.y(arrayList, 800, false, null, false);
            hbd z = psdVar.photo.video_sizes.isEmpty() ? null : sc4.z(1000, psdVar.photo.video_sizes);
            v9d v9dVar = new v9d();
            b2.photo = v9dVar;
            v9dVar.photo_id = psdVar.photo.id;
            if (y != null) {
                v9dVar.photo_small = y.location;
            }
            if (y2 != null) {
                v9dVar.photo_big = y2.location;
            }
            if (y != null && dk3Var.l4 != null) {
                i5 = ((e) dk3Var).currentAccount;
                sc4.I(i5);
                File M = sc4.M(y, null, true, true);
                i6 = ((e) dk3Var).currentAccount;
                sc4.I(i6);
                sc4.M(dk3Var.l4, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(dk3Var.l4.volume_id);
                sb.append("_");
                String k = dja.k(sb, dk3Var.l4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                String k2 = dja.k(sb2, y.location.local_id, "@50_50");
                uo5 z2 = uo5.z();
                i7 = ((e) dk3Var).currentAccount;
                z2.P(k, k2, vo5.m(i7, 1, b2));
            }
            if (z != null && str != null) {
                i4 = ((e) dk3Var).currentAccount;
                sc4.I(i4);
                new File(str).renameTo(sc4.M(z, "mp4", true, true));
            } else if (y2 != null && dk3Var.m4 != null) {
                i2 = ((e) dk3Var).currentAccount;
                sc4.I(i2);
                File M2 = sc4.M(y2, null, true, true);
                i3 = ((e) dk3Var).currentAccount;
                sc4.I(i3);
                sc4.M(dk3Var.m4, null, true, true).renameTo(M2);
            }
            dk3Var.getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            i8 = 0;
            dk3Var.getMessagesStorage().s1(arrayList2, null, false, true);
            x8d c2 = dk3Var.getMessagesController().c2(dk3Var.getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = psdVar.photo;
                dk3Var.getMessagesStorage().r2(c2, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        dk3Var.l4 = fileLocation;
        dk3Var.m4 = fileLocation;
        jq7 notificationCenter = dk3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i8] = Integer.valueOf(rd7.A5);
        notificationCenter.k(2, objArr);
        dk3Var.getNotificationCenter().k(jq7.l0, new Object[i8]);
        dk3Var.getUserConfig().u(true);
        i = ((e) dk3Var).currentAccount;
        rd7.w1(i).A4(0L, "USERPIC_SETUP");
        dk3Var.A5();
        w31 w31Var = dk3Var.n4;
        if (w31Var != null) {
            n31 n31Var = (n31) w31Var.e;
            n31Var.d.c(md6.M0(this.b ? 2131742040 : 2131742042, null), true, true);
            n31Var.setProgress(1.0f);
            s21 button = n31Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            qm8.u(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), q33.h, 360L);
            w31 w31Var2 = dk3Var.n4;
            w31Var2.j = 5000;
            w31Var2.i(false);
            dk3Var.n4.i(true);
        }
    }

    private final void b() {
        cu3 cu3Var = (cu3) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        ((ArrayList) cu3Var.b).remove(str2);
        d24 d24Var = (d24) cu3Var.c;
        m14 m14Var = d24Var.n0;
        HashMap hashMap = d24Var.p0;
        boolean z = m14Var.w;
        boolean z2 = this.b;
        if (z && m14Var.x.equals(str)) {
            d24Var.n0.E(str, "", false, true, z2, str2, tLObject);
            return;
        }
        if (z2 && (!(tLObject instanceof old) || ((old) tLObject).results.isEmpty())) {
            cu3Var.H(str, false);
        } else {
            if (!(tLObject instanceof old) || hashMap.containsKey(str2)) {
                return;
            }
            hashMap.put(str2, (old) tLObject);
        }
    }

    private final void c() {
        boolean isEmpty;
        int i;
        int i2;
        q84 q84Var = (q84) this.c;
        TLObject tLObject = (TLObject) this.d;
        h1d h1dVar = (h1d) this.e;
        boolean z = this.b;
        bf bfVar = (bf) this.f;
        if (tLObject instanceof k8d) {
            Utilities.d.b(new yw3(q84Var, tLObject, (byte) 13));
            e T = LaunchActivity.T();
            if (T != null && ((isEmpty = TextUtils.isEmpty(h1dVar.text)) || !z)) {
                d41 b0 = d41.b0(T);
                if (isEmpty) {
                    i = R.raw.ic_delete;
                    i2 = 2131750776;
                } else {
                    i = R.raw.contact_check;
                    i2 = 2131750774;
                }
                sr2.u(null, i2, b0, i, 36);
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
        xfc xfcVar;
        int i;
        int i2;
        fb7 fb7Var = this;
        hg7 hg7Var = (hg7) fb7Var.c;
        xj6 xj6Var = (xj6) fb7Var.d;
        xj6 xj6Var2 = (xj6) fb7Var.e;
        xj6 xj6Var3 = (xj6) fb7Var.f;
        boolean z3 = true;
        try {
            hg7Var.b.beginTransaction();
            try {
                int i3 = 2;
                if (!hg7.u0(xj6Var)) {
                    try {
                        SQLitePreparedStatement executeFast2 = hg7Var.b.executeFast("UPDATE messages_v2 SET media = max((SELECT media FROM messages_v2 WHERE mid = ? AND uid = ?), ?) WHERE mid = ? AND uid = ?");
                        int i4 = 0;
                        while (i4 < xj6Var.m()) {
                            try {
                                long j = xj6Var.j(i4);
                                SparseIntArray sparseIntArray = (SparseIntArray) xj6Var.n(i4);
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
                                    hg7Var.p(e, z3);
                                    if (z) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    z3 = z;
                                    if (z3 && (sQLiteDatabase = hg7Var.b) != null) {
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
                        hg7Var.p(e, z3);
                        if (z && (sQLiteDatabase2 = hg7Var.b) != null) {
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
                if (!hg7.u0(xj6Var2)) {
                    executeFast = hg7Var.b.executeFast("UPDATE messages_v2 SET forwards = max((SELECT forwards FROM messages_v2 WHERE mid = ? AND uid = ?), ?) WHERE mid = ? AND uid = ?");
                    for (int i6 = 0; i6 < xj6Var2.m(); i6++) {
                        try {
                            long j2 = xj6Var2.j(i6);
                            SparseIntArray sparseIntArray2 = (SparseIntArray) xj6Var2.n(i6);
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
                            hg7Var.p(e, z3);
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
                if (!hg7.u0(xj6Var3)) {
                    executeFast = hg7Var.b.executeFast("UPDATE messages_v2 SET replies_data = ? WHERE mid = ? AND uid = ?");
                    int i8 = 0;
                    while (i8 < xj6Var3.m()) {
                        try {
                            long j3 = xj6Var3.j(i8);
                            SparseArray sparseArray = (SparseArray) xj6Var3.n(i8);
                            int size3 = sparseArray.size();
                            int i9 = 0;
                            while (i9 < size3) {
                                int keyAt3 = sparseArray.keyAt(i9);
                                SQLiteDatabase sQLiteDatabase3 = hg7Var.b;
                                Locale locale = Locale.US;
                                SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT replies_data FROM messages_v2 WHERE mid = " + keyAt3 + " AND uid = " + j3, new Object[0]);
                                boolean next = queryFinalized.next();
                                if (next) {
                                    NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                                    if (byteBufferValue != null) {
                                        z2 = z3;
                                        try {
                                            xfcVar = xfc.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                                            byteBufferValue.reuse();
                                            queryFinalized.dispose();
                                            if (!next) {
                                                xfc xfcVar2 = (xfc) sparseArray.get(sparseArray.keyAt(i9));
                                                boolean z4 = fb7Var.b;
                                                if (z4 || xfcVar == null || (i2 = xfcVar.replies_pts) == 0 || xfcVar2.replies_pts > i2 || xfcVar2.read_max_id > xfcVar.read_max_id || xfcVar2.max_id > xfcVar.max_id) {
                                                    if (z4) {
                                                        if (xfcVar == null) {
                                                            xfcVar = new yfc();
                                                            xfcVar.flags |= 2;
                                                        }
                                                        xfcVar.replies += xfcVar2.replies;
                                                        int size4 = xfcVar2.recent_repliers.size();
                                                        for (int i10 = 0; i10 < size4; i10++) {
                                                            long G1 = n57.G1(xfcVar2.recent_repliers.get(i10));
                                                            int size5 = xfcVar.recent_repliers.size();
                                                            int i11 = 0;
                                                            while (i11 < size5) {
                                                                int i12 = size5;
                                                                if (G1 == n57.G1(xfcVar.recent_repliers.get(i11))) {
                                                                    xfcVar.recent_repliers.remove(i11);
                                                                    i11--;
                                                                    size5 = i12 - 1;
                                                                } else {
                                                                    size5 = i12;
                                                                }
                                                                i11++;
                                                            }
                                                        }
                                                        xfcVar.recent_repliers.addAll(0, xfcVar2.recent_repliers);
                                                        while (xfcVar.recent_repliers.size() > 3) {
                                                            xfcVar.recent_repliers.remove(0);
                                                        }
                                                        xfcVar2 = xfcVar;
                                                    }
                                                    if (xfcVar != null && (i = xfcVar.read_max_id) > xfcVar2.read_max_id) {
                                                        xfcVar2.read_max_id = i;
                                                    }
                                                    executeFast.requery();
                                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(xfcVar2.getObjectSize());
                                                    xfcVar2.serializeToStream(nativeByteBuffer);
                                                    executeFast.bindByteBuffer(z2 ? 1 : 0, nativeByteBuffer);
                                                    executeFast.bindInteger(2, keyAt3);
                                                    executeFast.bindLong(3, j3);
                                                    executeFast.step();
                                                    nativeByteBuffer.reuse();
                                                }
                                            }
                                            i9++;
                                            fb7Var = this;
                                            z3 = true;
                                        } catch (Exception e4) {
                                            e = e4;
                                            sQLitePreparedStatement = executeFast;
                                            z3 = z2;
                                            z = z3;
                                            hg7Var.p(e, z3);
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
                                xfcVar = null;
                                queryFinalized.dispose();
                                if (!next) {
                                }
                                i9++;
                                fb7Var = this;
                                z3 = true;
                            }
                            i8++;
                            fb7Var = this;
                            z3 = true;
                        } catch (Exception e5) {
                            e = e5;
                            sQLitePreparedStatement = executeFast;
                            z3 = true;
                            z = true;
                            hg7Var.p(e, z3);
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
                hg7Var.b.commitTransaction();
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
        r93 a;
        long j;
        File file4;
        File file5;
        long j2;
        long j3;
        bp9 bp9Var = (bp9) this.c;
        boolean z = this.b;
        vn9 vn9Var = (vn9) this.d;
        yo9 yo9Var = (yo9) this.e;
        File file6 = (File) this.f;
        bp9Var.getClass();
        long nanoTime = System.nanoTime();
        File file7 = null;
        try {
            try {
                try {
                    bp9Var.k();
                    long j4 = bp9Var.N;
                    if (z) {
                        try {
                            try {
                                synchronized (vn9Var) {
                                    try {
                                        vn9Var.y = true;
                                        try {
                                            vn9Var.g();
                                            vn9Var.y = false;
                                            try {
                                            } catch (Exception e) {
                                                e = e;
                                                file = file6;
                                                file2 = null;
                                                b = 1;
                                                file7 = file2;
                                                bp9Var.i.post(new no9(bp9Var, e, b));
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
                                            vn9Var.y = false;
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
                                            bp9Var.i.post(new no9(bp9Var, e, b));
                                            if (file != null) {
                                            }
                                            if (file7 != null) {
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            file7 = file2;
                                            if (file != null) {
                                                t8i.c(file);
                                            }
                                            if (file7 != null) {
                                                t8i.c(file7);
                                            }
                                            throw th;
                                        }
                                    }
                                }
                                try {
                                    bp9Var.k();
                                    bp9Var.p(yo9Var, 1);
                                    file3 = vn9Var.a;
                                } catch (Exception e3) {
                                    e = e3;
                                }
                                try {
                                    bp9Var.e(true);
                                    a = t8i.a(file6, bp9Var.c0, bp9Var.S, bp9Var.T, true, bp9Var.j(vn9Var));
                                } catch (Exception e4) {
                                    e = e4;
                                    file7 = file3;
                                    file = file6;
                                    b = 1;
                                    bp9Var.i.post(new no9(bp9Var, e, b));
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
                                    h40 h40Var = bp9Var.n;
                                    if (h40Var != null) {
                                        file7 = file3;
                                        file = file6;
                                        j = j5;
                                        try {
                                            h40Var.d(j5 * 1000, bp9Var.T * 1000);
                                        } catch (Exception e5) {
                                            e = e5;
                                            b = 1;
                                            bp9Var.i.post(new no9(bp9Var, e, b));
                                            if (file != null) {
                                                t8i.c(file);
                                            }
                                            if (file7 != null) {
                                                t8i.c(file7);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        file7 = file3;
                                        file = file6;
                                        j = j5;
                                    }
                                    bp9Var.o.b("resume trim remux completed: requested=" + bp9Var.S + ".." + bp9Var.T + ", actualStartMs=" + a.a + ", mode=" + ((String) a.c) + ", retainedDurationMs=" + j4 + ", outputSize=" + bp9Var.c0.a.length() + ", elapsedMs=" + bp9.i(nanoTime));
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
            bp9Var.k();
            bp9Var.d0 = file5;
            if (!z) {
                bp9Var.o.b("resume prepared without remux: retainedDurationMs=" + j3 + ", elapsedMs=" + bp9.i(nanoTime));
            }
            bp9Var.i.post(new cc7(bp9Var, z, j2, j3, (byte) 1));
            if (file != null) {
                t8i.c(file);
            }
            if (file4 != null) {
                t8i.c(file4);
            }
        } catch (Exception e9) {
            e = e9;
            file7 = file4;
            bp9Var.i.post(new no9(bp9Var, e, b));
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
        u6a u6aVar = (u6a) this.c;
        a9c a9cVar = (a9c) this.d;
        TLMethod tLMethod = (TLMethod) this.e;
        k6a k6aVar = (k6a) this.f;
        u6aVar.h0(a9cVar.id, this.b);
        if (tLMethod instanceof p7e) {
            boc bocVar = ((p7e) tLMethod).answer;
            c1c c1cVar = bocVar.input_media;
            if (c1cVar instanceof o1c) {
                bocVar.input_media = k6aVar.t;
            } else if (c1cVar instanceof f1c) {
                bocVar.input_media = k6aVar.t;
            }
        } else if (tLMethod instanceof cfe) {
            cfe cfeVar = (cfe) tLMethod;
            c1c c1cVar2 = cfeVar.media;
            if (c1cVar2 instanceof o1c) {
                cfeVar.media = k6aVar.t;
            } else if (c1cVar2 instanceof f1c) {
                cfeVar.media = k6aVar.t;
            }
        } else if (tLMethod instanceof d6e) {
            TLMethod tLMethod2 = k6aVar.c;
            if (tLMethod2 instanceof cfe) {
                cfe cfeVar2 = (cfe) tLMethod2;
                c1c c1cVar3 = cfeVar2.media;
                if (c1cVar3 instanceof o1c) {
                    cfeVar2.media = k6aVar.t;
                } else if (c1cVar3 instanceof f1c) {
                    cfeVar2.media = k6aVar.t;
                }
            }
            d6e d6eVar = (d6e) tLMethod;
            c1c c1cVar4 = d6eVar.media;
            if (c1cVar4 instanceof o1c) {
                d6eVar.media = k6aVar.t;
            } else if (c1cVar4 instanceof f1c) {
                d6eVar.media = k6aVar.t;
            }
        } else if (tLMethod instanceof d9e) {
            d9e d9eVar = (d9e) tLMethod;
            c1c c1cVar5 = d9eVar.media;
            if (c1cVar5 instanceof o1c) {
                d9eVar.media = k6aVar.t;
            } else if (c1cVar5 instanceof f1c) {
                d9eVar.media = k6aVar.t;
            }
        }
        k6aVar.p = true;
        u6aVar.L(k6aVar, -1);
    }

    private final void g() {
        a9c a9cVar;
        u6a u6aVar = (u6a) this.c;
        d9e d9eVar = (d9e) this.d;
        n57 n57Var = (n57) this.f;
        int sendRequest = u6aVar.getConnectionsManager().sendRequest(d9eVar, new uf2((Object) u6aVar, this.b, (Object) n57Var, (Object) d9eVar, this.e, (byte) 4));
        if (n57Var == null || (a9cVar = n57Var.k) == null) {
            return;
        }
        a9cVar.reqId = sendRequest;
    }

    private final void h() {
        lja ljaVar = (lja) this.c;
        TLObject tLObject = (TLObject) this.e;
        bvb bvbVar = (bvb) this.d;
        gja gjaVar = (gja) this.f;
        ljaVar.H = false;
        boolean z = this.b;
        if (z) {
            ljaVar.b = false;
        }
        if (tLObject instanceof k8d) {
            ljaVar.b((k8d) tLObject, "get");
            return;
        }
        StringBuilder sb = new StringBuilder("getSimBindState error ");
        sb.append(bvbVar != null ? bvbVar.text : null);
        ljaVar.v(sb.toString());
        if (z) {
            gjaVar.run();
        }
    }

    private final void i() {
        double d;
        double d2;
        e eVar = (e) this.e;
        jpd jpdVar = (jpd) this.c;
        dsb dsbVar = (dsb) this.d;
        ku1 ku1Var = (ku1) this.f;
        File w = s5b.w(eVar.getCurrentAccount(), "webp");
        int o = yda.o();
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
            xc4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        vp6 vp6Var = new vp6(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(vp6Var);
        zlf zlfVar = new zlf();
        zlfVar.a = (byte) 0;
        zlfVar.C = jpdVar;
        sc4.I(yhf.w0);
        zlfVar.j = sc4.M(dsbVar, null, true, true).getAbsolutePath();
        zlfVar.c = 0.0f;
        zlfVar.d = 0.0f;
        zlfVar.f = 1.0f;
        zlfVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        zlfVar.q = floor;
        zlfVar.r = floor;
        zlfVar.v = 2.0f;
        zlfVar.B = dsbVar;
        if (n57.W2(dsbVar, true) || n57.c5(dsbVar)) {
            zlfVar.b = (byte) (zlfVar.b | (n57.W2(dsbVar, true) ? (byte) 1 : (byte) 4));
        }
        ArrayList arrayList2 = new ArrayList();
        vp6Var.p = arrayList2;
        arrayList2.add(zlfVar);
        vp6Var.t = 3000L;
        if (n57.W2(dsbVar, true)) {
            sc4.I(yhf.w0);
            File M = sc4.M(dsbVar, null, true, true);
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
                    vp6Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
        } else if (n57.c5(dsbVar)) {
            vp6Var.t = (long) (n57.K0(dsbVar) * 1000.0d);
        }
        PhotoViewer.s0().U1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.s0().p1(arrayList, 0, 11, false, new rd8((byte) 1), ku1Var);
        PhotoViewer s0 = PhotoViewer.s0();
        boolean z = this.b;
        s0.V(dsbVar, z ? dsbVar : null, true, null);
        aw2 e2 = aw2.e();
        if (!z) {
            jpdVar = null;
        }
        e2.T = jpdVar;
    }

    private final void j() {
        e9b e9bVar = (e9b) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        s5b s5bVar = (s5b) this.f;
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, this.b ? 95 : 99, new FileOutputStream(file));
        } catch (Exception e) {
            xc4.g(e, true);
        }
        pm.h3(new r2b((Object) e9bVar, (Object) s5bVar, (Object) file, (byte) 7));
    }

    private final void k() {
        ((mef) this.c).C0((TLMethod) this.d, this.b, (String) this.e, (ped) this.f);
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
                sk.c0(((rd7) this.c).currentAccount, (bvb) this.d, (e) this.e, (m2e) this.f, Boolean.valueOf(this.b));
                return;
            case 1:
                hg7 hg7Var = (hg7) this.c;
                a9c a9cVar = (a9c) this.d;
                boolean z4 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                try {
                    try {
                        try {
                            try {
                                try {
                                    sQLiteDatabase4 = hg7Var.b;
                                    Locale locale = Locale.US;
                                    i9 = a9cVar.id;
                                    j = 0;
                                } catch (Exception e) {
                                    e = e;
                                    sQLitePreparedStatement = null;
                                    z = true;
                                    sQLitePreparedStatement2 = null;
                                    try {
                                        hg7Var.p(e, z);
                                        sQLiteDatabase2 = hg7Var.b;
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
                                        sQLiteDatabase = hg7Var.b;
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
                                sQLiteCursor = sQLiteDatabase4.queryFinalized("SELECT uid, read_state, custom_params FROM messages_v2 WHERE mid = " + i9 + " AND uid = " + n57.E0(a9cVar) + " LIMIT 1", new Object[0]);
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
                                hg7Var.p(e, true);
                                if (sQLiteCursor != null) {
                                }
                                nativeByteBuffer = null;
                                hg7Var.b.beginTransaction();
                                if (a9cVar.dialog_id == j) {
                                }
                                hg7.M(a9cVar);
                                n57.G5(a9cVar);
                                hg7Var.B0(a9cVar.id, a9cVar);
                                NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(a9cVar.getObjectSize());
                                a9cVar.serializeToStream(nativeByteBuffer4);
                                long e5 = hg7Var.getUserConfig().e();
                                i2 = 0;
                                long j3 = j;
                                ArrayList arrayList4 = null;
                                for (int i11 = 2; i2 < i11; i11 = 2) {
                                }
                                z2 = z4;
                                if (ut6.u(a9cVar)) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                nativeByteBuffer4.reuse();
                                hg7Var.b.commitTransaction();
                                if (z2) {
                                }
                                if (arrayList != null) {
                                }
                                sQLiteDatabase3 = hg7Var.b;
                                if (sQLiteDatabase3 == null) {
                                }
                                sQLiteDatabase3.commitTransaction();
                                return;
                            }
                            if (!sQLiteCursor.next()) {
                                sQLiteCursor.dispose();
                                sQLiteCursor.dispose();
                                sQLiteDatabase3 = hg7Var.b;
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
                                hg7Var.p(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                nativeByteBuffer = null;
                                hg7Var.b.beginTransaction();
                                if (a9cVar.dialog_id == j) {
                                }
                                hg7.M(a9cVar);
                                n57.G5(a9cVar);
                                hg7Var.B0(a9cVar.id, a9cVar);
                                NativeByteBuffer nativeByteBuffer42 = new NativeByteBuffer(a9cVar.getObjectSize());
                                a9cVar.serializeToStream(nativeByteBuffer42);
                                long e52 = hg7Var.getUserConfig().e();
                                i2 = 0;
                                long j32 = j;
                                ArrayList arrayList42 = null;
                                while (i2 < i11) {
                                }
                                z2 = z4;
                                if (ut6.u(a9cVar)) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                nativeByteBuffer42.reuse();
                                hg7Var.b.commitTransaction();
                                if (z2) {
                                }
                                if (arrayList != null) {
                                }
                                sQLiteDatabase3 = hg7Var.b;
                                if (sQLiteDatabase3 == null) {
                                }
                                sQLiteDatabase3.commitTransaction();
                                return;
                            }
                            hg7Var.b.beginTransaction();
                            if (a9cVar.dialog_id == j) {
                                n57.E0(a9cVar);
                            }
                            hg7.M(a9cVar);
                            n57.G5(a9cVar);
                            hg7Var.B0(a9cVar.id, a9cVar);
                            NativeByteBuffer nativeByteBuffer422 = new NativeByteBuffer(a9cVar.getObjectSize());
                            a9cVar.serializeToStream(nativeByteBuffer422);
                            long e522 = hg7Var.getUserConfig().e();
                            i2 = 0;
                            long j322 = j;
                            ArrayList arrayList422 = null;
                            while (i2 < i11) {
                                int i12 = i2 == r6 ? r6 : i10;
                                int i13 = i2;
                                long h2 = n57.h2(hg7Var.currentAccount, a9cVar, hg7Var.b0(a9cVar.dialog_id));
                                long j4 = a9cVar.dialog_id;
                                if (i12 == 0) {
                                    z3 = z4;
                                    executeFast = hg7Var.b.executeFast("REPLACE INTO messages_v2 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?, ?)");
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
                                    executeFast = hg7Var.b.executeFast("REPLACE INTO messages_topics VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?)");
                                    if (j4 == e522) {
                                        try {
                                            if (n57.Y1(e522, a9cVar) != j322) {
                                                if (arrayList422 == null) {
                                                    arrayList422 = new ArrayList();
                                                }
                                                arrayList422.add(a9cVar);
                                            }
                                        } catch (Exception e7) {
                                            e = e7;
                                            sQLitePreparedStatement = executeFast;
                                            z = true;
                                            sQLitePreparedStatement2 = null;
                                            hg7Var.p(e, z);
                                            sQLiteDatabase2 = hg7Var.b;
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
                                            sQLiteDatabase = hg7Var.b;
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
                                executeFast.bindInteger(1, a9cVar.id);
                                executeFast.bindLong(2, j4);
                                if (i12 != 0) {
                                    executeFast.bindLong(3, h2);
                                    i5 = 4;
                                } else {
                                    i5 = 3;
                                }
                                executeFast.bindInteger(i5, i);
                                executeFast.bindInteger(i5 + 1, a9cVar.send_state);
                                executeFast.bindInteger(i5 + 2, a9cVar.date);
                                int i14 = i5 + 4;
                                executeFast.bindByteBuffer(i5 + 3, nativeByteBuffer422);
                                int i15 = i5 + 5;
                                executeFast.bindInteger(i14, (a9cVar.out || a9cVar.from_scheduled) ? 1 : 0);
                                int i16 = i5 + 6;
                                executeFast.bindInteger(i15, a9cVar.ttl);
                                int i17 = i5 + 7;
                                if ((a9cVar.flags & 1024) != 0) {
                                    executeFast.bindInteger(i16, a9cVar.views);
                                } else {
                                    executeFast.bindInteger(i16, hg7.f0(a9cVar));
                                }
                                if (a9cVar.replyStory != null) {
                                    nativeByteBuffer2 = new NativeByteBuffer(a9cVar.replyStory.getObjectSize());
                                    a9cVar.replyStory.serializeToStream(nativeByteBuffer2);
                                    i6 = i17 + 1;
                                    executeFast.bindByteBuffer(i17, nativeByteBuffer2);
                                } else {
                                    i6 = i17 + 1;
                                    executeFast.bindNull(i17);
                                    nativeByteBuffer2 = null;
                                }
                                int i18 = a9cVar.stickerVerified;
                                executeFast.bindInteger(i6, i18 == 0 ? 1 : i18 == 2 ? 2 : 0);
                                executeFast.bindInteger(i6 + 1, a9cVar.mentioned ? 1 : 0);
                                int i19 = i6 + 3;
                                executeFast.bindInteger(i6 + 2, a9cVar.forwards);
                                if (a9cVar.replies != null) {
                                    nativeByteBuffer3 = new NativeByteBuffer(a9cVar.replies.getObjectSize());
                                    a9cVar.replies.serializeToStream(nativeByteBuffer3);
                                    i7 = i6 + 4;
                                    executeFast.bindByteBuffer(i19, nativeByteBuffer3);
                                } else {
                                    i7 = i6 + 4;
                                    executeFast.bindNull(i19);
                                    nativeByteBuffer3 = null;
                                }
                                agc agcVar = a9cVar.reply_to;
                                int i20 = i7 + 1;
                                if (agcVar != null) {
                                    int i21 = agcVar.reply_to_top_id;
                                    if (i21 == 0) {
                                        i21 = agcVar.reply_to_msg_id;
                                    }
                                    executeFast.bindInteger(i7, i21);
                                } else {
                                    executeFast.bindInteger(i7, 0);
                                }
                                int i22 = i20 + 1;
                                ylc ylcVar = a9cVar.peer_id;
                                executeFast.bindLong(i20, ylcVar != null ? ylcVar.channel_id : j322);
                                int i23 = i20 + 2;
                                if (nativeByteBuffer != null) {
                                    executeFast.bindByteBuffer(i22, nativeByteBuffer);
                                } else {
                                    executeFast.bindNull(i22);
                                }
                                if (i12 == 0) {
                                    if ((a9cVar.flags & 131072) != 0) {
                                        i8 = i23 + 1;
                                        executeFast.bindLong(i23, a9cVar.grouped_id);
                                    } else {
                                        i8 = i23 + 1;
                                        executeFast.bindNull(i23);
                                    }
                                    i23 = i8;
                                }
                                agc agcVar2 = a9cVar.reply_to;
                                if (agcVar2 != null) {
                                    executeFast.bindInteger(i23, agcVar2.story_id);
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
                            if (ut6.u(a9cVar)) {
                                int i24 = 0;
                                int i25 = 2;
                                while (i24 < i25) {
                                    boolean z5 = i24 == 1;
                                    long h22 = n57.h2(hg7Var.currentAccount, a9cVar, hg7Var.b0(a9cVar.dialog_id));
                                    if (z5 && h22 == j322) {
                                        i3 = 2;
                                    } else {
                                        SQLiteDatabase sQLiteDatabase5 = hg7Var.b;
                                        SQLitePreparedStatement executeFast2 = i24 == 0 ? sQLiteDatabase5.executeFast("REPLACE INTO media_v4 VALUES(?, ?, ?, ?, ?)") : sQLiteDatabase5.executeFast("REPLACE INTO media_topics VALUES(?, ?, ?, ?, ?, ?)");
                                        try {
                                            executeFast2.requery();
                                            executeFast2.bindInteger(1, a9cVar.id);
                                            i3 = 2;
                                            executeFast2.bindLong(2, a9cVar.dialog_id);
                                            if (i24 != 0) {
                                                executeFast2.bindLong(3, h22);
                                                i4 = 4;
                                            } else {
                                                i4 = 3;
                                            }
                                            executeFast2.bindInteger(i4, a9cVar.date);
                                            executeFast2.bindInteger(i4 + 1, ut6.i0(a9cVar));
                                            executeFast2.bindByteBuffer(i4 + 2, nativeByteBuffer422);
                                            executeFast2.step();
                                            executeFast2.dispose();
                                        } catch (Exception e8) {
                                            e = e8;
                                            sQLitePreparedStatement2 = executeFast2;
                                            sQLitePreparedStatement = null;
                                            z = true;
                                            hg7Var.p(e, z);
                                            sQLiteDatabase2 = hg7Var.b;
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
                                            sQLiteDatabase = hg7Var.b;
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
                            hg7Var.b.commitTransaction();
                            if (z2) {
                                HashMap hashMap = new HashMap();
                                HashMap hashMap2 = new HashMap();
                                for (int i26 = 0; i26 < arrayList2.size(); i26++) {
                                    w8d w8dVar = (w8d) arrayList2.get(i26);
                                    hashMap.put(Long.valueOf(w8dVar.id), w8dVar);
                                }
                                for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                    jlb jlbVar = (jlb) arrayList3.get(i27);
                                    hashMap2.put(Long.valueOf(jlbVar.id), jlbVar);
                                }
                                arrayList = arrayList422;
                                n57 n57Var = new n57(hg7Var.currentAccount, a9cVar, (AbstractMap) hashMap, (AbstractMap) hashMap2, true, true);
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(n57Var);
                                pm.h3(new ka7(hg7Var, n57Var, arrayList5, (byte) 11));
                            } else {
                                arrayList = arrayList422;
                            }
                            if (arrayList != null) {
                                pm.h3(new q51(hg7Var, arrayList, (byte) 15));
                            }
                            sQLiteDatabase3 = hg7Var.b;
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
                            hg7Var.p(e, z);
                            sQLiteDatabase2 = hg7Var.b;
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
                xj0 xj0Var = (xj0) this.c;
                String str = (String) this.d;
                Bitmap bitmap = (Bitmap) this.e;
                boolean z6 = this.b;
                Bitmap bitmap2 = (Bitmap) this.f;
                if (TextUtils.equals((String) xj0Var.a, str)) {
                    xj0Var.f = null;
                    Bitmap bitmap3 = (Bitmap) xj0Var.c;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    xj0Var.c = bitmap;
                    ((Runnable) xj0Var.e).run();
                } else {
                    bitmap.recycle();
                }
                if (z6) {
                    bitmap2.recycle();
                    return;
                }
                return;
            case 3:
                jqd jqdVar = (jqd) this.c;
                boolean z7 = this.b;
                String str2 = (String) this.d;
                sec secVar = (sec) this.f;
                e eVar = (e) this.e;
                if (jqdVar instanceof kqd) {
                    q3h.d(z7, str2, (kqd) jqdVar, secVar, eVar.getParentActivity(), eVar.getResourceProvider());
                    return;
                } else {
                    if (jqdVar instanceof lqd) {
                        q3h.e(z7, str2, (lqd) jqdVar, secVar, eVar.getParentActivity(), eVar.getResourceProvider());
                        return;
                    }
                    return;
                }
            case 4:
                r51 r51Var = (r51) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                boolean z8 = this.b;
                ArrayList arrayList9 = r51Var.b;
                arrayList9.clear();
                arrayList9.addAll(arrayList6);
                int i28 = r51Var.a;
                rd7.w1(i28).o4(arrayList7, true);
                rd7.w1(i28).h4(arrayList8, true);
                jq7.f(i28).k(jq7.H1, new Object[0]);
                r51Var.c = false;
                r51Var.e(false, z8);
                return;
            case 5:
                ((CameraController) this.c).lambda$recordVideo$12((CameraController.ICameraView) this.d, (File) this.e, this.b, (Runnable) this.f);
                return;
            case 6:
                zj1 zj1Var = (zj1) this.c;
                bvb bvbVar = (bvb) this.d;
                TLObject tLObject = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z9 = this.b;
                if (bvbVar == null) {
                    oed oedVar = (oed) tLObject;
                    twoStepVerificationActivity.H = oedVar;
                    TwoStepVerificationActivity.l0(oedVar);
                    zj1Var.G(z9, twoStepVerificationActivity.k0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 7:
                ku1 ku1Var = (ku1) this.c;
                mq1 mq1Var = (mq1) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                um1 um1Var = (um1) this.f;
                boolean z10 = this.b;
                mq1Var.c(false);
                if (tLObject2 instanceof mid) {
                    mid midVar = (mid) tLObject2;
                    ku1Var.getMessagesController().o4(midVar.users, false);
                    ku1Var.getMessagesController().h4(midVar.chats, false);
                    long n = pth.n(midVar.peer);
                    if (n >= 0) {
                        obj = ku1Var.getMessagesController().b2(Long.valueOf(n));
                    } else if (n < 0) {
                        obj = ku1Var.getMessagesController().O0(Long.valueOf(-n));
                    }
                }
                um1Var.a(obj, Boolean.valueOf(z10));
                return;
            case 8:
                a();
                return;
            case 9:
                boolean[] zArr = (boolean[]) this.c;
                xm3 xm3Var = (xm3) this.d;
                String str3 = (String) this.e;
                int[] iArr = (int[]) this.f;
                boolean z11 = this.b;
                ym3[] ym3VarArr = DictationAsr.a;
                if (zArr[0]) {
                    return;
                }
                xm3Var.a(str3, iArr, z11);
                return;
            case 10:
                ou3 ou3Var = (ou3) this.c;
                boolean z12 = this.b;
                yc ycVar = (yc) this.d;
                String str4 = (String) this.e;
                TextView textView = (TextView) this.f;
                ClipboardManager clipboardManager = (ClipboardManager) ou3Var.getContext().getSystemService("clipboard");
                r6 = (z12 && (TextUtils.isEmpty(ycVar.getText()) || TextUtils.equals(ycVar.getText().toString(), str4)) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? 1 : 0;
                qm8.u(textView.animate().alpha(r6 != 0 ? 1.0f : 0.0f).scaleX(r6 != 0 ? 1.0f : 0.7f).scaleY(r6 == 0 ? 0.7f : 1.0f), q33.h, 300L);
                return;
            case 11:
                zw3 zw3Var = (zw3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                boolean z13 = this.b;
                xae xaeVar = (xae) this.e;
                String str5 = (String) this.f;
                bx3 bx3Var = zw3Var.s;
                ArrayList arrayList10 = bx3Var.n;
                if (zw3Var.r) {
                    if (!(tLObject3 instanceof old)) {
                        sx3 sx3Var = bx3Var.r;
                        int i29 = sx3.B1;
                        zw3Var.d = ConnectionsManager.getInstance(sx3Var.a).sendRequest(xaeVar, new oj1(zw3Var, str5, z13, b));
                        return;
                    }
                    old oldVar = (old) tLObject3;
                    zw3Var.h = oldVar.next_offset;
                    if (z13) {
                        arrayList10.clear();
                    }
                    arrayList10.size();
                    arrayList10.addAll(oldVar.results);
                    zw3Var.f();
                    bx3Var.d.c(false);
                    zw3Var.r = false;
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
                ((m) this.c).G0(this.b, (String) this.d, (String) this.e, (kzd) this.f);
                return;
            case 16:
                ((m) this.c).F0((bvb) this.d, this.b, (TLObject) this.e, (String) this.f);
                return;
            case 17:
                k8i.f((e) this.e, (Context) this.c, (ave) this.d, (yq) this.f, this.b);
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
                sff sffVar = (sff) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                boolean z14 = this.b;
                xjf xjfVar = (xjf) this.f;
                ArrayList arrayList12 = sffVar.b;
                HashSet hashSet = new HashSet();
                ArrayList arrayList13 = new ArrayList();
                for (int i30 = 0; i30 < zArr2.length; i30++) {
                    if (zArr2[i30]) {
                        rff rffVar = (rff) arrayList11.get(i30);
                        arrayList13.add(rffVar);
                        hashSet.add(Long.valueOf(rffVar.b));
                    }
                }
                if (!z14) {
                    int i31 = 0;
                    while (i31 < arrayList12.size()) {
                        if (hashSet.contains(Long.valueOf(((rff) arrayList12.get(i31)).b))) {
                            arrayList12.remove(i31);
                            i31--;
                        }
                        i31++;
                    }
                    if (!hashSet.isEmpty()) {
                        sffVar.d();
                        jq7.f(sffVar.a).k(203, new Object[0]);
                        sffVar.e();
                    }
                }
                xjfVar.a(arrayList13);
                return;
        }
    }

    public /* synthetic */ fb7(lja ljaVar, boolean z, TLObject tLObject, bvb bvbVar, gja gjaVar) {
        this.a = (byte) 21;
        this.c = ljaVar;
        this.b = z;
        this.e = tLObject;
        this.d = bvbVar;
        this.f = gjaVar;
    }

    public /* synthetic */ fb7(jqd jqdVar, boolean z, String str, long j, sec secVar, e eVar) {
        this.a = (byte) 3;
        this.c = jqdVar;
        this.b = z;
        this.d = str;
        this.f = secVar;
        this.e = eVar;
    }

    public /* synthetic */ fb7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public /* synthetic */ fb7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public /* synthetic */ fb7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ fb7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ fb7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
