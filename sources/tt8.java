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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt8 implements jm4, ed, uv7, rt8, jb9, z94, h0b, mf5, ni7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ tt8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // jb9
    public final boolean c(int i, View view) {
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.b;
        xw8 xw8Var = profileActivity.e;
        if (xw8Var.x || xw8Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
        String M0 = ve6.M0(2131752013, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131752018, null);
        alertDialog$Builder.j(ve6.M0(2131752056, null), new tt8(profileActivity, (byte) 1));
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        profileActivity.showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            aub.X(textView, ctb.q7, null);
        }
        return true;
    }

    @Override // mf5
    public final void g(int i, ArrayList arrayList) {
        TLRPC.ChatParticipants chatParticipants;
        RectF rectF = ProfileActivity.Z6;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        ProfileActivity profileActivity = this.b;
        TLRPC.ChatFull chatFull = profileActivity.v2;
        if (chatFull != null && (chatParticipants = chatFull.participants) != null && chatParticipants.participants != null) {
            for (int i2 = 0; i2 < profileActivity.v2.participants.participants.size(); i2++) {
                hashSet.add(Long.valueOf(profileActivity.v2.participants.participants.get(i2).user_id));
            }
        }
        profileActivity.getMessagesController().l(profileActivity.F2, profileActivity, arrayList, i, new fw(arrayList2, (byte) 13), new fw(profileActivity, (byte) 14), new pa8((Object) profileActivity, (Object) arrayList2, (Object) hashSet, (byte) 12));
    }

    @Override // ni7
    public final void i(boolean z) {
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.b;
        profileActivity.J1 = (byte) 0;
        nr7 notificationCenter = profileActivity.getNotificationCenter();
        int i = nr7.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(nr7.J2, Long.valueOf(-profileActivity.F2.id), null, profileActivity.F2, Boolean.valueOf(z));
    }

    @Override // uv7
    public final e8d q0(View view, e8d e8dVar) {
        RectF rectF = ProfileActivity.Z6;
        int i = e8dVar.a.f(519).d;
        ProfileActivity profileActivity = this.b;
        profileActivity.P6 = i;
        FrameLayout frameLayout = profileActivity.y5;
        if (frameLayout != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
            int i2 = profileActivity.P6 + profileActivity.O6;
            if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                marginLayoutParams.bottomMargin = i2;
                profileActivity.y5.setLayoutParams(marginLayoutParams);
            }
        }
        if (profileActivity.O != null) {
            profileActivity.y1();
            bla blaVar = profileActivity.O.b0;
            if (blaVar != null) {
                blaVar.setButtonOffset(profileActivity.P6 + profileActivity.O6);
            }
        }
        return e8d.b;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.Z6;
                xw8 xw8Var = profileActivity.e;
                xw8Var.w.clear();
                fg7.e1().edit().remove("settingsSearchRecent2").commit();
                xw8Var.f();
                break;
            case 2:
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.getClass();
                vja.k = null;
                vja.l = null;
                vja.x();
                profileActivity.getConnectionsManager().switchBackend(true);
                break;
            default:
                RectF rectF3 = ProfileActivity.Z6;
                profileActivity.getMessagesController().u(profileActivity.e1);
                if (p31.a(profileActivity)) {
                    p31.d(profileActivity, true).j();
                    break;
                }
                break;
        }
    }

    @Override // jm4
    public final boolean run() {
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.b;
        return profileActivity.E2 != null || profileActivity.p2();
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        RectF rectF = ProfileActivity.Z6;
        this.b.I3();
    }

    @Override // mf5
    public final void f(TLRPC.User user) {
    }

    @Override // z94
    public final void D(float f, int i) {
    }
}
