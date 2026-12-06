// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ls1 extends q67 {
    public boolean W;
    public final /* synthetic */ gw1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls1(gw1 gw1Var, Context context, long j, long j2, gw1 gw1Var2, nvb nvbVar) {
        super(context, j, j2, gw1Var2, nvbVar);
        this.a0 = gw1Var;
        this.W = true;
    }

    @Override // q67
    public final boolean a() {
        gw1 gw1Var = this.a0;
        return gw1Var.T.getVisibility() != 0 || gw1Var.C3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // q67
    public final void j() {
        this.a0.cd();
    }

    @Override // q67
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        gw1 gw1Var = this.a0;
        if (gw1Var.getParentActivity() == null || botInlineResult.content == null) {
            return;
        }
        if (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !botInlineResult.type.equals("web_player_video")) {
            gw1Var.Oa(0, botInlineResult.content.url, null, null, false);
            return;
        }
        int[] h1 = k97.h1(botInlineResult);
        sq1 sq1Var = gw1Var.ib;
        String str = botInlineResult.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = botInlineResult.description;
        String str4 = botInlineResult.content.url;
        rx3.D0(gw1Var, null, sq1Var, str2, str3, str4, str4, h1[0], h1[1], -1, gw1Var.X7());
    }

    @Override // q67
    public final void l(boolean z) {
        String M0;
        gw1 gw1Var = this.a0;
        ts1 ts1Var = gw1Var.a0;
        if (ts1Var != null) {
            g67 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                M0 = user.bot_inline_placeholder;
            } else {
                String str = adapter.r0;
                M0 = (str == null || !str.equals("gif")) ? null : fg6.M0(2131745437, null);
            }
            ts1Var.setCaption(M0);
            hy1 hy1Var = gw1Var.a0.E2;
            if (hy1Var != null) {
                if (!z) {
                    hy1Var.e = false;
                    return;
                }
                hy1Var.e = true;
                hy1Var.b = System.currentTimeMillis();
                hy1Var.invalidateSelf();
            }
        }
    }

    @Override // q67
    public final void m() {
        gw1 gw1Var = this.a0;
        if (gw1Var.r5 && ((getAdapter().S == null || gw1Var.s5 || gw1Var.t5) && gw1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = qh7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.Da, gw1Var.getParentActivity());
                String M0 = fg6.M0(R.string.AppName, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131745367, null);
                alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                gw1Var.showDialog(wdVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        gw1Var.cd();
    }

    @Override // q67
    public final void n(boolean z) {
        if (this.W != z) {
            gw1 gw1Var = this.a0;
            ul.R3(gw1Var.s1, !gw1Var.isInPreviewMode() && z, false);
            this.W = z;
        }
    }
}
