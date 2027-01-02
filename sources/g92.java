// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g92 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m92 b;

    public /* synthetic */ g92(m92 m92Var, byte b) {
        this.a = b;
        this.b = m92Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        m92 m92Var = this.b;
        switch (b) {
            case 0:
                jlb currentChannel = ((nb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m92Var.getParentActivity());
                String M0 = md6.M0(R.string.AppName, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                byte b2 = 2;
                if (m92Var.e0) {
                    bfVar.X = pm.X2(md6.a0("RevokeLinkAlertChannel", null, 2131745549, m92Var.getMessagesController().S2 + "/" + lc2.K(false, currentChannel), currentChannel.title));
                } else {
                    bfVar.X = pm.X2(md6.a0("RevokeLinkAlert", null, 2131745550, m92Var.getMessagesController().S2 + "/" + lc2.K(false, currentChannel), currentChannel.title));
                }
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                alertDialog$Builder.j(md6.M0(2131745552, null), new i72(m92Var, currentChannel, b2));
                m92Var.showDialog(bfVar);
                break;
            case 1:
                if (!m92Var.Z) {
                    m92Var.Z = true;
                    m92Var.p0();
                    break;
                }
                break;
            case 2:
                if (m92Var.Z) {
                    if (!m92Var.g0) {
                        m92Var.m0();
                        break;
                    } else {
                        m92Var.Z = false;
                        m92Var.p0();
                        break;
                    }
                }
                break;
            case 3:
                ul6 ul6Var = new ul6(m92Var.d0, 0, 0L);
                ul6Var.u0(m92Var.c0, m92Var.p0);
                m92Var.presentFragment(ul6Var);
                break;
            default:
                boolean z = !m92Var.f0;
                m92Var.f0 = z;
                ((ase) view).setChecked(z);
                break;
        }
    }
}
