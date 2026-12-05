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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mo6 extends sd9 {
    public final Context c;
    public final /* synthetic */ no6 d;

    public mo6(no6 no6Var, Context context) {
        this.d = no6Var;
        this.c = context;
    }

    @Override // yd9
    public final void A(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof wn6) {
            ((wn6) view).a();
        }
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int b = ue9Var.b();
        no6 no6Var = this.d;
        if (no6Var.R == b || no6Var.y == b) {
            return true;
        }
        if (b >= no6Var.E && b < no6Var.F) {
            return true;
        }
        if ((b < no6Var.I || b >= no6Var.J) && b != no6Var.O) {
            return b >= no6Var.V && b < no6Var.W;
        }
        return true;
    }

    @Override // yd9
    public final int b() {
        return this.d.Y;
    }

    @Override // yd9
    public final int d(int i) {
        no6 no6Var = this.d;
        if (i == no6Var.r) {
            return 0;
        }
        if (i == no6Var.s || i == no6Var.M || i == no6Var.T || i == no6Var.Q) {
            return 1;
        }
        if (i == no6Var.w) {
            return 2;
        }
        if (i == no6Var.y) {
            return 3;
        }
        if (i == no6Var.x || i == no6Var.K || i == no6Var.N || i == no6Var.S || i == no6Var.U) {
            return 4;
        }
        if (i >= no6Var.E && i < no6Var.F) {
            return 5;
        }
        if (i >= no6Var.I && i < no6Var.J) {
            return 5;
        }
        if (i == no6Var.G) {
            return 6;
        }
        if (i == no6Var.L) {
            return 7;
        }
        if (i == no6Var.O) {
            return 8;
        }
        if (i == no6Var.P) {
            return 9;
        }
        if (i == no6Var.R) {
            return 10;
        }
        if (i < no6Var.V || i >= no6Var.W) {
            return i == no6Var.H ? 11 : 1;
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
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        no6 no6Var = this.d;
        ArrayList arrayList = no6Var.j0;
        long j = no6Var.f;
        long j2 = no6Var.n;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        boolean z = true;
        if (i3 == 1) {
            pj5 pj5Var = (pj5) view;
            if (i == no6Var.s) {
                if (no6Var.p0 && j == nic.h(no6Var.getAccountInstance().a).n) {
                    pj5Var.setText(ag6.M0(2131746265, null));
                    return;
                } else if (j == nic.h(no6Var.getAccountInstance().a).n) {
                    pj5Var.setText(ag6.M0(2131752367, null));
                    return;
                } else {
                    pj5Var.setText(ag6.M0(2131746994, null));
                    return;
                }
            }
            if (i == no6Var.M) {
                pj5Var.setText(ag6.M0(2131745684, null));
                return;
            } else if (i == no6Var.Q) {
                pj5Var.setText(ag6.M0(2131748623, null));
                return;
            } else {
                if (i == no6Var.T) {
                    pj5Var.setText(ag6.M0(2131748624, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            r96 r96Var = (r96) view;
            r96Var.setCanEdit(j == nic.h(no6Var.getAccountInstance().a).n);
            if (no6Var.p0 && j == nic.h(no6Var.getAccountInstance().a).n) {
                if (no6Var.d != null) {
                    r96Var.setLink("https://t.me/" + ne2.K(no6Var.c, false));
                    r96Var.d(0, null, false);
                    r96Var.b(true);
                    return;
                }
                return;
            }
            r96Var.b(!no6Var.q0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = no6Var.e;
            if (tL_chatInviteExported2 != null) {
                r96Var.setLink(tL_chatInviteExported2.link);
                r96Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                r96Var.setLink(null);
                r96Var.d(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            c43 c43Var = (c43) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = lvb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            jwb.x(c43Var, drawable, i4, null, mode);
            jwb.x(c43Var, drawable2, lvb.k7, null, mode);
            qo2 qo2Var = new qo2(drawable, drawable2);
            String M0 = ag6.M0(2131751670, null);
            boolean z2 = !arrayList.isEmpty();
            c43Var.a.l(M0, false);
            c43Var.b.setImageDrawable(qo2Var);
            c43Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = no6Var.E;
            if (i < i5 || i >= no6Var.F) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) no6Var.k0.get(i - no6Var.I);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            ko6 ko6Var = (ko6) view;
            ko6Var.b(tL_chatInviteExported, i - no6Var.E);
            ko6Var.I = z;
            return;
        }
        switch (i3) {
            case 9:
                tsb tsbVar = (tsb) view;
                TLRPC.ChatFull N0 = no6Var.getMessagesController().N0(j2);
                TLRPC.Chat M02 = no6Var.getMessagesController().M0(Long.valueOf(j2));
                if (N0 == null || !N0.paid_media_allowed || !ne2.V(M02)) {
                    tsbVar.setText(ag6.M0(2131752348, null));
                    break;
                } else {
                    tsbVar.setText(ag6.M0(2131752347, null));
                    break;
                }
                break;
            case 10:
                wn6 wn6Var = (wn6) view;
                if (i != no6Var.R) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) no6Var.n0.get(i - no6Var.V);
                    TLRPC.User user2 = (TLRPC.User) no6Var.l0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != no6Var.W - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            wn6Var.c(user, ix2.m(0, user.first_name, user.last_name), ag6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = no6Var.getMessagesController().X1(Long.valueOf(j));
                    i2 = no6Var.g0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                tsb tsbVar2 = (tsb) view;
                if (i == no6Var.H) {
                    TLRPC.ChatFull N02 = no6Var.getMessagesController().N0(j2);
                    TLRPC.Chat M03 = no6Var.getMessagesController().M0(Long.valueOf(j2));
                    if (N02 == null || !N02.paid_media_allowed || !ne2.V(M03)) {
                        tsbVar2.setText(ag6.M0(2131752348, null));
                        break;
                    } else {
                        tsbVar2.setText(ag6.M0(2131752347, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        hvb hvbVar;
        hvb hvbVar2;
        no6 no6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new pj5(context, 23);
                break;
            case 2:
                r96 r96Var = new r96(this.c, no6Var, null, true, no6Var.h);
                r96Var.setPermanent(true);
                r96Var.setDelegate(new lo6(this, r96Var));
                view = r96Var;
                break;
            case 3:
                hvbVar = ((e) no6Var).resourceProvider;
                view = new c43(64, hvbVar, context);
                break;
            case 4:
                view = new mja(context, (io9) null);
                break;
            case 5:
                view = new ko6(no6Var, context);
                break;
            case 6:
                vn4 vn4Var = new vn4(context, null);
                vn4Var.setIsSingleCell(true);
                vn4Var.setViewType(9);
                vn4Var.x = false;
                view = vn4Var;
                break;
            case 7:
                view = new mja(context, (io9) null);
                break;
            case 8:
                bub bubVar = new bub(context);
                bubVar.b(ag6.M0(2131751532, null), false);
                jwb.X(bubVar.getTextView(), lvb.p7, null);
                view = bubVar;
                break;
            case 9:
                view = new tsb(context);
                break;
            case 10:
                view = new wn6(this.c, 8, 6, false, null);
                break;
            case 11:
                hvbVar2 = ((e) no6Var).resourceProvider;
                view = new tsb(context, hvbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new go6(context), j0f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                jwb.X(textView, lvb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(ag6.M0(no6Var.h ? 2131746546 : 2131746547, null));
                b6Var.addView(textView, j0f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return wx6.h(view, view, -1, -2);
    }
}
