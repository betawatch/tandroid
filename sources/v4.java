// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import android.window.OnBackInvokedDispatcher;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class v4 {
    public static void a(l6c l6cVar, ArrayList arrayList, boolean z, int i) {
        int size = arrayList.size();
        k6c k6cVar = null;
        k6c k6cVar2 = null;
        k6c k6cVar3 = null;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            k6c k6cVar4 = (k6c) obj;
            if ((k6cVar4.flags & 1) != 0) {
                i2++;
                if (k6cVar4.subscription_id == i) {
                    k6cVar3 = k6cVar4;
                }
            }
            if (k6cVar4.number_readable) {
                i3++;
            }
            if (k6cVar4.number_matches && (k6cVar2 == null || k6cVar4 == k6cVar3)) {
                k6cVar2 = k6cVar4;
            }
        }
        if (!z) {
            l6cVar.status = bwc.c;
            boolean z2 = i > 0;
            if (k6cVar3 != null) {
                l6cVar.matched_subscription_id = k6cVar3.subscription_id;
                l6cVar.flags |= 2;
                return;
            } else {
                if (z2) {
                    return;
                }
                if (arrayList.size() == 1 && i2 == 1) {
                    l6cVar.matched_subscription_id = ((k6c) arrayList.get(0)).subscription_id;
                    l6cVar.flags |= 2;
                    return;
                } else {
                    if (arrayList.size() > 1) {
                        l6cVar.ambiguous = true;
                        return;
                    }
                    return;
                }
            }
        }
        if (k6cVar2 != null) {
            l6cVar.status = bwc.a;
            l6cVar.matched_subscription_id = k6cVar2.subscription_id;
            l6cVar.flags |= 2;
            return;
        }
        if (i3 == arrayList.size()) {
            l6cVar.status = bwc.d;
            if (k6cVar3 != null) {
                l6cVar.matched_subscription_id = k6cVar3.subscription_id;
                l6cVar.flags |= 2;
                return;
            }
            return;
        }
        l6cVar.status = bwc.b;
        if (k6cVar3 != null && !k6cVar3.number_readable) {
            l6cVar.matched_subscription_id = k6cVar3.subscription_id;
            l6cVar.flags |= 2;
            return;
        }
        if (i <= 0) {
            int size2 = arrayList.size();
            int i5 = 0;
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList.get(i6);
                i6++;
                k6c k6cVar5 = (k6c) obj2;
                if (!k6cVar5.number_readable) {
                    i5++;
                    k6cVar = k6cVar5;
                }
            }
            if (i5 != 1 || (k6cVar.flags & 1) == 0) {
                l6cVar.ambiguous = i5 > 1;
            } else {
                l6cVar.matched_subscription_id = k6cVar.subscription_id;
                l6cVar.flags |= 2;
            }
        }
    }

    public static Paint b(Bitmap bitmap) {
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        if (Build.VERSION.SDK_INT >= 33) {
            bitmapShader.setFilterMode(2);
        }
        Paint paint = new Paint(1);
        paint.setShader(bitmapShader);
        paint.setFilterBitmap(true);
        return paint;
    }

    public static void c(Canvas canvas, mo6 mo6Var, int i, Paint paint) {
        canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i << 3, (float[]) mo6Var.c, 0, (float[]) mo6Var.d, 0, (int[]) mo6Var.f, 0, (short[]) mo6Var.e, 0, i * 6, paint);
    }

    public static ArrayList d(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = f44.a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            if (((ActivityManager.RunningAppProcessInfo) obj2).uid == i) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(bm2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            String str2 = runningAppProcessInfo.processName;
            str2.getClass();
            arrayList3.add(new pt8(runningAppProcessInfo.pid, runningAppProcessInfo.importance, str2, lv5.a(runningAppProcessInfo.processName, str)));
        }
        return arrayList3;
    }

    public static l10 e(AudioManager audioManager, i10 i10Var, vr5 vr5Var, List list) {
        List<AudioProfile> directProfilesForAttributes = audioManager.getDirectProfilesForAttributes(i10Var.b());
        HashMap hashMap = new HashMap();
        hashMap.put(2, new HashSet(h1i.a(12)));
        for (int i = 0; i < directProfilesForAttributes.size(); i++) {
            AudioProfile audioProfile = directProfilesForAttributes.get(i);
            if (audioProfile.getEncapsulationType() != 1) {
                int format = audioProfile.getFormat();
                if (pjf.P(format) || l10.h.containsKey(Integer.valueOf(format))) {
                    if (hashMap.containsKey(Integer.valueOf(format))) {
                        Set set = (Set) hashMap.get(Integer.valueOf(format));
                        set.getClass();
                        set.addAll(h1i.a(audioProfile.getChannelMasks()));
                    } else {
                        hashMap.put(Integer.valueOf(format), new HashSet(h1i.a(audioProfile.getChannelMasks())));
                    }
                }
            }
        }
        tr5 p = vr5.p();
        for (Map.Entry entry : hashMap.entrySet()) {
            p.c(new k10(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return new l10(p.g(), vr5Var, list);
    }

    public static AudioDeviceInfo f(AudioManager audioManager, i10 i10Var) {
        audioManager.getClass();
        List<AudioDeviceInfo> audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes(i10Var.b());
        if (audioDevicesForAttributes.isEmpty()) {
            return null;
        }
        return audioDevicesForAttributes.get(0);
    }

    public static pt8 g(Context context) {
        Object obj;
        String k;
        context.getClass();
        int myPid = Process.myPid();
        ArrayList d = d(context);
        int size = d.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = d.get(i);
            i++;
            if (((pt8) obj).b == myPid) {
                break;
            }
        }
        pt8 pt8Var = (pt8) obj;
        if (pt8Var != null) {
            return pt8Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            k = Process.myProcessName();
            k.getClass();
        } else if ((i2 < 28 || (k = Application.getProcessName()) == null) && (k = up.k()) == null) {
            k = "";
        }
        return new pt8(myPid, 0, k, false);
    }

    public static Object h(Bundle bundle) {
        return bundle.getParcelable("RESULT_DATA", Intent.class);
    }

    public static String i(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    public static boolean j(Context context) {
        return context.checkSelfPermission(l()) == 0;
    }

    public static boolean k(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    public static String l() {
        return Build.VERSION.SDK_INT >= 29 ? "android.permission.READ_PHONE_NUMBERS" : "android.permission.READ_PHONE_STATE";
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(3:116|117|118)|(3:120|121|(8:123|124|125|126|127|(1:129)(3:132|(2:133|(2:135|(1:137)(1:138))(2:141|142))|139)|130|131))(1:146)|145|124|125|126|127|(0)(0)|130|131) */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01e8, code lost:
    
        if (android.text.TextUtils.isEmpty(q(r5)) != false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x01af, code lost:
    
        if (r2.isEmpty() == false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0176, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01d8, code lost:
    
        if (android.text.TextUtils.isEmpty(q(r5)) != false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0234, code lost:
    
        if (r2.endsWith(r3) != false) goto L169;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0181 A[Catch: all -> 0x028c, TryCatch #4 {all -> 0x028c, blocks: (B:8:0x002a, B:13:0x003a, B:17:0x0049, B:23:0x0074, B:27:0x0080, B:29:0x008e, B:35:0x00d3, B:38:0x023e, B:40:0x00d8, B:41:0x00db, B:45:0x00f0, B:46:0x00f4, B:48:0x00fa, B:121:0x0163, B:124:0x016f, B:127:0x0177, B:131:0x01b1, B:86:0x0202, B:88:0x0213, B:90:0x0219, B:92:0x021f, B:94:0x0229, B:97:0x0230, B:100:0x0239, B:114:0x023b, B:132:0x0181, B:133:0x0185, B:135:0x018b, B:137:0x0198, B:139:0x01ab, B:162:0x00e6, B:166:0x00a9, B:167:0x00ad, B:169:0x00b3, B:177:0x00cb, B:183:0x0243, B:188:0x024f, B:190:0x0264, B:192:0x026e, B:202:0x0045), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x026e A[Catch: all -> 0x028c, TRY_LEAVE, TryCatch #4 {all -> 0x028c, blocks: (B:8:0x002a, B:13:0x003a, B:17:0x0049, B:23:0x0074, B:27:0x0080, B:29:0x008e, B:35:0x00d3, B:38:0x023e, B:40:0x00d8, B:41:0x00db, B:45:0x00f0, B:46:0x00f4, B:48:0x00fa, B:121:0x0163, B:124:0x016f, B:127:0x0177, B:131:0x01b1, B:86:0x0202, B:88:0x0213, B:90:0x0219, B:92:0x021f, B:94:0x0229, B:97:0x0230, B:100:0x0239, B:114:0x023b, B:132:0x0181, B:133:0x0185, B:135:0x018b, B:137:0x0198, B:139:0x01ab, B:162:0x00e6, B:166:0x00a9, B:167:0x00ad, B:169:0x00b3, B:177:0x00cb, B:183:0x0243, B:188:0x024f, B:190:0x0264, B:192:0x026e, B:202:0x0045), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007a A[Catch: all -> 0x00a3, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00a3, blocks: (B:11:0x0034, B:16:0x0040, B:26:0x007a, B:32:0x0095, B:164:0x009c), top: B:9:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e A[Catch: all -> 0x028c, TRY_LEAVE, TryCatch #4 {all -> 0x028c, blocks: (B:8:0x002a, B:13:0x003a, B:17:0x0049, B:23:0x0074, B:27:0x0080, B:29:0x008e, B:35:0x00d3, B:38:0x023e, B:40:0x00d8, B:41:0x00db, B:45:0x00f0, B:46:0x00f4, B:48:0x00fa, B:121:0x0163, B:124:0x016f, B:127:0x0177, B:131:0x01b1, B:86:0x0202, B:88:0x0213, B:90:0x0219, B:92:0x021f, B:94:0x0229, B:97:0x0230, B:100:0x0239, B:114:0x023b, B:132:0x0181, B:133:0x0185, B:135:0x018b, B:137:0x0198, B:139:0x01ab, B:162:0x00e6, B:166:0x00a9, B:167:0x00ad, B:169:0x00b3, B:177:0x00cb, B:183:0x0243, B:188:0x024f, B:190:0x0264, B:192:0x026e, B:202:0x0045), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static t41 m(int i, Context context, String str) {
        boolean z;
        SubscriptionManager subscriptionManager;
        List<SubscriptionInfo> activeSubscriptionInfoList;
        ArrayList<k6c> arrayList;
        int i2;
        SubscriptionInfo subscriptionInfo;
        int i3;
        int simState;
        int i4;
        boolean z2;
        SubscriptionInfo subscriptionInfo2;
        int t;
        String str2;
        String str3;
        String trim;
        TelephonyManager telephonyManager;
        String str4;
        boolean z3;
        int i5;
        l6c l6cVar = new l6c();
        l6cVar.env = n(context);
        byte b = 14;
        boolean z4 = false;
        if (!w4.o(context)) {
            l6cVar.status = bwc.f;
            l6cVar.active_subscription_count = 0;
            l6cVar.flags |= 16;
            return new t41(l6cVar, z4, b);
        }
        Object obj = null;
        boolean z5 = true;
        try {
            TelephonyManager telephonyManager2 = (TelephonyManager) context.getSystemService("phone");
            try {
                if (telephonyManager2 == null) {
                    return new t41(obj, z5, b);
                }
                int min = Math.min(8, Math.max(1, Build.VERSION.SDK_INT >= 30 ? telephonyManager2.getActiveModemCount() : telephonyManager2.getPhoneCount()));
                boolean j = j(context);
                boolean z6 = context.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
                if (z6) {
                    try {
                        subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                    } catch (Throwable unused) {
                    }
                    if (subscriptionManager != null) {
                        activeSubscriptionInfoList = subscriptionManager.getActiveSubscriptionInfoList();
                        int defaultDataSubscriptionId = Build.VERSION.SDK_INT < 24 ? SubscriptionManager.getDefaultDataSubscriptionId() : -1;
                        arrayList = new ArrayList<>();
                        i2 = 0;
                        int i6 = 0;
                        int i7 = 0;
                        int i8 = 0;
                        while (i2 < min) {
                            int i9 = Build.VERSION.SDK_INT;
                            if (i9 >= 26) {
                                simState = telephonyManager2.getSimState(i2);
                            } else if (i2 == 0) {
                                simState = telephonyManager2.getSimState();
                            } else {
                                if (activeSubscriptionInfoList != null) {
                                    Iterator<SubscriptionInfo> it = activeSubscriptionInfoList.iterator();
                                    while (it.hasNext()) {
                                        subscriptionInfo = it.next();
                                        if (subscriptionInfo.getSimSlotIndex() == i2) {
                                            break;
                                        }
                                    }
                                }
                                subscriptionInfo = null;
                                i3 = subscriptionInfo != null ? 5 : 0;
                                if (i3 == 0) {
                                    if (!z6) {
                                        i7++;
                                        i4 = i2;
                                        i2 = i4 + 1;
                                        z5 = true;
                                    }
                                    i8++;
                                    i4 = i2;
                                    i2 = i4 + 1;
                                    z5 = true;
                                }
                                if (i3 != z5) {
                                    if (i3 != 5) {
                                        i6++;
                                        i4 = i2;
                                        i2 = i4 + 1;
                                        z5 = true;
                                    } else {
                                        k6c k6cVar = new k6c();
                                        k6cVar.slot_index = i2;
                                        if (i9 >= 26 || i2 == 0) {
                                            k6cVar.sim_state = i3;
                                            k6cVar.flags |= 128;
                                        }
                                        if (activeSubscriptionInfoList != null) {
                                            Iterator<SubscriptionInfo> it2 = activeSubscriptionInfoList.iterator();
                                            while (it2.hasNext()) {
                                                subscriptionInfo2 = it2.next();
                                                z2 = z5;
                                                if (subscriptionInfo2.getSimSlotIndex() == i2) {
                                                    break;
                                                }
                                                z5 = z2;
                                            }
                                        }
                                        z2 = z5;
                                        subscriptionInfo2 = null;
                                        if (i9 >= 29) {
                                            try {
                                                t = w4.t(context, i2);
                                            } catch (Throwable th) {
                                                th = th;
                                                z = z2;
                                                qe4.g(th, z);
                                                return new t41((Object) null, z, (byte) 14);
                                            }
                                        } else {
                                            t = -1;
                                        }
                                        if (t <= 0 && subscriptionInfo2 != null) {
                                            t = subscriptionInfo2.getSubscriptionId();
                                        }
                                        if (t > 0) {
                                            k6cVar.subscription_id = t;
                                            k6cVar.flags |= 1;
                                            k6cVar.data_default = t == defaultDataSubscriptionId ? z2 : false;
                                        }
                                        if (subscriptionInfo2 != null && i9 >= 28) {
                                            k6cVar.embedded = subscriptionInfo2.isEmbedded();
                                        }
                                        TelephonyManager createForSubscriptionId = (t <= 0 || i9 < 24) ? min == z2 ? telephonyManager2 : null : telephonyManager2.createForSubscriptionId(t);
                                        if (createForSubscriptionId != null) {
                                            try {
                                                str2 = createForSubscriptionId.getSimOperator();
                                            } catch (Throwable unused2) {
                                                str2 = null;
                                            }
                                            if (str2 != null) {
                                                i4 = i2;
                                                if (str2.matches("[0-9]{5,6}")) {
                                                    k6cVar.home_mcc_mnc = str2;
                                                    str3 = createForSubscriptionId.getSimOperatorName();
                                                    if (TextUtils.isEmpty(str3)) {
                                                        trim = str3.trim();
                                                        while (true) {
                                                            if (!trim.isEmpty()) {
                                                                telephonyManager = createForSubscriptionId;
                                                                if (trim.getBytes(StandardCharsets.UTF_8).length <= 32) {
                                                                    break;
                                                                }
                                                                trim = trim.substring(0, trim.offsetByCodePoints(trim.length(), -1));
                                                                createForSubscriptionId = telephonyManager;
                                                            } else {
                                                                telephonyManager = createForSubscriptionId;
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        telephonyManager = createForSubscriptionId;
                                                    }
                                                    trim = null;
                                                    k6cVar.carrier = trim;
                                                }
                                            } else {
                                                i4 = i2;
                                            }
                                            str2 = null;
                                            k6cVar.home_mcc_mnc = str2;
                                            str3 = createForSubscriptionId.getSimOperatorName();
                                            if (TextUtils.isEmpty(str3)) {
                                            }
                                            trim = null;
                                            k6cVar.carrier = trim;
                                        } else {
                                            i4 = i2;
                                            telephonyManager = createForSubscriptionId;
                                        }
                                        if (j && t > 0) {
                                            try {
                                                i5 = Build.VERSION.SDK_INT;
                                                if (i5 >= 33) {
                                                    SubscriptionManager subscriptionManager2 = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                                                    str4 = subscriptionManager2 != null ? subscriptionManager2.getPhoneNumber(t) : null;
                                                }
                                                if (telephonyManager != null) {
                                                    str4 = telephonyManager.getLine1Number();
                                                }
                                            } catch (Throwable unused3) {
                                            }
                                            if (subscriptionInfo2 != null && i5 < 33) {
                                                String number = subscriptionInfo2.getNumber();
                                                if (!TextUtils.isEmpty(q(number))) {
                                                    str4 = number;
                                                    if (str4 != null) {
                                                        k6cVar.number_readable = true;
                                                        String q = q(str4);
                                                        String q2 = q(str);
                                                        if (q.length() >= 7 && q2.length() >= 7) {
                                                            if (!q.equals(q2)) {
                                                                if (q.length() < q2.length()) {
                                                                    if (q2.endsWith(q)) {
                                                                    }
                                                                }
                                                                k6cVar.number_matches = z3;
                                                            }
                                                            z3 = true;
                                                            k6cVar.number_matches = z3;
                                                        }
                                                        z3 = false;
                                                        k6cVar.number_matches = z3;
                                                    }
                                                }
                                            }
                                            str4 = null;
                                            if (str4 != null) {
                                            }
                                        }
                                        arrayList.add(k6cVar);
                                        i2 = i4 + 1;
                                        z5 = true;
                                    }
                                }
                                i8++;
                                i4 = i2;
                                i2 = i4 + 1;
                                z5 = true;
                            }
                            i3 = simState;
                            if (i3 != z5) {
                            }
                            i8++;
                            i4 = i2;
                            i2 = i4 + 1;
                            z5 = true;
                        }
                        if (arrayList.isEmpty()) {
                            l6cVar.slots = arrayList;
                            l6cVar.active_subscription_count = arrayList.size();
                            l6cVar.flags |= 16;
                            a(l6cVar, arrayList, j, i);
                            return new t41((Object) l6cVar, false, (byte) 14);
                        }
                        if (i6 > 0 || i7 > 0 || i8 == 0) {
                            return new t41((Object) null, true, (byte) 14);
                        }
                        l6cVar.status = bwc.e;
                        l6cVar.active_subscription_count = 0;
                        l6cVar.flags |= 16;
                        return new t41((Object) l6cVar, false, (byte) 14);
                    }
                }
                activeSubscriptionInfoList = null;
                if (Build.VERSION.SDK_INT < 24) {
                }
                arrayList = new ArrayList<>();
                i2 = 0;
                int i62 = 0;
                int i72 = 0;
                int i82 = 0;
                while (i2 < min) {
                }
                if (arrayList.isEmpty()) {
                }
            } catch (Throwable th2) {
                th = th2;
                z = true;
            }
        } catch (Throwable th3) {
            th = th3;
            z = true;
        }
    }

    public static i6c n(Context context) {
        i6c i6cVar = new i6c();
        String str = null;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
            NetworkCapabilities networkCapabilities = activeNetwork != null ? connectivityManager.getNetworkCapabilities(activeNetwork) : null;
            if (networkCapabilities != null) {
                i6cVar.wifi = networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(3);
                i6cVar.cellular = networkCapabilities.hasTransport(0);
                i6cVar.vpn = networkCapabilities.hasTransport(4);
            }
        } catch (Throwable unused) {
        }
        try {
            i6cVar.airplane = Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
        } catch (Throwable unused2) {
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null && !i6cVar.airplane) {
                i6cVar.roaming = telephonyManager.isNetworkRoaming();
                String networkOperator = telephonyManager.getNetworkOperator();
                if (networkOperator != null && networkOperator.matches("[0-9]{5,6}")) {
                    str = networkOperator;
                }
                i6cVar.network_mcc_mnc = str;
            }
        } catch (Throwable unused3) {
        }
        return i6cVar;
    }

    public static iq o(htf htfVar, zsf zsfVar) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher = htfVar.findOnBackInvokedDispatcher();
        if (findOnBackInvokedDispatcher == null) {
            return null;
        }
        iq iqVar = new iq(zsfVar, (byte) 6);
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, iqVar);
        return iqVar;
    }

    public static void p(ShortcutInfo.Builder builder) {
        builder.setExcludedFromSurfaces(0);
    }

    public static String q(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt >= '0' && charAt <= '9') {
                sb.append(charAt);
            }
        }
        while (i < sb.length() && sb.charAt(i) == '0') {
            i++;
        }
        return sb.substring(i);
    }

    public static void r(htf htfVar, iq iqVar) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher = htfVar.findOnBackInvokedDispatcher();
        if (findOnBackInvokedDispatcher != null) {
            findOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(iqVar);
        }
    }
}
