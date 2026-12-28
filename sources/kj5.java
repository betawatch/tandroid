// default package

import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj5 implements ze9, mj6 {
    public final /* synthetic */ nj5 a;

    public /* synthetic */ kj5(nj5 nj5Var) {
        this.a = nj5Var;
    }

    @Override // mj6
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        nj5 nj5Var = this.a;
        Location location = nj5Var.W;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        nj5Var.V = messageMedia.address;
    }

    @Override // ze9
    public final void e(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof rhe;
        nj5 nj5Var = this.a;
        if (z) {
            if (!nm.L1(nj5Var)) {
                return;
            }
            qj6 qj6Var = new qj6(4);
            qj6Var.p0 = 0L;
            qj6Var.P0 = new kj5(nj5Var);
            nj5Var.presentFragment(qj6Var);
        }
        if (!(view instanceof tfe) || nj5Var.R == 5) {
            return;
        }
        tfe tfeVar = (tfe) view;
        c90 c90Var = new c90(nj5Var.getParentActivity(), null, new ae3((Object) nj5Var, (byte) 12), false, 1, nj5Var.getResourceProvider());
        c90Var.F(nj5Var.Y);
        vo voVar = tfeVar.c;
        float d = voVar.d();
        float height = tfeVar.getHeight();
        float M = nm.M(12.0f);
        float max = Math.max(height, (M * 2.0f) + d);
        float height2 = voVar.getHeight() / 2.0f;
        if (ki6.a0) {
            float f3 = -M;
            float f4 = height / 2.0f;
            rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
        } else {
            float f5 = height / 2.0f;
            rectF = new RectF((voVar.getWidth() + M) - max, height2 - f5, voVar.getWidth() + M, height2 + f5);
        }
        nj5Var.showSimpleMenu(voVar, rectF, -nm.M(8.0f), nm.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) c90Var.b, true, null);
    }

    @Override // ze9
    public final boolean z(View view) {
        return false;
    }

    @Override // ze9
    public final void r(View view, float f, float f2) {
    }
}
