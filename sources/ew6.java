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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ew6 extends an9 {
    public final Context c;
    public final /* synthetic */ fw6 d;

    public ew6(fw6 fw6Var, Context context) {
        this.d = fw6Var;
        this.c = context;
    }

    @Override // gn9
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof ov6) {
            ((ov6) view).a();
        }
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int b = co9Var.b();
        fw6 fw6Var = this.d;
        if (fw6Var.U == b || fw6Var.y == b) {
            return true;
        }
        if (b >= fw6Var.H && b < fw6Var.I) {
            return true;
        }
        if ((b < fw6Var.L || b >= fw6Var.M) && b != fw6Var.R) {
            return b >= fw6Var.Y && b < fw6Var.Z;
        }
        return true;
    }

    @Override // gn9
    public final int b() {
        return this.d.b0;
    }

    @Override // gn9
    public final int d(int i) {
        fw6 fw6Var = this.d;
        if (i == fw6Var.r) {
            return 0;
        }
        if (i == fw6Var.s || i == fw6Var.P || i == fw6Var.W || i == fw6Var.T) {
            return 1;
        }
        if (i == fw6Var.w) {
            return 2;
        }
        if (i == fw6Var.y) {
            return 3;
        }
        if (i == fw6Var.x || i == fw6Var.N || i == fw6Var.Q || i == fw6Var.V || i == fw6Var.X) {
            return 4;
        }
        if (i >= fw6Var.H && i < fw6Var.I) {
            return 5;
        }
        if (i >= fw6Var.L && i < fw6Var.M) {
            return 5;
        }
        if (i == fw6Var.J) {
            return 6;
        }
        if (i == fw6Var.O) {
            return 7;
        }
        if (i == fw6Var.R) {
            return 8;
        }
        if (i == fw6Var.S) {
            return 9;
        }
        if (i == fw6Var.U) {
            return 10;
        }
        if (i < fw6Var.Y || i >= fw6Var.Z) {
            return i == fw6Var.K ? 11 : 1;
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
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        fw6 fw6Var = this.d;
        ArrayList arrayList = fw6Var.m0;
        long j = fw6Var.f;
        long j2 = fw6Var.n;
        int i3 = co9Var.f;
        View view = co9Var.a;
        boolean z = true;
        if (i3 == 1) {
            qq5 qq5Var = (qq5) view;
            if (i == fw6Var.s) {
                if (fw6Var.s0 && j == ztc.h(fw6Var.getAccountInstance().a).n) {
                    qq5Var.setText(on6.M0(2131746197, null));
                    return;
                } else if (j == ztc.h(fw6Var.getAccountInstance().a).n) {
                    qq5Var.setText(on6.M0(2131752369, null));
                    return;
                } else {
                    qq5Var.setText(on6.M0(2131746926, null));
                    return;
                }
            }
            if (i == fw6Var.P) {
                qq5Var.setText(on6.M0(2131745616, null));
                return;
            } else if (i == fw6Var.T) {
                qq5Var.setText(on6.M0(2131748562, null));
                return;
            } else {
                if (i == fw6Var.W) {
                    qq5Var.setText(on6.M0(2131748563, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            gh6 gh6Var = (gh6) view;
            gh6Var.setCanEdit(j == ztc.h(fw6Var.getAccountInstance().a).n);
            if (fw6Var.s0 && j == ztc.h(fw6Var.getAccountInstance().a).n) {
                if (fw6Var.d != null) {
                    gh6Var.setLink("https://t.me/" + dg2.K(fw6Var.c, false));
                    gh6Var.e(0, null, false);
                    gh6Var.b(true);
                    return;
                }
                return;
            }
            gh6Var.b(!fw6Var.t0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = fw6Var.e;
            if (tL_chatInviteExported2 != null) {
                gh6Var.setLink(tL_chatInviteExported2.link);
                gh6Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                gh6Var.setLink(null);
                gh6Var.e(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            c63 c63Var = (c63) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = j6c.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            m7c.x(c63Var, drawable, i4, null, mode);
            m7c.x(c63Var, drawable2, j6c.e7, null, mode);
            pq2 pq2Var = new pq2(drawable, drawable2);
            String M0 = on6.M0(2131751672, null);
            boolean z2 = !arrayList.isEmpty();
            c63Var.a.l(M0, false);
            c63Var.b.setImageDrawable(pq2Var);
            c63Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = fw6Var.H;
            if (i < i5 || i >= fw6Var.I) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) fw6Var.n0.get(i - fw6Var.L);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            cw6 cw6Var = (cw6) view;
            cw6Var.b(tL_chatInviteExported, i - fw6Var.H);
            cw6Var.L = z;
            return;
        }
        switch (i3) {
            case 9:
                r3c r3cVar = (r3c) view;
                TLRPC.ChatFull N0 = fw6Var.getMessagesController().N0(j2);
                TLRPC.Chat M02 = fw6Var.getMessagesController().M0(Long.valueOf(j2));
                if (N0 == null || !N0.paid_media_allowed || !dg2.V(M02)) {
                    r3cVar.setText(on6.M0(2131752350, null));
                    break;
                } else {
                    r3cVar.setText(on6.M0(2131752349, null));
                    break;
                }
                break;
            case 10:
                ov6 ov6Var = (ov6) view;
                if (i != fw6Var.U) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) fw6Var.q0.get(i - fw6Var.Y);
                    TLRPC.User user2 = (TLRPC.User) fw6Var.o0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != fw6Var.Z - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            ov6Var.c(user, gz2.m(0, user.first_name, user.last_name), on6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = fw6Var.getMessagesController().X1(Long.valueOf(j));
                    i2 = fw6Var.j0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                r3c r3cVar2 = (r3c) view;
                if (i == fw6Var.K) {
                    TLRPC.ChatFull N02 = fw6Var.getMessagesController().N0(j2);
                    TLRPC.Chat M03 = fw6Var.getMessagesController().M0(Long.valueOf(j2));
                    if (N02 == null || !N02.paid_media_allowed || !dg2.V(M03)) {
                        r3cVar2.setText(on6.M0(2131752350, null));
                        break;
                    } else {
                        r3cVar2.setText(on6.M0(2131752349, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        f6c f6cVar;
        f6c f6cVar2;
        fw6 fw6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new qq5(context, 23);
                break;
            case 2:
                gh6 gh6Var = new gh6(this.c, fw6Var, null, true, fw6Var.h);
                gh6Var.setPermanent(true);
                gh6Var.setDelegate(new dw6(this, gh6Var));
                view = gh6Var;
                break;
            case 3:
                f6cVar = ((e) fw6Var).resourceProvider;
                view = new c63(64, f6cVar, context);
                break;
            case 4:
                view = new aua(context, (le9) null);
                break;
            case 5:
                view = new cw6(fw6Var, context);
                break;
            case 6:
                js4 js4Var = new js4(context, null);
                js4Var.setIsSingleCell(true);
                js4Var.setViewType(9);
                js4Var.x = false;
                view = js4Var;
                break;
            case 7:
                view = new aua(context, (le9) null);
                break;
            case 8:
                z4c z4cVar = new z4c(context);
                z4cVar.b(on6.M0(2131751534, null), false);
                m7c.X(z4cVar.getTextView(), j6c.j7, null);
                view = z4cVar;
                break;
            case 9:
                view = new r3c(context);
                break;
            case 10:
                view = new ov6(this.c, 8, 6, false, null);
                break;
            case 11:
                f6cVar2 = ((e) fw6Var).resourceProvider;
                view = new r3c(context, f6cVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new yv6(context), zdf.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                m7c.X(textView, j6c.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(on6.M0(fw6Var.h ? 2131746478 : 2131746479, null));
                b6Var.addView(textView, zdf.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return ny6.g(view, view, -1, -2);
    }
}
