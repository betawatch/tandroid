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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sq6 extends zf9 {
    public final Context c;
    public final /* synthetic */ tq6 d;

    public sq6(tq6 tq6Var, Context context) {
        this.d = tq6Var;
        this.c = context;
    }

    @Override // fg9
    public final void A(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof cq6) {
            ((cq6) view).a();
        }
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int b = bh9Var.b();
        tq6 tq6Var = this.d;
        if (tq6Var.R == b || tq6Var.y == b) {
            return true;
        }
        if (b >= tq6Var.E && b < tq6Var.F) {
            return true;
        }
        if ((b < tq6Var.I || b >= tq6Var.J) && b != tq6Var.O) {
            return b >= tq6Var.V && b < tq6Var.W;
        }
        return true;
    }

    @Override // fg9
    public final int b() {
        return this.d.Y;
    }

    @Override // fg9
    public final int d(int i) {
        tq6 tq6Var = this.d;
        if (i == tq6Var.r) {
            return 0;
        }
        if (i == tq6Var.s || i == tq6Var.M || i == tq6Var.T || i == tq6Var.Q) {
            return 1;
        }
        if (i == tq6Var.w) {
            return 2;
        }
        if (i == tq6Var.y) {
            return 3;
        }
        if (i == tq6Var.x || i == tq6Var.K || i == tq6Var.N || i == tq6Var.S || i == tq6Var.U) {
            return 4;
        }
        if (i >= tq6Var.E && i < tq6Var.F) {
            return 5;
        }
        if (i >= tq6Var.I && i < tq6Var.J) {
            return 5;
        }
        if (i == tq6Var.G) {
            return 6;
        }
        if (i == tq6Var.L) {
            return 7;
        }
        if (i == tq6Var.O) {
            return 8;
        }
        if (i == tq6Var.P) {
            return 9;
        }
        if (i == tq6Var.R) {
            return 10;
        }
        if (i < tq6Var.V || i >= tq6Var.W) {
            return i == tq6Var.H ? 11 : 1;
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
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        tq6 tq6Var = this.d;
        ArrayList arrayList = tq6Var.j0;
        long j = tq6Var.f;
        long j2 = tq6Var.n;
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        boolean z = true;
        if (i3 == 1) {
            tl5 tl5Var = (tl5) view;
            if (i == tq6Var.s) {
                if (tq6Var.p0 && j == wkc.h(tq6Var.getAccountInstance().a).n) {
                    tl5Var.setText(fi6.M0(2131746233, null));
                    return;
                } else if (j == wkc.h(tq6Var.getAccountInstance().a).n) {
                    tl5Var.setText(fi6.M0(2131752369, null));
                    return;
                } else {
                    tl5Var.setText(fi6.M0(2131746962, null));
                    return;
                }
            }
            if (i == tq6Var.M) {
                tl5Var.setText(fi6.M0(2131745652, null));
                return;
            } else if (i == tq6Var.Q) {
                tl5Var.setText(fi6.M0(2131748598, null));
                return;
            } else {
                if (i == tq6Var.T) {
                    tl5Var.setText(fi6.M0(2131748599, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            xb6 xb6Var = (xb6) view;
            xb6Var.setCanEdit(j == wkc.h(tq6Var.getAccountInstance().a).n);
            if (tq6Var.p0 && j == wkc.h(tq6Var.getAccountInstance().a).n) {
                if (tq6Var.d != null) {
                    xb6Var.setLink("https://t.me/" + bf2.K(tq6Var.c, false));
                    xb6Var.e(0, null, false);
                    xb6Var.b(true);
                    return;
                }
                return;
            }
            xb6Var.b(!tq6Var.q0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tq6Var.e;
            if (tL_chatInviteExported2 != null) {
                xb6Var.setLink(tL_chatInviteExported2.link);
                xb6Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                xb6Var.setLink(null);
                xb6Var.e(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            y43 y43Var = (y43) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = vxb.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            xyb.x(y43Var, drawable, i4, null, mode);
            xyb.x(y43Var, drawable2, vxb.e7, null, mode);
            lp2 lp2Var = new lp2(drawable, drawable2);
            String M0 = fi6.M0(2131751672, null);
            boolean z2 = !arrayList.isEmpty();
            y43Var.a.l(M0, false);
            y43Var.b.setImageDrawable(lp2Var);
            y43Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = tq6Var.E;
            if (i < i5 || i >= tq6Var.F) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tq6Var.k0.get(i - tq6Var.I);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            qq6 qq6Var = (qq6) view;
            qq6Var.b(tL_chatInviteExported, i - tq6Var.E);
            qq6Var.I = z;
            return;
        }
        switch (i3) {
            case 9:
                fvb fvbVar = (fvb) view;
                TLRPC.ChatFull N0 = tq6Var.getMessagesController().N0(j2);
                TLRPC.Chat M02 = tq6Var.getMessagesController().M0(Long.valueOf(j2));
                if (N0 == null || !N0.paid_media_allowed || !bf2.V(M02)) {
                    fvbVar.setText(fi6.M0(2131752350, null));
                    break;
                } else {
                    fvbVar.setText(fi6.M0(2131752349, null));
                    break;
                }
                break;
            case 10:
                cq6 cq6Var = (cq6) view;
                if (i != tq6Var.R) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) tq6Var.n0.get(i - tq6Var.V);
                    TLRPC.User user2 = (TLRPC.User) tq6Var.l0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != tq6Var.W - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            cq6Var.c(user, by2.m(0, user.first_name, user.last_name), fi6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = tq6Var.getMessagesController().X1(Long.valueOf(j));
                    i2 = tq6Var.g0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                fvb fvbVar2 = (fvb) view;
                if (i == tq6Var.H) {
                    TLRPC.ChatFull N02 = tq6Var.getMessagesController().N0(j2);
                    TLRPC.Chat M03 = tq6Var.getMessagesController().M0(Long.valueOf(j2));
                    if (N02 == null || !N02.paid_media_allowed || !bf2.V(M03)) {
                        fvbVar2.setText(fi6.M0(2131752350, null));
                        break;
                    } else {
                        fvbVar2.setText(fi6.M0(2131752349, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        rxb rxbVar;
        rxb rxbVar2;
        tq6 tq6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new tl5(context, 23);
                break;
            case 2:
                xb6 xb6Var = new xb6(this.c, tq6Var, null, true, tq6Var.h);
                xb6Var.setPermanent(true);
                xb6Var.setDelegate(new rq6(this, xb6Var));
                view = xb6Var;
                break;
            case 3:
                rxbVar = ((e) tq6Var).resourceProvider;
                view = new y43(64, rxbVar, context);
                break;
            case 4:
                view = new wla(context, (ms9) null);
                break;
            case 5:
                view = new qq6(tq6Var, context);
                break;
            case 6:
                oo4 oo4Var = new oo4(context, null);
                oo4Var.setIsSingleCell(true);
                oo4Var.setViewType(9);
                oo4Var.x = false;
                view = oo4Var;
                break;
            case 7:
                view = new wla(context, (ms9) null);
                break;
            case 8:
                nwb nwbVar = new nwb(context);
                nwbVar.b(fi6.M0(2131751534, null), false);
                xyb.X(nwbVar.getTextView(), vxb.j7, null);
                view = nwbVar;
                break;
            case 9:
                view = new fvb(context);
                break;
            case 10:
                view = new cq6(this.c, 8, 6, false, null);
                break;
            case 11:
                rxbVar2 = ((e) tq6Var).resourceProvider;
                view = new fvb(context, rxbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new mq6(context), x2f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                xyb.X(textView, vxb.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(fi6.M0(tq6Var.h ? 2131746514 : 2131746515, null));
                b6Var.addView(textView, x2f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return a37.h(view, view, -1, -2);
    }
}
