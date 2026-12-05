// default package

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class axc implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pyc b;

    public /* synthetic */ axc(pyc pycVar, byte b) {
        this.a = b;
        this.b = pycVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        pyc pycVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                pycVar.J0.setClickable(!bool.booleanValue());
                pycVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    pycVar.k0 = 1;
                    pycVar.x0.setPosition(1);
                    pycVar.x0.post(new wwc(pycVar, (byte) 9));
                    break;
                }
                break;
            case 1:
                pycVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                fhc[] fhcVarArr = pycVar.z0;
                fhc fhcVar = fhcVarArr[1];
                if (fhcVar != null) {
                    pyc.g1(fhcVar, true);
                    fhcVarArr[1].z0(0);
                    fhcVarArr[1].post(new wwc(pycVar, (byte) 9));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (pycVar.I0 != floatValue) {
                    pycVar.I0 = floatValue;
                    float w = cq1.w(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = pycVar.H0.getChildCount();
                        zvb zvbVar = pycVar.H0;
                        if (i >= childCount) {
                            zvbVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            pycVar.H0.requestLayout();
                            break;
                        } else {
                            View childAt = zvbVar.getChildAt(i);
                            childAt.setAlpha(w);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                pycVar.H0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!pycVar.isFinished) {
                    if (user != null) {
                        pycVar.presentFragment(new x1d(user));
                        break;
                    } else {
                        pl.e3(new wwc(pycVar, (byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
