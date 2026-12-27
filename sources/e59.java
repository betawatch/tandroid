// default package

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e59 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ e59(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // ege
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
                if (b2 == null || nee.p(b2) == null) {
                    r = nee.r(b2);
                } else {
                    r = "@" + nee.p(b2);
                }
                w51.b0(profileActivity).L(R.raw.contact_check, oo6.a0(null, null, 2131754267, str), oo6.a0(null, null, 2131754266, r), oo6.M0(2131754262, null), new xi6(profileActivity, (byte) 7)).j();
                break;
            case 1:
                View view = (View) obj;
                RectF rectF2 = ProfileActivity.o7;
                if (view instanceof ind) {
                    ind indVar = (ind) view;
                    indVar.a.setLoading(profileActivity.x5);
                    indVar.b.setLoading(profileActivity.x5);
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
                if (view2 instanceof mr5) {
                    ((mr5) view2).setTextColor(fqd.u0(fqd.F6, profileActivity.D0));
                } else if (view2 instanceof ind) {
                    ((ind) view2).updateColors();
                } else if (view2 instanceof ymd) {
                    ((ymd) view2).updateColors();
                } else if (view2 instanceof s1) {
                    ((s1) view2).updateColors();
                } else if (view2 instanceof b48) {
                    ((b48) view2).getCheckBox().invalidate();
                } else if (view2 instanceof xa9) {
                    xa9 xa9Var = (xa9) view2;
                    ln2 ln2Var = xa9Var.r;
                    int M = an.M(8.0f);
                    int i = fqd.i6;
                    bqd bqdVar = xa9Var.a;
                    int q1 = fqd.q1(0.1f, fqd.u0(i, bqdVar));
                    int q12 = fqd.q1(0.22f, fqd.u0(i, bqdVar));
                    ln2Var.setBackground(fqd.h0(M, M, M, M, q1, q12, q12));
                    ln2Var.setTextColor(fqd.u0(i, bqdVar));
                } else if (view2 instanceof c99) {
                    ((c99) view2).updateColors();
                }
                c89 c89Var = profileActivity.d;
                profileActivity.a.getClass();
                c89Var.d(RecyclerView.U(view2));
                profileActivity.d.getClass();
                break;
            default:
                RectF rectF5 = ProfileActivity.o7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new h54(profileActivity, profileActivity.getParentActivity(), profileActivity.D0, arrayList));
                break;
        }
    }
}
