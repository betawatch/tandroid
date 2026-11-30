// default package

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ktc implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zuc b;

    public /* synthetic */ ktc(zuc zucVar, byte b) {
        this.a = b;
        this.b = zucVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 9;
        zuc zucVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                zucVar.J0.setClickable(!bool.booleanValue());
                zucVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    zucVar.k0 = 1;
                    zucVar.x0.setPosition(1);
                    zucVar.x0.post(new gtc(zucVar, b2));
                    break;
                }
                break;
            case 1:
                zucVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                odc[] odcVarArr = zucVar.z0;
                odc odcVar = odcVarArr[1];
                if (odcVar != null) {
                    zuc.f1(odcVar, true);
                    odcVarArr[1].y0(0);
                    odcVarArr[1].post(new gtc(zucVar, b2));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (zucVar.I0 != floatValue) {
                    zucVar.I0 = floatValue;
                    float x = dp1.x(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = zucVar.H0.getChildCount();
                        lsb lsbVar = zucVar.H0;
                        if (i >= childCount) {
                            lsbVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            zucVar.H0.requestLayout();
                            break;
                        } else {
                            View childAt = lsbVar.getChildAt(i);
                            childAt.setAlpha(x);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                zucVar.G0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!zucVar.isFinished) {
                    if (user != null) {
                        zucVar.presentFragment(new kyc(user));
                        break;
                    } else {
                        hl.d3(new gtc(zucVar, (byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
