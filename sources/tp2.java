// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class tp2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aq2 b;

    public /* synthetic */ tp2(aq2 aq2Var, byte b) {
        this.a = b;
        this.b = aq2Var;
    }

    public final void a() {
        byte b = this.a;
        aq2 aq2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((cq) aq2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    up2 up2Var = aq2Var.x;
                    HashMap hashMap = up2Var.b;
                    HashMap hashMap2 = up2Var.a;
                    Bundle bundle = up2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        up2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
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
                            up2Var.b.put(str2, num2);
                        }
                        break;
                    }
                }
                break;
            default:
                up4 up4Var = (up4) ((vp4) aq2Var).N.b;
                up4Var.d.b(up4Var, up4Var, null);
                break;
        }
    }
}
