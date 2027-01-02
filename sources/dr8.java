// default package

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dr8 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ dr8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // xjf
    public final void a(Object obj) {
        String r;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                RectF rectF = ProfileActivity.o7;
                yfd d = profileActivity.getMessagesController().E0().d(str);
                w8d b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (d != null) {
                    str = d.title;
                }
                if (b2 == null || hif.p(b2) == null) {
                    r = hif.r(b2);
                } else {
                    r = "@" + hif.p(b2);
                }
                d41.b0(profileActivity).L(R.raw.contact_check, md6.a0(null, null, 2131754267, str), md6.a0(null, null, 2131754266, r), md6.M0(2131754262, null), new i76(profileActivity, (byte) 7)).j();
                break;
            case 1:
                View view = (View) obj;
                RectF rectF2 = ProfileActivity.o7;
                if (view instanceof gse) {
                    gse gseVar = (gse) view;
                    gseVar.a.setLoading(profileActivity.x5);
                    gseVar.b.setLoading(profileActivity.x5);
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
                if (view2 instanceof bh5) {
                    ((bh5) view2).setTextColor(eve.u0(eve.F6, profileActivity.D0));
                } else if (view2 instanceof gse) {
                    ((gse) view2).updateColors();
                } else if (view2 instanceof wre) {
                    ((wre) view2).updateColors();
                } else if (view2 instanceof s1) {
                    ((s1) view2).updateColors();
                } else if (view2 instanceof vr7) {
                    ((vr7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof fw8) {
                    fw8 fw8Var = (fw8) view2;
                    pi2 pi2Var = fw8Var.r;
                    int M = pm.M(8.0f);
                    int i = eve.i6;
                    ave aveVar = fw8Var.a;
                    int q1 = eve.q1(0.1f, eve.u0(i, aveVar));
                    int q12 = eve.q1(0.22f, eve.u0(i, aveVar));
                    pi2Var.setBackground(eve.h0(M, M, M, M, q1, q12, q12));
                    pi2Var.setTextColor(eve.u0(i, aveVar));
                } else if (view2 instanceof ht8) {
                    ((ht8) view2).updateColors();
                }
                qt8 qt8Var = profileActivity.d;
                profileActivity.a.getClass();
                qt8Var.d(RecyclerView.U(view2));
                profileActivity.d.getClass();
                break;
            default:
                RectF rectF5 = ProfileActivity.o7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((a5c) obj);
                profileActivity.showDialog(new wy3(profileActivity, profileActivity.getParentActivity(), profileActivity.D0, arrayList));
                break;
        }
    }
}
