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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class m41 {
    public final e a;
    public final FrameLayout b;
    public final ewb c;

    public m41(e eVar) {
        if (eVar == null || eVar.getLastStoryViewer() == null || !eVar.getLastStoryViewer().x()) {
            this.a = eVar;
            this.b = null;
            this.c = eVar != null ? eVar.getResourceProvider() : null;
        } else {
            this.a = null;
            zd8 currentPeerView = eVar.getLastStoryViewer().o0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.C0 : null;
            this.c = eVar.getLastStoryViewer().E;
        }
    }

    public static e41 A(e eVar, boolean z, ewb ewbVar) {
        return z(eVar, z ? 3 : 4, 0, ewbVar);
    }

    public static e41 B(e eVar, boolean z, ou6 ou6Var, on1 on1Var, ewb ewbVar) {
        String str;
        int i;
        int i2;
        l31 l31Var = new l31(eVar.getParentActivity(), ewbVar);
        l31Var.g(z ? R.raw.ic_pin : R.raw.ic_unpin, 28, 28, "Pin", "Line");
        TextView textView = l31Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i = 2131748271;
        } else {
            str = "MessageUnpinnedHint";
            i = 2131748193;
        }
        textView.setText(jh6.M0(i, str));
        if (z) {
            i2 = 1500;
        } else {
            c41 c41Var = new c41(ewbVar, eVar.getParentActivity(), true);
            c41Var.b = ou6Var;
            c41Var.c = on1Var;
            l31Var.setButton(c41Var);
            i2 = 5000;
        }
        return e41.g(eVar, l31Var, i2);
    }

    public static e41 C(String str, e eVar) {
        l31 l31Var = new l31(eVar.getParentActivity(), eVar.getResourceProvider());
        l31Var.h(R.raw.ic_admin, "Shield");
        gp9.r("UserSetAsAdminHint", null, 2131743254, new Object[]{str}, l31Var.b);
        return e41.g(eVar, l31Var, 1500);
    }

    public static e41 D(e eVar, TLRPC.User user, String str) {
        l31 l31Var = new l31(eVar.getParentActivity(), eVar.getResourceProvider());
        l31Var.h(R.raw.ic_ban, "Hand");
        gp9.r("UserRemovedFromChatHint", null, 2131743305, new Object[]{user.deleted ? jh6.a0("HiddenName", null, 2131749058, new Object[0]) : user.first_name, str}, l31Var.b);
        return e41.g(eVar, l31Var, 1500);
    }

    public static e41 F(FrameLayout frameLayout, boolean z) {
        return new m41(frameLayout, null).m(z ? l41.h : l41.e, 1, -115203550, -1, null);
    }

    public static e41 S(int i, ewb ewbVar, e eVar) {
        String M0;
        l31 l31Var = new l31(eVar.getParentActivity(), ewbVar);
        boolean z = true;
        if (i == 0) {
            M0 = jh6.M0(2131744924, null);
        } else {
            if (i != 1) {
                dc8.i();
                return null;
            }
            M0 = jh6.M0(2131744926, null);
            z = false;
        }
        if (z) {
            l31Var.h(R.raw.sound_on, new String[0]);
        } else {
            l31Var.h(R.raw.sound_off, new String[0]);
        }
        l31Var.b.setText(M0);
        return e41.g(eVar, l31Var, 1500);
    }

    public static String W(String str) {
        return "STARGIFT_ALREADY_TRANSFERRED".equals(str) ? jh6.M0(2131749693, null) : jh6.a0(null, null, 2131743452, str);
    }

    public static m41 Y() {
        e S = LaunchActivity.S();
        if (S == null) {
            return new m41(x21.a(a.b), null);
        }
        Dialog dialog = S.visibleDialog;
        return dialog instanceof vy0 ? new m41(((vy0) dialog).c, S.getResourceProvider()) : dialog instanceof gz ? new m41(((gz) dialog).b, S.getResourceProvider()) : b0(S);
    }

    public static boolean a(e eVar) {
        return (eVar == null || eVar.getParentActivity() == null || eVar.getLayoutContainer() == null) ? false : true;
    }

    public static m41 a0(FrameLayout frameLayout, ewb ewbVar) {
        return new m41(frameLayout, ewbVar);
    }

    public static m41 b0(e eVar) {
        return eVar == null ? Y() : new m41(eVar);
    }

    public static void c0(String str) {
        if (LaunchActivity.F1) {
            Y().t(W(str), null).j();
        }
    }

    public static e41 d(e eVar, boolean z) {
        String M0;
        l31 l31Var = new l31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            l31Var.h(R.raw.ic_ban, "Hand");
            M0 = jh6.M0(2131743335, null);
        } else {
            l31Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = jh6.M0(2131743249, null);
        }
        l31Var.b.setText(am.V2(M0));
        return e41.g(eVar, l31Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, ewb ewbVar) {
        if (LaunchActivity.F1) {
            if (frameLayout == null) {
                c0(str);
                return;
            }
            e41 t = new m41(frameLayout, ewbVar).t(W(str), null);
            t.s = false;
            t.j();
        }
    }

    public static void e0(TLRPC.TL_error tL_error) {
        if (LaunchActivity.F1) {
            if (tL_error == null || tL_error.code != 406) {
                Y().t(W(tL_error.text), null).j();
            }
        }
    }

    public static e41 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static e41 l(String str, e eVar, boolean z) {
        String M0;
        l31 l31Var = new l31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            M0 = jh6.a0(null, null, z ? 2131751371 : 2131751369, str);
        } else {
            M0 = jh6.M0(z ? 2131751372 : 2131751370, null);
        }
        l31Var.b.setText(am.V2(M0));
        l31Var.h((z || str != null) ? R.raw.e_hand_2 : R.raw.contact_check, new String[0]);
        return e41.g(eVar, l31Var, 5000);
    }

    public static e41 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, sg2 sg2Var) {
        l31 l31Var;
        int i6;
        SpannableStringBuilder V2;
        e41 g;
        byte b = 1;
        if (!djc.h(djc.t0).p() || eVar == null || i > 1 || j != djc.h(djc.t0).n || z) {
            l31Var = new l31(i3, i4, eVar != null ? eVar.getResourceProvider() : null, context);
        } else {
            l31Var = new p31(i2, eVar);
        }
        l31 l31Var2 = l31Var;
        byte b2 = 0;
        boolean z2 = sg2Var != null;
        i41 i41Var = sg2Var != null ? new i41(new boolean[]{false}, sg2Var, b) : null;
        if (i > 1) {
            i6 = 2;
            V2 = i2 <= 1 ? am.V2(jh6.G(i, "FwdMessageToManyChats", new Object[0])) : am.V2(jh6.G(i, "FwdMessagesToManyChats", new Object[0]));
            l31Var2.g(R.raw.forward, 30, 30, new String[0]);
        } else if (j == djc.h(djc.t0).n) {
            byte b3 = 15;
            if (i2 <= 1) {
                V2 = am.Q2(jh6.M0(2131750453, null), -1, 2, z ? new uc((byte) 16) : new uc(b3), null);
            } else {
                V2 = am.Q2(jh6.M0(2131750446, null), -1, 2, new uc(b3), null);
            }
            l31Var2.g(R.raw.saved_messages, 30, 30, new String[0]);
            i6 = 2;
        } else {
            i6 = 2;
            sg2 sg2Var2 = new sg2((Object) i41Var, (Object) eVar, j, (byte) 12);
            boolean y = fi3.y(j);
            int i7 = djc.t0;
            if (y) {
                TLRPC.Chat M0 = li7.s1(i7).M0(Long.valueOf(-j));
                V2 = i2 <= 1 ? eVar != null ? am.Q2(jh6.a0(null, null, 2131750457, M0.title), -1, 2, sg2Var2, null) : am.V2(jh6.a0(null, null, 2131750457, M0.title)) : eVar != null ? am.Q2(jh6.a0(null, null, 2131750450, M0.title), -1, 2, sg2Var2, null) : am.V2(jh6.a0(null, null, 2131750450, M0.title));
            } else {
                TLRPC.User X1 = li7.s1(i7).X1(Long.valueOf(j));
                if (i2 <= 1) {
                    int i8 = z2 ? 2131750451 : 2131750452;
                    V2 = eVar != null ? am.Q2(jh6.a0(null, null, i8, rjc.k(X1, true)), -1, 2, sg2Var2, null) : am.V2(jh6.a0(null, null, i8, rjc.k(X1, true)));
                } else {
                    int i9 = z2 ? 2131750444 : 2131750445;
                    V2 = eVar != null ? am.Q2(jh6.a0(null, null, i9, rjc.k(X1, true)), -1, 2, sg2Var2, null) : am.V2(jh6.a0(null, null, i9, rjc.k(X1, true)));
                }
            }
            l31Var2.g(R.raw.forward, 30, 30, new String[0]);
        }
        l31Var2.b.setText(V2);
        if (z2) {
            c41 c41Var = new c41(eVar != null ? eVar.getResourceProvider() : null, l31Var2.getContext(), true, true);
            c41Var.b = null;
            c41Var.c = i41Var;
            l31Var2.setButton(c41Var);
        }
        l31Var2.postDelayed(new f41(l31Var2, b2), 300L);
        if (frameLayout != null) {
            g = e41.f(frameLayout, l31Var2, i5);
        } else {
            if (eVar == null) {
                dc8.i();
                return null;
            }
            g = e41.g(eVar, l31Var2, i5);
        }
        if (l31Var2 instanceof p31) {
            l31Var2.b.setSingleLine(false);
            l31Var2.b.setMaxLines(i6);
            ((p31) l31Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static e41 x(Activity activity, FrameLayout frameLayout, int i, long j, int i2, int i3) {
        SpannableStringBuilder V2;
        int i4;
        SpannableStringBuilder spannableStringBuilder;
        l31 l31Var = new l31(i2, i3, null, activity);
        byte b = 1;
        if (i > 1) {
            V2 = am.V2(jh6.a0("InvLinkToChats", null, 2131748917, jh6.G(i, "Chats", new Object[0])));
            l31Var.g(R.raw.forward, 30, 30, new String[0]);
        } else {
            if (j == djc.h(djc.t0).n) {
                spannableStringBuilder = am.V2(jh6.M0(2131748915, null));
                l31Var.g(R.raw.saved_messages, 30, 30, new String[0]);
                i4 = -1;
                l31Var.b.setText(spannableStringBuilder);
                if (i4 > 0) {
                    l31Var.postDelayed(new f41(l31Var, b), i4);
                }
                return e41.f(frameLayout, l31Var, 1500);
            }
            boolean y = fi3.y(j);
            int i5 = djc.t0;
            V2 = y ? am.V2(jh6.a0("InvLinkToGroup", null, 2131748916, li7.s1(i5).M0(Long.valueOf(-j)).title)) : am.V2(jh6.a0("InvLinkToUser", null, 2131748914, rjc.k(li7.s1(i5).X1(Long.valueOf(j)), true)));
            l31Var.g(R.raw.forward, 30, 30, new String[0]);
        }
        SpannableStringBuilder spannableStringBuilder2 = V2;
        i4 = 300;
        spannableStringBuilder = spannableStringBuilder2;
        l31Var.b.setText(spannableStringBuilder);
        if (i4 > 0) {
        }
        return e41.f(frameLayout, l31Var, 1500);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static e41 z(e eVar, int i, int i2, ewb ewbVar) {
        String a0;
        boolean z;
        l31 l31Var = new l31(eVar.getParentActivity(), ewbVar);
        boolean z2 = true;
        if (i == 0) {
            a0 = jh6.a0("NotificationsMutedForHint", null, 2131747558, jh6.G(1, "Hours", new Object[0]));
        } else if (i == 1) {
            a0 = jh6.a0("NotificationsMutedForHint", null, 2131747558, jh6.G(8, "Hours", new Object[0]));
        } else if (i == 2) {
            a0 = jh6.a0("NotificationsMutedForHint", null, 2131747558, jh6.G(2, "Days", new Object[0]));
        } else {
            if (i != 3) {
                if (i == 4) {
                    a0 = jh6.M0(2131747513, null);
                    z = false;
                    z2 = false;
                } else {
                    if (i != 5) {
                        dc8.i();
                        return null;
                    }
                    a0 = jh6.a0("NotificationsMutedForHint", null, 2131747558, jh6.c0(i2));
                    z = true;
                }
                if (!z2) {
                    l31Var.h(R.raw.mute_for, new String[0]);
                } else if (z) {
                    l31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
                } else {
                    l31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
                }
                l31Var.b.setText(a0);
                return e41.g(eVar, l31Var, 1500);
            }
            a0 = jh6.M0(2131747557, null);
        }
        z = true;
        z2 = false;
        if (!z2) {
        }
        l31Var.b.setText(a0);
        return e41.g(eVar, l31Var, 1500);
    }

    public final e41 E(ewb ewbVar) {
        l31 l31Var = new l31(X(), ewbVar);
        l31Var.h(R.raw.chats_infotip, new String[0]);
        l31Var.b.setText(jh6.M0(2131745878, null));
        return b(l31Var, 1500);
    }

    public final e41 G(int i, int i2, CharSequence charSequence) {
        l31 l31Var = new l31(X(), this.c);
        l31Var.g(i, 36, 36, new String[0]);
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
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(i2);
        l31Var.b.setText(charSequence);
        return b(l31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final e41 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final e41 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        b41 b41Var = new b41(X(), this.c);
        b41Var.g(i, 36, 36, new String[0]);
        b41Var.b.setText(charSequence);
        b41Var.c.setText(charSequence2);
        return b(b41Var, charSequence2.length() + charSequence.length() < 20 ? 1500 : 2750);
    }

    public final e41 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        ewb ewbVar = this.c;
        l31 l31Var = new l31(X, ewbVar);
        if (i != 0) {
            l31Var.g(i, 36, 36, new String[0]);
        } else {
            l31Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) l31Var.b.getLayoutParams()).leftMargin = am.M(16.0f);
        }
        l31Var.b.setTextSize(1, 14.0f);
        l31Var.b.setTextDirection(5);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(3);
        l31Var.b.setText(charSequence);
        c41 c41Var = new c41(ewbVar, X(), true, z);
        c41Var.e(str);
        c41Var.b = runnable;
        l31Var.setButton(c41Var);
        return b(l31Var, i2);
    }

    public final e41 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        return J(i, charSequence, str, charSequence.length() < 20 ? 1500 : 2750, false, runnable);
    }

    public final e41 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        ewb ewbVar = this.c;
        b41 b41Var = new b41(X, ewbVar);
        b41Var.g(i, 36, 36, new String[0]);
        b41Var.b.setText(str);
        b41Var.c.setText(charSequence);
        c41 c41Var = new c41(ewbVar, X(), true);
        c41Var.e(str2);
        c41Var.b = runnable;
        b41Var.setButton(c41Var);
        return b(b41Var, 5000);
    }

    public final e41 M(Drawable drawable, CharSequence charSequence) {
        l31 l31Var = new l31(X(), this.c);
        ca9 ca9Var = l31Var.a;
        ca9Var.setImageDrawable(drawable);
        if (drawable instanceof mb8) {
            ((mb8) drawable).e(ca9Var);
        }
        l31Var.b.setText(charSequence);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(2);
        return b(l31Var, 2750);
    }

    public final e41 N(String str, String str2) {
        b41 b41Var = new b41(X(), this.c);
        b41Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) b41Var.d.getLayoutParams()).setMarginStart(am.M(10.0f));
        b41Var.b.setText(str);
        b41Var.c.setText(str2);
        return b(b41Var, 5000);
    }

    public final e41 O(TLRPC.Document document, String str, String str2) {
        if (document == null) {
            return new b31();
        }
        a41 a41Var = new a41(X(), this.c);
        TLRPC.PhotoSize x = gf4.x(document.thumbs, am.M(28.0f), true, null, false);
        vs5 c = vs5.c(gf4.x(document.thumbs, am.M(28.0f), true, x, true), document);
        vs5 c2 = vs5.c(x, document);
        lf0 lf0Var = a41Var.a;
        lf0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        lf0Var.getImageReceiver().q0(am.M(5.0f));
        TextView textView = a41Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(am.o());
        TextView textView2 = a41Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        return b(a41Var, str2.length() < 20 ? 1500 : 2750);
    }

    public final e41 P(int i, CharSequence charSequence) {
        l31 l31Var = new l31(X(), this.c);
        l31Var.g(i, 36, 36, new String[0]);
        l31Var.b.setText(charSequence);
        l31Var.b.setSingleLine(false);
        l31Var.b.setTextSize(1, 14.0f);
        l31Var.b.setMaxLines(4);
        return b(l31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final e41 Q(int i, int i2, CharSequence charSequence) {
        l31 l31Var = new l31(X(), this.c);
        l31Var.g(i, i2, i2, new String[0]);
        l31Var.b.setText(charSequence);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(2);
        return b(l31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final e41 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        if (document == null) {
            return new b31();
        }
        a41 a41Var = new a41(X(), this.c);
        TLRPC.PhotoSize x = gf4.x(document.thumbs, am.M(28.0f), true, null, false);
        vs5 c = vs5.c(gf4.x(document.thumbs, am.M(28.0f), true, x, true), document);
        vs5 c2 = vs5.c(x, document);
        lf0 lf0Var = a41Var.a;
        lf0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        lf0Var.getImageReceiver().q0(am.M(5.0f));
        TextView textView = a41Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        a41Var.c.setVisibility(8);
        return b(a41Var, spannableStringBuilder.length() < 20 ? 1500 : 2750);
    }

    public final e41 T(String str) {
        l31 l31Var = new l31(X(), null);
        l31Var.h(R.raw.contact_check, new String[0]);
        l31Var.b.setText(str);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(2);
        return b(l31Var, 1500);
    }

    public final e41 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        ewb ewbVar = this.c;
        l31 l31Var = new l31(X, ewbVar);
        l31Var.b.setText(str);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(2);
        l31Var.setTimer();
        c41 c41Var = new c41(ewbVar, X(), true, z);
        c41Var.e(jh6.M0(2131743459, null));
        c41Var.b = runnable;
        c41Var.c = runnable2;
        l31Var.setButton(c41Var);
        return b(l31Var, 5000);
    }

    public final e41 V(List list, CharSequence charSequence, CharSequence charSequence2, w27 w27Var) {
        float f;
        int i;
        Context X = X();
        boolean z = charSequence2 != null;
        ewb ewbVar = this.c;
        d41 d41Var = new d41(ewbVar, X, z);
        rd0 rd0Var = d41Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    rd0Var.setCount(i4);
                    rd0Var.b(i, djc.t0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                rd0Var.setTranslationX(am.M(4.0f));
                rd0Var.setScaleX(1.2f);
                rd0Var.setScaleY(1.2f);
            } else {
                rd0Var.setScaleX(1.0f);
                rd0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        rd0Var.a(false);
        hc6 hc6Var = d41Var.b;
        if (charSequence2 != null) {
            hc6Var.setSingleLine(true);
            hc6Var.setMaxLines(1);
            hc6Var.setText(charSequence);
            hc6 hc6Var2 = d41Var.c;
            hc6Var2.setText(charSequence2);
            hc6Var2.setSingleLine(false);
            hc6Var2.setMaxLines(3);
            LinearLayout linearLayout = d41Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = am.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += am.M(f);
                }
                if (jh6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            hc6Var.setSingleLine(false);
            hc6Var.setMaxLines(4);
            hc6Var.setText(charSequence);
            if (hc6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = am.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    hc6Var.setTranslationY(-am.M(1.0f));
                    M2 += am.M(f);
                }
                if (jh6.a0) {
                    ((ViewGroup.MarginLayoutParams) hc6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) hc6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (w27Var != null) {
            c41 c41Var = new c41(ewbVar, X(), true);
            c41Var.e(jh6.M0(2131743459, null));
            c41Var.b = (Runnable) w27Var.b;
            c41Var.c = (Runnable) w27Var.c;
            d41Var.setButton(c41Var);
        }
        return b(d41Var, 5000);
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

    public final e41 Z(TLRPC.TL_error tL_error) {
        return !LaunchActivity.F1 ? new b31() : tL_error == null ? t(jh6.a0(null, null, 2131743453, new Object[0]), null) : t(W(tL_error.text), null);
    }

    public final e41 b(i31 i31Var, int i) {
        e eVar = this.a;
        return eVar != null ? e41.g(eVar, i31Var, i) : e41.f(this.b, i31Var, i);
    }

    public final e41 c(CharSequence charSequence) {
        if (X() == null) {
            return new b31();
        }
        l31 l31Var = new l31(X(), this.c);
        l31Var.h(R.raw.ic_admin, "Shield");
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(3);
        l31Var.b.setText(charSequence);
        return b(l31Var, 2750);
    }

    public final e41 e(boolean z) {
        String M0;
        l31 l31Var = new l31(X(), this.c);
        if (z) {
            l31Var.h(R.raw.ic_ban, "Hand");
            M0 = jh6.M0(2131743335, null);
        } else {
            l31Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = jh6.M0(2131743249, null);
        }
        l31Var.b.setText(am.V2(M0));
        return b(l31Var, 1500);
    }

    public final e41 f(int i, Runnable runnable) {
        l31 l31Var = new l31(X(), null);
        l31Var.h(R.raw.caption_limit, new String[0]);
        String G = jh6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(am.V2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new pl(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        l31Var.b.setText(valueOf);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(3);
        return b(l31Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (LaunchActivity.F1) {
            if (TextUtils.isEmpty(str)) {
                e41 t = t(jh6.a0(null, null, 2131743453, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else {
                e41 t2 = t(W(str), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final e41 g(String str, ArrayList arrayList) {
        rd0 rd0Var;
        d41 d41Var = new d41(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            rd0Var = d41Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                rd0Var.setCount(i3);
                rd0Var.b(i2, djc.t0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            rd0Var.setTranslationX(am.M(4.0f));
            rd0Var.setScaleX(1.2f);
            rd0Var.setScaleY(1.2f);
        } else {
            rd0Var.setScaleX(1.0f);
            rd0Var.setScaleY(1.0f);
        }
        rd0Var.a(false);
        hc6 hc6Var = d41Var.b;
        hc6Var.setSingleLine(false);
        hc6Var.setMaxLines(2);
        hc6Var.setText(str);
        if (hc6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = am.M(74 - ((3 - i2) * 12));
            if (jh6.a0) {
                ((ViewGroup.MarginLayoutParams) hc6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) hc6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (jh6.a0) {
            rd0Var.setTranslationX(am.M(32 - ((i2 - 1) * 12)));
        }
        return b(d41Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.F1) {
            if (tL_error == null) {
                e41 t = t(jh6.a0(null, null, 2131743453, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                e41 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final e41 h(TLRPC.Document document, final int i, final xkc xkcVar) {
        sg6 sg6Var;
        TLRPC.InputStickerSet inputStickerSet;
        TLRPC.StickerSet stickerSet;
        CharSequence V2;
        final TLRPC.InputStickerSet j1 = ca7.j1(document);
        if (j1 == null) {
            return null;
        }
        final byte b = 1;
        TLRPC.TL_messages_stickerSet n0 = rx6.d0(djc.t0).n0(j1, true);
        final byte b2 = 0;
        if (n0 != null && (stickerSet = n0.set) != null) {
            if (i == 1) {
                V2 = am.V2(jh6.a0("TopicContainsEmojiPackSingle", null, 2131743598, stickerSet.title));
            } else {
                String str = stickerSet.title;
                V2 = i == 2 ? am.V2(jh6.a0("StoryContainsEmojiPackSingle", null, 2131744272, str)) : am.V2(jh6.a0("MessageContainsEmojiPackSingle", null, 2131748323, str));
            }
            return r(document, V2, jh6.M0(2131743134, null), new Runnable() { // from class: g41
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    TLRPC.InputStickerSet inputStickerSet2 = j1;
                    xkc xkcVar2 = xkcVar;
                    switch (b3) {
                        case 0:
                            xkcVar2.a(inputStickerSet2);
                            break;
                        default:
                            xkcVar2.a(inputStickerSet2);
                            break;
                    }
                }
            });
        }
        SpannableStringBuilder spannableStringBuilder = i == 1 ? new SpannableStringBuilder(am.V2(jh6.a0("TopicContainsEmojiPackSingle", null, 2131743598, "<{LOADING}>"))) : i == 2 ? new SpannableStringBuilder(am.V2(jh6.a0("StoryContainsEmojiPackSingle", null, 2131744272, "<{LOADING}>"))) : new SpannableStringBuilder(am.V2(jh6.a0("MessageContainsEmojiPackSingle", null, 2131748323, "<{LOADING}>")));
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        ewb ewbVar = this.c;
        if (indexOf >= 0) {
            sg6Var = new sg6(null, am.M(100.0f), am.M(2.0f), ewbVar);
            spannableStringBuilder.setSpan(sg6Var, indexOf, indexOf + 11, 33);
            int i2 = jwb.wj;
            sg6Var.a(vo2.o(jwb.w0(i2, ewbVar), 32), vo2.o(jwb.w0(i2, ewbVar), 72));
        } else {
            sg6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = jh6.M0(2131743134, null);
        Runnable runnable = new Runnable() { // from class: g41
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TLRPC.InputStickerSet inputStickerSet2 = j1;
                xkc xkcVar2 = xkcVar;
                switch (b3) {
                    case 0:
                        xkcVar2.a(inputStickerSet2);
                        break;
                    default:
                        xkcVar2.a(inputStickerSet2);
                        break;
                }
            }
        };
        Context X = X();
        j31 j31Var = new j31(X, ewbVar);
        hc6 hc6Var = new hc6(X, null);
        j31Var.d = hc6Var;
        hc6Var.setDisablePaddingsOffset(true);
        hc6Var.setSingleLine();
        hc6Var.setTypeface(Typeface.SANS_SERIF);
        hc6Var.setTextSize(1, 15.0f);
        hc6Var.setEllipsize(TextUtils.TruncateAt.END);
        hc6Var.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        j31Var.b.setVisibility(8);
        j31Var.addView(hc6Var, b1f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = jwb.wj;
        j31Var.setTextColor(j31Var.getThemedColor(i3));
        if (ca7.C4(document)) {
            inputStickerSet = j1;
            hxb.s(j31Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            inputStickerSet = j1;
        }
        j31Var.i(document, new String[0]);
        j31Var.b.setTextSize(1, 14.0f);
        j31Var.b.setSingleLine(false);
        j31Var.b.setMaxLines(3);
        hc6Var.setText(spannableStringBuilder);
        hc6Var.setTextSize(1, 14.0f);
        hc6Var.setSingleLine(false);
        hc6Var.setMaxLines(3);
        c41 c41Var = new c41(ewbVar, X(), true);
        c41Var.e(M0);
        c41Var.b = runnable;
        j31Var.setButton(c41Var);
        final e41 b3 = b(j31Var, 2750);
        if (sg6Var != null) {
            i31 i31Var = b3.e;
            if (i31Var instanceof j31) {
                sg6Var.b = ((j31) i31Var).d;
            }
        }
        rx6.d0(djc.t0).m0(inputStickerSet, null, false, false, new xkc() { // from class: h41
            @Override // xkc
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                byte b4 = 0;
                if (tL_messages_stickerSet == null || (stickerSet2 = tL_messages_stickerSet.set) == null) {
                    M02 = jh6.M0(2131754428, null);
                } else {
                    String str2 = stickerSet2.title;
                    byte b5 = i;
                    M02 = b5 == 1 ? am.V2(jh6.a0("TopicContainsEmojiPackSingle", null, 2131743598, str2)) : b5 == 2 ? am.V2(jh6.a0("StoryContainsEmojiPackSingle", null, 2131744272, str2)) : am.V2(jh6.a0("MessageContainsEmojiPackSingle", null, 2131748323, str2));
                }
                am.g3(new i41(b3, M02, b4), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b3;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        if (djc.h(djc.t0).p() && (eVar = this.a) != null) {
            p31 p31Var = new p31(i, eVar);
            if (j == djc.h(djc.t0).n) {
                byte b = 15;
                SpannableStringBuilder Q2 = i <= 1 ? am.Q2(jh6.M0(2131750453, null), -1, 2, new uc(b), null) : am.Q2(jh6.M0(2131750446, null), -1, 2, new uc(b), null);
                p31Var.g(R.raw.saved_messages, 36, 36, new String[0]);
                p31Var.b.setText(Q2);
                p31Var.b.setSingleLine(false);
                p31Var.b.setMaxLines(2);
                e41 b2 = b(p31Var, 3500);
                p31Var.setBulletin(b2);
                b2.s = false;
                b2.k(true);
                return true;
            }
        }
        return false;
    }

    public final e41 i(String str) {
        if (!am.F3()) {
            return new b31();
        }
        l31 l31Var = new l31(X(), null);
        l31Var.g(R.raw.copy, 36, 36, "NULL ROTATION", "Back", "Front");
        l31Var.b.setText(str);
        return b(l31Var, 1500);
    }

    public final e41 k(boolean z) {
        if (!am.F3()) {
            return new b31();
        }
        ewb ewbVar = this.c;
        if (!z) {
            l31 l31Var = new l31(X(), ewbVar);
            l31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
            l31Var.b.setText(jh6.M0(2131748648, null));
            return b(l31Var, 1500);
        }
        b41 b41Var = new b41(X(), ewbVar);
        b41Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
        b41Var.b.setText(jh6.M0(2131748648, null));
        b41Var.c.setText(jh6.M0(2131748646, null));
        return b(b41Var, 2750);
    }

    public final e41 m(l41 l41Var, int i, int i2, int i3, ewb ewbVar) {
        l31 l31Var = (i2 == 0 || i3 == 0) ? new l31(X(), ewbVar) : new l31(i2, i3, ewbVar, X());
        k41 k41Var = l41Var.d;
        l31Var.h(k41Var.a, k41Var.b);
        TextView textView = l31Var.b;
        boolean z = l41Var.c;
        String str = l41Var.a;
        textView.setText(am.Q2(z ? jh6.G(i, str, new Object[0]) : jh6.M0(l41Var.b, str), -1, 0, new uc((byte) 14), null));
        byte b = l41Var.d.c;
        if (b != 0) {
            l31Var.setIconPaddingBottom(b);
        }
        return b(l31Var, 1500);
    }

    public final e41 n(l41 l41Var, int i, ewb ewbVar) {
        return m(l41Var, i, 0, 0, ewbVar);
    }

    public final e41 o(l41 l41Var, ewb ewbVar) {
        return m(l41Var, 1, 0, 0, ewbVar);
    }

    public final e41 p(long j, String str, String str2) {
        Context X = X();
        ewb ewbVar = this.c;
        z31 z31Var = new z31(X, ewbVar);
        pm pmVar = new pm(1, djc.t0, j);
        lf0 lf0Var = z31Var.a;
        lf0Var.setAnimatedEmojiDrawable(pmVar);
        lf0Var.setEmojiColorFilter(new PorterDuffColorFilter(jwb.w0(jwb.G6, ewbVar), PorterDuff.Mode.SRC_IN));
        z31Var.b.setText(str);
        z31Var.c.setText(str2);
        return b(z31Var, 2750);
    }

    public final e41 q(TLRPC.Document document, CharSequence charSequence) {
        l31 l31Var = new l31(X(), this.c);
        if (ca7.C4(document)) {
            hxb.s(l31Var.a, jwb.wj, null, PorterDuff.Mode.SRC_IN);
        }
        l31Var.i(document, new String[0]);
        l31Var.b.setText(charSequence);
        l31Var.b.setTextSize(1, 14.0f);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(3);
        return b(l31Var, 2750);
    }

    public final e41 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        ewb ewbVar = this.c;
        l31 l31Var = new l31(X, ewbVar);
        boolean C4 = ca7.C4(document);
        ca9 ca9Var = l31Var.a;
        if (C4) {
            hxb.s(ca9Var, jwb.wj, null, PorterDuff.Mode.SRC_IN);
        }
        l31Var.i(document, new String[0]);
        if (ca9Var.getImageReceiver() != null) {
            ca9Var.getImageReceiver().q0(am.M(4.0f));
        }
        l31Var.b.setText(charSequence);
        l31Var.b.setTextSize(1, 14.0f);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(3);
        c41 c41Var = new c41(ewbVar, X(), true);
        c41Var.e(str);
        c41Var.b = runnable;
        l31Var.setButton(c41Var);
        return b(l31Var, 2750);
    }

    public final e41 s(TLRPC.Document document, String str, CharSequence charSequence) {
        b41 b41Var = new b41(X(), this.c);
        boolean C4 = ca7.C4(document);
        ca9 ca9Var = b41Var.a;
        if (C4) {
            hxb.s(ca9Var, jwb.wj, null, PorterDuff.Mode.SRC_IN);
        }
        ca9Var.setAutoRepeat(true);
        ca9Var.g(36, 36, document);
        b41Var.b.setText(str);
        b41Var.c.setText(charSequence);
        return b(b41Var, charSequence.length() + str.length() < 20 ? 1500 : 2750);
    }

    public final e41 t(CharSequence charSequence, ewb ewbVar) {
        l31 l31Var = new l31(X(), ewbVar);
        l31Var.h(R.raw.chats_infotip, new String[0]);
        l31Var.b.setText(charSequence);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(2);
        return b(l31Var, 1500);
    }

    public final e41 u(String str, String str2, ewb ewbVar) {
        b41 b41Var = new b41(X(), ewbVar);
        b41Var.g(R.raw.chats_infotip, 32, 32, new String[0]);
        b41Var.b.setText(str);
        b41Var.c.setText(str2);
        return b(b41Var, 1500);
    }

    public final e41 w(int i, CharSequence charSequence) {
        Context X = X();
        ewb ewbVar = this.c;
        l31 l31Var = new l31(X, ewbVar);
        l31Var.setBackground(jwb.w0(jwb.uj, ewbVar), 12);
        l31Var.a.setImageResource(i);
        l31Var.b.setText(charSequence);
        l31Var.b.setSingleLine(false);
        l31Var.b.setLines(2);
        l31Var.b.setMaxLines(4);
        TextView textView = l31Var.b;
        textView.setMaxWidth(xl5.a(textView.getText(), l31Var.b.getPaint()));
        l31Var.b.setLineSpacing(am.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) l31Var.b.getLayoutParams()).rightMargin = am.M(12.0f);
        l31Var.setWrapWidth();
        return b(l31Var, 5000);
    }

    public final e41 y(int i, TLRPC.Document document, zt ztVar) {
        Context X = X();
        ewb ewbVar = this.c;
        l31 l31Var = new l31(X, ewbVar);
        l31Var.g(R.raw.tag_icon_3, 36, 36, new String[0]);
        l31Var.removeView(l31Var.b);
        zm zmVar = new zm(l31Var.getContext());
        l31Var.b = zmVar;
        zmVar.setTypeface(Typeface.SANS_SERIF);
        l31Var.b.setTextSize(1, 15.0f);
        l31Var.b.setEllipsize(TextUtils.TruncateAt.END);
        l31Var.b.setPadding(0, 0, 0, am.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(am.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new an(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        l31Var.b.setText(new SpannableStringBuilder(i > 1 ? jh6.G(i, "SavedTagMessagesTagged", new Object[0]) : jh6.M0(2131745534, null)).append((CharSequence) " ").append((CharSequence) spannableString));
        if (ztVar != null) {
            c41 c41Var = new c41(ewbVar, X(), true);
            c41Var.e(jh6.M0(2131743134, null));
            c41Var.b = ztVar;
            l31Var.setButton(c41Var);
        }
        l31Var.setTextColor(jwb.w0(jwb.wj, ewbVar));
        l31Var.addView(l31Var.b, b1f.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(l31Var, 2750);
    }

    public m41(FrameLayout frameLayout, ewb ewbVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = ewbVar;
    }
}
