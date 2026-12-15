// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class os1 extends h87 {
    public boolean W;
    public final /* synthetic */ gw1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os1(gw1 gw1Var, Context context, long j, long j2, gw1 gw1Var2, ayb aybVar) {
        super(context, j, j2, gw1Var2, aybVar);
        this.a0 = gw1Var;
        this.W = true;
    }

    @Override // h87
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

    @Override // h87
    public final void j() {
        this.a0.bd();
    }

    @Override // h87
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        gw1 gw1Var = this.a0;
        if (gw1Var.getParentActivity() == null || botInlineResult.content == null) {
            return;
        }
        if (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !botInlineResult.type.equals("web_player_video")) {
            gw1Var.La(0, botInlineResult.content.url, null, null, false);
            return;
        }
        int[] h1 = bb7.h1(botInlineResult);
        sq1 sq1Var = gw1Var.lb;
        String str = botInlineResult.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = botInlineResult.description;
        String str4 = botInlineResult.content.url;
        ky3.D0(gw1Var, null, sq1Var, str2, str3, str4, str4, h1[0], h1[1], -1, gw1Var.U7());
    }

    @Override // h87
    public final void l(boolean z) {
        String M0;
        gw1 gw1Var = this.a0;
        ws1 ws1Var = gw1Var.a0;
        if (ws1Var != null) {
            x77 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                M0 = user.bot_inline_placeholder;
            } else {
                String str = adapter.r0;
                M0 = (str == null || !str.equals("gif")) ? null : ii6.M0(2131745404, null);
            }
            ws1Var.setCaption(M0);
            iy1 iy1Var = gw1Var.a0.E2;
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

    @Override // h87
    public final void m() {
        gw1 gw1Var = this.a0;
        if (gw1Var.r5 && ((getAdapter().S == null || gw1Var.s5 || gw1Var.t5) && gw1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = mj7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.Ga, gw1Var.getParentActivity());
                String M0 = ii6.M0(R.string.AppName, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ii6.M0(2131745334, null);
                alertDialog$Builder.j(ii6.M0(2131747473, null), null);
                gw1Var.showDialog(deVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        gw1Var.bd();
    }

    @Override // h87
    public final void n(boolean z) {
        if (this.W != z) {
            gw1 gw1Var = this.a0;
            bm.S3(gw1Var.s1, !gw1Var.isInPreviewMode() && z, false);
            this.W = z;
        }
    }
}
