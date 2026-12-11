// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class os1 extends i77 {
    public boolean W;
    public final /* synthetic */ hw1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os1(hw1 hw1Var, Context context, long j, long j2, hw1 hw1Var2, ewb ewbVar) {
        super(context, j, j2, hw1Var2, ewbVar);
        this.a0 = hw1Var;
        this.W = true;
    }

    @Override // i77
    public final boolean a() {
        hw1 hw1Var = this.a0;
        return hw1Var.T.getVisibility() != 0 || hw1Var.C3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // i77
    public final void j() {
        this.a0.dd();
    }

    @Override // i77
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        hw1 hw1Var = this.a0;
        if (hw1Var.getParentActivity() == null || botInlineResult.content == null) {
            return;
        }
        if (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !botInlineResult.type.equals("web_player_video")) {
            hw1Var.Pa(0, botInlineResult.content.url, null, null, false);
            return;
        }
        int[] h1 = ca7.h1(botInlineResult);
        uq1 uq1Var = hw1Var.mb;
        String str = botInlineResult.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = botInlineResult.description;
        String str4 = botInlineResult.content.url;
        tx3.D0(hw1Var, null, uq1Var, str2, str3, str4, str4, h1[0], h1[1], -1, hw1Var.Y7());
    }

    @Override // i77
    public final void l(boolean z) {
        String M0;
        hw1 hw1Var = this.a0;
        ws1 ws1Var = hw1Var.a0;
        if (ws1Var != null) {
            y67 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                M0 = user.bot_inline_placeholder;
            } else {
                String str = adapter.r0;
                M0 = (str == null || !str.equals("gif")) ? null : jh6.M0(2131745420, null);
            }
            ws1Var.setCaption(M0);
            iy1 iy1Var = hw1Var.a0.E2;
            if (iy1Var != null) {
                if (!z) {
                    iy1Var.e = false;
                    return;
                }
                iy1Var.e = true;
                iy1Var.b = System.currentTimeMillis();
                iy1Var.invalidateSelf();
            }
        }
    }

    @Override // i77
    public final void m() {
        hw1 hw1Var = this.a0;
        if (hw1Var.r5 && ((getAdapter().S == null || hw1Var.s5 || hw1Var.t5) && hw1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = li7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hw1Var.Ha, hw1Var.getParentActivity());
                String M0 = jh6.M0(R.string.AppName, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131745350, null);
                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                hw1Var.showDialog(ceVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        hw1Var.dd();
    }

    @Override // i77
    public final void n(boolean z) {
        if (this.W != z) {
            hw1 hw1Var = this.a0;
            am.S3(hw1Var.s1, !hw1Var.isInPreviewMode() && z, false);
            this.W = z;
        }
    }
}
