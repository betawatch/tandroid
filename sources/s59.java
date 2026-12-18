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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s59 extends m0b {
    public boolean m2;
    public final /* synthetic */ ProfileActivity n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s59(ProfileActivity profileActivity, Context context, long j, e0b e0bVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, e79 e79Var, jn0 jn0Var) {
        super(context, j, e0bVar, i, arrayList, chatFull, userFull, i2, i3, profileActivity2, profileActivity3, 1, e79Var, jn0Var);
        this.n2 = profileActivity;
    }

    @Override // m0b
    public final void O0(SparseArray sparseArray) {
        ProfileActivity profileActivity = this.n2;
        if (profileActivity.v1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            char c = (m0b.y0(selectedTab) || selectedTab == 8) ? (char) 0 : selectedTab == 9 ? (char) 1 : (char) 65535;
            if (c >= 0) {
                if (c == 0) {
                    profileActivity.X1(size);
                }
                profileActivity.F5[c].c(size, true);
            }
        }
    }

    @Override // m0b
    public final void P0() {
        FrameLayout frameLayout;
        s59 s59Var;
        ProfileActivity profileActivity = this.n2;
        if (!profileActivity.v1 || (frameLayout = profileActivity.C5[0]) == null || (s59Var = profileActivity.R) == null) {
            return;
        }
        ProfileActivity.H3(frameLayout, 1.0f - s59Var.getBottomButtonStoriesVisibility());
    }

    @Override // m0b
    public final void R1(boolean z) {
        int i;
        int i2;
        super.R1(z);
        ProfileActivity profileActivity = this.n2;
        boolean z2 = profileActivity.w1;
        mxa mxaVar = this.O;
        if (z2 && !profileActivity.z1 && this.z0.e(14)) {
            if (!this.m2 && (i2 = profileActivity.x1) > 0 && mxaVar != null) {
                this.m2 = true;
                mxaVar.U = i2;
                mxaVar.e();
            }
            profileActivity.z1 = true;
            k1(14);
            return;
        }
        if (!profileActivity.w1 || !profileActivity.z1 || this.m2 || (i = profileActivity.x1) <= 0 || mxaVar == null) {
            return;
        }
        this.m2 = true;
        mxaVar.U = i;
        mxaVar.e();
    }

    @Override // m0b
    public final boolean T0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.n2.h(chatParticipant, z, false, view);
    }

    @Override // m0b
    public final void V0() {
        RectF rectF = ProfileActivity.v7;
        ProfileActivity profileActivity = this.n2;
        profileActivity.p4(true);
        s59 s59Var = profileActivity.R;
        boolean z = s59Var != null && s59Var.p0();
        if (profileActivity.P6 != z) {
            profileActivity.P6 = z;
            if (z) {
                profileActivity.C3(false);
                cm.f3(new wh6(profileActivity, (byte) 4));
            }
        }
    }

    @Override // m0b
    public final void W0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.n2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        cm.B2(parentActivity, i);
        profileActivity.a.I0();
        profileActivity.c0.setPivotY((profileActivity.b0.getMeasuredHeight() / 2.0f) + profileActivity.b0.getPivotY());
        profileActivity.c0.setPivotX(r0.getMeasuredWidth() / 2.0f);
        cm.W3(profileActivity.c0, !z, 0.95f, true, true);
        profileActivity.A4(false);
    }

    @Override // m0b
    public final void X0() {
        this.n2.c0();
    }

    @Override // m0b
    public final void Y0(float f) {
        P0();
        ProfileActivity profileActivity = this.n2;
        s59 s59Var = profileActivity.R;
        if (s59Var == null || !profileActivity.v1) {
            return;
        }
        if (profileActivity.C5[0] != null) {
            profileActivity.C5[0].setTranslationX(s59Var.a0(8, true));
        }
        if (profileActivity.C5[1] != null) {
            profileActivity.C5[1].setTranslationX(profileActivity.R.a0(9, false));
        }
        profileActivity.X1(profileActivity.h7);
        profileActivity.b4();
    }

    @Override // m0b
    public final int getInitialTab() {
        return 8;
    }

    @Override // m0b
    public final int h1(int i) {
        RectF rectF = ProfileActivity.v7;
        return i;
    }

    @Override // m0b
    public final boolean j0() {
        ProfileActivity profileActivity = this.n2;
        return profileActivity.l1 == profileActivity.getUserConfig().e() && !profileActivity.k1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cm.f3(new pr8(this, (byte) 21));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (ep7.s1(r6).l5() != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // m0b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q1(boolean z) {
        int i;
        super.q1(z);
        ProfileActivity profileActivity = this.n2;
        if (profileActivity.v1) {
            if (z) {
                w1(null);
            }
            this.A1 = z;
            int selectedTab = getSelectedTab() - 8;
            if (selectedTab >= 0) {
                boolean z2 = true;
                if (selectedTab <= 1) {
                    FrameLayout frameLayout = profileActivity.C5[selectedTab];
                    if (!z) {
                        if (selectedTab == 0) {
                            i = ((e) profileActivity).currentAccount;
                        }
                        frameLayout.setVisibility(0);
                        frameLayout.animate().translationY(!z2 ? ProfileActivity.w7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(i83.h).setUpdateListener(new yk6(this, (byte) 27)).withEndAction(new lb8((byte) 4, (Object) frameLayout, z2)).start();
                    }
                    z2 = false;
                    frameLayout.setVisibility(0);
                    frameLayout.animate().translationY(!z2 ? ProfileActivity.w7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(i83.h).setUpdateListener(new yk6(this, (byte) 27)).withEndAction(new lb8((byte) 4, (Object) frameLayout, z2)).start();
                }
            }
        }
    }

    @Override // m0b
    public final boolean w0() {
        return this.n2.v1;
    }

    @Override // m0b
    public final boolean x0() {
        return this.n2.v1;
    }
}
