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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bn7(noa noaVar, TLRPC.TL_messages_editMessage tL_messages_editMessage, ug7 ug7Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = noaVar;
        this.d = tL_messages_editMessage;
        this.f = ug7Var;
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
        mo3 mo3Var = (mo3) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        bp3 bp3Var = mo3Var.a;
        int i8 = 0;
        if (tL_error == null) {
            TLRPC.User X1 = bp3Var.getMessagesController().X1(Long.valueOf(bp3Var.getUserConfig().e()));
            if (X1 == null) {
                X1 = bp3Var.getUserConfig().f();
                if (X1 == null) {
                    return;
                } else {
                    bp3Var.getMessagesController().j4(X1, false, false);
                }
            } else {
                bp3Var.getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = kj4.x(arrayList, v18.f2, false, null, false);
            TLRPC.PhotoSize x2 = kj4.x(arrayList, 800, false, null, false);
            TLRPC.VideoSize y = tL_photos_photo.photo.video_sizes.isEmpty() ? null : kj4.y(1000, tL_photos_photo.photo.video_sizes);
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            X1.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (x != null) {
                tL_userProfilePhoto.photo_small = x.location;
            }
            if (x2 != null) {
                tL_userProfilePhoto.photo_big = x2.location;
            }
            if (x != null && bp3Var.l4 != null) {
                i5 = ((e) bp3Var).currentAccount;
                kj4.H(i5);
                File L = kj4.L(x, null, true, true);
                i6 = ((e) bp3Var).currentAccount;
                kj4.H(i6);
                kj4.L(bp3Var.l4, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(bp3Var.l4.volume_id);
                sb.append("_");
                String h = cyb.h(sb, bp3Var.l4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                String h2 = cyb.h(sb2, x.location.local_id, "@50_50");
                py5 z = py5.z();
                i7 = ((e) bp3Var).currentAccount;
                z.P(h, h2, qy5.m(i7, 1, X1));
            }
            if (y != null && str != null) {
                i4 = ((e) bp3Var).currentAccount;
                kj4.H(i4);
                new File(str).renameTo(kj4.L(y, "mp4", true, true));
            } else if (x2 != null && bp3Var.m4 != null) {
                i2 = ((e) bp3Var).currentAccount;
                kj4.H(i2);
                File L2 = kj4.L(x2, null, true, true);
                i3 = ((e) bp3Var).currentAccount;
                kj4.H(i3);
                kj4.L(bp3Var.m4, null, true, true).renameTo(L2);
            }
            bp3Var.getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            i8 = 0;
            bp3Var.getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = bp3Var.getMessagesController().Y1(bp3Var.getUserConfig().e());
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                bp3Var.getMessagesStorage().p2(Y1, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        bp3Var.l4 = fileLocation;
        bp3Var.m4 = fileLocation;
        v18 notificationCenter = bp3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i8] = Integer.valueOf(ep7.z5);
        notificationCenter.k(2, objArr);
        bp3Var.getNotificationCenter().k(v18.l0, new Object[i8]);
        bp3Var.getUserConfig().u(true);
        i = ((e) bp3Var).currentAccount;
        ep7.s1(i).w4(0L, "USERPIC_SETUP");
        bp3Var.z5();
        w41 w41Var = bp3Var.n4;
        if (w41Var != null) {
            n41 n41Var = (n41) w41Var.e;
            n41Var.d.c(on6.M0(this.b ? 2131742212 : 2131742214, null), true, true);
            n41Var.setProgress(1.0f);
            q31 button = n41Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            wz8.u(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), i83.h, 360L);
            w41 w41Var2 = bp3Var.n4;
            w41Var2.j = 5000;
            w41Var2.i(false);
            bp3Var.n4.i(true);
        }
    }

    private final void b() {
        q74 q74Var = (q74) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        q74Var.a.remove(str2);
        i84 i84Var = q74Var.b;
        n74 n74Var = i84Var.n0;
        HashMap hashMap = i84Var.p0;
        boolean z = n74Var.w;
        boolean z2 = this.b;
        if (z && n74Var.x.equals(str)) {
            i84Var.n0.E(str, "", false, true, z2, str2, tLObject);
            return;
        }
        if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            q74Var.a(str, false);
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
        bf4 bf4Var = (bf4) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        boolean z = this.b;
        ee eeVar = (ee) this.f;
        if (tLObject instanceof TLRPC.Updates) {
            Utilities.d.b(new s34(bf4Var, tLObject, (byte) 12));
            e S = LaunchActivity.S();
            if (S != null && ((isEmpty = TextUtils.isEmpty(tL_textWithEntities.text)) || !z)) {
                d51 b0 = d51.b0(S);
                if (isEmpty) {
                    i = R.raw.ic_delete;
                    i2 = 2131750812;
                } else {
                    i = R.raw.contact_check;
                    i2 = 2131750810;
                }
                xv2.v(null, i2, b0, i, 36);
            }
        }
        eeVar.dismiss();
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
        bn7 bn7Var = this;
        sr7 sr7Var = (sr7) bn7Var.c;
        cu6 cu6Var = (cu6) bn7Var.d;
        cu6 cu6Var2 = (cu6) bn7Var.e;
        cu6 cu6Var3 = (cu6) bn7Var.f;
        boolean z3 = true;
        try {
            sr7Var.b.beginTransaction();
            try {
                int i3 = 2;
                if (!sr7.s0(cu6Var)) {
                    try {
                        SQLitePreparedStatement executeFast2 = sr7Var.b.executeFast("UPDATE messages_v2 SET media = max((SELECT media FROM messages_v2 WHERE mid = ? AND uid = ?), ?) WHERE mid = ? AND uid = ?");
                        int i4 = 0;
                        while (i4 < cu6Var.m()) {
                            try {
                                long j = cu6Var.j(i4);
                                SparseIntArray sparseIntArray = (SparseIntArray) cu6Var.n(i4);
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
                                    sr7Var.p(e, z3);
                                    if (z) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    z3 = z;
                                    if (z3 && (sQLiteDatabase = sr7Var.b) != null) {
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
                        sr7Var.p(e, z3);
                        if (z && (sQLiteDatabase2 = sr7Var.b) != null) {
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
                if (!sr7.s0(cu6Var2)) {
                    executeFast = sr7Var.b.executeFast("UPDATE messages_v2 SET forwards = max((SELECT forwards FROM messages_v2 WHERE mid = ? AND uid = ?), ?) WHERE mid = ? AND uid = ?");
                    for (int i6 = 0; i6 < cu6Var2.m(); i6++) {
                        try {
                            long j2 = cu6Var2.j(i6);
                            SparseIntArray sparseIntArray2 = (SparseIntArray) cu6Var2.n(i6);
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
                            sr7Var.p(e, z3);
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
                if (!sr7.s0(cu6Var3)) {
                    executeFast = sr7Var.b.executeFast("UPDATE messages_v2 SET replies_data = ? WHERE mid = ? AND uid = ?");
                    int i8 = 0;
                    while (i8 < cu6Var3.m()) {
                        try {
                            long j3 = cu6Var3.j(i8);
                            SparseArray sparseArray = (SparseArray) cu6Var3.n(i8);
                            int size3 = sparseArray.size();
                            int i9 = 0;
                            while (i9 < size3) {
                                int keyAt3 = sparseArray.keyAt(i9);
                                SQLiteDatabase sQLiteDatabase3 = sr7Var.b;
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
                                                boolean z4 = bn7Var.b;
                                                if (z4 || messageReplies == null || (i2 = messageReplies.replies_pts) == 0 || messageReplies2.replies_pts > i2 || messageReplies2.read_max_id > messageReplies.read_max_id || messageReplies2.max_id > messageReplies.max_id) {
                                                    if (z4) {
                                                        if (messageReplies == null) {
                                                            messageReplies = new TLRPC.TL_messageReplies();
                                                            messageReplies.flags |= 2;
                                                        }
                                                        messageReplies.replies += messageReplies2.replies;
                                                        int size4 = messageReplies2.recent_repliers.size();
                                                        for (int i10 = 0; i10 < size4; i10++) {
                                                            long C1 = ug7.C1(messageReplies2.recent_repliers.get(i10));
                                                            int size5 = messageReplies.recent_repliers.size();
                                                            int i11 = 0;
                                                            while (i11 < size5) {
                                                                int i12 = size5;
                                                                if (C1 == ug7.C1(messageReplies.recent_repliers.get(i11))) {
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
                                            bn7Var = this;
                                            z3 = true;
                                        } catch (Exception e4) {
                                            e = e4;
                                            sQLitePreparedStatement = executeFast;
                                            z3 = z2;
                                            z = z3;
                                            sr7Var.p(e, z3);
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
                                bn7Var = this;
                                z3 = true;
                            }
                            i8++;
                            bn7Var = this;
                            z3 = true;
                        } catch (Exception e5) {
                            e = e5;
                            sQLitePreparedStatement = executeFast;
                            z3 = true;
                            z = true;
                            sr7Var.p(e, z3);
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
                sr7Var.b.commitTransaction();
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
        le3 a;
        long j;
        File file4;
        File file5;
        long j2;
        long j3;
        r5a r5aVar = (r5a) this.c;
        boolean z = this.b;
        k4a k4aVar = (k4a) this.d;
        n5a n5aVar = (n5a) this.e;
        File file6 = (File) this.f;
        r5aVar.getClass();
        long nanoTime = System.nanoTime();
        File file7 = null;
        try {
            try {
                try {
                    r5aVar.j();
                    long j4 = r5aVar.N;
                    if (z) {
                        try {
                            try {
                                synchronized (k4aVar) {
                                    try {
                                        k4aVar.y = true;
                                        try {
                                            k4aVar.g();
                                            k4aVar.y = false;
                                            try {
                                            } catch (Exception e) {
                                                e = e;
                                                file = file6;
                                                file2 = null;
                                                b = 1;
                                                file7 = file2;
                                                r5aVar.i.post(new e5a(r5aVar, e, b));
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
                                            k4aVar.y = false;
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
                                            r5aVar.i.post(new e5a(r5aVar, e, b));
                                            if (file != null) {
                                            }
                                            if (file7 != null) {
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            file7 = file2;
                                            if (file != null) {
                                                ckf.c(file);
                                            }
                                            if (file7 != null) {
                                                ckf.c(file7);
                                            }
                                            throw th;
                                        }
                                    }
                                }
                                try {
                                    r5aVar.j();
                                    r5aVar.o(n5aVar, 1);
                                    file3 = k4aVar.a;
                                } catch (Exception e3) {
                                    e = e3;
                                }
                                try {
                                    r5aVar.e(true);
                                    a = ckf.a(file6, r5aVar.c0, r5aVar.S, r5aVar.T, true, r5aVar.i(k4aVar));
                                } catch (Exception e4) {
                                    e = e4;
                                    file7 = file3;
                                    file = file6;
                                    b = 1;
                                    r5aVar.i.post(new e5a(r5aVar, e, b));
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
                                    t3a t3aVar = r5aVar.n;
                                    if (t3aVar != null) {
                                        file7 = file3;
                                        file = file6;
                                        j = j5;
                                        try {
                                            t3aVar.b(j5 * 1000, r5aVar.T * 1000);
                                        } catch (Exception e5) {
                                            e = e5;
                                            b = 1;
                                            r5aVar.i.post(new e5a(r5aVar, e, b));
                                            if (file != null) {
                                                ckf.c(file);
                                            }
                                            if (file7 != null) {
                                                ckf.c(file7);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        file7 = file3;
                                        file = file6;
                                        j = j5;
                                    }
                                    r5aVar.o.b("resume trim remux completed: requested=" + r5aVar.S + ".." + r5aVar.T + ", actualStartMs=" + a.a + ", mode=" + ((String) a.c) + ", retainedDurationMs=" + j4 + ", outputSize=" + r5aVar.c0.a.length() + ", elapsedMs=" + r5a.h(nanoTime));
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
            r5aVar.j();
            r5aVar.d0 = file5;
            if (!z) {
                r5aVar.o.b("resume prepared without remux: retainedDurationMs=" + j3 + ", elapsedMs=" + r5a.h(nanoTime));
            }
            r5aVar.i.post(new kn7(r5aVar, z, j2, j3, (byte) 1));
            if (file != null) {
                ckf.c(file);
            }
            if (file4 != null) {
                ckf.c(file4);
            }
        } catch (Exception e9) {
            e = e9;
            file7 = file4;
            r5aVar.i.post(new e5a(r5aVar, e, b));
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
        noa noaVar = (noa) this.c;
        TLRPC.Message message = (TLRPC.Message) this.d;
        TLObject tLObject = (TLObject) this.e;
        zna znaVar = (zna) this.f;
        noaVar.h0(message.id, this.b);
        if (tLObject instanceof TLRPC.TL_messages_addPollAnswer) {
            TLRPC.PollAnswer pollAnswer = ((TLRPC.TL_messages_addPollAnswer) tLObject).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = znaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = znaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = znaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = znaVar.t;
            }
        } else if (tLObject instanceof TL_ephemeral.TL_sendMessage) {
            TLObject tLObject2 = znaVar.c;
            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = znaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = znaVar.t;
                }
            }
            TL_ephemeral.TL_sendMessage tL_sendMessage = (TL_ephemeral.TL_sendMessage) tLObject;
            TLRPC.InputMedia inputMedia4 = tL_sendMessage.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_sendMessage.media = znaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                tL_sendMessage.media = znaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_editMessage) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) tLObject;
            TLRPC.InputMedia inputMedia5 = tL_messages_editMessage.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_editMessage.media = znaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_editMessage.media = znaVar.t;
            }
        }
        znaVar.p = true;
        noaVar.L(znaVar, -1);
    }

    private final void g() {
        TLRPC.Message message;
        noa noaVar = (noa) this.c;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
        ug7 ug7Var = (ug7) this.f;
        int sendRequest = noaVar.getConnectionsManager().sendRequest(tL_messages_editMessage, new tj2(noaVar, this.b, ug7Var, tL_messages_editMessage, (e) this.e, (byte) 4));
        if (ug7Var == null || (message = ug7Var.k) == null) {
            return;
        }
        message.reqId = sendRequest;
    }

    private final void h() {
        double d;
        double d2;
        e eVar = (e) this.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        zw1 zw1Var = (zw1) this.f;
        File w = aqb.w(eVar.getCurrentAccount(), "webp");
        int o = hwa.o();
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
            pj4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        p07 p07Var = new p07(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(p07Var);
        zxc zxcVar = new zxc();
        zxcVar.a = (byte) 0;
        zxcVar.C = tL_messages_stickerSet;
        kj4.H(ztc.w0);
        zxcVar.j = kj4.L(document, null, true, true).getAbsolutePath();
        zxcVar.c = 0.0f;
        zxcVar.d = 0.0f;
        zxcVar.f = 1.0f;
        zxcVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        zxcVar.q = floor;
        zxcVar.r = floor;
        zxcVar.v = 2.0f;
        zxcVar.B = document;
        if (ug7.P2(document, true) || ug7.T4(document)) {
            zxcVar.b = (byte) (zxcVar.b | (ug7.P2(document, true) ? (byte) 1 : (byte) 4));
        }
        ArrayList arrayList2 = new ArrayList();
        p07Var.p = arrayList2;
        arrayList2.add(zxcVar);
        p07Var.t = 3000L;
        if (ug7.P2(document, true)) {
            kj4.H(ztc.w0);
            File L = kj4.L(document, null, true, true);
            if (L != null) {
                try {
                    RLottieNative a = RLottieNative.a(L.getAbsolutePath(), null, null, null, 0, null);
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
                    p07Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        } else if (ug7.T4(document)) {
            p07Var.t = (long) (ug7.H0(document) * 1000.0d);
        }
        PhotoViewer.q0().T1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.q0().o1(arrayList, 0, 11, false, new cmb(), zw1Var);
        PhotoViewer q0 = PhotoViewer.q0();
        boolean z = this.b;
        q0.U(document, z ? document : null, true, null);
        n03 e2 = n03.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void i() {
        qtb qtbVar = (qtb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        aqb aqbVar = (aqb) this.f;
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, this.b ? 95 : 99, new FileOutputStream(file));
        } catch (Exception e) {
            pj4.g(e, true);
        }
        cm.f3(new eza((Object) qtbVar, (Object) aqbVar, (Object) file, (byte) 29));
    }

    private final void j() {
        ((mqc) this.c).C0((TLObject) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0391 A[Catch: Exception -> 0x0395, all -> 0x0646, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0646, blocks: (B:145:0x0356, B:154:0x0367, B:155:0x0386, B:158:0x0391, B:159:0x039c, B:164:0x03ca, B:170:0x0530, B:171:0x03e6, B:217:0x0528, B:219:0x052d, B:273:0x040a, B:276:0x0548, B:283:0x055a, B:290:0x056e, B:292:0x0572, B:305:0x0579, B:309:0x05c5, B:310:0x05c8, B:312:0x05d2, B:313:0x05dd, B:315:0x05e3, B:318:0x05f6, B:320:0x05fc, B:322:0x060e, B:324:0x062d, B:333:0x0382, B:339:0x0642, B:340:0x0645), top: B:135:0x0323 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:257:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x05c5 A[Catch: all -> 0x0646, Exception -> 0x064a, TRY_ENTER, TryCatch #4 {Exception -> 0x064a, blocks: (B:155:0x0386, B:159:0x039c, B:164:0x03ca, B:170:0x0530, B:171:0x03e6, B:217:0x0528, B:219:0x052d, B:273:0x040a, B:276:0x0548, B:283:0x055a, B:290:0x056e, B:292:0x0572, B:305:0x0579, B:309:0x05c5, B:310:0x05c8, B:312:0x05d2, B:313:0x05dd, B:315:0x05e3, B:318:0x05f6, B:320:0x05fc, B:322:0x060e, B:324:0x062d, B:339:0x0642, B:340:0x0645), top: B:136:0x0323 }] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x05d2 A[Catch: all -> 0x0646, Exception -> 0x064a, TryCatch #4 {Exception -> 0x064a, blocks: (B:155:0x0386, B:159:0x039c, B:164:0x03ca, B:170:0x0530, B:171:0x03e6, B:217:0x0528, B:219:0x052d, B:273:0x040a, B:276:0x0548, B:283:0x055a, B:290:0x056e, B:292:0x0572, B:305:0x0579, B:309:0x05c5, B:310:0x05c8, B:312:0x05d2, B:313:0x05dd, B:315:0x05e3, B:318:0x05f6, B:320:0x05fc, B:322:0x060e, B:324:0x062d, B:339:0x0642, B:340:0x0645), top: B:136:0x0323 }] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x062d A[Catch: all -> 0x0646, Exception -> 0x064a, TRY_LEAVE, TryCatch #4 {Exception -> 0x064a, blocks: (B:155:0x0386, B:159:0x039c, B:164:0x03ca, B:170:0x0530, B:171:0x03e6, B:217:0x0528, B:219:0x052d, B:273:0x040a, B:276:0x0548, B:283:0x055a, B:290:0x056e, B:292:0x0572, B:305:0x0579, B:309:0x05c5, B:310:0x05c8, B:312:0x05d2, B:313:0x05dd, B:315:0x05e3, B:318:0x05f6, B:320:0x05fc, B:322:0x060e, B:324:0x062d, B:339:0x0642, B:340:0x0645), top: B:136:0x0323 }] */
    /* JADX WARN: Removed duplicated region for block: B:327:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x062a  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0382 A[Catch: Exception -> 0x0395, all -> 0x0646, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0646, blocks: (B:145:0x0356, B:154:0x0367, B:155:0x0386, B:158:0x0391, B:159:0x039c, B:164:0x03ca, B:170:0x0530, B:171:0x03e6, B:217:0x0528, B:219:0x052d, B:273:0x040a, B:276:0x0548, B:283:0x055a, B:290:0x056e, B:292:0x0572, B:305:0x0579, B:309:0x05c5, B:310:0x05c8, B:312:0x05d2, B:313:0x05dd, B:315:0x05e3, B:318:0x05f6, B:320:0x05fc, B:322:0x060e, B:324:0x062d, B:333:0x0382, B:339:0x0642, B:340:0x0645), top: B:135:0x0323 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        SQLiteDatabase sQLiteDatabase;
        SQLiteCursor sQLiteCursor;
        long j;
        boolean z;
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
        byte b = 3;
        Object obj = null;
        int i9 = 0;
        switch (this.a) {
            case 0:
                ek.c0(((ep7) this.c).currentAccount, (TLRPC.TL_error) this.d, (e) this.e, (TLRPC.TL_channels_editBanned) this.f, Boolean.valueOf(this.b));
                return;
            case 1:
                sr7 sr7Var = (sr7) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z4 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                try {
                    try {
                        try {
                            try {
                                try {
                                    SQLiteDatabase sQLiteDatabase4 = sr7Var.b;
                                    Locale locale = Locale.US;
                                    int i10 = message.id;
                                    j = 0;
                                    try {
                                        sQLiteCursor = sQLiteDatabase4.queryFinalized("SELECT uid, read_state, custom_params FROM messages_v2 WHERE mid = " + i10 + " AND uid = " + ug7.B0(message) + " LIMIT 1", new Object[0]);
                                    } catch (Exception e) {
                                        e = e;
                                        i = 0;
                                        sQLiteCursor = null;
                                        sr7Var.p(e, true);
                                        if (sQLiteCursor != null) {
                                        }
                                        nativeByteBuffer = null;
                                        sr7Var.b.beginTransaction();
                                        if (message.dialog_id == j) {
                                        }
                                        sr7.K(message);
                                        ug7.x5(message);
                                        sr7Var.z0(message.id, message);
                                        NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(message.getObjectSize());
                                        message.serializeToStream(nativeByteBuffer4);
                                        long e2 = sr7Var.getUserConfig().e();
                                        i2 = 0;
                                        long j3 = j;
                                        ArrayList arrayList4 = null;
                                        for (int i11 = 2; i2 < i11; i11 = 2) {
                                        }
                                        z2 = z4;
                                        if (l47.t(message)) {
                                        }
                                        if (nativeByteBuffer != null) {
                                        }
                                        nativeByteBuffer4.reuse();
                                        sr7Var.b.commitTransaction();
                                        if (z2) {
                                        }
                                        if (arrayList != null) {
                                        }
                                        sQLiteDatabase3 = sr7Var.b;
                                        if (sQLiteDatabase3 == null) {
                                        }
                                        sQLiteDatabase3.commitTransaction();
                                        return;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    sQLitePreparedStatement = null;
                                    z = true;
                                    sQLitePreparedStatement2 = null;
                                    try {
                                        sr7Var.p(e, z);
                                        sQLiteDatabase2 = sr7Var.b;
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
                                        sQLiteDatabase = sr7Var.b;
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
                            } catch (Exception e4) {
                                e = e4;
                                z = true;
                                sQLitePreparedStatement = null;
                                sQLitePreparedStatement2 = null;
                                sr7Var.p(e, z);
                                sQLiteDatabase2 = sr7Var.b;
                                if (sQLiteDatabase2 != null) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                if (sQLitePreparedStatement2 == null) {
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            j = 0;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor = null;
                    }
                    try {
                        try {
                        } catch (Exception e6) {
                            e = e6;
                            i = 0;
                        }
                        if (!sQLiteCursor.next()) {
                            sQLiteCursor.dispose();
                            sQLiteCursor.dispose();
                            sQLiteDatabase3 = sr7Var.b;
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
                        } catch (Exception e7) {
                            e = e7;
                            sr7Var.p(e, true);
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            nativeByteBuffer = null;
                            sr7Var.b.beginTransaction();
                            if (message.dialog_id == j) {
                            }
                            sr7.K(message);
                            ug7.x5(message);
                            sr7Var.z0(message.id, message);
                            NativeByteBuffer nativeByteBuffer42 = new NativeByteBuffer(message.getObjectSize());
                            message.serializeToStream(nativeByteBuffer42);
                            long e22 = sr7Var.getUserConfig().e();
                            i2 = 0;
                            long j32 = j;
                            ArrayList arrayList42 = null;
                            while (i2 < i11) {
                            }
                            z2 = z4;
                            if (l47.t(message)) {
                            }
                            if (nativeByteBuffer != null) {
                            }
                            nativeByteBuffer42.reuse();
                            sr7Var.b.commitTransaction();
                            if (z2) {
                            }
                            if (arrayList != null) {
                            }
                            sQLiteDatabase3 = sr7Var.b;
                            if (sQLiteDatabase3 == null) {
                            }
                            sQLiteDatabase3.commitTransaction();
                            return;
                        }
                        sr7Var.b.beginTransaction();
                        if (message.dialog_id == j) {
                            ug7.B0(message);
                        }
                        sr7.K(message);
                        ug7.x5(message);
                        sr7Var.z0(message.id, message);
                        NativeByteBuffer nativeByteBuffer422 = new NativeByteBuffer(message.getObjectSize());
                        message.serializeToStream(nativeByteBuffer422);
                        long e222 = sr7Var.getUserConfig().e();
                        i2 = 0;
                        long j322 = j;
                        ArrayList arrayList422 = null;
                        while (i2 < i11) {
                            int i12 = i2 == r6 ? r6 : i9;
                            int i13 = i2;
                            long c2 = ug7.c2(sr7Var.currentAccount, message, sr7Var.Z(message.dialog_id));
                            long j4 = message.dialog_id;
                            if (i12 == 0) {
                                z3 = z4;
                                executeFast = sr7Var.b.executeFast("REPLACE INTO messages_v2 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?, ?)");
                            } else if (c2 == j322) {
                                z3 = z4;
                                j2 = e222;
                                i2 = i13 + 1;
                                z4 = z3;
                                e222 = j2;
                                r6 = 1;
                                i9 = 0;
                            } else {
                                z3 = z4;
                                executeFast = sr7Var.b.executeFast("REPLACE INTO messages_topics VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?)");
                                if (j4 == e222) {
                                    try {
                                        if (ug7.T1(e222, message) != j322) {
                                            if (arrayList422 == null) {
                                                arrayList422 = new ArrayList();
                                            }
                                            arrayList422.add(message);
                                        }
                                    } catch (Exception e8) {
                                        e = e8;
                                        sQLitePreparedStatement = executeFast;
                                        z = true;
                                        sQLitePreparedStatement2 = null;
                                        sr7Var.p(e, z);
                                        sQLiteDatabase2 = sr7Var.b;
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
                                        sQLiteDatabase = sr7Var.b;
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
                            j2 = e222;
                            executeFast.bindInteger(1, message.id);
                            executeFast.bindLong(2, j4);
                            if (i12 != 0) {
                                executeFast.bindLong(3, c2);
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
                                executeFast.bindInteger(i16, sr7.d0(message));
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
                            e222 = j2;
                            r6 = 1;
                            i9 = 0;
                        }
                        z2 = z4;
                        if (l47.t(message)) {
                            int i24 = 0;
                            int i25 = 2;
                            while (i24 < i25) {
                                boolean z5 = i24 == 1;
                                long c22 = ug7.c2(sr7Var.currentAccount, message, sr7Var.Z(message.dialog_id));
                                if (z5 && c22 == j322) {
                                    i3 = 2;
                                } else {
                                    SQLiteDatabase sQLiteDatabase5 = sr7Var.b;
                                    SQLitePreparedStatement executeFast2 = i24 == 0 ? sQLiteDatabase5.executeFast("REPLACE INTO media_v4 VALUES(?, ?, ?, ?, ?)") : sQLiteDatabase5.executeFast("REPLACE INTO media_topics VALUES(?, ?, ?, ?, ?, ?)");
                                    try {
                                        executeFast2.requery();
                                        executeFast2.bindInteger(1, message.id);
                                        i3 = 2;
                                        executeFast2.bindLong(2, message.dialog_id);
                                        if (i24 != 0) {
                                            executeFast2.bindLong(3, c22);
                                            i4 = 4;
                                        } else {
                                            i4 = 3;
                                        }
                                        executeFast2.bindInteger(i4, message.date);
                                        executeFast2.bindInteger(i4 + 1, l47.h0(message));
                                        executeFast2.bindByteBuffer(i4 + 2, nativeByteBuffer422);
                                        executeFast2.step();
                                        executeFast2.dispose();
                                    } catch (Exception e9) {
                                        e = e9;
                                        sQLitePreparedStatement2 = executeFast2;
                                        sQLitePreparedStatement = null;
                                        z = true;
                                        sr7Var.p(e, z);
                                        sQLiteDatabase2 = sr7Var.b;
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
                                        sQLiteDatabase = sr7Var.b;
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
                        sr7Var.b.commitTransaction();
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
                            ug7 ug7Var = new ug7(sr7Var.currentAccount, message, (AbstractMap) hashMap, (AbstractMap) hashMap2, true, true);
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ug7Var);
                            cm.f3(new ln7((Object) sr7Var, (Object) ug7Var, (Object) arrayList5, (byte) 7));
                        } else {
                            arrayList = arrayList422;
                        }
                        if (arrayList != null) {
                            cm.f3(new q61(sr7Var, arrayList, (byte) 14));
                        }
                        sQLiteDatabase3 = sr7Var.b;
                        if (sQLiteDatabase3 == null) {
                            return;
                        }
                        sQLiteDatabase3.commitTransaction();
                        return;
                    } catch (Throwable th5) {
                        th = th5;
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    sQLitePreparedStatement = null;
                }
                break;
            case 2:
                ak0 ak0Var = (ak0) this.c;
                String str = (String) this.d;
                Bitmap bitmap = (Bitmap) this.e;
                boolean z6 = this.b;
                Bitmap bitmap2 = (Bitmap) this.f;
                if (TextUtils.equals((String) ak0Var.a, str)) {
                    ak0Var.f = null;
                    Bitmap bitmap3 = (Bitmap) ak0Var.c;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    ak0Var.c = bitmap;
                    ((Runnable) ak0Var.e).run();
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
                    xo0.d(z7, str2, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway, eVar.getParentActivity(), eVar.getResourceProvider());
                    return;
                } else {
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        xo0.e(z7, str2, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway, eVar.getParentActivity(), eVar.getResourceProvider());
                        return;
                    }
                    return;
                }
            case 4:
                r61 r61Var = (r61) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                boolean z8 = this.b;
                ArrayList arrayList9 = r61Var.b;
                arrayList9.clear();
                arrayList9.addAll(arrayList6);
                int i28 = r61Var.a;
                ep7.s1(i28).k4(arrayList7, true);
                ep7.s1(i28).d4(arrayList8, true);
                v18.f(i28).k(v18.H1, new Object[0]);
                r61Var.c = false;
                r61Var.e(false, z8);
                return;
            case 5:
                ((CameraController) this.c).lambda$recordVideo$12((CameraController.ICameraView) this.d, (File) this.e, this.b, (Runnable) this.f);
                return;
            case 6:
                rl1 rl1Var = (rl1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z9 = this.b;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    rl1Var.G(z9, twoStepVerificationActivity.l0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 7:
                zw1 zw1Var = (zw1) this.c;
                es1 es1Var = (es1) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                so1 so1Var = (so1) this.f;
                boolean z10 = this.b;
                es1Var.c(false);
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    zw1Var.getMessagesController().k4(tL_contacts_resolvedPeer.users, false);
                    zw1Var.getMessagesController().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = gl3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = zw1Var.getMessagesController().X1(Long.valueOf(n));
                    } else if (n < 0) {
                        obj = zw1Var.getMessagesController().M0(Long.valueOf(-n));
                    }
                }
                so1Var.a(obj, Boolean.valueOf(z10));
                return;
            case 8:
                a();
                return;
            case 9:
                boolean[] zArr = (boolean[]) this.c;
                xr3 xr3Var = (xr3) this.d;
                String str3 = (String) this.e;
                int[] iArr = (int[]) this.f;
                boolean z11 = this.b;
                yr3[] yr3VarArr = DictationAsr.a;
                if (zArr[0]) {
                    return;
                }
                xr3Var.a(str3, iArr, z11);
                return;
            case 10:
                lz3 lz3Var = (lz3) this.c;
                boolean z12 = this.b;
                uu0 uu0Var = (uu0) this.d;
                String str4 = (String) this.e;
                TextView textView = (TextView) this.f;
                ClipboardManager clipboardManager = (ClipboardManager) lz3Var.getContext().getSystemService("clipboard");
                r6 = (z12 && (TextUtils.isEmpty(uu0Var.getText()) || TextUtils.equals(uu0Var.getText().toString(), str4)) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? 1 : 0;
                wz8.u(textView.animate().alpha(r6 != 0 ? 1.0f : 0.0f).scaleX(r6 != 0 ? 1.0f : 0.7f).scaleY(r6 == 0 ? 0.7f : 1.0f), i83.h, 300L);
                return;
            case 11:
                c24 c24Var = (c24) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                boolean z13 = this.b;
                TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = (TLRPC.TL_messages_getInlineBotResults) this.e;
                String str5 = (String) this.f;
                e24 e24Var = c24Var.s;
                ArrayList arrayList10 = e24Var.n;
                if (c24Var.r) {
                    if (!(tLObject3 instanceof TLRPC.messages_BotResults)) {
                        v24 v24Var = e24Var.r;
                        int i29 = v24.B1;
                        c24Var.d = ConnectionsManager.getInstance(v24Var.a).sendRequest(tL_messages_getInlineBotResults, new el1(c24Var, str5, z13, b));
                        return;
                    }
                    TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                    c24Var.h = messages_botresults.next_offset;
                    if (z13) {
                        arrayList10.clear();
                    }
                    arrayList10.size();
                    arrayList10.addAll(messages_botresults.results);
                    c24Var.f();
                    e24Var.d.c(false);
                    c24Var.r = false;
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
                ((p) this.c).G0(this.b, (String) this.d, (String) this.e, (TL_account.updatePasswordSettings) this.f);
                return;
            case 16:
                ((p) this.c).F0((TLRPC.TL_error) this.d, this.b, (TLObject) this.e, (String) this.f);
                return;
            case 17:
                xy9.f((e) this.e, (Context) this.c, (f6c) this.d, (hy9) this.f, this.b);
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
            default:
                src srcVar = (src) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                boolean z14 = this.b;
                yvc yvcVar = (yvc) this.f;
                ArrayList arrayList12 = srcVar.b;
                HashSet hashSet = new HashSet();
                ArrayList arrayList13 = new ArrayList();
                for (int i30 = 0; i30 < zArr2.length; i30++) {
                    if (zArr2[i30]) {
                        rrc rrcVar = (rrc) arrayList11.get(i30);
                        arrayList13.add(rrcVar);
                        hashSet.add(Long.valueOf(rrcVar.b));
                    }
                }
                if (!z14) {
                    int i31 = 0;
                    while (i31 < arrayList12.size()) {
                        if (hashSet.contains(Long.valueOf(((rrc) arrayList12.get(i31)).b))) {
                            arrayList12.remove(i31);
                            i31--;
                        }
                        i31++;
                    }
                    if (!hashSet.isEmpty()) {
                        srcVar.d();
                        v18.f(srcVar.a).k(203, new Object[0]);
                        srcVar.e();
                    }
                }
                yvcVar.a(arrayList13);
                return;
        }
    }

    public /* synthetic */ bn7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public /* synthetic */ bn7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public /* synthetic */ bn7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ bn7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ bn7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public /* synthetic */ bn7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
