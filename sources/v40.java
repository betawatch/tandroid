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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class v40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ v40(Object obj, long j, long j2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x079c  */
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
        int i2;
        int i3;
        SparseArray sparseArray;
        ArrayList arrayList;
        TLRPC.TL_messageService c;
        zfb zfbVar;
        wo3 wo3Var;
        byte b;
        boolean z5;
        int i4 = 3;
        int i5 = 2;
        byte b2 = 1;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                jj2 jj2Var = (jj2) this.d;
                String str = (String) this.e;
                long j2 = this.b;
                long j3 = this.c;
                w40 w40Var = (w40) jj2Var.c;
                String str2 = nkc.a;
                lc3 lc3Var = ((v84) w40Var).a.s;
                nk U = lc3Var.U();
                lc3Var.V(U, 1008, new lw2(U, str, j3, j2));
                return;
            case 1:
                ((me2) this.d).e(this.b, this.c, (HashSet) this.e);
                return;
            case 2:
                am3 am3Var = (am3) this.d;
                long j4 = this.b;
                long j5 = this.c;
                z7c z7cVar = (z7c) this.e;
                if (am3Var.E2 == null) {
                    am3Var.finishFragment();
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(yk7.a(j4, j5));
                am3Var.E2.t(am3Var, arrayList2, null, false, am3Var.L2, am3Var.M2, am3Var.N2, z7cVar);
                if (am3Var.k2) {
                    am3Var.E2 = null;
                    return;
                }
                return;
            case 3:
                xg4 xg4Var = (xg4) this.d;
                Float f = (Float) this.e;
                long j6 = this.b;
                long j7 = this.c;
                boolean[] zArr = xg4Var.R;
                if (f != null && xg4Var.G != 0 && j6 == 0) {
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
                                xg4Var.G = (long) (j7 / f.floatValue());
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
                if (xg4Var.G == 0 || j6 == 0) {
                    j = 0;
                } else {
                    xg4Var.G = 0L;
                    xg4Var.t = j6;
                    xg4Var.a();
                    if (!xg4Var.P && xg4Var.J) {
                        xg4Var.f();
                    }
                    j = 0;
                }
                if (j6 <= j) {
                    j6 = j7;
                }
                xg4Var.O = j6;
                if (xg4Var.K < xg4Var.e) {
                    xg4Var.d();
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
                hw1 hw1Var = (hw1) this.e;
                String str3 = LaunchActivity.D1;
                TLRPC.TL_forumTopic f2 = li7.s1(launchActivity.P).j4.f(j8, j9);
                StringBuilder o = zr8.o(j8, "LaunchActivity openForum after load ", " ");
                o.append(j9);
                o.append(" TL_forumTopic ");
                o.append(f2);
                lf4.b(o.toString());
                if (launchActivity.p0 != null) {
                    zr4.a(hw1Var, yk7.a(-j8, j9));
                    ((ActionBarLayout) launchActivity.N()).R(hw1Var);
                    return;
                }
                return;
            case 6:
                ((jf6) this.d).m(this.b, (TLRPC.TL_textWithEntities) this.e, this.c);
                return;
            case 7:
                rx6 rx6Var = (rx6) this.d;
                long j10 = this.b;
                long j11 = this.c;
                TLRPC.Message message = (TLRPC.Message) this.e;
                vn6 vn6Var = rx6Var.v1;
                vn6 vn6Var2 = (vn6) rx6Var.u1.f(j10);
                TLRPC.DraftMessage draftMessage = vn6Var2 != null ? (TLRPC.DraftMessage) vn6Var2.f(j11) : null;
                if (draftMessage == null || (inputReplyTo = draftMessage.reply_to) == null || inputReplyTo.reply_to_msg_id != message.id) {
                    return;
                }
                vn6 vn6Var3 = (vn6) vn6Var.f(j10);
                vn6 vn6Var4 = vn6Var3;
                if (vn6Var3 == null) {
                    vn6 vn6Var5 = new vn6();
                    vn6Var.k(j10, vn6Var5);
                    vn6Var4 = vn6Var5;
                }
                vn6Var4.k(j11, message);
                SerializedData serializedData = new SerializedData(message.getObjectSize());
                message.serializeToStream(serializedData);
                SharedPreferences.Editor edit = rx6Var.w1.edit();
                if (j11 == 0) {
                    sb = xz6.n(j10, "r_");
                } else {
                    StringBuilder o2 = zr8.o(j10, "rt_", "_");
                    o2.append(j11);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                rx6Var.getNotificationCenter().k(88, Long.valueOf(j10));
                serializedData.cleanup();
                return;
            case 8:
                ((rx6) this.d).S0(this.b, this.c, (ArrayList) this.e, false);
                return;
            case 9:
                ((zk7) this.d).getMessagesController().Y(null, null, null, this.b, true, 1, false, this.c, (TLRPC.TL_messages_deleteScheduledMessages) this.e, 0);
                return;
            case 10:
                ((zk7) this.d).getMessagesController().s3(this.b, (TLRPC.InputPeer) this.e, this.c);
                return;
            case 11:
                zk7 zk7Var = (zk7) this.d;
                long j12 = this.b;
                long j13 = this.c;
                lo1 lo1Var = (lo1) this.e;
                SQLiteCursor sQLiteCursor2 = (j12 > 0L ? 1 : (j12 == 0L ? 0 : -1));
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = zk7Var.b;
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
                            am.f3(new jh7((Object) lo1Var, intValue, (byte) 2));
                        } catch (Exception e) {
                            e = e;
                            zk7Var.p(e, true);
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
                dx7 dx7Var = (dx7) this.d;
                long j14 = this.b;
                long j15 = this.c;
                TLRPC.PeerNotifySettings peerNotifySettings = (TLRPC.PeerNotifySettings) this.e;
                String p = pw7.p(j14, j15, true);
                int i6 = dx7Var.a;
                li7 s1 = li7.s1(i6);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                zk7 a0 = zk7.a0(i6);
                pw7 n = pw7.n(i6);
                int g = xz6.g("notify2_", p, dx7Var.b(), -1);
                int g2 = xz6.g("notifyuntil_", p, dx7Var.b(), 0);
                SharedPreferences.Editor edit2 = dx7Var.b().edit();
                if ((peerNotifySettings.flags & 2) != 0) {
                    edit2.putBoolean(j10.i("silent_", p), peerNotifySettings.silent);
                } else {
                    edit2.remove("silent_" + p);
                }
                if ((peerNotifySettings.flags & 64) != 0) {
                    edit2.putBoolean(j10.i("stories_", p), !peerNotifySettings.stories_muted);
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
                } else if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime()) {
                    if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                        if (g != 2) {
                            edit2.putInt("notify2_" + p, 2);
                            if (dialog != null) {
                                dialog.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i3 = 0;
                    } else {
                        if (g == 3 && g2 == peerNotifySettings.mute_until) {
                            z4 = false;
                        } else {
                            edit2.putInt("notify2_" + p, 3);
                            edit2.putInt("notifyuntil_" + p, peerNotifySettings.mute_until);
                            if (dialog != null) {
                                dialog.notify_settings.mute_until = 0;
                            }
                            z4 = true;
                        }
                        i3 = peerNotifySettings.mute_until;
                    }
                    if (j15 == 0) {
                        a0.H1(j14, (i3 << 32) | 1);
                        n.N(j14);
                    }
                } else {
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
                dx7Var.a(peerNotifySettings.android_sound, edit2, j14, j15, 0);
                edit2.apply();
                if (z4) {
                    am.f3(new qa7(dx7Var, (byte) 23));
                    return;
                }
                return;
            case 13:
                ww9 ww9Var = (ww9) this.d;
                sw9 sw9Var = (sw9) this.e;
                long j16 = this.b;
                long j17 = this.c;
                synchronized (ww9Var.g) {
                    if (sw9Var.d || sw9Var.e) {
                        return;
                    }
                    ((qsb) ww9Var.e).a(sw9Var.a, sw9Var.b, j16, j17);
                    return;
                }
            case 14:
                Object obj = null;
                l5a l5aVar = (l5a) this.d;
                long j18 = this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.e;
                long j19 = this.c;
                try {
                    if (encryptedChat.admin_id == l5aVar.getUserConfig().e() && (j18 & 1) == 0) {
                        j18++;
                    }
                    if (j18 <= j19) {
                        int i7 = (int) j18;
                        int i8 = (int) j19;
                        SQLiteDatabase sQLiteDatabase2 = l5aVar.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid FROM requested_holes WHERE uid = " + encryptedChat.id + " AND ((seq_out_start >= " + i7 + " AND " + i7 + " <= seq_out_end) OR (seq_out_start >= " + i8 + " AND " + i8 + " <= seq_out_end))", new Object[0]);
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (next) {
                            return;
                        }
                        long E = fi3.E(encryptedChat.id);
                        SparseArray sparseArray2 = new SparseArray();
                        ArrayList arrayList3 = new ArrayList();
                        while (j18 <= j19) {
                            sparseArray2.put((int) j18, obj);
                            j18 += 2;
                            obj = null;
                        }
                        SQLiteDatabase sQLiteDatabase3 = l5aVar.getMessagesStorage().b;
                        Locale locale4 = Locale.US;
                        SQLiteCursor queryFinalized3 = sQLiteDatabase3.queryFinalized("SELECT m.data, r.random_id, s.seq_in, s.seq_out, m.ttl, s.mid FROM messages_seq as s LEFT JOIN randoms_v2 as r ON r.mid = s.mid LEFT JOIN messages_v2 as m ON m.mid = s.mid WHERE m.uid = " + E + " AND m.out = 1 AND s.seq_out >= " + i7 + " AND s.seq_out <= " + i8 + " ORDER BY seq_out ASC", new Object[0]);
                        while (queryFinalized3.next()) {
                            long longValue = queryFinalized3.longValue(1);
                            if (longValue == 0) {
                                longValue = Utilities.b.nextLong();
                            }
                            long j20 = longValue;
                            SparseArray sparseArray3 = sparseArray2;
                            int intValue2 = queryFinalized3.intValue(2);
                            int intValue3 = queryFinalized3.intValue(i4);
                            int intValue4 = queryFinalized3.intValue(5);
                            NativeByteBuffer byteBufferValue = queryFinalized3.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                TLdeserialize.readAttachPath(byteBufferValue, l5aVar.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.random_id = j20;
                                TLdeserialize.dialog_id = E;
                                TLdeserialize.seq_in = intValue2;
                                TLdeserialize.seq_out = intValue3;
                                TLdeserialize.ttl = queryFinalized3.intValue(4);
                                c = TLdeserialize;
                                l5aVar = l5aVar;
                                arrayList = arrayList3;
                                sparseArray = sparseArray3;
                            } else {
                                sparseArray = sparseArray3;
                                arrayList = arrayList3;
                                c = l5aVar.c(intValue4, intValue3, intValue2, j20, encryptedChat);
                            }
                            arrayList.add(c);
                            sparseArray.remove(intValue3);
                            sparseArray2 = sparseArray;
                            arrayList3 = arrayList;
                            i4 = 3;
                        }
                        SparseArray sparseArray4 = sparseArray2;
                        ArrayList arrayList4 = arrayList3;
                        queryFinalized3.dispose();
                        if (sparseArray4.size() != 0) {
                            for (int i9 = 0; i9 < sparseArray4.size(); i9++) {
                                int keyAt = sparseArray4.keyAt(i9);
                                arrayList4.add(l5aVar.c(l5aVar.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), encryptedChat));
                            }
                            l5aVar.getUserConfig().u(false);
                        }
                        Collections.sort(arrayList4, new or7((byte) 24));
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(encryptedChat);
                        am.f3(new j5a(l5aVar, arrayList4, (byte) 0));
                        ifa sendMessagesHelper = l5aVar.getSendMessagesHelper();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sendMessagesHelper.getClass();
                        am.f3(new ze7((Object) sendMessagesHelper, (Object) arrayList6, (Object) arrayList7, (Object) arrayList5, (Object) arrayList4, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = l5aVar.getMessagesStorage().b;
                        Locale locale5 = Locale.US;
                        sQLiteDatabase4.executeFast("REPLACE INTO requested_holes VALUES(" + encryptedChat.id + ", " + i7 + ", " + i8 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    lf4.g(e3, true);
                    return;
                }
            case 15:
                d3b d3bVar = (d3b) this.d;
                i7b i7bVar = new i7b(d3bVar.getContext(), d3bVar.H0, this.b, 11, null, new x89((Object) d3bVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 3), 0L);
                i7bVar.setOnDismissListener(new l0b(d3bVar, b3));
                i7bVar.show();
                return;
            case 16:
                zfb zfbVar2 = (zfb) this.d;
                long j21 = this.b;
                long j22 = this.c;
                xfb xfbVar = (xfb) this.e;
                try {
                    long[] jArr = {j21};
                    long[] jArr2 = zfb.y;
                    int i10 = 0;
                    wo3 wo3Var2 = null;
                    while (true) {
                        if (i10 < i5) {
                            try {
                                long j23 = jArr2[i10];
                                byte b4 = (j22 <= j21 || j22 > (j21 + j23) + 500) ? b3 : b2;
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                long[] jArr3 = jArr;
                                float[] b5 = zfb.b(xfbVar, j21, b4 != 0 ? j22 : j21 + j23, jArr3, zfbVar2);
                                xfb xfbVar2 = xfbVar;
                                zfbVar = zfbVar2;
                                int i11 = b3;
                                float f3 = 0.0f;
                                while (true) {
                                    if (b5 != null) {
                                        b = b3;
                                        try {
                                            if (i11 < b5.length) {
                                                f3 = Math.max(f3, Math.abs(b5[i11]));
                                                i11 += 7;
                                                b3 = b;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            wo3Var = wo3Var2;
                                            lf4.e("Dictation: captions: can't hear the video", th);
                                            am.f3(new sdb(zfbVar, wo3Var, (byte) 18));
                                            return;
                                        }
                                    } else {
                                        b = b3;
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Dictation: captions: ");
                                sb2.append(b5 == null ? "no audio" : (b5.length / 16) + " ms of audio (peak " + Math.round(f3 * 100.0f) + "%)");
                                sb2.append(" from ");
                                sb2.append(j21);
                                sb2.append(" ms, decoded in ");
                                sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                sb2.append(" ms");
                                lf4.b(sb2.toString());
                                if (b5 != null && !zfbVar.h) {
                                    uo3[] uo3VarArr = DictationAsr.a;
                                    Context context = a.b;
                                    ExecutorService executorService = DictationLid.a;
                                    uo3[] W = DictationAsr.W();
                                    int length = W.length;
                                    int i12 = b;
                                    while (true) {
                                        if (i12 < length) {
                                            uo3 uo3Var = W[i12];
                                            if (DictationAsr.B(uo3Var) && DictationAsr.I(uo3Var)) {
                                                z5 = 1;
                                            } else {
                                                i12++;
                                            }
                                        } else {
                                            z5 = b;
                                        }
                                    }
                                    DictationLid.a(context, z5, true);
                                    wo3 h0 = DictationAsr.h0(null);
                                    if (h0 == null || b5.length == 0 || (wo3Var2 = DictationAsr.s(b5, h0)) == h0) {
                                        wo3Var2 = null;
                                    }
                                    if (wo3Var2 == null && b4 == 0 && b5.length / 16 >= j23 - 2000) {
                                        i10++;
                                        zfbVar2 = zfbVar;
                                        xfbVar = xfbVar2;
                                        jArr = jArr3;
                                        b3 = b;
                                        i5 = 2;
                                        b2 = 1;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                zfbVar = zfbVar2;
                            }
                        } else {
                            zfbVar = zfbVar2;
                        }
                    }
                    wo3Var = wo3Var2;
                    try {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Dictation: captions: ");
                        sb3.append(wo3Var != null ? "can be made, " + wo3Var : "can't be made (no speech in a language with a model)");
                        lf4.b(sb3.toString());
                    } catch (Throwable th5) {
                        th = th5;
                        lf4.e("Dictation: captions: can't hear the video", th);
                        am.f3(new sdb(zfbVar, wo3Var, (byte) 18));
                        return;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    zfbVar = zfbVar2;
                    wo3Var = null;
                }
                am.f3(new sdb(zfbVar, wo3Var, (byte) 18));
                return;
            default:
                qec qecVar = (qec) this.d;
                String str4 = (String) this.e;
                long j24 = this.b;
                long j25 = this.c;
                eoc eocVar = (eoc) qecVar.c;
                String str5 = nkc.a;
                lc3 lc3Var2 = ((v84) eocVar).a.s;
                nk U2 = lc3Var2.U();
                lc3Var2.V(U2, 1016, new hc3(U2, str4, j25, j24));
                return;
        }
    }

    public /* synthetic */ v40(Object obj, long j, TLObject tLObject, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = tLObject;
        this.c = j2;
    }

    public /* synthetic */ v40(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = j2;
    }
}
