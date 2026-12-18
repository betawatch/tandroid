// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l39 extends an9 {
    public final Context c;
    public final /* synthetic */ m39 d;

    public l39(m39 m39Var, Context context) {
        this.d = m39Var;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // gn9
    public final int b() {
        return this.d.e;
    }

    @Override // gn9
    public final int d(int i) {
        m39 m39Var = this.d;
        if (i == m39Var.x) {
            return 4;
        }
        if (i == m39Var.n) {
            return 3;
        }
        if (i == m39Var.f) {
            return 2;
        }
        return (i == m39Var.h || i == m39Var.w) ? 1 : 0;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        String M0;
        m39 m39Var = this.d;
        boolean z = m39Var.H;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 == 0) {
            ov6 ov6Var = (ov6) view;
            if (!z) {
                throw null;
            }
            long keyAt = m39Var.getMessagesController().C0.keyAt(i - m39Var.r);
            ov6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat M02 = m39Var.getMessagesController().M0(Long.valueOf(-keyAt));
                if (M02 != null) {
                    int i3 = M02.participants_count;
                    ov6Var.c(M02, null, i3 != 0 ? on6.G(i3, "Members", new Object[0]) : M02.has_geo ? on6.M0(2131748324, null) : !dg2.t0(M02) ? on6.M0(2131748323, null) : on6.M0(2131748320, null), i != m39Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User X1 = m39Var.getMessagesController().X1(Long.valueOf(keyAt));
            if (X1 != null) {
                if (X1.bot) {
                    M0 = on6.M0(2131753143, null).substring(0, 1).toUpperCase() + on6.M0(2131753143, null).substring(1);
                } else {
                    String str = X1.phone;
                    M0 = (str == null || str.length() == 0) ? on6.M0(2131747438, null) : cyb.i(new StringBuilder("+"), X1.phone, om8.g());
                }
                ov6Var.c(X1, null, M0, i != m39Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            r3c r3cVar = (r3c) view;
            if (i != m39Var.h) {
                if (i == m39Var.w) {
                    r3cVar.setFixedSize(12);
                    r3cVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                r3cVar.setFixedSize(0);
                r3cVar.setText(on6.M0(2131753663, null));
                return;
            } else {
                r3cVar.setFixedSize(8);
                r3cVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            lv6 lv6Var = (lv6) view;
            lv6Var.a(j6c.p6, j6c.o6);
            if (z) {
                lv6Var.b(R.drawable.msg_contact_add, 5, on6.M0(2131753678, null), false);
                return;
            } else {
                on6.M0(2131746476, null);
                throw null;
            }
        }
        if (i2 == 3) {
            qq5 qq5Var = (qq5) view;
            if (i == m39Var.n) {
                if (z) {
                    qq5Var.setText(on6.G(m39Var.getMessagesController().D0, "BlockedUsersCount", new Object[0]));
                } else {
                    qq5Var.setText(on6.M0(2131746448, null));
                }
            }
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                frameLayout = new r3c(context);
            } else if (i == 2) {
                frameLayout = new lv6(context, null);
            } else if (i != 4) {
                qq5 qq5Var = new qq5(this.c, j6c.F6, 21, 11, false, null);
                qq5Var.setHeight(43);
                frameLayout = qq5Var;
            } else {
                b3c b3cVar = new b3c(viewGroup.getContext());
                b3cVar.k(on6.M0(2131747521, null), false);
                b3cVar.g(-1, j6c.j7);
                frameLayout = b3cVar;
            }
        } else {
            ov6 ov6Var = new ov6(this.c, 7, 6, true, null);
            ov6Var.setDelegate(new td8(this, (byte) 18));
            frameLayout = ov6Var;
        }
        return new lm9(frameLayout);
    }
}
