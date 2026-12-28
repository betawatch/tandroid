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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class my8 extends uqa {
    public boolean n2;
    public final /* synthetic */ ProfileActivity o2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my8(ProfileActivity profileActivity, Context context, long j, nqa nqaVar, int i, ArrayList arrayList, vub vubVar, rzc rzcVar, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, wie wieVar, kn0 kn0Var) {
        super(context, j, nqaVar, i, arrayList, vubVar, rzcVar, i2, i3, profileActivity2, profileActivity3, 1, wieVar, kn0Var);
        this.o2 = profileActivity;
    }

    @Override // uqa
    public final void Q0(SparseArray sparseArray) {
        ProfileActivity profileActivity = this.o2;
        if (profileActivity.v1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            char c = (uqa.A0(selectedTab) || selectedTab == 8) ? (char) 0 : selectedTab == 9 ? (char) 1 : (char) 65535;
            if (c >= 0) {
                if (c == 0) {
                    profileActivity.X1(size);
                }
                profileActivity.L5[c].c(size, true);
            }
        }
    }

    @Override // uqa
    public final void R0() {
        FrameLayout frameLayout;
        my8 my8Var;
        ProfileActivity profileActivity = this.o2;
        if (!profileActivity.v1 || (frameLayout = profileActivity.I5[0]) == null || (my8Var = profileActivity.R) == null) {
            return;
        }
        ProfileActivity.M3(frameLayout, 1.0f - my8Var.getBottomButtonStoriesVisibility());
    }

    @Override // uqa
    public final void T1(boolean z) {
        int i;
        int i2;
        super.T1(z);
        ProfileActivity profileActivity = this.o2;
        boolean z2 = profileActivity.w1;
        loa loaVar = this.O;
        if (z2 && !profileActivity.z1 && this.z0.e(14)) {
            if (!this.n2 && (i2 = profileActivity.x1) > 0 && loaVar != null) {
                this.n2 = true;
                loaVar.U = i2;
                loaVar.e();
            }
            profileActivity.z1 = true;
            m1(14);
            return;
        }
        if (!profileActivity.w1 || !profileActivity.z1 || this.n2 || (i = profileActivity.x1) <= 0 || loaVar == null) {
            return;
        }
        this.n2 = true;
        loaVar.U = i;
        loaVar.e();
    }

    @Override // uqa
    public final boolean V0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.o2.h(chatParticipant, z, false, view);
    }

    @Override // uqa
    public final void X0() {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.o2;
        profileActivity.u4(true);
        my8 my8Var = profileActivity.R;
        boolean z = my8Var != null && my8Var.r0();
        if (profileActivity.I6 != z) {
            profileActivity.I6 = z;
            if (z) {
                profileActivity.H3(false);
                nm.h3(new vc6(profileActivity, (byte) 4));
            }
        }
    }

    @Override // uqa
    public final void Y0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.o2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        nm.C2(parentActivity, i);
        profileActivity.a.I0();
        profileActivity.c0.setPivotY((profileActivity.b0.getMeasuredHeight() / 2.0f) + profileActivity.b0.getPivotY());
        profileActivity.c0.setPivotX(r0.getMeasuredWidth() / 2.0f);
        nm.Y3(profileActivity.c0, !z, 0.95f, true, true);
        profileActivity.F4(false);
    }

    @Override // uqa
    public final void Z0() {
        this.o2.d0();
    }

    @Override // uqa
    public final void a1(float f) {
        R0();
        ProfileActivity profileActivity = this.o2;
        my8 my8Var = profileActivity.R;
        if (my8Var == null || !profileActivity.v1) {
            return;
        }
        if (profileActivity.I5[0] != null) {
            profileActivity.I5[0].setTranslationX(my8Var.c0(8, true));
        }
        if (profileActivity.I5[1] != null) {
            profileActivity.I5[1].setTranslationX(profileActivity.R.c0(9, false));
        }
        profileActivity.X1(profileActivity.a7);
        profileActivity.g4();
    }

    @Override // uqa
    public final int getInitialTab() {
        return 8;
    }

    @Override // uqa
    public final int j1(int i) {
        RectF rectF = ProfileActivity.o7;
        return i;
    }

    @Override // uqa
    public final boolean l0() {
        ProfileActivity profileActivity = this.o2;
        return profileActivity.l1 == profileActivity.getUserConfig().e() && !profileActivity.k1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nm.h3(new hh8(this, (byte) 29));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (gj7.w1(r6).r5() != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // uqa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s1(boolean z) {
        int i;
        super.s1(z);
        ProfileActivity profileActivity = this.o2;
        if (profileActivity.v1) {
            if (z) {
                y1(null);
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
                        frameLayout.animate().translationY(!z2 ? ProfileActivity.p7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(h63.h).setUpdateListener(new ja6(this, (byte) 29)).withEndAction(new dc8((Object) frameLayout, z2, (byte) 3)).start();
                    }
                    z2 = false;
                    frameLayout.setVisibility(0);
                    frameLayout.animate().translationY(!z2 ? ProfileActivity.p7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(h63.h).setUpdateListener(new ja6(this, (byte) 29)).withEndAction(new dc8((Object) frameLayout, z2, (byte) 3)).start();
                }
            }
        }
    }

    @Override // uqa
    public final boolean y0() {
        return this.o2.v1;
    }

    @Override // uqa
    public final boolean z0() {
        return this.o2.v1;
    }
}
