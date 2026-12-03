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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class bo6 extends lc9 {
    public final Context c;
    public final /* synthetic */ co6 d;

    public bo6(co6 co6Var, Context context) {
        this.d = co6Var;
        this.c = context;
    }

    @Override // sc9
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof ln6) {
            ((ln6) view).a();
        }
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int b = pd9Var.b();
        co6 co6Var = this.d;
        if (co6Var.R == b || co6Var.y == b) {
            return true;
        }
        if (b >= co6Var.E && b < co6Var.F) {
            return true;
        }
        if ((b < co6Var.I || b >= co6Var.J) && b != co6Var.O) {
            return b >= co6Var.V && b < co6Var.W;
        }
        return true;
    }

    @Override // sc9
    public final int b() {
        return this.d.Y;
    }

    @Override // sc9
    public final int d(int i) {
        co6 co6Var = this.d;
        if (i == co6Var.r) {
            return 0;
        }
        if (i == co6Var.s || i == co6Var.M || i == co6Var.T || i == co6Var.Q) {
            return 1;
        }
        if (i == co6Var.w) {
            return 2;
        }
        if (i == co6Var.y) {
            return 3;
        }
        if (i == co6Var.x || i == co6Var.K || i == co6Var.N || i == co6Var.S || i == co6Var.U) {
            return 4;
        }
        if (i >= co6Var.E && i < co6Var.F) {
            return 5;
        }
        if (i >= co6Var.I && i < co6Var.J) {
            return 5;
        }
        if (i == co6Var.G) {
            return 6;
        }
        if (i == co6Var.L) {
            return 7;
        }
        if (i == co6Var.O) {
            return 8;
        }
        if (i == co6Var.P) {
            return 9;
        }
        if (i == co6Var.R) {
            return 10;
        }
        if (i < co6Var.V || i >= co6Var.W) {
            return i == co6Var.H ? 11 : 1;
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
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        co6 co6Var = this.d;
        ArrayList arrayList = co6Var.j0;
        long j = co6Var.f;
        long j2 = co6Var.n;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        boolean z = true;
        if (i3 == 1) {
            gj5 gj5Var = (gj5) view;
            if (i == co6Var.s) {
                if (co6Var.p0 && j == ygc.h(co6Var.getAccountInstance().a).n) {
                    gj5Var.setText(pf6.M0(2131746305, null));
                    return;
                } else if (j == ygc.h(co6Var.getAccountInstance().a).n) {
                    gj5Var.setText(pf6.M0(2131752367, null));
                    return;
                } else {
                    gj5Var.setText(pf6.M0(2131747034, null));
                    return;
                }
            }
            if (i == co6Var.M) {
                gj5Var.setText(pf6.M0(2131745727, null));
                return;
            } else if (i == co6Var.Q) {
                gj5Var.setText(pf6.M0(2131748623, null));
                return;
            } else {
                if (i == co6Var.T) {
                    gj5Var.setText(pf6.M0(2131748624, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            g96 g96Var = (g96) view;
            g96Var.setCanEdit(j == ygc.h(co6Var.getAccountInstance().a).n);
            if (co6Var.p0 && j == ygc.h(co6Var.getAccountInstance().a).n) {
                if (co6Var.d != null) {
                    g96Var.setLink("https://t.me/" + ne2.K(co6Var.c, false));
                    g96Var.d(0, null, false);
                    g96Var.b(true);
                    return;
                }
                return;
            }
            g96Var.b(!co6Var.q0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = co6Var.e;
            if (tL_chatInviteExported2 != null) {
                g96Var.setLink(tL_chatInviteExported2.link);
                g96Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                g96Var.setLink(null);
                g96Var.d(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            c43 c43Var = (c43) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = xtb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            vub.x(c43Var, drawable, i4, null, mode);
            vub.x(c43Var, drawable2, xtb.k7, null, mode);
            po2 po2Var = new po2(drawable, drawable2);
            String M0 = pf6.M0(2131751670, null);
            boolean z2 = !arrayList.isEmpty();
            c43Var.a.l(M0, false);
            c43Var.b.setImageDrawable(po2Var);
            c43Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = co6Var.E;
            if (i < i5 || i >= co6Var.F) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) co6Var.k0.get(i - co6Var.I);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            zn6 zn6Var = (zn6) view;
            zn6Var.b(tL_chatInviteExported, i - co6Var.E);
            zn6Var.I = z;
            return;
        }
        switch (i3) {
            case 9:
                grb grbVar = (grb) view;
                TLRPC.ChatFull N0 = co6Var.getMessagesController().N0(j2);
                TLRPC.Chat M02 = co6Var.getMessagesController().M0(Long.valueOf(j2));
                if (N0 == null || !N0.paid_media_allowed || !ne2.V(M02)) {
                    grbVar.setText(pf6.M0(2131752348, null));
                    break;
                } else {
                    grbVar.setText(pf6.M0(2131752347, null));
                    break;
                }
                break;
            case 10:
                ln6 ln6Var = (ln6) view;
                if (i != co6Var.R) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) co6Var.n0.get(i - co6Var.V);
                    TLRPC.User user2 = (TLRPC.User) co6Var.l0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != co6Var.W - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            ln6Var.c(user, ix2.m(0, user.first_name, user.last_name), pf6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = co6Var.getMessagesController().X1(Long.valueOf(j));
                    i2 = co6Var.g0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                grb grbVar2 = (grb) view;
                if (i == co6Var.H) {
                    TLRPC.ChatFull N02 = co6Var.getMessagesController().N0(j2);
                    TLRPC.Chat M03 = co6Var.getMessagesController().M0(Long.valueOf(j2));
                    if (N02 == null || !N02.paid_media_allowed || !ne2.V(M03)) {
                        grbVar2.setText(pf6.M0(2131752348, null));
                        break;
                    } else {
                        grbVar2.setText(pf6.M0(2131752347, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        stb stbVar;
        stb stbVar2;
        co6 co6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new gj5(context, 23);
                break;
            case 2:
                g96 g96Var = new g96(this.c, co6Var, null, true, co6Var.h);
                g96Var.setPermanent(true);
                g96Var.setDelegate(new ao6(this, g96Var));
                view = g96Var;
                break;
            case 3:
                stbVar = ((e) co6Var).resourceProvider;
                view = new c43(64, stbVar, context);
                break;
            case 4:
                view = new fia(context, (dn9) null);
                break;
            case 5:
                view = new zn6(co6Var, context);
                break;
            case 6:
                ln4 ln4Var = new ln4(context, null);
                ln4Var.setIsSingleCell(true);
                ln4Var.setViewType(9);
                ln4Var.x = false;
                view = ln4Var;
                break;
            case 7:
                view = new fia(context, (dn9) null);
                break;
            case 8:
                osb osbVar = new osb(context);
                osbVar.b(pf6.M0(2131751532, null), false);
                vub.X(osbVar.getTextView(), xtb.p7, null);
                view = osbVar;
                break;
            case 9:
                view = new grb(context);
                break;
            case 10:
                view = new ln6(this.c, 8, 6, false, null);
                break;
            case 11:
                stbVar2 = ((e) co6Var).resourceProvider;
                view = new grb(context, stbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new vn6(context), tye.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                vub.X(textView, xtb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(pf6.M0(co6Var.h ? 2131746586 : 2131746587, null));
                b6Var.addView(textView, tye.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return ny6.h(view, view, -1, -2);
    }
}
