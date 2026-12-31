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
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class k50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ k50(Object obj, long j, long j2, Object obj2, byte b) {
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
        oh2 oh2Var;
        int i;
        xc9 xc9Var;
        long j;
        long j2;
        int i2;
        long[] jArr;
        String str;
        long j3;
        long j4;
        k50 k50Var = this;
        qab qabVar = (qab) k50Var.d;
        long j5 = k50Var.b;
        xc9 xc9Var2 = (xc9) k50Var.e;
        long[] jArr2 = qab.S;
        int i3 = 1;
        try {
            int i4 = 0;
            long[] jArr3 = {j5};
            boolean[] zArr = new boolean[1];
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            oh2 oh2Var2 = null;
            oh2 oh2Var3 = null;
            while (true) {
                long j6 = k50Var.c;
                i = i4;
                if (i5 >= 2) {
                    xc9Var = xc9Var2;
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
                    float[] d = qab.d(xc9Var2, j5, i8 != 0 ? j6 : j5 + j7, jArr3, qabVar, null);
                    xc9Var = xc9Var2;
                    j = j5;
                    float f = 0.0f;
                    for (int i9 = i; d != null && i9 < d.length; i9 += 7) {
                        f = Math.max(f, Math.abs(d[i9]));
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(d == null ? "no audio" : (d.length / 16) + " ms of audio (peak " + Math.round(f * 100.0f) + "%)");
                    sb.append(" from ");
                    sb.append(j);
                    sb.append(" ms, decoded in ");
                    jArr = jArr2;
                    sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                    sb.append(" ms");
                    qe4.b(sb.toString());
                    if (d == null || qabVar.i) {
                        break;
                    }
                    oh2 C = DictationAsr.C(d, null, zArr);
                    if (C != null) {
                        try {
                            if (!zArr[i]) {
                                if (oh2Var2 == null) {
                                    oh2Var2 = C;
                                }
                                i6++;
                                oh2Var3 = null;
                                if (oh2Var3 == null || i8 != 0 || d.length / 16 < j7 - 2000) {
                                    break;
                                    break;
                                }
                                i7 = j7 != jArr[i2] ? i2 : i;
                                i5++;
                                xc9Var2 = xc9Var;
                                j5 = j;
                                k50Var = this;
                                jArr2 = jArr;
                                i4 = i;
                                i3 = i2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            oh2Var = C;
                            qe4.e("Dictation: captions: can't hear the video", th);
                            pm.h3(new w9b(qabVar, oh2Var, (byte) 1));
                        }
                    }
                    oh2Var3 = C;
                    if (oh2Var3 == null) {
                        break;
                    }
                    if (j7 != jArr[i2]) {
                    }
                    i5++;
                    xc9Var2 = xc9Var;
                    j5 = j;
                    k50Var = this;
                    jArr2 = jArr;
                    i4 = i;
                    i3 = i2;
                } catch (Throwable th2) {
                    th = th2;
                    oh2Var = oh2Var3;
                }
            }
            long j8 = jArr[i2] + j;
            int i10 = i6;
            while (i7 != 0 && oh2Var3 == null && i10 < 3) {
                if (qabVar.i) {
                    break;
                }
                long j9 = j2;
                long i11 = qabVar.i(j8, j9);
                if (i11 < 0) {
                    break;
                }
                if (j9 > j) {
                    j3 = i11;
                    j4 = Math.min(j9, j3 + 30000);
                } else {
                    j3 = i11;
                    j4 = j3 + 30000;
                }
                long[] jArr4 = new long[i2];
                jArr4[i] = j3;
                j2 = j9;
                long j10 = j4;
                long j11 = j;
                xc9 xc9Var3 = xc9Var;
                float[] d2 = qab.d(xc9Var3, j3, j10, jArr4, qabVar, qabVar.p);
                if (d2 == null || qabVar.i) {
                    break;
                }
                oh2 C2 = DictationAsr.C(d2, null, zArr);
                if (C2 != null) {
                    try {
                        if (!zArr[i]) {
                            if (oh2Var2 == null) {
                                oh2Var2 = C2;
                            }
                            i10++;
                            oh2Var3 = null;
                            xc9Var = xc9Var3;
                            i2 = 1;
                            j = j11;
                            j8 = j10;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        oh2Var = C2;
                        qe4.e("Dictation: captions: can't hear the video", th);
                        pm.h3(new w9b(qabVar, oh2Var, (byte) 1));
                    }
                }
                oh2Var3 = C2;
                xc9Var = xc9Var3;
                i2 = 1;
                j = j11;
                j8 = j10;
            }
            oh2Var = oh2Var3;
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(oh2Var != null ? "can be made, " + oh2Var : "can't be made (no speech in a language with a model)");
                qe4.b(sb2.toString());
            } catch (Throwable th4) {
                th = th4;
                qe4.e("Dictation: captions: can't hear the video", th);
                pm.h3(new w9b(qabVar, oh2Var, (byte) 1));
            }
        } catch (Throwable th5) {
            th = th5;
            oh2Var = null;
        }
        pm.h3(new w9b(qabVar, oh2Var, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0302  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v25 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        l5c l5cVar;
        String sb;
        SQLiteCursor sQLiteCursor;
        boolean z4;
        int i;
        SQLiteCursor queryFinalized;
        boolean z5;
        boolean z6;
        int i2;
        int i3;
        NativeByteBuffer nativeByteBuffer;
        TLRPC.EncryptedChat encryptedChat;
        int i4;
        int i5;
        TLRPC.EncryptedChat encryptedChat2;
        int i6;
        fac c;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        ?? r10 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                e17 e17Var = (e17) this.d;
                String str = (String) this.e;
                long j2 = this.b;
                long j3 = this.c;
                l50 l50Var = (l50) e17Var.c;
                String str2 = pjf.a;
                ua3 ua3Var = ((y74) l50Var).a.s;
                cl U = ua3Var.U();
                ua3Var.V(U, 1008, new wn2(U, str, j3, j2));
                return;
            case 1:
                ((yc2) this.d).e(this.b, this.c, (HashSet) this.e);
                return;
            case 2:
                jl3 jl3Var = (jl3) this.d;
                long j4 = this.b;
                long j5 = this.c;
                l6f l6fVar = (l6f) this.e;
                if (jl3Var.H2 == null) {
                    jl3Var.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(vi7.a(j4, j5));
                jl3Var.H2.t(jl3Var, arrayList, null, false, jl3Var.O2, jl3Var.P2, jl3Var.Q2, l6fVar);
                if (jl3Var.n2) {
                    jl3Var.H2 = null;
                    return;
                }
                return;
            case 3:
                eg4 eg4Var = (eg4) this.d;
                Float f = (Float) this.e;
                long j6 = this.b;
                long j7 = this.c;
                boolean[] zArr = eg4Var.R;
                if (f != null && eg4Var.G != 0 && j6 == 0) {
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
                                eg4Var.G = (long) (j7 / f.floatValue());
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
                if (eg4Var.G == 0 || j6 == 0) {
                    j = 0;
                } else {
                    eg4Var.G = 0L;
                    eg4Var.t = j6;
                    eg4Var.a();
                    if (!eg4Var.P && eg4Var.J) {
                        eg4Var.f();
                    }
                    j = 0;
                }
                if (j6 <= j) {
                    j6 = j7;
                }
                eg4Var.O = j6;
                if (eg4Var.K < eg4Var.e) {
                    eg4Var.d();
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
                wu1 wu1Var = (wu1) this.e;
                String str3 = LaunchActivity.I1;
                fyb g = gg7.w1(launchActivity.S).m4.g(j8, j9);
                StringBuilder o = qp8.o(j8, "LaunchActivity openForum after load ", " ");
                o.append(j9);
                o.append(" TL_forumTopic ");
                o.append(g);
                qe4.b(o.toString());
                if (launchActivity.s0 != null) {
                    xq4.a(wu1Var, vi7.a(-j8, j9));
                    ((ActionBarLayout) launchActivity.O()).S(wu1Var);
                    return;
                }
                return;
            case 6:
                ((ad6) this.d).m(this.b, (TLRPC.TL_textWithEntities) this.e, this.c);
                return;
            case 7:
                cw6 cw6Var = (cw6) this.d;
                long j10 = this.b;
                long j11 = this.c;
                fac facVar = (fac) this.e;
                bm6 bm6Var = cw6Var.y1;
                bm6 bm6Var2 = (bm6) cw6Var.x1.f(j10);
                svb svbVar = bm6Var2 != null ? (svb) bm6Var2.f(j11) : null;
                if (svbVar == null || (l5cVar = svbVar.reply_to) == null || l5cVar.reply_to_msg_id != facVar.id) {
                    return;
                }
                bm6 bm6Var3 = (bm6) bm6Var.f(j10);
                bm6 bm6Var4 = bm6Var3;
                if (bm6Var3 == null) {
                    bm6 bm6Var5 = new bm6();
                    bm6Var.k(j10, bm6Var5);
                    bm6Var4 = bm6Var5;
                }
                bm6Var4.k(j11, facVar);
                SerializedData serializedData = new SerializedData(facVar.getObjectSize());
                facVar.serializeToStream(serializedData);
                SharedPreferences.Editor edit = cw6Var.z1.edit();
                if (j11 == 0) {
                    sb = zo6.n(j10, "r_");
                } else {
                    StringBuilder o2 = qp8.o(j10, "rt_", "_");
                    o2.append(j11);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                cw6Var.getNotificationCenter().k(88, Long.valueOf(j10));
                serializedData.cleanup();
                return;
            case 8:
                ((cw6) this.d).T0(this.b, this.c, (ArrayList) this.e, false);
                return;
            case 9:
                ((wi7) this.d).getMessagesController().Y(null, null, null, this.b, true, 1, false, this.c, (m8e) this.e, 0);
                return;
            case 10:
                ((wi7) this.d).getMessagesController().v3(this.b, (h4c) this.e, this.c);
                return;
            case 11:
                wi7 wi7Var = (wi7) this.d;
                long j12 = this.b;
                long j13 = this.c;
                tn1 tn1Var = (tn1) this.e;
                try {
                    SQLiteDatabase sQLiteDatabase = wi7Var.b;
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
                            pm.h3(new uh7((Object) tn1Var, intValue, (byte) 1));
                        } catch (Exception e) {
                            e = e;
                            z4 = true;
                            wi7Var.p(e, z4);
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
                jv7 jv7Var = (jv7) this.d;
                long j14 = this.b;
                long j15 = this.c;
                knc kncVar = (knc) this.e;
                String r = vu7.r(j14, j15, true);
                int i7 = jv7Var.a;
                gg7 w1 = gg7.w1(i7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i7);
                wi7 c0 = wi7.c0(i7);
                vu7 o3 = vu7.o(i7);
                int i8 = zo6.i("notify2_", r, jv7Var.b(), -1);
                int i9 = zo6.i("notifyuntil_", r, jv7Var.b(), 0);
                SharedPreferences.Editor edit2 = jv7Var.b().edit();
                if ((kncVar.flags & 2) != 0) {
                    edit2.putBoolean(c50.i("silent_", r), kncVar.silent);
                } else {
                    edit2.remove("silent_" + r);
                }
                if ((kncVar.flags & 64) != 0) {
                    edit2.putBoolean(c50.i("stories_", r), !kncVar.stories_muted);
                } else {
                    edit2.remove("stories_" + r);
                }
                qub qubVar = j15 == 0 ? (qub) w1.W.f(j14) : null;
                if (qubVar != null) {
                    qubVar.notify_settings = kncVar;
                }
                if ((kncVar.flags & 4) == 0) {
                    if (i8 != -1) {
                        if (qubVar != null) {
                            qubVar.notify_settings.mute_until = 0;
                        }
                        edit2.remove("notify2_" + r);
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (j15 == 0) {
                        c0.L1(j14, 0L);
                    }
                } else {
                    if (kncVar.mute_until > connectionsManager.getCurrentTime()) {
                        if (kncVar.mute_until <= connectionsManager.getCurrentTime() + 31536000) {
                            if (i8 == 3 && i9 == kncVar.mute_until) {
                                z6 = false;
                            } else {
                                edit2.putInt("notify2_" + r, 3);
                                edit2.putInt("notifyuntil_" + r, kncVar.mute_until);
                                if (qubVar != null) {
                                    qubVar.notify_settings.mute_until = 0;
                                }
                                z6 = true;
                            }
                            i3 = kncVar.mute_until;
                        } else if (i8 != 2) {
                            edit2.putInt("notify2_" + r, 2);
                            if (qubVar != null) {
                                qubVar.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                            i3 = 0;
                            z6 = true;
                        } else {
                            i3 = 0;
                            z6 = false;
                        }
                        if (j15 == 0) {
                            c0.L1(j14, (i3 << 32) | 1);
                            o3.Q(j14);
                        }
                        jv7Var.a(kncVar.android_sound, edit2, j14, j15, 0);
                        edit2.apply();
                        if (z6) {
                            return;
                        }
                        pm.h3(new sr7(jv7Var, (byte) 3));
                        return;
                    }
                    if (i8 == 0 || i8 == 1) {
                        z5 = false;
                    } else {
                        if (qubVar != null) {
                            i2 = 0;
                            qubVar.notify_settings.mute_until = 0;
                        } else {
                            i2 = 0;
                        }
                        edit2.putInt("notify2_" + r, i2);
                        z5 = true;
                    }
                    if (j15 == 0) {
                        c0.L1(j14, 0L);
                    }
                }
                z6 = z5;
                jv7Var.a(kncVar.android_sound, edit2, j14, j15, 0);
                edit2.apply();
                if (z6) {
                }
                break;
            case 13:
                ArrayList arrayList2 = (ArrayList) this.d;
                wi7 wi7Var2 = (wi7) this.e;
                long j16 = this.b;
                long j17 = this.c;
                try {
                    try {
                        int size = arrayList2.size();
                        int i10 = 8;
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj = arrayList2.get(i11);
                            i11++;
                            i10 += ((hwc) obj).getObjectSize();
                        }
                        nativeByteBuffer = new NativeByteBuffer(i10);
                        try {
                            Vector.serialize(nativeByteBuffer, arrayList2);
                            sQLitePreparedStatement = wi7Var2.b.executeFast("REPLACE INTO star_gift_attributes VALUES(?, ?, ?)");
                            sQLitePreparedStatement.bindLong(1, j16);
                            sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                            sQLitePreparedStatement.bindLong(3, j17);
                            sQLitePreparedStatement.step();
                            sQLitePreparedStatement.dispose();
                        } catch (Exception e3) {
                            e = e3;
                            qe4.g(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (nativeByteBuffer == null) {
                                return;
                            }
                            nativeByteBuffer.reuse();
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (nativeByteBuffer != null) {
                            nativeByteBuffer.reuse();
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    nativeByteBuffer = null;
                } catch (Throwable th4) {
                    th = th4;
                    nativeByteBuffer = null;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (nativeByteBuffer != null) {
                    }
                    throw th;
                }
                nativeByteBuffer.reuse();
                return;
            case 14:
                kt9 kt9Var = (kt9) this.d;
                ht9 ht9Var = (ht9) this.e;
                long j18 = this.b;
                long j19 = this.c;
                synchronized (kt9Var.g) {
                    if (ht9Var.d || ht9Var.e) {
                        return;
                    }
                    kt9Var.e.a(ht9Var.a, ht9Var.b, j18, j19);
                    return;
                }
            case 15:
                t1a t1aVar = (t1a) this.d;
                long j20 = this.b;
                TLRPC.EncryptedChat encryptedChat3 = (TLRPC.EncryptedChat) this.e;
                long j21 = this.c;
                try {
                    if (encryptedChat3.admin_id == t1aVar.getUserConfig().e() && (j20 & 1) == 0) {
                        j20++;
                    }
                    if (j20 <= j21) {
                        int i12 = (int) j20;
                        int i13 = (int) j21;
                        SQLiteDatabase sQLiteDatabase2 = t1aVar.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid FROM requested_holes WHERE uid = " + encryptedChat3.id + " AND ((seq_out_start >= " + i12 + " AND " + i12 + " <= seq_out_end) OR (seq_out_start >= " + i13 + " AND " + i13 + " <= seq_out_end))", new Object[0]);
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (next) {
                            return;
                        }
                        long E = nth.E(encryptedChat3.id);
                        SparseArray sparseArray = new SparseArray();
                        ArrayList arrayList3 = new ArrayList();
                        while (j20 <= j21) {
                            sparseArray.put((int) j20, null);
                            j20 += 2;
                        }
                        SQLiteDatabase sQLiteDatabase3 = t1aVar.getMessagesStorage().b;
                        Locale locale4 = Locale.US;
                        SQLiteCursor queryFinalized3 = sQLiteDatabase3.queryFinalized("SELECT m.data, r.random_id, s.seq_in, s.seq_out, m.ttl, s.mid FROM messages_seq as s LEFT JOIN randoms_v2 as r ON r.mid = s.mid LEFT JOIN messages_v2 as m ON m.mid = s.mid WHERE m.uid = " + E + " AND m.out = 1 AND s.seq_out >= " + i12 + " AND s.seq_out <= " + i13 + " ORDER BY seq_out ASC", new Object[0]);
                        while (queryFinalized3.next()) {
                            long longValue = queryFinalized3.longValue(1);
                            if (longValue == 0) {
                                longValue = Utilities.b.nextLong();
                            }
                            long j22 = E;
                            int intValue2 = queryFinalized3.intValue(2);
                            int intValue3 = queryFinalized3.intValue(3);
                            int intValue4 = queryFinalized3.intValue(5);
                            TLRPC.EncryptedChat encryptedChat4 = encryptedChat3;
                            NativeByteBuffer byteBufferValue = queryFinalized3.byteBufferValue(r10);
                            if (byteBufferValue != 0) {
                                c = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r10), r10);
                                i4 = i12;
                                i5 = i13;
                                kvd.b(c, byteBufferValue, t1aVar.getUserConfig().n);
                                byteBufferValue.reuse();
                                c.random_id = longValue;
                                c.dialog_id = j22;
                                c.seq_in = intValue2;
                                c.seq_out = intValue3;
                                c.ttl = queryFinalized3.intValue(4);
                                i6 = intValue3;
                                encryptedChat2 = encryptedChat4;
                            } else {
                                i4 = i12;
                                i5 = i13;
                                encryptedChat2 = encryptedChat4;
                                i6 = intValue3;
                                c = t1aVar.c(intValue4, i6, intValue2, longValue, encryptedChat2);
                            }
                            arrayList3.add(c);
                            sparseArray.remove(i6);
                            i12 = i4;
                            E = j22;
                            encryptedChat3 = encryptedChat2;
                            i13 = i5;
                            r10 = 0;
                        }
                        TLRPC.EncryptedChat encryptedChat5 = encryptedChat3;
                        int i14 = i12;
                        int i15 = i13;
                        queryFinalized3.dispose();
                        if (sparseArray.size() != 0) {
                            int i16 = 0;
                            while (i16 < sparseArray.size()) {
                                int keyAt = sparseArray.keyAt(i16);
                                arrayList3.add(t1aVar.c(t1aVar.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), encryptedChat5));
                                i16++;
                                encryptedChat5 = encryptedChat5;
                            }
                            encryptedChat = encryptedChat5;
                            t1aVar.getUserConfig().u(false);
                        } else {
                            encryptedChat = encryptedChat5;
                        }
                        Collections.sort(arrayList3, new mx9((byte) 3));
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(encryptedChat);
                        pm.h3(new r1a(t1aVar, arrayList3, (byte) 0));
                        hba sendMessagesHelper = t1aVar.getSendMessagesHelper();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        sendMessagesHelper.getClass();
                        pm.h3(new vb7((Object) sendMessagesHelper, (Object) arrayList5, (Object) arrayList6, (Object) arrayList4, (Object) arrayList3, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = t1aVar.getMessagesStorage().b;
                        Locale locale5 = Locale.US;
                        sQLiteDatabase4.executeFast("REPLACE INTO requested_holes VALUES(" + encryptedChat.id + ", " + i14 + ", " + i15 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    qe4.g(e5, true);
                    return;
                }
            case 16:
                zxa zxaVar = (zxa) this.d;
                c2b c2bVar = new c2b(zxaVar.getContext(), zxaVar.K0, this.b, 11, null, new a69((Object) zxaVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 5), 0L);
                c2bVar.setOnDismissListener(new yva(zxaVar, b));
                c2bVar.show();
                return;
            case 17:
                a();
                return;
            default:
                xc9 xc9Var = (xc9) this.d;
                String str4 = (String) this.e;
                long j23 = this.b;
                long j24 = this.c;
                nof nofVar = (nof) xc9Var.c;
                String str5 = pjf.a;
                ua3 ua3Var2 = ((y74) nofVar).a.s;
                cl U2 = ua3Var2.U();
                ua3Var2.V(U2, 1016, new qa3(U2, str4, j24, j23));
                return;
        }
    }

    public /* synthetic */ k50(Object obj, long j, TLObject tLObject, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = tLObject;
        this.c = j2;
    }

    public /* synthetic */ k50(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = j2;
    }
}
