// default package

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kf1 implements o79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kf1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // o79
    public final void f(int i, View view) {
        wad wadVar;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                sf1 sf1Var = (sf1) obj;
                if (!(view instanceof of1)) {
                    if (view instanceof mf1) {
                        sf1Var.j0(true);
                        break;
                    }
                } else {
                    of1 of1Var = (of1) view;
                    wad wadVar2 = of1Var.w;
                    if (wadVar2 != null && !of1Var.r) {
                        if (!wadVar2.editable || sf1Var.y != 0) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sf1Var.getResourceProvider(), sf1Var.getParentActivity());
                            String M0 = wadVar2.active ? md6.M0(2131743015, null) : md6.M0(2131743022, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            bfVar.X = md6.M0(wadVar2.active ? 2131743013 : 2131743020, null);
                            alertDialog$Builder.j(wadVar2.active ? md6.M0(2131748967, null) : md6.M0(2131744876, null), new po((Object) this, (Object) wadVar2, i, (Object) view, (byte) 2));
                            alertDialog$Builder.g(md6.M0(2131752532, null), new gn0((byte) 22));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            sf1Var.b.E0(0);
                            sf1Var.j0(true);
                            break;
                        }
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (view instanceof nq0) {
                    String command = ((nq0) view).getCommand();
                    if (!TextUtils.isEmpty(command)) {
                        if (!chatActivityEnterView.f()) {
                            ku1 ku1Var = chatActivityEnterView.H3;
                            if (ku1Var == null || !ku1Var.x5(view)) {
                                sk.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new aw1(this, command, b2));
                                break;
                            }
                        } else {
                            sk.I(chatActivityEnterView.G3, chatActivityEnterView.I3, new j11((Object) this, (Object) command, (byte) 21), chatActivityEnterView.N4);
                            break;
                        }
                    }
                }
                break;
            case 2:
                l92 l92Var = (l92) obj;
                m92 m92Var = l92Var.l3;
                if ((view instanceof of1) && (wadVar = ((of1) view).w) != null) {
                    if (!wadVar.editable) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, m92Var.getResourceProvider(), l92Var.getContext());
                        String M02 = wadVar.active ? md6.M0(2131743015, null) : md6.M0(2131743022, null);
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.V = M02;
                        bfVar2.X = md6.M0(wadVar.active ? 2131743014 : 2131743021, null);
                        alertDialog$Builder2.j(wadVar.active ? md6.M0(2131748967, null) : md6.M0(2131744876, null), new eg((Object) this, (Object) wadVar, (Object) view, (byte) 27));
                        alertDialog$Builder2.g(md6.M0(2131752532, null), new nw1((byte) 12));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        if (m92Var.fragmentView instanceof ScrollView) {
                            m92Var.a.smoothScrollTo(0, m92Var.H.getTop() - pm.M(128.0f));
                        }
                        m92Var.b.requestFocus();
                        pm.J3(m92Var.b);
                        break;
                    }
                }
                break;
            case 3:
                f67 f67Var = (f67) obj;
                if (f67Var.a == 1 && f67Var.r.f.size() > 1) {
                    int j1 = ((n57) f67Var.r.f.get(i)).j1();
                    boolean z = f67Var.r.g.get(j1, false);
                    boolean z2 = !z;
                    if (f67Var.r.g.size() != 1 || !z) {
                        p57 p57Var = f67Var.r;
                        if (z) {
                            p57Var.g.delete(j1);
                        } else {
                            p57Var.g.put(j1, z2);
                        }
                        if (view instanceof nb2) {
                            ((nb2) view).D3(z2, z2, true);
                        }
                        f67Var.l(true);
                        break;
                    }
                }
                break;
            default:
                q6f q6fVar = (q6f) obj;
                ArrayList arrayList = q6fVar.d;
                if (((p6f) arrayList.get(i)).a == 1) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", -q6fVar.c);
                    bundle.putBoolean("for_select", true);
                    n6f n6fVar = new n6f(bundle);
                    n6fVar.E0 = q6fVar.e;
                    n6fVar.w = new o6f(this);
                    q6fVar.presentFragment(n6fVar);
                }
                if (((p6f) arrayList.get(i)).a == 2) {
                    xvb xvbVar = ((p6f) arrayList.get(i)).c;
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", q6fVar.c);
                    bundle2.putLong("topic_id", xvbVar.id);
                    bundle2.putBoolean("exception", false);
                    uw8 uw8Var = new uw8(bundle2, null);
                    uw8Var.s = new u38(this, xvbVar, (byte) 23);
                    q6fVar.presentFragment(uw8Var);
                }
                if (((p6f) arrayList.get(i)).a == 4) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(q6fVar.getParentActivity());
                    String M03 = md6.M0(2131747445, null);
                    bf bfVar3 = alertDialog$Builder3.a;
                    bfVar3.V = M03;
                    bfVar3.X = md6.M0(2131747446, null);
                    alertDialog$Builder3.j(md6.M0(2131751521, null), new o6f(this));
                    alertDialog$Builder3.g(md6.M0(2131752532, null), null);
                    q6fVar.showDialog(bfVar3);
                    TextView textView = (TextView) bfVar3.d(-1);
                    if (textView != null) {
                        fwe.X(textView, eve.k7, null);
                        break;
                    }
                }
                break;
        }
    }
}
