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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ee8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ e c;

    public /* synthetic */ ee8(e eVar, Object obj, byte b) {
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
                        an.i3(new n18(this, (c8) obj, (byte) 17), 150L);
                        passcodeActivity.h.setText("");
                        vo2[] vo2VarArr = passcodeActivity.n.f;
                        int length = vo2VarArr.length;
                        while (i2 < length) {
                            vo2VarArr[i2].setText("");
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
                    String M0 = oo6.M0(arrayList.size() > 1 ? 2131751433 : 2131751434, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.X = M0;
                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                    dfVar.V = oo6.M0(2131751432, null);
                    alertDialog$Builder.j(oo6.M0(2131751521, null), new yb8(this, (byte) 26));
                    proxyListActivity.showDialog(dfVar);
                    TextView textView = (TextView) dfVar.d(-1);
                    if (textView != null) {
                        hrd.X(textView, fqd.k7, null);
                        break;
                    }
                } else if (i == 1) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        owa owaVar = (owa) obj2;
                        if (sb.length() > 0) {
                            sb.append("\n\n");
                        }
                        sb.append(owaVar.a.e());
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", sb.toString());
                    Intent createChooser = Intent.createChooser(intent, oo6.M0(arrayList.size() > 1 ? 2131745013 : 2131745014, null));
                    createChooser.setFlags(TLObject.FLAG_28);
                    ((Context) obj).startActivity(createChooser);
                    la2 la2Var = proxyListActivity.a;
                    if (la2Var != null) {
                        la2Var.F();
                        break;
                    }
                }
                break;
        }
    }
}
