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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b69 extends t0b {
    public boolean n2;
    public final /* synthetic */ ProfileActivity o2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b69(ProfileActivity profileActivity, Context context, long j, l0b l0bVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, bqd bqdVar, go0 go0Var) {
        super(context, j, l0bVar, i, arrayList, chatFull, userFull, i2, i3, profileActivity2, profileActivity3, 1, bqdVar, go0Var);
        this.o2 = profileActivity;
    }

    @Override // t0b
    public final void P0(SparseArray sparseArray) {
        ProfileActivity profileActivity = this.o2;
        if (profileActivity.v1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            char c = (t0b.z0(selectedTab) || selectedTab == 8) ? (char) 0 : selectedTab == 9 ? (char) 1 : (char) 65535;
            if (c >= 0) {
                if (c == 0) {
                    profileActivity.X1(size);
                }
                profileActivity.L5[c].c(size, true);
            }
        }
    }

    @Override // t0b
    public final void Q0() {
        FrameLayout frameLayout;
        b69 b69Var;
        ProfileActivity profileActivity = this.o2;
        if (!profileActivity.v1 || (frameLayout = profileActivity.I5[0]) == null || (b69Var = profileActivity.R) == null) {
            return;
        }
        ProfileActivity.M3(frameLayout, 1.0f - b69Var.getBottomButtonStoriesVisibility());
    }

    @Override // t0b
    public final void S1(boolean z) {
        int i;
        int i2;
        super.S1(z);
        ProfileActivity profileActivity = this.o2;
        boolean z2 = profileActivity.w1;
        vxa vxaVar = this.O;
        if (z2 && !profileActivity.z1 && this.z0.e(14)) {
            if (!this.n2 && (i2 = profileActivity.x1) > 0 && vxaVar != null) {
                this.n2 = true;
                vxaVar.U = i2;
                vxaVar.e();
            }
            profileActivity.z1 = true;
            l1(14);
            return;
        }
        if (!profileActivity.w1 || !profileActivity.z1 || this.n2 || (i = profileActivity.x1) <= 0 || vxaVar == null) {
            return;
        }
        this.n2 = true;
        vxaVar.U = i;
        vxaVar.e();
    }

    @Override // t0b
    public final boolean U0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.o2.h(chatParticipant, z, false, view);
    }

    @Override // t0b
    public final void W0() {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.o2;
        profileActivity.u4(true);
        b69 b69Var = profileActivity.R;
        boolean z = b69Var != null && b69Var.q0();
        if (profileActivity.I6 != z) {
            profileActivity.I6 = z;
            if (z) {
                profileActivity.H3(false);
                an.h3(new xi6(profileActivity, (byte) 4));
            }
        }
    }

    @Override // t0b
    public final void X0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.o2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        an.C2(parentActivity, i);
        profileActivity.a.I0();
        profileActivity.c0.setPivotY((profileActivity.b0.getMeasuredHeight() / 2.0f) + profileActivity.b0.getPivotY());
        profileActivity.c0.setPivotX(r0.getMeasuredWidth() / 2.0f);
        an.Y3(profileActivity.c0, !z, 0.95f, true, true);
        profileActivity.F4(false);
    }

    @Override // t0b
    public final void Y0() {
        this.o2.c0();
    }

    @Override // t0b
    public final void Z0(float f) {
        Q0();
        ProfileActivity profileActivity = this.o2;
        b69 b69Var = profileActivity.R;
        if (b69Var == null || !profileActivity.v1) {
            return;
        }
        if (profileActivity.I5[0] != null) {
            profileActivity.I5[0].setTranslationX(b69Var.b0(8, true));
        }
        if (profileActivity.I5[1] != null) {
            profileActivity.I5[1].setTranslationX(profileActivity.R.b0(9, false));
        }
        profileActivity.X1(profileActivity.a7);
        profileActivity.g4();
    }

    @Override // t0b
    public final int getInitialTab() {
        return 8;
    }

    @Override // t0b
    public final int i1(int i) {
        RectF rectF = ProfileActivity.o7;
        return i;
    }

    @Override // t0b
    public final boolean k0() {
        ProfileActivity profileActivity = this.o2;
        return profileActivity.l1 == profileActivity.getUserConfig().e() && !profileActivity.k1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        an.h3(new vo8(this, (byte) 26));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (wp7.w1(r6).r5() != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // t0b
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
                        frameLayout.animate().translationY(!z2 ? ProfileActivity.p7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(c93.h).setUpdateListener(new jg6(this, (byte) 29)).withEndAction(new hj8((byte) 3, (Object) frameLayout, z2)).start();
                    }
                    z2 = false;
                    frameLayout.setVisibility(0);
                    frameLayout.animate().translationY(!z2 ? ProfileActivity.p7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(c93.h).setUpdateListener(new jg6(this, (byte) 29)).withEndAction(new hj8((byte) 3, (Object) frameLayout, z2)).start();
                }
            }
        }
    }

    @Override // t0b
    public final boolean x0() {
        return this.o2.v1;
    }

    @Override // t0b
    public final boolean y0() {
        return this.o2.v1;
    }
}
