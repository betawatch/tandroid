// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jr1 extends b37 {
    public boolean c0;
    public final /* synthetic */ ku1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr1(ku1 ku1Var, Context context, long j, long j2, ku1 ku1Var2, ave aveVar) {
        super(context, j, j2, ku1Var2, aveVar);
        this.d0 = ku1Var;
        this.c0 = true;
    }

    @Override // b37
    public final boolean a() {
        ku1 ku1Var = this.d0;
        return ku1Var.X.getVisibility() != 0 || ku1Var.G3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // b37
    public final void j() {
        this.d0.vd();
    }

    @Override // b37
    public final void k(ghb ghbVar) {
        ku1 ku1Var = this.d0;
        if (ku1Var.getParentActivity() == null || ghbVar.content == null) {
            return;
        }
        if (!ghbVar.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !ghbVar.type.equals("web_player_video")) {
            ku1Var.Za(0, ghbVar.content.url, null, null, false);
            return;
        }
        int[] l1 = n57.l1(ghbVar);
        xp1 xp1Var = ku1Var.sb;
        String str = ghbVar.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = ghbVar.description;
        String str4 = ghbVar.content.url;
        ew3.E0(ku1Var, null, xp1Var, str2, str3, str4, str4, l1[0], l1[1], -1, ku1Var.g8());
    }

    @Override // b37
    public final void l(boolean z) {
        String M0;
        ku1 ku1Var = this.d0;
        pr1 pr1Var = ku1Var.e0;
        if (pr1Var != null) {
            u27 adapter = getAdapter();
            w8d w8dVar = adapter.A0;
            if (w8dVar != null) {
                M0 = w8dVar.bot_inline_placeholder;
            } else {
                String str = adapter.u0;
                M0 = (str == null || !str.equals("gif")) ? null : md6.M0(2131745293, null);
            }
            pr1Var.setCaption(M0);
            pw1 pw1Var = ku1Var.e0.H2;
            if (pw1Var != null) {
                if (!z) {
                    pw1Var.e = false;
                    return;
                }
                pw1Var.e = true;
                pw1Var.b = System.currentTimeMillis();
                pw1Var.invalidateSelf();
            }
        }
    }

    @Override // b37
    public final void m() {
        ku1 ku1Var = this.d0;
        if (ku1Var.w5 && ((getAdapter().V == null || ku1Var.x5 || ku1Var.y5) && ku1Var.h != null && getAdapter().V != null)) {
            SharedPreferences g1 = rd7.g1();
            if (!g1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ku1Var.Na, ku1Var.getParentActivity());
                String M0 = md6.M0(R.string.AppName, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.M0(2131745223, null);
                alertDialog$Builder.j(md6.M0(2131747363, null), null);
                ku1Var.showDialog(bfVar);
                g1.edit().putBoolean("secretbot", true).commit();
            }
        }
        ku1Var.vd();
    }

    @Override // b37
    public final void n(boolean z) {
        if (this.c0 != z) {
            ku1 ku1Var = this.d0;
            pm.U3(ku1Var.w1, !ku1Var.isInPreviewMode() && z, false);
            this.c0 = z;
        }
    }
}
