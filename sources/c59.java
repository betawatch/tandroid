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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c59 implements ys4, ve, v68, a59, fn9, zf4, sdb, no5, ds7, ra9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ c59(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        RectF rectF = ProfileActivity.o7;
        int i = h8fVar.a.f(519).d;
        ProfileActivity profileActivity = this.b;
        profileActivity.e7 = i;
        FrameLayout frameLayout = profileActivity.H5;
        if (frameLayout != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
            int i2 = profileActivity.e7 + profileActivity.d7;
            if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                marginLayoutParams.bottomMargin = i2;
                profileActivity.H5.setLayoutParams(marginLayoutParams);
            }
        }
        if (profileActivity.R != null) {
            profileActivity.M1();
            vxa vxaVar = profileActivity.R.O;
            if (vxaVar != null) {
                vxaVar.setButtonOffset(profileActivity.e7 + profileActivity.d7);
            }
        }
        return h8f.b;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        RectF rectF = ProfileActivity.o7;
        this.b.g4();
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        n89 n89Var = profileActivity.e;
        if (n89Var.x || n89Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
        String M0 = oo6.M0(2131751979, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131751984, null);
        alertDialog$Builder.j(oo6.M0(2131752022, null), new c59(profileActivity, (byte) 1));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        profileActivity.showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            hrd.X(textView, fqd.k7, null);
        }
        return true;
    }

    @Override // no5
    public final void h(int i, ArrayList arrayList) {
        TLRPC.ChatParticipants chatParticipants;
        RectF rectF = ProfileActivity.o7;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        ProfileActivity profileActivity = this.b;
        TLRPC.ChatFull chatFull = profileActivity.y2;
        if (chatFull != null && (chatParticipants = chatFull.participants) != null && chatParticipants.participants != null) {
            for (int i2 = 0; i2 < profileActivity.y2.participants.participants.size(); i2++) {
                hashSet.add(Long.valueOf(profileActivity.y2.participants.participants.get(i2).user_id));
            }
        }
        profileActivity.getMessagesController().l(profileActivity.I2, profileActivity, arrayList, i, new ey(arrayList2, (byte) 13), new ey(profileActivity, (byte) 14), new h98((Object) profileActivity, (Object) arrayList2, (Object) hashSet, (byte) 22));
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.o7;
                n89 n89Var = profileActivity.e;
                n89Var.w.clear();
                wp7.g1().edit().remove("settingsSearchRecent2").commit();
                n89Var.f();
                break;
            case 2:
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getClass();
                pwa.k = null;
                pwa.l = null;
                pwa.z();
                profileActivity.getConnectionsManager().switchBackend(true);
                break;
            case 6:
                RectF rectF3 = ProfileActivity.o7;
                b69 b69Var = profileActivity.R;
                if (b69Var != null) {
                    b69Var.J();
                    break;
                }
                break;
            default:
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.getMessagesController().u(profileActivity.h1);
                if (w51.a(profileActivity)) {
                    w51.d(profileActivity, true).j();
                    break;
                }
                break;
        }
    }

    @Override // ds7
    public final void p(boolean z) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        profileActivity.M1 = (byte) 0;
        q28 notificationCenter = profileActivity.getNotificationCenter();
        int i = q28.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(q28.L2, Long.valueOf(-profileActivity.I2.id), null, profileActivity.I2, Boolean.valueOf(z));
    }

    @Override // ys4
    public final boolean run() {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        return profileActivity.H2 != null || profileActivity.K2();
    }

    @Override // no5
    public final void g(TLRPC.User user) {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
