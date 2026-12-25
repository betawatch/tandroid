// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz7 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o08 b;

    public /* synthetic */ pz7(o08 o08Var, byte b) {
        this.a = b;
        this.b = o08Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        j08 j08Var;
        byte b = this.a;
        byte b2 = 4;
        o08 o08Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !o08Var.h) {
                    cn.h3(new oz7(o08Var, b2), 420L);
                    break;
                }
                break;
            case 1:
                if (((Boolean) obj).booleanValue() && !o08Var.h) {
                    cn.h3(new oz7(o08Var, b2), 420L);
                    o08Var.y1(1, true);
                    break;
                }
                break;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = o08Var.d;
                if (!o08Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    o08Var.g2(o08Var.b[0]);
                    o08Var.h2(true);
                    break;
                }
                break;
            case 3:
                o08Var.u1((String) obj);
                break;
            case 4:
                o08Var.getClass();
                Integer z = Utilities.z((String) obj);
                HashSet hashSet2 = o08Var.o0;
                if (!hashSet2.remove(z)) {
                    hashSet2.add(z);
                }
                o08Var.g2(o08Var.b[1]);
                o08Var.h2(true);
                break;
            case 5:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!o08Var.h && (j08Var = o08Var.b[0].h) != null) {
                    for (int i = 0; i < j08Var.getChildCount(); i++) {
                        View childAt = j08Var.getChildAt(i);
                        if (childAt instanceof vh4) {
                            vh4 vh4Var = (vh4) childAt;
                            if (vh4Var.getMessage() != null && vh4Var.getMessage().k == message) {
                                vh4Var.D(true);
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                HashSet hashSet3 = o08Var.w0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                o08Var.g2(o08Var.b[0]);
                o08Var.h2(true);
                break;
        }
    }
}
