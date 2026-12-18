// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class q69 extends js8 {
    public final /* synthetic */ ProfileActivity a;

    public q69(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // js8, ps8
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
    /* JADX WARN: Type inference failed for: r12v8, types: [xf0] */
    @Override // js8, ps8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        e69 e69Var;
        int i2;
        boolean z4;
        long j;
        e69 e69Var2;
        e69 e69Var3;
        e99 e99Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.b0.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.h1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    e69Var = profileActivity.r0;
                    if (e69Var != null) {
                        int realCount = e69Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            qy5 G = profileActivity.r0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        d69 d69Var = profileActivity.i0;
                        if (i2 >= 0 && (e69Var2 = profileActivity.r0) != null && e69Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.r0.getRealPosition() && (e99Var = (e69Var3 = profileActivity.r0).H0) != null) {
                                e69Var3.x(e99Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.r0.getCurrentItemView();
                            if (currentItemView != 0) {
                                d69Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                d69Var.getLocationInWindow(iArr);
                                qs8 qs8Var = new qs8();
                                qs8Var.b = iArr[0];
                                qs8Var.c = iArr[1];
                                qs8Var.d = d69Var;
                                ImageReceiver imageReceiver = d69Var.getImageReceiver();
                                qs8Var.a = imageReceiver;
                                j = profileActivity.h1;
                                if (j == 0) {
                                    qs8Var.f = j;
                                } else {
                                    long j2 = profileActivity.i1;
                                    if (j2 != 0) {
                                        qs8Var.f = -j2;
                                    }
                                }
                                qs8Var.e = imageReceiver.o();
                                qs8Var.g = -1L;
                                qs8Var.h = d69Var.getImageReceiver().y();
                                qs8Var.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                                qs8Var.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.b0.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                qs8Var.r = z5;
                                qs8Var.s = z4;
                                return qs8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        d69Var.getLocationInWindow(iArr2);
                        qs8 qs8Var2 = new qs8();
                        qs8Var2.b = iArr2[0];
                        qs8Var2.c = iArr2[1];
                        qs8Var2.d = d69Var;
                        ImageReceiver imageReceiver2 = d69Var.getImageReceiver();
                        qs8Var2.a = imageReceiver2;
                        j = profileActivity.h1;
                        if (j == 0) {
                        }
                        qs8Var2.e = imageReceiver2.o();
                        qs8Var2.g = -1L;
                        qs8Var2.h = d69Var.getImageReceiver().y();
                        qs8Var2.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                        qs8Var2.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        qs8Var2.r = z5;
                        qs8Var2.s = z4;
                        return qs8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    e69Var = profileActivity.r0;
                    if (e69Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // js8, ps8
    public final void g(String str, String str2, boolean z) {
        this.a.u0.p(str, str2, z);
    }
}
