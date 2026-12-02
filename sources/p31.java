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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class p31 {
    public final e a;
    public final FrameLayout b;
    public final atb c;

    public p31(e eVar) {
        if (eVar == null || eVar.getLastStoryViewer() == null || !eVar.getLastStoryViewer().x()) {
            this.a = eVar;
            this.b = null;
            this.c = eVar != null ? eVar.getResourceProvider() : null;
        } else {
            this.a = null;
            ya8 currentPeerView = eVar.getLastStoryViewer().o0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.S0 : null;
            this.c = eVar.getLastStoryViewer().E;
        }
    }

    public static h31 A(e eVar, boolean z, atb atbVar) {
        return z(eVar, z ? 3 : 4, 0, atbVar);
    }

    public static h31 B(e eVar, boolean z, ks6 ks6Var, tm1 tm1Var, atb atbVar) {
        String str;
        int i;
        int i2;
        o21 o21Var = new o21(eVar.getParentActivity(), atbVar);
        o21Var.g(z ? R.raw.ic_pin : R.raw.ic_unpin, 28, 28, "Pin", "Line");
        TextView textView = o21Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i = 2131748287;
        } else {
            str = "MessageUnpinnedHint";
            i = 2131748209;
        }
        textView.setText(ue6.M0(i, str));
        if (z) {
            i2 = 1500;
        } else {
            f31 f31Var = new f31(atbVar, eVar.getParentActivity(), true);
            f31Var.b = ks6Var;
            f31Var.c = tm1Var;
            o21Var.setButton(f31Var);
            i2 = 5000;
        }
        return h31.g(eVar, o21Var, i2);
    }

    public static h31 C(String str, e eVar) {
        o21 o21Var = new o21(eVar.getParentActivity(), eVar.getResourceProvider());
        o21Var.h(R.raw.ic_admin, "Shield");
        nm9.q("UserSetAsAdminHint", null, 2131743322, new Object[]{str}, o21Var.b);
        return h31.g(eVar, o21Var, 1500);
    }

    public static h31 D(e eVar, TLRPC.User user, String str) {
        o21 o21Var = new o21(eVar.getParentActivity(), eVar.getResourceProvider());
        o21Var.h(R.raw.ic_ban, "Hand");
        nm9.q("UserRemovedFromChatHint", null, 2131743373, new Object[]{user.deleted ? ue6.a0("HiddenName", null, 2131749074, new Object[0]) : user.first_name, str}, o21Var.b);
        return h31.g(eVar, o21Var, 1500);
    }

    public static h31 F(FrameLayout frameLayout, boolean z) {
        return new p31(frameLayout, null).m(z ? o31.h : o31.e, 1, -115203550, -1, null);
    }

    public static h31 S(int i, atb atbVar, e eVar) {
        String M0;
        o21 o21Var = new o21(eVar.getParentActivity(), atbVar);
        boolean z = true;
        if (i == 0) {
            M0 = ue6.M0(2131744989, null);
        } else {
            if (i != 1) {
                af8.d();
                return null;
            }
            M0 = ue6.M0(2131744991, null);
            z = false;
        }
        if (z) {
            o21Var.h(R.raw.sound_on, new String[0]);
        } else {
            o21Var.h(R.raw.sound_off, new String[0]);
        }
        o21Var.b.setText(M0);
        return h31.g(eVar, o21Var, 1500);
    }

    public static String W(String str) {
        return "STARGIFT_ALREADY_TRANSFERRED".equals(str) ? ue6.M0(2131749690, null) : ue6.a0(null, null, 2131743520, str);
    }

    public static p31 Y() {
        e S = LaunchActivity.S();
        if (S == null) {
            return new p31(a21.a(a.b), null);
        }
        Dialog dialog = S.visibleDialog;
        return dialog instanceof yx0 ? new p31(((yx0) dialog).c, S.getResourceProvider()) : dialog instanceof jy ? new p31(((jy) dialog).b, S.getResourceProvider()) : b0(S);
    }

    public static boolean a(e eVar) {
        return (eVar == null || eVar.getParentActivity() == null || eVar.getLayoutContainer() == null) ? false : true;
    }

    public static p31 a0(FrameLayout frameLayout, atb atbVar) {
        return new p31(frameLayout, atbVar);
    }

    public static p31 b0(e eVar) {
        return eVar == null ? Y() : new p31(eVar);
    }

    public static void c0(String str) {
        if (LaunchActivity.E1) {
            Y().t(W(str), null).j();
        }
    }

    public static h31 d(e eVar, boolean z) {
        String M0;
        o21 o21Var = new o21(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            o21Var.h(R.raw.ic_ban, "Hand");
            M0 = ue6.M0(2131743403, null);
        } else {
            o21Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = ue6.M0(2131743317, null);
        }
        o21Var.b.setText(gl.T2(M0));
        return h31.g(eVar, o21Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, atb atbVar) {
        if (LaunchActivity.E1) {
            if (frameLayout == null) {
                c0(str);
                return;
            }
            h31 t = new p31(frameLayout, atbVar).t(W(str), null);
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

    public static h31 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static h31 l(String str, e eVar, boolean z) {
        String M0;
        o21 o21Var = new o21(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            M0 = ue6.a0(null, null, z ? 2131751369 : 2131751367, str);
        } else {
            M0 = ue6.M0(z ? 2131751370 : 2131751368, null);
        }
        o21Var.b.setText(gl.T2(M0));
        o21Var.h((z || str != null) ? R.raw.e_hand_2 : R.raw.contact_check, new String[0]);
        return h31.g(eVar, o21Var, 5000);
    }

    public static h31 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, xf2 xf2Var) {
        o21 o21Var;
        int i6;
        SpannableStringBuilder T2;
        h31 g;
        if (!dgc.h(dgc.t0).p() || eVar == null || i > 1 || j != dgc.h(dgc.t0).n || z) {
            o21Var = new o21(i3, i4, eVar != null ? eVar.getResourceProvider() : null, context);
        } else {
            o21Var = new s21(i2, eVar);
        }
        o21 o21Var2 = o21Var;
        byte b = 0;
        boolean z2 = xf2Var != null;
        l31 l31Var = xf2Var != null ? new l31(new boolean[]{false}, xf2Var, b) : null;
        if (i > 1) {
            i6 = 2;
            T2 = i2 <= 1 ? gl.T2(ue6.G(i, "FwdMessageToManyChats", new Object[0])) : gl.T2(ue6.G(i, "FwdMessagesToManyChats", new Object[0]));
            o21Var2.g(R.raw.forward, 30, 30, new String[0]);
        } else if (j == dgc.h(dgc.t0).n) {
            byte b2 = 15;
            if (i2 <= 1) {
                T2 = gl.O2(ue6.M0(2131750451, null), -1, 2, z ? new jc((byte) 16) : new jc(b2), null);
            } else {
                T2 = gl.O2(ue6.M0(2131750444, null), -1, 2, new jc(b2), null);
            }
            o21Var2.g(R.raw.saved_messages, 30, 30, new String[0]);
            i6 = 2;
        } else {
            i6 = 2;
            xf2 xf2Var2 = new xf2((Object) l31Var, (Object) eVar, j, (byte) 12);
            boolean y = bh3.y(j);
            int i7 = dgc.t0;
            if (y) {
                TLRPC.Chat M0 = fg7.s1(i7).M0(Long.valueOf(-j));
                T2 = i2 <= 1 ? eVar != null ? gl.O2(ue6.a0(null, null, 2131750455, M0.title), -1, 2, xf2Var2, null) : gl.T2(ue6.a0(null, null, 2131750455, M0.title)) : eVar != null ? gl.O2(ue6.a0(null, null, 2131750448, M0.title), -1, 2, xf2Var2, null) : gl.T2(ue6.a0(null, null, 2131750448, M0.title));
            } else {
                TLRPC.User X1 = fg7.s1(i7).X1(Long.valueOf(j));
                if (i2 <= 1) {
                    int i8 = z2 ? 2131750449 : 2131750450;
                    T2 = eVar != null ? gl.O2(ue6.a0(null, null, i8, rgc.k(X1, true)), -1, 2, xf2Var2, null) : gl.T2(ue6.a0(null, null, i8, rgc.k(X1, true)));
                } else {
                    int i9 = z2 ? 2131750442 : 2131750443;
                    T2 = eVar != null ? gl.O2(ue6.a0(null, null, i9, rgc.k(X1, true)), -1, 2, xf2Var2, null) : gl.T2(ue6.a0(null, null, i9, rgc.k(X1, true)));
                }
            }
            o21Var2.g(R.raw.forward, 30, 30, new String[0]);
        }
        o21Var2.b.setText(T2);
        if (z2) {
            f31 f31Var = new f31(eVar != null ? eVar.getResourceProvider() : null, o21Var2.getContext(), true, true);
            f31Var.b = null;
            f31Var.c = l31Var;
            o21Var2.setButton(f31Var);
        }
        o21Var2.postDelayed(new i31(o21Var2, b), 300L);
        if (frameLayout != null) {
            g = h31.f(frameLayout, o21Var2, i5);
        } else {
            if (eVar == null) {
                af8.d();
                return null;
            }
            g = h31.g(eVar, o21Var2, i5);
        }
        if (o21Var2 instanceof s21) {
            o21Var2.b.setSingleLine(false);
            o21Var2.b.setMaxLines(i6);
            ((s21) o21Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static h31 x(Activity activity, FrameLayout frameLayout, int i, long j, int i2, int i3) {
        SpannableStringBuilder T2;
        int i4;
        SpannableStringBuilder spannableStringBuilder;
        o21 o21Var = new o21(i2, i3, null, activity);
        byte b = 1;
        if (i > 1) {
            T2 = gl.T2(ue6.a0("InvLinkToChats", null, 2131748933, ue6.G(i, "Chats", new Object[0])));
            o21Var.g(R.raw.forward, 30, 30, new String[0]);
        } else {
            if (j == dgc.h(dgc.t0).n) {
                spannableStringBuilder = gl.T2(ue6.M0(2131748931, null));
                o21Var.g(R.raw.saved_messages, 30, 30, new String[0]);
                i4 = -1;
                o21Var.b.setText(spannableStringBuilder);
                if (i4 > 0) {
                    o21Var.postDelayed(new i31(o21Var, b), i4);
                }
                return h31.f(frameLayout, o21Var, 1500);
            }
            boolean y = bh3.y(j);
            int i5 = dgc.t0;
            T2 = y ? gl.T2(ue6.a0("InvLinkToGroup", null, 2131748932, fg7.s1(i5).M0(Long.valueOf(-j)).title)) : gl.T2(ue6.a0("InvLinkToUser", null, 2131748930, rgc.k(fg7.s1(i5).X1(Long.valueOf(j)), true)));
            o21Var.g(R.raw.forward, 30, 30, new String[0]);
        }
        SpannableStringBuilder spannableStringBuilder2 = T2;
        i4 = 300;
        spannableStringBuilder = spannableStringBuilder2;
        o21Var.b.setText(spannableStringBuilder);
        if (i4 > 0) {
        }
        return h31.f(frameLayout, o21Var, 1500);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static h31 z(e eVar, int i, int i2, atb atbVar) {
        String a0;
        boolean z;
        o21 o21Var = new o21(eVar.getParentActivity(), atbVar);
        boolean z2 = true;
        if (i == 0) {
            a0 = ue6.a0("NotificationsMutedForHint", null, 2131747614, ue6.G(1, "Hours", new Object[0]));
        } else if (i == 1) {
            a0 = ue6.a0("NotificationsMutedForHint", null, 2131747614, ue6.G(8, "Hours", new Object[0]));
        } else if (i == 2) {
            a0 = ue6.a0("NotificationsMutedForHint", null, 2131747614, ue6.G(2, "Days", new Object[0]));
        } else {
            if (i != 3) {
                if (i == 4) {
                    a0 = ue6.M0(2131747569, null);
                    z = false;
                    z2 = false;
                } else {
                    if (i != 5) {
                        af8.d();
                        return null;
                    }
                    a0 = ue6.a0("NotificationsMutedForHint", null, 2131747614, ue6.c0(i2));
                    z = true;
                }
                if (!z2) {
                    o21Var.h(R.raw.mute_for, new String[0]);
                } else if (z) {
                    o21Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
                } else {
                    o21Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
                }
                o21Var.b.setText(a0);
                return h31.g(eVar, o21Var, 1500);
            }
            a0 = ue6.M0(2131747613, null);
        }
        z = true;
        z2 = false;
        if (!z2) {
        }
        o21Var.b.setText(a0);
        return h31.g(eVar, o21Var, 1500);
    }

    public final h31 E(atb atbVar) {
        o21 o21Var = new o21(X(), atbVar);
        o21Var.h(R.raw.chats_infotip, new String[0]);
        o21Var.b.setText(ue6.M0(2131745936, null));
        return b(o21Var, 1500);
    }

    public final h31 G(int i, int i2, CharSequence charSequence) {
        o21 o21Var = new o21(X(), this.c);
        o21Var.g(i, 36, 36, new String[0]);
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
        o21Var.b.setSingleLine(false);
        o21Var.b.setMaxLines(i2);
        o21Var.b.setText(charSequence);
        return b(o21Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final h31 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final h31 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        e31 e31Var = new e31(X(), this.c);
        e31Var.g(i, 36, 36, new String[0]);
        e31Var.b.setText(charSequence);
        e31Var.c.setText(charSequence2);
        return b(e31Var, charSequence2.length() + charSequence.length() < 20 ? 1500 : 2750);
    }

    public final h31 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        atb atbVar = this.c;
        o21 o21Var = new o21(X, atbVar);
        if (i != 0) {
            o21Var.g(i, 36, 36, new String[0]);
        } else {
            o21Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) o21Var.b.getLayoutParams()).leftMargin = gl.M(16.0f);
        }
        o21Var.b.setTextSize(1, 14.0f);
        o21Var.b.setTextDirection(5);
        o21Var.b.setSingleLine(false);
        o21Var.b.setMaxLines(3);
        o21Var.b.setText(charSequence);
        f31 f31Var = new f31(atbVar, X(), true, z);
        f31Var.e(str);
        f31Var.b = runnable;
        o21Var.setButton(f31Var);
        return b(o21Var, i2);
    }

    public final h31 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        return J(i, charSequence, str, charSequence.length() < 20 ? 1500 : 2750, false, runnable);
    }

    public final h31 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        atb atbVar = this.c;
        e31 e31Var = new e31(X, atbVar);
        e31Var.g(i, 36, 36, new String[0]);
        e31Var.b.setText(str);
        e31Var.c.setText(charSequence);
        f31 f31Var = new f31(atbVar, X(), true);
        f31Var.e(str2);
        f31Var.b = runnable;
        e31Var.setButton(f31Var);
        return b(e31Var, 5000);
    }

    public final h31 M(Drawable drawable, CharSequence charSequence) {
        o21 o21Var = new o21(X(), this.c);
        w69 w69Var = o21Var.a;
        w69Var.setImageDrawable(drawable);
        if (drawable instanceof l88) {
            ((l88) drawable).e(w69Var);
        }
        o21Var.b.setText(charSequence);
        o21Var.b.setSingleLine(false);
        o21Var.b.setMaxLines(2);
        return b(o21Var, 2750);
    }

    public final h31 N(String str, String str2) {
        e31 e31Var = new e31(X(), this.c);
        e31Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) e31Var.d.getLayoutParams()).setMarginStart(gl.M(10.0f));
        e31Var.b.setText(str);
        e31Var.c.setText(str2);
        return b(e31Var, 5000);
    }

    public final h31 O(TLRPC.Document document, String str, String str2) {
        if (document == null) {
            return new e21();
        }
        d31 d31Var = new d31(X(), this.c);
        TLRPC.PhotoSize x = ud4.x(document.thumbs, gl.M(28.0f), true, null, false);
        iq5 c = iq5.c(ud4.x(document.thumbs, gl.M(28.0f), true, x, true), document);
        iq5 c2 = iq5.c(x, document);
        ne0 ne0Var = d31Var.a;
        ne0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        ne0Var.getImageReceiver().q0(gl.M(5.0f));
        TextView textView = d31Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(gl.o());
        TextView textView2 = d31Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        return b(d31Var, str2.length() < 20 ? 1500 : 2750);
    }

    public final h31 P(int i, CharSequence charSequence) {
        o21 o21Var = new o21(X(), this.c);
        o21Var.g(i, 36, 36, new String[0]);
        o21Var.b.setText(charSequence);
        o21Var.b.setSingleLine(false);
        o21Var.b.setTextSize(1, 14.0f);
        o21Var.b.setMaxLines(4);
        return b(o21Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final h31 Q(int i, int i2, CharSequence charSequence) {
        o21 o21Var = new o21(X(), this.c);
        o21Var.g(i, i2, i2, new String[0]);
        o21Var.b.setText(charSequence);
        o21Var.b.setSingleLine(false);
        o21Var.b.setMaxLines(2);
        return b(o21Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final h31 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        if (document == null) {
            return new e21();
        }
        d31 d31Var = new d31(X(), this.c);
        TLRPC.PhotoSize x = ud4.x(document.thumbs, gl.M(28.0f), true, null, false);
        iq5 c = iq5.c(ud4.x(document.thumbs, gl.M(28.0f), true, x, true), document);
        iq5 c2 = iq5.c(x, document);
        ne0 ne0Var = d31Var.a;
        ne0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        ne0Var.getImageReceiver().q0(gl.M(5.0f));
        TextView textView = d31Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        d31Var.c.setVisibility(8);
        return b(d31Var, spannableStringBuilder.length() < 20 ? 1500 : 2750);
    }

    public final h31 T(String str) {
        o21 o21Var = new o21(X(), null);
        o21Var.h(R.raw.contact_check, new String[0]);
        o21Var.b.setText(str);
        o21Var.b.setSingleLine(false);
        o21Var.b.setMaxLines(2);
        return b(o21Var, 1500);
    }

    public final h31 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        atb atbVar = this.c;
        o21 o21Var = new o21(X, atbVar);
        o21Var.b.setText(str);
        o21Var.b.setSingleLine(false);
        o21Var.b.setMaxLines(2);
        o21Var.setTimer();
        f31 f31Var = new f31(atbVar, X(), true, z);
        f31Var.e(ue6.M0(2131743527, null));
        f31Var.b = runnable;
        f31Var.c = runnable2;
        o21Var.setButton(f31Var);
        return b(o21Var, 5000);
    }

    public final h31 V(List list, CharSequence charSequence, CharSequence charSequence2, t07 t07Var) {
        float f;
        int i;
        Context X = X();
        boolean z = charSequence2 != null;
        atb atbVar = this.c;
        g31 g31Var = new g31(atbVar, X, z);
        tc0 tc0Var = g31Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    tc0Var.setCount(i4);
                    tc0Var.b(i, dgc.t0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                tc0Var.setTranslationX(gl.M(4.0f));
                tc0Var.setScaleX(1.2f);
                tc0Var.setScaleY(1.2f);
            } else {
                tc0Var.setScaleX(1.0f);
                tc0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        tc0Var.a(false);
        t96 t96Var = g31Var.b;
        if (charSequence2 != null) {
            t96Var.setSingleLine(true);
            t96Var.setMaxLines(1);
            t96Var.setText(charSequence);
            t96 t96Var2 = g31Var.c;
            t96Var2.setText(charSequence2);
            t96Var2.setSingleLine(false);
            t96Var2.setMaxLines(3);
            LinearLayout linearLayout = g31Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = gl.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += gl.M(f);
                }
                if (ue6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            t96Var.setSingleLine(false);
            t96Var.setMaxLines(4);
            t96Var.setText(charSequence);
            if (t96Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = gl.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    t96Var.setTranslationY(-gl.M(1.0f));
                    M2 += gl.M(f);
                }
                if (ue6.a0) {
                    ((ViewGroup.MarginLayoutParams) t96Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) t96Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (t07Var != null) {
            f31 f31Var = new f31(atbVar, X(), true);
            f31Var.e(ue6.M0(2131743527, null));
            f31Var.b = (Runnable) t07Var.b;
            f31Var.c = (Runnable) t07Var.c;
            g31Var.setButton(f31Var);
        }
        return b(g31Var, 5000);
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

    public final h31 Z(TLRPC.TL_error tL_error) {
        return !LaunchActivity.E1 ? new e21() : tL_error == null ? t(ue6.a0(null, null, 2131743521, new Object[0]), null) : t(W(tL_error.text), null);
    }

    public final h31 b(l21 l21Var, int i) {
        e eVar = this.a;
        return eVar != null ? h31.g(eVar, l21Var, i) : h31.f(this.b, l21Var, i);
    }

    public final h31 c(CharSequence charSequence) {
        if (X() == null) {
            return new e21();
        }
        o21 o21Var = new o21(X(), this.c);
        o21Var.h(R.raw.ic_admin, "Shield");
        o21Var.b.setSingleLine(false);
        o21Var.b.setMaxLines(3);
        o21Var.b.setText(charSequence);
        return b(o21Var, 2750);
    }

    public final h31 e(boolean z) {
        String M0;
        o21 o21Var = new o21(X(), this.c);
        if (z) {
            o21Var.h(R.raw.ic_ban, "Hand");
            M0 = ue6.M0(2131743403, null);
        } else {
            o21Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = ue6.M0(2131743317, null);
        }
        o21Var.b.setText(gl.T2(M0));
        return b(o21Var, 1500);
    }

    public final h31 f(int i, Runnable runnable) {
        o21 o21Var = new o21(X(), null);
        o21Var.h(R.raw.caption_limit, new String[0]);
        String G = ue6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(gl.T2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new vk(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        o21Var.b.setText(valueOf);
        o21Var.b.setSingleLine(false);
        o21Var.b.setMaxLines(3);
        return b(o21Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (LaunchActivity.E1) {
            if (TextUtils.isEmpty(str)) {
                h31 t = t(ue6.a0(null, null, 2131743521, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else {
                h31 t2 = t(W(str), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final h31 g(String str, ArrayList arrayList) {
        tc0 tc0Var;
        g31 g31Var = new g31(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            tc0Var = g31Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                tc0Var.setCount(i3);
                tc0Var.b(i2, dgc.t0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            tc0Var.setTranslationX(gl.M(4.0f));
            tc0Var.setScaleX(1.2f);
            tc0Var.setScaleY(1.2f);
        } else {
            tc0Var.setScaleX(1.0f);
            tc0Var.setScaleY(1.0f);
        }
        tc0Var.a(false);
        t96 t96Var = g31Var.b;
        t96Var.setSingleLine(false);
        t96Var.setMaxLines(2);
        t96Var.setText(str);
        if (t96Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = gl.M(74 - ((3 - i2) * 12));
            if (ue6.a0) {
                ((ViewGroup.MarginLayoutParams) t96Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) t96Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (ue6.a0) {
            tc0Var.setTranslationX(gl.M(32 - ((i2 - 1) * 12)));
        }
        return b(g31Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.E1) {
            if (tL_error == null) {
                h31 t = t(ue6.a0(null, null, 2131743521, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                h31 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final h31 h(TLRPC.Document document, final int i, final vhc vhcVar) {
        de6 de6Var;
        TLRPC.InputStickerSet inputStickerSet;
        TLRPC.StickerSet stickerSet;
        CharSequence T2;
        final TLRPC.InputStickerSet i1 = z77.i1(document);
        if (i1 == null) {
            return null;
        }
        final byte b = 1;
        TLRPC.TL_messages_stickerSet n0 = nv6.d0(dgc.t0).n0(i1, true);
        final byte b2 = 0;
        if (n0 != null && (stickerSet = n0.set) != null) {
            if (i == 1) {
                T2 = gl.T2(ue6.a0("TopicContainsEmojiPackSingle", null, 2131743666, stickerSet.title));
            } else {
                String str = stickerSet.title;
                T2 = i == 2 ? gl.T2(ue6.a0("StoryContainsEmojiPackSingle", null, 2131744340, str)) : gl.T2(ue6.a0("MessageContainsEmojiPackSingle", null, 2131748339, str));
            }
            return r(document, T2, ue6.M0(2131743202, null), new Runnable() { // from class: j31
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    TLRPC.InputStickerSet inputStickerSet2 = i1;
                    vhc vhcVar2 = vhcVar;
                    switch (b3) {
                        case 0:
                            vhcVar2.a(inputStickerSet2);
                            break;
                        default:
                            vhcVar2.a(inputStickerSet2);
                            break;
                    }
                }
            });
        }
        SpannableStringBuilder spannableStringBuilder = i == 1 ? new SpannableStringBuilder(gl.T2(ue6.a0("TopicContainsEmojiPackSingle", null, 2131743666, "<{LOADING}>"))) : i == 2 ? new SpannableStringBuilder(gl.T2(ue6.a0("StoryContainsEmojiPackSingle", null, 2131744340, "<{LOADING}>"))) : new SpannableStringBuilder(gl.T2(ue6.a0("MessageContainsEmojiPackSingle", null, 2131748339, "<{LOADING}>")));
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        atb atbVar = this.c;
        if (indexOf >= 0) {
            de6Var = new de6(null, gl.M(100.0f), gl.M(2.0f), atbVar);
            spannableStringBuilder.setSpan(de6Var, indexOf, indexOf + 11, 33);
            int i2 = etb.yj;
            de6Var.a(yn2.o(etb.v0(i2, atbVar), 32), yn2.o(etb.v0(i2, atbVar), 72));
        } else {
            de6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = ue6.M0(2131743202, null);
        Runnable runnable = new Runnable() { // from class: j31
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TLRPC.InputStickerSet inputStickerSet2 = i1;
                vhc vhcVar2 = vhcVar;
                switch (b3) {
                    case 0:
                        vhcVar2.a(inputStickerSet2);
                        break;
                    default:
                        vhcVar2.a(inputStickerSet2);
                        break;
                }
            }
        };
        Context X = X();
        m21 m21Var = new m21(X, atbVar);
        t96 t96Var = new t96(X, null);
        m21Var.d = t96Var;
        t96Var.setDisablePaddingsOffset(true);
        t96Var.setSingleLine();
        t96Var.setTypeface(Typeface.SANS_SERIF);
        t96Var.setTextSize(1, 15.0f);
        t96Var.setEllipsize(TextUtils.TruncateAt.END);
        t96Var.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        m21Var.b.setVisibility(8);
        m21Var.addView(t96Var, vxe.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = etb.yj;
        m21Var.setTextColor(m21Var.getThemedColor(i3));
        if (z77.B4(document)) {
            inputStickerSet = i1;
            cub.s(m21Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            inputStickerSet = i1;
        }
        m21Var.i(document, new String[0]);
        m21Var.b.setTextSize(1, 14.0f);
        m21Var.b.setSingleLine(false);
        m21Var.b.setMaxLines(3);
        t96Var.setText(spannableStringBuilder);
        t96Var.setTextSize(1, 14.0f);
        t96Var.setSingleLine(false);
        t96Var.setMaxLines(3);
        f31 f31Var = new f31(atbVar, X(), true);
        f31Var.e(M0);
        f31Var.b = runnable;
        m21Var.setButton(f31Var);
        final h31 b3 = b(m21Var, 2750);
        if (de6Var != null) {
            l21 l21Var = b3.e;
            if (l21Var instanceof m21) {
                de6Var.b = ((m21) l21Var).d;
            }
        }
        nv6.d0(dgc.t0).m0(inputStickerSet, null, false, false, new vhc() { // from class: k31
            @Override // vhc
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet == null || (stickerSet2 = tL_messages_stickerSet.set) == null) {
                    M02 = ue6.M0(2131754428, null);
                } else {
                    String str2 = stickerSet2.title;
                    byte b4 = i;
                    M02 = b4 == 1 ? gl.T2(ue6.a0("TopicContainsEmojiPackSingle", null, 2131743666, str2)) : b4 == 2 ? gl.T2(ue6.a0("StoryContainsEmojiPackSingle", null, 2131744340, str2)) : gl.T2(ue6.a0("MessageContainsEmojiPackSingle", null, 2131748339, str2));
                }
                gl.e3(new j30(b3, M02, (byte) 29), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b3;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        if (dgc.h(dgc.t0).p() && (eVar = this.a) != null) {
            s21 s21Var = new s21(i, eVar);
            if (j == dgc.h(dgc.t0).n) {
                byte b = 15;
                SpannableStringBuilder O2 = i <= 1 ? gl.O2(ue6.M0(2131750451, null), -1, 2, new jc(b), null) : gl.O2(ue6.M0(2131750444, null), -1, 2, new jc(b), null);
                s21Var.g(R.raw.saved_messages, 36, 36, new String[0]);
                s21Var.b.setText(O2);
                s21Var.b.setSingleLine(false);
                s21Var.b.setMaxLines(2);
                h31 b2 = b(s21Var, 3500);
                s21Var.setBulletin(b2);
                b2.s = false;
                b2.k(true);
                return true;
            }
        }
        return false;
    }

    public final h31 i(String str) {
        if (!gl.D3()) {
            return new e21();
        }
        o21 o21Var = new o21(X(), null);
        o21Var.g(R.raw.copy, 36, 36, "NULL ROTATION", "Back", "Front");
        o21Var.b.setText(str);
        return b(o21Var, 1500);
    }

    public final h31 k(boolean z) {
        if (!gl.D3()) {
            return new e21();
        }
        atb atbVar = this.c;
        if (!z) {
            o21 o21Var = new o21(X(), atbVar);
            o21Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
            o21Var.b.setText(ue6.M0(2131748664, null));
            return b(o21Var, 1500);
        }
        e31 e31Var = new e31(X(), atbVar);
        e31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
        e31Var.b.setText(ue6.M0(2131748664, null));
        e31Var.c.setText(ue6.M0(2131748662, null));
        return b(e31Var, 2750);
    }

    public final h31 m(o31 o31Var, int i, int i2, int i3, atb atbVar) {
        o21 o21Var = (i2 == 0 || i3 == 0) ? new o21(X(), atbVar) : new o21(i2, i3, atbVar, X());
        n31 n31Var = o31Var.d;
        o21Var.h(n31Var.a, n31Var.b);
        TextView textView = o21Var.b;
        boolean z = o31Var.c;
        String str = o31Var.a;
        textView.setText(gl.O2(z ? ue6.G(i, str, new Object[0]) : ue6.M0(o31Var.b, str), -1, 0, new jc((byte) 14), null));
        byte b = o31Var.d.c;
        if (b != 0) {
            o21Var.setIconPaddingBottom(b);
        }
        return b(o21Var, 1500);
    }

    public final h31 n(o31 o31Var, int i, atb atbVar) {
        return m(o31Var, i, 0, 0, atbVar);
    }

    public final h31 o(o31 o31Var, atb atbVar) {
        return m(o31Var, 1, 0, 0, atbVar);
    }

    public final h31 p(long j, String str, String str2) {
        Context X = X();
        atb atbVar = this.c;
        c31 c31Var = new c31(X, atbVar);
        vl vlVar = new vl(1, dgc.t0, j);
        ne0 ne0Var = c31Var.a;
        ne0Var.setAnimatedEmojiDrawable(vlVar);
        ne0Var.setEmojiColorFilter(new PorterDuffColorFilter(etb.v0(etb.G6, atbVar), PorterDuff.Mode.SRC_IN));
        c31Var.b.setText(str);
        c31Var.c.setText(str2);
        return b(c31Var, 2750);
    }

    public final h31 q(TLRPC.Document document, CharSequence charSequence) {
        o21 o21Var = new o21(X(), this.c);
        if (z77.B4(document)) {
            cub.s(o21Var.a, etb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        o21Var.i(document, new String[0]);
        o21Var.b.setText(charSequence);
        o21Var.b.setTextSize(1, 14.0f);
        o21Var.b.setSingleLine(false);
        o21Var.b.setMaxLines(3);
        return b(o21Var, 2750);
    }

    public final h31 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        atb atbVar = this.c;
        o21 o21Var = new o21(X, atbVar);
        boolean B4 = z77.B4(document);
        w69 w69Var = o21Var.a;
        if (B4) {
            cub.s(w69Var, etb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        o21Var.i(document, new String[0]);
        if (w69Var.getImageReceiver() != null) {
            w69Var.getImageReceiver().q0(gl.M(4.0f));
        }
        o21Var.b.setText(charSequence);
        o21Var.b.setTextSize(1, 14.0f);
        o21Var.b.setSingleLine(false);
        o21Var.b.setMaxLines(3);
        f31 f31Var = new f31(atbVar, X(), true);
        f31Var.e(str);
        f31Var.b = runnable;
        o21Var.setButton(f31Var);
        return b(o21Var, 2750);
    }

    public final h31 s(TLRPC.Document document, String str, CharSequence charSequence) {
        e31 e31Var = new e31(X(), this.c);
        boolean B4 = z77.B4(document);
        w69 w69Var = e31Var.a;
        if (B4) {
            cub.s(w69Var, etb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        w69Var.setAutoRepeat(true);
        w69Var.g(36, 36, document);
        e31Var.b.setText(str);
        e31Var.c.setText(charSequence);
        return b(e31Var, charSequence.length() + str.length() < 20 ? 1500 : 2750);
    }

    public final h31 t(CharSequence charSequence, atb atbVar) {
        o21 o21Var = new o21(X(), atbVar);
        o21Var.h(R.raw.chats_infotip, new String[0]);
        o21Var.b.setText(charSequence);
        o21Var.b.setSingleLine(false);
        o21Var.b.setMaxLines(2);
        return b(o21Var, 1500);
    }

    public final h31 u(String str, String str2, atb atbVar) {
        e31 e31Var = new e31(X(), atbVar);
        e31Var.g(R.raw.chats_infotip, 32, 32, new String[0]);
        e31Var.b.setText(str);
        e31Var.c.setText(str2);
        return b(e31Var, 1500);
    }

    public final h31 w(int i, CharSequence charSequence) {
        Context X = X();
        atb atbVar = this.c;
        o21 o21Var = new o21(X, atbVar);
        o21Var.setBackground(etb.v0(etb.wj, atbVar), 12);
        o21Var.a.setImageResource(i);
        o21Var.b.setText(charSequence);
        o21Var.b.setSingleLine(false);
        o21Var.b.setLines(2);
        o21Var.b.setMaxLines(4);
        TextView textView = o21Var.b;
        textView.setMaxWidth(kj5.a(textView.getText(), o21Var.b.getPaint()));
        o21Var.b.setLineSpacing(gl.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) o21Var.b.getLayoutParams()).rightMargin = gl.M(12.0f);
        o21Var.setWrapWidth();
        return b(o21Var, 5000);
    }

    public final h31 y(int i, TLRPC.Document document, zs zsVar) {
        Context X = X();
        atb atbVar = this.c;
        o21 o21Var = new o21(X, atbVar);
        o21Var.g(R.raw.tag_icon_3, 36, 36, new String[0]);
        o21Var.removeView(o21Var.b);
        fm fmVar = new fm(o21Var.getContext());
        o21Var.b = fmVar;
        fmVar.setTypeface(Typeface.SANS_SERIF);
        o21Var.b.setTextSize(1, 15.0f);
        o21Var.b.setEllipsize(TextUtils.TruncateAt.END);
        o21Var.b.setPadding(0, 0, 0, gl.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(gl.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new gm(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        o21Var.b.setText(new SpannableStringBuilder(i > 1 ? ue6.G(i, "SavedTagMessagesTagged", new Object[0]) : ue6.M0(2131745593, null)).append((CharSequence) " ").append((CharSequence) spannableString));
        if (zsVar != null) {
            f31 f31Var = new f31(atbVar, X(), true);
            f31Var.e(ue6.M0(2131743202, null));
            f31Var.b = zsVar;
            o21Var.setButton(f31Var);
        }
        o21Var.setTextColor(etb.v0(etb.yj, atbVar));
        o21Var.addView(o21Var.b, vxe.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(o21Var, 2750);
    }

    public p31(FrameLayout frameLayout, atb atbVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = atbVar;
    }
}
