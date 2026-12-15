package org.telegram.messenger.voip;

import android.content.SharedPreferences;
import android.text.TextUtils;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class GroupCallEngine {
    public static final String DEBUG_OVERRIDE_KEY = "dbg_group_call_engine";
    public static final String NAME_CUSTOM = "custom";
    public static final String NAME_REFERENCE = "reference";

    private GroupCallEngine() {
    }

    public static String getDebugOverride() {
        return oj7.e1().getString(DEBUG_OVERRIDE_KEY, "");
    }

    public static String getName(int i) {
        String debugOverride = getDebugOverride();
        return !TextUtils.isEmpty(debugOverride) ? debugOverride : oj7.s1(i).n4.K.f;
    }

    public static boolean isReference(int i) {
        return !NAME_CUSTOM.equals(getName(i));
    }

    public static void setDebugOverride(String str) {
        SharedPreferences.Editor edit = oj7.e1().edit();
        if (TextUtils.isEmpty(str)) {
            edit.remove(DEBUG_OVERRIDE_KEY);
        } else {
            edit.putString(DEBUG_OVERRIDE_KEY, str);
        }
        edit.apply();
    }
}
