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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uq6 extends cg9 {
    public final Context c;
    public final /* synthetic */ vq6 d;

    public uq6(vq6 vq6Var, Context context) {
        this.d = vq6Var;
        this.c = context;
    }

    @Override // ig9
    public final void A(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof eq6) {
            ((eq6) view).a();
        }
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int b = eh9Var.b();
        vq6 vq6Var = this.d;
        if (vq6Var.R == b || vq6Var.y == b) {
            return true;
        }
        if (b >= vq6Var.E && b < vq6Var.F) {
            return true;
        }
        if ((b < vq6Var.I || b >= vq6Var.J) && b != vq6Var.O) {
            return b >= vq6Var.V && b < vq6Var.W;
        }
        return true;
    }

    @Override // ig9
    public final int b() {
        return this.d.Y;
    }

    @Override // ig9
    public final int d(int i) {
        vq6 vq6Var = this.d;
        if (i == vq6Var.r) {
            return 0;
        }
        if (i == vq6Var.s || i == vq6Var.M || i == vq6Var.T || i == vq6Var.Q) {
            return 1;
        }
        if (i == vq6Var.w) {
            return 2;
        }
        if (i == vq6Var.y) {
            return 3;
        }
        if (i == vq6Var.x || i == vq6Var.K || i == vq6Var.N || i == vq6Var.S || i == vq6Var.U) {
            return 4;
        }
        if (i >= vq6Var.E && i < vq6Var.F) {
            return 5;
        }
        if (i >= vq6Var.I && i < vq6Var.J) {
            return 5;
        }
        if (i == vq6Var.G) {
            return 6;
        }
        if (i == vq6Var.L) {
            return 7;
        }
        if (i == vq6Var.O) {
            return 8;
        }
        if (i == vq6Var.P) {
            return 9;
        }
        if (i == vq6Var.R) {
            return 10;
        }
        if (i < vq6Var.V || i >= vq6Var.W) {
            return i == vq6Var.H ? 11 : 1;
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
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        vq6 vq6Var = this.d;
        ArrayList arrayList = vq6Var.j0;
        long j = vq6Var.f;
        long j2 = vq6Var.n;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        boolean z = true;
        if (i3 == 1) {
            vl5 vl5Var = (vl5) view;
            if (i == vq6Var.s) {
                if (vq6Var.p0 && j == dlc.h(vq6Var.getAccountInstance().a).n) {
                    vl5Var.setText(hi6.M0(2131746233, null));
                    return;
                } else if (j == dlc.h(vq6Var.getAccountInstance().a).n) {
                    vl5Var.setText(hi6.M0(2131752369, null));
                    return;
                } else {
                    vl5Var.setText(hi6.M0(2131746962, null));
                    return;
                }
            }
            if (i == vq6Var.M) {
                vl5Var.setText(hi6.M0(2131745652, null));
                return;
            } else if (i == vq6Var.Q) {
                vl5Var.setText(hi6.M0(2131748598, null));
                return;
            } else {
                if (i == vq6Var.T) {
                    vl5Var.setText(hi6.M0(2131748599, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            zb6 zb6Var = (zb6) view;
            zb6Var.setCanEdit(j == dlc.h(vq6Var.getAccountInstance().a).n);
            if (vq6Var.p0 && j == dlc.h(vq6Var.getAccountInstance().a).n) {
                if (vq6Var.d != null) {
                    zb6Var.setLink("https://t.me/" + bf2.K(vq6Var.c, false));
                    zb6Var.e(0, null, false);
                    zb6Var.b(true);
                    return;
                }
                return;
            }
            zb6Var.b(!vq6Var.q0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = vq6Var.e;
            if (tL_chatInviteExported2 != null) {
                zb6Var.setLink(tL_chatInviteExported2.link);
                zb6Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                zb6Var.setLink(null);
                zb6Var.e(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            y43 y43Var = (y43) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = cyb.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ezb.x(y43Var, drawable, i4, null, mode);
            ezb.x(y43Var, drawable2, cyb.e7, null, mode);
            lp2 lp2Var = new lp2(drawable, drawable2);
            String M0 = hi6.M0(2131751672, null);
            boolean z2 = !arrayList.isEmpty();
            y43Var.a.l(M0, false);
            y43Var.b.setImageDrawable(lp2Var);
            y43Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = vq6Var.E;
            if (i < i5 || i >= vq6Var.F) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) vq6Var.k0.get(i - vq6Var.I);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            sq6 sq6Var = (sq6) view;
            sq6Var.b(tL_chatInviteExported, i - vq6Var.E);
            sq6Var.I = z;
            return;
        }
        switch (i3) {
            case 9:
                mvb mvbVar = (mvb) view;
                TLRPC.ChatFull N0 = vq6Var.getMessagesController().N0(j2);
                TLRPC.Chat M02 = vq6Var.getMessagesController().M0(Long.valueOf(j2));
                if (N0 == null || !N0.paid_media_allowed || !bf2.V(M02)) {
                    mvbVar.setText(hi6.M0(2131752350, null));
                    break;
                } else {
                    mvbVar.setText(hi6.M0(2131752349, null));
                    break;
                }
                break;
            case 10:
                eq6 eq6Var = (eq6) view;
                if (i != vq6Var.R) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) vq6Var.n0.get(i - vq6Var.V);
                    TLRPC.User user2 = (TLRPC.User) vq6Var.l0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != vq6Var.W - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            eq6Var.c(user, by2.m(0, user.first_name, user.last_name), hi6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = vq6Var.getMessagesController().X1(Long.valueOf(j));
                    i2 = vq6Var.g0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                mvb mvbVar2 = (mvb) view;
                if (i == vq6Var.H) {
                    TLRPC.ChatFull N02 = vq6Var.getMessagesController().N0(j2);
                    TLRPC.Chat M03 = vq6Var.getMessagesController().M0(Long.valueOf(j2));
                    if (N02 == null || !N02.paid_media_allowed || !bf2.V(M03)) {
                        mvbVar2.setText(hi6.M0(2131752350, null));
                        break;
                    } else {
                        mvbVar2.setText(hi6.M0(2131752349, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        yxb yxbVar;
        yxb yxbVar2;
        vq6 vq6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new vl5(context, 23);
                break;
            case 2:
                zb6 zb6Var = new zb6(this.c, vq6Var, null, true, vq6Var.h);
                zb6Var.setPermanent(true);
                zb6Var.setDelegate(new tq6(this, zb6Var));
                view = zb6Var;
                break;
            case 3:
                yxbVar = ((e) vq6Var).resourceProvider;
                view = new y43(64, yxbVar, context);
                break;
            case 4:
                view = new zla(context, (ps9) null);
                break;
            case 5:
                view = new sq6(vq6Var, context);
                break;
            case 6:
                qo4 qo4Var = new qo4(context, null);
                qo4Var.setIsSingleCell(true);
                qo4Var.setViewType(9);
                qo4Var.x = false;
                view = qo4Var;
                break;
            case 7:
                view = new zla(context, (ps9) null);
                break;
            case 8:
                uwb uwbVar = new uwb(context);
                uwbVar.b(hi6.M0(2131751534, null), false);
                ezb.X(uwbVar.getTextView(), cyb.j7, null);
                view = uwbVar;
                break;
            case 9:
                view = new mvb(context);
                break;
            case 10:
                view = new eq6(this.c, 8, 6, false, null);
                break;
            case 11:
                yxbVar2 = ((e) vq6Var).resourceProvider;
                view = new mvb(context, yxbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new oq6(context), h3f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                ezb.X(textView, cyb.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(hi6.M0(vq6Var.h ? 2131746514 : 2131746515, null));
                b6Var.addView(textView, h3f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return d37.h(view, view, -1, -2);
    }
}
