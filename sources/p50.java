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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class p50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ p50(Object obj, long j, long j2, Object obj2, byte b) {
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
        bl2 bl2Var;
        int i;
        ck9 ck9Var;
        long j;
        long j2;
        int i2;
        long[] jArr;
        String str;
        long j3;
        long j4;
        p50 p50Var = this;
        zfb zfbVar = (zfb) p50Var.d;
        long j5 = p50Var.b;
        ck9 ck9Var2 = (ck9) p50Var.e;
        long[] jArr2 = zfb.L;
        int i3 = 1;
        try {
            int i4 = 0;
            long[] jArr3 = {j5};
            boolean[] zArr = new boolean[1];
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            bl2 bl2Var2 = null;
            bl2 bl2Var3 = null;
            while (true) {
                long j6 = p50Var.c;
                i = i4;
                if (i5 >= 2) {
                    ck9Var = ck9Var2;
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
                    float[] c = zfb.c(ck9Var2, j5, i8 != 0 ? j6 : j5 + j7, jArr3, zfbVar, null);
                    ck9Var = ck9Var2;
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
                    tg4.b(sb.toString());
                    if (c == null || zfbVar.i) {
                        break;
                    }
                    bl2 C = DictationAsr.C(c, null, zArr);
                    if (C != null) {
                        try {
                            if (!zArr[i]) {
                                if (bl2Var2 == null) {
                                    bl2Var2 = C;
                                }
                                i6++;
                                bl2Var3 = null;
                                if (bl2Var3 == null || i8 != 0 || c.length / 16 < j7 - 2000) {
                                    break;
                                    break;
                                }
                                i7 = j7 != jArr[i2] ? i2 : i;
                                i5++;
                                ck9Var2 = ck9Var;
                                j5 = j;
                                p50Var = this;
                                jArr2 = jArr;
                                i4 = i;
                                i3 = i2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            bl2Var = C;
                            tg4.e("Dictation: captions: can't hear the video", th);
                            nm.h3(new hfb(zfbVar, bl2Var, (byte) 1));
                        }
                    }
                    bl2Var3 = C;
                    if (bl2Var3 == null) {
                        break;
                    }
                    if (j7 != jArr[i2]) {
                    }
                    i5++;
                    ck9Var2 = ck9Var;
                    j5 = j;
                    p50Var = this;
                    jArr2 = jArr;
                    i4 = i;
                    i3 = i2;
                } catch (Throwable th2) {
                    th = th2;
                    bl2Var = bl2Var3;
                }
            }
            long j8 = jArr[i2] + j;
            int i10 = i6;
            while (i7 != 0 && bl2Var3 == null && i10 < 3) {
                if (zfbVar.i) {
                    break;
                }
                long j9 = j2;
                long g = zfbVar.g(j8, j9);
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
                ck9 ck9Var3 = ck9Var;
                float[] c2 = zfb.c(ck9Var3, j3, j10, jArr4, zfbVar, zfbVar.p);
                if (c2 == null || zfbVar.i) {
                    break;
                }
                bl2 C2 = DictationAsr.C(c2, null, zArr);
                if (C2 != null) {
                    try {
                        if (!zArr[i]) {
                            if (bl2Var2 == null) {
                                bl2Var2 = C2;
                            }
                            i10++;
                            bl2Var3 = null;
                            ck9Var = ck9Var3;
                            i2 = 1;
                            j = j11;
                            j8 = j10;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bl2Var = C2;
                        tg4.e("Dictation: captions: can't hear the video", th);
                        nm.h3(new hfb(zfbVar, bl2Var, (byte) 1));
                    }
                }
                bl2Var3 = C2;
                ck9Var = ck9Var3;
                i2 = 1;
                j = j11;
                j8 = j10;
            }
            bl2Var = bl2Var3;
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(bl2Var != null ? "can be made, " + bl2Var : "can't be made (no speech in a language with a model)");
                tg4.b(sb2.toString());
            } catch (Throwable th4) {
                th = th4;
                tg4.e("Dictation: captions: can't hear the video", th);
                nm.h3(new hfb(zfbVar, bl2Var, (byte) 1));
            }
        } catch (Throwable th5) {
            th = th5;
            bl2Var = null;
        }
        nm.h3(new hfb(zfbVar, bl2Var, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x063a  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v9, types: [boolean, int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        t6c t6cVar;
        String sb;
        SQLiteCursor sQLiteCursor;
        boolean z4;
        int i;
        SQLiteCursor queryFinalized;
        boolean z5;
        int i2;
        int i3;
        TLRPC.EncryptedChat encryptedChat;
        TLRPC.EncryptedChat encryptedChat2;
        int i4;
        TLRPC.TL_messageService tL_messageService;
        byte b = 1;
        ?? r11 = 0;
        switch (this.a) {
            case 0:
                v37 v37Var = (v37) this.d;
                String str = (String) this.e;
                long j2 = this.b;
                long j3 = this.c;
                q50 q50Var = (q50) v37Var.c;
                String str2 = t7f.a;
                ic3 ic3Var = ((y94) q50Var).a.s;
                al U = ic3Var.U();
                ic3Var.V(U, 1008, new jp2(U, str, j3, j2));
                return;
            case 1:
                ((he2) this.d).e(this.b, this.c, (HashSet) this.e);
                return;
            case 2:
                zm3 zm3Var = (zm3) this.d;
                long j4 = this.b;
                long j5 = this.c;
                uue uueVar = (uue) this.e;
                if (zm3Var.H2 == null) {
                    zm3Var.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wl7.a(j4, j5));
                zm3Var.H2.t(zm3Var, arrayList, null, false, zm3Var.O2, zm3Var.P2, zm3Var.Q2, uueVar);
                if (zm3Var.n2) {
                    zm3Var.H2 = null;
                    return;
                }
                return;
            case 3:
                hi4 hi4Var = (hi4) this.d;
                Float f = (Float) this.e;
                long j6 = this.b;
                long j7 = this.c;
                boolean[] zArr = hi4Var.R;
                if (f != null && hi4Var.G != 0 && j6 == 0) {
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
                                hi4Var.G = (long) (j7 / f.floatValue());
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
                if (hi4Var.G == 0 || j6 == 0) {
                    j = 0;
                } else {
                    hi4Var.G = 0L;
                    hi4Var.t = j6;
                    hi4Var.a();
                    if (!hi4Var.P && hi4Var.J) {
                        hi4Var.f();
                    }
                    j = 0;
                }
                if (j6 <= j) {
                    j6 = j7;
                }
                hi4Var.O = j6;
                if (hi4Var.K < hi4Var.e) {
                    hi4Var.d();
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
                yv1 yv1Var = (yv1) this.e;
                String str3 = LaunchActivity.I1;
                TLRPC.TL_forumTopic g = gj7.w1(launchActivity.S).m4.g(j8, j9);
                StringBuilder o = vs8.o(j8, "LaunchActivity openForum after load ", " ");
                o.append(j9);
                o.append(" TL_forumTopic ");
                o.append(g);
                tg4.b(o.toString());
                if (launchActivity.s0 != null) {
                    kt4.a(yv1Var, wl7.a(-j8, j9));
                    ((ActionBarLayout) launchActivity.O()).S(yv1Var);
                    return;
                }
                return;
            case 6:
                ((kg6) this.d).m(this.b, (TLRPC.TL_textWithEntities) this.e, this.c);
                return;
            case 7:
                sy6 sy6Var = (sy6) this.d;
                long j10 = this.b;
                long j11 = this.c;
                TLRPC.Message message = (TLRPC.Message) this.e;
                xo6 xo6Var = sy6Var.y1;
                xo6 xo6Var2 = (xo6) sy6Var.x1.f(j10);
                myb mybVar = xo6Var2 != null ? (myb) xo6Var2.f(j11) : null;
                if (mybVar == null || (t6cVar = mybVar.reply_to) == null || t6cVar.reply_to_msg_id != message.id) {
                    return;
                }
                xo6 xo6Var3 = (xo6) xo6Var.f(j10);
                xo6 xo6Var4 = xo6Var3;
                if (xo6Var3 == null) {
                    xo6 xo6Var5 = new xo6();
                    xo6Var.k(j10, xo6Var5);
                    xo6Var4 = xo6Var5;
                }
                xo6Var4.k(j11, message);
                SerializedData serializedData = new SerializedData(message.getObjectSize());
                message.serializeToStream(serializedData);
                SharedPreferences.Editor edit = sy6Var.z1.edit();
                if (j11 == 0) {
                    sb = ss6.n(j10, "r_");
                } else {
                    StringBuilder o2 = vs8.o(j10, "rt_", "_");
                    o2.append(j11);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                sy6Var.getNotificationCenter().k(88, Long.valueOf(j10));
                serializedData.cleanup();
                return;
            case 8:
                ((sy6) this.d).T0(this.b, this.c, (ArrayList) this.e, false);
                return;
            case 9:
                ((xl7) this.d).getMessagesController().Y(null, null, null, this.b, true, 1, false, this.c, (qwd) this.e, 0);
                return;
            case 10:
                ((xl7) this.d).getMessagesController().x3(this.b, (p5c) this.e, this.c);
                return;
            case 11:
                xl7 xl7Var = (xl7) this.d;
                long j12 = this.b;
                long j13 = this.c;
                mo1 mo1Var = (mo1) this.e;
                try {
                    SQLiteDatabase sQLiteDatabase = xl7Var.b;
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
                            nm.h3(new sk7((Object) mo1Var, intValue, (byte) 1));
                        } catch (Exception e) {
                            e = e;
                            z4 = true;
                            xl7Var.p(e, z4);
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
                ly7 ly7Var = (ly7) this.d;
                long j14 = this.b;
                long j15 = this.c;
                hic hicVar = (hic) this.e;
                String p = xx7.p(j14, j15, true);
                int i5 = ly7Var.a;
                gj7 w1 = gj7.w1(i5);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                xl7 b0 = xl7.b0(i5);
                xx7 n = xx7.n(i5);
                int h = ss6.h("notify2_", p, ly7Var.b(), -1);
                int h2 = ss6.h("notifyuntil_", p, ly7Var.b(), 0);
                SharedPreferences.Editor edit2 = ly7Var.b().edit();
                if ((hicVar.flags & 2) != 0) {
                    edit2.putBoolean(h50.i("silent_", p), hicVar.silent);
                } else {
                    edit2.remove("silent_" + p);
                }
                if ((hicVar.flags & 64) != 0) {
                    edit2.putBoolean(h50.i("stories_", p), !hicVar.stories_muted);
                } else {
                    edit2.remove("stories_" + p);
                }
                yxb yxbVar = j15 == 0 ? (yxb) w1.W.f(j14) : null;
                if (yxbVar != null) {
                    yxbVar.notify_settings = hicVar;
                }
                if ((hicVar.flags & 4) == 0) {
                    if (h != -1) {
                        if (yxbVar != null) {
                            yxbVar.notify_settings.mute_until = 0;
                        }
                        edit2.remove("notify2_" + p);
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (j15 == 0) {
                        b0.K1(j14, 0L);
                    }
                } else if (hicVar.mute_until > connectionsManager.getCurrentTime()) {
                    if (hicVar.mute_until <= connectionsManager.getCurrentTime() + 31536000) {
                        if (h == 3 && h2 == hicVar.mute_until) {
                            z5 = false;
                        } else {
                            edit2.putInt("notify2_" + p, 3);
                            edit2.putInt("notifyuntil_" + p, hicVar.mute_until);
                            if (yxbVar != null) {
                                yxbVar.notify_settings.mute_until = 0;
                            }
                            z5 = true;
                        }
                        i3 = hicVar.mute_until;
                    } else if (h != 2) {
                        edit2.putInt("notify2_" + p, 2);
                        if (yxbVar != null) {
                            yxbVar.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        i3 = 0;
                        z5 = true;
                    } else {
                        i3 = 0;
                        z5 = false;
                    }
                    if (j15 == 0) {
                        b0.K1(j14, (i3 << 32) | 1);
                        n.N(j14);
                    }
                } else {
                    if (h == 0 || h == 1) {
                        z5 = false;
                    } else {
                        if (yxbVar != null) {
                            i2 = 0;
                            yxbVar.notify_settings.mute_until = 0;
                        } else {
                            i2 = 0;
                        }
                        edit2.putInt("notify2_" + p, i2);
                        z5 = true;
                    }
                    if (j15 == 0) {
                        b0.K1(j14, 0L);
                    }
                }
                boolean z6 = z5;
                ly7Var.a(hicVar.android_sound, edit2, j14, j15, 0);
                edit2.apply();
                if (z6) {
                    nm.h3(new su7(ly7Var, (byte) 4));
                    return;
                }
                return;
            case 13:
                ox9 ox9Var = (ox9) this.d;
                lx9 lx9Var = (lx9) this.e;
                long j16 = this.b;
                long j17 = this.c;
                synchronized (ox9Var.g) {
                    if (lx9Var.d || lx9Var.e) {
                        return;
                    }
                    ox9Var.e.a(lx9Var.a, lx9Var.b, j16, j17);
                    return;
                }
            case 14:
                y5a y5aVar = (y5a) this.d;
                long j18 = this.b;
                TLRPC.EncryptedChat encryptedChat3 = (TLRPC.EncryptedChat) this.e;
                long j19 = this.c;
                try {
                    if (encryptedChat3.admin_id == y5aVar.getUserConfig().e() && (j18 & 1) == 0) {
                        j18++;
                    }
                    if (j18 <= j19) {
                        int i6 = (int) j18;
                        int i7 = (int) j19;
                        SQLiteDatabase sQLiteDatabase2 = y5aVar.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid FROM requested_holes WHERE uid = " + encryptedChat3.id + " AND ((seq_out_start >= " + i6 + " AND " + i6 + " <= seq_out_end) OR (seq_out_start >= " + i7 + " AND " + i7 + " <= seq_out_end))", new Object[0]);
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (next) {
                            return;
                        }
                        long E = fj3.E(encryptedChat3.id);
                        SparseArray sparseArray = new SparseArray();
                        ArrayList arrayList2 = new ArrayList();
                        while (j18 <= j19) {
                            sparseArray.put((int) j18, null);
                            j18 += 2;
                        }
                        SQLiteDatabase sQLiteDatabase3 = y5aVar.getMessagesStorage().b;
                        Locale locale4 = Locale.US;
                        SQLiteCursor queryFinalized3 = sQLiteDatabase3.queryFinalized("SELECT m.data, r.random_id, s.seq_in, s.seq_out, m.ttl, s.mid FROM messages_seq as s LEFT JOIN randoms_v2 as r ON r.mid = s.mid LEFT JOIN messages_v2 as m ON m.mid = s.mid WHERE m.uid = " + E + " AND m.out = 1 AND s.seq_out >= " + i6 + " AND s.seq_out <= " + i7 + " ORDER BY seq_out ASC", new Object[0]);
                        while (queryFinalized3.next()) {
                            long longValue = queryFinalized3.longValue(1);
                            if (longValue == 0) {
                                longValue = Utilities.b.nextLong();
                            }
                            int intValue2 = queryFinalized3.intValue(2);
                            int intValue3 = queryFinalized3.intValue(3);
                            ArrayList arrayList3 = arrayList2;
                            long j20 = E;
                            int intValue4 = queryFinalized3.intValue(5);
                            NativeByteBuffer byteBufferValue = queryFinalized3.byteBufferValue(r11);
                            if (byteBufferValue != 0) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r11), r11);
                                TLdeserialize.readAttachPath(byteBufferValue, y5aVar.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.random_id = longValue;
                                TLdeserialize.dialog_id = j20;
                                TLdeserialize.seq_in = intValue2;
                                TLdeserialize.seq_out = intValue3;
                                TLdeserialize.ttl = queryFinalized3.intValue(4);
                                encryptedChat2 = encryptedChat3;
                                i4 = intValue3;
                                y5aVar = y5aVar;
                                tL_messageService = TLdeserialize;
                            } else {
                                encryptedChat2 = encryptedChat3;
                                i4 = intValue3;
                                tL_messageService = y5aVar.c(intValue4, i4, intValue2, longValue, encryptedChat2);
                            }
                            arrayList3.add(tL_messageService);
                            sparseArray.remove(i4);
                            E = j20;
                            r11 = 0;
                            arrayList2 = arrayList3;
                            encryptedChat3 = encryptedChat2;
                        }
                        TLRPC.EncryptedChat encryptedChat4 = encryptedChat3;
                        ArrayList arrayList4 = arrayList2;
                        queryFinalized3.dispose();
                        if (sparseArray.size() != 0) {
                            int i8 = 0;
                            while (i8 < sparseArray.size()) {
                                int keyAt = sparseArray.keyAt(i8);
                                arrayList4.add(y5aVar.c(y5aVar.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), encryptedChat4));
                                i8++;
                                encryptedChat4 = encryptedChat4;
                            }
                            encryptedChat = encryptedChat4;
                            y5aVar.getUserConfig().u(false);
                        } else {
                            encryptedChat = encryptedChat4;
                        }
                        Collections.sort(arrayList4, new v5a((byte) 0));
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(encryptedChat);
                        nm.h3(new w5a(y5aVar, arrayList4, (byte) 0));
                        vfa sendMessagesHelper = y5aVar.getSendMessagesHelper();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sendMessagesHelper.getClass();
                        nm.h3(new jf7((Object) sendMessagesHelper, (Object) arrayList6, (Object) arrayList7, (Object) arrayList5, (Object) arrayList4, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = y5aVar.getMessagesStorage().b;
                        Locale locale5 = Locale.US;
                        sQLiteDatabase4.executeFast("REPLACE INTO requested_holes VALUES(" + encryptedChat.id + ", " + i6 + ", " + i7 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    tg4.g(e3, true);
                    return;
                }
            case 15:
                c3b c3bVar = (c3b) this.d;
                h7b h7bVar = new h7b(c3bVar.getContext(), c3bVar.K0, this.b, 11, null, new o99((Object) c3bVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 5), 0L);
                h7bVar.setOnDismissListener(new t0b(c3bVar, b));
                h7bVar.show();
                return;
            case 16:
                a();
                return;
            default:
                cj9 cj9Var = (cj9) this.d;
                String str4 = (String) this.e;
                long j21 = this.b;
                long j22 = this.c;
                pcf pcfVar = (pcf) cj9Var.c;
                String str5 = t7f.a;
                ic3 ic3Var2 = ((y94) pcfVar).a.s;
                al U2 = ic3Var2.U();
                ic3Var2.V(U2, 1016, new ec3(U2, str4, j22, j21));
                return;
        }
    }

    public /* synthetic */ p50(Object obj, long j, TLObject tLObject, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = tLObject;
        this.c = j2;
    }

    public /* synthetic */ p50(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = j2;
    }
}
