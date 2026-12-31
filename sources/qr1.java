// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qr1 extends l57 {
    public boolean c0;
    public final /* synthetic */ wu1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr1(wu1 wu1Var, Context context, long j, long j2, wu1 wu1Var2, wue wueVar) {
        super(context, j, j2, wu1Var2, wueVar);
        this.d0 = wu1Var;
        this.c0 = true;
    }

    @Override // l57
    public final boolean a() {
        wu1 wu1Var = this.d0;
        return wu1Var.X.getVisibility() != 0 || wu1Var.G3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // l57
    public final void j() {
        this.d0.vd();
    }

    @Override // l57
    public final void k(pmb pmbVar) {
        wu1 wu1Var = this.d0;
        if (wu1Var.getParentActivity() == null || pmbVar.content == null) {
            return;
        }
        if (!pmbVar.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !pmbVar.type.equals("web_player_video")) {
            wu1Var.Za(0, pmbVar.content.url, null, null, false);
            return;
        }
        int[] l1 = z77.l1(pmbVar);
        eq1 eq1Var = wu1Var.sb;
        String str = pmbVar.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = pmbVar.description;
        String str4 = pmbVar.content.url;
        px3.D0(wu1Var, null, eq1Var, str2, str3, str4, str4, l1[0], l1[1], -1, wu1Var.g8());
    }

    @Override // l57
    public final void l(boolean z) {
        String M0;
        wu1 wu1Var = this.d0;
        xr1 xr1Var = wu1Var.e0;
        if (xr1Var != null) {
            d57 adapter = getAdapter();
            s8d s8dVar = adapter.A0;
            if (s8dVar != null) {
                M0 = s8dVar.bot_inline_placeholder;
            } else {
                String str = adapter.u0;
                M0 = (str == null || !str.equals("gif")) ? null : rf6.M0(2131745293, null);
            }
            xr1Var.setCaption(M0);
            bx1 bx1Var = wu1Var.e0.H2;
            if (bx1Var != null) {
                if (!z) {
                    bx1Var.e = false;
                    return;
                }
                bx1Var.e = true;
                bx1Var.b = System.currentTimeMillis();
                bx1Var.invalidateSelf();
            }
        }
    }

    @Override // l57
    public final void m() {
        wu1 wu1Var = this.d0;
        if (wu1Var.w5 && ((getAdapter().V == null || wu1Var.x5 || wu1Var.y5) && wu1Var.h != null && getAdapter().V != null)) {
            SharedPreferences g1 = gg7.g1();
            if (!g1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wu1Var.Na, wu1Var.getParentActivity());
                String M0 = rf6.M0(R.string.AppName, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131745223, null);
                alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                wu1Var.showDialog(bfVar);
                g1.edit().putBoolean("secretbot", true).commit();
            }
        }
        wu1Var.vd();
    }

    @Override // l57
    public final void n(boolean z) {
        if (this.c0 != z) {
            wu1 wu1Var = this.d0;
            pm.U3(wu1Var.w1, !wu1Var.isInPreviewMode() && z, false);
            this.c0 = z;
        }
    }
}
