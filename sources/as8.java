// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class as8 extends yga {
    public boolean n2;
    public final /* synthetic */ ProfileActivity o2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as8(ProfileActivity profileActivity, Context context, long j, sga sgaVar, int i, ArrayList arrayList, nlb nlbVar, x8d x8dVar, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, ave aveVar, bn0 bn0Var) {
        super(context, j, sgaVar, i, arrayList, nlbVar, x8dVar, i2, i3, profileActivity2, profileActivity3, 1, aveVar, bn0Var);
        this.o2 = profileActivity;
    }

    @Override // yga
    public final void Q0(SparseArray sparseArray) {
        ProfileActivity profileActivity = this.o2;
        if (profileActivity.v1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            char c = (yga.A0(selectedTab) || selectedTab == 8) ? (char) 0 : selectedTab == 9 ? (char) 1 : (char) 65535;
            if (c >= 0) {
                if (c == 0) {
                    profileActivity.X1(size);
                }
                profileActivity.L5[c].c(size, true);
            }
        }
    }

    @Override // yga
    public final void R0() {
        FrameLayout frameLayout;
        as8 as8Var;
        ProfileActivity profileActivity = this.o2;
        if (!profileActivity.v1 || (frameLayout = profileActivity.I5[0]) == null || (as8Var = profileActivity.R) == null) {
            return;
        }
        ProfileActivity.M3(frameLayout, 1.0f - as8Var.getBottomButtonStoriesVisibility());
    }

    @Override // yga
    public final void T1(boolean z) {
        int i;
        int i2;
        super.T1(z);
        ProfileActivity profileActivity = this.o2;
        boolean z2 = profileActivity.w1;
        cfa cfaVar = this.O;
        if (z2 && !profileActivity.z1 && this.z0.e(14)) {
            if (!this.n2 && (i2 = profileActivity.x1) > 0 && cfaVar != null) {
                this.n2 = true;
                cfaVar.U = i2;
                cfaVar.e();
            }
            profileActivity.z1 = true;
            m1(14);
            return;
        }
        if (!profileActivity.w1 || !profileActivity.z1 || this.n2 || (i = profileActivity.x1) <= 0 || cfaVar == null) {
            return;
        }
        this.n2 = true;
        cfaVar.U = i;
        cfaVar.e();
    }

    @Override // yga
    public final boolean V0(qnb qnbVar, boolean z, View view) {
        return this.o2.n(qnbVar, z, false, view);
    }

    @Override // yga
    public final void X0() {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.o2;
        profileActivity.u4(true);
        as8 as8Var = profileActivity.R;
        boolean z = as8Var != null && as8Var.r0();
        if (profileActivity.I6 != z) {
            profileActivity.I6 = z;
            if (z) {
                profileActivity.H3(false);
                pm.h3(new i76(profileActivity, (byte) 4));
            }
        }
    }

    @Override // yga
    public final void Y0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.o2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        pm.C2(parentActivity, i);
        profileActivity.a.I0();
        profileActivity.c0.setPivotY((profileActivity.b0.getMeasuredHeight() / 2.0f) + profileActivity.b0.getPivotY());
        profileActivity.c0.setPivotX(r0.getMeasuredWidth() / 2.0f);
        pm.Y3(profileActivity.c0, !z, 0.95f, true, true);
        profileActivity.F4(false);
    }

    @Override // yga
    public final void Z0() {
        this.o2.o0();
    }

    @Override // yga
    public final void a1(float f) {
        R0();
        ProfileActivity profileActivity = this.o2;
        as8 as8Var = profileActivity.R;
        if (as8Var == null || !profileActivity.v1) {
            return;
        }
        if (profileActivity.I5[0] != null) {
            profileActivity.I5[0].setTranslationX(as8Var.c0(8, true));
        }
        if (profileActivity.I5[1] != null) {
            profileActivity.I5[1].setTranslationX(profileActivity.R.c0(9, false));
        }
        profileActivity.X1(profileActivity.a7);
        profileActivity.g4();
    }

    @Override // yga
    public final int getInitialTab() {
        return 8;
    }

    @Override // yga
    public final int j1(int i) {
        RectF rectF = ProfileActivity.o7;
        return i;
    }

    @Override // yga
    public final boolean l0() {
        ProfileActivity profileActivity = this.o2;
        return profileActivity.l1 == profileActivity.getUserConfig().e() && !profileActivity.k1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pm.h3(new rb8(this, (byte) 27));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (rd7.w1(r6).p5() != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // yga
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
                        frameLayout.animate().translationY(!z2 ? ProfileActivity.p7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(q33.h).setUpdateListener(new x46(this, (byte) 29)).withEndAction(new hu7((Object) frameLayout, z2, (byte) 5)).start();
                    }
                    z2 = false;
                    frameLayout.setVisibility(0);
                    frameLayout.animate().translationY(!z2 ? ProfileActivity.p7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(q33.h).setUpdateListener(new x46(this, (byte) 29)).withEndAction(new hu7((Object) frameLayout, z2, (byte) 5)).start();
                }
            }
        }
    }

    @Override // yga
    public final boolean y0() {
        return this.o2.v1;
    }

    @Override // yga
    public final boolean z0() {
        return this.o2.v1;
    }
}
