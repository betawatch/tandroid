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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class u41 {
    public final e a;
    public final FrameLayout b;
    public final wie c;

    public u41(e eVar) {
        if (eVar == null || eVar.getLastStoryViewer() == null || !eVar.getLastStoryViewer().w()) {
            this.a = eVar;
            this.b = null;
            this.c = eVar != null ? eVar.getResourceProvider() : null;
        } else {
            this.a = null;
            bf8 currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.G0 : null;
            this.c = eVar.getLastStoryViewer().H;
        }
    }

    public static n41 A(e eVar, boolean z, wie wieVar) {
        return z(eVar, z ? 3 : 4, 0, wieVar);
    }

    public static n41 B(e eVar, boolean z, qv6 qv6Var, qn1 qn1Var, wie wieVar) {
        String str;
        int i;
        int i2;
        u31 u31Var = new u31(eVar.getParentActivity(), wieVar);
        u31Var.g(z ? R.raw.ic_pin : R.raw.ic_unpin, 28, 28, "Pin", "Line");
        TextView textView = u31Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i = 2131748183;
        } else {
            str = "MessageUnpinnedHint";
            i = 2131748100;
        }
        textView.setText(ki6.M0(i, str));
        if (z) {
            i2 = 1500;
        } else {
            l41 l41Var = new l41(wieVar, eVar.getParentActivity(), true);
            l41Var.b = qv6Var;
            l41Var.c = qn1Var;
            u31Var.setButton(l41Var);
            i2 = 5000;
        }
        return n41.g(eVar, u31Var, i2);
    }

    public static n41 C(String str, e eVar) {
        u31 u31Var = new u31(eVar.getParentActivity(), eVar.getResourceProvider());
        u31Var.h(R.raw.ic_admin, "Shield");
        g59.q("UserSetAsAdminHint", null, 2131743129, new Object[]{str}, u31Var.b);
        return n41.g(eVar, u31Var, 1500);
    }

    public static n41 D(e eVar, qzc qzcVar, String str) {
        u31 u31Var = new u31(eVar.getParentActivity(), eVar.getResourceProvider());
        u31Var.h(R.raw.ic_ban, "Hand");
        g59.q("UserRemovedFromChatHint", null, 2131743180, new Object[]{qzcVar.deleted ? ki6.a0("HiddenName", null, 2131748970, new Object[0]) : qzcVar.first_name, str}, u31Var.b);
        return n41.g(eVar, u31Var, 1500);
    }

    public static n41 F(FrameLayout frameLayout, boolean z) {
        return new u41(frameLayout, null).m(z ? t41.h : t41.e, 1, -115203550, -1, null);
    }

    public static n41 S(int i, wie wieVar, e eVar) {
        String M0;
        u31 u31Var = new u31(eVar.getParentActivity(), wieVar);
        boolean z = true;
        if (i == 0) {
            M0 = ki6.M0(2131744801, null);
        } else {
            if (i != 1) {
                q78.d();
                return null;
            }
            M0 = ki6.M0(2131744803, null);
            z = false;
        }
        if (z) {
            u31Var.h(R.raw.sound_on, new String[0]);
        } else {
            u31Var.h(R.raw.sound_off, new String[0]);
        }
        u31Var.b.setText(M0);
        return n41.g(eVar, u31Var, 1500);
    }

    public static String W(String str) {
        return "STARGIFT_ALREADY_TRANSFERRED".equals(str) ? ki6.M0(2131749615, null) : ("COLLECTIBLE_INVALID".equals(str) || "COLLECTIBLE_NOT_FOUND".equals(str)) ? ki6.M0(2131750437, null) : ki6.a0(null, null, 2131743327, str);
    }

    public static u41 Y() {
        e T = LaunchActivity.T();
        if (T == null) {
            return new u41(h31.a(a.b), null);
        }
        Dialog dialog = T.visibleDialog;
        return dialog instanceof dz0 ? new u41(((dz0) dialog).c, T.getResourceProvider()) : dialog instanceof xz ? new u41(((xz) dialog).b, T.getResourceProvider()) : b0(T);
    }

    public static boolean a(e eVar) {
        return (eVar == null || eVar.getParentActivity() == null || eVar.getLayoutContainer() == null) ? false : true;
    }

    public static u41 a0(FrameLayout frameLayout, wie wieVar) {
        return new u41(frameLayout, wieVar);
    }

    public static u41 b0(e eVar) {
        return eVar == null ? Y() : new u41(eVar);
    }

    public static void c0(String str) {
        if (LaunchActivity.K1) {
            Y().t(W(str), null).j();
        }
    }

    public static n41 d(e eVar, boolean z) {
        String M0;
        u31 u31Var = new u31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            u31Var.h(R.raw.ic_ban, "Hand");
            M0 = ki6.M0(2131743210, null);
        } else {
            u31Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = ki6.M0(2131743124, null);
        }
        u31Var.b.setText(nm.X2(M0));
        return n41.g(eVar, u31Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, wie wieVar) {
        if (LaunchActivity.K1) {
            if (frameLayout == null) {
                c0(str);
                return;
            }
            n41 t = new u41(frameLayout, wieVar).t(W(str), null);
            t.s = false;
            t.j();
        }
    }

    public static void e0(TLRPC.TL_error tL_error) {
        if (LaunchActivity.K1) {
            if (tL_error == null || tL_error.code != 406) {
                Y().t(W(tL_error.text), null).j();
            }
        }
    }

    public static n41 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static n41 l(String str, e eVar, boolean z) {
        String M0;
        u31 u31Var = new u31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            M0 = ki6.a0(null, null, z ? 2131751335 : 2131751333, str);
        } else {
            M0 = ki6.M0(z ? 2131751336 : 2131751334, null);
        }
        u31Var.b.setText(nm.X2(M0));
        u31Var.h((z || str != null) ? R.raw.e_hand_2 : R.raw.contact_check, new String[0]);
        return n41.g(eVar, u31Var, 5000);
    }

    public static n41 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, ng2 ng2Var) {
        u31 u31Var;
        int i6;
        SpannableStringBuilder X2;
        n41 g;
        if (!b6f.h(b6f.w0).p() || eVar == null || i > 1 || j != b6f.h(b6f.w0).n || z) {
            u31Var = new u31(i3, i4, eVar != null ? eVar.getResourceProvider() : null, context);
        } else {
            u31Var = new y31(i2, eVar);
        }
        u31 u31Var2 = u31Var;
        byte b = 0;
        boolean z2 = ng2Var != null;
        z11 z11Var = ng2Var != null ? new z11(new boolean[]{false}, ng2Var, (byte) 3) : null;
        if (i > 1) {
            i6 = 2;
            X2 = i2 <= 1 ? nm.X2(ki6.G(i, "FwdMessageToManyChats", new Object[0])) : nm.X2(ki6.G(i, "FwdMessagesToManyChats", new Object[0]));
            u31Var2.g(R.raw.forward, 30, 30, new String[0]);
        } else if (j == b6f.h(b6f.w0).n) {
            byte b2 = 15;
            if (i2 <= 1) {
                X2 = nm.S2(ki6.M0(2131750378, null), -1, 2, z ? new sd((byte) 16) : new sd(b2), null);
            } else {
                X2 = nm.S2(ki6.M0(2131750371, null), -1, 2, new sd(b2), null);
            }
            u31Var2.g(R.raw.saved_messages, 30, 30, new String[0]);
            i6 = 2;
        } else {
            i6 = 2;
            ng2 ng2Var2 = new ng2((Object) z11Var, (Object) eVar, j, (byte) 12);
            boolean y = fj3.y(j);
            int i7 = b6f.w0;
            if (y) {
                tub O0 = gj7.w1(i7).O0(Long.valueOf(-j));
                X2 = i2 <= 1 ? eVar != null ? nm.S2(ki6.a0(null, null, 2131750382, O0.title), -1, 2, ng2Var2, null) : nm.X2(ki6.a0(null, null, 2131750382, O0.title)) : eVar != null ? nm.S2(ki6.a0(null, null, 2131750375, O0.title), -1, 2, ng2Var2, null) : nm.X2(ki6.a0(null, null, 2131750375, O0.title));
            } else {
                qzc b22 = gj7.w1(i7).b2(Long.valueOf(j));
                if (i2 <= 1) {
                    int i8 = z2 ? 2131750376 : 2131750377;
                    X2 = eVar != null ? nm.S2(ki6.a0(null, null, i8, n6f.k(b22, true)), -1, 2, ng2Var2, null) : nm.X2(ki6.a0(null, null, i8, n6f.k(b22, true)));
                } else {
                    int i9 = z2 ? 2131750369 : 2131750370;
                    X2 = eVar != null ? nm.S2(ki6.a0(null, null, i9, n6f.k(b22, true)), -1, 2, ng2Var2, null) : nm.X2(ki6.a0(null, null, i9, n6f.k(b22, true)));
                }
            }
            u31Var2.g(R.raw.forward, 30, 30, new String[0]);
        }
        u31Var2.b.setText(X2);
        if (z2) {
            l41 l41Var = new l41(eVar != null ? eVar.getResourceProvider() : null, u31Var2.getContext(), true, true);
            l41Var.b = null;
            l41Var.c = z11Var;
            u31Var2.setButton(l41Var);
        }
        u31Var2.postDelayed(new o41(u31Var2, b), 300L);
        if (frameLayout != null) {
            g = n41.f(frameLayout, u31Var2, i5);
        } else {
            if (eVar == null) {
                q78.d();
                return null;
            }
            g = n41.g(eVar, u31Var2, i5);
        }
        if (u31Var2 instanceof y31) {
            u31Var2.b.setSingleLine(false);
            u31Var2.b.setMaxLines(i6);
            ((y31) u31Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static n41 x(Activity activity, FrameLayout frameLayout, int i, long j, int i2, int i3) {
        SpannableStringBuilder X2;
        int i4;
        SpannableStringBuilder spannableStringBuilder;
        u31 u31Var = new u31(i2, i3, null, activity);
        byte b = 1;
        if (i > 1) {
            X2 = nm.X2(ki6.a0("InvLinkToChats", null, 2131748829, ki6.G(i, "Chats", new Object[0])));
            u31Var.g(R.raw.forward, 30, 30, new String[0]);
        } else {
            if (j == b6f.h(b6f.w0).n) {
                spannableStringBuilder = nm.X2(ki6.M0(2131748827, null));
                u31Var.g(R.raw.saved_messages, 30, 30, new String[0]);
                i4 = -1;
                u31Var.b.setText(spannableStringBuilder);
                if (i4 > 0) {
                    u31Var.postDelayed(new o41(u31Var, b), i4);
                }
                return n41.f(frameLayout, u31Var, 1500);
            }
            boolean y = fj3.y(j);
            int i5 = b6f.w0;
            X2 = y ? nm.X2(ki6.a0("InvLinkToGroup", null, 2131748828, gj7.w1(i5).O0(Long.valueOf(-j)).title)) : nm.X2(ki6.a0("InvLinkToUser", null, 2131748826, n6f.k(gj7.w1(i5).b2(Long.valueOf(j)), true)));
            u31Var.g(R.raw.forward, 30, 30, new String[0]);
        }
        SpannableStringBuilder spannableStringBuilder2 = X2;
        i4 = 300;
        spannableStringBuilder = spannableStringBuilder2;
        u31Var.b.setText(spannableStringBuilder);
        if (i4 > 0) {
        }
        return n41.f(frameLayout, u31Var, 1500);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static n41 z(e eVar, int i, int i2, wie wieVar) {
        String a0;
        boolean z;
        u31 u31Var = new u31(eVar.getParentActivity(), wieVar);
        boolean z2 = true;
        if (i == 0) {
            a0 = ki6.a0("NotificationsMutedForHint", null, 2131747465, ki6.G(1, "Hours", new Object[0]));
        } else if (i == 1) {
            a0 = ki6.a0("NotificationsMutedForHint", null, 2131747465, ki6.G(8, "Hours", new Object[0]));
        } else if (i == 2) {
            a0 = ki6.a0("NotificationsMutedForHint", null, 2131747465, ki6.G(2, "Days", new Object[0]));
        } else {
            if (i != 3) {
                if (i == 4) {
                    a0 = ki6.M0(2131747420, null);
                    z = false;
                    z2 = false;
                } else {
                    if (i != 5) {
                        q78.d();
                        return null;
                    }
                    a0 = ki6.a0("NotificationsMutedForHint", null, 2131747465, ki6.c0(i2));
                    z = true;
                }
                if (!z2) {
                    u31Var.h(R.raw.mute_for, new String[0]);
                } else if (z) {
                    u31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
                } else {
                    u31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
                }
                u31Var.b.setText(a0);
                return n41.g(eVar, u31Var, 1500);
            }
            a0 = ki6.M0(2131747464, null);
        }
        z = true;
        z2 = false;
        if (!z2) {
        }
        u31Var.b.setText(a0);
        return n41.g(eVar, u31Var, 1500);
    }

    public final n41 E(wie wieVar) {
        u31 u31Var = new u31(X(), wieVar);
        u31Var.h(R.raw.chats_infotip, new String[0]);
        u31Var.b.setText(ki6.M0(2131745784, null));
        return b(u31Var, 1500);
    }

    public final n41 G(int i, int i2, CharSequence charSequence) {
        u31 u31Var = new u31(X(), this.c);
        u31Var.g(i, 36, 36, new String[0]);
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
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(i2);
        u31Var.b.setText(charSequence);
        return b(u31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final n41 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final n41 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        k41 k41Var = new k41(X(), this.c);
        k41Var.g(i, 36, 36, new String[0]);
        k41Var.b.setText(charSequence);
        k41Var.c.setText(charSequence2);
        return b(k41Var, charSequence2.length() + charSequence.length() < 20 ? 1500 : 2750);
    }

    public final n41 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        wie wieVar = this.c;
        u31 u31Var = new u31(X, wieVar);
        if (i != 0) {
            u31Var.g(i, 36, 36, new String[0]);
        } else {
            u31Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) u31Var.b.getLayoutParams()).leftMargin = nm.M(16.0f);
        }
        u31Var.b.setTextSize(1, 14.0f);
        u31Var.b.setTextDirection(5);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(3);
        u31Var.b.setText(charSequence);
        l41 l41Var = new l41(wieVar, X(), true, z);
        l41Var.e(str);
        l41Var.b = runnable;
        u31Var.setButton(l41Var);
        return b(u31Var, i2);
    }

    public final n41 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        return J(i, charSequence, str, charSequence.length() < 20 ? 1500 : 2750, false, runnable);
    }

    public final n41 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        wie wieVar = this.c;
        k41 k41Var = new k41(X, wieVar);
        k41Var.g(i, 36, 36, new String[0]);
        k41Var.b.setText(str);
        k41Var.c.setText(charSequence);
        l41 l41Var = new l41(wieVar, X(), true);
        l41Var.e(str2);
        l41Var.b = runnable;
        k41Var.setButton(l41Var);
        return b(k41Var, 5000);
    }

    public final n41 M(Drawable drawable, CharSequence charSequence) {
        u31 u31Var = new u31(X(), this.c);
        sa9 sa9Var = u31Var.a;
        sa9Var.setImageDrawable(drawable);
        if (drawable instanceof nc8) {
            ((nc8) drawable).e(sa9Var);
        }
        u31Var.b.setText(charSequence);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(2);
        return b(u31Var, 2750);
    }

    public final n41 N(String str, String str2) {
        k41 k41Var = new k41(X(), this.c);
        k41Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) k41Var.d.getLayoutParams()).setMarginStart(nm.M(10.0f));
        k41Var.b.setText(str);
        k41Var.c.setText(str2);
        return b(k41Var, 5000);
    }

    public final n41 O(TLRPC.Document document, String str, String str2) {
        if (document == null) {
            return new l31();
        }
        j41 j41Var = new j41(X(), this.c);
        TLRPC.PhotoSize y = og4.y(document.thumbs, nm.M(28.0f), true, null, false);
        yt5 c = yt5.c(og4.y(document.thumbs, nm.M(28.0f), true, y, true), document);
        yt5 c2 = yt5.c(y, document);
        cg0 cg0Var = j41Var.a;
        cg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        cg0Var.getImageReceiver().o0(nm.M(5.0f));
        TextView textView = j41Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(nm.o());
        TextView textView2 = j41Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        return b(j41Var, str2.length() < 20 ? 1500 : 2750);
    }

    public final n41 P(int i, CharSequence charSequence) {
        u31 u31Var = new u31(X(), this.c);
        u31Var.g(i, 36, 36, new String[0]);
        u31Var.b.setText(charSequence);
        u31Var.b.setSingleLine(false);
        u31Var.b.setTextSize(1, 14.0f);
        u31Var.b.setMaxLines(4);
        return b(u31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final n41 Q(int i, int i2, CharSequence charSequence) {
        u31 u31Var = new u31(X(), this.c);
        u31Var.g(i, i2, i2, new String[0]);
        u31Var.b.setText(charSequence);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(2);
        return b(u31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final n41 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        if (document == null) {
            return new l31();
        }
        j41 j41Var = new j41(X(), this.c);
        TLRPC.PhotoSize y = og4.y(document.thumbs, nm.M(28.0f), true, null, false);
        yt5 c = yt5.c(og4.y(document.thumbs, nm.M(28.0f), true, y, true), document);
        yt5 c2 = yt5.c(y, document);
        cg0 cg0Var = j41Var.a;
        cg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        cg0Var.getImageReceiver().o0(nm.M(5.0f));
        TextView textView = j41Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        j41Var.c.setVisibility(8);
        return b(j41Var, spannableStringBuilder.length() < 20 ? 1500 : 2750);
    }

    public final n41 T(String str) {
        u31 u31Var = new u31(X(), null);
        u31Var.h(R.raw.contact_check, new String[0]);
        u31Var.b.setText(str);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(2);
        return b(u31Var, 1500);
    }

    public final n41 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        wie wieVar = this.c;
        u31 u31Var = new u31(X, wieVar);
        u31Var.b.setText(str);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(2);
        u31Var.setTimer();
        l41 l41Var = new l41(wieVar, X(), true, z);
        l41Var.e(ki6.M0(2131743334, null));
        l41Var.b = runnable;
        l41Var.c = runnable2;
        u31Var.setButton(l41Var);
        return b(u31Var, 5000);
    }

    public final n41 V(List list, CharSequence charSequence, CharSequence charSequence2, v37 v37Var) {
        float f;
        int i;
        Context X = X();
        boolean z = charSequence2 != null;
        wie wieVar = this.c;
        m41 m41Var = new m41(wieVar, X, z);
        ie0 ie0Var = m41Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    ie0Var.setCount(i4);
                    ie0Var.b(i, b6f.w0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                ie0Var.setTranslationX(nm.M(4.0f));
                ie0Var.setScaleX(1.2f);
                ie0Var.setScaleY(1.2f);
            } else {
                ie0Var.setScaleX(1.0f);
                ie0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        ie0Var.a(false);
        kd6 kd6Var = m41Var.b;
        if (charSequence2 != null) {
            kd6Var.setSingleLine(true);
            kd6Var.setMaxLines(1);
            kd6Var.setText(charSequence);
            kd6 kd6Var2 = m41Var.c;
            kd6Var2.setText(charSequence2);
            kd6Var2.setSingleLine(false);
            kd6Var2.setMaxLines(3);
            LinearLayout linearLayout = m41Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = nm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += nm.M(f);
                }
                if (ki6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            kd6Var.setSingleLine(false);
            kd6Var.setMaxLines(4);
            kd6Var.setText(charSequence);
            if (kd6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = nm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    kd6Var.setTranslationY(-nm.M(1.0f));
                    M2 += nm.M(f);
                }
                if (ki6.a0) {
                    ((ViewGroup.MarginLayoutParams) kd6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) kd6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (v37Var != null) {
            l41 l41Var = new l41(wieVar, X(), true);
            l41Var.e(ki6.M0(2131743334, null));
            l41Var.b = (Runnable) v37Var.b;
            l41Var.c = (Runnable) v37Var.c;
            m41Var.setButton(l41Var);
        }
        return b(m41Var, 5000);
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

    public final n41 Z(TLRPC.TL_error tL_error) {
        return !LaunchActivity.K1 ? new l31() : tL_error == null ? t(ki6.a0(null, null, 2131743328, new Object[0]), null) : t(W(tL_error.text), null);
    }

    public final n41 b(s31 s31Var, int i) {
        e eVar = this.a;
        return eVar != null ? n41.g(eVar, s31Var, i) : n41.f(this.b, s31Var, i);
    }

    public final n41 c(CharSequence charSequence) {
        if (X() == null) {
            return new l31();
        }
        u31 u31Var = new u31(X(), this.c);
        u31Var.h(R.raw.ic_admin, "Shield");
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(3);
        u31Var.b.setText(charSequence);
        return b(u31Var, 2750);
    }

    public final n41 e(boolean z) {
        String M0;
        u31 u31Var = new u31(X(), this.c);
        if (z) {
            u31Var.h(R.raw.ic_ban, "Hand");
            M0 = ki6.M0(2131743210, null);
        } else {
            u31Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = ki6.M0(2131743124, null);
        }
        u31Var.b.setText(nm.X2(M0));
        return b(u31Var, 1500);
    }

    public final n41 f(int i, Runnable runnable) {
        u31 u31Var = new u31(X(), null);
        u31Var.h(R.raw.caption_limit, new String[0]);
        String G = ki6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(nm.X2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new cm(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        u31Var.b.setText(valueOf);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(3);
        return b(u31Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (LaunchActivity.K1) {
            if (TextUtils.isEmpty(str)) {
                n41 t = t(ki6.a0(null, null, 2131743328, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else {
                n41 t2 = t(W(str), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final n41 g(String str, ArrayList arrayList) {
        ie0 ie0Var;
        m41 m41Var = new m41(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            ie0Var = m41Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                ie0Var.setCount(i3);
                ie0Var.b(i2, b6f.w0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            ie0Var.setTranslationX(nm.M(4.0f));
            ie0Var.setScaleX(1.2f);
            ie0Var.setScaleY(1.2f);
        } else {
            ie0Var.setScaleX(1.0f);
            ie0Var.setScaleY(1.0f);
        }
        ie0Var.a(false);
        kd6 kd6Var = m41Var.b;
        kd6Var.setSingleLine(false);
        kd6Var.setMaxLines(2);
        kd6Var.setText(str);
        if (kd6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = nm.M(74 - ((3 - i2) * 12));
            if (ki6.a0) {
                ((ViewGroup.MarginLayoutParams) kd6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) kd6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (ki6.a0) {
            ie0Var.setTranslationX(nm.M(32 - ((i2 - 1) * 12)));
        }
        return b(m41Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.K1) {
            if (tL_error == null) {
                n41 t = t(ki6.a0(null, null, 2131743328, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                n41 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final n41 h(TLRPC.Document document, final int i, final d8f d8fVar) {
        th6 th6Var;
        x7c x7cVar;
        TLRPC.StickerSet stickerSet;
        CharSequence X2;
        final x7c n1 = xa7.n1(document);
        if (n1 == null) {
            return null;
        }
        final byte b = 1;
        TLRPC.TL_messages_stickerSet o0 = sy6.e0(b6f.w0).o0(n1, true);
        final byte b2 = 0;
        if (o0 != null && (stickerSet = o0.set) != null) {
            if (i == 1) {
                X2 = nm.X2(ki6.a0("TopicContainsEmojiPackSingle", null, 2131743473, stickerSet.title));
            } else {
                String str = stickerSet.title;
                X2 = i == 2 ? nm.X2(ki6.a0("StoryContainsEmojiPackSingle", null, 2131744149, str)) : nm.X2(ki6.a0("MessageContainsEmojiPackSingle", null, 2131748235, str));
            }
            return r(document, X2, ki6.M0(2131743009, null), new Runnable() { // from class: p41
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    x7c x7cVar2 = n1;
                    d8f d8fVar2 = d8fVar;
                    switch (b3) {
                        case 0:
                            d8fVar2.a(x7cVar2);
                            break;
                        default:
                            d8fVar2.a(x7cVar2);
                            break;
                    }
                }
            });
        }
        SpannableStringBuilder spannableStringBuilder = i == 1 ? new SpannableStringBuilder(nm.X2(ki6.a0("TopicContainsEmojiPackSingle", null, 2131743473, "<{LOADING}>"))) : i == 2 ? new SpannableStringBuilder(nm.X2(ki6.a0("StoryContainsEmojiPackSingle", null, 2131744149, "<{LOADING}>"))) : new SpannableStringBuilder(nm.X2(ki6.a0("MessageContainsEmojiPackSingle", null, 2131748235, "<{LOADING}>")));
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        wie wieVar = this.c;
        if (indexOf >= 0) {
            th6Var = new th6(null, nm.M(100.0f), nm.M(2.0f), wieVar);
            spannableStringBuilder.setSpan(th6Var, indexOf, indexOf + 11, 33);
            int i2 = aje.qj;
            th6Var.a(ro2.p(aje.u0(i2, wieVar), 32), ro2.p(aje.u0(i2, wieVar), 72));
        } else {
            th6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = ki6.M0(2131743009, null);
        Runnable runnable = new Runnable() { // from class: p41
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                x7c x7cVar2 = n1;
                d8f d8fVar2 = d8fVar;
                switch (b3) {
                    case 0:
                        d8fVar2.a(x7cVar2);
                        break;
                    default:
                        d8fVar2.a(x7cVar2);
                        break;
                }
            }
        };
        Context X = X();
        t31 t31Var = new t31(X, wieVar);
        kd6 kd6Var = new kd6(X, null);
        t31Var.d = kd6Var;
        kd6Var.setDisablePaddingsOffset(true);
        kd6Var.setSingleLine();
        kd6Var.setTypeface(Typeface.SANS_SERIF);
        kd6Var.setTextSize(1, 15.0f);
        kd6Var.setEllipsize(TextUtils.TruncateAt.END);
        kd6Var.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        t31Var.b.setVisibility(8);
        t31Var.addView(kd6Var, nqh.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = aje.qj;
        t31Var.setTextColor(t31Var.getThemedColor(i3));
        if (xa7.O4(document)) {
            x7cVar = n1;
            cke.s(t31Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            x7cVar = n1;
        }
        t31Var.i(document, new String[0]);
        t31Var.b.setTextSize(1, 14.0f);
        t31Var.b.setSingleLine(false);
        t31Var.b.setMaxLines(3);
        kd6Var.setText(spannableStringBuilder);
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setSingleLine(false);
        kd6Var.setMaxLines(3);
        l41 l41Var = new l41(wieVar, X(), true);
        l41Var.e(M0);
        l41Var.b = runnable;
        t31Var.setButton(l41Var);
        final n41 b3 = b(t31Var, 2750);
        if (th6Var != null) {
            s31 s31Var = b3.e;
            if (s31Var instanceof t31) {
                th6Var.b = ((t31) s31Var).d;
            }
        }
        sy6.e0(b6f.w0).n0(x7cVar, null, false, false, new d8f() { // from class: q41
            @Override // d8f
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                byte b4 = 2;
                if (tL_messages_stickerSet == null || (stickerSet2 = tL_messages_stickerSet.set) == null) {
                    M02 = ki6.M0(2131754428, null);
                } else {
                    String str2 = stickerSet2.title;
                    byte b5 = i;
                    M02 = b5 == 1 ? nm.X2(ki6.a0("TopicContainsEmojiPackSingle", null, 2131743473, str2)) : b5 == 2 ? nm.X2(ki6.a0("StoryContainsEmojiPackSingle", null, 2131744149, str2)) : nm.X2(ki6.a0("MessageContainsEmojiPackSingle", null, 2131748235, str2));
                }
                nm.i3(new z11(b3, M02, b4), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b3;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        if (b6f.h(b6f.w0).p() && (eVar = this.a) != null) {
            y31 y31Var = new y31(i, eVar);
            if (j == b6f.h(b6f.w0).n) {
                byte b = 15;
                SpannableStringBuilder S2 = i <= 1 ? nm.S2(ki6.M0(2131750378, null), -1, 2, new sd(b), null) : nm.S2(ki6.M0(2131750371, null), -1, 2, new sd(b), null);
                y31Var.g(R.raw.saved_messages, 36, 36, new String[0]);
                y31Var.b.setText(S2);
                y31Var.b.setSingleLine(false);
                y31Var.b.setMaxLines(2);
                n41 b2 = b(y31Var, 3500);
                y31Var.setBulletin(b2);
                b2.s = false;
                b2.k(true);
                return true;
            }
        }
        return false;
    }

    public final n41 i(String str) {
        if (!nm.H3()) {
            return new l31();
        }
        u31 u31Var = new u31(X(), null);
        u31Var.g(R.raw.copy, 36, 36, "NULL ROTATION", "Back", "Front");
        u31Var.b.setText(str);
        return b(u31Var, 1500);
    }

    public final n41 k(boolean z) {
        if (!nm.H3()) {
            return new l31();
        }
        wie wieVar = this.c;
        if (!z) {
            u31 u31Var = new u31(X(), wieVar);
            u31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
            u31Var.b.setText(ki6.M0(2131748560, null));
            return b(u31Var, 1500);
        }
        k41 k41Var = new k41(X(), wieVar);
        k41Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
        k41Var.b.setText(ki6.M0(2131748560, null));
        k41Var.c.setText(ki6.M0(2131748558, null));
        return b(k41Var, 2750);
    }

    public final n41 m(t41 t41Var, int i, int i2, int i3, wie wieVar) {
        u31 u31Var = (i2 == 0 || i3 == 0) ? new u31(X(), wieVar) : new u31(i2, i3, wieVar, X());
        s41 s41Var = t41Var.d;
        u31Var.h(s41Var.a, s41Var.b);
        TextView textView = u31Var.b;
        boolean z = t41Var.c;
        String str = t41Var.a;
        textView.setText(nm.S2(z ? ki6.G(i, str, new Object[0]) : ki6.M0(t41Var.b, str), -1, 0, new sd((byte) 14), null));
        byte b = t41Var.d.c;
        if (b != 0) {
            u31Var.setIconPaddingBottom(b);
        }
        return b(u31Var, 1500);
    }

    public final n41 n(t41 t41Var, int i, wie wieVar) {
        return m(t41Var, i, 0, 0, wieVar);
    }

    public final n41 o(t41 t41Var, wie wieVar) {
        return m(t41Var, 1, 0, 0, wieVar);
    }

    public final n41 p(long j, String str, String str2) {
        Context X = X();
        wie wieVar = this.c;
        i41 i41Var = new i41(X, wieVar);
        cn cnVar = new cn(1, b6f.w0, j);
        cg0 cg0Var = i41Var.a;
        cg0Var.setAnimatedEmojiDrawable(cnVar);
        cg0Var.setEmojiColorFilter(new PorterDuffColorFilter(aje.u0(aje.A6, wieVar), PorterDuff.Mode.SRC_IN));
        i41Var.b.setText(str);
        i41Var.c.setText(str2);
        return b(i41Var, 2750);
    }

    public final n41 q(TLRPC.Document document, CharSequence charSequence) {
        u31 u31Var = new u31(X(), this.c);
        if (xa7.O4(document)) {
            cke.s(u31Var.a, aje.qj, null, PorterDuff.Mode.SRC_IN);
        }
        u31Var.i(document, new String[0]);
        u31Var.b.setText(charSequence);
        u31Var.b.setTextSize(1, 14.0f);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(3);
        return b(u31Var, 2750);
    }

    public final n41 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        wie wieVar = this.c;
        u31 u31Var = new u31(X, wieVar);
        boolean O4 = xa7.O4(document);
        sa9 sa9Var = u31Var.a;
        if (O4) {
            cke.s(sa9Var, aje.qj, null, PorterDuff.Mode.SRC_IN);
        }
        u31Var.i(document, new String[0]);
        if (sa9Var.getImageReceiver() != null) {
            sa9Var.getImageReceiver().o0(nm.M(4.0f));
        }
        u31Var.b.setText(charSequence);
        u31Var.b.setTextSize(1, 14.0f);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(3);
        l41 l41Var = new l41(wieVar, X(), true);
        l41Var.e(str);
        l41Var.b = runnable;
        u31Var.setButton(l41Var);
        return b(u31Var, 2750);
    }

    public final n41 s(TLRPC.Document document, String str, CharSequence charSequence) {
        k41 k41Var = new k41(X(), this.c);
        boolean O4 = xa7.O4(document);
        sa9 sa9Var = k41Var.a;
        if (O4) {
            cke.s(sa9Var, aje.qj, null, PorterDuff.Mode.SRC_IN);
        }
        sa9Var.setAutoRepeat(true);
        sa9Var.g(36, 36, document);
        k41Var.b.setText(str);
        k41Var.c.setText(charSequence);
        return b(k41Var, charSequence.length() + str.length() < 20 ? 1500 : 2750);
    }

    public final n41 t(CharSequence charSequence, wie wieVar) {
        u31 u31Var = new u31(X(), wieVar);
        u31Var.h(R.raw.chats_infotip, new String[0]);
        u31Var.b.setText(charSequence);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(2);
        return b(u31Var, 1500);
    }

    public final n41 u(String str, String str2, wie wieVar) {
        k41 k41Var = new k41(X(), wieVar);
        k41Var.g(R.raw.chats_infotip, 32, 32, new String[0]);
        k41Var.b.setText(str);
        k41Var.c.setText(str2);
        return b(k41Var, 1500);
    }

    public final n41 w(int i, CharSequence charSequence) {
        Context X = X();
        wie wieVar = this.c;
        u31 u31Var = new u31(X, wieVar);
        u31Var.setBackground(aje.u0(aje.oj, wieVar), 12);
        u31Var.a.setImageResource(i);
        u31Var.b.setText(charSequence);
        u31Var.b.setSingleLine(false);
        u31Var.b.setLines(2);
        u31Var.b.setMaxLines(4);
        TextView textView = u31Var.b;
        textView.setMaxWidth(ym5.a(textView.getText(), u31Var.b.getPaint()));
        u31Var.b.setLineSpacing(nm.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) u31Var.b.getLayoutParams()).rightMargin = nm.M(12.0f);
        u31Var.setWrapWidth();
        return b(u31Var, 5000);
    }

    public final n41 y(int i, TLRPC.Document document, mu muVar) {
        Context X = X();
        wie wieVar = this.c;
        u31 u31Var = new u31(X, wieVar);
        u31Var.g(R.raw.tag_icon_3, 36, 36, new String[0]);
        u31Var.removeView(u31Var.b);
        mn mnVar = new mn(u31Var.getContext());
        u31Var.b = mnVar;
        mnVar.setTypeface(Typeface.SANS_SERIF);
        u31Var.b.setTextSize(1, 15.0f);
        u31Var.b.setEllipsize(TextUtils.TruncateAt.END);
        u31Var.b.setPadding(0, 0, 0, nm.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(nm.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new nn(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        u31Var.b.setText(new SpannableStringBuilder(i > 1 ? ki6.G(i, "SavedTagMessagesTagged", new Object[0]) : ki6.M0(2131745440, null)).append((CharSequence) " ").append((CharSequence) spannableString));
        if (muVar != null) {
            l41 l41Var = new l41(wieVar, X(), true);
            l41Var.e(ki6.M0(2131743009, null));
            l41Var.b = muVar;
            u31Var.setButton(l41Var);
        }
        u31Var.setTextColor(aje.u0(aje.qj, wieVar));
        u31Var.addView(u31Var.b, nqh.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(u31Var, 2750);
    }

    public u41(FrameLayout frameLayout, wie wieVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = wieVar;
    }
}
