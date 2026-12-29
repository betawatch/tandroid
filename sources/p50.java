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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        cl2 cl2Var;
        int i;
        ul9 ul9Var;
        long j;
        long j2;
        int i2;
        long[] jArr;
        String str;
        long j3;
        long j4;
        p50 p50Var = this;
        uhb uhbVar = (uhb) p50Var.d;
        long j5 = p50Var.b;
        ul9 ul9Var2 = (ul9) p50Var.e;
        long[] jArr2 = uhb.S;
        int i3 = 1;
        try {
            int i4 = 0;
            long[] jArr3 = {j5};
            boolean[] zArr = new boolean[1];
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            cl2 cl2Var2 = null;
            cl2 cl2Var3 = null;
            while (true) {
                long j6 = p50Var.c;
                i = i4;
                if (i5 >= 2) {
                    ul9Var = ul9Var2;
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
                    float[] d = uhb.d(ul9Var2, j5, i8 != 0 ? j6 : j5 + j7, jArr3, uhbVar, null);
                    ul9Var = ul9Var2;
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
                    ug4.b(sb.toString());
                    if (d == null || uhbVar.i) {
                        break;
                    }
                    cl2 C = DictationAsr.C(d, null, zArr);
                    if (C != null) {
                        try {
                            if (!zArr[i]) {
                                if (cl2Var2 == null) {
                                    cl2Var2 = C;
                                }
                                i6++;
                                cl2Var3 = null;
                                if (cl2Var3 == null || i8 != 0 || d.length / 16 < j7 - 2000) {
                                    break;
                                    break;
                                }
                                i7 = j7 != jArr[i2] ? i2 : i;
                                i5++;
                                ul9Var2 = ul9Var;
                                j5 = j;
                                p50Var = this;
                                jArr2 = jArr;
                                i4 = i;
                                i3 = i2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            cl2Var = C;
                            ug4.e("Dictation: captions: can't hear the video", th);
                            nm.h3(new ahb(uhbVar, cl2Var, (byte) 1));
                        }
                    }
                    cl2Var3 = C;
                    if (cl2Var3 == null) {
                        break;
                    }
                    if (j7 != jArr[i2]) {
                    }
                    i5++;
                    ul9Var2 = ul9Var;
                    j5 = j;
                    p50Var = this;
                    jArr2 = jArr;
                    i4 = i;
                    i3 = i2;
                } catch (Throwable th2) {
                    th = th2;
                    cl2Var = cl2Var3;
                }
            }
            long j8 = jArr[i2] + j;
            int i10 = i6;
            while (i7 != 0 && cl2Var3 == null && i10 < 3) {
                if (uhbVar.i) {
                    break;
                }
                long j9 = j2;
                long i11 = uhbVar.i(j8, j9);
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
                ul9 ul9Var3 = ul9Var;
                float[] d2 = uhb.d(ul9Var3, j3, j10, jArr4, uhbVar, uhbVar.p);
                if (d2 == null || uhbVar.i) {
                    break;
                }
                cl2 C2 = DictationAsr.C(d2, null, zArr);
                if (C2 != null) {
                    try {
                        if (!zArr[i]) {
                            if (cl2Var2 == null) {
                                cl2Var2 = C2;
                            }
                            i10++;
                            cl2Var3 = null;
                            ul9Var = ul9Var3;
                            i2 = 1;
                            j = j11;
                            j8 = j10;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cl2Var = C2;
                        ug4.e("Dictation: captions: can't hear the video", th);
                        nm.h3(new ahb(uhbVar, cl2Var, (byte) 1));
                    }
                }
                cl2Var3 = C2;
                ul9Var = ul9Var3;
                i2 = 1;
                j = j11;
                j8 = j10;
            }
            cl2Var = cl2Var3;
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(cl2Var != null ? "can be made, " + cl2Var : "can't be made (no speech in a language with a model)");
                ug4.b(sb2.toString());
            } catch (Throwable th4) {
                th = th4;
                ug4.e("Dictation: captions: can't hear the video", th);
                nm.h3(new ahb(uhbVar, cl2Var, (byte) 1));
            }
        } catch (Throwable th5) {
            th = th5;
            cl2Var = null;
        }
        nm.h3(new ahb(uhbVar, cl2Var, (byte) 1));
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
    /* JADX WARN: Type inference failed for: r15v13, types: [org.telegram.tgnet.TLRPC$TL_messageService] */
    /* JADX WARN: Type inference failed for: r15v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v16, types: [org.telegram.tgnet.TLRPC$Message] */
    /* JADX WARN: Type inference failed for: r1v71, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r3v20, types: [org.telegram.SQLite.SQLiteCursor] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        k9c k9cVar;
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
        ?? c;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        ?? r10 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                c57 c57Var = (c57) this.d;
                String str = (String) this.e;
                long j2 = this.b;
                long j3 = this.c;
                q50 q50Var = (q50) c57Var.c;
                String str2 = lbf.a;
                jc3 jc3Var = ((z94) q50Var).a.s;
                al U = jc3Var.U();
                jc3Var.V(U, 1008, new kp2(U, str, j3, j2));
                return;
            case 1:
                ((ie2) this.d).e(this.b, this.c, (HashSet) this.e);
                return;
            case 2:
                an3 an3Var = (an3) this.d;
                long j4 = this.b;
                long j5 = this.c;
                xxe xxeVar = (xxe) this.e;
                if (an3Var.H2 == null) {
                    an3Var.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(bn7.a(j4, j5));
                an3Var.H2.t(an3Var, arrayList, null, false, an3Var.O2, an3Var.P2, an3Var.Q2, xxeVar);
                if (an3Var.n2) {
                    an3Var.H2 = null;
                    return;
                }
                return;
            case 3:
                ii4 ii4Var = (ii4) this.d;
                Float f = (Float) this.e;
                long j6 = this.b;
                long j7 = this.c;
                boolean[] zArr = ii4Var.R;
                if (f != null && ii4Var.G != 0 && j6 == 0) {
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
                                ii4Var.G = (long) (j7 / f.floatValue());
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
                if (ii4Var.G == 0 || j6 == 0) {
                    j = 0;
                } else {
                    ii4Var.G = 0L;
                    ii4Var.t = j6;
                    ii4Var.a();
                    if (!ii4Var.P && ii4Var.J) {
                        ii4Var.f();
                    }
                    j = 0;
                }
                if (j6 <= j) {
                    j6 = j7;
                }
                ii4Var.O = j6;
                if (ii4Var.K < ii4Var.e) {
                    ii4Var.d();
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
                TLRPC.TL_forumTopic g = mk7.w1(launchActivity.S).m4.g(j8, j9);
                StringBuilder o = nu8.o(j8, "LaunchActivity openForum after load ", " ");
                o.append(j9);
                o.append(" TL_forumTopic ");
                o.append(g);
                ug4.b(o.toString());
                if (launchActivity.s0 != null) {
                    lt4.a(yv1Var, bn7.a(-j8, j9));
                    ((ActionBarLayout) launchActivity.O()).S(yv1Var);
                    return;
                }
                return;
            case 6:
                ((og6) this.d).m(this.b, (TLRPC.TL_textWithEntities) this.e, this.c);
                return;
            case 7:
                zz6 zz6Var = (zz6) this.d;
                long j10 = this.b;
                long j11 = this.c;
                TLRPC.Message message = (TLRPC.Message) this.e;
                sp6 sp6Var = zz6Var.y1;
                sp6 sp6Var2 = (sp6) zz6Var.x1.f(j10);
                d1c d1cVar = sp6Var2 != null ? (d1c) sp6Var2.f(j11) : null;
                if (d1cVar == null || (k9cVar = d1cVar.reply_to) == null || k9cVar.reply_to_msg_id != message.id) {
                    return;
                }
                sp6 sp6Var3 = (sp6) sp6Var.f(j10);
                sp6 sp6Var4 = sp6Var3;
                if (sp6Var3 == null) {
                    sp6 sp6Var5 = new sp6();
                    sp6Var.k(j10, sp6Var5);
                    sp6Var4 = sp6Var5;
                }
                sp6Var4.k(j11, message);
                SerializedData serializedData = new SerializedData(message.getObjectSize());
                message.serializeToStream(serializedData);
                SharedPreferences.Editor edit = zz6Var.z1.edit();
                if (j11 == 0) {
                    sb = zt6.n(j10, "r_");
                } else {
                    StringBuilder o2 = nu8.o(j10, "rt_", "_");
                    o2.append(j11);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                zz6Var.getNotificationCenter().k(88, Long.valueOf(j10));
                serializedData.cleanup();
                return;
            case 8:
                ((zz6) this.d).T0(this.b, this.c, (ArrayList) this.e, false);
                return;
            case 9:
                ((cn7) this.d).getMessagesController().Y(null, null, null, this.b, true, 1, false, this.c, (lzd) this.e, 0);
                return;
            case 10:
                ((cn7) this.d).getMessagesController().v3(this.b, (g8c) this.e, this.c);
                return;
            case 11:
                cn7 cn7Var = (cn7) this.d;
                long j12 = this.b;
                long j13 = this.c;
                oo1 oo1Var = (oo1) this.e;
                try {
                    SQLiteDatabase sQLiteDatabase = cn7Var.b;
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
                            nm.h3(new yl7((Object) oo1Var, intValue, (byte) 1));
                        } catch (Exception e) {
                            e = e;
                            z4 = true;
                            cn7Var.p(e, z4);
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
                rz7 rz7Var = (rz7) this.d;
                long j14 = this.b;
                long j15 = this.c;
                zkc zkcVar = (zkc) this.e;
                String p = dz7.p(j14, j15, true);
                int i7 = rz7Var.a;
                mk7 w1 = mk7.w1(i7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i7);
                cn7 c0 = cn7.c0(i7);
                dz7 n = dz7.n(i7);
                int h = zt6.h("notify2_", p, rz7Var.b(), -1);
                int h2 = zt6.h("notifyuntil_", p, rz7Var.b(), 0);
                SharedPreferences.Editor edit2 = rz7Var.b().edit();
                if ((zkcVar.flags & 2) != 0) {
                    edit2.putBoolean(h50.i("silent_", p), zkcVar.silent);
                } else {
                    edit2.remove("silent_" + p);
                }
                if ((zkcVar.flags & 64) != 0) {
                    edit2.putBoolean(h50.i("stories_", p), !zkcVar.stories_muted);
                } else {
                    edit2.remove("stories_" + p);
                }
                g0c g0cVar = j15 == 0 ? (g0c) w1.W.f(j14) : null;
                if (g0cVar != null) {
                    g0cVar.notify_settings = zkcVar;
                }
                if ((zkcVar.flags & 4) == 0) {
                    if (h != -1) {
                        if (g0cVar != null) {
                            g0cVar.notify_settings.mute_until = 0;
                        }
                        edit2.remove("notify2_" + p);
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (j15 == 0) {
                        c0.L1(j14, 0L);
                    }
                } else {
                    if (zkcVar.mute_until > connectionsManager.getCurrentTime()) {
                        if (zkcVar.mute_until <= connectionsManager.getCurrentTime() + 31536000) {
                            if (h == 3 && h2 == zkcVar.mute_until) {
                                z6 = false;
                            } else {
                                edit2.putInt("notify2_" + p, 3);
                                edit2.putInt("notifyuntil_" + p, zkcVar.mute_until);
                                if (g0cVar != null) {
                                    g0cVar.notify_settings.mute_until = 0;
                                }
                                z6 = true;
                            }
                            i3 = zkcVar.mute_until;
                        } else if (h != 2) {
                            edit2.putInt("notify2_" + p, 2);
                            if (g0cVar != null) {
                                g0cVar.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                            i3 = 0;
                            z6 = true;
                        } else {
                            i3 = 0;
                            z6 = false;
                        }
                        if (j15 == 0) {
                            c0.L1(j14, (i3 << 32) | 1);
                            n.N(j14);
                        }
                        rz7Var.a(zkcVar.android_sound, edit2, j14, j15, 0);
                        edit2.apply();
                        if (z6) {
                            return;
                        }
                        nm.h3(new kv7(rz7Var, (byte) 6));
                        return;
                    }
                    if (h == 0 || h == 1) {
                        z5 = false;
                    } else {
                        if (g0cVar != null) {
                            i2 = 0;
                            g0cVar.notify_settings.mute_until = 0;
                        } else {
                            i2 = 0;
                        }
                        edit2.putInt("notify2_" + p, i2);
                        z5 = true;
                    }
                    if (j15 == 0) {
                        c0.L1(j14, 0L);
                    }
                }
                z6 = z5;
                rz7Var.a(zkcVar.android_sound, edit2, j14, j15, 0);
                edit2.apply();
                if (z6) {
                }
                break;
            case 13:
                ArrayList arrayList2 = (ArrayList) this.d;
                cn7 cn7Var2 = (cn7) this.e;
                long j16 = this.b;
                long j17 = this.c;
                try {
                    try {
                        int size = arrayList2.size();
                        int i8 = 8;
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj = arrayList2.get(i9);
                            i9++;
                            i8 += ((xrc) obj).getObjectSize();
                        }
                        nativeByteBuffer = new NativeByteBuffer(i8);
                        try {
                            Vector.serialize(nativeByteBuffer, arrayList2);
                            sQLitePreparedStatement = cn7Var2.b.executeFast("REPLACE INTO star_gift_attributes VALUES(?, ?, ?)");
                            sQLitePreparedStatement.bindLong(1, j16);
                            sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                            sQLitePreparedStatement.bindLong(3, j17);
                            sQLitePreparedStatement.step();
                            sQLitePreparedStatement.dispose();
                        } catch (Exception e3) {
                            e = e3;
                            ug4.g(e, true);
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
                iz9 iz9Var = (iz9) this.d;
                fz9 fz9Var = (fz9) this.e;
                long j18 = this.b;
                long j19 = this.c;
                synchronized (iz9Var.g) {
                    if (fz9Var.d || fz9Var.e) {
                        return;
                    }
                    iz9Var.e.a(fz9Var.a, fz9Var.b, j18, j19);
                    return;
                }
            case 15:
                t7a t7aVar = (t7a) this.d;
                long j20 = this.b;
                TLRPC.EncryptedChat encryptedChat3 = (TLRPC.EncryptedChat) this.e;
                long j21 = this.c;
                try {
                    if (encryptedChat3.admin_id == t7aVar.getUserConfig().e() && (j20 & 1) == 0) {
                        j20++;
                    }
                    if (j20 <= j21) {
                        int i10 = (int) j20;
                        int i11 = (int) j21;
                        SQLiteDatabase sQLiteDatabase2 = t7aVar.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid FROM requested_holes WHERE uid = " + encryptedChat3.id + " AND ((seq_out_start >= " + i10 + " AND " + i10 + " <= seq_out_end) OR (seq_out_start >= " + i11 + " AND " + i11 + " <= seq_out_end))", new Object[0]);
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (next) {
                            return;
                        }
                        long E = gj3.E(encryptedChat3.id);
                        SparseArray sparseArray = new SparseArray();
                        ArrayList arrayList3 = new ArrayList();
                        while (j20 <= j21) {
                            sparseArray.put((int) j20, null);
                            j20 += 2;
                        }
                        SQLiteDatabase sQLiteDatabase3 = t7aVar.getMessagesStorage().b;
                        Locale locale4 = Locale.US;
                        ?? queryFinalized3 = sQLiteDatabase3.queryFinalized("SELECT m.data, r.random_id, s.seq_in, s.seq_out, m.ttl, s.mid FROM messages_seq as s LEFT JOIN randoms_v2 as r ON r.mid = s.mid LEFT JOIN messages_v2 as m ON m.mid = s.mid WHERE m.uid = " + E + " AND m.out = 1 AND s.seq_out >= " + i10 + " AND s.seq_out <= " + i11 + " ORDER BY seq_out ASC", new Object[0]);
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
                            ?? byteBufferValue = queryFinalized3.byteBufferValue(r10);
                            if (byteBufferValue != 0) {
                                c = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r10), r10);
                                i4 = i10;
                                i5 = i11;
                                c.readAttachPath(byteBufferValue, t7aVar.getUserConfig().n);
                                byteBufferValue.reuse();
                                c.random_id = longValue;
                                c.dialog_id = j22;
                                c.seq_in = intValue2;
                                c.seq_out = intValue3;
                                c.ttl = queryFinalized3.intValue(4);
                                i6 = intValue3;
                                encryptedChat2 = encryptedChat4;
                            } else {
                                i4 = i10;
                                i5 = i11;
                                encryptedChat2 = encryptedChat4;
                                i6 = intValue3;
                                c = t7aVar.c(intValue4, i6, intValue2, longValue, encryptedChat2);
                            }
                            arrayList3.add(c);
                            sparseArray.remove(i6);
                            i10 = i4;
                            E = j22;
                            encryptedChat3 = encryptedChat2;
                            i11 = i5;
                            r10 = 0;
                        }
                        TLRPC.EncryptedChat encryptedChat5 = encryptedChat3;
                        int i12 = i10;
                        int i13 = i11;
                        queryFinalized3.dispose();
                        if (sparseArray.size() != 0) {
                            int i14 = 0;
                            while (i14 < sparseArray.size()) {
                                int keyAt = sparseArray.keyAt(i14);
                                arrayList3.add(t7aVar.c(t7aVar.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), encryptedChat5));
                                i14++;
                                encryptedChat5 = encryptedChat5;
                            }
                            encryptedChat = encryptedChat5;
                            t7aVar.getUserConfig().u(false);
                        } else {
                            encryptedChat = encryptedChat5;
                        }
                        Collections.sort(arrayList3, new k3a((byte) 3));
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(encryptedChat);
                        nm.h3(new r7a(t7aVar, arrayList3, (byte) 0));
                        oha sendMessagesHelper = t7aVar.getSendMessagesHelper();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        sendMessagesHelper.getClass();
                        nm.h3(new qg7((Object) sendMessagesHelper, (Object) arrayList5, (Object) arrayList6, (Object) arrayList4, (Object) arrayList3, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = t7aVar.getMessagesStorage().b;
                        Locale locale5 = Locale.US;
                        sQLiteDatabase4.executeFast("REPLACE INTO requested_holes VALUES(" + encryptedChat.id + ", " + i12 + ", " + i13 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    ug4.g(e5, true);
                    return;
                }
            case 16:
                v4b v4bVar = (v4b) this.d;
                a9b a9bVar = new a9b(v4bVar.getContext(), v4bVar.K0, this.b, 11, null, new hb9((Object) v4bVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 5), 0L);
                a9bVar.setOnDismissListener(new n2b(v4bVar, b));
                a9bVar.show();
                return;
            case 17:
                a();
                return;
            default:
                uk9 uk9Var = (uk9) this.d;
                String str4 = (String) this.e;
                long j23 = this.b;
                long j24 = this.c;
                lgf lgfVar = (lgf) uk9Var.c;
                String str5 = lbf.a;
                jc3 jc3Var2 = ((z94) lgfVar).a.s;
                al U2 = jc3Var2.U();
                jc3Var2.V(U2, 1016, new fc3(U2, str4, j24, j23));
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
