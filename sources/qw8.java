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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class qw8 extends uoa {
    public final /* synthetic */ ProfileActivity A2;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw8(ProfileActivity profileActivity, Context context, long j, moa moaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, stb stbVar, jm0 jm0Var) {
        super(context, j, moaVar, i, arrayList, chatFull, userFull, i2, i3, profileActivity2, profileActivity3, 1, stbVar, jm0Var);
        this.A2 = profileActivity;
    }

    @Override // uoa
    public final void N0(SparseArray sparseArray) {
        ProfileActivity profileActivity = this.A2;
        if (profileActivity.s1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            char c = (uoa.x0(selectedTab) || selectedTab == 8) ? (char) 0 : selectedTab == 9 ? (char) 1 : (char) 65535;
            if (c >= 0) {
                if (c == 0) {
                    profileActivity.K1(size);
                }
                profileActivity.C5[c].c(size, true);
            }
        }
    }

    @Override // uoa
    public final void O0() {
        FrameLayout frameLayout;
        qw8 qw8Var;
        ProfileActivity profileActivity = this.A2;
        if (!profileActivity.s1 || (frameLayout = profileActivity.z5[0]) == null || (qw8Var = profileActivity.O) == null) {
            return;
        }
        ProfileActivity.p3(frameLayout, 1.0f - qw8Var.getBottomButtonStoriesVisibility());
    }

    @Override // uoa
    public final boolean S0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.A2.g(chatParticipant, z, false, view);
    }

    @Override // uoa
    public final void S1(boolean z) {
        int i;
        int i2;
        super.S1(z);
        ProfileActivity profileActivity = this.A2;
        boolean z2 = profileActivity.t1;
        sla slaVar = this.b0;
        if (z2 && !profileActivity.w1 && this.L0.d(14)) {
            if (!this.z2 && (i2 = profileActivity.u1) > 0 && slaVar != null) {
                this.z2 = true;
                slaVar.Q = i2;
                slaVar.e();
            }
            profileActivity.w1 = true;
            j1(14);
            return;
        }
        if (!profileActivity.t1 || !profileActivity.w1 || this.z2 || (i = profileActivity.u1) <= 0 || slaVar == null) {
            return;
        }
        this.z2 = true;
        slaVar.Q = i;
        slaVar.e();
    }

    @Override // uoa
    public final void U0() {
        RectF rectF = ProfileActivity.a7;
        ProfileActivity profileActivity = this.A2;
        profileActivity.X3(true);
        qw8 qw8Var = profileActivity.O;
        boolean z = qw8Var != null && qw8Var.r0();
        if (profileActivity.u6 != z) {
            profileActivity.u6 = z;
            if (z) {
                profileActivity.k3(false);
                pl.e3(new x96(profileActivity, (byte) 4));
            }
        }
    }

    @Override // uoa
    public final void V0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.A2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        pl.A2(parentActivity, i);
        profileActivity.a.G0();
        profileActivity.Z.setPivotY((profileActivity.Y.getMeasuredHeight() / 2.0f) + profileActivity.Y.getPivotY());
        profileActivity.Z.setPivotX(r0.getMeasuredWidth() / 2.0f);
        pl.V3(profileActivity.Z, !z, 0.95f, true, true);
        profileActivity.i4(false);
    }

    @Override // uoa
    public final void W0() {
        this.A2.W();
    }

    @Override // uoa
    public final void X0(float f) {
        O0();
        ProfileActivity profileActivity = this.A2;
        qw8 qw8Var = profileActivity.O;
        if (qw8Var == null || !profileActivity.s1) {
            return;
        }
        if (profileActivity.z5[0] != null) {
            profileActivity.z5[0].setTranslationX(qw8Var.c0(8, true));
        }
        if (profileActivity.z5[1] != null) {
            profileActivity.z5[1].setTranslationX(profileActivity.O.c0(9, false));
        }
        profileActivity.K1(profileActivity.M6);
        profileActivity.J3();
    }

    @Override // uoa
    public final int g1(int i) {
        RectF rectF = ProfileActivity.a7;
        return i;
    }

    @Override // uoa
    public final int getInitialTab() {
        return 8;
    }

    @Override // uoa
    public final boolean k0() {
        ProfileActivity profileActivity = this.A2;
        return profileActivity.i1 == profileActivity.getUserConfig().e() && !profileActivity.h1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pl.e3(new rj8(this, (byte) 14));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (ah7.s1(r6).l5() != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // uoa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p1(boolean z) {
        int i;
        super.p1(z);
        ProfileActivity profileActivity = this.A2;
        if (profileActivity.s1) {
            if (z) {
                w1(null);
            }
            this.R1 = z;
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
                        frameLayout.animate().translationY(!z2 ? ProfileActivity.b7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(k63.h).setUpdateListener(new mt7(this, (byte) 20)).withEndAction(new r88((byte) 3, (Object) frameLayout, z2)).start();
                    }
                    z2 = false;
                    frameLayout.setVisibility(0);
                    frameLayout.animate().translationY(!z2 ? ProfileActivity.b7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(k63.h).setUpdateListener(new mt7(this, (byte) 20)).withEndAction(new r88((byte) 3, (Object) frameLayout, z2)).start();
                }
            }
        }
    }

    @Override // uoa
    public final boolean v0() {
        return this.A2.s1;
    }

    @Override // uoa
    public final boolean w0() {
        return this.A2.s1;
    }
}
