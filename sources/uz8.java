// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uz8 extends rl8 {
    public final /* synthetic */ ProfileActivity a;

    public uz8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // rl8, xl8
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
    /* JADX WARN: Type inference failed for: r12v8, types: [mf0] */
    @Override // rl8, xl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        iz8 iz8Var;
        int i2;
        boolean z4;
        long j;
        iz8 iz8Var2;
        iz8 iz8Var3;
        j29 j29Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.Y.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.e1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    iz8Var = profileActivity.o0;
                    if (iz8Var != null) {
                        int realCount = iz8Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            st5 G = profileActivity.o0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        hz8 hz8Var = profileActivity.f0;
                        if (i2 >= 0 && (iz8Var2 = profileActivity.o0) != null && iz8Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.o0.getRealPosition() && (j29Var = (iz8Var3 = profileActivity.o0).E0) != null) {
                                iz8Var3.x(j29Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.o0.getCurrentItemView();
                            if (currentItemView != 0) {
                                hz8Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                hz8Var.getLocationInWindow(iArr);
                                yl8 yl8Var = new yl8();
                                yl8Var.b = iArr[0];
                                yl8Var.c = iArr[1];
                                yl8Var.d = hz8Var;
                                ImageReceiver imageReceiver = hz8Var.getImageReceiver();
                                yl8Var.a = imageReceiver;
                                j = profileActivity.e1;
                                if (j == 0) {
                                    yl8Var.f = j;
                                } else {
                                    long j2 = profileActivity.f1;
                                    if (j2 != 0) {
                                        yl8Var.f = -j2;
                                    }
                                }
                                yl8Var.e = imageReceiver.p();
                                yl8Var.g = -1L;
                                yl8Var.h = hz8Var.getImageReceiver().z();
                                yl8Var.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                                yl8Var.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.Y.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                yl8Var.r = z5;
                                yl8Var.s = z4;
                                return yl8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        hz8Var.getLocationInWindow(iArr2);
                        yl8 yl8Var2 = new yl8();
                        yl8Var2.b = iArr2[0];
                        yl8Var2.c = iArr2[1];
                        yl8Var2.d = hz8Var;
                        ImageReceiver imageReceiver2 = hz8Var.getImageReceiver();
                        yl8Var2.a = imageReceiver2;
                        j = profileActivity.e1;
                        if (j == 0) {
                        }
                        yl8Var2.e = imageReceiver2.p();
                        yl8Var2.g = -1L;
                        yl8Var2.h = hz8Var.getImageReceiver().z();
                        yl8Var2.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                        yl8Var2.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        yl8Var2.r = z5;
                        yl8Var2.s = z4;
                        return yl8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    iz8Var = profileActivity.o0;
                    if (iz8Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // rl8, xl8
    public final void g(String str, String str2, boolean z) {
        this.a.r0.p(str, str2, z);
    }
}
