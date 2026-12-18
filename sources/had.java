// default package

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class had implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vbd b;

    public /* synthetic */ had(vbd vbdVar, byte b) {
        this.a = b;
        this.b = vbdVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 9;
        vbd vbdVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                vbdVar.M0.setClickable(!bool.booleanValue());
                vbdVar.N0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    vbdVar.n0 = 1;
                    vbdVar.A0.setPosition(1);
                    vbdVar.A0.post(new dad(vbdVar, b2));
                    break;
                }
                break;
            case 1:
                vbdVar.t0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                qsc[] qscVarArr = vbdVar.C0;
                qsc qscVar = qscVarArr[1];
                if (qscVar != null) {
                    vbd.o1(qscVar, true);
                    qscVarArr[1].B0(0);
                    qscVarArr[1].post(new dad(vbdVar, b2));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (vbdVar.L0 != floatValue) {
                    vbdVar.L0 = floatValue;
                    float v = fr1.v(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = vbdVar.K0.getChildCount();
                        y6c y6cVar = vbdVar.K0;
                        if (i >= childCount) {
                            y6cVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            vbdVar.K0.requestLayout();
                            break;
                        } else {
                            View childAt = y6cVar.getChildAt(i);
                            childAt.setAlpha(v);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                vbdVar.P0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!vbdVar.isFinished) {
                    if (user != null) {
                        vbdVar.presentFragment(new ffd(user));
                        break;
                    } else {
                        cm.f3(new dad(vbdVar, (byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
