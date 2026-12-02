// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf2 b;

    public /* synthetic */ cf2(rf2 rf2Var, byte b) {
        this.a = b;
        this.b = rf2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 1;
        rf2 rf2Var = this.b;
        switch (b) {
            case 0:
                j22 j22Var = rf2Var.N1;
                x12 x12Var = j22Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
                hn hnVar = rf2Var.P1;
                if (x12Var != chatAttachAlertPhotoLayout) {
                    hnVar.setText(ue6.M0(2131745252, null));
                    j22 j22Var2 = rf2Var.N1;
                    j22Var2.d1(j22Var2.p1);
                    break;
                } else {
                    hnVar.setText(ue6.M0(2131752095, null));
                    j22 j22Var3 = rf2Var.N1;
                    if (j22Var3.x1 == null) {
                        x12[] x12VarArr = j22Var3.F1;
                        Context context = j22Var3.getContext();
                        atb atbVar = j22Var3.a;
                        h32 h32Var = new h32(j22Var3, atbVar, context);
                        h32Var.K = gl.M(80.0f);
                        h32Var.N = (byte) 3;
                        eu euVar = new eu(h32Var, context, atbVar, (byte) 7);
                        h32Var.J = euVar;
                        xy0 xy0Var = new xy0(h32Var, context);
                        h32Var.M = xy0Var;
                        euVar.setAdapter(xy0Var);
                        euVar.setClipToPadding(false);
                        euVar.setItemAnimator(null);
                        euVar.setLayoutAnimation(null);
                        euVar.setVerticalScrollBarEnabled(false);
                        cub.l(euVar, 21, etb.A5, atbVar);
                        h32Var.addView(euVar, vxe.c(-1.0f, -1));
                        h32Var.a(euVar);
                        euVar.setOnScrollListener(new y(h32Var, (byte) 18));
                        lr0 lr0Var = new lr0(h32Var, h32Var.K, b2);
                        h32Var.L = lr0Var;
                        lr0Var.O = new nr1(h32Var, b2);
                        euVar.setLayoutManager(lr0Var);
                        j22Var3.x1 = h32Var;
                        x12VarArr[13] = h32Var;
                        h32Var.setDelegate(new fw(j22Var3, (byte) 4));
                    }
                    j22Var3.d1(j22Var3.x1);
                    h32 h32Var2 = rf2Var.N1.x1;
                    boolean z = rf2Var.C1;
                    xy0 xy0Var2 = h32Var2.M;
                    ((ArrayList) xy0Var2.e).clear();
                    WallpapersListActivity.A0((ArrayList) xy0Var2.e, z);
                    xy0Var2.f();
                    break;
                }
            case 1:
                if (!rf2Var.E0()) {
                    rf2Var.dismiss();
                    break;
                } else {
                    rf2Var.I0(true);
                    rf2Var.P0(true);
                    break;
                }
            case 2:
                if (rf2Var.I1 == null) {
                    rf2Var.K0(!rf2Var.C1);
                    break;
                }
                break;
            default:
                rf2Var.z0(false);
                break;
        }
    }
}
