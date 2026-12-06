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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class so6 extends be9 {
    public final Context c;
    public final /* synthetic */ to6 d;

    public so6(to6 to6Var, Context context) {
        this.d = to6Var;
        this.c = context;
    }

    @Override // ie9
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof co6) {
            ((co6) view).a();
        }
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int b = ef9Var.b();
        to6 to6Var = this.d;
        if (to6Var.R == b || to6Var.y == b) {
            return true;
        }
        if (b >= to6Var.E && b < to6Var.F) {
            return true;
        }
        if ((b < to6Var.I || b >= to6Var.J) && b != to6Var.O) {
            return b >= to6Var.V && b < to6Var.W;
        }
        return true;
    }

    @Override // ie9
    public final int b() {
        return this.d.Y;
    }

    @Override // ie9
    public final int d(int i) {
        to6 to6Var = this.d;
        if (i == to6Var.r) {
            return 0;
        }
        if (i == to6Var.s || i == to6Var.M || i == to6Var.T || i == to6Var.Q) {
            return 1;
        }
        if (i == to6Var.w) {
            return 2;
        }
        if (i == to6Var.y) {
            return 3;
        }
        if (i == to6Var.x || i == to6Var.K || i == to6Var.N || i == to6Var.S || i == to6Var.U) {
            return 4;
        }
        if (i >= to6Var.E && i < to6Var.F) {
            return 5;
        }
        if (i >= to6Var.I && i < to6Var.J) {
            return 5;
        }
        if (i == to6Var.G) {
            return 6;
        }
        if (i == to6Var.L) {
            return 7;
        }
        if (i == to6Var.O) {
            return 8;
        }
        if (i == to6Var.P) {
            return 9;
        }
        if (i == to6Var.R) {
            return 10;
        }
        if (i < to6Var.V || i >= to6Var.W) {
            return i == to6Var.H ? 11 : 1;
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
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        to6 to6Var = this.d;
        ArrayList arrayList = to6Var.j0;
        long j = to6Var.f;
        long j2 = to6Var.n;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        boolean z = true;
        if (i3 == 1) {
            vj5 vj5Var = (vj5) view;
            if (i == to6Var.s) {
                if (to6Var.p0 && j == uic.h(to6Var.getAccountInstance().a).n) {
                    vj5Var.setText(fg6.M0(2131746266, null));
                    return;
                } else if (j == uic.h(to6Var.getAccountInstance().a).n) {
                    vj5Var.setText(fg6.M0(2131752368, null));
                    return;
                } else {
                    vj5Var.setText(fg6.M0(2131746995, null));
                    return;
                }
            }
            if (i == to6Var.M) {
                vj5Var.setText(fg6.M0(2131745685, null));
                return;
            } else if (i == to6Var.Q) {
                vj5Var.setText(fg6.M0(2131748624, null));
                return;
            } else {
                if (i == to6Var.T) {
                    vj5Var.setText(fg6.M0(2131748625, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            w96 w96Var = (w96) view;
            w96Var.setCanEdit(j == uic.h(to6Var.getAccountInstance().a).n);
            if (to6Var.p0 && j == uic.h(to6Var.getAccountInstance().a).n) {
                if (to6Var.d != null) {
                    w96Var.setLink("https://t.me/" + se2.K(to6Var.c, false));
                    w96Var.d(0, null, false);
                    w96Var.b(true);
                    return;
                }
                return;
            }
            w96Var.b(!to6Var.q0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = to6Var.e;
            if (tL_chatInviteExported2 != null) {
                w96Var.setLink(tL_chatInviteExported2.link);
                w96Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                w96Var.setLink(null);
                w96Var.d(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            h43 h43Var = (h43) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = svb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qwb.x(h43Var, drawable, i4, null, mode);
            qwb.x(h43Var, drawable2, svb.k7, null, mode);
            uo2 uo2Var = new uo2(drawable, drawable2);
            String M0 = fg6.M0(2131751671, null);
            boolean z2 = !arrayList.isEmpty();
            h43Var.a.l(M0, false);
            h43Var.b.setImageDrawable(uo2Var);
            h43Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = to6Var.E;
            if (i < i5 || i >= to6Var.F) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) to6Var.k0.get(i - to6Var.I);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            qo6 qo6Var = (qo6) view;
            qo6Var.b(tL_chatInviteExported, i - to6Var.E);
            qo6Var.I = z;
            return;
        }
        switch (i3) {
            case 9:
                atb atbVar = (atb) view;
                TLRPC.ChatFull N0 = to6Var.getMessagesController().N0(j2);
                TLRPC.Chat M02 = to6Var.getMessagesController().M0(Long.valueOf(j2));
                if (N0 == null || !N0.paid_media_allowed || !se2.V(M02)) {
                    atbVar.setText(fg6.M0(2131752349, null));
                    break;
                } else {
                    atbVar.setText(fg6.M0(2131752348, null));
                    break;
                }
                break;
            case 10:
                co6 co6Var = (co6) view;
                if (i != to6Var.R) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) to6Var.n0.get(i - to6Var.V);
                    TLRPC.User user2 = (TLRPC.User) to6Var.l0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != to6Var.W - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            co6Var.c(user, nx2.m(0, user.first_name, user.last_name), fg6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = to6Var.getMessagesController().X1(Long.valueOf(j));
                    i2 = to6Var.g0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                atb atbVar2 = (atb) view;
                if (i == to6Var.H) {
                    TLRPC.ChatFull N02 = to6Var.getMessagesController().N0(j2);
                    TLRPC.Chat M03 = to6Var.getMessagesController().M0(Long.valueOf(j2));
                    if (N02 == null || !N02.paid_media_allowed || !se2.V(M03)) {
                        atbVar2.setText(fg6.M0(2131752349, null));
                        break;
                    } else {
                        atbVar2.setText(fg6.M0(2131752348, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        nvb nvbVar;
        nvb nvbVar2;
        to6 to6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new vj5(context, 23);
                break;
            case 2:
                w96 w96Var = new w96(this.c, to6Var, null, true, to6Var.h);
                w96Var.setPermanent(true);
                w96Var.setDelegate(new ro6(this, w96Var));
                view = w96Var;
                break;
            case 3:
                nvbVar = ((e) to6Var).resourceProvider;
                view = new h43(64, nvbVar, context);
                break;
            case 4:
                view = new xja(context, (to9) null);
                break;
            case 5:
                view = new qo6(to6Var, context);
                break;
            case 6:
                wn4 wn4Var = new wn4(context, null);
                wn4Var.setIsSingleCell(true);
                wn4Var.setViewType(9);
                wn4Var.x = false;
                view = wn4Var;
                break;
            case 7:
                view = new xja(context, (to9) null);
                break;
            case 8:
                iub iubVar = new iub(context);
                iubVar.b(fg6.M0(2131751533, null), false);
                qwb.X(iubVar.getTextView(), svb.p7, null);
                view = iubVar;
                break;
            case 9:
                view = new atb(context);
                break;
            case 10:
                view = new co6(this.c, 8, 6, false, null);
                break;
            case 11:
                nvbVar2 = ((e) to6Var).resourceProvider;
                view = new atb(context, nvbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new mo6(context), n0f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                qwb.X(textView, svb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(fg6.M0(to6Var.h ? 2131746547 : 2131746548, null));
                b6Var.addView(textView, n0f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return ez6.h(view, view, -1, -2);
    }
}
