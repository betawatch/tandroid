// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class sq2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zq2 b;

    public /* synthetic */ sq2(zq2 zq2Var, byte b) {
        this.a = b;
        this.b = zq2Var;
    }

    public final void a() {
        byte b = this.a;
        zq2 zq2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((oo) zq2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    tq2 tq2Var = zq2Var.x;
                    HashMap hashMap = tq2Var.b;
                    HashMap hashMap2 = tq2Var.a;
                    Bundle bundle = tq2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        tq2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        bundle.putAll(c.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
                        for (int i = 0; i < stringArrayList.size(); i++) {
                            String str = stringArrayList.get(i);
                            if (hashMap.containsKey(str)) {
                                Integer num = (Integer) hashMap.remove(str);
                                if (!bundle.containsKey(str)) {
                                    hashMap2.remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i);
                            num2.intValue();
                            String str2 = stringArrayList.get(i);
                            hashMap2.put(num2, str2);
                            tq2Var.b.put(str2, num2);
                        }
                        break;
                    }
                }
                break;
            default:
                lq4 lq4Var = (lq4) ((mq4) zq2Var).K.b;
                lq4Var.d.b(lq4Var, lq4Var, null);
                break;
        }
    }
}
