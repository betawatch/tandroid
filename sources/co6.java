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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class co6 extends lc9 {
    public final Context c;
    public final /* synthetic */ do6 d;

    public co6(do6 do6Var, Context context) {
        this.d = do6Var;
        this.c = context;
    }

    @Override // sc9
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof mn6) {
            ((mn6) view).a();
        }
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int b = pd9Var.b();
        do6 do6Var = this.d;
        if (do6Var.R == b || do6Var.y == b) {
            return true;
        }
        if (b >= do6Var.E && b < do6Var.F) {
            return true;
        }
        if ((b < do6Var.I || b >= do6Var.J) && b != do6Var.O) {
            return b >= do6Var.V && b < do6Var.W;
        }
        return true;
    }

    @Override // sc9
    public final int b() {
        return this.d.Y;
    }

    @Override // sc9
    public final int d(int i) {
        do6 do6Var = this.d;
        if (i == do6Var.r) {
            return 0;
        }
        if (i == do6Var.s || i == do6Var.M || i == do6Var.T || i == do6Var.Q) {
            return 1;
        }
        if (i == do6Var.w) {
            return 2;
        }
        if (i == do6Var.y) {
            return 3;
        }
        if (i == do6Var.x || i == do6Var.K || i == do6Var.N || i == do6Var.S || i == do6Var.U) {
            return 4;
        }
        if (i >= do6Var.E && i < do6Var.F) {
            return 5;
        }
        if (i >= do6Var.I && i < do6Var.J) {
            return 5;
        }
        if (i == do6Var.G) {
            return 6;
        }
        if (i == do6Var.L) {
            return 7;
        }
        if (i == do6Var.O) {
            return 8;
        }
        if (i == do6Var.P) {
            return 9;
        }
        if (i == do6Var.R) {
            return 10;
        }
        if (i < do6Var.V || i >= do6Var.W) {
            return i == do6Var.H ? 11 : 1;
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
        do6 do6Var = this.d;
        ArrayList arrayList = do6Var.j0;
        long j = do6Var.f;
        long j2 = do6Var.n;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        boolean z = true;
        if (i3 == 1) {
            hj5 hj5Var = (hj5) view;
            if (i == do6Var.s) {
                if (do6Var.p0 && j == ygc.h(do6Var.getAccountInstance().a).n) {
                    hj5Var.setText(qf6.M0(2131746305, null));
                    return;
                } else if (j == ygc.h(do6Var.getAccountInstance().a).n) {
                    hj5Var.setText(qf6.M0(2131752367, null));
                    return;
                } else {
                    hj5Var.setText(qf6.M0(2131747034, null));
                    return;
                }
            }
            if (i == do6Var.M) {
                hj5Var.setText(qf6.M0(2131745724, null));
                return;
            } else if (i == do6Var.Q) {
                hj5Var.setText(qf6.M0(2131748623, null));
                return;
            } else {
                if (i == do6Var.T) {
                    hj5Var.setText(qf6.M0(2131748624, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            h96 h96Var = (h96) view;
            h96Var.setCanEdit(j == ygc.h(do6Var.getAccountInstance().a).n);
            if (do6Var.p0 && j == ygc.h(do6Var.getAccountInstance().a).n) {
                if (do6Var.d != null) {
                    h96Var.setLink("https://t.me/" + oe2.K(do6Var.c, false));
                    h96Var.d(0, null, false);
                    h96Var.b(true);
                    return;
                }
                return;
            }
            h96Var.b(!do6Var.q0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = do6Var.e;
            if (tL_chatInviteExported2 != null) {
                h96Var.setLink(tL_chatInviteExported2.link);
                h96Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                h96Var.setLink(null);
                h96Var.d(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            d43 d43Var = (d43) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = wtb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.x(d43Var, drawable, i4, null, mode);
            uub.x(d43Var, drawable2, wtb.k7, null, mode);
            qo2 qo2Var = new qo2(drawable, drawable2);
            String M0 = qf6.M0(2131751670, null);
            boolean z2 = !arrayList.isEmpty();
            d43Var.a.l(M0, false);
            d43Var.b.setImageDrawable(qo2Var);
            d43Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = do6Var.E;
            if (i < i5 || i >= do6Var.F) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) do6Var.k0.get(i - do6Var.I);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            ao6 ao6Var = (ao6) view;
            ao6Var.b(tL_chatInviteExported, i - do6Var.E);
            ao6Var.I = z;
            return;
        }
        switch (i3) {
            case 9:
                grb grbVar = (grb) view;
                TLRPC.ChatFull N0 = do6Var.getMessagesController().N0(j2);
                TLRPC.Chat M02 = do6Var.getMessagesController().M0(Long.valueOf(j2));
                if (N0 == null || !N0.paid_media_allowed || !oe2.V(M02)) {
                    grbVar.setText(qf6.M0(2131752348, null));
                    break;
                } else {
                    grbVar.setText(qf6.M0(2131752347, null));
                    break;
                }
                break;
            case 10:
                mn6 mn6Var = (mn6) view;
                if (i != do6Var.R) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) do6Var.n0.get(i - do6Var.V);
                    TLRPC.User user2 = (TLRPC.User) do6Var.l0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != do6Var.W - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            mn6Var.c(user, jx2.m(0, user.first_name, user.last_name), qf6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = do6Var.getMessagesController().X1(Long.valueOf(j));
                    i2 = do6Var.g0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                grb grbVar2 = (grb) view;
                if (i == do6Var.H) {
                    TLRPC.ChatFull N02 = do6Var.getMessagesController().N0(j2);
                    TLRPC.Chat M03 = do6Var.getMessagesController().M0(Long.valueOf(j2));
                    if (N02 == null || !N02.paid_media_allowed || !oe2.V(M03)) {
                        grbVar2.setText(qf6.M0(2131752348, null));
                        break;
                    } else {
                        grbVar2.setText(qf6.M0(2131752347, null));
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
        do6 do6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new hj5(context, 23);
                break;
            case 2:
                h96 h96Var = new h96(this.c, do6Var, null, true, do6Var.h);
                h96Var.setPermanent(true);
                h96Var.setDelegate(new bo6(this, h96Var));
                view = h96Var;
                break;
            case 3:
                stbVar = ((e) do6Var).resourceProvider;
                view = new d43(64, stbVar, context);
                break;
            case 4:
                view = new fia(context, (ep9) null);
                break;
            case 5:
                view = new ao6(do6Var, context);
                break;
            case 6:
                mn4 mn4Var = new mn4(context, null);
                mn4Var.setIsSingleCell(true);
                mn4Var.setViewType(9);
                mn4Var.x = false;
                view = mn4Var;
                break;
            case 7:
                view = new fia(context, (ep9) null);
                break;
            case 8:
                osb osbVar = new osb(context);
                osbVar.b(qf6.M0(2131751532, null), false);
                uub.X(osbVar.getTextView(), wtb.p7, null);
                view = osbVar;
                break;
            case 9:
                view = new grb(context);
                break;
            case 10:
                view = new mn6(this.c, 8, 6, false, null);
                break;
            case 11:
                stbVar2 = ((e) do6Var).resourceProvider;
                view = new grb(context, stbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new wn6(context), sye.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                uub.X(textView, wtb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(qf6.M0(do6Var.h ? 2131746586 : 2131746587, null));
                b6Var.addView(textView, sye.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return x07.h(view, view, -1, -2);
    }
}
