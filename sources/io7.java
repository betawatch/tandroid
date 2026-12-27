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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ io7(wpa wpaVar, a5d a5dVar, vh7 vh7Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = wpaVar;
        this.d = a5dVar;
        this.f = vh7Var;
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
        kp3 kp3Var = (kp3) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        zp3 zp3Var = kp3Var.a;
        int i8 = 0;
        if (tL_error == null) {
            TLRPC.User b2 = zp3Var.getMessagesController().b2(Long.valueOf(zp3Var.getUserConfig().e()));
            if (b2 == null) {
                b2 = zp3Var.getUserConfig().f();
                if (b2 == null) {
                    return;
                } else {
                    zp3Var.getMessagesController().p4(b2, false, false);
                }
            } else {
                zp3Var.getUserConfig().v(b2);
            }
            lpc lpcVar = (lpc) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = lpcVar.photo.sizes;
            TLRPC.PhotoSize y = hk4.y(arrayList, e38.f2, false, null, false);
            TLRPC.PhotoSize y2 = hk4.y(arrayList, 800, false, null, false);
            TLRPC.VideoSize z = lpcVar.photo.video_sizes.isEmpty() ? null : hk4.z(1000, lpcVar.photo.video_sizes);
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = lpcVar.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && zp3Var.l4 != null) {
                i5 = ((e) zp3Var).currentAccount;
                hk4.I(i5);
                File M = hk4.M(y, null, true, true);
                i6 = ((e) zp3Var).currentAccount;
                hk4.I(i6);
                hk4.M(zp3Var.l4, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(zp3Var.l4.volume_id);
                sb.append("_");
                String j = ayb.j(sb, zp3Var.l4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                String j2 = ayb.j(sb2, y.location.local_id, "@50_50");
                nz5 z2 = nz5.z();
                i7 = ((e) zp3Var).currentAccount;
                z2.P(j, j2, oz5.m(i7, 1, b2));
            }
            if (z != null && str != null) {
                i4 = ((e) zp3Var).currentAccount;
                hk4.I(i4);
                new File(str).renameTo(hk4.M(z, "mp4", true, true));
            } else if (y2 != null && zp3Var.m4 != null) {
                i2 = ((e) zp3Var).currentAccount;
                hk4.I(i2);
                File M2 = hk4.M(y2, null, true, true);
                i3 = ((e) zp3Var).currentAccount;
                hk4.I(i3);
                hk4.M(zp3Var.m4, null, true, true).renameTo(M2);
            }
            zp3Var.getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            i8 = 0;
            zp3Var.getMessagesStorage().r1(arrayList2, null, false, true);
            TLRPC.UserFull c2 = zp3Var.getMessagesController().c2(zp3Var.getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = lpcVar.photo;
                zp3Var.getMessagesStorage().q2(c2, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        zp3Var.l4 = fileLocation;
        zp3Var.m4 = fileLocation;
        e38 notificationCenter = zp3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i8] = Integer.valueOf(kq7.A5);
        notificationCenter.k(2, objArr);
        zp3Var.getNotificationCenter().k(e38.l0, new Object[i8]);
        zp3Var.getUserConfig().u(true);
        i = ((e) zp3Var).currentAccount;
        kq7.w1(i).C4(0L, "USERPIC_SETUP");
        zp3Var.y5();
        q51 q51Var = zp3Var.n4;
        if (q51Var != null) {
            h51 h51Var = (h51) q51Var.e;
            h51Var.d.c(qo6.M0(this.b ? 2131742139 : 2131742141, null), true, true);
            h51Var.setProgress(1.0f);
            k41 button = h51Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            g19.u(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), d93.h, 360L);
            q51 q51Var2 = zp3Var.n4;
            q51Var2.j = 5000;
            q51Var2.i(false);
            zp3Var.n4.i(true);
        }
    }

    private final void b() {
        r84 r84Var = (r84) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        r84Var.a.remove(str2);
        j94 j94Var = r84Var.b;
        o84 o84Var = j94Var.n0;
        HashMap hashMap = j94Var.p0;
        boolean z = o84Var.w;
        boolean z2 = this.b;
        if (z && o84Var.x.equals(str)) {
            j94Var.n0.E(str, "", false, true, z2, str2, tLObject);
            return;
        }
        if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            r84Var.a(str, false);
        } else {
            if (!(tLObject instanceof TLRPC.messages_BotResults) || hashMap.containsKey(str2)) {
                return;
            }
            hashMap.put(str2, (TLRPC.messages_BotResults) tLObject);
        }
    }

    private final void c() {
        boolean isEmpty;
        int i;
        int i2;
        yf4 yf4Var = (yf4) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        boolean z = this.b;
        df dfVar = (df) this.f;
        if (tLObject instanceof TLRPC.Updates) {
            Utilities.d.b(new e34(yf4Var, tLObject, (byte) 13));
            e T = LaunchActivity.T();
            if (T != null && ((isEmpty = TextUtils.isEmpty(tL_textWithEntities.text)) || !z)) {
                x51 b0 = x51.b0(T);
                if (isEmpty) {
                    i = R.raw.ic_delete;
                    i2 = 2131750776;
                } else {
                    i = R.raw.contact_check;
                    i2 = 2131750774;
                }
                sw2.v(null, i2, b0, i, 36);
            }
        }
        dfVar.dismiss();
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
        TLRPC.MessageReplies messageReplies;
        int i;
        int i2;
        io7 io7Var = this;
        at7 at7Var = (at7) io7Var.c;
        fv6 fv6Var = (fv6) io7Var.d;
        fv6 fv6Var2 = (fv6) io7Var.e;
        fv6 fv6Var3 = (fv6) io7Var.f;
        boolean z3 = true;
        try {
            at7Var.b.beginTransaction();
            try {
                int i3 = 2;
                if (!at7.t0(fv6Var)) {
                    try {
                        SQLitePreparedStatement executeFast2 = at7Var.b.executeFast("UPDATE messages_v2 SET media = max((SELECT media FROM messages_v2 WHERE mid = ? AND uid = ?), ?) WHERE mid = ? AND uid = ?");
                        int i4 = 0;
                        while (i4 < fv6Var.m()) {
                            try {
                                long j = fv6Var.j(i4);
                                SparseIntArray sparseIntArray = (SparseIntArray) fv6Var.n(i4);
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
                                    at7Var.p(e, z3);
                                    if (z) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    z3 = z;
                                    if (z3 && (sQLiteDatabase = at7Var.b) != null) {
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
                        at7Var.p(e, z3);
                        if (z && (sQLiteDatabase2 = at7Var.b) != null) {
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
                if (!at7.t0(fv6Var2)) {
                    executeFast = at7Var.b.executeFast("UPDATE messages_v2 SET forwards = max((SELECT forwards FROM messages_v2 WHERE mid = ? AND uid = ?), ?) WHERE mid = ? AND uid = ?");
                    for (int i6 = 0; i6 < fv6Var2.m(); i6++) {
                        try {
                            long j2 = fv6Var2.j(i6);
                            SparseIntArray sparseIntArray2 = (SparseIntArray) fv6Var2.n(i6);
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
                            at7Var.p(e, z3);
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
                if (!at7.t0(fv6Var3)) {
                    executeFast = at7Var.b.executeFast("UPDATE messages_v2 SET replies_data = ? WHERE mid = ? AND uid = ?");
                    int i8 = 0;
                    while (i8 < fv6Var3.m()) {
                        try {
                            long j3 = fv6Var3.j(i8);
                            SparseArray sparseArray = (SparseArray) fv6Var3.n(i8);
                            int size3 = sparseArray.size();
                            int i9 = 0;
                            while (i9 < size3) {
                                int keyAt3 = sparseArray.keyAt(i9);
                                SQLiteDatabase sQLiteDatabase3 = at7Var.b;
                                Locale locale = Locale.US;
                                SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT replies_data FROM messages_v2 WHERE mid = " + keyAt3 + " AND uid = " + j3, new Object[0]);
                                boolean next = queryFinalized.next();
                                if (next) {
                                    NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                                    if (byteBufferValue != null) {
                                        z2 = z3;
                                        try {
                                            messageReplies = TLRPC.MessageReplies.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                            byteBufferValue.reuse();
                                            queryFinalized.dispose();
                                            if (!next) {
                                                TLRPC.MessageReplies messageReplies2 = (TLRPC.MessageReplies) sparseArray.get(sparseArray.keyAt(i9));
                                                boolean z4 = io7Var.b;
                                                if (z4 || messageReplies == null || (i2 = messageReplies.replies_pts) == 0 || messageReplies2.replies_pts > i2 || messageReplies2.read_max_id > messageReplies.read_max_id || messageReplies2.max_id > messageReplies.max_id) {
                                                    if (z4) {
                                                        if (messageReplies == null) {
                                                            messageReplies = new TLRPC.TL_messageReplies();
                                                            messageReplies.flags |= 2;
                                                        }
                                                        messageReplies.replies += messageReplies2.replies;
                                                        int size4 = messageReplies2.recent_repliers.size();
                                                        for (int i10 = 0; i10 < size4; i10++) {
                                                            long F1 = vh7.F1(messageReplies2.recent_repliers.get(i10));
                                                            int size5 = messageReplies.recent_repliers.size();
                                                            int i11 = 0;
                                                            while (i11 < size5) {
                                                                int i12 = size5;
                                                                if (F1 == vh7.F1(messageReplies.recent_repliers.get(i11))) {
                                                                    messageReplies.recent_repliers.remove(i11);
                                                                    i11--;
                                                                    size5 = i12 - 1;
                                                                } else {
                                                                    size5 = i12;
                                                                }
                                                                i11++;
                                                            }
                                                        }
                                                        messageReplies.recent_repliers.addAll(0, messageReplies2.recent_repliers);
                                                        while (messageReplies.recent_repliers.size() > 3) {
                                                            messageReplies.recent_repliers.remove(0);
                                                        }
                                                        messageReplies2 = messageReplies;
                                                    }
                                                    if (messageReplies != null && (i = messageReplies.read_max_id) > messageReplies2.read_max_id) {
                                                        messageReplies2.read_max_id = i;
                                                    }
                                                    executeFast.requery();
                                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(messageReplies2.getObjectSize());
                                                    messageReplies2.serializeToStream(nativeByteBuffer);
                                                    executeFast.bindByteBuffer(z2 ? 1 : 0, nativeByteBuffer);
                                                    executeFast.bindInteger(2, keyAt3);
                                                    executeFast.bindLong(3, j3);
                                                    executeFast.step();
                                                    nativeByteBuffer.reuse();
                                                }
                                            }
                                            i9++;
                                            io7Var = this;
                                            z3 = true;
                                        } catch (Exception e4) {
                                            e = e4;
                                            sQLitePreparedStatement = executeFast;
                                            z3 = z2;
                                            z = z3;
                                            at7Var.p(e, z3);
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
                                messageReplies = null;
                                queryFinalized.dispose();
                                if (!next) {
                                }
                                i9++;
                                io7Var = this;
                                z3 = true;
                            }
                            i8++;
                            io7Var = this;
                            z3 = true;
                        } catch (Exception e5) {
                            e = e5;
                            sQLitePreparedStatement = executeFast;
                            z3 = true;
                            z = true;
                            at7Var.p(e, z3);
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
                at7Var.b.commitTransaction();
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
        hf3 a;
        long j;
        File file4;
        File file5;
        long j2;
        long j3;
        y6a y6aVar = (y6a) this.c;
        boolean z = this.b;
        q5a q5aVar = (q5a) this.d;
        u6a u6aVar = (u6a) this.e;
        File file6 = (File) this.f;
        y6aVar.getClass();
        long nanoTime = System.nanoTime();
        File file7 = null;
        try {
            try {
                try {
                    y6aVar.k();
                    long j4 = y6aVar.N;
                    if (z) {
                        try {
                            try {
                                synchronized (q5aVar) {
                                    try {
                                        q5aVar.y = true;
                                        try {
                                            q5aVar.g();
                                            q5aVar.y = false;
                                            try {
                                            } catch (Exception e) {
                                                e = e;
                                                file = file6;
                                                file2 = null;
                                                b = 1;
                                                file7 = file2;
                                                y6aVar.i.post(new j6a(y6aVar, e, b));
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
                                            q5aVar.y = false;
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
                                            y6aVar.i.post(new j6a(y6aVar, e, b));
                                            if (file != null) {
                                            }
                                            if (file7 != null) {
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            file7 = file2;
                                            if (file != null) {
                                                z5h.c(file);
                                            }
                                            if (file7 != null) {
                                                z5h.c(file7);
                                            }
                                            throw th;
                                        }
                                    }
                                }
                                try {
                                    y6aVar.k();
                                    y6aVar.p(u6aVar, 1);
                                    file3 = q5aVar.a;
                                } catch (Exception e3) {
                                    e = e3;
                                }
                                try {
                                    y6aVar.e(true);
                                    a = z5h.a(file6, y6aVar.c0, y6aVar.S, y6aVar.T, true, y6aVar.j(q5aVar));
                                } catch (Exception e4) {
                                    e = e4;
                                    file7 = file3;
                                    file = file6;
                                    b = 1;
                                    y6aVar.i.post(new j6a(y6aVar, e, b));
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
                                    c50 c50Var = y6aVar.n;
                                    if (c50Var != null) {
                                        file7 = file3;
                                        file = file6;
                                        j = j5;
                                        try {
                                            c50Var.d(j5 * 1000, y6aVar.T * 1000);
                                        } catch (Exception e5) {
                                            e = e5;
                                            b = 1;
                                            y6aVar.i.post(new j6a(y6aVar, e, b));
                                            if (file != null) {
                                                z5h.c(file);
                                            }
                                            if (file7 != null) {
                                                z5h.c(file7);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        file7 = file3;
                                        file = file6;
                                        j = j5;
                                    }
                                    y6aVar.o.b("resume trim remux completed: requested=" + y6aVar.S + ".." + y6aVar.T + ", actualStartMs=" + a.a + ", mode=" + ((String) a.c) + ", retainedDurationMs=" + j4 + ", outputSize=" + y6aVar.c0.a.length() + ", elapsedMs=" + y6a.i(nanoTime));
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
            y6aVar.k();
            y6aVar.d0 = file5;
            if (!z) {
                y6aVar.o.b("resume prepared without remux: retainedDurationMs=" + j3 + ", elapsedMs=" + y6a.i(nanoTime));
            }
            y6aVar.i.post(new oo7(y6aVar, z, j2, j3, (byte) 1));
            if (file != null) {
                z5h.c(file);
            }
            if (file4 != null) {
                z5h.c(file4);
            }
        } catch (Exception e9) {
            e = e9;
            file7 = file4;
            y6aVar.i.post(new j6a(y6aVar, e, b));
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
        wpa wpaVar = (wpa) this.c;
        TLRPC.Message message = (TLRPC.Message) this.d;
        TLMethod tLMethod = (TLMethod) this.e;
        ipa ipaVar = (ipa) this.f;
        wpaVar.h0(message.id, this.b);
        if (tLMethod instanceof m3d) {
            TLRPC.PollAnswer pollAnswer = ((m3d) tLMethod).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = ipaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = ipaVar.t;
            }
        } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = ipaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = ipaVar.t;
            }
        } else if (tLMethod instanceof y1d) {
            TLMethod tLMethod2 = ipaVar.c;
            if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = ipaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = ipaVar.t;
                }
            }
            y1d y1dVar = (y1d) tLMethod;
            TLRPC.InputMedia inputMedia4 = y1dVar.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                y1dVar.media = ipaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                y1dVar.media = ipaVar.t;
            }
        } else if (tLMethod instanceof a5d) {
            a5d a5dVar = (a5d) tLMethod;
            TLRPC.InputMedia inputMedia5 = a5dVar.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                a5dVar.media = ipaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                a5dVar.media = ipaVar.t;
            }
        }
        ipaVar.p = true;
        wpaVar.L(ipaVar, -1);
    }

    private final void g() {
        TLRPC.Message message;
        wpa wpaVar = (wpa) this.c;
        a5d a5dVar = (a5d) this.d;
        vh7 vh7Var = (vh7) this.f;
        int sendRequest = wpaVar.getConnectionsManager().sendRequest(a5dVar, new ok2((Object) wpaVar, this.b, (Object) vh7Var, (Object) a5dVar, this.e, (byte) 4));
        if (vh7Var == null || (message = vh7Var.k) == null) {
            return;
        }
        message.reqId = sendRequest;
    }

    private final void h() {
        c4b c4bVar = (c4b) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        y3b y3bVar = (y3b) this.f;
        c4bVar.H = false;
        boolean z = this.b;
        if (z) {
            c4bVar.b = false;
        }
        if (tLObject instanceof TLRPC.Updates) {
            c4bVar.b((TLRPC.Updates) tLObject, "get");
            return;
        }
        StringBuilder sb = new StringBuilder("getSimBindState error ");
        sb.append(tL_error != null ? tL_error.text : null);
        c4bVar.v(sb.toString());
        if (z) {
            y3bVar.run();
        }
    }

    private final void i() {
        double d;
        double d2;
        e eVar = (e) this.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        rx1 rx1Var = (rx1) this.f;
        File w = urb.w(eVar.getCurrentAccount(), "webp");
        int o = pxa.o();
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
            mk4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        t17 t17Var = new t17(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(t17Var);
        qje qjeVar = new qje();
        qjeVar.a = (byte) 0;
        qjeVar.C = tL_messages_stickerSet;
        hk4.I(mfe.w0);
        qjeVar.j = hk4.M(document, null, true, true).getAbsolutePath();
        qjeVar.c = 0.0f;
        qjeVar.d = 0.0f;
        qjeVar.f = 1.0f;
        qjeVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        qjeVar.q = floor;
        qjeVar.r = floor;
        qjeVar.v = 2.0f;
        qjeVar.B = document;
        if (vh7.U2(document, true) || vh7.a5(document)) {
            qjeVar.b = (byte) (qjeVar.b | (vh7.U2(document, true) ? (byte) 1 : (byte) 4));
        }
        ArrayList arrayList2 = new ArrayList();
        t17Var.p = arrayList2;
        arrayList2.add(qjeVar);
        t17Var.t = 3000L;
        if (vh7.U2(document, true)) {
            hk4.I(mfe.w0);
            File M = hk4.M(document, null, true, true);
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
                    t17Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        } else if (vh7.a5(document)) {
            t17Var.t = (long) (vh7.K0(document) * 1000.0d);
        }
        PhotoViewer.s0().U1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.s0().p1(arrayList, 0, 11, false, new snb(), rx1Var);
        PhotoViewer s0 = PhotoViewer.s0();
        boolean z = this.b;
        s0.V(document, z ? document : null, true, null);
        h13 e2 = h13.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void j() {
        lvb lvbVar = (lvb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        urb urbVar = (urb) this.f;
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, this.b ? 95 : 99, new FileOutputStream(file));
        } catch (Exception e) {
            mk4.g(e, true);
        }
        an.h3(new yob((Object) lvbVar, (Object) urbVar, (Object) file, (byte) 6));
    }

    private final void k() {
        ((ybe) this.c).C0((TLMethod) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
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
                dl.c0(((kq7) this.c).currentAccount, (TLRPC.TL_error) this.d, (e) this.e, (hyc) this.f, Boolean.valueOf(this.b));
                return;
            case 1:
                at7 at7Var = (at7) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z4 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                try {
                    try {
                        try {
                            try {
                                try {
                                    sQLiteDatabase4 = at7Var.b;
                                    Locale locale = Locale.US;
                                    i9 = message.id;
                                    j = 0;
                                } catch (Exception e) {
                                    e = e;
                                    sQLitePreparedStatement = null;
                                    z = true;
                                    sQLitePreparedStatement2 = null;
                                    try {
                                        at7Var.p(e, z);
                                        sQLiteDatabase2 = at7Var.b;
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
                                        sQLiteDatabase = at7Var.b;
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
                                sQLiteCursor = sQLiteDatabase4.queryFinalized("SELECT uid, read_state, custom_params FROM messages_v2 WHERE mid = " + i9 + " AND uid = " + vh7.E0(message) + " LIMIT 1", new Object[0]);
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
                                at7Var.p(e, true);
                                if (sQLiteCursor != null) {
                                }
                                nativeByteBuffer = null;
                                at7Var.b.beginTransaction();
                                if (message.dialog_id == j) {
                                }
                                at7.L(message);
                                vh7.E5(message);
                                at7Var.A0(message.id, message);
                                NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(message.getObjectSize());
                                message.serializeToStream(nativeByteBuffer4);
                                long e5 = at7Var.getUserConfig().e();
                                i2 = 0;
                                long j3 = j;
                                ArrayList arrayList4 = null;
                                for (int i11 = 2; i2 < i11; i11 = 2) {
                                }
                                z2 = z4;
                                if (q57.u(message)) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                nativeByteBuffer4.reuse();
                                at7Var.b.commitTransaction();
                                if (z2) {
                                }
                                if (arrayList != null) {
                                }
                                sQLiteDatabase3 = at7Var.b;
                                if (sQLiteDatabase3 == null) {
                                }
                                sQLiteDatabase3.commitTransaction();
                                return;
                            }
                            if (!sQLiteCursor.next()) {
                                sQLiteCursor.dispose();
                                sQLiteCursor.dispose();
                                sQLiteDatabase3 = at7Var.b;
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
                                at7Var.p(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                nativeByteBuffer = null;
                                at7Var.b.beginTransaction();
                                if (message.dialog_id == j) {
                                }
                                at7.L(message);
                                vh7.E5(message);
                                at7Var.A0(message.id, message);
                                NativeByteBuffer nativeByteBuffer42 = new NativeByteBuffer(message.getObjectSize());
                                message.serializeToStream(nativeByteBuffer42);
                                long e52 = at7Var.getUserConfig().e();
                                i2 = 0;
                                long j32 = j;
                                ArrayList arrayList42 = null;
                                while (i2 < i11) {
                                }
                                z2 = z4;
                                if (q57.u(message)) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                nativeByteBuffer42.reuse();
                                at7Var.b.commitTransaction();
                                if (z2) {
                                }
                                if (arrayList != null) {
                                }
                                sQLiteDatabase3 = at7Var.b;
                                if (sQLiteDatabase3 == null) {
                                }
                                sQLiteDatabase3.commitTransaction();
                                return;
                            }
                            at7Var.b.beginTransaction();
                            if (message.dialog_id == j) {
                                vh7.E0(message);
                            }
                            at7.L(message);
                            vh7.E5(message);
                            at7Var.A0(message.id, message);
                            NativeByteBuffer nativeByteBuffer422 = new NativeByteBuffer(message.getObjectSize());
                            message.serializeToStream(nativeByteBuffer422);
                            long e522 = at7Var.getUserConfig().e();
                            i2 = 0;
                            long j322 = j;
                            ArrayList arrayList422 = null;
                            while (i2 < i11) {
                                int i12 = i2 == r6 ? r6 : i10;
                                int i13 = i2;
                                long g2 = vh7.g2(at7Var.currentAccount, message, at7Var.a0(message.dialog_id));
                                long j4 = message.dialog_id;
                                if (i12 == 0) {
                                    z3 = z4;
                                    executeFast = at7Var.b.executeFast("REPLACE INTO messages_v2 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?, ?)");
                                } else if (g2 == j322) {
                                    z3 = z4;
                                    j2 = e522;
                                    i2 = i13 + 1;
                                    z4 = z3;
                                    e522 = j2;
                                    r6 = 1;
                                    i10 = 0;
                                } else {
                                    z3 = z4;
                                    executeFast = at7Var.b.executeFast("REPLACE INTO messages_topics VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?)");
                                    if (j4 == e522) {
                                        try {
                                            if (vh7.X1(e522, message) != j322) {
                                                if (arrayList422 == null) {
                                                    arrayList422 = new ArrayList();
                                                }
                                                arrayList422.add(message);
                                            }
                                        } catch (Exception e7) {
                                            e = e7;
                                            sQLitePreparedStatement = executeFast;
                                            z = true;
                                            sQLitePreparedStatement2 = null;
                                            at7Var.p(e, z);
                                            sQLiteDatabase2 = at7Var.b;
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
                                            sQLiteDatabase = at7Var.b;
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
                                executeFast.bindInteger(1, message.id);
                                executeFast.bindLong(2, j4);
                                if (i12 != 0) {
                                    executeFast.bindLong(3, g2);
                                    i5 = 4;
                                } else {
                                    i5 = 3;
                                }
                                executeFast.bindInteger(i5, i);
                                executeFast.bindInteger(i5 + 1, message.send_state);
                                executeFast.bindInteger(i5 + 2, message.date);
                                int i14 = i5 + 4;
                                executeFast.bindByteBuffer(i5 + 3, nativeByteBuffer422);
                                int i15 = i5 + 5;
                                executeFast.bindInteger(i14, (message.out || message.from_scheduled) ? 1 : 0);
                                int i16 = i5 + 6;
                                executeFast.bindInteger(i15, message.ttl);
                                int i17 = i5 + 7;
                                if ((message.flags & 1024) != 0) {
                                    executeFast.bindInteger(i16, message.views);
                                } else {
                                    executeFast.bindInteger(i16, at7.e0(message));
                                }
                                if (message.replyStory != null) {
                                    nativeByteBuffer2 = new NativeByteBuffer(message.replyStory.getObjectSize());
                                    message.replyStory.serializeToStream(nativeByteBuffer2);
                                    i6 = i17 + 1;
                                    executeFast.bindByteBuffer(i17, nativeByteBuffer2);
                                } else {
                                    i6 = i17 + 1;
                                    executeFast.bindNull(i17);
                                    nativeByteBuffer2 = null;
                                }
                                int i18 = message.stickerVerified;
                                executeFast.bindInteger(i6, i18 == 0 ? 1 : i18 == 2 ? 2 : 0);
                                executeFast.bindInteger(i6 + 1, message.mentioned ? 1 : 0);
                                int i19 = i6 + 3;
                                executeFast.bindInteger(i6 + 2, message.forwards);
                                if (message.replies != null) {
                                    nativeByteBuffer3 = new NativeByteBuffer(message.replies.getObjectSize());
                                    message.replies.serializeToStream(nativeByteBuffer3);
                                    i7 = i6 + 4;
                                    executeFast.bindByteBuffer(i19, nativeByteBuffer3);
                                } else {
                                    i7 = i6 + 4;
                                    executeFast.bindNull(i19);
                                    nativeByteBuffer3 = null;
                                }
                                TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                                int i20 = i7 + 1;
                                if (messageReplyHeader != null) {
                                    int i21 = messageReplyHeader.reply_to_top_id;
                                    if (i21 == 0) {
                                        i21 = messageReplyHeader.reply_to_msg_id;
                                    }
                                    executeFast.bindInteger(i7, i21);
                                } else {
                                    executeFast.bindInteger(i7, 0);
                                }
                                int i22 = i20 + 1;
                                TLRPC.Peer peer = message.peer_id;
                                executeFast.bindLong(i20, peer != null ? peer.channel_id : j322);
                                int i23 = i20 + 2;
                                if (nativeByteBuffer != null) {
                                    executeFast.bindByteBuffer(i22, nativeByteBuffer);
                                } else {
                                    executeFast.bindNull(i22);
                                }
                                if (i12 == 0) {
                                    if ((message.flags & 131072) != 0) {
                                        i8 = i23 + 1;
                                        executeFast.bindLong(i23, message.grouped_id);
                                    } else {
                                        i8 = i23 + 1;
                                        executeFast.bindNull(i23);
                                    }
                                    i23 = i8;
                                }
                                TLRPC.MessageReplyHeader messageReplyHeader2 = message.reply_to;
                                if (messageReplyHeader2 != null) {
                                    executeFast.bindInteger(i23, messageReplyHeader2.story_id);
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
                            if (q57.u(message)) {
                                int i24 = 0;
                                int i25 = 2;
                                while (i24 < i25) {
                                    boolean z5 = i24 == 1;
                                    long g22 = vh7.g2(at7Var.currentAccount, message, at7Var.a0(message.dialog_id));
                                    if (z5 && g22 == j322) {
                                        i3 = 2;
                                    } else {
                                        SQLiteDatabase sQLiteDatabase5 = at7Var.b;
                                        SQLitePreparedStatement executeFast2 = i24 == 0 ? sQLiteDatabase5.executeFast("REPLACE INTO media_v4 VALUES(?, ?, ?, ?, ?)") : sQLiteDatabase5.executeFast("REPLACE INTO media_topics VALUES(?, ?, ?, ?, ?, ?)");
                                        try {
                                            executeFast2.requery();
                                            executeFast2.bindInteger(1, message.id);
                                            i3 = 2;
                                            executeFast2.bindLong(2, message.dialog_id);
                                            if (i24 != 0) {
                                                executeFast2.bindLong(3, g22);
                                                i4 = 4;
                                            } else {
                                                i4 = 3;
                                            }
                                            executeFast2.bindInteger(i4, message.date);
                                            executeFast2.bindInteger(i4 + 1, q57.i0(message));
                                            executeFast2.bindByteBuffer(i4 + 2, nativeByteBuffer422);
                                            executeFast2.step();
                                            executeFast2.dispose();
                                        } catch (Exception e8) {
                                            e = e8;
                                            sQLitePreparedStatement2 = executeFast2;
                                            sQLitePreparedStatement = null;
                                            z = true;
                                            at7Var.p(e, z);
                                            sQLiteDatabase2 = at7Var.b;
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
                                            sQLiteDatabase = at7Var.b;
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
                            at7Var.b.commitTransaction();
                            if (z2) {
                                HashMap hashMap = new HashMap();
                                HashMap hashMap2 = new HashMap();
                                for (int i26 = 0; i26 < arrayList2.size(); i26++) {
                                    TLRPC.User user = (TLRPC.User) arrayList2.get(i26);
                                    hashMap.put(Long.valueOf(user.id), user);
                                }
                                for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                    TLRPC.Chat chat = (TLRPC.Chat) arrayList3.get(i27);
                                    hashMap2.put(Long.valueOf(chat.id), chat);
                                }
                                arrayList = arrayList422;
                                vh7 vh7Var = new vh7(at7Var.currentAccount, message, (AbstractMap) hashMap, (AbstractMap) hashMap2, true, true);
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(vh7Var);
                                an.h3(new rn7(at7Var, vh7Var, arrayList5, (byte) 10));
                            } else {
                                arrayList = arrayList422;
                            }
                            if (arrayList != null) {
                                an.h3(new k71(at7Var, arrayList, (byte) 14));
                            }
                            sQLiteDatabase3 = at7Var.b;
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
                            at7Var.p(e, z);
                            sQLiteDatabase2 = at7Var.b;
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
                xk0 xk0Var = (xk0) this.c;
                String str = (String) this.d;
                Bitmap bitmap = (Bitmap) this.e;
                boolean z6 = this.b;
                Bitmap bitmap2 = (Bitmap) this.f;
                if (TextUtils.equals((String) xk0Var.a, str)) {
                    xk0Var.f = null;
                    Bitmap bitmap3 = (Bitmap) xk0Var.c;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    xk0Var.c = bitmap;
                    ((Runnable) xk0Var.e).run();
                } else {
                    bitmap.recycle();
                }
                if (z6) {
                    bitmap2.recycle();
                    return;
                }
                return;
            case 3:
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) this.c;
                boolean z7 = this.b;
                String str2 = (String) this.d;
                TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway = (TLRPC.TL_messageMediaGiveaway) this.f;
                e eVar = (e) this.e;
                if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                    tp0.d(z7, str2, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway, eVar.getParentActivity(), eVar.getResourceProvider());
                    return;
                } else {
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        tp0.e(z7, str2, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway, eVar.getParentActivity(), eVar.getResourceProvider());
                        return;
                    }
                    return;
                }
            case 4:
                l71 l71Var = (l71) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                boolean z8 = this.b;
                ArrayList arrayList9 = l71Var.b;
                arrayList9.clear();
                arrayList9.addAll(arrayList6);
                int i28 = l71Var.a;
                kq7.w1(i28).q4(arrayList7, true);
                kq7.w1(i28).j4(arrayList8, true);
                e38.f(i28).k(e38.H1, new Object[0]);
                l71Var.c = false;
                l71Var.e(false, z8);
                return;
            case 5:
                ((CameraController) this.c).lambda$recordVideo$12((CameraController.ICameraView) this.d, (File) this.e, this.b, (Runnable) this.f);
                return;
            case 6:
                jm1 jm1Var = (jm1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z9 = this.b;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.n0(password);
                    jm1Var.G(z9, twoStepVerificationActivity.m0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 7:
                rx1 rx1Var = (rx1) this.c;
                ws1 ws1Var = (ws1) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                kp1 kp1Var = (kp1) this.f;
                boolean z10 = this.b;
                ws1Var.c(false);
                if (tLObject2 instanceof ijc) {
                    ijc ijcVar = (ijc) tLObject2;
                    rx1Var.getMessagesController().q4(ijcVar.users, false);
                    rx1Var.getMessagesController().j4(ijcVar.chats, false);
                    long n = dm3.n(ijcVar.peer);
                    if (n >= 0) {
                        obj = rx1Var.getMessagesController().b2(Long.valueOf(n));
                    } else if (n < 0) {
                        obj = rx1Var.getMessagesController().O0(Long.valueOf(-n));
                    }
                }
                kp1Var.a(obj, Boolean.valueOf(z10));
                return;
            case 8:
                a();
                return;
            case 9:
                boolean[] zArr = (boolean[]) this.c;
                xs3 xs3Var = (xs3) this.d;
                String str3 = (String) this.e;
                int[] iArr = (int[]) this.f;
                boolean z11 = this.b;
                ys3[] ys3VarArr = DictationAsr.a;
                if (zArr[0]) {
                    return;
                }
                xs3Var.a(str3, iArr, z11);
                return;
            case 10:
                o04 o04Var = (o04) this.c;
                boolean z12 = this.b;
                ad adVar = (ad) this.d;
                String str4 = (String) this.e;
                TextView textView = (TextView) this.f;
                ClipboardManager clipboardManager = (ClipboardManager) o04Var.getContext().getSystemService("clipboard");
                r6 = (z12 && (TextUtils.isEmpty(adVar.getText()) || TextUtils.equals(adVar.getText().toString(), str4)) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? 1 : 0;
                g19.u(textView.animate().alpha(r6 != 0 ? 1.0f : 0.0f).scaleX(r6 != 0 ? 1.0f : 0.7f).scaleY(r6 == 0 ? 0.7f : 1.0f), d93.h, 300L);
                return;
            case 11:
                f34 f34Var = (f34) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                boolean z13 = this.b;
                v6d v6dVar = (v6d) this.e;
                String str5 = (String) this.f;
                h34 h34Var = f34Var.s;
                ArrayList arrayList10 = h34Var.n;
                if (f34Var.r) {
                    if (!(tLObject3 instanceof TLRPC.messages_BotResults)) {
                        y34 y34Var = h34Var.r;
                        int i29 = y34.B1;
                        f34Var.d = ConnectionsManager.getInstance(y34Var.a).sendRequest(v6dVar, new wl1(f34Var, str5, z13, b));
                        return;
                    }
                    TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                    f34Var.h = messages_botresults.next_offset;
                    if (z13) {
                        arrayList10.clear();
                    }
                    arrayList10.size();
                    arrayList10.addAll(messages_botresults.results);
                    f34Var.f();
                    h34Var.d.c(false);
                    f34Var.r = false;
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
                ((p) this.c).G0(this.b, (String) this.d, (String) this.e, (dvc) this.f);
                return;
            case 16:
                ((p) this.c).F0((TLRPC.TL_error) this.d, this.b, (TLObject) this.e, (String) this.f);
                return;
            case 17:
                h0a.f((e) this.e, (Context) this.c, (krd) this.d, (rz9) this.f, this.b);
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
                ede edeVar = (ede) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                boolean z14 = this.b;
                qhe qheVar = (qhe) this.f;
                ArrayList arrayList12 = edeVar.b;
                HashSet hashSet = new HashSet();
                ArrayList arrayList13 = new ArrayList();
                for (int i30 = 0; i30 < zArr2.length; i30++) {
                    if (zArr2[i30]) {
                        dde ddeVar = (dde) arrayList11.get(i30);
                        arrayList13.add(ddeVar);
                        hashSet.add(Long.valueOf(ddeVar.b));
                    }
                }
                if (!z14) {
                    int i31 = 0;
                    while (i31 < arrayList12.size()) {
                        if (hashSet.contains(Long.valueOf(((dde) arrayList12.get(i31)).b))) {
                            arrayList12.remove(i31);
                            i31--;
                        }
                        i31++;
                    }
                    if (!hashSet.isEmpty()) {
                        edeVar.d();
                        e38.f(edeVar.a).k(203, new Object[0]);
                        edeVar.e();
                    }
                }
                qheVar.a(arrayList13);
                return;
        }
    }

    public /* synthetic */ io7(c4b c4bVar, boolean z, TLObject tLObject, TLRPC.TL_error tL_error, y3b y3bVar) {
        this.a = (byte) 21;
        this.c = c4bVar;
        this.b = z;
        this.e = tLObject;
        this.d = tL_error;
        this.f = y3bVar;
    }

    public /* synthetic */ io7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public /* synthetic */ io7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public /* synthetic */ io7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ io7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ io7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public /* synthetic */ io7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
