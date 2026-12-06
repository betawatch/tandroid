// default package

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h41 {
    public final e a;
    public final FrameLayout b;
    public final nvb c;

    public h41(e eVar) {
        if (eVar == null || eVar.getLastStoryViewer() == null || !eVar.getLastStoryViewer().x()) {
            this.a = eVar;
            this.b = null;
            this.c = eVar != null ? eVar.getResourceProvider() : null;
        } else {
            this.a = null;
            dd8 currentPeerView = eVar.getLastStoryViewer().o0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.C0 : null;
            this.c = eVar.getLastStoryViewer().E;
        }
    }

    public static z31 A(e eVar, boolean z, nvb nvbVar) {
        return z(eVar, z ? 3 : 4, 0, nvbVar);
    }

    public static z31 B(e eVar, boolean z, vt6 vt6Var, mn1 mn1Var, nvb nvbVar) {
        String str;
        int i;
        int i2;
        g31 g31Var = new g31(eVar.getParentActivity(), nvbVar);
        g31Var.g(z ? R.raw.ic_pin : R.raw.ic_unpin, 28, 28, "Pin", "Line");
        TextView textView = g31Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i = 2131748288;
        } else {
            str = "MessageUnpinnedHint";
            i = 2131748210;
        }
        textView.setText(fg6.M0(i, str));
        if (z) {
            i2 = 1500;
        } else {
            x31 x31Var = new x31(nvbVar, eVar.getParentActivity(), true);
            x31Var.b = vt6Var;
            x31Var.c = mn1Var;
            g31Var.setButton(x31Var);
            i2 = 5000;
        }
        return z31.g(eVar, g31Var, i2);
    }

    public static z31 C(String str, e eVar) {
        g31 g31Var = new g31(eVar.getParentActivity(), eVar.getResourceProvider());
        g31Var.h(R.raw.ic_admin, "Shield");
        to9.r("UserSetAsAdminHint", null, 2131743277, new Object[]{str}, g31Var.b);
        return z31.g(eVar, g31Var, 1500);
    }

    public static z31 D(e eVar, TLRPC.User user, String str) {
        g31 g31Var = new g31(eVar.getParentActivity(), eVar.getResourceProvider());
        g31Var.h(R.raw.ic_ban, "Hand");
        to9.r("UserRemovedFromChatHint", null, 2131743328, new Object[]{user.deleted ? fg6.a0("HiddenName", null, 2131749075, new Object[0]) : user.first_name, str}, g31Var.b);
        return z31.g(eVar, g31Var, 1500);
    }

    public static z31 F(FrameLayout frameLayout, boolean z) {
        return new h41(frameLayout, null).m(z ? g41.h : g41.e, 1, -115203550, -1, null);
    }

    public static z31 S(int i, nvb nvbVar, e eVar) {
        String M0;
        g31 g31Var = new g31(eVar.getParentActivity(), nvbVar);
        boolean z = true;
        if (i == 0) {
            M0 = fg6.M0(2131744947, null);
        } else {
            if (i != 1) {
                hb8.i();
                return null;
            }
            M0 = fg6.M0(2131744949, null);
            z = false;
        }
        if (z) {
            g31Var.h(R.raw.sound_on, new String[0]);
        } else {
            g31Var.h(R.raw.sound_off, new String[0]);
        }
        g31Var.b.setText(M0);
        return z31.g(eVar, g31Var, 1500);
    }

    public static String W(String str) {
        return "STARGIFT_ALREADY_TRANSFERRED".equals(str) ? fg6.M0(2131749691, null) : fg6.a0(null, null, 2131743475, str);
    }

    public static h41 Y() {
        e S = LaunchActivity.S();
        if (S == null) {
            return new h41(s21.a(a.b), null);
        }
        Dialog dialog = S.visibleDialog;
        return dialog instanceof qy0 ? new h41(((qy0) dialog).c, S.getResourceProvider()) : dialog instanceof cz ? new h41(((cz) dialog).b, S.getResourceProvider()) : b0(S);
    }

    public static boolean a(e eVar) {
        return (eVar == null || eVar.getParentActivity() == null || eVar.getLayoutContainer() == null) ? false : true;
    }

    public static h41 a0(FrameLayout frameLayout, nvb nvbVar) {
        return new h41(frameLayout, nvbVar);
    }

    public static h41 b0(e eVar) {
        return eVar == null ? Y() : new h41(eVar);
    }

    public static void c0(String str) {
        if (LaunchActivity.E1) {
            Y().t(W(str), null).j();
        }
    }

    public static z31 d(e eVar, boolean z) {
        String M0;
        g31 g31Var = new g31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            g31Var.h(R.raw.ic_ban, "Hand");
            M0 = fg6.M0(2131743358, null);
        } else {
            g31Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = fg6.M0(2131743272, null);
        }
        g31Var.b.setText(ul.U2(M0));
        return z31.g(eVar, g31Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, nvb nvbVar) {
        if (LaunchActivity.E1) {
            if (frameLayout == null) {
                c0(str);
                return;
            }
            z31 t = new h41(frameLayout, nvbVar).t(W(str), null);
            t.s = false;
            t.j();
        }
    }

    public static void e0(TLRPC.TL_error tL_error) {
        if (LaunchActivity.E1) {
            if (tL_error == null || tL_error.code != 406) {
                Y().t(W(tL_error.text), null).j();
            }
        }
    }

    public static z31 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static z31 l(String str, e eVar, boolean z) {
        String M0;
        g31 g31Var = new g31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            M0 = fg6.a0(null, null, z ? 2131751370 : 2131751368, str);
        } else {
            M0 = fg6.M0(z ? 2131751371 : 2131751369, null);
        }
        g31Var.b.setText(ul.U2(M0));
        g31Var.h((z || str != null) ? R.raw.e_hand_2 : R.raw.contact_check, new String[0]);
        return z31.g(eVar, g31Var, 5000);
    }

    public static z31 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, pg2 pg2Var) {
        g31 g31Var;
        int i6;
        SpannableStringBuilder U2;
        z31 g;
        if (!uic.h(uic.t0).p() || eVar == null || i > 1 || j != uic.h(uic.t0).n || z) {
            g31Var = new g31(i3, i4, eVar != null ? eVar.getResourceProvider() : null, context);
        } else {
            g31Var = new k31(i2, eVar);
        }
        g31 g31Var2 = g31Var;
        byte b = 0;
        boolean z2 = pg2Var != null;
        d41 d41Var = pg2Var != null ? new d41(new boolean[]{false}, pg2Var, b) : null;
        if (i > 1) {
            i6 = 2;
            U2 = i2 <= 1 ? ul.U2(fg6.G(i, "FwdMessageToManyChats", new Object[0])) : ul.U2(fg6.G(i, "FwdMessagesToManyChats", new Object[0]));
            g31Var2.g(R.raw.forward, 30, 30, new String[0]);
        } else if (j == uic.h(uic.t0).n) {
            byte b2 = 15;
            if (i2 <= 1) {
                U2 = ul.P2(fg6.M0(2131750452, null), -1, 2, z ? new uc((byte) 16) : new uc(b2), null);
            } else {
                U2 = ul.P2(fg6.M0(2131750445, null), -1, 2, new uc(b2), null);
            }
            g31Var2.g(R.raw.saved_messages, 30, 30, new String[0]);
            i6 = 2;
        } else {
            i6 = 2;
            pg2 pg2Var2 = new pg2((Object) d41Var, (Object) eVar, j, (byte) 12);
            boolean y = ai3.y(j);
            int i7 = uic.t0;
            if (y) {
                TLRPC.Chat M0 = qh7.s1(i7).M0(Long.valueOf(-j));
                U2 = i2 <= 1 ? eVar != null ? ul.P2(fg6.a0(null, null, 2131750456, M0.title), -1, 2, pg2Var2, null) : ul.U2(fg6.a0(null, null, 2131750456, M0.title)) : eVar != null ? ul.P2(fg6.a0(null, null, 2131750449, M0.title), -1, 2, pg2Var2, null) : ul.U2(fg6.a0(null, null, 2131750449, M0.title));
            } else {
                TLRPC.User X1 = qh7.s1(i7).X1(Long.valueOf(j));
                if (i2 <= 1) {
                    int i8 = z2 ? 2131750450 : 2131750451;
                    U2 = eVar != null ? ul.P2(fg6.a0(null, null, i8, ijc.k(X1, true)), -1, 2, pg2Var2, null) : ul.U2(fg6.a0(null, null, i8, ijc.k(X1, true)));
                } else {
                    int i9 = z2 ? 2131750443 : 2131750444;
                    U2 = eVar != null ? ul.P2(fg6.a0(null, null, i9, ijc.k(X1, true)), -1, 2, pg2Var2, null) : ul.U2(fg6.a0(null, null, i9, ijc.k(X1, true)));
                }
            }
            g31Var2.g(R.raw.forward, 30, 30, new String[0]);
        }
        g31Var2.b.setText(U2);
        if (z2) {
            x31 x31Var = new x31(eVar != null ? eVar.getResourceProvider() : null, g31Var2.getContext(), true, true);
            x31Var.b = null;
            x31Var.c = d41Var;
            g31Var2.setButton(x31Var);
        }
        g31Var2.postDelayed(new a41(g31Var2, b), 300L);
        if (frameLayout != null) {
            g = z31.f(frameLayout, g31Var2, i5);
        } else {
            if (eVar == null) {
                hb8.i();
                return null;
            }
            g = z31.g(eVar, g31Var2, i5);
        }
        if (g31Var2 instanceof k31) {
            g31Var2.b.setSingleLine(false);
            g31Var2.b.setMaxLines(i6);
            ((k31) g31Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static z31 x(Activity activity, FrameLayout frameLayout, int i, long j, int i2, int i3) {
        SpannableStringBuilder U2;
        int i4;
        SpannableStringBuilder spannableStringBuilder;
        g31 g31Var = new g31(i2, i3, null, activity);
        byte b = 1;
        if (i > 1) {
            U2 = ul.U2(fg6.a0("InvLinkToChats", null, 2131748934, fg6.G(i, "Chats", new Object[0])));
            g31Var.g(R.raw.forward, 30, 30, new String[0]);
        } else {
            if (j == uic.h(uic.t0).n) {
                spannableStringBuilder = ul.U2(fg6.M0(2131748932, null));
                g31Var.g(R.raw.saved_messages, 30, 30, new String[0]);
                i4 = -1;
                g31Var.b.setText(spannableStringBuilder);
                if (i4 > 0) {
                    g31Var.postDelayed(new a41(g31Var, b), i4);
                }
                return z31.f(frameLayout, g31Var, 1500);
            }
            boolean y = ai3.y(j);
            int i5 = uic.t0;
            U2 = y ? ul.U2(fg6.a0("InvLinkToGroup", null, 2131748933, qh7.s1(i5).M0(Long.valueOf(-j)).title)) : ul.U2(fg6.a0("InvLinkToUser", null, 2131748931, ijc.k(qh7.s1(i5).X1(Long.valueOf(j)), true)));
            g31Var.g(R.raw.forward, 30, 30, new String[0]);
        }
        SpannableStringBuilder spannableStringBuilder2 = U2;
        i4 = 300;
        spannableStringBuilder = spannableStringBuilder2;
        g31Var.b.setText(spannableStringBuilder);
        if (i4 > 0) {
        }
        return z31.f(frameLayout, g31Var, 1500);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static z31 z(e eVar, int i, int i2, nvb nvbVar) {
        String a0;
        boolean z;
        g31 g31Var = new g31(eVar.getParentActivity(), nvbVar);
        boolean z2 = true;
        if (i == 0) {
            a0 = fg6.a0("NotificationsMutedForHint", null, 2131747575, fg6.G(1, "Hours", new Object[0]));
        } else if (i == 1) {
            a0 = fg6.a0("NotificationsMutedForHint", null, 2131747575, fg6.G(8, "Hours", new Object[0]));
        } else if (i == 2) {
            a0 = fg6.a0("NotificationsMutedForHint", null, 2131747575, fg6.G(2, "Days", new Object[0]));
        } else {
            if (i != 3) {
                if (i == 4) {
                    a0 = fg6.M0(2131747530, null);
                    z = false;
                    z2 = false;
                } else {
                    if (i != 5) {
                        hb8.i();
                        return null;
                    }
                    a0 = fg6.a0("NotificationsMutedForHint", null, 2131747575, fg6.c0(i2));
                    z = true;
                }
                if (!z2) {
                    g31Var.h(R.raw.mute_for, new String[0]);
                } else if (z) {
                    g31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
                } else {
                    g31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
                }
                g31Var.b.setText(a0);
                return z31.g(eVar, g31Var, 1500);
            }
            a0 = fg6.M0(2131747574, null);
        }
        z = true;
        z2 = false;
        if (!z2) {
        }
        g31Var.b.setText(a0);
        return z31.g(eVar, g31Var, 1500);
    }

    public final z31 E(nvb nvbVar) {
        g31 g31Var = new g31(X(), nvbVar);
        g31Var.h(R.raw.chats_infotip, new String[0]);
        g31Var.b.setText(fg6.M0(2131745895, null));
        return b(g31Var, 1500);
    }

    public final z31 G(int i, int i2, CharSequence charSequence) {
        g31 g31Var = new g31(X(), this.c);
        g31Var.g(i, 36, 36, new String[0]);
        if (charSequence != null) {
            String charSequence2 = charSequence.toString();
            SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(charSequence);
            int i3 = 0;
            for (int indexOf = charSequence2.indexOf(10); indexOf >= 0 && indexOf < charSequence.length(); indexOf = charSequence2.indexOf(10, indexOf + 1)) {
                if (i3 >= i2) {
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) " ");
                }
                i3++;
            }
            charSequence = spannableStringBuilder;
        }
        g31Var.b.setSingleLine(false);
        g31Var.b.setMaxLines(i2);
        g31Var.b.setText(charSequence);
        return b(g31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final z31 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final z31 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        w31 w31Var = new w31(X(), this.c);
        w31Var.g(i, 36, 36, new String[0]);
        w31Var.b.setText(charSequence);
        w31Var.c.setText(charSequence2);
        return b(w31Var, charSequence2.length() + charSequence.length() < 20 ? 1500 : 2750);
    }

    public final z31 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        nvb nvbVar = this.c;
        g31 g31Var = new g31(X, nvbVar);
        if (i != 0) {
            g31Var.g(i, 36, 36, new String[0]);
        } else {
            g31Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) g31Var.b.getLayoutParams()).leftMargin = ul.M(16.0f);
        }
        g31Var.b.setTextSize(1, 14.0f);
        g31Var.b.setTextDirection(5);
        g31Var.b.setSingleLine(false);
        g31Var.b.setMaxLines(3);
        g31Var.b.setText(charSequence);
        x31 x31Var = new x31(nvbVar, X(), true, z);
        x31Var.e(str);
        x31Var.b = runnable;
        g31Var.setButton(x31Var);
        return b(g31Var, i2);
    }

    public final z31 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        return J(i, charSequence, str, charSequence.length() < 20 ? 1500 : 2750, false, runnable);
    }

    public final z31 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        nvb nvbVar = this.c;
        w31 w31Var = new w31(X, nvbVar);
        w31Var.g(i, 36, 36, new String[0]);
        w31Var.b.setText(str);
        w31Var.c.setText(charSequence);
        x31 x31Var = new x31(nvbVar, X(), true);
        x31Var.e(str2);
        x31Var.b = runnable;
        w31Var.setButton(x31Var);
        return b(w31Var, 5000);
    }

    public final z31 M(Drawable drawable, CharSequence charSequence) {
        g31 g31Var = new g31(X(), this.c);
        g99 g99Var = g31Var.a;
        g99Var.setImageDrawable(drawable);
        if (drawable instanceof qa8) {
            ((qa8) drawable).e(g99Var);
        }
        g31Var.b.setText(charSequence);
        g31Var.b.setSingleLine(false);
        g31Var.b.setMaxLines(2);
        return b(g31Var, 2750);
    }

    public final z31 N(String str, String str2) {
        w31 w31Var = new w31(X(), this.c);
        w31Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) w31Var.d.getLayoutParams()).setMarginStart(ul.M(10.0f));
        w31Var.b.setText(str);
        w31Var.c.setText(str2);
        return b(w31Var, 5000);
    }

    public final z31 O(TLRPC.Document document, String str, String str2) {
        if (document == null) {
            return new w21();
        }
        v31 v31Var = new v31(X(), this.c);
        TLRPC.PhotoSize x = df4.x(document.thumbs, ul.M(28.0f), true, null, false);
        sr5 c = sr5.c(df4.x(document.thumbs, ul.M(28.0f), true, x, true), document);
        sr5 c2 = sr5.c(x, document);
        gf0 gf0Var = v31Var.a;
        gf0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        gf0Var.getImageReceiver().q0(ul.M(5.0f));
        TextView textView = v31Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(ul.o());
        TextView textView2 = v31Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        return b(v31Var, str2.length() < 20 ? 1500 : 2750);
    }

    public final z31 P(int i, CharSequence charSequence) {
        g31 g31Var = new g31(X(), this.c);
        g31Var.g(i, 36, 36, new String[0]);
        g31Var.b.setText(charSequence);
        g31Var.b.setSingleLine(false);
        g31Var.b.setTextSize(1, 14.0f);
        g31Var.b.setMaxLines(4);
        return b(g31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final z31 Q(int i, int i2, CharSequence charSequence) {
        g31 g31Var = new g31(X(), this.c);
        g31Var.g(i, i2, i2, new String[0]);
        g31Var.b.setText(charSequence);
        g31Var.b.setSingleLine(false);
        g31Var.b.setMaxLines(2);
        return b(g31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final z31 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        if (document == null) {
            return new w21();
        }
        v31 v31Var = new v31(X(), this.c);
        TLRPC.PhotoSize x = df4.x(document.thumbs, ul.M(28.0f), true, null, false);
        sr5 c = sr5.c(df4.x(document.thumbs, ul.M(28.0f), true, x, true), document);
        sr5 c2 = sr5.c(x, document);
        gf0 gf0Var = v31Var.a;
        gf0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        gf0Var.getImageReceiver().q0(ul.M(5.0f));
        TextView textView = v31Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        v31Var.c.setVisibility(8);
        return b(v31Var, spannableStringBuilder.length() < 20 ? 1500 : 2750);
    }

    public final z31 T(String str) {
        g31 g31Var = new g31(X(), null);
        g31Var.h(R.raw.contact_check, new String[0]);
        g31Var.b.setText(str);
        g31Var.b.setSingleLine(false);
        g31Var.b.setMaxLines(2);
        return b(g31Var, 1500);
    }

    public final z31 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        nvb nvbVar = this.c;
        g31 g31Var = new g31(X, nvbVar);
        g31Var.b.setText(str);
        g31Var.b.setSingleLine(false);
        g31Var.b.setMaxLines(2);
        g31Var.setTimer();
        x31 x31Var = new x31(nvbVar, X(), true, z);
        x31Var.e(fg6.M0(2131743482, null));
        x31Var.b = runnable;
        x31Var.c = runnable2;
        g31Var.setButton(x31Var);
        return b(g31Var, 5000);
    }

    public final z31 V(List list, CharSequence charSequence, CharSequence charSequence2, e27 e27Var) {
        float f;
        int i;
        Context X = X();
        boolean z = charSequence2 != null;
        nvb nvbVar = this.c;
        y31 y31Var = new y31(nvbVar, X, z);
        md0 md0Var = y31Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    md0Var.setCount(i4);
                    md0Var.b(i, uic.t0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                md0Var.setTranslationX(ul.M(4.0f));
                md0Var.setScaleX(1.2f);
                md0Var.setScaleY(1.2f);
            } else {
                md0Var.setScaleX(1.0f);
                md0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        md0Var.a(false);
        db6 db6Var = y31Var.b;
        if (charSequence2 != null) {
            db6Var.setSingleLine(true);
            db6Var.setMaxLines(1);
            db6Var.setText(charSequence);
            db6 db6Var2 = y31Var.c;
            db6Var2.setText(charSequence2);
            db6Var2.setSingleLine(false);
            db6Var2.setMaxLines(3);
            LinearLayout linearLayout = y31Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = ul.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += ul.M(f);
                }
                if (fg6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            db6Var.setSingleLine(false);
            db6Var.setMaxLines(4);
            db6Var.setText(charSequence);
            if (db6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = ul.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    db6Var.setTranslationY(-ul.M(1.0f));
                    M2 += ul.M(f);
                }
                if (fg6.a0) {
                    ((ViewGroup.MarginLayoutParams) db6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) db6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (e27Var != null) {
            x31 x31Var = new x31(nvbVar, X(), true);
            x31Var.e(fg6.M0(2131743482, null));
            x31Var.b = (Runnable) e27Var.b;
            x31Var.c = (Runnable) e27Var.c;
            y31Var.setButton(x31Var);
        }
        return b(y31Var, 5000);
    }

    public final Context X() {
        Context context;
        e eVar = this.a;
        if (eVar != null) {
            context = eVar.getParentActivity();
            if (context == null && this.a.getLayoutContainer() != null) {
                context = this.a.getLayoutContainer().getContext();
            }
        } else {
            FrameLayout frameLayout = this.b;
            context = frameLayout != null ? frameLayout.getContext() : null;
        }
        return context == null ? a.b : context;
    }

    public final z31 Z(TLRPC.TL_error tL_error) {
        return !LaunchActivity.E1 ? new w21() : tL_error == null ? t(fg6.a0(null, null, 2131743476, new Object[0]), null) : t(W(tL_error.text), null);
    }

    public final z31 b(d31 d31Var, int i) {
        e eVar = this.a;
        return eVar != null ? z31.g(eVar, d31Var, i) : z31.f(this.b, d31Var, i);
    }

    public final z31 c(CharSequence charSequence) {
        if (X() == null) {
            return new w21();
        }
        g31 g31Var = new g31(X(), this.c);
        g31Var.h(R.raw.ic_admin, "Shield");
        g31Var.b.setSingleLine(false);
        g31Var.b.setMaxLines(3);
        g31Var.b.setText(charSequence);
        return b(g31Var, 2750);
    }

    public final z31 e(boolean z) {
        String M0;
        g31 g31Var = new g31(X(), this.c);
        if (z) {
            g31Var.h(R.raw.ic_ban, "Hand");
            M0 = fg6.M0(2131743358, null);
        } else {
            g31Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = fg6.M0(2131743272, null);
        }
        g31Var.b.setText(ul.U2(M0));
        return b(g31Var, 1500);
    }

    public final z31 f(int i, Runnable runnable) {
        g31 g31Var = new g31(X(), null);
        g31Var.h(R.raw.caption_limit, new String[0]);
        String G = fg6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ul.U2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new jl(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        g31Var.b.setText(valueOf);
        g31Var.b.setSingleLine(false);
        g31Var.b.setMaxLines(3);
        return b(g31Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (LaunchActivity.E1) {
            if (TextUtils.isEmpty(str)) {
                z31 t = t(fg6.a0(null, null, 2131743476, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else {
                z31 t2 = t(W(str), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final z31 g(String str, ArrayList arrayList) {
        md0 md0Var;
        y31 y31Var = new y31(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            md0Var = y31Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                md0Var.setCount(i3);
                md0Var.b(i2, uic.t0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            md0Var.setTranslationX(ul.M(4.0f));
            md0Var.setScaleX(1.2f);
            md0Var.setScaleY(1.2f);
        } else {
            md0Var.setScaleX(1.0f);
            md0Var.setScaleY(1.0f);
        }
        md0Var.a(false);
        db6 db6Var = y31Var.b;
        db6Var.setSingleLine(false);
        db6Var.setMaxLines(2);
        db6Var.setText(str);
        if (db6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = ul.M(74 - ((3 - i2) * 12));
            if (fg6.a0) {
                ((ViewGroup.MarginLayoutParams) db6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) db6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (fg6.a0) {
            md0Var.setTranslationX(ul.M(32 - ((i2 - 1) * 12)));
        }
        return b(y31Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.E1) {
            if (tL_error == null) {
                z31 t = t(fg6.a0(null, null, 2131743476, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                z31 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final z31 h(TLRPC.Document document, final int i, final mkc mkcVar) {
        of6 of6Var;
        TLRPC.InputStickerSet inputStickerSet;
        TLRPC.StickerSet stickerSet;
        CharSequence U2;
        final TLRPC.InputStickerSet j1 = k97.j1(document);
        if (j1 == null) {
            return null;
        }
        final byte b = 1;
        TLRPC.TL_messages_stickerSet n0 = yw6.d0(uic.t0).n0(j1, true);
        final byte b2 = 0;
        if (n0 != null && (stickerSet = n0.set) != null) {
            if (i == 1) {
                U2 = ul.U2(fg6.a0("TopicContainsEmojiPackSingle", null, 2131743621, stickerSet.title));
            } else {
                String str = stickerSet.title;
                U2 = i == 2 ? ul.U2(fg6.a0("StoryContainsEmojiPackSingle", null, 2131744295, str)) : ul.U2(fg6.a0("MessageContainsEmojiPackSingle", null, 2131748340, str));
            }
            return r(document, U2, fg6.M0(2131743157, null), new Runnable() { // from class: b41
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    TLRPC.InputStickerSet inputStickerSet2 = j1;
                    mkc mkcVar2 = mkcVar;
                    switch (b3) {
                        case 0:
                            mkcVar2.a(inputStickerSet2);
                            break;
                        default:
                            mkcVar2.a(inputStickerSet2);
                            break;
                    }
                }
            });
        }
        SpannableStringBuilder spannableStringBuilder = i == 1 ? new SpannableStringBuilder(ul.U2(fg6.a0("TopicContainsEmojiPackSingle", null, 2131743621, "<{LOADING}>"))) : i == 2 ? new SpannableStringBuilder(ul.U2(fg6.a0("StoryContainsEmojiPackSingle", null, 2131744295, "<{LOADING}>"))) : new SpannableStringBuilder(ul.U2(fg6.a0("MessageContainsEmojiPackSingle", null, 2131748340, "<{LOADING}>")));
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        nvb nvbVar = this.c;
        if (indexOf >= 0) {
            of6Var = new of6(null, ul.M(100.0f), ul.M(2.0f), nvbVar);
            spannableStringBuilder.setSpan(of6Var, indexOf, indexOf + 11, 33);
            int i2 = svb.wj;
            of6Var.a(qo2.o(svb.w0(i2, nvbVar), 32), qo2.o(svb.w0(i2, nvbVar), 72));
        } else {
            of6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = fg6.M0(2131743157, null);
        Runnable runnable = new Runnable() { // from class: b41
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TLRPC.InputStickerSet inputStickerSet2 = j1;
                mkc mkcVar2 = mkcVar;
                switch (b3) {
                    case 0:
                        mkcVar2.a(inputStickerSet2);
                        break;
                    default:
                        mkcVar2.a(inputStickerSet2);
                        break;
                }
            }
        };
        Context X = X();
        e31 e31Var = new e31(X, nvbVar);
        db6 db6Var = new db6(X, null);
        e31Var.d = db6Var;
        db6Var.setDisablePaddingsOffset(true);
        db6Var.setSingleLine();
        db6Var.setTypeface(Typeface.SANS_SERIF);
        db6Var.setTextSize(1, 15.0f);
        db6Var.setEllipsize(TextUtils.TruncateAt.END);
        db6Var.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        e31Var.b.setVisibility(8);
        e31Var.addView(db6Var, n0f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = svb.wj;
        e31Var.setTextColor(e31Var.getThemedColor(i3));
        if (k97.C4(document)) {
            inputStickerSet = j1;
            qwb.s(e31Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            inputStickerSet = j1;
        }
        e31Var.i(document, new String[0]);
        e31Var.b.setTextSize(1, 14.0f);
        e31Var.b.setSingleLine(false);
        e31Var.b.setMaxLines(3);
        db6Var.setText(spannableStringBuilder);
        db6Var.setTextSize(1, 14.0f);
        db6Var.setSingleLine(false);
        db6Var.setMaxLines(3);
        x31 x31Var = new x31(nvbVar, X(), true);
        x31Var.e(M0);
        x31Var.b = runnable;
        e31Var.setButton(x31Var);
        final z31 b3 = b(e31Var, 2750);
        if (of6Var != null) {
            d31 d31Var = b3.e;
            if (d31Var instanceof e31) {
                of6Var.b = ((e31) d31Var).d;
            }
        }
        yw6.d0(uic.t0).m0(inputStickerSet, null, false, false, new mkc() { // from class: c41
            @Override // mkc
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet == null || (stickerSet2 = tL_messages_stickerSet.set) == null) {
                    M02 = fg6.M0(2131754428, null);
                } else {
                    String str2 = stickerSet2.title;
                    byte b4 = i;
                    M02 = b4 == 1 ? ul.U2(fg6.a0("TopicContainsEmojiPackSingle", null, 2131743621, str2)) : b4 == 2 ? ul.U2(fg6.a0("StoryContainsEmojiPackSingle", null, 2131744295, str2)) : ul.U2(fg6.a0("MessageContainsEmojiPackSingle", null, 2131748340, str2));
                }
                ul.f3(new c40(b3, M02, (byte) 29), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b3;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        if (uic.h(uic.t0).p() && (eVar = this.a) != null) {
            k31 k31Var = new k31(i, eVar);
            if (j == uic.h(uic.t0).n) {
                byte b = 15;
                SpannableStringBuilder P2 = i <= 1 ? ul.P2(fg6.M0(2131750452, null), -1, 2, new uc(b), null) : ul.P2(fg6.M0(2131750445, null), -1, 2, new uc(b), null);
                k31Var.g(R.raw.saved_messages, 36, 36, new String[0]);
                k31Var.b.setText(P2);
                k31Var.b.setSingleLine(false);
                k31Var.b.setMaxLines(2);
                z31 b2 = b(k31Var, 3500);
                k31Var.setBulletin(b2);
                b2.s = false;
                b2.k(true);
                return true;
            }
        }
        return false;
    }

    public final z31 i(String str) {
        if (!ul.E3()) {
            return new w21();
        }
        g31 g31Var = new g31(X(), null);
        g31Var.g(R.raw.copy, 36, 36, "NULL ROTATION", "Back", "Front");
        g31Var.b.setText(str);
        return b(g31Var, 1500);
    }

    public final z31 k(boolean z) {
        if (!ul.E3()) {
            return new w21();
        }
        nvb nvbVar = this.c;
        if (!z) {
            g31 g31Var = new g31(X(), nvbVar);
            g31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
            g31Var.b.setText(fg6.M0(2131748665, null));
            return b(g31Var, 1500);
        }
        w31 w31Var = new w31(X(), nvbVar);
        w31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
        w31Var.b.setText(fg6.M0(2131748665, null));
        w31Var.c.setText(fg6.M0(2131748663, null));
        return b(w31Var, 2750);
    }

    public final z31 m(g41 g41Var, int i, int i2, int i3, nvb nvbVar) {
        g31 g31Var = (i2 == 0 || i3 == 0) ? new g31(X(), nvbVar) : new g31(i2, i3, nvbVar, X());
        f41 f41Var = g41Var.d;
        g31Var.h(f41Var.a, f41Var.b);
        TextView textView = g31Var.b;
        boolean z = g41Var.c;
        String str = g41Var.a;
        textView.setText(ul.P2(z ? fg6.G(i, str, new Object[0]) : fg6.M0(g41Var.b, str), -1, 0, new uc((byte) 14), null));
        byte b = g41Var.d.c;
        if (b != 0) {
            g31Var.setIconPaddingBottom(b);
        }
        return b(g31Var, 1500);
    }

    public final z31 n(g41 g41Var, int i, nvb nvbVar) {
        return m(g41Var, i, 0, 0, nvbVar);
    }

    public final z31 o(g41 g41Var, nvb nvbVar) {
        return m(g41Var, 1, 0, 0, nvbVar);
    }

    public final z31 p(long j, String str, String str2) {
        Context X = X();
        nvb nvbVar = this.c;
        u31 u31Var = new u31(X, nvbVar);
        jm jmVar = new jm(1, uic.t0, j);
        gf0 gf0Var = u31Var.a;
        gf0Var.setAnimatedEmojiDrawable(jmVar);
        gf0Var.setEmojiColorFilter(new PorterDuffColorFilter(svb.w0(svb.G6, nvbVar), PorterDuff.Mode.SRC_IN));
        u31Var.b.setText(str);
        u31Var.c.setText(str2);
        return b(u31Var, 2750);
    }

    public final z31 q(TLRPC.Document document, CharSequence charSequence) {
        g31 g31Var = new g31(X(), this.c);
        if (k97.C4(document)) {
            qwb.s(g31Var.a, svb.wj, null, PorterDuff.Mode.SRC_IN);
        }
        g31Var.i(document, new String[0]);
        g31Var.b.setText(charSequence);
        g31Var.b.setTextSize(1, 14.0f);
        g31Var.b.setSingleLine(false);
        g31Var.b.setMaxLines(3);
        return b(g31Var, 2750);
    }

    public final z31 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        nvb nvbVar = this.c;
        g31 g31Var = new g31(X, nvbVar);
        boolean C4 = k97.C4(document);
        g99 g99Var = g31Var.a;
        if (C4) {
            qwb.s(g99Var, svb.wj, null, PorterDuff.Mode.SRC_IN);
        }
        g31Var.i(document, new String[0]);
        if (g99Var.getImageReceiver() != null) {
            g99Var.getImageReceiver().q0(ul.M(4.0f));
        }
        g31Var.b.setText(charSequence);
        g31Var.b.setTextSize(1, 14.0f);
        g31Var.b.setSingleLine(false);
        g31Var.b.setMaxLines(3);
        x31 x31Var = new x31(nvbVar, X(), true);
        x31Var.e(str);
        x31Var.b = runnable;
        g31Var.setButton(x31Var);
        return b(g31Var, 2750);
    }

    public final z31 s(TLRPC.Document document, String str, CharSequence charSequence) {
        w31 w31Var = new w31(X(), this.c);
        boolean C4 = k97.C4(document);
        g99 g99Var = w31Var.a;
        if (C4) {
            qwb.s(g99Var, svb.wj, null, PorterDuff.Mode.SRC_IN);
        }
        g99Var.setAutoRepeat(true);
        g99Var.g(36, 36, document);
        w31Var.b.setText(str);
        w31Var.c.setText(charSequence);
        return b(w31Var, charSequence.length() + str.length() < 20 ? 1500 : 2750);
    }

    public final z31 t(CharSequence charSequence, nvb nvbVar) {
        g31 g31Var = new g31(X(), nvbVar);
        g31Var.h(R.raw.chats_infotip, new String[0]);
        g31Var.b.setText(charSequence);
        g31Var.b.setSingleLine(false);
        g31Var.b.setMaxLines(2);
        return b(g31Var, 1500);
    }

    public final z31 u(String str, String str2, nvb nvbVar) {
        w31 w31Var = new w31(X(), nvbVar);
        w31Var.g(R.raw.chats_infotip, 32, 32, new String[0]);
        w31Var.b.setText(str);
        w31Var.c.setText(str2);
        return b(w31Var, 1500);
    }

    public final z31 w(int i, CharSequence charSequence) {
        Context X = X();
        nvb nvbVar = this.c;
        g31 g31Var = new g31(X, nvbVar);
        g31Var.setBackground(svb.w0(svb.uj, nvbVar), 12);
        g31Var.a.setImageResource(i);
        g31Var.b.setText(charSequence);
        g31Var.b.setSingleLine(false);
        g31Var.b.setLines(2);
        g31Var.b.setMaxLines(4);
        TextView textView = g31Var.b;
        textView.setMaxWidth(uk5.a(textView.getText(), g31Var.b.getPaint()));
        g31Var.b.setLineSpacing(ul.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) g31Var.b.getLayoutParams()).rightMargin = ul.M(12.0f);
        g31Var.setWrapWidth();
        return b(g31Var, 5000);
    }

    public final z31 y(int i, TLRPC.Document document, tt ttVar) {
        Context X = X();
        nvb nvbVar = this.c;
        g31 g31Var = new g31(X, nvbVar);
        g31Var.g(R.raw.tag_icon_3, 36, 36, new String[0]);
        g31Var.removeView(g31Var.b);
        tm tmVar = new tm(g31Var.getContext());
        g31Var.b = tmVar;
        tmVar.setTypeface(Typeface.SANS_SERIF);
        g31Var.b.setTextSize(1, 15.0f);
        g31Var.b.setEllipsize(TextUtils.TruncateAt.END);
        g31Var.b.setPadding(0, 0, 0, ul.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(ul.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new um(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        g31Var.b.setText(new SpannableStringBuilder(i > 1 ? fg6.G(i, "SavedTagMessagesTagged", new Object[0]) : fg6.M0(2131745551, null)).append((CharSequence) " ").append((CharSequence) spannableString));
        if (ttVar != null) {
            x31 x31Var = new x31(nvbVar, X(), true);
            x31Var.e(fg6.M0(2131743157, null));
            x31Var.b = ttVar;
            g31Var.setButton(x31Var);
        }
        g31Var.setTextColor(svb.w0(svb.wj, nvbVar));
        g31Var.addView(g31Var.b, n0f.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(g31Var, 2750);
    }

    public h41(FrameLayout frameLayout, nvb nvbVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = nvbVar;
    }
}
