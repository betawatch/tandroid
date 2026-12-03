// default package

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu8 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ pu8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                View view = (View) obj;
                RectF rectF = ProfileActivity.Z6;
                if (view instanceof zqb) {
                    zqb zqbVar = (zqb) view;
                    zqbVar.a.setLoading(profileActivity.o5);
                    zqbVar.b.setLoading(profileActivity.o5);
                    break;
                }
                break;
            case 1:
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.w2((Boolean) obj);
                break;
            case 2:
                View view2 = (View) obj;
                RectF rectF3 = ProfileActivity.Z6;
                if (view2 instanceof fj5) {
                    ((fj5) view2).setTextColor(wtb.v0(wtb.L6, profileActivity.A0));
                } else if (view2 instanceof zqb) {
                    ((zqb) view2).updateColors();
                } else if (view2 instanceof pqb) {
                    ((pqb) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof pt7) {
                    ((pt7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof uz8) {
                    uz8 uz8Var = (uz8) view2;
                    tk2 tk2Var = uz8Var.r;
                    int M = ol.M(8.0f);
                    int i = wtb.o6;
                    rtb rtbVar = uz8Var.a;
                    int p1 = wtb.p1(0.1f, wtb.v0(i, rtbVar));
                    int p12 = wtb.p1(0.22f, wtb.v0(i, rtbVar));
                    tk2Var.setBackground(wtb.i0(M, M, M, M, p1, p12, p12));
                    tk2Var.setTextColor(wtb.v0(i, rtbVar));
                } else if (view2 instanceof dy8) {
                    ((dy8) view2).updateColors();
                }
                fx8 fx8Var = profileActivity.d;
                profileActivity.a.getClass();
                fx8Var.d(RecyclerView.S(view2));
                profileActivity.d.getClass();
                break;
            default:
                RectF rectF4 = ProfileActivity.Z6;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new o04(profileActivity, profileActivity.getParentActivity(), profileActivity.A0, arrayList));
                break;
        }
    }
}
