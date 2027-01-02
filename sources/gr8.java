// default package

import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gr8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ gr8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                if (profileActivity.s.getTag() == null) {
                    profileActivity.u3();
                    break;
                }
                break;
            case 1:
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.finishPreviewFragment();
                break;
            case 2:
                RectF rectF3 = ProfileActivity.o7;
                profileActivity.c4();
                break;
            case 3:
                RectF rectF4 = ProfileActivity.o7;
                x8d x8dVar = profileActivity.z2;
                if (x8dVar != null && x8dVar.wallet_card != null && profileActivity.getParentActivity() != null) {
                    profileActivity.showDialog(new lx8(profileActivity, profileActivity.g0, profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)), profileActivity.z2.wallet_card));
                    break;
                }
                break;
            case 4:
                RectF rectF5 = ProfileActivity.o7;
                profileActivity.P2();
                break;
            case 5:
                RectF rectF6 = ProfileActivity.o7;
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", profileActivity.i1);
                bundle.putLong("user_id", profileActivity.h1);
                profileActivity.presentFragment(new h19(bundle));
                break;
            case 6:
                RectF rectF7 = ProfileActivity.o7;
                profileActivity.f3();
                break;
            case 7:
                RectF rectF8 = ProfileActivity.o7;
                profileActivity.b4();
                break;
            case 8:
                RectF rectF9 = ProfileActivity.o7;
                profileActivity.b4();
                break;
            case 9:
                RectF rectF10 = ProfileActivity.o7;
                if (profileActivity.getParentLayout() != null && profileActivity.getParentLayout().getFragmentStack() != null) {
                    int i = 0;
                    while (i < profileActivity.getParentLayout().getFragmentStack().size()) {
                        e eVar = (e) profileActivity.getParentLayout().getFragmentStack().get(i);
                        if (eVar instanceof dk3) {
                            dk3 dk3Var = (dk3) eVar;
                            aj3 aj3Var = dk3Var.K3;
                            if (aj3Var != null) {
                                e fragment = aj3Var.getFragment();
                                if ((fragment instanceof n6f) && (-((n6f) fragment).a) == profileActivity.a()) {
                                    dk3Var.K3.a();
                                }
                            }
                        } else if (eVar instanceof ku1) {
                            if (((ku1) eVar).a() == profileActivity.a()) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).c0(eVar, false);
                                i--;
                            }
                        } else if (eVar instanceof n6f) {
                            if ((-((n6f) eVar).a) == profileActivity.a()) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).c0(eVar, false);
                                i--;
                            }
                        } else if ((eVar instanceof ProfileActivity) && eVar != profileActivity) {
                            ProfileActivity profileActivity2 = (ProfileActivity) eVar;
                            if (profileActivity2.a() == profileActivity.a() && profileActivity2.t1) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).c0(eVar, false);
                                i--;
                            }
                        }
                        i++;
                    }
                }
                profileActivity.M1 = (byte) 0;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.i1);
                HashSet hashSet = n6f.v1;
                profileActivity.presentFragment(n6f.N0(profileActivity.getMessagesController(), profileActivity.getMessagesStorage(), bundle2));
                break;
            case 10:
                RectF rectF11 = ProfileActivity.o7;
                profileActivity.W2();
                break;
            case 11:
                RectF rectF12 = ProfileActivity.o7;
                profileActivity.a4();
                break;
            default:
                RectF rectF13 = ProfileActivity.o7;
                profileActivity.t3(view);
                break;
        }
    }
}
