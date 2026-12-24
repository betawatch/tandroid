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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class o09 extends kua {
    public boolean k2;
    public final /* synthetic */ ProfileActivity l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o09(ProfileActivity profileActivity, Context context, long j, cua cuaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, k0c k0cVar, sm0 sm0Var) {
        super(context, j, cuaVar, i, arrayList, chatFull, userFull, i2, i3, profileActivity2, profileActivity3, 1, k0cVar, sm0Var);
        this.l2 = profileActivity;
    }

    @Override // kua
    public final void P0(SparseArray sparseArray) {
        ProfileActivity profileActivity = this.l2;
        if (profileActivity.s1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            char c = (kua.z0(selectedTab) || selectedTab == 8) ? (char) 0 : selectedTab == 9 ? (char) 1 : (char) 65535;
            if (c >= 0) {
                if (c == 0) {
                    profileActivity.P1(size);
                }
                profileActivity.D5[c].c(size, true);
            }
        }
    }

    @Override // kua
    public final void Q0() {
        FrameLayout frameLayout;
        o09 o09Var;
        ProfileActivity profileActivity = this.l2;
        if (!profileActivity.s1 || (frameLayout = profileActivity.A5[0]) == null || (o09Var = profileActivity.O) == null) {
            return;
        }
        ProfileActivity.C3(frameLayout, 1.0f - o09Var.getBottomButtonStoriesVisibility());
    }

    @Override // kua
    public final void S1(boolean z) {
        int i;
        int i2;
        super.S1(z);
        ProfileActivity profileActivity = this.l2;
        boolean z2 = profileActivity.t1;
        mra mraVar = this.L;
        if (z2 && !profileActivity.w1 && this.w0.e(14)) {
            if (!this.k2 && (i2 = profileActivity.u1) > 0 && mraVar != null) {
                this.k2 = true;
                mraVar.R = i2;
                mraVar.e();
            }
            profileActivity.w1 = true;
            l1(14);
            return;
        }
        if (!profileActivity.t1 || !profileActivity.w1 || this.k2 || (i = profileActivity.u1) <= 0 || mraVar == null) {
            return;
        }
        this.k2 = true;
        mraVar.R = i;
        mraVar.e();
    }

    @Override // kua
    public final boolean U0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.l2.g(chatParticipant, z, false, view);
    }

    @Override // kua
    public final void W0() {
        RectF rectF = ProfileActivity.g7;
        ProfileActivity profileActivity = this.l2;
        profileActivity.k4(true);
        o09 o09Var = profileActivity.O;
        boolean z = o09Var != null && o09Var.q0();
        if (profileActivity.A6 != z) {
            profileActivity.A6 = z;
            if (z) {
                profileActivity.x3(false);
                bm.g3(new ed6(profileActivity, (byte) 4));
            }
        }
    }

    @Override // kua
    public final void X0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.l2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        bm.C2(parentActivity, i);
        profileActivity.a.I0();
        profileActivity.Z.setPivotY((profileActivity.Y.getMeasuredHeight() / 2.0f) + profileActivity.Y.getPivotY());
        profileActivity.Z.setPivotX(r0.getMeasuredWidth() / 2.0f);
        bm.X3(profileActivity.Z, !z, 0.95f, true, true);
        profileActivity.v4(false);
    }

    @Override // kua
    public final void Y0() {
        this.l2.V();
    }

    @Override // kua
    public final void Z0(float f) {
        Q0();
        ProfileActivity profileActivity = this.l2;
        o09 o09Var = profileActivity.O;
        if (o09Var == null || !profileActivity.s1) {
            return;
        }
        if (profileActivity.A5[0] != null) {
            profileActivity.A5[0].setTranslationX(o09Var.b0(8, true));
        }
        if (profileActivity.A5[1] != null) {
            profileActivity.A5[1].setTranslationX(profileActivity.O.b0(9, false));
        }
        profileActivity.P1(profileActivity.S6);
        profileActivity.W3();
    }

    @Override // kua
    public final int getInitialTab() {
        return 8;
    }

    @Override // kua
    public final int i1(int i) {
        RectF rectF = ProfileActivity.g7;
        return i;
    }

    @Override // kua
    public final boolean k0() {
        ProfileActivity profileActivity = this.l2;
        return profileActivity.i1 == profileActivity.getUserConfig().e() && !profileActivity.h1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bm.g3(new zm8(this, (byte) 19));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (pk7.u1(r6).n5() != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // kua
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r1(boolean z) {
        int i;
        super.r1(z);
        ProfileActivity profileActivity = this.l2;
        if (profileActivity.s1) {
            if (z) {
                x1(null);
            }
            this.z1 = z;
            int selectedTab = getSelectedTab() - 8;
            if (selectedTab >= 0) {
                boolean z2 = true;
                if (selectedTab <= 1) {
                    FrameLayout frameLayout = profileActivity.A5[selectedTab];
                    if (!z) {
                        if (selectedTab == 0) {
                            i = ((e) profileActivity).currentAccount;
                        }
                        frameLayout.setVisibility(0);
                        frameLayout.animate().translationY(!z2 ? ProfileActivity.h7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(a73.h).setUpdateListener(new hg6(this, (byte) 26)).withEndAction(new n68((byte) 4, (Object) frameLayout, z2)).start();
                    }
                    z2 = false;
                    frameLayout.setVisibility(0);
                    frameLayout.animate().translationY(!z2 ? ProfileActivity.h7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(a73.h).setUpdateListener(new hg6(this, (byte) 26)).withEndAction(new n68((byte) 4, (Object) frameLayout, z2)).start();
                }
            }
        }
    }

    @Override // kua
    public final boolean x0() {
        return this.l2.s1;
    }

    @Override // kua
    public final boolean y0() {
        return this.l2.s1;
    }
}
