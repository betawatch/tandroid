// default package

import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo5 implements en9, rp6 {
    public final /* synthetic */ yo5 a;

    public /* synthetic */ uo5(yo5 yo5Var) {
        this.a = yo5Var;
    }

    @Override // rp6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        yo5 yo5Var = this.a;
        Location location = yo5Var.W;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        yo5Var.V = messageMedia.address;
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof wod;
        yo5 yo5Var = this.a;
        if (z) {
            if (!an.L1(yo5Var)) {
                return;
            }
            vp6 vp6Var = new vp6(4);
            vp6Var.p0 = 0L;
            vp6Var.P0 = new uo5(yo5Var);
            yo5Var.presentFragment(vp6Var);
        }
        if (!(view instanceof ymd) || yo5Var.R == 5) {
            return;
        }
        ymd ymdVar = (ymd) view;
        s90 s90Var = new s90(yo5Var.getParentActivity(), null, new gk3((Object) yo5Var, (byte) 14), false, 1, yo5Var.getResourceProvider());
        s90Var.u(yo5Var.Y);
        ip ipVar = ymdVar.c;
        float d = ipVar.d();
        float height = ymdVar.getHeight();
        float M = an.M(12.0f);
        float max = Math.max(height, (M * 2.0f) + d);
        float height2 = ipVar.getHeight() / 2.0f;
        if (oo6.a0) {
            float f3 = -M;
            float f4 = height / 2.0f;
            rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
        } else {
            float f5 = height / 2.0f;
            rectF = new RectF((ipVar.getWidth() + M) - max, height2 - f5, ipVar.getWidth() + M, height2 + f5);
        }
        yo5Var.showSimpleMenu(ipVar, rectF, -an.M(8.0f), an.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) s90Var.b, true, null);
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
