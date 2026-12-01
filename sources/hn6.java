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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class hn6 extends tb9 {
    public final Context c;
    public final /* synthetic */ in6 d;

    public hn6(in6 in6Var, Context context) {
        this.d = in6Var;
        this.c = context;
    }

    @Override // cc9
    public final void A(zc9 zc9Var) {
        View view = zc9Var.a;
        if (view instanceof rm6) {
            ((rm6) view).a();
        }
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int b = zc9Var.b();
        in6 in6Var = this.d;
        if (in6Var.R == b || in6Var.y == b) {
            return true;
        }
        if (b >= in6Var.E && b < in6Var.F) {
            return true;
        }
        if ((b < in6Var.I || b >= in6Var.J) && b != in6Var.O) {
            return b >= in6Var.V && b < in6Var.W;
        }
        return true;
    }

    @Override // cc9
    public final int b() {
        return this.d.Y;
    }

    @Override // cc9
    public final int d(int i) {
        in6 in6Var = this.d;
        if (i == in6Var.r) {
            return 0;
        }
        if (i == in6Var.s || i == in6Var.M || i == in6Var.T || i == in6Var.Q) {
            return 1;
        }
        if (i == in6Var.w) {
            return 2;
        }
        if (i == in6Var.y) {
            return 3;
        }
        if (i == in6Var.x || i == in6Var.K || i == in6Var.N || i == in6Var.S || i == in6Var.U) {
            return 4;
        }
        if (i >= in6Var.E && i < in6Var.F) {
            return 5;
        }
        if (i >= in6Var.I && i < in6Var.J) {
            return 5;
        }
        if (i == in6Var.G) {
            return 6;
        }
        if (i == in6Var.L) {
            return 7;
        }
        if (i == in6Var.O) {
            return 8;
        }
        if (i == in6Var.P) {
            return 9;
        }
        if (i == in6Var.R) {
            return 10;
        }
        if (i < in6Var.V || i >= in6Var.W) {
            return i == in6Var.H ? 11 : 1;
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
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        in6 in6Var = this.d;
        ArrayList arrayList = in6Var.j0;
        long j = in6Var.f;
        long j2 = in6Var.n;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        boolean z = true;
        if (i3 == 1) {
            li5 li5Var = (li5) view;
            if (i == in6Var.s) {
                if (in6Var.p0 && j == dgc.h(in6Var.getAccountInstance().a).n) {
                    li5Var.setText(ue6.M0(2131746308, null));
                    return;
                } else if (j == dgc.h(in6Var.getAccountInstance().a).n) {
                    li5Var.setText(ue6.M0(2131752367, null));
                    return;
                } else {
                    li5Var.setText(ue6.M0(2131747037, null));
                    return;
                }
            }
            if (i == in6Var.M) {
                li5Var.setText(ue6.M0(2131745730, null));
                return;
            } else if (i == in6Var.Q) {
                li5Var.setText(ue6.M0(2131748626, null));
                return;
            } else {
                if (i == in6Var.T) {
                    li5Var.setText(ue6.M0(2131748627, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            l86 l86Var = (l86) view;
            l86Var.setCanEdit(j == dgc.h(in6Var.getAccountInstance().a).n);
            if (in6Var.p0 && j == dgc.h(in6Var.getAccountInstance().a).n) {
                if (in6Var.d != null) {
                    l86Var.setLink("https://t.me/" + ae2.K(in6Var.c, false));
                    l86Var.d(0, null, false);
                    l86Var.b(true);
                    return;
                }
                return;
            }
            l86Var.b(!in6Var.q0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = in6Var.e;
            if (tL_chatInviteExported2 != null) {
                l86Var.setLink(tL_chatInviteExported2.link);
                l86Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                l86Var.setLink(null);
                l86Var.d(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            j33 j33Var = (j33) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = etb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            cub.x(j33Var, drawable, i4, null, mode);
            cub.x(j33Var, drawable2, etb.k7, null, mode);
            co2 co2Var = new co2(drawable, drawable2);
            String M0 = ue6.M0(2131751670, null);
            boolean z2 = !arrayList.isEmpty();
            j33Var.a.l(M0, false);
            j33Var.b.setImageDrawable(co2Var);
            j33Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = in6Var.E;
            if (i < i5 || i >= in6Var.F) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) in6Var.k0.get(i - in6Var.I);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            fn6 fn6Var = (fn6) view;
            fn6Var.b(tL_chatInviteExported, i - in6Var.E);
            fn6Var.I = z;
            return;
        }
        switch (i3) {
            case 9:
                nqb nqbVar = (nqb) view;
                TLRPC.ChatFull N0 = in6Var.getMessagesController().N0(j2);
                TLRPC.Chat M02 = in6Var.getMessagesController().M0(Long.valueOf(j2));
                if (N0 == null || !N0.paid_media_allowed || !ae2.V(M02)) {
                    nqbVar.setText(ue6.M0(2131752348, null));
                    break;
                } else {
                    nqbVar.setText(ue6.M0(2131752347, null));
                    break;
                }
                break;
            case 10:
                rm6 rm6Var = (rm6) view;
                if (i != in6Var.R) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) in6Var.n0.get(i - in6Var.V);
                    TLRPC.User user2 = (TLRPC.User) in6Var.l0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != in6Var.W - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            rm6Var.c(user, pw2.m(0, user.first_name, user.last_name), ue6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = in6Var.getMessagesController().X1(Long.valueOf(j));
                    i2 = in6Var.g0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                nqb nqbVar2 = (nqb) view;
                if (i == in6Var.H) {
                    TLRPC.ChatFull N02 = in6Var.getMessagesController().N0(j2);
                    TLRPC.Chat M03 = in6Var.getMessagesController().M0(Long.valueOf(j2));
                    if (N02 == null || !N02.paid_media_allowed || !ae2.V(M03)) {
                        nqbVar2.setText(ue6.M0(2131752348, null));
                        break;
                    } else {
                        nqbVar2.setText(ue6.M0(2131752347, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        atb atbVar;
        atb atbVar2;
        in6 in6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new li5(context, 23);
                break;
            case 2:
                l86 l86Var = new l86(this.c, in6Var, null, true, in6Var.h);
                l86Var.setPermanent(true);
                l86Var.setDelegate(new gn6(this, l86Var));
                view = l86Var;
                break;
            case 3:
                atbVar = ((e) in6Var).resourceProvider;
                view = new j33(64, atbVar, context);
                break;
            case 4:
                view = new pha(context, (nm9) null);
                break;
            case 5:
                view = new fn6(in6Var, context);
                break;
            case 6:
                rm4 rm4Var = new rm4(context, null);
                rm4Var.setIsSingleCell(true);
                rm4Var.setViewType(9);
                rm4Var.x = false;
                view = rm4Var;
                break;
            case 7:
                view = new pha(context, (nm9) null);
                break;
            case 8:
                vrb vrbVar = new vrb(context);
                vrbVar.b(ue6.M0(2131751532, null), false);
                cub.X(vrbVar.getTextView(), etb.p7, null);
                view = vrbVar;
                break;
            case 9:
                view = new nqb(context);
                break;
            case 10:
                view = new rm6(this.c, 8, 6, false, null);
                break;
            case 11:
                atbVar2 = ((e) in6Var).resourceProvider;
                view = new nqb(context, atbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new bn6(context), vxe.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                cub.X(textView, etb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(ue6.M0(in6Var.h ? 2131746589 : 2131746590, null));
                b6Var.addView(textView, vxe.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return rw6.h(view, view, -1, -2);
    }
}
