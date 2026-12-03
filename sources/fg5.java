// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class fg5 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ e c;

    public /* synthetic */ fg5(e eVar, byte b) {
        this.a = b;
        this.c = eVar;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        e eVar = this.c;
        switch (b) {
            case 0:
                ng5 ng5Var = (ng5) eVar;
                if (i == 67) {
                    if (keyEvent.getAction() != 0) {
                        if (keyEvent.getAction() == 1 && this.b && !ng5Var.b0.isEmpty()) {
                            ng5Var.h.c((vg5) a10.g(1, ng5Var.b0));
                            ng5Var.x0();
                            ng5Var.m0();
                            break;
                        }
                    } else {
                        this.b = ng5Var.f.r.length() == 0;
                    }
                }
                break;
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) eVar;
                ArrayList arrayList = usersSelectActivity.Q;
                if (i == 67) {
                    if (keyEvent.getAction() != 0) {
                        if (keyEvent.getAction() == 1 && this.b && !arrayList.isEmpty()) {
                            vg5 vg5Var = (vg5) a10.g(1, arrayList);
                            usersSelectActivity.b.b(vg5Var);
                            if (usersSelectActivity.y == 2) {
                                if (vg5Var.getUid() == -9223372036854775800L) {
                                    usersSelectActivity.L &= -2;
                                } else if (vg5Var.getUid() == -9223372036854775799L) {
                                    usersSelectActivity.L &= -3;
                                } else if (vg5Var.getUid() == Long.MIN_VALUE) {
                                    usersSelectActivity.L &= -5;
                                } else if (vg5Var.getUid() == -9223372036854775807L) {
                                    usersSelectActivity.L &= -9;
                                }
                            } else if (vg5Var.getUid() == Long.MIN_VALUE) {
                                int i2 = usersSelectActivity.L;
                                int i3 = ah7.u5;
                                usersSelectActivity.L = i2 & (-2);
                            } else if (vg5Var.getUid() == -9223372036854775807L) {
                                int i4 = usersSelectActivity.L;
                                int i5 = ah7.u5;
                                usersSelectActivity.L = i4 & (-3);
                            } else if (vg5Var.getUid() == -9223372036854775806L) {
                                int i6 = usersSelectActivity.L;
                                int i7 = ah7.u5;
                                usersSelectActivity.L = i6 & (-5);
                            } else if (vg5Var.getUid() == -9223372036854775805L) {
                                int i8 = usersSelectActivity.L;
                                int i9 = ah7.u5;
                                usersSelectActivity.L = i8 & (-9);
                            } else if (vg5Var.getUid() == -9223372036854775804L) {
                                int i10 = usersSelectActivity.L;
                                int i11 = ah7.u5;
                                usersSelectActivity.L = i10 & (-17);
                            } else if (vg5Var.getUid() == -9223372036854775803L) {
                                int i12 = usersSelectActivity.L;
                                int i13 = ah7.u5;
                                usersSelectActivity.L = i12 & (-33);
                            } else if (vg5Var.getUid() == -9223372036854775802L) {
                                int i14 = usersSelectActivity.L;
                                int i15 = ah7.u5;
                                usersSelectActivity.L = i14 & (-65);
                            } else if (vg5Var.getUid() == -9223372036854775801L) {
                                int i16 = usersSelectActivity.L;
                                int i17 = ah7.u5;
                                usersSelectActivity.L = i16 & (-129);
                            }
                            usersSelectActivity.d0();
                            usersSelectActivity.a0();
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
