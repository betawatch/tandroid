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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class fh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fh7(nga ngaVar, TLRPC.TL_messages_editMessage tL_messages_editMessage, xa7 xa7Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = ngaVar;
        this.d = tL_messages_editMessage;
        this.f = xa7Var;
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
        yl3 yl3Var = (yl3) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        nm3 nm3Var = yl3Var.a;
        int i8 = 0;
        if (tL_error == null) {
            TLRPC.User X1 = nm3Var.getMessagesController().X1(Long.valueOf(nm3Var.getUserConfig().e()));
            if (X1 == null) {
                X1 = nm3Var.getUserConfig().f();
                if (X1 == null) {
                    return;
                } else {
                    nm3Var.getMessagesController().j4(X1, false, false);
                }
            } else {
                nm3Var.getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = uf4.x(arrayList, ov7.f2, false, null, false);
            TLRPC.PhotoSize x2 = uf4.x(arrayList, 800, false, null, false);
            TLRPC.VideoSize y = tL_photos_photo.photo.video_sizes.isEmpty() ? null : uf4.y(1000, tL_photos_photo.photo.video_sizes);
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            X1.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (x != null) {
                tL_userProfilePhoto.photo_small = x.location;
            }
            if (x2 != null) {
                tL_userProfilePhoto.photo_big = x2.location;
            }
            if (x != null && nm3Var.i4 != null) {
                i5 = ((e) nm3Var).currentAccount;
                uf4.H(i5);
                File L = uf4.L(x, null, true, true);
                i6 = ((e) nm3Var).currentAccount;
                uf4.H(i6);
                uf4.L(nm3Var.i4, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(nm3Var.i4.volume_id);
                sb.append("_");
                String k = ms9.k(sb, nm3Var.i4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                String k2 = ms9.k(sb2, x.location.local_id, "@50_50");
                pt5 z = pt5.z();
                i7 = ((e) nm3Var).currentAccount;
                z.P(k, k2, qt5.m(i7, 1, X1));
            }
            if (y != null && str != null) {
                i4 = ((e) nm3Var).currentAccount;
                uf4.H(i4);
                new File(str).renameTo(uf4.L(y, "mp4", true, true));
            } else if (x2 != null && nm3Var.j4 != null) {
                i2 = ((e) nm3Var).currentAccount;
                uf4.H(i2);
                File L2 = uf4.L(x2, null, true, true);
                i3 = ((e) nm3Var).currentAccount;
                uf4.H(i3);
                uf4.L(nm3Var.j4, null, true, true).renameTo(L2);
            }
            nm3Var.getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            i8 = 0;
            nm3Var.getMessagesStorage().p1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = nm3Var.getMessagesController().Y1(nm3Var.getUserConfig().e());
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                nm3Var.getMessagesStorage().o2(Y1, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        nm3Var.i4 = fileLocation;
        nm3Var.j4 = fileLocation;
        ov7 notificationCenter = nm3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i8] = Integer.valueOf(ij7.w5);
        notificationCenter.k(2, objArr);
        nm3Var.getNotificationCenter().k(ov7.l0, new Object[i8]);
        nm3Var.getUserConfig().u(true);
        i = ((e) nm3Var).currentAccount;
        ij7.s1(i).w4(0L, "USERPIC_SETUP");
        nm3Var.r5();
        e41 e41Var = nm3Var.k4;
        if (e41Var != null) {
            v31 v31Var = (v31) e41Var.e;
            v31Var.d.c(fi6.M0(this.b ? 2131742250 : 2131742252, null), true, true);
            v31Var.setProgress(1.0f);
            y21 button = v31Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            zs8.u(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), f73.h, 360L);
            e41 e41Var2 = nm3Var.k4;
            e41Var2.j = 5000;
            e41Var2.i(false);
            nm3Var.k4.i(true);
        }
    }

    private final void b() {
        u44 u44Var = (u44) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        u44Var.a.remove(str2);
        m54 m54Var = u44Var.b;
        r44 r44Var = m54Var.k0;
        HashMap hashMap = m54Var.m0;
        boolean z = r44Var.w;
        boolean z2 = this.b;
        if (z && r44Var.x.equals(str)) {
            m54Var.k0.E(str, "", false, true, z2, str2, tLObject);
            return;
        }
        if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            u44Var.a(str, false);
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
        lb4 lb4Var = (lb4) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        boolean z = this.b;
        de deVar = (de) this.f;
        if (tLObject instanceof TLRPC.Updates) {
            Utilities.d.b(new x24(lb4Var, tLObject, (byte) 10));
            e S = LaunchActivity.S();
            if (S != null && ((isEmpty = TextUtils.isEmpty(tL_textWithEntities.text)) || !z)) {
                m41 b0 = m41.b0(S);
                if (isEmpty) {
                    i = R.raw.ic_delete;
                    i2 = 2131750812;
                } else {
                    i = R.raw.contact_check;
                    i2 = 2131750810;
                }
                zu2.u(null, i2, b0, i, 36);
            }
        }
        deVar.dismiss();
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
        fh7 fh7Var = this;
        wl7 wl7Var = (wl7) fh7Var.c;
        ro6 ro6Var = (ro6) fh7Var.d;
        ro6 ro6Var2 = (ro6) fh7Var.e;
        ro6 ro6Var3 = (ro6) fh7Var.f;
        boolean z3 = true;
        try {
            wl7Var.b.beginTransaction();
            try {
                int i3 = 2;
                if (!wl7.s0(ro6Var)) {
                    try {
                        SQLitePreparedStatement executeFast2 = wl7Var.b.executeFast("UPDATE messages_v2 SET media = max((SELECT media FROM messages_v2 WHERE mid = ? AND uid = ?), ?) WHERE mid = ? AND uid = ?");
                        int i4 = 0;
                        while (i4 < ro6Var.m()) {
                            try {
                                long j = ro6Var.j(i4);
                                SparseIntArray sparseIntArray = (SparseIntArray) ro6Var.n(i4);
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
                                    wl7Var.p(e, z3);
                                    if (z) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    z3 = z;
                                    if (z3 && (sQLiteDatabase = wl7Var.b) != null) {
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
                        wl7Var.p(e, z3);
                        if (z && (sQLiteDatabase2 = wl7Var.b) != null) {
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
                if (!wl7.s0(ro6Var2)) {
                    executeFast = wl7Var.b.executeFast("UPDATE messages_v2 SET forwards = max((SELECT forwards FROM messages_v2 WHERE mid = ? AND uid = ?), ?) WHERE mid = ? AND uid = ?");
                    for (int i6 = 0; i6 < ro6Var2.m(); i6++) {
                        try {
                            long j2 = ro6Var2.j(i6);
                            SparseIntArray sparseIntArray2 = (SparseIntArray) ro6Var2.n(i6);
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
                            wl7Var.p(e, z3);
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
                if (!wl7.s0(ro6Var3)) {
                    executeFast = wl7Var.b.executeFast("UPDATE messages_v2 SET replies_data = ? WHERE mid = ? AND uid = ?");
                    int i8 = 0;
                    while (i8 < ro6Var3.m()) {
                        try {
                            long j3 = ro6Var3.j(i8);
                            SparseArray sparseArray = (SparseArray) ro6Var3.n(i8);
                            int size3 = sparseArray.size();
                            int i9 = 0;
                            while (i9 < size3) {
                                int keyAt3 = sparseArray.keyAt(i9);
                                SQLiteDatabase sQLiteDatabase3 = wl7Var.b;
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
                                                boolean z4 = fh7Var.b;
                                                if (z4 || messageReplies == null || (i2 = messageReplies.replies_pts) == 0 || messageReplies2.replies_pts > i2 || messageReplies2.read_max_id > messageReplies.read_max_id || messageReplies2.max_id > messageReplies.max_id) {
                                                    if (z4) {
                                                        if (messageReplies == null) {
                                                            messageReplies = new TLRPC.TL_messageReplies();
                                                            messageReplies.flags |= 2;
                                                        }
                                                        messageReplies.replies += messageReplies2.replies;
                                                        int size4 = messageReplies2.recent_repliers.size();
                                                        for (int i10 = 0; i10 < size4; i10++) {
                                                            long C1 = xa7.C1(messageReplies2.recent_repliers.get(i10));
                                                            int size5 = messageReplies.recent_repliers.size();
                                                            int i11 = 0;
                                                            while (i11 < size5) {
                                                                int i12 = size5;
                                                                if (C1 == xa7.C1(messageReplies.recent_repliers.get(i11))) {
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
                                            fh7Var = this;
                                            z3 = true;
                                        } catch (Exception e4) {
                                            e = e4;
                                            sQLitePreparedStatement = executeFast;
                                            z3 = z2;
                                            z = z3;
                                            wl7Var.p(e, z3);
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
                                fh7Var = this;
                                z3 = true;
                            }
                            i8++;
                            fh7Var = this;
                            z3 = true;
                        } catch (Exception e5) {
                            e = e5;
                            sQLitePreparedStatement = executeFast;
                            z3 = true;
                            z = true;
                            wl7Var.p(e, z3);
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
                wl7Var.b.commitTransaction();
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0161  */
    /* JADX WARN: Type inference failed for: r1v1, types: [cy9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v1, types: [yx9] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [byte] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void e() {
        boolean z;
        long j;
        boolean z2;
        File file;
        byte b;
        ?? r1 = (cy9) this.c;
        ?? r2 = this.b;
        ww9 ww9Var = (ww9) this.d;
        ?? r4 = (yx9) this.e;
        File file2 = (File) this.f;
        r1.getClass();
        long nanoTime = System.nanoTime();
        File file3 = null;
        try {
            try {
                r1.g();
                long j2 = r1.J;
                if (r2 != 0) {
                    try {
                        try {
                            synchronized (ww9Var) {
                                try {
                                    ww9Var.x = true;
                                } catch (Throwable th) {
                                    th = th;
                                    r4 = 1;
                                    r2 = 0;
                                }
                                try {
                                    try {
                                        ww9Var.g();
                                        ww9Var.x = false;
                                        try {
                                        } catch (Exception e) {
                                            e = e;
                                            r2 = 0;
                                            r4 = 1;
                                            file3 = r2;
                                            r1.i.post(new px9(r1, e, r4));
                                            if (file2 != null) {
                                            }
                                            if (file3 == null) {
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        ww9Var.x = false;
                                        throw th2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        throw th;
                                    } catch (Exception e2) {
                                        e = e2;
                                        file3 = r2;
                                        r1.i.post(new px9(r1, e, r4));
                                        if (file2 != null) {
                                        }
                                        if (file3 == null) {
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        file3 = r2;
                                        if (file2 != null) {
                                        }
                                        if (file3 != null) {
                                        }
                                        throw th;
                                    }
                                }
                            }
                            try {
                                r1.g();
                                r1.k(r4, 1);
                                File file4 = ww9Var.a;
                                try {
                                    try {
                                        r1.c(true);
                                        try {
                                            ww9 ww9Var2 = r1.V;
                                            try {
                                                j = r1.L;
                                                z = true;
                                            } catch (Exception e3) {
                                                e = e3;
                                                z = true;
                                            }
                                            try {
                                                long j3 = r1.M;
                                                int i = ww9Var.i();
                                                short s = r1.n.a;
                                                z2 = r2;
                                                int i2 = r1.o;
                                                if (i <= 0) {
                                                    i = r1.p.a;
                                                }
                                                kx9 kx9Var = new kx9(s, i2, i);
                                                file = null;
                                                lx9 a = x8f.a(file2, ww9Var2, j, j3, true, kx9Var);
                                                j2 = a.b;
                                                r1.m.b("resume trim remux completed: requested=" + r1.L + ".." + r1.M + ", actualStartMs=" + a.a + ", mode=" + a.c + ", retainedDurationMs=" + j2 + ", outputSize=" + r1.V.a.length() + ", elapsedMs=" + cy9.f(nanoTime));
                                                file3 = file4;
                                                r4 = 1;
                                                b = 0;
                                            } catch (Exception e4) {
                                                e = e4;
                                                file3 = file4;
                                                r4 = z;
                                                r1.i.post(new px9(r1, e, r4));
                                                if (file2 != null) {
                                                    x8f.c(file2);
                                                }
                                                if (file3 == null) {
                                                    x8f.c(file3);
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (Exception e5) {
                                            e = e5;
                                            z = true;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        z = true;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    file3 = file4;
                                    if (file2 != null) {
                                        x8f.c(file2);
                                    }
                                    if (file3 != null) {
                                        x8f.c(file3);
                                    }
                                    throw th;
                                }
                            } catch (Exception e7) {
                                e = e7;
                                z = true;
                            }
                        } catch (Exception e8) {
                            e = e8;
                            r4 = 1;
                            r2 = 0;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        r2 = 0;
                    }
                } else {
                    z2 = r2;
                    r4 = 1;
                    file = null;
                    b = 0;
                }
                try {
                    r1.g();
                    r1.W = file;
                    if (!z2) {
                        r1.m.b("resume prepared without remux: retainedDurationMs=" + j2 + ", elapsedMs=" + cy9.f(nanoTime));
                    }
                    r1.i.post(new qx9(r1, j2, b));
                    if (file2 != null) {
                        x8f.c(file2);
                    }
                    if (file3 != null) {
                        x8f.c(file3);
                    }
                } catch (Exception e9) {
                    e = e9;
                    r1.i.post(new px9(r1, e, r4));
                    if (file2 != null) {
                    }
                    if (file3 == null) {
                    }
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception e10) {
            e = e10;
            r4 = 1;
        }
    }

    private final void f() {
        nga ngaVar = (nga) this.c;
        TLRPC.Message message = (TLRPC.Message) this.d;
        TLObject tLObject = (TLObject) this.e;
        zfa zfaVar = (zfa) this.f;
        ngaVar.h0(message.id, this.b);
        if (tLObject instanceof TLRPC.TL_messages_addPollAnswer) {
            TLRPC.PollAnswer pollAnswer = ((TLRPC.TL_messages_addPollAnswer) tLObject).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = zfaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = zfaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = zfaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = zfaVar.t;
            }
        } else if (tLObject instanceof TL_ephemeral.TL_sendMessage) {
            TLObject tLObject2 = zfaVar.c;
            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = zfaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = zfaVar.t;
                }
            }
            TL_ephemeral.TL_sendMessage tL_sendMessage = (TL_ephemeral.TL_sendMessage) tLObject;
            TLRPC.InputMedia inputMedia4 = tL_sendMessage.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_sendMessage.media = zfaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                tL_sendMessage.media = zfaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_editMessage) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) tLObject;
            TLRPC.InputMedia inputMedia5 = tL_messages_editMessage.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_editMessage.media = zfaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_editMessage.media = zfaVar.t;
            }
        }
        zfaVar.p = true;
        ngaVar.L(zfaVar, -1);
    }

    private final void g() {
        TLRPC.Message message;
        nga ngaVar = (nga) this.c;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
        xa7 xa7Var = (xa7) this.f;
        int sendRequest = ngaVar.getConnectionsManager().sendRequest(tL_messages_editMessage, new qi2(ngaVar, this.b, xa7Var, tL_messages_editMessage, (e) this.e, (byte) 4));
        if (xa7Var == null || (message = xa7Var.k) == null) {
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
        gw1 gw1Var = (gw1) this.f;
        File w = whb.w(eVar.getCurrentAccount(), "webp");
        int o = doa.o();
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
            zf4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        qu6 qu6Var = new qu6(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(qu6Var);
        ooc oocVar = new ooc();
        oocVar.a = (byte) 0;
        oocVar.C = tL_messages_stickerSet;
        uf4.H(wkc.t0);
        oocVar.j = uf4.L(document, null, true, true).getAbsolutePath();
        oocVar.c = 0.0f;
        oocVar.d = 0.0f;
        oocVar.f = 1.0f;
        oocVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        oocVar.q = floor;
        oocVar.r = floor;
        oocVar.v = 2.0f;
        oocVar.B = document;
        if (xa7.M2(document, true) || xa7.Q4(document)) {
            oocVar.b = (byte) (oocVar.b | (xa7.M2(document, true) ? (byte) 1 : (byte) 4));
        }
        ArrayList arrayList2 = new ArrayList();
        qu6Var.p = arrayList2;
        arrayList2.add(oocVar);
        qu6Var.t = 3000L;
        if (xa7.M2(document, true)) {
            uf4.H(wkc.t0);
            File L = uf4.L(document, null, true, true);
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
                    qu6Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        } else if (xa7.Q4(document)) {
            qu6Var.t = (long) (xa7.H0(document) * 1000.0d);
        }
        PhotoViewer.r0().T1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.r0().o1(arrayList, 0, 11, false, new deb(), gw1Var);
        PhotoViewer r0 = PhotoViewer.r0();
        boolean z = this.b;
        r0.V(document, z ? document : null, true, null);
        iz2 e2 = iz2.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void i() {
        nlb nlbVar = (nlb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        whb whbVar = (whb) this.f;
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, this.b ? 95 : 99, new FileOutputStream(file));
        } catch (Exception e) {
            zf4.g(e, true);
        }
        bm.f3(new gza((Object) nlbVar, (Object) whbVar, (Object) file, (byte) 26));
    }

    private final void j() {
        ((mhc) this.c).v0((TLObject) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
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
                dk.c0(((ij7) this.c).currentAccount, (TLRPC.TL_error) this.d, (e) this.e, (TLRPC.TL_channels_editBanned) this.f, Boolean.valueOf(this.b));
                return;
            case 1:
                wl7 wl7Var = (wl7) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z4 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                try {
                    try {
                        try {
                            try {
                                try {
                                    SQLiteDatabase sQLiteDatabase4 = wl7Var.b;
                                    Locale locale = Locale.US;
                                    int i10 = message.id;
                                    j = 0;
                                    try {
                                        sQLiteCursor = sQLiteDatabase4.queryFinalized("SELECT uid, read_state, custom_params FROM messages_v2 WHERE mid = " + i10 + " AND uid = " + xa7.B0(message) + " LIMIT 1", new Object[0]);
                                    } catch (Exception e) {
                                        e = e;
                                        i = 0;
                                        sQLiteCursor = null;
                                        wl7Var.p(e, true);
                                        if (sQLiteCursor != null) {
                                        }
                                        nativeByteBuffer = null;
                                        wl7Var.b.beginTransaction();
                                        if (message.dialog_id == j) {
                                        }
                                        wl7.K(message);
                                        xa7.u5(message);
                                        wl7Var.z0(message.id, message);
                                        NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(message.getObjectSize());
                                        message.serializeToStream(nativeByteBuffer4);
                                        long e2 = wl7Var.getUserConfig().e();
                                        i2 = 0;
                                        long j3 = j;
                                        ArrayList arrayList4 = null;
                                        for (int i11 = 2; i2 < i11; i11 = 2) {
                                        }
                                        z2 = z4;
                                        if (my6.t(message)) {
                                        }
                                        if (nativeByteBuffer != null) {
                                        }
                                        nativeByteBuffer4.reuse();
                                        wl7Var.b.commitTransaction();
                                        if (z2) {
                                        }
                                        if (arrayList != null) {
                                        }
                                        sQLiteDatabase3 = wl7Var.b;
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
                                        wl7Var.p(e, z);
                                        sQLiteDatabase2 = wl7Var.b;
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
                                        sQLiteDatabase = wl7Var.b;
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
                                wl7Var.p(e, z);
                                sQLiteDatabase2 = wl7Var.b;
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
                            sQLiteDatabase3 = wl7Var.b;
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
                            wl7Var.p(e, true);
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            nativeByteBuffer = null;
                            wl7Var.b.beginTransaction();
                            if (message.dialog_id == j) {
                            }
                            wl7.K(message);
                            xa7.u5(message);
                            wl7Var.z0(message.id, message);
                            NativeByteBuffer nativeByteBuffer42 = new NativeByteBuffer(message.getObjectSize());
                            message.serializeToStream(nativeByteBuffer42);
                            long e22 = wl7Var.getUserConfig().e();
                            i2 = 0;
                            long j32 = j;
                            ArrayList arrayList42 = null;
                            while (i2 < i11) {
                            }
                            z2 = z4;
                            if (my6.t(message)) {
                            }
                            if (nativeByteBuffer != null) {
                            }
                            nativeByteBuffer42.reuse();
                            wl7Var.b.commitTransaction();
                            if (z2) {
                            }
                            if (arrayList != null) {
                            }
                            sQLiteDatabase3 = wl7Var.b;
                            if (sQLiteDatabase3 == null) {
                            }
                            sQLiteDatabase3.commitTransaction();
                            return;
                        }
                        wl7Var.b.beginTransaction();
                        if (message.dialog_id == j) {
                            xa7.B0(message);
                        }
                        wl7.K(message);
                        xa7.u5(message);
                        wl7Var.z0(message.id, message);
                        NativeByteBuffer nativeByteBuffer422 = new NativeByteBuffer(message.getObjectSize());
                        message.serializeToStream(nativeByteBuffer422);
                        long e222 = wl7Var.getUserConfig().e();
                        i2 = 0;
                        long j322 = j;
                        ArrayList arrayList422 = null;
                        while (i2 < i11) {
                            int i12 = i2 == r6 ? r6 : i9;
                            int i13 = i2;
                            long a2 = xa7.a2(wl7Var.currentAccount, message, wl7Var.Z(message.dialog_id));
                            long j4 = message.dialog_id;
                            if (i12 == 0) {
                                z3 = z4;
                                executeFast = wl7Var.b.executeFast("REPLACE INTO messages_v2 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?, ?)");
                            } else if (a2 == j322) {
                                z3 = z4;
                                j2 = e222;
                                i2 = i13 + 1;
                                z4 = z3;
                                e222 = j2;
                                r6 = 1;
                                i9 = 0;
                            } else {
                                z3 = z4;
                                executeFast = wl7Var.b.executeFast("REPLACE INTO messages_topics VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?)");
                                if (j4 == e222) {
                                    try {
                                        if (xa7.R1(e222, message) != j322) {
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
                                        wl7Var.p(e, z);
                                        sQLiteDatabase2 = wl7Var.b;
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
                                        sQLiteDatabase = wl7Var.b;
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
                                executeFast.bindLong(3, a2);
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
                                executeFast.bindInteger(i16, wl7.d0(message));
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
                        if (my6.t(message)) {
                            int i24 = 0;
                            int i25 = 2;
                            while (i24 < i25) {
                                boolean z5 = i24 == 1;
                                long a22 = xa7.a2(wl7Var.currentAccount, message, wl7Var.Z(message.dialog_id));
                                if (z5 && a22 == j322) {
                                    i3 = 2;
                                } else {
                                    SQLiteDatabase sQLiteDatabase5 = wl7Var.b;
                                    SQLitePreparedStatement executeFast2 = i24 == 0 ? sQLiteDatabase5.executeFast("REPLACE INTO media_v4 VALUES(?, ?, ?, ?, ?)") : sQLiteDatabase5.executeFast("REPLACE INTO media_topics VALUES(?, ?, ?, ?, ?, ?)");
                                    try {
                                        executeFast2.requery();
                                        executeFast2.bindInteger(1, message.id);
                                        i3 = 2;
                                        executeFast2.bindLong(2, message.dialog_id);
                                        if (i24 != 0) {
                                            executeFast2.bindLong(3, a22);
                                            i4 = 4;
                                        } else {
                                            i4 = 3;
                                        }
                                        executeFast2.bindInteger(i4, message.date);
                                        executeFast2.bindInteger(i4 + 1, my6.h0(message));
                                        executeFast2.bindByteBuffer(i4 + 2, nativeByteBuffer422);
                                        executeFast2.step();
                                        executeFast2.dispose();
                                    } catch (Exception e9) {
                                        e = e9;
                                        sQLitePreparedStatement2 = executeFast2;
                                        sQLitePreparedStatement = null;
                                        z = true;
                                        wl7Var.p(e, z);
                                        sQLiteDatabase2 = wl7Var.b;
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
                                        sQLiteDatabase = wl7Var.b;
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
                        wl7Var.b.commitTransaction();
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
                            xa7 xa7Var = new xa7(wl7Var.currentAccount, message, (AbstractMap) hashMap, (AbstractMap) hashMap2, true, true);
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(xa7Var);
                            bm.f3(new cj7(wl7Var, xa7Var, arrayList5, (byte) 6));
                        } else {
                            arrayList = arrayList422;
                        }
                        if (arrayList != null) {
                            bm.f3(new z51(wl7Var, arrayList, (byte) 15));
                        }
                        sQLiteDatabase3 = wl7Var.b;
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
                pj0 pj0Var = (pj0) this.c;
                String str = (String) this.d;
                Bitmap bitmap = (Bitmap) this.e;
                boolean z6 = this.b;
                Bitmap bitmap2 = (Bitmap) this.f;
                if (TextUtils.equals((String) pj0Var.a, str)) {
                    pj0Var.f = null;
                    Bitmap bitmap3 = (Bitmap) pj0Var.c;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    pj0Var.c = bitmap;
                    ((Runnable) pj0Var.e).run();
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
                    ho0.d(z7, str2, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway, eVar.getParentActivity(), eVar.getResourceProvider());
                    return;
                } else {
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        ho0.e(z7, str2, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway, eVar.getParentActivity(), eVar.getResourceProvider());
                        return;
                    }
                    return;
                }
            case 4:
                a61 a61Var = (a61) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                boolean z8 = this.b;
                ArrayList arrayList9 = a61Var.b;
                arrayList9.clear();
                arrayList9.addAll(arrayList6);
                int i28 = a61Var.a;
                ij7.s1(i28).k4(arrayList7, true);
                ij7.s1(i28).d4(arrayList8, true);
                ov7.f(i28).k(ov7.H1, new Object[0]);
                a61Var.c = false;
                a61Var.e(false, z8);
                return;
            case 5:
                ((CameraController) this.c).lambda$recordVideo$12((CameraController.ICameraView) this.d, (File) this.e, this.b, (Runnable) this.f);
                return;
            case 6:
                vk1 vk1Var = (vk1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z9 = this.b;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.E = password;
                    TwoStepVerificationActivity.g0(password);
                    vk1Var.G(z9, twoStepVerificationActivity.f0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 7:
                gw1 gw1Var = (gw1) this.c;
                kr1 kr1Var = (kr1) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                xn1 xn1Var = (xn1) this.f;
                boolean z10 = this.b;
                kr1Var.c(false);
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    gw1Var.getMessagesController().k4(tL_contacts_resolvedPeer.users, false);
                    gw1Var.getMessagesController().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = ri3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = gw1Var.getMessagesController().X1(Long.valueOf(n));
                    } else if (n < 0) {
                        obj = gw1Var.getMessagesController().M0(Long.valueOf(-n));
                    }
                }
                xn1Var.a(obj, Boolean.valueOf(z10));
                return;
            case 8:
                a();
                return;
            case 9:
                boolean[] zArr = (boolean[]) this.c;
                gp3 gp3Var = (gp3) this.d;
                String str3 = (String) this.e;
                int[] iArr = (int[]) this.f;
                boolean z11 = this.b;
                hp3[] hp3VarArr = DictationAsr.a;
                if (zArr[0]) {
                    return;
                }
                gp3Var.a(str3, iArr, z11);
                return;
            case 10:
                vw3 vw3Var = (vw3) this.c;
                boolean z12 = this.b;
                gu0 gu0Var = (gu0) this.d;
                String str4 = (String) this.e;
                TextView textView = (TextView) this.f;
                ClipboardManager clipboardManager = (ClipboardManager) vw3Var.getContext().getSystemService("clipboard");
                r6 = (z12 && (TextUtils.isEmpty(gu0Var.getText()) || TextUtils.equals(gu0Var.getText().toString(), str4)) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? 1 : 0;
                zs8.u(textView.animate().alpha(r6 != 0 ? 1.0f : 0.0f).scaleX(r6 != 0 ? 1.0f : 0.7f).scaleY(r6 == 0 ? 0.7f : 1.0f), f73.h, 300L);
                return;
            case 11:
                fz3 fz3Var = (fz3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                boolean z13 = this.b;
                TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = (TLRPC.TL_messages_getInlineBotResults) this.e;
                String str5 = (String) this.f;
                hz3 hz3Var = fz3Var.s;
                ArrayList arrayList10 = hz3Var.n;
                if (fz3Var.r) {
                    if (!(tLObject3 instanceof TLRPC.messages_BotResults)) {
                        yz3 yz3Var = hz3Var.r;
                        int i29 = yz3.y1;
                        fz3Var.d = ConnectionsManager.getInstance(yz3Var.a).sendRequest(tL_messages_getInlineBotResults, new ik1(fz3Var, str5, z13, b));
                        return;
                    }
                    TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                    fz3Var.h = messages_botresults.next_offset;
                    if (z13) {
                        arrayList10.clear();
                    }
                    arrayList10.size();
                    arrayList10.addAll(messages_botresults.results);
                    fz3Var.f();
                    hz3Var.d.c(false);
                    fz3Var.r = false;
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
                ((p) this.c).z0(this.b, (String) this.d, (String) this.e, (TL_account.updatePasswordSettings) this.f);
                return;
            case 16:
                ((p) this.c).y0((TLRPC.TL_error) this.d, this.b, (TLObject) this.e, (String) this.f);
                return;
            case 17:
                tr9.f((e) this.e, (Context) this.c, (rxb) this.d, (dr9) this.f, this.b);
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
                sic sicVar = (sic) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                boolean z14 = this.b;
                qmc qmcVar = (qmc) this.f;
                ArrayList arrayList12 = sicVar.b;
                HashSet hashSet = new HashSet();
                ArrayList arrayList13 = new ArrayList();
                for (int i30 = 0; i30 < zArr2.length; i30++) {
                    if (zArr2[i30]) {
                        ric ricVar = (ric) arrayList11.get(i30);
                        arrayList13.add(ricVar);
                        hashSet.add(Long.valueOf(ricVar.b));
                    }
                }
                if (!z14) {
                    int i31 = 0;
                    while (i31 < arrayList12.size()) {
                        if (hashSet.contains(Long.valueOf(((ric) arrayList12.get(i31)).b))) {
                            arrayList12.remove(i31);
                            i31--;
                        }
                        i31++;
                    }
                    if (!hashSet.isEmpty()) {
                        sicVar.d();
                        ov7.f(sicVar.a).k(203, new Object[0]);
                        sicVar.e();
                    }
                }
                qmcVar.a(arrayList13);
                return;
        }
    }

    public /* synthetic */ fh7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public /* synthetic */ fh7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public /* synthetic */ fh7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ fh7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ fh7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public /* synthetic */ fh7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
