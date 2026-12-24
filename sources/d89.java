// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class d89 extends wt8 {
    public final /* synthetic */ ProfileActivity a;

    public d89(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // wt8, cu8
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
    @Override // wt8, cu8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        r79 r79Var;
        int i2;
        boolean z4;
        long j;
        r79 r79Var2;
        r79 r79Var3;
        oa9 oa9Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.b0.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.h1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    r79Var = profileActivity.r0;
                    if (r79Var != null) {
                        int realCount = r79Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            xz5 G = profileActivity.r0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        q79 q79Var = profileActivity.i0;
                        if (i2 >= 0 && (r79Var2 = profileActivity.r0) != null && r79Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.r0.getRealPosition() && (oa9Var = (r79Var3 = profileActivity.r0).H0) != null) {
                                r79Var3.x(oa9Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.r0.getCurrentItemView();
                            if (currentItemView != 0) {
                                q79Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                q79Var.getLocationInWindow(iArr);
                                du8 du8Var = new du8();
                                du8Var.b = iArr[0];
                                du8Var.c = iArr[1];
                                du8Var.d = q79Var;
                                ImageReceiver imageReceiver = q79Var.getImageReceiver();
                                du8Var.a = imageReceiver;
                                j = profileActivity.h1;
                                if (j == 0) {
                                    du8Var.f = j;
                                } else {
                                    long j2 = profileActivity.i1;
                                    if (j2 != 0) {
                                        du8Var.f = -j2;
                                    }
                                }
                                du8Var.e = imageReceiver.o();
                                du8Var.g = -1L;
                                du8Var.h = q79Var.getImageReceiver().y();
                                du8Var.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                                du8Var.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.b0.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                du8Var.r = z5;
                                du8Var.s = z4;
                                return du8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        q79Var.getLocationInWindow(iArr2);
                        du8 du8Var2 = new du8();
                        du8Var2.b = iArr2[0];
                        du8Var2.c = iArr2[1];
                        du8Var2.d = q79Var;
                        ImageReceiver imageReceiver2 = q79Var.getImageReceiver();
                        du8Var2.a = imageReceiver2;
                        j = profileActivity.h1;
                        if (j == 0) {
                        }
                        du8Var2.e = imageReceiver2.o();
                        du8Var2.g = -1L;
                        du8Var2.h = q79Var.getImageReceiver().y();
                        du8Var2.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                        du8Var2.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        du8Var2.r = z5;
                        du8Var2.s = z4;
                        return du8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    r79Var = profileActivity.r0;
                    if (r79Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // wt8, cu8
    public final void g(String str, String str2, boolean z) {
        this.a.u0.p(str, str2, z);
    }
}
