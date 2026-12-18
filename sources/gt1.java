// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gt1 extends zd7 {
    public boolean c0;
    public final /* synthetic */ zw1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt1(zw1 zw1Var, Context context, long j, long j2, zw1 zw1Var2, f6c f6cVar) {
        super(context, j, j2, zw1Var2, f6cVar);
        this.d0 = zw1Var;
        this.c0 = true;
    }

    @Override // zd7
    public final boolean a() {
        zw1 zw1Var = this.d0;
        return zw1Var.W.getVisibility() != 0 || zw1Var.F3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // zd7
    public final void j() {
        this.d0.id();
    }

    @Override // zd7
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        zw1 zw1Var = this.d0;
        if (zw1Var.getParentActivity() == null || botInlineResult.content == null) {
            return;
        }
        if (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !botInlineResult.type.equals("web_player_video")) {
            zw1Var.Sa(0, botInlineResult.content.url, null, null, false);
            return;
        }
        int[] h1 = ug7.h1(botInlineResult);
        pr1 pr1Var = zw1Var.pb;
        String str = botInlineResult.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = botInlineResult.description;
        String str4 = botInlineResult.content.url;
        f14.D0(zw1Var, null, pr1Var, str2, str3, str4, str4, h1[0], h1[1], -1, zw1Var.b8());
    }

    @Override // zd7
    public final void l(boolean z) {
        String M0;
        zw1 zw1Var = this.d0;
        ot1 ot1Var = zw1Var.d0;
        if (ot1Var != null) {
            pd7 adapter = getAdapter();
            TLRPC.User user = adapter.A0;
            if (user != null) {
                M0 = user.bot_inline_placeholder;
            } else {
                String str = adapter.u0;
                M0 = (str == null || !str.equals("gif")) ? null : on6.M0(2131745368, null);
            }
            ot1Var.setCaption(M0);
            fz1 fz1Var = zw1Var.d0.H2;
            if (fz1Var != null) {
                if (!z) {
                    fz1Var.e = false;
                    return;
                }
                fz1Var.e = true;
                fz1Var.b = System.currentTimeMillis();
                fz1Var.invalidateSelf();
            }
        }
    }

    @Override // zd7
    public final void m() {
        zw1 zw1Var = this.d0;
        if (zw1Var.u5 && ((getAdapter().V == null || zw1Var.v5 || zw1Var.w5) && zw1Var.h != null && getAdapter().V != null)) {
            SharedPreferences e1 = ep7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw1Var.Ka, zw1Var.getParentActivity());
                String M0 = on6.M0(R.string.AppName, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131745298, null);
                alertDialog$Builder.j(on6.M0(2131747437, null), null);
                zw1Var.showDialog(eeVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        zw1Var.id();
    }

    @Override // zd7
    public final void n(boolean z) {
        if (this.c0 != z) {
            zw1 zw1Var = this.d0;
            cm.S3(zw1Var.v1, !zw1Var.isInPreviewMode() && z, false);
            this.c0 = z;
        }
    }
}
