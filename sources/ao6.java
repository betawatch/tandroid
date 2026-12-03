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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ao6 extends kc9 {
    public final Context c;
    public final /* synthetic */ bo6 d;

    public ao6(bo6 bo6Var, Context context) {
        this.d = bo6Var;
        this.c = context;
    }

    @Override // rc9
    public final void A(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof kn6) {
            ((kn6) view).a();
        }
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int b = od9Var.b();
        bo6 bo6Var = this.d;
        if (bo6Var.R == b || bo6Var.y == b) {
            return true;
        }
        if (b >= bo6Var.E && b < bo6Var.F) {
            return true;
        }
        if ((b < bo6Var.I || b >= bo6Var.J) && b != bo6Var.O) {
            return b >= bo6Var.V && b < bo6Var.W;
        }
        return true;
    }

    @Override // rc9
    public final int b() {
        return this.d.Y;
    }

    @Override // rc9
    public final int d(int i) {
        bo6 bo6Var = this.d;
        if (i == bo6Var.r) {
            return 0;
        }
        if (i == bo6Var.s || i == bo6Var.M || i == bo6Var.T || i == bo6Var.Q) {
            return 1;
        }
        if (i == bo6Var.w) {
            return 2;
        }
        if (i == bo6Var.y) {
            return 3;
        }
        if (i == bo6Var.x || i == bo6Var.K || i == bo6Var.N || i == bo6Var.S || i == bo6Var.U) {
            return 4;
        }
        if (i >= bo6Var.E && i < bo6Var.F) {
            return 5;
        }
        if (i >= bo6Var.I && i < bo6Var.J) {
            return 5;
        }
        if (i == bo6Var.G) {
            return 6;
        }
        if (i == bo6Var.L) {
            return 7;
        }
        if (i == bo6Var.O) {
            return 8;
        }
        if (i == bo6Var.P) {
            return 9;
        }
        if (i == bo6Var.R) {
            return 10;
        }
        if (i < bo6Var.V || i >= bo6Var.W) {
            return i == bo6Var.H ? 11 : 1;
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
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        bo6 bo6Var = this.d;
        ArrayList arrayList = bo6Var.j0;
        long j = bo6Var.f;
        long j2 = bo6Var.n;
        int i3 = od9Var.f;
        View view = od9Var.a;
        boolean z = true;
        if (i3 == 1) {
            fj5 fj5Var = (fj5) view;
            if (i == bo6Var.s) {
                if (bo6Var.p0 && j == xgc.h(bo6Var.getAccountInstance().a).n) {
                    fj5Var.setText(of6.M0(2131746305, null));
                    return;
                } else if (j == xgc.h(bo6Var.getAccountInstance().a).n) {
                    fj5Var.setText(of6.M0(2131752367, null));
                    return;
                } else {
                    fj5Var.setText(of6.M0(2131747034, null));
                    return;
                }
            }
            if (i == bo6Var.M) {
                fj5Var.setText(of6.M0(2131745727, null));
                return;
            } else if (i == bo6Var.Q) {
                fj5Var.setText(of6.M0(2131748623, null));
                return;
            } else {
                if (i == bo6Var.T) {
                    fj5Var.setText(of6.M0(2131748624, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            f96 f96Var = (f96) view;
            f96Var.setCanEdit(j == xgc.h(bo6Var.getAccountInstance().a).n);
            if (bo6Var.p0 && j == xgc.h(bo6Var.getAccountInstance().a).n) {
                if (bo6Var.d != null) {
                    f96Var.setLink("https://t.me/" + ne2.K(bo6Var.c, false));
                    f96Var.d(0, null, false);
                    f96Var.b(true);
                    return;
                }
                return;
            }
            f96Var.b(!bo6Var.q0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = bo6Var.e;
            if (tL_chatInviteExported2 != null) {
                f96Var.setLink(tL_chatInviteExported2.link);
                f96Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                f96Var.setLink(null);
                f96Var.d(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            c43 c43Var = (c43) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = wtb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.x(c43Var, drawable, i4, null, mode);
            uub.x(c43Var, drawable2, wtb.k7, null, mode);
            po2 po2Var = new po2(drawable, drawable2);
            String M0 = of6.M0(2131751670, null);
            boolean z2 = !arrayList.isEmpty();
            c43Var.a.l(M0, false);
            c43Var.b.setImageDrawable(po2Var);
            c43Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = bo6Var.E;
            if (i < i5 || i >= bo6Var.F) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) bo6Var.k0.get(i - bo6Var.I);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            yn6 yn6Var = (yn6) view;
            yn6Var.b(tL_chatInviteExported, i - bo6Var.E);
            yn6Var.I = z;
            return;
        }
        switch (i3) {
            case 9:
                frb frbVar = (frb) view;
                TLRPC.ChatFull N0 = bo6Var.getMessagesController().N0(j2);
                TLRPC.Chat M02 = bo6Var.getMessagesController().M0(Long.valueOf(j2));
                if (N0 == null || !N0.paid_media_allowed || !ne2.V(M02)) {
                    frbVar.setText(of6.M0(2131752348, null));
                    break;
                } else {
                    frbVar.setText(of6.M0(2131752347, null));
                    break;
                }
                break;
            case 10:
                kn6 kn6Var = (kn6) view;
                if (i != bo6Var.R) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) bo6Var.n0.get(i - bo6Var.V);
                    TLRPC.User user2 = (TLRPC.User) bo6Var.l0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != bo6Var.W - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            kn6Var.c(user, ix2.m(0, user.first_name, user.last_name), of6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = bo6Var.getMessagesController().X1(Long.valueOf(j));
                    i2 = bo6Var.g0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                frb frbVar2 = (frb) view;
                if (i == bo6Var.H) {
                    TLRPC.ChatFull N02 = bo6Var.getMessagesController().N0(j2);
                    TLRPC.Chat M03 = bo6Var.getMessagesController().M0(Long.valueOf(j2));
                    if (N02 == null || !N02.paid_media_allowed || !ne2.V(M03)) {
                        frbVar2.setText(of6.M0(2131752348, null));
                        break;
                    } else {
                        frbVar2.setText(of6.M0(2131752347, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        rtb rtbVar;
        rtb rtbVar2;
        bo6 bo6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new fj5(context, 23);
                break;
            case 2:
                f96 f96Var = new f96(this.c, bo6Var, null, true, bo6Var.h);
                f96Var.setPermanent(true);
                f96Var.setDelegate(new zn6(this, f96Var));
                view = f96Var;
                break;
            case 3:
                rtbVar = ((e) bo6Var).resourceProvider;
                view = new c43(64, rtbVar, context);
                break;
            case 4:
                view = new eia(context, (cn9) null);
                break;
            case 5:
                view = new yn6(bo6Var, context);
                break;
            case 6:
                kn4 kn4Var = new kn4(context, null);
                kn4Var.setIsSingleCell(true);
                kn4Var.setViewType(9);
                kn4Var.x = false;
                view = kn4Var;
                break;
            case 7:
                view = new eia(context, (cn9) null);
                break;
            case 8:
                nsb nsbVar = new nsb(context);
                nsbVar.b(of6.M0(2131751532, null), false);
                uub.X(nsbVar.getTextView(), wtb.p7, null);
                view = nsbVar;
                break;
            case 9:
                view = new frb(context);
                break;
            case 10:
                view = new kn6(this.c, 8, 6, false, null);
                break;
            case 11:
                rtbVar2 = ((e) bo6Var).resourceProvider;
                view = new frb(context, rtbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new un6(context), sye.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                uub.X(textView, wtb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(of6.M0(bo6Var.h ? 2131746586 : 2131746587, null));
                b6Var.addView(textView, sye.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return my6.h(view, view, -1, -2);
    }
}
