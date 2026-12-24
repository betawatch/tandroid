// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class du1 extends mf7 {
    public boolean c0;
    public final /* synthetic */ yx1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public du1(yx1 yx1Var, Context context, long j, long j2, yx1 yx1Var2, h8c h8cVar) {
        super(context, j, j2, yx1Var2, h8cVar);
        this.d0 = yx1Var;
        this.c0 = true;
    }

    @Override // mf7
    public final boolean a() {
        yx1 yx1Var = this.d0;
        return yx1Var.X.getVisibility() != 0 || yx1Var.G3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // mf7
    public final void j() {
        this.d0.od();
    }

    @Override // mf7
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        yx1 yx1Var = this.d0;
        if (yx1Var.getParentActivity() == null || botInlineResult.content == null) {
            return;
        }
        if (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !botInlineResult.type.equals("web_player_video")) {
            yx1Var.Va(0, botInlineResult.content.url, null, null, false);
            return;
        }
        int[] k1 = fi7.k1(botInlineResult);
        ms1 ms1Var = yx1Var.rb;
        String str = botInlineResult.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = botInlineResult.description;
        String str4 = botInlineResult.content.url;
        n24.E0(yx1Var, null, ms1Var, str2, str3, str4, str4, k1[0], k1[1], -1, yx1Var.c8());
    }

    @Override // mf7
    public final void l(boolean z) {
        String M0;
        yx1 yx1Var = this.d0;
        lu1 lu1Var = yx1Var.e0;
        if (lu1Var != null) {
            cf7 adapter = getAdapter();
            TLRPC.User user = adapter.A0;
            if (user != null) {
                M0 = user.bot_inline_placeholder;
            } else {
                String str = adapter.u0;
                M0 = (str == null || !str.equals("gif")) ? null : xo6.M0(2131745323, null);
            }
            lu1Var.setCaption(M0);
            d02 d02Var = yx1Var.e0.H2;
            if (d02Var != null) {
                if (!z) {
                    d02Var.e = false;
                    return;
                }
                d02Var.e = true;
                d02Var.b = System.currentTimeMillis();
                d02Var.invalidateSelf();
            }
        }
    }

    @Override // mf7
    public final void m() {
        yx1 yx1Var = this.d0;
        if (yx1Var.v5 && ((getAdapter().V == null || yx1Var.w5 || yx1Var.x5) && yx1Var.h != null && getAdapter().V != null)) {
            SharedPreferences f1 = pq7.f1();
            if (!f1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yx1Var.Ma, yx1Var.getParentActivity());
                String M0 = xo6.M0(R.string.AppName, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131745253, null);
                alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                yx1Var.showDialog(efVar);
                f1.edit().putBoolean("secretbot", true).commit();
            }
        }
        yx1Var.od();
    }

    @Override // mf7
    public final void n(boolean z) {
        if (this.c0 != z) {
            yx1 yx1Var = this.d0;
            cn.T3(yx1Var.w1, !yx1Var.isInPreviewMode() && z, false);
            this.c0 = z;
        }
    }
}
