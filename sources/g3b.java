// default package

import android.content.Context;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class g3b {
    public static String a(TelephonyManager telephonyManager, int i) {
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                String simOperatorName = telephonyManager.createForSubscriptionId(i).getSimOperatorName();
                if (TextUtils.isEmpty(simOperatorName)) {
                    return null;
                }
                return simOperatorName;
            }
            String simOperatorName2 = telephonyManager.getSimOperatorName();
            if (TextUtils.isEmpty(simOperatorName2)) {
                return null;
            }
            return simOperatorName2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static TL_account.inputSimBindDiagnosticSubscription b(TelephonyManager telephonyManager, int i, int i2, int i3) {
        TL_account.inputSimBindDiagnosticSubscription inputsimbinddiagnosticsubscription = new TL_account.inputSimBindDiagnosticSubscription();
        inputsimbinddiagnosticsubscription.subscription_id = i;
        if (i2 >= 0 && i2 <= 7) {
            inputsimbinddiagnosticsubscription.slot_index = i2;
            inputsimbinddiagnosticsubscription.flags |= 1;
        }
        if (i3 >= 0) {
            inputsimbinddiagnosticsubscription.sim_state = i3;
            inputsimbinddiagnosticsubscription.flags |= 2;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                String simOperator = telephonyManager.createForSubscriptionId(i).getSimOperator();
                if (simOperator != null && simOperator.matches("[0-9]{5,6}")) {
                    inputsimbinddiagnosticsubscription.home_mcc_mnc = simOperator;
                }
            } catch (Throwable unused) {
            }
        }
        return inputsimbinddiagnosticsubscription;
    }

    public static void c(Context context, TelephonyManager telephonyManager, ArrayList arrayList, ArrayList arrayList2) {
        String a;
        if (context.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
            try {
                SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                List<SubscriptionInfo> activeSubscriptionInfoList = subscriptionManager != null ? subscriptionManager.getActiveSubscriptionInfoList() : null;
                if (activeSubscriptionInfoList != null) {
                    for (SubscriptionInfo subscriptionInfo : activeSubscriptionInfoList) {
                        int subscriptionId = subscriptionInfo.getSubscriptionId();
                        if (!arrayList.contains(Integer.valueOf(subscriptionId))) {
                            arrayList.add(Integer.valueOf(subscriptionId));
                            CharSequence carrierName = subscriptionInfo.getCarrierName();
                            if (carrierName != null) {
                                a = carrierName.toString();
                                if (TextUtils.isEmpty(a)) {
                                    a = null;
                                }
                            } else {
                                a = a(telephonyManager, subscriptionId);
                            }
                            arrayList2.add(a);
                        }
                    }
                }
            } catch (Throwable th) {
                lk4.g(th, true);
            }
        }
    }

    public static boolean d(Context context) {
        try {
            return context.getPackageManager().hasSystemFeature("android.hardware.telephony");
        } catch (Exception unused) {
            return false;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v6 java.lang.String, still in use, count: 2, list:
          (r3v6 java.lang.String) from 0x0103: INVOKE (r3v6 java.lang.String) STATIC call: android.text.TextUtils.isEmpty(java.lang.CharSequence):boolean A[Catch: all -> 0x0110, MD:(java.lang.CharSequence):boolean (c), WRAPPED] (LINE:260)
          (r3v6 java.lang.String) from 0x010a: PHI (r3v5 java.lang.String) = (r3v4 java.lang.String), (r3v6 java.lang.String), (r3v7 java.lang.String) binds: [B:68:0x0109, B:67:0x0107, B:63:0x00fc] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:125)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e1 A[Catch: all -> 0x0110, LOOP:1: B:58:0x00df->B:59:0x00e1, LOOP_END, TryCatch #0 {all -> 0x0110, blocks: (B:8:0x0014, B:10:0x001e, B:12:0x0028, B:14:0x002e, B:15:0x0037, B:16:0x0044, B:18:0x004a, B:20:0x0050, B:22:0x005f, B:24:0x0089, B:27:0x0065, B:29:0x006b, B:31:0x0071, B:33:0x007b, B:40:0x0057, B:44:0x008e, B:46:0x0094, B:48:0x0099, B:50:0x009f, B:52:0x00a5, B:54:0x00ab, B:57:0x00d2, B:59:0x00e1, B:63:0x00fc, B:64:0x010a, B:66:0x00ff, B:69:0x00bd, B:73:0x00c3, B:78:0x0033), top: B:7:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static jd8 e(android.content.Context r13) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3b.e(android.content.Context):jd8");
    }

    public static ArrayList f(Context context, int[] iArr) {
        int simState;
        iArr[0] = 0;
        ArrayList arrayList = new ArrayList();
        if (d(context)) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    int activeModemCount = Build.VERSION.SDK_INT >= 30 ? telephonyManager.getActiveModemCount() : telephonyManager.getPhoneCount();
                    int i = 0;
                    boolean z = false;
                    while (true) {
                        if (i >= Math.max(1, activeModemCount)) {
                            break;
                        }
                        int i2 = Build.VERSION.SDK_INT;
                        if (i2 >= 26) {
                            simState = telephonyManager.getSimState(i);
                        } else {
                            if (i == 0) {
                                simState = telephonyManager.getSimState();
                            }
                            z = true;
                            i++;
                        }
                        if (simState == 5) {
                            iArr[0] = iArr[0] + 1;
                            int g = i2 >= 29 ? g(context, i) : -1;
                            if (g >= 0) {
                                arrayList.add(b(telephonyManager, g, i, simState));
                            }
                            z = true;
                        }
                        i++;
                    }
                    if (z) {
                        if (context.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                            SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                            List<SubscriptionInfo> activeSubscriptionInfoList = subscriptionManager != null ? subscriptionManager.getActiveSubscriptionInfoList() : null;
                            if (activeSubscriptionInfoList != null) {
                                arrayList.clear();
                                for (SubscriptionInfo subscriptionInfo : activeSubscriptionInfoList) {
                                    int simSlotIndex = subscriptionInfo.getSimSlotIndex();
                                    arrayList.add(b(telephonyManager, subscriptionInfo.getSubscriptionId(), simSlotIndex, (Build.VERSION.SDK_INT < 26 || simSlotIndex < 0) ? -1 : telephonyManager.getSimState(simSlotIndex)));
                                }
                                iArr[0] = Math.max(iArr[0], arrayList.size());
                                z = false;
                            }
                        }
                    }
                    while (arrayList.size() > 8) {
                        arrayList.remove(arrayList.size() - 1);
                    }
                    iArr[0] = Math.min(iArr[0], 8);
                    if (z) {
                    }
                }
                return null;
            } catch (Throwable th) {
                lk4.g(th, true);
                return null;
            }
        }
        return arrayList;
    }

    public static int g(Context context, int i) {
        int[] subscriptionIds;
        if (Build.VERSION.SDK_INT >= 34) {
            int subscriptionId = SubscriptionManager.getSubscriptionId(i);
            if (SubscriptionManager.isValidSubscriptionId(subscriptionId)) {
                return subscriptionId;
            }
            return -1;
        }
        SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
        if (subscriptionManager != null && (subscriptionIds = subscriptionManager.getSubscriptionIds(i)) != null && subscriptionIds.length > 0) {
            return subscriptionIds[0];
        }
        return -1;
    }
}
