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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class j41 {
    public final e a;
    public final FrameLayout b;
    public final k0c c;

    public j41(e eVar) {
        if (eVar == null || eVar.getLastStoryViewer() == null || !eVar.getLastStoryViewer().w()) {
            this.a = eVar;
            this.b = null;
            this.c = eVar != null ? eVar.getResourceProvider() : null;
        } else {
            this.a = null;
            vg8 currentPeerView = eVar.getLastStoryViewer().o0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.D0 : null;
            this.c = eVar.getLastStoryViewer().E;
        }
    }

    public static b41 A(e eVar, boolean z, k0c k0cVar) {
        return z(eVar, z ? 3 : 4, 0, k0cVar);
    }

    public static b41 B(e eVar, boolean z, rw6 rw6Var, kn1 kn1Var, k0c k0cVar) {
        String str;
        int i;
        int i2;
        i31 i31Var = new i31(eVar.getParentActivity(), k0cVar);
        i31Var.g(z ? R.raw.ic_pin : R.raw.ic_unpin, 28, 28, "Pin", "Line");
        TextView textView = i31Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i = 2131748213;
        } else {
            str = "MessageUnpinnedHint";
            i = 2131748128;
        }
        textView.setText(wi6.M0(i, str));
        if (z) {
            i2 = 1500;
        } else {
            z31 z31Var = new z31(k0cVar, eVar.getParentActivity(), true);
            z31Var.b = rw6Var;
            z31Var.c = kn1Var;
            i31Var.setButton(z31Var);
            i2 = 5000;
        }
        return b41.g(eVar, i31Var, i2);
    }

    public static b41 C(String str, e eVar) {
        i31 i31Var = new i31(eVar.getParentActivity(), eVar.getResourceProvider());
        i31Var.h(R.raw.ic_admin, "Shield");
        nu9.r("UserSetAsAdminHint", null, 2131743157, new Object[]{str}, i31Var.b);
        return b41.g(eVar, i31Var, 1500);
    }

    public static b41 D(e eVar, TLRPC.User user, String str) {
        i31 i31Var = new i31(eVar.getParentActivity(), eVar.getResourceProvider());
        i31Var.h(R.raw.ic_ban, "Hand");
        nu9.r("UserRemovedFromChatHint", null, 2131743208, new Object[]{user.deleted ? wi6.a0("HiddenName", null, 2131749000, new Object[0]) : user.first_name, str}, i31Var.b);
        return b41.g(eVar, i31Var, 1500);
    }

    public static b41 F(FrameLayout frameLayout, boolean z) {
        return new j41(frameLayout, null).m(z ? i41.h : i41.e, 1, -115203550, -1, null);
    }

    public static b41 S(int i, k0c k0cVar, e eVar) {
        String M0;
        i31 i31Var = new i31(eVar.getParentActivity(), k0cVar);
        boolean z = true;
        if (i == 0) {
            M0 = wi6.M0(2131744829, null);
        } else {
            if (i != 1) {
                ze8.h();
                return null;
            }
            M0 = wi6.M0(2131744831, null);
            z = false;
        }
        if (z) {
            i31Var.h(R.raw.sound_on, new String[0]);
        } else {
            i31Var.h(R.raw.sound_off, new String[0]);
        }
        i31Var.b.setText(M0);
        return b41.g(eVar, i31Var, 1500);
    }

    public static String W(String str) {
        return "STARGIFT_ALREADY_TRANSFERRED".equals(str) ? wi6.M0(2131749649, null) : ("COLLECTIBLE_INVALID".equals(str) || "COLLECTIBLE_NOT_FOUND".equals(str)) ? wi6.M0(2131750470, null) : wi6.a0(null, null, 2131743355, str);
    }

    public static j41 Y() {
        e T = LaunchActivity.T();
        if (T == null) {
            return new j41(u21.a(a.b), null);
        }
        Dialog dialog = T.visibleDialog;
        return dialog instanceof ry0 ? new j41(((ry0) dialog).c, T.getResourceProvider()) : dialog instanceof hz ? new j41(((hz) dialog).b, T.getResourceProvider()) : b0(T);
    }

    public static boolean a(e eVar) {
        return (eVar == null || eVar.getParentActivity() == null || eVar.getLayoutContainer() == null) ? false : true;
    }

    public static j41 a0(FrameLayout frameLayout, k0c k0cVar) {
        return new j41(frameLayout, k0cVar);
    }

    public static j41 b0(e eVar) {
        return eVar == null ? Y() : new j41(eVar);
    }

    public static void c0(String str) {
        if (LaunchActivity.I1) {
            Y().t(W(str), null).j();
        }
    }

    public static b41 d(e eVar, boolean z) {
        String M0;
        i31 i31Var = new i31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            i31Var.h(R.raw.ic_ban, "Hand");
            M0 = wi6.M0(2131743238, null);
        } else {
            i31Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = wi6.M0(2131743152, null);
        }
        i31Var.b.setText(bm.W2(M0));
        return b41.g(eVar, i31Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, k0c k0cVar) {
        if (LaunchActivity.I1) {
            if (frameLayout == null) {
                c0(str);
                return;
            }
            b41 t = new j41(frameLayout, k0cVar).t(W(str), null);
            t.s = false;
            t.j();
        }
    }

    public static void e0(TLRPC.TL_error tL_error) {
        if (LaunchActivity.I1) {
            if (tL_error == null || tL_error.code != 406) {
                Y().t(W(tL_error.text), null).j();
            }
        }
    }

    public static b41 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static b41 l(String str, e eVar, boolean z) {
        String M0;
        i31 i31Var = new i31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            M0 = wi6.a0(null, null, z ? 2131751368 : 2131751366, str);
        } else {
            M0 = wi6.M0(z ? 2131751369 : 2131751367, null);
        }
        i31Var.b.setText(bm.W2(M0));
        i31Var.h((z || str != null) ? R.raw.e_hand_2 : R.raw.contact_check, new String[0]);
        return b41.g(eVar, i31Var, 5000);
    }

    public static b41 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, bh2 bh2Var) {
        i31 i31Var;
        int i6;
        SpannableStringBuilder W2;
        b41 g;
        byte b = 1;
        if (!znc.h(znc.t0).p() || eVar == null || i > 1 || j != znc.h(znc.t0).n || z) {
            i31Var = new i31(i3, i4, eVar != null ? eVar.getResourceProvider() : null, context);
        } else {
            i31Var = new m31(i2, eVar);
        }
        i31 i31Var2 = i31Var;
        byte b2 = 0;
        boolean z2 = bh2Var != null;
        f41 f41Var = bh2Var != null ? new f41(new boolean[]{false}, bh2Var, b) : null;
        if (i > 1) {
            i6 = 2;
            W2 = i2 <= 1 ? bm.W2(wi6.G(i, "FwdMessageToManyChats", new Object[0])) : bm.W2(wi6.G(i, "FwdMessagesToManyChats", new Object[0]));
            i31Var2.g(R.raw.forward, 30, 30, new String[0]);
        } else if (j == znc.h(znc.t0).n) {
            byte b3 = 15;
            if (i2 <= 1) {
                W2 = bm.R2(wi6.M0(2131750412, null), -1, 2, z ? new vc((byte) 16) : new vc(b3), null);
            } else {
                W2 = bm.R2(wi6.M0(2131750405, null), -1, 2, new vc(b3), null);
            }
            i31Var2.g(R.raw.saved_messages, 30, 30, new String[0]);
            i6 = 2;
        } else {
            i6 = 2;
            bh2 bh2Var2 = new bh2((Object) f41Var, (Object) eVar, j, (byte) 12);
            boolean y = qi3.y(j);
            int i7 = znc.t0;
            if (y) {
                TLRPC.Chat M0 = pk7.u1(i7).M0(Long.valueOf(-j));
                W2 = i2 <= 1 ? eVar != null ? bm.R2(wi6.a0(null, null, 2131750416, M0.title), -1, 2, bh2Var2, null) : bm.W2(wi6.a0(null, null, 2131750416, M0.title)) : eVar != null ? bm.R2(wi6.a0(null, null, 2131750409, M0.title), -1, 2, bh2Var2, null) : bm.W2(wi6.a0(null, null, 2131750409, M0.title));
            } else {
                TLRPC.User Z1 = pk7.u1(i7).Z1(Long.valueOf(j));
                if (i2 <= 1) {
                    int i8 = z2 ? 2131750410 : 2131750411;
                    W2 = eVar != null ? bm.R2(wi6.a0(null, null, i8, moc.k(Z1, true)), -1, 2, bh2Var2, null) : bm.W2(wi6.a0(null, null, i8, moc.k(Z1, true)));
                } else {
                    int i9 = z2 ? 2131750403 : 2131750404;
                    W2 = eVar != null ? bm.R2(wi6.a0(null, null, i9, moc.k(Z1, true)), -1, 2, bh2Var2, null) : bm.W2(wi6.a0(null, null, i9, moc.k(Z1, true)));
                }
            }
            i31Var2.g(R.raw.forward, 30, 30, new String[0]);
        }
        i31Var2.b.setText(W2);
        if (z2) {
            z31 z31Var = new z31(eVar != null ? eVar.getResourceProvider() : null, i31Var2.getContext(), true, true);
            z31Var.b = null;
            z31Var.c = f41Var;
            i31Var2.setButton(z31Var);
        }
        i31Var2.postDelayed(new c41(i31Var2, b2), 300L);
        if (frameLayout != null) {
            g = b41.f(frameLayout, i31Var2, i5);
        } else {
            if (eVar == null) {
                ze8.h();
                return null;
            }
            g = b41.g(eVar, i31Var2, i5);
        }
        if (i31Var2 instanceof m31) {
            i31Var2.b.setSingleLine(false);
            i31Var2.b.setMaxLines(i6);
            ((m31) i31Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b41 x(Activity activity, FrameLayout frameLayout, int i, long j, int i2, int i3) {
        SpannableStringBuilder W2;
        int i4;
        SpannableStringBuilder spannableStringBuilder;
        i31 i31Var = new i31(i2, i3, null, activity);
        byte b = 1;
        if (i > 1) {
            W2 = bm.W2(wi6.a0("InvLinkToChats", null, 2131748859, wi6.G(i, "Chats", new Object[0])));
            i31Var.g(R.raw.forward, 30, 30, new String[0]);
        } else {
            if (j == znc.h(znc.t0).n) {
                spannableStringBuilder = bm.W2(wi6.M0(2131748857, null));
                i31Var.g(R.raw.saved_messages, 30, 30, new String[0]);
                i4 = -1;
                i31Var.b.setText(spannableStringBuilder);
                if (i4 > 0) {
                    i31Var.postDelayed(new c41(i31Var, b), i4);
                }
                return b41.f(frameLayout, i31Var, 1500);
            }
            boolean y = qi3.y(j);
            int i5 = znc.t0;
            W2 = y ? bm.W2(wi6.a0("InvLinkToGroup", null, 2131748858, pk7.u1(i5).M0(Long.valueOf(-j)).title)) : bm.W2(wi6.a0("InvLinkToUser", null, 2131748856, moc.k(pk7.u1(i5).Z1(Long.valueOf(j)), true)));
            i31Var.g(R.raw.forward, 30, 30, new String[0]);
        }
        SpannableStringBuilder spannableStringBuilder2 = W2;
        i4 = 300;
        spannableStringBuilder = spannableStringBuilder2;
        i31Var.b.setText(spannableStringBuilder);
        if (i4 > 0) {
        }
        return b41.f(frameLayout, i31Var, 1500);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b41 z(e eVar, int i, int i2, k0c k0cVar) {
        String a0;
        boolean z;
        i31 i31Var = new i31(eVar.getParentActivity(), k0cVar);
        boolean z2 = true;
        if (i == 0) {
            a0 = wi6.a0("NotificationsMutedForHint", null, 2131747493, wi6.G(1, "Hours", new Object[0]));
        } else if (i == 1) {
            a0 = wi6.a0("NotificationsMutedForHint", null, 2131747493, wi6.G(8, "Hours", new Object[0]));
        } else if (i == 2) {
            a0 = wi6.a0("NotificationsMutedForHint", null, 2131747493, wi6.G(2, "Days", new Object[0]));
        } else {
            if (i != 3) {
                if (i == 4) {
                    a0 = wi6.M0(2131747448, null);
                    z = false;
                    z2 = false;
                } else {
                    if (i != 5) {
                        ze8.h();
                        return null;
                    }
                    a0 = wi6.a0("NotificationsMutedForHint", null, 2131747493, wi6.c0(i2));
                    z = true;
                }
                if (!z2) {
                    i31Var.h(R.raw.mute_for, new String[0]);
                } else if (z) {
                    i31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
                } else {
                    i31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
                }
                i31Var.b.setText(a0);
                return b41.g(eVar, i31Var, 1500);
            }
            a0 = wi6.M0(2131747492, null);
        }
        z = true;
        z2 = false;
        if (!z2) {
        }
        i31Var.b.setText(a0);
        return b41.g(eVar, i31Var, 1500);
    }

    public final b41 E(k0c k0cVar) {
        i31 i31Var = new i31(X(), k0cVar);
        i31Var.h(R.raw.chats_infotip, new String[0]);
        i31Var.b.setText(wi6.M0(2131745812, null));
        return b(i31Var, 1500);
    }

    public final b41 G(int i, int i2, CharSequence charSequence) {
        i31 i31Var = new i31(X(), this.c);
        i31Var.g(i, 36, 36, new String[0]);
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
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(i2);
        i31Var.b.setText(charSequence);
        return b(i31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final b41 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final b41 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        y31 y31Var = new y31(X(), this.c);
        y31Var.g(i, 36, 36, new String[0]);
        y31Var.b.setText(charSequence);
        y31Var.c.setText(charSequence2);
        return b(y31Var, charSequence2.length() + charSequence.length() < 20 ? 1500 : 2750);
    }

    public final b41 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        k0c k0cVar = this.c;
        i31 i31Var = new i31(X, k0cVar);
        if (i != 0) {
            i31Var.g(i, 36, 36, new String[0]);
        } else {
            i31Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) i31Var.b.getLayoutParams()).leftMargin = bm.M(16.0f);
        }
        i31Var.b.setTextSize(1, 14.0f);
        i31Var.b.setTextDirection(5);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(3);
        i31Var.b.setText(charSequence);
        z31 z31Var = new z31(k0cVar, X(), true, z);
        z31Var.e(str);
        z31Var.b = runnable;
        i31Var.setButton(z31Var);
        return b(i31Var, i2);
    }

    public final b41 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        return J(i, charSequence, str, charSequence.length() < 20 ? 1500 : 2750, false, runnable);
    }

    public final b41 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        k0c k0cVar = this.c;
        y31 y31Var = new y31(X, k0cVar);
        y31Var.g(i, 36, 36, new String[0]);
        y31Var.b.setText(str);
        y31Var.c.setText(charSequence);
        z31 z31Var = new z31(k0cVar, X(), true);
        z31Var.e(str2);
        z31Var.b = runnable;
        y31Var.setButton(z31Var);
        return b(y31Var, 5000);
    }

    public final b41 M(Drawable drawable, CharSequence charSequence) {
        i31 i31Var = new i31(X(), this.c);
        fd9 fd9Var = i31Var.a;
        fd9Var.setImageDrawable(drawable);
        if (drawable instanceof ie8) {
            ((ie8) drawable).e(fd9Var);
        }
        i31Var.b.setText(charSequence);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(2);
        return b(i31Var, 2750);
    }

    public final b41 N(String str, String str2) {
        y31 y31Var = new y31(X(), this.c);
        y31Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) y31Var.d.getLayoutParams()).setMarginStart(bm.M(10.0f));
        y31Var.b.setText(str);
        y31Var.c.setText(str2);
        return b(y31Var, 5000);
    }

    public final b41 O(TLRPC.Document document, String str, String str2) {
        if (document == null) {
            return new y21();
        }
        x31 x31Var = new x31(X(), this.c);
        TLRPC.PhotoSize y = uf4.y(document.thumbs, bm.M(28.0f), true, null, false);
        gu5 c = gu5.c(uf4.y(document.thumbs, bm.M(28.0f), true, y, true), document);
        gu5 c2 = gu5.c(y, document);
        mf0 mf0Var = x31Var.a;
        mf0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        mf0Var.getImageReceiver().o0(bm.M(5.0f));
        TextView textView = x31Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(bm.o());
        TextView textView2 = x31Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        return b(x31Var, str2.length() < 20 ? 1500 : 2750);
    }

    public final b41 P(int i, CharSequence charSequence) {
        i31 i31Var = new i31(X(), this.c);
        i31Var.g(i, 36, 36, new String[0]);
        i31Var.b.setText(charSequence);
        i31Var.b.setSingleLine(false);
        i31Var.b.setTextSize(1, 14.0f);
        i31Var.b.setMaxLines(4);
        return b(i31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final b41 Q(int i, int i2, CharSequence charSequence) {
        i31 i31Var = new i31(X(), this.c);
        i31Var.g(i, i2, i2, new String[0]);
        i31Var.b.setText(charSequence);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(2);
        return b(i31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final b41 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        if (document == null) {
            return new y21();
        }
        x31 x31Var = new x31(X(), this.c);
        TLRPC.PhotoSize y = uf4.y(document.thumbs, bm.M(28.0f), true, null, false);
        gu5 c = gu5.c(uf4.y(document.thumbs, bm.M(28.0f), true, y, true), document);
        gu5 c2 = gu5.c(y, document);
        mf0 mf0Var = x31Var.a;
        mf0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        mf0Var.getImageReceiver().o0(bm.M(5.0f));
        TextView textView = x31Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        x31Var.c.setVisibility(8);
        return b(x31Var, spannableStringBuilder.length() < 20 ? 1500 : 2750);
    }

    public final b41 T(String str) {
        i31 i31Var = new i31(X(), null);
        i31Var.h(R.raw.contact_check, new String[0]);
        i31Var.b.setText(str);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(2);
        return b(i31Var, 1500);
    }

    public final b41 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        k0c k0cVar = this.c;
        i31 i31Var = new i31(X, k0cVar);
        i31Var.b.setText(str);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(2);
        i31Var.setTimer();
        z31 z31Var = new z31(k0cVar, X(), true, z);
        z31Var.e(wi6.M0(2131743362, null));
        z31Var.b = runnable;
        z31Var.c = runnable2;
        i31Var.setButton(z31Var);
        return b(i31Var, 5000);
    }

    public final b41 V(List list, CharSequence charSequence, CharSequence charSequence2, vj2 vj2Var) {
        float f;
        int i;
        Context X = X();
        boolean z = charSequence2 != null;
        k0c k0cVar = this.c;
        a41 a41Var = new a41(k0cVar, X, z);
        sd0 sd0Var = a41Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    sd0Var.setCount(i4);
                    sd0Var.b(i, znc.t0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                sd0Var.setTranslationX(bm.M(4.0f));
                sd0Var.setScaleX(1.2f);
                sd0Var.setScaleY(1.2f);
            } else {
                sd0Var.setScaleX(1.0f);
                sd0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        sd0Var.a(false);
        ud6 ud6Var = a41Var.b;
        if (charSequence2 != null) {
            ud6Var.setSingleLine(true);
            ud6Var.setMaxLines(1);
            ud6Var.setText(charSequence);
            ud6 ud6Var2 = a41Var.c;
            ud6Var2.setText(charSequence2);
            ud6Var2.setSingleLine(false);
            ud6Var2.setMaxLines(3);
            LinearLayout linearLayout = a41Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = bm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += bm.M(f);
                }
                if (wi6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            ud6Var.setSingleLine(false);
            ud6Var.setMaxLines(4);
            ud6Var.setText(charSequence);
            if (ud6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = bm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    ud6Var.setTranslationY(-bm.M(1.0f));
                    M2 += bm.M(f);
                }
                if (wi6.a0) {
                    ((ViewGroup.MarginLayoutParams) ud6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) ud6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (vj2Var != null) {
            z31 z31Var = new z31(k0cVar, X(), true);
            z31Var.e(wi6.M0(2131743362, null));
            z31Var.b = (Runnable) vj2Var.b;
            z31Var.c = (Runnable) vj2Var.c;
            a41Var.setButton(z31Var);
        }
        return b(a41Var, 5000);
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

    public final b41 Z(TLRPC.TL_error tL_error) {
        return !LaunchActivity.I1 ? new y21() : tL_error == null ? t(wi6.a0(null, null, 2131743356, new Object[0]), null) : t(W(tL_error.text), null);
    }

    public final b41 b(f31 f31Var, int i) {
        e eVar = this.a;
        return eVar != null ? b41.g(eVar, f31Var, i) : b41.f(this.b, f31Var, i);
    }

    public final b41 c(CharSequence charSequence) {
        if (X() == null) {
            return new y21();
        }
        i31 i31Var = new i31(X(), this.c);
        i31Var.h(R.raw.ic_admin, "Shield");
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(3);
        i31Var.b.setText(charSequence);
        return b(i31Var, 2750);
    }

    public final b41 e(boolean z) {
        String M0;
        i31 i31Var = new i31(X(), this.c);
        if (z) {
            i31Var.h(R.raw.ic_ban, "Hand");
            M0 = wi6.M0(2131743238, null);
        } else {
            i31Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = wi6.M0(2131743152, null);
        }
        i31Var.b.setText(bm.W2(M0));
        return b(i31Var, 1500);
    }

    public final b41 f(int i, Runnable runnable) {
        i31 i31Var = new i31(X(), null);
        i31Var.h(R.raw.caption_limit, new String[0]);
        String G = wi6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(bm.W2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new ql(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        i31Var.b.setText(valueOf);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(3);
        return b(i31Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (LaunchActivity.I1) {
            if (TextUtils.isEmpty(str)) {
                b41 t = t(wi6.a0(null, null, 2131743356, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else {
                b41 t2 = t(W(str), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final b41 g(String str, ArrayList arrayList) {
        sd0 sd0Var;
        a41 a41Var = new a41(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            sd0Var = a41Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                sd0Var.setCount(i3);
                sd0Var.b(i2, znc.t0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            sd0Var.setTranslationX(bm.M(4.0f));
            sd0Var.setScaleX(1.2f);
            sd0Var.setScaleY(1.2f);
        } else {
            sd0Var.setScaleX(1.0f);
            sd0Var.setScaleY(1.0f);
        }
        sd0Var.a(false);
        ud6 ud6Var = a41Var.b;
        ud6Var.setSingleLine(false);
        ud6Var.setMaxLines(2);
        ud6Var.setText(str);
        if (ud6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = bm.M(74 - ((3 - i2) * 12));
            if (wi6.a0) {
                ((ViewGroup.MarginLayoutParams) ud6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) ud6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (wi6.a0) {
            sd0Var.setTranslationX(bm.M(32 - ((i2 - 1) * 12)));
        }
        return b(a41Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.I1) {
            if (tL_error == null) {
                b41 t = t(wi6.a0(null, null, 2131743356, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                b41 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final b41 h(TLRPC.Document document, final int i, final cqc cqcVar) {
        fi6 fi6Var;
        TLRPC.InputStickerSet inputStickerSet;
        TLRPC.StickerSet stickerSet;
        CharSequence W2;
        final TLRPC.InputStickerSet m1 = fc7.m1(document);
        if (m1 == null) {
            return null;
        }
        final byte b = 1;
        TLRPC.TL_messages_stickerSet o0 = uz6.e0(znc.t0).o0(m1, true);
        final byte b2 = 0;
        if (o0 != null && (stickerSet = o0.set) != null) {
            if (i == 1) {
                W2 = bm.W2(wi6.a0("TopicContainsEmojiPackSingle", null, 2131743501, stickerSet.title));
            } else {
                String str = stickerSet.title;
                W2 = i == 2 ? bm.W2(wi6.a0("StoryContainsEmojiPackSingle", null, 2131744177, str)) : bm.W2(wi6.a0("MessageContainsEmojiPackSingle", null, 2131748265, str));
            }
            return r(document, W2, wi6.M0(2131743037, null), new Runnable() { // from class: d41
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    TLRPC.InputStickerSet inputStickerSet2 = m1;
                    cqc cqcVar2 = cqcVar;
                    switch (b3) {
                        case 0:
                            cqcVar2.a(inputStickerSet2);
                            break;
                        default:
                            cqcVar2.a(inputStickerSet2);
                            break;
                    }
                }
            });
        }
        SpannableStringBuilder spannableStringBuilder = i == 1 ? new SpannableStringBuilder(bm.W2(wi6.a0("TopicContainsEmojiPackSingle", null, 2131743501, "<{LOADING}>"))) : i == 2 ? new SpannableStringBuilder(bm.W2(wi6.a0("StoryContainsEmojiPackSingle", null, 2131744177, "<{LOADING}>"))) : new SpannableStringBuilder(bm.W2(wi6.a0("MessageContainsEmojiPackSingle", null, 2131748265, "<{LOADING}>")));
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        k0c k0cVar = this.c;
        if (indexOf >= 0) {
            fi6Var = new fi6(null, bm.M(100.0f), bm.M(2.0f), k0cVar);
            spannableStringBuilder.setSpan(fi6Var, indexOf, indexOf + 11, 33);
            int i2 = p0c.qj;
            fi6Var.a(fp2.p(p0c.u0(i2, k0cVar), 32), fp2.p(p0c.u0(i2, k0cVar), 72));
        } else {
            fi6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = wi6.M0(2131743037, null);
        Runnable runnable = new Runnable() { // from class: d41
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TLRPC.InputStickerSet inputStickerSet2 = m1;
                cqc cqcVar2 = cqcVar;
                switch (b3) {
                    case 0:
                        cqcVar2.a(inputStickerSet2);
                        break;
                    default:
                        cqcVar2.a(inputStickerSet2);
                        break;
                }
            }
        };
        Context X = X();
        g31 g31Var = new g31(X, k0cVar);
        ud6 ud6Var = new ud6(X, null);
        g31Var.d = ud6Var;
        ud6Var.setDisablePaddingsOffset(true);
        ud6Var.setSingleLine();
        ud6Var.setTypeface(Typeface.SANS_SERIF);
        ud6Var.setTextSize(1, 15.0f);
        ud6Var.setEllipsize(TextUtils.TruncateAt.END);
        ud6Var.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        g31Var.b.setVisibility(8);
        g31Var.addView(ud6Var, o6f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = p0c.qj;
        g31Var.setTextColor(g31Var.getThemedColor(i3));
        if (fc7.L4(document)) {
            inputStickerSet = m1;
            r1c.s(g31Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            inputStickerSet = m1;
        }
        g31Var.i(document, new String[0]);
        g31Var.b.setTextSize(1, 14.0f);
        g31Var.b.setSingleLine(false);
        g31Var.b.setMaxLines(3);
        ud6Var.setText(spannableStringBuilder);
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setSingleLine(false);
        ud6Var.setMaxLines(3);
        z31 z31Var = new z31(k0cVar, X(), true);
        z31Var.e(M0);
        z31Var.b = runnable;
        g31Var.setButton(z31Var);
        final b41 b3 = b(g31Var, 2750);
        if (fi6Var != null) {
            f31 f31Var = b3.e;
            if (f31Var instanceof g31) {
                fi6Var.b = ((g31) f31Var).d;
            }
        }
        uz6.e0(znc.t0).n0(inputStickerSet, null, false, false, new cqc() { // from class: e41
            @Override // cqc
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                byte b4 = 0;
                if (tL_messages_stickerSet == null || (stickerSet2 = tL_messages_stickerSet.set) == null) {
                    M02 = wi6.M0(2131754428, null);
                } else {
                    String str2 = stickerSet2.title;
                    byte b5 = i;
                    M02 = b5 == 1 ? bm.W2(wi6.a0("TopicContainsEmojiPackSingle", null, 2131743501, str2)) : b5 == 2 ? bm.W2(wi6.a0("StoryContainsEmojiPackSingle", null, 2131744177, str2)) : bm.W2(wi6.a0("MessageContainsEmojiPackSingle", null, 2131748265, str2));
                }
                bm.h3(new f41(b3, M02, b4), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b3;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        if (znc.h(znc.t0).p() && (eVar = this.a) != null) {
            m31 m31Var = new m31(i, eVar);
            if (j == znc.h(znc.t0).n) {
                byte b = 15;
                SpannableStringBuilder R2 = i <= 1 ? bm.R2(wi6.M0(2131750412, null), -1, 2, new vc(b), null) : bm.R2(wi6.M0(2131750405, null), -1, 2, new vc(b), null);
                m31Var.g(R.raw.saved_messages, 36, 36, new String[0]);
                m31Var.b.setText(R2);
                m31Var.b.setSingleLine(false);
                m31Var.b.setMaxLines(2);
                b41 b2 = b(m31Var, 3500);
                m31Var.setBulletin(b2);
                b2.s = false;
                b2.k(true);
                return true;
            }
        }
        return false;
    }

    public final b41 i(String str) {
        if (!bm.G3()) {
            return new y21();
        }
        i31 i31Var = new i31(X(), null);
        i31Var.g(R.raw.copy, 36, 36, "NULL ROTATION", "Back", "Front");
        i31Var.b.setText(str);
        return b(i31Var, 1500);
    }

    public final b41 k(boolean z) {
        if (!bm.G3()) {
            return new y21();
        }
        k0c k0cVar = this.c;
        if (!z) {
            i31 i31Var = new i31(X(), k0cVar);
            i31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
            i31Var.b.setText(wi6.M0(2131748590, null));
            return b(i31Var, 1500);
        }
        y31 y31Var = new y31(X(), k0cVar);
        y31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
        y31Var.b.setText(wi6.M0(2131748590, null));
        y31Var.c.setText(wi6.M0(2131748588, null));
        return b(y31Var, 2750);
    }

    public final b41 m(i41 i41Var, int i, int i2, int i3, k0c k0cVar) {
        i31 i31Var = (i2 == 0 || i3 == 0) ? new i31(X(), k0cVar) : new i31(i2, i3, k0cVar, X());
        h41 h41Var = i41Var.d;
        i31Var.h(h41Var.a, h41Var.b);
        TextView textView = i31Var.b;
        boolean z = i41Var.c;
        String str = i41Var.a;
        textView.setText(bm.R2(z ? wi6.G(i, str, new Object[0]) : wi6.M0(i41Var.b, str), -1, 0, new vc((byte) 14), null));
        byte b = i41Var.d.c;
        if (b != 0) {
            i31Var.setIconPaddingBottom(b);
        }
        return b(i31Var, 1500);
    }

    public final b41 n(i41 i41Var, int i, k0c k0cVar) {
        return m(i41Var, i, 0, 0, k0cVar);
    }

    public final b41 o(i41 i41Var, k0c k0cVar) {
        return m(i41Var, 1, 0, 0, k0cVar);
    }

    public final b41 p(long j, String str, String str2) {
        Context X = X();
        k0c k0cVar = this.c;
        w31 w31Var = new w31(X, k0cVar);
        qm qmVar = new qm(1, znc.t0, j);
        mf0 mf0Var = w31Var.a;
        mf0Var.setAnimatedEmojiDrawable(qmVar);
        mf0Var.setEmojiColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.A6, k0cVar), PorterDuff.Mode.SRC_IN));
        w31Var.b.setText(str);
        w31Var.c.setText(str2);
        return b(w31Var, 2750);
    }

    public final b41 q(TLRPC.Document document, CharSequence charSequence) {
        i31 i31Var = new i31(X(), this.c);
        if (fc7.L4(document)) {
            r1c.s(i31Var.a, p0c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        i31Var.i(document, new String[0]);
        i31Var.b.setText(charSequence);
        i31Var.b.setTextSize(1, 14.0f);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(3);
        return b(i31Var, 2750);
    }

    public final b41 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        k0c k0cVar = this.c;
        i31 i31Var = new i31(X, k0cVar);
        boolean L4 = fc7.L4(document);
        fd9 fd9Var = i31Var.a;
        if (L4) {
            r1c.s(fd9Var, p0c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        i31Var.i(document, new String[0]);
        if (fd9Var.getImageReceiver() != null) {
            fd9Var.getImageReceiver().o0(bm.M(4.0f));
        }
        i31Var.b.setText(charSequence);
        i31Var.b.setTextSize(1, 14.0f);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(3);
        z31 z31Var = new z31(k0cVar, X(), true);
        z31Var.e(str);
        z31Var.b = runnable;
        i31Var.setButton(z31Var);
        return b(i31Var, 2750);
    }

    public final b41 s(TLRPC.Document document, String str, CharSequence charSequence) {
        y31 y31Var = new y31(X(), this.c);
        boolean L4 = fc7.L4(document);
        fd9 fd9Var = y31Var.a;
        if (L4) {
            r1c.s(fd9Var, p0c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        fd9Var.setAutoRepeat(true);
        fd9Var.g(36, 36, document);
        y31Var.b.setText(str);
        y31Var.c.setText(charSequence);
        return b(y31Var, charSequence.length() + str.length() < 20 ? 1500 : 2750);
    }

    public final b41 t(CharSequence charSequence, k0c k0cVar) {
        i31 i31Var = new i31(X(), k0cVar);
        i31Var.h(R.raw.chats_infotip, new String[0]);
        i31Var.b.setText(charSequence);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(2);
        return b(i31Var, 1500);
    }

    public final b41 u(String str, String str2, k0c k0cVar) {
        y31 y31Var = new y31(X(), k0cVar);
        y31Var.g(R.raw.chats_infotip, 32, 32, new String[0]);
        y31Var.b.setText(str);
        y31Var.c.setText(str2);
        return b(y31Var, 1500);
    }

    public final b41 w(int i, CharSequence charSequence) {
        Context X = X();
        k0c k0cVar = this.c;
        i31 i31Var = new i31(X, k0cVar);
        i31Var.setBackground(p0c.u0(p0c.oj, k0cVar), 12);
        i31Var.a.setImageResource(i);
        i31Var.b.setText(charSequence);
        i31Var.b.setSingleLine(false);
        i31Var.b.setLines(2);
        i31Var.b.setMaxLines(4);
        TextView textView = i31Var.b;
        textView.setMaxWidth(in5.a(textView.getText(), i31Var.b.getPaint()));
        i31Var.b.setLineSpacing(bm.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) i31Var.b.getLayoutParams()).rightMargin = bm.M(12.0f);
        i31Var.setWrapWidth();
        return b(i31Var, 5000);
    }

    public final b41 y(int i, TLRPC.Document document, au auVar) {
        Context X = X();
        k0c k0cVar = this.c;
        i31 i31Var = new i31(X, k0cVar);
        i31Var.g(R.raw.tag_icon_3, 36, 36, new String[0]);
        i31Var.removeView(i31Var.b);
        an anVar = new an(i31Var.getContext());
        i31Var.b = anVar;
        anVar.setTypeface(Typeface.SANS_SERIF);
        i31Var.b.setTextSize(1, 15.0f);
        i31Var.b.setEllipsize(TextUtils.TruncateAt.END);
        i31Var.b.setPadding(0, 0, 0, bm.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(bm.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new bn(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        i31Var.b.setText(new SpannableStringBuilder(i > 1 ? wi6.G(i, "SavedTagMessagesTagged", new Object[0]) : wi6.M0(2131745468, null)).append((CharSequence) " ").append((CharSequence) spannableString));
        if (auVar != null) {
            z31 z31Var = new z31(k0cVar, X(), true);
            z31Var.e(wi6.M0(2131743037, null));
            z31Var.b = auVar;
            i31Var.setButton(z31Var);
        }
        i31Var.setTextColor(p0c.u0(p0c.qj, k0cVar));
        i31Var.addView(i31Var.b, o6f.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(i31Var, 2750);
    }

    public j41(FrameLayout frameLayout, k0c k0cVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = k0cVar;
    }
}
