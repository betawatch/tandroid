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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ix6 extends no9 {
    public final Context c;
    public final /* synthetic */ jx6 d;

    public ix6(jx6 jx6Var, Context context) {
        this.d = jx6Var;
        this.c = context;
    }

    @Override // to9
    public final void A(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof sw6) {
            ((sw6) view).a();
        }
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int b = pp9Var.b();
        jx6 jx6Var = this.d;
        if (jx6Var.U == b || jx6Var.y == b) {
            return true;
        }
        if (b >= jx6Var.H && b < jx6Var.I) {
            return true;
        }
        if ((b < jx6Var.L || b >= jx6Var.M) && b != jx6Var.R) {
            return b >= jx6Var.Y && b < jx6Var.Z;
        }
        return true;
    }

    @Override // to9
    public final int b() {
        return this.d.b0;
    }

    @Override // to9
    public final int d(int i) {
        jx6 jx6Var = this.d;
        if (i == jx6Var.r) {
            return 0;
        }
        if (i == jx6Var.s || i == jx6Var.P || i == jx6Var.W || i == jx6Var.T) {
            return 1;
        }
        if (i == jx6Var.w) {
            return 2;
        }
        if (i == jx6Var.y) {
            return 3;
        }
        if (i == jx6Var.x || i == jx6Var.N || i == jx6Var.Q || i == jx6Var.V || i == jx6Var.X) {
            return 4;
        }
        if (i >= jx6Var.H && i < jx6Var.I) {
            return 5;
        }
        if (i >= jx6Var.L && i < jx6Var.M) {
            return 5;
        }
        if (i == jx6Var.J) {
            return 6;
        }
        if (i == jx6Var.O) {
            return 7;
        }
        if (i == jx6Var.R) {
            return 8;
        }
        if (i == jx6Var.S) {
            return 9;
        }
        if (i == jx6Var.U) {
            return 10;
        }
        if (i < jx6Var.Y || i >= jx6Var.Z) {
            return i == jx6Var.K ? 11 : 1;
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
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        jx6 jx6Var = this.d;
        ArrayList arrayList = jx6Var.m0;
        long j = jx6Var.f;
        long j2 = jx6Var.n;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        boolean z = true;
        if (i3 == 1) {
            or5 or5Var = (or5) view;
            if (i == jx6Var.s) {
                if (jx6Var.s0 && j == mfe.h(jx6Var.getAccountInstance().a).n) {
                    or5Var.setText(qo6.M0(2131746155, null));
                    return;
                } else if (j == mfe.h(jx6Var.getAccountInstance().a).n) {
                    or5Var.setText(qo6.M0(2131752334, null));
                    return;
                } else {
                    or5Var.setText(qo6.M0(2131746885, null));
                    return;
                }
            }
            if (i == jx6Var.P) {
                or5Var.setText(qo6.M0(2131745574, null));
                return;
            } else if (i == jx6Var.T) {
                or5Var.setText(qo6.M0(2131748519, null));
                return;
            } else {
                if (i == jx6Var.W) {
                    or5Var.setText(qo6.M0(2131748520, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            ji6 ji6Var = (ji6) view;
            ji6Var.setCanEdit(j == mfe.h(jx6Var.getAccountInstance().a).n);
            if (jx6Var.s0 && j == mfe.h(jx6Var.getAccountInstance().a).n) {
                if (jx6Var.d != null) {
                    ji6Var.setLink("https://t.me/" + yg2.K(jx6Var.c, false));
                    ji6Var.e(0, null, false);
                    ji6Var.b(true);
                    return;
                }
                return;
            }
            ji6Var.b(!jx6Var.t0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = jx6Var.e;
            if (tL_chatInviteExported2 != null) {
                ji6Var.setLink(tL_chatInviteExported2.link);
                ji6Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                ji6Var.setLink(null);
                ji6Var.e(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            y63 y63Var = (y63) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = ord.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qsd.x(y63Var, drawable, i4, null, mode);
            qsd.x(y63Var, drawable2, ord.e7, null, mode);
            kr2 kr2Var = new kr2(drawable, drawable2);
            String M0 = qo6.M0(2131751636, null);
            boolean z2 = !arrayList.isEmpty();
            y63Var.a.l(M0, false);
            y63Var.b.setImageDrawable(kr2Var);
            y63Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = jx6Var.H;
            if (i < i5 || i >= jx6Var.I) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) jx6Var.n0.get(i - jx6Var.L);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            gx6 gx6Var = (gx6) view;
            gx6Var.b(tL_chatInviteExported, i - jx6Var.H);
            gx6Var.L = z;
            return;
        }
        switch (i3) {
            case 9:
                xod xodVar = (xod) view;
                TLRPC.ChatFull P0 = jx6Var.getMessagesController().P0(j2);
                TLRPC.Chat O0 = jx6Var.getMessagesController().O0(Long.valueOf(j2));
                if (P0 == null || !P0.paid_media_allowed || !yg2.V(O0)) {
                    xodVar.setText(qo6.M0(2131752315, null));
                    break;
                } else {
                    xodVar.setText(qo6.M0(2131752314, null));
                    break;
                }
                break;
            case 10:
                sw6 sw6Var = (sw6) view;
                if (i != jx6Var.U) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) jx6Var.q0.get(i - jx6Var.Y);
                    TLRPC.User user2 = (TLRPC.User) jx6Var.o0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != jx6Var.Z - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            sw6Var.c(user, b03.m(0, user.first_name, user.last_name), qo6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = jx6Var.getMessagesController().b2(Long.valueOf(j));
                    i2 = jx6Var.j0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                xod xodVar2 = (xod) view;
                if (i == jx6Var.K) {
                    TLRPC.ChatFull P02 = jx6Var.getMessagesController().P0(j2);
                    TLRPC.Chat O02 = jx6Var.getMessagesController().O0(Long.valueOf(j2));
                    if (P02 == null || !P02.paid_media_allowed || !yg2.V(O02)) {
                        xodVar2.setText(qo6.M0(2131752315, null));
                        break;
                    } else {
                        xodVar2.setText(qo6.M0(2131752314, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        krd krdVar;
        krd krdVar2;
        jx6 jx6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new or5(context, 23);
                break;
            case 2:
                ji6 ji6Var = new ji6(this.c, jx6Var, null, true, jx6Var.h);
                ji6Var.setPermanent(true);
                ji6Var.setDelegate(new hx6(this, ji6Var));
                view = ji6Var;
                break;
            case 3:
                krdVar = ((e) jx6Var).resourceProvider;
                view = new y63(64, krdVar, context);
                break;
            case 4:
                view = new iva(context, (de9) null);
                break;
            case 5:
                view = new gx6(jx6Var, context);
                break;
            case 6:
                it4 it4Var = new it4(context, null);
                it4Var.setIsSingleCell(true);
                it4Var.setViewType(9);
                it4Var.x = false;
                view = it4Var;
                break;
            case 7:
                view = new iva(context, (de9) null);
                break;
            case 8:
                fqd fqdVar = new fqd(context);
                fqdVar.b(qo6.M0(2131751498, null), false);
                qsd.X(fqdVar.getTextView(), ord.j7, null);
                view = fqdVar;
                break;
            case 9:
                view = new xod(context);
                break;
            case 10:
                view = new sw6(8, 6, null, this.c, false);
                break;
            case 11:
                krdVar2 = ((e) jx6Var).resourceProvider;
                view = new xod(context, krdVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 21);
                b6Var.addView(new cx6(context), tzg.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                qsd.X(textView, ord.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(qo6.M0(jx6Var.h ? 2131746436 : 2131746437, null));
                b6Var.addView(textView, tzg.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return qz6.h(view, view, -1, -2);
    }
}
