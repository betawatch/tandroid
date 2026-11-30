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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gl6 extends k99 {
    public final Context c;
    public final /* synthetic */ hl6 d;

    public gl6(hl6 hl6Var, Context context) {
        this.d = hl6Var;
        this.c = context;
    }

    @Override // r99
    public final void A(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof qk6) {
            ((qk6) view).a();
        }
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int b = na9Var.b();
        hl6 hl6Var = this.d;
        if (hl6Var.R == b || hl6Var.y == b) {
            return true;
        }
        if (b >= hl6Var.E && b < hl6Var.F) {
            return true;
        }
        if ((b < hl6Var.I || b >= hl6Var.J) && b != hl6Var.O) {
            return b >= hl6Var.V && b < hl6Var.W;
        }
        return true;
    }

    @Override // r99
    public final int b() {
        return this.d.Y;
    }

    @Override // r99
    public final int d(int i) {
        hl6 hl6Var = this.d;
        if (i == hl6Var.r) {
            return 0;
        }
        if (i == hl6Var.s || i == hl6Var.M || i == hl6Var.T || i == hl6Var.Q) {
            return 1;
        }
        if (i == hl6Var.w) {
            return 2;
        }
        if (i == hl6Var.y) {
            return 3;
        }
        if (i == hl6Var.x || i == hl6Var.K || i == hl6Var.N || i == hl6Var.S || i == hl6Var.U) {
            return 4;
        }
        if (i >= hl6Var.E && i < hl6Var.F) {
            return 5;
        }
        if (i >= hl6Var.I && i < hl6Var.J) {
            return 5;
        }
        if (i == hl6Var.G) {
            return 6;
        }
        if (i == hl6Var.L) {
            return 7;
        }
        if (i == hl6Var.O) {
            return 8;
        }
        if (i == hl6Var.P) {
            return 9;
        }
        if (i == hl6Var.R) {
            return 10;
        }
        if (i < hl6Var.V || i >= hl6Var.W) {
            return i == hl6Var.H ? 11 : 1;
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
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        hl6 hl6Var = this.d;
        ArrayList arrayList = hl6Var.j0;
        long j = hl6Var.f;
        long j2 = hl6Var.n;
        int i3 = na9Var.f;
        View view = na9Var.a;
        boolean z = true;
        if (i3 == 1) {
            kg5 kg5Var = (kg5) view;
            if (i == hl6Var.s) {
                if (hl6Var.p0 && j == pdc.h(hl6Var.getAccountInstance().a).n) {
                    kg5Var.setText(sc6.M0(2131746310, null));
                    return;
                } else if (j == pdc.h(hl6Var.getAccountInstance().a).n) {
                    kg5Var.setText(sc6.M0(2131752367, null));
                    return;
                } else {
                    kg5Var.setText(sc6.M0(2131747039, null));
                    return;
                }
            }
            if (i == hl6Var.M) {
                kg5Var.setText(sc6.M0(2131745732, null));
                return;
            } else if (i == hl6Var.Q) {
                kg5Var.setText(sc6.M0(2131748626, null));
                return;
            } else {
                if (i == hl6Var.T) {
                    kg5Var.setText(sc6.M0(2131748627, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            l66 l66Var = (l66) view;
            l66Var.setCanEdit(j == pdc.h(hl6Var.getAccountInstance().a).n);
            if (hl6Var.p0 && j == pdc.h(hl6Var.getAccountInstance().a).n) {
                if (hl6Var.d != null) {
                    l66Var.setLink("https://t.me/" + fd2.K(hl6Var.c, false));
                    l66Var.d(0, null, false);
                    l66Var.b(true);
                    return;
                }
                return;
            }
            l66Var.b(!hl6Var.q0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = hl6Var.e;
            if (tL_chatInviteExported2 != null) {
                l66Var.setLink(tL_chatInviteExported2.link);
                l66Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                l66Var.setLink(null);
                l66Var.d(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            o23 o23Var = (o23) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = pqb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            nrb.x(o23Var, drawable, i4, null, mode);
            nrb.x(o23Var, drawable2, pqb.k7, null, mode);
            in2 in2Var = new in2(drawable, drawable2);
            String M0 = sc6.M0(2131751670, null);
            boolean z2 = !arrayList.isEmpty();
            o23Var.a.l(M0, false);
            o23Var.b.setImageDrawable(in2Var);
            o23Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = hl6Var.E;
            if (i < i5 || i >= hl6Var.F) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) hl6Var.k0.get(i - hl6Var.I);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            el6 el6Var = (el6) view;
            el6Var.b(tL_chatInviteExported, i - hl6Var.E);
            el6Var.I = z;
            return;
        }
        switch (i3) {
            case 9:
                xnb xnbVar = (xnb) view;
                TLRPC.ChatFull N0 = hl6Var.getMessagesController().N0(j2);
                TLRPC.Chat M02 = hl6Var.getMessagesController().M0(Long.valueOf(j2));
                if (N0 == null || !N0.paid_media_allowed || !fd2.V(M02)) {
                    xnbVar.setText(sc6.M0(2131752348, null));
                    break;
                } else {
                    xnbVar.setText(sc6.M0(2131752347, null));
                    break;
                }
                break;
            case 10:
                qk6 qk6Var = (qk6) view;
                if (i != hl6Var.R) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) hl6Var.n0.get(i - hl6Var.V);
                    TLRPC.User user2 = (TLRPC.User) hl6Var.l0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != hl6Var.W - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            qk6Var.c(user, uv2.m(0, user.first_name, user.last_name), sc6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = hl6Var.getMessagesController().X1(Long.valueOf(j));
                    i2 = hl6Var.g0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                xnb xnbVar2 = (xnb) view;
                if (i == hl6Var.H) {
                    TLRPC.ChatFull N02 = hl6Var.getMessagesController().N0(j2);
                    TLRPC.Chat M03 = hl6Var.getMessagesController().M0(Long.valueOf(j2));
                    if (N02 == null || !N02.paid_media_allowed || !fd2.V(M03)) {
                        xnbVar2.setText(sc6.M0(2131752348, null));
                        break;
                    } else {
                        xnbVar2.setText(sc6.M0(2131752347, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        kqb kqbVar;
        kqb kqbVar2;
        hl6 hl6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new kg5(context, 23);
                break;
            case 2:
                l66 l66Var = new l66(this.c, hl6Var, null, true, hl6Var.h);
                l66Var.setPermanent(true);
                l66Var.setDelegate(new fl6(this, l66Var));
                view = l66Var;
                break;
            case 3:
                kqbVar = ((e) hl6Var).resourceProvider;
                view = new o23(64, kqbVar, context);
                break;
            case 4:
                view = new efa(context, (ck9) null);
                break;
            case 5:
                view = new el6(hl6Var, context);
                break;
            case 6:
                pl4 pl4Var = new pl4(context, null);
                pl4Var.setIsSingleCell(true);
                pl4Var.setViewType(9);
                pl4Var.x = false;
                view = pl4Var;
                break;
            case 7:
                view = new efa(context, (ck9) null);
                break;
            case 8:
                gpb gpbVar = new gpb(context);
                gpbVar.b(sc6.M0(2131751532, null), false);
                nrb.X(gpbVar.getTextView(), pqb.p7, null);
                view = gpbVar;
                break;
            case 9:
                view = new xnb(context);
                break;
            case 10:
                view = new qk6(this.c, 8, 6, false, null);
                break;
            case 11:
                kqbVar2 = ((e) hl6Var).resourceProvider;
                view = new xnb(context, kqbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new al6(context), que.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                nrb.X(textView, pqb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(sc6.M0(hl6Var.h ? 2131746591 : 2131746592, null));
                b6Var.addView(textView, que.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return uv6.h(view, view, -1, -2);
    }
}
