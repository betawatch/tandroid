// default package

import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz8 implements fo4, vd, l18, mz8, rh9, nb4, z6b, jj5, vm7, d59 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ oz8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        RectF rectF = ProfileActivity.g7;
        int i = bhdVar.a.f(519).d;
        ProfileActivity profileActivity = this.b;
        profileActivity.W6 = i;
        FrameLayout frameLayout = profileActivity.z5;
        if (frameLayout != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
            int i2 = profileActivity.W6 + profileActivity.V6;
            if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                marginLayoutParams.bottomMargin = i2;
                profileActivity.z5.setLayoutParams(marginLayoutParams);
            }
        }
        if (profileActivity.O != null) {
            profileActivity.E1();
            mra mraVar = profileActivity.O.L;
            if (mraVar != null) {
                mraVar.setButtonOffset(profileActivity.W6 + profileActivity.V6);
            }
        }
        return bhd.b;
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        RectF rectF = ProfileActivity.g7;
        ProfileActivity profileActivity = this.b;
        y29 y29Var = profileActivity.e;
        if (y29Var.x || y29Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
        String M0 = wi6.M0(2131752012, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131752017, null);
        alertDialog$Builder.j(wi6.M0(2131752055, null), new oz8(profileActivity, (byte) 1));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        profileActivity.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            r1c.X(textView, p0c.k7, null);
        }
        return true;
    }

    @Override // jj5
    public final void h(int i, ArrayList arrayList) {
        TLRPC.ChatParticipants chatParticipants;
        RectF rectF = ProfileActivity.g7;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        ProfileActivity profileActivity = this.b;
        TLRPC.ChatFull chatFull = profileActivity.v2;
        if (chatFull != null && (chatParticipants = chatFull.participants) != null && chatParticipants.participants != null) {
            for (int i2 = 0; i2 < profileActivity.v2.participants.participants.size(); i2++) {
                hashSet.add(Long.valueOf(profileActivity.v2.participants.participants.get(i2).user_id));
            }
        }
        profileActivity.getMessagesController().l(profileActivity.F2, profileActivity, arrayList, i, new dx(arrayList2, (byte) 13), new dx(profileActivity, (byte) 14), new w38((Object) profileActivity, (Object) arrayList2, (Object) hashSet, (byte) 21));
    }

    @Override // vm7
    public final void p(boolean z) {
        RectF rectF = ProfileActivity.g7;
        ProfileActivity profileActivity = this.b;
        profileActivity.J1 = (byte) 0;
        xw7 notificationCenter = profileActivity.getNotificationCenter();
        int i = xw7.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(xw7.L2, Long.valueOf(-profileActivity.F2.id), null, profileActivity.F2, Boolean.valueOf(z));
    }

    @Override // fo4
    public final boolean run() {
        RectF rectF = ProfileActivity.g7;
        ProfileActivity profileActivity = this.b;
        return profileActivity.E2 != null || profileActivity.B2();
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.g7;
                y29 y29Var = profileActivity.e;
                y29Var.w.clear();
                pk7.e1().edit().remove("settingsSearchRecent2").commit();
                y29Var.f();
                break;
            case 2:
                RectF rectF2 = ProfileActivity.g7;
                profileActivity.getClass();
                hqa.k = null;
                hqa.l = null;
                hqa.z();
                profileActivity.getConnectionsManager().switchBackend(true);
                break;
            case 6:
                RectF rectF3 = ProfileActivity.g7;
                o09 o09Var = profileActivity.O;
                if (o09Var != null) {
                    o09Var.J();
                    break;
                }
                break;
            default:
                RectF rectF4 = ProfileActivity.g7;
                profileActivity.getMessagesController().u(profileActivity.e1);
                if (j41.a(profileActivity)) {
                    j41.d(profileActivity, true).j();
                    break;
                }
                break;
        }
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        RectF rectF = ProfileActivity.g7;
        this.b.W3();
    }

    @Override // jj5
    public final void g(TLRPC.User user) {
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
