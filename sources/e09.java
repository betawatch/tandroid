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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class e09 extends nsa {
    public boolean n2;
    public final /* synthetic */ ProfileActivity o2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e09(ProfileActivity profileActivity, Context context, long j, gsa gsaVar, int i, ArrayList arrayList, dxb dxbVar, l2d l2dVar, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, ule uleVar, kn0 kn0Var) {
        super(context, j, gsaVar, i, arrayList, dxbVar, l2dVar, i2, i3, profileActivity2, profileActivity3, 1, uleVar, kn0Var);
        this.o2 = profileActivity;
    }

    @Override // nsa
    public final void Q0(SparseArray sparseArray) {
        ProfileActivity profileActivity = this.o2;
        if (profileActivity.v1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            char c = (nsa.A0(selectedTab) || selectedTab == 8) ? (char) 0 : selectedTab == 9 ? (char) 1 : (char) 65535;
            if (c >= 0) {
                if (c == 0) {
                    profileActivity.X1(size);
                }
                profileActivity.L5[c].c(size, true);
            }
        }
    }

    @Override // nsa
    public final void R0() {
        FrameLayout frameLayout;
        e09 e09Var;
        ProfileActivity profileActivity = this.o2;
        if (!profileActivity.v1 || (frameLayout = profileActivity.I5[0]) == null || (e09Var = profileActivity.R) == null) {
            return;
        }
        ProfileActivity.M3(frameLayout, 1.0f - e09Var.getBottomButtonStoriesVisibility());
    }

    @Override // nsa
    public final void T1(boolean z) {
        int i;
        int i2;
        super.T1(z);
        ProfileActivity profileActivity = this.o2;
        boolean z2 = profileActivity.w1;
        eqa eqaVar = this.O;
        if (z2 && !profileActivity.z1 && this.z0.e(14)) {
            if (!this.n2 && (i2 = profileActivity.x1) > 0 && eqaVar != null) {
                this.n2 = true;
                eqaVar.U = i2;
                eqaVar.e();
            }
            profileActivity.z1 = true;
            m1(14);
            return;
        }
        if (!profileActivity.w1 || !profileActivity.z1 || this.n2 || (i = profileActivity.x1) <= 0 || eqaVar == null) {
            return;
        }
        this.n2 = true;
        eqaVar.U = i;
        eqaVar.e();
    }

    @Override // nsa
    public final boolean V0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.o2.h(chatParticipant, z, false, view);
    }

    @Override // nsa
    public final void X0() {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.o2;
        profileActivity.u4(true);
        e09 e09Var = profileActivity.R;
        boolean z = e09Var != null && e09Var.r0();
        if (profileActivity.I6 != z) {
            profileActivity.I6 = z;
            if (z) {
                profileActivity.H3(false);
                nm.h3(new zc6(profileActivity, (byte) 4));
            }
        }
    }

    @Override // nsa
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

    @Override // nsa
    public final void Z0() {
        this.o2.d0();
    }

    @Override // nsa
    public final void a1(float f) {
        R0();
        ProfileActivity profileActivity = this.o2;
        e09 e09Var = profileActivity.R;
        if (e09Var == null || !profileActivity.v1) {
            return;
        }
        if (profileActivity.I5[0] != null) {
            profileActivity.I5[0].setTranslationX(e09Var.c0(8, true));
        }
        if (profileActivity.I5[1] != null) {
            profileActivity.I5[1].setTranslationX(profileActivity.R.c0(9, false));
        }
        profileActivity.X1(profileActivity.a7);
        profileActivity.g4();
    }

    @Override // nsa
    public final int getInitialTab() {
        return 8;
    }

    @Override // nsa
    public final int j1(int i) {
        RectF rectF = ProfileActivity.o7;
        return i;
    }

    @Override // nsa
    public final boolean l0() {
        ProfileActivity profileActivity = this.o2;
        return profileActivity.l1 == profileActivity.getUserConfig().e() && !profileActivity.k1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nm.h3(new gz8(this, (byte) 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (mk7.w1(r6).p5() != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // nsa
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
                        frameLayout.animate().translationY(!z2 ? ProfileActivity.p7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(i63.h).setUpdateListener(new na6(this, (byte) 29)).withEndAction(new f18((Object) frameLayout, z2, (byte) 5)).start();
                    }
                    z2 = false;
                    frameLayout.setVisibility(0);
                    frameLayout.animate().translationY(!z2 ? ProfileActivity.p7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(i63.h).setUpdateListener(new na6(this, (byte) 29)).withEndAction(new f18((Object) frameLayout, z2, (byte) 5)).start();
                }
            }
        }
    }

    @Override // nsa
    public final boolean y0() {
        return this.o2.v1;
    }

    @Override // nsa
    public final boolean z0() {
        return this.o2.v1;
    }
}
