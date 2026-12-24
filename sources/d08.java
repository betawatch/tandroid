// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d08 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c18 b;

    public /* synthetic */ d08(c18 c18Var, byte b) {
        this.a = b;
        this.b = c18Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        x08 x08Var;
        byte b = this.a;
        byte b2 = 4;
        c18 c18Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !c18Var.h) {
                    cn.h3(new c08(c18Var, b2), 420L);
                    break;
                }
                break;
            case 1:
                if (((Boolean) obj).booleanValue() && !c18Var.h) {
                    cn.h3(new c08(c18Var, b2), 420L);
                    c18Var.y1(1, true);
                    break;
                }
                break;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = c18Var.d;
                if (!c18Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    c18Var.g2(c18Var.b[0]);
                    c18Var.h2(true);
                    break;
                }
                break;
            case 3:
                c18Var.u1((String) obj);
                break;
            case 4:
                c18Var.getClass();
                Integer z = Utilities.z((String) obj);
                HashSet hashSet2 = c18Var.o0;
                if (!hashSet2.remove(z)) {
                    hashSet2.add(z);
                }
                c18Var.g2(c18Var.b[1]);
                c18Var.h2(true);
                break;
            case 5:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!c18Var.h && (x08Var = c18Var.b[0].h) != null) {
                    for (int i = 0; i < x08Var.getChildCount(); i++) {
                        View childAt = x08Var.getChildAt(i);
                        if (childAt instanceof xh4) {
                            xh4 xh4Var = (xh4) childAt;
                            if (xh4Var.getMessage() != null && xh4Var.getMessage().k == message) {
                                xh4Var.D(true);
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                HashSet hashSet3 = c18Var.w0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                c18Var.g2(c18Var.b[0]);
                c18Var.h2(true);
                break;
        }
    }
}
