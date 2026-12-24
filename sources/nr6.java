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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class nr6 extends ai9 {
    public final Context c;
    public final /* synthetic */ or6 d;

    public nr6(or6 or6Var, Context context) {
        this.d = or6Var;
        this.c = context;
    }

    @Override // gi9
    public final void A(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof xq6) {
            ((xq6) view).a();
        }
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int b = cj9Var.b();
        or6 or6Var = this.d;
        if (or6Var.R == b || or6Var.y == b) {
            return true;
        }
        if (b >= or6Var.E && b < or6Var.F) {
            return true;
        }
        if ((b < or6Var.I || b >= or6Var.J) && b != or6Var.O) {
            return b >= or6Var.V && b < or6Var.W;
        }
        return true;
    }

    @Override // gi9
    public final int b() {
        return this.d.Y;
    }

    @Override // gi9
    public final int d(int i) {
        or6 or6Var = this.d;
        if (i == or6Var.r) {
            return 0;
        }
        if (i == or6Var.s || i == or6Var.M || i == or6Var.T || i == or6Var.Q) {
            return 1;
        }
        if (i == or6Var.w) {
            return 2;
        }
        if (i == or6Var.y) {
            return 3;
        }
        if (i == or6Var.x || i == or6Var.K || i == or6Var.N || i == or6Var.S || i == or6Var.U) {
            return 4;
        }
        if (i >= or6Var.E && i < or6Var.F) {
            return 5;
        }
        if (i >= or6Var.I && i < or6Var.J) {
            return 5;
        }
        if (i == or6Var.G) {
            return 6;
        }
        if (i == or6Var.L) {
            return 7;
        }
        if (i == or6Var.O) {
            return 8;
        }
        if (i == or6Var.P) {
            return 9;
        }
        if (i == or6Var.R) {
            return 10;
        }
        if (i < or6Var.V || i >= or6Var.W) {
            return i == or6Var.H ? 11 : 1;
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
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        or6 or6Var = this.d;
        ArrayList arrayList = or6Var.j0;
        long j = or6Var.f;
        long j2 = or6Var.n;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        boolean z = true;
        if (i3 == 1) {
            jm5 jm5Var = (jm5) view;
            if (i == or6Var.s) {
                if (or6Var.p0 && j == znc.h(or6Var.getAccountInstance().a).n) {
                    jm5Var.setText(wi6.M0(2131746183, null));
                    return;
                } else if (j == znc.h(or6Var.getAccountInstance().a).n) {
                    jm5Var.setText(wi6.M0(2131752366, null));
                    return;
                } else {
                    jm5Var.setText(wi6.M0(2131746913, null));
                    return;
                }
            }
            if (i == or6Var.M) {
                jm5Var.setText(wi6.M0(2131745602, null));
                return;
            } else if (i == or6Var.Q) {
                jm5Var.setText(wi6.M0(2131748549, null));
                return;
            } else {
                if (i == or6Var.T) {
                    jm5Var.setText(wi6.M0(2131748550, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            oc6 oc6Var = (oc6) view;
            oc6Var.setCanEdit(j == znc.h(or6Var.getAccountInstance().a).n);
            if (or6Var.p0 && j == znc.h(or6Var.getAccountInstance().a).n) {
                if (or6Var.d != null) {
                    oc6Var.setLink("https://t.me/" + bf2.K(or6Var.c, false));
                    oc6Var.e(0, null, false);
                    oc6Var.b(true);
                    return;
                }
                return;
            }
            oc6Var.b(!or6Var.q0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = or6Var.e;
            if (tL_chatInviteExported2 != null) {
                oc6Var.setLink(tL_chatInviteExported2.link);
                oc6Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                oc6Var.setLink(null);
                oc6Var.e(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            u43 u43Var = (u43) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = p0c.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            r1c.x(u43Var, drawable, i4, null, mode);
            r1c.x(u43Var, drawable2, p0c.e7, null, mode);
            jp2 jp2Var = new jp2(drawable, drawable2);
            String M0 = wi6.M0(2131751669, null);
            boolean z2 = !arrayList.isEmpty();
            u43Var.a.l(M0, false);
            u43Var.b.setImageDrawable(jp2Var);
            u43Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = or6Var.E;
            if (i < i5 || i >= or6Var.F) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) or6Var.k0.get(i - or6Var.I);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            lr6 lr6Var = (lr6) view;
            lr6Var.b(tL_chatInviteExported, i - or6Var.E);
            lr6Var.I = z;
            return;
        }
        switch (i3) {
            case 9:
                wxb wxbVar = (wxb) view;
                TLRPC.ChatFull N0 = or6Var.getMessagesController().N0(j2);
                TLRPC.Chat M02 = or6Var.getMessagesController().M0(Long.valueOf(j2));
                if (N0 == null || !N0.paid_media_allowed || !bf2.V(M02)) {
                    wxbVar.setText(wi6.M0(2131752347, null));
                    break;
                } else {
                    wxbVar.setText(wi6.M0(2131752346, null));
                    break;
                }
                break;
            case 10:
                xq6 xq6Var = (xq6) view;
                if (i != or6Var.R) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) or6Var.n0.get(i - or6Var.V);
                    TLRPC.User user2 = (TLRPC.User) or6Var.l0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != or6Var.W - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            xq6Var.c(user, yx2.m(0, user.first_name, user.last_name), wi6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = or6Var.getMessagesController().Z1(Long.valueOf(j));
                    i2 = or6Var.g0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                wxb wxbVar2 = (wxb) view;
                if (i == or6Var.H) {
                    TLRPC.ChatFull N02 = or6Var.getMessagesController().N0(j2);
                    TLRPC.Chat M03 = or6Var.getMessagesController().M0(Long.valueOf(j2));
                    if (N02 == null || !N02.paid_media_allowed || !bf2.V(M03)) {
                        wxbVar2.setText(wi6.M0(2131752347, null));
                        break;
                    } else {
                        wxbVar2.setText(wi6.M0(2131752346, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        k0c k0cVar;
        k0c k0cVar2;
        or6 or6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new jm5(context, 23);
                break;
            case 2:
                oc6 oc6Var = new oc6(this.c, or6Var, null, true, or6Var.h);
                oc6Var.setPermanent(true);
                oc6Var.setDelegate(new mr6(this, oc6Var));
                view = oc6Var;
                break;
            case 3:
                k0cVar = ((e) or6Var).resourceProvider;
                view = new u43(64, k0cVar, context);
                break;
            case 4:
                view = new aoa(context, (nu9) null);
                break;
            case 5:
                view = new lr6(or6Var, context);
                break;
            case 6:
                po4 po4Var = new po4(context, null);
                po4Var.setIsSingleCell(true);
                po4Var.setViewType(9);
                po4Var.x = false;
                view = po4Var;
                break;
            case 7:
                view = new aoa(context, (nu9) null);
                break;
            case 8:
                fzb fzbVar = new fzb(context);
                fzbVar.b(wi6.M0(2131751531, null), false);
                r1c.X(fzbVar.getTextView(), p0c.j7, null);
                view = fzbVar;
                break;
            case 9:
                view = new wxb(context);
                break;
            case 10:
                view = new xq6(8, 6, null, this.c, false);
                break;
            case 11:
                k0cVar2 = ((e) or6Var).resourceProvider;
                view = new wxb(context, k0cVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new hr6(context), n6f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                r1c.X(textView, p0c.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(wi6.M0(or6Var.h ? 2131746464 : 2131746465, null));
                b6Var.addView(textView, n6f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return j47.h(view, view, -1, -2);
    }
}
