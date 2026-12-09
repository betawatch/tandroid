// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qs1 extends u77 {
    public boolean W;
    public final /* synthetic */ kw1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs1(kw1 kw1Var, Context context, long j, long j2, kw1 kw1Var2, iwb iwbVar) {
        super(context, j, j2, kw1Var2, iwbVar);
        this.a0 = kw1Var;
        this.W = true;
    }

    @Override // u77
    public final boolean a() {
        kw1 kw1Var = this.a0;
        return kw1Var.T.getVisibility() != 0 || kw1Var.C3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // u77
    public final void j() {
        this.a0.cd();
    }

    @Override // u77
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        kw1 kw1Var = this.a0;
        if (kw1Var.getParentActivity() == null || botInlineResult.content == null) {
            return;
        }
        if (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !botInlineResult.type.equals("web_player_video")) {
            kw1Var.Oa(0, botInlineResult.content.url, null, null, false);
            return;
        }
        int[] h1 = pa7.h1(botInlineResult);
        xq1 xq1Var = kw1Var.ib;
        String str = botInlineResult.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = botInlineResult.description;
        String str4 = botInlineResult.content.url;
        wx3.D0(kw1Var, null, xq1Var, str2, str3, str4, str4, h1[0], h1[1], -1, kw1Var.X7());
    }

    @Override // u77
    public final void l(boolean z) {
        String M0;
        kw1 kw1Var = this.a0;
        ys1 ys1Var = kw1Var.a0;
        if (ys1Var != null) {
            k77 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                M0 = user.bot_inline_placeholder;
            } else {
                String str = adapter.r0;
                M0 = (str == null || !str.equals("gif")) ? null : kh6.M0(2131745428, null);
            }
            ys1Var.setCaption(M0);
            my1 my1Var = kw1Var.a0.E2;
            if (my1Var != null) {
                if (!z) {
                    my1Var.e = false;
                    return;
                }
                my1Var.e = true;
                my1Var.b = System.currentTimeMillis();
                my1Var.invalidateSelf();
            }
        }
    }

    @Override // u77
    public final void m() {
        kw1 kw1Var = this.a0;
        if (kw1Var.r5 && ((getAdapter().S == null || kw1Var.s5 || kw1Var.t5) && kw1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = xi7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kw1Var.Da, kw1Var.getParentActivity());
                String M0 = kh6.M0(R.string.AppName, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131745358, null);
                alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                kw1Var.showDialog(deVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        kw1Var.cd();
    }

    @Override // u77
    public final void n(boolean z) {
        if (this.W != z) {
            kw1 kw1Var = this.a0;
            bm.S3(kw1Var.s1, !kw1Var.isInPreviewMode() && z, false);
            this.W = z;
        }
    }
}
