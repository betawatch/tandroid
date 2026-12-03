// default package

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qu8 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ qu8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                View view = (View) obj;
                RectF rectF = ProfileActivity.a7;
                if (view instanceof arb) {
                    arb arbVar = (arb) view;
                    arbVar.a.setLoading(profileActivity.o5);
                    arbVar.b.setLoading(profileActivity.o5);
                    break;
                }
                break;
            case 1:
                RectF rectF2 = ProfileActivity.a7;
                profileActivity.w2((Boolean) obj);
                break;
            case 2:
                View view2 = (View) obj;
                RectF rectF3 = ProfileActivity.a7;
                if (view2 instanceof hj5) {
                    ((hj5) view2).setTextColor(wtb.v0(wtb.L6, profileActivity.A0));
                } else if (view2 instanceof arb) {
                    ((arb) view2).updateColors();
                } else if (view2 instanceof qqb) {
                    ((qqb) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof qt7) {
                    ((qt7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof wz8) {
                    wz8 wz8Var = (wz8) view2;
                    uk2 uk2Var = wz8Var.r;
                    int M = pl.M(8.0f);
                    int i = wtb.o6;
                    stb stbVar = wz8Var.a;
                    int p1 = wtb.p1(0.1f, wtb.v0(i, stbVar));
                    int p12 = wtb.p1(0.22f, wtb.v0(i, stbVar));
                    uk2Var.setBackground(wtb.i0(M, M, M, M, p1, p12, p12));
                    uk2Var.setTextColor(wtb.v0(i, stbVar));
                } else if (view2 instanceof fy8) {
                    ((fy8) view2).updateColors();
                }
                gx8 gx8Var = profileActivity.d;
                profileActivity.a.getClass();
                gx8Var.d(RecyclerView.S(view2));
                profileActivity.d.getClass();
                break;
            default:
                RectF rectF4 = ProfileActivity.a7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new p04(profileActivity, profileActivity.getParentActivity(), profileActivity.A0, arrayList));
                break;
        }
    }
}
