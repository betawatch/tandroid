// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class js1 extends f87 {
    public boolean c0;
    public final /* synthetic */ yv1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js1(yv1 yv1Var, Context context, long j, long j2, yv1 yv1Var2, wie wieVar) {
        super(context, j, j2, yv1Var2, wieVar);
        this.d0 = yv1Var;
        this.c0 = true;
    }

    @Override // f87
    public final boolean a() {
        yv1 yv1Var = this.d0;
        return yv1Var.X.getVisibility() != 0 || yv1Var.G3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // f87
    public final void j() {
        this.d0.td();
    }

    @Override // f87
    public final void k(frb frbVar) {
        yv1 yv1Var = this.d0;
        if (yv1Var.getParentActivity() == null || frbVar.content == null) {
            return;
        }
        if (!frbVar.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !frbVar.type.equals("web_player_video")) {
            yv1Var.Za(0, frbVar.content.url, null, null, false);
            return;
        }
        int[] l1 = xa7.l1(frbVar);
        vq1 vq1Var = yv1Var.sb;
        String str = frbVar.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = frbVar.description;
        String str4 = frbVar.content.url;
        gz3.E0(yv1Var, null, vq1Var, str2, str3, str4, str4, l1[0], l1[1], -1, yv1Var.g8());
    }

    @Override // f87
    public final void l(boolean z) {
        String M0;
        yv1 yv1Var = this.d0;
        rs1 rs1Var = yv1Var.e0;
        if (rs1Var != null) {
            x77 adapter = getAdapter();
            qzc qzcVar = adapter.A0;
            if (qzcVar != null) {
                M0 = qzcVar.bot_inline_placeholder;
            } else {
                String str = adapter.u0;
                M0 = (str == null || !str.equals("gif")) ? null : ki6.M0(2131745326, null);
            }
            rs1Var.setCaption(M0);
            by1 by1Var = yv1Var.e0.H2;
            if (by1Var != null) {
                if (!z) {
                    by1Var.e = false;
                    return;
                }
                by1Var.e = true;
                by1Var.b = System.currentTimeMillis();
                by1Var.invalidateSelf();
            }
        }
    }

    @Override // f87
    public final void m() {
        yv1 yv1Var = this.d0;
        if (yv1Var.w5 && ((getAdapter().V == null || yv1Var.x5 || yv1Var.y5) && yv1Var.h != null && getAdapter().V != null)) {
            SharedPreferences g1 = gj7.g1();
            if (!g1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var.Na, yv1Var.getParentActivity());
                String M0 = ki6.M0(R.string.AppName, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131745256, null);
                alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                yv1Var.showDialog(zeVar);
                g1.edit().putBoolean("secretbot", true).commit();
            }
        }
        yv1Var.td();
    }

    @Override // f87
    public final void n(boolean z) {
        if (this.c0 != z) {
            yv1 yv1Var = this.d0;
            nm.U3(yv1Var.w1, !yv1Var.isInPreviewMode() && z, false);
            this.c0 = z;
        }
    }
}
