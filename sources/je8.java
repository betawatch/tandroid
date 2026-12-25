// default package

import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class je8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ e c;

    public /* synthetic */ je8(e eVar, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        Object obj = this.b;
        int i2 = 0;
        e eVar = this.c;
        switch (b) {
            case 0:
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (i != -1) {
                    if (i == 1) {
                        passcodeActivity.H = !passcodeActivity.H;
                        cn.h3(new t18(this, (c8) obj, (byte) 17), 150L);
                        passcodeActivity.h.setText("");
                        cp2[] cp2VarArr = passcodeActivity.n.f;
                        int length = cp2VarArr.length;
                        while (i2 < length) {
                            cp2VarArr[i2].setText("");
                            i2++;
                        }
                        passcodeActivity.G0();
                        break;
                    }
                } else {
                    passcodeActivity.finishFragment();
                    break;
                }
                break;
            default:
                ProxyListActivity proxyListActivity = (ProxyListActivity) eVar;
                ArrayList arrayList = proxyListActivity.I;
                if (i == -1) {
                    if (!arrayList.isEmpty()) {
                        proxyListActivity.a.F();
                        break;
                    } else {
                        proxyListActivity.finishFragment();
                        break;
                    }
                } else if (i == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(proxyListActivity.getParentActivity());
                    String M0 = uo6.M0(arrayList.size() > 1 ? 2131751433 : 2131751434, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.X = M0;
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    efVar.V = uo6.M0(2131751432, null);
                    alertDialog$Builder.j(uo6.M0(2131751521, null), new dc8(this, (byte) 26));
                    proxyListActivity.showDialog(efVar);
                    TextView textView = (TextView) efVar.d(-1);
                    if (textView != null) {
                        f8c.X(textView, d7c.k7, null);
                        break;
                    }
                } else if (i == 1) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        wwa wwaVar = (wwa) obj2;
                        if (sb.length() > 0) {
                            sb.append("\n\n");
                        }
                        sb.append(wwaVar.a.e());
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", sb.toString());
                    Intent createChooser = Intent.createChooser(intent, uo6.M0(arrayList.size() > 1 ? 2131745013 : 2131745014, null));
                    createChooser.setFlags(TLObject.FLAG_28);
                    ((Context) obj).startActivity(createChooser);
                    ra2 ra2Var = proxyListActivity.a;
                    if (ra2Var != null) {
                        ra2Var.F();
                        break;
                    }
                }
                break;
        }
    }
}
