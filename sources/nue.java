// default package

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nue implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bwe b;

    public /* synthetic */ nue(bwe bweVar, byte b) {
        this.a = b;
        this.b = bweVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 9;
        bwe bweVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                bweVar.M0.setClickable(!bool.booleanValue());
                bweVar.N0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    bweVar.n0 = 1;
                    bweVar.A0.setPosition(1);
                    bweVar.A0.post(new jue(bweVar, b2));
                    break;
                }
                break;
            case 1:
                bweVar.t0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                qce[] qceVarArr = bweVar.C0;
                qce qceVar = qceVarArr[1];
                if (qceVar != null) {
                    bwe.r1(qceVar, true);
                    qceVarArr[1].B0(0);
                    qceVarArr[1].post(new jue(bweVar, b2));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (bweVar.L0 != floatValue) {
                    bweVar.L0 = floatValue;
                    float v = wr1.v(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = bweVar.K0.getChildCount();
                        tqd tqdVar = bweVar.K0;
                        if (i >= childCount) {
                            tqdVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            bweVar.K0.requestLayout();
                            break;
                        } else {
                            View childAt = tqdVar.getChildAt(i);
                            childAt.setAlpha(v);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                bweVar.P0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!bweVar.isFinished) {
                    if (user != null) {
                        bweVar.presentFragment(new nze(user));
                        break;
                    } else {
                        an.h3(new jue(bweVar, (byte) 18));
                        break;
                    }
                }
                break;
        }
    }
}
