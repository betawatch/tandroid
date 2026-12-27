// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b79 extends ss8 {
    public final /* synthetic */ ProfileActivity a;

    public b79(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // ss8, ys8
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
    @Override // ss8, ys8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        p69 p69Var;
        int i2;
        boolean z4;
        long j;
        p69 p69Var2;
        p69 p69Var3;
        l99 l99Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.b0.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.h1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    p69Var = profileActivity.r0;
                    if (p69Var != null) {
                        int realCount = p69Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            mz5 G = profileActivity.r0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        o69 o69Var = profileActivity.i0;
                        if (i2 >= 0 && (p69Var2 = profileActivity.r0) != null && p69Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.r0.getRealPosition() && (l99Var = (p69Var3 = profileActivity.r0).H0) != null) {
                                p69Var3.x(l99Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.r0.getCurrentItemView();
                            if (currentItemView != 0) {
                                o69Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                o69Var.getLocationInWindow(iArr);
                                zs8 zs8Var = new zs8();
                                zs8Var.b = iArr[0];
                                zs8Var.c = iArr[1];
                                zs8Var.d = o69Var;
                                ImageReceiver imageReceiver = o69Var.getImageReceiver();
                                zs8Var.a = imageReceiver;
                                j = profileActivity.h1;
                                if (j == 0) {
                                    zs8Var.f = j;
                                } else {
                                    long j2 = profileActivity.i1;
                                    if (j2 != 0) {
                                        zs8Var.f = -j2;
                                    }
                                }
                                zs8Var.e = imageReceiver.o();
                                zs8Var.g = -1L;
                                zs8Var.h = o69Var.getImageReceiver().y();
                                zs8Var.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                                zs8Var.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.b0.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                zs8Var.r = z5;
                                zs8Var.s = z4;
                                return zs8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        o69Var.getLocationInWindow(iArr2);
                        zs8 zs8Var2 = new zs8();
                        zs8Var2.b = iArr2[0];
                        zs8Var2.c = iArr2[1];
                        zs8Var2.d = o69Var;
                        ImageReceiver imageReceiver2 = o69Var.getImageReceiver();
                        zs8Var2.a = imageReceiver2;
                        j = profileActivity.h1;
                        if (j == 0) {
                        }
                        zs8Var2.e = imageReceiver2.o();
                        zs8Var2.g = -1L;
                        zs8Var2.h = o69Var.getImageReceiver().y();
                        zs8Var2.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                        zs8Var2.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        zs8Var2.r = z5;
                        zs8Var2.s = z4;
                        return zs8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    p69Var = profileActivity.r0;
                    if (p69Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // ss8, ys8
    public final void g(String str, String str2, boolean z) {
        this.a.u0.p(str, str2, z);
    }
}
