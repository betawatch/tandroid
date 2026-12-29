// default package

import android.content.Context;
import android.content.Intent;
import android.credentials.CreateCredentialException;
import android.credentials.CreateCredentialResponse;
import android.credentials.Credential;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class u4 {
    public static boolean a(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        return f == f2 && f2 == fArr[2];
    }

    public static String b(TelephonyManager telephonyManager, int i) {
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

    public static fac c(TelephonyManager telephonyManager, int i, int i2, int i3) {
        fac facVar = new fac();
        facVar.subscription_id = i;
        if (i2 >= 0 && i2 <= 7) {
            facVar.slot_index = i2;
            facVar.flags |= 1;
        }
        if (i3 >= 0) {
            facVar.sim_state = i3;
            facVar.flags |= 2;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                String simOperator = telephonyManager.createForSubscriptionId(i).getSimOperator();
                if (simOperator != null && simOperator.matches("[0-9]{5,6}")) {
                    facVar.home_mcc_mnc = simOperator;
                }
            } catch (Throwable unused) {
            }
        }
        return facVar;
    }

    public static t23 d(Intent intent) {
        CreateCredentialException createCredentialException = (CreateCredentialException) intent.getSerializableExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION", CreateCredentialException.class);
        if (createCredentialException == null) {
            return null;
        }
        String type = createCredentialException.getType();
        type.getClass();
        return chh.a(createCredentialException.getMessage(), type);
    }

    public static a33 e(String str, Intent intent) {
        CreateCredentialResponse createCredentialResponse = (CreateCredentialResponse) intent.getParcelableExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE", CreateCredentialResponse.class);
        if (createCredentialResponse == null) {
            return null;
        }
        Bundle data = createCredentialResponse.getData();
        data.getClass();
        return djh.a(str, data);
    }

    public static r05 f(Intent intent) {
        intent.getClass();
        GetCredentialException getCredentialException = (GetCredentialException) intent.getSerializableExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION", GetCredentialException.class);
        if (getCredentialException == null) {
            return null;
        }
        String type = getCredentialException.getType();
        type.getClass();
        return chh.b(getCredentialException.getMessage(), type);
    }

    public static u05 g(Intent intent) {
        intent.getClass();
        GetCredentialResponse getCredentialResponse = (GetCredentialResponse) intent.getParcelableExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE", GetCredentialResponse.class);
        if (getCredentialResponse == null) {
            return null;
        }
        Credential credential = getCredentialResponse.getCredential();
        credential.getClass();
        String type = credential.getType();
        type.getClass();
        Bundle data = credential.getData();
        data.getClass();
        return new u05(hjh.a(type, data));
    }

    public static void h(Context context, TelephonyManager telephonyManager, ArrayList arrayList, ArrayList arrayList2) {
        String b;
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
                                b = carrierName.toString();
                                if (TextUtils.isEmpty(b)) {
                                    b = null;
                                }
                            } else {
                                b = b(telephonyManager, subscriptionId);
                            }
                            arrayList2.add(b);
                        }
                    }
                }
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
    }

    public static AccessibilityNodeInfo.AccessibilityAction i() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
    }

    public static float j(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getAxisVelocity(i);
    }

    public static void k(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
        accessibilityNodeInfo.getBoundsInWindow(rect);
    }

    public static CharSequence l(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getContainerTitle();
    }

    public static int m(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i, i2, i3);
    }

    public static int n(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i, i2, i3);
    }

    public static boolean o(Context context) {
        try {
            return context.getPackageManager().hasSystemFeature("android.hardware.telephony");
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean p(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isAccessibilityDataSensitive();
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
    public static h88 q(android.content.Context r13) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u4.q(android.content.Context):h88");
    }

    public static ArrayList r(Context context, int[] iArr) {
        int simState;
        iArr[0] = 0;
        ArrayList arrayList = new ArrayList();
        if (o(context)) {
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
                            int t = i2 >= 29 ? t(context, i) : -1;
                            if (t >= 0) {
                                arrayList.add(c(telephonyManager, t, i, simState));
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
                                    arrayList.add(c(telephonyManager, subscriptionInfo.getSubscriptionId(), simSlotIndex, (Build.VERSION.SDK_INT < 26 || simSlotIndex < 0) ? -1 : telephonyManager.getSimState(simSlotIndex)));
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
                ug4.g(th, true);
                return null;
            }
        }
        return arrayList;
    }

    public static void s(fg0 fg0Var, Gainmap gainmap) {
        int i = gainmap.getGainmapContents().getConfig() == Bitmap.Config.ALPHA_8 ? 1 : 0;
        float[] gamma = gainmap.getGamma();
        int i2 = (gamma[0] == 1.0f && gamma[1] == 1.0f && gamma[2] == 1.0f) ? 1 : 0;
        int i3 = (a(gamma) && a(gainmap.getRatioMax()) && a(gainmap.getRatioMin())) ? 1 : 0;
        fg0Var.i(i, "uGainmapIsAlpha");
        fg0Var.i(i2, "uNoGamma");
        fg0Var.i(i3, "uSingleChannel");
        float[] ratioMin = gainmap.getRatioMin();
        fg0Var.h("uLogRatioMin", new float[]{(float) Math.log(ratioMin[0]), (float) Math.log(ratioMin[1]), (float) Math.log(ratioMin[2])});
        float[] ratioMax = gainmap.getRatioMax();
        fg0Var.h("uLogRatioMax", new float[]{(float) Math.log(ratioMax[0]), (float) Math.log(ratioMax[1]), (float) Math.log(ratioMax[2])});
        fg0Var.h("uEpsilonSdr", gainmap.getEpsilonSdr());
        fg0Var.h("uEpsilonHdr", gainmap.getEpsilonHdr());
        fg0Var.h("uGainmapGamma", gamma);
        fg0Var.g("uDisplayRatioHdr", gainmap.getDisplayRatioForFullHdr());
        fg0Var.g("uDisplayRatioSdr", gainmap.getMinDisplayRatioForHdrTransition());
        agg.d();
    }

    public static int t(Context context, int i) {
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
