// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dw8 extends ai8 {
    public final /* synthetic */ ProfileActivity a;

    public dw8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // ai8, gi8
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
    /* JADX WARN: Type inference failed for: r12v8, types: [af0] */
    @Override // ai8, gi8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        rv8 rv8Var;
        int i2;
        boolean z4;
        long j;
        rv8 rv8Var2;
        rv8 rv8Var3;
        my8 my8Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.Y.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.e1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    rv8Var = profileActivity.o0;
                    if (rv8Var != null) {
                        int realCount = rv8Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            cr5 G = profileActivity.o0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        qv8 qv8Var = profileActivity.f0;
                        if (i2 >= 0 && (rv8Var2 = profileActivity.o0) != null && rv8Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.o0.getRealPosition() && (my8Var = (rv8Var3 = profileActivity.o0).E0) != null) {
                                rv8Var3.x(my8Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.o0.getCurrentItemView();
                            if (currentItemView != 0) {
                                qv8Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                qv8Var.getLocationInWindow(iArr);
                                hi8 hi8Var = new hi8();
                                hi8Var.b = iArr[0];
                                hi8Var.c = iArr[1];
                                hi8Var.d = qv8Var;
                                ImageReceiver imageReceiver = qv8Var.getImageReceiver();
                                hi8Var.a = imageReceiver;
                                j = profileActivity.e1;
                                if (j == 0) {
                                    hi8Var.f = j;
                                } else {
                                    long j2 = profileActivity.f1;
                                    if (j2 != 0) {
                                        hi8Var.f = -j2;
                                    }
                                }
                                hi8Var.e = imageReceiver.p();
                                hi8Var.g = -1L;
                                hi8Var.h = qv8Var.getImageReceiver().z();
                                hi8Var.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                                hi8Var.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.Y.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                hi8Var.r = z5;
                                hi8Var.s = z4;
                                return hi8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        qv8Var.getLocationInWindow(iArr2);
                        hi8 hi8Var2 = new hi8();
                        hi8Var2.b = iArr2[0];
                        hi8Var2.c = iArr2[1];
                        hi8Var2.d = qv8Var;
                        ImageReceiver imageReceiver2 = qv8Var.getImageReceiver();
                        hi8Var2.a = imageReceiver2;
                        j = profileActivity.e1;
                        if (j == 0) {
                        }
                        hi8Var2.e = imageReceiver2.p();
                        hi8Var2.g = -1L;
                        hi8Var2.h = qv8Var.getImageReceiver().z();
                        hi8Var2.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                        hi8Var2.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        hi8Var2.r = z5;
                        hi8Var2.s = z4;
                        return hi8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    rv8Var = profileActivity.o0;
                    if (rv8Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // ai8, gi8
    public final void g(String str, String str2, boolean z) {
        this.a.r0.p(str, str2, z);
    }
}
