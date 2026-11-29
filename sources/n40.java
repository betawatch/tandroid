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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class n40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n40(Object obj, long j, long j2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:6|(3:7|8|9)|(19:11|12|(1:68)(1:16)|17|(1:19)(1:67)|20|21|(1:(2:23|(1:25)(1:26))(2:65|66))|27|(1:29)(1:64)|30|(3:34|(1:61)|(1:45))|47|48|49|(1:51)(1:56)|52|53|54)|72|47|48|49|(0)(0)|52|53|54) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0152, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:226:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0777  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0133 A[Catch: all -> 0x0152, TryCatch #2 {all -> 0x0152, blocks: (B:49:0x0129, B:51:0x0133, B:52:0x0147), top: B:48:0x0129 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0145  */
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
        int i2;
        int i3;
        SparseArray sparseArray;
        ArrayList arrayList;
        TLRPC.TL_messageService c;
        wn3 wn3Var;
        long[] jArr;
        long[] jArr2;
        int i4;
        wn3 wn3Var2;
        int i5;
        int i6 = 3;
        int i7 = 2;
        int i8 = 1;
        int i9 = 0;
        switch (this.a) {
            case 0:
                nz6 nz6Var = (nz6) this.d;
                String str = (String) this.e;
                long j2 = this.b;
                long j3 = this.c;
                o40 o40Var = (o40) nz6Var.c;
                String str2 = ifc.a;
                mb3 mb3Var = ((q74) o40Var).a.s;
                uk U = mb3Var.U();
                mb3Var.V(U, 1008, new mv2(U, str, j3, j2));
                return;
            case 1:
                ((ud2) this.d).e(this.b, this.c, (HashSet) this.e);
                return;
            case 2:
                bl3 bl3Var = (bl3) this.d;
                long j4 = this.b;
                long j5 = this.c;
                u2c u2cVar = (u2c) this.e;
                if (bl3Var.E2 == null) {
                    bl3Var.finishFragment();
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(mh7.a(j4, j5));
                bl3Var.E2.q(bl3Var, arrayList2, null, false, bl3Var.L2, bl3Var.M2, bl3Var.N2, u2cVar);
                if (bl3Var.k2) {
                    bl3Var.E2 = null;
                    return;
                }
                return;
            case 3:
                qe4 qe4Var = (qe4) this.d;
                Float f = (Float) this.e;
                long j6 = this.b;
                long j7 = this.c;
                boolean[] zArr = qe4Var.R;
                if (f != null && qe4Var.G != 0 && j6 == 0) {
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
                                qe4Var.G = (long) (j7 / f.floatValue());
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
                if (qe4Var.G == 0 || j6 == 0) {
                    j = 0;
                } else {
                    qe4Var.G = 0L;
                    qe4Var.t = j6;
                    qe4Var.a();
                    if (!qe4Var.P && qe4Var.J) {
                        qe4Var.f();
                    }
                    j = 0;
                }
                if (j6 <= j) {
                    j6 = j7;
                }
                qe4Var.O = j6;
                if (qe4Var.K < qe4Var.e) {
                    qe4Var.d();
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
                zv1 zv1Var = (zv1) this.e;
                String str3 = LaunchActivity.C1;
                TLRPC.TL_forumTopic f2 = ye7.t1(launchActivity.P).h4.f(j8, j9);
                StringBuilder o = um8.o(j8, "LaunchActivity openForum after load ", " ");
                o.append(j9);
                o.append(" TL_forumTopic ");
                o.append(f2);
                fd4.b(o.toString());
                if (launchActivity.p0 != null) {
                    up4.a(zv1Var, mh7.a(-j8, j9));
                    ((ActionBarLayout) launchActivity.N()).S(zv1Var);
                    return;
                }
                return;
            case 6:
                ((ob6) this.d).m(this.b, (TLRPC.TL_textWithEntities) this.e, this.c);
                return;
            case 7:
                iu6 iu6Var = (iu6) this.d;
                long j10 = this.b;
                long j11 = this.c;
                TLRPC.Message message = (TLRPC.Message) this.e;
                zj6 zj6Var = iu6Var.v1;
                zj6 zj6Var2 = (zj6) iu6Var.u1.f(j10);
                TLRPC.DraftMessage draftMessage = zj6Var2 != null ? (TLRPC.DraftMessage) zj6Var2.f(j11) : null;
                if (draftMessage == null || (inputReplyTo = draftMessage.reply_to) == null || inputReplyTo.reply_to_msg_id != message.id) {
                    return;
                }
                zj6 zj6Var3 = (zj6) zj6Var.f(j10);
                zj6 zj6Var4 = zj6Var3;
                if (zj6Var3 == null) {
                    zj6 zj6Var5 = new zj6();
                    zj6Var.k(j10, zj6Var5);
                    zj6Var4 = zj6Var5;
                }
                zj6Var4.k(j11, message);
                SerializedData serializedData = new SerializedData(message.getObjectSize());
                message.serializeToStream(serializedData);
                SharedPreferences.Editor edit = iu6Var.w1.edit();
                if (j11 == 0) {
                    sb = ow6.n(j10, "r_");
                } else {
                    StringBuilder o2 = um8.o(j10, "rt_", "_");
                    o2.append(j11);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                iu6Var.getNotificationCenter().k(86, Long.valueOf(j10));
                serializedData.cleanup();
                return;
            case 8:
                ((iu6) this.d).S0(this.b, this.c, (ArrayList) this.e, false);
                return;
            case 9:
                ((nh7) this.d).getMessagesController().Y(null, null, null, this.b, true, 1, false, this.c, (TLRPC.TL_messages_deleteScheduledMessages) this.e, 0);
                return;
            case 10:
                ((nh7) this.d).getMessagesController().t3(this.b, (TLRPC.InputPeer) this.e, this.c);
                return;
            case 11:
                nh7 nh7Var = (nh7) this.d;
                long j12 = this.b;
                long j13 = this.c;
                co1 co1Var = (co1) this.e;
                try {
                    SQLiteDatabase sQLiteDatabase = nh7Var.b;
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
                            hm.c3(new rg7((Object) co1Var, intValue, (byte) 0));
                        } catch (Exception e) {
                            e = e;
                            z4 = true;
                            nh7Var.p(e, z4);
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
                cs7 cs7Var = (cs7) this.d;
                long j14 = this.b;
                long j15 = this.c;
                TLRPC.PeerNotifySettings peerNotifySettings = (TLRPC.PeerNotifySettings) this.e;
                String p = nr7.p(j14, j15, true);
                int i10 = cs7Var.a;
                ye7 t1 = ye7.t1(i10);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i10);
                nh7 a0 = nh7.a0(i10);
                nr7 n = nr7.n(i10);
                int g = ow6.g("notify2_", p, cs7Var.b(), -1);
                int g2 = ow6.g("notifyuntil_", p, cs7Var.b(), 0);
                SharedPreferences.Editor edit2 = cs7Var.b().edit();
                if ((peerNotifySettings.flags & 2) != 0) {
                    edit2.putBoolean(b10.i("silent_", p), peerNotifySettings.silent);
                } else {
                    edit2.remove("silent_" + p);
                }
                if ((peerNotifySettings.flags & 64) != 0) {
                    edit2.putBoolean(b10.i("stories_", p), !peerNotifySettings.stories_muted);
                } else {
                    edit2.remove("stories_" + p);
                }
                TLRPC.Dialog dialog = j15 == 0 ? (TLRPC.Dialog) t1.R.f(j14) : null;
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
                cs7Var.a(peerNotifySettings.android_sound, edit2, j14, j15, 0);
                edit2.apply();
                if (z5) {
                    hm.c3(new c97(cs7Var, (byte) 14));
                    return;
                }
                return;
            case 13:
                bs9 bs9Var = (bs9) this.d;
                xr9 xr9Var = (xr9) this.e;
                long j16 = this.b;
                long j17 = this.c;
                synchronized (bs9Var.g) {
                    if (xr9Var.d || xr9Var.e) {
                        return;
                    }
                    ((inb) bs9Var.e).a(xr9Var.a, xr9Var.b, j16, j17);
                    return;
                }
            case 14:
                Object obj = null;
                p0a p0aVar = (p0a) this.d;
                long j18 = this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.e;
                long j19 = this.c;
                try {
                    if (encryptedChat.admin_id == p0aVar.getUserConfig().e() && (j18 & 1) == 0) {
                        j18++;
                    }
                    if (j18 <= j19) {
                        int i11 = (int) j18;
                        int i12 = (int) j19;
                        SQLiteDatabase sQLiteDatabase2 = p0aVar.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid FROM requested_holes WHERE uid = " + encryptedChat.id + " AND ((seq_out_start >= " + i11 + " AND " + i11 + " <= seq_out_end) OR (seq_out_start >= " + i12 + " AND " + i12 + " <= seq_out_end))", new Object[0]);
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (next) {
                            return;
                        }
                        long E = fh3.E(encryptedChat.id);
                        SparseArray sparseArray2 = new SparseArray();
                        ArrayList arrayList3 = new ArrayList();
                        while (j18 <= j19) {
                            sparseArray2.put((int) j18, obj);
                            j18 += 2;
                            obj = null;
                        }
                        SQLiteDatabase sQLiteDatabase3 = p0aVar.getMessagesStorage().b;
                        Locale locale4 = Locale.US;
                        SQLiteCursor queryFinalized3 = sQLiteDatabase3.queryFinalized("SELECT m.data, r.random_id, s.seq_in, s.seq_out, m.ttl, s.mid FROM messages_seq as s LEFT JOIN randoms_v2 as r ON r.mid = s.mid LEFT JOIN messages_v2 as m ON m.mid = s.mid WHERE m.uid = " + E + " AND m.out = 1 AND s.seq_out >= " + i11 + " AND s.seq_out <= " + i12 + " ORDER BY seq_out ASC", new Object[0]);
                        while (queryFinalized3.next()) {
                            long longValue = queryFinalized3.longValue(1);
                            if (longValue == 0) {
                                longValue = Utilities.b.nextLong();
                            }
                            long j20 = longValue;
                            SparseArray sparseArray3 = sparseArray2;
                            int intValue2 = queryFinalized3.intValue(2);
                            int intValue3 = queryFinalized3.intValue(i6);
                            int intValue4 = queryFinalized3.intValue(5);
                            NativeByteBuffer byteBufferValue = queryFinalized3.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                TLdeserialize.readAttachPath(byteBufferValue, p0aVar.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.random_id = j20;
                                TLdeserialize.dialog_id = E;
                                TLdeserialize.seq_in = intValue2;
                                TLdeserialize.seq_out = intValue3;
                                TLdeserialize.ttl = queryFinalized3.intValue(4);
                                c = TLdeserialize;
                                p0aVar = p0aVar;
                                arrayList = arrayList3;
                                sparseArray = sparseArray3;
                            } else {
                                sparseArray = sparseArray3;
                                arrayList = arrayList3;
                                c = p0aVar.c(intValue4, intValue3, intValue2, j20, encryptedChat);
                            }
                            arrayList.add(c);
                            sparseArray.remove(intValue3);
                            sparseArray2 = sparseArray;
                            arrayList3 = arrayList;
                            i6 = 3;
                        }
                        SparseArray sparseArray4 = sparseArray2;
                        ArrayList arrayList4 = arrayList3;
                        queryFinalized3.dispose();
                        if (sparseArray4.size() != 0) {
                            for (int i13 = 0; i13 < sparseArray4.size(); i13++) {
                                int keyAt = sparseArray4.keyAt(i13);
                                arrayList4.add(p0aVar.c(p0aVar.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), encryptedChat));
                            }
                            p0aVar.getUserConfig().u(false);
                        }
                        Collections.sort(arrayList4, new jo7((byte) 21));
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(encryptedChat);
                        hm.c3(new n0a(p0aVar, arrayList4, (byte) 0));
                        jaa sendMessagesHelper = p0aVar.getSendMessagesHelper();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sendMessagesHelper.getClass();
                        hm.c3(new cb7((Object) sendMessagesHelper, (Object) arrayList6, (Object) arrayList7, (Object) arrayList5, (Object) arrayList4, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = p0aVar.getMessagesStorage().b;
                        Locale locale5 = Locale.US;
                        sQLiteDatabase4.executeFast("REPLACE INTO requested_holes VALUES(" + encryptedChat.id + ", " + i11 + ", " + i12 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    fd4.g(e3, true);
                    return;
                }
            case 15:
                sxa sxaVar = (sxa) this.d;
                x1b x1bVar = new x1b(sxaVar.getContext(), sxaVar.J0, this.b, 11, null, new o39((Object) sxaVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 5), 0L);
                x1bVar.setOnDismissListener(new mva(sxaVar, (byte) 1));
                x1bVar.show();
                return;
            case 16:
                oab oabVar = (oab) this.d;
                long j21 = this.b;
                long j22 = this.c;
                mab mabVar = (mab) this.e;
                try {
                    jArr = new long[]{j21};
                    jArr2 = oab.y;
                    i4 = 0;
                    wn3Var2 = null;
                } catch (Throwable th3) {
                    th = th3;
                    wn3Var = null;
                }
                while (i4 < i7) {
                    try {
                        long j23 = jArr2[i4];
                        int i14 = (j22 <= j21 || j22 > (j21 + j23) + 500) ? i9 : i8;
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long[] jArr3 = jArr;
                        float[] b = oabVar.b(mabVar, j21, i14 != 0 ? j22 : j21 + j23, jArr3);
                        int i15 = i9;
                        float f3 = 0.0f;
                        while (true) {
                            if (b != null) {
                                i5 = i9;
                                if (i15 < b.length) {
                                    f3 = Math.max(f3, Math.abs(b[i15]));
                                    i15 += 7;
                                    i9 = i5;
                                }
                            } else {
                                i5 = i9;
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
                        if (b != null && !oabVar.h) {
                            un3[] un3VarArr = DictationAsr.a;
                            DictationLid.a(a.b);
                            wn3 X = DictationAsr.X(null);
                            if (X == null || b.length == 0 || (wn3Var2 = DictationAsr.r(b, X)) == X) {
                                wn3Var2 = null;
                            }
                            if (wn3Var2 == null && i14 == 0 && b.length / 16 >= j23 - 2000) {
                                i4++;
                                jArr = jArr3;
                                i9 = i5;
                                i7 = 2;
                                i8 = 1;
                            }
                        }
                        wn3Var = wn3Var2;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("captions: ");
                        sb3.append(wn3Var == null ? "can be made, " + wn3Var : "can't be made (no speech in a language with a model)");
                        Log.d("Dictation", sb3.toString());
                    } catch (Throwable th4) {
                        th = th4;
                        wn3Var = wn3Var2;
                        Log.e("Dictation", "captions: can't hear the video", th);
                        fd4.g(th, true);
                        hm.c3(new e5b(oabVar, wn3Var, (byte) 23));
                        return;
                    }
                    hm.c3(new e5b(oabVar, wn3Var, (byte) 23));
                    return;
                }
                wn3Var = wn3Var2;
                StringBuilder sb32 = new StringBuilder();
                sb32.append("captions: ");
                if (wn3Var == null) {
                }
                sb32.append(wn3Var == null ? "can be made, " + wn3Var : "can't be made (no speech in a language with a model)");
                Log.d("Dictation", sb32.toString());
                hm.c3(new e5b(oabVar, wn3Var, (byte) 23));
                return;
            default:
                ufb ufbVar = (ufb) this.d;
                String str4 = (String) this.e;
                long j24 = this.b;
                long j25 = this.c;
                xic xicVar = (xic) ufbVar.c;
                String str5 = ifc.a;
                mb3 mb3Var2 = ((q74) xicVar).a.s;
                uk U2 = mb3Var2.U();
                mb3Var2.V(U2, 1016, new ib3(U2, str4, j25, j24));
                return;
        }
    }

    public /* synthetic */ n40(Object obj, long j, TLObject tLObject, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = tLObject;
        this.c = j2;
    }

    public /* synthetic */ n40(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = j2;
    }
}
