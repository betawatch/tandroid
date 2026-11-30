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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class km6 extends qa9 {
    public final Context c;
    public final /* synthetic */ lm6 d;

    public km6(lm6 lm6Var, Context context) {
        this.d = lm6Var;
        this.c = context;
    }

    @Override // xa9
    public final void A(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof ul6) {
            ((ul6) view).a();
        }
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int b = ub9Var.b();
        lm6 lm6Var = this.d;
        if (lm6Var.R == b || lm6Var.y == b) {
            return true;
        }
        if (b >= lm6Var.E && b < lm6Var.F) {
            return true;
        }
        if ((b < lm6Var.I || b >= lm6Var.J) && b != lm6Var.O) {
            return b >= lm6Var.V && b < lm6Var.W;
        }
        return true;
    }

    @Override // xa9
    public final int b() {
        return this.d.Y;
    }

    @Override // xa9
    public final int d(int i) {
        lm6 lm6Var = this.d;
        if (i == lm6Var.r) {
            return 0;
        }
        if (i == lm6Var.s || i == lm6Var.M || i == lm6Var.T || i == lm6Var.Q) {
            return 1;
        }
        if (i == lm6Var.w) {
            return 2;
        }
        if (i == lm6Var.y) {
            return 3;
        }
        if (i == lm6Var.x || i == lm6Var.K || i == lm6Var.N || i == lm6Var.S || i == lm6Var.U) {
            return 4;
        }
        if (i >= lm6Var.E && i < lm6Var.F) {
            return 5;
        }
        if (i >= lm6Var.I && i < lm6Var.J) {
            return 5;
        }
        if (i == lm6Var.G) {
            return 6;
        }
        if (i == lm6Var.L) {
            return 7;
        }
        if (i == lm6Var.O) {
            return 8;
        }
        if (i == lm6Var.P) {
            return 9;
        }
        if (i == lm6Var.R) {
            return 10;
        }
        if (i < lm6Var.V || i >= lm6Var.W) {
            return i == lm6Var.H ? 11 : 1;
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
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        lm6 lm6Var = this.d;
        ArrayList arrayList = lm6Var.j0;
        long j = lm6Var.f;
        long j2 = lm6Var.n;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        boolean z = true;
        if (i3 == 1) {
            oh5 oh5Var = (oh5) view;
            if (i == lm6Var.s) {
                if (lm6Var.p0 && j == wec.h(lm6Var.getAccountInstance().a).n) {
                    oh5Var.setText(xd6.M0(2131746310, null));
                    return;
                } else if (j == wec.h(lm6Var.getAccountInstance().a).n) {
                    oh5Var.setText(xd6.M0(2131752367, null));
                    return;
                } else {
                    oh5Var.setText(xd6.M0(2131747039, null));
                    return;
                }
            }
            if (i == lm6Var.M) {
                oh5Var.setText(xd6.M0(2131745732, null));
                return;
            } else if (i == lm6Var.Q) {
                oh5Var.setText(xd6.M0(2131748626, null));
                return;
            } else {
                if (i == lm6Var.T) {
                    oh5Var.setText(xd6.M0(2131748627, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            p76 p76Var = (p76) view;
            p76Var.setCanEdit(j == wec.h(lm6Var.getAccountInstance().a).n);
            if (lm6Var.p0 && j == wec.h(lm6Var.getAccountInstance().a).n) {
                if (lm6Var.d != null) {
                    p76Var.setLink("https://t.me/" + gd2.K(lm6Var.c, false));
                    p76Var.d(0, null, false);
                    p76Var.b(true);
                    return;
                }
                return;
            }
            p76Var.b(!lm6Var.q0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = lm6Var.e;
            if (tL_chatInviteExported2 != null) {
                p76Var.setLink(tL_chatInviteExported2.link);
                p76Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                p76Var.setLink(null);
                p76Var.d(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            p23 p23Var = (p23) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = xrb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            vsb.x(p23Var, drawable, i4, null, mode);
            vsb.x(p23Var, drawable2, xrb.k7, null, mode);
            jn2 jn2Var = new jn2(drawable, drawable2);
            String M0 = xd6.M0(2131751670, null);
            boolean z2 = !arrayList.isEmpty();
            p23Var.a.l(M0, false);
            p23Var.b.setImageDrawable(jn2Var);
            p23Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = lm6Var.E;
            if (i < i5 || i >= lm6Var.F) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) lm6Var.k0.get(i - lm6Var.I);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            im6 im6Var = (im6) view;
            im6Var.b(tL_chatInviteExported, i - lm6Var.E);
            im6Var.I = z;
            return;
        }
        switch (i3) {
            case 9:
                fpb fpbVar = (fpb) view;
                TLRPC.ChatFull N0 = lm6Var.getMessagesController().N0(j2);
                TLRPC.Chat M02 = lm6Var.getMessagesController().M0(Long.valueOf(j2));
                if (N0 == null || !N0.paid_media_allowed || !gd2.V(M02)) {
                    fpbVar.setText(xd6.M0(2131752348, null));
                    break;
                } else {
                    fpbVar.setText(xd6.M0(2131752347, null));
                    break;
                }
                break;
            case 10:
                ul6 ul6Var = (ul6) view;
                if (i != lm6Var.R) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) lm6Var.n0.get(i - lm6Var.V);
                    TLRPC.User user2 = (TLRPC.User) lm6Var.l0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != lm6Var.W - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            ul6Var.c(user, wv2.m(0, user.first_name, user.last_name), xd6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = lm6Var.getMessagesController().X1(Long.valueOf(j));
                    i2 = lm6Var.g0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                fpb fpbVar2 = (fpb) view;
                if (i == lm6Var.H) {
                    TLRPC.ChatFull N02 = lm6Var.getMessagesController().N0(j2);
                    TLRPC.Chat M03 = lm6Var.getMessagesController().M0(Long.valueOf(j2));
                    if (N02 == null || !N02.paid_media_allowed || !gd2.V(M03)) {
                        fpbVar2.setText(xd6.M0(2131752348, null));
                        break;
                    } else {
                        fpbVar2.setText(xd6.M0(2131752347, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        trb trbVar;
        trb trbVar2;
        lm6 lm6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new oh5(context, 23);
                break;
            case 2:
                p76 p76Var = new p76(this.c, lm6Var, null, true, lm6Var.h);
                p76Var.setPermanent(true);
                p76Var.setDelegate(new jm6(this, p76Var));
                view = p76Var;
                break;
            case 3:
                trbVar = ((e) lm6Var).resourceProvider;
                view = new p23(64, trbVar, context);
                break;
            case 4:
                view = new kga(context, (jl9) null);
                break;
            case 5:
                view = new im6(lm6Var, context);
                break;
            case 6:
                ul4 ul4Var = new ul4(context, null);
                ul4Var.setIsSingleCell(true);
                ul4Var.setViewType(9);
                ul4Var.x = false;
                view = ul4Var;
                break;
            case 7:
                view = new kga(context, (jl9) null);
                break;
            case 8:
                oqb oqbVar = new oqb(context);
                oqbVar.b(xd6.M0(2131751532, null), false);
                vsb.X(oqbVar.getTextView(), xrb.p7, null);
                view = oqbVar;
                break;
            case 9:
                view = new fpb(context);
                break;
            case 10:
                view = new ul6(this.c, 8, 6, false, null);
                break;
            case 11:
                trbVar2 = ((e) lm6Var).resourceProvider;
                view = new fpb(context, trbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new em6(context), rwe.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                vsb.X(textView, xrb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(xd6.M0(lm6Var.h ? 2131746591 : 2131746592, null));
                b6Var.addView(textView, rwe.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return uv6.h(view, view, -1, -2);
    }
}
