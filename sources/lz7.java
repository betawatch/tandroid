// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz7 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k08 b;

    public /* synthetic */ lz7(k08 k08Var, byte b) {
        this.a = b;
        this.b = k08Var;
    }

    @Override // ege
    public final void a(Object obj) {
        f08 f08Var;
        byte b = this.a;
        byte b2 = 4;
        k08 k08Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !k08Var.h) {
                    an.i3(new kz7(k08Var, b2), 420L);
                    break;
                }
                break;
            case 1:
                if (((Boolean) obj).booleanValue() && !k08Var.h) {
                    an.i3(new kz7(k08Var, b2), 420L);
                    k08Var.y1(1, true);
                    break;
                }
                break;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = k08Var.d;
                if (!k08Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    k08Var.g2(k08Var.b[0]);
                    k08Var.h2(true);
                    break;
                }
                break;
            case 3:
                k08Var.u1((String) obj);
                break;
            case 4:
                k08Var.getClass();
                Integer z = Utilities.z((String) obj);
                HashSet hashSet2 = k08Var.o0;
                if (!hashSet2.remove(z)) {
                    hashSet2.add(z);
                }
                k08Var.g2(k08Var.b[1]);
                k08Var.h2(true);
                break;
            case 5:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!k08Var.h && (f08Var = k08Var.b[0].h) != null) {
                    for (int i = 0; i < f08Var.getChildCount(); i++) {
                        View childAt = f08Var.getChildAt(i);
                        if (childAt instanceof ph4) {
                            ph4 ph4Var = (ph4) childAt;
                            if (ph4Var.getMessage() != null && ph4Var.getMessage().k == message) {
                                ph4Var.D(true);
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                HashSet hashSet3 = k08Var.x0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                k08Var.g2(k08Var.b[0]);
                k08Var.h2(true);
                break;
        }
    }
}
