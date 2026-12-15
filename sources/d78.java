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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d78 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ e c;

    public /* synthetic */ d78(e eVar, Object obj, byte b) {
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
                        passcodeActivity.E = !passcodeActivity.E;
                        bm.g3(new g28(this, (c8) obj, (byte) 5), 150L);
                        passcodeActivity.h.setText("");
                        zm2[] zm2VarArr = passcodeActivity.n.f;
                        int length = zm2VarArr.length;
                        while (i2 < length) {
                            zm2VarArr[i2].setText("");
                            i2++;
                        }
                        passcodeActivity.z0();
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
                    String M0 = hi6.M0(arrayList.size() > 1 ? 2131751469 : 2131751470, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                    deVar.S = hi6.M0(2131751468, null);
                    alertDialog$Builder.j(hi6.M0(2131751557, null), new x78(this, (byte) 22));
                    proxyListActivity.showDialog(deVar);
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        ezb.X(textView, cyb.k7, null);
                        break;
                    }
                } else if (i == 1) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        foa foaVar = (foa) obj2;
                        if (sb.length() > 0) {
                            sb.append("\n\n");
                        }
                        sb.append(foaVar.a.e());
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", sb.toString());
                    Intent createChooser = Intent.createChooser(intent, hi6.M0(arrayList.size() > 1 ? 2131745091 : 2131745092, null));
                    createChooser.setFlags(TLObject.FLAG_28);
                    ((Context) obj).startActivity(createChooser);
                    t82 t82Var = proxyListActivity.a;
                    if (t82Var != null) {
                        t82Var.F();
                        break;
                    }
                }
                break;
        }
    }
}
