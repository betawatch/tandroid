// default package

import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Pair;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bu3 extends ph0 implements ax7 {
    public static volatile bu3[] X = new bu3[4];
    public int H;
    public boolean I;
    public final sp6 J;
    public final ArrayList K;
    public final ArrayList L;
    public final SparseArray M;
    public final au3 N;
    public final au3 O;
    public final au3 P;
    public final au3 Q;
    public final au3 R;
    public final au3 S;
    public int T;
    public int U;
    public int V;
    public final o1 W;
    public int a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public final HashMap f;
    public final HashMap h;
    public final HashMap n;
    public final HashMap r;
    public final SparseArray s;
    public boolean w;
    public final HashMap x;
    public final ArrayList y;

    /* JADX WARN: Removed duplicated region for block: B:33:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bu3(int i) {
        super(i);
        byte b;
        Object obj;
        this.a = 0;
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new HashMap();
        this.h = new HashMap();
        this.n = new HashMap();
        this.r = new HashMap();
        this.s = new SparseArray();
        this.w = false;
        this.x = new HashMap();
        this.y = new ArrayList();
        this.H = 0;
        this.J = new sp6();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new SparseArray();
        this.W = new o1(this, (byte) 29);
        SharedPreferences sharedPreferences = mk7.w1(this.currentAccount).d4;
        au3 au3Var = new au3(sharedPreferences.getString("preset0", "1_1_1_1_1048576_512000_512000_524288_0_0_1_1_50_0"), "1_1_1_1_1048576_512000_512000_524288_0_0_1_1_50_0");
        this.N = au3Var;
        au3Var.e = false;
        this.O = new au3(sharedPreferences.getString("preset1", "13_13_13_13_1048576_10485760_1048576_524288_1_1_1_0_100_1"), "13_13_13_13_1048576_10485760_1048576_524288_1_1_1_0_100_1");
        this.P = new au3(sharedPreferences.getString("preset2", "13_13_13_13_1048576_15728640_3145728_524288_1_1_1_0_100_1"), "13_13_13_13_1048576_15728640_3145728_524288_1_1_1_0_100_1");
        boolean contains = sharedPreferences.contains("newConfig");
        if (contains || !getUserConfig().o()) {
            this.Q = new au3(sharedPreferences.getString("mobilePreset", "13_13_13_13_1048576_10485760_1048576_524288_1_1_1_0_100_1"), "13_13_13_13_1048576_10485760_1048576_524288_1_1_1_0_100_1");
            this.R = new au3(sharedPreferences.getString("wifiPreset", "13_13_13_13_1048576_15728640_3145728_524288_1_1_1_0_100_1"), "13_13_13_13_1048576_15728640_3145728_524288_1_1_1_0_100_1");
            this.S = new au3(sharedPreferences.getString("roamingPreset", "1_1_1_1_1048576_512000_512000_524288_0_0_1_1_50_0"), "1_1_1_1_1048576_512000_512000_524288_0_0_1_1_50_0");
            this.T = sharedPreferences.getInt("currentMobilePreset", 3);
            this.U = sharedPreferences.getInt("currentWifiPreset", 3);
            this.V = sharedPreferences.getInt("currentRoamingPreset", 3);
            if (!contains) {
                b = 1;
                sharedPreferences.edit().putBoolean("newConfig", true).commit();
                nm.h3(new xt3(this, b));
                gl glVar = new gl(this, (byte) 4);
                IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
                if (Build.VERSION.SDK_INT < 33) {
                    a.b.registerReceiver(glVar, intentFilter, 4);
                } else {
                    a.b.registerReceiver(glVar, intentFilter);
                }
                if (getUserConfig().o()) {
                    return;
                }
                g();
                return;
            }
        } else {
            int[] iArr = new int[4];
            int[] iArr2 = new int[4];
            int[] iArr3 = new int[4];
            long[] jArr = new long[7];
            long[] jArr2 = new long[7];
            long[] jArr3 = new long[7];
            int i2 = 0;
            for (int i3 = 4; i2 < i3; i3 = 4) {
                int i4 = i2;
                StringBuilder sb = new StringBuilder("mobileDataDownloadMask");
                Object obj2 = "";
                if (i4 == 0) {
                    obj = "";
                } else {
                    obj = "";
                    obj2 = Integer.valueOf(i4);
                }
                sb.append(obj2);
                String sb2 = sb.toString();
                if (i4 == 0 || sharedPreferences.contains(sb2)) {
                    iArr[i4] = sharedPreferences.getInt(sb2, 13);
                    StringBuilder sb3 = new StringBuilder("wifiDownloadMask");
                    sb3.append(i4 == 0 ? obj : Integer.valueOf(i4));
                    iArr2[i4] = sharedPreferences.getInt(sb3.toString(), 13);
                    StringBuilder sb4 = new StringBuilder("roamingDownloadMask");
                    sb4.append(i4 == 0 ? obj : Integer.valueOf(i4));
                    iArr3[i4] = sharedPreferences.getInt(sb4.toString(), 1);
                } else {
                    iArr[i4] = iArr[0];
                    iArr2[i4] = iArr2[0];
                    iArr3[i4] = iArr3[0];
                }
                i2 = i4 + 1;
            }
            jArr[2] = sharedPreferences.getLong("mobileMaxDownloadSize2", this.O.b[1]);
            jArr[3] = sharedPreferences.getLong("mobileMaxDownloadSize3", this.O.b[2]);
            jArr2[2] = sharedPreferences.getLong("wifiMaxDownloadSize2", this.P.b[1]);
            jArr2[3] = sharedPreferences.getLong("wifiMaxDownloadSize3", this.P.b[2]);
            jArr3[2] = sharedPreferences.getLong("roamingMaxDownloadSize2", this.N.b[1]);
            jArr3[3] = sharedPreferences.getLong("roamingMaxDownloadSize3", this.N.b[2]);
            boolean z = sharedPreferences.getBoolean("globalAutodownloadEnabled", true);
            au3 au3Var2 = new au3(iArr, this.O.b[0], jArr[2], jArr[3], true, true, z, false, 100, false);
            this.Q = au3Var2;
            au3 au3Var3 = new au3(iArr2, this.P.b[0], jArr2[2], jArr2[3], true, true, z, false, 100, true);
            this.R = au3Var3;
            au3 au3Var4 = new au3(iArr3, this.N.b[0], jArr3[2], jArr3[3], false, false, z, true, 50, true);
            this.S = au3Var4;
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean("newConfig", true);
            edit.putString("mobilePreset", au3Var2.toString());
            edit.putString("wifiPreset", au3Var3.toString());
            edit.putString("roamingPreset", au3Var4.toString());
            this.T = 3;
            edit.putInt("currentMobilePreset", 3);
            this.U = 3;
            edit.putInt("currentWifiPreset", 3);
            this.V = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.commit();
        }
        b = 1;
        nm.h3(new xt3(this, b));
        gl glVar2 = new gl(this, (byte) 4);
        IntentFilter intentFilter2 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        if (Build.VERSION.SDK_INT < 33) {
        }
        if (getUserConfig().o()) {
        }
    }

    public static bu3 q(int i) {
        bu3 bu3Var;
        bu3 bu3Var2 = X[i];
        if (bu3Var2 != null) {
            return bu3Var2;
        }
        synchronized (bu3.class) {
            bu3Var = X[i];
            if (bu3Var == null) {
                bu3[] bu3VarArr = X;
                bu3 bu3Var3 = new bu3(i);
                bu3VarArr[i] = bu3Var3;
                bu3Var = bu3Var3;
            }
        }
        return bu3Var;
    }

    public static float r(long[] jArr) {
        if (jArr.length < 2) {
            return 0.0f;
        }
        long j = jArr[1];
        if (j != 0) {
            return Math.min(1.0f, jArr[0] / j);
        }
        return 0.0f;
    }

    public static int x(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 4) {
            return 1;
        }
        return i == 8 ? 2 : 0;
    }

    public final void a(String str, dc7 dc7Var, zt3 zt3Var) {
        if (this.w) {
            this.x.put(str, zt3Var);
            return;
        }
        v(zt3Var);
        HashMap hashMap = this.n;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(new WeakReference(zt3Var));
        if (dc7Var != null) {
            HashMap hashMap2 = this.r;
            ArrayList arrayList2 = (ArrayList) hashMap2.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap2.put(str, arrayList2);
            }
            arrayList2.add(dc7Var);
        }
        this.s.put(zt3Var.getObserverTag(), str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (getContactsController().j0.containsKey(java.lang.Long.valueOf(r5.user_id)) != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0088, code lost:
    
        if (getContactsController().j0.containsKey(java.lang.Long.valueOf(r14.from_id.user_id)) != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00c5, code lost:
    
        if (getContactsController().j0.containsKey(java.lang.Long.valueOf(r14.from_id.user_id)) != false) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(TLRPC.Message message) {
        int i;
        char c;
        int e;
        au3 n;
        if (message == null || (message.media instanceof TLRPC.TL_messageMediaStory)) {
            return f() ? 2 : 0;
        }
        boolean Z4 = dc7.Z4(message);
        if (Z4 || dc7.H3(message) || dc7.w4(message) || (dc7.s1(message) instanceof TLRPC.TL_messageMediaGame)) {
            i = 4;
        } else if (dc7.f5(message)) {
            i = 2;
        } else {
            if (!dc7.f4(message) && !dc7.J4(message) && !dc7.X2(message)) {
                if (dc7.J0(message) != null) {
                    i = 8;
                }
            }
            i = 1;
        }
        ukc ukcVar = message.peer_id;
        if (ukcVar != null) {
            if (ukcVar.user_id == 0) {
                if (ukcVar.chat_id != 0) {
                    if (message.from_id instanceof llc) {
                    }
                    c = 2;
                } else {
                    bxb O0 = ukcVar.channel_id != 0 ? getMessagesController().O0(Long.valueOf(message.peer_id.channel_id)) : null;
                    if (qe2.T(O0) && O0.megagroup) {
                        if (message.from_id instanceof llc) {
                        }
                        c = 2;
                    } else {
                        c = 3;
                    }
                }
                e = a.e();
                if (e == 1) {
                    if (this.R.g) {
                        n = p();
                        int i2 = n.a[c];
                        long[] jArr = n.b;
                        long max = i == 2 ? Math.max(524288L, jArr[x(i)]) : jArr[x(i)];
                        long u1 = dc7.u1(dc7.s1(message));
                        if (Z4 || !n.c || u1 <= max || max <= 2097152) {
                            if ((i != 1 || (u1 != 0 && u1 <= max)) && (i == 2 || (i2 & i) != 0)) {
                                return 1;
                            }
                        } else if ((i2 & i) != 0) {
                        }
                    }
                }
                if (e == 2) {
                    if (this.S.g) {
                        n = o();
                        int i22 = n.a[c];
                        long[] jArr2 = n.b;
                        if (i == 2) {
                        }
                        long u12 = dc7.u1(dc7.s1(message));
                        if (Z4) {
                        }
                        if (i != 1) {
                        }
                        return 1;
                    }
                }
                if (this.Q.g) {
                    n = n();
                    int i222 = n.a[c];
                    long[] jArr22 = n.b;
                    if (i == 2) {
                    }
                    long u122 = dc7.u1(dc7.s1(message));
                    if (Z4) {
                    }
                    if (i != 1) {
                    }
                    return 1;
                }
            }
            c = 0;
            e = a.e();
            if (e == 1) {
            }
        }
        c = 1;
        e = a.e();
        if (e == 1) {
        }
    }

    public final boolean c(int i, long j) {
        au3 n;
        int e = a.e();
        if (e == 1) {
            if (!this.R.g) {
                return false;
            }
            n = p();
        } else if (e == 2) {
            if (!this.S.g) {
                return false;
            }
            n = o();
        } else {
            if (!this.Q.g) {
                return false;
            }
            n = n();
        }
        int i2 = n.a[1];
        long j2 = n.b[x(i)];
        if (i == 1 || (j != 0 && j <= j2)) {
            return i == 2 || (i2 & i) != 0;
        }
        return false;
    }

    public final boolean d(dc7 dc7Var) {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        if (dc7Var.D == 23) {
            boolean z = apa.a;
            return (!tuh.e(1024) || (storyItem = ((TLRPC.TL_messageMediaStory) dc7.r1(dc7Var)).storyItem) == null || (messageMedia = storyItem.media) == null || messageMedia.document == null || !storyItem.isPublic) ? false : true;
        }
        if (dc7Var.a1 != null) {
            return true;
        }
        return !dc7Var.L3() && e(dc7Var) == 1;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sp6 sp6Var = this.J;
        int i3 = ex7.b2;
        SparseArray sparseArray = this.s;
        HashMap hashMap = this.n;
        if (i == i3 || i == ex7.U1) {
            String str = (String) objArr[0];
            Integer num = (Integer) objArr[1];
            this.w = true;
            ArrayList arrayList = (ArrayList) hashMap.get(str);
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    WeakReference weakReference = (WeakReference) arrayList.get(i4);
                    if (weakReference.get() != null) {
                        ((zt3) weakReference.get()).H(num.intValue() == 1);
                        if (num.intValue() != 1) {
                            sparseArray.remove(((zt3) weakReference.get()).getObserverTag());
                        }
                    }
                }
                if (num.intValue() != 1) {
                    hashMap.remove(str);
                }
            }
            this.w = false;
            u();
            h(num.intValue(), str);
            return;
        }
        if (i == ex7.a2 || i == ex7.T1) {
            this.w = true;
            String str2 = (String) objArr[0];
            HashMap hashMap2 = this.r;
            ArrayList arrayList2 = (ArrayList) hashMap2.get(str2);
            if (arrayList2 != null) {
                int size2 = arrayList2.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    ((dc7) arrayList2.get(i5)).z0 = true;
                }
                hashMap2.remove(str2);
            }
            ArrayList arrayList3 = (ArrayList) hashMap.get(str2);
            if (arrayList3 != null) {
                int size3 = arrayList3.size();
                for (int i6 = 0; i6 < size3; i6++) {
                    WeakReference weakReference2 = (WeakReference) arrayList3.get(i6);
                    if (weakReference2.get() != null) {
                        ((zt3) weakReference2.get()).T(str2);
                        sparseArray.remove(((zt3) weakReference2.get()).getObserverTag());
                    }
                }
                hashMap.remove(str2);
            }
            this.w = false;
            u();
            h(0, str2);
            return;
        }
        if (i == ex7.Z1) {
            this.w = true;
            ArrayList arrayList4 = (ArrayList) hashMap.get((String) objArr[0]);
            if (arrayList4 != null) {
                Long l = (Long) objArr[1];
                Long l2 = (Long) objArr[2];
                int size4 = arrayList4.size();
                for (int i7 = 0; i7 < size4; i7++) {
                    WeakReference weakReference3 = (WeakReference) arrayList4.get(i7);
                    if (weakReference3.get() != null) {
                        ((zt3) weakReference3.get()).j(l.longValue(), l2.longValue());
                    }
                }
            }
            this.w = false;
            u();
            return;
        }
        if (i == ex7.Y1) {
            this.w = true;
            String str3 = (String) objArr[0];
            ArrayList arrayList5 = (ArrayList) hashMap.get(str3);
            if (arrayList5 != null) {
                Long l3 = (Long) objArr[1];
                Long l4 = (Long) objArr[2];
                Boolean bool = (Boolean) objArr[3];
                int size5 = arrayList5.size();
                for (int i8 = 0; i8 < size5; i8++) {
                    WeakReference weakReference4 = (WeakReference) arrayList5.get(i8);
                    if (weakReference4.get() != null) {
                        zt3 zt3Var = (zt3) weakReference4.get();
                        long longValue = l3.longValue();
                        long longValue2 = l4.longValue();
                        bool.getClass();
                        zt3Var.n(longValue, longValue2);
                    }
                }
            }
            this.w = false;
            u();
            try {
                ArrayList arrayList6 = (ArrayList) getSendMessagesHelper().a.get(str3);
                if (arrayList6 != null) {
                    for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                        aha ahaVar = (aha) arrayList6.get(i9);
                        if (ahaVar.n == null) {
                            long j = ahaVar.a;
                            Long l5 = (Long) sp6Var.f(j);
                            if (ahaVar.e != 4) {
                                ahaVar.m.I0();
                                if (l5 == null || l5.longValue() + 4000 < System.currentTimeMillis()) {
                                    if (ahaVar.m.u4()) {
                                        getMessagesController().U4(8, 0, j, 0L, null);
                                    } else if (dc7.Z4(ahaVar.m.k)) {
                                        getMessagesController().U4(5, 0, j, 0L, null);
                                    } else if (dc7.f5(ahaVar.m.k)) {
                                        getMessagesController().U4(9, 0, j, 0L, null);
                                    } else if (ahaVar.m.I0() != null) {
                                        getMessagesController().U4(3, 0, j, 0L, null);
                                    } else if (ahaVar.g != null) {
                                        getMessagesController().U4(4, 0, j, 0L, null);
                                    }
                                    sp6Var.k(j, Long.valueOf(System.currentTimeMillis()));
                                }
                            } else if (l5 == null || l5.longValue() + 4000 < System.currentTimeMillis()) {
                                dc7 dc7Var = (dc7) ahaVar.E.get(str3 + "_i");
                                if (dc7Var != null) {
                                    if (dc7.Z4(dc7Var.k)) {
                                        getMessagesController().U4(5, 0, j, 0L, null);
                                    } else if (dc7Var.I0() != null) {
                                        getMessagesController().U4(3, 0, j, 0L, null);
                                    }
                                    sp6Var.k(j, Long.valueOf(System.currentTimeMillis()));
                                }
                                getMessagesController().U4(4, 0, j, 0L, null);
                                sp6Var.k(j, Long.valueOf(System.currentTimeMillis()));
                            }
                        }
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
    
        if (getContactsController().j0.containsKey(java.lang.Long.valueOf(r6.user_id)) != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0094, code lost:
    
        if (getContactsController().j0.containsKey(java.lang.Long.valueOf(r1.from_id.user_id)) != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00d1, code lost:
    
        if (getContactsController().j0.containsKey(java.lang.Long.valueOf(r1.from_id.user_id)) != false) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(dc7 dc7Var) {
        TLRPC.Message message;
        int i;
        char c;
        int e;
        au3 n;
        xff xffVar;
        long u1;
        if (dc7Var != null && (message = dc7Var.k) != null) {
            if (!(message.media instanceof TLRPC.TL_messageMediaStory)) {
                boolean Z4 = dc7.Z4(message);
                if (Z4 || dc7.H3(message) || dc7.w4(message) || (dc7.s1(message) instanceof TLRPC.TL_messageMediaGame)) {
                    i = 4;
                } else if (dc7.f5(message)) {
                    i = 2;
                } else if (dc7.f4(message) || dc7.J4(message) || dc7.X2(message)) {
                    i = 1;
                } else if (dc7.J0(message) != null) {
                    i = 8;
                }
                ukc ukcVar = message.peer_id;
                if (ukcVar != null) {
                    if (ukcVar.user_id == 0) {
                        if (ukcVar.chat_id != 0) {
                            if (message.from_id instanceof llc) {
                            }
                            c = 2;
                        } else {
                            bxb O0 = ukcVar.channel_id != 0 ? getMessagesController().O0(Long.valueOf(message.peer_id.channel_id)) : null;
                            if (qe2.T(O0) && O0.megagroup) {
                                if (message.from_id instanceof llc) {
                                }
                                c = 2;
                            } else {
                                c = 3;
                            }
                        }
                        e = a.e();
                        if (e == 1) {
                            if (this.R.g) {
                                n = p();
                                int i2 = n.a[c];
                                long[] jArr = n.b;
                                long max = i == 2 ? Math.max(524288L, jArr[x(i)]) : jArr[x(i)];
                                xffVar = dc7Var.p3;
                                if (xffVar != null) {
                                    u1 = xffVar.g.size;
                                } else {
                                    xff xffVar2 = dc7Var.q3;
                                    u1 = xffVar2 != null ? xffVar2.g.size : dc7.u1(dc7.s1(message));
                                }
                                if (Z4 || !n.c || u1 <= max || max <= 2097152) {
                                    if ((i != 1 || (u1 != 0 && u1 <= max)) && (i == 2 || (i2 & i) != 0)) {
                                        return 1;
                                    }
                                } else if ((i2 & i) != 0) {
                                }
                            }
                        } else if (e == 2) {
                            if (this.S.g) {
                                n = o();
                                int i22 = n.a[c];
                                long[] jArr2 = n.b;
                                if (i == 2) {
                                }
                                xffVar = dc7Var.p3;
                                if (xffVar != null) {
                                }
                                if (Z4) {
                                }
                                if (i != 1) {
                                }
                                return 1;
                            }
                        } else if (this.Q.g) {
                            n = n();
                            int i222 = n.a[c];
                            long[] jArr22 = n.b;
                            if (i == 2) {
                            }
                            xffVar = dc7Var.p3;
                            if (xffVar != null) {
                            }
                            if (Z4) {
                            }
                            if (i != 1) {
                            }
                            return 1;
                        }
                        return 2;
                    }
                    c = 0;
                    e = a.e();
                    if (e == 1) {
                    }
                    return 2;
                }
                c = 1;
                e = a.e();
                if (e == 1) {
                }
                return 2;
            }
            if (f()) {
                return 2;
            }
        }
        return 0;
    }

    public final boolean f() {
        au3 n;
        int e = a.e();
        if (e == 1) {
            if (!this.R.g) {
                return false;
            }
            n = p();
        } else if (e == 2) {
            if (!this.S.g) {
                return false;
            }
            n = o();
        } else {
            if (!this.Q.g) {
                return false;
            }
            n = n();
        }
        return n.e;
    }

    public final void g() {
        int i;
        int m = m();
        if (m != this.a) {
            this.a = m;
            int i2 = m & 1;
            ArrayList arrayList = this.b;
            if (i2 == 0) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    cu3 cu3Var = (cu3) arrayList.get(i3);
                    TLObject tLObject = cu3Var.a;
                    if (tLObject instanceof TLRPC.Photo) {
                        getFileLoader().f(pg4.y(((TLRPC.Photo) tLObject).sizes, nm.b1(false), false, null, false));
                    } else if (tLObject instanceof TLRPC.Document) {
                        getFileLoader().g((TLRPC.Document) cu3Var.a);
                    }
                }
                arrayList.clear();
            } else if (arrayList.isEmpty()) {
                t(1);
            }
            int i4 = m & 2;
            ArrayList arrayList2 = this.c;
            if (i4 == 0) {
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    getFileLoader().g((TLRPC.Document) ((cu3) arrayList2.get(i5)).a);
                }
                arrayList2.clear();
            } else if (arrayList2.isEmpty()) {
                t(2);
            }
            int i6 = m & 8;
            ArrayList arrayList3 = this.d;
            if (i6 == 0) {
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    getFileLoader().g((TLRPC.Document) ((cu3) arrayList3.get(i7)).a);
                }
                arrayList3.clear();
            } else if (arrayList3.isEmpty()) {
                t(8);
            }
            int i8 = m & 4;
            ArrayList arrayList4 = this.e;
            if (i8 == 0) {
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    getFileLoader().g((TLRPC.Document) ((cu3) arrayList4.get(i9)).a);
                }
                arrayList4.clear();
            } else if (arrayList4.isEmpty()) {
                t(4);
            }
            if (this.Q.g || this.S.g || this.R.g) {
                i = 0;
                for (int i10 = 0; i10 < 4; i10++) {
                    if ((n().a[i10] & 1) != 0 || (p().a[i10] & 1) != 0 || (o().a[i10] & 1) != 0) {
                        i |= 1;
                    }
                    if ((n().a[i10] & 2) != 0 || (p().a[i10] & 2) != 0 || (o().a[i10] & 2) != 0) {
                        i |= 2;
                    }
                    if ((n().a[i10] & 4) != 0 || (p().a[i10] & 4) != 0 || (o().a[i10] & 4) != 0) {
                        i |= 4;
                    }
                    if ((n().a[i10] & 8) != 0 || (p().a[i10] & 8) != 0 || (o().a[i10] & 8) != 0) {
                        i |= 8;
                    }
                }
            } else {
                i = 0;
            }
            if (i == 0) {
                getMessagesStorage().s(0);
                return;
            }
            if ((i & 1) == 0) {
                getMessagesStorage().s(1);
            }
            if ((i & 2) == 0) {
                getMessagesStorage().s(2);
            }
            if ((i & 4) == 0) {
                getMessagesStorage().s(4);
            }
            if ((i & 8) == 0) {
                getMessagesStorage().s(8);
            }
        }
    }

    public final void h(int i, String str) {
        HashMap hashMap = this.f;
        cu3 cu3Var = (cu3) hashMap.get(str);
        if (cu3Var != null) {
            hashMap.remove(str);
            this.h.remove(new Pair(Long.valueOf(cu3Var.c), Integer.valueOf(cu3Var.b)));
            if (i == 0 || i == 2) {
                cn7 messagesStorage = getMessagesStorage();
                long j = cu3Var.c;
                messagesStorage.a.b(new cl7(messagesStorage, cu3Var.b, j, (byte) 6));
            }
            int i2 = cu3Var.b;
            if (i2 == 1) {
                ArrayList arrayList = this.b;
                arrayList.remove(cu3Var);
                if (arrayList.isEmpty()) {
                    t(1);
                    return;
                }
                return;
            }
            if (i2 == 2) {
                ArrayList arrayList2 = this.c;
                arrayList2.remove(cu3Var);
                if (arrayList2.isEmpty()) {
                    t(2);
                    return;
                }
                return;
            }
            if (i2 == 4) {
                ArrayList arrayList3 = this.e;
                arrayList3.remove(cu3Var);
                if (arrayList3.isEmpty()) {
                    t(4);
                    return;
                }
                return;
            }
            if (i2 == 8) {
                ArrayList arrayList4 = this.d;
                arrayList4.remove(cu3Var);
                if (arrayList4.isEmpty()) {
                    t(8);
                }
            }
        }
    }

    public final void i(int i, long j) {
        SparseArray sparseArray = this.M;
        dc7 dc7Var = (dc7) sparseArray.get(i);
        if (dc7Var == null || dc7.E0(dc7Var.k) != j) {
            return;
        }
        sparseArray.remove(i);
        if (sparseArray.size() == 0) {
            getNotificationCenter().k(ex7.k5, new Object[0]);
        }
    }

    public final void j(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.L;
                if (i2 >= arrayList2.size()) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList3 = this.K;
                        if (i3 >= arrayList3.size()) {
                            break;
                        }
                        if (((dc7) arrayList.get(i)).j1() == ((dc7) arrayList3.get(i3)).j1() && dc7.E0(((dc7) arrayList3.get(i3)).k) == dc7.E0(((dc7) arrayList.get(i)).k)) {
                            arrayList3.remove(i3);
                            break;
                        }
                        i3++;
                    }
                } else {
                    if (((dc7) arrayList.get(i)).j1() == ((dc7) arrayList2.get(i2)).j1() && dc7.E0(((dc7) arrayList2.get(i2)).k) == dc7.E0(((dc7) arrayList.get(i)).k)) {
                        arrayList2.remove(i2);
                        break;
                    }
                    i2++;
                }
            }
            ((dc7) arrayList.get(i)).P = false;
            pg4.I(this.currentAccount).a0(((dc7) arrayList.get(i)).I0(), arrayList.get(i), 0, 0);
            pg4.I(this.currentAccount).g(((dc7) arrayList.get(i)).I0());
        }
        getNotificationCenter().k(ex7.k5, new Object[0]);
        getMessagesStorage().a.b(new pg2(this, arrayList, (byte) 3));
    }

    public final int k() {
        int i = this.H;
        this.H = i + 1;
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int l() {
        int[] iArr;
        int i;
        int e = a.e();
        if (e != 1) {
            if (e == 2) {
                if (this.S.g) {
                    iArr = o().a;
                    int i2 = 0;
                    while (i < iArr.length) {
                    }
                    return i2;
                }
                return 0;
            }
            if (this.Q.g) {
                iArr = n().a;
                int i22 = 0;
                while (i < iArr.length) {
                }
                return i22;
            }
            return 0;
        }
        if (this.R.g) {
            iArr = p().a;
            int i222 = 0;
            for (i = 0; i < iArr.length; i++) {
                int i3 = iArr[i];
                int i4 = (i3 & 1) != 0 ? 1 : 0;
                if ((i3 & 2) != 0) {
                    i4 |= 2;
                }
                if ((i3 & 4) != 0) {
                    i4 |= 4;
                }
                if ((i3 & 8) != 0) {
                    i4 |= 8;
                }
                i222 |= i4 << (i << 3);
            }
            return i222;
        }
        return 0;
    }

    public final int m() {
        int e = a.e();
        int i = 0;
        if (e == 1) {
            if (this.R.g) {
                int i2 = 0;
                while (i < 4) {
                    i2 |= p().a[i];
                    i++;
                }
                return i2;
            }
        } else if (e == 2) {
            if (this.S.g) {
                int i3 = 0;
                while (i < 4) {
                    i3 |= o().a[i];
                    i++;
                }
                return i3;
            }
        } else if (this.Q.g) {
            int i4 = 0;
            while (i < 4) {
                i4 |= n().a[i];
                i++;
            }
            return i4;
        }
        return 0;
    }

    public final au3 n() {
        int i = this.T;
        return i == 0 ? this.N : i == 1 ? this.O : i == 2 ? this.P : this.Q;
    }

    public final au3 o() {
        int i = this.V;
        return i == 0 ? this.N : i == 1 ? this.O : i == 2 ? this.P : this.S;
    }

    public final au3 p() {
        int i = this.U;
        return i == 0 ? this.N : i == 1 ? this.O : i == 2 ? this.P : this.R;
    }

    public final void s(boolean z) {
        if (this.I) {
            return;
        }
        if (z || Math.abs(System.currentTimeMillis() - getUserConfig().e0) >= 86400000) {
            this.I = true;
            getConnectionsManager().sendRequest(new cnd((byte) 3), new fg(this, (byte) 21));
        }
    }

    public final void t(int i) {
        int m = m();
        byte b = 1;
        if ((m & 1) != 0 && (i & 1) != 0 && this.b.isEmpty()) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new nm7(messagesStorage, b, b));
        }
        if ((m & 2) != 0 && (i & 2) != 0 && this.c.isEmpty()) {
            cn7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new nm7(messagesStorage2, 2, b));
        }
        if ((m & 4) != 0 && (i & 4) != 0 && this.e.isEmpty()) {
            cn7 messagesStorage3 = getMessagesStorage();
            messagesStorage3.a.b(new nm7(messagesStorage3, 4, b));
        }
        int i2 = 8;
        if ((m & 8) == 0 || (i & 8) == 0 || !this.d.isEmpty()) {
            return;
        }
        cn7 messagesStorage4 = getMessagesStorage();
        messagesStorage4.a.b(new nm7(messagesStorage4, i2, b));
    }

    public final void u() {
        HashMap hashMap = this.x;
        for (Map.Entry entry : hashMap.entrySet()) {
            a((String) entry.getKey(), null, (zt3) entry.getValue());
        }
        hashMap.clear();
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            v((zt3) obj);
        }
        arrayList.clear();
    }

    public final void v(zt3 zt3Var) {
        if (this.w) {
            this.y.add(zt3Var);
            return;
        }
        int observerTag = zt3Var.getObserverTag();
        SparseArray sparseArray = this.s;
        String str = (String) sparseArray.get(observerTag);
        if (str != null) {
            HashMap hashMap = this.n;
            ArrayList arrayList = (ArrayList) hashMap.get(str);
            if (arrayList != null) {
                int i = 0;
                while (i < arrayList.size()) {
                    WeakReference weakReference = (WeakReference) arrayList.get(i);
                    if (weakReference.get() == null || weakReference.get() == zt3Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList.isEmpty()) {
                    hashMap.remove(str);
                }
            }
            sparseArray.remove(zt3Var.getObserverTag());
        }
    }

    public final void w(int i) {
        au3 o;
        boolean z;
        vod vodVar = new vod();
        if (i == 0) {
            o = n();
            z = this.Q.g;
        } else if (i == 1) {
            o = p();
            z = this.R.g;
        } else {
            o = o();
            z = this.S.g;
        }
        jsb jsbVar = new jsb();
        vodVar.settings = jsbVar;
        boolean z2 = o.d;
        long[] jArr = o.b;
        jsbVar.audio_preload_next = z2;
        jsbVar.video_preload_large = o.c;
        jsbVar.phonecalls_less_data = o.f;
        jsbVar.video_upload_maxbitrate = o.h;
        jsbVar.disabled = !z;
        int i2 = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            int[] iArr = o.a;
            if (i2 >= iArr.length) {
                break;
            }
            int i3 = iArr[i2];
            if ((i3 & 1) != 0) {
                z3 = true;
            }
            if ((i3 & 4) != 0) {
                z4 = true;
            }
            if ((i3 & 8) != 0) {
                z5 = true;
            }
            if (z3 && z4 && z5) {
                break;
            } else {
                i2++;
            }
        }
        jsb jsbVar2 = vodVar.settings;
        jsbVar2.photo_size_max = z3 ? (int) jArr[0] : 0;
        jsbVar2.video_size_max = z4 ? jArr[1] : 0L;
        byte b = 2;
        jsbVar2.file_size_max = z5 ? jArr[2] : 0L;
        getConnectionsManager().sendRequest(vodVar, new bg1(b));
    }

    public final void y() {
        ArrayList arrayList = this.K;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (getFileLoader().V(((dc7) arrayList.get(size)).W0())) {
                getFileLoader().a0(((dc7) arrayList.get(size)).I0(), arrayList.get(size), 2, 0);
            }
        }
    }
}
