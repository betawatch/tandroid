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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d58 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ e c;

    public /* synthetic */ d58(e eVar, Object obj, byte b) {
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
        byte b2 = 1;
        switch (b) {
            case 0:
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (i != -1) {
                    if (i == 1) {
                        passcodeActivity.E = !passcodeActivity.E;
                        ul.f3(new b58(this, (c8) obj, b2), 150L);
                        passcodeActivity.h.setText("");
                        jm2[] jm2VarArr = passcodeActivity.n.f;
                        int length = jm2VarArr.length;
                        while (i2 < length) {
                            jm2VarArr[i2].setText("");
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
                    String M0 = fg6.M0(arrayList.size() > 1 ? 2131751468 : 2131751469, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.U = M0;
                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                    wdVar.S = fg6.M0(2131751467, null);
                    alertDialog$Builder.j(fg6.M0(2131751556, null), new z58(this, (byte) 22));
                    proxyListActivity.showDialog(wdVar);
                    TextView textView = (TextView) wdVar.f(-1);
                    if (textView != null) {
                        qwb.X(textView, svb.q7, null);
                        break;
                    }
                } else if (i == 1) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        ema emaVar = (ema) obj2;
                        if (sb.length() > 0) {
                            sb.append("\n\n");
                        }
                        sb.append(emaVar.a.e());
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", sb.toString());
                    Intent createChooser = Intent.createChooser(intent, fg6.M0(arrayList.size() > 1 ? 2131745130 : 2131745131, null));
                    createChooser.setFlags(TLObject.FLAG_28);
                    ((Context) obj).startActivity(createChooser);
                    v30 v30Var = proxyListActivity.a;
                    if (v30Var != null) {
                        v30Var.F();
                        break;
                    }
                }
                break;
        }
    }
}
