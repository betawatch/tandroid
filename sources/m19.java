// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class m19 extends kn8 {
    public final /* synthetic */ ProfileActivity a;

    public m19(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // kn8, qn8
    public final void F() {
        this.a.f0.getImageReceiver().t0(true, true);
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
    @Override // kn8, qn8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        a19 a19Var;
        int i2;
        boolean z4;
        long j;
        a19 a19Var2;
        a19 a19Var3;
        x39 x39Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.Y.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.e1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    a19Var = profileActivity.o0;
                    if (a19Var != null) {
                        int realCount = a19Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            gu5 G = profileActivity.o0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        z09 z09Var = profileActivity.f0;
                        if (i2 >= 0 && (a19Var2 = profileActivity.o0) != null && a19Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.o0.getRealPosition() && (x39Var = (a19Var3 = profileActivity.o0).E0) != null) {
                                a19Var3.x(x39Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.o0.getCurrentItemView();
                            if (currentItemView != 0) {
                                z09Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                z09Var.getLocationInWindow(iArr);
                                rn8 rn8Var = new rn8();
                                rn8Var.b = iArr[0];
                                rn8Var.c = iArr[1];
                                rn8Var.d = z09Var;
                                ImageReceiver imageReceiver = z09Var.getImageReceiver();
                                rn8Var.a = imageReceiver;
                                j = profileActivity.e1;
                                if (j == 0) {
                                    rn8Var.f = j;
                                } else {
                                    long j2 = profileActivity.f1;
                                    if (j2 != 0) {
                                        rn8Var.f = -j2;
                                    }
                                }
                                rn8Var.e = imageReceiver.o();
                                rn8Var.g = -1L;
                                rn8Var.h = z09Var.getImageReceiver().y();
                                rn8Var.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                                rn8Var.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.Y.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                rn8Var.r = z5;
                                rn8Var.s = z4;
                                return rn8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        z09Var.getLocationInWindow(iArr2);
                        rn8 rn8Var2 = new rn8();
                        rn8Var2.b = iArr2[0];
                        rn8Var2.c = iArr2[1];
                        rn8Var2.d = z09Var;
                        ImageReceiver imageReceiver2 = z09Var.getImageReceiver();
                        rn8Var2.a = imageReceiver2;
                        j = profileActivity.e1;
                        if (j == 0) {
                        }
                        rn8Var2.e = imageReceiver2.o();
                        rn8Var2.g = -1L;
                        rn8Var2.h = z09Var.getImageReceiver().y();
                        rn8Var2.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                        rn8Var2.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        rn8Var2.r = z5;
                        rn8Var2.s = z4;
                        return rn8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    a19Var = profileActivity.o0;
                    if (a19Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // kn8, qn8
    public final void g(String str, String str2, boolean z) {
        this.a.r0.p(str, str2, z);
    }
}
