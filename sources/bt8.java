// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bt8 extends ye8 {
    public final /* synthetic */ ProfileActivity a;

    public bt8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // ye8, ef8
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
    /* JADX WARN: Type inference failed for: r12v8, types: [de0] */
    @Override // ye8, ef8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        os8 os8Var;
        int i2;
        boolean z4;
        long j;
        os8 os8Var2;
        os8 os8Var3;
        jv8 jv8Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.Y.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.e1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    os8Var = profileActivity.o0;
                    if (os8Var != null) {
                        int realCount = os8Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            io5 G = profileActivity.o0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        ns8 ns8Var = profileActivity.f0;
                        if (i2 >= 0 && (os8Var2 = profileActivity.o0) != null && os8Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.o0.getRealPosition() && (jv8Var = (os8Var3 = profileActivity.o0).E0) != null) {
                                os8Var3.x(jv8Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.o0.getCurrentItemView();
                            if (currentItemView != 0) {
                                ns8Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                ns8Var.getLocationInWindow(iArr);
                                ff8 ff8Var = new ff8();
                                ff8Var.b = iArr[0];
                                ff8Var.c = iArr[1];
                                ff8Var.d = ns8Var;
                                ImageReceiver imageReceiver = ns8Var.getImageReceiver();
                                ff8Var.a = imageReceiver;
                                j = profileActivity.e1;
                                if (j == 0) {
                                    ff8Var.f = j;
                                } else {
                                    long j2 = profileActivity.f1;
                                    if (j2 != 0) {
                                        ff8Var.f = -j2;
                                    }
                                }
                                ff8Var.e = imageReceiver.p();
                                ff8Var.g = -1L;
                                ff8Var.h = ns8Var.getImageReceiver().z();
                                ff8Var.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                                ff8Var.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.Y.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                ff8Var.r = z5;
                                ff8Var.s = z4;
                                return ff8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        ns8Var.getLocationInWindow(iArr2);
                        ff8 ff8Var2 = new ff8();
                        ff8Var2.b = iArr2[0];
                        ff8Var2.c = iArr2[1];
                        ff8Var2.d = ns8Var;
                        ImageReceiver imageReceiver2 = ns8Var.getImageReceiver();
                        ff8Var2.a = imageReceiver2;
                        j = profileActivity.e1;
                        if (j == 0) {
                        }
                        ff8Var2.e = imageReceiver2.p();
                        ff8Var2.g = -1L;
                        ff8Var2.h = ns8Var.getImageReceiver().z();
                        ff8Var2.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                        ff8Var2.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        ff8Var2.r = z5;
                        ff8Var2.s = z4;
                        return ff8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    os8Var = profileActivity.o0;
                    if (os8Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // ye8, ef8
    public final void g(String str, String str2, boolean z) {
        this.a.r0.p(str, str2, z);
    }
}
