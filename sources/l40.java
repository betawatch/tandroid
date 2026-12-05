// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class l40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ l40(Object obj, long j, long j2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:188:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x07a6  */
    /* JADX WARN: Type inference failed for: r9v7, types: [int] */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        TLRPC.InputReplyTo inputReplyTo;
        String sb;
        SQLiteCursor sQLiteCursor;
        int i;
        SQLiteCursor queryFinalized;
        boolean z4;
        boolean z5;
        int i2;
        boolean z6;
        int i3;
        SparseArray sparseArray;
        ArrayList arrayList;
        TLRPC.TL_messageService c;
        afb afbVar;
        oo3 oo3Var;
        int i4;
        boolean z7;
        int i5 = 3;
        int i6 = 2;
        int i7 = 0;
        int i8 = 1;
        switch (this.a) {
            case 0:
                aj2 aj2Var = (aj2) this.d;
                String str = (String) this.e;
                long j2 = this.b;
                long j3 = this.c;
                m40 m40Var = (m40) aj2Var.c;
                String str2 = wjc.a;
                dc3 dc3Var = ((o84) m40Var).a.s;
                ck U = dc3Var.U();
                dc3Var.V(U, 1008, new dw2(U, str, j3, j2));
                return;
            case 1:
                ((ee2) this.d).e(this.b, this.c, (HashSet) this.e);
                return;
            case 2:
                rl3 rl3Var = (rl3) this.d;
                long j4 = this.b;
                long j5 = this.c;
                f7c f7cVar = (f7c) this.e;
                if (rl3Var.E2 == null) {
                    rl3Var.finishFragment();
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(zj7.a(j4, j5));
                rl3Var.E2.r(rl3Var, arrayList2, null, false, rl3Var.L2, rl3Var.M2, rl3Var.N2, f7cVar);
                if (rl3Var.k2) {
                    rl3Var.E2 = null;
                    return;
                }
                return;
            case 3:
                qg4 qg4Var = (qg4) this.d;
                Float f = (Float) this.e;
                long j6 = this.b;
                long j7 = this.c;
                boolean[] zArr = qg4Var.R;
                if (f != null && qg4Var.G != 0 && j6 == 0) {
                    if (f.floatValue() > 0.75f) {
                        z = true;
                        z = true;
                        if (!zArr[0]) {
                            zArr[0] = true;
                            z2 = true;
                            if (f.floatValue() > 0.95f || zArr[z ? 1 : 0]) {
                                z3 = z2;
                            } else {
                                zArr[z ? 1 : 0] = z;
                                z3 = z ? 1 : 0;
                            }
                            if (z3) {
                                qg4Var.G = (long) (j7 / f.floatValue());
                            }
                        }
                    } else {
                        z = true;
                    }
                    z2 = false;
                    if (f.floatValue() > 0.95f) {
                    }
                    z3 = z2;
                    if (z3) {
                    }
                }
                if (qg4Var.G == 0 || j6 == 0) {
                    j = 0;
                } else {
                    qg4Var.G = 0L;
                    qg4Var.t = j6;
                    qg4Var.a();
                    if (!qg4Var.P && qg4Var.J) {
                        qg4Var.f();
                    }
                    j = 0;
                }
                if (j6 <= j) {
                    j6 = j7;
                }
                qg4Var.O = j6;
                if (qg4Var.K < qg4Var.e) {
                    qg4Var.d();
                    return;
                }
                return;
            case 4:
                ((GroupCallMessagesController) this.d).lambda$processUpdate$3(this.b, this.c, (byte[]) this.e);
                return;
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) this.d;
                long j8 = this.b;
                long j9 = this.c;
                bw1 bw1Var = (bw1) this.e;
                String str3 = LaunchActivity.C1;
                TLRPC.TL_forumTopic f2 = kh7.s1(launchActivity.P).j4.f(j8, j9);
                StringBuilder o = xq8.o(j8, "LaunchActivity openForum after load ", " ");
                o.append(j9);
                o.append(" TL_forumTopic ");
                o.append(f2);
                ef4.b(o.toString());
                if (launchActivity.p0 != null) {
                    tr4.a(bw1Var, zj7.a(-j8, j9));
                    ((ActionBarLayout) launchActivity.N()).S(bw1Var);
                    return;
                }
                return;
            case 6:
                ((ae6) this.d).m(this.b, (TLRPC.TL_textWithEntities) this.e, this.c);
                return;
            case 7:
                sw6 sw6Var = (sw6) this.d;
                long j10 = this.b;
                long j11 = this.c;
                TLRPC.Message message = (TLRPC.Message) this.e;
                lm6 lm6Var = sw6Var.v1;
                lm6 lm6Var2 = (lm6) sw6Var.u1.f(j10);
                TLRPC.DraftMessage draftMessage = lm6Var2 != null ? (TLRPC.DraftMessage) lm6Var2.f(j11) : null;
                if (draftMessage == null || (inputReplyTo = draftMessage.reply_to) == null || inputReplyTo.reply_to_msg_id != message.id) {
                    return;
                }
                lm6 lm6Var3 = (lm6) lm6Var.f(j10);
                lm6 lm6Var4 = lm6Var3;
                if (lm6Var3 == null) {
                    lm6 lm6Var5 = new lm6();
                    lm6Var.k(j10, lm6Var5);
                    lm6Var4 = lm6Var5;
                }
                lm6Var4.k(j11, message);
                SerializedData serializedData = new SerializedData(message.getObjectSize());
                message.serializeToStream(serializedData);
                SharedPreferences.Editor edit = sw6Var.w1.edit();
                if (j11 == 0) {
                    sb = wx6.n(j10, "r_");
                } else {
                    StringBuilder o2 = xq8.o(j10, "rt_", "_");
                    o2.append(j11);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                sw6Var.getNotificationCenter().k(88, Long.valueOf(j10));
                serializedData.cleanup();
                return;
            case 8:
                ((sw6) this.d).S0(this.b, this.c, (ArrayList) this.e, false);
                return;
            case 9:
                ((ak7) this.d).getMessagesController().Y(null, null, null, this.b, true, 1, false, this.c, (TLRPC.TL_messages_deleteScheduledMessages) this.e, 0);
                return;
            case 10:
                ((ak7) this.d).getMessagesController().s3(this.b, (TLRPC.InputPeer) this.e, this.c);
                return;
            case 11:
                ak7 ak7Var = (ak7) this.d;
                long j12 = this.b;
                long j13 = this.c;
                do1 do1Var = (do1) this.e;
                SQLiteCursor sQLiteCursor2 = (j12 > 0L ? 1 : (j12 == 0L ? 0 : -1));
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = ak7Var.b;
                        if (sQLiteCursor2 != 0) {
                            Locale locale = Locale.US;
                            queryFinalized = sQLiteDatabase.queryFinalized("SELECT MIN(+mid) FROM messages_topics WHERE uid = " + j13 + " AND topic_id = " + j12 + " AND mention = 1 AND read_state IN(0, 1)", new Object[0]);
                            i = 0;
                        } else {
                            Locale locale2 = Locale.US;
                            i = 0;
                            queryFinalized = sQLiteDatabase.queryFinalized("SELECT MIN(+mid) FROM messages_v2 WHERE uid = " + j13 + " AND mention = 1 AND read_state IN(0, 1)", new Object[0]);
                        }
                        sQLiteCursor = queryFinalized;
                        try {
                            int intValue = sQLiteCursor.next() ? sQLiteCursor.intValue(i) : 0;
                            sQLiteCursor.dispose();
                            pl.e3(new yi7((Object) do1Var, intValue, (byte) 1));
                        } catch (Exception e) {
                            e = e;
                            ak7Var.p(e, true);
                            if (sQLiteCursor == null) {
                                return;
                            }
                            sQLiteCursor.dispose();
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (sQLiteCursor2 != 0) {
                            sQLiteCursor2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sQLiteCursor = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteCursor2 = 0;
                    if (sQLiteCursor2 != 0) {
                    }
                    throw th;
                }
                sQLiteCursor.dispose();
                return;
            case 12:
                ew7 ew7Var = (ew7) this.d;
                long j14 = this.b;
                long j15 = this.c;
                TLRPC.PeerNotifySettings peerNotifySettings = (TLRPC.PeerNotifySettings) this.e;
                String p = qv7.p(j14, j15, true);
                int i9 = ew7Var.a;
                kh7 s1 = kh7.s1(i9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i9);
                ak7 a0 = ak7.a0(i9);
                qv7 n = qv7.n(i9);
                int g = wx6.g("notify2_", p, ew7Var.b(), -1);
                int g2 = wx6.g("notifyuntil_", p, ew7Var.b(), 0);
                SharedPreferences.Editor edit2 = ew7Var.b().edit();
                if ((peerNotifySettings.flags & 2) != 0) {
                    edit2.putBoolean(a10.i("silent_", p), peerNotifySettings.silent);
                } else {
                    edit2.remove("silent_" + p);
                }
                if ((peerNotifySettings.flags & 64) != 0) {
                    edit2.putBoolean(a10.i("stories_", p), !peerNotifySettings.stories_muted);
                } else {
                    edit2.remove("stories_" + p);
                }
                TLRPC.Dialog dialog = j15 == 0 ? (TLRPC.Dialog) s1.T.f(j14) : null;
                if (dialog != null) {
                    dialog.notify_settings = peerNotifySettings;
                }
                if ((peerNotifySettings.flags & 4) == 0) {
                    if (g != -1) {
                        if (dialog != null) {
                            dialog.notify_settings.mute_until = 0;
                        }
                        edit2.remove("notify2_" + p);
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (j15 == 0) {
                        a0.H1(j14, 0L);
                    }
                } else {
                    if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime()) {
                        if (peerNotifySettings.mute_until <= connectionsManager.getCurrentTime() + 31536000) {
                            if (g == 3 && g2 == peerNotifySettings.mute_until) {
                                z6 = false;
                            } else {
                                edit2.putInt("notify2_" + p, 3);
                                edit2.putInt("notifyuntil_" + p, peerNotifySettings.mute_until);
                                if (dialog != null) {
                                    dialog.notify_settings.mute_until = 0;
                                }
                                z6 = true;
                            }
                            z5 = z6;
                            i3 = peerNotifySettings.mute_until;
                        } else if (g != 2) {
                            edit2.putInt("notify2_" + p, 2);
                            if (dialog != null) {
                                dialog.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                            i3 = 0;
                            z5 = true;
                        } else {
                            i3 = 0;
                            z5 = false;
                        }
                        if (j15 == 0) {
                            a0.H1(j14, (i3 << 32) | 1);
                            n.N(j14);
                        }
                        ew7Var.a(peerNotifySettings.android_sound, edit2, j14, j15, 0);
                        edit2.apply();
                        if (z5) {
                            return;
                        }
                        pl.e3(new ob7(ew7Var, (byte) 20));
                        return;
                    }
                    if (g == 0 || g == 1) {
                        z4 = false;
                    } else {
                        if (dialog != null) {
                            TLRPC.PeerNotifySettings peerNotifySettings2 = dialog.notify_settings;
                            i2 = 0;
                            peerNotifySettings2.mute_until = 0;
                        } else {
                            i2 = 0;
                        }
                        edit2.putInt("notify2_" + p, i2);
                        z4 = true;
                    }
                    if (j15 == 0) {
                        a0.H1(j14, 0L);
                    }
                }
                z5 = z4;
                ew7Var.a(peerNotifySettings.android_sound, edit2, j14, j15, 0);
                edit2.apply();
                if (z5) {
                }
                break;
            case 13:
                yv9 yv9Var = (yv9) this.d;
                uv9 uv9Var = (uv9) this.e;
                long j16 = this.b;
                long j17 = this.c;
                synchronized (yv9Var.g) {
                    if (uv9Var.d || uv9Var.e) {
                        return;
                    }
                    ((srb) yv9Var.e).a(uv9Var.a, uv9Var.b, j16, j17);
                    return;
                }
            case 14:
                Object obj = null;
                p4a p4aVar = (p4a) this.d;
                long j18 = this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.e;
                long j19 = this.c;
                try {
                    if (encryptedChat.admin_id == p4aVar.getUserConfig().e() && (j18 & 1) == 0) {
                        j18++;
                    }
                    if (j18 <= j19) {
                        int i10 = (int) j18;
                        int i11 = (int) j19;
                        SQLiteDatabase sQLiteDatabase2 = p4aVar.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid FROM requested_holes WHERE uid = " + encryptedChat.id + " AND ((seq_out_start >= " + i10 + " AND " + i10 + " <= seq_out_end) OR (seq_out_start >= " + i11 + " AND " + i11 + " <= seq_out_end))", new Object[0]);
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (next) {
                            return;
                        }
                        long E = uh3.E(encryptedChat.id);
                        SparseArray sparseArray2 = new SparseArray();
                        ArrayList arrayList3 = new ArrayList();
                        while (j18 <= j19) {
                            sparseArray2.put((int) j18, obj);
                            j18 += 2;
                            obj = null;
                        }
                        SQLiteDatabase sQLiteDatabase3 = p4aVar.getMessagesStorage().b;
                        Locale locale4 = Locale.US;
                        SQLiteCursor queryFinalized3 = sQLiteDatabase3.queryFinalized("SELECT m.data, r.random_id, s.seq_in, s.seq_out, m.ttl, s.mid FROM messages_seq as s LEFT JOIN randoms_v2 as r ON r.mid = s.mid LEFT JOIN messages_v2 as m ON m.mid = s.mid WHERE m.uid = " + E + " AND m.out = 1 AND s.seq_out >= " + i10 + " AND s.seq_out <= " + i11 + " ORDER BY seq_out ASC", new Object[0]);
                        while (queryFinalized3.next()) {
                            long longValue = queryFinalized3.longValue(1);
                            if (longValue == 0) {
                                longValue = Utilities.b.nextLong();
                            }
                            long j20 = longValue;
                            SparseArray sparseArray3 = sparseArray2;
                            int intValue2 = queryFinalized3.intValue(2);
                            int intValue3 = queryFinalized3.intValue(i5);
                            int intValue4 = queryFinalized3.intValue(5);
                            NativeByteBuffer byteBufferValue = queryFinalized3.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                TLdeserialize.readAttachPath(byteBufferValue, p4aVar.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.random_id = j20;
                                TLdeserialize.dialog_id = E;
                                TLdeserialize.seq_in = intValue2;
                                TLdeserialize.seq_out = intValue3;
                                TLdeserialize.ttl = queryFinalized3.intValue(4);
                                c = TLdeserialize;
                                p4aVar = p4aVar;
                                arrayList = arrayList3;
                                sparseArray = sparseArray3;
                            } else {
                                sparseArray = sparseArray3;
                                arrayList = arrayList3;
                                c = p4aVar.c(intValue4, intValue3, intValue2, j20, encryptedChat);
                            }
                            arrayList.add(c);
                            sparseArray.remove(intValue3);
                            sparseArray2 = sparseArray;
                            arrayList3 = arrayList;
                            i5 = 3;
                        }
                        SparseArray sparseArray4 = sparseArray2;
                        ArrayList arrayList4 = arrayList3;
                        queryFinalized3.dispose();
                        if (sparseArray4.size() != 0) {
                            for (int i12 = 0; i12 < sparseArray4.size(); i12++) {
                                int keyAt = sparseArray4.keyAt(i12);
                                arrayList4.add(p4aVar.c(p4aVar.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), encryptedChat));
                            }
                            p4aVar.getUserConfig().u(false);
                        }
                        Collections.sort(arrayList4, new cr7((byte) 21));
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(encryptedChat);
                        pl.e3(new n4a(p4aVar, arrayList4, (byte) 0));
                        kea sendMessagesHelper = p4aVar.getSendMessagesHelper();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sendMessagesHelper.getClass();
                        pl.e3(new nd7((Object) sendMessagesHelper, (Object) arrayList6, (Object) arrayList7, (Object) arrayList5, (Object) arrayList4, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = p4aVar.getMessagesStorage().b;
                        Locale locale5 = Locale.US;
                        sQLiteDatabase4.executeFast("REPLACE INTO requested_holes VALUES(" + encryptedChat.id + ", " + i10 + ", " + i11 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    ef4.g(e3, true);
                    return;
                }
            case 15:
                d2b d2bVar = (d2b) this.d;
                h6b h6bVar = new h6b(d2bVar.getContext(), d2bVar.H0, this.b, 11, null, new s79((Object) d2bVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 5), 0L);
                h6bVar.setOnDismissListener(new yza(d2bVar, (byte) 1));
                h6bVar.show();
                return;
            case 16:
                afb afbVar2 = (afb) this.d;
                long j21 = this.b;
                long j22 = this.c;
                yeb yebVar = (yeb) this.e;
                try {
                    long[] jArr = {j21};
                    long[] jArr2 = afb.y;
                    int i13 = 0;
                    oo3 oo3Var2 = null;
                    while (true) {
                        if (i13 < i6) {
                            try {
                                long j23 = jArr2[i13];
                                int i14 = (j22 <= j21 || j22 > (j21 + j23) + 500) ? i7 : i8;
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                long[] jArr3 = jArr;
                                float[] b = afb.b(yebVar, j21, i14 != 0 ? j22 : j21 + j23, jArr3, afbVar2);
                                yeb yebVar2 = yebVar;
                                afbVar = afbVar2;
                                int i15 = i7;
                                float f3 = 0.0f;
                                while (true) {
                                    if (b != null) {
                                        i4 = i7;
                                        try {
                                            if (i15 < b.length) {
                                                f3 = Math.max(f3, Math.abs(b[i15]));
                                                i15 += 7;
                                                i7 = i4;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            oo3Var = oo3Var2;
                                            ef4.e("Dictation: captions: can't hear the video", th);
                                            pl.e3(new xdb(afbVar, oo3Var, (byte) 8));
                                            return;
                                        }
                                    } else {
                                        i4 = i7;
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Dictation: captions: ");
                                sb2.append(b == null ? "no audio" : (b.length / 16) + " ms of audio (peak " + Math.round(f3 * 100.0f) + "%)");
                                sb2.append(" from ");
                                sb2.append(j21);
                                sb2.append(" ms, decoded in ");
                                sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                sb2.append(" ms");
                                ef4.b(sb2.toString());
                                if (b != null && !afbVar.h) {
                                    mo3[] mo3VarArr = DictationAsr.a;
                                    Context context = a.b;
                                    ExecutorService executorService = DictationLid.a;
                                    mo3[] W = DictationAsr.W();
                                    int length = W.length;
                                    int i16 = i4;
                                    while (true) {
                                        if (i16 < length) {
                                            mo3 mo3Var = W[i16];
                                            if (DictationAsr.B(mo3Var) && DictationAsr.I(mo3Var)) {
                                                z7 = 1;
                                            } else {
                                                i16++;
                                            }
                                        } else {
                                            z7 = i4;
                                        }
                                    }
                                    DictationLid.a(context, z7, true);
                                    oo3 h0 = DictationAsr.h0(null);
                                    if (h0 == null || b.length == 0 || (oo3Var2 = DictationAsr.s(b, h0)) == h0) {
                                        oo3Var2 = null;
                                    }
                                    if (oo3Var2 == null && i14 == 0 && b.length / 16 >= j23 - 2000) {
                                        i13++;
                                        afbVar2 = afbVar;
                                        yebVar = yebVar2;
                                        jArr = jArr3;
                                        i7 = i4;
                                        i6 = 2;
                                        i8 = 1;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                afbVar = afbVar2;
                            }
                        } else {
                            afbVar = afbVar2;
                        }
                    }
                    oo3Var = oo3Var2;
                    try {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Dictation: captions: ");
                        sb3.append(oo3Var != null ? "can be made, " + oo3Var : "can't be made (no speech in a language with a model)");
                        ef4.b(sb3.toString());
                    } catch (Throwable th5) {
                        th = th5;
                        ef4.e("Dictation: captions: can't hear the video", th);
                        pl.e3(new xdb(afbVar, oo3Var, (byte) 8));
                        return;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    afbVar = afbVar2;
                    oo3Var = null;
                }
                pl.e3(new xdb(afbVar, oo3Var, (byte) 8));
                return;
            default:
                dkb dkbVar = (dkb) this.d;
                String str4 = (String) this.e;
                long j24 = this.b;
                long j25 = this.c;
                mnc mncVar = (mnc) dkbVar.c;
                String str5 = wjc.a;
                dc3 dc3Var2 = ((o84) mncVar).a.s;
                ck U2 = dc3Var2.U();
                dc3Var2.V(U2, 1016, new zb3(U2, str4, j25, j24));
                return;
        }
    }

    public /* synthetic */ l40(Object obj, long j, TLObject tLObject, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = tLObject;
        this.c = j2;
    }

    public /* synthetic */ l40(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = j2;
    }
}
