// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g79 extends ws8 {
    public final /* synthetic */ ProfileActivity a;

    public g79(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // ws8, ct8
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
    /* JADX WARN: Type inference failed for: r12v8, types: [yg0] */
    @Override // ws8, ct8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        u69 u69Var;
        int i2;
        boolean z4;
        long j;
        u69 u69Var2;
        u69 u69Var3;
        p99 p99Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.b0.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.h1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    u69Var = profileActivity.r0;
                    if (u69Var != null) {
                        int realCount = u69Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            tz5 G = profileActivity.r0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        t69 t69Var = profileActivity.i0;
                        if (i2 >= 0 && (u69Var2 = profileActivity.r0) != null && u69Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.r0.getRealPosition() && (p99Var = (u69Var3 = profileActivity.r0).H0) != null) {
                                u69Var3.x(p99Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.r0.getCurrentItemView();
                            if (currentItemView != 0) {
                                t69Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                t69Var.getLocationInWindow(iArr);
                                dt8 dt8Var = new dt8();
                                dt8Var.b = iArr[0];
                                dt8Var.c = iArr[1];
                                dt8Var.d = t69Var;
                                ImageReceiver imageReceiver = t69Var.getImageReceiver();
                                dt8Var.a = imageReceiver;
                                j = profileActivity.h1;
                                if (j == 0) {
                                    dt8Var.f = j;
                                } else {
                                    long j2 = profileActivity.i1;
                                    if (j2 != 0) {
                                        dt8Var.f = -j2;
                                    }
                                }
                                dt8Var.e = imageReceiver.o();
                                dt8Var.g = -1L;
                                dt8Var.h = t69Var.getImageReceiver().y();
                                dt8Var.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                                dt8Var.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.b0.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                dt8Var.r = z5;
                                dt8Var.s = z4;
                                return dt8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        t69Var.getLocationInWindow(iArr2);
                        dt8 dt8Var2 = new dt8();
                        dt8Var2.b = iArr2[0];
                        dt8Var2.c = iArr2[1];
                        dt8Var2.d = t69Var;
                        ImageReceiver imageReceiver2 = t69Var.getImageReceiver();
                        dt8Var2.a = imageReceiver2;
                        j = profileActivity.h1;
                        if (j == 0) {
                        }
                        dt8Var2.e = imageReceiver2.o();
                        dt8Var2.g = -1L;
                        dt8Var2.h = t69Var.getImageReceiver().y();
                        dt8Var2.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                        dt8Var2.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        dt8Var2.r = z5;
                        dt8Var2.s = z4;
                        return dt8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    u69Var = profileActivity.r0;
                    if (u69Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // ws8, ct8
    public final void g(String str, String str2, boolean z) {
        this.a.u0.p(str, str2, z);
    }
}
