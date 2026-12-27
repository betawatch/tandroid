// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a89 extends st8 {
    public final /* synthetic */ ProfileActivity a;

    public a89(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // st8, yt8
    public final void F() {
        this.a.i0.getImageReceiver().u0(true, true);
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
    /* JADX WARN: Type inference failed for: r12v8, types: [vg0] */
    @Override // st8, yt8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        o79 o79Var;
        int i2;
        boolean z4;
        long j;
        o79 o79Var2;
        o79 o79Var3;
        ka9 ka9Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.b0.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.h1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    o79Var = profileActivity.r0;
                    if (o79Var != null) {
                        int realCount = o79Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            oz5 G = profileActivity.r0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        n79 n79Var = profileActivity.i0;
                        if (i2 >= 0 && (o79Var2 = profileActivity.r0) != null && o79Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.r0.getRealPosition() && (ka9Var = (o79Var3 = profileActivity.r0).H0) != null) {
                                o79Var3.x(ka9Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.r0.getCurrentItemView();
                            if (currentItemView != 0) {
                                n79Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                n79Var.getLocationInWindow(iArr);
                                zt8 zt8Var = new zt8();
                                zt8Var.b = iArr[0];
                                zt8Var.c = iArr[1];
                                zt8Var.d = n79Var;
                                ImageReceiver imageReceiver = n79Var.getImageReceiver();
                                zt8Var.a = imageReceiver;
                                j = profileActivity.h1;
                                if (j == 0) {
                                    zt8Var.f = j;
                                } else {
                                    long j2 = profileActivity.i1;
                                    if (j2 != 0) {
                                        zt8Var.f = -j2;
                                    }
                                }
                                zt8Var.e = imageReceiver.o();
                                zt8Var.g = -1L;
                                zt8Var.h = n79Var.getImageReceiver().y();
                                zt8Var.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                                zt8Var.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.b0.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                zt8Var.r = z5;
                                zt8Var.s = z4;
                                return zt8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        n79Var.getLocationInWindow(iArr2);
                        zt8 zt8Var2 = new zt8();
                        zt8Var2.b = iArr2[0];
                        zt8Var2.c = iArr2[1];
                        zt8Var2.d = n79Var;
                        ImageReceiver imageReceiver2 = n79Var.getImageReceiver();
                        zt8Var2.a = imageReceiver2;
                        j = profileActivity.h1;
                        if (j == 0) {
                        }
                        zt8Var2.e = imageReceiver2.o();
                        zt8Var2.g = -1L;
                        zt8Var2.h = n79Var.getImageReceiver().y();
                        zt8Var2.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                        zt8Var2.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        zt8Var2.r = z5;
                        zt8Var2.s = z4;
                        return zt8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    o79Var = profileActivity.r0;
                    if (o79Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // st8, yt8
    public final void g(String str, String str2, boolean z) {
        this.a.u0.p(str, str2, z);
    }
}
