// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ss8 extends kf8 {
    public final /* synthetic */ ProfileActivity a;

    public ss8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // kf8, qf8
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
    /* JADX WARN: Type inference failed for: r12v8, types: [vf0] */
    @Override // kf8, qf8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        ja5 ja5Var;
        int i2;
        boolean z4;
        long j;
        ja5 ja5Var2;
        ja5 ja5Var3;
        vu8 vu8Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.b0.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.h1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    ja5Var = profileActivity.r0;
                    if (ja5Var != null) {
                        int realCount = ja5Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            vo5 G = profileActivity.r0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        js8 js8Var = profileActivity.i0;
                        if (i2 >= 0 && (ja5Var2 = profileActivity.r0) != null && ja5Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.r0.getRealPosition() && (vu8Var = (ja5Var3 = profileActivity.r0).H0) != null) {
                                ja5Var3.x(vu8Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.r0.getCurrentItemView();
                            if (currentItemView != 0) {
                                js8Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                js8Var.getLocationInWindow(iArr);
                                rf8 rf8Var = new rf8();
                                rf8Var.b = iArr[0];
                                rf8Var.c = iArr[1];
                                rf8Var.d = js8Var;
                                ImageReceiver imageReceiver = js8Var.getImageReceiver();
                                rf8Var.a = imageReceiver;
                                j = profileActivity.h1;
                                if (j == 0) {
                                    rf8Var.f = j;
                                } else {
                                    long j2 = profileActivity.i1;
                                    if (j2 != 0) {
                                        rf8Var.f = -j2;
                                    }
                                }
                                rf8Var.e = imageReceiver.o();
                                rf8Var.g = -1L;
                                rf8Var.h = js8Var.getImageReceiver().y();
                                rf8Var.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                                rf8Var.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.b0.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                rf8Var.r = z5;
                                rf8Var.s = z4;
                                return rf8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        js8Var.getLocationInWindow(iArr2);
                        rf8 rf8Var2 = new rf8();
                        rf8Var2.b = iArr2[0];
                        rf8Var2.c = iArr2[1];
                        rf8Var2.d = js8Var;
                        ImageReceiver imageReceiver2 = js8Var.getImageReceiver();
                        rf8Var2.a = imageReceiver2;
                        j = profileActivity.h1;
                        if (j == 0) {
                        }
                        rf8Var2.e = imageReceiver2.o();
                        rf8Var2.g = -1L;
                        rf8Var2.h = js8Var.getImageReceiver().y();
                        rf8Var2.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                        rf8Var2.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        rf8Var2.r = z5;
                        rf8Var2.s = z4;
                        return rf8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    ja5Var = profileActivity.r0;
                    if (ja5Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // kf8, qf8
    public final void g(String str, String str2, boolean z) {
        this.a.u0.p(str, str2, z);
    }
}
