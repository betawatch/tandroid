// default package

import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class i76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ i76(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qt8 qt8Var;
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                as8 as8Var = profileActivity.R;
                if (as8Var != null) {
                    as8Var.m1(14);
                    profileActivity.H3(false);
                    break;
                }
                break;
            case 1:
                as8 as8Var2 = profileActivity.R;
                if (as8Var2 != null) {
                    as8Var2.m1(14);
                    profileActivity.H3(false);
                    break;
                }
                break;
            case 2:
                pm.i3(new i76(profileActivity, b3), 200L);
                break;
            case 3:
                pm.i3(new i76(profileActivity, b2), 200L);
                break;
            case 4:
                RectF rectF = ProfileActivity.o7;
                profileActivity.H3(true);
                break;
            case 5:
                RectF rectF2 = ProfileActivity.o7;
                x8d x8dVar = profileActivity.z2;
                if (x8dVar != null) {
                    pm.g(n57.i0(x8dVar.note, false));
                    d41.b0(profileActivity).i(md6.M0(2131743545, null)).j();
                    break;
                }
                break;
            case 6:
                RectF rectF3 = ProfileActivity.o7;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", profileActivity.h1);
                bundle.putBoolean("focus_notes", true);
                profileActivity.presentFragment(new pt2(bundle, profileActivity.D0));
                break;
            case 7:
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.presentFragment(ku1.ra(profileActivity.h1));
                break;
            case 8:
                RectF rectF5 = ProfileActivity.o7;
                profileActivity.A3(false);
                break;
            case 9:
                RectF rectF6 = ProfileActivity.o7;
                profileActivity.presentFragment(new UserInfoActivity());
                break;
            case 10:
                RectF rectF7 = ProfileActivity.o7;
                profileActivity.A3(true);
                break;
            case 11:
                RectF rectF8 = ProfileActivity.o7;
                profileActivity.presentFragment(new hx7());
                break;
            case 12:
                RectF rectF9 = ProfileActivity.o7;
                profileActivity.presentFragment(new pe6());
                break;
            case 13:
                RectF rectF10 = ProfileActivity.o7;
                profileActivity.presentFragment(new sf1(null));
                break;
            case 14:
                RectF rectF11 = ProfileActivity.o7;
                profileActivity.presentFragment(new UserInfoActivity());
                break;
            case 15:
                RectF rectF12 = ProfileActivity.o7;
                profileActivity.presentFragment(new x8(3));
                break;
            case 16:
                RectF rectF13 = ProfileActivity.o7;
                th0 th0Var = new th0();
                th0Var.a = true;
                profileActivity.showAsSheet(new PrivacyControlActivity(11, false), th0Var);
                break;
            case 17:
                RectF rectF14 = ProfileActivity.o7;
                profileActivity.k3(true);
                if (profileActivity.n2.isRunning()) {
                    profileActivity.n2.cancel();
                }
                profileActivity.L3(1.0f);
                break;
            case 18:
                RectF rectF15 = ProfileActivity.o7;
                profileActivity.N5.setVisibility(8);
                break;
            case 19:
                RectF rectF16 = ProfileActivity.o7;
                profileActivity.w4(false, false);
                break;
            case 20:
                RectF rectF17 = ProfileActivity.o7;
                profileActivity.a2();
                break;
            case 21:
                RectF rectF18 = ProfileActivity.o7;
                as8 as8Var3 = profileActivity.R;
                if (as8Var3 != null) {
                    as8Var3.T1(true);
                    profileActivity.R.H1();
                    break;
                }
                break;
            case 22:
                RectF rectF19 = ProfileActivity.o7;
                if (!profileActivity.a.g0() && (qt8Var = profileActivity.d) != null) {
                    qt8Var.f();
                    break;
                }
                break;
            case 23:
                RectF rectF20 = ProfileActivity.o7;
                rd7 messagesController = profileActivity.getMessagesController();
                long a = profileActivity.a();
                messagesController.getClass();
                wne wneVar = new wne();
                wneVar.id.add(messagesController.s1(a));
                ConnectionsManager.getInstance(messagesController.currentAccount).sendRequest(wneVar, new w77(messagesController, (byte) 6));
                break;
            case 24:
                RectF rectF21 = ProfileActivity.o7;
                profileActivity.M1();
                break;
            case 25:
                RectF rectF22 = ProfileActivity.o7;
                profileActivity.w4(false, false);
                break;
            case 26:
                RectF rectF23 = ProfileActivity.o7;
                profileActivity.c3();
                break;
            case 27:
                RectF rectF24 = ProfileActivity.o7;
                profileActivity.getSendMessagesHelper().q0(s6a.f("/start", profileActivity.h1, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
            default:
                RectF rectF25 = ProfileActivity.o7;
                profileActivity.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.i1);
                bundle2.putLong("user_id", profileActivity.h1);
                profileActivity.presentFragment(new h19(bundle2));
                break;
        }
    }
}
