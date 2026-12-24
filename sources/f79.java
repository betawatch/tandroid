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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f79 extends a2b {
    public boolean n2;
    public final /* synthetic */ ProfileActivity o2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f79(ProfileActivity profileActivity, Context context, long j, s1b s1bVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, h8c h8cVar, ko0 ko0Var) {
        super(context, j, s1bVar, i, arrayList, chatFull, userFull, i2, i3, profileActivity2, profileActivity3, 1, h8cVar, ko0Var);
        this.o2 = profileActivity;
    }

    @Override // a2b
    public final void P0(SparseArray sparseArray) {
        ProfileActivity profileActivity = this.o2;
        if (profileActivity.v1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            char c = (a2b.z0(selectedTab) || selectedTab == 8) ? (char) 0 : selectedTab == 9 ? (char) 1 : (char) 65535;
            if (c >= 0) {
                if (c == 0) {
                    profileActivity.X1(size);
                }
                profileActivity.L5[c].c(size, true);
            }
        }
    }

    @Override // a2b
    public final void Q0() {
        FrameLayout frameLayout;
        f79 f79Var;
        ProfileActivity profileActivity = this.o2;
        if (!profileActivity.v1 || (frameLayout = profileActivity.I5[0]) == null || (f79Var = profileActivity.R) == null) {
            return;
        }
        ProfileActivity.M3(frameLayout, 1.0f - f79Var.getBottomButtonStoriesVisibility());
    }

    @Override // a2b
    public final void S1(boolean z) {
        int i;
        int i2;
        super.S1(z);
        ProfileActivity profileActivity = this.o2;
        boolean z2 = profileActivity.w1;
        dza dzaVar = this.O;
        if (z2 && !profileActivity.z1 && this.z0.e(14)) {
            if (!this.n2 && (i2 = profileActivity.x1) > 0 && dzaVar != null) {
                this.n2 = true;
                dzaVar.U = i2;
                dzaVar.e();
            }
            profileActivity.z1 = true;
            l1(14);
            return;
        }
        if (!profileActivity.w1 || !profileActivity.z1 || this.n2 || (i = profileActivity.x1) <= 0 || dzaVar == null) {
            return;
        }
        this.n2 = true;
        dzaVar.U = i;
        dzaVar.e();
    }

    @Override // a2b
    public final boolean U0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.o2.h(chatParticipant, z, false, view);
    }

    @Override // a2b
    public final void W0() {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.o2;
        profileActivity.u4(true);
        f79 f79Var = profileActivity.R;
        boolean z = f79Var != null && f79Var.q0();
        if (profileActivity.I6 != z) {
            profileActivity.I6 = z;
            if (z) {
                profileActivity.H3(false);
                cn.g3(new fj6(profileActivity, (byte) 4));
            }
        }
    }

    @Override // a2b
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

    @Override // a2b
    public final void Y0() {
        this.o2.c0();
    }

    @Override // a2b
    public final void Z0(float f) {
        Q0();
        ProfileActivity profileActivity = this.o2;
        f79 f79Var = profileActivity.R;
        if (f79Var == null || !profileActivity.v1) {
            return;
        }
        if (profileActivity.I5[0] != null) {
            profileActivity.I5[0].setTranslationX(f79Var.b0(8, true));
        }
        if (profileActivity.I5[1] != null) {
            profileActivity.I5[1].setTranslationX(profileActivity.R.b0(9, false));
        }
        profileActivity.X1(profileActivity.a7);
        profileActivity.g4();
    }

    @Override // a2b
    public final int getInitialTab() {
        return 8;
    }

    @Override // a2b
    public final int i1(int i) {
        RectF rectF = ProfileActivity.o7;
        return i;
    }

    @Override // a2b
    public final boolean k0() {
        ProfileActivity profileActivity = this.o2;
        return profileActivity.l1 == profileActivity.getUserConfig().e() && !profileActivity.k1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cn.g3(new aq8(this, (byte) 26));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (pq7.v1(r6).p5() != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // a2b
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
                        frameLayout.animate().translationY(!z2 ? ProfileActivity.p7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(m93.h).setUpdateListener(new bm6(this, (byte) 28)).withEndAction(new ad8((byte) 4, (Object) frameLayout, z2)).start();
                    }
                    z2 = false;
                    frameLayout.setVisibility(0);
                    frameLayout.animate().translationY(!z2 ? ProfileActivity.p7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(m93.h).setUpdateListener(new bm6(this, (byte) 28)).withEndAction(new ad8((byte) 4, (Object) frameLayout, z2)).start();
                }
            }
        }
    }

    @Override // a2b
    public final boolean x0() {
        return this.o2.v1;
    }

    @Override // a2b
    public final boolean y0() {
        return this.o2.v1;
    }
}
