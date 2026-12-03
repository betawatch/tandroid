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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class o38 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ e c;

    public /* synthetic */ o38(e eVar, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        byte b2 = 22;
        Object obj = this.b;
        int i2 = 0;
        e eVar = this.c;
        switch (b) {
            case 0:
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (i != -1) {
                    if (i == 1) {
                        passcodeActivity.E = !passcodeActivity.E;
                        pl.f3(new sp7(this, (a8) obj, b2), 150L);
                        passcodeActivity.h.setText("");
                        fm2[] fm2VarArr = passcodeActivity.n.f;
                        int length = fm2VarArr.length;
                        while (i2 < length) {
                            fm2VarArr[i2].setText("");
                            i2++;
                        }
                        passcodeActivity.y0();
                        break;
                    }
                } else {
                    passcodeActivity.finishFragment();
                    break;
                }
                break;
            default:
                ProxyListActivity proxyListActivity = (ProxyListActivity) eVar;
                ArrayList arrayList = proxyListActivity.F;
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
                    String M0 = qf6.M0(arrayList.size() > 1 ? 2131751467 : 2131751468, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.U = M0;
                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                    qdVar.S = qf6.M0(2131751466, null);
                    alertDialog$Builder.j(qf6.M0(2131751555, null), new i48(this, (byte) 22));
                    proxyListActivity.showDialog(qdVar);
                    TextView textView = (TextView) qdVar.c(-1);
                    if (textView != null) {
                        uub.X(textView, wtb.q7, null);
                        break;
                    }
                } else if (i == 1) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        lka lkaVar = (lka) obj2;
                        if (sb.length() > 0) {
                            sb.append("\n\n");
                        }
                        sb.append(lkaVar.a.e());
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", sb.toString());
                    Intent createChooser = Intent.createChooser(intent, qf6.M0(arrayList.size() > 1 ? 2131745169 : 2131745170, null));
                    createChooser.setFlags(TLObject.FLAG_28);
                    ((Context) obj).startActivity(createChooser);
                    q30 q30Var = proxyListActivity.a;
                    if (q30Var != null) {
                        q30Var.F();
                        break;
                    }
                }
                break;
        }
    }
}
