// default package

import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class br8 implements wk4, te, vu7, zq8, q79, s84, mta, ke5, yf7, zv8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ br8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        RectF rectF = ProfileActivity.o7;
        this.b.g4();
    }

    @Override // q79
    public final boolean f(int i, View view) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        au8 au8Var = profileActivity.e;
        if (au8Var.x || au8Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
        String M0 = md6.M0(2131751979, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131751984, null);
        alertDialog$Builder.j(md6.M0(2131752022, null), new br8(profileActivity, (byte) 1));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        profileActivity.showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            fwe.X(textView, eve.k7, null);
        }
        return true;
    }

    @Override // ke5
    public final void h(int i, ArrayList arrayList) {
        xnb xnbVar;
        RectF rectF = ProfileActivity.o7;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        ProfileActivity profileActivity = this.b;
        nlb nlbVar = profileActivity.y2;
        if (nlbVar != null && (xnbVar = nlbVar.participants) != null && xnbVar.participants != null) {
            for (int i2 = 0; i2 < profileActivity.y2.participants.participants.size(); i2++) {
                hashSet.add(Long.valueOf(profileActivity.y2.participants.participants.get(i2).user_id));
            }
        }
        profileActivity.getMessagesController().l(profileActivity.I2, profileActivity, arrayList, i, new lx(arrayList2, (byte) 13), new lx(profileActivity, (byte) 14), new uv7((Object) profileActivity, (Object) arrayList2, (Object) hashSet, (byte) 25));
    }

    @Override // yf7
    public final void o(boolean z) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        profileActivity.M1 = (byte) 0;
        jq7 notificationCenter = profileActivity.getNotificationCenter();
        int i = jq7.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(jq7.L2, Long.valueOf(-profileActivity.I2.id), null, profileActivity.I2, Boolean.valueOf(z));
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.o7;
                au8 au8Var = profileActivity.e;
                au8Var.w.clear();
                rd7.g1().edit().remove("settingsSearchRecent2").commit();
                au8Var.f();
                break;
            case 2:
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getClass();
                yda.k = null;
                yda.l = null;
                yda.z();
                profileActivity.getConnectionsManager().switchBackend(true);
                break;
            case 6:
                RectF rectF3 = ProfileActivity.o7;
                as8 as8Var = profileActivity.R;
                if (as8Var != null) {
                    as8Var.J();
                    break;
                }
                break;
            default:
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.getMessagesController().u(profileActivity.h1);
                if (d41.a(profileActivity)) {
                    d41.d(profileActivity, true).j();
                    break;
                }
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        RectF rectF = ProfileActivity.o7;
        int i = mbgVar.a.f(519).d;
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
            cfa cfaVar = profileActivity.R.O;
            if (cfaVar != null) {
                cfaVar.setButtonOffset(profileActivity.e7 + profileActivity.d7);
            }
        }
        return mbg.b;
    }

    @Override // wk4
    public final boolean run() {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        return profileActivity.H2 != null || profileActivity.K2();
    }

    @Override // ke5
    public final void g(w8d w8dVar) {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
