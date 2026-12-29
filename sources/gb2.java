// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gb2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob2 b;

    public /* synthetic */ gb2(ob2 ob2Var, byte b) {
        this.a = b;
        this.b = ob2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ob2 ob2Var = this.b;
        switch (b) {
            case 0:
                bxb currentChannel = ((lb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ob2Var.getParentActivity());
                String M0 = fj6.M0(R.string.AppName, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                byte b2 = 2;
                if (ob2Var.e0) {
                    zeVar.X = nm.X2(fj6.a0("RevokeLinkAlertChannel", null, 2131745549, ob2Var.getMessagesController().S2 + "/" + qe2.K(currentChannel, false), currentChannel.title));
                } else {
                    zeVar.X = nm.X2(fj6.a0("RevokeLinkAlert", null, 2131745550, ob2Var.getMessagesController().S2 + "/" + qe2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.j(fj6.M0(2131745552, null), new f92(ob2Var, currentChannel, b2));
                ob2Var.showDialog(zeVar);
                break;
            case 1:
                if (!ob2Var.Z) {
                    ob2Var.Z = true;
                    ob2Var.q0();
                    break;
                }
                break;
            case 2:
                if (ob2Var.Z) {
                    if (!ob2Var.g0) {
                        ob2Var.o0();
                        break;
                    } else {
                        ob2Var.Z = false;
                        ob2Var.q0();
                        break;
                    }
                }
                break;
            case 3:
                sr6 sr6Var = new sr6(ob2Var.d0, 0, 0L);
                sr6Var.u0(ob2Var.c0, ob2Var.p0);
                ob2Var.presentFragment(sr6Var);
                break;
            default:
                boolean z = !ob2Var.f0;
                ob2Var.f0 = z;
                ((tie) view).setChecked(z);
                break;
        }
    }
}
