// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hs1 extends l97 {
    public boolean W;
    public final /* synthetic */ zv1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs1(zv1 zv1Var, Context context, long j, long j2, zv1 zv1Var2, k0c k0cVar) {
        super(context, j, j2, zv1Var2, k0cVar);
        this.a0 = zv1Var;
        this.W = true;
    }

    @Override // l97
    public final boolean a() {
        zv1 zv1Var = this.a0;
        return zv1Var.U.getVisibility() != 0 || zv1Var.D3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // l97
    public final void j() {
        this.a0.fd();
    }

    @Override // l97
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        zv1 zv1Var = this.a0;
        if (zv1Var.getParentActivity() == null || botInlineResult.content == null) {
            return;
        }
        if (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !botInlineResult.type.equals("web_player_video")) {
            zv1Var.Na(0, botInlineResult.content.url, null, null, false);
            return;
        }
        int[] k1 = fc7.k1(botInlineResult);
        oq1 oq1Var = zv1Var.nb;
        String str = botInlineResult.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = botInlineResult.description;
        String str4 = botInlineResult.content.url;
        ly3.E0(zv1Var, null, oq1Var, str2, str3, str4, str4, k1[0], k1[1], -1, zv1Var.V7());
    }

    @Override // l97
    public final void l(boolean z) {
        String M0;
        zv1 zv1Var = this.a0;
        ps1 ps1Var = zv1Var.b0;
        if (ps1Var != null) {
            b97 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                M0 = user.bot_inline_placeholder;
            } else {
                String str = adapter.r0;
                M0 = (str == null || !str.equals("gif")) ? null : wi6.M0(2131745354, null);
            }
            ps1Var.setCaption(M0);
            by1 by1Var = zv1Var.b0.E2;
            if (by1Var != null) {
                if (!z) {
                    by1Var.e = false;
                    return;
                }
                by1Var.e = true;
                by1Var.b = System.currentTimeMillis();
                by1Var.invalidateSelf();
            }
        }
    }

    @Override // l97
    public final void m() {
        zv1 zv1Var = this.a0;
        if (zv1Var.s5 && ((getAdapter().S == null || zv1Var.t5 || zv1Var.u5) && zv1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = pk7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.Ia, zv1Var.getParentActivity());
                String M0 = wi6.M0(R.string.AppName, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131745284, null);
                alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                zv1Var.showDialog(deVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        zv1Var.fd();
    }

    @Override // l97
    public final void n(boolean z) {
        if (this.W != z) {
            zv1 zv1Var = this.a0;
            bm.T3(zv1Var.t1, !zv1Var.isInPreviewMode() && z, false);
            this.W = z;
        }
    }
}
