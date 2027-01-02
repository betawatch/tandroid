// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu0 implements xjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tu0(int i, long j, mbd mbdVar, xjf xjfVar) {
        this.d = xjfVar;
        this.e = mbdVar;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xjf
    public final void a(Object obj) {
        String str;
        jlb jlbVar;
        byte b = this.a;
        int i = this.b;
        long j = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                n6f n6fVar = (n6f) obj3;
                dk3 dk3Var = (dk3) obj2;
                Boolean bool = (Boolean) obj;
                if (n6fVar != null) {
                    n6fVar.finishFragment();
                    dk3Var.removeSelfFromStack();
                } else {
                    dk3Var.finishFragment();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    if (j >= 0) {
                        w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
                        str = hif.l(b2);
                        jlbVar = b2;
                    } else {
                        jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
                        if (O0 == null) {
                            str = "";
                            jlbVar = O0;
                        } else {
                            str = O0.title;
                            jlbVar = O0;
                        }
                    }
                    d41 b0 = d41.b0(T);
                    SpannableStringBuilder X2 = pm.X2(md6.a0(null, null, bool.booleanValue() ? 2131752931 : 2131752930, str));
                    b0.getClass();
                    b0.V(Arrays.asList(jlbVar), X2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                xjf xjfVar = (xjf) obj3;
                mbd mbdVar = (mbd) obj2;
                b4g b4gVar = (b4g) obj;
                if (b4gVar == null) {
                    vo5 b3 = vo5.b(mbdVar.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.C1 = false;
                    Point point = pm.q;
                    imageReceiver.b0(b3, (Math.min(point.x, point.y) / pm.p) + "_" + (Math.max(point.x, point.y) / pm.p) + "_f", null, ".jpg", mbdVar, 1);
                    imageReceiver.k1 = new gh((Object) xjfVar, this.b, this.c, (byte) 3);
                    uo5.z().J(imageReceiver, null);
                    break;
                } else {
                    xjfVar.a(b4gVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                dcc dccVar = (dcc) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    ew7.g(j);
                    ew7.d.remove(ew7.a(i, j));
                    ew7.c();
                    ew7.s(2131749432, dccVar.gift);
                    break;
                } else {
                    w31 G = ew7.h().G(R.raw.contact_check, 3, md6.a0(null, null, 2131749472, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ tu0(n6f n6fVar, dk3 dk3Var, long j, int i) {
        this.d = n6fVar;
        this.e = dk3Var;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ tu0(String str, long j, int i, dcc dccVar) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = dccVar;
    }
}
