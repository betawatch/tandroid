// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a19 extends zm8 {
    public final /* synthetic */ ProfileActivity a;

    public a19(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // zm8, fn8
    public final void F() {
        this.a.i0.getImageReceiver().t0(true, true);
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
    /* JADX WARN: Type inference failed for: r12v8, types: [cg0] */
    @Override // zm8, fn8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        af5 af5Var;
        int i2;
        boolean z4;
        long j;
        af5 af5Var2;
        af5 af5Var3;
        i39 i39Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.b0.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.h1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    af5Var = profileActivity.r0;
                    if (af5Var != null) {
                        int realCount = af5Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            au5 G = profileActivity.r0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        p09 p09Var = profileActivity.i0;
                        if (i2 >= 0 && (af5Var2 = profileActivity.r0) != null && af5Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.r0.getRealPosition() && (i39Var = (af5Var3 = profileActivity.r0).H0) != null) {
                                af5Var3.x(i39Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.r0.getCurrentItemView();
                            if (currentItemView != 0) {
                                p09Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                p09Var.getLocationInWindow(iArr);
                                gn8 gn8Var = new gn8();
                                gn8Var.b = iArr[0];
                                gn8Var.c = iArr[1];
                                gn8Var.d = p09Var;
                                ImageReceiver imageReceiver = p09Var.getImageReceiver();
                                gn8Var.a = imageReceiver;
                                j = profileActivity.h1;
                                if (j == 0) {
                                    gn8Var.f = j;
                                } else {
                                    long j2 = profileActivity.i1;
                                    if (j2 != 0) {
                                        gn8Var.f = -j2;
                                    }
                                }
                                gn8Var.e = imageReceiver.o();
                                gn8Var.g = -1L;
                                gn8Var.h = p09Var.getImageReceiver().y();
                                gn8Var.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                                gn8Var.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.b0.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                gn8Var.r = z5;
                                gn8Var.s = z4;
                                return gn8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        p09Var.getLocationInWindow(iArr2);
                        gn8 gn8Var2 = new gn8();
                        gn8Var2.b = iArr2[0];
                        gn8Var2.c = iArr2[1];
                        gn8Var2.d = p09Var;
                        ImageReceiver imageReceiver2 = p09Var.getImageReceiver();
                        gn8Var2.a = imageReceiver2;
                        j = profileActivity.h1;
                        if (j == 0) {
                        }
                        gn8Var2.e = imageReceiver2.o();
                        gn8Var2.g = -1L;
                        gn8Var2.h = p09Var.getImageReceiver().y();
                        gn8Var2.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                        gn8Var2.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        gn8Var2.r = z5;
                        gn8Var2.s = z4;
                        return gn8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    af5Var = profileActivity.r0;
                    if (af5Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // zm8, fn8
    public final void g(String str, String str2, boolean z) {
        this.a.u0.p(str, str2, z);
    }
}
