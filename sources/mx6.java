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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mx6 extends tn9 {
    public final Context c;
    public final /* synthetic */ nx6 d;

    public mx6(nx6 nx6Var, Context context) {
        this.d = nx6Var;
        this.c = context;
    }

    @Override // zn9
    public final void A(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof ww6) {
            ((ww6) view).a();
        }
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int b = vo9Var.b();
        nx6 nx6Var = this.d;
        if (nx6Var.U == b || nx6Var.y == b) {
            return true;
        }
        if (b >= nx6Var.H && b < nx6Var.I) {
            return true;
        }
        if ((b < nx6Var.L || b >= nx6Var.M) && b != nx6Var.R) {
            return b >= nx6Var.Y && b < nx6Var.Z;
        }
        return true;
    }

    @Override // zn9
    public final int b() {
        return this.d.b0;
    }

    @Override // zn9
    public final int d(int i) {
        nx6 nx6Var = this.d;
        if (i == nx6Var.r) {
            return 0;
        }
        if (i == nx6Var.s || i == nx6Var.P || i == nx6Var.W || i == nx6Var.T) {
            return 1;
        }
        if (i == nx6Var.w) {
            return 2;
        }
        if (i == nx6Var.y) {
            return 3;
        }
        if (i == nx6Var.x || i == nx6Var.N || i == nx6Var.Q || i == nx6Var.V || i == nx6Var.X) {
            return 4;
        }
        if (i >= nx6Var.H && i < nx6Var.I) {
            return 5;
        }
        if (i >= nx6Var.L && i < nx6Var.M) {
            return 5;
        }
        if (i == nx6Var.J) {
            return 6;
        }
        if (i == nx6Var.O) {
            return 7;
        }
        if (i == nx6Var.R) {
            return 8;
        }
        if (i == nx6Var.S) {
            return 9;
        }
        if (i == nx6Var.U) {
            return 10;
        }
        if (i < nx6Var.Y || i >= nx6Var.Z) {
            return i == nx6Var.K ? 11 : 1;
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
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        nx6 nx6Var = this.d;
        ArrayList arrayList = nx6Var.m0;
        long j = nx6Var.f;
        long j2 = nx6Var.n;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        boolean z = true;
        if (i3 == 1) {
            tr5 tr5Var = (tr5) view;
            if (i == nx6Var.s) {
                if (nx6Var.s0 && j == yuc.h(nx6Var.getAccountInstance().a).n) {
                    tr5Var.setText(uo6.M0(2131746155, null));
                    return;
                } else if (j == yuc.h(nx6Var.getAccountInstance().a).n) {
                    tr5Var.setText(uo6.M0(2131752334, null));
                    return;
                } else {
                    tr5Var.setText(uo6.M0(2131746885, null));
                    return;
                }
            }
            if (i == nx6Var.P) {
                tr5Var.setText(uo6.M0(2131745574, null));
                return;
            } else if (i == nx6Var.T) {
                tr5Var.setText(uo6.M0(2131748519, null));
                return;
            } else {
                if (i == nx6Var.W) {
                    tr5Var.setText(uo6.M0(2131748520, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            ni6 ni6Var = (ni6) view;
            ni6Var.setCanEdit(j == yuc.h(nx6Var.getAccountInstance().a).n);
            if (nx6Var.s0 && j == yuc.h(nx6Var.getAccountInstance().a).n) {
                if (nx6Var.d != null) {
                    ni6Var.setLink("https://t.me/" + fh2.K(nx6Var.c, false));
                    ni6Var.e(0, null, false);
                    ni6Var.b(true);
                    return;
                }
                return;
            }
            ni6Var.b(!nx6Var.t0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = nx6Var.e;
            if (tL_chatInviteExported2 != null) {
                ni6Var.setLink(tL_chatInviteExported2.link);
                ni6Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                ni6Var.setLink(null);
                ni6Var.e(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            e73 e73Var = (e73) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = d7c.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            f8c.x(e73Var, drawable, i4, null, mode);
            f8c.x(e73Var, drawable2, d7c.e7, null, mode);
            qr2 qr2Var = new qr2(drawable, drawable2);
            String M0 = uo6.M0(2131751636, null);
            boolean z2 = !arrayList.isEmpty();
            e73Var.a.l(M0, false);
            e73Var.b.setImageDrawable(qr2Var);
            e73Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = nx6Var.H;
            if (i < i5 || i >= nx6Var.I) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) nx6Var.n0.get(i - nx6Var.L);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            kx6 kx6Var = (kx6) view;
            kx6Var.b(tL_chatInviteExported, i - nx6Var.H);
            kx6Var.L = z;
            return;
        }
        switch (i3) {
            case 9:
                m4c m4cVar = (m4c) view;
                TLRPC.ChatFull P0 = nx6Var.getMessagesController().P0(j2);
                TLRPC.Chat O0 = nx6Var.getMessagesController().O0(Long.valueOf(j2));
                if (P0 == null || !P0.paid_media_allowed || !fh2.V(O0)) {
                    m4cVar.setText(uo6.M0(2131752315, null));
                    break;
                } else {
                    m4cVar.setText(uo6.M0(2131752314, null));
                    break;
                }
                break;
            case 10:
                ww6 ww6Var = (ww6) view;
                if (i != nx6Var.U) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) nx6Var.q0.get(i - nx6Var.Y);
                    TLRPC.User user2 = (TLRPC.User) nx6Var.o0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != nx6Var.Z - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            ww6Var.c(user, h03.m(0, user.first_name, user.last_name), uo6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = nx6Var.getMessagesController().b2(Long.valueOf(j));
                    i2 = nx6Var.j0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                m4c m4cVar2 = (m4c) view;
                if (i == nx6Var.K) {
                    TLRPC.ChatFull P02 = nx6Var.getMessagesController().P0(j2);
                    TLRPC.Chat O02 = nx6Var.getMessagesController().O0(Long.valueOf(j2));
                    if (P02 == null || !P02.paid_media_allowed || !fh2.V(O02)) {
                        m4cVar2.setText(uo6.M0(2131752315, null));
                        break;
                    } else {
                        m4cVar2.setText(uo6.M0(2131752314, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        z6c z6cVar;
        z6c z6cVar2;
        nx6 nx6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new tr5(context, 23);
                break;
            case 2:
                ni6 ni6Var = new ni6(this.c, nx6Var, null, true, nx6Var.h);
                ni6Var.setPermanent(true);
                ni6Var.setDelegate(new lx6(this, ni6Var));
                view = ni6Var;
                break;
            case 3:
                z6cVar = ((e) nx6Var).resourceProvider;
                view = new e73(64, z6cVar, context);
                break;
            case 4:
                view = new qua(context, (hd9) null);
                break;
            case 5:
                view = new kx6(nx6Var, context);
                break;
            case 6:
                nt4 nt4Var = new nt4(context, null);
                nt4Var.setIsSingleCell(true);
                nt4Var.setViewType(9);
                nt4Var.x = false;
                view = nt4Var;
                break;
            case 7:
                view = new qua(context, (hd9) null);
                break;
            case 8:
                u5c u5cVar = new u5c(context);
                u5cVar.b(uo6.M0(2131751498, null), false);
                f8c.X(u5cVar.getTextView(), d7c.j7, null);
                view = u5cVar;
                break;
            case 9:
                view = new m4c(context);
                break;
            case 10:
                view = new ww6(8, 6, null, this.c, false);
                break;
            case 11:
                z6cVar2 = ((e) nx6Var).resourceProvider;
                view = new m4c(context, z6cVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new gx6(context), eff.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                f8c.X(textView, d7c.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(uo6.M0(nx6Var.h ? 2131746436 : 2131746437, null));
                b6Var.addView(textView, eff.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return jz6.h(view, view, -1, -2);
    }
}
