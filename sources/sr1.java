// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sr1 extends g57 {
    public boolean W;
    public final /* synthetic */ ov1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr1(ov1 ov1Var, Context context, long j, long j2, ov1 ov1Var2, ysb ysbVar) {
        super(context, j, j2, ov1Var2, ysbVar);
        this.a0 = ov1Var;
        this.W = true;
    }

    @Override // g57
    public final boolean a() {
        ov1 ov1Var = this.a0;
        return ov1Var.T.getVisibility() != 0 || ov1Var.C3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // g57
    public final void j() {
        this.a0.Yc();
    }

    @Override // g57
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        ov1 ov1Var = this.a0;
        if (ov1Var.getParentActivity() == null || botInlineResult.content == null) {
            return;
        }
        if (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !botInlineResult.type.equals("web_player_video")) {
            ov1Var.Na(0, botInlineResult.content.url, null, null, false);
            return;
        }
        int[] g1 = a87.g1(botInlineResult);
        zp1 zp1Var = ov1Var.ib;
        String str = botInlineResult.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = botInlineResult.description;
        String str4 = botInlineResult.content.url;
        sw3.D0(ov1Var, null, zp1Var, str2, str3, str4, str4, g1[0], g1[1], -1, ov1Var.W7());
    }

    @Override // g57
    public final void l(boolean z) {
        String M0;
        ov1 ov1Var = this.a0;
        as1 as1Var = ov1Var.a0;
        if (as1Var != null) {
            w47 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                M0 = user.bot_inline_placeholder;
            } else {
                String str = adapter.r0;
                M0 = (str == null || !str.equals("gif")) ? null : ve6.M0(2131745484, null);
            }
            as1Var.setCaption(M0);
            px1 px1Var = ov1Var.a0.E2;
            if (px1Var != null) {
                if (!z) {
                    px1Var.e = false;
                    return;
                }
                px1Var.e = true;
                px1Var.b = System.currentTimeMillis();
                px1Var.invalidateSelf();
            }
        }
    }

    @Override // g57
    public final void m() {
        ov1 ov1Var = this.a0;
        if (ov1Var.r5 && ((getAdapter().S == null || ov1Var.s5 || ov1Var.t5) && ov1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = fg7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var.Da, ov1Var.getParentActivity());
                String M0 = ve6.M0(R.string.AppName, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ve6.M0(2131745414, null);
                alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                ov1Var.showDialog(hdVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        ov1Var.Yc();
    }

    @Override // g57
    public final void n(boolean z) {
        if (this.W != z) {
            ov1 ov1Var = this.a0;
            gl.Q3(ov1Var.s1, !ov1Var.isInPreviewMode() && z, false);
            this.W = z;
        }
    }
}
