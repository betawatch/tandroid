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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ef8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ e c;

    public /* synthetic */ ef8(e eVar, Object obj, byte b) {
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
                        an.i3(new y18(this, (c8) obj, (byte) 20), 150L);
                        passcodeActivity.h.setText("");
                        wo2[] wo2VarArr = passcodeActivity.n.f;
                        int length = wo2VarArr.length;
                        while (i2 < length) {
                            wo2VarArr[i2].setText("");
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
                    String M0 = qo6.M0(arrayList.size() > 1 ? 2131751433 : 2131751434, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.X = M0;
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    dfVar.V = qo6.M0(2131751432, null);
                    alertDialog$Builder.j(qo6.M0(2131751521, null), new ha8(this, (byte) 28));
                    proxyListActivity.showDialog(dfVar);
                    TextView textView = (TextView) dfVar.d(-1);
                    if (textView != null) {
                        qsd.X(textView, ord.k7, null);
                        break;
                    }
                } else if (i == 1) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        oxa oxaVar = (oxa) obj2;
                        if (sb.length() > 0) {
                            sb.append("\n\n");
                        }
                        sb.append(oxaVar.a.e());
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", sb.toString());
                    Intent createChooser = Intent.createChooser(intent, qo6.M0(arrayList.size() > 1 ? 2131745013 : 2131745014, null));
                    createChooser.setFlags(TLObject.FLAG_28);
                    ((Context) obj).startActivity(createChooser);
                    ma2 ma2Var = proxyListActivity.a;
                    if (ma2Var != null) {
                        ma2Var.F();
                        break;
                    }
                }
                break;
        }
    }
}
