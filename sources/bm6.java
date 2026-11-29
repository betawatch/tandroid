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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bm6 extends t99 {
    public final Context c;
    public final /* synthetic */ cm6 d;

    public bm6(cm6 cm6Var, Context context) {
        this.d = cm6Var;
        this.c = context;
    }

    @Override // aa9
    public final void A(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof ll6) {
            ((ll6) view).a();
        }
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int b = xa9Var.b();
        cm6 cm6Var = this.d;
        if (cm6Var.R == b || cm6Var.y == b) {
            return true;
        }
        if (b >= cm6Var.E && b < cm6Var.F) {
            return true;
        }
        if ((b < cm6Var.I || b >= cm6Var.J) && b != cm6Var.O) {
            return b >= cm6Var.V && b < cm6Var.W;
        }
        return true;
    }

    @Override // aa9
    public final int b() {
        return this.d.Y;
    }

    @Override // aa9
    public final int d(int i) {
        cm6 cm6Var = this.d;
        if (i == cm6Var.r) {
            return 0;
        }
        if (i == cm6Var.s || i == cm6Var.M || i == cm6Var.T || i == cm6Var.Q) {
            return 1;
        }
        if (i == cm6Var.w) {
            return 2;
        }
        if (i == cm6Var.y) {
            return 3;
        }
        if (i == cm6Var.x || i == cm6Var.K || i == cm6Var.N || i == cm6Var.S || i == cm6Var.U) {
            return 4;
        }
        if (i >= cm6Var.E && i < cm6Var.F) {
            return 5;
        }
        if (i >= cm6Var.I && i < cm6Var.J) {
            return 5;
        }
        if (i == cm6Var.G) {
            return 6;
        }
        if (i == cm6Var.L) {
            return 7;
        }
        if (i == cm6Var.O) {
            return 8;
        }
        if (i == cm6Var.P) {
            return 9;
        }
        if (i == cm6Var.R) {
            return 10;
        }
        if (i < cm6Var.V || i >= cm6Var.W) {
            return i == cm6Var.H ? 11 : 1;
        }
        return 10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f2, code lost:
    
        if (r15 == (r0.F - 1)) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0106, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0104, code lost:
    
        if (r15 == (r0.J - 1)) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099  */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        cm6 cm6Var = this.d;
        ArrayList arrayList = cm6Var.j0;
        long j = cm6Var.f;
        long j2 = cm6Var.n;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        boolean z = true;
        if (i3 == 1) {
            fh5 fh5Var = (fh5) view;
            if (i == cm6Var.s) {
                if (cm6Var.p0 && j == aec.h(cm6Var.getAccountInstance().a).n) {
                    fh5Var.setText(nd6.M0(2131746286, null));
                    return;
                } else if (j == aec.h(cm6Var.getAccountInstance().a).n) {
                    fh5Var.setText(nd6.M0(2131752343, null));
                    return;
                } else {
                    fh5Var.setText(nd6.M0(2131747015, null));
                    return;
                }
            }
            if (i == cm6Var.M) {
                fh5Var.setText(nd6.M0(2131745708, null));
                return;
            } else if (i == cm6Var.Q) {
                fh5Var.setText(nd6.M0(2131748602, null));
                return;
            } else {
                if (i == cm6Var.T) {
                    fh5Var.setText(nd6.M0(2131748603, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            g76 g76Var = (g76) view;
            g76Var.setCanEdit(j == aec.h(cm6Var.getAccountInstance().a).n);
            if (cm6Var.p0 && j == aec.h(cm6Var.getAccountInstance().a).n) {
                if (cm6Var.d != null) {
                    g76Var.setLink("https://t.me/" + de2.K(cm6Var.c, false));
                    g76Var.d(0, null, false);
                    g76Var.b(true);
                    return;
                }
                return;
            }
            g76Var.b(!cm6Var.q0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = cm6Var.e;
            if (tL_chatInviteExported2 != null) {
                g76Var.setLink(tL_chatInviteExported2.link);
                g76Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                g76Var.setLink(null);
                g76Var.d(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            l33 l33Var = (l33) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = brb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            asb.x(l33Var, drawable, i4, null, mode);
            asb.x(l33Var, drawable2, brb.k7, null, mode);
            go2 go2Var = new go2(drawable, drawable2);
            String M0 = nd6.M0(2131751646, null);
            boolean z2 = !arrayList.isEmpty();
            l33Var.a.l(M0, false);
            l33Var.b.setImageDrawable(go2Var);
            l33Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = cm6Var.E;
            if (i < i5 || i >= cm6Var.F) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) cm6Var.k0.get(i - cm6Var.I);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            zl6 zl6Var = (zl6) view;
            zl6Var.b(tL_chatInviteExported, i - cm6Var.E);
            zl6Var.I = z;
            return;
        }
        switch (i3) {
            case 9:
                job jobVar = (job) view;
                TLRPC.ChatFull O0 = cm6Var.getMessagesController().O0(j2);
                TLRPC.Chat N0 = cm6Var.getMessagesController().N0(Long.valueOf(j2));
                if (O0 == null || !O0.paid_media_allowed || !de2.V(N0)) {
                    jobVar.setText(nd6.M0(2131752324, null));
                    break;
                } else {
                    jobVar.setText(nd6.M0(2131752323, null));
                    break;
                }
                break;
            case 10:
                ll6 ll6Var = (ll6) view;
                if (i != cm6Var.R) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) cm6Var.n0.get(i - cm6Var.V);
                    TLRPC.User user2 = (TLRPC.User) cm6Var.l0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != cm6Var.W - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            ll6Var.c(user, rw2.m(0, user.first_name, user.last_name), nd6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = cm6Var.getMessagesController().Y1(Long.valueOf(j));
                    i2 = cm6Var.g0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                job jobVar2 = (job) view;
                if (i == cm6Var.H) {
                    TLRPC.ChatFull O02 = cm6Var.getMessagesController().O0(j2);
                    TLRPC.Chat N02 = cm6Var.getMessagesController().N0(Long.valueOf(j2));
                    if (O02 == null || !O02.paid_media_allowed || !de2.V(N02)) {
                        jobVar2.setText(nd6.M0(2131752324, null));
                        break;
                    } else {
                        jobVar2.setText(nd6.M0(2131752323, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        wqb wqbVar;
        wqb wqbVar2;
        cm6 cm6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new fh5(context, 23);
                break;
            case 2:
                g76 g76Var = new g76(this.c, cm6Var, null, true, cm6Var.h);
                g76Var.setPermanent(true);
                g76Var.setDelegate(new am6(this, g76Var));
                view = g76Var;
                break;
            case 3:
                wqbVar = ((e) cm6Var).resourceProvider;
                view = new l33(64, wqbVar, context);
                break;
            case 4:
                view = new kfa(context, (mk9) null);
                break;
            case 5:
                view = new zl6(cm6Var, context);
                break;
            case 6:
                xl4 xl4Var = new xl4(context, null);
                xl4Var.setIsSingleCell(true);
                xl4Var.setViewType(9);
                xl4Var.x = false;
                view = xl4Var;
                break;
            case 7:
                view = new kfa(context, (mk9) null);
                break;
            case 8:
                rpb rpbVar = new rpb(context);
                rpbVar.b(nd6.M0(2131751508, null), false);
                asb.X(rpbVar.getTextView(), brb.p7, null);
                view = rpbVar;
                break;
            case 9:
                view = new job(context);
                break;
            case 10:
                view = new ll6(this.c, 8, 6, false, null);
                break;
            case 11:
                wqbVar2 = ((e) cm6Var).resourceProvider;
                view = new job(context, wqbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new vl6(context), dve.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                asb.X(textView, brb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(nd6.M0(cm6Var.h ? 2131746567 : 2131746568, null));
                b6Var.addView(textView, dve.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return ow6.h(view, view, -1, -2);
    }
}
