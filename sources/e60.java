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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e60 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ e60(Object obj, long j, long j2, Object obj2, byte b) {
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
        s63 s63Var;
        int i;
        m7b m7bVar;
        long j;
        long j2;
        int i2;
        long[] jArr;
        String str;
        long j3;
        long j4;
        e60 e60Var = this;
        kqb kqbVar = (kqb) e60Var.d;
        long j5 = e60Var.b;
        m7b m7bVar2 = (m7b) e60Var.e;
        long[] jArr2 = kqb.L;
        int i3 = 1;
        try {
            int i4 = 0;
            long[] jArr3 = {j5};
            boolean[] zArr = new boolean[1];
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            s63 s63Var2 = null;
            s63 s63Var3 = null;
            while (true) {
                long j6 = e60Var.c;
                i = i4;
                if (i5 >= 2) {
                    m7bVar = m7bVar2;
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
                    float[] c = kqb.c(m7bVar2, j5, i8 != 0 ? j6 : j5 + j7, jArr3, kqbVar, null);
                    m7bVar = m7bVar2;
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
                    lk4.b(sb.toString());
                    if (c == null || kqbVar.i) {
                        break;
                    }
                    s63 C = DictationAsr.C(c, null, zArr);
                    if (C != null) {
                        try {
                            if (!zArr[i]) {
                                if (s63Var2 == null) {
                                    s63Var2 = C;
                                }
                                i6++;
                                s63Var3 = null;
                                if (s63Var3 == null || i8 != 0 || c.length / 16 < j7 - 2000) {
                                    break;
                                    break;
                                }
                                i7 = j7 != jArr[i2] ? i2 : i;
                                i5++;
                                m7bVar2 = m7bVar;
                                j5 = j;
                                e60Var = this;
                                jArr2 = jArr;
                                i4 = i;
                                i3 = i2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            s63Var = C;
                            lk4.e("Dictation: captions: can't hear the video", th);
                            an.h3(new spb(kqbVar, s63Var, (byte) 1));
                        }
                    }
                    s63Var3 = C;
                    if (s63Var3 == null) {
                        break;
                    }
                    if (j7 != jArr[i2]) {
                    }
                    i5++;
                    m7bVar2 = m7bVar;
                    j5 = j;
                    e60Var = this;
                    jArr2 = jArr;
                    i4 = i;
                    i3 = i2;
                } catch (Throwable th2) {
                    th = th2;
                    s63Var = s63Var3;
                }
            }
            long j8 = jArr[i2] + j;
            int i10 = i6;
            while (i7 != 0 && s63Var3 == null && i10 < 3) {
                if (kqbVar.i) {
                    break;
                }
                long j9 = j2;
                long g = kqbVar.g(j8, j9);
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
                m7b m7bVar3 = m7bVar;
                float[] c2 = kqb.c(m7bVar3, j3, j10, jArr4, kqbVar, kqbVar.p);
                if (c2 == null || kqbVar.i) {
                    break;
                }
                s63 C2 = DictationAsr.C(c2, null, zArr);
                if (C2 != null) {
                    try {
                        if (!zArr[i]) {
                            if (s63Var2 == null) {
                                s63Var2 = C2;
                            }
                            i10++;
                            s63Var3 = null;
                            m7bVar = m7bVar3;
                            i2 = 1;
                            j = j11;
                            j8 = j10;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        s63Var = C2;
                        lk4.e("Dictation: captions: can't hear the video", th);
                        an.h3(new spb(kqbVar, s63Var, (byte) 1));
                    }
                }
                s63Var3 = C2;
                m7bVar = m7bVar3;
                i2 = 1;
                j = j11;
                j8 = j10;
            }
            s63Var = s63Var3;
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(s63Var != null ? "can be made, " + s63Var : "can't be made (no speech in a language with a model)");
                lk4.b(sb2.toString());
            } catch (Throwable th4) {
                th = th4;
                lk4.e("Dictation: captions: can't hear the video", th);
                an.h3(new spb(kqbVar, s63Var, (byte) 1));
            }
        } catch (Throwable th5) {
            th = th5;
            s63Var = null;
        }
        an.h3(new spb(kqbVar, s63Var, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0655  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r1v66, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r4v20, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r5v52, types: [org.telegram.tgnet.TLRPC$TL_messageService] */
    /* JADX WARN: Type inference failed for: r5v53, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v55, types: [org.telegram.tgnet.TLRPC$Message] */
    /* JADX WARN: Type inference failed for: r7v38, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v41, types: [org.telegram.SQLite.SQLiteCursor] */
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
        boolean z4;
        SQLiteCursor sQLiteCursor;
        int i;
        SQLiteCursor queryFinalized;
        boolean z5;
        boolean z6;
        int i2;
        int i3;
        TLRPC.EncryptedChat encryptedChat;
        int i4;
        int i5;
        long j2;
        TLRPC.EncryptedChat encryptedChat2;
        int i6;
        ?? c;
        ?? r10 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                ea7 ea7Var = (ea7) this.d;
                String str = (String) this.e;
                long j3 = this.b;
                long j4 = this.c;
                f60 f60Var = (f60) ea7Var.c;
                String str2 = ufe.a;
                ef3 ef3Var = ((md4) f60Var).a.s;
                nl U = ef3Var.U();
                ef3Var.V(U, 1008, new xr2(U, str, j4, j3));
                return;
            case 1:
                ((og2) this.d).e(this.b, this.c, (HashSet) this.e);
                return;
            case 2:
                yp3 yp3Var = (yp3) this.d;
                long j5 = this.b;
                long j6 = this.c;
                h2e h2eVar = (h2e) this.e;
                if (yp3Var.H2 == null) {
                    yp3Var.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ls7.a(j5, j6));
                yp3Var.H2.s(yp3Var, arrayList, null, false, yp3Var.O2, yp3Var.P2, yp3Var.Q2, h2eVar);
                if (yp3Var.n2) {
                    yp3Var.H2 = null;
                    return;
                }
                return;
            case 3:
                zl4 zl4Var = (zl4) this.d;
                Float f = (Float) this.e;
                long j7 = this.b;
                long j8 = this.c;
                boolean[] zArr = zl4Var.R;
                if (f != null && zl4Var.G != 0 && j7 == 0) {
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
                                zl4Var.G = (long) (j8 / f.floatValue());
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
                if (zl4Var.G == 0 || j7 == 0) {
                    j = 0;
                } else {
                    zl4Var.G = 0L;
                    zl4Var.t = j7;
                    zl4Var.a();
                    if (!zl4Var.P && zl4Var.J) {
                        zl4Var.f();
                    }
                    j = 0;
                }
                if (j7 <= j) {
                    j7 = j8;
                }
                zl4Var.O = j7;
                if (zl4Var.K < zl4Var.e) {
                    zl4Var.d();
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
                qx1 qx1Var = (qx1) this.e;
                String str3 = LaunchActivity.I1;
                TLRPC.TL_forumTopic g = wp7.w1(launchActivity.S).m4.g(j9, j10);
                StringBuilder o = g09.o(j9, "LaunchActivity openForum after load ", " ");
                o.append(j10);
                o.append(" TL_forumTopic ");
                o.append(g);
                lk4.b(o.toString());
                if (launchActivity.s0 != null) {
                    ix4.a(qx1Var, ls7.a(-j9, j10));
                    ((ActionBarLayout) launchActivity.O()).S(qx1Var);
                    return;
                }
                return;
            case 6:
                ((om6) this.d).m(this.b, (TLRPC.TL_textWithEntities) this.e, this.c);
                return;
            case 7:
                c57 c57Var = (c57) this.d;
                long j11 = this.b;
                long j12 = this.c;
                TLRPC.Message message = (TLRPC.Message) this.e;
                dv6 dv6Var = c57Var.y1;
                dv6 dv6Var2 = (dv6) c57Var.x1.f(j11);
                TLRPC.DraftMessage draftMessage = dv6Var2 != null ? (TLRPC.DraftMessage) dv6Var2.f(j12) : null;
                if (draftMessage == null || (inputReplyTo = draftMessage.reply_to) == null || inputReplyTo.reply_to_msg_id != message.id) {
                    return;
                }
                dv6 dv6Var3 = (dv6) dv6Var.f(j11);
                dv6 dv6Var4 = dv6Var3;
                if (dv6Var3 == null) {
                    dv6 dv6Var5 = new dv6();
                    dv6Var.k(j11, dv6Var5);
                    dv6Var4 = dv6Var5;
                }
                dv6Var4.k(j12, message);
                SerializedData serializedData = new SerializedData(message.getObjectSize());
                message.serializeToStream(serializedData);
                SharedPreferences.Editor edit = c57Var.z1.edit();
                if (j12 == 0) {
                    sb = cz6.m(j11, "r_");
                } else {
                    StringBuilder o2 = g09.o(j11, "rt_", "_");
                    o2.append(j12);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                c57Var.getNotificationCenter().k(88, Long.valueOf(j11));
                serializedData.cleanup();
                return;
            case 8:
                ((c57) this.d).T0(this.b, this.c, (ArrayList) this.e, false);
                return;
            case 9:
                ((ms7) this.d).getMessagesController().Y(null, null, null, this.b, true, 1, false, this.c, (g3d) this.e, 0);
                return;
            case 10:
                ((ms7) this.d).getMessagesController().x3(this.b, (TLRPC.InputPeer) this.e, this.c);
                return;
            case 11:
                ms7 ms7Var = (ms7) this.d;
                long j13 = this.b;
                long j14 = this.c;
                wp1 wp1Var = (wp1) this.e;
                ?? r7 = "SELECT MIN(+mid) FROM messages_v2 WHERE uid = ";
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = ms7Var.b;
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
                            int intValue = sQLiteCursor.next() ? sQLiteCursor.intValue(i) : 0;
                            sQLiteCursor.dispose();
                            an.h3(new jr7((Object) wp1Var, intValue, (byte) 1));
                        } catch (Exception e) {
                            e = e;
                            z4 = true;
                            ms7Var.p(e, z4);
                            if (sQLiteCursor == null) {
                                return;
                            }
                            sQLiteCursor.dispose();
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (r7 != 0) {
                            r7.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z4 = true;
                    sQLiteCursor = null;
                } catch (Throwable th2) {
                    th = th2;
                    r7 = 0;
                    if (r7 != 0) {
                    }
                    throw th;
                }
                sQLiteCursor.dispose();
                return;
            case 12:
                d58 d58Var = (d58) this.d;
                long j15 = this.b;
                long j16 = this.c;
                TLRPC.PeerNotifySettings peerNotifySettings = (TLRPC.PeerNotifySettings) this.e;
                String p = o48.p(j15, j16, true);
                int i7 = d58Var.a;
                wp7 w1 = wp7.w1(i7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i7);
                ms7 b0 = ms7.b0(i7);
                o48 n = o48.n(i7);
                int g2 = cz6.g("notify2_", p, d58Var.b(), -1);
                int g3 = cz6.g("notifyuntil_", p, d58Var.b(), 0);
                SharedPreferences.Editor edit2 = d58Var.b().edit();
                if ((peerNotifySettings.flags & 2) != 0) {
                    edit2.putBoolean(w50.i("silent_", p), peerNotifySettings.silent);
                } else {
                    edit2.remove("silent_" + p);
                }
                if ((peerNotifySettings.flags & 64) != 0) {
                    edit2.putBoolean(w50.i("stories_", p), !peerNotifySettings.stories_muted);
                } else {
                    edit2.remove("stories_" + p);
                }
                TLRPC.Dialog dialog = j16 == 0 ? (TLRPC.Dialog) w1.W.f(j15) : null;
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
                    if (j16 == 0) {
                        b0.K1(j15, 0L);
                    }
                } else {
                    if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime()) {
                        if (peerNotifySettings.mute_until <= connectionsManager.getCurrentTime() + 31536000) {
                            if (g2 == 3 && g3 == peerNotifySettings.mute_until) {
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
                        if (j16 == 0) {
                            b0.K1(j15, (i3 << 32) | 1);
                            n.N(j15);
                        }
                        d58Var.a(peerNotifySettings.android_sound, edit2, j15, j16, 0);
                        edit2.apply();
                        if (z6) {
                            return;
                        }
                        an.h3(new e28(d58Var, (byte) 2));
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
                    if (j16 == 0) {
                        b0.K1(j15, 0L);
                    }
                }
                z6 = z5;
                d58Var.a(peerNotifySettings.android_sound, edit2, j15, j16, 0);
                edit2.apply();
                if (z6) {
                }
                break;
            case 13:
                y5a y5aVar = (y5a) this.d;
                u5a u5aVar = (u5a) this.e;
                long j17 = this.b;
                long j18 = this.c;
                synchronized (y5aVar.g) {
                    if (u5aVar.d || u5aVar.e) {
                        return;
                    }
                    ((lmd) y5aVar.e).a(u5aVar.a, u5aVar.b, j17, j18);
                    return;
                }
            case 14:
                uea ueaVar = (uea) this.d;
                long j19 = this.b;
                TLRPC.EncryptedChat encryptedChat3 = (TLRPC.EncryptedChat) this.e;
                long j20 = this.c;
                try {
                    if (encryptedChat3.admin_id == ueaVar.getUserConfig().e() && (j19 & 1) == 0) {
                        j19++;
                    }
                    if (j19 <= j20) {
                        int i8 = (int) j19;
                        int i9 = (int) j20;
                        SQLiteDatabase sQLiteDatabase2 = ueaVar.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid FROM requested_holes WHERE uid = " + encryptedChat3.id + " AND ((seq_out_start >= " + i8 + " AND " + i8 + " <= seq_out_end) OR (seq_out_start >= " + i9 + " AND " + i9 + " <= seq_out_end))", new Object[0]);
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (next) {
                            return;
                        }
                        long E = cm3.E(encryptedChat3.id);
                        SparseArray sparseArray = new SparseArray();
                        ArrayList arrayList2 = new ArrayList();
                        while (j19 <= j20) {
                            sparseArray.put((int) j19, null);
                            j19 += 2;
                        }
                        SQLiteDatabase sQLiteDatabase3 = ueaVar.getMessagesStorage().b;
                        Locale locale4 = Locale.US;
                        ?? queryFinalized3 = sQLiteDatabase3.queryFinalized("SELECT m.data, r.random_id, s.seq_in, s.seq_out, m.ttl, s.mid FROM messages_seq as s LEFT JOIN randoms_v2 as r ON r.mid = s.mid LEFT JOIN messages_v2 as m ON m.mid = s.mid WHERE m.uid = " + E + " AND m.out = 1 AND s.seq_out >= " + i8 + " AND s.seq_out <= " + i9 + " ORDER BY seq_out ASC", new Object[0]);
                        while (queryFinalized3.next()) {
                            long longValue = queryFinalized3.longValue(1);
                            if (longValue == 0) {
                                longValue = Utilities.b.nextLong();
                            }
                            int intValue2 = queryFinalized3.intValue(2);
                            int intValue3 = queryFinalized3.intValue(3);
                            int intValue4 = queryFinalized3.intValue(5);
                            TLRPC.EncryptedChat encryptedChat4 = encryptedChat3;
                            ?? byteBufferValue = queryFinalized3.byteBufferValue(r10);
                            if (byteBufferValue != 0) {
                                c = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r10), r10);
                                i4 = i8;
                                i5 = i9;
                                c.readAttachPath(byteBufferValue, ueaVar.getUserConfig().n);
                                byteBufferValue.reuse();
                                c.random_id = longValue;
                                c.dialog_id = E;
                                c.seq_in = intValue2;
                                c.seq_out = intValue3;
                                j2 = E;
                                c.ttl = queryFinalized3.intValue(4);
                                i6 = intValue3;
                                encryptedChat2 = encryptedChat4;
                            } else {
                                i4 = i8;
                                i5 = i9;
                                j2 = E;
                                encryptedChat2 = encryptedChat4;
                                i6 = intValue3;
                                c = ueaVar.c(intValue4, i6, intValue2, longValue, encryptedChat2);
                            }
                            arrayList2.add(c);
                            sparseArray.remove(i6);
                            encryptedChat3 = encryptedChat2;
                            E = j2;
                            i8 = i4;
                            i9 = i5;
                            r10 = 0;
                        }
                        TLRPC.EncryptedChat encryptedChat5 = encryptedChat3;
                        int i10 = i8;
                        int i11 = i9;
                        queryFinalized3.dispose();
                        if (sparseArray.size() != 0) {
                            int i12 = 0;
                            while (i12 < sparseArray.size()) {
                                int keyAt = sparseArray.keyAt(i12);
                                arrayList2.add(ueaVar.c(ueaVar.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), encryptedChat5));
                                i12++;
                                encryptedChat5 = encryptedChat5;
                            }
                            encryptedChat = encryptedChat5;
                            ueaVar.getUserConfig().u(false);
                        } else {
                            encryptedChat = encryptedChat5;
                        }
                        Collections.sort(arrayList2, new ev7((byte) 29));
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(encryptedChat);
                        an.h3(new rea(ueaVar, arrayList2, (byte) 0));
                        xoa sendMessagesHelper = ueaVar.getSendMessagesHelper();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        sendMessagesHelper.getClass();
                        an.h3(new fl7((Object) sendMessagesHelper, (Object) arrayList4, (Object) arrayList5, (Object) arrayList3, (Object) arrayList2, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = ueaVar.getMessagesStorage().b;
                        Locale locale5 = Locale.US;
                        sQLiteDatabase4.executeFast("REPLACE INTO requested_holes VALUES(" + encryptedChat.id + ", " + i10 + ", " + i11 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    lk4.g(e3, true);
                    return;
                }
            case 15:
                hdb hdbVar = (hdb) this.d;
                mhb mhbVar = new mhb(hdbVar.getContext(), hdbVar.K0, this.b, 11, null, new oh9((Object) hdbVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 5), 0L);
                mhbVar.setOnDismissListener(new wab(hdbVar, b));
                mhbVar.show();
                return;
            case 16:
                a();
                return;
            default:
                m7b m7bVar = (m7b) this.d;
                String str4 = (String) this.e;
                long j21 = this.b;
                long j22 = this.c;
                oke okeVar = (oke) m7bVar.c;
                String str5 = ufe.a;
                ef3 ef3Var2 = ((md4) okeVar).a.s;
                nl U2 = ef3Var2.U();
                ef3Var2.V(U2, 1016, new af3(U2, str4, j22, j21));
                return;
        }
    }

    public /* synthetic */ e60(Object obj, long j, TLObject tLObject, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = tLObject;
        this.c = j2;
    }

    public /* synthetic */ e60(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = j2;
    }
}
