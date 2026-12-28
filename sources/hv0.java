// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hv0 implements d8f {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hv0(int i, long j, s1d s1dVar, d8f d8fVar) {
        this.d = d8fVar;
        this.e = s1dVar;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d8f
    public final void a(Object obj) {
        String str;
        tub tubVar;
        byte b = this.a;
        int i = this.b;
        long j = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                uue uueVar = (uue) obj3;
                zm3 zm3Var = (zm3) obj2;
                Boolean bool = (Boolean) obj;
                if (uueVar != null) {
                    uueVar.finishFragment();
                    zm3Var.removeSelfFromStack();
                } else {
                    zm3Var.finishFragment();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    if (j >= 0) {
                        qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
                        str = n6f.l(b2);
                        tubVar = b2;
                    } else {
                        tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
                        if (O0 == null) {
                            str = "";
                            tubVar = O0;
                        } else {
                            str = O0.title;
                            tubVar = O0;
                        }
                    }
                    u41 b0 = u41.b0(T);
                    SpannableStringBuilder X2 = nm.X2(ki6.a0(null, null, bool.booleanValue() ? 2131752931 : 2131752930, str));
                    b0.getClass();
                    b0.V(Arrays.asList(tubVar), X2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                d8f d8fVar = (d8f) obj3;
                s1d s1dVar = (s1d) obj2;
                qsf qsfVar = (qsf) obj;
                if (qsfVar == null) {
                    yt5 b3 = yt5.b(s1dVar.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.C1 = false;
                    Point point = nm.q;
                    imageReceiver.b0(b3, (Math.min(point.x, point.y) / nm.p) + "_" + (Math.max(point.x, point.y) / nm.p) + "_f", null, ".jpg", s1dVar, 1);
                    imageReceiver.k1 = new ch((Object) d8fVar, this.b, this.c, (byte) 3);
                    xt5.z().J(imageReceiver, null);
                    break;
                } else {
                    d8fVar.a(qsfVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                dec decVar = (dec) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    l18.g(j);
                    l18.d.remove(l18.a(i, j));
                    l18.c();
                    l18.s(2131749432, decVar.gift);
                    break;
                } else {
                    n41 G = l18.h().G(R.raw.contact_check, 3, ki6.a0(null, null, 2131749472, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ hv0(uue uueVar, zm3 zm3Var, long j, int i) {
        this.d = uueVar;
        this.e = zm3Var;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ hv0(String str, long j, int i, dec decVar) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = decVar;
    }
}
