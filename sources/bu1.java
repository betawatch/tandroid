// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bu1 extends xe7 {
    public boolean c0;
    public final /* synthetic */ wx1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu1(wx1 wx1Var, Context context, long j, long j2, wx1 wx1Var2, z6c z6cVar) {
        super(context, j, j2, wx1Var2, z6cVar);
        this.d0 = wx1Var;
        this.c0 = true;
    }

    @Override // xe7
    public final boolean a() {
        wx1 wx1Var = this.d0;
        return wx1Var.X.getVisibility() != 0 || wx1Var.G3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // xe7
    public final void j() {
        this.d0.pd();
    }

    @Override // xe7
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        wx1 wx1Var = this.d0;
        if (wx1Var.getParentActivity() == null || botInlineResult.content == null) {
            return;
        }
        if (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !botInlineResult.type.equals("web_player_video")) {
            wx1Var.Wa(0, botInlineResult.content.url, null, null, false);
            return;
        }
        int[] k1 = qh7.k1(botInlineResult);
        ks1 ks1Var = wx1Var.rb;
        String str = botInlineResult.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = botInlineResult.description;
        String str4 = botInlineResult.content.url;
        l24.E0(wx1Var, null, ks1Var, str2, str3, str4, str4, k1[0], k1[1], -1, wx1Var.d8());
    }

    @Override // xe7
    public final void l(boolean z) {
        String M0;
        wx1 wx1Var = this.d0;
        ju1 ju1Var = wx1Var.e0;
        if (ju1Var != null) {
            ne7 adapter = getAdapter();
            TLRPC.User user = adapter.A0;
            if (user != null) {
                M0 = user.bot_inline_placeholder;
            } else {
                String str = adapter.u0;
                M0 = (str == null || !str.equals("gif")) ? null : uo6.M0(2131745326, null);
            }
            ju1Var.setCaption(M0);
            b02 b02Var = wx1Var.e0.H2;
            if (b02Var != null) {
                if (!z) {
                    b02Var.e = false;
                    return;
                }
                b02Var.e = true;
                b02Var.b = System.currentTimeMillis();
                b02Var.invalidateSelf();
            }
        }
    }

    @Override // xe7
    public final void m() {
        wx1 wx1Var = this.d0;
        if (wx1Var.v5 && ((getAdapter().V == null || wx1Var.w5 || wx1Var.x5) && wx1Var.h != null && getAdapter().V != null)) {
            SharedPreferences g1 = cq7.g1();
            if (!g1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wx1Var.Ma, wx1Var.getParentActivity());
                String M0 = uo6.M0(R.string.AppName, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131745256, null);
                alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                wx1Var.showDialog(efVar);
                g1.edit().putBoolean("secretbot", true).commit();
            }
        }
        wx1Var.pd();
    }

    @Override // xe7
    public final void n(boolean z) {
        if (this.c0 != z) {
            wx1 wx1Var = this.d0;
            cn.T3(wx1Var.w1, !wx1Var.isInPreviewMode() && z, false);
            this.c0 = z;
        }
    }
}
