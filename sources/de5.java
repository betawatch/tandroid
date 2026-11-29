// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class de5 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ e c;

    public /* synthetic */ de5(e eVar, byte b) {
        this.a = b;
        this.c = eVar;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        e eVar = this.c;
        switch (b) {
            case 0:
                le5 le5Var = (le5) eVar;
                if (i == 67) {
                    if (keyEvent.getAction() != 0) {
                        if (keyEvent.getAction() == 1 && this.b && !le5Var.b0.isEmpty()) {
                            le5Var.h.c((te5) b10.g(1, le5Var.b0));
                            le5Var.x0();
                            le5Var.m0();
                            break;
                        }
                    } else {
                        this.b = le5Var.f.r.length() == 0;
                    }
                }
                break;
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) eVar;
                ArrayList arrayList = usersSelectActivity.Q;
                if (i == 67) {
                    if (keyEvent.getAction() != 0) {
                        if (keyEvent.getAction() == 1 && this.b && !arrayList.isEmpty()) {
                            te5 te5Var = (te5) b10.g(1, arrayList);
                            usersSelectActivity.b.b(te5Var);
                            if (usersSelectActivity.y == 2) {
                                if (te5Var.getUid() == -9223372036854775800L) {
                                    usersSelectActivity.L &= -2;
                                } else if (te5Var.getUid() == -9223372036854775799L) {
                                    usersSelectActivity.L &= -3;
                                } else if (te5Var.getUid() == Long.MIN_VALUE) {
                                    usersSelectActivity.L &= -5;
                                } else if (te5Var.getUid() == -9223372036854775807L) {
                                    usersSelectActivity.L &= -9;
                                }
                            } else if (te5Var.getUid() == Long.MIN_VALUE) {
                                int i2 = usersSelectActivity.L;
                                int i3 = ye7.t5;
                                usersSelectActivity.L = i2 & (-2);
                            } else if (te5Var.getUid() == -9223372036854775807L) {
                                int i4 = usersSelectActivity.L;
                                int i5 = ye7.t5;
                                usersSelectActivity.L = i4 & (-3);
                            } else if (te5Var.getUid() == -9223372036854775806L) {
                                int i6 = usersSelectActivity.L;
                                int i7 = ye7.t5;
                                usersSelectActivity.L = i6 & (-5);
                            } else if (te5Var.getUid() == -9223372036854775805L) {
                                int i8 = usersSelectActivity.L;
                                int i9 = ye7.t5;
                                usersSelectActivity.L = i8 & (-9);
                            } else if (te5Var.getUid() == -9223372036854775804L) {
                                int i10 = usersSelectActivity.L;
                                int i11 = ye7.t5;
                                usersSelectActivity.L = i10 & (-17);
                            } else if (te5Var.getUid() == -9223372036854775803L) {
                                int i12 = usersSelectActivity.L;
                                int i13 = ye7.t5;
                                usersSelectActivity.L = i12 & (-33);
                            } else if (te5Var.getUid() == -9223372036854775802L) {
                                int i14 = usersSelectActivity.L;
                                int i15 = ye7.t5;
                                usersSelectActivity.L = i14 & (-65);
                            } else if (te5Var.getUid() == -9223372036854775801L) {
                                int i16 = usersSelectActivity.L;
                                int i17 = ye7.t5;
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
