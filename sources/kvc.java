// default package

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kvc implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ywc b;

    public /* synthetic */ kvc(ywc ywcVar, byte b) {
        this.a = b;
        this.b = ywcVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 9;
        ywc ywcVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                ywcVar.J0.setClickable(!bool.booleanValue());
                ywcVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    ywcVar.k0 = 1;
                    ywcVar.x0.setPosition(1);
                    ywcVar.x0.post(new gvc(ywcVar, b2));
                    break;
                }
                break;
            case 1:
                ywcVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                qfc[] qfcVarArr = ywcVar.z0;
                qfc qfcVar = qfcVarArr[1];
                if (qfcVar != null) {
                    ywc.g1(qfcVar, true);
                    qfcVarArr[1].z0(0);
                    qfcVarArr[1].post(new gvc(ywcVar, b2));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (ywcVar.I0 != floatValue) {
                    ywcVar.I0 = floatValue;
                    float x = dq1.x(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = ywcVar.H0.getChildCount();
                        kub kubVar = ywcVar.H0;
                        if (i >= childCount) {
                            kubVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            ywcVar.H0.requestLayout();
                            break;
                        } else {
                            View childAt = kubVar.getChildAt(i);
                            childAt.setAlpha(x);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                ywcVar.H0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!ywcVar.isFinished) {
                    if (user != null) {
                        ywcVar.presentFragment(new k0d(user));
                        break;
                    } else {
                        pl.e3(new gvc(ywcVar, (byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
