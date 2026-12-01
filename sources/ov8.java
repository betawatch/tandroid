// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ov8 extends lh8 {
    public final /* synthetic */ ProfileActivity a;

    public ov8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // lh8, rh8
    public final void F() {
        this.a.f0.getImageReceiver().v0(true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f6  */
    /* JADX WARN: Type inference failed for: r12v8, types: [ne0] */
    @Override // lh8, rh8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        cv8 cv8Var;
        int i2;
        boolean z4;
        long j;
        cv8 cv8Var2;
        cv8 cv8Var3;
        wx8 wx8Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.Y.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.e1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    cv8Var = profileActivity.o0;
                    if (cv8Var != null) {
                        int realCount = cv8Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            iq5 G = profileActivity.o0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        bv8 bv8Var = profileActivity.f0;
                        if (i2 >= 0 && (cv8Var2 = profileActivity.o0) != null && cv8Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.o0.getRealPosition() && (wx8Var = (cv8Var3 = profileActivity.o0).E0) != null) {
                                cv8Var3.x(wx8Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.o0.getCurrentItemView();
                            if (currentItemView != 0) {
                                bv8Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                bv8Var.getLocationInWindow(iArr);
                                sh8 sh8Var = new sh8();
                                sh8Var.b = iArr[0];
                                sh8Var.c = iArr[1];
                                sh8Var.d = bv8Var;
                                ImageReceiver imageReceiver = bv8Var.getImageReceiver();
                                sh8Var.a = imageReceiver;
                                j = profileActivity.e1;
                                if (j == 0) {
                                    sh8Var.f = j;
                                } else {
                                    long j2 = profileActivity.f1;
                                    if (j2 != 0) {
                                        sh8Var.f = -j2;
                                    }
                                }
                                sh8Var.e = imageReceiver.p();
                                sh8Var.g = -1L;
                                sh8Var.h = bv8Var.getImageReceiver().z();
                                sh8Var.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                                sh8Var.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.Y.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                sh8Var.r = z5;
                                sh8Var.s = z4;
                                return sh8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        bv8Var.getLocationInWindow(iArr2);
                        sh8 sh8Var2 = new sh8();
                        sh8Var2.b = iArr2[0];
                        sh8Var2.c = iArr2[1];
                        sh8Var2.d = bv8Var;
                        ImageReceiver imageReceiver2 = bv8Var.getImageReceiver();
                        sh8Var2.a = imageReceiver2;
                        j = profileActivity.e1;
                        if (j == 0) {
                        }
                        sh8Var2.e = imageReceiver2.p();
                        sh8Var2.g = -1L;
                        sh8Var2.h = bv8Var.getImageReceiver().z();
                        sh8Var2.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                        sh8Var2.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        sh8Var2.r = z5;
                        sh8Var2.s = z4;
                        return sh8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    cv8Var = profileActivity.o0;
                    if (cv8Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // lh8, rh8
    public final void g(String str, String str2, boolean z) {
        this.a.r0.p(str, str2, z);
    }
}
