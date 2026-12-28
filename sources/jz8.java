// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jz8 extends hl8 {
    public final /* synthetic */ ProfileActivity a;

    public jz8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // hl8, nl8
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
    @Override // hl8, nl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        ye5 ye5Var;
        int i2;
        boolean z4;
        long j;
        ye5 ye5Var2;
        ye5 ye5Var3;
        r19 r19Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.b0.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.h1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    ye5Var = profileActivity.r0;
                    if (ye5Var != null) {
                        int realCount = ye5Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            yt5 G = profileActivity.r0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        yy8 yy8Var = profileActivity.i0;
                        if (i2 >= 0 && (ye5Var2 = profileActivity.r0) != null && ye5Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.r0.getRealPosition() && (r19Var = (ye5Var3 = profileActivity.r0).H0) != null) {
                                ye5Var3.x(r19Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.r0.getCurrentItemView();
                            if (currentItemView != 0) {
                                yy8Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                yy8Var.getLocationInWindow(iArr);
                                ol8 ol8Var = new ol8();
                                ol8Var.b = iArr[0];
                                ol8Var.c = iArr[1];
                                ol8Var.d = yy8Var;
                                ImageReceiver imageReceiver = yy8Var.getImageReceiver();
                                ol8Var.a = imageReceiver;
                                j = profileActivity.h1;
                                if (j == 0) {
                                    ol8Var.f = j;
                                } else {
                                    long j2 = profileActivity.i1;
                                    if (j2 != 0) {
                                        ol8Var.f = -j2;
                                    }
                                }
                                ol8Var.e = imageReceiver.o();
                                ol8Var.g = -1L;
                                ol8Var.h = yy8Var.getImageReceiver().y();
                                ol8Var.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                                ol8Var.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.b0.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                ol8Var.r = z5;
                                ol8Var.s = z4;
                                return ol8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        yy8Var.getLocationInWindow(iArr2);
                        ol8 ol8Var2 = new ol8();
                        ol8Var2.b = iArr2[0];
                        ol8Var2.c = iArr2[1];
                        ol8Var2.d = yy8Var;
                        ImageReceiver imageReceiver2 = yy8Var.getImageReceiver();
                        ol8Var2.a = imageReceiver2;
                        j = profileActivity.h1;
                        if (j == 0) {
                        }
                        ol8Var2.e = imageReceiver2.o();
                        ol8Var2.g = -1L;
                        ol8Var2.h = yy8Var.getImageReceiver().y();
                        ol8Var2.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                        ol8Var2.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        ol8Var2.r = z5;
                        ol8Var2.s = z4;
                        return ol8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    ye5Var = profileActivity.r0;
                    if (ye5Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // hl8, nl8
    public final void g(String str, String str2, boolean z) {
        this.a.u0.p(str, str2, z);
    }
}
