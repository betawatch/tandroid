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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class q40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ q40(Object obj, long j, long j2, Object obj2, byte b) {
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
        jfb jfbVar;
        uo3 uo3Var;
        int i4;
        boolean z7;
        int i5 = 3;
        int i6 = 2;
        int i7 = 0;
        int i8 = 1;
        switch (this.a) {
            case 0:
                fj2 fj2Var = (fj2) this.d;
                String str = (String) this.e;
                long j2 = this.b;
                long j3 = this.c;
                r40 r40Var = (r40) fj2Var.c;
                String str2 = dkc.a;
                ic3 ic3Var = ((s84) r40Var).a.s;
                ik U = ic3Var.U();
                ic3Var.V(U, 1008, new iw2(U, str, j3, j2));
                return;
            case 1:
                ((je2) this.d).e(this.b, this.c, (HashSet) this.e);
                return;
            case 2:
                xl3 xl3Var = (xl3) this.d;
                long j4 = this.b;
                long j5 = this.c;
                l7c l7cVar = (l7c) this.e;
                if (xl3Var.E2 == null) {
                    xl3Var.finishFragment();
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(fk7.a(j4, j5));
                xl3Var.E2.s(xl3Var, arrayList2, null, false, xl3Var.L2, xl3Var.M2, xl3Var.N2, l7cVar);
                if (xl3Var.k2) {
                    xl3Var.E2 = null;
                    return;
                }
                return;
            case 3:
                ug4 ug4Var = (ug4) this.d;
                Float f = (Float) this.e;
                long j6 = this.b;
                long j7 = this.c;
                boolean[] zArr = ug4Var.R;
                if (f != null && ug4Var.G != 0 && j6 == 0) {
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
                                ug4Var.G = (long) (j7 / f.floatValue());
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
                if (ug4Var.G == 0 || j6 == 0) {
                    j = 0;
                } else {
                    ug4Var.G = 0L;
                    ug4Var.t = j6;
                    ug4Var.a();
                    if (!ug4Var.P && ug4Var.J) {
                        ug4Var.f();
                    }
                    j = 0;
                }
                if (j6 <= j) {
                    j6 = j7;
                }
                ug4Var.O = j6;
                if (ug4Var.K < ug4Var.e) {
                    ug4Var.d();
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
                gw1 gw1Var = (gw1) this.e;
                String str3 = LaunchActivity.C1;
                TLRPC.TL_forumTopic f2 = qh7.s1(launchActivity.P).j4.f(j8, j9);
                StringBuilder o = er8.o(j8, "LaunchActivity openForum after load ", " ");
                o.append(j9);
                o.append(" TL_forumTopic ");
                o.append(f2);
                if4.b(o.toString());
                if (launchActivity.p0 != null) {
                    vr4.a(gw1Var, fk7.a(-j8, j9));
                    ((ActionBarLayout) launchActivity.N()).S(gw1Var);
                    return;
                }
                return;
            case 6:
                ((fe6) this.d).m(this.b, (TLRPC.TL_textWithEntities) this.e, this.c);
                return;
            case 7:
                yw6 yw6Var = (yw6) this.d;
                long j10 = this.b;
                long j11 = this.c;
                TLRPC.Message message = (TLRPC.Message) this.e;
                qm6 qm6Var = yw6Var.v1;
                qm6 qm6Var2 = (qm6) yw6Var.u1.f(j10);
                TLRPC.DraftMessage draftMessage = qm6Var2 != null ? (TLRPC.DraftMessage) qm6Var2.f(j11) : null;
                if (draftMessage == null || (inputReplyTo = draftMessage.reply_to) == null || inputReplyTo.reply_to_msg_id != message.id) {
                    return;
                }
                qm6 qm6Var3 = (qm6) qm6Var.f(j10);
                qm6 qm6Var4 = qm6Var3;
                if (qm6Var3 == null) {
                    qm6 qm6Var5 = new qm6();
                    qm6Var.k(j10, qm6Var5);
                    qm6Var4 = qm6Var5;
                }
                qm6Var4.k(j11, message);
                SerializedData serializedData = new SerializedData(message.getObjectSize());
                message.serializeToStream(serializedData);
                SharedPreferences.Editor edit = yw6Var.w1.edit();
                if (j11 == 0) {
                    sb = ez6.n(j10, "r_");
                } else {
                    StringBuilder o2 = er8.o(j10, "rt_", "_");
                    o2.append(j11);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                yw6Var.getNotificationCenter().k(88, Long.valueOf(j10));
                serializedData.cleanup();
                return;
            case 8:
                ((yw6) this.d).S0(this.b, this.c, (ArrayList) this.e, false);
                return;
            case 9:
                ((gk7) this.d).getMessagesController().Y(null, null, null, this.b, true, 1, false, this.c, (TLRPC.TL_messages_deleteScheduledMessages) this.e, 0);
                return;
            case 10:
                ((gk7) this.d).getMessagesController().s3(this.b, (TLRPC.InputPeer) this.e, this.c);
                return;
            case 11:
                gk7 gk7Var = (gk7) this.d;
                long j12 = this.b;
                long j13 = this.c;
                jo1 jo1Var = (jo1) this.e;
                SQLiteCursor sQLiteCursor2 = (j12 > 0L ? 1 : (j12 == 0L ? 0 : -1));
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = gk7Var.b;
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
                            ul.e3(new ej7((Object) jo1Var, intValue, (byte) 1));
                        } catch (Exception e) {
                            e = e;
                            gk7Var.p(e, true);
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
                lw7 lw7Var = (lw7) this.d;
                long j14 = this.b;
                long j15 = this.c;
                TLRPC.PeerNotifySettings peerNotifySettings = (TLRPC.PeerNotifySettings) this.e;
                String p = xv7.p(j14, j15, true);
                int i9 = lw7Var.a;
                qh7 s1 = qh7.s1(i9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i9);
                gk7 a0 = gk7.a0(i9);
                xv7 n = xv7.n(i9);
                int g = ez6.g("notify2_", p, lw7Var.b(), -1);
                int g2 = ez6.g("notifyuntil_", p, lw7Var.b(), 0);
                SharedPreferences.Editor edit2 = lw7Var.b().edit();
                if ((peerNotifySettings.flags & 2) != 0) {
                    edit2.putBoolean(f10.i("silent_", p), peerNotifySettings.silent);
                } else {
                    edit2.remove("silent_" + p);
                }
                if ((peerNotifySettings.flags & 64) != 0) {
                    edit2.putBoolean(f10.i("stories_", p), !peerNotifySettings.stories_muted);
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
                        lw7Var.a(peerNotifySettings.android_sound, edit2, j14, j15, 0);
                        edit2.apply();
                        if (z5) {
                            return;
                        }
                        ul.e3(new ub7(lw7Var, (byte) 21));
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
                lw7Var.a(peerNotifySettings.android_sound, edit2, j14, j15, 0);
                edit2.apply();
                if (z5) {
                }
                break;
            case 13:
                jw9 jw9Var = (jw9) this.d;
                fw9 fw9Var = (fw9) this.e;
                long j16 = this.b;
                long j17 = this.c;
                synchronized (jw9Var.g) {
                    if (fw9Var.d || fw9Var.e) {
                        return;
                    }
                    ((zrb) jw9Var.e).a(fw9Var.a, fw9Var.b, j16, j17);
                    return;
                }
            case 14:
                Object obj = null;
                z4a z4aVar = (z4a) this.d;
                long j18 = this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.e;
                long j19 = this.c;
                try {
                    if (encryptedChat.admin_id == z4aVar.getUserConfig().e() && (j18 & 1) == 0) {
                        j18++;
                    }
                    if (j18 <= j19) {
                        int i10 = (int) j18;
                        int i11 = (int) j19;
                        SQLiteDatabase sQLiteDatabase2 = z4aVar.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid FROM requested_holes WHERE uid = " + encryptedChat.id + " AND ((seq_out_start >= " + i10 + " AND " + i10 + " <= seq_out_end) OR (seq_out_start >= " + i11 + " AND " + i11 + " <= seq_out_end))", new Object[0]);
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (next) {
                            return;
                        }
                        long E = ai3.E(encryptedChat.id);
                        SparseArray sparseArray2 = new SparseArray();
                        ArrayList arrayList3 = new ArrayList();
                        while (j18 <= j19) {
                            sparseArray2.put((int) j18, obj);
                            j18 += 2;
                            obj = null;
                        }
                        SQLiteDatabase sQLiteDatabase3 = z4aVar.getMessagesStorage().b;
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
                                TLdeserialize.readAttachPath(byteBufferValue, z4aVar.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.random_id = j20;
                                TLdeserialize.dialog_id = E;
                                TLdeserialize.seq_in = intValue2;
                                TLdeserialize.seq_out = intValue3;
                                TLdeserialize.ttl = queryFinalized3.intValue(4);
                                c = TLdeserialize;
                                z4aVar = z4aVar;
                                arrayList = arrayList3;
                                sparseArray = sparseArray3;
                            } else {
                                sparseArray = sparseArray3;
                                arrayList = arrayList3;
                                c = z4aVar.c(intValue4, intValue3, intValue2, j20, encryptedChat);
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
                                arrayList4.add(z4aVar.c(z4aVar.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), encryptedChat));
                            }
                            z4aVar.getUserConfig().u(false);
                        }
                        Collections.sort(arrayList4, new ir7((byte) 22));
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(encryptedChat);
                        ul.e3(new x4a(z4aVar, arrayList4, (byte) 0));
                        vea sendMessagesHelper = z4aVar.getSendMessagesHelper();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sendMessagesHelper.getClass();
                        ul.e3(new ge7((Object) sendMessagesHelper, (Object) arrayList6, (Object) arrayList7, (Object) arrayList5, (Object) arrayList4, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = z4aVar.getMessagesStorage().b;
                        Locale locale5 = Locale.US;
                        sQLiteDatabase4.executeFast("REPLACE INTO requested_holes VALUES(" + encryptedChat.id + ", " + i10 + ", " + i11 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    if4.g(e3, true);
                    return;
                }
            case 15:
                m2b m2bVar = (m2b) this.d;
                q6b q6bVar = new q6b(m2bVar.getContext(), m2bVar.H0, this.b, 11, null, new b89((Object) m2bVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 5), 0L);
                q6bVar.setOnDismissListener(new h0b(m2bVar, (byte) 1));
                q6bVar.show();
                return;
            case 16:
                jfb jfbVar2 = (jfb) this.d;
                long j21 = this.b;
                long j22 = this.c;
                hfb hfbVar = (hfb) this.e;
                try {
                    long[] jArr = {j21};
                    long[] jArr2 = jfb.y;
                    int i13 = 0;
                    uo3 uo3Var2 = null;
                    while (true) {
                        if (i13 < i6) {
                            try {
                                long j23 = jArr2[i13];
                                int i14 = (j22 <= j21 || j22 > (j21 + j23) + 500) ? i7 : i8;
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                long[] jArr3 = jArr;
                                float[] b = jfb.b(hfbVar, j21, i14 != 0 ? j22 : j21 + j23, jArr3, jfbVar2);
                                hfb hfbVar2 = hfbVar;
                                jfbVar = jfbVar2;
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
                                            uo3Var = uo3Var2;
                                            if4.e("Dictation: captions: can't hear the video", th);
                                            ul.e3(new geb(jfbVar, uo3Var, (byte) 8));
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
                                if4.b(sb2.toString());
                                if (b != null && !jfbVar.h) {
                                    so3[] so3VarArr = DictationAsr.a;
                                    Context context = a.b;
                                    ExecutorService executorService = DictationLid.a;
                                    so3[] W = DictationAsr.W();
                                    int length = W.length;
                                    int i16 = i4;
                                    while (true) {
                                        if (i16 < length) {
                                            so3 so3Var = W[i16];
                                            if (DictationAsr.B(so3Var) && DictationAsr.I(so3Var)) {
                                                z7 = 1;
                                            } else {
                                                i16++;
                                            }
                                        } else {
                                            z7 = i4;
                                        }
                                    }
                                    DictationLid.a(context, z7, true);
                                    uo3 h0 = DictationAsr.h0(null);
                                    if (h0 == null || b.length == 0 || (uo3Var2 = DictationAsr.s(b, h0)) == h0) {
                                        uo3Var2 = null;
                                    }
                                    if (uo3Var2 == null && i14 == 0 && b.length / 16 >= j23 - 2000) {
                                        i13++;
                                        jfbVar2 = jfbVar;
                                        hfbVar = hfbVar2;
                                        jArr = jArr3;
                                        i7 = i4;
                                        i6 = 2;
                                        i8 = 1;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                jfbVar = jfbVar2;
                            }
                        } else {
                            jfbVar = jfbVar2;
                        }
                    }
                    uo3Var = uo3Var2;
                    try {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Dictation: captions: ");
                        sb3.append(uo3Var != null ? "can be made, " + uo3Var : "can't be made (no speech in a language with a model)");
                        if4.b(sb3.toString());
                    } catch (Throwable th5) {
                        th = th5;
                        if4.e("Dictation: captions: can't hear the video", th);
                        ul.e3(new geb(jfbVar, uo3Var, (byte) 8));
                        return;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    jfbVar = jfbVar2;
                    uo3Var = null;
                }
                ul.e3(new geb(jfbVar, uo3Var, (byte) 8));
                return;
            default:
                bec becVar = (bec) this.d;
                String str4 = (String) this.e;
                long j24 = this.b;
                long j25 = this.c;
                tnc tncVar = (tnc) becVar.c;
                String str5 = dkc.a;
                ic3 ic3Var2 = ((s84) tncVar).a.s;
                ik U2 = ic3Var2.U();
                ic3Var2.V(U2, 1016, new ec3(U2, str4, j25, j24));
                return;
        }
    }

    public /* synthetic */ q40(Object obj, long j, TLObject tLObject, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = tLObject;
        this.c = j2;
    }

    public /* synthetic */ q40(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = j2;
    }
}
