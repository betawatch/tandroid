// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fs1 extends z57 {
    public boolean W;
    public final /* synthetic */ bw1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs1(bw1 bw1Var, Context context, long j, long j2, bw1 bw1Var2, stb stbVar) {
        super(context, j, j2, bw1Var2, stbVar);
        this.a0 = bw1Var;
        this.W = true;
    }

    @Override // z57
    public final boolean a() {
        bw1 bw1Var = this.a0;
        return bw1Var.T.getVisibility() != 0 || bw1Var.C3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // z57
    public final void j() {
        this.a0.ad();
    }

    @Override // z57
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        bw1 bw1Var = this.a0;
        if (bw1Var.getParentActivity() == null || botInlineResult.content == null) {
            return;
        }
        if (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !botInlineResult.type.equals("web_player_video")) {
            bw1Var.Oa(0, botInlineResult.content.url, null, null, false);
            return;
        }
        int[] g1 = t87.g1(botInlineResult);
        mq1 mq1Var = bw1Var.ib;
        String str = botInlineResult.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = botInlineResult.description;
        String str4 = botInlineResult.content.url;
        lx3.D0(bw1Var, null, mq1Var, str2, str3, str4, str4, g1[0], g1[1], -1, bw1Var.X7());
    }

    @Override // z57
    public final void l(boolean z) {
        String M0;
        bw1 bw1Var = this.a0;
        ns1 ns1Var = bw1Var.a0;
        if (ns1Var != null) {
            p57 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                M0 = user.bot_inline_placeholder;
            } else {
                String str = adapter.r0;
                M0 = (str == null || !str.equals("gif")) ? null : pf6.M0(2131745479, null);
            }
            ns1Var.setCaption(M0);
            cy1 cy1Var = bw1Var.a0.E2;
            if (cy1Var != null) {
                if (!z) {
                    cy1Var.e = false;
                    return;
                }
                cy1Var.e = true;
                cy1Var.b = System.currentTimeMillis();
                cy1Var.invalidateSelf();
            }
        }
    }

    @Override // z57
    public final void m() {
        bw1 bw1Var = this.a0;
        if (bw1Var.r5 && ((getAdapter().S == null || bw1Var.s5 || bw1Var.t5) && bw1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = zg7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var.Da, bw1Var.getParentActivity());
                String M0 = pf6.M0(R.string.AppName, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = pf6.M0(2131745409, null);
                alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                bw1Var.showDialog(pdVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        bw1Var.ad();
    }

    @Override // z57
    public final void n(boolean z) {
        if (this.W != z) {
            bw1 bw1Var = this.a0;
            ol.Q3(bw1Var.s1, !bw1Var.isInPreviewMode() && z, false);
            this.W = z;
        }
    }
}
