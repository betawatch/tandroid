// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tx8 extends qj8 {
    public final /* synthetic */ ProfileActivity a;

    public tx8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // qj8, wj8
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
    /* JADX WARN: Type inference failed for: r12v8, types: [gf0] */
    @Override // qj8, wj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        hx8 hx8Var;
        int i2;
        boolean z4;
        long j;
        hx8 hx8Var2;
        hx8 hx8Var3;
        f09 f09Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.Y.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.e1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    hx8Var = profileActivity.o0;
                    if (hx8Var != null) {
                        int realCount = hx8Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            sr5 G = profileActivity.o0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        gx8 gx8Var = profileActivity.f0;
                        if (i2 >= 0 && (hx8Var2 = profileActivity.o0) != null && hx8Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.o0.getRealPosition() && (f09Var = (hx8Var3 = profileActivity.o0).E0) != null) {
                                hx8Var3.x(f09Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.o0.getCurrentItemView();
                            if (currentItemView != 0) {
                                gx8Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                gx8Var.getLocationInWindow(iArr);
                                xj8 xj8Var = new xj8();
                                xj8Var.b = iArr[0];
                                xj8Var.c = iArr[1];
                                xj8Var.d = gx8Var;
                                ImageReceiver imageReceiver = gx8Var.getImageReceiver();
                                xj8Var.a = imageReceiver;
                                j = profileActivity.e1;
                                if (j == 0) {
                                    xj8Var.f = j;
                                } else {
                                    long j2 = profileActivity.f1;
                                    if (j2 != 0) {
                                        xj8Var.f = -j2;
                                    }
                                }
                                xj8Var.e = imageReceiver.p();
                                xj8Var.g = -1L;
                                xj8Var.h = gx8Var.getImageReceiver().z();
                                xj8Var.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                                xj8Var.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.Y.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                xj8Var.r = z5;
                                xj8Var.s = z4;
                                return xj8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        gx8Var.getLocationInWindow(iArr2);
                        xj8 xj8Var2 = new xj8();
                        xj8Var2.b = iArr2[0];
                        xj8Var2.c = iArr2[1];
                        xj8Var2.d = gx8Var;
                        ImageReceiver imageReceiver2 = gx8Var.getImageReceiver();
                        xj8Var2.a = imageReceiver2;
                        j = profileActivity.e1;
                        if (j == 0) {
                        }
                        xj8Var2.e = imageReceiver2.p();
                        xj8Var2.g = -1L;
                        xj8Var2.h = gx8Var.getImageReceiver().z();
                        xj8Var2.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                        xj8Var2.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        xj8Var2.r = z5;
                        xj8Var2.s = z4;
                        return xj8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    hx8Var = profileActivity.o0;
                    if (hx8Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // qj8, wj8
    public final void g(String str, String str2, boolean z) {
        this.a.r0.p(str, str2, z);
    }
}
