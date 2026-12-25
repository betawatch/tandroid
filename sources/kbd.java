// default package

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class kbd implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ycd b;

    public /* synthetic */ kbd(ycd ycdVar, byte b) {
        this.a = b;
        this.b = ycdVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 9;
        ycd ycdVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                ycdVar.M0.setClickable(!bool.booleanValue());
                ycdVar.N0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    ycdVar.n0 = 1;
                    ycdVar.A0.setPosition(1);
                    ycdVar.A0.post(new gbd(ycdVar, b2));
                    break;
                }
                break;
            case 1:
                ycdVar.t0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                ptc[] ptcVarArr = ycdVar.C0;
                ptc ptcVar = ptcVarArr[1];
                if (ptcVar != null) {
                    ycd.r1(ptcVar, true);
                    ptcVarArr[1].B0(0);
                    ptcVarArr[1].post(new gbd(ycdVar, b2));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (ycdVar.L0 != floatValue) {
                    ycdVar.L0 = floatValue;
                    float v = bs1.v(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = ycdVar.K0.getChildCount();
                        r7c r7cVar = ycdVar.K0;
                        if (i >= childCount) {
                            r7cVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            ycdVar.K0.requestLayout();
                            break;
                        } else {
                            View childAt = r7cVar.getChildAt(i);
                            childAt.setAlpha(v);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                ycdVar.P0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!ycdVar.isFinished) {
                    if (user != null) {
                        ycdVar.presentFragment(new kgd(user));
                        break;
                    } else {
                        cn.g3(new gbd(ycdVar, (byte) 18));
                        break;
                    }
                }
                break;
        }
    }
}
