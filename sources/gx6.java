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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gx6 extends on9 {
    public final Context c;
    public final /* synthetic */ hx6 d;

    public gx6(hx6 hx6Var, Context context) {
        this.d = hx6Var;
        this.c = context;
    }

    @Override // un9
    public final void A(qo9 qo9Var) {
        View view = qo9Var.a;
        if (view instanceof qw6) {
            ((qw6) view).a();
        }
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int b = qo9Var.b();
        hx6 hx6Var = this.d;
        if (hx6Var.U == b || hx6Var.y == b) {
            return true;
        }
        if (b >= hx6Var.H && b < hx6Var.I) {
            return true;
        }
        if ((b < hx6Var.L || b >= hx6Var.M) && b != hx6Var.R) {
            return b >= hx6Var.Y && b < hx6Var.Z;
        }
        return true;
    }

    @Override // un9
    public final int b() {
        return this.d.b0;
    }

    @Override // un9
    public final int d(int i) {
        hx6 hx6Var = this.d;
        if (i == hx6Var.r) {
            return 0;
        }
        if (i == hx6Var.s || i == hx6Var.P || i == hx6Var.W || i == hx6Var.T) {
            return 1;
        }
        if (i == hx6Var.w) {
            return 2;
        }
        if (i == hx6Var.y) {
            return 3;
        }
        if (i == hx6Var.x || i == hx6Var.N || i == hx6Var.Q || i == hx6Var.V || i == hx6Var.X) {
            return 4;
        }
        if (i >= hx6Var.H && i < hx6Var.I) {
            return 5;
        }
        if (i >= hx6Var.L && i < hx6Var.M) {
            return 5;
        }
        if (i == hx6Var.J) {
            return 6;
        }
        if (i == hx6Var.O) {
            return 7;
        }
        if (i == hx6Var.R) {
            return 8;
        }
        if (i == hx6Var.S) {
            return 9;
        }
        if (i == hx6Var.U) {
            return 10;
        }
        if (i < hx6Var.Y || i >= hx6Var.Z) {
            return i == hx6Var.K ? 11 : 1;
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
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        hx6 hx6Var = this.d;
        ArrayList arrayList = hx6Var.m0;
        long j = hx6Var.f;
        long j2 = hx6Var.n;
        int i3 = qo9Var.f;
        View view = qo9Var.a;
        boolean z = true;
        if (i3 == 1) {
            mr5 mr5Var = (mr5) view;
            if (i == hx6Var.s) {
                if (hx6Var.s0 && j == aee.h(hx6Var.getAccountInstance().a).n) {
                    mr5Var.setText(oo6.M0(2131746155, null));
                    return;
                } else if (j == aee.h(hx6Var.getAccountInstance().a).n) {
                    mr5Var.setText(oo6.M0(2131752334, null));
                    return;
                } else {
                    mr5Var.setText(oo6.M0(2131746885, null));
                    return;
                }
            }
            if (i == hx6Var.P) {
                mr5Var.setText(oo6.M0(2131745574, null));
                return;
            } else if (i == hx6Var.T) {
                mr5Var.setText(oo6.M0(2131748519, null));
                return;
            } else {
                if (i == hx6Var.W) {
                    mr5Var.setText(oo6.M0(2131748520, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            hi6 hi6Var = (hi6) view;
            hi6Var.setCanEdit(j == aee.h(hx6Var.getAccountInstance().a).n);
            if (hx6Var.s0 && j == aee.h(hx6Var.getAccountInstance().a).n) {
                if (hx6Var.d != null) {
                    hi6Var.setLink("https://t.me/" + xg2.K(hx6Var.c, false));
                    hi6Var.e(0, null, false);
                    hi6Var.b(true);
                    return;
                }
                return;
            }
            hi6Var.b(!hx6Var.t0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = hx6Var.e;
            if (tL_chatInviteExported2 != null) {
                hi6Var.setLink(tL_chatInviteExported2.link);
                hi6Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                hi6Var.setLink(null);
                hi6Var.e(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            x63 x63Var = (x63) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = fqd.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hrd.x(x63Var, drawable, i4, null, mode);
            hrd.x(x63Var, drawable2, fqd.e7, null, mode);
            jr2 jr2Var = new jr2(drawable, drawable2);
            String M0 = oo6.M0(2131751636, null);
            boolean z2 = !arrayList.isEmpty();
            x63Var.a.l(M0, false);
            x63Var.b.setImageDrawable(jr2Var);
            x63Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = hx6Var.H;
            if (i < i5 || i >= hx6Var.I) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) hx6Var.n0.get(i - hx6Var.L);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            ex6 ex6Var = (ex6) view;
            ex6Var.b(tL_chatInviteExported, i - hx6Var.H);
            ex6Var.L = z;
            return;
        }
        switch (i3) {
            case 9:
                ond ondVar = (ond) view;
                TLRPC.ChatFull P0 = hx6Var.getMessagesController().P0(j2);
                TLRPC.Chat O0 = hx6Var.getMessagesController().O0(Long.valueOf(j2));
                if (P0 == null || !P0.paid_media_allowed || !xg2.V(O0)) {
                    ondVar.setText(oo6.M0(2131752315, null));
                    break;
                } else {
                    ondVar.setText(oo6.M0(2131752314, null));
                    break;
                }
                break;
            case 10:
                qw6 qw6Var = (qw6) view;
                if (i != hx6Var.U) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) hx6Var.q0.get(i - hx6Var.Y);
                    TLRPC.User user2 = (TLRPC.User) hx6Var.o0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != hx6Var.Z - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            qw6Var.c(user, a03.m(0, user.first_name, user.last_name), oo6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = hx6Var.getMessagesController().b2(Long.valueOf(j));
                    i2 = hx6Var.j0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                ond ondVar2 = (ond) view;
                if (i == hx6Var.K) {
                    TLRPC.ChatFull P02 = hx6Var.getMessagesController().P0(j2);
                    TLRPC.Chat O02 = hx6Var.getMessagesController().O0(Long.valueOf(j2));
                    if (P02 == null || !P02.paid_media_allowed || !xg2.V(O02)) {
                        ondVar2.setText(oo6.M0(2131752315, null));
                        break;
                    } else {
                        ondVar2.setText(oo6.M0(2131752314, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        bqd bqdVar;
        bqd bqdVar2;
        hx6 hx6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new mr5(context, 23);
                break;
            case 2:
                hi6 hi6Var = new hi6(this.c, hx6Var, null, true, hx6Var.h);
                hi6Var.setPermanent(true);
                hi6Var.setDelegate(new fx6(this, hi6Var));
                view = hi6Var;
                break;
            case 3:
                bqdVar = ((e) hx6Var).resourceProvider;
                view = new x63(64, bqdVar, context);
                break;
            case 4:
                view = new iua(context, (dd9) null);
                break;
            case 5:
                view = new ex6(hx6Var, context);
                break;
            case 6:
                ht4 ht4Var = new ht4(context, null);
                ht4Var.setIsSingleCell(true);
                ht4Var.setViewType(9);
                ht4Var.x = false;
                view = ht4Var;
                break;
            case 7:
                view = new iua(context, (dd9) null);
                break;
            case 8:
                wod wodVar = new wod(context);
                wodVar.b(oo6.M0(2131751498, null), false);
                hrd.X(wodVar.getTextView(), fqd.j7, null);
                view = wodVar;
                break;
            case 9:
                view = new ond(context);
                break;
            case 10:
                view = new qw6(8, 6, null, this.c, false);
                break;
            case 11:
                bqdVar2 = ((e) hx6Var).resourceProvider;
                view = new ond(context, bqdVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 21);
                b6Var.addView(new ax6(context), hyg.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                hrd.X(textView, fqd.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(oo6.M0(hx6Var.h ? 2131746436 : 2131746437, null));
                b6Var.addView(textView, hyg.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return cz6.h(view, view, -1, -2);
    }
}
