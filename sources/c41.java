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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c41 {
    public final e a;
    public final FrameLayout b;
    public final hvb c;

    public c41(e eVar) {
        if (eVar == null || eVar.getLastStoryViewer() == null || !eVar.getLastStoryViewer().w()) {
            this.a = eVar;
            this.b = null;
            this.c = eVar != null ? eVar.getResourceProvider() : null;
        } else {
            this.a = null;
            wc8 currentPeerView = eVar.getLastStoryViewer().o0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.W0 : null;
            this.c = eVar.getLastStoryViewer().E;
        }
    }

    public static u31 A(e eVar, boolean z, hvb hvbVar) {
        return z(eVar, z ? 3 : 4, 0, hvbVar);
    }

    public static u31 B(e eVar, boolean z, pt6 pt6Var, gn1 gn1Var, hvb hvbVar) {
        String str;
        int i;
        int i2;
        b31 b31Var = new b31(eVar.getParentActivity(), hvbVar);
        b31Var.g(z ? R.raw.ic_pin : R.raw.ic_unpin, 28, 28, "Pin", "Line");
        TextView textView = b31Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i = 2131748287;
        } else {
            str = "MessageUnpinnedHint";
            i = 2131748209;
        }
        textView.setText(ag6.M0(i, str));
        if (z) {
            i2 = 1500;
        } else {
            s31 s31Var = new s31(hvbVar, eVar.getParentActivity(), true);
            s31Var.b = pt6Var;
            s31Var.c = gn1Var;
            b31Var.setButton(s31Var);
            i2 = 5000;
        }
        return u31.g(eVar, b31Var, i2);
    }

    public static u31 C(String str, e eVar) {
        b31 b31Var = new b31(eVar.getParentActivity(), eVar.getResourceProvider());
        b31Var.h(R.raw.ic_admin, "Shield");
        io9.q("UserSetAsAdminHint", null, 2131743276, new Object[]{str}, b31Var.b);
        return u31.g(eVar, b31Var, 1500);
    }

    public static u31 D(e eVar, TLRPC.User user, String str) {
        b31 b31Var = new b31(eVar.getParentActivity(), eVar.getResourceProvider());
        b31Var.h(R.raw.ic_ban, "Hand");
        io9.q("UserRemovedFromChatHint", null, 2131743327, new Object[]{user.deleted ? ag6.a0("HiddenName", null, 2131749074, new Object[0]) : user.first_name, str}, b31Var.b);
        return u31.g(eVar, b31Var, 1500);
    }

    public static u31 F(FrameLayout frameLayout, boolean z) {
        return new c41(frameLayout, null).m(z ? b41.h : b41.e, 1, -115203550, -1, null);
    }

    public static u31 S(int i, hvb hvbVar, e eVar) {
        String M0;
        b31 b31Var = new b31(eVar.getParentActivity(), hvbVar);
        boolean z = true;
        if (i == 0) {
            M0 = ag6.M0(2131744946, null);
        } else {
            if (i != 1) {
                ab8.i();
                return null;
            }
            M0 = ag6.M0(2131744948, null);
            z = false;
        }
        if (z) {
            b31Var.h(R.raw.sound_on, new String[0]);
        } else {
            b31Var.h(R.raw.sound_off, new String[0]);
        }
        b31Var.b.setText(M0);
        return u31.g(eVar, b31Var, 1500);
    }

    public static String W(String str) {
        return "STARGIFT_ALREADY_TRANSFERRED".equals(str) ? ag6.M0(2131749690, null) : ag6.a0(null, null, 2131743474, str);
    }

    public static c41 Y() {
        e S = LaunchActivity.S();
        if (S == null) {
            return new c41(n21.a(a.b), null);
        }
        Dialog dialog = S.visibleDialog;
        return dialog instanceof ly0 ? new c41(((ly0) dialog).c, S.getResourceProvider()) : dialog instanceof xy ? new c41(((xy) dialog).b, S.getResourceProvider()) : b0(S);
    }

    public static boolean a(e eVar) {
        return (eVar == null || eVar.getParentActivity() == null || eVar.getLayoutContainer() == null) ? false : true;
    }

    public static c41 a0(FrameLayout frameLayout, hvb hvbVar) {
        return new c41(frameLayout, hvbVar);
    }

    public static c41 b0(e eVar) {
        return eVar == null ? Y() : new c41(eVar);
    }

    public static void c0(String str) {
        if (LaunchActivity.E1) {
            Y().t(W(str), null).j();
        }
    }

    public static u31 d(e eVar, boolean z) {
        String M0;
        b31 b31Var = new b31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            b31Var.h(R.raw.ic_ban, "Hand");
            M0 = ag6.M0(2131743357, null);
        } else {
            b31Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = ag6.M0(2131743271, null);
        }
        b31Var.b.setText(pl.U2(M0));
        return u31.g(eVar, b31Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, hvb hvbVar) {
        if (LaunchActivity.E1) {
            if (frameLayout == null) {
                c0(str);
                return;
            }
            u31 t = new c41(frameLayout, hvbVar).t(W(str), null);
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

    public static u31 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static u31 l(String str, e eVar, boolean z) {
        String M0;
        b31 b31Var = new b31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            M0 = ag6.a0(null, null, z ? 2131751369 : 2131751367, str);
        } else {
            M0 = ag6.M0(z ? 2131751370 : 2131751368, null);
        }
        b31Var.b.setText(pl.U2(M0));
        b31Var.h((z || str != null) ? R.raw.e_hand_2 : R.raw.contact_check, new String[0]);
        return u31.g(eVar, b31Var, 5000);
    }

    public static u31 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, kg2 kg2Var) {
        b31 b31Var;
        int i6;
        SpannableStringBuilder U2;
        u31 g;
        if (!nic.h(nic.t0).p() || eVar == null || i > 1 || j != nic.h(nic.t0).n || z) {
            b31Var = new b31(i3, i4, eVar != null ? eVar.getResourceProvider() : null, context);
        } else {
            b31Var = new f31(i2, eVar);
        }
        b31 b31Var2 = b31Var;
        byte b = 0;
        boolean z2 = kg2Var != null;
        y31 y31Var = kg2Var != null ? new y31(new boolean[]{false}, kg2Var, b) : null;
        if (i > 1) {
            i6 = 2;
            U2 = i2 <= 1 ? pl.U2(ag6.G(i, "FwdMessageToManyChats", new Object[0])) : pl.U2(ag6.G(i, "FwdMessagesToManyChats", new Object[0]));
            b31Var2.g(R.raw.forward, 30, 30, new String[0]);
        } else if (j == nic.h(nic.t0).n) {
            byte b2 = 15;
            if (i2 <= 1) {
                U2 = pl.P2(ag6.M0(2131750451, null), -1, 2, z ? new sc((byte) 16) : new sc(b2), null);
            } else {
                U2 = pl.P2(ag6.M0(2131750444, null), -1, 2, new sc(b2), null);
            }
            b31Var2.g(R.raw.saved_messages, 30, 30, new String[0]);
            i6 = 2;
        } else {
            i6 = 2;
            kg2 kg2Var2 = new kg2((Object) y31Var, (Object) eVar, j, (byte) 12);
            boolean y = uh3.y(j);
            int i7 = nic.t0;
            if (y) {
                TLRPC.Chat M0 = kh7.s1(i7).M0(Long.valueOf(-j));
                U2 = i2 <= 1 ? eVar != null ? pl.P2(ag6.a0(null, null, 2131750455, M0.title), -1, 2, kg2Var2, null) : pl.U2(ag6.a0(null, null, 2131750455, M0.title)) : eVar != null ? pl.P2(ag6.a0(null, null, 2131750448, M0.title), -1, 2, kg2Var2, null) : pl.U2(ag6.a0(null, null, 2131750448, M0.title));
            } else {
                TLRPC.User X1 = kh7.s1(i7).X1(Long.valueOf(j));
                if (i2 <= 1) {
                    int i8 = z2 ? 2131750449 : 2131750450;
                    U2 = eVar != null ? pl.P2(ag6.a0(null, null, i8, bjc.k(X1, true)), -1, 2, kg2Var2, null) : pl.U2(ag6.a0(null, null, i8, bjc.k(X1, true)));
                } else {
                    int i9 = z2 ? 2131750442 : 2131750443;
                    U2 = eVar != null ? pl.P2(ag6.a0(null, null, i9, bjc.k(X1, true)), -1, 2, kg2Var2, null) : pl.U2(ag6.a0(null, null, i9, bjc.k(X1, true)));
                }
            }
            b31Var2.g(R.raw.forward, 30, 30, new String[0]);
        }
        b31Var2.b.setText(U2);
        if (z2) {
            s31 s31Var = new s31(eVar != null ? eVar.getResourceProvider() : null, b31Var2.getContext(), true, true);
            s31Var.b = null;
            s31Var.c = y31Var;
            b31Var2.setButton(s31Var);
        }
        b31Var2.postDelayed(new v31(b31Var2, b), 300L);
        if (frameLayout != null) {
            g = u31.f(frameLayout, b31Var2, i5);
        } else {
            if (eVar == null) {
                ab8.i();
                return null;
            }
            g = u31.g(eVar, b31Var2, i5);
        }
        if (b31Var2 instanceof f31) {
            b31Var2.b.setSingleLine(false);
            b31Var2.b.setMaxLines(i6);
            ((f31) b31Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static u31 x(Activity activity, FrameLayout frameLayout, int i, long j, int i2, int i3) {
        SpannableStringBuilder U2;
        int i4;
        SpannableStringBuilder spannableStringBuilder;
        b31 b31Var = new b31(i2, i3, null, activity);
        byte b = 1;
        if (i > 1) {
            U2 = pl.U2(ag6.a0("InvLinkToChats", null, 2131748933, ag6.G(i, "Chats", new Object[0])));
            b31Var.g(R.raw.forward, 30, 30, new String[0]);
        } else {
            if (j == nic.h(nic.t0).n) {
                spannableStringBuilder = pl.U2(ag6.M0(2131748931, null));
                b31Var.g(R.raw.saved_messages, 30, 30, new String[0]);
                i4 = -1;
                b31Var.b.setText(spannableStringBuilder);
                if (i4 > 0) {
                    b31Var.postDelayed(new v31(b31Var, b), i4);
                }
                return u31.f(frameLayout, b31Var, 1500);
            }
            boolean y = uh3.y(j);
            int i5 = nic.t0;
            U2 = y ? pl.U2(ag6.a0("InvLinkToGroup", null, 2131748932, kh7.s1(i5).M0(Long.valueOf(-j)).title)) : pl.U2(ag6.a0("InvLinkToUser", null, 2131748930, bjc.k(kh7.s1(i5).X1(Long.valueOf(j)), true)));
            b31Var.g(R.raw.forward, 30, 30, new String[0]);
        }
        SpannableStringBuilder spannableStringBuilder2 = U2;
        i4 = 300;
        spannableStringBuilder = spannableStringBuilder2;
        b31Var.b.setText(spannableStringBuilder);
        if (i4 > 0) {
        }
        return u31.f(frameLayout, b31Var, 1500);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static u31 z(e eVar, int i, int i2, hvb hvbVar) {
        String a0;
        boolean z;
        b31 b31Var = new b31(eVar.getParentActivity(), hvbVar);
        boolean z2 = true;
        if (i == 0) {
            a0 = ag6.a0("NotificationsMutedForHint", null, 2131747574, ag6.G(1, "Hours", new Object[0]));
        } else if (i == 1) {
            a0 = ag6.a0("NotificationsMutedForHint", null, 2131747574, ag6.G(8, "Hours", new Object[0]));
        } else if (i == 2) {
            a0 = ag6.a0("NotificationsMutedForHint", null, 2131747574, ag6.G(2, "Days", new Object[0]));
        } else {
            if (i != 3) {
                if (i == 4) {
                    a0 = ag6.M0(2131747529, null);
                    z = false;
                    z2 = false;
                } else {
                    if (i != 5) {
                        ab8.i();
                        return null;
                    }
                    a0 = ag6.a0("NotificationsMutedForHint", null, 2131747574, ag6.c0(i2));
                    z = true;
                }
                if (!z2) {
                    b31Var.h(R.raw.mute_for, new String[0]);
                } else if (z) {
                    b31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
                } else {
                    b31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
                }
                b31Var.b.setText(a0);
                return u31.g(eVar, b31Var, 1500);
            }
            a0 = ag6.M0(2131747573, null);
        }
        z = true;
        z2 = false;
        if (!z2) {
        }
        b31Var.b.setText(a0);
        return u31.g(eVar, b31Var, 1500);
    }

    public final u31 E(hvb hvbVar) {
        b31 b31Var = new b31(X(), hvbVar);
        b31Var.h(R.raw.chats_infotip, new String[0]);
        b31Var.b.setText(ag6.M0(2131745894, null));
        return b(b31Var, 1500);
    }

    public final u31 G(int i, int i2, CharSequence charSequence) {
        b31 b31Var = new b31(X(), this.c);
        b31Var.g(i, 36, 36, new String[0]);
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
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(i2);
        b31Var.b.setText(charSequence);
        return b(b31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final u31 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final u31 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        r31 r31Var = new r31(X(), this.c);
        r31Var.g(i, 36, 36, new String[0]);
        r31Var.b.setText(charSequence);
        r31Var.c.setText(charSequence2);
        return b(r31Var, charSequence2.length() + charSequence.length() < 20 ? 1500 : 2750);
    }

    public final u31 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        hvb hvbVar = this.c;
        b31 b31Var = new b31(X, hvbVar);
        if (i != 0) {
            b31Var.g(i, 36, 36, new String[0]);
        } else {
            b31Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) b31Var.b.getLayoutParams()).leftMargin = pl.M(16.0f);
        }
        b31Var.b.setTextSize(1, 14.0f);
        b31Var.b.setTextDirection(5);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(3);
        b31Var.b.setText(charSequence);
        s31 s31Var = new s31(hvbVar, X(), true, z);
        s31Var.e(str);
        s31Var.b = runnable;
        b31Var.setButton(s31Var);
        return b(b31Var, i2);
    }

    public final u31 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        return J(i, charSequence, str, charSequence.length() < 20 ? 1500 : 2750, false, runnable);
    }

    public final u31 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        hvb hvbVar = this.c;
        r31 r31Var = new r31(X, hvbVar);
        r31Var.g(i, 36, 36, new String[0]);
        r31Var.b.setText(str);
        r31Var.c.setText(charSequence);
        s31 s31Var = new s31(hvbVar, X(), true);
        s31Var.e(str2);
        s31Var.b = runnable;
        r31Var.setButton(s31Var);
        return b(r31Var, 5000);
    }

    public final u31 M(Drawable drawable, CharSequence charSequence) {
        b31 b31Var = new b31(X(), this.c);
        x89 x89Var = b31Var.a;
        x89Var.setImageDrawable(drawable);
        if (drawable instanceof ja8) {
            ((ja8) drawable).e(x89Var);
        }
        b31Var.b.setText(charSequence);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(2);
        return b(b31Var, 2750);
    }

    public final u31 N(String str, String str2) {
        r31 r31Var = new r31(X(), this.c);
        r31Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) r31Var.d.getLayoutParams()).setMarginStart(pl.M(10.0f));
        r31Var.b.setText(str);
        r31Var.c.setText(str2);
        return b(r31Var, 5000);
    }

    public final u31 O(TLRPC.Document document, String str, String str2) {
        if (document == null) {
            return new r21();
        }
        q31 q31Var = new q31(X(), this.c);
        TLRPC.PhotoSize x = ze4.x(document.thumbs, pl.M(28.0f), true, null, false);
        lr5 c = lr5.c(ze4.x(document.thumbs, pl.M(28.0f), true, x, true), document);
        lr5 c2 = lr5.c(x, document);
        bf0 bf0Var = q31Var.a;
        bf0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        bf0Var.getImageReceiver().q0(pl.M(5.0f));
        TextView textView = q31Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(pl.o());
        TextView textView2 = q31Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        return b(q31Var, str2.length() < 20 ? 1500 : 2750);
    }

    public final u31 P(int i, CharSequence charSequence) {
        b31 b31Var = new b31(X(), this.c);
        b31Var.g(i, 36, 36, new String[0]);
        b31Var.b.setText(charSequence);
        b31Var.b.setSingleLine(false);
        b31Var.b.setTextSize(1, 14.0f);
        b31Var.b.setMaxLines(4);
        return b(b31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final u31 Q(int i, int i2, CharSequence charSequence) {
        b31 b31Var = new b31(X(), this.c);
        b31Var.g(i, i2, i2, new String[0]);
        b31Var.b.setText(charSequence);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(2);
        return b(b31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final u31 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        if (document == null) {
            return new r21();
        }
        q31 q31Var = new q31(X(), this.c);
        TLRPC.PhotoSize x = ze4.x(document.thumbs, pl.M(28.0f), true, null, false);
        lr5 c = lr5.c(ze4.x(document.thumbs, pl.M(28.0f), true, x, true), document);
        lr5 c2 = lr5.c(x, document);
        bf0 bf0Var = q31Var.a;
        bf0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        bf0Var.getImageReceiver().q0(pl.M(5.0f));
        TextView textView = q31Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        q31Var.c.setVisibility(8);
        return b(q31Var, spannableStringBuilder.length() < 20 ? 1500 : 2750);
    }

    public final u31 T(String str) {
        b31 b31Var = new b31(X(), null);
        b31Var.h(R.raw.contact_check, new String[0]);
        b31Var.b.setText(str);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(2);
        return b(b31Var, 1500);
    }

    public final u31 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        hvb hvbVar = this.c;
        b31 b31Var = new b31(X, hvbVar);
        b31Var.b.setText(str);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(2);
        b31Var.setTimer();
        s31 s31Var = new s31(hvbVar, X(), true, z);
        s31Var.e(ag6.M0(2131743481, null));
        s31Var.b = runnable;
        s31Var.c = runnable2;
        b31Var.setButton(s31Var);
        return b(b31Var, 5000);
    }

    public final u31 V(List list, CharSequence charSequence, CharSequence charSequence2, y17 y17Var) {
        float f;
        int i;
        Context X = X();
        boolean z = charSequence2 != null;
        hvb hvbVar = this.c;
        t31 t31Var = new t31(hvbVar, X, z);
        hd0 hd0Var = t31Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    hd0Var.setCount(i4);
                    hd0Var.b(i, nic.t0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                hd0Var.setTranslationX(pl.M(4.0f));
                hd0Var.setScaleX(1.2f);
                hd0Var.setScaleY(1.2f);
            } else {
                hd0Var.setScaleX(1.0f);
                hd0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        hd0Var.a(false);
        ya6 ya6Var = t31Var.b;
        if (charSequence2 != null) {
            ya6Var.setSingleLine(true);
            ya6Var.setMaxLines(1);
            ya6Var.setText(charSequence);
            ya6 ya6Var2 = t31Var.c;
            ya6Var2.setText(charSequence2);
            ya6Var2.setSingleLine(false);
            ya6Var2.setMaxLines(3);
            LinearLayout linearLayout = t31Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = pl.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += pl.M(f);
                }
                if (ag6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            ya6Var.setSingleLine(false);
            ya6Var.setMaxLines(4);
            ya6Var.setText(charSequence);
            if (ya6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = pl.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    ya6Var.setTranslationY(-pl.M(1.0f));
                    M2 += pl.M(f);
                }
                if (ag6.a0) {
                    ((ViewGroup.MarginLayoutParams) ya6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) ya6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (y17Var != null) {
            s31 s31Var = new s31(hvbVar, X(), true);
            s31Var.e(ag6.M0(2131743481, null));
            s31Var.b = (Runnable) y17Var.b;
            s31Var.c = (Runnable) y17Var.c;
            t31Var.setButton(s31Var);
        }
        return b(t31Var, 5000);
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

    public final u31 Z(TLRPC.TL_error tL_error) {
        return !LaunchActivity.E1 ? new r21() : tL_error == null ? t(ag6.a0(null, null, 2131743475, new Object[0]), null) : t(W(tL_error.text), null);
    }

    public final u31 b(y21 y21Var, int i) {
        e eVar = this.a;
        return eVar != null ? u31.g(eVar, y21Var, i) : u31.f(this.b, y21Var, i);
    }

    public final u31 c(CharSequence charSequence) {
        if (X() == null) {
            return new r21();
        }
        b31 b31Var = new b31(X(), this.c);
        b31Var.h(R.raw.ic_admin, "Shield");
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(3);
        b31Var.b.setText(charSequence);
        return b(b31Var, 2750);
    }

    public final u31 e(boolean z) {
        String M0;
        b31 b31Var = new b31(X(), this.c);
        if (z) {
            b31Var.h(R.raw.ic_ban, "Hand");
            M0 = ag6.M0(2131743357, null);
        } else {
            b31Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = ag6.M0(2131743271, null);
        }
        b31Var.b.setText(pl.U2(M0));
        return b(b31Var, 1500);
    }

    public final u31 f(int i, Runnable runnable) {
        b31 b31Var = new b31(X(), null);
        b31Var.h(R.raw.caption_limit, new String[0]);
        String G = ag6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(pl.U2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new el(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        b31Var.b.setText(valueOf);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(3);
        return b(b31Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (LaunchActivity.E1) {
            if (TextUtils.isEmpty(str)) {
                u31 t = t(ag6.a0(null, null, 2131743475, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else {
                u31 t2 = t(W(str), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final u31 g(String str, ArrayList arrayList) {
        hd0 hd0Var;
        t31 t31Var = new t31(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            hd0Var = t31Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                hd0Var.setCount(i3);
                hd0Var.b(i2, nic.t0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            hd0Var.setTranslationX(pl.M(4.0f));
            hd0Var.setScaleX(1.2f);
            hd0Var.setScaleY(1.2f);
        } else {
            hd0Var.setScaleX(1.0f);
            hd0Var.setScaleY(1.0f);
        }
        hd0Var.a(false);
        ya6 ya6Var = t31Var.b;
        ya6Var.setSingleLine(false);
        ya6Var.setMaxLines(2);
        ya6Var.setText(str);
        if (ya6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = pl.M(74 - ((3 - i2) * 12));
            if (ag6.a0) {
                ((ViewGroup.MarginLayoutParams) ya6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) ya6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (ag6.a0) {
            hd0Var.setTranslationX(pl.M(32 - ((i2 - 1) * 12)));
        }
        return b(t31Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.E1) {
            if (tL_error == null) {
                u31 t = t(ag6.a0(null, null, 2131743475, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                u31 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final u31 h(TLRPC.Document document, final int i, final fkc fkcVar) {
        jf6 jf6Var;
        TLRPC.InputStickerSet inputStickerSet;
        TLRPC.StickerSet stickerSet;
        CharSequence U2;
        final TLRPC.InputStickerSet j1 = e97.j1(document);
        if (j1 == null) {
            return null;
        }
        final byte b = 1;
        TLRPC.TL_messages_stickerSet n0 = sw6.d0(nic.t0).n0(j1, true);
        final byte b2 = 0;
        if (n0 != null && (stickerSet = n0.set) != null) {
            if (i == 1) {
                U2 = pl.U2(ag6.a0("TopicContainsEmojiPackSingle", null, 2131743620, stickerSet.title));
            } else {
                String str = stickerSet.title;
                U2 = i == 2 ? pl.U2(ag6.a0("StoryContainsEmojiPackSingle", null, 2131744294, str)) : pl.U2(ag6.a0("MessageContainsEmojiPackSingle", null, 2131748339, str));
            }
            return r(document, U2, ag6.M0(2131743156, null), new Runnable() { // from class: w31
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    TLRPC.InputStickerSet inputStickerSet2 = j1;
                    fkc fkcVar2 = fkcVar;
                    switch (b3) {
                        case 0:
                            fkcVar2.a(inputStickerSet2);
                            break;
                        default:
                            fkcVar2.a(inputStickerSet2);
                            break;
                    }
                }
            });
        }
        SpannableStringBuilder spannableStringBuilder = i == 1 ? new SpannableStringBuilder(pl.U2(ag6.a0("TopicContainsEmojiPackSingle", null, 2131743620, "<{LOADING}>"))) : i == 2 ? new SpannableStringBuilder(pl.U2(ag6.a0("StoryContainsEmojiPackSingle", null, 2131744294, "<{LOADING}>"))) : new SpannableStringBuilder(pl.U2(ag6.a0("MessageContainsEmojiPackSingle", null, 2131748339, "<{LOADING}>")));
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        hvb hvbVar = this.c;
        if (indexOf >= 0) {
            jf6Var = new jf6(null, pl.M(100.0f), pl.M(2.0f), hvbVar);
            spannableStringBuilder.setSpan(jf6Var, indexOf, indexOf + 11, 33);
            int i2 = lvb.yj;
            jf6Var.a(mo2.o(lvb.v0(i2, hvbVar), 32), mo2.o(lvb.v0(i2, hvbVar), 72));
        } else {
            jf6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = ag6.M0(2131743156, null);
        Runnable runnable = new Runnable() { // from class: w31
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TLRPC.InputStickerSet inputStickerSet2 = j1;
                fkc fkcVar2 = fkcVar;
                switch (b3) {
                    case 0:
                        fkcVar2.a(inputStickerSet2);
                        break;
                    default:
                        fkcVar2.a(inputStickerSet2);
                        break;
                }
            }
        };
        Context X = X();
        z21 z21Var = new z21(X, hvbVar);
        ya6 ya6Var = new ya6(X, null);
        z21Var.d = ya6Var;
        ya6Var.setDisablePaddingsOffset(true);
        ya6Var.setSingleLine();
        ya6Var.setTypeface(Typeface.SANS_SERIF);
        ya6Var.setTextSize(1, 15.0f);
        ya6Var.setEllipsize(TextUtils.TruncateAt.END);
        ya6Var.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        z21Var.b.setVisibility(8);
        z21Var.addView(ya6Var, j0f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = lvb.yj;
        z21Var.setTextColor(z21Var.getThemedColor(i3));
        if (e97.C4(document)) {
            inputStickerSet = j1;
            jwb.s(z21Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            inputStickerSet = j1;
        }
        z21Var.i(document, new String[0]);
        z21Var.b.setTextSize(1, 14.0f);
        z21Var.b.setSingleLine(false);
        z21Var.b.setMaxLines(3);
        ya6Var.setText(spannableStringBuilder);
        ya6Var.setTextSize(1, 14.0f);
        ya6Var.setSingleLine(false);
        ya6Var.setMaxLines(3);
        s31 s31Var = new s31(hvbVar, X(), true);
        s31Var.e(M0);
        s31Var.b = runnable;
        z21Var.setButton(s31Var);
        final u31 b3 = b(z21Var, 2750);
        if (jf6Var != null) {
            y21 y21Var = b3.e;
            if (y21Var instanceof z21) {
                jf6Var.b = ((z21) y21Var).d;
            }
        }
        sw6.d0(nic.t0).m0(inputStickerSet, null, false, false, new fkc() { // from class: x31
            @Override // fkc
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet == null || (stickerSet2 = tL_messages_stickerSet.set) == null) {
                    M02 = ag6.M0(2131754428, null);
                } else {
                    String str2 = stickerSet2.title;
                    byte b4 = i;
                    M02 = b4 == 1 ? pl.U2(ag6.a0("TopicContainsEmojiPackSingle", null, 2131743620, str2)) : b4 == 2 ? pl.U2(ag6.a0("StoryContainsEmojiPackSingle", null, 2131744294, str2)) : pl.U2(ag6.a0("MessageContainsEmojiPackSingle", null, 2131748339, str2));
                }
                pl.f3(new x30(b3, M02, (byte) 29), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b3;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        if (nic.h(nic.t0).p() && (eVar = this.a) != null) {
            f31 f31Var = new f31(i, eVar);
            if (j == nic.h(nic.t0).n) {
                byte b = 15;
                SpannableStringBuilder P2 = i <= 1 ? pl.P2(ag6.M0(2131750451, null), -1, 2, new sc(b), null) : pl.P2(ag6.M0(2131750444, null), -1, 2, new sc(b), null);
                f31Var.g(R.raw.saved_messages, 36, 36, new String[0]);
                f31Var.b.setText(P2);
                f31Var.b.setSingleLine(false);
                f31Var.b.setMaxLines(2);
                u31 b2 = b(f31Var, 3500);
                f31Var.setBulletin(b2);
                b2.s = false;
                b2.k(true);
                return true;
            }
        }
        return false;
    }

    public final u31 i(String str) {
        if (!pl.E3()) {
            return new r21();
        }
        b31 b31Var = new b31(X(), null);
        b31Var.g(R.raw.copy, 36, 36, "NULL ROTATION", "Back", "Front");
        b31Var.b.setText(str);
        return b(b31Var, 1500);
    }

    public final u31 k(boolean z) {
        if (!pl.E3()) {
            return new r21();
        }
        hvb hvbVar = this.c;
        if (!z) {
            b31 b31Var = new b31(X(), hvbVar);
            b31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
            b31Var.b.setText(ag6.M0(2131748664, null));
            return b(b31Var, 1500);
        }
        r31 r31Var = new r31(X(), hvbVar);
        r31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
        r31Var.b.setText(ag6.M0(2131748664, null));
        r31Var.c.setText(ag6.M0(2131748662, null));
        return b(r31Var, 2750);
    }

    public final u31 m(b41 b41Var, int i, int i2, int i3, hvb hvbVar) {
        b31 b31Var = (i2 == 0 || i3 == 0) ? new b31(X(), hvbVar) : new b31(i2, i3, hvbVar, X());
        a41 a41Var = b41Var.d;
        b31Var.h(a41Var.a, a41Var.b);
        TextView textView = b31Var.b;
        boolean z = b41Var.c;
        String str = b41Var.a;
        textView.setText(pl.P2(z ? ag6.G(i, str, new Object[0]) : ag6.M0(b41Var.b, str), -1, 0, new sc((byte) 14), null));
        byte b = b41Var.d.c;
        if (b != 0) {
            b31Var.setIconPaddingBottom(b);
        }
        return b(b31Var, 1500);
    }

    public final u31 n(b41 b41Var, int i, hvb hvbVar) {
        return m(b41Var, i, 0, 0, hvbVar);
    }

    public final u31 o(b41 b41Var, hvb hvbVar) {
        return m(b41Var, 1, 0, 0, hvbVar);
    }

    public final u31 p(long j, String str, String str2) {
        Context X = X();
        hvb hvbVar = this.c;
        p31 p31Var = new p31(X, hvbVar);
        em emVar = new em(1, nic.t0, j);
        bf0 bf0Var = p31Var.a;
        bf0Var.setAnimatedEmojiDrawable(emVar);
        bf0Var.setEmojiColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.G6, hvbVar), PorterDuff.Mode.SRC_IN));
        p31Var.b.setText(str);
        p31Var.c.setText(str2);
        return b(p31Var, 2750);
    }

    public final u31 q(TLRPC.Document document, CharSequence charSequence) {
        b31 b31Var = new b31(X(), this.c);
        if (e97.C4(document)) {
            jwb.s(b31Var.a, lvb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        b31Var.i(document, new String[0]);
        b31Var.b.setText(charSequence);
        b31Var.b.setTextSize(1, 14.0f);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(3);
        return b(b31Var, 2750);
    }

    public final u31 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        hvb hvbVar = this.c;
        b31 b31Var = new b31(X, hvbVar);
        boolean C4 = e97.C4(document);
        x89 x89Var = b31Var.a;
        if (C4) {
            jwb.s(x89Var, lvb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        b31Var.i(document, new String[0]);
        if (x89Var.getImageReceiver() != null) {
            x89Var.getImageReceiver().q0(pl.M(4.0f));
        }
        b31Var.b.setText(charSequence);
        b31Var.b.setTextSize(1, 14.0f);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(3);
        s31 s31Var = new s31(hvbVar, X(), true);
        s31Var.e(str);
        s31Var.b = runnable;
        b31Var.setButton(s31Var);
        return b(b31Var, 2750);
    }

    public final u31 s(TLRPC.Document document, String str, CharSequence charSequence) {
        r31 r31Var = new r31(X(), this.c);
        boolean C4 = e97.C4(document);
        x89 x89Var = r31Var.a;
        if (C4) {
            jwb.s(x89Var, lvb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        x89Var.setAutoRepeat(true);
        x89Var.g(36, 36, document);
        r31Var.b.setText(str);
        r31Var.c.setText(charSequence);
        return b(r31Var, charSequence.length() + str.length() < 20 ? 1500 : 2750);
    }

    public final u31 t(CharSequence charSequence, hvb hvbVar) {
        b31 b31Var = new b31(X(), hvbVar);
        b31Var.h(R.raw.chats_infotip, new String[0]);
        b31Var.b.setText(charSequence);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(2);
        return b(b31Var, 1500);
    }

    public final u31 u(String str, String str2, hvb hvbVar) {
        r31 r31Var = new r31(X(), hvbVar);
        r31Var.g(R.raw.chats_infotip, 32, 32, new String[0]);
        r31Var.b.setText(str);
        r31Var.c.setText(str2);
        return b(r31Var, 1500);
    }

    public final u31 w(int i, CharSequence charSequence) {
        Context X = X();
        hvb hvbVar = this.c;
        b31 b31Var = new b31(X, hvbVar);
        b31Var.setBackground(lvb.v0(lvb.wj, hvbVar), 12);
        b31Var.a.setImageResource(i);
        b31Var.b.setText(charSequence);
        b31Var.b.setSingleLine(false);
        b31Var.b.setLines(2);
        b31Var.b.setMaxLines(4);
        TextView textView = b31Var.b;
        textView.setMaxWidth(ok5.a(textView.getText(), b31Var.b.getPaint()));
        b31Var.b.setLineSpacing(pl.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) b31Var.b.getLayoutParams()).rightMargin = pl.M(12.0f);
        b31Var.setWrapWidth();
        return b(b31Var, 5000);
    }

    public final u31 y(int i, TLRPC.Document document, ot otVar) {
        Context X = X();
        hvb hvbVar = this.c;
        b31 b31Var = new b31(X, hvbVar);
        b31Var.g(R.raw.tag_icon_3, 36, 36, new String[0]);
        b31Var.removeView(b31Var.b);
        om omVar = new om(b31Var.getContext());
        b31Var.b = omVar;
        omVar.setTypeface(Typeface.SANS_SERIF);
        b31Var.b.setTextSize(1, 15.0f);
        b31Var.b.setEllipsize(TextUtils.TruncateAt.END);
        b31Var.b.setPadding(0, 0, 0, pl.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(pl.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new pm(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        b31Var.b.setText(new SpannableStringBuilder(i > 1 ? ag6.G(i, "SavedTagMessagesTagged", new Object[0]) : ag6.M0(2131745550, null)).append((CharSequence) " ").append((CharSequence) spannableString));
        if (otVar != null) {
            s31 s31Var = new s31(hvbVar, X(), true);
            s31Var.e(ag6.M0(2131743156, null));
            s31Var.b = otVar;
            b31Var.setButton(s31Var);
        }
        b31Var.setTextColor(lvb.v0(lvb.yj, hvbVar));
        b31Var.addView(b31Var.b, j0f.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(b31Var, 2750);
    }

    public c41(FrameLayout frameLayout, hvb hvbVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = hvbVar;
    }
}
