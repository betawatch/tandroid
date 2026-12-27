// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lo5 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ e c;

    public /* synthetic */ lo5(e eVar, byte b) {
        this.a = b;
        this.c = eVar;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        e eVar = this.c;
        switch (b) {
            case 0:
                to5 to5Var = (to5) eVar;
                if (i == 67) {
                    if (keyEvent.getAction() != 0) {
                        if (keyEvent.getAction() == 1 && this.b && !to5Var.e0.isEmpty()) {
                            to5Var.h.c((ap5) w50.g(1, to5Var.e0));
                            to5Var.F0();
                            to5Var.u0();
                            break;
                        }
                    } else {
                        this.b = to5Var.f.r.length() == 0;
                    }
                }
                break;
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) eVar;
                ArrayList arrayList = usersSelectActivity.T;
                if (i == 67) {
                    if (keyEvent.getAction() != 0) {
                        if (keyEvent.getAction() == 1 && this.b && !arrayList.isEmpty()) {
                            ap5 ap5Var = (ap5) w50.g(1, arrayList);
                            usersSelectActivity.b.b(ap5Var);
                            if (usersSelectActivity.y == 2) {
                                if (ap5Var.getUid() == -9223372036854775800L) {
                                    usersSelectActivity.O &= -2;
                                } else if (ap5Var.getUid() == -9223372036854775799L) {
                                    usersSelectActivity.O &= -3;
                                } else if (ap5Var.getUid() == Long.MIN_VALUE) {
                                    usersSelectActivity.O &= -5;
                                } else if (ap5Var.getUid() == -9223372036854775807L) {
                                    usersSelectActivity.O &= -9;
                                }
                            } else if (ap5Var.getUid() == Long.MIN_VALUE) {
                                int i2 = usersSelectActivity.O;
                                int i3 = wp7.A5;
                                usersSelectActivity.O = i2 & (-2);
                            } else if (ap5Var.getUid() == -9223372036854775807L) {
                                int i4 = usersSelectActivity.O;
                                int i5 = wp7.A5;
                                usersSelectActivity.O = i4 & (-3);
                            } else if (ap5Var.getUid() == -9223372036854775806L) {
                                int i6 = usersSelectActivity.O;
                                int i7 = wp7.A5;
                                usersSelectActivity.O = i6 & (-5);
                            } else if (ap5Var.getUid() == -9223372036854775805L) {
                                int i8 = usersSelectActivity.O;
                                int i9 = wp7.A5;
                                usersSelectActivity.O = i8 & (-9);
                            } else if (ap5Var.getUid() == -9223372036854775804L) {
                                int i10 = usersSelectActivity.O;
                                int i11 = wp7.A5;
                                usersSelectActivity.O = i10 & (-17);
                            } else if (ap5Var.getUid() == -9223372036854775803L) {
                                int i12 = usersSelectActivity.O;
                                int i13 = wp7.A5;
                                usersSelectActivity.O = i12 & (-33);
                            } else if (ap5Var.getUid() == -9223372036854775802L) {
                                int i14 = usersSelectActivity.O;
                                int i15 = wp7.A5;
                                usersSelectActivity.O = i14 & (-65);
                            } else if (ap5Var.getUid() == -9223372036854775801L) {
                                int i16 = usersSelectActivity.O;
                                int i17 = wp7.A5;
                                usersSelectActivity.O = i16 & (-129);
                            }
                            usersSelectActivity.l0();
                            usersSelectActivity.i0();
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
