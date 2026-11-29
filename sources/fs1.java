// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fs1 extends z37 {
    public boolean W;
    public final /* synthetic */ zv1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs1(zv1 zv1Var, Context context, long j, long j2, zv1 zv1Var2, wqb wqbVar) {
        super(context, j, j2, zv1Var2, wqbVar);
        this.a0 = zv1Var;
        this.W = true;
    }

    @Override // z37
    public final boolean a() {
        zv1 zv1Var = this.a0;
        return zv1Var.T.getVisibility() != 0 || zv1Var.C3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // z37
    public final void j() {
        this.a0.bd();
    }

    @Override // z37
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        zv1 zv1Var = this.a0;
        if (zv1Var.getParentActivity() == null || botInlineResult.content == null) {
            return;
        }
        if (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !botInlineResult.type.equals("web_player_video")) {
            zv1Var.Pa(0, botInlineResult.content.url, null, null, false);
            return;
        }
        int[] g1 = s67.g1(botInlineResult);
        lq1 lq1Var = zv1Var.hb;
        String str = botInlineResult.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = botInlineResult.description;
        String str4 = botInlineResult.content.url;
        nw3.J0(zv1Var, null, lq1Var, str2, str3, str4, str4, g1[0], g1[1], -1, zv1Var.Y7());
    }

    @Override // z37
    public final void l(boolean z) {
        String M0;
        zv1 zv1Var = this.a0;
        ns1 ns1Var = zv1Var.a0;
        if (ns1Var != null) {
            p37 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                M0 = user.bot_inline_placeholder;
            } else {
                String str = adapter.r0;
                M0 = (str == null || !str.equals("gif")) ? null : nd6.M0(2131745460, null);
            }
            ns1Var.setCaption(M0);
            by1 by1Var = zv1Var.a0.E2;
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

    @Override // z37
    public final void m() {
        zv1 zv1Var = this.a0;
        if (zv1Var.r5 && ((getAdapter().S == null || zv1Var.s5 || zv1Var.t5) && zv1Var.h != null && getAdapter().S != null)) {
            SharedPreferences f1 = ye7.f1();
            if (!f1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.Ca, zv1Var.getParentActivity());
                String M0 = nd6.M0(R.string.AppName, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131745390, null);
                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                zv1Var.showDialog(ieVar);
                f1.edit().putBoolean("secretbot", true).commit();
            }
        }
        zv1Var.bd();
    }

    @Override // z37
    public final void n(boolean z) {
        if (this.W != z) {
            zv1 zv1Var = this.a0;
            hm.P3(zv1Var.s1, !zv1Var.isInPreviewMode() && z, false);
            this.W = z;
        }
    }
}
