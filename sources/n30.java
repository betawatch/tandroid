// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n30(Object obj, long j, long j2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:233:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0785  */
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
        boolean z4;
        SQLiteCursor sQLiteCursor;
        int i;
        SQLiteCursor queryFinalized;
        boolean z5;
        int i2;
        int i3;
        SparseArray sparseArray;
        ArrayList arrayList;
        TLRPC.TL_messageService c;
        nbb nbbVar;
        cn3 cn3Var;
        int i4;
        int i5 = 3;
        int i6 = 2;
        int i7 = 1;
        int i8 = 0;
        switch (this.a) {
            case 0:
                uh2 uh2Var = (uh2) this.d;
                String str = (String) this.e;
                long j2 = this.b;
                long j3 = this.c;
                o30 o30Var = (o30) uh2Var.c;
                String str2 = egc.a;
                qa3 qa3Var = ((y64) o30Var).a.s;
                uj U = qa3Var.U();
                qa3Var.V(U, 1008, new ru2(U, str, j3, j2));
                return;
            case 1:
                ((xc2) this.d).e(this.b, this.c, (HashSet) this.e);
                return;
            case 2:
                gk3 gk3Var = (gk3) this.d;
                long j4 = this.b;
                long j5 = this.c;
                r3c r3cVar = (r3c) this.e;
                if (gk3Var.E2 == null) {
                    gk3Var.finishFragment();
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(th7.a(j4, j5));
                gk3Var.E2.q(gk3Var, arrayList2, null, false, gk3Var.L2, gk3Var.M2, gk3Var.N2, r3cVar);
                if (gk3Var.k2) {
                    gk3Var.E2 = null;
                    return;
                }
                return;
            case 3:
                pe4 pe4Var = (pe4) this.d;
                Float f = (Float) this.e;
                long j6 = this.b;
                long j7 = this.c;
                boolean[] zArr = pe4Var.R;
                if (f != null && pe4Var.G != 0 && j6 == 0) {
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
                                pe4Var.G = (long) (j7 / f.floatValue());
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
                if (pe4Var.G == 0 || j6 == 0) {
                    j = 0;
                } else {
                    pe4Var.G = 0L;
                    pe4Var.t = j6;
                    pe4Var.a();
                    if (!pe4Var.P && pe4Var.J) {
                        pe4Var.f();
                    }
                    j = 0;
                }
                if (j6 <= j) {
                    j6 = j7;
                }
                pe4Var.O = j6;
                if (pe4Var.K < pe4Var.e) {
                    pe4Var.d();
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
                cv1 cv1Var = (cv1) this.e;
                String str3 = LaunchActivity.C1;
                TLRPC.TL_forumTopic f2 = ef7.s1(launchActivity.P).h4.f(j8, j9);
                StringBuilder o = tn8.o(j8, "LaunchActivity openForum after load ", " ");
                o.append(j9);
                o.append(" TL_forumTopic ");
                o.append(f2);
                ed4.b(o.toString());
                if (launchActivity.p0 != null) {
                    up4.a(cv1Var, th7.a(-j8, j9));
                    ((ActionBarLayout) launchActivity.N()).S(cv1Var);
                    return;
                }
                return;
            case 6:
                ((xb6) this.d).m(this.b, (TLRPC.TL_textWithEntities) this.e, this.c);
                return;
            case 7:
                qu6 qu6Var = (qu6) this.d;
                long j10 = this.b;
                long j11 = this.c;
                TLRPC.Message message = (TLRPC.Message) this.e;
                ik6 ik6Var = qu6Var.v1;
                ik6 ik6Var2 = (ik6) qu6Var.u1.f(j10);
                TLRPC.DraftMessage draftMessage = ik6Var2 != null ? (TLRPC.DraftMessage) ik6Var2.f(j11) : null;
                if (draftMessage == null || (inputReplyTo = draftMessage.reply_to) == null || inputReplyTo.reply_to_msg_id != message.id) {
                    return;
                }
                ik6 ik6Var3 = (ik6) ik6Var.f(j10);
                ik6 ik6Var4 = ik6Var3;
                if (ik6Var3 == null) {
                    ik6 ik6Var5 = new ik6();
                    ik6Var.k(j10, ik6Var5);
                    ik6Var4 = ik6Var5;
                }
                ik6Var4.k(j11, message);
                SerializedData serializedData = new SerializedData(message.getObjectSize());
                message.serializeToStream(serializedData);
                SharedPreferences.Editor edit = qu6Var.w1.edit();
                if (j11 == 0) {
                    sb = uv6.n(j10, "r_");
                } else {
                    StringBuilder o2 = tn8.o(j10, "rt_", "_");
                    o2.append(j11);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                qu6Var.getNotificationCenter().k(86, Long.valueOf(j10));
                serializedData.cleanup();
                return;
            case 8:
                ((qu6) this.d).S0(this.b, this.c, (ArrayList) this.e, false);
                return;
            case 9:
                ((uh7) this.d).getMessagesController().Y(null, null, null, this.b, true, 1, false, this.c, (TLRPC.TL_messages_deleteScheduledMessages) this.e, 0);
                return;
            case 10:
                ((uh7) this.d).getMessagesController().s3(this.b, (TLRPC.InputPeer) this.e, this.c);
                return;
            case 11:
                uh7 uh7Var = (uh7) this.d;
                long j12 = this.b;
                long j13 = this.c;
                en1 en1Var = (en1) this.e;
                SQLiteCursor sQLiteCursor2 = (j12 > 0L ? 1 : (j12 == 0L ? 0 : -1));
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = uh7Var.b;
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
                            hl.d3(new yg7((Object) en1Var, intValue, (byte) 0));
                        } catch (Exception e) {
                            e = e;
                            z4 = true;
                            uh7Var.p(e, z4);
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
                    z4 = true;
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
                zs7 zs7Var = (zs7) this.d;
                long j14 = this.b;
                long j15 = this.c;
                TLRPC.PeerNotifySettings peerNotifySettings = (TLRPC.PeerNotifySettings) this.e;
                String p = ls7.p(j14, j15, true);
                int i9 = zs7Var.a;
                ef7 s1 = ef7.s1(i9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i9);
                uh7 a0 = uh7.a0(i9);
                ls7 n = ls7.n(i9);
                int g = uv6.g("notify2_", p, zs7Var.b(), -1);
                int g2 = uv6.g("notifyuntil_", p, zs7Var.b(), 0);
                SharedPreferences.Editor edit2 = zs7Var.b().edit();
                if ((peerNotifySettings.flags & 2) != 0) {
                    edit2.putBoolean(b00.i("silent_", p), peerNotifySettings.silent);
                } else {
                    edit2.remove("silent_" + p);
                }
                if ((peerNotifySettings.flags & 64) != 0) {
                    edit2.putBoolean(b00.i("stories_", p), !peerNotifySettings.stories_muted);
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
                } else if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime()) {
                    if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                        if (g != 2) {
                            edit2.putInt("notify2_" + p, 2);
                            if (dialog != null) {
                                dialog.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        i3 = 0;
                    } else {
                        if (g == 3 && g2 == peerNotifySettings.mute_until) {
                            z5 = false;
                        } else {
                            edit2.putInt("notify2_" + p, 3);
                            edit2.putInt("notifyuntil_" + p, peerNotifySettings.mute_until);
                            if (dialog != null) {
                                dialog.notify_settings.mute_until = 0;
                            }
                            z5 = true;
                        }
                        i3 = peerNotifySettings.mute_until;
                    }
                    if (j15 == 0) {
                        a0.G1(j14, (i3 << 32) | 1);
                        n.N(j14);
                    }
                } else {
                    if (g == 0 || g == 1) {
                        z5 = false;
                    } else {
                        if (dialog != null) {
                            TLRPC.PeerNotifySettings peerNotifySettings2 = dialog.notify_settings;
                            i2 = 0;
                            peerNotifySettings2.mute_until = 0;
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
                zs7Var.a(peerNotifySettings.android_sound, edit2, j14, j15, 0);
                edit2.apply();
                if (z5) {
                    hl.d3(new qg7(zs7Var, (byte) 13));
                    return;
                }
                return;
            case 13:
                at9 at9Var = (at9) this.d;
                ws9 ws9Var = (ws9) this.e;
                long j16 = this.b;
                long j17 = this.c;
                synchronized (at9Var.g) {
                    if (ws9Var.d || ws9Var.e) {
                        return;
                    }
                    ((eob) at9Var.e).a(ws9Var.a, ws9Var.b, j16, j17);
                    return;
                }
            case 14:
                Object obj = null;
                o1a o1aVar = (o1a) this.d;
                long j18 = this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.e;
                long j19 = this.c;
                try {
                    if (encryptedChat.admin_id == o1aVar.getUserConfig().e() && (j18 & 1) == 0) {
                        j18++;
                    }
                    if (j18 <= j19) {
                        int i10 = (int) j18;
                        int i11 = (int) j19;
                        SQLiteDatabase sQLiteDatabase2 = o1aVar.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid FROM requested_holes WHERE uid = " + encryptedChat.id + " AND ((seq_out_start >= " + i10 + " AND " + i10 + " <= seq_out_end) OR (seq_out_start >= " + i11 + " AND " + i11 + " <= seq_out_end))", new Object[0]);
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (next) {
                            return;
                        }
                        long E = ig3.E(encryptedChat.id);
                        SparseArray sparseArray2 = new SparseArray();
                        ArrayList arrayList3 = new ArrayList();
                        while (j18 <= j19) {
                            sparseArray2.put((int) j18, obj);
                            j18 += 2;
                            obj = null;
                        }
                        SQLiteDatabase sQLiteDatabase3 = o1aVar.getMessagesStorage().b;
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
                                TLdeserialize.readAttachPath(byteBufferValue, o1aVar.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.random_id = j20;
                                TLdeserialize.dialog_id = E;
                                TLdeserialize.seq_in = intValue2;
                                TLdeserialize.seq_out = intValue3;
                                TLdeserialize.ttl = queryFinalized3.intValue(4);
                                c = TLdeserialize;
                                o1aVar = o1aVar;
                                arrayList = arrayList3;
                                sparseArray = sparseArray3;
                            } else {
                                sparseArray = sparseArray3;
                                arrayList = arrayList3;
                                c = o1aVar.c(intValue4, intValue3, intValue2, j20, encryptedChat);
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
                                arrayList4.add(o1aVar.c(o1aVar.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), encryptedChat));
                            }
                            o1aVar.getUserConfig().u(false);
                        }
                        Collections.sort(arrayList4, new xo7((byte) 21));
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(encryptedChat);
                        hl.d3(new m1a(o1aVar, arrayList4, (byte) 0));
                        kba sendMessagesHelper = o1aVar.getSendMessagesHelper();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sendMessagesHelper.getClass();
                        hl.d3(new ib7((Object) sendMessagesHelper, (Object) arrayList6, (Object) arrayList7, (Object) arrayList5, (Object) arrayList4, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = o1aVar.getMessagesStorage().b;
                        Locale locale5 = Locale.US;
                        sQLiteDatabase4.executeFast("REPLACE INTO requested_holes VALUES(" + encryptedChat.id + ", " + i10 + ", " + i11 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    ed4.g(e3, true);
                    return;
                }
            case 15:
                sya syaVar = (sya) this.d;
                x2b x2bVar = new x2b(syaVar.getContext(), syaVar.J0, this.b, 11, null, new n49((Object) syaVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 5), 0L);
                x2bVar.setOnDismissListener(new nwa(syaVar, (byte) 1));
                x2bVar.show();
                return;
            case 16:
                nbb nbbVar2 = (nbb) this.d;
                long j21 = this.b;
                long j22 = this.c;
                lbb lbbVar = (lbb) this.e;
                try {
                    long[] jArr = {j21};
                    long[] jArr2 = nbb.y;
                    int i13 = 0;
                    cn3 cn3Var2 = null;
                    while (true) {
                        if (i13 < i6) {
                            try {
                                long j23 = jArr2[i13];
                                int i14 = (j22 <= j21 || j22 > (j21 + j23) + 500) ? i8 : i7;
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                long[] jArr3 = jArr;
                                float[] b = nbb.b(lbbVar, j21, i14 != 0 ? j22 : j21 + j23, jArr3, nbbVar2);
                                lbb lbbVar2 = lbbVar;
                                nbbVar = nbbVar2;
                                int i15 = i8;
                                float f3 = 0.0f;
                                while (true) {
                                    if (b != null) {
                                        i4 = i8;
                                        try {
                                            if (i15 < b.length) {
                                                f3 = Math.max(f3, Math.abs(b[i15]));
                                                i15 += 7;
                                                i8 = i4;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            cn3Var = cn3Var2;
                                            Log.e("Dictation", "captions: can't hear the video", th);
                                            ed4.g(th, true);
                                            hl.d3(new u0b(nbbVar, cn3Var, (byte) 26));
                                            return;
                                        }
                                    } else {
                                        i4 = i8;
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("captions: ");
                                sb2.append(b == null ? "no audio" : (b.length / 16) + " ms of audio (peak " + Math.round(f3 * 100.0f) + "%)");
                                sb2.append(" from ");
                                sb2.append(j21);
                                sb2.append(" ms, decoded in ");
                                sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                sb2.append(" ms");
                                Log.d("Dictation", sb2.toString());
                                if (b != null && !nbbVar.h) {
                                    an3[] an3VarArr = DictationAsr.a;
                                    DictationLid.a(a.b);
                                    cn3 Y = DictationAsr.Y(null);
                                    if (Y == null || b.length == 0 || (cn3Var2 = DictationAsr.r(b, Y)) == Y) {
                                        cn3Var2 = null;
                                    }
                                    if (cn3Var2 == null && i14 == 0 && b.length / 16 >= j23 - 2000) {
                                        i13++;
                                        nbbVar2 = nbbVar;
                                        lbbVar = lbbVar2;
                                        jArr = jArr3;
                                        i8 = i4;
                                        i6 = 2;
                                        i7 = 1;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                nbbVar = nbbVar2;
                            }
                        } else {
                            nbbVar = nbbVar2;
                        }
                    }
                    cn3Var = cn3Var2;
                } catch (Throwable th5) {
                    th = th5;
                    nbbVar = nbbVar2;
                    cn3Var = null;
                }
                try {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("captions: ");
                    sb3.append(cn3Var != null ? "can be made, " + cn3Var : "can't be made (no speech in a language with a model)");
                    Log.d("Dictation", sb3.toString());
                } catch (Throwable th6) {
                    th = th6;
                    Log.e("Dictation", "captions: can't hear the video", th);
                    ed4.g(th, true);
                    hl.d3(new u0b(nbbVar, cn3Var, (byte) 26));
                    return;
                }
                hl.d3(new u0b(nbbVar, cn3Var, (byte) 26));
                return;
            default:
                gbb gbbVar = (gbb) this.d;
                String str4 = (String) this.e;
                long j24 = this.b;
                long j25 = this.c;
                ujc ujcVar = (ujc) gbbVar.c;
                String str5 = egc.a;
                qa3 qa3Var2 = ((y64) ujcVar).a.s;
                uj U2 = qa3Var2.U();
                qa3Var2.V(U2, 1016, new ma3(U2, str4, j25, j24));
                return;
        }
    }

    public /* synthetic */ n30(Object obj, long j, TLObject tLObject, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = tLObject;
        this.c = j2;
    }

    public /* synthetic */ n30(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = j2;
    }
}
