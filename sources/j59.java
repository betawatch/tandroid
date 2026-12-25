// default package

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class j59 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ j59(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // cxc
    public final void a(Object obj) {
        String r;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                RectF rectF = ProfileActivity.o7;
                TL_agent.agentProvider d = profileActivity.getMessagesController().E0().d(str);
                TLRPC.User b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (d != null) {
                    str = d.title;
                }
                if (b2 == null || lvc.p(b2) == null) {
                    r = lvc.r(b2);
                } else {
                    r = "@" + lvc.p(b2);
                }
                b61.b0(profileActivity).L(R.raw.contact_check, uo6.a0(null, null, 2131754267, str), uo6.a0(null, null, 2131754266, r), uo6.M0(2131754262, null), new dj6(profileActivity, (byte) 7)).j();
                break;
            case 1:
                View view = (View) obj;
                RectF rectF2 = ProfileActivity.o7;
                if (view instanceof g4c) {
                    g4c g4cVar = (g4c) view;
                    g4cVar.a.setLoading(profileActivity.x5);
                    g4cVar.b.setLoading(profileActivity.x5);
                    break;
                }
                break;
            case 2:
                RectF rectF3 = ProfileActivity.o7;
                profileActivity.S2((Boolean) obj);
                break;
            case 3:
                View view2 = (View) obj;
                RectF rectF4 = ProfileActivity.o7;
                if (view2 instanceof tr5) {
                    ((tr5) view2).setTextColor(d7c.u0(d7c.F6, profileActivity.D0));
                } else if (view2 instanceof g4c) {
                    ((g4c) view2).updateColors();
                } else if (view2 instanceof w3c) {
                    ((w3c) view2).updateColors();
                } else if (view2 instanceof s1) {
                    ((s1) view2).updateColors();
                } else if (view2 instanceof g48) {
                    ((g48) view2).getCheckBox().invalidate();
                } else if (view2 instanceof bb9) {
                    bb9 bb9Var = (bb9) view2;
                    sn2 sn2Var = bb9Var.r;
                    int M = cn.M(8.0f);
                    int i = d7c.i6;
                    z6c z6cVar = bb9Var.a;
                    int q1 = d7c.q1(0.1f, d7c.u0(i, z6cVar));
                    int q12 = d7c.q1(0.22f, d7c.u0(i, z6cVar));
                    sn2Var.setBackground(d7c.h0(M, M, M, M, q1, q12, q12));
                    sn2Var.setTextColor(d7c.u0(i, z6cVar));
                } else if (view2 instanceof g99) {
                    ((g99) view2).updateColors();
                }
                h89 h89Var = profileActivity.d;
                profileActivity.a.getClass();
                h89Var.d(RecyclerView.U(view2));
                profileActivity.d.getClass();
                break;
            default:
                RectF rectF5 = ProfileActivity.o7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new m54(profileActivity, profileActivity.getParentActivity(), profileActivity.D0, arrayList));
                break;
        }
    }
}
