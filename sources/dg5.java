// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dg5 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ e c;

    public /* synthetic */ dg5(e eVar, byte b) {
        this.a = b;
        this.c = eVar;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        e eVar = this.c;
        switch (b) {
            case 0:
                lg5 lg5Var = (lg5) eVar;
                if (i == 67) {
                    if (keyEvent.getAction() != 0) {
                        if (keyEvent.getAction() == 1 && this.b && !lg5Var.b0.isEmpty()) {
                            lg5Var.h.c((tg5) z00.g(1, lg5Var.b0));
                            lg5Var.x0();
                            lg5Var.m0();
                            break;
                        }
                    } else {
                        this.b = lg5Var.f.r.length() == 0;
                    }
                }
                break;
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) eVar;
                ArrayList arrayList = usersSelectActivity.Q;
                if (i == 67) {
                    if (keyEvent.getAction() != 0) {
                        if (keyEvent.getAction() == 1 && this.b && !arrayList.isEmpty()) {
                            tg5 tg5Var = (tg5) z00.g(1, arrayList);
                            usersSelectActivity.b.b(tg5Var);
                            if (usersSelectActivity.y == 2) {
                                if (tg5Var.getUid() == -9223372036854775800L) {
                                    usersSelectActivity.L &= -2;
                                } else if (tg5Var.getUid() == -9223372036854775799L) {
                                    usersSelectActivity.L &= -3;
                                } else if (tg5Var.getUid() == Long.MIN_VALUE) {
                                    usersSelectActivity.L &= -5;
                                } else if (tg5Var.getUid() == -9223372036854775807L) {
                                    usersSelectActivity.L &= -9;
                                }
                            } else if (tg5Var.getUid() == Long.MIN_VALUE) {
                                int i2 = usersSelectActivity.L;
                                int i3 = yg7.s5;
                                usersSelectActivity.L = i2 & (-2);
                            } else if (tg5Var.getUid() == -9223372036854775807L) {
                                int i4 = usersSelectActivity.L;
                                int i5 = yg7.s5;
                                usersSelectActivity.L = i4 & (-3);
                            } else if (tg5Var.getUid() == -9223372036854775806L) {
                                int i6 = usersSelectActivity.L;
                                int i7 = yg7.s5;
                                usersSelectActivity.L = i6 & (-5);
                            } else if (tg5Var.getUid() == -9223372036854775805L) {
                                int i8 = usersSelectActivity.L;
                                int i9 = yg7.s5;
                                usersSelectActivity.L = i8 & (-9);
                            } else if (tg5Var.getUid() == -9223372036854775804L) {
                                int i10 = usersSelectActivity.L;
                                int i11 = yg7.s5;
                                usersSelectActivity.L = i10 & (-17);
                            } else if (tg5Var.getUid() == -9223372036854775803L) {
                                int i12 = usersSelectActivity.L;
                                int i13 = yg7.s5;
                                usersSelectActivity.L = i12 & (-33);
                            } else if (tg5Var.getUid() == -9223372036854775802L) {
                                int i14 = usersSelectActivity.L;
                                int i15 = yg7.s5;
                                usersSelectActivity.L = i14 & (-65);
                            } else if (tg5Var.getUid() == -9223372036854775801L) {
                                int i16 = usersSelectActivity.L;
                                int i17 = yg7.s5;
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
