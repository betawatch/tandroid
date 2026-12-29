// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hv0 implements ubf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hv0(int i, long j, m4d m4dVar, ubf ubfVar) {
        this.d = ubfVar;
        this.e = m4dVar;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ubf
    public final void a(Object obj) {
        String str;
        bxb bxbVar;
        byte b = this.a;
        int i = this.b;
        long j = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                xxe xxeVar = (xxe) obj3;
                an3 an3Var = (an3) obj2;
                Boolean bool = (Boolean) obj;
                if (xxeVar != null) {
                    xxeVar.finishFragment();
                    an3Var.removeSelfFromStack();
                } else {
                    an3Var.finishFragment();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    if (j >= 0) {
                        k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
                        str = faf.l(b2);
                        bxbVar = b2;
                    } else {
                        bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
                        if (O0 == null) {
                            str = "";
                            bxbVar = O0;
                        } else {
                            str = O0.title;
                            bxbVar = O0;
                        }
                    }
                    v41 b0 = v41.b0(T);
                    SpannableStringBuilder X2 = nm.X2(fj6.a0(null, null, bool.booleanValue() ? 2131752931 : 2131752930, str));
                    b0.getClass();
                    b0.V(Arrays.asList(bxbVar), X2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                ubf ubfVar = (ubf) obj3;
                m4d m4dVar = (m4d) obj2;
                kwf kwfVar = (kwf) obj;
                if (kwfVar == null) {
                    au5 b3 = au5.b(m4dVar.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.C1 = false;
                    Point point = nm.q;
                    imageReceiver.b0(b3, (Math.min(point.x, point.y) / nm.p) + "_" + (Math.max(point.x, point.y) / nm.p) + "_f", null, ".jpg", m4dVar, 1);
                    imageReceiver.k1 = new ch((Object) ubfVar, this.b, this.c, (byte) 3);
                    zt5.z().J(imageReceiver, null);
                    break;
                } else {
                    ubfVar.a(kwfVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                vgc vgcVar = (vgc) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    d38.g(j);
                    d38.d.remove(d38.a(i, j));
                    d38.c();
                    d38.s(2131749432, vgcVar.gift);
                    break;
                } else {
                    o41 G = d38.h().G(R.raw.contact_check, 3, fj6.a0(null, null, 2131749472, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ hv0(xxe xxeVar, an3 an3Var, long j, int i) {
        this.d = xxeVar;
        this.e = an3Var;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ hv0(String str, long j, int i, vgc vgcVar) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = vgcVar;
    }
}
