// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hr1 extends h47 {
    public boolean W;
    public final /* synthetic */ cv1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr1(cv1 cv1Var, Context context, long j, long j2, cv1 cv1Var2, trb trbVar) {
        super(context, j, j2, cv1Var2, trbVar);
        this.a0 = cv1Var;
        this.W = true;
    }

    @Override // h47
    public final boolean a() {
        cv1 cv1Var = this.a0;
        return cv1Var.T.getVisibility() != 0 || cv1Var.C3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // h47
    public final void j() {
        this.a0.Zc();
    }

    @Override // h47
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        cv1 cv1Var = this.a0;
        if (cv1Var.getParentActivity() == null || botInlineResult.content == null) {
            return;
        }
        if (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !botInlineResult.type.equals("web_player_video")) {
            cv1Var.Na(0, botInlineResult.content.url, null, null, false);
            return;
        }
        int[] g1 = a77.g1(botInlineResult);
        np1 np1Var = cv1Var.ib;
        String str = botInlineResult.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = botInlineResult.description;
        String str4 = botInlineResult.content.url;
        uv3.J0(cv1Var, null, np1Var, str2, str3, str4, str4, g1[0], g1[1], -1, cv1Var.W7());
    }

    @Override // h47
    public final void l(boolean z) {
        String M0;
        cv1 cv1Var = this.a0;
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var != null) {
            x37 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                M0 = user.bot_inline_placeholder;
            } else {
                String str = adapter.r0;
                M0 = (str == null || !str.equals("gif")) ? null : xd6.M0(2131745484, null);
            }
            pr1Var.setCaption(M0);
            dx1 dx1Var = cv1Var.a0.E2;
            if (dx1Var != null) {
                if (!z) {
                    dx1Var.e = false;
                    return;
                }
                dx1Var.e = true;
                dx1Var.b = System.currentTimeMillis();
                dx1Var.invalidateSelf();
            }
        }
    }

    @Override // h47
    public final void m() {
        cv1 cv1Var = this.a0;
        if (cv1Var.r5 && ((getAdapter().S == null || cv1Var.s5 || cv1Var.t5) && cv1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = ef7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var.Da, cv1Var.getParentActivity());
                String M0 = xd6.M0(R.string.AppName, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131745414, null);
                alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                cv1Var.showDialog(idVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        cv1Var.Zc();
    }

    @Override // h47
    public final void n(boolean z) {
        if (this.W != z) {
            cv1 cv1Var = this.a0;
            hl.Q3(cv1Var.s1, !cv1Var.isInPreviewMode() && z, false);
            this.W = z;
        }
    }
}
