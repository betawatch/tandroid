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
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class j50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ j50(Object obj, long j, long j2, Object obj2, byte b) {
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
        qg2 qg2Var;
        int i;
        lq8 lq8Var;
        long j;
        long j2;
        int i2;
        long[] jArr;
        String str;
        long j3;
        long j4;
        j50 j50Var = this;
        j5b j5bVar = (j5b) j50Var.d;
        long j5 = j50Var.b;
        lq8 lq8Var2 = (lq8) j50Var.e;
        long[] jArr2 = j5b.S;
        int i3 = 1;
        try {
            int i4 = 0;
            long[] jArr3 = {j5};
            boolean[] zArr = new boolean[1];
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            qg2 qg2Var2 = null;
            qg2 qg2Var3 = null;
            while (true) {
                long j6 = j50Var.c;
                i = i4;
                if (i5 >= 2) {
                    lq8Var = lq8Var2;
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
                    float[] d = j5b.d(lq8Var2, j5, i8 != 0 ? j6 : j5 + j7, jArr3, j5bVar, null);
                    lq8Var = lq8Var2;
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
                    xc4.b(sb.toString());
                    if (d == null || j5bVar.i) {
                        break;
                    }
                    qg2 C = DictationAsr.C(d, null, zArr);
                    if (C != null) {
                        try {
                            if (!zArr[i]) {
                                if (qg2Var2 == null) {
                                    qg2Var2 = C;
                                }
                                i6++;
                                qg2Var3 = null;
                                if (qg2Var3 == null || i8 != 0 || d.length / 16 < j7 - 2000) {
                                    break;
                                    break;
                                }
                                i7 = j7 != jArr[i2] ? i2 : i;
                                i5++;
                                lq8Var2 = lq8Var;
                                j5 = j;
                                j50Var = this;
                                jArr2 = jArr;
                                i4 = i;
                                i3 = i2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            qg2Var = C;
                            xc4.e("Dictation: captions: can't hear the video", th);
                            pm.h3(new q4b(j5bVar, qg2Var, (byte) 1));
                        }
                    }
                    qg2Var3 = C;
                    if (qg2Var3 == null) {
                        break;
                    }
                    if (j7 != jArr[i2]) {
                    }
                    i5++;
                    lq8Var2 = lq8Var;
                    j5 = j;
                    j50Var = this;
                    jArr2 = jArr;
                    i4 = i;
                    i3 = i2;
                } catch (Throwable th2) {
                    th = th2;
                    qg2Var = qg2Var3;
                }
            }
            long j8 = jArr[i2] + j;
            int i10 = i6;
            while (i7 != 0 && qg2Var3 == null && i10 < 3) {
                if (j5bVar.i) {
                    break;
                }
                long j9 = j2;
                long i11 = j5bVar.i(j8, j9);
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
                lq8 lq8Var3 = lq8Var;
                float[] d2 = j5b.d(lq8Var3, j3, j10, jArr4, j5bVar, j5bVar.p);
                if (d2 == null || j5bVar.i) {
                    break;
                }
                qg2 C2 = DictationAsr.C(d2, null, zArr);
                if (C2 != null) {
                    try {
                        if (!zArr[i]) {
                            if (qg2Var2 == null) {
                                qg2Var2 = C2;
                            }
                            i10++;
                            qg2Var3 = null;
                            lq8Var = lq8Var3;
                            i2 = 1;
                            j = j11;
                            j8 = j10;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        qg2Var = C2;
                        xc4.e("Dictation: captions: can't hear the video", th);
                        pm.h3(new q4b(j5bVar, qg2Var, (byte) 1));
                    }
                }
                qg2Var3 = C2;
                lq8Var = lq8Var3;
                i2 = 1;
                j = j11;
                j8 = j10;
            }
            qg2Var = qg2Var3;
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(qg2Var != null ? "can be made, " + qg2Var : "can't be made (no speech in a language with a model)");
                xc4.b(sb2.toString());
            } catch (Throwable th4) {
                th = th4;
                xc4.e("Dictation: captions: can't hear the video", th);
                pm.h3(new q4b(j5bVar, qg2Var, (byte) 1));
            }
        } catch (Throwable th5) {
            th = th5;
            qg2Var = null;
        }
        pm.h3(new q4b(j5bVar, qg2Var, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0301  */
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
        v3c v3cVar;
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
        eub eubVar;
        eub eubVar2;
        int i4;
        int i5;
        ArrayList arrayList;
        a9c c;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        ?? r10 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                xy6 xy6Var = (xy6) this.d;
                String str = (String) this.e;
                long j2 = this.b;
                long j3 = this.c;
                k50 k50Var = (k50) xy6Var.c;
                String str2 = ojf.a;
                p93 p93Var = ((g64) k50Var).a.s;
                cl U = p93Var.U();
                p93Var.V(U, 1008, new an2(U, str, j3, j2));
                return;
            case 1:
                ((dc2) this.d).e(this.b, this.c, (HashSet) this.e);
                return;
            case 2:
                dk3 dk3Var = (dk3) this.d;
                long j4 = this.b;
                long j5 = this.c;
                n6f n6fVar = (n6f) this.e;
                if (dk3Var.H2 == null) {
                    dk3Var.finishFragment();
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(gg7.a(j4, j5));
                dk3Var.H2.s(dk3Var, arrayList2, null, false, dk3Var.O2, dk3Var.P2, dk3Var.Q2, n6fVar);
                if (dk3Var.n2) {
                    dk3Var.H2 = null;
                    return;
                }
                return;
            case 3:
                le4 le4Var = (le4) this.d;
                Float f = (Float) this.e;
                long j6 = this.b;
                long j7 = this.c;
                boolean[] zArr = le4Var.R;
                if (f != null && le4Var.G != 0 && j6 == 0) {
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
                                le4Var.G = (long) (j7 / f.floatValue());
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
                if (le4Var.G == 0 || j6 == 0) {
                    j = 0;
                } else {
                    le4Var.G = 0L;
                    le4Var.t = j6;
                    le4Var.a();
                    if (!le4Var.P && le4Var.J) {
                        le4Var.f();
                    }
                    j = 0;
                }
                if (j6 <= j) {
                    j6 = j7;
                }
                le4Var.O = j6;
                if (le4Var.K < le4Var.e) {
                    le4Var.d();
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
                ku1 ku1Var = (ku1) this.e;
                String str3 = LaunchActivity.I1;
                xvb g = rd7.w1(launchActivity.S).m4.g(j8, j9);
                StringBuilder o = qm8.o(j8, "LaunchActivity openForum after load ", " ");
                o.append(j9);
                o.append(" TL_forumTopic ");
                o.append(g);
                xc4.b(o.toString());
                if (launchActivity.s0 != null) {
                    dp4.a(ku1Var, gg7.a(-j8, j9));
                    ((ActionBarLayout) launchActivity.O()).S(ku1Var);
                    return;
                }
                return;
            case 6:
                ((ya6) this.d).m(this.b, (h1d) this.e, this.c);
                return;
            case 7:
                ut6 ut6Var = (ut6) this.d;
                long j10 = this.b;
                long j11 = this.c;
                a9c a9cVar = (a9c) this.e;
                xj6 xj6Var = ut6Var.y1;
                xj6 xj6Var2 = (xj6) ut6Var.x1.f(j10);
                ysb ysbVar = xj6Var2 != null ? (ysb) xj6Var2.f(j11) : null;
                if (ysbVar == null || (v3cVar = ysbVar.reply_to) == null || v3cVar.reply_to_msg_id != a9cVar.id) {
                    return;
                }
                xj6 xj6Var3 = (xj6) xj6Var.f(j10);
                xj6 xj6Var4 = xj6Var3;
                if (xj6Var3 == null) {
                    xj6 xj6Var5 = new xj6();
                    xj6Var.k(j10, xj6Var5);
                    xj6Var4 = xj6Var5;
                }
                xj6Var4.k(j11, a9cVar);
                SerializedData serializedData = new SerializedData(a9cVar.getObjectSize());
                a9cVar.serializeToStream(serializedData);
                SharedPreferences.Editor edit = ut6Var.z1.edit();
                if (j11 == 0) {
                    sb = tm6.o(j10, "r_");
                } else {
                    StringBuilder o2 = qm8.o(j10, "rt_", "_");
                    o2.append(j11);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                ut6Var.getNotificationCenter().k(88, Long.valueOf(j10));
                serializedData.cleanup();
                return;
            case 8:
                ((ut6) this.d).T0(this.b, this.c, (ArrayList) this.e, false);
                return;
            case 9:
                ((hg7) this.d).getMessagesController().Y(null, null, null, this.b, true, 1, false, this.c, (r8e) this.e, 0);
                return;
            case 10:
                ((hg7) this.d).getMessagesController().v3(this.b, (r2c) this.e, this.c);
                return;
            case 11:
                hg7 hg7Var = (hg7) this.d;
                long j12 = this.b;
                long j13 = this.c;
                mn1 mn1Var = (mn1) this.e;
                try {
                    SQLiteDatabase sQLiteDatabase = hg7Var.b;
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
                            pm.h3(new ff7((Object) mn1Var, intValue, (byte) 1));
                        } catch (Exception e) {
                            e = e;
                            z4 = true;
                            hg7Var.p(e, z4);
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
                c50 c50Var = (c50) this.d;
                long j14 = this.b;
                long j15 = this.c;
                hmc hmcVar = (hmc) this.e;
                String r = is7.r(j14, j15, true);
                int i6 = c50Var.a;
                rd7 w1 = rd7.w1(i6);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                hg7 c0 = hg7.c0(i6);
                is7 o3 = is7.o(i6);
                int j16 = tm6.j("notify2_", r, c50Var.d(), -1);
                int j17 = tm6.j("notifyuntil_", r, c50Var.d(), 0);
                SharedPreferences.Editor edit2 = c50Var.d().edit();
                if ((hmcVar.flags & 2) != 0) {
                    edit2.putBoolean(b50.i("silent_", r), hmcVar.silent);
                } else {
                    edit2.remove("silent_" + r);
                }
                if ((hmcVar.flags & 64) != 0) {
                    edit2.putBoolean(b50.i("stories_", r), !hmcVar.stories_muted);
                } else {
                    edit2.remove("stories_" + r);
                }
                krb krbVar = j15 == 0 ? (krb) w1.W.f(j14) : null;
                if (krbVar != null) {
                    krbVar.notify_settings = hmcVar;
                }
                if ((hmcVar.flags & 4) == 0) {
                    if (j16 != -1) {
                        if (krbVar != null) {
                            krbVar.notify_settings.mute_until = 0;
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
                    if (hmcVar.mute_until > connectionsManager.getCurrentTime()) {
                        if (hmcVar.mute_until <= connectionsManager.getCurrentTime() + 31536000) {
                            if (j16 == 3 && j17 == hmcVar.mute_until) {
                                z6 = false;
                            } else {
                                edit2.putInt("notify2_" + r, 3);
                                edit2.putInt("notifyuntil_" + r, hmcVar.mute_until);
                                if (krbVar != null) {
                                    krbVar.notify_settings.mute_until = 0;
                                }
                                z6 = true;
                            }
                            i3 = hmcVar.mute_until;
                        } else if (j16 != 2) {
                            edit2.putInt("notify2_" + r, 2);
                            if (krbVar != null) {
                                krbVar.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                            i3 = 0;
                            z6 = true;
                        } else {
                            i3 = 0;
                            z6 = false;
                        }
                        if (j15 == 0) {
                            c0.L1(j14, (i3 << 32) | 1);
                            o3.S(j14);
                        }
                        c50Var.c(hmcVar.android_sound, edit2, j14, j15, 0);
                        edit2.apply();
                        if (z6) {
                            return;
                        }
                        pm.h3(new xp7(c50Var, (byte) 2));
                        return;
                    }
                    if (j16 == 0 || j16 == 1) {
                        z5 = false;
                    } else {
                        if (krbVar != null) {
                            i2 = 0;
                            krbVar.notify_settings.mute_until = 0;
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
                c50Var.c(hmcVar.android_sound, edit2, j14, j15, 0);
                edit2.apply();
                if (z6) {
                }
                break;
            case 13:
                ArrayList arrayList3 = (ArrayList) this.d;
                hg7 hg7Var2 = (hg7) this.e;
                long j18 = this.b;
                long j19 = this.c;
                try {
                    try {
                        int size = arrayList3.size();
                        int i7 = 8;
                        int i8 = 0;
                        while (i8 < size) {
                            Object obj = arrayList3.get(i8);
                            i8++;
                            i7 += ((ewc) obj).getObjectSize();
                        }
                        nativeByteBuffer = new NativeByteBuffer(i7);
                        try {
                            Vector.serialize(nativeByteBuffer, arrayList3);
                            sQLitePreparedStatement = hg7Var2.b.executeFast("REPLACE INTO star_gift_attributes VALUES(?, ?, ?)");
                            sQLitePreparedStatement.bindLong(1, j18);
                            sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                            sQLitePreparedStatement.bindLong(3, j19);
                            sQLitePreparedStatement.step();
                            sQLitePreparedStatement.dispose();
                        } catch (Exception e3) {
                            e = e3;
                            xc4.g(e, true);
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
                bp9 bp9Var = (bp9) this.d;
                yo9 yo9Var = (yo9) this.e;
                long j20 = this.b;
                long j21 = this.c;
                synchronized (bp9Var.g) {
                    if (yo9Var.d || yo9Var.e) {
                        return;
                    }
                    bp9Var.e.a(yo9Var.a, yo9Var.b, j20, j21);
                    return;
                }
            case 15:
                jx9 jx9Var = (jx9) this.d;
                long j22 = this.b;
                eub eubVar3 = (eub) this.e;
                long j23 = this.c;
                try {
                    if (eubVar3.admin_id == jx9Var.getUserConfig().e() && (j22 & 1) == 0) {
                        j22++;
                    }
                    if (j22 <= j23) {
                        int i9 = (int) j22;
                        int i10 = (int) j23;
                        SQLiteDatabase sQLiteDatabase2 = jx9Var.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid FROM requested_holes WHERE uid = " + eubVar3.id + " AND ((seq_out_start >= " + i9 + " AND " + i9 + " <= seq_out_end) OR (seq_out_start >= " + i10 + " AND " + i10 + " <= seq_out_end))", new Object[0]);
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (next) {
                            return;
                        }
                        long E = pth.E(eubVar3.id);
                        SparseArray sparseArray = new SparseArray();
                        ArrayList arrayList4 = new ArrayList();
                        while (j22 <= j23) {
                            sparseArray.put((int) j22, null);
                            j22 += 2;
                        }
                        SQLiteDatabase sQLiteDatabase3 = jx9Var.getMessagesStorage().b;
                        Locale locale4 = Locale.US;
                        SQLiteCursor queryFinalized3 = sQLiteDatabase3.queryFinalized("SELECT m.data, r.random_id, s.seq_in, s.seq_out, m.ttl, s.mid FROM messages_seq as s LEFT JOIN randoms_v2 as r ON r.mid = s.mid LEFT JOIN messages_v2 as m ON m.mid = s.mid WHERE m.uid = " + E + " AND m.out = 1 AND s.seq_out >= " + i9 + " AND s.seq_out <= " + i10 + " ORDER BY seq_out ASC", new Object[0]);
                        while (queryFinalized3.next()) {
                            long longValue = queryFinalized3.longValue(1);
                            if (longValue == 0) {
                                longValue = Utilities.b.nextLong();
                            }
                            int intValue2 = queryFinalized3.intValue(2);
                            int intValue3 = queryFinalized3.intValue(3);
                            int intValue4 = queryFinalized3.intValue(5);
                            NativeByteBuffer byteBufferValue = queryFinalized3.byteBufferValue(r10);
                            if (byteBufferValue != 0) {
                                c = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r10), r10);
                                i4 = i9;
                                i5 = i10;
                                pvd.b(c, byteBufferValue, jx9Var.getUserConfig().n);
                                byteBufferValue.reuse();
                                c.random_id = longValue;
                                c.dialog_id = E;
                                c.seq_in = intValue2;
                                c.seq_out = intValue3;
                                c.ttl = queryFinalized3.intValue(4);
                                eubVar2 = eubVar3;
                                arrayList = arrayList4;
                            } else {
                                eubVar2 = eubVar3;
                                i4 = i9;
                                i5 = i10;
                                arrayList = arrayList4;
                                c = jx9Var.c(intValue4, intValue3, intValue2, longValue, eubVar2);
                            }
                            arrayList.add(c);
                            sparseArray.remove(intValue3);
                            arrayList4 = arrayList;
                            eubVar3 = eubVar2;
                            i9 = i4;
                            i10 = i5;
                            r10 = 0;
                        }
                        eub eubVar4 = eubVar3;
                        int i11 = i9;
                        int i12 = i10;
                        ArrayList arrayList5 = arrayList4;
                        queryFinalized3.dispose();
                        if (sparseArray.size() != 0) {
                            int i13 = 0;
                            while (i13 < sparseArray.size()) {
                                int keyAt = sparseArray.keyAt(i13);
                                arrayList5.add(jx9Var.c(jx9Var.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), eubVar4));
                                i13++;
                                eubVar4 = eubVar4;
                            }
                            eubVar = eubVar4;
                            jx9Var.getUserConfig().u(false);
                        } else {
                            eubVar = eubVar4;
                        }
                        Collections.sort(arrayList5, new et9((byte) 4));
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(eubVar);
                        pm.h3(new hx9(jx9Var, arrayList5, (byte) 0));
                        u6a sendMessagesHelper = jx9Var.getSendMessagesHelper();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        sendMessagesHelper.getClass();
                        pm.h3(new h97((Object) sendMessagesHelper, (Object) arrayList7, (Object) arrayList8, (Object) arrayList6, (Object) arrayList5, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = jx9Var.getMessagesStorage().b;
                        Locale locale5 = Locale.US;
                        sQLiteDatabase4.executeFast("REPLACE INTO requested_holes VALUES(" + eubVar.id + ", " + i11 + ", " + i12 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    xc4.g(e5, true);
                    return;
                }
            case 16:
                bta btaVar = (bta) this.d;
                dxa dxaVar = new dxa(btaVar.getContext(), btaVar.K0, this.b, 11, null, new n29((Object) btaVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 5), 0L);
                dxaVar.setOnDismissListener(new cra(btaVar, b));
                dxaVar.show();
                return;
            case 17:
                a();
                return;
            default:
                lq8 lq8Var = (lq8) this.d;
                String str4 = (String) this.e;
                long j24 = this.b;
                long j25 = this.c;
                mof mofVar = (mof) lq8Var.c;
                String str5 = ojf.a;
                p93 p93Var2 = ((g64) mofVar).a.s;
                cl U2 = p93Var2.U();
                p93Var2.V(U2, 1016, new l93(U2, str4, j25, j24));
                return;
        }
    }

    public /* synthetic */ j50(Object obj, long j, TLObject tLObject, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = tLObject;
        this.c = j2;
    }

    public /* synthetic */ j50(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = j2;
    }
}
