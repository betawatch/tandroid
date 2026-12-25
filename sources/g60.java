// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_deleteScheduledMessages;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class g60 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ g60(Object obj, long j, long j2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0188, code lost:
    
        r11 = r15;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        z63 z63Var;
        int i;
        t7b t7bVar;
        long j;
        long j2;
        int i2;
        long[] jArr;
        String str;
        long j3;
        long j4;
        g60 g60Var = this;
        rqb rqbVar = (rqb) g60Var.d;
        long j5 = g60Var.b;
        t7b t7bVar2 = (t7b) g60Var.e;
        long[] jArr2 = rqb.L;
        int i3 = 1;
        try {
            int i4 = 0;
            long[] jArr3 = {j5};
            boolean[] zArr = new boolean[1];
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            z63 z63Var2 = null;
            z63 z63Var3 = null;
            while (true) {
                long j6 = g60Var.c;
                i = i4;
                if (i5 >= 2) {
                    t7bVar = t7bVar2;
                    j = j5;
                    j2 = j6;
                    i2 = i3;
                    jArr = jArr2;
                    str = "Dictation: captions: ";
                    break;
                }
                try {
                    long j7 = jArr2[i5];
                    int i8 = (j6 <= j5 || j6 > (j5 + j7) + 500) ? i : i3;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    j2 = j6;
                    i2 = i3;
                    str = "Dictation: captions: ";
                    float[] c = rqb.c(t7bVar2, j5, i8 != 0 ? j6 : j5 + j7, jArr3, rqbVar, null);
                    t7bVar = t7bVar2;
                    j = j5;
                    float f = 0.0f;
                    for (int i9 = i; c != null && i9 < c.length; i9 += 7) {
                        f = Math.max(f, Math.abs(c[i9]));
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(c == null ? "no audio" : (c.length / 16) + " ms of audio (peak " + Math.round(f * 100.0f) + "%)");
                    sb.append(" from ");
                    sb.append(j);
                    sb.append(" ms, decoded in ");
                    jArr = jArr2;
                    sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                    sb.append(" ms");
                    rk4.b(sb.toString());
                    if (c == null || rqbVar.i) {
                        break;
                    }
                    z63 C = DictationAsr.C(c, null, zArr);
                    if (C != null) {
                        try {
                            if (!zArr[i]) {
                                if (z63Var2 == null) {
                                    z63Var2 = C;
                                }
                                i6++;
                                z63Var3 = null;
                                if (z63Var3 == null || i8 != 0 || c.length / 16 < j7 - 2000) {
                                    break;
                                    break;
                                }
                                i7 = j7 != jArr[i2] ? i2 : i;
                                i5++;
                                t7bVar2 = t7bVar;
                                j5 = j;
                                g60Var = this;
                                jArr2 = jArr;
                                i4 = i;
                                i3 = i2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            z63Var = C;
                            rk4.e("Dictation: captions: can't hear the video", th);
                            cn.g3(new zpb(rqbVar, z63Var, (byte) 1));
                        }
                    }
                    z63Var3 = C;
                    if (z63Var3 == null) {
                        break;
                    }
                    if (j7 != jArr[i2]) {
                    }
                    i5++;
                    t7bVar2 = t7bVar;
                    j5 = j;
                    g60Var = this;
                    jArr2 = jArr;
                    i4 = i;
                    i3 = i2;
                } catch (Throwable th2) {
                    th = th2;
                    z63Var = z63Var3;
                }
            }
            long j8 = jArr[i2] + j;
            int i10 = i6;
            while (i7 != 0 && z63Var3 == null && i10 < 3) {
                if (rqbVar.i) {
                    break;
                }
                long j9 = j2;
                long g = rqbVar.g(j8, j9);
                if (g < 0) {
                    break;
                }
                if (j9 > j) {
                    j3 = g;
                    j4 = Math.min(j9, j3 + 30000);
                } else {
                    j3 = g;
                    j4 = j3 + 30000;
                }
                long[] jArr4 = new long[i2];
                jArr4[i] = j3;
                j2 = j9;
                long j10 = j4;
                long j11 = j;
                t7b t7bVar3 = t7bVar;
                float[] c2 = rqb.c(t7bVar3, j3, j10, jArr4, rqbVar, rqbVar.p);
                if (c2 == null || rqbVar.i) {
                    break;
                }
                z63 C2 = DictationAsr.C(c2, null, zArr);
                if (C2 != null) {
                    try {
                        if (!zArr[i]) {
                            if (z63Var2 == null) {
                                z63Var2 = C2;
                            }
                            i10++;
                            z63Var3 = null;
                            t7bVar = t7bVar3;
                            i2 = 1;
                            j = j11;
                            j8 = j10;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z63Var = C2;
                        rk4.e("Dictation: captions: can't hear the video", th);
                        cn.g3(new zpb(rqbVar, z63Var, (byte) 1));
                    }
                }
                z63Var3 = C2;
                t7bVar = t7bVar3;
                i2 = 1;
                j = j11;
                j8 = j10;
            }
            z63Var = z63Var3;
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(z63Var != null ? "can be made, " + z63Var : "can't be made (no speech in a language with a model)");
                rk4.b(sb2.toString());
            } catch (Throwable th4) {
                th = th4;
                rk4.e("Dictation: captions: can't hear the video", th);
                cn.g3(new zpb(rqbVar, z63Var, (byte) 1));
            }
        } catch (Throwable th5) {
            th = th5;
            z63Var = null;
        }
        cn.g3(new zpb(rqbVar, z63Var, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x041d  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v30, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v31 */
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
        TLRPC.EncryptedChat encryptedChat;
        TLRPC.EncryptedChat encryptedChat2;
        ArrayList arrayList;
        int i4;
        TLRPC.TL_messageService tL_messageService;
        ?? r10 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                la7 la7Var = (la7) this.d;
                String str = (String) this.e;
                long j2 = this.b;
                long j3 = this.c;
                h60 h60Var = (h60) la7Var.c;
                String str2 = swc.a;
                lf3 lf3Var = ((sd4) h60Var).a.s;
                pl U = lf3Var.U();
                lf3Var.V(U, 1008, new es2(U, str, j3, j2));
                return;
            case 1:
                ((wg2) this.d).e(this.b, this.c, (HashSet) this.e);
                return;
            case 2:
                eq3 eq3Var = (eq3) this.d;
                long j4 = this.b;
                long j5 = this.c;
                gjc gjcVar = (gjc) this.e;
                if (eq3Var.H2 == null) {
                    eq3Var.finishFragment();
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(ps7.a(j4, j5));
                eq3Var.H2.t(eq3Var, arrayList2, null, false, eq3Var.O2, eq3Var.P2, eq3Var.Q2, gjcVar);
                if (eq3Var.n2) {
                    eq3Var.H2 = null;
                    return;
                }
                return;
            case 3:
                fm4 fm4Var = (fm4) this.d;
                Float f = (Float) this.e;
                long j6 = this.b;
                long j7 = this.c;
                boolean[] zArr = fm4Var.R;
                if (f != null && fm4Var.G != 0 && j6 == 0) {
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
                                fm4Var.G = (long) (j7 / f.floatValue());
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
                if (fm4Var.G == 0 || j6 == 0) {
                    j = 0;
                } else {
                    fm4Var.G = 0L;
                    fm4Var.t = j6;
                    fm4Var.a();
                    if (!fm4Var.P && fm4Var.J) {
                        fm4Var.f();
                    }
                    j = 0;
                }
                if (j6 <= j) {
                    j6 = j7;
                }
                fm4Var.O = j6;
                if (fm4Var.K < fm4Var.e) {
                    fm4Var.d();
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
                wx1 wx1Var = (wx1) this.e;
                String str3 = LaunchActivity.I1;
                TLRPC.TL_forumTopic g = cq7.w1(launchActivity.S).m4.g(j8, j9);
                StringBuilder o = k09.o(j8, "LaunchActivity openForum after load ", " ");
                o.append(j9);
                o.append(" TL_forumTopic ");
                o.append(g);
                rk4.b(o.toString());
                if (launchActivity.s0 != null) {
                    nx4.a(wx1Var, ps7.a(-j8, j9));
                    ((ActionBarLayout) launchActivity.O()).S(wx1Var);
                    return;
                }
                return;
            case 6:
                ((um6) this.d).m(this.b, (TLRPC.TL_textWithEntities) this.e, this.c);
                return;
            case 7:
                i57 i57Var = (i57) this.d;
                long j10 = this.b;
                long j11 = this.c;
                TLRPC.Message message = (TLRPC.Message) this.e;
                jv6 jv6Var = i57Var.y1;
                jv6 jv6Var2 = (jv6) i57Var.x1.f(j10);
                TLRPC.DraftMessage draftMessage = jv6Var2 != null ? (TLRPC.DraftMessage) jv6Var2.f(j11) : null;
                if (draftMessage == null || (inputReplyTo = draftMessage.reply_to) == null || inputReplyTo.reply_to_msg_id != message.id) {
                    return;
                }
                jv6 jv6Var3 = (jv6) jv6Var.f(j10);
                jv6 jv6Var4 = jv6Var3;
                if (jv6Var3 == null) {
                    jv6 jv6Var5 = new jv6();
                    jv6Var.k(j10, jv6Var5);
                    jv6Var4 = jv6Var5;
                }
                jv6Var4.k(j11, message);
                SerializedData serializedData = new SerializedData(message.getObjectSize());
                message.serializeToStream(serializedData);
                SharedPreferences.Editor edit = i57Var.z1.edit();
                if (j11 == 0) {
                    sb = jz6.m(j10, "r_");
                } else {
                    StringBuilder o2 = k09.o(j10, "rt_", "_");
                    o2.append(j11);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                i57Var.getNotificationCenter().k(88, Long.valueOf(j10));
                serializedData.cleanup();
                return;
            case 8:
                ((i57) this.d).T0(this.b, this.c, (ArrayList) this.e, false);
                return;
            case 9:
                ((qs7) this.d).getMessagesController().Y(null, null, null, this.b, true, 1, false, this.c, (TLMethod_messages_deleteScheduledMessages) this.e, 0);
                return;
            case 10:
                ((qs7) this.d).getMessagesController().x3(this.b, (TLRPC.InputPeer) this.e, this.c);
                return;
            case 11:
                qs7 qs7Var = (qs7) this.d;
                long j12 = this.b;
                long j13 = this.c;
                bq1 bq1Var = (bq1) this.e;
                try {
                    SQLiteDatabase sQLiteDatabase = qs7Var.b;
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
                            cn.g3(new pr7((Object) bq1Var, intValue, (byte) 1));
                        } catch (Exception e) {
                            e = e;
                            z4 = true;
                            qs7Var.p(e, z4);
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
                i58 i58Var = (i58) this.d;
                long j14 = this.b;
                long j15 = this.c;
                TLRPC.PeerNotifySettings peerNotifySettings = (TLRPC.PeerNotifySettings) this.e;
                String p = t48.p(j14, j15, true);
                int i5 = i58Var.a;
                cq7 w1 = cq7.w1(i5);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                qs7 a0 = qs7.a0(i5);
                t48 n = t48.n(i5);
                int g2 = jz6.g("notify2_", p, i58Var.b(), -1);
                int g3 = jz6.g("notifyuntil_", p, i58Var.b(), 0);
                SharedPreferences.Editor edit2 = i58Var.b().edit();
                if ((peerNotifySettings.flags & 2) != 0) {
                    edit2.putBoolean(y50.i("silent_", p), peerNotifySettings.silent);
                } else {
                    edit2.remove("silent_" + p);
                }
                if ((peerNotifySettings.flags & 64) != 0) {
                    edit2.putBoolean(y50.i("stories_", p), !peerNotifySettings.stories_muted);
                } else {
                    edit2.remove("stories_" + p);
                }
                TLRPC.Dialog dialog = j15 == 0 ? (TLRPC.Dialog) w1.W.f(j14) : null;
                if (dialog != null) {
                    dialog.notify_settings = peerNotifySettings;
                }
                if ((peerNotifySettings.flags & 4) == 0) {
                    if (g2 != -1) {
                        if (dialog != null) {
                            dialog.notify_settings.mute_until = 0;
                        }
                        edit2.remove("notify2_" + p);
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (j15 == 0) {
                        a0.J1(j14, 0L);
                    }
                } else {
                    if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime()) {
                        if (peerNotifySettings.mute_until <= connectionsManager.getCurrentTime() + 31536000) {
                            if (g2 == 3 && g3 == peerNotifySettings.mute_until) {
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
                        } else if (g2 != 2) {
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
                            a0.J1(j14, (i3 << 32) | 1);
                            n.N(j14);
                        }
                        i58Var.a(peerNotifySettings.android_sound, edit2, j14, j15, 0);
                        edit2.apply();
                        if (z6) {
                            return;
                        }
                        cn.g3(new p18(i58Var, (byte) 4));
                        return;
                    }
                    if (g2 == 0 || g2 == 1) {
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
                        a0.J1(j14, 0L);
                    }
                }
                z6 = z5;
                i58Var.a(peerNotifySettings.android_sound, edit2, j14, j15, 0);
                edit2.apply();
                if (z6) {
                }
                break;
            case 13:
                f6a f6aVar = (f6a) this.d;
                b6a b6aVar = (b6a) this.e;
                long j16 = this.b;
                long j17 = this.c;
                synchronized (f6aVar.g) {
                    if (b6aVar.d || b6aVar.e) {
                        return;
                    }
                    ((j3c) f6aVar.e).a(b6aVar.a, b6aVar.b, j16, j17);
                    return;
                }
            case 14:
                bfa bfaVar = (bfa) this.d;
                long j18 = this.b;
                TLRPC.EncryptedChat encryptedChat3 = (TLRPC.EncryptedChat) this.e;
                long j19 = this.c;
                try {
                    if (encryptedChat3.admin_id == bfaVar.getUserConfig().e() && (j18 & 1) == 0) {
                        j18++;
                    }
                    if (j18 <= j19) {
                        int i6 = (int) j18;
                        int i7 = (int) j19;
                        SQLiteDatabase sQLiteDatabase2 = bfaVar.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid FROM requested_holes WHERE uid = " + encryptedChat3.id + " AND ((seq_out_start >= " + i6 + " AND " + i6 + " <= seq_out_end) OR (seq_out_start >= " + i7 + " AND " + i7 + " <= seq_out_end))", new Object[0]);
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (next) {
                            return;
                        }
                        long E = im3.E(encryptedChat3.id);
                        SparseArray sparseArray = new SparseArray();
                        ArrayList arrayList3 = new ArrayList();
                        while (j18 <= j19) {
                            sparseArray.put((int) j18, null);
                            j18 += 2;
                        }
                        SQLiteDatabase sQLiteDatabase3 = bfaVar.getMessagesStorage().b;
                        Locale locale4 = Locale.US;
                        SQLiteCursor queryFinalized3 = sQLiteDatabase3.queryFinalized("SELECT m.data, r.random_id, s.seq_in, s.seq_out, m.ttl, s.mid FROM messages_seq as s LEFT JOIN randoms_v2 as r ON r.mid = s.mid LEFT JOIN messages_v2 as m ON m.mid = s.mid WHERE m.uid = " + E + " AND m.out = 1 AND s.seq_out >= " + i6 + " AND s.seq_out <= " + i7 + " ORDER BY seq_out ASC", new Object[0]);
                        while (queryFinalized3.next()) {
                            long longValue = queryFinalized3.longValue(1);
                            if (longValue == 0) {
                                longValue = Utilities.b.nextLong();
                            }
                            int intValue2 = queryFinalized3.intValue(2);
                            int intValue3 = queryFinalized3.intValue(3);
                            long j20 = E;
                            int intValue4 = queryFinalized3.intValue(5);
                            NativeByteBuffer byteBufferValue = queryFinalized3.byteBufferValue(r10);
                            if (byteBufferValue != 0) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r10), r10);
                                arrayList = arrayList3;
                                TLdeserialize.readAttachPath(byteBufferValue, bfaVar.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.random_id = longValue;
                                E = j20;
                                TLdeserialize.dialog_id = E;
                                TLdeserialize.seq_in = intValue2;
                                TLdeserialize.seq_out = intValue3;
                                TLdeserialize.ttl = queryFinalized3.intValue(4);
                                encryptedChat2 = encryptedChat3;
                                i4 = intValue3;
                                tL_messageService = TLdeserialize;
                            } else {
                                encryptedChat2 = encryptedChat3;
                                arrayList = arrayList3;
                                E = j20;
                                i4 = intValue3;
                                tL_messageService = bfaVar.c(intValue4, i4, intValue2, longValue, encryptedChat2);
                            }
                            ArrayList arrayList4 = arrayList;
                            arrayList4.add(tL_messageService);
                            sparseArray.remove(i4);
                            arrayList3 = arrayList4;
                            encryptedChat3 = encryptedChat2;
                            r10 = 0;
                        }
                        TLRPC.EncryptedChat encryptedChat4 = encryptedChat3;
                        ArrayList arrayList5 = arrayList3;
                        queryFinalized3.dispose();
                        if (sparseArray.size() != 0) {
                            int i8 = 0;
                            while (i8 < sparseArray.size()) {
                                int keyAt = sparseArray.keyAt(i8);
                                arrayList5.add(bfaVar.c(bfaVar.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), encryptedChat4));
                                i8++;
                                encryptedChat4 = encryptedChat4;
                            }
                            encryptedChat = encryptedChat4;
                            bfaVar.getUserConfig().u(false);
                        } else {
                            encryptedChat = encryptedChat4;
                        }
                        Collections.sort(arrayList5, new iv7((byte) 29));
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(encryptedChat);
                        cn.g3(new yea(bfaVar, arrayList5, (byte) 0));
                        epa sendMessagesHelper = bfaVar.getSendMessagesHelper();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        sendMessagesHelper.getClass();
                        cn.g3(new ol7((Object) sendMessagesHelper, (Object) arrayList7, (Object) arrayList8, (Object) arrayList6, (Object) arrayList5, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = bfaVar.getMessagesStorage().b;
                        Locale locale5 = Locale.US;
                        sQLiteDatabase4.executeFast("REPLACE INTO requested_holes VALUES(" + encryptedChat.id + ", " + i6 + ", " + i7 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    rk4.g(e3, true);
                    return;
                }
            case 15:
                ndb ndbVar = (ndb) this.d;
                thb thbVar = new thb(ndbVar.getContext(), ndbVar.K0, this.b, 11, null, new th9((Object) ndbVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 5), 0L);
                thbVar.setOnDismissListener(new fbb(ndbVar, b));
                thbVar.show();
                return;
            case 16:
                a();
                return;
            default:
                t7b t7bVar = (t7b) this.d;
                String str4 = (String) this.e;
                long j21 = this.b;
                long j22 = this.c;
                m1d m1dVar = (m1d) t7bVar.c;
                String str5 = swc.a;
                lf3 lf3Var2 = ((sd4) m1dVar).a.s;
                pl U2 = lf3Var2.U();
                lf3Var2.V(U2, 1016, new hf3(U2, str4, j22, j21));
                return;
        }
    }

    public /* synthetic */ g60(Object obj, long j, TLObject tLObject, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = tLObject;
        this.c = j2;
    }

    public /* synthetic */ g60(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = j2;
    }
}
