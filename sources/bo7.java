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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bo7(epa epaVar, TLMethod_messages_editMessage tLMethod_messages_editMessage, qh7 qh7Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = epaVar;
        this.d = tLMethod_messages_editMessage;
        this.f = qh7Var;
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
        pp3 pp3Var = (pp3) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        eq3 eq3Var = pp3Var.a;
        int i8 = 0;
        if (tL_error == null) {
            TLRPC.User b2 = eq3Var.getMessagesController().b2(Long.valueOf(eq3Var.getUserConfig().e()));
            if (b2 == null) {
                b2 = eq3Var.getUserConfig().f();
                if (b2 == null) {
                    return;
                } else {
                    eq3Var.getMessagesController().o4(b2, false, false);
                }
            } else {
                eq3Var.getUserConfig().v(b2);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize y = mk4.y(arrayList, v28.f2, false, null, false);
            TLRPC.PhotoSize y2 = mk4.y(arrayList, 800, false, null, false);
            TLRPC.VideoSize z = tL_photos_photo.photo.video_sizes.isEmpty() ? null : mk4.z(1000, tL_photos_photo.photo.video_sizes);
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && eq3Var.l4 != null) {
                i5 = ((e) eq3Var).currentAccount;
                mk4.I(i5);
                File M = mk4.M(y, null, true, true);
                i6 = ((e) eq3Var).currentAccount;
                mk4.I(i6);
                mk4.M(eq3Var.l4, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(eq3Var.l4.volume_id);
                sb.append("_");
                String j = bxb.j(sb, eq3Var.l4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                String j2 = bxb.j(sb2, y.location.local_id, "@50_50");
                sz5 z2 = sz5.z();
                i7 = ((e) eq3Var).currentAccount;
                z2.P(j, j2, tz5.m(i7, 1, b2));
            }
            if (z != null && str != null) {
                i4 = ((e) eq3Var).currentAccount;
                mk4.I(i4);
                new File(str).renameTo(mk4.M(z, "mp4", true, true));
            } else if (y2 != null && eq3Var.m4 != null) {
                i2 = ((e) eq3Var).currentAccount;
                mk4.I(i2);
                File M2 = mk4.M(y2, null, true, true);
                i3 = ((e) eq3Var).currentAccount;
                mk4.I(i3);
                mk4.M(eq3Var.m4, null, true, true).renameTo(M2);
            }
            eq3Var.getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            i8 = 0;
            eq3Var.getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull c2 = eq3Var.getMessagesController().c2(eq3Var.getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = tL_photos_photo.photo;
                eq3Var.getMessagesStorage().p2(c2, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        eq3Var.l4 = fileLocation;
        eq3Var.m4 = fileLocation;
        v28 notificationCenter = eq3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i8] = Integer.valueOf(cq7.A5);
        notificationCenter.k(2, objArr);
        eq3Var.getNotificationCenter().k(v28.l0, new Object[i8]);
        eq3Var.getUserConfig().u(true);
        i = ((e) eq3Var).currentAccount;
        cq7.w1(i).B4(0L, "USERPIC_SETUP");
        eq3Var.y5();
        u51 u51Var = eq3Var.n4;
        if (u51Var != null) {
            l51 l51Var = (l51) u51Var.e;
            l51Var.d.c(uo6.M0(this.b ? 2131742139 : 2131742141, null), true, true);
            l51Var.setProgress(1.0f);
            o41 button = l51Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            k09.u(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), k93.h, 360L);
            u51 u51Var2 = eq3Var.n4;
            u51Var2.j = 5000;
            u51Var2.i(false);
            eq3Var.n4.i(true);
        }
    }

    private final void b() {
        v84 v84Var = (v84) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        v84Var.a.remove(str2);
        n94 n94Var = v84Var.b;
        s84 s84Var = n94Var.n0;
        HashMap hashMap = n94Var.p0;
        boolean z = s84Var.w;
        boolean z2 = this.b;
        if (z && s84Var.x.equals(str)) {
            n94Var.n0.E(str, "", false, true, z2, str2, tLObject);
            return;
        }
        if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            v84Var.a(str, false);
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
        dg4 dg4Var = (dg4) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        boolean z = this.b;
        ef efVar = (ef) this.f;
        if (tLObject instanceof TLRPC.Updates) {
            Utilities.d.b(new h34(dg4Var, tLObject, (byte) 13));
            e T = LaunchActivity.T();
            if (T != null && ((isEmpty = TextUtils.isEmpty(tL_textWithEntities.text)) || !z)) {
                b61 b0 = b61.b0(T);
                if (isEmpty) {
                    i = R.raw.ic_delete;
                    i2 = 2131750776;
                } else {
                    i = R.raw.contact_check;
                    i2 = 2131750774;
                }
                yw2.v(null, i2, b0, i, 36);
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
        bo7 bo7Var = this;
        qs7 qs7Var = (qs7) bo7Var.c;
        jv6 jv6Var = (jv6) bo7Var.d;
        jv6 jv6Var2 = (jv6) bo7Var.e;
        jv6 jv6Var3 = (jv6) bo7Var.f;
        boolean z3 = true;
        try {
            qs7Var.b.beginTransaction();
            try {
                int i3 = 2;
                if (!qs7.s0(jv6Var)) {
                    try {
                        SQLitePreparedStatement executeFast2 = qs7Var.b.executeFast("UPDATE messages_v2 SET media = max((SELECT media FROM messages_v2 WHERE mid = ? AND uid = ?), ?) WHERE mid = ? AND uid = ?");
                        int i4 = 0;
                        while (i4 < jv6Var.m()) {
                            try {
                                long j = jv6Var.j(i4);
                                SparseIntArray sparseIntArray = (SparseIntArray) jv6Var.n(i4);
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
                                    qs7Var.p(e, z3);
                                    if (z) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    z3 = z;
                                    if (z3 && (sQLiteDatabase = qs7Var.b) != null) {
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
                        qs7Var.p(e, z3);
                        if (z && (sQLiteDatabase2 = qs7Var.b) != null) {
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
                if (!qs7.s0(jv6Var2)) {
                    executeFast = qs7Var.b.executeFast("UPDATE messages_v2 SET forwards = max((SELECT forwards FROM messages_v2 WHERE mid = ? AND uid = ?), ?) WHERE mid = ? AND uid = ?");
                    for (int i6 = 0; i6 < jv6Var2.m(); i6++) {
                        try {
                            long j2 = jv6Var2.j(i6);
                            SparseIntArray sparseIntArray2 = (SparseIntArray) jv6Var2.n(i6);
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
                            qs7Var.p(e, z3);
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
                if (!qs7.s0(jv6Var3)) {
                    executeFast = qs7Var.b.executeFast("UPDATE messages_v2 SET replies_data = ? WHERE mid = ? AND uid = ?");
                    int i8 = 0;
                    while (i8 < jv6Var3.m()) {
                        try {
                            long j3 = jv6Var3.j(i8);
                            SparseArray sparseArray = (SparseArray) jv6Var3.n(i8);
                            int size3 = sparseArray.size();
                            int i9 = 0;
                            while (i9 < size3) {
                                int keyAt3 = sparseArray.keyAt(i9);
                                SQLiteDatabase sQLiteDatabase3 = qs7Var.b;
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
                                                boolean z4 = bo7Var.b;
                                                if (z4 || messageReplies == null || (i2 = messageReplies.replies_pts) == 0 || messageReplies2.replies_pts > i2 || messageReplies2.read_max_id > messageReplies.read_max_id || messageReplies2.max_id > messageReplies.max_id) {
                                                    if (z4) {
                                                        if (messageReplies == null) {
                                                            messageReplies = new TLRPC.TL_messageReplies();
                                                            messageReplies.flags |= 2;
                                                        }
                                                        messageReplies.replies += messageReplies2.replies;
                                                        int size4 = messageReplies2.recent_repliers.size();
                                                        for (int i10 = 0; i10 < size4; i10++) {
                                                            long F1 = qh7.F1(messageReplies2.recent_repliers.get(i10));
                                                            int size5 = messageReplies.recent_repliers.size();
                                                            int i11 = 0;
                                                            while (i11 < size5) {
                                                                int i12 = size5;
                                                                if (F1 == qh7.F1(messageReplies.recent_repliers.get(i11))) {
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
                                            bo7Var = this;
                                            z3 = true;
                                        } catch (Exception e4) {
                                            e = e4;
                                            sQLitePreparedStatement = executeFast;
                                            z3 = z2;
                                            z = z3;
                                            qs7Var.p(e, z3);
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
                                bo7Var = this;
                                z3 = true;
                            }
                            i8++;
                            bo7Var = this;
                            z3 = true;
                        } catch (Exception e5) {
                            e = e5;
                            sQLitePreparedStatement = executeFast;
                            z3 = true;
                            z = true;
                            qs7Var.p(e, z3);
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
                qs7Var.b.commitTransaction();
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
        nf3 a;
        long j;
        File file4;
        File file5;
        long j2;
        long j3;
        f6a f6aVar = (f6a) this.c;
        boolean z = this.b;
        y4a y4aVar = (y4a) this.d;
        b6a b6aVar = (b6a) this.e;
        File file6 = (File) this.f;
        f6aVar.getClass();
        long nanoTime = System.nanoTime();
        File file7 = null;
        try {
            try {
                try {
                    f6aVar.k();
                    long j4 = f6aVar.N;
                    if (z) {
                        try {
                            try {
                                synchronized (y4aVar) {
                                    try {
                                        y4aVar.y = true;
                                        try {
                                            y4aVar.g();
                                            y4aVar.y = false;
                                            try {
                                            } catch (Exception e) {
                                                e = e;
                                                file = file6;
                                                file2 = null;
                                                b = 1;
                                                file7 = file2;
                                                f6aVar.i.post(new r5a(f6aVar, e, b));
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
                                            y4aVar.y = false;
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
                                            f6aVar.i.post(new r5a(f6aVar, e, b));
                                            if (file != null) {
                                            }
                                            if (file7 != null) {
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            file7 = file2;
                                            if (file != null) {
                                                hlf.c(file);
                                            }
                                            if (file7 != null) {
                                                hlf.c(file7);
                                            }
                                            throw th;
                                        }
                                    }
                                }
                                try {
                                    f6aVar.k();
                                    f6aVar.p(b6aVar, 1);
                                    file3 = y4aVar.a;
                                } catch (Exception e3) {
                                    e = e3;
                                }
                                try {
                                    f6aVar.e(true);
                                    a = hlf.a(file6, f6aVar.c0, f6aVar.S, f6aVar.T, true, f6aVar.j(y4aVar));
                                } catch (Exception e4) {
                                    e = e4;
                                    file7 = file3;
                                    file = file6;
                                    b = 1;
                                    f6aVar.i.post(new r5a(f6aVar, e, b));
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
                                    h4a h4aVar = f6aVar.n;
                                    if (h4aVar != null) {
                                        file7 = file3;
                                        file = file6;
                                        j = j5;
                                        try {
                                            h4aVar.b(j5 * 1000, f6aVar.T * 1000);
                                        } catch (Exception e5) {
                                            e = e5;
                                            b = 1;
                                            f6aVar.i.post(new r5a(f6aVar, e, b));
                                            if (file != null) {
                                                hlf.c(file);
                                            }
                                            if (file7 != null) {
                                                hlf.c(file7);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        file7 = file3;
                                        file = file6;
                                        j = j5;
                                    }
                                    f6aVar.o.b("resume trim remux completed: requested=" + f6aVar.S + ".." + f6aVar.T + ", actualStartMs=" + a.a + ", mode=" + ((String) a.c) + ", retainedDurationMs=" + j4 + ", outputSize=" + f6aVar.c0.a.length() + ", elapsedMs=" + f6a.i(nanoTime));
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
            f6aVar.k();
            f6aVar.d0 = file5;
            if (!z) {
                f6aVar.o.b("resume prepared without remux: retainedDurationMs=" + j3 + ", elapsedMs=" + f6a.i(nanoTime));
            }
            f6aVar.i.post(new jo7(f6aVar, z, j2, j3, (byte) 1));
            if (file != null) {
                hlf.c(file);
            }
            if (file4 != null) {
                hlf.c(file4);
            }
        } catch (Exception e9) {
            e = e9;
            file7 = file4;
            f6aVar.i.post(new r5a(f6aVar, e, b));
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
        epa epaVar = (epa) this.c;
        TLRPC.Message message = (TLRPC.Message) this.d;
        TLMethod tLMethod = (TLMethod) this.e;
        qoa qoaVar = (qoa) this.f;
        epaVar.h0(message.id, this.b);
        if (tLMethod instanceof TLMethod_messages_addPollAnswer) {
            TLRPC.PollAnswer pollAnswer = ((TLMethod_messages_addPollAnswer) tLMethod).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = qoaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = qoaVar.t;
            }
        } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = qoaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = qoaVar.t;
            }
        } else if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
            TLMethod tLMethod2 = qoaVar.c;
            if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = qoaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = qoaVar.t;
                }
            }
            TLMethod_ephemeral_sendMessage tLMethod_ephemeral_sendMessage = (TLMethod_ephemeral_sendMessage) tLMethod;
            TLRPC.InputMedia inputMedia4 = tLMethod_ephemeral_sendMessage.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                tLMethod_ephemeral_sendMessage.media = qoaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                tLMethod_ephemeral_sendMessage.media = qoaVar.t;
            }
        } else if (tLMethod instanceof TLMethod_messages_editMessage) {
            TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) tLMethod;
            TLRPC.InputMedia inputMedia5 = tLMethod_messages_editMessage.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                tLMethod_messages_editMessage.media = qoaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                tLMethod_messages_editMessage.media = qoaVar.t;
            }
        }
        qoaVar.p = true;
        epaVar.L(qoaVar, -1);
    }

    private final void g() {
        TLRPC.Message message;
        epa epaVar = (epa) this.c;
        TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) this.d;
        qh7 qh7Var = (qh7) this.f;
        int sendRequest = epaVar.getConnectionsManager().sendRequest(tLMethod_messages_editMessage, new vk2((Object) epaVar, this.b, (Object) qh7Var, (Object) tLMethod_messages_editMessage, this.e, (byte) 4));
        if (qh7Var == null || (message = qh7Var.k) == null) {
            return;
        }
        message.reqId = sendRequest;
    }

    private final void h() {
        k3b k3bVar = (k3b) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        f3b f3bVar = (f3b) this.f;
        k3bVar.H = false;
        boolean z = this.b;
        if (z) {
            k3bVar.b = false;
        }
        if (tLObject instanceof TLRPC.Updates) {
            k3bVar.b((TLRPC.Updates) tLObject, "get");
            return;
        }
        StringBuilder sb = new StringBuilder("getSimBindState error ");
        sb.append(tL_error != null ? tL_error.text : null);
        k3bVar.v(sb.toString());
        if (z) {
            f3bVar.run();
        }
    }

    private final void i() {
        double d;
        double d2;
        e eVar = (e) this.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        wx1 wx1Var = (wx1) this.f;
        File w = crb.w(eVar.getCurrentAccount(), "webp");
        int o = xwa.o();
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
            rk4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        l17 l17Var = new l17(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(l17Var);
        zyc zycVar = new zyc();
        zycVar.a = (byte) 0;
        zycVar.C = tL_messages_stickerSet;
        mk4.I(yuc.w0);
        zycVar.j = mk4.M(document, null, true, true).getAbsolutePath();
        zycVar.c = 0.0f;
        zycVar.d = 0.0f;
        zycVar.f = 1.0f;
        zycVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        zycVar.q = floor;
        zycVar.r = floor;
        zycVar.v = 2.0f;
        zycVar.B = document;
        if (qh7.U2(document, true) || qh7.a5(document)) {
            zycVar.b = (byte) (zycVar.b | (qh7.U2(document, true) ? (byte) 1 : (byte) 4));
        }
        ArrayList arrayList2 = new ArrayList();
        l17Var.p = arrayList2;
        arrayList2.add(zycVar);
        l17Var.t = 3000L;
        if (qh7.U2(document, true)) {
            mk4.I(yuc.w0);
            File M = mk4.M(document, null, true, true);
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
                    l17Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
        } else if (qh7.a5(document)) {
            l17Var.t = (long) (qh7.K0(document) * 1000.0d);
        }
        PhotoViewer.r0().U1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.r0().p1(arrayList, 0, 11, false, new anb(), wx1Var);
        PhotoViewer r0 = PhotoViewer.r0();
        boolean z = this.b;
        r0.V(document, z ? document : null, true, null);
        n13 e2 = n13.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void j() {
        uub uubVar = (uub) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        crb crbVar = (crb) this.f;
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, this.b ? 95 : 99, new FileOutputStream(file));
        } catch (Exception e) {
            rk4.g(e, true);
        }
        cn.g3(new gob(uubVar, crbVar, file, (byte) 5));
    }

    private final void k() {
        ((lrc) this.c).C0((TLMethod) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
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
                el.c0(((cq7) this.c).currentAccount, (TLRPC.TL_error) this.d, (e) this.e, (TLMethod_channels_editBanned) this.f, Boolean.valueOf(this.b));
                return;
            case 1:
                qs7 qs7Var = (qs7) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z4 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                try {
                    try {
                        try {
                            try {
                                try {
                                    sQLiteDatabase4 = qs7Var.b;
                                    Locale locale = Locale.US;
                                    i9 = message.id;
                                    j = 0;
                                } catch (Exception e) {
                                    e = e;
                                    sQLitePreparedStatement = null;
                                    z = true;
                                    sQLitePreparedStatement2 = null;
                                    try {
                                        qs7Var.p(e, z);
                                        sQLiteDatabase2 = qs7Var.b;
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
                                        sQLiteDatabase = qs7Var.b;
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
                                sQLiteCursor = sQLiteDatabase4.queryFinalized("SELECT uid, read_state, custom_params FROM messages_v2 WHERE mid = " + i9 + " AND uid = " + qh7.E0(message) + " LIMIT 1", new Object[0]);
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
                                qs7Var.p(e, true);
                                if (sQLiteCursor != null) {
                                }
                                nativeByteBuffer = null;
                                qs7Var.b.beginTransaction();
                                if (message.dialog_id == j) {
                                }
                                qs7.K(message);
                                qh7.E5(message);
                                qs7Var.z0(message.id, message);
                                NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(message.getObjectSize());
                                message.serializeToStream(nativeByteBuffer4);
                                long e5 = qs7Var.getUserConfig().e();
                                i2 = 0;
                                long j3 = j;
                                ArrayList arrayList4 = null;
                                for (int i11 = 2; i2 < i11; i11 = 2) {
                                }
                                z2 = z4;
                                if (i57.u(message)) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                nativeByteBuffer4.reuse();
                                qs7Var.b.commitTransaction();
                                if (z2) {
                                }
                                if (arrayList != null) {
                                }
                                sQLiteDatabase3 = qs7Var.b;
                                if (sQLiteDatabase3 == null) {
                                }
                                sQLiteDatabase3.commitTransaction();
                                return;
                            }
                            if (!sQLiteCursor.next()) {
                                sQLiteCursor.dispose();
                                sQLiteCursor.dispose();
                                sQLiteDatabase3 = qs7Var.b;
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
                                qs7Var.p(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                nativeByteBuffer = null;
                                qs7Var.b.beginTransaction();
                                if (message.dialog_id == j) {
                                }
                                qs7.K(message);
                                qh7.E5(message);
                                qs7Var.z0(message.id, message);
                                NativeByteBuffer nativeByteBuffer42 = new NativeByteBuffer(message.getObjectSize());
                                message.serializeToStream(nativeByteBuffer42);
                                long e52 = qs7Var.getUserConfig().e();
                                i2 = 0;
                                long j32 = j;
                                ArrayList arrayList42 = null;
                                while (i2 < i11) {
                                }
                                z2 = z4;
                                if (i57.u(message)) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                nativeByteBuffer42.reuse();
                                qs7Var.b.commitTransaction();
                                if (z2) {
                                }
                                if (arrayList != null) {
                                }
                                sQLiteDatabase3 = qs7Var.b;
                                if (sQLiteDatabase3 == null) {
                                }
                                sQLiteDatabase3.commitTransaction();
                                return;
                            }
                            qs7Var.b.beginTransaction();
                            if (message.dialog_id == j) {
                                qh7.E0(message);
                            }
                            qs7.K(message);
                            qh7.E5(message);
                            qs7Var.z0(message.id, message);
                            NativeByteBuffer nativeByteBuffer422 = new NativeByteBuffer(message.getObjectSize());
                            message.serializeToStream(nativeByteBuffer422);
                            long e522 = qs7Var.getUserConfig().e();
                            i2 = 0;
                            long j322 = j;
                            ArrayList arrayList422 = null;
                            while (i2 < i11) {
                                int i12 = i2 == r6 ? r6 : i10;
                                int i13 = i2;
                                long g2 = qh7.g2(qs7Var.currentAccount, message, qs7Var.Z(message.dialog_id));
                                long j4 = message.dialog_id;
                                if (i12 == 0) {
                                    z3 = z4;
                                    executeFast = qs7Var.b.executeFast("REPLACE INTO messages_v2 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?, ?)");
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
                                    executeFast = qs7Var.b.executeFast("REPLACE INTO messages_topics VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?)");
                                    if (j4 == e522) {
                                        try {
                                            if (qh7.X1(e522, message) != j322) {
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
                                            qs7Var.p(e, z);
                                            sQLiteDatabase2 = qs7Var.b;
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
                                            sQLiteDatabase = qs7Var.b;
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
                                    executeFast.bindInteger(i16, qs7.d0(message));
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
                            if (i57.u(message)) {
                                int i24 = 0;
                                int i25 = 2;
                                while (i24 < i25) {
                                    boolean z5 = i24 == 1;
                                    long g22 = qh7.g2(qs7Var.currentAccount, message, qs7Var.Z(message.dialog_id));
                                    if (z5 && g22 == j322) {
                                        i3 = 2;
                                    } else {
                                        SQLiteDatabase sQLiteDatabase5 = qs7Var.b;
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
                                            executeFast2.bindInteger(i4 + 1, i57.i0(message));
                                            executeFast2.bindByteBuffer(i4 + 2, nativeByteBuffer422);
                                            executeFast2.step();
                                            executeFast2.dispose();
                                        } catch (Exception e8) {
                                            e = e8;
                                            sQLitePreparedStatement2 = executeFast2;
                                            sQLitePreparedStatement = null;
                                            z = true;
                                            qs7Var.p(e, z);
                                            sQLiteDatabase2 = qs7Var.b;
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
                                            sQLiteDatabase = qs7Var.b;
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
                            qs7Var.b.commitTransaction();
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
                                qh7 qh7Var = new qh7(qs7Var.currentAccount, message, (AbstractMap) hashMap, (AbstractMap) hashMap2, true, true);
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(qh7Var);
                                cn.g3(new gn7(qs7Var, qh7Var, arrayList5, (byte) 10));
                            } else {
                                arrayList = arrayList422;
                            }
                            if (arrayList != null) {
                                cn.g3(new o71(qs7Var, arrayList, (byte) 14));
                            }
                            sQLiteDatabase3 = qs7Var.b;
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
                            qs7Var.p(e, z);
                            sQLiteDatabase2 = qs7Var.b;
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
                    wp0.d(z7, str2, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway, eVar.getParentActivity(), eVar.getResourceProvider());
                    return;
                } else {
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        wp0.e(z7, str2, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway, eVar.getParentActivity(), eVar.getResourceProvider());
                        return;
                    }
                    return;
                }
            case 4:
                p71 p71Var = (p71) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                boolean z8 = this.b;
                ArrayList arrayList9 = p71Var.b;
                arrayList9.clear();
                arrayList9.addAll(arrayList6);
                int i28 = p71Var.a;
                cq7.w1(i28).p4(arrayList7, true);
                cq7.w1(i28).i4(arrayList8, true);
                v28.f(i28).k(v28.H1, new Object[0]);
                p71Var.c = false;
                p71Var.e(false, z8);
                return;
            case 5:
                ((CameraController) this.c).lambda$recordVideo$12((CameraController.ICameraView) this.d, (File) this.e, this.b, (Runnable) this.f);
                return;
            case 6:
                nm1 nm1Var = (nm1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z9 = this.b;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    nm1Var.G(z9, twoStepVerificationActivity.l0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 7:
                wx1 wx1Var = (wx1) this.c;
                at1 at1Var = (at1) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                op1 op1Var = (op1) this.f;
                boolean z10 = this.b;
                at1Var.c(false);
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    wx1Var.getMessagesController().p4(tL_contacts_resolvedPeer.users, false);
                    wx1Var.getMessagesController().i4(tL_contacts_resolvedPeer.chats, false);
                    long n = im3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = wx1Var.getMessagesController().b2(Long.valueOf(n));
                    } else if (n < 0) {
                        obj = wx1Var.getMessagesController().O0(Long.valueOf(-n));
                    }
                }
                op1Var.a(obj, Boolean.valueOf(z10));
                return;
            case 8:
                a();
                return;
            case 9:
                boolean[] zArr = (boolean[]) this.c;
                ct3 ct3Var = (ct3) this.d;
                String str3 = (String) this.e;
                int[] iArr = (int[]) this.f;
                boolean z11 = this.b;
                dt3[] dt3VarArr = DictationAsr.a;
                if (zArr[0]) {
                    return;
                }
                ct3Var.a(str3, iArr, z11);
                return;
            case 10:
                r04 r04Var = (r04) this.c;
                boolean z12 = this.b;
                ad adVar = (ad) this.d;
                String str4 = (String) this.e;
                TextView textView = (TextView) this.f;
                ClipboardManager clipboardManager = (ClipboardManager) r04Var.getContext().getSystemService("clipboard");
                r6 = (z12 && (TextUtils.isEmpty(adVar.getText()) || TextUtils.equals(adVar.getText().toString(), str4)) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? 1 : 0;
                k09.u(textView.animate().alpha(r6 != 0 ? 1.0f : 0.0f).scaleX(r6 != 0 ? 1.0f : 0.7f).scaleY(r6 == 0 ? 0.7f : 1.0f), k93.h, 300L);
                return;
            case 11:
                i34 i34Var = (i34) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                boolean z13 = this.b;
                TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = (TLMethod_messages_getInlineBotResults) this.e;
                String str5 = (String) this.f;
                k34 k34Var = i34Var.s;
                ArrayList arrayList10 = k34Var.n;
                if (i34Var.r) {
                    if (!(tLObject3 instanceof TLRPC.messages_BotResults)) {
                        b44 b44Var = k34Var.r;
                        int i29 = b44.B1;
                        i34Var.d = ConnectionsManager.getInstance(b44Var.a).sendRequest(tLMethod_messages_getInlineBotResults, new am1(i34Var, str5, z13, b));
                        return;
                    }
                    TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                    i34Var.h = messages_botresults.next_offset;
                    if (z13) {
                        arrayList10.clear();
                    }
                    arrayList10.size();
                    arrayList10.addAll(messages_botresults.results);
                    i34Var.f();
                    k34Var.d.c(false);
                    i34Var.r = false;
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
                nz9.f((e) this.e, (Context) this.c, (z6c) this.d, (xy9) this.f, this.b);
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
                rsc rscVar = (rsc) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                boolean z14 = this.b;
                cxc cxcVar = (cxc) this.f;
                ArrayList arrayList12 = rscVar.b;
                HashSet hashSet = new HashSet();
                ArrayList arrayList13 = new ArrayList();
                for (int i30 = 0; i30 < zArr2.length; i30++) {
                    if (zArr2[i30]) {
                        qsc qscVar = (qsc) arrayList11.get(i30);
                        arrayList13.add(qscVar);
                        hashSet.add(Long.valueOf(qscVar.b));
                    }
                }
                if (!z14) {
                    int i31 = 0;
                    while (i31 < arrayList12.size()) {
                        if (hashSet.contains(Long.valueOf(((qsc) arrayList12.get(i31)).b))) {
                            arrayList12.remove(i31);
                            i31--;
                        }
                        i31++;
                    }
                    if (!hashSet.isEmpty()) {
                        rscVar.d();
                        v28.f(rscVar.a).k(203, new Object[0]);
                        rscVar.e();
                    }
                }
                cxcVar.a(arrayList13);
                return;
        }
    }

    public /* synthetic */ bo7(k3b k3bVar, boolean z, TLObject tLObject, TLRPC.TL_error tL_error, f3b f3bVar) {
        this.a = (byte) 21;
        this.c = k3bVar;
        this.b = z;
        this.e = tLObject;
        this.d = tL_error;
        this.f = f3bVar;
    }

    public /* synthetic */ bo7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public /* synthetic */ bo7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public /* synthetic */ bo7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ bo7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ bo7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public /* synthetic */ bo7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
