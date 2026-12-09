// default package

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ayc implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ozc b;

    public /* synthetic */ ayc(ozc ozcVar, byte b) {
        this.a = b;
        this.b = ozcVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        ozc ozcVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                ozcVar.J0.setClickable(!bool.booleanValue());
                ozcVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    ozcVar.k0 = 1;
                    ozcVar.x0.setPosition(1);
                    ozcVar.x0.post(new wxc(ozcVar, (byte) 9));
                    break;
                }
                break;
            case 1:
                ozcVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                gic[] gicVarArr = ozcVar.z0;
                gic gicVar = gicVarArr[1];
                if (gicVar != null) {
                    ozc.g1(gicVar, true);
                    gicVarArr[1].z0(0);
                    gicVarArr[1].post(new wxc(ozcVar, (byte) 9));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (ozcVar.I0 != floatValue) {
                    ozcVar.I0 = floatValue;
                    float w = nq1.w(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = ozcVar.H0.getChildCount();
                        bxb bxbVar = ozcVar.H0;
                        if (i >= childCount) {
                            bxbVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            ozcVar.H0.requestLayout();
                            break;
                        } else {
                            View childAt = bxbVar.getChildAt(i);
                            childAt.setAlpha(w);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                ozcVar.H0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!ozcVar.isFinished) {
                    if (user != null) {
                        ozcVar.presentFragment(new a3d(user));
                        break;
                    } else {
                        bm.f3(new wxc(ozcVar, (byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
