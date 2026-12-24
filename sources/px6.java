// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class px6 extends to9 {
    public final Context c;
    public final /* synthetic */ qx6 d;

    public px6(qx6 qx6Var, Context context) {
        this.d = qx6Var;
        this.c = context;
    }

    @Override // zo9
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof yw6) {
            ((yw6) view).a();
        }
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int b = vp9Var.b();
        qx6 qx6Var = this.d;
        if (qx6Var.U == b || qx6Var.y == b) {
            return true;
        }
        if (b >= qx6Var.H && b < qx6Var.I) {
            return true;
        }
        if ((b < qx6Var.L || b >= qx6Var.M) && b != qx6Var.R) {
            return b >= qx6Var.Y && b < qx6Var.Z;
        }
        return true;
    }

    @Override // zo9
    public final int b() {
        return this.d.b0;
    }

    @Override // zo9
    public final int d(int i) {
        qx6 qx6Var = this.d;
        if (i == qx6Var.r) {
            return 0;
        }
        if (i == qx6Var.s || i == qx6Var.P || i == qx6Var.W || i == qx6Var.T) {
            return 1;
        }
        if (i == qx6Var.w) {
            return 2;
        }
        if (i == qx6Var.y) {
            return 3;
        }
        if (i == qx6Var.x || i == qx6Var.N || i == qx6Var.Q || i == qx6Var.V || i == qx6Var.X) {
            return 4;
        }
        if (i >= qx6Var.H && i < qx6Var.I) {
            return 5;
        }
        if (i >= qx6Var.L && i < qx6Var.M) {
            return 5;
        }
        if (i == qx6Var.J) {
            return 6;
        }
        if (i == qx6Var.O) {
            return 7;
        }
        if (i == qx6Var.R) {
            return 8;
        }
        if (i == qx6Var.S) {
            return 9;
        }
        if (i == qx6Var.U) {
            return 10;
        }
        if (i < qx6Var.Y || i >= qx6Var.Z) {
            return i == qx6Var.K ? 11 : 1;
        }
        return 10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f2, code lost:
    
        if (r15 == (r0.I - 1)) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0106, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0104, code lost:
    
        if (r15 == (r0.M - 1)) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099  */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        qx6 qx6Var = this.d;
        ArrayList arrayList = qx6Var.m0;
        long j = qx6Var.f;
        long j2 = qx6Var.n;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        boolean z = true;
        if (i3 == 1) {
            xr5 xr5Var = (xr5) view;
            if (i == qx6Var.s) {
                if (qx6Var.s0 && j == hwc.h(qx6Var.getAccountInstance().a).n) {
                    xr5Var.setText(xo6.M0(2131746152, null));
                    return;
                } else if (j == hwc.h(qx6Var.getAccountInstance().a).n) {
                    xr5Var.setText(xo6.M0(2131752334, null));
                    return;
                } else {
                    xr5Var.setText(xo6.M0(2131746882, null));
                    return;
                }
            }
            if (i == qx6Var.P) {
                xr5Var.setText(xo6.M0(2131745571, null));
                return;
            } else if (i == qx6Var.T) {
                xr5Var.setText(xo6.M0(2131748516, null));
                return;
            } else {
                if (i == qx6Var.W) {
                    xr5Var.setText(xo6.M0(2131748517, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            pi6 pi6Var = (pi6) view;
            pi6Var.setCanEdit(j == hwc.h(qx6Var.getAccountInstance().a).n);
            if (qx6Var.s0 && j == hwc.h(qx6Var.getAccountInstance().a).n) {
                if (qx6Var.d != null) {
                    pi6Var.setLink("https://t.me/" + hh2.K(qx6Var.c, false));
                    pi6Var.e(0, null, false);
                    pi6Var.b(true);
                    return;
                }
                return;
            }
            pi6Var.b(!qx6Var.t0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qx6Var.e;
            if (tL_chatInviteExported2 != null) {
                pi6Var.setLink(tL_chatInviteExported2.link);
                pi6Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                pi6Var.setLink(null);
                pi6Var.e(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            g73 g73Var = (g73) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = l8c.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            n9c.x(g73Var, drawable, i4, null, mode);
            n9c.x(g73Var, drawable2, l8c.e7, null, mode);
            sr2 sr2Var = new sr2(drawable, drawable2);
            String M0 = xo6.M0(2131751636, null);
            boolean z2 = !arrayList.isEmpty();
            g73Var.a.l(M0, false);
            g73Var.b.setImageDrawable(sr2Var);
            g73Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = qx6Var.H;
            if (i < i5 || i >= qx6Var.I) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) qx6Var.n0.get(i - qx6Var.L);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            nx6 nx6Var = (nx6) view;
            nx6Var.b(tL_chatInviteExported, i - qx6Var.H);
            nx6Var.L = z;
            return;
        }
        switch (i3) {
            case 9:
                s5c s5cVar = (s5c) view;
                TLRPC.ChatFull O0 = qx6Var.getMessagesController().O0(j2);
                TLRPC.Chat N0 = qx6Var.getMessagesController().N0(Long.valueOf(j2));
                if (O0 == null || !O0.paid_media_allowed || !hh2.V(N0)) {
                    s5cVar.setText(xo6.M0(2131752315, null));
                    break;
                } else {
                    s5cVar.setText(xo6.M0(2131752314, null));
                    break;
                }
                break;
            case 10:
                yw6 yw6Var = (yw6) view;
                if (i != qx6Var.U) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) qx6Var.q0.get(i - qx6Var.Y);
                    TLRPC.User user2 = (TLRPC.User) qx6Var.o0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != qx6Var.Z - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            yw6Var.c(user, j03.m(0, user.first_name, user.last_name), xo6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = qx6Var.getMessagesController().a2(Long.valueOf(j));
                    i2 = qx6Var.j0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                s5c s5cVar2 = (s5c) view;
                if (i == qx6Var.K) {
                    TLRPC.ChatFull O02 = qx6Var.getMessagesController().O0(j2);
                    TLRPC.Chat N02 = qx6Var.getMessagesController().N0(Long.valueOf(j2));
                    if (O02 == null || !O02.paid_media_allowed || !hh2.V(N02)) {
                        s5cVar2.setText(xo6.M0(2131752315, null));
                        break;
                    } else {
                        s5cVar2.setText(xo6.M0(2131752314, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        h8c h8cVar;
        h8c h8cVar2;
        qx6 qx6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new xr5(context, 23);
                break;
            case 2:
                pi6 pi6Var = new pi6(this.c, qx6Var, null, true, qx6Var.h);
                pi6Var.setPermanent(true);
                pi6Var.setDelegate(new ox6(this, pi6Var));
                view = pi6Var;
                break;
            case 3:
                h8cVar = ((e) qx6Var).resourceProvider;
                view = new g73(64, h8cVar, context);
                break;
            case 4:
                view = new qva(context, (dg9) null);
                break;
            case 5:
                view = new nx6(qx6Var, context);
                break;
            case 6:
                pt4 pt4Var = new pt4(context, null);
                pt4Var.setIsSingleCell(true);
                pt4Var.setViewType(9);
                pt4Var.x = false;
                view = pt4Var;
                break;
            case 7:
                view = new qva(context, (dg9) null);
                break;
            case 8:
                b7c b7cVar = new b7c(context);
                b7cVar.b(xo6.M0(2131751498, null), false);
                n9c.X(b7cVar.getTextView(), l8c.j7, null);
                view = b7cVar;
                break;
            case 9:
                view = new s5c(context);
                break;
            case 10:
                view = new yw6(8, 6, null, this.c, false);
                break;
            case 11:
                h8cVar2 = ((e) qx6Var).resourceProvider;
                view = new s5c(context, h8cVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new ix6(context), mgf.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                n9c.X(textView, l8c.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(xo6.M0(qx6Var.h ? 2131746433 : 2131746434, null));
                b6Var.addView(textView, mgf.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return yz6.g(view, view, -1, -2);
    }
}
