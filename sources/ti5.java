// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ti5 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ e c;

    public /* synthetic */ ti5(e eVar, byte b) {
        this.a = b;
        this.c = eVar;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        e eVar = this.c;
        switch (b) {
            case 0:
                bj5 bj5Var = (bj5) eVar;
                if (i == 67) {
                    if (keyEvent.getAction() != 0) {
                        if (keyEvent.getAction() == 1 && this.b && !bj5Var.b0.isEmpty()) {
                            bj5Var.h.c((ij5) o40.h(1, bj5Var.b0));
                            bj5Var.y0();
                            bj5Var.n0();
                            break;
                        }
                    } else {
                        this.b = bj5Var.f.r.length() == 0;
                    }
                }
                break;
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) eVar;
                ArrayList arrayList = usersSelectActivity.Q;
                if (i == 67) {
                    if (keyEvent.getAction() != 0) {
                        if (keyEvent.getAction() == 1 && this.b && !arrayList.isEmpty()) {
                            ij5 ij5Var = (ij5) o40.h(1, arrayList);
                            usersSelectActivity.b.b(ij5Var);
                            if (usersSelectActivity.y == 2) {
                                if (ij5Var.getUid() == -9223372036854775800L) {
                                    usersSelectActivity.L &= -2;
                                } else if (ij5Var.getUid() == -9223372036854775799L) {
                                    usersSelectActivity.L &= -3;
                                } else if (ij5Var.getUid() == Long.MIN_VALUE) {
                                    usersSelectActivity.L &= -5;
                                } else if (ij5Var.getUid() == -9223372036854775807L) {
                                    usersSelectActivity.L &= -9;
                                }
                            } else if (ij5Var.getUid() == Long.MIN_VALUE) {
                                int i2 = usersSelectActivity.L;
                                int i3 = lj7.w5;
                                usersSelectActivity.L = i2 & (-2);
                            } else if (ij5Var.getUid() == -9223372036854775807L) {
                                int i4 = usersSelectActivity.L;
                                int i5 = lj7.w5;
                                usersSelectActivity.L = i4 & (-3);
                            } else if (ij5Var.getUid() == -9223372036854775806L) {
                                int i6 = usersSelectActivity.L;
                                int i7 = lj7.w5;
                                usersSelectActivity.L = i6 & (-5);
                            } else if (ij5Var.getUid() == -9223372036854775805L) {
                                int i8 = usersSelectActivity.L;
                                int i9 = lj7.w5;
                                usersSelectActivity.L = i8 & (-9);
                            } else if (ij5Var.getUid() == -9223372036854775804L) {
                                int i10 = usersSelectActivity.L;
                                int i11 = lj7.w5;
                                usersSelectActivity.L = i10 & (-17);
                            } else if (ij5Var.getUid() == -9223372036854775803L) {
                                int i12 = usersSelectActivity.L;
                                int i13 = lj7.w5;
                                usersSelectActivity.L = i12 & (-33);
                            } else if (ij5Var.getUid() == -9223372036854775802L) {
                                int i14 = usersSelectActivity.L;
                                int i15 = lj7.w5;
                                usersSelectActivity.L = i14 & (-65);
                            } else if (ij5Var.getUid() == -9223372036854775801L) {
                                int i16 = usersSelectActivity.L;
                                int i17 = lj7.w5;
                                usersSelectActivity.L = i16 & (-129);
                            }
                            usersSelectActivity.e0();
                            usersSelectActivity.b0();
                            break;
                        }
                    } else {
                        this.b = usersSelectActivity.c.length() == 0;
                    }
                }
                break;
        }
        return true;
    }
}
