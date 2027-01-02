// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn7 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo7 b;

    public /* synthetic */ fn7(eo7 eo7Var, byte b) {
        this.a = b;
        this.b = eo7Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        zn7 zn7Var;
        byte b = this.a;
        byte b2 = 4;
        eo7 eo7Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !eo7Var.h) {
                    pm.i3(new en7(eo7Var, b2), 420L);
                    break;
                }
                break;
            case 1:
                if (((Boolean) obj).booleanValue() && !eo7Var.h) {
                    pm.i3(new en7(eo7Var, b2), 420L);
                    eo7Var.y1(1, true);
                    break;
                }
                break;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = eo7Var.d;
                if (!eo7Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    eo7Var.g2(eo7Var.b[0]);
                    eo7Var.h2(true);
                    break;
                }
                break;
            case 3:
                eo7Var.u1((String) obj);
                break;
            case 4:
                eo7Var.getClass();
                Integer A = Utilities.A((String) obj);
                HashSet hashSet2 = eo7Var.o0;
                if (!hashSet2.remove(A)) {
                    hashSet2.add(A);
                }
                eo7Var.g2(eo7Var.b[1]);
                eo7Var.h2(true);
                break;
            case 5:
                a9c a9cVar = (a9c) obj;
                if (!eo7Var.h && (zn7Var = eo7Var.b[0].h) != null) {
                    for (int i = 0; i < zn7Var.getChildCount(); i++) {
                        View childAt = zn7Var.getChildAt(i);
                        if (childAt instanceof ea4) {
                            ea4 ea4Var = (ea4) childAt;
                            if (ea4Var.getMessage() != null && ea4Var.getMessage().k == a9cVar) {
                                ea4Var.D(true);
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                HashSet hashSet3 = eo7Var.x0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                eo7Var.g2(eo7Var.b[0]);
                eo7Var.h2(true);
                break;
        }
    }
}
