// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class gs1 extends a67 {
    public boolean W;
    public final /* synthetic */ cw1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs1(cw1 cw1Var, Context context, long j, long j2, cw1 cw1Var2, stb stbVar) {
        super(context, j, j2, cw1Var2, stbVar);
        this.a0 = cw1Var;
        this.W = true;
    }

    @Override // a67
    public final boolean a() {
        cw1 cw1Var = this.a0;
        return cw1Var.T.getVisibility() != 0 || cw1Var.C3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // a67
    public final void j() {
        this.a0.ad();
    }

    @Override // a67
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        cw1 cw1Var = this.a0;
        if (cw1Var.getParentActivity() == null || botInlineResult.content == null) {
            return;
        }
        if (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !botInlineResult.type.equals("web_player_video")) {
            cw1Var.Oa(0, botInlineResult.content.url, null, null, false);
            return;
        }
        int[] h1 = u87.h1(botInlineResult);
        nq1 nq1Var = cw1Var.ib;
        String str = botInlineResult.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = botInlineResult.description;
        String str4 = botInlineResult.content.url;
        mx3.D0(cw1Var, null, nq1Var, str2, str3, str4, str4, h1[0], h1[1], -1, cw1Var.X7());
    }

    @Override // a67
    public final void l(boolean z) {
        String M0;
        cw1 cw1Var = this.a0;
        os1 os1Var = cw1Var.a0;
        if (os1Var != null) {
            q57 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                M0 = user.bot_inline_placeholder;
            } else {
                String str = adapter.r0;
                M0 = (str == null || !str.equals("gif")) ? null : qf6.M0(2131745477, null);
            }
            os1Var.setCaption(M0);
            dy1 dy1Var = cw1Var.a0.E2;
            if (dy1Var != null) {
                if (!z) {
                    dy1Var.e = false;
                    return;
                }
                dy1Var.e = true;
                dy1Var.b = System.currentTimeMillis();
                dy1Var.invalidateSelf();
            }
        }
    }

    @Override // a67
    public final void m() {
        cw1 cw1Var = this.a0;
        if (cw1Var.r5 && ((getAdapter().S == null || cw1Var.s5 || cw1Var.t5) && cw1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = ah7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw1Var.Da, cw1Var.getParentActivity());
                String M0 = qf6.M0(R.string.AppName, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131745407, null);
                alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                cw1Var.showDialog(qdVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        cw1Var.ad();
    }

    @Override // a67
    public final void n(boolean z) {
        if (this.W != z) {
            cw1 cw1Var = this.a0;
            pl.R3(cw1Var.s1, !cw1Var.isInPreviewMode() && z, false);
            this.W = z;
        }
    }
}
