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
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class g50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ g50(Object obj, long j, long j2, Object obj2, byte b) {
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
        re3 re3Var;
        int i;
        iga igaVar;
        long j;
        long j2;
        int i2;
        long[] jArr;
        String str;
        long j3;
        long j4;
        g50 g50Var = this;
        ppb ppbVar = (ppb) g50Var.d;
        long j5 = g50Var.b;
        iga igaVar2 = (iga) g50Var.e;
        long[] jArr2 = ppb.K;
        int i3 = 1;
        try {
            int i4 = 0;
            long[] jArr3 = {j5};
            boolean[] zArr = new boolean[1];
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            re3 re3Var2 = null;
            re3 re3Var3 = null;
            while (true) {
                long j6 = g50Var.c;
                i = i4;
                if (i5 >= 2) {
                    igaVar = igaVar2;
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
                    float[] c = ppb.c(igaVar2, j5, i8 != 0 ? j6 : j5 + j7, jArr3, ppbVar, null);
                    igaVar = igaVar2;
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
                    pj4.b(sb.toString());
                    if (c == null || ppbVar.h) {
                        break;
                    }
                    re3 t = DictationAsr.t(c, null, zArr);
                    if (t != null) {
                        try {
                            if (!zArr[i]) {
                                if (re3Var2 == null) {
                                    re3Var2 = t;
                                }
                                i6++;
                                re3Var3 = null;
                                if (re3Var3 == null || i8 != 0 || c.length / 16 < j7 - 2000) {
                                    break;
                                    break;
                                }
                                i7 = j7 != jArr[i2] ? i2 : i;
                                i5++;
                                igaVar2 = igaVar;
                                j5 = j;
                                g50Var = this;
                                jArr2 = jArr;
                                i4 = i;
                                i3 = i2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            re3Var = t;
                            pj4.e("Dictation: captions: can't hear the video", th);
                            cm.f3(new apb(ppbVar, re3Var, (byte) 1));
                        }
                    }
                    re3Var3 = t;
                    if (re3Var3 == null) {
                        break;
                    }
                    if (j7 != jArr[i2]) {
                    }
                    i5++;
                    igaVar2 = igaVar;
                    j5 = j;
                    g50Var = this;
                    jArr2 = jArr;
                    i4 = i;
                    i3 = i2;
                } catch (Throwable th2) {
                    th = th2;
                    re3Var = re3Var3;
                }
            }
            long j8 = jArr[i2] + j;
            int i10 = i6;
            while (i7 != 0 && re3Var3 == null && i10 < 3) {
                if (ppbVar.h) {
                    break;
                }
                long j9 = j2;
                long h = ppbVar.h(j8, j9);
                if (h < 0) {
                    break;
                }
                if (j9 > j) {
                    j3 = h;
                    j4 = Math.min(j9, j3 + 30000);
                } else {
                    j3 = h;
                    j4 = j3 + 30000;
                }
                long[] jArr4 = new long[i2];
                jArr4[i] = j3;
                j2 = j9;
                long j10 = j4;
                long j11 = j;
                iga igaVar3 = igaVar;
                float[] c2 = ppb.c(igaVar3, j3, j10, jArr4, ppbVar, ppbVar.o);
                if (c2 == null || ppbVar.h) {
                    break;
                }
                re3 t2 = DictationAsr.t(c2, null, zArr);
                if (t2 != null) {
                    try {
                        if (!zArr[i]) {
                            if (re3Var2 == null) {
                                re3Var2 = t2;
                            }
                            i10++;
                            re3Var3 = null;
                            igaVar = igaVar3;
                            i2 = 1;
                            j = j11;
                            j8 = j10;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        re3Var = t2;
                        pj4.e("Dictation: captions: can't hear the video", th);
                        cm.f3(new apb(ppbVar, re3Var, (byte) 1));
                    }
                }
                re3Var3 = t2;
                igaVar = igaVar3;
                i2 = 1;
                j = j11;
                j8 = j10;
            }
            re3Var = re3Var3;
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(re3Var != null ? "can be made, " + re3Var : "can't be made (no speech in a language with a model)");
                pj4.b(sb2.toString());
            } catch (Throwable th4) {
                th = th4;
                pj4.e("Dictation: captions: can't hear the video", th);
                cm.f3(new apb(ppbVar, re3Var, (byte) 1));
            }
        } catch (Throwable th5) {
            th = th5;
            re3Var = null;
        }
        cm.f3(new apb(ppbVar, re3Var, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0646  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r1v62, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r4v20, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r5v56, types: [org.telegram.tgnet.TLRPC$TL_messageService] */
    /* JADX WARN: Type inference failed for: r5v57, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v59, types: [org.telegram.tgnet.TLRPC$Message] */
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
        int i3;
        TLRPC.EncryptedChat encryptedChat;
        long j2;
        TLRPC.EncryptedChat encryptedChat2;
        int i4;
        ?? c;
        byte b = 1;
        ?? r11 = 0;
        switch (this.a) {
            case 0:
                yk2 yk2Var = (yk2) this.d;
                String str = (String) this.e;
                long j3 = this.b;
                long j4 = this.c;
                h50 h50Var = (h50) yk2Var.c;
                String str2 = ovc.a;
                je3 je3Var = ((pc4) h50Var).a.s;
                pk U = je3Var.U();
                je3Var.V(U, 1008, new dr2(U, str, j4, j3));
                return;
            case 1:
                ((uf2) this.d).e(this.b, this.c, (HashSet) this.e);
                return;
            case 2:
                bp3 bp3Var = (bp3) this.d;
                long j5 = this.b;
                long j6 = this.c;
                lic licVar = (lic) this.e;
                if (bp3Var.H2 == null) {
                    bp3Var.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(rr7.a(j5, j6));
                bp3Var.H2.t(bp3Var, arrayList, null, false, bp3Var.O2, bp3Var.P2, bp3Var.Q2, licVar);
                if (bp3Var.n2) {
                    bp3Var.H2 = null;
                    return;
                }
                return;
            case 3:
                dl4 dl4Var = (dl4) this.d;
                Float f = (Float) this.e;
                long j7 = this.b;
                long j8 = this.c;
                boolean[] zArr = dl4Var.R;
                if (f != null && dl4Var.G != 0 && j7 == 0) {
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
                                dl4Var.G = (long) (j8 / f.floatValue());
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
                if (dl4Var.G == 0 || j7 == 0) {
                    j = 0;
                } else {
                    dl4Var.G = 0L;
                    dl4Var.t = j7;
                    dl4Var.a();
                    if (!dl4Var.P && dl4Var.J) {
                        dl4Var.f();
                    }
                    j = 0;
                }
                if (j7 <= j) {
                    j7 = j8;
                }
                dl4Var.O = j7;
                if (dl4Var.K < dl4Var.e) {
                    dl4Var.d();
                    return;
                }
                return;
            case 4:
                ((GroupCallMessagesController) this.d).lambda$processUpdate$3(this.b, this.c, (byte[]) this.e);
                return;
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) this.d;
                long j9 = this.b;
                long j10 = this.c;
                zw1 zw1Var = (zw1) this.e;
                String str3 = LaunchActivity.G1;
                TLRPC.TL_forumTopic f2 = ep7.s1(launchActivity.S).m4.f(j9, j10);
                StringBuilder o = wz8.o(j9, "LaunchActivity openForum after load ", " ");
                o.append(j10);
                o.append(" TL_forumTopic ");
                o.append(f2);
                pj4.b(o.toString());
                if (launchActivity.s0 != null) {
                    lw4.a(zw1Var, rr7.a(-j9, j10));
                    ((ActionBarLayout) launchActivity.N()).R(zw1Var);
                    return;
                }
                return;
            case 6:
                ((ol6) this.d).m(this.b, (TLRPC.TL_textWithEntities) this.e, this.c);
                return;
            case 7:
                l47 l47Var = (l47) this.d;
                long j11 = this.b;
                long j12 = this.c;
                TLRPC.Message message = (TLRPC.Message) this.e;
                cu6 cu6Var = l47Var.y1;
                cu6 cu6Var2 = (cu6) l47Var.x1.f(j11);
                TLRPC.DraftMessage draftMessage = cu6Var2 != null ? (TLRPC.DraftMessage) cu6Var2.f(j12) : null;
                if (draftMessage == null || (inputReplyTo = draftMessage.reply_to) == null || inputReplyTo.reply_to_msg_id != message.id) {
                    return;
                }
                cu6 cu6Var3 = (cu6) cu6Var.f(j11);
                cu6 cu6Var4 = cu6Var3;
                if (cu6Var3 == null) {
                    cu6 cu6Var5 = new cu6();
                    cu6Var.k(j11, cu6Var5);
                    cu6Var4 = cu6Var5;
                }
                cu6Var4.k(j12, message);
                SerializedData serializedData = new SerializedData(message.getObjectSize());
                message.serializeToStream(serializedData);
                SharedPreferences.Editor edit = l47Var.z1.edit();
                if (j12 == 0) {
                    sb = ny6.l(j11, "r_");
                } else {
                    StringBuilder o2 = wz8.o(j11, "rt_", "_");
                    o2.append(j12);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                l47Var.getNotificationCenter().k(88, Long.valueOf(j11));
                serializedData.cleanup();
                return;
            case 8:
                ((l47) this.d).S0(this.b, this.c, (ArrayList) this.e, false);
                return;
            case 9:
                ((sr7) this.d).getMessagesController().Y(null, null, null, this.b, true, 1, false, this.c, (TLRPC.TL_messages_deleteScheduledMessages) this.e, 0);
                return;
            case 10:
                ((sr7) this.d).getMessagesController().s3(this.b, (TLRPC.InputPeer) this.e, this.c);
                return;
            case 11:
                sr7 sr7Var = (sr7) this.d;
                long j13 = this.b;
                long j14 = this.c;
                fp1 fp1Var = (fp1) this.e;
                try {
                    SQLiteDatabase sQLiteDatabase = sr7Var.b;
                    if (j13 != 0) {
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT MIN(+mid) FROM messages_topics WHERE uid = " + j14 + " AND topic_id = " + j13 + " AND mention = 1 AND read_state IN(0, 1)", new Object[0]);
                        i = 0;
                    } else {
                        Locale locale2 = Locale.US;
                        i = 0;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT MIN(+mid) FROM messages_v2 WHERE uid = " + j14 + " AND mention = 1 AND read_state IN(0, 1)", new Object[0]);
                    }
                    sQLiteCursor = queryFinalized;
                    try {
                        try {
                            int intValue = sQLiteCursor.next() ? sQLiteCursor.intValue(i) : 0;
                            sQLiteCursor.dispose();
                            cm.f3(new do7((Object) fp1Var, intValue, (byte) 2));
                        } catch (Exception e) {
                            e = e;
                            z4 = true;
                            sr7Var.p(e, z4);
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
                h48 h48Var = (h48) this.d;
                long j15 = this.b;
                long j16 = this.c;
                TLRPC.PeerNotifySettings peerNotifySettings = (TLRPC.PeerNotifySettings) this.e;
                String p = t38.p(j15, j16, true);
                int i5 = h48Var.a;
                ep7 s1 = ep7.s1(i5);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                sr7 a0 = sr7.a0(i5);
                t38 n = t38.n(i5);
                int f3 = ny6.f("notify2_", p, h48Var.b(), -1);
                int f4 = ny6.f("notifyuntil_", p, h48Var.b(), 0);
                SharedPreferences.Editor edit2 = h48Var.b().edit();
                if ((peerNotifySettings.flags & 2) != 0) {
                    edit2.putBoolean(y40.i("silent_", p), peerNotifySettings.silent);
                } else {
                    edit2.remove("silent_" + p);
                }
                if ((peerNotifySettings.flags & 64) != 0) {
                    edit2.putBoolean(y40.i("stories_", p), !peerNotifySettings.stories_muted);
                } else {
                    edit2.remove("stories_" + p);
                }
                TLRPC.Dialog dialog = j16 == 0 ? (TLRPC.Dialog) s1.W.f(j15) : null;
                if (dialog != null) {
                    dialog.notify_settings = peerNotifySettings;
                }
                if ((peerNotifySettings.flags & 4) == 0) {
                    if (f3 != -1) {
                        if (dialog != null) {
                            dialog.notify_settings.mute_until = 0;
                        }
                        edit2.remove("notify2_" + p);
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (j16 == 0) {
                        a0.J1(j15, 0L);
                    }
                } else {
                    if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime()) {
                        if (peerNotifySettings.mute_until <= connectionsManager.getCurrentTime() + 31536000) {
                            if (f3 == 3 && f4 == peerNotifySettings.mute_until) {
                                z6 = false;
                            } else {
                                edit2.putInt("notify2_" + p, 3);
                                edit2.putInt("notifyuntil_" + p, peerNotifySettings.mute_until);
                                if (dialog != null) {
                                    dialog.notify_settings.mute_until = 0;
                                }
                                z6 = true;
                            }
                            i3 = peerNotifySettings.mute_until;
                        } else if (f3 != 2) {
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
                        if (j16 == 0) {
                            a0.J1(j15, (i3 << 32) | 1);
                            n.N(j15);
                        }
                        h48Var.a(peerNotifySettings.android_sound, edit2, j15, j16, 0);
                        edit2.apply();
                        if (z6) {
                            return;
                        }
                        cm.f3(new vf7(h48Var, (byte) 26));
                        return;
                    }
                    if (f3 == 0 || f3 == 1) {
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
                    if (j16 == 0) {
                        a0.J1(j15, 0L);
                    }
                }
                z6 = z5;
                h48Var.a(peerNotifySettings.android_sound, edit2, j15, j16, 0);
                edit2.apply();
                if (z6) {
                }
                break;
            case 13:
                r5a r5aVar = (r5a) this.d;
                n5a n5aVar = (n5a) this.e;
                long j17 = this.b;
                long j18 = this.c;
                synchronized (r5aVar.g) {
                    if (n5aVar.d || n5aVar.e) {
                        return;
                    }
                    ((o2c) r5aVar.e).a(n5aVar.a, n5aVar.b, j17, j18);
                    return;
                }
            case 14:
                lea leaVar = (lea) this.d;
                long j19 = this.b;
                TLRPC.EncryptedChat encryptedChat3 = (TLRPC.EncryptedChat) this.e;
                long j20 = this.c;
                try {
                    if (encryptedChat3.admin_id == leaVar.getUserConfig().e() && (j19 & 1) == 0) {
                        j19++;
                    }
                    if (j19 <= j20) {
                        int i6 = (int) j19;
                        int i7 = (int) j20;
                        SQLiteDatabase sQLiteDatabase2 = leaVar.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid FROM requested_holes WHERE uid = " + encryptedChat3.id + " AND ((seq_out_start >= " + i6 + " AND " + i6 + " <= seq_out_end) OR (seq_out_start >= " + i7 + " AND " + i7 + " <= seq_out_end))", new Object[0]);
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (next) {
                            return;
                        }
                        long E = gl3.E(encryptedChat3.id);
                        SparseArray sparseArray = new SparseArray();
                        ArrayList arrayList2 = new ArrayList();
                        while (j19 <= j20) {
                            sparseArray.put((int) j19, null);
                            j19 += 2;
                        }
                        SQLiteDatabase sQLiteDatabase3 = leaVar.getMessagesStorage().b;
                        Locale locale4 = Locale.US;
                        ?? queryFinalized3 = sQLiteDatabase3.queryFinalized("SELECT m.data, r.random_id, s.seq_in, s.seq_out, m.ttl, s.mid FROM messages_seq as s LEFT JOIN randoms_v2 as r ON r.mid = s.mid LEFT JOIN messages_v2 as m ON m.mid = s.mid WHERE m.uid = " + E + " AND m.out = 1 AND s.seq_out >= " + i6 + " AND s.seq_out <= " + i7 + " ORDER BY seq_out ASC", new Object[0]);
                        while (queryFinalized3.next()) {
                            long longValue = queryFinalized3.longValue(1);
                            if (longValue == 0) {
                                longValue = Utilities.b.nextLong();
                            }
                            int intValue2 = queryFinalized3.intValue(2);
                            int intValue3 = queryFinalized3.intValue(3);
                            int intValue4 = queryFinalized3.intValue(5);
                            TLRPC.EncryptedChat encryptedChat4 = encryptedChat3;
                            ?? byteBufferValue = queryFinalized3.byteBufferValue(r11);
                            if (byteBufferValue != 0) {
                                c = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r11), r11);
                                c.readAttachPath(byteBufferValue, leaVar.getUserConfig().n);
                                byteBufferValue.reuse();
                                c.random_id = longValue;
                                c.dialog_id = E;
                                c.seq_in = intValue2;
                                c.seq_out = intValue3;
                                j2 = E;
                                c.ttl = queryFinalized3.intValue(4);
                                i4 = intValue3;
                                encryptedChat2 = encryptedChat4;
                                leaVar = leaVar;
                            } else {
                                j2 = E;
                                encryptedChat2 = encryptedChat4;
                                i4 = intValue3;
                                c = leaVar.c(intValue4, i4, intValue2, longValue, encryptedChat2);
                            }
                            arrayList2.add(c);
                            sparseArray.remove(i4);
                            encryptedChat3 = encryptedChat2;
                            E = j2;
                            r11 = 0;
                        }
                        TLRPC.EncryptedChat encryptedChat5 = encryptedChat3;
                        queryFinalized3.dispose();
                        if (sparseArray.size() != 0) {
                            int i8 = 0;
                            while (i8 < sparseArray.size()) {
                                int keyAt = sparseArray.keyAt(i8);
                                arrayList2.add(leaVar.c(leaVar.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), encryptedChat5));
                                i8++;
                                encryptedChat5 = encryptedChat5;
                            }
                            encryptedChat = encryptedChat5;
                            leaVar.getUserConfig().u(false);
                        } else {
                            encryptedChat = encryptedChat5;
                        }
                        Collections.sort(arrayList2, new ku7((byte) 27));
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(encryptedChat);
                        cm.f3(new jea(leaVar, arrayList2, (byte) 0));
                        noa sendMessagesHelper = leaVar.getSendMessagesHelper();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        sendMessagesHelper.getClass();
                        cm.f3(new rl7((Object) sendMessagesHelper, (Object) arrayList4, (Object) arrayList5, (Object) arrayList3, (Object) arrayList2, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = leaVar.getMessagesStorage().b;
                        Locale locale5 = Locale.US;
                        sQLiteDatabase4.executeFast("REPLACE INTO requested_holes VALUES(" + encryptedChat.id + ", " + i6 + ", " + i7 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    return;
                }
            case 15:
                pcb pcbVar = (pcb) this.d;
                ugb ugbVar = new ugb(pcbVar.getContext(), pcbVar.K0, this.b, 11, null, new zg9((Object) pcbVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 5), 0L);
                ugbVar.setOnDismissListener(new eab(pcbVar, b));
                ugbVar.show();
                return;
            case 16:
                a();
                return;
            default:
                iga igaVar = (iga) this.d;
                String str4 = (String) this.e;
                long j21 = this.b;
                long j22 = this.c;
                n0d n0dVar = (n0d) igaVar.c;
                String str5 = ovc.a;
                je3 je3Var2 = ((pc4) n0dVar).a.s;
                pk U2 = je3Var2.U();
                je3Var2.V(U2, 1016, new fe3(U2, str4, j22, j21));
                return;
        }
    }

    public /* synthetic */ g50(Object obj, long j, TLObject tLObject, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = tLObject;
        this.c = j2;
    }

    public /* synthetic */ g50(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = j2;
    }
}
