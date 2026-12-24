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
import org.telegram.tlgen.TLMethod_account_updatePasswordSettings;
import org.telegram.tlgen.TLMethod_channels_editBanned;
import org.telegram.tlgen.TLMethod_ephemeral_sendMessage;
import org.telegram.tlgen.TLMethod_messages_addPollAnswer;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ oo7(eqa eqaVar, TLMethod_messages_editMessage tLMethod_messages_editMessage, fi7 fi7Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = eqaVar;
        this.d = tLMethod_messages_editMessage;
        this.f = fi7Var;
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
        rp3 rp3Var = (rp3) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        gq3 gq3Var = rp3Var.a;
        int i8 = 0;
        if (tL_error == null) {
            TLRPC.User a2 = gq3Var.getMessagesController().a2(Long.valueOf(gq3Var.getUserConfig().e()));
            if (a2 == null) {
                a2 = gq3Var.getUserConfig().f();
                if (a2 == null) {
                    return;
                } else {
                    gq3Var.getMessagesController().n4(a2, false, false);
                }
            } else {
                gq3Var.getUserConfig().v(a2);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize y = ok4.y(arrayList, j38.f2, false, null, false);
            TLRPC.PhotoSize y2 = ok4.y(arrayList, 800, false, null, false);
            TLRPC.VideoSize z = tL_photos_photo.photo.video_sizes.isEmpty() ? null : ok4.z(1000, tL_photos_photo.photo.video_sizes);
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            a2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && gq3Var.l4 != null) {
                i5 = ((e) gq3Var).currentAccount;
                ok4.I(i5);
                File M = ok4.M(y, null, true, true);
                i6 = ((e) gq3Var).currentAccount;
                ok4.I(i6);
                ok4.M(gq3Var.l4, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(gq3Var.l4.volume_id);
                sb.append("_");
                String i9 = xyb.i(sb, gq3Var.l4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                String i10 = xyb.i(sb2, y.location.local_id, "@50_50");
                wz5 z2 = wz5.z();
                i7 = ((e) gq3Var).currentAccount;
                z2.P(i9, i10, xz5.m(i7, 1, a2));
            }
            if (z != null && str != null) {
                i4 = ((e) gq3Var).currentAccount;
                ok4.I(i4);
                new File(str).renameTo(ok4.M(z, "mp4", true, true));
            } else if (y2 != null && gq3Var.m4 != null) {
                i2 = ((e) gq3Var).currentAccount;
                ok4.I(i2);
                File M2 = ok4.M(y2, null, true, true);
                i3 = ((e) gq3Var).currentAccount;
                ok4.I(i3);
                ok4.M(gq3Var.m4, null, true, true).renameTo(M2);
            }
            gq3Var.getMessagesController().V0(a2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(a2);
            i8 = 0;
            gq3Var.getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull b2 = gq3Var.getMessagesController().b2(gq3Var.getUserConfig().e());
            if (b2 != null) {
                b2.profile_photo = tL_photos_photo.photo;
                gq3Var.getMessagesStorage().p2(b2, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        gq3Var.l4 = fileLocation;
        gq3Var.m4 = fileLocation;
        j38 notificationCenter = gq3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i8] = Integer.valueOf(pq7.A5);
        notificationCenter.k(2, objArr);
        gq3Var.getNotificationCenter().k(j38.l0, new Object[i8]);
        gq3Var.getUserConfig().u(true);
        i = ((e) gq3Var).currentAccount;
        pq7.v1(i).A4(0L, "USERPIC_SETUP");
        gq3Var.y5();
        w51 w51Var = gq3Var.n4;
        if (w51Var != null) {
            n51 n51Var = (n51) w51Var.e;
            n51Var.d.c(xo6.M0(this.b ? 2131742136 : 2131742138, null), true, true);
            n51Var.setProgress(1.0f);
            q41 button = n51Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            j19.u(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), m93.h, 360L);
            w51 w51Var2 = gq3Var.n4;
            w51Var2.j = 5000;
            w51Var2.i(false);
            gq3Var.n4.i(true);
        }
    }

    private final void b() {
        x84 x84Var = (x84) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        x84Var.a.remove(str2);
        p94 p94Var = x84Var.b;
        u84 u84Var = p94Var.n0;
        HashMap hashMap = p94Var.p0;
        boolean z = u84Var.w;
        boolean z2 = this.b;
        if (z && u84Var.x.equals(str)) {
            p94Var.n0.E(str, "", false, true, z2, str2, tLObject);
            return;
        }
        if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            x84Var.a(str, false);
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
        fg4 fg4Var = (fg4) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        boolean z = this.b;
        ef efVar = (ef) this.f;
        if (tLObject instanceof TLRPC.Updates) {
            Utilities.d.b(new j34(fg4Var, tLObject, (byte) 13));
            e T = LaunchActivity.T();
            if (T != null && ((isEmpty = TextUtils.isEmpty(tL_textWithEntities.text)) || !z)) {
                d61 b0 = d61.b0(T);
                if (isEmpty) {
                    i = R.raw.ic_delete;
                    i2 = 2131750776;
                } else {
                    i = R.raw.contact_check;
                    i2 = 2131750774;
                }
                ax2.v(null, i2, b0, i, 36);
            }
        }
        efVar.dismiss();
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
        oo7 oo7Var = this;
        et7 et7Var = (et7) oo7Var.c;
        mv6 mv6Var = (mv6) oo7Var.d;
        mv6 mv6Var2 = (mv6) oo7Var.e;
        mv6 mv6Var3 = (mv6) oo7Var.f;
        boolean z3 = true;
        try {
            et7Var.b.beginTransaction();
            try {
                int i3 = 2;
                if (!et7.s0(mv6Var)) {
                    try {
                        SQLitePreparedStatement executeFast2 = et7Var.b.executeFast("UPDATE messages_v2 SET media = max((SELECT media FROM messages_v2 WHERE mid = ? AND uid = ?), ?) WHERE mid = ? AND uid = ?");
                        int i4 = 0;
                        while (i4 < mv6Var.m()) {
                            try {
                                long j = mv6Var.j(i4);
                                SparseIntArray sparseIntArray = (SparseIntArray) mv6Var.n(i4);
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
                                    et7Var.p(e, z3);
                                    if (z) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    z3 = z;
                                    if (z3 && (sQLiteDatabase = et7Var.b) != null) {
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
                        et7Var.p(e, z3);
                        if (z && (sQLiteDatabase2 = et7Var.b) != null) {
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
                if (!et7.s0(mv6Var2)) {
                    executeFast = et7Var.b.executeFast("UPDATE messages_v2 SET forwards = max((SELECT forwards FROM messages_v2 WHERE mid = ? AND uid = ?), ?) WHERE mid = ? AND uid = ?");
                    for (int i6 = 0; i6 < mv6Var2.m(); i6++) {
                        try {
                            long j2 = mv6Var2.j(i6);
                            SparseIntArray sparseIntArray2 = (SparseIntArray) mv6Var2.n(i6);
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
                            et7Var.p(e, z3);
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
                if (!et7.s0(mv6Var3)) {
                    executeFast = et7Var.b.executeFast("UPDATE messages_v2 SET replies_data = ? WHERE mid = ? AND uid = ?");
                    int i8 = 0;
                    while (i8 < mv6Var3.m()) {
                        try {
                            long j3 = mv6Var3.j(i8);
                            SparseArray sparseArray = (SparseArray) mv6Var3.n(i8);
                            int size3 = sparseArray.size();
                            int i9 = 0;
                            while (i9 < size3) {
                                int keyAt3 = sparseArray.keyAt(i9);
                                SQLiteDatabase sQLiteDatabase3 = et7Var.b;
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
                                                boolean z4 = oo7Var.b;
                                                if (z4 || messageReplies == null || (i2 = messageReplies.replies_pts) == 0 || messageReplies2.replies_pts > i2 || messageReplies2.read_max_id > messageReplies.read_max_id || messageReplies2.max_id > messageReplies.max_id) {
                                                    if (z4) {
                                                        if (messageReplies == null) {
                                                            messageReplies = new TLRPC.TL_messageReplies();
                                                            messageReplies.flags |= 2;
                                                        }
                                                        messageReplies.replies += messageReplies2.replies;
                                                        int size4 = messageReplies2.recent_repliers.size();
                                                        for (int i10 = 0; i10 < size4; i10++) {
                                                            long F1 = fi7.F1(messageReplies2.recent_repliers.get(i10));
                                                            int size5 = messageReplies.recent_repliers.size();
                                                            int i11 = 0;
                                                            while (i11 < size5) {
                                                                int i12 = size5;
                                                                if (F1 == fi7.F1(messageReplies.recent_repliers.get(i11))) {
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
                                            oo7Var = this;
                                            z3 = true;
                                        } catch (Exception e4) {
                                            e = e4;
                                            sQLitePreparedStatement = executeFast;
                                            z3 = z2;
                                            z = z3;
                                            et7Var.p(e, z3);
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
                                oo7Var = this;
                                z3 = true;
                            }
                            i8++;
                            oo7Var = this;
                            z3 = true;
                        } catch (Exception e5) {
                            e = e5;
                            sQLitePreparedStatement = executeFast;
                            z3 = true;
                            z = true;
                            et7Var.p(e, z3);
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
                et7Var.b.commitTransaction();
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
        pf3 a;
        long j;
        File file4;
        File file5;
        long j2;
        long j3;
        f7a f7aVar = (f7a) this.c;
        boolean z = this.b;
        z5a z5aVar = (z5a) this.d;
        b7a b7aVar = (b7a) this.e;
        File file6 = (File) this.f;
        f7aVar.getClass();
        long nanoTime = System.nanoTime();
        File file7 = null;
        try {
            try {
                try {
                    f7aVar.j();
                    long j4 = f7aVar.N;
                    if (z) {
                        try {
                            try {
                                synchronized (z5aVar) {
                                    try {
                                        z5aVar.y = true;
                                        try {
                                            z5aVar.g();
                                            z5aVar.y = false;
                                            try {
                                            } catch (Exception e) {
                                                e = e;
                                                file = file6;
                                                file2 = null;
                                                b = 1;
                                                file7 = file2;
                                                f7aVar.i.post(new s6a(f7aVar, e, b));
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
                                            z5aVar.y = false;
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
                                            f7aVar.i.post(new s6a(f7aVar, e, b));
                                            if (file != null) {
                                            }
                                            if (file7 != null) {
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            file7 = file2;
                                            if (file != null) {
                                                pmf.c(file);
                                            }
                                            if (file7 != null) {
                                                pmf.c(file7);
                                            }
                                            throw th;
                                        }
                                    }
                                }
                                try {
                                    f7aVar.j();
                                    f7aVar.o(b7aVar, 1);
                                    file3 = z5aVar.a;
                                } catch (Exception e3) {
                                    e = e3;
                                }
                                try {
                                    f7aVar.e(true);
                                    a = pmf.a(file6, f7aVar.c0, f7aVar.S, f7aVar.T, true, f7aVar.i(z5aVar));
                                } catch (Exception e4) {
                                    e = e4;
                                    file7 = file3;
                                    file = file6;
                                    b = 1;
                                    f7aVar.i.post(new s6a(f7aVar, e, b));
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
                                    i5a i5aVar = f7aVar.n;
                                    if (i5aVar != null) {
                                        file7 = file3;
                                        file = file6;
                                        j = j5;
                                        try {
                                            i5aVar.b(j5 * 1000, f7aVar.T * 1000);
                                        } catch (Exception e5) {
                                            e = e5;
                                            b = 1;
                                            f7aVar.i.post(new s6a(f7aVar, e, b));
                                            if (file != null) {
                                                pmf.c(file);
                                            }
                                            if (file7 != null) {
                                                pmf.c(file7);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        file7 = file3;
                                        file = file6;
                                        j = j5;
                                    }
                                    f7aVar.o.b("resume trim remux completed: requested=" + f7aVar.S + ".." + f7aVar.T + ", actualStartMs=" + a.a + ", mode=" + ((String) a.c) + ", retainedDurationMs=" + j4 + ", outputSize=" + f7aVar.c0.a.length() + ", elapsedMs=" + f7a.h(nanoTime));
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
            f7aVar.j();
            f7aVar.d0 = file5;
            if (!z) {
                f7aVar.o.b("resume prepared without remux: retainedDurationMs=" + j3 + ", elapsedMs=" + f7a.h(nanoTime));
            }
            f7aVar.i.post(new wo7(f7aVar, z, j2, j3, (byte) 1));
            if (file != null) {
                pmf.c(file);
            }
            if (file4 != null) {
                pmf.c(file4);
            }
        } catch (Exception e9) {
            e = e9;
            file7 = file4;
            f7aVar.i.post(new s6a(f7aVar, e, b));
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
        eqa eqaVar = (eqa) this.c;
        TLRPC.Message message = (TLRPC.Message) this.d;
        TLMethod tLMethod = (TLMethod) this.e;
        qpa qpaVar = (qpa) this.f;
        eqaVar.h0(message.id, this.b);
        if (tLMethod instanceof TLMethod_messages_addPollAnswer) {
            TLRPC.PollAnswer pollAnswer = ((TLMethod_messages_addPollAnswer) tLMethod).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = qpaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = qpaVar.t;
            }
        } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = qpaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = qpaVar.t;
            }
        } else if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
            TLMethod tLMethod2 = qpaVar.c;
            if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = qpaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = qpaVar.t;
                }
            }
            TLMethod_ephemeral_sendMessage tLMethod_ephemeral_sendMessage = (TLMethod_ephemeral_sendMessage) tLMethod;
            TLRPC.InputMedia inputMedia4 = tLMethod_ephemeral_sendMessage.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                tLMethod_ephemeral_sendMessage.media = qpaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                tLMethod_ephemeral_sendMessage.media = qpaVar.t;
            }
        } else if (tLMethod instanceof TLMethod_messages_editMessage) {
            TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) tLMethod;
            TLRPC.InputMedia inputMedia5 = tLMethod_messages_editMessage.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                tLMethod_messages_editMessage.media = qpaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                tLMethod_messages_editMessage.media = qpaVar.t;
            }
        }
        qpaVar.p = true;
        eqaVar.L(qpaVar, -1);
    }

    private final void g() {
        TLRPC.Message message;
        eqa eqaVar = (eqa) this.c;
        TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) this.d;
        fi7 fi7Var = (fi7) this.f;
        int sendRequest = eqaVar.getConnectionsManager().sendRequest(tLMethod_messages_editMessage, new xk2((Object) eqaVar, this.b, (Object) fi7Var, (Object) tLMethod_messages_editMessage, this.e, (byte) 4));
        if (fi7Var == null || (message = fi7Var.k) == null) {
            return;
        }
        message.reqId = sendRequest;
    }

    private final void h() {
        k4b k4bVar = (k4b) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        g4b g4bVar = (g4b) this.f;
        k4bVar.H = false;
        boolean z = this.b;
        if (z) {
            k4bVar.b = false;
        }
        if (tLObject instanceof TLRPC.Updates) {
            k4bVar.b((TLRPC.Updates) tLObject, "get");
            return;
        }
        StringBuilder sb = new StringBuilder("getSimBindState error ");
        sb.append(tL_error != null ? tL_error.text : null);
        k4bVar.v(sb.toString());
        if (z) {
            g4bVar.run();
        }
    }

    private final void i() {
        double d;
        double d2;
        e eVar = (e) this.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        yx1 yx1Var = (yx1) this.f;
        File w = bsb.w(eVar.getCurrentAccount(), "webp");
        int o = yxa.o();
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
            tk4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        a27 a27Var = new a27(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(a27Var);
        l0d l0dVar = new l0d();
        l0dVar.a = (byte) 0;
        l0dVar.C = tL_messages_stickerSet;
        ok4.I(hwc.w0);
        l0dVar.j = ok4.M(document, null, true, true).getAbsolutePath();
        l0dVar.c = 0.0f;
        l0dVar.d = 0.0f;
        l0dVar.f = 1.0f;
        l0dVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        l0dVar.q = floor;
        l0dVar.r = floor;
        l0dVar.v = 2.0f;
        l0dVar.B = document;
        if (fi7.U2(document, true) || fi7.a5(document)) {
            l0dVar.b = (byte) (l0dVar.b | (fi7.U2(document, true) ? (byte) 1 : (byte) 4));
        }
        ArrayList arrayList2 = new ArrayList();
        a27Var.p = arrayList2;
        arrayList2.add(l0dVar);
        a27Var.t = 3000L;
        if (fi7.U2(document, true)) {
            ok4.I(hwc.w0);
            File M = ok4.M(document, null, true, true);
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
                    a27Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        } else if (fi7.a5(document)) {
            a27Var.t = (long) (fi7.K0(document) * 1000.0d);
        }
        PhotoViewer.r0().U1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.r0().p1(arrayList, 0, 11, false, new znb(), yx1Var);
        PhotoViewer r0 = PhotoViewer.r0();
        boolean z = this.b;
        r0.V(document, z ? document : null, true, null);
        p13 e2 = p13.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void j() {
        svb svbVar = (svb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        bsb bsbVar = (bsb) this.f;
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, this.b ? 95 : 99, new FileOutputStream(file));
        } catch (Exception e) {
            tk4.g(e, true);
        }
        cn.g3(new fpb((Object) svbVar, (Object) bsbVar, (Object) file, (byte) 6));
    }

    private final void k() {
        ((usc) this.c).C0((TLMethod) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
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
                el.c0(((pq7) this.c).currentAccount, (TLRPC.TL_error) this.d, (e) this.e, (TLMethod_channels_editBanned) this.f, Boolean.valueOf(this.b));
                return;
            case 1:
                et7 et7Var = (et7) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z4 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                try {
                    try {
                        try {
                            try {
                                try {
                                    sQLiteDatabase4 = et7Var.b;
                                    Locale locale = Locale.US;
                                    i9 = message.id;
                                    j = 0;
                                } catch (Exception e) {
                                    e = e;
                                    sQLitePreparedStatement = null;
                                    z = true;
                                    sQLitePreparedStatement2 = null;
                                    try {
                                        et7Var.p(e, z);
                                        sQLiteDatabase2 = et7Var.b;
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
                                        sQLiteDatabase = et7Var.b;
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
                                sQLiteCursor = sQLiteDatabase4.queryFinalized("SELECT uid, read_state, custom_params FROM messages_v2 WHERE mid = " + i9 + " AND uid = " + fi7.E0(message) + " LIMIT 1", new Object[0]);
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
                                et7Var.p(e, true);
                                if (sQLiteCursor != null) {
                                }
                                nativeByteBuffer = null;
                                et7Var.b.beginTransaction();
                                if (message.dialog_id == j) {
                                }
                                et7.K(message);
                                fi7.E5(message);
                                et7Var.z0(message.id, message);
                                NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(message.getObjectSize());
                                message.serializeToStream(nativeByteBuffer4);
                                long e5 = et7Var.getUserConfig().e();
                                i2 = 0;
                                long j3 = j;
                                ArrayList arrayList4 = null;
                                for (int i11 = 2; i2 < i11; i11 = 2) {
                                }
                                z2 = z4;
                                if (x57.u(message)) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                nativeByteBuffer4.reuse();
                                et7Var.b.commitTransaction();
                                if (z2) {
                                }
                                if (arrayList != null) {
                                }
                                sQLiteDatabase3 = et7Var.b;
                                if (sQLiteDatabase3 == null) {
                                }
                                sQLiteDatabase3.commitTransaction();
                                return;
                            }
                            if (!sQLiteCursor.next()) {
                                sQLiteCursor.dispose();
                                sQLiteCursor.dispose();
                                sQLiteDatabase3 = et7Var.b;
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
                                et7Var.p(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                nativeByteBuffer = null;
                                et7Var.b.beginTransaction();
                                if (message.dialog_id == j) {
                                }
                                et7.K(message);
                                fi7.E5(message);
                                et7Var.z0(message.id, message);
                                NativeByteBuffer nativeByteBuffer42 = new NativeByteBuffer(message.getObjectSize());
                                message.serializeToStream(nativeByteBuffer42);
                                long e52 = et7Var.getUserConfig().e();
                                i2 = 0;
                                long j32 = j;
                                ArrayList arrayList42 = null;
                                while (i2 < i11) {
                                }
                                z2 = z4;
                                if (x57.u(message)) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                nativeByteBuffer42.reuse();
                                et7Var.b.commitTransaction();
                                if (z2) {
                                }
                                if (arrayList != null) {
                                }
                                sQLiteDatabase3 = et7Var.b;
                                if (sQLiteDatabase3 == null) {
                                }
                                sQLiteDatabase3.commitTransaction();
                                return;
                            }
                            et7Var.b.beginTransaction();
                            if (message.dialog_id == j) {
                                fi7.E0(message);
                            }
                            et7.K(message);
                            fi7.E5(message);
                            et7Var.z0(message.id, message);
                            NativeByteBuffer nativeByteBuffer422 = new NativeByteBuffer(message.getObjectSize());
                            message.serializeToStream(nativeByteBuffer422);
                            long e522 = et7Var.getUserConfig().e();
                            i2 = 0;
                            long j322 = j;
                            ArrayList arrayList422 = null;
                            while (i2 < i11) {
                                int i12 = i2 == r6 ? r6 : i10;
                                int i13 = i2;
                                long g2 = fi7.g2(et7Var.currentAccount, message, et7Var.Z(message.dialog_id));
                                long j4 = message.dialog_id;
                                if (i12 == 0) {
                                    z3 = z4;
                                    executeFast = et7Var.b.executeFast("REPLACE INTO messages_v2 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?, ?)");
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
                                    executeFast = et7Var.b.executeFast("REPLACE INTO messages_topics VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?)");
                                    if (j4 == e522) {
                                        try {
                                            if (fi7.X1(e522, message) != j322) {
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
                                            et7Var.p(e, z);
                                            sQLiteDatabase2 = et7Var.b;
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
                                            sQLiteDatabase = et7Var.b;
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
                                    executeFast.bindInteger(i16, et7.d0(message));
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
                            if (x57.u(message)) {
                                int i24 = 0;
                                int i25 = 2;
                                while (i24 < i25) {
                                    boolean z5 = i24 == 1;
                                    long g22 = fi7.g2(et7Var.currentAccount, message, et7Var.Z(message.dialog_id));
                                    if (z5 && g22 == j322) {
                                        i3 = 2;
                                    } else {
                                        SQLiteDatabase sQLiteDatabase5 = et7Var.b;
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
                                            executeFast2.bindInteger(i4 + 1, x57.i0(message));
                                            executeFast2.bindByteBuffer(i4 + 2, nativeByteBuffer422);
                                            executeFast2.step();
                                            executeFast2.dispose();
                                        } catch (Exception e8) {
                                            e = e8;
                                            sQLitePreparedStatement2 = executeFast2;
                                            sQLitePreparedStatement = null;
                                            z = true;
                                            et7Var.p(e, z);
                                            sQLiteDatabase2 = et7Var.b;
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
                                            sQLiteDatabase = et7Var.b;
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
                            et7Var.b.commitTransaction();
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
                                fi7 fi7Var = new fi7(et7Var.currentAccount, message, (AbstractMap) hashMap, (AbstractMap) hashMap2, true, true);
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(fi7Var);
                                cn.g3(new vn7(et7Var, fi7Var, arrayList5, (byte) 10));
                            } else {
                                arrayList = arrayList422;
                            }
                            if (arrayList != null) {
                                cn.g3(new q71(et7Var, arrayList, (byte) 14));
                            }
                            sQLiteDatabase3 = et7Var.b;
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
                            et7Var.p(e, z);
                            sQLiteDatabase2 = et7Var.b;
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
                al0 al0Var = (al0) this.c;
                String str = (String) this.d;
                Bitmap bitmap = (Bitmap) this.e;
                boolean z6 = this.b;
                Bitmap bitmap2 = (Bitmap) this.f;
                if (TextUtils.equals((String) al0Var.a, str)) {
                    al0Var.f = null;
                    Bitmap bitmap3 = (Bitmap) al0Var.c;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    al0Var.c = bitmap;
                    ((Runnable) al0Var.e).run();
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
                    xp0.d(z7, str2, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway, eVar.getParentActivity(), eVar.getResourceProvider());
                    return;
                } else {
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        xp0.e(z7, str2, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway, eVar.getParentActivity(), eVar.getResourceProvider());
                        return;
                    }
                    return;
                }
            case 4:
                r71 r71Var = (r71) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                boolean z8 = this.b;
                ArrayList arrayList9 = r71Var.b;
                arrayList9.clear();
                arrayList9.addAll(arrayList6);
                int i28 = r71Var.a;
                pq7.v1(i28).o4(arrayList7, true);
                pq7.v1(i28).h4(arrayList8, true);
                j38.f(i28).k(j38.H1, new Object[0]);
                r71Var.c = false;
                r71Var.e(false, z8);
                return;
            case 5:
                ((CameraController) this.c).lambda$recordVideo$12((CameraController.ICameraView) this.d, (File) this.e, this.b, (Runnable) this.f);
                return;
            case 6:
                pm1 pm1Var = (pm1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z9 = this.b;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    pm1Var.G(z9, twoStepVerificationActivity.l0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 7:
                yx1 yx1Var = (yx1) this.c;
                ct1 ct1Var = (ct1) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                qp1 qp1Var = (qp1) this.f;
                boolean z10 = this.b;
                ct1Var.c(false);
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    yx1Var.getMessagesController().o4(tL_contacts_resolvedPeer.users, false);
                    yx1Var.getMessagesController().h4(tL_contacts_resolvedPeer.chats, false);
                    long n = km3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = yx1Var.getMessagesController().a2(Long.valueOf(n));
                    } else if (n < 0) {
                        obj = yx1Var.getMessagesController().N0(Long.valueOf(-n));
                    }
                }
                qp1Var.a(obj, Boolean.valueOf(z10));
                return;
            case 8:
                a();
                return;
            case 9:
                boolean[] zArr = (boolean[]) this.c;
                et3 et3Var = (et3) this.d;
                String str3 = (String) this.e;
                int[] iArr = (int[]) this.f;
                boolean z11 = this.b;
                ft3[] ft3VarArr = DictationAsr.a;
                if (zArr[0]) {
                    return;
                }
                et3Var.a(str3, iArr, z11);
                return;
            case 10:
                t04 t04Var = (t04) this.c;
                boolean z12 = this.b;
                ad adVar = (ad) this.d;
                String str4 = (String) this.e;
                TextView textView = (TextView) this.f;
                ClipboardManager clipboardManager = (ClipboardManager) t04Var.getContext().getSystemService("clipboard");
                r6 = (z12 && (TextUtils.isEmpty(adVar.getText()) || TextUtils.equals(adVar.getText().toString(), str4)) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? 1 : 0;
                j19.u(textView.animate().alpha(r6 != 0 ? 1.0f : 0.0f).scaleX(r6 != 0 ? 1.0f : 0.7f).scaleY(r6 == 0 ? 0.7f : 1.0f), m93.h, 300L);
                return;
            case 11:
                k34 k34Var = (k34) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                boolean z13 = this.b;
                TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = (TLMethod_messages_getInlineBotResults) this.e;
                String str5 = (String) this.f;
                m34 m34Var = k34Var.s;
                ArrayList arrayList10 = m34Var.n;
                if (k34Var.r) {
                    if (!(tLObject3 instanceof TLRPC.messages_BotResults)) {
                        d44 d44Var = m34Var.r;
                        int i29 = d44.B1;
                        k34Var.d = ConnectionsManager.getInstance(d44Var.a).sendRequest(tLMethod_messages_getInlineBotResults, new cm1(k34Var, str5, z13, b));
                        return;
                    }
                    TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                    k34Var.h = messages_botresults.next_offset;
                    if (z13) {
                        arrayList10.clear();
                    }
                    arrayList10.size();
                    arrayList10.addAll(messages_botresults.results);
                    k34Var.f();
                    m34Var.d.c(false);
                    k34Var.r = false;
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
                ((p) this.c).G0(this.b, (String) this.d, (String) this.e, (TLMethod_account_updatePasswordSettings) this.f);
                return;
            case 16:
                ((p) this.c).F0((TLRPC.TL_error) this.d, this.b, (TLObject) this.e, (String) this.f);
                return;
            case 17:
                o0a.f((e) this.e, (Context) this.c, (h8c) this.d, (yz9) this.f, this.b);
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
                auc aucVar = (auc) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                boolean z14 = this.b;
                kyc kycVar = (kyc) this.f;
                ArrayList arrayList12 = aucVar.b;
                HashSet hashSet = new HashSet();
                ArrayList arrayList13 = new ArrayList();
                for (int i30 = 0; i30 < zArr2.length; i30++) {
                    if (zArr2[i30]) {
                        ztc ztcVar = (ztc) arrayList11.get(i30);
                        arrayList13.add(ztcVar);
                        hashSet.add(Long.valueOf(ztcVar.b));
                    }
                }
                if (!z14) {
                    int i31 = 0;
                    while (i31 < arrayList12.size()) {
                        if (hashSet.contains(Long.valueOf(((ztc) arrayList12.get(i31)).b))) {
                            arrayList12.remove(i31);
                            i31--;
                        }
                        i31++;
                    }
                    if (!hashSet.isEmpty()) {
                        aucVar.d();
                        j38.f(aucVar.a).k(203, new Object[0]);
                        aucVar.e();
                    }
                }
                kycVar.a(arrayList13);
                return;
        }
    }

    public /* synthetic */ oo7(k4b k4bVar, boolean z, TLObject tLObject, TLRPC.TL_error tL_error, g4b g4bVar) {
        this.a = (byte) 21;
        this.c = k4bVar;
        this.b = z;
        this.e = tLObject;
        this.d = tL_error;
        this.f = g4bVar;
    }

    public /* synthetic */ oo7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public /* synthetic */ oo7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public /* synthetic */ oo7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ oo7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ oo7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public /* synthetic */ oo7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
