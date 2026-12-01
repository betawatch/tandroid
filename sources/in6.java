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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class in6 extends sb9 {
    public final Context c;
    public final /* synthetic */ jn6 d;

    public in6(jn6 jn6Var, Context context) {
        this.d = jn6Var;
        this.c = context;
    }

    @Override // bc9
    public final void A(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof sm6) {
            ((sm6) view).a();
        }
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int b = yc9Var.b();
        jn6 jn6Var = this.d;
        if (jn6Var.R == b || jn6Var.y == b) {
            return true;
        }
        if (b >= jn6Var.E && b < jn6Var.F) {
            return true;
        }
        if ((b < jn6Var.I || b >= jn6Var.J) && b != jn6Var.O) {
            return b >= jn6Var.V && b < jn6Var.W;
        }
        return true;
    }

    @Override // bc9
    public final int b() {
        return this.d.Y;
    }

    @Override // bc9
    public final int d(int i) {
        jn6 jn6Var = this.d;
        if (i == jn6Var.r) {
            return 0;
        }
        if (i == jn6Var.s || i == jn6Var.M || i == jn6Var.T || i == jn6Var.Q) {
            return 1;
        }
        if (i == jn6Var.w) {
            return 2;
        }
        if (i == jn6Var.y) {
            return 3;
        }
        if (i == jn6Var.x || i == jn6Var.K || i == jn6Var.N || i == jn6Var.S || i == jn6Var.U) {
            return 4;
        }
        if (i >= jn6Var.E && i < jn6Var.F) {
            return 5;
        }
        if (i >= jn6Var.I && i < jn6Var.J) {
            return 5;
        }
        if (i == jn6Var.G) {
            return 6;
        }
        if (i == jn6Var.L) {
            return 7;
        }
        if (i == jn6Var.O) {
            return 8;
        }
        if (i == jn6Var.P) {
            return 9;
        }
        if (i == jn6Var.R) {
            return 10;
        }
        if (i < jn6Var.V || i >= jn6Var.W) {
            return i == jn6Var.H ? 11 : 1;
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
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        jn6 jn6Var = this.d;
        ArrayList arrayList = jn6Var.j0;
        long j = jn6Var.f;
        long j2 = jn6Var.n;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        boolean z = true;
        if (i3 == 1) {
            mi5 mi5Var = (mi5) view;
            if (i == jn6Var.s) {
                if (jn6Var.p0 && j == bgc.h(jn6Var.getAccountInstance().a).n) {
                    mi5Var.setText(ve6.M0(2131746310, null));
                    return;
                } else if (j == bgc.h(jn6Var.getAccountInstance().a).n) {
                    mi5Var.setText(ve6.M0(2131752367, null));
                    return;
                } else {
                    mi5Var.setText(ve6.M0(2131747039, null));
                    return;
                }
            }
            if (i == jn6Var.M) {
                mi5Var.setText(ve6.M0(2131745732, null));
                return;
            } else if (i == jn6Var.Q) {
                mi5Var.setText(ve6.M0(2131748626, null));
                return;
            } else {
                if (i == jn6Var.T) {
                    mi5Var.setText(ve6.M0(2131748627, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            m86 m86Var = (m86) view;
            m86Var.setCanEdit(j == bgc.h(jn6Var.getAccountInstance().a).n);
            if (jn6Var.p0 && j == bgc.h(jn6Var.getAccountInstance().a).n) {
                if (jn6Var.d != null) {
                    m86Var.setLink("https://t.me/" + ae2.K(jn6Var.c, false));
                    m86Var.d(0, null, false);
                    m86Var.b(true);
                    return;
                }
                return;
            }
            m86Var.b(!jn6Var.q0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = jn6Var.e;
            if (tL_chatInviteExported2 != null) {
                m86Var.setLink(tL_chatInviteExported2.link);
                m86Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                m86Var.setLink(null);
                m86Var.d(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            j33 j33Var = (j33) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = ctb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            aub.x(j33Var, drawable, i4, null, mode);
            aub.x(j33Var, drawable2, ctb.k7, null, mode);
            co2 co2Var = new co2(drawable, drawable2);
            String M0 = ve6.M0(2131751670, null);
            boolean z2 = !arrayList.isEmpty();
            j33Var.a.l(M0, false);
            j33Var.b.setImageDrawable(co2Var);
            j33Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = jn6Var.E;
            if (i < i5 || i >= jn6Var.F) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) jn6Var.k0.get(i - jn6Var.I);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            gn6 gn6Var = (gn6) view;
            gn6Var.b(tL_chatInviteExported, i - jn6Var.E);
            gn6Var.I = z;
            return;
        }
        switch (i3) {
            case 9:
                lqb lqbVar = (lqb) view;
                TLRPC.ChatFull N0 = jn6Var.getMessagesController().N0(j2);
                TLRPC.Chat M02 = jn6Var.getMessagesController().M0(Long.valueOf(j2));
                if (N0 == null || !N0.paid_media_allowed || !ae2.V(M02)) {
                    lqbVar.setText(ve6.M0(2131752348, null));
                    break;
                } else {
                    lqbVar.setText(ve6.M0(2131752347, null));
                    break;
                }
                break;
            case 10:
                sm6 sm6Var = (sm6) view;
                if (i != jn6Var.R) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) jn6Var.n0.get(i - jn6Var.V);
                    TLRPC.User user2 = (TLRPC.User) jn6Var.l0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != jn6Var.W - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            sm6Var.c(user, pw2.m(0, user.first_name, user.last_name), ve6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = jn6Var.getMessagesController().X1(Long.valueOf(j));
                    i2 = jn6Var.g0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                lqb lqbVar2 = (lqb) view;
                if (i == jn6Var.H) {
                    TLRPC.ChatFull N02 = jn6Var.getMessagesController().N0(j2);
                    TLRPC.Chat M03 = jn6Var.getMessagesController().M0(Long.valueOf(j2));
                    if (N02 == null || !N02.paid_media_allowed || !ae2.V(M03)) {
                        lqbVar2.setText(ve6.M0(2131752348, null));
                        break;
                    } else {
                        lqbVar2.setText(ve6.M0(2131752347, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        ysb ysbVar;
        ysb ysbVar2;
        jn6 jn6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new mi5(context, 23);
                break;
            case 2:
                m86 m86Var = new m86(this.c, jn6Var, null, true, jn6Var.h);
                m86Var.setPermanent(true);
                m86Var.setDelegate(new hn6(this, m86Var));
                view = m86Var;
                break;
            case 3:
                ysbVar = ((e) jn6Var).resourceProvider;
                view = new j33(64, ysbVar, context);
                break;
            case 4:
                view = new oha(context, (mm9) null);
                break;
            case 5:
                view = new gn6(jn6Var, context);
                break;
            case 6:
                sm4 sm4Var = new sm4(context, null);
                sm4Var.setIsSingleCell(true);
                sm4Var.setViewType(9);
                sm4Var.x = false;
                view = sm4Var;
                break;
            case 7:
                view = new oha(context, (mm9) null);
                break;
            case 8:
                trb trbVar = new trb(context);
                trbVar.b(ve6.M0(2131751532, null), false);
                aub.X(trbVar.getTextView(), ctb.p7, null);
                view = trbVar;
                break;
            case 9:
                view = new lqb(context);
                break;
            case 10:
                view = new sm6(this.c, 8, 6, false, null);
                break;
            case 11:
                ysbVar2 = ((e) jn6Var).resourceProvider;
                view = new lqb(context, ysbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new cn6(context), uxe.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                aub.X(textView, ctb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(ve6.M0(jn6Var.h ? 2131746591 : 2131746592, null));
                b6Var.addView(textView, uxe.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return sw6.h(view, view, -1, -2);
    }
}
