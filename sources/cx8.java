// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx8 implements sn4, vd, gz7, ax8, elc, xe9, ab4, yh5, s3b, dl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ cx8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        o09 o09Var = profileActivity.e;
        if (o09Var.x || o09Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
        String M0 = kh6.M0(2131752014, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131752019, null);
        alertDialog$Builder.j(kh6.M0(2131752057, null), new cx8(profileActivity, (byte) 1));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        profileActivity.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            lxb.X(textView, nwb.q7, null);
        }
        return true;
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        RectF rectF = ProfileActivity.s7;
        int i = sbdVar.a.f(519).d;
        ProfileActivity profileActivity = this.b;
        profileActivity.i7 = i;
        FrameLayout frameLayout = profileActivity.y5;
        if (frameLayout != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
            int i2 = profileActivity.i7 + profileActivity.h7;
            if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                marginLayoutParams.bottomMargin = i2;
                profileActivity.y5.setLayoutParams(marginLayoutParams);
            }
        }
        if (profileActivity.O != null) {
            profileActivity.E1();
            goa goaVar = profileActivity.O.b0;
            if (goaVar != null) {
                goaVar.setButtonOffset(profileActivity.i7 + profileActivity.h7);
            }
        }
        return sbd.b;
    }

    @Override // dl7
    public final void g(boolean z) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        profileActivity.J1 = (byte) 0;
        dv7 notificationCenter = profileActivity.getNotificationCenter();
        int i = dv7.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(dv7.L2, Long.valueOf(-profileActivity.F2.id), null, profileActivity.F2, Boolean.valueOf(z));
    }

    @Override // yh5
    public final void h(int i, ArrayList arrayList) {
        TLRPC.ChatParticipants chatParticipants;
        RectF rectF = ProfileActivity.s7;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        ProfileActivity profileActivity = this.b;
        TLRPC.ChatFull chatFull = profileActivity.v2;
        if (chatFull != null && (chatParticipants = chatFull.participants) != null && chatParticipants.participants != null) {
            for (int i2 = 0; i2 < profileActivity.v2.participants.participants.size(); i2++) {
                hashSet.add(Long.valueOf(profileActivity.v2.participants.participants.get(i2).user_id));
            }
        }
        profileActivity.getMessagesController().l(profileActivity.F2, profileActivity, arrayList, i, new dx(arrayList2, (byte) 13), new dx(profileActivity, (byte) 14), new wd8((Object) profileActivity, (Object) arrayList2, (Object) hashSet, (byte) 11));
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        profileActivity.W1((Canvas) obj, profileActivity.a, (RectF) obj2, ((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue());
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.s7;
                o09 o09Var = profileActivity.e;
                o09Var.w.clear();
                xi7.e1().edit().remove("settingsSearchRecent2").commit();
                o09Var.f();
                break;
            case 2:
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getClass();
                bna.k = null;
                bna.l = null;
                bna.x();
                profileActivity.getConnectionsManager().switchBackend(true);
                break;
            case 7:
                RectF rectF3 = ProfileActivity.s7;
                by8 by8Var = profileActivity.O;
                if (by8Var != null) {
                    by8Var.J();
                    break;
                }
                break;
            default:
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.getMessagesController().u(profileActivity.e1);
                if (m41.a(profileActivity)) {
                    m41.d(profileActivity, true).j();
                    break;
                }
                break;
        }
    }

    @Override // sn4
    public final boolean run() {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        return profileActivity.E2 != null || profileActivity.A2();
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        RectF rectF = ProfileActivity.s7;
        this.b.T3();
    }

    @Override // yh5
    public final void f(TLRPC.User user) {
    }

    @Override // ab4
    public final void D(float f, int i) {
    }
}
