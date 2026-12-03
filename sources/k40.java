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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class k40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ k40(Object obj, long j, long j2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x07d0  */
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
        boolean z4;
        int i;
        SQLiteCursor queryFinalized;
        boolean z5;
        boolean z6;
        int i2;
        boolean z7;
        int i3;
        boolean z8;
        h3a h3aVar;
        TLRPC.EncryptedChat encryptedChat;
        TLRPC.EncryptedChat encryptedChat2;
        int i4;
        int i5;
        TLRPC.Message c;
        int i6;
        ldb ldbVar;
        Object obj;
        String str;
        ArrayList arrayList;
        int i7;
        String sb2;
        boolean z9;
        no3 r;
        int i8 = 3;
        int i9 = 2;
        int i10 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                aj2 aj2Var = (aj2) this.d;
                String str2 = (String) this.e;
                long j2 = this.b;
                long j3 = this.c;
                l40 l40Var = (l40) aj2Var.c;
                String str3 = hic.a;
                dc3 dc3Var = ((o84) l40Var).a.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 1008, new dw2(U, str2, j3, j2));
                return;
            case 1:
                ((ee2) this.d).e(this.b, this.c, (HashSet) this.e);
                return;
            case 2:
                rl3 rl3Var = (rl3) this.d;
                long j4 = this.b;
                long j5 = this.c;
                r5c r5cVar = (r5c) this.e;
                if (rl3Var.E2 == null) {
                    rl3Var.finishFragment();
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(oj7.a(j4, j5));
                rl3Var.E2.r(rl3Var, arrayList2, null, false, rl3Var.L2, rl3Var.M2, rl3Var.N2, r5cVar);
                if (rl3Var.k2) {
                    rl3Var.E2 = null;
                    return;
                }
                return;
            case 3:
                gg4 gg4Var = (gg4) this.d;
                Float f = (Float) this.e;
                long j6 = this.b;
                long j7 = this.c;
                boolean[] zArr = gg4Var.R;
                if (f != null && gg4Var.G != 0 && j6 == 0) {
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
                                gg4Var.G = (long) (j7 / f.floatValue());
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
                if (gg4Var.G == 0 || j6 == 0) {
                    j = 0;
                } else {
                    gg4Var.G = 0L;
                    gg4Var.t = j6;
                    gg4Var.a();
                    if (!gg4Var.P && gg4Var.J) {
                        gg4Var.f();
                    }
                    j = 0;
                }
                if (j6 <= j) {
                    j6 = j7;
                }
                gg4Var.O = j6;
                if (gg4Var.K < gg4Var.e) {
                    gg4Var.d();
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
                String str4 = LaunchActivity.C1;
                TLRPC.TL_forumTopic f2 = zg7.s1(launchActivity.P).h4.f(j8, j9);
                StringBuilder o = op8.o(j8, "LaunchActivity openForum after load ", " ");
                o.append(j9);
                o.append(" TL_forumTopic ");
                o.append(f2);
                ve4.b(o.toString());
                if (launchActivity.p0 != null) {
                    kr4.a(bw1Var, oj7.a(-j8, j9));
                    ((ActionBarLayout) launchActivity.N()).S(bw1Var);
                    return;
                }
                return;
            case 6:
                ((pd6) this.d).m(this.b, (TLRPC.TL_textWithEntities) this.e, this.c);
                return;
            case 7:
                hw6 hw6Var = (hw6) this.d;
                long j10 = this.b;
                long j11 = this.c;
                TLRPC.Message message = (TLRPC.Message) this.e;
                am6 am6Var = hw6Var.v1;
                am6 am6Var2 = (am6) hw6Var.u1.f(j10);
                TLRPC.DraftMessage draftMessage = am6Var2 != null ? (TLRPC.DraftMessage) am6Var2.f(j11) : null;
                if (draftMessage == null || (inputReplyTo = draftMessage.reply_to) == null || inputReplyTo.reply_to_msg_id != message.id) {
                    return;
                }
                am6 am6Var3 = (am6) am6Var.f(j10);
                am6 am6Var4 = am6Var3;
                if (am6Var3 == null) {
                    am6 am6Var5 = new am6();
                    am6Var.k(j10, am6Var5);
                    am6Var4 = am6Var5;
                }
                am6Var4.k(j11, message);
                SerializedData serializedData = new SerializedData(message.getObjectSize());
                message.serializeToStream(serializedData);
                SharedPreferences.Editor edit = hw6Var.w1.edit();
                if (j11 == 0) {
                    sb = ny6.n(j10, "r_");
                } else {
                    StringBuilder o2 = op8.o(j10, "rt_", "_");
                    o2.append(j11);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                hw6Var.getNotificationCenter().k(86, Long.valueOf(j10));
                serializedData.cleanup();
                return;
            case 8:
                ((hw6) this.d).S0(this.b, this.c, (ArrayList) this.e, false);
                return;
            case 9:
                ((pj7) this.d).getMessagesController().Y(null, null, null, this.b, true, 1, false, this.c, (TLRPC.TL_messages_deleteScheduledMessages) this.e, 0);
                return;
            case 10:
                ((pj7) this.d).getMessagesController().r3(this.b, (TLRPC.InputPeer) this.e, this.c);
                return;
            case 11:
                pj7 pj7Var = (pj7) this.d;
                long j12 = this.b;
                long j13 = this.c;
                do1 do1Var = (do1) this.e;
                try {
                    SQLiteDatabase sQLiteDatabase = pj7Var.b;
                    if (j12 != 0) {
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
                        try {
                            int intValue = sQLiteCursor.next() ? sQLiteCursor.intValue(i) : 0;
                            sQLiteCursor.dispose();
                            ol.d3(new ni7((Object) do1Var, intValue, (byte) 1));
                        } catch (Exception e) {
                            e = e;
                            z4 = true;
                            pj7Var.p(e, z4);
                            if (sQLiteCursor == null) {
                                return;
                            }
                            sQLiteCursor.dispose();
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z4 = true;
                    sQLiteCursor = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteCursor = null;
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                sQLiteCursor.dispose();
                return;
            case 12:
                byte b2 = 16;
                uu7 uu7Var = (uu7) this.d;
                long j14 = this.b;
                long j15 = this.c;
                TLRPC.PeerNotifySettings peerNotifySettings = (TLRPC.PeerNotifySettings) this.e;
                String p = fu7.p(j14, j15, true);
                int i11 = uu7Var.a;
                zg7 s1 = zg7.s1(i11);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i11);
                pj7 a0 = pj7.a0(i11);
                fu7 n = fu7.n(i11);
                int g = ny6.g("notify2_", p, uu7Var.b(), -1);
                int g2 = ny6.g("notifyuntil_", p, uu7Var.b(), 0);
                SharedPreferences.Editor edit2 = uu7Var.b().edit();
                if ((peerNotifySettings.flags & 2) != 0) {
                    edit2.putBoolean(z00.i("silent_", p), peerNotifySettings.silent);
                } else {
                    edit2.remove("silent_" + p);
                }
                if ((peerNotifySettings.flags & 64) != 0) {
                    edit2.putBoolean(z00.i("stories_", p), !peerNotifySettings.stories_muted);
                } else {
                    edit2.remove("stories_" + p);
                }
                TLRPC.Dialog dialog = j15 == 0 ? (TLRPC.Dialog) s1.R.f(j14) : null;
                if (dialog != null) {
                    dialog.notify_settings = peerNotifySettings;
                }
                if ((peerNotifySettings.flags & 4) == 0) {
                    if (g != -1) {
                        if (dialog != null) {
                            dialog.notify_settings.mute_until = 0;
                        }
                        edit2.remove("notify2_" + p);
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (j15 == 0) {
                        a0.G1(j14, 0L);
                    }
                } else {
                    if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime()) {
                        if (peerNotifySettings.mute_until <= connectionsManager.getCurrentTime() + 31536000) {
                            if (g == 3 && g2 == peerNotifySettings.mute_until) {
                                z7 = false;
                            } else {
                                edit2.putInt("notify2_" + p, 3);
                                edit2.putInt("notifyuntil_" + p, peerNotifySettings.mute_until);
                                if (dialog != null) {
                                    dialog.notify_settings.mute_until = 0;
                                }
                                z7 = true;
                            }
                            z6 = z7;
                            i3 = peerNotifySettings.mute_until;
                        } else if (g != 2) {
                            edit2.putInt("notify2_" + p, 2);
                            if (dialog != null) {
                                dialog.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                            i3 = 0;
                            z6 = true;
                        } else {
                            i3 = 0;
                            z6 = false;
                        }
                        if (j15 == 0) {
                            a0.G1(j14, (i3 << 32) | 1);
                            n.N(j14);
                        }
                        uu7Var.a(peerNotifySettings.android_sound, edit2, j14, j15, 0);
                        edit2.apply();
                        if (z6) {
                            return;
                        }
                        ol.d3(new of7(uu7Var, b2));
                        return;
                    }
                    if (g == 0 || g == 1) {
                        z5 = false;
                    } else {
                        if (dialog != null) {
                            i2 = 0;
                            dialog.notify_settings.mute_until = 0;
                        } else {
                            i2 = 0;
                        }
                        edit2.putInt("notify2_" + p, i2);
                        z5 = true;
                    }
                    if (j15 == 0) {
                        a0.G1(j14, 0L);
                    }
                }
                z6 = z5;
                uu7Var.a(peerNotifySettings.android_sound, edit2, j14, j15, 0);
                edit2.apply();
                if (z6) {
                }
                break;
            case 13:
                tu9 tu9Var = (tu9) this.d;
                pu9 pu9Var = (pu9) this.e;
                long j16 = this.b;
                long j17 = this.c;
                synchronized (tu9Var.g) {
                    if (pu9Var.d || pu9Var.e) {
                        return;
                    }
                    ((fqb) tu9Var.e).a(pu9Var.a, pu9Var.b, j16, j17);
                    return;
                }
            case 14:
                Object obj2 = null;
                h3a h3aVar2 = (h3a) this.d;
                long j18 = this.b;
                TLRPC.EncryptedChat encryptedChat3 = (TLRPC.EncryptedChat) this.e;
                long j19 = this.c;
                try {
                    if (encryptedChat3.admin_id == h3aVar2.getUserConfig().e() && (j18 & 1) == 0) {
                        j18++;
                    }
                    if (j18 <= j19) {
                        int i12 = (int) j18;
                        int i13 = (int) j19;
                        SQLiteDatabase sQLiteDatabase2 = h3aVar2.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid FROM requested_holes WHERE uid = " + encryptedChat3.id + " AND ((seq_out_start >= " + i12 + " AND " + i12 + " <= seq_out_end) OR (seq_out_start >= " + i13 + " AND " + i13 + " <= seq_out_end))", new Object[0]);
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (next) {
                            return;
                        }
                        long E = uh3.E(encryptedChat3.id);
                        SparseArray sparseArray = new SparseArray();
                        ArrayList arrayList3 = new ArrayList();
                        while (j18 <= j19) {
                            try {
                                sparseArray.put((int) j18, obj2);
                                j18 += 2;
                                obj2 = null;
                            } catch (Exception e3) {
                                e = e3;
                                z8 = b;
                                ve4.g(e, z8);
                                return;
                            }
                        }
                        SQLiteDatabase sQLiteDatabase3 = h3aVar2.getMessagesStorage().b;
                        Locale locale4 = Locale.US;
                        SQLiteCursor queryFinalized3 = sQLiteDatabase3.queryFinalized("SELECT m.data, r.random_id, s.seq_in, s.seq_out, m.ttl, s.mid FROM messages_seq as s LEFT JOIN randoms_v2 as r ON r.mid = s.mid LEFT JOIN messages_v2 as m ON m.mid = s.mid WHERE m.uid = " + E + " AND m.out = 1 AND s.seq_out >= " + i12 + " AND s.seq_out <= " + i13 + " ORDER BY seq_out ASC", new Object[0]);
                        while (queryFinalized3.next()) {
                            long longValue = queryFinalized3.longValue(b);
                            if (longValue == 0) {
                                longValue = Utilities.b.nextLong();
                            }
                            int intValue2 = queryFinalized3.intValue(2);
                            int intValue3 = queryFinalized3.intValue(i8);
                            int intValue4 = queryFinalized3.intValue(5);
                            NativeByteBuffer byteBufferValue = queryFinalized3.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                c = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                i4 = i12;
                                i5 = i13;
                                c.readAttachPath(byteBufferValue, h3aVar2.getUserConfig().n);
                                byteBufferValue.reuse();
                                c.random_id = longValue;
                                c.dialog_id = E;
                                c.seq_in = intValue2;
                                c.seq_out = intValue3;
                                c.ttl = queryFinalized3.intValue(4);
                                encryptedChat2 = encryptedChat3;
                                i6 = intValue3;
                            } else {
                                encryptedChat2 = encryptedChat3;
                                i4 = i12;
                                i5 = i13;
                                c = h3aVar2.c(intValue4, intValue3, intValue2, longValue, encryptedChat2);
                                i6 = intValue3;
                            }
                            arrayList3.add(c);
                            sparseArray.remove(i6);
                            i12 = i4;
                            i13 = i5;
                            encryptedChat3 = encryptedChat2;
                            i8 = 3;
                            b = 1;
                        }
                        TLRPC.EncryptedChat encryptedChat4 = encryptedChat3;
                        int i14 = i12;
                        int i15 = i13;
                        queryFinalized3.dispose();
                        if (sparseArray.size() != 0) {
                            int i16 = 0;
                            while (i16 < sparseArray.size()) {
                                int keyAt = sparseArray.keyAt(i16);
                                arrayList3.add(h3aVar2.c(h3aVar2.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), encryptedChat4));
                                i16++;
                                h3aVar2 = h3aVar2;
                                encryptedChat4 = encryptedChat4;
                            }
                            h3aVar = h3aVar2;
                            encryptedChat = encryptedChat4;
                            h3aVar.getUserConfig().u(false);
                        } else {
                            h3aVar = h3aVar2;
                            encryptedChat = encryptedChat4;
                        }
                        Collections.sort(arrayList3, new pq7((byte) 21));
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(encryptedChat);
                        ol.d3(new f3a(h3aVar, arrayList3, (byte) 0));
                        dda sendMessagesHelper = h3aVar.getSendMessagesHelper();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        sendMessagesHelper.getClass();
                        ol.d3(new cd7((Object) sendMessagesHelper, (Object) arrayList5, (Object) arrayList6, (Object) arrayList4, (Object) arrayList3, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = h3aVar.getMessagesStorage().b;
                        Locale locale5 = Locale.US;
                        sQLiteDatabase4.executeFast("REPLACE INTO requested_holes VALUES(" + encryptedChat.id + ", " + i14 + ", " + i15 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    e = e4;
                    z8 = 1;
                }
                break;
            case 15:
                q0b q0bVar = (q0b) this.d;
                v4b v4bVar = new v4b(q0bVar.getContext(), q0bVar.H0, this.b, 11, null, new j69((Object) q0bVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 5), 0L);
                v4bVar.setOnDismissListener(new lya(q0bVar, b));
                v4bVar.show();
                return;
            case 16:
                ldb ldbVar2 = (ldb) this.d;
                long j20 = this.b;
                long j21 = this.c;
                jdb jdbVar = (jdb) this.e;
                try {
                    long[] jArr = {j20};
                    long[] jArr2 = ldb.y;
                    int i17 = 0;
                    Object obj3 = null;
                    while (true) {
                        if (i17 < i9) {
                            try {
                                long j22 = jArr2[i17];
                                int i18 = (j21 <= j20 || j21 > (j20 + j22) + 500) ? i10 : 1;
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                long[] jArr3 = jArr;
                                float[] b3 = ldb.b(jdbVar, j20, i18 != 0 ? j21 : j20 + j22, jArr3, ldbVar2);
                                jdb jdbVar2 = jdbVar;
                                ldbVar = ldbVar2;
                                int i19 = i10;
                                float f3 = 0.0f;
                                while (true) {
                                    if (b3 != null) {
                                        arrayList = null;
                                        try {
                                            if (i19 < b3.length) {
                                                f3 = Math.max(f3, Math.abs(b3[i19]));
                                                i19 += 7;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            obj = obj3;
                                            ve4.e("Dictation: captions: can't hear the video", th);
                                            ol.d3(new p2b((Object) ldbVar, obj, (byte) 27));
                                            return;
                                        }
                                    } else {
                                        arrayList = null;
                                    }
                                }
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("Dictation: captions: ");
                                if (b3 == null) {
                                    sb2 = "no audio";
                                    i7 = i10;
                                } else {
                                    StringBuilder sb4 = new StringBuilder();
                                    i7 = i10;
                                    sb4.append(b3.length / 16);
                                    sb4.append(" ms of audio (peak ");
                                    sb4.append(Math.round(f3 * 100.0f));
                                    sb4.append("%)");
                                    sb2 = sb4.toString();
                                }
                                sb3.append(sb2);
                                sb3.append(" from ");
                                sb3.append(j20);
                                sb3.append(" ms, decoded in ");
                                sb3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                sb3.append(" ms");
                                ve4.b(sb3.toString());
                                if (b3 != null && !ldbVar.h) {
                                    lo3[] lo3VarArr = DictationAsr.a;
                                    Context context = a.b;
                                    ExecutorService executorService = DictationLid.a;
                                    lo3[] S = DictationAsr.S();
                                    int length = S.length;
                                    int i20 = i7;
                                    while (true) {
                                        if (i20 < length) {
                                            lo3 lo3Var = S[i20];
                                            if (DictationAsr.z(lo3Var) && DictationAsr.F(lo3Var)) {
                                                z9 = 1;
                                            } else {
                                                i20++;
                                            }
                                        } else {
                                            z9 = i7;
                                        }
                                    }
                                    DictationLid.a(context, z9, true);
                                    no3 c0 = DictationAsr.c0(arrayList);
                                    obj3 = (c0 == null || b3.length == 0 || (r = DictationAsr.r(b3, c0)) == c0) ? arrayList : r;
                                    if (obj3 == null && i18 == 0 && b3.length / 16 >= j22 - 2000) {
                                        i17++;
                                        ldbVar2 = ldbVar;
                                        jdbVar = jdbVar2;
                                        jArr = jArr3;
                                        i10 = i7;
                                        i9 = 2;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                ldbVar = ldbVar2;
                            }
                        } else {
                            ldbVar = ldbVar2;
                        }
                    }
                    obj = obj3;
                    try {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append("Dictation: captions: ");
                        if (obj != null) {
                            str = "can be made, " + obj;
                        } else {
                            str = "can't be made (no speech in a language with a model)";
                        }
                        sb5.append(str);
                        ve4.b(sb5.toString());
                    } catch (Throwable th5) {
                        th = th5;
                        ve4.e("Dictation: captions: can't hear the video", th);
                        ol.d3(new p2b((Object) ldbVar, obj, (byte) 27));
                        return;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    ldbVar = ldbVar2;
                    obj = null;
                }
                ol.d3(new p2b((Object) ldbVar, obj, (byte) 27));
                return;
            default:
                qib qibVar = (qib) this.d;
                String str5 = (String) this.e;
                long j23 = this.b;
                long j24 = this.c;
                xlc xlcVar = (xlc) qibVar.c;
                String str6 = hic.a;
                dc3 dc3Var2 = ((o84) xlcVar).a.s;
                bk U2 = dc3Var2.U();
                dc3Var2.V(U2, 1016, new zb3(U2, str5, j24, j23));
                return;
        }
    }

    public /* synthetic */ k40(Object obj, long j, TLObject tLObject, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = tLObject;
        this.c = j2;
    }

    public /* synthetic */ k40(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = j2;
    }
}
