// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g69 extends a1b {
    public boolean n2;
    public final /* synthetic */ ProfileActivity o2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g69(ProfileActivity profileActivity, Context context, long j, s0b s0bVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, z6c z6cVar, jo0 jo0Var) {
        super(context, j, s0bVar, i, arrayList, chatFull, userFull, i2, i3, profileActivity2, profileActivity3, 1, z6cVar, jo0Var);
        this.o2 = profileActivity;
    }

    @Override // a1b
    public final void P0(SparseArray sparseArray) {
        ProfileActivity profileActivity = this.o2;
        if (profileActivity.v1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            char c = (a1b.z0(selectedTab) || selectedTab == 8) ? (char) 0 : selectedTab == 9 ? (char) 1 : (char) 65535;
            if (c >= 0) {
                if (c == 0) {
                    profileActivity.X1(size);
                }
                profileActivity.L5[c].c(size, true);
            }
        }
    }

    @Override // a1b
    public final void Q0() {
        FrameLayout frameLayout;
        g69 g69Var;
        ProfileActivity profileActivity = this.o2;
        if (!profileActivity.v1 || (frameLayout = profileActivity.I5[0]) == null || (g69Var = profileActivity.R) == null) {
            return;
        }
        ProfileActivity.M3(frameLayout, 1.0f - g69Var.getBottomButtonStoriesVisibility());
    }

    @Override // a1b
    public final void S1(boolean z) {
        int i;
        int i2;
        super.S1(z);
        ProfileActivity profileActivity = this.o2;
        boolean z2 = profileActivity.w1;
        dya dyaVar = this.O;
        if (z2 && !profileActivity.z1 && this.z0.e(14)) {
            if (!this.n2 && (i2 = profileActivity.x1) > 0 && dyaVar != null) {
                this.n2 = true;
                dyaVar.U = i2;
                dyaVar.e();
            }
            profileActivity.z1 = true;
            l1(14);
            return;
        }
        if (!profileActivity.w1 || !profileActivity.z1 || this.n2 || (i = profileActivity.x1) <= 0 || dyaVar == null) {
            return;
        }
        this.n2 = true;
        dyaVar.U = i;
        dyaVar.e();
    }

    @Override // a1b
    public final boolean U0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.o2.h(chatParticipant, z, false, view);
    }

    @Override // a1b
    public final void W0() {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.o2;
        profileActivity.u4(true);
        g69 g69Var = profileActivity.R;
        boolean z = g69Var != null && g69Var.q0();
        if (profileActivity.I6 != z) {
            profileActivity.I6 = z;
            if (z) {
                profileActivity.H3(false);
                cn.g3(new dj6(profileActivity, (byte) 4));
            }
        }
    }

    @Override // a1b
    public final void X0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.o2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        cn.C2(parentActivity, i);
        profileActivity.a.I0();
        profileActivity.c0.setPivotY((profileActivity.b0.getMeasuredHeight() / 2.0f) + profileActivity.b0.getPivotY());
        profileActivity.c0.setPivotX(r0.getMeasuredWidth() / 2.0f);
        cn.X3(profileActivity.c0, !z, 0.95f, true, true);
        profileActivity.F4(false);
    }

    @Override // a1b
    public final void Y0() {
        this.o2.c0();
    }

    @Override // a1b
    public final void Z0(float f) {
        Q0();
        ProfileActivity profileActivity = this.o2;
        g69 g69Var = profileActivity.R;
        if (g69Var == null || !profileActivity.v1) {
            return;
        }
        if (profileActivity.I5[0] != null) {
            profileActivity.I5[0].setTranslationX(g69Var.b0(8, true));
        }
        if (profileActivity.I5[1] != null) {
            profileActivity.I5[1].setTranslationX(profileActivity.R.b0(9, false));
        }
        profileActivity.X1(profileActivity.a7);
        profileActivity.g4();
    }

    @Override // a1b
    public final int getInitialTab() {
        return 8;
    }

    @Override // a1b
    public final int i1(int i) {
        RectF rectF = ProfileActivity.o7;
        return i;
    }

    @Override // a1b
    public final boolean k0() {
        ProfileActivity profileActivity = this.o2;
        return profileActivity.l1 == profileActivity.getUserConfig().e() && !profileActivity.k1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cn.g3(new uo8(this, (byte) 28));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (cq7.w1(r6).q5() != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // a1b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r1(boolean z) {
        int i;
        super.r1(z);
        ProfileActivity profileActivity = this.o2;
        if (profileActivity.v1) {
            if (z) {
                x1(null);
            }
            this.C1 = z;
            int selectedTab = getSelectedTab() - 8;
            if (selectedTab >= 0) {
                boolean z2 = true;
                if (selectedTab <= 1) {
                    FrameLayout frameLayout = profileActivity.I5[selectedTab];
                    if (!z) {
                        if (selectedTab == 0) {
                            i = ((e) profileActivity).currentAccount;
                        }
                        frameLayout.setVisibility(0);
                        frameLayout.animate().translationY(!z2 ? ProfileActivity.p7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(k93.h).setUpdateListener(new qg6(this, (byte) 29)).withEndAction(new mj8((byte) 3, (Object) frameLayout, z2)).start();
                    }
                    z2 = false;
                    frameLayout.setVisibility(0);
                    frameLayout.animate().translationY(!z2 ? ProfileActivity.p7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(k93.h).setUpdateListener(new qg6(this, (byte) 29)).withEndAction(new mj8((byte) 3, (Object) frameLayout, z2)).start();
                }
            }
        }
    }

    @Override // a1b
    public final boolean x0() {
        return this.o2.v1;
    }

    @Override // a1b
    public final boolean y0() {
        return this.o2.v1;
    }
}
