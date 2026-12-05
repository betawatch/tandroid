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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class hsa {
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
                ef4.g(th, true);
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v6 java.lang.String, still in use, count: 2, list:
          (r3v6 java.lang.String) from 0x010b: INVOKE (r3v6 java.lang.String) STATIC call: android.text.TextUtils.isEmpty(java.lang.CharSequence):boolean A[Catch: all -> 0x0118, MD:(java.lang.CharSequence):boolean (c), WRAPPED] (LINE:268)
          (r3v6 java.lang.String) from 0x0112: PHI (r3v5 java.lang.String) = (r3v4 java.lang.String), (r3v6 java.lang.String), (r3v7 java.lang.String) binds: [B:71:0x0111, B:70:0x010f, B:66:0x0104] A[DONT_GENERATE, DONT_INLINE]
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
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e9 A[Catch: all -> 0x0118, LOOP:1: B:61:0x00e7->B:62:0x00e9, LOOP_END, TryCatch #1 {all -> 0x0118, blocks: (B:11:0x001c, B:13:0x0026, B:15:0x0030, B:17:0x0036, B:18:0x003f, B:19:0x004c, B:21:0x0052, B:23:0x0058, B:25:0x0067, B:27:0x0091, B:30:0x006d, B:32:0x0073, B:34:0x0079, B:36:0x0083, B:43:0x005f, B:47:0x0096, B:49:0x009c, B:51:0x00a1, B:53:0x00a7, B:55:0x00ad, B:57:0x00b3, B:60:0x00da, B:62:0x00e9, B:66:0x0104, B:67:0x0112, B:69:0x0107, B:72:0x00c5, B:76:0x00cb, B:81:0x003b), top: B:10:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b48 d(android.content.Context r13) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hsa.d(android.content.Context):b48");
    }

    public static ArrayList e(Context context, int[] iArr) {
        boolean z;
        int simState;
        iArr[0] = 0;
        ArrayList arrayList = new ArrayList();
        try {
            z = context.getPackageManager().hasSystemFeature("android.hardware.telephony");
        } catch (Exception unused) {
            z = false;
        }
        if (z) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    int activeModemCount = Build.VERSION.SDK_INT >= 30 ? telephonyManager.getActiveModemCount() : telephonyManager.getPhoneCount();
                    int i = 0;
                    boolean z2 = false;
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
                            z2 = true;
                            i++;
                        }
                        if (simState == 5) {
                            iArr[0] = iArr[0] + 1;
                            int f = i2 >= 29 ? f(context, i) : -1;
                            if (f >= 0) {
                                arrayList.add(b(telephonyManager, f, i, simState));
                            }
                            z2 = true;
                        }
                        i++;
                    }
                    if (z2 && context.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                        SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                        List<SubscriptionInfo> activeSubscriptionInfoList = subscriptionManager != null ? subscriptionManager.getActiveSubscriptionInfoList() : null;
                        if (activeSubscriptionInfoList != null) {
                            arrayList.clear();
                            for (SubscriptionInfo subscriptionInfo : activeSubscriptionInfoList) {
                                int simSlotIndex = subscriptionInfo.getSimSlotIndex();
                                arrayList.add(b(telephonyManager, subscriptionInfo.getSubscriptionId(), simSlotIndex, (Build.VERSION.SDK_INT < 26 || simSlotIndex < 0) ? -1 : telephonyManager.getSimState(simSlotIndex)));
                            }
                            iArr[0] = Math.max(iArr[0], arrayList.size());
                            z2 = false;
                        }
                    }
                    while (arrayList.size() > 8) {
                        arrayList.remove(arrayList.size() - 1);
                    }
                    iArr[0] = Math.min(iArr[0], 8);
                    if (z2) {
                    }
                }
                return null;
            } catch (Throwable th) {
                ef4.g(th, true);
                return null;
            }
        }
        return arrayList;
    }

    public static int f(Context context, int i) {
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
