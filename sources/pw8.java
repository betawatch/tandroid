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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pw8 extends toa {
    public boolean x2;
    public final /* synthetic */ ProfileActivity y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw8(ProfileActivity profileActivity, Context context, long j, loa loaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, rtb rtbVar, im0 im0Var) {
        super(context, j, loaVar, i, arrayList, chatFull, userFull, i2, i3, profileActivity2, profileActivity3, 1, rtbVar, im0Var);
        this.y2 = profileActivity;
    }

    @Override // toa
    public final void J0(SparseArray sparseArray) {
        ProfileActivity profileActivity = this.y2;
        if (profileActivity.s1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            char c = (toa.t0(selectedTab) || selectedTab == 8) ? (char) 0 : selectedTab == 9 ? (char) 1 : (char) 65535;
            if (c >= 0) {
                if (c == 0) {
                    profileActivity.K1(size);
                }
                profileActivity.C5[c].c(size, true);
            }
        }
    }

    @Override // toa
    public final void K0() {
        FrameLayout frameLayout;
        pw8 pw8Var;
        ProfileActivity profileActivity = this.y2;
        if (!profileActivity.s1 || (frameLayout = profileActivity.z5[0]) == null || (pw8Var = profileActivity.O) == null) {
            return;
        }
        ProfileActivity.p3(frameLayout, 1.0f - pw8Var.getBottomButtonStoriesVisibility());
    }

    @Override // toa
    public final void N1(boolean z) {
        int i;
        int i2;
        super.N1(z);
        ProfileActivity profileActivity = this.y2;
        boolean z2 = profileActivity.t1;
        qla qlaVar = this.b0;
        if (z2 && !profileActivity.w1 && this.L0.d(14)) {
            if (!this.x2 && (i2 = profileActivity.u1) > 0 && qlaVar != null) {
                this.x2 = true;
                qlaVar.Q = i2;
                qlaVar.e();
            }
            profileActivity.w1 = true;
            f1(14);
            return;
        }
        if (!profileActivity.t1 || !profileActivity.w1 || this.x2 || (i = profileActivity.u1) <= 0 || qlaVar == null) {
            return;
        }
        this.x2 = true;
        qlaVar.Q = i;
        qlaVar.e();
    }

    @Override // toa
    public final boolean O0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.y2.g(chatParticipant, z, false, view);
    }

    @Override // toa
    public final void Q0() {
        RectF rectF = ProfileActivity.Z6;
        this.y2.X3(true);
    }

    @Override // toa
    public final void R0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.y2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        ol.z2(parentActivity, i);
        profileActivity.a.G0();
        profileActivity.Z.setPivotY((profileActivity.Y.getMeasuredHeight() / 2.0f) + profileActivity.Y.getPivotY());
        profileActivity.Z.setPivotX(r0.getMeasuredWidth() / 2.0f);
        ol.U3(profileActivity.Z, !z, 0.95f, true, true);
        profileActivity.i4(false);
    }

    @Override // toa
    public final void S0() {
        this.y2.W();
    }

    @Override // toa
    public final void T0(float f) {
        K0();
        ProfileActivity profileActivity = this.y2;
        pw8 pw8Var = profileActivity.O;
        if (pw8Var == null || !profileActivity.s1) {
            return;
        }
        if (profileActivity.z5[0] != null) {
            profileActivity.z5[0].setTranslationX(pw8Var.a0(8, true));
        }
        if (profileActivity.z5[1] != null) {
            profileActivity.z5[1].setTranslationX(profileActivity.O.a0(9, false));
        }
        profileActivity.K1(profileActivity.L6);
        profileActivity.J3();
    }

    @Override // toa
    public final int c1(int i) {
        RectF rectF = ProfileActivity.Z6;
        return i;
    }

    @Override // toa
    public final int getInitialTab() {
        return 8;
    }

    @Override // toa
    public final boolean h0() {
        ProfileActivity profileActivity = this.y2;
        return profileActivity.i1 == profileActivity.getUserConfig().e() && !profileActivity.h1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (yg7.s1(r6).j5() != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // toa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l1(boolean z) {
        int i;
        super.l1(z);
        ProfileActivity profileActivity = this.y2;
        if (profileActivity.s1) {
            if (z) {
                r1(null);
            }
            this.P1 = z;
            int selectedTab = getSelectedTab() - 8;
            if (selectedTab >= 0) {
                boolean z2 = true;
                if (selectedTab <= 1) {
                    FrameLayout frameLayout = profileActivity.z5[selectedTab];
                    if (!z) {
                        if (selectedTab == 0) {
                            i = ((e) profileActivity).currentAccount;
                        }
                        frameLayout.setVisibility(0);
                        frameLayout.animate().translationY(!z2 ? ProfileActivity.a7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(j63.h).setUpdateListener(new lt7(this, (byte) 20)).withEndAction(new q88((byte) 3, (Object) frameLayout, z2)).start();
                    }
                    z2 = false;
                    frameLayout.setVisibility(0);
                    frameLayout.animate().translationY(!z2 ? ProfileActivity.a7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(j63.h).setUpdateListener(new lt7(this, (byte) 20)).withEndAction(new q88((byte) 3, (Object) frameLayout, z2)).start();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ol.d3(new qj8(this, (byte) 13));
    }

    @Override // toa
    public final boolean r0() {
        return this.y2.s1;
    }

    @Override // toa
    public final boolean s0() {
        return this.y2.s1;
    }
}
