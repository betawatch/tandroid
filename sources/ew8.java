// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ew8 extends bi8 {
    public final /* synthetic */ ProfileActivity a;

    public ew8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // bi8, hi8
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
    /* JADX WARN: Type inference failed for: r12v8, types: [bf0] */
    @Override // bi8, hi8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        sv8 sv8Var;
        int i2;
        boolean z4;
        long j;
        sv8 sv8Var2;
        sv8 sv8Var3;
        oy8 oy8Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.Y.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.e1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    sv8Var = profileActivity.o0;
                    if (sv8Var != null) {
                        int realCount = sv8Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            er5 G = profileActivity.o0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        rv8 rv8Var = profileActivity.f0;
                        if (i2 >= 0 && (sv8Var2 = profileActivity.o0) != null && sv8Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.o0.getRealPosition() && (oy8Var = (sv8Var3 = profileActivity.o0).E0) != null) {
                                sv8Var3.x(oy8Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.o0.getCurrentItemView();
                            if (currentItemView != 0) {
                                rv8Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                rv8Var.getLocationInWindow(iArr);
                                ii8 ii8Var = new ii8();
                                ii8Var.b = iArr[0];
                                ii8Var.c = iArr[1];
                                ii8Var.d = rv8Var;
                                ImageReceiver imageReceiver = rv8Var.getImageReceiver();
                                ii8Var.a = imageReceiver;
                                j = profileActivity.e1;
                                if (j == 0) {
                                    ii8Var.f = j;
                                } else {
                                    long j2 = profileActivity.f1;
                                    if (j2 != 0) {
                                        ii8Var.f = -j2;
                                    }
                                }
                                ii8Var.e = imageReceiver.p();
                                ii8Var.g = -1L;
                                ii8Var.h = rv8Var.getImageReceiver().z();
                                ii8Var.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                                ii8Var.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.Y.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                ii8Var.r = z5;
                                ii8Var.s = z4;
                                return ii8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        rv8Var.getLocationInWindow(iArr2);
                        ii8 ii8Var2 = new ii8();
                        ii8Var2.b = iArr2[0];
                        ii8Var2.c = iArr2[1];
                        ii8Var2.d = rv8Var;
                        ImageReceiver imageReceiver2 = rv8Var.getImageReceiver();
                        ii8Var2.a = imageReceiver2;
                        j = profileActivity.e1;
                        if (j == 0) {
                        }
                        ii8Var2.e = imageReceiver2.p();
                        ii8Var2.g = -1L;
                        ii8Var2.h = rv8Var.getImageReceiver().z();
                        ii8Var2.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                        ii8Var2.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        ii8Var2.r = z5;
                        ii8Var2.s = z4;
                        return ii8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    sv8Var = profileActivity.o0;
                    if (sv8Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // bi8, hi8
    public final void g(String str, String str2, boolean z) {
        this.a.r0.p(str, str2, z);
    }
}
